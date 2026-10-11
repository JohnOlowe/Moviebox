/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.report.athena.sampler;

import android.os.BaseBundle;
import android.os.Bundle;
import com.transsion.base.report.athena.sampler.EventConfig;
import com.transsion.base.report.athena.sampler.a;
import com.transsion.base.report.athena.sampler.b;
import java.util.Iterator;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class c {
    public static final c a;

    static {
        c c9;
        a = c9 = new c();
    }

    private c() {
    }

    public final Bundle a(Bundle bundle) {
        boolean bl;
        Intrinsics.h(bundle, "<this>");
        Bundle bundle2 = new Bundle();
        Iterator<String> iterator = bundle.keySet().iterator();
        while (bl = iterator.hasNext()) {
            String string2 = iterator.next();
            String string3 = bundle.getString(string2);
            bundle2.putString(string2, string3);
        }
        return bundle2;
    }

    public final boolean b(String string2, Bundle bundle, String string3) {
        int n8;
        String string4;
        Object object = string2;
        Object object2 = bundle;
        Intrinsics.h(string2, "event");
        Intrinsics.h(bundle, "bundle");
        Intrinsics.h(string3, "deviceId");
        a$a a$a = lg.a.a;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("ReportInterception --> intercept() --> \u5f00\u59cb\u5904\u7406\u57cb\u70b9\u62e6\u622a\u903b\u8f91 --> event = ");
        ((StringBuilder)object3).append(string2);
        String string5 = ((StringBuilder)object3).toString();
        int n9 = 4;
        String string6 = "sampler";
        Object object4 = a$a;
        a$a.f(a$a, string6, string5, false, n9, null);
        object3 = com.transsion.base.report.athena.sampler.a.a;
        Object object5 = this.a(bundle);
        Triple triple = ((a)object3).a(string2, (Bundle)object5);
        object3 = triple.getFirst();
        object5 = Boolean.TRUE;
        int n10 = Intrinsics.c(object3, object5);
        boolean bl = false;
        if (n10 != 0) {
            double d9;
            n9 = 4;
            string6 = "sampler";
            string5 = "ReportInterception --> intercept() --> \u4e8b\u4ef6\u8868\u8fbe\u5f0f \u547d\u4e2d --> \u4e0b\u4e00\u6b65\u91c7\u6837\u7387\u5224\u65ad";
            a$a.f(a$a, string6, string5, false, n9, null);
            object3 = b.a;
            object5 = (Integer)triple.getSecond();
            if (object5 != null) {
                int n11 = (Integer)object5;
                d9 = n11;
            } else {
                d9 = 100.0;
            }
            object4 = (String)triple.getThird();
            if (object4 == null) {
                object4 = "";
            }
            boolean bl2 = ((b)object3).a(d9, string3, (String)object4, 100);
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("ReportInterception --> intercept() --> \u91c7\u6837\u7387\u547d\u4e2d = ");
            ((StringBuilder)object3).append(bl2);
            string4 = ((StringBuilder)object3).toString();
            n8 = 4;
            string6 = null;
            object5 = "sampler";
            object3 = a$a;
            a$a.f(a$a, (String)object5, string4, false, n8, null);
            if (bl2) {
                object3 = String.valueOf(triple.getSecond());
                object5 = "sampling_rate";
                ((BaseBundle)object2).putString((String)object5, (String)object3);
                object3 = EventConfig.a;
                ((EventConfig)object3).i((String)object);
                ((EventConfig)object3).h((String)object);
            } else {
                object3 = (Integer)triple.getSecond();
                if (object3 != null) {
                    n10 = (Integer)object3;
                    double d10 = n10;
                    object3 = d10;
                } else {
                    n10 = 0;
                    object3 = null;
                }
                d9 = 0.0;
                n10 = Intrinsics.a((Double)object3, d9) ? 1 : 0;
                if (n10 != 0) {
                    object3 = EventConfig.a;
                    ((EventConfig)object3).a((String)object);
                } else {
                    object3 = EventConfig.a;
                    ((EventConfig)object3).b((String)object);
                }
            }
            if (!bl2) {
                bl = true;
            }
        } else {
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("ReportInterception --> intercept() --> \u4e8b\u4ef6\u8868\u8fbe\u5f0f \u6ca1\u6709\u547d\u4e2d --> \u4e0d\u9700\u8981\u5904\u7406\u91c7\u6837\u7387 --> \u76f4\u63a5\u4e0a\u62a5\u57cb\u70b9 --> event = ");
            ((StringBuilder)object3).append(string2);
            string4 = ((StringBuilder)object3).toString();
            n8 = 4;
            string6 = null;
            object5 = "sampler";
            object3 = a$a;
            a$a.f(a$a, (String)object5, string4, false, n8, null);
        }
        if (bl) {
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("\u57cb\u70b9\u62d2\u7edd\u4e0a\u62a5 --> event = ");
            ((StringBuilder)object2).append((String)object);
            string4 = ((StringBuilder)object2).toString();
            n8 = 4;
            string6 = null;
            object5 = "sampler";
            object3 = a$a;
            a$a.f(a$a, (String)object5, string4, false, n8, null);
        } else {
            object = EventConfig.a;
            object3 = ((EventConfig)object).c().toString();
            ((BaseBundle)object2).putString("close_event", (String)object3);
            object = ((EventConfig)object).d().toString();
            ((BaseBundle)object2).putString("miss_event", (String)object);
            object = new StringBuilder();
            ((StringBuilder)object).append("track: \u65e5\u5fd7\u4e0a\u62a5 --> bundle = ");
            ((StringBuilder)object).append(object2);
            string4 = ((StringBuilder)object).toString();
            n8 = 4;
            string6 = null;
            object5 = "sampler";
            object3 = a$a;
            a$a.f(a$a, (String)object5, string4, false, n8, null);
        }
        return bl;
    }
}

