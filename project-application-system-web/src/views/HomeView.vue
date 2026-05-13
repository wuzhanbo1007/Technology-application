<template>
  <div class="home" >
    <img alt="Vue logo" src="../assets/logo.png">
    <h1>欢迎来到Java全栈六组的项目申报系统</h1>

    <div class="bb"></div>
    <div class="spinner-grow text-danger" role="status">
    <span class="visually-hidden">Loading...</span>
    </div>
    <router-link class="change" :to="{name:'LoginView'}"  rel="noopener" style="text-decoration: none">   管理员登录</router-link>
    <br>
    <div class="bb"></div>
    <div class="spinner-grow text-primary" role="status">
    <span class="visually-hidden">Loading...</span>
    </div>
    <router-link class="change" to="/jieshao" style="text-decoration: none" >专家、单位登录</router-link>
    <br>
    <p>
      <button class="btn btn-primary" type="button" data-bs-toggle="collapse" data-bs-target="#collapseExample" aria-expanded="false" aria-controls="collapseExample">
        关于六组
      </button>
   </p>
    <div class="collapse" id="collapseExample">
        <div class="card card-body change">
          小组成员：张琦、王子豪、张奥恒、刘思淯、候赛赛、吴欣欣、王君浩、武展博 (排名不分先后)
        </div>
    </div>
  </div>
</template>

<script>


export default {
  name: 'HomeView',
  components: {
    //HelloWorld
  }
}
</script>

<style lang="css" scoped>
  .home{
  background-image: url("../assets/bg.png");
  background-repeat: no-repeat;
  background-size: 100%;
  height: 1000px;
  width: 100%;
  }
  .change{
    color: red;
    font-size: large;
  }
  .bb{
    margin-top: 115px;
  }
  button{
    margin-top: 15px;
  }
</style>