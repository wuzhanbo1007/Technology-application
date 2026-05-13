<template>
<div id="content2"><table width="100%" height="41"  border="0" align="center" cellpadding="0" cellspacing="0">
    <tr><td height="4" colspan="2" align="left" valign="bottom"></td>
    </tr><tr><td height="15" align="left" valign="top">&nbsp;</td>
      <td height="15" align="left" valign="top" class="12"><table width="100%" height="20" border="0" cellpadding="0" cellspacing="0"><tr><td height="20" align="center"><div class="right_proaducts">
      
      </div>
      
      <form action="#" method="post" id="form" onsubmit="return checkUnitInfromation(this)">
	
        <table width="60%" border="0" cellpadding="0" cellspacing="1">
                  <tbody>
                    <tr>
                      <td width="22%" bgcolor="#f3f3f3"><div align="right">项目名称</div></td>
                      <td width="2%" bgcolor="#f3f3f3">&nbsp;</td>
                      <td width="76%" bgcolor="#f3f3f3"><div align="left">
                          <input size="40" v-model="project.projectName" name="editProject.projectname" />
                      </div></td>
                    </tr>
                    <tr>
                      <td bgcolor="#f3f3f3"><div align="right">申请单位</div></td>
                      <td bgcolor="#f3f3f3">&nbsp;</td>
                      <td bgcolor="#f3f3f3"><div align="left">{{project.categoryId}} <font color="#FF0000">如需修改，请点击单位信息处更改</font></div></td>
                    </tr>
                    <tr>
                      <td bgcolor="#f3f3f3"><div align="right">申请人</div></td>
                      <td bgcolor="#f3f3f3">&nbsp;</td>
                      <td bgcolor="#f3f3f3"><div align="left">
                          <input size="40" v-model="project.applicant" name="editProject.applicant" />
                      </div></td>
                    </tr>
                    <tr>
                      <td bgcolor="#f3f3f3"><div align="right">职称</div></td>
                      <td bgcolor="#f3f3f3">&nbsp;</td>
                      <td bgcolor="#f3f3f3"><div align="left">
                          <input size="40" v-model="project.grade" name="editProject.grade" />
                      </div></td>
                    </tr>
                    <tr>
                      <td bgcolor="#f3f3f3"><div align="right">学历</div></td>
                      <td bgcolor="#f3f3f3">&nbsp;</td>
                      <td bgcolor="#f3f3f3"><div align="left">
                          <input size="40" v-model="project.education" name="editProject.education" />
                      </div></td>
                    </tr>
                    <tr>
                      <td bgcolor="#f3f3f3"><div align="right">填报时间</div></td>
                      <td bgcolor="#f3f3f3">&nbsp;</td>
                      <td bgcolor="#f3f3f3"><div align="left">{{project.fillData}} <font color="#FF0000">此项如需修改，请联系管理员</font></div></td>
                    </tr>
                    <tr>
                      <td bgcolor="#f3f3f3"><div align="right">项目现状</div></td>
                      <td bgcolor="#f3f3f3">&nbsp;</td>
                      <td bgcolor="#f3f3f3"><div align="left">
                          <input size="40" v-model="project.status" name="editProject.status" />
                      </div></td>
                    </tr>
                    <tr>
                      <td bgcolor="#f3f3f3"><div align="right">项目前景</div></td>
                      <td bgcolor="#f3f3f3">&nbsp;</td>
                      <td bgcolor="#f3f3f3"><div align="left">
                          <input size="40" v-model="project.future" name="editProject.future" />
                      </div></td>
                    </tr>
                    <tr>
                      <td bgcolor="#f3f3f3"><div align="right">重难点分析</div></td>
                      <td bgcolor="#f3f3f3">&nbsp;</td>
                      <td bgcolor="#f3f3f3"><div align="left">
                          <input size="40" v-model="project.analysis" name="editProject.analysis" />
                      </div></td>
                    </tr>
                    <tr>
                      <td bgcolor="#f3f3f3"><div align="right">研究方法</div></td>
                      <td bgcolor="#f3f3f3">&nbsp;</td>
                      <td bgcolor="#f3f3f3"><div align="left">
                          <input size="40" v-model="project.way" name="editProject.way" />
                      </div></td>
                    </tr>
                    <tr>
                      <td bgcolor="#f3f3f3"><div align="right">预计研究成果</div></td>
                      <td bgcolor="#f3f3f3">&nbsp;</td>
                      <td bgcolor="#f3f3f3"><div align="left">
                          <input size="40" v-model="project.result" name="editProject.result" />
                      </div></td>
                    </tr>
                    <tr>
                      <td bgcolor="#f3f3f3"><div align="right">申请资金</div></td>
                      <td bgcolor="#f3f3f3">&nbsp;</td>
                      <td bgcolor="#f3f3f3"><div align="left">
                          <input size="40" v-model="project.capital" name="editProject.capital" />
                      </div></td>
                    </tr>
                    <tr>
                      <td colspan="3" align="middle" bgcolor="#f3f3f3"><div align="center">
                          <el-button type="primary" size="mini" @click="updateProjectInfo">修改</el-button>
                      </div></td>
                    </tr>
                  </tbody>
                </table>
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
  name: "ProjectInfoView",
          data() {
            return {
                project: {
                    projectId:"",
                    categoryId:"",
                    unitId: "",
                    applicant: "",
                    grade: "",
                    education: "",
                    fillData: "",
                    status: "",
                    future: "",
                    analysis: "",
                    way: "",
                    result: "",
                    projectName: "",
                    capital: "",
                    expertOpinion: "",
                    // score: "0.00",
                    // isPass: "0",
                    // temp1: "",
                    // Attribute58: "",
                    // Attribute59: "",
                    // Attribute60: ""
                },
                user:{},
                projectId:""
            }
        },
        created(){
            this.getUser();
            this.getProjectId();
            this.getProject();
        },
        methods: {
            logout(){
                sessionStorage.clear();
                this.$router.push("/LoginView/")
            },
            getUser() {
                this.user = JSON.parse(window.sessionStorage.getItem("user"));
            },
            getProjectId() {
                this.project.projectId = window.sessionStorage.getItem("projectId");
            },
            getProject() {
                axios.get("/projects/" + this.project.projectId).then((resp) => {
                    this.project = resp.data.data
                })
            },
            updateProjectInfo(){
                axios.put("/projects", this.project).then((resp) => {
                    if (resp.data.code == 200) {
                        // location.href = "./viewprojectinfo.html"
                        this.$router.push("/UnitView/projectinfo")
                ElMessage({
                  message: '修改成功！',
                  type: 'success',
              })
              this.$router.push("/UnitView/highquery")
                    } else ElMessage.error('修改失败!')
                })
            }
        }
}
</script>

<style scoped>

</style>