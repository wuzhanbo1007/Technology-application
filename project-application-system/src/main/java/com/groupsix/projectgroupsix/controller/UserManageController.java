package com.groupsix.projectgroupsix.controller;

import com.groupsix.projectgroupsix.domain.User;
import com.groupsix.projectgroupsix.service.UserManageService;
import com.groupsix.projectgroupsix.utils.Result;
import com.groupsix.projectgroupsix.vo.UserVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/userManage")
public class UserManageController {

    @Autowired
    private UserManageService userManageService;

    @DeleteMapping
    @RequestMapping("/{id}")
    public Result deleteUser(@PathVariable Integer id){
        User user=userManageService.getUserById(id);
        boolean success = userManageService.removeUserById(id);
        Integer gid = user.getGId();
        userManageService.deleteUgByGid(gid);
        if (success)
        {
            return Result.ok("用户删除成功",id);
        }else  return Result.error(500,"删除失败");
    }


    // 为了前端，改成post请求方式
    @PutMapping
    public Result addUser(@RequestBody UserVo userVo){
        boolean success = userManageService.addUser(userVo.getUsername(), userVo.getGId());
        if (success)
        {
            return Result.ok("新增用户成功！",userVo);
        }
        else {
            return Result.error("新增用户失败！");
        }
    }
    @GetMapping
    public Result getAllUsers()
    {
        List<User> users = userManageService.showUsers();
        if (users != null)
        {
            return Result.ok("查询所有登录用户成功！",users);
        }
        else{
            return Result.error("查询所有登录用户失败！");
        }
    }

}