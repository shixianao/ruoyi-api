-- 创建二手物品信息表
CREATE TABLE `biz_secondhand_item` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` bigint(20) NOT NULL COMMENT '发布人ID',
  `user_name` varchar(50) NOT NULL COMMENT '发布人名称',
  `name` varchar(100) NOT NULL COMMENT '物品名称',
  `tags` varchar(200) DEFAULT NULL COMMENT '标签（多个标签用逗号分隔）',
  `images` varchar(1000) DEFAULT NULL COMMENT '图片URL（多个图片用逗号分隔）',
  `video` varchar(500) DEFAULT NULL COMMENT '视频URL',
  `description` text COMMENT '描述（富文本）',
  `view_count` int(11) DEFAULT '0' COMMENT '浏览次数',
  `status` varchar(1) DEFAULT '0' COMMENT '状态（0正常 1下架）',
  `del_flag` varchar(1) DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) NOT NULL COMMENT '创建者',
  `create_time` datetime NOT NULL COMMENT '创建时间',
  `update_by` varchar(64) NOT NULL COMMENT '更新者',
  `update_time` datetime NOT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_status` (`status`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='二手物品信息表';

-- 初始化一些测试数据
INSERT INTO `biz_secondhand_item` (`user_id`, `user_name`, `name`, `tags`, `images`, `video`, `description`, `view_count`, `status`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES
(1, '张三', '二手手机', '手机,数码,华为', 'https://example.com/image1.jpg,https://example.com/image2.jpg', 'https://example.com/video1.mp4', '<p>华为P30，9成新，功能正常，无拆无修</p>', 0, '0', 'admin', NOW(), 'admin', NOW(), '个人闲置'),
(2, '李四', '二手自行车', '自行车,运动,捷安特', 'https://example.com/image3.jpg,https://example.com/image4.jpg', NULL, '<p>捷安特山地车，8成新，适合学生通勤</p>', 0, '0', 'admin', NOW(), 'admin', NOW(), '闲置转让'),
(3, '王五', '二手 textbooks', '教材,书籍,大学', 'https://example.com/image5.jpg', NULL, '<p>大学计算机教材，几乎全新，低价转让</p>', 0, '0', 'admin', NOW(), 'admin', NOW(), '学习资料');
