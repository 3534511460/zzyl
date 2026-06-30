package com.zzyl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class ZzylApplication {

    public static void main(String[] args) {
        SpringApplication.run(ZzylApplication.class, args);
        log.info("""
                \s
                |       (♥◠‿◠)ﾉﾞ  项目启动成功   ლ(´ڡ`ლ)ﾞ
                |      _    ___      _    ____ _____ _   _ _____\s
                |     / \\  |_ _|    / \\  / ___| ____| \\ | |_   _|
                |    / _ \\  | |    / _ \\| |  _|  _| |  \\| | | | \s
                |   / ___ \\ | |   / ___ \\ |_| | |___| |\\  | | | \s
                |  /_/   \\_\\___| /_/   \\_\\____|_____|_| \\_| |_| \s
                """);
    }
}