package com.groupsix.projectgroupsix.service;

import com.groupsix.projectgroupsix.domain.Expert;
import com.groupsix.projectgroupsix.domain.Project;
import com.groupsix.projectgroupsix.domain.ProjectCategory;
import com.groupsix.projectgroupsix.domain.User;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * @author Zhang
 * @date 2022年11月24日 15:08
 */
@Transactional
public interface ExpertService {


    /**
     * @description: 专家修改
     * @param: expert 专家用户
     * @return: boolean
     * @author 王君浩
     * @date: 2022/11/24 19:24
     */
    public boolean update(Expert expert);

    /**
     * 修改专家用户密码
     * @param user 专家用户
     * @author 吴欣欣
     * @return
     */
    boolean updateExpertPassword(User user);

    /**
     * @description: 专家删除
     * @param: expertId 专家id
     * @return: boolean
     * @author 王君浩
     * @date: 2022/11/24 19:29
     */
   /* public boolean delete(Integer expertId);*/

    /**
     * @description: 专家项目更新
     * @param: project 项目
     * @return: boolean
     */
    public boolean updateProject(Project project);



    /**
     * 查询
     * @return
     */
    List<ProjectCategory> selectAllProjectCategory();


    Expert getExpertById(Integer uid);

    public boolean removeByExpertId(Integer id);

}
