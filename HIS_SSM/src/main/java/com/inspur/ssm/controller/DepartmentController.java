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
        String departid = request.getParameter("departid");
        String name = request.getParameter("name");
        
        Map<String, Object> params = new HashMap<>();
        if (StringUtil.isNotEmptyString(departid)) {
            params.put("departid", departid);
        }
        if (StringUtil.isNotEmptyString(name)) {
            params.put("name", name);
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

    @RequestMapping("/toUpdate")
    public String toUpdate(HttpServletRequest request) {
        String id = request.getParameter("id");
        Department dept = departmentService.selectByPrimaryKey(id);
        request.setAttribute("dept", dept);
        return "deptUpdate";
    }

    @RequestMapping("/update")
    public String update(HttpServletRequest request, Department dept) {
        Department oldDept = departmentService.selectByPrimaryKey(dept.getDepartid());
        if (oldDept == null) {
            request.setAttribute("message", "科室不存在");
            return "deptUpdate";
        }
        oldDept.setName(dept.getName());
        oldDept.setUserid(dept.getUserid());
        departmentService.updateByPrimaryKey(oldDept);
        return "redirect:/department/queryDeptList";
    }

    @RequestMapping("/delete")
    public String delete(HttpServletRequest request) {
        String id = request.getParameter("id");
        if (StringUtil.isNotEmptyString(id)) {
            departmentService.deleteByPrimaryKey(id);
        }
        return "redirect:/department/queryDeptList";
    }
}
