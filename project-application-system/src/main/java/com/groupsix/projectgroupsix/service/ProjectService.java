package com.groupsix.projectgroupsix.service;

import com.groupsix.projectgroupsix.domain.Project;
import com.groupsix.projectgroupsix.dto.ProjectDTO;
import com.groupsix.projectgroupsix.vo.ProjectUpdateVO;
import com.groupsix.projectgroupsix.vo.ProjectVo;

import java.util.List;

public interface ProjectService {
    /**
     * 单位用户信息条件查询
     * @param projectDTO
     * @return
     */
    List<ProjectVo> selectByConditions(ProjectDTO projectDTO);

    /**
     * 根据项目projectId查询项目信息
     * @param projectId 项目id
     * @return
     */
    Project selectByProjectId(Integer projectId);

    /**
     * 单位用户信息查询之后,修改项目信息
     * @param projectUpdateVO project更新视图类
     * @return
     */
    boolean updateProjectInfo(ProjectUpdateVO projectUpdateVO);

    List<Project> getByCid(Integer cid);
}
