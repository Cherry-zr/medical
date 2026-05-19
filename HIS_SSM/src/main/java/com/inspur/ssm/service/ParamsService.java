package com.inspur.ssm.service;

import java.util.List;
import java.util.Map;

public interface ParamsService {
    List<Map<String, Object>> getCode(String code, boolean flag, String order);
    String getParamName(String code, String value);
}