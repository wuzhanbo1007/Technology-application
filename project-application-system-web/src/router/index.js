import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import AdminView from '../views/admin/AdminView.vue'
import LoginView from '../views/LoginView.vue'
import unitRouter from './unit'
import expertRouter from './expert';
import AddUserView from '../views/admin/AddUserView.vue'
import ShowUsersView from '../views/admin/ShowUsersView.vue'
import RegisterView from '../views/RegisterView.vue'
import NotFoundView from '@/views/NotFoundView.vue'
import UserProfile from '../views/UserProfile.vue'
import JieShao from '../views/JieShao.vue'

const routes = [
  {
    path: '/',
    name: 'home',
    component: HomeView
  },
  {
    path:'/AdminView/',
    name:'AdminView',
    component: AdminView
  },
  {
    path: '/AddUserView/',
    name: 'AddUserView',
    component: AddUserView
  },
  {
    path: '/RegisterView/',
    name: 'RegisterView',
    component: RegisterView
  },
  {
    path:'/LoginView/',
    name:'LoginView',
    component: LoginView
  },
  {
    path:'/ShowUsersView/',
    name:'ShowUsersView',
    component: ShowUsersView
  },
  {
    path:'/userprofile/:userId/',
    name: 'userprofile',
    component:UserProfile
  },
  {
    path:'/404/',
    name: '404',
    component:NotFoundView
  },
  {
    path:'/:catchAll(.*)',
    redirect:"/404/"   //重定向到404
  },
  {
    path:'/jieshao',
    name:"jieshao",
    component:JieShao
  },
  ...unitRouter,
  ...expertRouter

]


const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
