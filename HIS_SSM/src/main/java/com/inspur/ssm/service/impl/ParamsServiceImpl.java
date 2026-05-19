package com.inspur.ssm.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.inspur.ssm.mapper.ParamsMapper;
import com.inspur.ssm.pojo.Params;
import com.inspur.ssm.service.ParamsService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service("paramsService")
public class ParamsServiceImpl implements ParamsService {

    @Autowired
    private ParamsMapper paramsMapper;

    @Override
    public List<Map<String, Object>> getCode(String code, boolean flag, String order) {
        Map<String, Object> params = new HashMap<>();
        params.put("code", code);
        List<Params> list = paramsMapper.getParamsByCode(params);

        List<Map<String, Object>> result = new ArrayList<>();
        for (Params p : list) {
            Map<String, Object> map = new HashMap<>();
            map.put("value", p.getpValue());
            map.put("name", p.getpName());
            result.add(map);
        }
        return result;
    }

    @Override
    public String getParamName(String code, String value) {
        Map<String, Object> params = new HashMap<>();
        params.put("code", code);
        params.put("value", value);
        return paramsMapper.getParamName(params);
    }
}
