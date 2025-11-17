package com.ptit.api;


import com.ptit.model.dto.FieldDTO;
import com.ptit.service.FieldService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/fields")
public class FieldAPI {

    @Autowired
    private FieldService fieldService;

    @PutMapping("/{id}/status")
    private ResponseEntity<FieldDTO> updateStatus(@RequestBody Map<String, String> body,
                                                  @PathVariable String id){
        String status = body.get("status");
        return ResponseEntity.ok(fieldService.updateNewStatus(status,id));
    }
}
