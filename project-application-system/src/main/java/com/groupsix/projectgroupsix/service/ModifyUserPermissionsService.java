package com.groupsix.projectgroupsix.service;

import org.springframework.stereotype.Service;

/**
 * @author Zhang
 * @date 2022年11月25日 9:51
 */

public interface ModifyUserPermissionsService {

    boolean ModifyRight(Integer gId,String username);

}
