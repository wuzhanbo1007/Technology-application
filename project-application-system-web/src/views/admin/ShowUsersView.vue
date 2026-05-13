<template>
    <ContentBase>
        <h1>用户列表</h1>
        <div class="row justify-content-md-center">
            <div class="col-3">
                <form @submit.prevent="open_user_profile(ids)">
                    <div class="mb-3 ">
                        <input v-model="ids" type="text" class="form-control" placeholder="请输入所查用户id" id="ids" aria-describedby="emailHelp">
                    </div>
                    <button type="submit" class="btn btn-secondary" >查询用户</button>
                </form>
            </div>
        </div>
        <div class="card" v-for="user in users" :key= user.id @click="open_user_profile(user.id)">

        <div class="card-body">
            <div class="row">
                <div class="col-1 img-field">
                   <img class="img-fluid header" v-bind:src="user.photo" alt="">
                </div>

                <div class="col-11">
                    <div class="username">{{user.username}} </div>
                    <div class = "followerCount"> {{user.followerCount}}</div>
                </div>
            </div>
            
        </div>
    </div>
    </ContentBase>
</template>
<script>
    import ContentBase from '@/components/ContentBase.vue';
    import $ from 'jquery'
    import {ref} from 'vue'
    import router from '@/router/index';
    import {useStore} from 'vuex';

  export default{
    name: "ShowUsers",

    components:{
            ContentBase
        }, 
    setup() {
        const store = useStore();
      let users = ref([]); //数组
      let ids = ref('');
      
      $.ajax({
        type: "get",
        url: "https://app165.acapp.acwing.com.cn/myspace/userlist/",
        success: function (response) {
            users.value = response;
        }
      });

      const open_user_profile = (userId) =>{
        if(store.state.user.is_login){  //如果当前已经登录了，就调转到用户界面
            router.push({
                name:"userprofile",
                params:{
                    userId:userId,   // key and values
                }
            })

        }else{
            router.push({    //否则跳转到登录页面
                name:'LoginView'
            })
        }
      }

      return{
        users,
        open_user_profile,
        ids,
      }
    }

  }
        
    
  
</script>
<style scoped>
    a{
        text-decoration: none;
    }
    .router-link-active{
        text-decoration: none;
    }
    .header{
    border-radius: 50%;
}
.username{
    font-weight: bold;
    height: 50%;
}
.followerCount{
    font-size: 12px;
    color: gray;
    height: 50%;
}
.card{
    margin-bottom: 10px;
    cursor: pointer;
}
.card:hover{
    box-shadow: 2px 2px 10px lightblue;
    transition: 500ms;
}
.img-field{
    display: flex;
    flex-direction: column;
    justify-content: center;
}

</style>