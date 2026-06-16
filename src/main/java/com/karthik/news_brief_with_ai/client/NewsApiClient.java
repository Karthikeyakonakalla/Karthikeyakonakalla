package com.karthik.news_brief_with_ai.client;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.ServletRegistration;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class NewsApiClient {

    @Value("${news.api.key}")
    private String apiKey;

    @Value("${news.api.base.url}")
    private String baseUrl;

    @Value("${news.api.default.country}")
    private String defaultCountry;

    private String 


    public NewsApiResponse getTopHeadlines()
    {

    }

}
