package com.groupsix.projectgroupsix.controller;

import com.groupsix.projectgroupsix.domain.Expert;
import com.groupsix.projectgroupsix.domain.Unit;
import com.groupsix.projectgroupsix.service.ExpertManageService;
import com.groupsix.projectgroupsix.service.UserManageService;
import com.groupsix.projectgroupsix.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Zhang
 * @date 2022年11月29日19:55
 */
@RestController
@RequestMapping("/expertManage")
public class ExpertManageController {

    @Autowired
    private ExpertManageService expertManageService;
    @Autowired
    private UserManageService userManageService;


    @GetMapping
    public Result getAllExperts(){
        List<Expert> experts = expertManageService.selectAllExperts();
        if (experts !=null)
        {
            return Result.ok("查询成功！",experts);
        }
        else
        {
            return Result.error("查询失败！");
        }
    }
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        //先得到uid
        Unit unit = expertManageService.getUnitById(id);
        Integer uid = unit.getUId();
        //删除unit表中数据
        expertManageService.deleteUnitByUnitId(id);
        //删除user表中数据
        userManageService.removeUserById(uid);
        return Result.ok("专家用户删除成功", true);
    }
}
