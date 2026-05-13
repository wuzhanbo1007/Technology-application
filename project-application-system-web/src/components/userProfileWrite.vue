<template>
    <div class="card writer-field">
        <div class="card-body ">
            <label for="edit" class="form-label">描述一下您的项目！</label>
            <textarea v-model="content"  class="form-control" id="edit" rows="3"></textarea>
            <button @click="post_a_post"  type="button" class="btn btn-secondary btn-sm">申报项目</button>
        </div>
    </div>
        
    
</template>

<script>

import {ref} from 'vue'
import $ from 'jquery';
import { useStore } from 'vuex';
export default{
    name:"userProfileWriter",
    components:{},

    setup(props,context){
        let content = ref('');
        const store = useStore();
        const post_a_post = ()=>{

            $.ajax({
                url:"https://app165.acapp.acwing.com.cn/myspace/post/",
                type:"POST",
                data:{
                    content:content.value,
                },
                headers: {
                    'Authorization':"Bearer " + store.state.user.access,
                },
                success(resp){
                    if(resp.result == "success"){ 
                       context.emit("post_a_post",content.value); //参数是content.value
                       content.value = " "; 
                    }
                }
            })

            
        }

        return {
            content,
            post_a_post
        }
    }
}


</script>

<style scoped>
.writer-field{
    margin-top: 20px;
}
button{
    margin-top: 5px;
}
</style>
