package com.groupsix.projectgroupsix.vo;

import lombok.*;

import java.util.Date;

/**
 * @author liusiyu
 * @date 2022年11月23日17：02
 */
@Data
@Getter
@Setter
public class ProjectCategoryVo
{
    private Integer categoryId;      //项目类别的id
    private String categoryName;     //项目类别的名称

    public ProjectCategoryVo(Integer categoryId, String categoryName) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
    }

    public ProjectCategoryVo() {
    }
}
