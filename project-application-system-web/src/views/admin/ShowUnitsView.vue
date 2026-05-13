<template>
    <div>
        <h2>单位信息管理页面</h2>
        <el-table stripe :data="units" style="width: 100%">
            <el-table-column prop="unitid" label="编号ID"></el-table-column>
            <el-table-column prop="unitname" label="单位名称"></el-table-column>
            <el-table-column prop="address" label="单位地址"></el-table-column>
            <el-table-column prop="corporation" label="法人"></el-table-column>
            <el-table-column prop="investment" label="注册资金"></el-table-column>
            <el-table-column prop="type" label="性质"></el-table-column>
            <el-table-column prop="tel" label="电话"></el-table-column>
            <el-table-column prop="introduction" label="简介"></el-table-column>

            <el-table-column label="修改">
                <template v-slot="scope">
                    <span v-if="scope.row.gid!=1">
                        <el-button size="mini" type="primary" icon="el-icon-edit" circle
                            @click="sendUnit(scope.row)"></el-button>
                    </span>
                </template>
            </el-table-column>
            <el-table-column label="删除">
                <template v-slot="scope">
                    <span v-if="scope.row.gid!=1">
                        <el-button size="mini" type="danger" icon="el-icon-delete" circle
                            @click="deleteUnit(scope.row.unitid)"></el-button>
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
                units: [],
            }
        },
        mounted() {
            this.getAllUnits();
        },
        methods: {
            getAllUnits() {
                Sixaxios.get("/units").then((res) => {
                    this.units = res.data.data;
                })
            },
            deleteUnit(i) {
                this.$confirm('此操作将永久删除此数据, 是否继续?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    Sixaxios.delete("/units/" + i).then((res) => {
                        if (res.data.code == 20021) {
                            this.$message.success("删除成功！");
                            this.getAllUnits();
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
            sendUnit(a) {
                sessionStorage.setItem("unit", JSON.stringify(a));
                this.$router.push('/admin/unitinfo');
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