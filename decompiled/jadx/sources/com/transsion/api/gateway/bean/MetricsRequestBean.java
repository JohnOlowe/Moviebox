package com.transsion.api.gateway.bean;

import fm.a;
import java.util.HashMap;
import java.util.List;

/* compiled from: source */
public class MetricsRequestBean {
    @a(name = "collectType")
    public String collectType;
    @a(name = "commonTags")
    public HashMap<String, Object> commonTags;
    @a(name = "db")

    /* renamed from: db  reason: collision with root package name */
    public String f51830db;
    @a(name = "expireSeconds")
    public int expireSeconds;
    @a(name = "metricsName")
    public String metricsName;
    @a(name = "specificTags")
    public List<SpecificTagBean> specificTags;
}
