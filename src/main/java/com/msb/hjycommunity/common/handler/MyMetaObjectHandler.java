package com.msb.hjycommunity.common.handler;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * 自定义填充控制器
 * @author flylight
 * @version 1.0
 * @Date 2026/4/12 - 04 - 12 - 下午7:12
 * @Description com.msb.hjycommunity.common.handler
 */
@Component
public class MyMetaObjectHandler implements MetaObjectHandler {
    @Override
    public void insertFill(MetaObject metaObject) {
        this.strictInsertFill(metaObject, "createBy", String.class,"admin");
        this.strictInsertFill(metaObject, "createTime", Date.class,new Date());

        this.strictUpdateFill(metaObject, "updateBy", String.class,"admin");
        this.strictUpdateFill(metaObject, "updateTime", Date.class,new Date());
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        this.strictUpdateFill(metaObject, "updateBy", String.class,"admin");
        this.strictUpdateFill(metaObject, "updateTime", Date.class,new Date());
    }
}
