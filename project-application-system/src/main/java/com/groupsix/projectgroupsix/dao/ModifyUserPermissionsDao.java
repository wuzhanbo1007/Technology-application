package com.groupsix.projectgroupsix.dao;

import com.groupsix.projectgroupsix.domain.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @author Zhang
 * @date 2022年11月25日 9:32
 * 修改用户的权限
 */
@Mapper
public interface ModifyUserPermissionsDao {

    Boolean addAdministrator(@Param("gId") Integer gId,@Param("username") String username);
}
