<template>
  <div>
    <el-form ref="expert" :model="expert" label-width="500px">
      <el-form-item label="名称" class="sty1" >
        <el-input v-model="expert.name" placeholder="请输入名字"></el-input>
      </el-form-item>
      <el-form-item label="单位名称" class="sty1" >
        <el-input v-model="expert.unitName" placeholder="请输入单位名称"></el-input>
      </el-form-item>
      <el-form-item label="国籍" class="sty1">
        <el-input v-model="expert.nation" placeholder="请输入国籍"></el-input>
      </el-form-item>
      <el-form-item label="性别" class="sty1">
      <el-select v-model="expert.sex" placeholder="请选择性别">
        <el-option label="男" value="1"></el-option>
        <el-option label="女" value="0"></el-option>
      </el-select>
    </el-form-item>
      <el-form-item label="职称" class="sty1">
        <el-input v-model="expert.title" placeholder="请输入职称"></el-input>
      </el-form-item>
      <el-form-item label="电话" class="sty1">
        <el-input v-model="expert.tel" placeholder="请输入电话"></el-input>
      </el-form-item>
      <el-form-item label="简介" class="sty1">
        <el-input type="textarea" v-model="expert.introduction" placeholder="请输入简介"></el-input>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="updateExpert">修改</el-button>
        <el-button>取消</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script>
import axios from '@/util/Sixaxios';

const options = {
  data() {
    return {
      expert: {
        expertId: "",
        uid: "",
        name: "",
        nation: "",
        sex: "",
        unitName: "",
        title: "",
        tel: "",
        introduction: ""
      },
      user: {
        username: "",
        password: "",
        gid: "",
        uid: ""
      }
    }
  },
  mounted() {
    this.getUser();
    this.getExpert();
  },
  methods: {
    getUser() {
      this.user = JSON.parse(window.sessionStorage.getItem("user"));
      this.expert.uid = this.user.uid;
    },
    getExpert() {
      axios.get("/experts/" + this.user.uid).then((resp) => {
        this.expert = resp.data.data
      })
    },
    updateExpert() {
      axios.put("/experts", this.expert).then((resp) => {
        console.log(this.expert.uid);

        if (resp.data.code == 200) {
          alert("专家信息修改成功!");
        } else {
          alert("专家信息修改失败!");
        }
      })
    }
  }
}
export default options;
</script>

<style scoped>
div {
  text-align: center;
}
::v-deep.sty1{
  width: 55%;
}
table {
  margin: auto;
}
</style>