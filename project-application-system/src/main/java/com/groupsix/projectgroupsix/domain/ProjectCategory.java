package com.groupsix.projectgroupsix.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * @author liusiyu
 * @date 2022年11月23日17：02
 */
@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class ProjectCategory
{
    private Integer categoryId;      //项目类别的id
    private Integer expertId;        //专家的id
    private String categoryName;     //项目类别的名称
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    private Date repStarTime;        //项目申报开始时间
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    private Date repStopTime;        //项目申报结束时间
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    private Date expStartTime;       //专家审批开始时间
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    private Date expStopTime;        //专家审批结束时间
}
