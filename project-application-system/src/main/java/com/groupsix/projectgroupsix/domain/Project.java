package com.groupsix.projectgroupsix.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;


/**
 * @author zhangoheng
 * @date 2022/11/23 10:40
 * @desciption: project实体类
 */

@Data
@ToString
@NoArgsConstructor
public class Project {
   private Integer projectId;//项目id
   private Integer categoryId;//部门id
   private Integer unitId;//单位id
   private String applicant;//申请人
   private String grade;//职称
   private String education;//学历
   @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
   @DateTimeFormat(pattern="yyyy-MM-dd")
   private Date fillData;//填报日期
   private String status;//现状
   private String future;//应用前景
   private String analysis;//重难点分析
   private String way;//研究方法
   private String result;//预期研究成果
   private String projectName;//申请项目名称
   private String capital;//申请资金
   private String expertOpinion;//专家评审意见
   private String score;//专家评分
   private String isPass;//是否通过
   private String temp1;//预留字段1
   private String Attribute58;//预留字段2
   private String Attribute59;//预留字段3
   private String Attribute60;//预留字段4
}
