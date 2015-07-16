##功能说明
在弹出窗口中, 对多类型数据进行组合筛选, 主要功能如下

1. 多类型数据同时筛选
2. 可配置单选/多选
3. 提供某一范围内的数据筛选和查询
4. 动态配置选中数据

##API
###公共函数
**DataSelect(config)**  
组件内部为单例实现, 该函数作用为覆盖配置并显示数据选择窗口  
**DataSelect.getData( id [, type, dataId ])**  
获取指定id的选中数据, 参数具体含义:

    * id - 组件页面元素锚点ID, 具有唯一标识
    * type - 指定数据类型
    * dataId - 指定数据ID
##参数列表
|参数名称|类型|默认值|详细描述|
|:-----:|:-----:|:------:|:------:|
|id|String|必填|用于缓存数据的id,通常为当前触发元素id|
|tagData|Array|必填|用于选择的数据类型|
|multi|Boolean|false|单选or多选|
|title|String|"数据选择"|弹出框title,说明当前插件功能|
|height|String|"320px"|弹出框自身高度|
|width|String|"800px"|弹出框body宽度|
|hideTag|Boolean|false|只有一个标签(类别)时是否隐藏标签|
|realTimeData|Boolean|false|加载左侧树时,是否强制刷新数据|
|dataRefill|Boolean|false|数据初始化时,是否回填上次选中数据|
|simpleReturnData|Boolean|false|替换默认数据映射集对象,返回简单数据数组和数据映射集对象|
|callback|Function|undefined|处理选中数据的回调函数,接受返回数据作为参数|
**参数使用**
```javascript
DataSelect({
    id : id, 
    multi : false, 
    title : "数据选择",
    height : "320px",
    width : "800px",
    tagData : ["user","role"], //参考可选数据类型
    hideTag : false,
    realTimeData : false,
    dataRefill : true,
    simpleData : false,
    callback : function(data){} //若simpleData为true,则接受两个参数
});
```
**可选数据类型**
> user,role,group,post,dept

##API
以DataSelect接受模块返回对象

**DataSelect( config )**
调用数据选择插件,初始化配置
> config参数详细说明请参照上方[参数列表](#参数列表)

**DataSelect.getData( dataId [, type, id ])**
根据指定条件获取选中数据
> `DataSelect.getData( dataId )` 获取id为dataId的实例的所有选中数据
> `DataSelect.getData( dataId, type )` 获取id为dataId的实例的type类型的选中数据
> `DataSelect.getData( dataId, type, id )` 获取id为dataId的实例的type类型数据中指定id的一条数据