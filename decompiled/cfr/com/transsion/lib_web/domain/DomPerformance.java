/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.domain;

public final class DomPerformance {
    private Long dnsLookup;
    private Long domComplete;
    private Long domInteractive;
    private Long domLoading;
    private String errorMsg;
    private Long loadEventTime;
    private String readyState;
    private Long requestTime;
    private Long responseTime;
    private Boolean success;
    private Long tcpConnect;
    private Long totalLoadTime;

    public DomPerformance() {
        Long l8;
        this.dnsLookup = l8 = Long.valueOf(0L);
        this.tcpConnect = l8;
        this.requestTime = l8;
        this.responseTime = l8;
        this.domLoading = l8;
        this.domInteractive = l8;
        this.domComplete = l8;
        this.loadEventTime = l8;
        this.totalLoadTime = l8;
    }

    public final Long getDnsLookup() {
        return this.dnsLookup;
    }

    public final Long getDomComplete() {
        return this.domComplete;
    }

    public final Long getDomInteractive() {
        return this.domInteractive;
    }

    public final Long getDomLoading() {
        return this.domLoading;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final Long getLoadEventTime() {
        return this.loadEventTime;
    }

    public final String getReadyState() {
        return this.readyState;
    }

    public final Long getRequestTime() {
        return this.requestTime;
    }

    public final Long getResponseTime() {
        return this.responseTime;
    }

    public final Boolean getSuccess() {
        return this.success;
    }

    public final Long getTcpConnect() {
        return this.tcpConnect;
    }

    public final Long getTotalLoadTime() {
        return this.totalLoadTime;
    }

    public final void setDnsLookup(Long l8) {
        this.dnsLookup = l8;
    }

    public final void setDomComplete(Long l8) {
        this.domComplete = l8;
    }

    public final void setDomInteractive(Long l8) {
        this.domInteractive = l8;
    }

    public final void setDomLoading(Long l8) {
        this.domLoading = l8;
    }

    public final void setErrorMsg(String string2) {
        this.errorMsg = string2;
    }

    public final void setLoadEventTime(Long l8) {
        this.loadEventTime = l8;
    }

    public final void setReadyState(String string2) {
        this.readyState = string2;
    }

    public final void setRequestTime(Long l8) {
        this.requestTime = l8;
    }

    public final void setResponseTime(Long l8) {
        this.responseTime = l8;
    }

    public final void setSuccess(Boolean bl) {
        this.success = bl;
    }

    public final void setTcpConnect(Long l8) {
        this.tcpConnect = l8;
    }

    public final void setTotalLoadTime(Long l8) {
        this.totalLoadTime = l8;
    }
}

