package com.inspur.ssm.mapper;

import com.inspur.ssm.pojo.Department;
import java.util.List;
import java.util.Map;

public interface DepartmentMapper {
    int deleteByPrimaryKey(String departid);

    int insert(Department record);

    int insertSelective(Department record);

    Department selectByPrimaryKey(String departid);

    int updateByPrimaryKeySelective(Department record);

    int updateByPrimaryKey(Department record);

    List<Department> getDeptList(Map<String, Object> params);

    Long getCounts(Map<String, Object> params);

    List<Department> getAllDept();
}