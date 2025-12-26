package com.itheima.service;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.LoginInfo;
import com.itheima.pojo.PageResult;

import java.util.List;

//员工管理业务接口
public interface EmpService {

    void save(Emp emp);


    /*
    * 批量删除员工信息
    * */
    void delete(List<Integer> ids);
    /*
    * 分页查询
    * */
    //PageResult<Emp> page(Integer page, Integer pageSize);
    PageResult page(EmpQueryParam empQueryParam);

    //根据ID查询员工信息
    Emp getInfo(Integer id);

    //修改员工信息
    void update(Emp emp);

    LoginInfo login(Emp emp);
}
