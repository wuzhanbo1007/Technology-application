package com.groupsix.projectgroupsix.service.impl;

import com.groupsix.projectgroupsix.dao.ExpertManagerDao;
import com.groupsix.projectgroupsix.domain.Expert;
import com.groupsix.projectgroupsix.domain.Unit;
import com.groupsix.projectgroupsix.service.ExpertManageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Zhang
 * @date 2022年11月29日19:54
 */
@Service
public class ExpertManageServiceImpl implements ExpertManageService {

    @Autowired
    private ExpertManagerDao expertManagerDao;
    @Override
    public List<Expert> selectAllExperts() {
        return expertManagerDao.selectAllExpert();
    }
    @Override
    public void deleteUnitByUnitId(Integer unitId) {
        expertManagerDao.deleteUnitByUnitId(unitId);
    }
    @Override
    public Integer selectUnitIdByUid(Integer uId) {
        return expertManagerDao.selectUnitIdByUid(uId);
    }



    @Override
    public Unit getUnitById(Integer id) {
        return expertManagerDao.getUnitById(id);
    }
}
