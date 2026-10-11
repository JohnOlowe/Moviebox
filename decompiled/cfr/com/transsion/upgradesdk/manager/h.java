/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upgradesdk.manager;

import android.content.Context;
import bw.g;
import bw.i;
import bw.l;
import com.tencent.mmkv.MMKV;
import com.transsion.upgradesdk.bean.UpgradeData;
import com.transsion.upgradesdk.bean.UpgradeInfo;
import com.transsion.upgradesdk.bean.UpgradeStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import wv.a;
import yv.f;

public final class h
extends Lambda
implements Function1 {
    public final /* synthetic */ f a;

    public h(f f9) {
        this.a = f9;
        super(1);
    }

    /*
     * WARNING - void declaration
     */
    public final Object invoke(Object object) {
        object = (UpgradeStatus)object;
        Object object2 = new StringBuilder("\u8bf7\u6c42\u670d\u52a1\u7aef\u63a5\u53e3  \u8bf7\u6c42\u6210\u529f - : ");
        ((StringBuilder)object2).append(object);
        object2 = ((StringBuilder)object2).toString();
        Object object3 = "UpgradeSdkManager";
        g.b((String)object3, (String)object2);
        if (object != null && (object2 = this.a.b) != null) {
            int bl = ((UpgradeStatus)object).getCode();
            boolean bl2 = false;
            String string2 = null;
            if (bl == 0) {
                long l8;
                void var9_17;
                boolean bl3;
                object2 = this.a;
                Object object4 = ((UpgradeStatus)object).getData();
                boolean bl4 = true;
                if (object4 != null && (bl3 = ((Integer)object4).intValue()) == bl4) {
                    boolean bl5 = bl4;
                } else {
                    boolean bl6 = false;
                    object4 = null;
                }
                ((f)object2).c = var9_17;
                object2 = this.a;
                boolean bl7 = ((f)object2).c;
                Object object5 = "key";
                String string3 = "application";
                if (bl7) {
                    object2 = ((f)object2).b;
                    Intrinsics.e(object2);
                    boolean bl8 = ((UpgradeData)object2).isForceUpdate();
                    if (bl8) {
                        g.b((String)object3, "\u8bf7\u6c42\u670d\u52a1\u7aef\u63a5\u53e3 \u8bf7\u6c42\u6210\u529f- \u6807\u8bb0\u5f53\u524d\u5f3a\u66f4\u5f39\u7a97");
                        this.a.e = bl4;
                        object2 = i.b;
                        object4 = xv.a.a;
                        if (object4 == null) {
                            Intrinsics.z(string3);
                            boolean bl9 = false;
                            object4 = null;
                        }
                        object2 = ((bw.h)object2).a((Context)object4);
                        object4 = "KV_UPGRADE_IS_FORCE";
                        Intrinsics.h(object4, (String)object5);
                        object2 = ((i)object2).a;
                        if (object2 != null) {
                            ((MMKV)object2).x((String)object4, bl4);
                        }
                    }
                }
                object2 = i.b;
                object4 = xv.a.a;
                if (object4 == null) {
                    Intrinsics.z(string3);
                    boolean bl10 = false;
                    object4 = null;
                }
                object4 = ((bw.h)object2).a((Context)object4);
                f f9 = this.a;
                boolean bl11 = f9.c;
                Object object6 = "KV_UPGRADE_LAST_POP";
                Intrinsics.h(object6, (String)object5);
                object4 = ((i)object4).a;
                if (object4 != null) {
                    ((MMKV)object4).x((String)object6, bl11);
                }
                object4 = this.a;
                ((f)object4).k = l8 = System.currentTimeMillis();
                object4 = xv.a.a;
                if (object4 == null) {
                    Intrinsics.z(string3);
                    boolean bl12 = false;
                    object4 = null;
                }
                object2 = ((bw.h)object2).a((Context)object4);
                long l9 = this.a.k;
                object4 = "KV_UPGRADE_LAST_REQUEST_SERVER";
                Intrinsics.h(object4, (String)object5);
                object2 = ((i)object2).a;
                if (object2 != null) {
                    ((MMKV)object2).t((String)object4, l9);
                }
                object2 = this.a;
                boolean bl13 = ((f)object2).c;
                if (bl13) {
                    object2 = ((f)object2).b;
                    Intrinsics.e(object2);
                    boolean bl14 = wv.a.a((UpgradeData)object2);
                    if (bl14) {
                        bl2 = bl4;
                    }
                }
                object5 = (object = ((UpgradeStatus)object).getData()) != null ? (object = ((Integer)object).toString()) : null;
                object = this.a.b;
                Intrinsics.e(object);
                boolean bl15 = ((UpgradeData)object).isForceUpdate();
                object6 = bl15;
                Boolean bl16 = bl2;
                int n8 = 16;
                int n9 = 2;
                int n10 = 2;
                string3 = "2";
                bl11 = false;
                f9 = null;
                l.c(n9, n10, (String)object5, string3, null, (Boolean)object6, bl16, n8);
                object = new StringBuilder("\u8bf7\u6c42\u670d\u52a1\u7aef\u63a5\u53e3 \u8bf7\u6c42\u6210\u529f- \u662f\u5426\u6709\u65b0\u7248\u672c\uff1a ");
                boolean bl17 = this.a.c;
                ((StringBuilder)object).append(bl17);
                ((StringBuilder)object).append("  \u662f\u5426\u5f39\u7a97\uff1a ");
                ((StringBuilder)object).append(bl2);
                object = ((StringBuilder)object).toString();
                g.b((String)object3, (String)object);
                object = this.a;
                object2 = ((f)object).f;
                if (object2 != null) {
                    boolean bl18 = ((f)object).c;
                    boolean bl19 = ((f)object).e;
                    object = ((f)object).b;
                    if (object != null) {
                        string2 = ((UpgradeData)object).getPkgVersionName();
                    }
                    object3 = new UpgradeInfo(bl18, bl2, bl19, string2);
                    object2.onRequestSuccess((UpgradeInfo)object3);
                }
            } else {
                object = this.a.f;
                if (object != null) {
                    object2 = new UpgradeInfo(false, false, false, null);
                    object.onRequestSuccess((UpgradeInfo)object2);
                }
            }
        } else {
            object = this.a.f;
            if (object != null) {
                object2 = "INTERNET_ERROR";
                object.onRequestFail((String)object2);
            }
        }
        return Unit.a;
    }
}

