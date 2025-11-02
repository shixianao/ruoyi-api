-- ----------------------------
-- 毕设论文管理相关表
-- ----------------------------

-- ----------------------------
-- 论文题目表
-- ----------------------------
drop table if exists thesis_topic;
create table thesis_topic (
  topic_id           bigint(20)      not null auto_increment    comment '题目ID',
  teacher_id         bigint(20)      not null                   comment '指导老师ID',
  teacher_name       varchar(30)     not null                   comment '指导老师姓名',
  topic_name         varchar(100)    not null                   comment '题目名称',
  topic_description  text            not null                   comment '题目描述',
  max_students       int(4)          default 1                  comment '最大可选人数',
  selected_count     int(4)          default 0                  comment '已选人数',
  status             char(1)         default '0'                comment '状态（0待选 1已选满 2已结束）',
  create_time        datetime                                   comment '创建时间',
  update_time        datetime                                   comment '更新时间',
  primary key (topic_id)
) engine=innodb auto_increment=1000 comment = '论文题目表';

-- ----------------------------
-- 学生选题表
-- ----------------------------
drop table if exists thesis_selection;
create table thesis_selection (
  selection_id       bigint(20)      not null auto_increment    comment '选题ID',
  topic_id           bigint(20)      not null                   comment '题目ID',
  student_id         bigint(20)      not null                   comment '学生ID',
  student_name       varchar(30)     not null                   comment '学生姓名',
  status             char(1)         default '0'                comment '状态（0申请中 1已通过 2已拒绝）',
  create_time        datetime                                   comment '创建时间',
  update_time        datetime                                   comment '更新时间',
  primary key (selection_id),
  unique key uk_topic_student (topic_id, student_id)
) engine=innodb auto_increment=2000 comment = '学生选题表';

-- ----------------------------
-- 开题报告表
-- ----------------------------
drop table if exists thesis_proposal;
create table thesis_proposal (
  proposal_id        bigint(20)      not null auto_increment    comment '开题报告ID',
  selection_id       bigint(20)      not null                   comment '选题ID',
  student_id         bigint(20)      not null                   comment '学生ID',
  topic_id           bigint(20)      not null                   comment '题目ID',
  proposal_title     varchar(100)    not null                   comment '开题报告标题',
  proposal_content   text            not null                   comment '开题报告内容',
  file_id            bigint(20)      default null               comment '附件ID',
  submit_time        datetime                                   comment '提交时间',
  status             char(1)         default '0'                comment '状态（0待审核 1已通过 2需修改）',
  feedback           text            default null               comment '老师反馈',
  feedback_time      datetime                                   comment '反馈时间',
  primary key (proposal_id)
) engine=innodb auto_increment=3000 comment = '开题报告表';

-- ----------------------------
-- 论文正文表
-- ----------------------------
drop table if exists thesis_paper;
create table thesis_paper (
  paper_id           bigint(20)      not null auto_increment    comment '论文ID',
  selection_id       bigint(20)      not null                   comment '选题ID',
  student_id         bigint(20)      not null                   comment '学生ID',
  topic_id           bigint(20)      not null                   comment '题目ID',
  paper_title        varchar(100)    not null                   comment '论文标题',
  paper_content      text            not null                   comment '论文内容',
  file_id            bigint(20)      default null               comment '附件ID',
  submit_time        datetime                                   comment '提交时间',
  status             char(1)         default '0'                comment '状态（0待审核 1已通过 2需修改）',
  feedback           text            default null               comment '老师反馈',
  feedback_time      datetime                                   comment '反馈时间',
  score              decimal(5,2)    default null               comment '最终成绩',
  primary key (paper_id)
) engine=innodb auto_increment=4000 comment = '论文正文表';