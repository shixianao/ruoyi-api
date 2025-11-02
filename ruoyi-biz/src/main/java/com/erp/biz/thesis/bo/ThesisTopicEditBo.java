package com.erp.biz.thesis.bo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import javax.validation.constraints.*;

/**
 * 论文题目编辑对象 thesis_topic
 *
 * @author erp
 * @date 2023-10-05
 */
@Data
@ApiModel("论文题目编辑对象")
public class ThesisTopicEditBo {

    /** 题目ID */
    @ApiModelProperty("题目ID")
    @NotNull(message = "题目ID不能为空")
    private Long topicId;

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

    /** 状态（0待选 1已选满 2已结束） */
    @ApiModelProperty("状态（0待选 1已选满 2已结束）")
    private String status;
}