package com.msb.hjycommunity.system.domain;

import com.msb.hjycommunity.common.core.domain.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 部门表(SysDept)实体类
 *
 * @author makejava
 * @since 2026-04-12 20:55:48
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class SysDept extends BaseEntity implements Serializable {
    private static final long serialVersionUID = -78178401315149748L;
/**
     * 部门id
     */
    private Long deptId;
/**
     * 父部门id
     */
    private Long parentId;


    private String parentName;


    private List<SysDept> children = new ArrayList<SysDept>();

/**
     * 祖级列表
     */
    private String ancestors;
/**
     * 部门名称
     */
    private String deptName;
/**
     * 显示顺序
     */
    private Integer orderNum;
/**
     * 负责人
     */
    private String leader;
/**
     * 联系电话
     */
    private String phone;
/**
     * 邮箱
     */
    private String email;
/**
     * 部门状态（0正常 1停用）
     */
    private String status;
/**
     * 删除标志（0代表存在 2代表删除）
     */
    private String delFlag;


}

