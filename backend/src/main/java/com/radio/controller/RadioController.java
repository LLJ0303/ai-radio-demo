package com.radio.controller;

import com.radio.pojo.RecommendResponse;
import com.radio.service.RadioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/radio")
@CrossOrigin(origins = "*")
public class RadioController {

    @Autowired
    private RadioService radioService;

    /**
     * 获取 AI 推荐
     */
    @GetMapping("/recommend")
    public RecommendResponse recommend(@RequestParam(defaultValue = "default") String userId) {
        return radioService.getRecommendation(userId);
    }

    /**
     * 健康检查
     */
    @GetMapping("/ping")
    public String ping() {
        return "🎵 AI Radio is playing...";
    }
}
