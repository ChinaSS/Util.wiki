#Grid
Grid为数据列表组件，遵循AMD标准，基于boostrap、jquery，使用到的图标来源于[Font-Awesome](http://fontawesome.io/icons/)  
**主要功能点如下：**  
1.支持真分页数据展现  
2.操作栏可定制  
3.列排序支持后端排序  

##样例效果
![GridDemo](images/GridDemo.jpg)  

在线Demo地址：http://chinass.github.io/Util/#tableDemo


## 样例代码

``` javascript
define(["grid"],function(grid){
    var config = {
        id:"DemoOne",
        placeAt:"DemoGirdDivId",            //存放Grid的容器ID
        pageSize:5,                         //一页多少条数据
        title:'<i class="fa fa-table" style="color:#2898e0"></i>&nbsp;人员信息列表',
        hidden:false,                       //表格是否可隐藏，只显示标题
        index:"checkbox",                   //首列为单选[radio]还是多选[checkbox],默认checkbox
        layout:[
            {name:"姓名",field:"Name",sort:true,click:function(e){
                /**
                e.data对象：
                {"value":tdValue,"config":config,"data":data,"rowIndex":i,"cellIndex":j}
                */
                console.log(e.data);
            }},
            {name:"性别",field:"Sex",sort:"asc"},
            {name:"电话",field:"Phone",style:"width:10%;"},
            {name:"邮件",field:"Email"},
            {name:"地址",field:"Address",format:function(obj){
                /**
                obj对象：
                {"value":tdValue,"config":config,"data":data,"rowIndex":i,"cellIndex":j}
                */
                //console.log(obj);
                return "BJ"
            }}
        ],
        toolbar:[
            {name:"添加",class:"fa fa-plus-circle",callback:function(event){
                console.log('添加')
            }},
            {name:"删除",class:"fa fa-trash-o",callback:function(event){
                console.log('删除')
            }},
            {name:"查询",class:"fa fa-search",callback:function(event){
                //event.data为grid对象
                console.log(event.data)
            }},
            {name:"导出",class:"fa fa-download",callback:function(event){
                console.log('导出')
            }}
        ],
        data:[
            {Name:"张三1",Sex:"男",Phone:"123456",Email:"zhangsan@gmail.com",Address:"CQ"},
            {Name:"张三2",Sex:"男",Phone:"123456",Email:"zhangsan@gmail.com",Address:"BJ"},
            {Name:"张三3",Sex:"男",Phone:"123456",Email:"zhangsan@gmail.com",Address:"CQ"},
            {Name:"张三4",Sex:"男",Phone:"123456",Email:"zhangsan@gmail.com",Address:"BJ"},
            {Name:"张三5",Sex:"男",Phone:"123456",Email:"zhangsan@gmail.com",Address:"CQ"},
            {Name:"张三6",Sex:"男",Phone:"123456",Email:"zhangsan@gmail.com",Address:"BJ"},
            {Name:"张三7",Sex:"男",Phone:"123456",Email:"zhangsan@gmail.com",Address:"CQ"},
            {Name:"张三8",Sex:"男",Phone:"123456",Email:"zhangsan@gmail.com",Address:"BJ"},
            {Name:"张三9",Sex:"男",Phone:"123456",Email:"zhangsan@gmail.com",Address:"CQ"},
            {Name:"张三10",Sex:"男",Phone:"123456",Email:"zhangsan@gmail.com",Address:"BJ"},
            {Name:"张三11",Sex:"男",Phone:"123456",Email:"zhangsan@gmail.com",Address:"CQ"},
            {Name:"张三12",Sex:"男",Phone:"123456",Email:"zhangsan@gmail.com",Address:"BJ"},
            {Name:"张三13",Sex:"男",Phone:"123456",Email:"zhangsan@gmail.com",Address:"CQ"},
            {Name:"张三14",Sex:"男",Phone:"123456",Email:"zhangsan@gmail.com",Address:"BJ"},
            {Name:"张三15",Sex:"男",Phone:"123456",Email:"zhangsan@gmail.com",Address:"CQ"},
            {Name:"张三16",Sex:"男",Phone:"123456",Email:"zhangsan@gmail.com",Address:"BJ"}
        ]
        //data:{type:"URL",value:""}
    };
    grid.init(config);
});
```
# API说明
>通过`grid.init(config)`即可初始化表格  
>通过`grid.getGrid(id)`即可得到表格对象

##Config对象
|  属性  |是否可选|               说明                  |
| :-----:| :---: |:-----------------------------------:|
| id     | 必选 |表格id,初始化后可以通过该id在任意时刻再次得到Grid对象|
|placeAt | 必选 |表格存放的容器id|
|pageSize| 可选 |每页显示数据条数，默认10条 |
|title   | 可选 |表格标题 |  
|hidden  | 可选 |不设置则不显示显示隐藏操作图标，为true时默认隐藏，false默认展开  |
|index   | 可选 |首列操作类型,radio/checkbox|
|layout  | 必选 | 详见layout对象 |
|toolbar | 可选 | 详见toolbar对象 |
|data    | 必选 | 详见data对象    |

###layout对象
>layout对象为数组对象，控制表格有哪些列，数组中的每个元素为`表格列对象`  

|  属性  |是否可选|               说明                  |
| :-----:| :---: |:-----------------------------------:|
|name   | 必选 |表格列标题名称   |
|field  | 必选 |表格列英文名称，当从后端取数据展现时，最好对应数据库中字段名称|
|sort   | 可选 |表格列排序，asc[升序]/desc[降序]，当设置了sort但为其它值时默认为升序|
|style  | 必选 |表格列样式控制，例如`style:"width:10%;"`|
|format | 必选 |函数，自定义表格列值展现|
|click  | 必选 |表格列是否可点击   |

###toolbar对象
>toolbar对象为数组对象，控制表格操作栏，数组中的每个元素为`每个操作对象`

|  属性  |是否可选|               说明                  |
| :-----:| :---: |:-----------------------------------:|
|name     | 必选 |操作名称|
|class    | 必选 |操作名称前面的图标，从[这里](http://fontawesome.io/icons/)选择|
|callback | 必选 |回调函数，控制点击相关操作的后续处理事件，通过event.data得到grid对象|

###data对象
>toolbar对象为数组对象，控制表格有哪些行，数组中的每个元素为`数据行对象`  
>对象的属性为layout定义的field对象的值即可，以此把列和列所对应的值对应上  
>例如:`{Name:"张三1",Sex:"男",Phone:"123456",Email:"zhangsan@gmail.com",Address:"CQ"}`  

>当data对象设置为URL从后端获取数据时，例如:`data:{type:"URL",value:""}`  
>后端返回的数据像如上格式即可


##grid对象
|  属性名称  |  类型  |               说明                  |
| :-----:| :---: |:-----------------------------------:|
|config   | 属性 |表格的config对象|
|pageInfo | 属性 |详见`pageInfo对象`|
|selected | 属性 |当前选中数据，带数据对应的页数和行数|
|render   | 方法 |渲染表格|
|renderTitle|方法 |渲染表格标题|
|renderToolbar|方法 |渲染表格操作栏|
|renderGridHead|方法 |渲染表头|
|renderGridContent|方法 |渲染表格数据内容|
|renderPagination|方法 |渲染表格分页栏|
|getSelectedRow|方法 |数组，当前选中数据，不带数据对应的页数和行数|

###pageInfo对象
>表格内容和分页栏根据该对象内容进行渲染  
>当Grid的数据从后端获取时，**后端返回该类型的json对象即可**

|  属性名称  |  是否必选  |             说明             |
| :-----:| :---: |:-----------------------------------:|
|curPage        | 必选 |当前第几页|
|curPageData    | 必选 |当前页数据，data对象|
|allDataCount   | 必选 |数据总条数|
|pageCount      | 必选 |数据总页数|
