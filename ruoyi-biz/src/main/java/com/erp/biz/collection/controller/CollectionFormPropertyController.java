package com.erp.biz.collection.controller;

import java.util.List;
import java.io.IOException;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.erp.common.log.annotation.Log;
import com.erp.common.log.enums.BusinessType;
import com.erp.common.security.annotation.RequiresPermissions;
import com.erp.biz.collection.domain.CollectionFormProperty;
import com.erp.biz.collection.service.ICollectionFormPropertyService;
import com.erp.common.core.web.controller.BaseController;
import com.erp.common.core.web.domain.AjaxResult;
import com.erp.common.core.utils.poi.ExcelUtil;
import com.erp.common.core.web.page.TableDataInfo;
import com.erp.common.core.domain.PageQuery;

/**
 * 收集表属性表Controller
 * 
 * @author erp
 * @date 2025-11-02
 */
@RestController
@RequestMapping("/collection/property")
public class CollectionFormPropertyController extends BaseController
{
    @Autowired
    private ICollectionFormPropertyService collectionFormPropertyService;

    /**
     * 查询收集表属性表列表
     */
    @RequiresPermissions("collection:property:list")
    @GetMapping("/list")
    public TableDataInfo<CollectionFormProperty> list(CollectionFormProperty collectionFormProperty, PageQuery pageQuery)
    {
        return collectionFormPropertyService.selectCollectionFormPropertyList(collectionFormProperty, pageQuery);
    }

    /**
     * 导出收集表属性表列表
     */
    @RequiresPermissions("collection:property:export")
    @Log(title = "收集表属性表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CollectionFormProperty collectionFormProperty)
    {
        List<CollectionFormProperty> list = collectionFormPropertyService.selectCollectionFormPropertyList(collectionFormProperty);
        ExcelUtil.exportExcel(list, "收集表属性表数据", CollectionFormProperty.class, response);
    }

    /**
     * 获取收集表属性表详细信息
     */
    @RequiresPermissions("collection:property:query")
    @GetMapping("/{id}")
    public AjaxResult<CollectionFormProperty> getInfo(@PathVariable("id") Long id)
    {
        return success(collectionFormPropertyService.selectCollectionFormPropertyById(id));
    }

    /**
     * 新增收集表属性表
     */
    @RequiresPermissions("collection:property:add")
    @Log(title = "收集表属性表", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult<Void> add(@RequestBody CollectionFormProperty collectionFormProperty)
    {
        return toAjax(collectionFormPropertyService.insertCollectionFormProperty(collectionFormProperty));
    }

    /**
     * 修改收集表属性表
     */
    @RequiresPermissions("collection:property:edit")
    @Log(title = "收集表属性表", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult<Void> edit(@RequestBody CollectionFormProperty collectionFormProperty)
    {
        return toAjax(collectionFormPropertyService.updateCollectionFormProperty(collectionFormProperty));
    }

    /**
     * 删除收集表属性表
     */
    @RequiresPermissions("collection:property:remove")
    @Log(title = "收集表属性表", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@PathVariable Long[] ids)
    {
        return toAjax(collectionFormPropertyService.deleteCollectionFormPropertyByIds(ids));
    }
    
    /**
     * 根据收集表ID查询属性列表
     */
    @GetMapping("/form/{formId}")
    public AjaxResult<List<CollectionFormProperty>> getByFormId(@PathVariable Long formId)
    {
        List<CollectionFormProperty> list = collectionFormPropertyService.selectCollectionFormPropertyByFormId(formId);
        return success(list);
    }
}
