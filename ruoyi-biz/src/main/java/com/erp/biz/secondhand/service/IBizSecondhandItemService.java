package com.erp.biz.secondhand.service;

import com.erp.biz.secondhand.domain.BizSecondhandItem;
import com.erp.biz.secondhand.vo.BizSecondhandItemVo;
import com.erp.biz.secondhand.bo.BizSecondhandItemQueryBo;
import com.erp.biz.secondhand.bo.BizSecondhandItemAddBo;
import com.erp.biz.secondhand.bo.BizSecondhandItemEditBo;
import com.erp.common.core.service.DiBaseService;
import com.erp.common.core.page.TableDataInfo;

import java.util.Collection;
import java.util.List;

/**
 * 二手物品信息Service接口
 *
 * @author erp
 * @date 2025-11-02
 */
public interface IBizSecondhandItemService extends DiBaseService<BizSecondhandItem> {
    /**
     * 查询单个
     * @return
     */
    BizSecondhandItemVo queryById(Long id);

    /**
     * 查询列表
     */
    TableDataInfo<BizSecondhandItemVo> queryPageList(BizSecondhandItemQueryBo bo);

    /**
     * 查询列表
     */
    List<BizSecondhandItemVo> queryList(BizSecondhandItemQueryBo bo);

    /**
     * 根据新增业务对象插入二手物品信息
     * @param bo 二手物品信息新增业务对象
     * @return ID
     */
    Long insertByAddBo(BizSecondhandItemAddBo bo);

    /**
     * 根据编辑业务对象修改二手物品信息
     * @param bo 二手物品信息编辑业务对象
     * @return
     */
    Boolean updateByEditBo(BizSecondhandItemEditBo bo);
    
    /**
     * 统计浏览次数
     * @param id 物品ID
     * @return
     */
    Boolean incrementViewCount(Long id);
}