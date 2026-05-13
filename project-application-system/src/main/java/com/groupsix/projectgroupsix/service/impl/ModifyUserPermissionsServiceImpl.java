package com.groupsix.projectgroupsix.service.impl;

import com.groupsix.projectgroupsix.dao.ModifyUserPermissionsDao;
import com.groupsix.projectgroupsix.service.ModifyUserPermissionsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author Zhang
 * @date 2022年11月25日10:06
 */
@Service
public class ModifyUserPermissionsServiceImpl implements ModifyUserPermissionsService {

    @Autowired
    private ModifyUserPermissionsDao modifyUserPermissionsDao;

    /**
     * 修改登录用户的权限
     * @param gId
     * @param username
     */
    @Override
    public boolean ModifyRight(Integer gId, String username)
    {
        // 调用Dao层接口
        Boolean success = modifyUserPermissionsDao.addAdministrator(gId, username);
        if (success == true) return true;
        else  return  false;
    }
}
