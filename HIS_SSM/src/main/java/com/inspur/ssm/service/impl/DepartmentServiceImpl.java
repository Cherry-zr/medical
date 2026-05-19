package com.inspur.ssm.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.inspur.ssm.mapper.DepartmentMapper;
import com.inspur.ssm.pojo.Department;
import com.inspur.ssm.service.DepartmentService;
import java.util.List;
import java.util.Map;

@Service("departmentService")
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentMapper departmentMapper;

    @Override
    public Long getCounts(Map<String, Object> params) {
        return departmentMapper.getCounts(params);
    }

    @Override
    public List<Department> getDeptList(Map<String, Object> params) {
        return departmentMapper.getDeptList(params);
    }

    @Override
    public List<Department> getAllDept() {
        return departmentMapper.getAllDept();
    }

    @Override
    public Department selectByPrimaryKey(String departid) {
        return departmentMapper.selectByPrimaryKey(departid);
    }

    @Override
    public int insert(Department dept) {
        return departmentMapper.insert(dept);
    }

    @Override
    public int updateByPrimaryKey(Department dept) {
        return departmentMapper.updateByPrimaryKey(dept);
    }

    @Override
    public int deleteByPrimaryKey(String departid) {
        return departmentMapper.deleteByPrimaryKey(departid);
    }
}