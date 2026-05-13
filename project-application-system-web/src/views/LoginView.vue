<template>
  <ContentBase class="main">
    <div class="row justify-content-md-center ">  <!-- justify-content-md-center 属性是居中-->
      <div class = "col-3">
          <form @submit.prevent="login">
          <div class="mb-3">
            <label for="username" class="form-label">用户名</label>
            <input v-model="username" type="text" class="form-control" id="username" aria-describedby="emailHelp">

          </div>
          <div class="mb-3">
            <label for="password" class="form-label">密码</label>
            <input v-model="password" type="password" class="form-control" id="password">
            <div class="error-msg">{{error_msg}}</div>
          </div>
      
          <button  type="submit" class="btn btn-primary">登录</button>
        </form>
      </div >
    </div>
    
</ContentBase>
</template>

<script>
import ContentBase from '../components/ContentBase.vue';
import {ref} from 'vue';
import {useStore} from 'vuex';
import router from '@/router/index'
export default {
    name: 'LoginView',

    data() {
        return {
            
        };
    },

    mounted() {
        
    },

    methods: {
        
    },
    components:{
      ContentBase,
    },
    setup(){
      const store = useStore();
      let username = ref('');  //响应式变量
      let password = ref(''); //响应式变量
      let error_msg = ref('');   //访问ref变量类型的数值的时候，需要用.value
      const login = ()=>{
          error_msg.value = '';
          store.dispatch("login",{
            username: username.value,
            password: password.value,
            success(){
              console.log("success");
              router.push({name:'AdminView'})  //也是用name实现跳转
            },
            error(){
              console.log("failed");
              error_msg.value = "用户名或密码错误";
            }
          })
      }

      return{
        username:username,
        password:password,
        error_msg,
        login
      }
    }


};
</script>

<style lang="css" scoped>
.main{
  height: 100%;
  
}
button{
  width: 100%;
}
.error-msg{
  color:red
}
</style>