package com.groupsix.projectgroupsix.controller;

import com.groupsix.projectgroupsix.service.ModifyUserPermissionsService;
import com.groupsix.projectgroupsix.utils.Result;
import com.groupsix.projectgroupsix.vo.UserVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

/**
 * @author Housai
 * @date 2022年11月25日10:18
 */
@RestController
@RequestMapping("/modify")
public class ModifyPermissionsController {

    @Autowired
    private ModifyUserPermissionsService modifyUserPermissionsService;

    /**
     * 根据用户名，修改用户访问权限.
     * @param userVo
     * @return 结果集
     */
    @PutMapping
    public Result ModifyPermissions(@RequestBody UserVo userVo){
        boolean success = modifyUserPermissionsService.ModifyRight(userVo.getGId(), userVo.getUsername());

        if (success == true){
            return Result.ok("权限更新成功！",userVo);
        }else
        {
            return Result.error(500,"权限更新失败");
        }
    }
}
