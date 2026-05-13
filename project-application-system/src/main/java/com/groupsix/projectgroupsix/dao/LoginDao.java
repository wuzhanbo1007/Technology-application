package com.groupsix.projectgroupsix.dao;

import com.groupsix.projectgroupsix.domain.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @author Zhang
 * @date 2022年11月22日 20:43
 * 处理登录和登出业务的类
 */
@Mapper
public interface LoginDao {
    /**
     * 实现用户登录（单位用户 专家）
     * @param username 用户名
     * @param password 密码
     * @return
     */
    User login(@Param("username") String username,@Param("password") String password);
}