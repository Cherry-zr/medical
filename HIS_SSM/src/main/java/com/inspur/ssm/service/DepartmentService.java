package com.inspur.ssm.service;

import com.inspur.ssm.pojo.Department;
import java.util.List;
import java.util.Map;

public interface DepartmentService {
    Long getCounts(Map<String, Object> params);
    List<Department> getDeptList(Map<String, Object> params);
    List<Department> getAllDept();
    Department selectByPrimaryKey(String departid);
    int insert(Department dept);
    int updateByPrimaryKey(Department dept);
    int deleteByPrimaryKey(String departid);
}