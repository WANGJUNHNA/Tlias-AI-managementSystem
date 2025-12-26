package com.itheima.controller;

import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Emp;
import com.itheima.pojo.Result;
import com.itheima.service.EmpService;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

//员工管理的Controller
//@Slf4j
@RequestMapping("/emps")//映射路径，作用：告诉SpringMVC当前Controller类映射的请求路径
@RestController
public class EmpController {
    private static final org.slf4j.Logger log  = LoggerFactory.getLogger(EmpController.class);

    @Autowired //自动注入作用：自动从Spring容器中获取指定的bean
    private EmpService empService;

    /*
    * 分页查询员工信息
    * */
/*    @GetMapping
    public Result page(@RequestParam(defaultValue = "1") Integer page,//默认值1
                       @RequestParam (defaultValue = "10") Integer pageSize,//默认值10
                       String name, Integer gender,
                       @DateTimeFormat (pattern = "yyyy-MM-dd") LocalDate begin,
                       @DateTimeFormat (pattern = "yyyy-MM-dd") LocalDate end){//确定前端传递过来的时间格式
        log.info("分页查询员工信息，参数：page={},pageSize={},name={},gender={},begin={},end={}",page,pageSize,name,gender,begin,end);
        PageResult<Emp> pageResult =  empService.page(page,pageSize);
        return Result.success(pageResult);//返回结果
    }*/
    @GetMapping
    public Result page(EmpQueryParam empQueryParam ){//确定前端传递过来的时间格式
        log.info("分页查询员工信息，参数：page={}",empQueryParam);
        PageResult<Emp> pageResult =  empService.page(empQueryParam);
        return Result.success(pageResult);//返回结果
    }


    //新增员工
    //@RequestBody 是 Spring 框架中用于处理 HTTP 请求体的核心注解，主要作用是 将前端传来的 JSON/XML 等格式的请求体数据，自动转换为 Java 对象（这里是 Emp 员工对象），方便后端直接使用
    @PostMapping
    public Result save(@RequestBody Emp emp){
        log.info("保存员工信息，参数：{}",emp);
        empService.save(emp);
        return Result.success();
    }

    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids){
        log.info("批量删除员工信息，参数：{}",ids);
        empService.delete(ids);
        return Result.success();
    }

    /*
    *根据ID来查询员工信息
    * */
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("根据ID查询员工信息，参数：{}",id);
        Emp emp = empService.getInfo(id);
        return Result.success(emp);
    }

    /*
    * 修改员工
    * */
    @PutMapping
    public Result update(@RequestBody Emp emp){
        log.info("修改员工信息，参数：{}",emp);
        empService.update(emp);
        return Result.success();
    }
}
