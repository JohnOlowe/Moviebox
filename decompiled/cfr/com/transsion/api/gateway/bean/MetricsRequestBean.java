/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.bean;

import java.util.HashMap;
import java.util.List;

public class MetricsRequestBean {
    public String collectType;
    public HashMap commonTags;
    public String db;
    public int expireSeconds;
    public String metricsName;
    public List specificTags;
}

