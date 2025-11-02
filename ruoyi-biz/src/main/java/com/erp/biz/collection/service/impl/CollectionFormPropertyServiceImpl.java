package com.erp.biz.collection.service.impl;

import java.util.List;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import com.erp.biz.collection.mapper.CollectionFormPropertyMapper;
import com.erp.biz.collection.domain.CollectionFormProperty;
import com.erp.biz.collection.service.ICollectionFormPropertyService;
import com.erp.common.core.page.TableDataInfo;
import com.erp.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;

/**
 * 收集表属性表Service业务层处理
 * 
 * @author erp
 * @date 2025-11-02
 */
@Service
public class CollectionFormPropertyServiceImpl extends ServiceImpl<CollectionFormPropertyMapper, CollectionFormProperty> implements ICollectionFormPropertyService
{
    /**
     * 查询收集表属性表
     * 
     * @param id 收集表属性表主键
     * @return 收集表属性表
     */
    @Override
    public CollectionFormProperty selectCollectionFormPropertyById(Long id)
    {
        return baseMapper.selectById(id);
    }

    /**
     * 查询收集表属性表列表
     * 
     * @param collectionFormProperty 收集表属性表
     * @param pageQuery 分页查询参数
     * @return 收集表属性表集合
     */
    @Override
    public TableDataInfo<CollectionFormProperty> selectCollectionFormPropertyList(CollectionFormProperty collectionFormProperty, PageQuery pageQuery)
    {
        LambdaQueryWrapper<CollectionFormProperty> lqw = Wrappers.lambdaQuery();
        lqw.eq(collectionFormProperty.getFormId() != null, CollectionFormProperty::getFormId, collectionFormProperty.getFormId());
        lqw.eq(collectionFormProperty.getType() != null, CollectionFormProperty::getType, collectionFormProperty.getType());
        lqw.like(collectionFormProperty.getTitle() != null, CollectionFormProperty::getTitle, collectionFormProperty.getTitle());
        lqw.orderByAsc(CollectionFormProperty::getSortOrder);
        Page<CollectionFormProperty> result = baseMapper.selectPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }
    
    /**
     * 根据收集表ID查询属性列表
     * 
     * @param formId 收集表ID
     * @return 收集表属性表集合
     */
    @Override
    public List<CollectionFormProperty> selectCollectionFormPropertyByFormId(Long formId) {
        LambdaQueryWrapper<CollectionFormProperty> lqw = Wrappers.lambdaQuery();
        lqw.eq(CollectionFormProperty::getFormId, formId);
        lqw.orderByAsc(CollectionFormProperty::getSortOrder);
        return baseMapper.selectList(lqw);
    }

    /**
     * 新增收集表属性表
     * 
     * @param collectionFormProperty 收集表属性表
     * @return 结果
     */
    @Override
    public int insertCollectionFormProperty(CollectionFormProperty collectionFormProperty)
    {
        return baseMapper.insert(collectionFormProperty);
    }

    /**
     * 修改收集表属性表
     * 
     * @param collectionFormProperty 收集表属性表
     * @return 结果
     */
    @Override
    public int updateCollectionFormProperty(CollectionFormProperty collectionFormProperty)
    {
        return baseMapper.updateById(collectionFormProperty);
    }

    /**
     * 批量删除收集表属性表
     * 
     * @param ids 需要删除的收集表属性表主键集合
     * @return 结果
     */
    @Override
    public int deleteCollectionFormPropertyByIds(Long[] ids)
    {
        return baseMapper.deleteBatchIds(List.of(ids));
    }

    /**
     * 删除收集表属性表信息
     * 
     * @param id 收集表属性表主键
     * @return 结果
     */
    @Override
    public int deleteCollectionFormPropertyById(Long id)
    {
        return baseMapper.deleteById(id);
    }
}
