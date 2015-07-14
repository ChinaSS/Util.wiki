Typeahead
==========
功能简介
根据输入内容自动匹配搜索结果,依赖`jQuery`,`bootstrap`等
##API
###公共函数
**Typeahead(config)**  
初始化函数,config请参考下方参数列表
###参数列表

* **id(必填)** - 类型:String  
定位页面元素锚点, 初始化组件的唯一标示
* **btn** - 类型:String  
不设置该属性, 则不启用按钮  
设置该属性, 则启用按钮, 属性值为按钮名称

|data|object,string|null|JSON对象或是数据URL地址|
|lazyMatch|boolean|true|是否启用延迟匹配,优化查询性能|
|filter|boolean|false|是否启用前端匹配筛选|
|key|obj|{id:"id",data:"data"}|数据对象字段转换,替换原有字段|
|dataFormat|obj|null|自定义每列的数据显示格式的对象数组,每个对象定义一列数据,对象字段key为转换后的字段名|
|callback|function|null|处理选中数据的回调函数,接受一个数据参数|