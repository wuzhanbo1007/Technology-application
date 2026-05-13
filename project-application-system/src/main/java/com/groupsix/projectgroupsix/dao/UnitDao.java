package com.groupsix.projectgroupsix.dao;

import com.groupsix.projectgroupsix.domain.Project;
import com.groupsix.projectgroupsix.domain.Unit;
import com.groupsix.projectgroupsix.domain.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author 武展博
 * @date 2022年11月24日 15:06
 * 处理单位用户的逻辑功能，如数据回显,修改信息，修改密码等
 */
@Mapper
public interface UnitDao {
    /**
     * 根据uid查询单位用户的单位信息
     * @param uid 单位用户的uid
     * @return Unit
     */
    Unit selectUnitInfo(Integer uid);

    /**
     * 修改单位用户信息
     * @param unit 单位用户
     * @return int
     */
    int updateUnitInfo(Unit unit);

    /**
     * 修改单位用户密码
     * @param user 单位用户
     * @return
     */
    int updateUnitPassword(User user);

    /**
     *
     * @param project
     * @return
     */
    int  insertProject(Project project);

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
