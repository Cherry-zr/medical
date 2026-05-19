package com.inspur.ssm.service;

import com.inspur.ssm.pojo.Doctors;
import java.util.List;
import java.util.Map;

public interface DoctorsService {
    Long getCounts(Map<String, Object> params);
    List<Doctors> getDoctorList(Map<String, Object> params);
    List<Map<String, Object>> getDoctorsByDept(String departid);
    Doctors selectByPrimaryKey(String docid);
    int updateByPrimaryKey(Doctors doctor);
    int deleteByPrimaryKey(String docid);
}
