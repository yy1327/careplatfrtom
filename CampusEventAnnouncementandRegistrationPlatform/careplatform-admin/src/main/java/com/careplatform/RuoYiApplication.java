package com.careplatform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

/**
 * 启动程序
 * 
 * @author ruoyi
 */
@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
public class RuoYiApplication
{
    public static void main(String[] args)
    {
        // System.setProperty("spring.devtools.restart.enabled", "false");
        SpringApplication.run(RuoYiApplication.class, args);
        System.out.println("校园活动发布与报名平台启动成功");
        System.out.println(" _____   ___  ______ ___________ _       ___ ___________ ______________  ___");
        System.out.println("/  __ \\ / _ \\ | ___ \\  ___| ___ \\ |     / _ \\_   _|  ___|  _  | ___ \\  \\/  |");
        System.out.println("| /  \\// /_\\ \\| |_/ / |__ | |_/ / |    / /_\\ \\| | | |_  | | | | |_/ / .  . |");
        System.out.println("| |    |  _  ||    /|  __||  __/| |    |  _  || | |  _| | | | |    /| |\\/| |");
        System.out.println("| \\__/\\| | | || |\\ \\| |___| |   | |____| | | || | | |   \\ \\_/ / |\\ \\| |  | |");
        System.out.println(" \\____/\\_| |_/\\_| \\_\\____/\\_|   \\_____/\\_| |_/\\_/ \\_|    \\___/\\_| \\_\\_|  |_/");
    }
}
