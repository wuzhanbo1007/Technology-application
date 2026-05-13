<template>
  <ContentBase class="background">
    <div class="background">
      <h1>单位用户页面</h1>
      <nav>
        <router-link to="/UnitView/unitinfo" @click="setUser">单位信息</router-link> &nbsp;
        <router-link to="/UnitView/reworkpassword" @click="setUserPwd">修改密码</router-link> &nbsp;
        <router-link to="/UnitView/showprojectcategorys"  @click="setUserPro">项目申报管理</router-link> &nbsp;
        <router-link to="/UnitView/simplesearch" @click="setUserGet">信息查询</router-link>
        <div v-if="$store.state.user.is_login" align ="right">|&nbsp;&nbsp;欢迎,{{$store.state.user.username}}同学&nbsp;&nbsp;|&nbsp;&nbsp;</div>
            <div v-if="$store.state.user.is_login==false&&session==null" align ="right">|&nbsp;&nbsp;您还未登录&nbsp;&nbsp;|&nbsp;&nbsp;</div>
            <div v-else align ="right">|&nbsp;&nbsp;欢迎{{session.username}}&nbsp;&nbsp;|&nbsp;&nbsp;
	  <a  class="table_t" @click="logout" href="#">注销</a>&nbsp;&nbsp;|&nbsp;&nbsp;<a href="javascript:history.go(-1)">后退</a>&nbsp;&nbsp;|</div>
      </nav>

            <router-view></router-view>
      
      <br><br><br><br><br><br><br><br><br>
        <br><br><br><br><br><br><br><br><br>
        <br><br><br><br><br><br>
    </div>
  </ContentBase>


</template>

<script>
import ContentBase from "../../components/ContentBase.vue";
import axios from '@/util/Sixaxios';
export default {
  name: "UnitView",

  data() {
            return {
                user: {
                    username: "",
                    password: "",
                    gid: "",
                    uid: ""
                },
                session:{}
            }
        },
  mounted(){
            this.getSession();
        },
  methods:{
            getSession(){
                axios.get("/user/getSession").then((resp)=>{
                    this.session = resp.data.data
                })
            },
            setUser() {
                sessionStorage.setItem("user", JSON.stringify(this.session));
                // location.href = "./viewunitinfo.html";
            },
            setUserPwd(){
                sessionStorage.setItem("user",JSON.stringify(this.session));
                // location.href = "./reworkpassword.html";
            },
            setUserPro(){
                sessionStorage.setItem("user",JSON.stringify(this.session));
                // location.href = "./showprojectCategorys.html";
            },
            setUserGet(){
                sessionStorage.setItem("user",JSON.stringify(this.session));
                // location.href = "./simpleSearch.html";
            },
            logout(){
                sessionStorage.clear();
                // location.href = "../jieshao.html"
                this.$router.push("/jieshao")
            }
        },
  components: {
    ContentBase,
  },
};
</script>

<style scoped>
a {
    text-decoration: none;
}
.background {
  background-image: url("../../assets/bg.png");
  background-repeat: no-repeat;
  background-size: 100%;
  width: 100%;
  height: 100%;
}
</style>