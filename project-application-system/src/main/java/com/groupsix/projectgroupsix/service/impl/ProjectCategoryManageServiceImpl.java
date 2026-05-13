package com.groupsix.projectgroupsix.service.impl;

import com.groupsix.projectgroupsix.dao.ProjectCategoryManageDao;
import com.groupsix.projectgroupsix.domain.ProjectCategory;
import com.groupsix.projectgroupsix.service.ProjectCategoryManageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author 武展博
 * @date 2022年11月28日 20:26
 */
@Service
public class ProjectCategoryManageServiceImpl implements ProjectCategoryManageService {
    @Autowired
    private ProjectCategoryManageDao projectCategoryManageDao;

    @Override
    public List<ProjectCategory> getAll() {
        return projectCategoryManageDao.getAll();
    }

    @Override
    public void deleteProject(Integer id) {
        projectCategoryManageDao.deleteProject(id);
    }
    @Override
    public boolean modifyProjectCategory(Integer categoryId, String categoryName) {
        boolean success= projectCategoryManageDao.modifyProjectCategory(categoryId,categoryName);
        if (success == true) return true;
        else  return  false;
    }

    @Override
    public ProjectCategory getProjectById(Integer id) {
        return projectCategoryManageDao.getProjectById(id);
    }

    @Override
    public boolean addProject(ProjectCategory projectCategory) {
        return projectCategoryManageDao.addProject(projectCategory);
    }
}
