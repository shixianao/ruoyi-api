package com.erp.biz.thesis.service.impl;

import com.erp.biz.thesis.domain.ThesisSelection;
import com.erp.biz.thesis.mapper.ThesisSelectionMapper;
import com.erp.biz.thesis.service.IThesisSelectionService;
import com.erp.common.core.service.impl.DiBaseServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;

/**
 * 学生选题Service业务层处理
 *
 * @author erp
 * @date 2023-10-05
 */
@Service
public class ThesisSelectionServiceImpl extends DiBaseServiceImpl<ThesisSelectionMapper, ThesisSelection> implements IThesisSelectionService {

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return removeByIds(ids);
    }
}