package com.groupsix.projectgroupsix.dao;

import com.groupsix.projectgroupsix.domain.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author Zhang
 * @date 2022年11月22日 20:45
 * 处理用户管理相关的类（用户的增加、删除、修改查询等）
 */
@Mapper
public interface UserManagerDao
{

    boolean deleteUser(@Param("username") String username);

    boolean addUser(@Param("username") String username,@Param("gId") Integer gId);

    boolean removeUserById(Integer uid);

    void deleteUgByGid(Integer gid);

    List<User> showUsers();

    User getUserById(Integer id);
}
