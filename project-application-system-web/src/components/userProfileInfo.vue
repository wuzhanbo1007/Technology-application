<template>
    <div class="card">
        <div class="card-body">
            <div class="row">
                <div class="col-3 img-field">
                    <img class="img-fluid" :src="user.photo" alt="我的头像 ">
                </div>
            <div class="col-9">
                <div class="username">姓名：{{user.username}}</div>
                <div class="fans">粉丝数：{{user.followerCount}}</div>
                <!-- btn-sm 小图标 -->
                <!-- btn-lg 大图标 -->
                <button type="button" @click="follow" v-if="!user.is_followed" class="btn btn-danger btn-sm">订阅Ta</button>
                <button type="button" @click="unfollow" v-if="user.is_followed" class="btn btn-danger btn-sm">取消订阅</button>
            </div>
    </div>

        </div>
    </div>
    
</template>

<script>

export default{
    name:"userProfileInfo",
    props:{ //接收来自父组件的参数。
        user:{
            type:Object,
            required: true,  //要求必填
        },

    },
// 函数记得把参数传递过来。
    setup(props,context){
        
       
       // return 的格式一定要加花括号
       

        const follow = ()=>{
            context.emit('follow'); //向父组件传递follow事件，这里的follw事件是在父组件定义的。
            console.log("follow");
        } 

        const unfollow = ()=>{
            context.emit('unfollow');
            console.log('unfollow');
        }
        
        return {
            follow,
            unfollow
        }
    }


    

}

</script>

<style scoped>
img{
    border-radius: 50%;
}
.username{
    font-weight: bold;
}
.fans{
    font-size: 13px;
    color: grey;
}
button{
    padding: 2px 4px;
    font-size: 12px;
}
.img-field{
    display: flex;
    flex-direction: column;
    justify-content: center;
}
</style>