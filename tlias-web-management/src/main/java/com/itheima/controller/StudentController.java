package com.itheima.controller;

import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.pojo.Student;
import com.itheima.pojo.StudentQueryParam;
import com.itheima.service.StudentService;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {
    private static final org.slf4j.Logger log  = LoggerFactory.getLogger(StudentController.class);

    @Autowired
    private StudentService studentService;

    //添加学生
    @PostMapping
    public Result save(Student student){
        log.info("添加学生，参数：{}",student);
        studentService.save(student);
        return Result.success();
    }

    //条件分页查询
    @GetMapping
    public Result page(StudentQueryParam studentQueryParam){
        log.info("分页查询，参数：{}",studentQueryParam);
        PageResult pageResult = studentService.page(studentQueryParam);
        return Result.success(pageResult);
    }

    //根据ID查询学生信息
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        Student student = studentService.getInfo(id);
        return Result.success(student);
    }

    //修改学生信息
    @PutMapping
    public Result update(Student student){
        log.info("修改学生信息，参数：{}",student);
        studentService.update(student);
        return Result.success();
    }

    //删除学生信息
    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable Integer ids){
        log.info("删除学生信息，参数：{}",ids);
        studentService.delete(ids);
        return Result.success();
    }

    //违纪处理
    @PutMapping("/violation/{id}/{score}")
    public Result violation(@PathVariable Integer id,@PathVariable Integer score){
        studentService.violationHandle(id, score);
        return Result.success();
    }
}
