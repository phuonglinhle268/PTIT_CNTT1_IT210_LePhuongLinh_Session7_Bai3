package org.example.java_web_session7_bai3.config;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class WebInit extends AbstractAnnotationConfigDispatcherServletInitializer {

    @Override
    protected Class<?>[] getRootConfigClasses() {
        return new Class<?>[0];
    }

    @Override
    protected Class<?>[] getServletConfigClasses() {

        return new Class<?>[]{AppConfig.class};
    }

    @Override
    protected String[] getServletMappings() {
        return new String[]{"/"};
    }

    //bài 3
    //Cấu hình upload file - giới hạn dung lượng gửi file
    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration) {
        MultipartConfigElement multipartConfig = new MultipartConfigElement(
                "C:/RikkeiFood_Temp/", // nơi lưu file theo đề
                5 * 1024 * 1024,       // max file size = 5MB
                10 * 1024 * 1024,      // max request size = 10MB
                0
        );
        registration.setMultipartConfig(multipartConfig);
    }
}


