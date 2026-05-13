<template>
<nav class="navbar navbar-expand-lg bg-light">
  <div class="container">  <!-- 靠中间集中container-->
    <router-link class="navbar-brand" :to="{name:'home'}">首页</router-link>


    <div class="collapse navbar-collapse" id="navbarText">

      <ul class="navbar-nav me-auto mb-2 mb-lg-0" v-if="!$store.state.user.is_login">
        <li class="nav-item">
          <router-link class="nav-link active" aria-current="page" :to="{name:'AdminView'}">管理员</router-link>
        </li>
        <li class="nav-item">
          <router-link class="nav-link active" aria-current="page" :to="{name:'ExpertView'}">专家用户</router-link>
        </li>
        <li class="nav-item">
          <router-link class="nav-link active" aria-current="page" :to="{name:'UnitView'}">单位用户</router-link>
        </li>

        <li class="nav-item" >  <!--如果当前没登录的话-->
          <router-link class="nav-link active" aria-current="page" :to="{name:'LoginView'}">登录</router-link>
        </li>
        <li class="nav-item" >  <!--如果当前没登录的话-->
          <router-link class="nav-link active" aria-current="page" :to="{name:'RegisterView'}">注册</router-link>
        </li>
      </ul>



      <ul class="navbar-nav me-auto mb-2 mb-lg-0" v-else>
        <li class="nav-item">
          <router-link class="nav-link active" aria-current="page" :to="{name:'AdminView'}">管理员</router-link>
        </li>
        <li class="nav-item">
          <router-link class="nav-link active" aria-current="page" :to="{name:'ExpertView'}">专家用户</router-link>
        </li>
        <li class="nav-item">
          <router-link class="nav-link active" aria-current="page" :to="{name:'UnitView'}">单位用户</router-link>
        </li>

        <li class="nav-item" >  
          <router-link class="nav-link active" 
          aria-current="page" 
          style="cursor: pointer" 
          :to="{name:'userprofile', params:{userId :$store.state.user.id}}"
          >
          {{$store.state.user.username +' id = '+ $store.state.user.id}}</router-link>
        </li>
        <li class="nav-item" >  
          <a class="nav-link active" style="cursor:pointer" aria-current="page" @click="logout" >退出</a>
        </li>
      </ul>

      



      

      <span class="navbar-text">
        项目申报系统
      </span>

    </div>
  </div>
</nav>

</template>

<script>
import { useStore } from 'vuex'
  export default {
    name:"NavBar",
    setup() {
      const store = useStore();
        const logout = ()=>{
        
        store.commit('logout');  // mutations里面的用 commit action 用dispatch
      }
      return{
        logout,
      }
    },
}
</script>

<style scoped>
/* scoped 是为了让样式不受别的方面的影响 */
</style>