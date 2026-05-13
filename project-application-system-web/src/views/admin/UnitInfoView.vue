<template>
    <div class="center">
        <h2>修改单位信息页面</h2>
        <table>
            <tbody>
                <tr>
                    <td height="20">单位名称</td>
                    <td height="20">
                        <div>
                            <input id="unitname" v-model="unit.unitname" />
                        </div>
                    </td>
                </tr>
                <tr>
                    <td height="20">单位地址</td>
                    <td height="20">
                        <div>
                            <input id="address" v-model="unit.address" />
                        </div>
                    </td>
                </tr>
                <tr>
                    <td height="20">单位法人</td>
                    <td height="20">
                        <div>
                            <input id="corporation" v-model="unit.corporation" />
                        </div>
                    </td>
                </tr>
                <tr>
                    <td height="20">注册资金</td>
                    <td height="20">
                        <div>
                            <input id="investment" v-model="unit.investment" />
                        </div>
                    </td>
                </tr>
                <tr>
                    <td height="20">单位性质</td>
                    <td height="20">
                        <div>
                            <input id="type" v-model="unit.type" />
                        </div>
                    </td>
                </tr>
                <tr>
                    <td height="20">单位电话</td>
                    <td height="20">
                        <div>
                            <input id="tel" v-model="unit.tel" />
                        </div>
                    </td>
                </tr>
                <tr>
                    <td height="20">单位邮箱</td>
                    <td height="20">
                        <div>
                            <input id="email" v-model="unit.email" />
                        </div>
                    </td>
                </tr>
                <tr>
                    <td height="20">单位传真</td>
                    <td height="20">
                        <div>
                            <input id="fax" v-model="unit.fax" />
                        </div>
                    </td>
                </tr>
                <tr>
                    <td height="20">单位邮编</td>
                    <td height="20">
                        <div>
                            <input id="zipcode" v-model="unit.zipcode" />
                        </div>
                    </td>
                </tr>
                <tr>
                    <td>单位简介</td>
                    <td>
                        <div>
                            <textarea id="textarea" v-model="unit.introduction" rows="5" cols="40"> </textarea>
                        </div>
                    </td>
                </tr>
                <tr>
                    <td height="30" colspan="2">
                        <button @click="updateUnit()">修改</button>
                        <input type="reset" value="取消" />
                    </td>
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
                unit: {},
            }
        },
        mounted() {
            this.getUnit();
        },
        methods: {
            getUnit() {
                let parse = JSON.parse(sessionStorage.getItem("unit"));
                this.unit = parse;
            },
            updateUnit() {
                Sixaxios.put("/units", this.unit).then((res) => {
                    if (res.data.code == 20031) {
                        this.$message.success("修改成功！");
                    }
                    if (res.data.code == 20030) {
                        this.$message.success("修改失败！");
                    }
                }).finally(() => {
                   this.$router.push('/admin/showunits');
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