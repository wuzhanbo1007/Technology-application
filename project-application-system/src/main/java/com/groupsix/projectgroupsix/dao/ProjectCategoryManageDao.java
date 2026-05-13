package com.groupsix.projectgroupsix.dao;

import com.alibaba.druid.sql.ast.SQLCurrentTimeExpr;
import com.groupsix.projectgroupsix.domain.ProjectCategory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ProjectCategoryManageDao {
    /**
     * 单位用户查询所有项目类别信息
     * @return
     */
    List<ProjectCategory> getAll();

    boolean modifyProjectCategory (@Param("categoryId") Integer categoryId, @Param("categoryName") String categoryName);

    void deleteProject(Integer id);

    ProjectCategory getProjectById(Integer id);

    /**
     * 添加一条项目
     * @param project
     * @return
     */
    boolean addProject(@Param("project") ProjectCategory project);

}
