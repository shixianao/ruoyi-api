package com.erp.biz.thesis.service.impl;

import com.erp.biz.thesis.domain.ThesisProposal;
import com.erp.biz.thesis.mapper.ThesisProposalMapper;
import com.erp.biz.thesis.service.IThesisProposalService;
import com.erp.common.core.service.impl.DiBaseServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;

/**
 * 开题报告Service业务层处理
 *
 * @author erp
 * @date 2023-10-05
 */
@Service
public class ThesisProposalServiceImpl extends DiBaseServiceImpl<ThesisProposalMapper, ThesisProposal> implements IThesisProposalService {

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return removeByIds(ids);
    }
}