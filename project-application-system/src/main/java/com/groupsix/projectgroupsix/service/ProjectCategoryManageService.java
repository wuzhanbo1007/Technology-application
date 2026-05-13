package com.groupsix.projectgroupsix.service;

import com.groupsix.projectgroupsix.domain.ProjectCategory;

import java.util.List;

public interface ProjectCategoryManageService {
    /**
     * 单位用户查询所有项目类别信息
     * @return
     */
    List<ProjectCategory> getAll();
    void deleteProject(Integer id);
    boolean modifyProjectCategory (Integer categoryId, String categoryName);

    ProjectCategory getProjectById(Integer id);

    /**
     * 添加新项目
     * @param projectCategory
     * @return
     */
    boolean addProject(ProjectCategory projectCategory);
}
