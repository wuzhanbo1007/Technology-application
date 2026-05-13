package com.groupsix.projectgroupsix.controller;

import com.groupsix.projectgroupsix.domain.Expert;
import com.groupsix.projectgroupsix.domain.Project;
import com.groupsix.projectgroupsix.domain.Unit;
import com.groupsix.projectgroupsix.domain.User;
import com.groupsix.projectgroupsix.service.UnitService;
import com.groupsix.projectgroupsix.service.UserManageService;
import com.groupsix.projectgroupsix.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author 武展博
 * @date 2022年11月24日 15:22
 */
@RestController
@RequestMapping("/units")
public class UnitController {
    @Autowired
    private UnitService unitService;
    @Autowired
    private UserManageService userManageService;

    @GetMapping("/{uid}")
    public Result selectUnitInfo(@PathVariable Integer uid) {
        Unit unit = unitService.selectUnitInfo(uid);
        if (unit != null) {
            return Result.ok(unit);
        } else return Result.error("查询失败",null);
    }

    @PutMapping
    public Result updateUnitInfo(@RequestBody Unit unit) {
        boolean flag = unitService.updateUnitInfo(unit);
        if (flag){
            return Result.ok("单位用户信息修改成功!",true);
        }else return Result.error("单位用户信息修改失败!");
    }

    @PutMapping("/pwd")
    public Result updateUnitPassword(@RequestBody User user) {
        boolean flag = unitService.updateUnitPassword(user);
        if (flag){
            return Result.ok("密码修改成功!",true);
        }else return Result.error("密码修改失败了!");
    }


    @PostMapping
    public Result insertProject(@RequestBody Project project){
        Integer unitId = unitService.selectUnitId(project.getCategoryId());
        project.setUnitId(unitId);
        boolean flag = unitService.insertProject(project);
        if (flag){
            return Result.ok("申请成功",true);
        }else return Result.error("申请失败");
    }

    @RequestMapping("/categoryId")
    public Result selectUnitId(Integer categoryId) {
        Integer unitId = unitService.selectUnitId(categoryId);
        if (unitId != null) {
            return Result.ok(unitId);
        } else return Result.error("查询失败",null);
    }

}
