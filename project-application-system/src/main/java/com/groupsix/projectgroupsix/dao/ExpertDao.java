package com.groupsix.projectgroupsix.dao;

import com.groupsix.projectgroupsix.domain.*;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @description: 专家的修改和删除
 * @author 王君浩
 * @date: 2022/11/24 19:37
 */
@Mapper
public interface ExpertDao {


    /**
     * @description:  专家修改
     * @param: expert 专家用户
     * @return: int   修改行数
     */
    public int updateExpert(Expert expert);

    /**
     * 修改密码
     * @param user
     * @return
     */
    public int updateExpertPassword(User user);

    /**
     * @description:    专家删除
     * @param: expertId 专家id
     * @return: int     删除行数
     */
    public int deleteExpert(Integer expertId);

    /** 
     * @description: 专家项目审批
     * @param: project 项目
     * @return: int 修改行数
     */ 
    public int updateProject(Project project);

    /**
     * 查询
     * @return
     */
    public List<ProjectCategory> selectAllProjectCategory();

     /**
     * @description: 专家项目信息查询
     * @param: projectId 项目id
     */

    public Expert getExpertById(Integer uid);

}
