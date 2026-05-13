package com.groupsix.projectgroupsix.domain;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * @author Housaisai
 * @date 2022年11月23日17:31
 */
@Data
@ToString
@NoArgsConstructor  //无参构造
public class Unit {
        private Integer unitId; //单位ID
        private Integer uId;//登录用户ID
        private String unitName;//单位名称
        private String address;//单位地址
        private String corporation;//单位法人
        private String investment;//单位资产
        private String type;//单位性质
        private String tel;//单位电话
        private String email;//单位邮箱
        private String fax;//单位传真
        private String zipCode;//单位邮编
        private String introduction;//单位介绍
        private String temp1;//预留字段1
        private String temp2;//预留字段2
        private String temp3;//预留字段3
        private String temp4;//预留字段4
}
