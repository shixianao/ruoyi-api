package com.erp.biz.thesis.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 论文正文表 thesis_paper
 *
 * @author erp
 */

@Data
@NoArgsConstructor
@Accessors(chain = true)
@TableName("thesis_paper")
public class ThesisPaper implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 论文ID
     */
    @TableId(value = "paper_id", type = IdType.AUTO)
    private Long paperId;

    /**
     * 选题ID
     */
    private Long selectionId;

    /**
     * 学生ID
     */
    private Long studentId;

    /**
     * 题目ID
     */
    private Long topicId;

    /**
     * 论文标题
     */
    @NotBlank(message = "论文标题不能为空")
    private String paperTitle;

    /**
     * 论文内容
     */
    @NotBlank(message = "论文内容不能为空")
    private String paperContent;

    /**
     * 附件ID
     */
    private Long fileId;

    /**
     * 提交时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date submitTime;

    /**
     * 状态（0待审核 1已通过 2需修改）
     */
    private String status;

    /**
     * 老师反馈
     */
    private String feedback;

    /**
     * 反馈时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date feedbackTime;

    /**
     * 最终成绩
     */
    private BigDecimal score;

    /**
     * 请求参数
     */
    @TableField(exist = false)
    private Map<String, Object> params = new HashMap<>();

}