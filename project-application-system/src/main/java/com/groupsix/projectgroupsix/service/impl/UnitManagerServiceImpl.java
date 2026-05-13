package com.groupsix.projectgroupsix.service.impl;

import com.groupsix.projectgroupsix.dao.UnitManagerDao;
import com.groupsix.projectgroupsix.domain.Unit;
import com.groupsix.projectgroupsix.service.UnitManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Zhang
 * @date 2022年12月02日11:26
 */
@Service
public class UnitManagerServiceImpl implements UnitManagerService {

    @Autowired
    private UnitManagerDao unitManagerDao;
    @Override
    public List<Unit> selectAllUnitUsers() {
        List<Unit> units = unitManagerDao.selectAllUnitUsers();
        return units;
    }
}
