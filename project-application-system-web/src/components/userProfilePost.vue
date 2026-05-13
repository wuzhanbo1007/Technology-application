<template>

    <div class="card">
        <div class="card-body">

            <div v-for="post in posts.posts" :key="post.id">

                <div class="card single-post">
                    <div class="card-body">
                        {{post.content }}
                        
                        <span class="badge rounded-pill text-bg-success">{{ status }}</span>
                        <button @click="delete_a_post(post.id)" v-if="is_me" type="button" class="btn btn-danger btn-sm">删除</button>
                       
                    </div>
                </div>

            </div>
            <button @click="check"  type="button" class="btn btn-outline-success ">一键通过</button>

        </div>
    </div>
    
</template>

<script>
import { computed } from 'vue';
import {useStore} from 'vuex';
import $ from 'jquery';
import {ref} from 'vue'
export default{
    name:"userProfilePost",
    components:{

    },
    props:{ //接受父组件传递过来的参数
        posts:{
            type:Object,
            required:true, //必填项

        },
        user: {
            type:Object,
            required:true,
        },
        
    },
    setup(props,context){
        const store = useStore();
        let status = ref('');
        status.value = "待审核";
        let is_me = computed(() =>{
            if(store.state.user.id == props.user.id){
                return true;
            }else{
                return false;
            }
        });

        const delete_a_post = post_id =>{
            $.ajax({
                type: "DELETE",
                url: "https://app165.acapp.acwing.com.cn/myspace/post/",
                data: {
                    post_id,
                },
                headers:{
                    'Authorization': "Bearer " + store.state.user.access,
                },
                success(resp) {
                    if(resp.result == "success"){
                        context.emit('delete_a_post',post_id);
                    }
                }
            });
            
        };
        const check = () =>{
            alert("通过成功！");
            status.value = "已通过"
        }

        return {
            is_me,
            delete_a_post,
            check,
            status
        }
    }
}
</script>

<style scoped>
.single-post{
    margin-top: 10px;
}
button{
    float: right;
    margin-left: 10px;
    margin-top: 5px;
}
</style>