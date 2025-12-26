package com.itheima.pojo;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
//分页查询员工信息参数
public class EmpQueryParam {
    private Integer page;//当前页码
    private Integer pageSize;//每页记录数
    private String name;//查询条件：员工姓名
    private Integer gender;//查询条件：员工性别
    @DateTimeFormat(pattern = "yyyy-MM-dd")//确定前端传递过来的时间格式
    private LocalDate begin;//查询条件：入职日期开始
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate end;//查询条件：入职日期结束

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getGender() {
        return gender;
    }

    public void setGender(Integer gender) {
        this.gender = gender;
    }

    public LocalDate getBegin() {
        return begin;
    }

    public void setBegin(LocalDate begin) {
        this.begin = begin;
    }

    public LocalDate getEnd() {
        return end;
    }

    public void setEnd(LocalDate end) {
        this.end = end;
    }
}
