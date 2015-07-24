##功能说明  
Grid为数据列表组件，遵循AMD标准，依赖`boostrap`,`jquery`, 主要功能如下:

1. 自定义工具栏
2. 自定义查询字段
3. 前/后端排序
4. 表格数据分页
5. 数据动态设置/刷新
6. 列可拖动, 动态调整列宽
7. 表格行事件绑定

##API
###公共函数
**Grid(config)**  
>初始化表格, config请参考下方参数列表  

**Grid.dropCache()**  
>清空Grid缓存  

**Grid.getGrid(id)**  
>从缓存中获取指定id的Grid对象

###对象函数
**gridObj.getSelectedRow()**  
>获取当前Grid所有选中数据  

**gridObj.clearAllCheckedRow()**  
>清除当前Grid所有选中数据  

**gridObj.refresh()**  
>刷新当前表格数据  

**gridObj.setData(fn)**  
>处理grid数据, fn(data)为处理函数, 接收数据data作为参数, 并需使用者手动返回处理后数据data(必须)

##参数列表

* **id(必填)** - String  
定位页面元素锚点, 初始化表格的唯一标示
* **pageSize** - Number, 默认值:10  
规定表格(每页,若设置分页)显示的数据条数
* **title** - String  
设置表格标题
* **index** - Boolean  
是否显示行数
* **hidden** - Boolean  
表格初始化时, 显示或隐藏状态  
若不设置该字段, 则表格默认显示  
若设置该字段为true/false, 则初始化时会增加控制显示/隐藏的按钮  
* **multi** - Boolean  
表格是否单选/多选  
若设置该字段值为true/false, 则表格初始化时, 每行数据前增加多选/单选框  
若不设置该字段, 则表格初始化时, 没有数据选择功能
* **realSort** - Boolean, 默认值:false  
设置是否启用真排序(后台排序)
* **draggable** - Boolean, 默认值:false  
设置表格数据列是否可拖动
* **cache** - Boolean, 默认值:true  
是否缓存表格对象
* **pagination** - Boolean, 默认值:true  
设置表格是否分页
* **toolbar** - Array  
配置表格工具栏, 对象数组, 属性如下
    * id - 按钮ID
    * name - 按钮名称
    * icon - 按钮图标
    * callback - 按钮触发点击事件时的回调函数
* **layout** - Array  
配置表格数据列, 对象数组, 属性如下  
    * name - 列标题
    * field - 字段名
    * width - 列宽度 (ps:最小像素宽度30px)
    * align - 列文字对齐方向
    * sort - 列数据是否可排序
    * searchType - 查询数据类型, 只有设置了该属性的列字段才会参与数据查询
    * click(fn) - 列数据可点击, 回调函数
    * format(fn) - 列数据格式化函数, 传入行数据, 返回处理后的字符串
* **data** - Array | Object  
配置表格数据源, 该字段有两种类型:  
    * Array - 数据对象数组, 前端数据, 假分页
    * Object - 远程数据源对象, 有type和value两个属性, type值为"URL", value值为远程地址, 真分页
* **key** - Object  
转换前后端数据字段的map对象, **该对象**的key为后端字段, value为前端字段
* **search** - Object  
初始化查询功能, 生成查询按钮(工具栏里)和查询面板  
只有配置了该字段才会检索查询字段, 属性如下  
    * id - 查询按钮ID
    * name - 查询按钮名称
    * index - 查询按钮在工具栏中的位置
    * url(必填) - 查询请求地址
    * items - 查询字段配置, 其属性如下
        * name - 字段名称
        * field - 字段键值
        * type - 查询类型
    * callback(fn) - 查询请求成功后的回调函数, 接收查询数据作为参数
* **trEvent** - Array  
设置表格行事件, 对象数组, 对象属性如下  
    * type - 事件类型
    * callback - 事件触发时的回调函数
* **formData** - Object (不推荐使用)  
在使用远程数据源时, 发送数据请求时, 可配置的额外字段(历史遗留接口, 兼容查询功能)