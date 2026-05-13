package com.groupsix.projectgroupsix.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * @author 武展博
 * @date 2022年11月28日 20:17
 */
@Data
public class ProjectDTO {
    private Integer uId;    //登录用户的id
    private Integer gId;    //人员分组id,权限标值
    private String username;//用户名
    private String password;//密码
    private Integer unitId;
    private String projectName;
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    private Date repStarTime;
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    private Date repStopTime;
    private String capital;
}
