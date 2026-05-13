<template>
    <ContentBase>
        <div class="row">
            <div class="col-3">    <!--占比3-->
             用户信息
             <!-- @xx = "事件"  v-on 
                  :xx = "动态连接的参数" === v-bind
            -->
             <userProfileInfoVue @follow="follow" @unfollow="unfollow" v-bind:user = "user"/>
             <userProfileWrite  v-if =" is_me " @post_a_post = "post_a_post" />
            
            </div>
            <div class="col-9">   <!--占比9 -->
             项目列表
             <userProfilePost  :user="user" v-bind:posts= "posts" @delete_a_post="delete_a_post"/> <!-- 把参数转递过去。-->
            </div>      
        </div>
    </ContentBase>
    </template>
    
    <script >
    
    import userProfileInfoVue from '@/components/userProfileInfo.vue';
    import ContentBase from '@/components/ContentBase.vue';
    import userProfilePost from '../components/userProfilePost.vue';
    import userProfileWrite from '@/components/userProfileWrite.vue';
    import {reactive} from 'vue';
    import { useRoute } from 'vue-router';
    import $ from 'jquery';
    import { useStore } from 'vuex';
    import  {computed}    from 'vue';
   
    export  default{
        name:"UserProfile",
        components:{
            ContentBase:ContentBase,
            userProfileInfoVue:userProfileInfoVue,
            userProfilePost:userProfilePost,
            userProfileWrite:userProfileWrite,
        },
        // 这里是个函数的简写方式
        // 要记得return出去
        setup(){
            const store = useStore();
            const route = useRoute();
            const userId = route.params.userId; //取得连接中的参数
           
            const user = reactive({});
            const posts = reactive({});
            console.log(userId +' '+store.state.user.id);
            $.ajax({
                url:"https://app165.acapp.acwing.com.cn/myspace/getinfo/",  //获取某个用户的信息
                type:"GET",
                data: {
                    user_id: userId
                },
                headers: {
                    'Authorization':"Bearer " + store.state.user.access,
                },
                success(resp){
                    user.id = resp.id;
                    user.username = resp.username;
                    user.photo = resp.photo;
                    user.followerCount = resp.followerCount;
                    user.is_followed = resp.is_followed;

                }
            });

            $.ajax({
                url:"https://app165.acapp.acwing.com.cn/myspace/post/",
                type:"GET",
                data:{
                    user_id:userId,
                },
                headers: {
                    'Authorization':"Bearer " + store.state.user.access,
                },
                success(resp){
                    posts.count = resp.length;
                    posts.posts = resp; 
                }
            })


            const follow = () =>{
                if(user.is_followed) return;  //已经关注了，就返回
                else 
                {
                    user.is_followed = true;
                    user.followerCount++; //粉丝数加1
                }
            }

            const unfollow = ()=>{
                if(!user.is_followed) return;
                else
                {
                    user.is_followed = false;
                    user.followerCount -- ;
                }
            }
           
            const post_a_post = (content)=>{
                posts.count ++;  //帖子数加一
                posts.posts.unshift({  //unshift是在顶端添加
                    id:posts.count,
                    userId:1,
                    content:content
                })
            }
            const delete_a_post = post_id => {
            posts.posts = posts.posts.filter(post => post.id != post_id);
            posts.count = posts.posts.length;
            
        }
            const is_me = computed(()  => {
                if(userId == store.state.user.id) return true;
                else return false;
            } );

            return {
                user:user,
                follow,
                unfollow,
                posts,
                post_a_post , //返回出去
                is_me,
                delete_a_post,
            }
        }
        
    }
    
    </script>
    
    <style scoped>
    
    </style>