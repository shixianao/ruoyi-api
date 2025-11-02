package com.erp.biz.secondhand.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.erp.common.utils.PageUtils;
import com.erp.common.core.page.TableDataInfo;
import com.erp.common.core.service.impl.DiBaseServiceImpl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.diboot.core.binding.QueryBuilder;
import com.diboot.core.vo.Pagination;
import com.erp.biz.secondhand.bo.BizSecondhandItemAddBo;
import com.erp.biz.secondhand.bo.BizSecondhandItemQueryBo;
import com.erp.biz.secondhand.bo.BizSecondhandItemEditBo;
import com.erp.biz.secondhand.domain.BizSecondhandItem;
import com.erp.biz.secondhand.mapper.BizSecondhandItemMapper;
import com.erp.biz.secondhand.vo.BizSecondhandItemVo;
import com.erp.biz.secondhand.service.IBizSecondhandItemService;

import java.util.List;
import java.util.Collection;

/**
 * 二手物品信息Service业务层处理
 *
 * @author erp
 * @date 2025-11-02
 */
@Service
public class BizSecondhandItemServiceImpl extends DiBaseServiceImpl<BizSecondhandItemMapper, BizSecondhandItem> implements IBizSecondhandItemService {

    @Override
    public BizSecondhandItemVo queryById(Long id){
        return getViewObject(id, BizSecondhandItemVo.class);
    }

    @Override
    public TableDataInfo<BizSecondhandItemVo> queryPageList(BizSecondhandItemQueryBo bo) {
        Pagination pagination = PageUtils.getPagination(bo);
        List<BizSecondhandItemVo> list = getViewObjectList(QueryBuilder.buildQuery(bo), BizSecondhandItemVo.class, pagination);
        return PageUtils.buildDataInfo(list, pagination);
    }

    @Override
    public List<BizSecondhandItemVo> queryList(BizSecondhandItemQueryBo bo) {
        return getViewObjectList(QueryBuilder.buildQuery(bo), BizSecondhandItemVo.class);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long insertByAddBo(BizSecondhandItemAddBo bo) {
        BizSecondhandItem add = BeanUtil.toBean(bo, BizSecondhandItem.class);
        validEntityBeforeSave(add);
        createEntity(add);
        return add.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateByEditBo(BizSecondhandItemEditBo bo) {
        BizSecondhandItem update = BeanUtil.toBean(bo, BizSecondhandItem.class);
        validEntityBeforeSave(update);
        return updateEntity(update);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean incrementViewCount(Long id) {
        BizSecondhandItem item = getById(id);
        if (item != null) {
            item.setViewCount(item.getViewCount() != null ? item.getViewCount() + 1 : 1);
            return updateEntity(item);
        }
        return false;
    }
}