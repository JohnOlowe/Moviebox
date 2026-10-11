/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps;

import com.transsion.ad.db.pslink.AttributionPoint$AttributionType;
import com.transsion.ad.ps.PSReportUtil$PSRequestState;
import com.transsion.ad.ps.model.RecommendInfo;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import ri.b;

public final class PSReportUtil {
    public static final PSReportUtil a;

    static {
        PSReportUtil pSReportUtil;
        a = pSReportUtil = new PSReportUtil();
    }

    private PSReportUtil() {
    }

    public final void a(AttributionPoint$AttributionType object, String string2) {
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
        object = object != null ? object.name() : null;
        linkedHashMap.put("type", object);
        linkedHashMap.put("psId", string2);
        string2 = "ps_attribution";
        linkedHashMap.put("action", string2);
        b.a.a("ad_ps_attribution", linkedHashMap, string2);
    }

    public final void b(String string2, String string3, String string4) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put("pkg", string2);
        linkedHashMap.put("source", string3);
        linkedHashMap.put("activate_state", string4);
        linkedHashMap.put("action", "ps_install");
        b.a.a("ad_ps_distribute", linkedHashMap, "ps_distribute");
    }

    public final void c(PSReportUtil$PSRequestState object, RecommendInfo recommendInfo, String string2, String string3) {
        Intrinsics.h(object, "psState");
        Intrinsics.h(string2, "sceneStr");
        Intrinsics.h(string3, "adPlanId");
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
        String string4 = "scene";
        linkedHashMap.put(string4, string2);
        linkedHashMap.put("ad_planId", string3);
        string2 = "ps_state";
        object = object.getValue();
        linkedHashMap.put(string2, object);
        if (recommendInfo != null) {
            long l8 = recommendInfo.getId();
            object = Long.valueOf(l8).toString();
        } else {
            object = null;
        }
        linkedHashMap.put("id", object);
        linkedHashMap.put("action", "ps_material");
        b.a.a("ad_ps_distribute", linkedHashMap, "ps_distribute");
    }

    public final void d(PSReportUtil$PSRequestState object, Integer n8, String string2, String string3, String string4) {
        Intrinsics.h(object, "psState");
        String string5 = "scene";
        Intrinsics.h(string4, string5);
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
        object = object.getValue();
        linkedHashMap.put("ps_state", object);
        object = String.valueOf(n8);
        linkedHashMap.put("count", object);
        object = String.valueOf(string2);
        linkedHashMap.put("error_msg", object);
        object = String.valueOf(string3);
        linkedHashMap.put("ps_scene", object);
        linkedHashMap.put(string5, string4);
        linkedHashMap.put("action", "ps_request");
        b.a.a("ad_ps_distribute", linkedHashMap, "ps_distribute");
    }
}

