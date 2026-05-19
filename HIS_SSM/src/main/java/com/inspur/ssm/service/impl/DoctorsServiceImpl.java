package com.inspur.ssm.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.inspur.ssm.mapper.DoctorsMapper;
import com.inspur.ssm.pojo.Doctors;
import com.inspur.ssm.service.DoctorsService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service("doctorsService")
public class DoctorsServiceImpl implements DoctorsService {

    @Autowired
    private DoctorsMapper doctorsMapper;

    @Override
    public Long getCounts(Map<String, Object> params) {
        return doctorsMapper.getCounts(params);
    }

    @Override
    public List<Doctors> getDoctorList(Map<String, Object> params) {
        return doctorsMapper.getDoctorList(params);
    }

    @Override
    public List<Map<String, Object>> getDoctorsByDept(String departid) {
        List<Doctors> list = doctorsMapper.getDoctorsByDept(departid);
        List<Map<String, Object>> result = new ArrayList<>();
        for (Doctors d : list) {
            Map<String, Object> map = new HashMap<>();
            map.put("docid", d.getDocid());
            map.put("name", d.getRealname());
            result.add(map);
        }
        return result;
    }

    @Override
    public Doctors selectByPrimaryKey(String docid) {
        return doctorsMapper.selectByPrimaryKey(docid);
    }

    @Override
    public int updateByPrimaryKey(Doctors doctor) {
        return doctorsMapper.updateByPrimaryKey(doctor);
    }

    @Override
    public int deleteByPrimaryKey(String docid) {
        return doctorsMapper.deleteByPrimaryKey(docid);
    }
}
