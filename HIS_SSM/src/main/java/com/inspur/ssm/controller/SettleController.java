package com.inspur.ssm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import javax.servlet.http.HttpServletRequest;
import com.inspur.ssm.pojo.CostSettleDetails;
import com.inspur.ssm.mapper.CostSettleDetailsMapper;
import com.inspur.ssm.util.Page;
import com.inspur.ssm.util.StringUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/settle")
public class SettleController {

    @Autowired
    private CostSettleDetailsMapper costSettleDetailsMapper;

    @RequestMapping("/querySettleList")
    public String querySettleList(HttpServletRequest request) {
        String memberid = request.getParameter("memberid");
        
        Map<String, Object> params = new HashMap<>();
        if (StringUtil.isNotEmptyString(memberid)) {
            params.put("memberid", memberid);
        }

        Long totalCount = costSettleDetailsMapper.getCounts(params);
        Page page = new Page();
        String pageNo = request.getParameter("pageNo");
        if (StringUtil.isNotEmptyString(pageNo)) {
            page.setPageNo(Integer.parseInt(pageNo));
        }
        page.setTotalCount(totalCount);
        
        params.put("startIndex", page.getStartIndex());
        params.put("pageSize", page.getPageSize());
        
        List<CostSettleDetails> settleList = costSettleDetailsMapper.getSettleList(params);
        
        request.setAttribute("settleList", settleList);
        request.setAttribute("page", page);
        return "settleList";
    }

    @RequestMapping("/toUpdate")
    public String toUpdate(HttpServletRequest request) {
        String id = request.getParameter("id");
        CostSettleDetails settle = costSettleDetailsMapper.selectByPrimaryKey(id);
        request.setAttribute("settle", settle);
        return "settleUpdate";
    }

    @RequestMapping("/update")
    public String update(HttpServletRequest request, CostSettleDetails settle) {
        CostSettleDetails oldSettle = costSettleDetailsMapper.selectByPrimaryKey(settle.getId());
        if (oldSettle == null) {
            request.setAttribute("message", "结算记录不存在");
            request.setAttribute("settle", settle);
            return "settleUpdate";
        }
        oldSettle.setMemberid(settle.getMemberid());
        oldSettle.setRoid(settle.getRoid());
        oldSettle.setSettleamount(settle.getSettleamount());
        oldSettle.setUserid(settle.getUserid());
        costSettleDetailsMapper.updateByPrimaryKey(oldSettle);
        return "redirect:/settle/querySettleList";
    }
}
