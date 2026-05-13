package com.groupsix.projectgroupsix.controller;

import com.groupsix.projectgroupsix.domain.Project;
import com.groupsix.projectgroupsix.dto.ProjectDTO;
import com.groupsix.projectgroupsix.service.ProjectService;
import com.groupsix.projectgroupsix.service.UnitService;
import com.groupsix.projectgroupsix.utils.Result;
import com.groupsix.projectgroupsix.vo.ProjectUpdateVO;
import com.groupsix.projectgroupsix.vo.ProjectVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * @author 武展博
 * @date 2022年11月28日 20:47
 */
@RestController
@RequestMapping("/projects")
public class ProjectController {
    @Autowired
    private ProjectService projectService;

    @Autowired
    private UnitService unitService;

    /**
     * 单位用户信息条件查询
     * @param projectDTO 查询条件对象
     * @return
     */
    @PostMapping("/selectByConditions")
    public Result selectByConditions(@RequestBody ProjectDTO projectDTO) {
        Integer uId = projectDTO.getUId();
        Integer unitId = unitService.selectUnitIdByUid(uId);
        projectDTO.setUnitId(unitId);
        List<ProjectVo> projectVos = projectService.selectByConditions(projectDTO);
        if (projectVos.isEmpty()) {
            return Result.error("查询失败", null);
        } else return Result.ok(projectVos);
    }

    @GetMapping("/{projectId}")
    public Result selectByProjectId(@PathVariable Integer projectId) {
        Project project = projectService.selectByProjectId(projectId);
        if (project != null) {
            return Result.ok(project);
        } else return Result.error("查询失败",null);
    }

    @PutMapping
    public Result updateUnitInfo(@RequestBody ProjectUpdateVO projectUpdateVO) {
        boolean flag = projectService.updateProjectInfo(projectUpdateVO);
        if (flag){
            return Result.ok("信息修改成功!",true);
        }else return Result.error("修改失败!");
    }
    @GetMapping("/getByCid/{cid}")
    public Result getByCid(@PathVariable Integer cid){
        List<Project> project = projectService.getByCid(cid);
        if (project != null) {
            return Result.ok(project);
        } else return Result.error("查询失败",null);
    }
}
