package com.inspur.ssm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import javax.servlet.http.HttpServletRequest;
import com.inspur.ssm.pojo.Department;
import com.inspur.ssm.service.DepartmentService;
import com.inspur.ssm.util.Page;
import com.inspur.ssm.util.StringUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/department")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @RequestMapping("/queryDeptList")
    public String queryDeptList(HttpServletRequest request) {
        String departname = request.getParameter("departname");
        
        Map<String, Object> params = new HashMap<>();
        if (StringUtil.isNotEmptyString(departname)) {
            params.put("departname", departname);
        }

        Long totalCount = departmentService.getCounts(params);
        Page page = new Page();
        String pageNo = request.getParameter("pageNo");
        if (StringUtil.isNotEmptyString(pageNo)) {
            page.setPageNo(Integer.parseInt(pageNo));
        }
        page.setTotalCount(totalCount);
        
        params.put("startIndex", page.getStartIndex());
        params.put("pageSize", page.getPageSize());
        
        List<Department> deptList = departmentService.getDeptList(params);
        
        request.setAttribute("deptList", deptList);
        request.setAttribute("page", page);
        return "deptList";
    }
}