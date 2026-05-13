<template>
  <div>
    <table width="100%" border="0" cellpadding="0" cellspacing="1">
    <tbody>
    <tr>
      <td width="10%" align="center" valign="center" bgcolor="#fba661">编号</td>
      <td width="40%" align="center" valign="center" bgcolor="#fba661">项目名称</td>
      <td width="10%" align="center" valign="center" bgcolor="#fba661">申请人</td>
      <td width="20%" align="center" valign="center" bgcolor="#fba661">申报时间</td>
      <td width="10%" align="center" valign="center" bgcolor="#fba661">状态</td>
    </tr>
    <tr v-for="(project,i) in projects" :key="i">
      <td align="center" valign="center" bgcolor="#f3f3f3">{{project.projectId}}</td>
      <td align="center" valign="center" bgcolor="#f3f3f3">{{project.projectName}}</td>
      <td align="center" valign="center" bgcolor="#f3f3f3">{{project.applicant}}</td>
      <td align="center" valign="center" bgcolor="#f3f3f3">{{project.fillData}}</td>
      <td align="center" valign="center" bgcolor="#f3f3f3" v-if="project.expertOpinion==''"><a href="#" @click="sendProjectId(project)">待审批</a></td>
      <td align="center" valign="center" bgcolor="#f3f3f3" v-else>已审批</td>
    </tr>

    </tbody>
  </table>

<!--  <el-card class="good-container">
    <el-table>
     <el-table-column prop="projectId" label="编号"></el-table-column>
     <el-table-column prop="projectName" label="项目名称"></el-table-column>
     <el-table-column prop="applicant" label="申请人"></el-table-column>
     <el-table-column prop="fillData" label="申报时间"></el-table-column>
     <el-table-column prop="status" label="状态">
       <template #default="scope">
         <span style="color: green;" v-if="scope.row.expertOpinion == 0">
          <router-link to="/ExpertView/showproject">未审批</router-link></span>
         <span style="color: red;" v-else>已审批</span>
       </template>
     </el-table-column>
    </el-table>
  </el-card>-->
    </div>
</template>

<script>
import axios from '@/util/Sixaxios';

export default {
  name: "ShowProjectView.vue",
  data() {
    return {
      projects: [],
      user: {
        username: "",
        password: "",
        gid: "",
        uid: ""
      }
    }
  },
  mounted() {
    this.getByCid();
    this.getUser();
  },
  methods: {
    getUser() {
      this.user = JSON.parse(window.sessionStorage.getItem("user"));
    },
    getByCid() {
      //获取cid
      let cid = sessionStorage.getItem("cid");
      axios.get("/projects/getByCid/" + cid).then((res) => {
        this.projects = res.data.data;
      })
    },
    sendProjectId(project) {
      sessionStorage.setItem("projectId", project.projectId);
     // location.href = "./viewprojectinfo.html"
      this.$router.push({
        path: '/ExpertView/projectinfo'
      })
    }
  }
}
</script>



<style scoped>

</style>