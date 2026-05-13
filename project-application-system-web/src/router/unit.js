import UnitView from '../views/unit/UnitView.vue'
import SimpleSearchView from '../views/unit/SimpleSearchView.vue'
import UnitInfoView from '../views/unit/UnitInfoView.vue'
import ReworkPasswordView from '../views/unit/ReworkPasswordView.vue'
import ShowProjectCategorysView from '../views/unit/ShowProjectCategorysView.vue'
import ApplyProjectView from '../views/unit/ApplyProjectView.vue'
import HighQueryView from '../views/unit/HighQueryView.vue'
import ProjectInfoView from '../views/unit/ProjectInfoView.vue'
import ProjectInfo1View from '../views/unit/ProjectInfo1View.vue'
const unitRouter = [
    {
      path:'/UnitView',
      name:'UnitView',
      component: UnitView,
      children:[ //通过children配置子级路由
        {
          path:'showprojectcategorys', //此处一定不要写：/news
          component:ShowProjectCategorysView
        },
        {
          path:'unitinfo',//此处一定不要写：/message
          component:UnitInfoView
        },
        {
            path:'reworkpassword',//此处一定不要写：/message
            component:ReworkPasswordView
        },
        {
            path:'simplesearch',//此处一定不要写：/message
            component:SimpleSearchView
        },
        {
          name:'ApplyProjectView',
          path:'applyproject',//此处一定不要写：/message
          component:ApplyProjectView
        },
        {
        path:'highquery',//此处一定不要写：/message
        component:HighQueryView
        },
        {
        path:'projectinfo',//此处一定不要写：/message
        component:ProjectInfoView
        },
        {
        path:'projectinfo1',//此处一定不要写：/message
        component:ProjectInfo1View
        }
      ]
    }
  ]

  
  export default unitRouter
  