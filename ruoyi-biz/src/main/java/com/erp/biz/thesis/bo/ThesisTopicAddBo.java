package com.erp.biz.thesis.bo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import javax.validation.constraints.*;

/**
 * 论文题目添加对象 thesis_topic
 *
 * @author erp
 * @date 2023-10-05
 */
@Data
@ApiModel("论文题目添加对象")
public class ThesisTopicAddBo {

    /** 指导老师ID */
    @ApiModelProperty("指导老师ID")
    @NotNull(message = "指导老师ID不能为空")
    private Long teacherId;

    /** 指导老师姓名 */
    @ApiModelProperty("指导老师姓名")
    @NotBlank(message = "指导老师姓名不能为空")
    private String teacherName;

    /** 题目名称 */
    @ApiModelProperty("题目名称")
    @NotBlank(message = "题目名称不能为空")
    private String topicName;

    /** 题目描述 */
    @ApiModelProperty("题目描述")
    @NotBlank(message = "题目描述不能为空")
    private String topicDescription;

    /** 最大可选人数 */
    @ApiModelProperty("最大可选人数")
    @NotNull(message = "最大可选人数不能为空")
    private Integer maxStudents;
}