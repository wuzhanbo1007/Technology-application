<template >
    
    
    <ContentBase >
        <div class="main">  
        <h1>管理员页面</h1>
        <nav>
            <router-link to="/ShowUsersView/">用户管理</router-link> &nbsp;
            <!-- <router-link to="/admin/showexperts">专家信息管理</router-link> &nbsp;
            <router-link to="/admin/showunits">单位信息管理</router-link> &nbsp;
            <router-link to="/admin/showprojectCategorys">项目信息管理</router-link> -->
            <div v-if="$store.state.user.is_login" align ="right" class="show">|&nbsp;&nbsp;欢迎,{{$store.state.user.username}}同学&nbsp;&nbsp;|&nbsp;&nbsp;</div>
            <div v-else align ="right" class="show">|&nbsp;&nbsp;您还未登录&nbsp;&nbsp;|&nbsp;&nbsp;</div>
        </nav>   
         
        <br><br><br><br><br><br><br><br><br>
        <br><br><br><br><br><br><br><br><br>
        <br><br><br><br><br><br>
        </div>             
    </ContentBase>
    

    
    
    

</template>

<script>
import ContentBase from '../../components/ContentBase.vue';

console.log("你好0000000000");
export default {
    name: 'AdminView',

    data: function () {
        return {
          
        }

    },
    components:{
    ContentBase,
 
}
}
</script>
<style scoped>
a {
    text-decoration: none;
}

.router-link-active {
    text-decoration: none;
}

.main {
    width: 100%;
    height: 100%;
    background-image: url("../../assets/bg.png");
    background-repeat: no-repeat;
    background-position: center;
    background-size:100%  ;
}
.show{
    color: red;
    font-size: large;
}

</style>

