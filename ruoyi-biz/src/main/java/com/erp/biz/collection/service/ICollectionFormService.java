package com.erp.biz.collection.service;

import com.erp.biz.collection.domain.CollectionForm;
import com.erp.common.core.domain.PageQuery;
import com.erp.common.core.page.TableDataInfo;

/**
 * 收集表主表Service接口
 * 
 * @author erp
 * @date 2025-11-02
 */
public interface ICollectionFormService
{
    /**
     * 查询收集表主表
     * 
     * @param id 收集表主表主键
     * @return 收集表主表
     */
    public CollectionForm selectCollectionFormById(Long id);

    /**
     * 查询收集表主表列表
     * 
     * @param collectionForm 收集表主表
     * @param pageQuery 分页查询参数
     * @return 收集表主表集合
     */
    public TableDataInfo<CollectionForm> selectCollectionFormList(CollectionForm collectionForm, PageQuery pageQuery);

    /**
     * 新增收集表主表
     * 
     * @param collectionForm 收集表主表
     * @return 结果
     */
    public int insertCollectionForm(CollectionForm collectionForm);

    /**
     * 修改收集表主表
     * 
     * @param collectionForm 收集表主表
     * @return 结果
     */
    public int updateCollectionForm(CollectionForm collectionForm);

    /**
     * 批量删除收集表主表
     * 
     * @param ids 需要删除的收集表主表主键集合
     * @return 结果
     */
    public int deleteCollectionFormByIds(Long[] ids);

    /**
     * 删除收集表主表信息
     * 
     * @param id 收集表主表主键
     * @return 结果
     */
    public int deleteCollectionFormById(Long id);
    
    /**
     * 发布收集表
     * 
     * @param id 收集表主表主键
     * @return 结果
     */
    public int publishCollectionForm(Long id);
    
    /**
     * 结束收集表
     * 
     * @param id 收集表主表主键
     * @return 结果
     */
    public int closeCollectionForm(Long id);
}
