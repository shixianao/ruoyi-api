package com.erp.biz.thesis.bo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import javax.validation.constraints.*;

/**
 * 学生选题添加对象 thesis_selection
 *
 * @author erp
 * @date 2023-10-05
 */
@Data
@ApiModel("学生选题添加对象")
public class ThesisSelectionAddBo {

    /** 题目ID */
    @ApiModelProperty("题目ID")
    @NotNull(message = "题目ID不能为空")
    private Long topicId;

    /** 学生ID */
    @ApiModelProperty("学生ID")
    @NotNull(message = "学生ID不能为空")
    private Long studentId;

    /** 学生姓名 */
    @ApiModelProperty("学生姓名")
    @NotBlank(message = "学生姓名不能为空")
    private String studentName;
}