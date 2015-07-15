##功能说明
通过下拉框形式选择数据, 具体功能如下:

1. 支持单选/多选功能
2. 多选时, 支持直接在input框上删除单个选项
3. 支持已选数据初始化
4. 支持对待选数据的文本检索功能

##API
###公共函数
**InputSelect.getInput( id )**  
>获取指定id的inputSelect实例

###对象函数
**inputObj.refreshPanel( data )**  
>接收数据对象数组, 动态刷新Panel面板数据

**inputObj.dataInit( initData )** 
>接收数据ID数组, 动态初始化选中数据

**inputObj.getCurrentData()**   
>获取当前组件选中数据

##参数列表
* **id** - String  
必填, 定位页面元素锚点, 组件实例的唯一标示
* **multi** - Boolean, 默认值:false  
设置选择模式, 单选/多选
* **searchAble** - Boolean, 默认值:false  
是否启用文本搜索功能
* **simpleData** - Boolean  
是否启用简单数据结构, 启用时应在key中配置pid&rootId (rootId默认为root)
* **key** - Object  
数据对象字段转换,替换原有字段
* **data** - String|Array  
设置组件数据源, 有两种类型:  
    * String : 远程数据源地址(URL)
    * Array : 前端数据对象数组
|initData|可选|用于初始化的id数组|
|callback|可选|当节点选择完毕时的回调函数,传入参数为当前选中数据的id数组&obj数组|
|onSelect|可选|当节点选择完毕时的回调函数,传入参数为当前选中数据对象|

###data数据结构
```javascript
data = [
    {
        id : "1",
        name:"国籍",
        data:[
            {id:"101",name:"美国",checked:true},
            {id:"102",name:"英国"},
            {id:"103",name:"韩国",checked:true},
            {id:"104",name:"德国"},
            {
                id:"105",
                name:"中国",
                data:[
                    {id:"105001",name:"北京市",checked:true},
                    {id:"105002",name:"河北省"},
                    {id:"105003",name:"河南省",checked:true},
                    {id:"105004",name:"辽宁省"},
                    {id:"105005",name:"上海市",checked:true},
                ]
            }
        ]
    }
];
```