/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.bean;

import java.io.Serializable;
import java.util.List;

public final class BigImageBean
implements Serializable {
    private Integer from;
    private Integer operator;
    private List select;

    public BigImageBean() {
        Integer n8;
        this.from = n8 = Integer.valueOf(0);
        this.operator = n8;
    }

    public final Integer getFrom() {
        return this.from;
    }

    public final Integer getOperator() {
        return this.operator;
    }

    public final List getSelect() {
        return this.select;
    }

    public final void setFrom(Integer n8) {
        this.from = n8;
    }

    public final void setOperator(Integer n8) {
        this.operator = n8;
    }

    public final void setSelect(List list2) {
        this.select = list2;
    }
}

