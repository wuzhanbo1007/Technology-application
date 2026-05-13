<template>
  <div style="text-align: center;">
    <table width="100%" border="0" cellpadding="0" cellspacing="1">
      <tbody>
      <tr>
        <td width="10%" align="center" valign="center" bgcolor="#fba661">编号ID</td>
        <td width="40%" align="center" valign="center" bgcolor="#fba661">分类名称</td>
        <td width="20%" align="center" valign="center" bgcolor="#fba661">申报开始时间</td>
        <td width="20%" align="center" valign="center" bgcolor="#fba661">申报结束时间</td>
        <td width="10%" align="center" valign="center" bgcolor="#fba661">项目</td>
      </tr>
      <tr v-for="(project,i) in projects" :key="i">
        <td align="center" valign="center" bgcolor="#f3f3f3">{{project.categoryId}}</td>
        <td align="center" valign="center" bgcolor="#f3f3f3">{{project.categoryName}}</td>
        <td align="center" valign="center" bgcolor="#f3f3f3">{{project.repStarTime}}</td>
        <td align="center" valign="center" bgcolor="#f3f3f3">{{project.repStopTime}}</td>
        <td align="center" valign="center" bgcolor="#f3f3f3">
        <router-link to="/ExpertView/showproject" @click="sendCategoryId(project)">项目</router-link></td>

      </tr>
      </tbody>
    </table>
  </div>
</template>

<script>
import axios from '@/util/Sixaxios';
const options = {
  data(){
    return {
      projects: {
        categoryId:"",
        categoryName: "",
        repStarTime: "",
        repStopTime: ""
      } ,

      user:{
        username: "",
        password: "",
        gid: "",
        uid: ""
      }
    }
  },
  mounted(){
    this.getUser();
    this.selectAllProjectCategory();

  },
  methods:{
    selectAllProjectCategory(){
      axios.get("/experts").then((resp)=>{
        this.projects = resp.data.data
      })
    },
    getUser(){
      this.user=JSON.parse(window.sessionStorage.getItem("user"));
    },

    sendCategoryId(project){
      sessionStorage.setItem("cid",project.categoryId);
      this.$router.push({
        path: '/ExpertView/showproject'
      })

    }
  }
}
export default options;
</script>

<style scoped>

</style>