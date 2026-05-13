package com.groupsix.projectgroupsix.vo;

import lombok.Data;

/**
 * @author 武展博
 * @date 2022年11月28日 20:16
 * 返给前端页面的数据对象
 */
@Data
public class ProjectVo {
    private Integer projectId;
    private String categoryName;
    private String projectName;
    private Integer isPass;
}
