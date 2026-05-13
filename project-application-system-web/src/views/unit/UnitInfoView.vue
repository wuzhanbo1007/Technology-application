<template>
<div>
<table width="70%" border="0" cellpadding="0" cellspacing="1">
                  <tbody>
                    <tr>
                      <td width="30%" height="31" align="middle" >单位名称</td>
                      <td width="70%" align="left" >
                        <input id="unitname"  name="unitname" v-model="unit.unitName" />
                    </td>
                    </tr>
                    <tr>
                      <td align="middle" >单位地址</td>
                      <td width="70%" align="left" ><input id="address" name="address" v-model="unit.address" />
                      </td>
                    </tr>
                    <tr>
                      <td align="middle" >单位法人</td>
                      <td align="left" ><input id="corporation" name="corporation" v-model="unit.corporation" />
                      </td>
                    </tr>
                    <tr>
                      <td align="middle" >注册资金</td>
                      <td align="left"><input id="investment" name="investment" v-model="unit.investment" />
                      </td>
                    </tr>
                    <tr>
                      <td align="middle" >单位性质</td>
                      <td align="left" ><input id="type" name="type"  v-model="unit.type" />
                      </td>
                    </tr>
                    <tr>
                      <td align="middle" >单位电话</td>
                      <td align="left" ><input id="tel" name="tel" v-model="unit.tel" />
                      </td>
                    </tr>
                    <tr>
                      <td align="middle" >单位邮箱</td>
                      <td align="left" ><input id="email" name="email" v-model="unit.email" />
                      </td>
                    </tr>
                    <tr>
                      <td align="middle" >单位传真</td>
                      <td align="left" ><input id="fax"  name="fax" v-model="unit.fax" />
                      </td>
                    </tr>
                    <tr>
                      <td align="middle" >单位邮编</td>
                      <td align="left" ><input id="zipcode" name="zipcode" v-model="unit.zipCode" />
                      </td>
                    </tr>
                    <tr>
                      <td align="middle" >单位简介</td>
                      <td align="left" ><textarea id="introduction" name="introduction" rows="3" cols="50" v-model="unit.introduction" ></textarea>
                      </td>
                    </tr>
                    <tr>
                      <td align="middle" >&nbsp;</td>
                      <td align="left" >
                        <button type="button" class="btn btn-primary" @click="updateUnitInfo">修改</button>
                        <button type="button" class="btn btn-secondary" @click="selectUnitInfo" style="margin-left:30px">取消</button>
                        
                      </td>

                    </tr>
                  </tbody>
                </table>
</div>



</template>

<script>
import { ElMessage } from 'element-plus'
import axios from '@/util/Sixaxios';
export default {
  name: "UnitInfoView",
  data(){
    return{
      unit: {
          unitId:"",
          uId:"",
          unitName: "",
          address: "",
          corporation: "",
          investment: "",
          type: "",
          tel: "",
          email: "",
          fax: "",
          zipCode: "",
          introduction: "",
        },
        user:{}
    }
  },
      mounted(){
      this.getUser();
      this.selectUnitInfo();
    },
    methods: {
      selectUnitInfo() {
        axios.get("/units/" + this.user.uid).then((resp) => {
          this.unit = resp.data.data
        })
      },
      getUser() {
        this.user = JSON.parse(window.sessionStorage.getItem("user"));
      },
      updateUnitInfo() {
        axios.put("/units", this.unit).then((resp) => {
          if (resp.data.code == 200) {
            // location.href = "./viewunitinfo.html"
            // this.$router.push("/UnitView/unitinfo")
            this.selectUnitInfo();
             ElMessage({
                  message: '修改成功！',
                  type: 'success',
              })
          } else ElMessage.error('修改失败!')
        }).finally(()=>{
          this.setUnit();
        })
      },
      setUnit() {
        sessionStorage.setItem("unit", JSON.stringify(this.unit));
      },
      logout(){
        sessionStorage.clear();
        // location.href = "../jieshao.html"
        this.$router.push("/LoginView/")
      }
    }
}
</script>

<style scoped>
div{
  text-align: center;
}
table{
       margin: auto;
}
input{
  margin-top: 5px;
}
textarea{
  margin-top: 5px;
}
</style>