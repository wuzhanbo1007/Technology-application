package com.groupsix.projectgroupsix.service;

import com.groupsix.projectgroupsix.domain.User;

public interface LoginService {
    /**
     * 实现用户登录
     * @param username 用户名
     * @param password 密码
     * @return
     */
    User login(String username, String password);

}
