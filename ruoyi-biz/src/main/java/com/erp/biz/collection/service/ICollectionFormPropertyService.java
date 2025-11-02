package com.erp.biz.collection.service;

import com.erp.biz.collection.domain.CollectionFormProperty;
import com.erp.common.core.domain.PageQuery;
import com.erp.common.core.page.TableDataInfo;

import java.util.List;

/**
 * 收集表属性表Service接口
 * 
 * @author erp
 * @date 2025-11-02
 */
public interface ICollectionFormPropertyService
{
    /**
     * 查询收集表属性表
     * 
     * @param id 收集表属性表主键
     * @return 收集表属性表
     */
    public CollectionFormProperty selectCollectionFormPropertyById(Long id);

    /**
     * 查询收集表属性表列表
     * 
     * @param collectionFormProperty 收集表属性表
     * @param pageQuery 分页查询参数
     * @return 收集表属性表集合
     */
    public TableDataInfo<CollectionFormProperty> selectCollectionFormPropertyList(CollectionFormProperty collectionFormProperty, PageQuery pageQuery);
    
    /**
     * 根据收集表ID查询属性列表
     * 
     * @param formId 收集表ID
     * @return 收集表属性表集合
     */
    public List<CollectionFormProperty> selectCollectionFormPropertyByFormId(Long formId);

    /**
     * 新增收集表属性表
     * 
     * @param collectionFormProperty 收集表属性表
     * @return 结果
     */
    public int insertCollectionFormProperty(CollectionFormProperty collectionFormProperty);

    /**
     * 修改收集表属性表
     * 
     * @param collectionFormProperty 收集表属性表
     * @return 结果
     */
    public int updateCollectionFormProperty(CollectionFormProperty collectionFormProperty);

    /**
     * 批量删除收集表属性表
     * 
     * @param ids 需要删除的收集表属性表主键集合
     * @return 结果
     */
    public int deleteCollectionFormPropertyByIds(Long[] ids);

    /**
     * 删除收集表属性表信息
     * 
     * @param id 收集表属性表主键
     * @return 结果
     */
    public int deleteCollectionFormPropertyById(Long id);
}
