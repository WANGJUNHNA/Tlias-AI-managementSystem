package com.itheima.controller;

import com.itheima.pojo.Result;
import com.itheima.utils.AliyunOSSOperator;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.mybatis.logging.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.support.SimpleTriggerContext;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;



@RestController
public class UploadController {
    /*
     * 本地磁盘存储方案
     * */

    private static final org.slf4j.Logger log  = LoggerFactory.getLogger(UploadController.class);
    private static final String UPLOAD_DIR = "D:\\image";
    @PostMapping("/upload")
    public Result upload(String name, Integer age, MultipartFile file) throws IOException {
        log.info("文件上传，参数：name={},age={},file={}",name,age,file);
        if(!file.isEmpty()){
            //获取上传的文件名
            String originalFilename = file.getOriginalFilename();
            //新的文件名
            String extName = originalFilename.substring(originalFilename.lastIndexOf("."));
            String newFileName = UUID.randomUUID().toString().replace("-", "") + extName;
            //拼接完整的文件路径
            File tragetFile = new File(UPLOAD_DIR + newFileName);

            //如果目标目录不存在，则创建
            if (!tragetFile.getParentFile().exists()) {
                tragetFile.getParentFile().mkdirs();
            }
            //保存文件
            file.transferTo(tragetFile);
        }
        return Result.success();
    }

/*    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;
    @PostMapping("/upload")
    public  Result upload(MultipartFile file) throws Exception{
        final org.slf4j.Logger log  = LoggerFactory.getLogger(UploadController.class);
        log.info("文件上传，参数：file={}",file);
        //将文件交给OSS存储服务
        String url = aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        log.info("文件上传成功，返回结果：{}",url);
        return Result.success(url);

    }*/

}
