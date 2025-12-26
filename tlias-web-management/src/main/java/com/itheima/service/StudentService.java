package com.itheima.service;

import com.itheima.pojo.PageResult;
import com.itheima.pojo.Student;
import com.itheima.pojo.StudentQueryParam;
import org.springframework.stereotype.Service;

@Service
public interface StudentService {
    //添加学生
    void save(Student student);


    //分页查询
    PageResult page(StudentQueryParam studentQueryParam);

    //根据ID查询学生信息（查询回显）
    Student getInfo(Integer id);

    //修改学生信息
    void update(Student student);

    //删除学生信息
    void delete(Integer id);

    //学生违纪处理
    void violationHandle(Integer id, Integer socre);
}
