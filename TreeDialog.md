TreeDialog
==========
TreeDialog
##样例效果
[在线Demo地址](http://chinass.github.io/Util/#TreeDialogDemo)
##样例代码
**TreeDialogDemo.js**
```javascript
define(["PDUtilDir/treeDialog","jquery"],function(treeDialog,$){
    var nodeObj;    /* treeDialog所需数据, JSON对象 or 数据url地址 */

    /* 获取数据 */

    $("#treeDialogId").on("click",function(){
        treeDialog({    /* 初始化treeDialog */
            title : "TreeDialog",
            data : nodeObj,
            selectMulti : true,
            callback : function(data){
                var text = [];
                for(var i=data.length;i--;){
                    text.push("我是 "+data[i].name+"\n");
                }
                console.log(text.join(""));
            },
            setting : {
                view : {
                    showIcon : true 
                }
            }
        });
    });
});
```
##API说明
通过javascript函数调用TreeDialog:
```javascript
treeDialog(config);
```
###config参数
|名称       |类型             |默认值 |描述                                   |
|:--------- |:--------------- |:----- |:------------------------------------|
|title      |string           |null   |TreeDialog title                     |
|treeId     |string           |null   |ztree ID                             |
|isCache    |boolean          |true   |是否启用tree数据缓存                   |
|data       |object , string  |null   |JSON对象或是数据URL地址                |
|selectMulti|boolean          |false  |是否启用tree数据多选功能               |
|callback   |function         |null   |选中数据回调处理函数,仅接受一个数据参数  |