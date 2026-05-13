<template>
  <div id="content2">
    <table
      width="100%"
      height="41"
      border="0"
      align="center"
      cellpadding="0"
      cellspacing="0"
    >
      <tr>
        <td width="15" height="18" align="left" valign="top">
          <div align="left"></div>
        </td>
        <td width="385" align="left" valign="bottom" class="12">&nbsp;</td>
      </tr>
      <tr>
        <td height="4" colspan="2" align="left" valign="bottom"></td>
      </tr>
      <tr>
        <td height="15" align="left" valign="top">&nbsp;</td>
        <td height="15" align="left" valign="top" class="12">
          <table
            width="100%"
            height="20"
            border="0"
            cellpadding="0"
            cellspacing="0"
          >
            <tr>
              <td height="20" align="center">
                <div class="right_proaducts">
                  <!-- <div align="left">我的位置&gt;&gt;科技项目申报&gt;项目详细信息</div> -->
                </div>
                <form action="" method="post" id="form">
                  <table width="50%" border="0" cellpadding="0" cellspacing="1">
                    <input type="hidden" value="6" name="projectId" />
                    <input type="hidden" value="4" name="categoryid" />
                    <tbody>
                      <tr>
                        <td width="21%" bgcolor="#f3f3f3">
                          <div align="right">项目名称</div>
                        </td>
                        <td width="2%" bgcolor="#f3f3f3">&nbsp;</td>
                        <td width="77%" bgcolor="#f3f3f3">
                          <div align="left">{{project.projectName}}</div>
                        </td>
                      </tr>
                      <tr>
                        <td bgcolor="#f3f3f3">
                          <div align="right">申请单位</div>
                        </td>
                        <td bgcolor="#f3f3f3">&nbsp;</td>
                        <td bgcolor="#f3f3f3">
                          <div align="left">{{project.categoryId}}</div>
                        </td>
                      </tr>
                      <tr>
                        <td bgcolor="#f3f3f3">
                          <div align="right">申请人</div>
                        </td>
                        <td bgcolor="#f3f3f3">&nbsp;</td>
                        <td bgcolor="#f3f3f3"><div align="left">{{project.applicant}}</div></td>
                      </tr>
                      <tr>
                        <td bgcolor="#f3f3f3"><div align="right">职称</div></td>
                        <td bgcolor="#f3f3f3">&nbsp;</td>
                        <td bgcolor="#f3f3f3"><div align="left">{{project.grade}}</div></td>
                      </tr>
                      <tr>
                        <td bgcolor="#f3f3f3"><div align="right">学历</div></td>
                        <td bgcolor="#f3f3f3">&nbsp;</td>
                        <td bgcolor="#f3f3f3"><div align="left">{{project.education}}</div></td>
                      </tr>
                      <tr>
                        <td bgcolor="#f3f3f3">
                          <div align="right">填报时间</div>
                        </td>
                        <td bgcolor="#f3f3f3">&nbsp;</td>
                        <td bgcolor="#f3f3f3">
                          <div align="left">{{project.fillData}}</div>
                        </td>
                      </tr>
                      <tr>
                        <td bgcolor="#f3f3f3">
                          <div align="right">项目现状</div>
                        </td>
                        <td bgcolor="#f3f3f3">&nbsp;</td>
                        <td bgcolor="#f3f3f3"><div align="left">{{project.status}}</div></td>
                      </tr>
                      <tr>
                        <td bgcolor="#f3f3f3">
                          <div align="right">项目前景</div>
                        </td>
                        <td bgcolor="#f3f3f3">&nbsp;</td>
                        <td bgcolor="#f3f3f3"><div align="left">{{project.future}}</div></td>
                      </tr>
                      <tr>
                        <td bgcolor="#f3f3f3">
                          <div align="right">重难点分析</div>
                        </td>
                        <td bgcolor="#f3f3f3">&nbsp;</td>
                        <td bgcolor="#f3f3f3"><div align="left">{{project.analysis}}</div></td>
                      </tr>
                      <tr>
                        <td bgcolor="#f3f3f3">
                          <div align="right">研究方法</div>
                        </td>
                        <td bgcolor="#f3f3f3">&nbsp;</td>
                        <td bgcolor="#f3f3f3">
                          <div align="left">{{project.way}}</div>
                        </td>
                      </tr>
                      <tr>
                        <td bgcolor="#f3f3f3">
                          <div align="right">预计研究成果</div>
                        </td>
                        <td bgcolor="#f3f3f3">&nbsp;</td>
                        <td bgcolor="#f3f3f3">
                          <div align="left">{{project.result}}</div>
                        </td>
                      </tr>
                      <tr>
                        <td bgcolor="#f3f3f3">
                          <div align="right">申请资金</div>
                        </td>
                        <td bgcolor="#f3f3f3">&nbsp;</td>
                        <td bgcolor="#f3f3f3"><div align="left">{{project.capital}}</div></td>
                      </tr>
                      <tr>
                        <td bgcolor="#f3f3f3">
                          <div align="right">专家评审意见</div>
                        </td>
                        <td bgcolor="#f3f3f3">&nbsp;</td>
                        <td bgcolor="#f3f3f3">{{project.expertOpinion}}</td>
                      </tr>
                      <tr>
                        <td bgcolor="#f3f3f3">
                          <div align="right">专家评分</div>
                        </td>
                        <td bgcolor="#f3f3f3">&nbsp;</td>
                        <td bgcolor="#f3f3f3">{{project.score}}</td>
                      </tr>
                    </tbody>
                  </table>
                  <div></div>
                </form>
              </td>
            </tr>
          </table>
          <br />
          <div class="table_wz"></div>
        </td>
      </tr>
    </table>
  </div>
</template>

<script>
import axios from '@/util/Sixaxios';
export default {
  name: "ProjectInfo1View",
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
          score: "0.00",
          isPass: "0",
          temp1: "",
          Attribute58: "",
          Attribute59: "",
          Attribute60: ""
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
      getUser() {
        this.user = JSON.parse(window.sessionStorage.getItem("user"));
      },
      getProjectId() {
        this.projectId = window.sessionStorage.getItem("projectId");
      },
      getProject() {
        axios.get("/projects/" + this.projectId).then((resp) => {
          this.project = resp.data.data
        })
      },
      logout(){
        sessionStorage.clear();
        this.$router.push("/LoginView/")
      }
    }
};
</script>

<style scoped>
</style>