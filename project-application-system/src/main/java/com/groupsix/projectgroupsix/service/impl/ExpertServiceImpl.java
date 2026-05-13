package com.groupsix.projectgroupsix.service.impl;

import com.groupsix.projectgroupsix.dao.ExpertDao;
import com.groupsix.projectgroupsix.dao.ExpertManagerDao;
import com.groupsix.projectgroupsix.domain.*;
import com.groupsix.projectgroupsix.service.ExpertService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Zhang
 * @date 2022年11月24日15:08
 */
@Service
public class ExpertServiceImpl implements ExpertService {




    @Autowired
    private ExpertDao expertDao;


    @Override
    public boolean update(Expert expert) {
        return expertDao.updateExpert(expert) > 0;
    }

   /* @Override
    public boolean delete(Integer expertId) {
        return expertDao.deleteExpert(expertId) > 0;
    }*/

    @Override
    public boolean updateExpertPassword(User user) {
        return expertDao.updateExpertPassword(user) > 0;
    }

    @Override
    public boolean updateProject(Project project) {
        return expertDao.updateProject(project) > 0;
    }


    @Override
    public List<ProjectCategory> selectAllProjectCategory() {
        return expertDao.selectAllProjectCategory();
    }

    @Override
    public Expert getExpertById(Integer uid) {
        return expertDao.getExpertById(uid);
    }


    @Override
    public boolean removeByExpertId(Integer id) {
        return expertDao.deleteExpert(id)>0;
    }


}
