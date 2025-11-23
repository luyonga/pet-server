# 题目管理模块接口文档

## 模块介绍

题目管理模块提供了答题系统中题目的全生命周期管理功能，支持题目的创建、查询、更新和删除操作。该模块实现了题目版本管理机制，每次更新题目时会创建新版本，保留历史版本数据，并支持查询特定题目的所有历史版本。

### 主要功能特性

1. **分页查询题目列表** - 支持多条件筛选和分页获取题目数据
2. **题目版本管理** - 支持题目的版本化管理，每次修改会创建新版本
3. **历史版本查询** - 可查询特定题目的所有历史版本
4. **题目CRUD操作** - 完整的增删改查功能支持

## 接口列表

| 接口名 | URL | 方法 | 功能描述 |
|-------|-----|------|--------|
| 分页查询题目 | /pet/question/list | POST | 分页查询题目列表，支持条件筛选 |
| 根据ID查询题目 | /pet/question/getById | POST | 根据ID获取单个题目详情 |
| 查询最新版本题目 | /pet/question/getLatestByCode | POST | 根据题目编码获取最新版本的题目 |
| 查询题目所有版本 | /pet/question/getAllVersionsByCode | POST | 根据题目编码获取所有版本的题目 |
| 新增题目 | /pet/question/create | POST | 创建新题目 |
| 更新题目 | /pet/question/update | POST | 更新题目（创建新版本） |
| 删除题目 | /pet/question/delete | POST | 批量删除题目 |

## 详细接口说明

### 1. 分页查询题目列表

#### 接口信息
- URL: `/pet/question/list`
- 方法: `POST`
- 功能: 分页查询题目列表，支持条件筛选

#### 请求参数
```json
{
  "pageIndex": 0,        // 页码，从0开始
  "pageSize": 50,       // 每页条数
  "id": 1,              // 题目ID（可选）
  "code": 1001,         // 题目编码（可选）
  "title": "测试题目",  // 题目名称（可选，支持模糊查询）
  "description": "",   // 题目描述（可选）
  "type": "SELECT",    // 题型：SELECT（选择题）、Q&A（问答题）
  "checkedAnswer": "", // 已选答案（可选）
  "answers": []         // 答案列表（可选）
}
```

#### 响应参数
```json
{
  "code": 0,            // 响应码，0表示成功
  "message": "success", // 响应消息
  "data": {
    "records": [        // 题目列表
      {
        "id": 1,        // 题目ID
        "code": 1001,   // 题目编码
        "version": 2,   // 版本号
        "isLatest": true, // 是否最新版本
        "title": "测试题目", // 题目名称
        "type": "SELECT", // 题型
        "options": "[{\"id\":\"A\",\"content\":\"选项A\"},{\"id\":\"B\",\"content\":\"选项B\"}]", // 选项，JSON格式
        "correctAnswer": "A" // 正确答案
      }
    ],
    "total": 1,         // 总记录数
    "size": 50,         // 每页大小
    "current": 0,       // 当前页
    "orders": [],       // 排序规则
    "optimizeCountSql": true, // 是否优化count查询
    "searchCount": true, // 是否查询总数
    "pages": 1          // 总页数
  }
}
```

### 2. 根据ID查询题目

#### 接口信息
- URL: `/pet/question/getById`
- 方法: `POST`
- 功能: 根据ID获取单个题目详情

#### 请求参数
```json
{
  "id": "1",           // 题目ID，字符串格式
  "username": ""       // 用户名（可选）
}
```

#### 响应参数
```json
{
  "code": 0,            // 响应码，0表示成功
  "message": "success", // 响应消息
  "data": {
    "id": 1,            // 题目ID
    "code": 1001,       // 题目编码
    "version": 2,       // 版本号
    "isLatest": true,   // 是否最新版本
    "title": "测试题目", // 题目名称
    "type": "SELECT",  // 题型
    "options": "[{\"id\":\"A\",\"content\":\"选项A\"},{\"id\":\"B\",\"content\":\"选项B\"}]", // 选项，JSON格式
    "correctAnswer": "A" // 正确答案
  }
}
```

### 3. 根据code查询最新版本的题目

#### 接口信息
- URL: `/pet/question/getLatestByCode`
- 方法: `POST`
- 功能: 根据题目编码获取最新版本的题目

#### 请求参数
```json
{
  "id": "1001",        // 题目编码，字符串格式
  "username": ""       // 用户名（可选）
}
```

#### 响应参数
```json
{
  "code": 0,            // 响应码，0表示成功
  "message": "success", // 响应消息
  "data": {
    "id": 3,            // 最新版本的题目ID
    "code": 1001,       // 题目编码
    "version": 2,       // 版本号，最新版本
    "isLatest": true,   // 是否最新版本
    "title": "测试题目v2", // 最新版本的题目名称
    "type": "SELECT",  // 题型
    "options": "[{\"id\":\"A\",\"content\":\"选项A更新\"},{\"id\":\"B\",\"content\":\"选项B更新\"}]", // 选项，JSON格式
    "correctAnswer": "B" // 正确答案
  }
}
```

### 4. 查询题目的所有版本

#### 接口信息
- URL: `/pet/question/getAllVersionsByCode`
- 方法: `POST`
- 功能: 根据题目编码获取所有版本的题目

#### 请求参数
```json
{
  "id": "1001",        // 题目编码，字符串格式
  "username": ""       // 用户名（可选）
}
```

