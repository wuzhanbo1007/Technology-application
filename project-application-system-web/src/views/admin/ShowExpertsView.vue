<template>
    <div>
        <h2>专家信息管理页面</h2>
        <el-table stripe :data="experts" style="width: 100%">
            <el-table-column prop="expertid" label="编号ID"></el-table-column>
            <el-table-column prop="name" label="姓名"></el-table-column>
            <el-table-column prop="unitname" label="单位名称"></el-table-column>
            <el-table-column prop="title" label="职称"></el-table-column>
            <el-table-column prop="nation" label="国籍"></el-table-column>
            <el-table-column prop="sex" label="性别"></el-table-column>
            <el-table-column prop="tel" label="电话"></el-table-column>
            <el-table-column prop="introduction" label="简介"></el-table-column>

            <el-table-column label="修改">
                <template v-slot="scope">
                    <span v-if="scope.row.gid!=1">
                        <el-button size="mini" type="primary" icon="el-icon-edit" circle
                            @click="sendExpert(scope.row)"></el-button>
                    </span>
                </template>
            </el-table-column>
            <el-table-column label="删除">
                <template v-slot="scope">
                    <span v-if="scope.row.gid!=1">
                        <el-button size="mini" type="danger" icon="el-icon-delete" circle
                            @click="deleteExpert(scope.row.expertid)"></el-button>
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
                experts: [],
            }
        },
        mounted() {
            this.getAllExperts();
        },
        methods: {
            getAllExperts() {
                Sixaxios.get("/experts").then((res) => {
                    this.experts = res.data.data;
                })
            },
            deleteExpert(i) {
                this.$confirm('此操作将永久删除此数据, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    Sixaxios.delete("/experts/" + i).then((res) => {
                        if (res.data.code == 20021) {
                            this.$message.success("删除成功！");
                            this.getAllExperts();
                        }
                        if (res.data.code == 20020) {
                            this.$message.error("删除失败！");
                        }
                    });
                }).catch(() => {
                    this.$message({
                        type: 'info',
                        message: '已取消删除'
                    });
                });

            },
            sendExpert(a) {
                sessionStorage.setItem("expert", JSON.stringify(a));
                this.$router.push('/admin/expertinfo');
            }

        }
    }
    export default options;
</script>