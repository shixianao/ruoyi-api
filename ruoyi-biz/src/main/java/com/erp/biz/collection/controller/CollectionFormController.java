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
import com.erp.biz.collection.domain.CollectionForm;
import com.erp.biz.collection.service.ICollectionFormService;
import com.erp.common.core.web.controller.BaseController;
import com.erp.common.core.web.domain.AjaxResult;
import com.erp.common.core.utils.poi.ExcelUtil;
import com.erp.common.core.web.page.TableDataInfo;
import com.erp.common.core.domain.PageQuery;

/**
 * 收集表主表Controller
 * 
 * @author erp
 * @date 2025-11-02
 */
@RestController
@RequestMapping("/collection/form")
public class CollectionFormController extends BaseController
{
    @Autowired
    private ICollectionFormService collectionFormService;

    /**
     * 查询收集表主表列表
     */
    @RequiresPermissions("collection:form:list")
    @GetMapping("/list")
    public TableDataInfo<CollectionForm> list(CollectionForm collectionForm, PageQuery pageQuery)
    {
        return collectionFormService.selectCollectionFormList(collectionForm, pageQuery);
    }

    /**
     * 导出收集表主表列表
     */
    @RequiresPermissions("collection:form:export")
    @Log(title = "收集表主表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CollectionForm collectionForm)
    {
        List<CollectionForm> list = collectionFormService.selectCollectionFormList(collectionForm);
        ExcelUtil.exportExcel(list, "收集表主表数据", CollectionForm.class, response);
    }

    /**
     * 获取收集表主表详细信息
     */
    @RequiresPermissions("collection:form:query")
    @GetMapping("/{id}")
    public AjaxResult<CollectionForm> getInfo(@PathVariable("id") Long id)
    {
        return success(collectionFormService.selectCollectionFormById(id));
    }

    /**
     * 新增收集表主表
     */
    @RequiresPermissions("collection:form:add")
    @Log(title = "收集表主表", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult<Void> add(@RequestBody CollectionForm collectionForm)
    {
        return toAjax(collectionFormService.insertCollectionForm(collectionForm));
    }

    /**
     * 修改收集表主表
     */
    @RequiresPermissions("collection:form:edit")
    @Log(title = "收集表主表", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult<Void> edit(@RequestBody CollectionForm collectionForm)
    {
        return toAjax(collectionFormService.updateCollectionForm(collectionForm));
    }

    /**
     * 删除收集表主表
     */
    @RequiresPermissions("collection:form:remove")
    @Log(title = "收集表主表", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@PathVariable Long[] ids)
    {
        return toAjax(collectionFormService.deleteCollectionFormByIds(ids));
    }
    
    /**
     * 发布收集表
     */
    @RequiresPermissions("collection:form:publish")
    @Log(title = "收集表主表", businessType = BusinessType.UPDATE)
    @PutMapping("/publish/{id}")
    public AjaxResult<Void> publish(@PathVariable Long id)
    {
        return toAjax(collectionFormService.publishCollectionForm(id));
    }
    
    /**
     * 结束收集表
     */
    @RequiresPermissions("collection:form:close")
    @Log(title = "收集表主表", businessType = BusinessType.UPDATE)
    @PutMapping("/close/{id}")
    public AjaxResult<Void> close(@PathVariable Long id)
    {
        return toAjax(collectionFormService.closeCollectionForm(id));
    }
}
