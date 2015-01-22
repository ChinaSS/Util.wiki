#Grid
Grid为数据列表组件，遵循AMD标准，依赖`boostrap`、`jquery`、`grid.css`
  
**主要功能点如下：**

1. 自定义Title,工具栏
2. 异步加载数据,动态刷新
3. 支持前端排序/后端排序
4. 支持数据分页显示

##组件展示
[在线Demo地址](http://chinass.github.io/Util/#gridDemo)

## 样例代码
``` javascript
define(["FilePath"],function(Grid){
    var config = {
        id:"DemoOne",                        //用于缓存的ID,=placeAt
        placeAt:"DemoGirdDivId",             //存放Grid的容器ID
        pageSize:10,                         //每页数据条数
        title:'人员信息列表',                 //表格Title
        hidden:false,                       //表格是否可隐藏，只显示标题
        index:"checkbox",                   //首列为单选[radio]还是多选[checkbox],默认checkbox
        pagination:true,                    //是否启用数据分页
        cache:false,                        //是否启用缓存
        realSort:false,                     //是否启用真排序
        sortParam:{                         //排序参数对象
            field: null,
            order: "desc"
        },
        formData:{},                        //数据请求的额外参数
        key:{},                             //前后台字段名转换
        layout:[                            //表格字段数组
            {
                name:"Name",
                field:"Field",
                width:"10%",
                align:"center",
                format:function(obj){//obj为当前行数据对象}
            }
        ],
        toolbar:[                           //自定义工具栏
            {
                name:"添加",
                class:"fa-plus-circle",
                callback:function(event){}
            }
        ],
        data:[                              //使用已有数据对象
            {Name:"张三1",Sex:"男",Phone:"123456",Email:"zhangsan@gmail.com",Address:"CQ"}
        ]
        //使用远程url作为数据源时,格式为 data:{type:"URL",value:"url"}
    };
    Grid(config);
});
```
#API说明
> `Grid(config)` 初始化表格,返回Grid对象  
> `Grid.getGrid(id)` 获取Grid对象  
> `Grid.dropCache()` 清空Grid对象缓存  

##Config对象
|  属性  |是否可选|               说明                  |
| :-----:| :---: |:-----------------------------------:|
| id     | 覆盖 |缓存所用id,可再次得到Grid对象,暂由 placeAt 覆盖赋值|
|placeAt | 必选 |表格存放的容器id|
|pageSize| 可选 |每页数据条数，默认10条 |
|title   | 可选 |表格标题 |  
|hidden  | 可选 |是否赋值决定是否在title栏启用收起/展开表格内容功能图标,true收起,false展开|
|index   | 可选 |每列input选择框类型,radio/checkbox|
|pagination|可选|是否启用数据分页|
|cache|可选|是否启用缓存|
|realSort|可选|是否启用真排序|
|sortParam|内部|排序参数对象,暂时仅支持内部使用|
|formData|可选|数据请求的额外参数|
|key|可选|前后台数据对象字段名转换,与pageinfo中字段名对应,属性格式为,后端字段:前端字段|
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