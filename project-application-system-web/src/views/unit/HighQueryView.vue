<template>
<div id="content2">
  <table width="100%" height="41"  border="0" align="center" cellpadding="0" cellspacing="0"><tr><td width="15" height="18" align="left" valign="top"><div align="left"></div></td>
      <td width="385" align="left" valign="bottom" class="12">&nbsp;</td>
    </tr><tr><td height="4" colspan="2" align="left" valign="bottom"></td>
    </tr><tr><td height="15" align="left" valign="top">&nbsp;</td>
      <td height="15" align="left" valign="top" class="12"><table width="100%" height="20" border="0" cellpadding="0" cellspacing="0"><tr><td height="20" align="center"><div class="right_proaducts">
      </div>
      
      <form action="../unit/highquery1.html" method="post" id="form">
               
		      <div align="center">
		         <table width="60%" border="0" cellpadding="0" cellspacing="1" >
		           <tbody>
		         <tr>
		          <td align="center" width="20%" valign="middle">项目内容:</td>
		          <td  align="left" width="80%"><input type="text" name="sercontext" size="30" v-model="projectDTO.projectName" ></td>
		          </tr>
		         <tr><td align="center">开始日期</td>
		         <td align="left"><input  type="text" name="startDate" id="temp2" v-model="projectDTO.repStarTime" /></td></tr>
		          <tr><td align="center">结束日期</td>
		          <td align="left"><input  type="text" name="endDate" id="temp3" v-model="projectDTO.repStopTime" /></td></tr>
		         <tr><td align="center">申请资金</td>
		          <td align="left"><input type="text" name="money" size="30" v-model="projectDTO.capital" ></td></tr>
		         <tr><td colspan="2" align="center"><button type="button" class="btn btn-primary" @click="simpleSearch" style="margin-right:30px" >高级查询</button></td></tr>
		         </tbody>
		         </table> 
	          </div>
          <!-- <table width="100%" border="0" cellpadding="0" cellspacing="1">
              <tbody>
              <tr>
                  <td align="center" bgcolor="#fba661">主项目</td>
                  <td align="center" bgcolor="#fba661">分项目</td>
                  <td width="208" align="center" bgcolor="#fba661">操作</td>
              </tr>

              <tr v-for="(projectVOs,index) in projectVO" :key="index">
                  <td width="150" align="center" bgcolor="#f3f3f3">{{projectVOs.categoryName}}</td>
                  <td width="342" align="center" bgcolor="#f3f3f3"><a @click="setProjectId(projectVOs)" href="#">{{projectVOs.projectName}}</a></td>
                  <td align="center" bgcolor="#f3f3f3" v-if="projectVOs.isPass==0"><a @click="setProjectIdForUpdate(projectVOs)" href="#">没有评审</a></td>
                  <td align="center" bgcolor="#f3f3f3" v-if="projectVOs.isPass==1">专家已评审，不能修改</td>
              </tr>
              </tbody>
          </table> -->

  <el-table :data="projectVO" stripe style="width: 100%" empty-text="没有数据,请点击按钮查询~~~">
    <el-table-column prop="categoryName" label="主项目" width="500" />
    <el-table-column prop="projectName" label="分项目" width="500">
              <template v-slot="scope">
            <el-link type="primary" @click="setProjectId(scope.row.projectId)" >{{scope.row.projectName}}</el-link>
      </template>
    </el-table-column>
    <el-table-column prop="isPass" label="操作" >
        <template v-slot="scope">
        <el-link type="primary" v-if="scope.row.isPass==0" @click="setProjectIdForUpdate(scope.row.projectId)" >没有评审</el-link>
        <el-link type="primary" v-if="scope.row.isPass==1" >专家已评审，不能修改</el-link>
        </template>
    </el-table-column>
  </el-table>

                <div></div>
      </form></td>
        </tr></table>
        <br/><div class="table_wz"></div></td>
    </tr></table>
</div>
</template>

<script>
import { ElMessage } from 'element-plus'
import axios from '@/util/Sixaxios';
export default {
  name: "HighQueryView",
  data() {
            return {
                projectVO:[],
                user:{},
                projectCategory:{},
                projectDTO:{
                    uId:"",
                    gId:"",
                    username:"",
                    password:"",
                    unitId:"",
                    projectName:"",
                    repStarTime:"",
                    repStopTime:"",
                    capital:""
                }
            }
        },
        created(){
            this.getUser();
        },
        mounted(){
            this.getProjectCategory();
        },
        methods:{
            getUser(){
                this.projectDTO=JSON.parse(window.sessionStorage.getItem("user"));
            },
            getProjectCategory(){
                this.projectCategory=JSON.parse(window.sessionStorage.getItem("pc"));
            },
            simpleSearch(){
                axios.post("/projects/selectByConditions",this.projectDTO).then((resp) => {
                    // this.projectVO = resp.data.data
                    if (resp.data.data != null){
                        ElMessage({
                            message: '查询成功！',
                            type: 'success',
                         })
                        this.projectVO = resp.data.data
                    }else{
                        ElMessage.error('没有该内容的项目!')
                        this.projectVO = resp.data.data
                        // location.href = "./simpleSearch.html";
                        // this.$router.push("/UnitView/simplesearch")
                    }
                })
            },
            // setProjectId(projectVOs){
            //     sessionStorage.setItem("projectId", projectVOs.projectId);
            //     // location.href = "./viewprojectinfo1.html";
            //     this.$router.push("/UnitView/projectinfo1")
            // },
            // setProjectIdForUpdate(projectVOs){
            //     sessionStorage.setItem("projectId", projectVOs.projectId);
            //     // location.href = "./viewprojectinfo.html";
            //     this.$router.push("/UnitView/projectinfo")
            // },
            setProjectId(projectId){
                sessionStorage.setItem("projectId", projectId);
                // location.href = "./viewprojectinfo1.html";
                this.$router.push("/UnitView/projectinfo1")
            },
            setProjectIdForUpdate(projectId){
                sessionStorage.setItem("projectId", projectId);
                // location.href = "./viewprojectinfo.html";
                this.$router.push("/UnitView/projectinfo")
            },
            logout(){
                sessionStorage.clear();
                this.$router.push("/LoginView/")
            }
        }
}
</script>

<style scoped>

</style>