package com.groupsix.projectgroupsix.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



/**
 * @author wuxinxin
 * @date 2022年11月23日11:20
 */
@Data
@NoArgsConstructor  //无参构造
@AllArgsConstructor //有参构造
public class User {
    private Integer uId;    //登录用户的id
    private Integer gId;    //人员分组id,权限标值
    private String username;//用户名
    private String password;//密码

}
