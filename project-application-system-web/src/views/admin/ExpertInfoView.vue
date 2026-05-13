<template>
    <div class="center">
        <h2>修改专家信息页面</h2>
        <table id="app" width="50%" cellpadding="0" cellspacing="1">
            <tr>
                <td width="19%" height="20">
                    <div>名称 </div>
                </td>
                <td width="81%" height="20">
                    <div>
                        <input id="name" v-model="expert.name" />
                    </div>
                </td>
            </tr>
            <tr>
                <td height="20">
                    <div>单位 </div>
                </td>
                <td height="20">
                    <div>
                        <input id="expert.unitname" v-model="expert.unitname" />
                    </div>
                </td>
            </tr>
            <tr>
                <td height="20">
                    <div>国籍 </div>
                </td>
                <td height="20">
                    <div>
                        <input id="nation" v-model="expert.nation" />
                    </div>
                </td>
            </tr>
            <tr>
                <td height="20">
                    <div>性别 </div>
                </td>
                <td height="20">
                    <div>
                        <input id="sex" v-model="expert.sex" />
                    </div>
                </td>
            </tr>
            <tr>
                <td height="20">
                    <div>职称 </div>
                </td>
                <td height="20">
                    <div>
                        <input id="title" v-model="expert.title" />
                    </div>
                </td>
            </tr>
            <tr>
                <td height="20">
                    <div>电话 </div>
                </td>
                <td height="20">
                    <div>
                        <input id="expert.tel" v-model="expert.tel" />
                    </div>
                </td>
            </tr>
            <tr>
                <td height="20">
                    <div>简介 </div>
                </td>
                <td height="20">
                    <div>
                        <input id="expert.introduction" v-model="expert.introduction" />
                    </div>
                </td>
            </tr>
            <tr>
                <td height="30">&nbsp;</td>
                <td height="30">
                    <div>
                        <button @click="updateExpert()">修改</button>&nbsp;&nbsp;&nbsp;&nbsp;
                        <input type="reset" value="取消"  />
                    </div>
                </td>
            </tr>
        </table>

        <router-view />
    </div>
</template>
<script>
    import Sixaxios from '@/util/Sixaxios';
    const options = {
        data() {
            return {
                expert: {},
            }
        },
        mounted() {
            this.getExpert();
        },
        methods: {
            getExpert() {
                let parse = JSON.parse(sessionStorage.getItem("expert"));
                this.expert = parse;
            },
            updateExpert() {
                Sixaxios.put("/experts", this.expert).then((res) => {
                    if (res.data.code == 20031) {
                        this.$message.success("修改成功！");
                    }
                    if (res.data.code == 20030) {
                        this.$message.success("修改失败！");
                    }
                }).finally(() => {
                    this.$router.push('/admin/showexperts')

                })
            },
        }
    }
    export default options;
</script>
<style scoped>
    .center {
           position: absolute;
           width: 500px;
           height: 500px;
           top: 70%;
           left: 50%;
           transform: translate(-50%, -50%);
       }
   </style>