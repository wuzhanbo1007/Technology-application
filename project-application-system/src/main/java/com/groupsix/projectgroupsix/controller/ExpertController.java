package com.groupsix.projectgroupsix.controller;

import com.groupsix.projectgroupsix.domain.*;
import com.groupsix.projectgroupsix.service.ExpertService;
import com.groupsix.projectgroupsix.service.UserManageService;
import com.groupsix.projectgroupsix.utils.Result;
import org.apache.ibatis.executor.ResultExtractor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author 王君浩
 * @version 1.0
 * @description: 专家信息修改 密码修改 项目审批 项目查询 遍历所有专家
 * @date 2022/11/24 19:55
 */
@RestController
@RequestMapping("/experts")
public class ExpertController {

    @Autowired
    private ExpertService expertService;
    @Autowired
    private UserManageService userManageService;

    /**
     * @description: 根据uid专家信息查询
     * @param: uid 用户id
     * @return: com.groupsix.projectgroupsix.utils.Result
     * @author 王君浩
     * @date: 2022/11/30 18:13
     */
    @GetMapping("/{uid}")
    public Result getExpertById(@PathVariable Integer uid){
        Expert expert = expertService.getExpertById(uid);
        if ( expert != null){
            return Result.ok(expert);
        } else{
            return Result.error("专家信息查询失败",null);
        }
    }

    /**
     * @param user
     * @return
     * @description: 修改密码
     * @author 吴欣欣
     */
    @PutMapping("/pwd")
    public Result updateExpertPassword(@RequestBody User user) {
        boolean flag = expertService.updateExpertPassword(user);
        if (flag) {
            return Result.ok("密码修改成功!", true);
        } else return Result.error("密码修改失败!");
    }

    /**
     * @description: 专家修改信息
     * @param: expert 专家用户
     * @return: com.groupsix.projectgroupsix.utils.Result
     */
    @PutMapping
    public Result update(@RequestBody Expert expert) {
        boolean flag = expertService.update(expert);
        if (flag) {
            return Result.ok("专家信息修改成功", expert);
        } else {
            return Result.error("专家信息修改失败");
        }
    }

    /**
     * @description: 专家用户删除
     * @param: id    专家id
     * @return: com.groupsix.projectgroupsix.utils.Result
     */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        //先得到uid
        Expert expert = expertService.getExpertById(id);
        Integer uid = expert.getUid();
        //删除expert表中数据
        boolean flag=expertService.removeByExpertId(id);
        //删除user表中数据
        userManageService.removeUserById(uid);
        if (flag) {
            return Result.ok("专家用户删除成功", true);
        } else {
            return Result.error("专家用户删除失败");
        }
    }

    @PutMapping("/project")
    public Result updateProject(@RequestBody Project project){
        project.setIsPass("1");
        boolean flag = expertService.updateProject(project);
        if (flag){
            return Result.ok("专家项目审批完成",true);
        } else{
            return Result.error("专家项目审批失败");
        }
    }

    @GetMapping
    public Result selectAllProjectCategory(){
        List<ProjectCategory> projectCategories = expertService.selectAllProjectCategory();
        if ( projectCategories != null){
            return Result.ok(projectCategories);
        } else{
            return Result.error("项目类别列表信息查询失败");
        }
    }
}