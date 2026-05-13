package com.groupsix.projectgroupsix.service.impl;

import com.groupsix.projectgroupsix.dao.ProjectDao;
import com.groupsix.projectgroupsix.domain.Project;
import com.groupsix.projectgroupsix.dto.ProjectDTO;
import com.groupsix.projectgroupsix.service.ProjectService;
import com.groupsix.projectgroupsix.vo.ProjectUpdateVO;
import com.groupsix.projectgroupsix.vo.ProjectVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author 武展博
 * @date 2022年11月28日 20:46
 */
@Service
public class ProjectServiceImpl implements ProjectService {
    @Autowired
    private ProjectDao projectDao;

    @Override
    public List<ProjectVo> selectByConditions(ProjectDTO projectDTO) {
        return projectDao.selectByConditions(projectDTO);
    }

    @Override
    public Project selectByProjectId(Integer projectId) {
        return projectDao.selectByProjectId(projectId);
    }

    @Override
    public boolean updateProjectInfo(ProjectUpdateVO projectUpdateVO) {
        return projectDao.updateProjectInfo(projectUpdateVO) > 0;
    }
    @Override
    public List<Project> getByCid(Integer cid) {
        return projectDao.getByCid(cid);
    }
}
