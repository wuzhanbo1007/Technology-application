<template>
    <div>
        <h2>项目信息管理页面</h2>
        <el-table stripe :data="projectCategorys" style="width: 100%">
            <el-table-column prop="categoryid" label="编号ID"></el-table-column>
            <el-table-column prop="categoryname" label="分类名称"></el-table-column>
            <el-table-column prop="repStartTime" label="申报开始时间"></el-table-column>
            <el-table-column prop="repStopTime" label="申报结束时间"></el-table-column>
            <el-table-column prop="expertid" label="评审专家"></el-table-column>

            <el-table-column label="修改">
                <template v-slot="scope">
                    <span v-if="scope.row.gid!=1">
                        <el-button size="mini" type="primary" icon="el-icon-edit" circle
                            @click="sendProjectCategory(scope.row)"></el-button>
                    </span>
                </template>
            </el-table-column>
            <el-table-column label="删除">
                <template v-slot="scope">
                    <span v-if="scope.row.gid!=1">
                        <el-button size="mini" type="danger" icon="el-icon-delete" circle
                            @click="deleteProjectCategory(scope.row.categoryid)"></el-button>
                    </span>
                </template>
            </el-table-column>
        </el-table>
        <router-view />
    </div>
</template>
<script>
    import Sixaxios from '@/util/Sixaxios';
    const options = {
        data() {
            return {
                projectCategorys: [],
            }
        },
        mounted() {
            this.getAllProjectCategorys();
        },
        methods: {
            getAllProjectCategorys() {
                Sixaxios.get("/projectCategorys").then((res) => {
                    this.projectCategorys = res.data.data;
                })
            },
            deleteProjectCategory(i) {
                this.$confirm('此操作将永久删除此数据包含与其相关子数据, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    Sixaxios.delete("/projectCategorys/" + i).then((res) => {
                        this.$message.success(res.data.msg);
                        this.getAllProjectCategorys();


                    });
                }).catch(() => {
                    this.$message({
                        type: 'info',
                        message: '已取消删除'
                    });
                });
            },
            sendProjectCategory(a) {
                sessionStorage.setItem("projectCategory", JSON.stringify(a));
                this.$router.push('/admin/projectinfo');
            }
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