#### 响应参数
```json
{
  "code": 0,            // 响应码，0表示成功
  "message": "success", // 响应消息
  "data": [
    {
      "id": 3,          // 题目ID
      "code": 1001,     // 题目编码
      "version": 2,     // 版本号
      "isLatest": true, // 是否最新版本
      "title": "测试题目v2", // 题目名称
      "type": "SELECT", // 题型
      "options": "[{\"id\":\"A\",\"content\":\"选项A更新\"},{\"id\":\"B\",\"content\":\"选项B更新\"}]", // 选项
      "correctAnswer": "B" // 正确答案
    },
    {
      "id": 1,          // 题目ID
      "code": 1001,     // 题目编码
      "version": 1,     // 版本号
      "isLatest": false, // 是否最新版本
      "title": "测试题目", // 题目名称
      "type": "SELECT", // 题型
      "options": "[{\"id\":\"A\",\"content\":\"选项A\"},{\"id\":\"B\",\"content\":\"选项B\"}]", // 选项
      "correctAnswer": "A" // 正确答案
    }
  ]
}
```

### 5. 新增题目

#### 接口信息
- URL: `/pet/question/create`
- 方法: `POST`
- 功能: 创建新题目

#### 请求参数
```json
{
  "title": "新测试题目",  // 题目名称
  "type": "SELECT",    // 题型：SELECT（选择题）、Q&A（问答题）
  "options": "[{\"id\":\"A\",\"content\":\"选项A\"},{\"id\":\"B\",\"content\":\"选项B\"}]", // 选项，JSON格式
  "correctAnswer": "A" // 正确答案
}
```

#### 响应参数
```json
{
  "code": 0,            // 响应码，0表示成功
  "message": "success", // 响应消息
  "data": {
    "id": 5,            // 题目ID
    "code": 1002,       // 题目编码（系统自动生成，与id相同）
    "version": 1,       // 版本号，初始为1
    "isLatest": true,   // 是否最新版本
    "title": "新测试题目", // 题目名称
    "type": "SELECT",  // 题型
    "options": "[{\"id\":\"A\",\"content\":\"选项A\"},{\"id\":\"B\",\"content\":\"选项B\"}]", // 选项
    "correctAnswer": "A" // 正确答案
  }
}
```

### 6. 更新题目

#### 接口信息
- URL: `/pet/question/update`
- 方法: `POST`
- 功能: 更新题目（创建新版本）

#### 请求参数
```json
{
  "code": 1001,         // 题目编码，必须提供
  "title": "更新后的题目", // 题目名称
  "type": "SELECT",    // 题型
  "options": "[{\"id\":\"A\",\"content\":\"更新选项A\"},{\"id\":\"B\",\"content\":\"更新选项B\"},{\"id\":\"C\",\"content\":\"新增选项C\"}]", // 选项
  "correctAnswer": "C" // 正确答案
}
```

#### 响应参数
```json
{
  "code": 0,            // 响应码，0表示成功
  "message": "success", // 响应消息
  "data": {
    "id": 6,            // 新版本的题目ID
    "code": 1001,       // 题目编码
    "version": 3,       // 新版本号
    "isLatest": true,   // 新版本为最新版本
    "title": "更新后的题目", // 题目名称
    "type": "SELECT",  // 题型
    "options": "[{\"id\":\"A\",\"content\":\"更新选项A\"},{\"id\":\"B\",\"content\":\"更新选项B\"},{\"id\":\"C\",\"content\":\"新增选项C\"}]", // 选项
    "correctAnswer": "C" // 正确答案
  }
}
```

### 7. 删除题目

#### 接口信息
- URL: `/pet/question/delete`
- 方法: `POST`
- 功能: 批量删除题目

#### 请求参数
```json
[
  "1",  // 题目ID，字符串格式
  "3",  // 题目ID，字符串格式
  "6"   // 题目ID，字符串格式
]
```

#### 响应参数
```json
{
  "code": 0,            // 响应码，0表示成功
  "message": "success", // 响应消息
  "data": true          // 删除结果，true表示成功
}
```

## 数据结构说明

### Question（题目实体类）

| 字段名 | 类型 | 说明 |
|-------|------|------|
| id | Long | 主键ID，自增 |
| code | Long | 题目编码，与创建时的id相同 |
| version | Integer | 版本号 |
| isLatest | Boolean | 是否最新版本 |
| title | String | 题目名称 |
| type | String | 题型（SELECT：选择题，Q&A：问答题） |
| options | String | 选项，JSON格式存储，包含答案id和答案内容 |
| correctAnswer | String | 正确答案，可为空 |

### QuestionVO（题目查询对象）

| 字段名 | 类型 | 说明 |
|-------|------|------|
| pageIndex | Integer | 页码，从0开始，默认0 |
| pageSize | Integer | 每页条数，默认50 |
| id | Long | 题目ID（可选） |
| code | Long | 题目编码（可选） |
| title | String | 题目名称（可选） |
| description | String | 题目描述（可选） |
| type | String | 题型（可选） |
| checkedAnswer | String | 已选答案（可选） |
| answers | List<AnswerVO> | 答案列表（可选） |

### RecordCmd（记录查询命令）

| 字段名 | 类型 | 说明 |
|-------|------|------|
| id | String | ID，用于getById、getLatestByCode等接口 |
| username | String | 用户名（可选） |

## 错误码说明

| 错误码 | 说明 |
|-------|------|
| 0 | 成功 |
| 1 | 失败 |
| 400 | 参数错误 |
| 401 | 未授权 |
| 403 | 禁止访问 |
| 500 | 服务器内部错误 |

## 注意事项

1. 所有接口均为POST请求
2. 创建题目时，系统会自动生成code（与id相同）和version（初始为1）
3. 更新题目时，需要提供code字段，系统会自动创建新版本
4. 题目选项以JSON字符串形式存储，前端需要进行序列化和反序列化处理
5. 删除操作会直接删除对应ID的题目记录，请谨慎操作
6. 查询接口默认只返回最新版本的题目