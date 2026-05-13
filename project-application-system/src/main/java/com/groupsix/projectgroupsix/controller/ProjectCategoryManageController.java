package com.groupsix.projectgroupsix.controller;

import com.groupsix.projectgroupsix.domain.ProjectCategory;
import com.groupsix.projectgroupsix.service.ExpertService;
import com.groupsix.projectgroupsix.service.ProjectCategoryManageService;
import com.groupsix.projectgroupsix.utils.Result;
import com.groupsix.projectgroupsix.vo.ProjectCategoryVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author 张琦
 * @date 2022年11月28日 20:26
 */
@RestController
@RequestMapping("/projectCategorys")
public class ProjectCategoryManageController {
    @Autowired
    private ProjectCategoryManageService projectCategoryManageService;
    @Autowired
    private ExpertService expertService;

    @GetMapping
    public Result selectUnitInfo() {
        List<ProjectCategory> projectCategories = projectCategoryManageService.getAll();
        if (projectCategories != null) {
            return Result.ok(projectCategories);
        } else return Result.error("查询失败",null);
    }
    /**
     * author :Housaisai
     * 根据用户名，修改项目.
     * @param projectCategoryVo
     * @return 结果集
     */
    @PutMapping
    public Result ModifyPermissions(@RequestBody ProjectCategoryVo projectCategoryVo){
        boolean success = projectCategoryManageService.modifyProjectCategory(projectCategoryVo.getCategoryId(), projectCategoryVo.getCategoryName());

        if (success == true){
            return Result.ok("权限更新成功！",projectCategoryVo);
        }else
        {
            return Result.error("权限更新失败");
        }
    }

    /**
     * author:Housaisai
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        //先得到expertId
        ProjectCategory projectCategory= projectCategoryManageService.getProjectById(id);
        Integer eid = projectCategory.getExpertId();
        //删除projectCategoy表中数据
        projectCategoryManageService.deleteProject(id);
        //删除expert表中数据
        expertService.removeByExpertId(eid);
            return Result.ok("专家用户删除成功", true);
    }

    @PostMapping
    public Result addProject(@RequestBody ProjectCategory projectCategory){
        boolean success = projectCategoryManageService.addProject(projectCategory);

        if (success == true)  //如果添加成功
        {
            return Result.ok("添加项目成功！",projectCategory);
        }
        else  //添加失败
        {
            return Result.error("添加项目失败！");
        }
    }

}
