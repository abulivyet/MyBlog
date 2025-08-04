package com.abulivyet.myblog.mbg.model;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;

public class Test implements Serializable {
    @Schema(description  = "id")
    private Integer id;

    @Schema(description  = "测试1")
    private String test1;

    @Schema(description  = "测试2")
    private String test2;

    @Schema(description  = "测试3")
    private String test3;

    @Schema(description  = "测试4")
    private String test4;

    private static final long serialVersionUID = 1L;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTest1() {
        return test1;
    }

    public void setTest1(String test1) {
        this.test1 = test1;
    }

    public String getTest2() {
        return test2;
    }

    public void setTest2(String test2) {
        this.test2 = test2;
    }

    public String getTest3() {
        return test3;
    }

    public void setTest3(String test3) {
        this.test3 = test3;
    }

    public String getTest4() {
        return test4;
    }

    public void setTest4(String test4) {
        this.test4 = test4;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", test1=").append(test1);
        sb.append(", test2=").append(test2);
        sb.append(", test3=").append(test3);
        sb.append(", test4=").append(test4);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}