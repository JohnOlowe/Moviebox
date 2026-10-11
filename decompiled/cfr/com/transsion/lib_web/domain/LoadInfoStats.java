/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.domain;

import com.transsion.lib_web.domain.DomPerformance;

public final class LoadInfoStats {
    private DomPerformance dom_performance;
    private Integer error_code;
    private String error_msg;
    private boolean isLoadSuccess;
    private Long load_time;
    private boolean reload;

    public LoadInfoStats() {
        Long l8;
        this.load_time = l8 = Long.valueOf(0L);
    }

    public final DomPerformance getDom_performance() {
        return this.dom_performance;
    }

    public final Integer getError_code() {
        return this.error_code;
    }

    public final String getError_msg() {
        return this.error_msg;
    }

    public final Long getLoad_time() {
        return this.load_time;
    }

    public final boolean getReload() {
        return this.reload;
    }

    public final boolean isLoadSuccess() {
        return this.isLoadSuccess;
    }

    public final void setDom_performance(DomPerformance domPerformance) {
        this.dom_performance = domPerformance;
    }

    public final void setError_code(Integer n8) {
        this.error_code = n8;
    }

    public final void setError_msg(String string2) {
        this.error_msg = string2;
    }

    public final void setLoadSuccess(boolean bl) {
        this.isLoadSuccess = bl;
    }

    public final void setLoad_time(Long l8) {
        this.load_time = l8;
    }

    public final void setReload(boolean bl) {
        this.reload = bl;
    }
}

