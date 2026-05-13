package com.groupsix.projectgroupsix.service;

import com.groupsix.projectgroupsix.domain.Expert;
import com.groupsix.projectgroupsix.domain.Unit;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Zhang
 * @date 2022年11月29日 19:53
 */

@Service
public interface ExpertManageService {

    List<Expert> selectAllExperts();

    void deleteUnitByUnitId(Integer unitId);
    /**
     * 根据用户uId查询unitId
     * @param uId
     * @return
     */
    Integer selectUnitIdByUid(Integer uId);


    Unit getUnitById(Integer id);
}
