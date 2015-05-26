GridDialog
==========
GridDialog功能简介
##样例效果
[在线Demo地址](http://chinass.github.io/Util/#GridDialogDemo)
##样例代码
**GridDialogDemo.js**
```javascript
define(["PDUtilDir/gridDialog","jquery"],function(gridDialog,$){
    var config = {
        id:"DemoOne",
        placeAt:"DemoGirdDivId",                    //存放Grid的容器ID
        pageSize:5,                                 //一页多少条数据
        hidden:false,                               //表格是否可隐藏，只显示标题，默认false
        index:"checkbox",                           //首列为单选[radio]还是多选[checkbox],默认checkbox
        layout:[
            {name:"姓名",field:"Name",sort:true,click:function(e){
                console.log(e.data);
            }},
            {name:"性别",field:"Sex",sort:"asc"},
            {name:"电话",field:"Phone",style:"width:10%;"},
            {name:"邮件",field:"Email"},
            {name:"地址",field:"Address",format:function(obj){
                //console.log(obj);
                return "BJ"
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
    $("#gridDialogId").on("click",function(){
        gridDialog({
            title : "GridDialog",
            setting : config,
            callback : function(data){
                var text = [];
                for(var i=data.length;i--;){
                    text.push("我是 "+data[i].name+"\n");
                }
                console.log(text.join(""));
            }
        });
    });
});
```
##API说明
通过javascript函数调用gridDialog:
```javascript
gridDialog(config);
```
###config参数
|名称|类型|默认值|描述|
|:--|:--|:--|:--|
|title|string|null|GridDialog title|
|setting|object|null|详见[Grid参数对象](Grid)|
|callback|function|null|数据回调处理函数,接受一个data参数|