package com.inspur.ssm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import javax.servlet.http.HttpServletRequest;
import com.inspur.ssm.pojo.Doctors;
import com.inspur.ssm.service.DoctorsService;
import com.inspur.ssm.service.DepartmentService;
import com.inspur.ssm.util.Page;
import com.inspur.ssm.util.StringUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/doctor")
public class DoctorController {

    @Autowired
    private DoctorsService doctorsService;

    @Autowired
    private DepartmentService departmentService;

    @RequestMapping("/queryDoctorList")
    public String queryDoctorList(HttpServletRequest request) {
        String docname = request.getParameter("docname");
        String departid = request.getParameter("departid");
        
        Map<String, Object> params = new HashMap<>();
        if (StringUtil.isNotEmptyString(docname)) {
            params.put("docname", docname);
        }
        if (StringUtil.isNotEmptyString(departid)) {
            params.put("departid", departid);
        }

        Long totalCount = doctorsService.getCounts(params);
        Page page = new Page();
        String pageNo = request.getParameter("pageNo");
        if (StringUtil.isNotEmptyString(pageNo)) {
            page.setPageNo(Integer.parseInt(pageNo));
        }
        page.setTotalCount(totalCount);
        
        params.put("startIndex", page.getStartIndex());
        params.put("pageSize", page.getPageSize());
        
        List<Doctors> doctorList = doctorsService.getDoctorList(params);
        
        request.setAttribute("doctorList", doctorList);
        request.setAttribute("deptList", departmentService.getAllDept());
        request.setAttribute("page", page);
        return "doctorList";
    }
}