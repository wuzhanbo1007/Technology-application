package com.groupsix.projectgroupsix.dao;

import com.groupsix.projectgroupsix.domain.Expert;
import com.groupsix.projectgroupsix.domain.Unit;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author Zhang
 * @date 2022年11月29日 19:34
 */
@Mapper
public interface ExpertManagerDao {

    List<Expert> selectAllExpert();
    void deleteUnitByUnitId(Integer unitId);
    /**
     * 根据用户uId查询unitId
     * @param uId
     * @return
     */
    Integer selectUnitIdByUid(Integer uId);


    Unit getUnitById(Integer id);
}
