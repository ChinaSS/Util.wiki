##功能说明
Grid为数据列表组件，遵循AMD标准，依赖`boostrap`、`jquery`、`grid.css`, 主要功能如下:

1. 自定义工具栏
2. 自定义查询字段
3. 前/后端排序
4. 表格数据分页
5. 数据动态设置/刷新
6. 列可拖动,动态调整列宽
7. 行事件绑定

##API
##公共函数
**Grid(config)**  
初始化表格,config请参考下方参数列表  
**Grid.dropCache()**  
清空Grid缓存  
**Grid.getGrid(id)**  
从缓存中获取指定id的Grid对象
##对象函数
**gridObj.getSelectedRow()**  
获取当前Grid所有选中数据  
**gridObj.clearAllCheckedRow()**  
清除当前Grid所有选中数据  
**gridObj.refresh()**  
刷新当前表格数据  
**gridObj.setData(fn)**  
处理grid数据, fn(data)为处理函数, 接收数据data作为参数, 并需使用者手动返回处理后数据data(必须)  
**gridObj.search(url,callback)**  
查询函数,设置了查询字段后有效;获取查询面板数据,向url发送查询请求,接受查询数据并执行callback函数

##参数列表
* **id** 类型:String  
必填,定位页面元素锚点,初始化表格的唯一标示
* **pageSize** 类型:Number, 默认值:10  
规定表格(每页,若设置分页)显示的数据条数
* **title** 类型:String  
设置表格标题
* **hidden** 类型:Boolean  
表格初始化时,显示或隐藏状态  
若不设置该字段,则表格默认显示  
若设置该字段为true/false,则初始化时会增加控制显示/隐藏的按钮  
* **multi** 类型:Boolean  
表格是否单选/多选  
若设置该字段值为true/false,则表格初始化时,每行数据前增加多选/单选框  
若不设置该字段,则表格初始化时,没有数据选择功能
* **cache** 类型:Boolean,默认值:true  
是否缓存表格对象
* **pagination** 类型:Boolean,默认值:true
设置表格是否分页
* **layout** 类型:Array
设置表格列字段信息  
    * 测试
|  属性  |是否必选|类型|               说明                  |
| :-----:| :---: |:----:|:-----------------------------------:|
| id     | 覆盖 |"DemoGirdDivId"|缓存所用id,可再次得到Grid对象,暂由 placeAt 覆盖赋值|
|pageSize| 可选 |10|每页数据条数，默认10条 |
|title   | 可选 |人员信息列表|表格标题 |  
|hidden  | 可选 |false|是否赋值决定是否在title栏启用收起/展开表格内容功能图标,true收起,false展开|
|multi   | 可选 |无|单选/多选,false/true;默认为undefined,无单/多选框|
|index   | 可选 |false|是否显示列序号|
|pagination|可选|true|是否启用数据分页|
|cache|可选|true|是否启用缓存|
|realSort|可选|false|是否启用真排序|
|trEvent|可选|空|设置表格行事件|
|sortParam|内部|内部|排序参数对象,暂时仅支持内部使用|
|formData|可选|空|数据请求的额外参数|
|key|可选|内部|前后台数据对象字段名转换,与pageinfo中字段名对应,key对象属性格式为,{后端字段:前端字段}|
|layout  | 必选 |空| 详见layout对象 |
|toolbar | 可选 |空| 详见toolbar对象 |
|data    | 必选 |空| 详见data对象    |

###layout对象数组
>表格列对象数组  

|  属性  |是否可选|               说明                  |
| :-----:| :---: |:-----------------------------------:|
|name   | 必选 |列标题名称|
|field  | 可选 |列字段名,与后端匹配,设置时该列可排序|
|sort   | 可选 |列字段是否可排序 |
|width  | 可选 |列宽度,像素/百分比|
|format | 可选 |列值格式化函数,接受每一行的数据对象|
|click  | 可选 |列点击事件处理函数|

###toolbar对象数组
>操作栏按钮对象的数组，

|  属性  |是否可选|               说明                  |
| :-----:| :---: |:-----------------------------------:|
|name     | 必选 |操作名称|
|icon    | 必选 |Icon图标，从[这里](http://fontawesome.io/icons/)选择|
|callback | 必选 |点击事件处理函数，通过event.data得到grid对象|

###data对象数组
> data为直接数据源时,其对象的属性与layout数组对象中的field属性一一对应  
> data为远程数据源地址时，其格式为:`data:{type:"URL",value:"url"}`  