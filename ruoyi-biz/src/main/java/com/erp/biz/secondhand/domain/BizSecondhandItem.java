package com.erp.biz.secondhand.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import java.io.Serializable;
import java.util.Date;
import com.erp.common.core.domain.DiBaseEntity;

/**
 * 二手物品信息对象 biz_secondhand_item
 *
 * @author erp
 * @date 2025-11-02
 */
@Data
@NoArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
@TableName("biz_secondhand_item")
public class BizSecondhandItem extends DiBaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 发布人ID */
    private Long userId;
    
    /** 发布人名称 */
    private String userName;
    
    /** 物品名称 */
    private String name;
    
    /** 标签（多个标签用逗号分隔） */
    private String tags;
    
    /** 图片URL（多个图片用逗号分隔） */
    private String images;
    
    /** 视频URL */
    private String video;
    
    /** 描述（富文本） */
    private String description;
    
    /** 浏览次数 */
    private Integer viewCount;
    
    /** 状态（0正常 1下架） */
    private String status;
    
    /** 删除标志（0代表存在 2代表删除） */
    @TableLogic
    private String delFlag;
    
    /** 备注 */
    private String remark;
    
    @Override
    public BizSecondhandItem setId(Long id) {
        super.setId(id);
        return this;
    }
}