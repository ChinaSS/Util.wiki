##InputSelect
>输入框信息选择组件, 用于在输入框上处理各种信息选择操作, 其功能如下:
* 单项信息选择, 即select功能
* 多项信息选择, 即checkbox功能
* 树状信息选择, 并提供文本检索功能

###调用示例：
```javascript
  require(["baseDialog"],function(baseDialog){
     //为弹出框增加操作按钮
     var buttons = [];
     buttons.push(
         {name:"确定",callback:function(){
             //此处写扩展代码

         }}
     );
     var dialog = baseDialog({
                id:"TestDialog",
                cache:false,                 //是否缓存，默认为true
                title:"测试窗口",
                width:"400px",
                height:"100px",
                dialogSize:"",               //modal-lg或modal-sm
                body:"窗口中间内容",
                buttons:buttons
            });
     //可以通过返回的dialog对象调用相关方法
     dialog.setBody("修改内容");
 })
```
###Config对象
|  属性名称  |  是否必选  |             说明             |
| :--------:| :---: |:-----------------------------------:|
|id         | 必选 |模态框id，同一页面不可重复|
|cache      | 必选 |是否缓存，默认true|
|title      | 必选 |dialog标题|
|width      | 必选 |自定义宽度|
|height     | 必选 |自定义高度|
|dialogSize | 必选 |modal-lg或modal-sm|
|body       | 必选 |dialog中间部分内容|
|buttons    | 必选 |操作按钮数组，见`buttons`|