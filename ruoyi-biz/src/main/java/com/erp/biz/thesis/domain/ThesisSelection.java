package com.erp.biz.thesis.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 学生选题表 thesis_selection
 *
 * @author erp
 */

@Data
@NoArgsConstructor
@Accessors(chain = true)
@TableName("thesis_selection")
public class ThesisSelection implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 选题ID
     */
    @TableId(value = "selection_id", type = IdType.AUTO)
    private Long selectionId;

    /**
     * 题目ID
     */
    private Long topicId;

    /**
     * 学生ID
     */
    private Long studentId;

    /**
     * 学生姓名
     */
    private String studentName;

    /**
     * 状态（0申请中 1已通过 2已拒绝）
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