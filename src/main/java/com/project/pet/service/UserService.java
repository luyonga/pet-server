package com.project.pet.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.pet.auth.config.JwtUtil;
import com.project.pet.auth.domain.LoginDto;
import com.project.pet.auth.domain.PetUserDetail;
import com.project.pet.base.redis.lock.VLock;
import com.project.pet.base.redis.service.RedissonLockService;
import com.project.pet.domain.Response;
import com.project.pet.domain.ResponseFactory;
import com.project.pet.domain.User;
import com.project.pet.domain.vo.UserVO;
import com.project.pet.mapper.UserMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * 用户
 *
 * @Author 邹强
 * @Date 2024/7/7
 * @Version 1.0.0
 */
@Service
@Slf4j
public class UserService extends ServiceImpl<UserMapper, User> {

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private RedissonLockService redissonLockService;
    @Autowired
    private MailCaptchaServiceImpl mailCaptchaService;

    public User getOrCreateUserByOpenid(String openid) {
        User user = new LambdaQueryChainWrapper<>(this.getBaseMapper())
                .eq(User::getOpenId, openid)
                .one();
        if(user == null){
            user = new User()
                    .setId(UUID.randomUUID().toString())
                    .setOpenId(openid);
            save(user);
        }
        return user;
    }

    public User getUserByUsername(String username) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(User::getUsername, username);
        return getOne(queryWrapper);
    }

    public User getUserByEmail(String email) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(User::getEmail, email);
        return getOne(queryWrapper);
    }

    /**
     * 通用登录
     *
     * @param loginDto
     * @return
     */
    public Response<String> login(LoginDto loginDto) {
        if (StringUtils.isNotBlank(loginDto.getEmail())) {
            return this.loginWithCaptcha(loginDto.getEmail(), loginDto.getCaptcha());
        } else if (StringUtils.isNotBlank(loginDto.getUsername())) {
            return this.login(loginDto.getUsername(), loginDto.getPassword());
        } else {
            return ResponseFactory.error();
        }
    }

    /**
     * 用户名密码登录方法
     *
     * @param username
     * @param password
     * @return
     */
    public Response<String> login(String username, String password) {
        Response<String> response = ResponseFactory.error();
        try {
            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(username, password);

            Authentication authenticate = authenticationManager.authenticate(authenticationToken);
            if (authenticate == null) {
                response = ResponseFactory.error("用户名或密码错误");
                return response;
            }
            // 获取返回的用户信息
            Object principal = authenticate.getPrincipal();
            PetUserDetail userDetail = (PetUserDetail) principal;
            // 使用Jwt生成token，并将用户的id传入
            String token = jwtUtil.generateToken(userDetail.getUser().getUsername());
            response = ResponseFactory.success(token);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error();
        }

        return response;
    }

    /**
     * 验证码登录方法
     *
     * @param email
     * @param captcha
     * @return
     */
    public Response<String> loginWithCaptcha(String email, String captcha) {
        Response<String> response = ResponseFactory.error();
        VLock lock = redissonLockService.tryLock(email);
        if (lock == null) {
            return response;
        }
        try (lock) {
            if (!mailCaptchaService.validateCaptcha(email, captcha)) {
                return response;
            }
            User user = this.getUserByEmail(email);
            if (user == null) {
                return response;
            }
            String token = jwtUtil.generateToken(email);
            response = ResponseFactory.success(token);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error();
        }

        return response;
    }

    /**
     * 注册用户
     *
     * @param loginDto
     * @return
     */
    public Response<String> register(LoginDto loginDto) {
        Response<String> response = ResponseFactory.success();
        try {
            if (StringUtils.isBlank(loginDto.getEmail())) {
                response = ResponseFactory.error(null, "邮箱不能为空");
                return response;
            }
            if (!mailCaptchaService.validateCaptcha(loginDto.getEmail(), loginDto.getCaptcha())) {
                response = ResponseFactory.error(null, "验证码不正确");
                return response;
            }
            QueryWrapper<User> existWrapper = new QueryWrapper<>();
            existWrapper.lambda().eq(User::getEmail, loginDto.getEmail());
            if (this.exists(existWrapper)) {
                response = ResponseFactory.error(null, "邮箱已存在");
                return response;
            }
            User user = new User();
            user.setId(UUID.randomUUID().toString());
            user.setUsername(loginDto.getEmail());
            user.setEmail(loginDto.getEmail());
            user.setPassword(passwordEncoder.encode(loginDto.getPassword()));
            boolean created = save(user);
            if (created) {
                response = ResponseFactory.success();
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error();
        }

        return response;
    }

    /**
     * 修改密码
     *
     * @param loginDto
     * @return
     */
    public Response<String> changePassword(LoginDto loginDto) {
        Response<String> response = ResponseFactory.success();
        try {
            User user = this.getUserByEmail(loginDto.getEmail());
            if (user == null) {
                response = ResponseFactory.error(null,"邮箱未注册用户");
                return response;
            }
            if (!mailCaptchaService.validateCaptcha(loginDto.getEmail(), loginDto.getCaptcha())) {
                response = ResponseFactory.error(null, "验证码不正确");
                return response;
            }
            user.setPassword(passwordEncoder.encode(loginDto.getPassword()));
            UpdateWrapper<User> updateWrapper = new UpdateWrapper<>();
            updateWrapper.lambda()
                    .set(User::getPassword, user.getPassword())
                    .eq(User::getId, user.getId());
            boolean updated = this.update(updateWrapper);
            if (!updated) {
                response = ResponseFactory.error(null, "修改密码失败");
                return response;
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error();
        }

        return response;
    }

    /**
     * 保存
     *
     * @param userVO
     * @return
     */
    public Response<User> saveEntity(UserVO userVO) {
        Response<User> response = ResponseFactory.success();
        try {
            User user = new User();
            BeanUtils.copyProperties(userVO, user);
            boolean created = this.save(user);
            if (!created) {
                response = ResponseFactory.error(null);
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error(null);
        }
        return response;
    }

    /**
     * 删除
     *
     * @param id
     * @return
     */
    public Response<Boolean> deleteEntity(String id) {
        Response<Boolean> response = ResponseFactory.success(Boolean.TRUE);
        try {
            this.getBaseMapper().deleteById(id);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error(Boolean.FALSE);
        }

        return response;
    }

    /**
     * 查询列表
     *
     * @param userVO
     * @return
     */
    public Response<List<User>> list(UserVO userVO) {
        Response<List<User>> response = ResponseFactory.success();
        try {
            QueryWrapper<User> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda()
                    .eq(StringUtils.isNotBlank(userVO.getUsername()), User::getUsername, userVO.getUsername())
                    .eq(StringUtils.isNotBlank(userVO.getStatus()), User::getStatus, userVO.getStatus());
            List<User> list = this.getBaseMapper().selectList(queryWrapper);
            response.setData(list);
        } catch (Exception e) {
            log.error(e.getMessage());
            response = ResponseFactory.error();
        }

        return response;
    }
}
