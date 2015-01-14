#Crop
Crop为图片裁剪组件，遵循AMD标准，依赖`jQuery`、`WebUploader`、`Cropper`

**主要功能点如下：**  
1.裁剪图片  
2.预览裁剪后图片  
3.上传裁剪后图片  

## 样例代码
html
``` html
<div id="cropper"></div>
<button id="submit">确定</button>
```
javascript
```javascript
require(["Crop"], function(Crop){
    //初始化Crop
    var crop = Crop.init({
        //选择器
        id : "#cropper",
        //图片裁剪的宽、高比例，默认16 / 9
        ratio : 16 / 9,
        //图片提交上传地址
        url : "http://localhost:8080/Crop/file",
        //图片上传时额外参数
        formData : {
            "name" : "elva",
            "age" : "18"
        },
        //图片上传成功时
        success : function(file, response) {
            alert("裁剪成功！");
        },
        error : function(file, reason) {
            alert("裁剪失败！");
        }
    });

    //按钮提交
    var oBtn = document.getElementById("submit");
    oBtn.onclick = function() {
        crop.submit();
    }
})
```

# API说明
>通过`Crop.init(config)`即可初始化并得到Crop对象

##Config对象
|  属性  | 是否可选 |               说明                  |参数|
|:-----:|  :---:  |:-----------------------------------:|:----:|
|id     | 必选 |组件存放的容器选择器|
|url   | 必选 |图片上传地址 |  
|ratio| 可选 |图片裁剪的宽、高比例，默认16/9|
|formData|可选| 图片上传时额外参数 |
|success   | 可选 |图片上传成功后回调|file, response|
|error  | 可选 | 图片上传失败后回调 |file, reason|

##方法

|  名称  |               说明                  |参数
| :-----:|:-----------------------------------:| :---: |
|submit |提交   |无
