/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.bean;

import com.transsion.publish.api.VsMediaInfo;
import java.io.Serializable;

public final class PreviewVideoBean
implements Serializable {
    private Integer from;
    private Integer operator;
    private VsMediaInfo select;

    public PreviewVideoBean() {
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

    public final VsMediaInfo getSelect() {
        return this.select;
    }

    public final void setFrom(Integer n8) {
        this.from = n8;
    }

    public final void setOperator(Integer n8) {
        this.operator = n8;
    }

    public final void setSelect(VsMediaInfo vsMediaInfo) {
        this.select = vsMediaInfo;
    }
}

