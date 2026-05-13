<template>
<div class="main">
                 
<table width="100%" height="21"  border="0" align="center" cellpadding="0" cellspacing="0">
<tr>
<td width="15" height="15" align="left" valign="top"><div align="left"></div></td>
      <td width="385" align="left" valign="bottom" class="12">&nbsp;</td>
    </tr>
	<tr><td height="15" align="left" valign="top">&nbsp;</td>
      <td height="15" align="left" valign="top" class="12">
	  <table width="100%" height="15" border="0" cellpadding="0" cellspacing="0">
	  <tr><td height="20" align="center"><div class="right_proaducts">
        <!-- <div align="center" id="info">请填写申请项目信息</div> -->
      </div>
      <form action="unit_index.html" method="post" id="form" onsubmit="return checkProjectDeclare(this)">
                <table width="60%" border="0" cellpadding="0" cellspacing="1">
                  <input type="hidden"  name="categoryid" v-model="projectCategory.categoryId" />
                  <input type="hidden"  name="unitid" v-model="projectCategory.unitId"/>
                  <tbody>
                    <tr>
                      <td width="126" align="right"  >项目分类名称</td>
                      <td width="10" align="right"  >&nbsp;</td>
                      <td colspan="2"  ><div align="left">{{projectCategory.categoryName}}</div></td>
                    </tr>
                    <tr>
                      <td align="right"  >项目名称</td>
                      <td align="right"  >&nbsp;</td>
                      <td colspan="2"  ><div align="left">
                        <input id="projectname" name="projectname" v-model="project.projectName" />
                      </div></td>
                    </tr>
                    <tr>
                      <td align="right"  >申请单位</td>
                      <td align="right"  >&nbsp;</td>
                      <td colspan="2"  ><div align="left">
                        <input id="unitname2"  name="unitname2" v-model="project.unitName" />
                      </div></td>
                    </tr>
                    <tr>
                      <td align="right"  >申请人</td>
                      <td align="right"  >&nbsp;</td>
                      <td colspan="2"  ><div align="left">
                        <input id="applicant" name="applicant" v-model="project.applicant" />
                      </div></td>
                    </tr>
                    <tr>
                      <td align="right"  >职称</td>
                      <td align="right"  >&nbsp;</td>
                      <td colspan="2"  ><div align="left">
                        <input id="grade" name="grade" v-model="project.grade" />
                      </div></td>
                    </tr>
                    <tr>
                      <td align="right"  >学历</td>
                      <td align="right"  >&nbsp;</td>
                      <td colspan="2"  ><div align="left">
                        <input id="education" name="education" v-model="project.education"/>
                      </div></td>
                    </tr>
                    <tr>
                      <td align="right"  >申请时间</td>
                      <td align="right"  >&nbsp;</td>
                      <td colspan="2"  ><div align="left">
                        <input id="filldate" onfocus="setday(this)" name="fillDate" v-model="project.fillData"/>
                      </div></td>
                    </tr>
                    <tr>
                      <td align="right"  >项目现状</td>
                      <td align="right"  >&nbsp;</td>
                      <td colspan="2"  ><div align="left">
                        <input id="status" name="status" v-model="project.status"/>
                      </div></td>
                    </tr>
                    <tr>
                      <td align="right"  >项目前景</td>
                      <td align="right"  >&nbsp;</td>
                      <td colspan="2"  ><div align="left">
                        <input id="future" name="future" v-model="project.future" />
                      </div></td>
                    </tr>
                    <tr>
                      <td align="right"  >重难点分析</td>
                      <td align="right"  >&nbsp;</td>
                      <td colspan="2"  ><div align="left">
                        <input id="analysis" name="analysis" v-model="project.analysis" />
                      </div></td>
                    </tr>
                    <tr>
                      <td align="right"  >研究方法</td>
                      <td align="right"  >&nbsp;</td>
                      <td colspan="2"  ><div align="left">
                        <input id="way" name="way" v-model="project.way" />
                      </div></td>
                    </tr>
                    <tr>
                      <td align="right"  >预计研究成果</td>
                      <td align="right"  >&nbsp;</td>
                      <td colspan="2"  ><div align="left">
                        <input id="result" name="result" v-model="project.result" />
                      </div></td>
                    </tr>
                    <tr>
                      <td align="right"  >申请资金</td>
                      <td align="right"  >&nbsp;</td>
                      <td colspan="2"  ><div align="left">
                        <input id="capital" name="capital" v-model="project.capital"/>
                      </div></td>
                    </tr>
                    <tr>
                      <td colspan="2" align="right"  >&nbsp;</td>
                      <td width="70"  ><div align="left">
                        <button type="button" class="btn btn-primary" @click="save">申报</button>
                      </div></td>
                      <td width="239"  ><div align="left">
                         <button type="button" class="btn btn-secondary" @click="reload" style="margin-left:30px">取消</button>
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
  name: "ApplyProjectView",
  data(){
    return{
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
        projectCategory:{}
    }
  },
  methods:{
      logout(){
        sessionStorage.clear();
        // location.href = "../jieshao.html"
         this.$router.push("/LoginView/")
      },
      getUser(){
        this.user=JSON.parse(window.sessionStorage.getItem("user"));
      },
      getProjectCategory(){
        this.project.categoryId=(JSON.parse(window.sessionStorage.getItem("pc"))).categoryId;
      },
      getProjectCategory2(){
        this.projectCategory=JSON.parse(window.sessionStorage.getItem("pc"));
      },
      save(){
        axios.post("/units",this.project).then((resp) => {
          if(resp.data.data==true){
            // location.href="./showprojectCategorys.html"
             this.$router.push("/UnitView/showprojectcategorys")
            ElMessage({
                  message: '申报成功',
                  type: 'success',
              })
          }else ElMessage.error('申报失败')
        })
      },
      reload(){
        // location.reload();
        this.project = {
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

        }
      }
  },
  created(){
      this.getUser();
      this.getProjectCategory();
      this.getProjectCategory2();
  },
  mounted(){
  }
}
</script>

<style scoped>
.main{
  text-align: center;
}
.table{
   margin: auto;
}
</style>