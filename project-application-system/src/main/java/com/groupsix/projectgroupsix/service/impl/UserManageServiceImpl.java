package com.groupsix.projectgroupsix.service.impl;

import com.groupsix.projectgroupsix.dao.UserManagerDao;
import com.groupsix.projectgroupsix.domain.User;
import com.groupsix.projectgroupsix.service.UserManageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserManageServiceImpl implements UserManageService {

    @Autowired
    UserManagerDao userManagerDao;

    @Override
    public boolean deleteUser(String username) {
        return userManagerDao.deleteUser(username);
    }

    /**
     * 管理员页面添加用户的Service层
     * @param username
     * @param gId
     * @return
     */
    @Override
    public boolean addUser(String username, Integer gId) {
        return userManagerDao.addUser(username, gId);
    }

    @Override
    public boolean removeUserById(Integer uid) {
       return userManagerDao.removeUserById(uid);
    }

    @Override
    public void deleteUgByGid(Integer gid) {
        userManagerDao.deleteUgByGid(gid);
    }

    @Override
    public List<User> showUsers()
    {

      return userManagerDao.showUsers();
    }

    @Override
    public User getUserById(Integer id) {
        return userManagerDao.getUserById(id);
    }
}
