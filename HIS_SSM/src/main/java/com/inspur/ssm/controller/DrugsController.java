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
        String drugsid = request.getParameter("drugsid");
        String name = request.getParameter("name");
        
        Map<String, Object> params = new HashMap<>();
        if (StringUtil.isNotEmptyString(drugsid)) {
            params.put("drugsid", drugsid);
        }
        if (StringUtil.isNotEmptyString(name)) {
            params.put("name", name);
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
        String drugsid = request.getParameter("drugsid");
        String name = request.getParameter("name");
        
        Map<String, Object> params = new HashMap<>();
        if (StringUtil.isNotEmptyString(drugsid)) {
            params.put("drugsid", drugsid);
        }
        if (StringUtil.isNotEmptyString(name)) {
            params.put("name", name);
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

    @RequestMapping("/toUpdate")
    public String toUpdate(HttpServletRequest request) {
        String id = request.getParameter("id");
        Drugs drugs = drugsService.selectByPrimaryKey(id);
        request.setAttribute("drugs", drugs);
        return "drugsUpdate";
    }

    @RequestMapping("/update")
    public String update(HttpServletRequest request, Drugs drugs) {
        Drugs oldDrugs = drugsService.selectByPrimaryKey(drugs.getDrugsid());
        if (oldDrugs == null) {
            request.setAttribute("message", "药品不存在");
            request.setAttribute("drugs", drugs);
            return "drugsUpdate";
        }
        oldDrugs.setName(drugs.getName());
        oldDrugs.setPrice(drugs.getPrice());
        oldDrugs.setPurchaseprice(drugs.getPurchaseprice());
        oldDrugs.setNum(drugs.getNum());
        oldDrugs.setSupplyunit(drugs.getSupplyunit());
        oldDrugs.setProductunit(drugs.getProductunit());
        drugsService.updateByPrimaryKey(oldDrugs);
        return "redirect:/drugs/queryDrugsList";
    }

    @RequestMapping("/issue")
    public String issue(HttpServletRequest request) {
        String drugsid = request.getParameter("drugsid");
        String quantity = request.getParameter("quantity");
        if (StringUtil.isEmptyString(drugsid) || StringUtil.isEmptyString(quantity)) {
            return "redirect:/drugs/queryDrugsStor";
        }

        try {
            int num = Integer.parseInt(quantity);
            Drugs drugs = drugsService.selectByPrimaryKey(drugsid);
            if (drugs != null && num > 0 && drugs.getNum() != null && drugs.getNum() >= num) {
                Map<String, Object> params = new HashMap<>();
                params.put("drugsid", drugsid);
                params.put("num", num);
                drugsService.updateStock(params);
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        return "redirect:/drugs/queryDrugsStor";
    }
}
