package com.project.pet.service;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.pet.domain.Article;
import com.project.pet.domain.ArticleAttachment;
import com.project.pet.domain.Response;
import com.project.pet.domain.ResponseFactory;
import com.project.pet.mapper.ArticleAttachmentMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

@Service
@Slf4j
public class ArticleAttachmentService extends ServiceImpl<ArticleAttachmentMapper, ArticleAttachment> {

    private static final List<String> VIDEO_EXT = Arrays.asList("mp4", "webm", "mov", "mkv");
    private static final List<String> COURSEWARE_EXT = Arrays.asList("pdf", "ppt", "pptx");

    @Value("${pet.kb-media.base-path:data/kb-media}")
    private String kbMediaBasePath;

    public Path resolveBaseDir() {
        Path p = Paths.get(kbMediaBasePath);
        if (!p.isAbsolute()) {
            p = Paths.get(System.getProperty("user.dir"), kbMediaBasePath).normalize();
        }
        return p;
    }

    public void fillPublicUrl(ArticleAttachment row) {
        if (row == null || StrUtil.isBlank(row.getStoredPath())) {
            return;
        }
        row.setPublicUrl("/pet/files/kb/" + row.getStoredPath());
    }

    public List<ArticleAttachment> listByArticleAndType(String articleId, String type) {
        QueryWrapper<ArticleAttachment> q = new QueryWrapper<>();
        q.eq("article_id", articleId).eq("attachment_type", type).orderByAsc("sort_order", "create_time");
        List<ArticleAttachment> list = list(q);
        list.forEach(this::fillPublicUrl);
        return list;
    }

    public void attachMediaToArticle(Article article) {
        if (article == null || StrUtil.isBlank(article.getId())) {
            return;
        }
        List<ArticleAttachment> videos = listByArticleAndType(article.getId(), ArticleAttachment.TYPE_VIDEO);
        List<ArticleAttachment> docs = listByArticleAndType(article.getId(), ArticleAttachment.TYPE_COURSEWARE);
        article.setKbVideos(videos);
        article.setKbCoursewares(docs);
    }

    public Response<List<ArticleAttachment>> listAll(String articleId) {
        QueryWrapper<ArticleAttachment> q = new QueryWrapper<>();
        q.eq("article_id", articleId).orderByAsc("attachment_type", "sort_order", "create_time");
        List<ArticleAttachment> list = list(q);
        list.forEach(this::fillPublicUrl);
        return ResponseFactory.success(list);
    }

    public Response<ArticleAttachment> upload(Article article, MultipartFile file, String type, String title) {
        Response<ArticleAttachment> resp = ResponseFactory.success();
        try {
            if (article == null) {
                return ResponseFactory.error(null, "文章不存在");
            }
            if (file == null || file.isEmpty()) {
                return ResponseFactory.error(null, "文件为空");
            }
            String t = normalizeType(type);
            if (t == null) {
                return ResponseFactory.error(null, "类型须为 VIDEO 或 COURSEWARE");
            }
            String ext = FileUtil.extName(file.getOriginalFilename());
            if (StrUtil.isBlank(ext) || !isAllowedExt(t, ext)) {
                return ResponseFactory.error(null, "不支持的文件格式");
            }
            String safeTitle = StrUtil.isNotBlank(title) ? title.trim() : file.getOriginalFilename();
            Path base = resolveBaseDir();
            Path articleDir = base.resolve(article.getId());
            FileUtil.mkdir(articleDir.toFile());

            String storedName = java.util.UUID.randomUUID().toString().replace("-", "") + "." + ext.toLowerCase(Locale.ROOT);
            Path target = articleDir.resolve(storedName);
            file.transferTo(target.toFile());

            String relative = article.getId() + "/" + storedName;
            ArticleAttachment row = new ArticleAttachment();
            row.setArticleId(article.getId());
            row.setAttachmentType(t);
            row.setTitle(safeTitle);
            row.setStoredPath(relative);
            row.setOriginalName(file.getOriginalFilename());
            row.setContentType(file.getContentType());
            row.setFileSize(file.getSize());
            row.setSortOrder(0);
            save(row);
            fillPublicUrl(row);
            resp.setData(row);
        } catch (Exception e) {
            log.error("kb media upload failed", e);
            resp = ResponseFactory.error(null, "上传失败");
        }
        return resp;
    }

    public Response<Boolean> deleteById(String id) {
        try {
            ArticleAttachment row = getById(id);
            if (row == null) {
                return ResponseFactory.error(Boolean.FALSE, "记录不存在");
            }
            Path filePath = resolveBaseDir().resolve(row.getStoredPath());
            FileUtil.del(filePath.toFile());
            removeById(id);
            return ResponseFactory.success(Boolean.TRUE);
        } catch (Exception e) {
            log.error("delete attachment {}", id, e);
            return ResponseFactory.error(Boolean.FALSE);
        }
    }

    public void deleteAllForArticle(String articleId) {
        if (StrUtil.isBlank(articleId)) {
            return;
        }
        QueryWrapper<ArticleAttachment> q = new QueryWrapper<>();
        q.eq("article_id", articleId);
        List<ArticleAttachment> list = list(q);
        for (ArticleAttachment row : list) {
            try {
                Path filePath = resolveBaseDir().resolve(row.getStoredPath());
                FileUtil.del(filePath.toFile());
            } catch (Exception e) {
                log.warn("remove file {}", row.getStoredPath(), e);
            }
        }
        remove(q);
    }

    private String normalizeType(String type) {
        if (StrUtil.isBlank(type)) {
            return null;
        }
        String raw = type.trim();
        if ("视频".equals(raw)) {
            return ArticleAttachment.TYPE_VIDEO;
        }
        if ("课件".equals(raw)) {
            return ArticleAttachment.TYPE_COURSEWARE;
        }
        String u = raw.toUpperCase(Locale.ROOT);
        if (ArticleAttachment.TYPE_VIDEO.equals(u)) {
            return ArticleAttachment.TYPE_VIDEO;
        }
        if (ArticleAttachment.TYPE_COURSEWARE.equals(u)) {
            return ArticleAttachment.TYPE_COURSEWARE;
        }
        return null;
    }

    private boolean isAllowedExt(String type, String ext) {
        String e = ext.toLowerCase(Locale.ROOT);
        if (ArticleAttachment.TYPE_VIDEO.equals(type)) {
            return VIDEO_EXT.contains(e);
        }
        return COURSEWARE_EXT.contains(e);
    }
}
