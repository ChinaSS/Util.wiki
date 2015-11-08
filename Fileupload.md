# 附件配置
>目前未提供前端UI，修改`pd_web_fileupload_config`表中的`base_dir`字段即可设置附件要上传的根目录;
>例如`d:\swordfileupload\`;  


# 单附件上传
## 使用样例
```javascript
require(['PDUtilDir/fileupload/singleFileUpload'],function(SFU){
    var settings = {
        placeAt:"imageUpload",
        data:"fe2499ad9be69f048c16da19108e2ec4",
        onDeletedFile:function(file){

        },
        onUploadSuccess:function(file){

        }
    };
    SFU.init(settings);
});
```
## 附件配置对象
|  属性名称  |  类型  |             说明             |
| :--------:| :---: |:-----------------------------------:|
|placeAt    | String/DOM |必选，把附件上传组件放在指定容器的id，可为`DOM对象`|
|data       | String |可选，已经上传的附件id|
|fileMiddleDir| String |可选，基于`base_dir`的目录路径，用于按模块存放附件；例如：`system/org/`|
|fileNumLimit | int |可选，默认值：undefined， 验证文件总数量, 超出则不允许加入队列。|
|fileSizeLimit| int |[可选] [默认值：undefined] 验证文件总大小是否超出限制, 超出则不允许加入队列。|
|fileSingleSizeLimit| int |[可选] [默认值：undefined] 验证单个文件大小是否超出限制, 超出则不允许加入队列。|
|accept       | array |[可选] [默认值：null] 指定接受哪些类型的文件。 具体设置可参看webUploader的[API](http://fex-team.github.io/webuploader/doc/index.html)|



## 事件
>在配置对象中配置

|名称|参数|说明|
|:---:|:---:|:---|
|onDeletedFile  | file | 可通过`file.swordFileId`拿到附件id，this为附件上传组件对象 |
|onUploadedFile| file| 可通过`file.swordFileId`拿到附件id，this为附件上传组件对象|

<br/>

---

# 多附件上传
```javascript
require(['PDUtilDir/fileupload/multiFileUpload'],function(MFU){
    var settings = {
        placeAt:"attachContent",
        data:["5a50d697c0af806aa01e06120d04f977","6c01e4492f264befab4c0532811f8dff"],
        onDeletedFile:function(file,savedFilesId){

        },
        onUploadSuccess:function(file,savedFilesId){

        }
    };
    MFU.init(settings);
});
```

## 附件配置对象
|  属性名称  |  类型  |             说明             |
| :--------:| :---: |:-----------------------------------:|
|placeAt    | String/DOM |必选，把附件上传组件放在指定容器的id，可为`DOM对象`|
|data       | String |可选，已经上传的附件id|
|fileMiddleDir| String |可选，基于`base_dir`的目录路径，用于按模块存放附件；例如：`system/org/`|
|allowUpload| boolean |[可选] [默认值：true]，是否允许上传附件|
|fileNumLimit | int |[可选] [默认值：undefined]， 验证文件总数量, 超出则不允许加入队列。|
|fileSizeLimit| int |[可选] [默认值：undefined] 验证文件总大小是否超出限制, 超出则不允许加入队列。|
|fileSingleSizeLimit| int |[可选] [默认值：undefined] 验证单个文件大小是否超出限制, 超出则不允许加入队列。|
|accept       | array |[可选] [默认值：null] 指定接受哪些类型的文件。 具体设置可参看webUploader的[API](http://fex-team.github.io/webuploader/doc/index.html)|


## 事件
>在配置对象中配置

|名称|参数|说明|
|:---:|:---:|:---|
|onDeletedFile  | file，savedFilesId | 可通过`file.swordFileId`拿到附件id，可通过`savedFilesId.join(";")`拿到已经上传成功的附件ID字符串;this为当前行对象 |
|onUploadSuccess| file，savedFilesId | 可通过`file.swordFileId`拿到附件id，可通过`savedFilesId.join(";")`拿到已经上传成功的附件ID字符串;this为附件上传组件对象；每上传成功一个附件就会触发 |
