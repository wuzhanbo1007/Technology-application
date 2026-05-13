<template>
<div id="content2"><table width="100%" height="41"  border="0" align="center" cellpadding="0" cellspacing="0"><tr><td width="15" height="18" align="left" valign="top"><div align="left"></div></td>
      <td width="385" align="left" valign="bottom" class="12">&nbsp;</td>
    </tr><tr><td height="4" colspan="2" align="left" valign="bottom"></td>
    </tr><tr><td height="15" align="left" valign="top">&nbsp;</td>
      <td height="15" align="left" valign="top" class="12"><table width="100%" height="20" border="0" cellpadding="0" cellspacing="0"><tr><td height="20" align="center"><div class="right_proaducts">
      </div>
      <form action="../unit/simpleSearch1.html" method="post" id="form">
                <table width="100%" height="50" border="0" cellpadding="0" cellspacing="1" >
                  <tbody>
                    <tr>
                    <td valign="center" align="left" width="20%"><div align="right">项目内容:</div></td>
                      <td width="40%"><input size="40" name="sercontext" v-model="projectDTO.projectName" />
                     </td>
                        <!-- <el-input placeholder="请输入内容" style></el-input> -->
                      <td width="40%"><div align="left">
                        <button type="button" class="btn btn-primary" @click="simpleSearch" style="margin-right:30px" >查询</button>
                        <!-- <button type="button" class="btn btn-primary" style="margin-left:30px" >高级查询</button> -->
                        <router-link to="/UnitView/highquery">高级查询</router-link> 
                      </div></td>
                    </tr>
                  </tbody>
                </table>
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
  name: "SimpleSearchView",
  data(){
            return {
                projectVO: [],
                //user: {},
                projectCategory: {},
                projectDTO: {
                    uId:"",
                    gId:"",
                    username:"",
                    password:"",
                    unitId: "",
                    projectName: "",
                    repStarTime: "",
                    repStopTime: "",
                    capital: ""
                }
            }
  },
        created() {
            this.getUser();
        },
        mounted() {
            this.getProjectCategory();
        },
        methods: {
            getUser() {
                this.projectDTO = JSON.parse(window.sessionStorage.getItem("user"));
            },
            getProjectCategory() {
                this.projectCategory = JSON.parse(window.sessionStorage.getItem("pc"));
            },
            simpleSearch() {
                axios.post("/projects/selectByConditions", this.projectDTO).then((resp) => {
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
            // jump() {
            //     location.href = "./highquery1.html";
            // },
            // setProjectId(projectVOs){
            //     sessionStorage.setItem("projectId", projectVOs.projectId);
            //     // location.href = "./viewprojectinfo1.html";
            //     this.$router.push("/UnitView/projectinfo1")
            // },
            setProjectId(projectId){
                sessionStorage.setItem("projectId", projectId);
                // location.href = "./viewprojectinfo1.html";
                this.$router.push("/UnitView/projectinfo1")
            },
            // setProjectIdForUpdate(projectVOs){
            //     sessionStorage.setItem("projectId", projectVOs.projectId);
            //     // location.href = "./viewprojectinfo.html";
            //     this.$router.push("/UnitView/projectinfo")
            // },
            setProjectIdForUpdate(projectId){
                sessionStorage.setItem("projectId", projectId);
                // location.href = "./viewprojectinfo.html";
                this.$router.push("/UnitView/projectinfo")
            },
            logout(){
                sessionStorage.clear();
                // location.href = "../jieshao.html"
                this.$router.push("/LoginView/")
            }
  }
}
</script>

<style scoped>

</style>