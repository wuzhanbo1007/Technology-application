<template>
<div>
                <!-- <table width="100%" border="0" cellpadding="0" cellspacing="1">
                  <tbody>
                    <tr>
                      <td width="10%" align="middle" valign="center" bgcolor="#fba661"><div align="center">编号ID</div></td>
                      <td width="40%" align="middle" valign="center" bgcolor="#fba661"><div align="center">分类名称</div></td>
                      <td width="20%" align="middle" valign="center" bgcolor="#fba661"><div align="center">申报开始时间</div></td>
                      <td width="20%" align="middle" valign="center" bgcolor="#fba661"><div align="center">申报结束时间</div></td>
                      <td width="10%" align="middle" valign="center" bgcolor="#fba661"><div align="center">申报</div></td>
                    </tr>
                    <tr v-for="(projectCategors,i) in projectCategory" :key="i" >
                      <td align="middle" valign="center" bgcolor="#f3f3f3"><div align="center">{{projectCategors.categoryId}}</div></td>
                      <td align="middle" valign="center" bgcolor="#f3f3f3"><div align="center">{{projectCategors.categoryName}}</div></td>
                      <td align="middle" valign="center" bgcolor="#f3f3f3"><div align="center">{{projectCategors.repStarTime}}</div></td>
                      <td align="middle" valign="center" bgcolor="#f3f3f3"><div align="center">{{projectCategors.repStopTime}}</div></td>
                      <td align="middle" valign="center" bgcolor="#f3f3f3"><div align="center">
					              <router-link to="/UnitView/applyproject" @click="setCategoryName(projectCategors)">申报</router-link></div></td>
                    </tr>
                  </tbody>
                </table> -->
  <el-table :data="projectCategory" stripe style="width: 100%">
    <el-table-column prop="categoryId" label="编号ID" width="180" />
    <el-table-column prop="categoryName" label="分类名称" width="300" />
    <el-table-column prop="repStarTime" label="申报开始时间" width="300" />
    <el-table-column prop="repStopTime" label="申报结束时间" width="300"  />
    <el-table-column label="申报" >
        <template v-slot="scope">
        <el-link type="primary"  @click="setCategoryName(scope.row)" >申报</el-link>
        </template>
    </el-table-column>
  </el-table>
</div>
</template>

<script>
import axios from '@/util/Sixaxios';
export default {
  name: "ShowProjectCategorysView",
  data(){
    return{
                projectCategory: [
                    // categoryId:"",
                    // expertId:"",
                    // categoryName: "",
                    // repStarTime: "",
                    // repStopTime: "",
                    // expStartTime: "",
                    // expStopTime: "",
                ],
                user:{}
    }
  },
        mounted(){
            this.getUser();
            this.getAll();
        },
        methods:{
            getAll(){
                axios.get("/projectCategorys").then((resp)=>{
                    this.projectCategory = resp.data.data
                })
            },
            getUser(){
                this.user=JSON.parse(window.sessionStorage.getItem("user"));
            },
            // setCategoryName(projectCategors){
            //     sessionStorage.setItem("pc",JSON.stringify(projectCategors));
            //     // location.href = "./applyproject.html";
            //     this.$router.push("/UnitView/applyproject")
            // },
            setCategoryName(row){
                sessionStorage.setItem("pc",JSON.stringify(row));
                // location.href = "./applyproject.html";
                this.$router.push("/UnitView/applyproject")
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