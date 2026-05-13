<template>
    <div class="center">
        <h2>修改项目信息页面</h2>
        <table>
            <tbody>
                <tr>
                    <td width="25%">项目名称分类</td>
                    <td width="75%">
                        <input v-model="projectCategory.categoryname" type="text" /><br />
                        <button @click="updateProjectCategory()">修改</button>
                    </td>
                </tr>
                <tr>
                    <td>&nbsp;</td>
                </tr>
            </tbody>
        </table>
        <router-view />
    </div>
</template>
<script>
    import Sixaxios from '@/util/Sixaxios';
    const options = {
        data() {
            return {
                projectCategory: {},
            }
        },
        mounted() {
            this.getProjectCategory();
        },
        methods: {
            getProjectCategory() {
                let parse = JSON.parse(sessionStorage.getItem("projectCategory"));
                this.projectCategory = parse;
            },
            updateProjectCategory() {
                Sixaxios.put("/projectCategorys", this.projectCategory).then((res) => {
                    if (res.data.code == 20031) {
                        this.$message.success("修改成功！");
                    }
                    if (res.data.code == 20030) {
                        this.$message.success("修改失败！");
                    }
                }).finally(() => {
                    this.$router.push('/admin/showprojectCategorys');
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