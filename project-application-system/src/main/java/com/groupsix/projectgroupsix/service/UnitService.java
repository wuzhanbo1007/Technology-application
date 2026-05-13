package com.groupsix.projectgroupsix.service;

import com.groupsix.projectgroupsix.domain.Project;
import com.groupsix.projectgroupsix.domain.Unit;
import com.groupsix.projectgroupsix.domain.User;

public interface UnitService {
    /**
     * 根据单位用户uid查询单位信息
     * @param uid
     * @return
     */
    Unit selectUnitInfo(Integer uid);

    /**
     * 修改单位用户信息
     * @param unit 单位用户
     * @return
     */
    boolean updateUnitInfo(Unit unit);

    /**
     * 修改单位用户密码
     * @param user 单位用户
     * @return
     */
    boolean updateUnitPassword(User user);

    /**
     * 项目申报
     * @param project
     * @return
     */
    boolean insertProject(Project project);

    /**
     * 根据用户categoryId查询unitId
     * @param categoryId
     * @return
     */
    Integer selectUnitId(Integer categoryId);

    /**
     * 根据用户uId查询unitId
     * @param uId
     * @return
     */
    Integer selectUnitIdByUid(Integer uId);


    Unit getUnitById(Integer id);
}
