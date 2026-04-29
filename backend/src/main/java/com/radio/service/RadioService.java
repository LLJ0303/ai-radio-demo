package com.radio.service;

import com.radio.pojo.RecommendResponse;

public interface RadioService {
    RecommendResponse getRecommendation(String userId);
}
