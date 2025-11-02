package com.erp.biz.thesis.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 论文题目表 thesis_topic
 *
 * @author erp
 */

@Data
@NoArgsConstructor
@Accessors(chain = true)
@TableName("thesis_topic")
public class ThesisTopic implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 题目ID
     */
    @TableId(value = "topic_id", type = IdType.AUTO)
    private Long topicId;

    /**
     * 指导老师ID
     */
    private Long teacherId;

    /**
     * 指导老师姓名
     */
    private String teacherName;

    /**
     * 题目名称
     */
    @NotBlank(message = "题目名称不能为空")
    @Size(min = 0, max = 100, message = "题目名称不能超过100个字符")
    private String topicName;

    /**
     * 题目描述
     */
    @NotBlank(message = "题目描述不能为空")
    private String topicDescription;

    /**
     * 最大可选人数
     */
    private Integer maxStudents;

    /**
     * 已选人数
     */
    private Integer selectedCount;

    /**
     * 状态（0待选 1已选满 2已结束）
     */
    private String status;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    /**
     * 请求参数
     */
    @TableField(exist = false)
    private Map<String, Object> params = new HashMap<>();

}