/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web;

import com.transsion.lib_web.BaseLibWebFragment;
import com.transsion.lib_web.domain.DomPerformance;
import com.transsion.lib_web.domain.LoadInfoStats;
import com.transsion.lib_web.download_render.utils.a;
import gm.i;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

public final class BaseLibWebFragment$b {
    final /* synthetic */ BaseLibWebFragment a;

    public BaseLibWebFragment$b(BaseLibWebFragment baseLibWebFragment) {
        this.a = baseLibWebFragment;
    }

    public final void reportLoadError(String string2) {
        Intrinsics.h(string2, "errorMsg");
        Object object = i.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("reportLoadError: ");
        charSequence.append(string2);
        charSequence = charSequence.toString();
        ((i)object).c((String)charSequence);
        object = new DomPerformance();
        ((DomPerformance)object).setErrorMsg(string2);
        this.a.j0().setDom_performance((DomPerformance)object);
    }

    public final void reportLoadStats(String object) {
        Intrinsics.h(object, "json");
        Object object2 = i.a;
        Object object3 = new StringBuilder();
        String string2 = "reportLoadStats: ";
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append((String)object);
        object3 = ((StringBuilder)object3).toString();
        ((i)object2).c((String)object3);
        object2 = com.transsion.lib_web.download_render.utils.a.a;
        object3 = this.a.k0().getOriginUrl();
        ((a)object2).r((String)object3);
        object2 = new DomPerformance();
        object3 = new JSONObject((String)object);
        object = "dnsLookup";
        long l8 = ((JSONObject)object3).optLong((String)object);
        object = l8;
        ((DomPerformance)object2).setDnsLookup((Long)object);
        object = "tcpConnect";
        l8 = ((JSONObject)object3).optLong((String)object);
        object = l8;
        ((DomPerformance)object2).setTcpConnect((Long)object);
        object = "requestTime";
        l8 = ((JSONObject)object3).optLong((String)object);
        object = l8;
        ((DomPerformance)object2).setRequestTime((Long)object);
        object = "responseTime";
        l8 = ((JSONObject)object3).optLong((String)object);
        object = l8;
        ((DomPerformance)object2).setResponseTime((Long)object);
        object = "domLoading";
        l8 = ((JSONObject)object3).optLong((String)object);
        object = l8;
        ((DomPerformance)object2).setDomLoading((Long)object);
        object = "domInteractive";
        l8 = ((JSONObject)object3).optLong((String)object);
        object = l8;
        ((DomPerformance)object2).setDomInteractive((Long)object);
        object = "domComplete";
        l8 = ((JSONObject)object3).optLong((String)object);
        object = l8;
        ((DomPerformance)object2).setDomComplete((Long)object);
        object = "loadEventTime";
        l8 = ((JSONObject)object3).optLong((String)object);
        object = l8;
        ((DomPerformance)object2).setLoadEventTime((Long)object);
        object = "totalLoadTime";
        l8 = ((JSONObject)object3).optLong((String)object);
        object = l8;
        ((DomPerformance)object2).setTotalLoadTime((Long)object);
        object = "readyState";
        object = ((JSONObject)object3).optString((String)object);
        ((DomPerformance)object2).setReadyState((String)object);
        object = "success";
        boolean bl = ((JSONObject)object3).optBoolean((String)object);
        object = bl;
        ((DomPerformance)object2).setSuccess((Boolean)object);
        object = this.a;
        object = ((BaseLibWebFragment)object).j0();
        try {
            ((LoadInfoStats)object).setDom_performance((DomPerformance)object2);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}

