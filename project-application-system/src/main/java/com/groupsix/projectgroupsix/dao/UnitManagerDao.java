package com.groupsix.projectgroupsix.dao;

import com.groupsix.projectgroupsix.domain.Unit;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author Zhang
 * @date 2022年12月02日 11:20
 */
@Mapper
public interface UnitManagerDao {

    List<Unit> selectAllUnitUsers();
}
