package com.groupsix.projectgroupsix.service.impl;


import com.groupsix.projectgroupsix.dao.LoginDao;
import com.groupsix.projectgroupsix.domain.User;
import com.groupsix.projectgroupsix.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Zhang
 * @date 2022年11月23日19:43
 */
@Service
public class LoginServiceImpl implements LoginService {

    @Autowired
    private LoginDao loginDao;  //自动装配
    /**
     * 实现用户登录功能
     * @param username
     * @param password
     */

    @Override
    public User login(String username, String password) {
        return loginDao.login(username,password);

    }
}
