<template>
    
    
      <ContentBase>
        <div class="row justify-content-md-center">  
            <div class = "col-3">
            <h2>添加用户页面</h2>
            
            
            
                <div class="mb-3">
                    <label for="username" class="form-label">用户名</label>
                    <input type="email" class="form-control" id="username" placeholder="张奥恒">
                </div>

                    <button @click="addUser()" type="button" class="btn btn-success">提交</button>
                    <button @click="reset()" type="button" class="btn btn-success">取消</button>    
            </div>
        </div> 

              
            
    </ContentBase>
  
  
</template>
<script>
    import Sixaxios from '@/util/Sixaxios';

    import ContentBase from '../../components/ContentBase.vue';
    const options = {
        data() {
            return {
                user: {
                    gid: "2",
                    username: "",
                    password: "1234"
                },
            }
        },
        methods: {
            addUser() {
                if (this.user.username != "") {
                    Sixaxios.post("/users", this.user).then((res) => {
                        if (res.data.code == 20011) {
                            this.$message.success("添加成功！");
                        }
                        if (res.data.code == 20010) {
                            this.$message.error("添加失败！");
                        }
                    }).finally(() => {
                        //跳转页面
                        this.$router.push('/admin/showusers')
                    })
                } else {
                    this.$message.error("用户名不能为空！");
                }
            },
            reset(){
                this.user.username="";
            }
        },
        components:{
            ContentBase
        }
    }
    export default options;
</script>
<style scoped>
button{
    margin-left: 15px;
}
</style>