package com.erp.biz.secondhand.controller;

import java.util.List;
import java.util.Arrays;

import lombok.RequiredArgsConstructor;
import javax.validation.constraints.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import com.erp.common.annotation.RepeatSubmit;
import com.erp.common.annotation.Log;
import com.erp.common.core.controller.BaseController;
import com.erp.common.core.domain.AjaxResult;
import com.erp.common.enums.BusinessType;
import com.erp.biz.secondhand.vo.BizSecondhandItemVo;
import com.erp.biz.secondhand.bo.BizSecondhandItemQueryBo;
import com.erp.biz.secondhand.bo.BizSecondhandItemAddBo;
import com.erp.biz.secondhand.bo.BizSecondhandItemEditBo;
import com.erp.biz.secondhand.service.IBizSecondhandItemService;
import com.erp.common.utils.poi.ExcelUtil;
import com.erp.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 二手物品信息Controller
 *
 * @author erp
 * @date 2025-11-02
 */
@Api(value = "二手物品信息控制器", tags = {"二手物品信息管理"})
@RequiredArgsConstructor(onConstructor_ = @Autowired)
@RestController
@RequestMapping("/biz/secondhand/item")
public class BizSecondhandItemController extends BaseController {

    private final IBizSecondhandItemService iBizSecondhandItemService;

    /**
     * 查询二手物品信息列表
     */
    @ApiOperation("查询二手物品信息列表")
    @GetMapping("/list")
    public TableDataInfo<BizSecondhandItemVo> list(@Validated BizSecondhandItemQueryBo bo) {
        return iBizSecondhandItemService.queryPageList(bo);
    }

    /**
     * 导出二手物品信息列表
     */
    @ApiOperation("导出二手物品信息列表")
    @Log(title = "二手物品信息", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult<BizSecondhandItemVo> export(@Validated BizSecondhandItemQueryBo bo) {
        List<BizSecondhandItemVo> list = iBizSecondhandItemService.queryList(bo);
        ExcelUtil<BizSecondhandItemVo> util = new ExcelUtil<BizSecondhandItemVo>(BizSecondhandItemVo.class);
        return util.exportExcel(list, "二手物品信息");
    }

    /**
     * 获取二手物品信息详细信息
     */
    @ApiOperation("获取二手物品信息详细信息")
    @GetMapping("/{id}")
    public AjaxResult<BizSecondhandItemVo> getInfo(@NotNull(message = "主键不能为空")
                                                  @PathVariable("id") Long id) {
        // 统计浏览次数
        iBizSecondhandItemService.incrementViewCount(id);
        return AjaxResult.success(iBizSecondhandItemService.queryById(id));
    }

    /**
     * 新增二手物品信息
     */
    @ApiOperation("新增二手物品信息")
    @Log(title = "二手物品信息", businessType = BusinessType.INSERT)
    @RepeatSubmit
    @PostMapping()
    public AjaxResult<BizSecondhandItemVo> add(@Validated @RequestBody BizSecondhandItemAddBo bo) {
        return getInfo(iBizSecondhandItemService.insertByAddBo(bo));
    }

    /**
     * 修改二手物品信息
     */
    @ApiOperation("修改二手物品信息")
    @Log(title = "二手物品信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit
    @PutMapping()
    public AjaxResult<Void> edit(@Validated @RequestBody BizSecondhandItemEditBo bo) {
        return toAjax(iBizSecondhandItemService.updateByEditBo(bo) ? 1 : 0);
    }

    /**
     * 删除二手物品信息
     */
    @ApiOperation("删除二手物品信息")
    @Log(title = "二手物品信息" , businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult<Void> remove(@NotEmpty(message = "主键不能为空")
                                  @PathVariable Long[] ids) {
        return toAjax(iBizSecondhandItemService.deleteWithValidByIds(Arrays.asList(ids), true) ? 1 : 0);
    }
}
