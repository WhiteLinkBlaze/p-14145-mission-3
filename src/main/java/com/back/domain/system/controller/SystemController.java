package com.back.domain.system.controller;

import java.io.File;
import java.io.IOException;
import java.util.Properties;


public class SystemController {
    private final Properties props;
    public SystemController() {
        this.props = new Properties();
        try{
            props.load(getClass().getResourceAsStream("/config.properties"));
            File folder = new File(props.getProperty("folder.path"));
            if (!folder.exists()) {
                folder.mkdirs(); // 첫 실행 시 폴더 생성
            }
        }
        catch (IOException e)
        {
            throw new RuntimeException("sysCtrl: ioE", e);
        }
    }
    public String get(String key) {
        return props.getProperty(key);
    }
}
