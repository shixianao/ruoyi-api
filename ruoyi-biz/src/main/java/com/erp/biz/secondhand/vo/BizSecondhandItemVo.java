package com.erp.biz.secondhand.vo;

import com.diboot.core.binding.annotation.BindEntity;
import com.erp.biz.secondhand.domain.BizSecondhandItem;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 二手物品信息VO
 *
 * @author erp
 * @date 2025-11-02
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BizSecondhandItemVo extends BizSecondhandItem {
    
    // 可以在这里添加额外的字段，比如发布人的头像、联系方式等
    
    /**
     * 发布人头像
     */
    private String userAvatar;
    
    /**
     * 发布人联系方式
     */
    private String userContact;
}
