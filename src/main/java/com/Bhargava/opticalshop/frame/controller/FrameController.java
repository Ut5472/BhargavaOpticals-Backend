package com.bhargava.opticalshop.frame.controller;

import com.bhargava.opticalshop.frame.service.FrameService;
import com.bhargava.opticalshop.frame.service.IFrameService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/frames")
public class FrameController {
    private  IFrameService frameService;
    public FrameController(IFrameService frameService){
        this.frameService = frameService;
    }

    @GetMapping("/suggestions")
    public List<String> getSuggestions( @RequestParam String field,
                                        @RequestParam String query,
                                        @RequestParam(required = false) String brand,
                                        @RequestParam(required = false) String frameType,
                                        @RequestParam(required = false) String modelNumber,
                                        @RequestParam(required = false) String series,
                                        @RequestParam(required = false) String colour){
        List<String> options = frameService.getSuggestions(
                field, query, brand, frameType,modelNumber,series,colour
        );
        return null;
    }
}
