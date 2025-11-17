package com.ptit.controller;


import com.ptit.model.dto.FieldDTO;
import com.ptit.service.FieldService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller(value = "homeControllerOfAdmin")
public class FieldMangeController {
    @Autowired
    private FieldService fieldService;

    @GetMapping("/admin/field-list")
    private ModelAndView fieldMange() {
        ModelAndView mav = new ModelAndView("/admin/PitchManage");
        List<FieldDTO> result = fieldService.findAll();
        mav.addObject("fields", result);
        return mav;
    }


}
