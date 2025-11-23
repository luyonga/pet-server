-- 创建question表的SQL脚本
CREATE TABLE IF NOT EXISTS `question` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `code` BIGINT(20) NOT NULL COMMENT '题目编码，与创建时的id相同',
  `version` INT(11) NOT NULL DEFAULT 1 COMMENT '版本号',
  `is_latest` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否最新版本(0:否,1:是)',
  `title` VARCHAR(255) NOT NULL COMMENT '题目名称',
  `type` VARCHAR(50) NOT NULL COMMENT '题型(SELECT:选择题,Q&A:问答题)',
  `options` TEXT COMMENT '选项，JSON格式存储，包含答案id和答案内容',
  `correct_answer` TEXT COMMENT '正确答案',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_code` (`code`),
  KEY `idx_is_latest` (`is_latest`),
  KEY `idx_type` (`type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='题目表';

-- 创建索引以提高查询性能
CREATE INDEX `idx_code_version` ON `question` (`code`, `version`);
CREATE INDEX `idx_code_latest` ON `question` (`code`, `is_latest`);