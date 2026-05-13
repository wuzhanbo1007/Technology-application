<template>
    <!-- <div>
        <form name="form" method="post" action="">
  <div class="small box">
    <table width="150" border="0" cellspacing="0" cellpadding="0">
      <tr>
        <td width="30%" valign="middle">
            <input name="username" id="username" v-model="user.username" type="text" size="7"/>
        </td>
      </tr>
      <tr>
        <td valign="middle">
            <input name="password" id="password" v-model="user.password" type="password" size="6" /></td>
      </tr>
      <tr>
        <td height="30" valign="bottom">
        <input type="button" value="登录" @click="login">
         </td>
      </tr>
    </table>
  </div>
  </form>
    </div> -->
    <div class="login">
        <div class="header">非管理员登录</div>
        <div class="container">
            <input type="text" placeholder="请输入用户名" v-model="user.username">
            <span class="left"></span>
            <span class="right"></span>
            <span class="top"></span>
            <span class="bottom"></span>
        </div>
        <div class="container1">
            <input type="password" placeholder="请输入密码" v-model="user.password">
            <span class="left"></span>
            <span class="right"></span>
            <span class="top"></span>
            <span class="bottom"></span>
        </div>
        <div class="btn" @click="login">登录</div>
    </div>
</template>

<script>
import { ElMessage } from 'element-plus'
import axios from '@/util/Sixaxios';
export default{
    name:"JieShao",
          data() {
          return {
              user: {
                  username: "",
                  password: "",
                  gid: "",
                  uid: ""
              }
          }
      },
    methods:{
      login(){
        axios.get("/user?username=" + this.user.username + "&password=" + this.user.password)
        .then((resp)=>{
          if (resp.data.data == null){
            // alert("用户名或密码错误")
            ElMessage.error('用户名或密码错误')
            //   location.href = "http://localhost:8080/html/jieshao.html";
            this.$router.push("/JieShao")
          } else if (resp.data.data.gid == 3){
            // location.href = "http://localhost:8080/html/unit/unit_index.html";
            this.$router.push("/UnitView")
          } else if (resp.data.data.gid == 2){
            // location.href = "http://localhost:8080/html/expert/expert_index.html"
            this.$router.push("/ExpertView")
          }else {
            //   alert("管理员不在这登录!")
            ElMessage.error('管理员不在这登录!')
            //   location.href = "http://localhost:8080/html/login.html"
          }
        })
      }
    }
}
</script>
<style scoped>
        * {
            margin: 0;
            padding: 0;
        }
        html, body {
            height: 100%;
            height: 100%;
        }
        .login {
            width: 358px;
            height: 588px;
            border-radius: 15px;
            padding: 0 50px;
            position: relative;
            left: 50%;
            top: 300px;
            transform: translate(-50%, -50%);
            background-color: #282c34;
        }
        .header {
            font-size: 38px;
            font-weight: bold;
            text-align: center;
            line-height: 200px;
            color: #61dafb;
        }
        .container {
            height: 30px;
            width: 250px;
            position: absolute;
            left: 50%;
            top: 40%;
            transform: translate(-50%, -50%);
        }

        input {
            width: 100%;
            height: 100%;
            position: relative;
            outline: none;
            border: none;
            box-sizing: border-box;
            padding-left: 5px;
            background-color: #282c34;
            color: #61dafb;
            caret-color: #61dafb;
        }
        input::placeholder {
            color: #61dafb;
        }

        span {
            position: absolute;
            content: "";
            display: block;
            background-color: #61dafb;
            transition: transform .1s ease-in-out;
        }
        .top,
        .bottom {
            left: 0px;
            right: 0px;
            height: 2px;
        }
        .left,
        .right {
            top: 0px;
            bottom: 0px;
            width: 2px;
            transform: scaleY(0);
        }
        .top {
            top: 0px;
            transform: scaleX(0);
            transform-origin: left center;
            transition-delay: .2s;
        }
        .left {
            left: 0px;
            transform-origin: bottom center;
            transition-delay: .3s;
        }
        .bottom {
            bottom: 0px;
        }
        .right {
            right: 0px;
            transform-origin: top center;
            transition-delay: .1s;
        }
        input:focus ~ .right {
            transform: scaleY(1);
            transform-origin: bottom center;
        }
        input:focus ~ .left {
            transform: scaleY(1);
            transform-origin: top center;
        }
        input:focus ~ .top {
            transform: scaleY(1);
            transform-origin: right center;
        }
        .container1 {
            height: 30px;
            width: 250px;
            position: absolute;
            left: 50%;
            top: 50%;
            transform: translate(-50%, -50%);
        }
        .btn {
            position: absolute;
            left: 50%;
            top: 54%;
            transform: translate(-50%, -50%);
            text-align: center;
            padding: 5px;
            width: 52%;
            margin-top: 40px;
            background-color: #61dafb;
            color: #fff;
        }
</style>