package com.inspur.ssm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import javax.servlet.http.HttpServletRequest;
import com.inspur.ssm.pojo.Drugs;
import com.inspur.ssm.service.DrugsService;
import com.inspur.ssm.util.Page;
import com.inspur.ssm.util.StringUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/drugs")
public class DrugsController {

    @Autowired
    private DrugsService drugsService;

    @RequestMapping("/queryDrugsList")
    public String queryDrugsList(HttpServletRequest request) {
        String drugsname = request.getParameter("drugsname");
        
        Map<String, Object> params = new HashMap<>();
        if (StringUtil.isNotEmptyString(drugsname)) {
            params.put("drugsname", drugsname);
        }

        Long totalCount = drugsService.getCounts(params);
        Page page = new Page();
        String pageNo = request.getParameter("pageNo");
        if (StringUtil.isNotEmptyString(pageNo)) {
            page.setPageNo(Integer.parseInt(pageNo));
        }
        page.setTotalCount(totalCount);
        
        params.put("startIndex", page.getStartIndex());
        params.put("pageSize", page.getPageSize());
        
        List<Drugs> drugsList = drugsService.getDrugsList(params);
        
        request.setAttribute("drugsList", drugsList);
        request.setAttribute("page", page);
        return "drugsList";
    }

    @RequestMapping("/queryDrugsStor")
    public String queryDrugsStor(HttpServletRequest request) {
        String drugsname = request.getParameter("drugsname");
        
        Map<String, Object> params = new HashMap<>();
        if (StringUtil.isNotEmptyString(drugsname)) {
            params.put("drugsname", drugsname);
        }

        Long totalCount = drugsService.getCounts(params);
        Page page = new Page();
        String pageNo = request.getParameter("pageNo");
        if (StringUtil.isNotEmptyString(pageNo)) {
            page.setPageNo(Integer.parseInt(pageNo));
        }
        page.setTotalCount(totalCount);
        
        params.put("startIndex", page.getStartIndex());
        params.put("pageSize", page.getPageSize());
        
        List<Drugs> drugsList = drugsService.getDrugsList(params);
        
        request.setAttribute("drugsList", drugsList);
        request.setAttribute("page", page);
        return "drugsStor";
    }
}