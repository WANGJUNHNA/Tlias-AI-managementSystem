package com.itheima.controller;

import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.service.ClazzService;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clazzs")
public class ClazzController {
    private static final org.slf4j.Logger log  = LoggerFactory.getLogger(ClazzController.class);

    @Autowired
    private ClazzService clazzService;

    //分页查询
    @GetMapping
    public Result page(ClazzQueryParam clazzQueryParam){
        log.info("分页查询，参数：{}",clazzQueryParam);
        PageResult pageResult = clazzService.page(clazzQueryParam);//分页查询后数据封装到result
        return Result.success(pageResult);
    }

    //新增班级
    @PostMapping
    public Result save(@RequestBody Clazz clazz){
        log.info("新增班级，参数：{}",clazz);
        clazzService.save(clazz);
        return Result.success();
    }

    //根据ID查询回显
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("根据ID查询回显，参数：{}",id);
        Clazz clazz = clazzService.getInfo(id);
        return Result.success(clazz);
    }

    //修改班级
    @PutMapping
    public Result update(@RequestBody Clazz clazz){
        log.info("修改班级，参数：{}",clazz);
        clazzService.update(clazz);
        return Result.success();
    }

    //删除班级
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id){
        log.info("删除班级，参数：{}",id);
        clazzService.delete(id);
        return Result.success();
    }

    //查询所有班级
    @GetMapping("/list")
    public Result list(){
        log.info("查询所有班级");
        return Result.success(clazzService.list());
    }


}
