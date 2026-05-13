import ExpertView from "../views/expert/ExpertView";
import ShowProjectCategorysView from "../views/expert/ShowProjectCategorysView";
import ExpertInfoView from "../views/expert/ExpertInfoView";
import ReworkPasswordView from "../views/expert/ReworkPasswordView";
//import ExpertSuccessView from "../views/expert/ExpertSuccessView";
import ShowProjectView from "../views/expert/ShowProjectView";
import ProjectInfoView from "../views/expert/ProjectInfoView";


const expertRouter = [
    {

        path:'/ExpertView/',
        name:'ExpertView',
        component: ExpertView,
        children:[ //通过children配置子级路由
            {
                path:'showprojectcategorys',
                component:ShowProjectCategorysView
            },
            {
                path:'expertinfo',
                component:ExpertInfoView
            },
            {
                path:'reworkpassword',
                component:ReworkPasswordView
            },
            /*{
                path:'expertsuccess',
                component:ExpertSuccessView
            },*/
            {
                name:'ShowProjectView',
                path:'showproject',
                component:ShowProjectView
            },
            {
                path:'projectinfo',
                component:ProjectInfoView
            }

        ]
    }
]


export default expertRouter
