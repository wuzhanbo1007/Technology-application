<template>
<div>
  <el-form ref="projectinfo" :model="projectinfo" label-width="290px">

    <el-row>
      <el-col span="8">
    <el-form-item label="项目名称" class="sty1" >
      <el-input v-model="project.projectName" placeholder="请输入项目名称"></el-input>
    </el-form-item>
      </el-col>
      <el-col span="8">
    <el-form-item label="申请单位" class="sty1" >
      <el-input v-model="project.unitId" placeholder="请输入申请单位"></el-input>
    </el-form-item>
      </el-col>
    </el-row>

    <el-row>
      <el-col span="8">
    <el-form-item label="申请人" class="sty1">
      <el-input v-model="project.applicant" placeholder="请输入申请人"></el-input>
    </el-form-item>
      </el-col>
      <el-col span="8">
    <el-form-item label="职称" class="sty1">
      <el-input v-model="project.grade" placeholder="请输入职称"></el-input>
    </el-form-item>
      </el-col>
    </el-row>

    <el-row>
      <el-col span="8">
    <el-form-item label="学历" class="sty1">
      <el-input v-model="project.education" placeholder="请输入学历"></el-input>
    </el-form-item>
      </el-col>
      <el-col span="8">
    <el-form-item label="填报时间" class="sty1">
      <el-input type="textarea" v-model="project.fillData" placeholder="请输入填报时间"></el-input>
    </el-form-item>
      </el-col>
    </el-row>

    <el-row>
      <el-col span="8">
    <el-form-item label="项目现状" class="sty1">
      <el-input type="textarea" v-model="project.status" placeholder="请输入项目现状"></el-input>
    </el-form-item>
      </el-col>
      <el-col span="8">
    <el-form-item label="项目前景" class="sty1">
      <el-input type="textarea" v-model="project.future" placeholder="请输入项目前景"></el-input>
    </el-form-item>
      </el-col>
    </el-row>

    <el-row>
      <el-col span="8">
    <el-form-item label="重难点分析" class="sty1">
    <el-input type="textarea" v-model="project.analysis" placeholder="请输入重难点分析"></el-input>
  </el-form-item>
        </el-col>
      <el-col span="8">
    <el-form-item label="研究方法" class="sty1">
    <el-input type="textarea" v-model="project.way" placeholder="请输入研究方法"></el-input>
  </el-form-item>
      </el-col>
    </el-row>

    <el-row>
      <el-col span="8">
    <el-form-item label="预计研究成果" class="sty1">
      <el-input type="textarea" v-model="project.result" placeholder="请输入预计研究成果"></el-input>
    </el-form-item>
      </el-col>
      <el-col span="8">
    <el-form-item label="申请资金" class="sty1">
      <el-input type="textarea" v-model="project.capital" placeholder="请输入申请资金"></el-input>
    </el-form-item>
      </el-col>
    </el-row>

    <el-row>
      <el-col span="8">
    <el-form-item label="专家评审意见" class="sty1">
      <el-input type="textarea" v-model="project.expertOpinion" placeholder="请输入专家评审意见"></el-input>
    </el-form-item>
      </el-col>
      <el-col span="8">
    <el-form-item label="专家评分" class="sty1">
      <el-input type="textarea" v-model="project.score" placeholder="请输入专家评分"></el-input>
    </el-form-item>
      </el-col>
    </el-row>
    <el-row>
      <el-col>
    <el-form-item>
      <el-button type="primary" @click="updateProject">修改</el-button>
      <el-button>取消</el-button>
    </el-form-item>
      </el-col>
    </el-row>
  </el-form>

</div>
</template>

<script>
import axios from '@/util/Sixaxios';

export default {
  name: "ProjectInfoView.vue",
  data() {
    return {
      project: {
        expertOpinion: "",
        score: "",
        isPass:""
      },
      user:{},
    }
  },
  created(){
    this.getUser();
    this.selectByProjectId();
    // this.updateProject();
  },
  methods: {
    getUser() {
      this.user = JSON.parse(window.sessionStorage.getItem("user"));
    },
    selectByProjectId(){
      //获取projectId
      let projectId= sessionStorage.getItem("projectId");
      //查询项目信息
      axios.get("/projects/" + projectId).then((resp) => {
        this.project = resp.data.data
      })
    },
    updateProject() {
      axios.put("/experts/project" ,this.project).then((res) => {
        if (res.data.code == 200) {
          alert("审批成功");
          this.$router.push({
            path: '/ExpertView/showproject'
          })
        }
      })
    }
  }

}
</script>

<style scoped>

</style>