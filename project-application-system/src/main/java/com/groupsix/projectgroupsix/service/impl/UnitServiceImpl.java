package com.groupsix.projectgroupsix.service.impl;

import com.groupsix.projectgroupsix.dao.UnitDao;
import com.groupsix.projectgroupsix.domain.Project;
import com.groupsix.projectgroupsix.domain.Unit;
import com.groupsix.projectgroupsix.domain.User;
import com.groupsix.projectgroupsix.service.UnitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author 武展博
 * @date 2022年11月24日 15:15
 */
@Service
public class UnitServiceImpl implements UnitService {
    @Autowired
    private UnitDao unitDao;

    @Override
    public Unit selectUnitInfo(Integer uid) {
        return unitDao.selectUnitInfo(uid);
    }

    @Override
    public boolean updateUnitInfo(Unit unit) {
        return unitDao.updateUnitInfo(unit) > 0;
    }

    @Override
    public boolean updateUnitPassword(User user) {
        return unitDao.updateUnitPassword(user) > 0;
    }

    @Override
    public boolean insertProject(Project project) {
        return unitDao.insertProject(project)>0;
    }

    @Override
    public Integer selectUnitId(Integer categoryId) {
        return unitDao.selectUnitId(categoryId);
    }

    @Override
    public Integer selectUnitIdByUid(Integer uId) {
        return unitDao.selectUnitIdByUid(uId);
    }



    @Override
    public Unit getUnitById(Integer id) {
        return unitDao.getUnitById(id);
    }
}
