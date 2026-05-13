<template>
  <div style="text-align: -webkit-center">
<!--    <el-form :rules="rules" :model="form" ref="rulesForm" style="width: max-content">
    <el-form-item label="旧密码" prop="oldPwd">
      <el-input placeholder="请输入旧密码" type="password"/>
    </el-form-item>
    <el-form-item label="新密码" prop="newPwd">
      <el-input placeholder="请输入新密码" type="password"/>
    </el-form-item>
    <el-form-item label="确认新密码" prop="newPwd">
      <el-input placeholder="请确认新密码" type="password"/>
    </el-form-item>
    <el-form-item>
      <el-button @click="reset">重置</el-button>
      <el-button @click="serve">保存</el-button>
    </el-form-item>
    </el-form>-->
    <el-form :model="user" status-icon :rules="rules" ref="user" style="width: max-content">
      <el-form-item label="密码" prop="password">
        <el-input type="password" v-model="user.password" autocomplete="off"></el-input>
      </el-form-item>
      <el-form-item label="确认密码" prop="checkPass">
        <el-input type="password" v-model="user.checkPass" autocomplete="off"></el-input>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="submitForm('user')">提交</el-button>
        <el-button @click="resetForm('user')">重置</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script>
import axios from '@/util/Sixaxios';

export default {
  name: "ReworkPasswordView",
  data() {
    var validatePass = (rule, value, callback) => {
      if (value === '') {
        callback(new Error('请输入密码'));
      } else {
        if (this.user.checkPass !== '') {
          this.$refs.user.validateField('checkPass');
        }
        callback();
      }
    };
    var validatePass2 = (rule, value, callback) => {
      if (value === '') {
        callback(new Error('请再次输入密码'));
      } else if (value !== this.user.password) {
        callback(new Error('两次输入密码不一致!'));
      } else {
        callback();
      }
    };
    return {
      user: {
        uId:"",
        gId:"",
        username:"",
        password: '',
        checkPass: ''
      },
      rules: {
        password: [
          { validator: validatePass, trigger: 'blur' }
        ],
        checkPass: [
          { validator: validatePass2, trigger: 'blur' }
        ]
      }
    };
  },
  methods: {
    submitForm(formName) {
      this.$refs[formName].validate((valid) => {
        if (valid) {
          axios.put("/experts/pwd",this.user).then((resp)=>{
            if (resp.data.code == 200){
              alert("密码修改成功");
              this.$router.push("/jieshao")
            }
          })
        } else {
          console.log('error submit!!');
          return false;
        }
      });
    },
    resetForm(formName) {
      this.$refs[formName].resetFields();
    },
    getUser(){
      this.user=JSON.parse(window.sessionStorage.getItem("user"));
    }
  },
  mounted(){
    this.getUser();
  }



}
</script>

<style scoped>

</style>