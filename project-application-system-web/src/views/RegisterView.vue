<template>
    <ContentBase class="main">
      <div class="row justify-content-md-center">  <!-- justify-content-md-center 属性是居中-->
        <div class = "col-3">
            <form @submit.prevent="register">
            <div class="mb-3">
              <label for="username" class="form-label">用户名</label>
              <input v-model="username" type="text" class="form-control" id="username" aria-describedby="emailHelp">
  
            </div>
            <div class="mb-3">
              <label for="password" class="form-label">密码</label>
              <input v-model="password" type="password" class="form-control" id="password">
              
            </div>
            <div class="mb-3">
              <label for="password_confirm" class="form-label">确认密码</label>
              <input v-model="password_confirm" type="password" class="form-control" id="password_confirm">
              <div class="error-msg">{{error_msg}}</div>
            </div>
            <div id="liveAlertPlaceholder"></div>
            <button  type="submit" class="btn btn-primary" id="liveAlertBtn">注册</button>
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
  import $ from 'jquery'
  export default {
      name: 'registerView',
  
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
        let password_confirm = ref('');
        console.log(router,store)
        const register = ()=>{
          error_msg.value = "";
          $.ajax({
            url:"https://app165.acapp.acwing.com.cn/myspace/user/",
            type:"POST",
            data:{
                username: username.value,
                password: password.value,
                password_confirm: password_confirm.value
            },
            success(resp){
              console.log(resp);
              if(resp.result === "success"){
                store.dispatch("login",{
                  username:username.value,
                  password:password.value,
                  success(){  
                    alert("注册成功！")     
                    router.push({name:'AdminView'})
                  },
                  error(){
                    error_msg.value = "系统异常，请稍后重试！"
                  }
                })
              } 
              else 
              {
                error_msg.value = resp.result;
              }
               




                
                
                
            }
          })
          

        }
        



       
  
        return{
          username:username,
          password:password,
          password_confirm:password_confirm,
          error_msg,
          register,
         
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