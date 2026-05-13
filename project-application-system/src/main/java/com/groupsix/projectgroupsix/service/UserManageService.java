package com.groupsix.projectgroupsix.service;

import com.groupsix.projectgroupsix.domain.User;

import java.util.List;

public interface UserManageService {
    boolean deleteUser(String username);

    boolean addUser(String username,Integer gId);

    boolean removeUserById(Integer unid);

    void deleteUgByGid(Integer gid);

    List<User> showUsers();

    User getUserById(Integer id);
}
