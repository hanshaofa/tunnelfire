import Mock from "mockjs";

Mock.setup({
    timeout:'10-200'
})

Mock.mock('/\/api\/v1\/list/','get',function(){
    return {
        code:0,
        data:{},
        message:''
    }
});