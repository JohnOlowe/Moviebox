/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upgradesdk.manager;

import android.content.Context;
import bw.f;
import bw.h;
import bw.i;
import bw.l;
import com.tencent.mmkv.MMKV;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import xv.a;

public final class g
extends Lambda
implements Function1 {
    public final /* synthetic */ yv.f a;
    public final /* synthetic */ int b;

    public g(yv.f f9, int n8) {
        this.a = f9;
        this.b = n8;
        super(1);
    }

    public final Object invoke(Object object) {
        object = (List)object;
        Object object2 = new StringBuilder("requestCdnConfig \u8bf7\u6c42CDN\u914d\u7f6e\u5b8c\u6210:  ");
        ((StringBuilder)object2).append(object);
        object2 = ((StringBuilder)object2).toString();
        Object object3 = "UpgradeSdkManager";
        bw.g.b((String)object3, (String)object2);
        if (object == null) {
            object = this.a;
            object2 = ((yv.f)object).m;
            if (object2 != null) {
                bw.g.b((String)object3, "requestCdnConfig \u52a0\u8f7d\u8fc7\u671f\u7f13\u5b58");
                object = this.a;
                object2 = ((yv.f)object).m;
                ((yv.f)object).c((List)object2);
            } else {
                object = ((yv.f)object).f;
                if (object != null) {
                    object2 = "CDN_ERROR";
                    object.onRequestFail((String)object2);
                }
            }
        } else {
            int n8;
            String string2 = null;
            int n9 = 116;
            int n10 = 2;
            String string3 = "1";
            int n11 = 0;
            String string4 = null;
            l.c(n10, 2, null, string3, null, null, null, n9);
            object2 = i.b;
            object3 = xv.a.a;
            Object object4 = null;
            String string5 = "application";
            if (object3 == null) {
                Intrinsics.z(string5);
                n10 = 0;
                object3 = null;
            }
            object3 = ((h)object2).a((Context)object3);
            long l8 = System.currentTimeMillis();
            string4 = "key";
            string2 = "KV_UPGRADE_CDN_DATA_LAST_REQUEST_TIME";
            Intrinsics.h(string2, string4);
            object3 = ((i)object3).a;
            if (object3 != null) {
                ((MMKV)object3).t(string2, l8);
            }
            object3 = this.a;
            ((yv.f)object3).l = n8 = 1;
            n11 = this.b;
            if (n11 == n8) {
                ((yv.f)object3).c((List)object);
            } else {
                object3 = xv.a.a;
                if (object3 != null) {
                    object4 = object3;
                } else {
                    Intrinsics.z(string5);
                }
                object2 = ((h)object2).a((Context)object4);
                object3 = f.a;
                Intrinsics.h(object, "obj");
                object = f.a.toJson(object);
                Intrinsics.g(object, "toJson(...)");
                object3 = "KV_UPGRADE_LOCAL_CDN_DATA";
                ((i)object2).b((String)object3, (String)object);
            }
        }
        return Unit.a;
    }
}

