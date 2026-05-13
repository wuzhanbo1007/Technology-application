package com.groupsix.projectgroupsix.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author 王君浩
 * @version 1.0
 * @description:
 * @date 2022/11/23 10:19
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserAdmin {
    private Integer aId; // 人员分组id
    private Integer uId; // 登录用户id
    private String aName; // 用户名字
    private String deptName; // 管理部门
}
