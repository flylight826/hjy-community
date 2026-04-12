package com.msb.hjycommunity.common.utils;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import com.msb.hjycommunity.common.core.exception.BaseException;
import org.apache.poi.ss.usermodel.Workbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;


/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/14 - 04 - 14 - 下午2:47
 * @Description com.msb.hjycommunity.common.utils
 */
public class ExcelUtils {

    private static final Logger log = LoggerFactory.getLogger(ExcelUtils.class);

    /**
     * excel 导出
     * @param fileName  导出时的excel名称
     * @param list  数据列表
     * @param clazz   pojo类型
     * @param response
     * @param exportParams  导出参数（标题、sheet名称、是否创建表头，表格类型）
     */
    public static void exportExcel(String fileName, List<?> list, Class<?> clazz, HttpServletResponse response,
                                   ExportParams exportParams) {

        //把数据添加到excel表格中
        Workbook workbook = ExcelExportUtil.exportExcel(exportParams, clazz, list);
        download(fileName,response,workbook);

    }

    /**
     * excel下载
     * @param fileName 下载时的文件名称
     * @param response
     * @param workbook  excel数据
     */
    public static void download(String fileName, HttpServletResponse response, Workbook workbook) {
        ServletOutputStream outputStream = null;
        try {
            response.setContentType("text/html;charset=utf-8");
            response.setHeader("Content-disposition","attachment;fileName="+ URLEncoder.encode(fileName,"UTF-8"));
            outputStream = response.getOutputStream();
            workbook.write(outputStream);
        } catch (Exception e) {
            log.error("导出Excel异常{}",e.getMessage());
            throw new BaseException("500","导出Excel失败，请联系网站管理员！");
        } finally {
            try {
                workbook.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            try {
                outputStream.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

    }
}
