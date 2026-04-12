package com.msb.hjycommunity.log;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/14 - 04 - 14 - 下午4:55
 * @Description com.msb.hjycommunity
 */
@SpringBootTest
@RunWith(SpringRunner.class)
@Slf4j
public class LogDemo {
    Logger logger = LoggerFactory.getLogger(LogDemo.class);

    @Test
    public void test1() {

        logger.info("Hello slf4j");
    }

    @Test
    public void test2() {
        logger.error("发生了严重错误,程序阻断了,需要立即处理,发送警报");
        logger.warn("这个错误很少见,不影响程序继续运行,酌情处理");
        logger.info("没有什么问题,单纯想打印个日志");
        logger.debug("你经常写BUG,测试的时候,多打点日志");
        logger.trace("这个级别很少用,为了追踪");
    }

    @Test
    public void test3() {
        log.error("发生了严重错误,程序阻断了,需要立即处理,发送警报");
        log.warn("这个错误很少见,不影响程序继续运行,酌情处理");
        log.info("没有什么问题,单纯想打印个日志");
        log.debug("你经常写BUG,测试的时候,多打点日志");
        log.trace("这个级别很少用,为了追踪");
    }

    @Test
    public void test4() {
        String s1 = "你是谁";
        log.info("hello " + s1);
        log.info("hello {}", s1);

        String s2 = "10001";
        String s3 = "104875";
        log.info("hello s2:[{}] s3:[{}]", s2, s3);

        try {
            int a = 1 / 0;
        }catch (Exception e) {
            log.error("/by zero {}",e.getMessage());
            log.error("/by zero {}",e);
            //e.printStackTrace();
        }
        log.debug("hello " + s1);
        if(log.isDebugEnabled()) {
            log.debug("hello " + s1);
        }
        log.debug("hello {}" , s1);
    }
}
