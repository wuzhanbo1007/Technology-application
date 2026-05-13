package com.groupsix.projectgroupsix.domain;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * @author Zhang Qi
 * @date 2022年11月23日9:42
 */
@Data
@ToString
@NoArgsConstructor  //无参构造
public class Expert
{
//    看这里

    private Integer expertId;  //专家表id
    private Integer uid;    //登录用户的id
    private String name;   //专家用户的姓名
    private String nation; //名称
    private String sex; //性别
    private String unitName; //所在单位名称
    private String title; //职称
    private String tel; //电话
    private String introduction; //研究介绍

}
