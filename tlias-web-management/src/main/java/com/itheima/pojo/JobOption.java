package com.itheima.pojo;

import java.util.List;

//职位数据
public class JobOption {
    private List jobList;
    private List dataList;

    public JobOption() {
    }

    public JobOption(List jobList, List datalist) {
        this.jobList = jobList;
        this.dataList = datalist;
    }

    public List getJobList() {
        return jobList;
    }

    public void setJobList(List jobList) {
        this.jobList = jobList;
    }

    public List getDataList() {
        return dataList;
    }

    public void setDataList(List dataList) {
        this.dataList = dataList;
    }
}
