package com.groupsix.projectgroupsix.controller;

import com.groupsix.projectgroupsix.domain.User;
import com.groupsix.projectgroupsix.service.LoginService;
import com.groupsix.projectgroupsix.utils.Result;
import com.groupsix.projectgroupsix.vo.LoginVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@RestController
@RequestMapping("/user")
public class LoginController {
    @Autowired
    private HttpSession session;

    @Autowired
    private LoginService loginService;

    @GetMapping
    public Result login(LoginVo loginVo){
        User user = loginService.login(loginVo.getUsername(), loginVo.getPassword());
        if (user != null)
        {
            session.setAttribute("user", user);
        }
        return Result.ok(user);
    }

    @GetMapping("/getSession")
    public Result getSession(){
        //.获取数据
        User user = (User)session.getAttribute("user");
        return Result.ok(user);
    }
}
