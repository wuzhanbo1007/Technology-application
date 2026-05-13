<template>
  <div>
    <div>
        <span id="span_repassword">{{msg}}</span>
    </div>
    <div class="item">
      <p class="p_row">
        <!-- <input placeholder="密码" type="password" name="password" id="password" value="" required="required" onfocus="showTips('span_password','长度不能小于6且不能大于14')" onblur="checkPassword()" onkeyup="checkPassword()"/> -->
        <input
          class="form-control form-control-lg"
          type="password"
          placeholder="密码"
          aria-label=".form-control-lg example"
          v-model="user.password"
          style="width:500px"
        />
      </p>
      <span id="span_password1"></span>
    </div>

    <div class="item">
        
      <p class="p_row">
        <!-- <input placeholder="重复密码" type="password" name="repsword" id="repsword" value="" required="required" onblur="checkRePassword()" onkeyup="checkRePassword()"/> -->
        <input
          class="form-control form-control-lg"
          type="password"
          placeholder="重复密码"
          aria-label=".form-control-lg example"
          v-model="user.checkPass"
          style="width:500px"
        />
      </p>

      <tr>
        <td>
      <input class="btn btn-primary" type="submit" value="提交" style="margin-right:385px" @click="updatePassword()">
        </td>
        <td>
      <input class="btn btn-dark" type="reset" value="重置" @click="reback()">
        </td>
      </tr>
    </div>
  </div>
</template>

<script>
import axios from '@/util/Sixaxios';
export default {
  name: "ReworkPasswordView",
  mounted(){
    this.getUser();
  },
  data() {
    return {
      user: {
        uId: "",
        gId: "",
        username: "",
        password: "",
        checkPass: "",
      },
      msg:'请填写表格'
    }
  },
  methods: {
    updatePassword(){
        if(this.user.checkPass === this.user.password){
            //发送请求
          axios.put("/units/pwd",this.user).then((resp)=>{
            if (resp.data.code == 200){
                this.msg = "密码修改成功"
                // location.href = "../jieshao.html";
                this.$router.push("/jieshao")
              }
        else{
             this.msg = '两次密码不一致';
        }
        
         })
        }else{
             this.msg = '两次密码不一致';
        }
        // else{
        //   this.msg = '两次密码不一致';
        // }
    },
    // check() {
    //     if (this.user.password != this.user.checkPass){
    //         alert("密码不一致")
    //         this.msg = "<font color='red' size='2'>X,两次密码不一致</font>";
    //     }
    // },
    getUser() {
      this.user = JSON.parse(window.sessionStorage.getItem("user"));
    },
    logout() {
      sessionStorage.clear();
      this.$router.push("/LoginView/")
    },
    reback(){
        this.user.checkPass = this.user.password = ''
    }
  }
};
</script>

<style scoped>
.item{
    margin-left: 400px;
}
#span_repassword{
    color: pink;
    font-family:"隶书";
}
</style>