package com.groupsix.projectgroupsix.controller;

import com.groupsix.projectgroupsix.domain.Unit;
import com.groupsix.projectgroupsix.service.UnitManagerService;
import com.groupsix.projectgroupsix.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author Zhang
 * @date 2022年12月02日11:28
 */
@RestController
@RequestMapping("/unitManager")
public class UnitManagerController {

    @Autowired
    private UnitManagerService unitManagerService;

    @GetMapping
    public Result getAllUnitUsers(){
        List<Unit> units = unitManagerService.selectAllUnitUsers();
        if (units!=null)
        {
            return Result.ok("查询成功!",units);
        }
        else {
            return Result.error("查询失败！");
        }
    }
}
