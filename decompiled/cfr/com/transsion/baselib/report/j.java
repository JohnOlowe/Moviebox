/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.report;

import ak.g;
import ak.o;
import ak.t;
import ak.u;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.transsion.baselib.report.i;
import com.transsion.baselib.report.launch.b;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberInfo;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import java.util.HashSet;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class j
implements hj.j {
    private HashSet a;
    private final String b;
    private ILoginApi c;
    private IMemberApi d;
    private final Lazy e;

    public j() {
        Object object = new HashSet();
        this.a = object;
        this.b = "ext";
        object = new i();
        this.e = object = LazyKt.b((Function0)object);
        this.a.add("app_start");
        this.a.add("app_stop");
        this.a.add("download_click");
    }

    public static /* synthetic */ IPremiumApi c() {
        return j.e();
    }

    private final IPremiumApi d() {
        return (IPremiumApi)this.e.getValue();
    }

    private static final IPremiumApi e() {
        Object[] objectArray = new Object[]{};
        return (IPremiumApi)TheRouter.d(IPremiumApi.class, objectArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Bundle a(String string2, Bundle bundle) {
        boolean bl;
        String string3;
        Object object;
        Object object2;
        int n8;
        int n9;
        String string4;
        int n10;
        Object object3;
        Object object4;
        block26: {
            block25: {
                Intrinsics.h(string2, "event");
                Intrinsics.h(bundle, "bundle");
                object4 = String.valueOf(t.a.b());
                bundle.putString("play_mode", (String)object4);
                boolean bl2 = g.a.b();
                object4 = String.valueOf(bl2);
                bundle.putString("content_mode", (String)object4);
                object4 = com.transsion.baselib.report.launch.b.a;
                object3 = object4.b();
                n10 = 0;
                string4 = null;
                n9 = ((MMKV)object3).getBoolean("k_is_family_mode", false);
                object3 = String.valueOf(n9 != 0);
                bundle.putString("family_mode", (String)object3);
                object3 = o.a;
                n8 = ((o)object3).i();
                String string5 = String.valueOf(n8 != 0);
                bundle.putString("kids_mode", string5);
                object2 = "kid_id";
                object3 = ((o)object3).d();
                if (object3 == null) {
                    object3 = "";
                }
                bundle.putString((String)object2, (String)object3);
                object2 = "cpu_64";
                object3 = Build.SUPPORTED_64_BIT_ABIS;
                string5 = "SUPPORTED_64_BIT_ABIS";
                Intrinsics.g(object3, string5);
                n9 = ((String[])object3).length;
                n8 = 1;
                if (n9 == 0) {
                    n9 = n8;
                } else {
                    n9 = 0;
                    object3 = null;
                }
                object3 = String.valueOf((n9 ^ n8) != 0);
                bundle.putString((String)object2, (String)object3);
                object3 = u.a;
                object = Utils.a();
                string3 = "getApp(...)";
                Intrinsics.g(object, string3);
                object3 = String.valueOf(((u)object3).a((Context)object));
                bundle.putString("s_a_m", (String)object3);
                object3 = object4.b();
                int n11 = -1;
                n9 = ((MMKV)object3).getInt("s_env", n11);
                object3 = String.valueOf(n9);
                bundle.putString("s_env", (String)object3);
                object2 = "build_tag";
                object4 = object4.b();
                object3 = "build_tag";
                object = "";
                object4 = object4.getString((String)object3, (String)object);
                if (object4 == null) {
                    object4 = "";
                }
                bundle.putString((String)object2, (String)object4);
                yg.b.a.a(bundle);
                object2 = this.c;
                if (object2 == null) {
                    synchronized (this) {
                        Throwable throwable2;
                        block22: {
                            block21: {
                                try {
                                    object2 = this.c;
                                    if (object2 != null) break block21;
                                    object2 = ILoginApi.class;
                                    object4 = new Object[]{};
                                    object2 = TheRouter.d(object2, object4);
                                    this.c = object2 = (ILoginApi)object2;
                                }
                                catch (Throwable throwable2) {
                                    break block22;
                                }
                            }
                            object2 = Unit.a;
                            break block25;
                        }
                        throw throwable2;
                    }
                }
            }
            if ((object2 = this.d) == null) {
                synchronized (this) {
                    Throwable throwable3;
                    block24: {
                        block23: {
                            try {
                                object2 = this.d;
                                if (object2 != null) break block23;
                                object2 = IMemberApi.class;
                                object4 = new Object[]{};
                                object2 = TheRouter.d((Class)object2, object4);
                                this.d = object2 = (IMemberApi)object2;
                            }
                            catch (Throwable throwable3) {
                                break block24;
                            }
                        }
                        object2 = Unit.a;
                        break block26;
                    }
                    throw throwable3;
                }
            }
        }
        if ((object2 = this.c) != null && (object2 = object2.i()) != null) {
            object4 = "myuserid";
            object2 = String.valueOf(((UserInfo)object2).getUserId());
            bundle.putString((String)object4, (String)object2);
        }
        if ((object2 = this.d) != null && (object2 = object2.b()) != null) {
            object4 = "is_member";
            object3 = ((MemberDetail)object2).getMemberInfo();
            if (object3 != null) {
                n9 = ((MemberInfo)object3).isActive() ? 1 : 0;
            } else {
                n9 = 0;
                object3 = null;
            }
            bundle.putBoolean((String)object4, n9 != 0);
            object4 = "trial_days";
            object3 = ((MemberDetail)object2).getMemberInfo();
            if (object3 != null && (object3 = ((MemberInfo)object3).getDaysLeft()) != null) {
                n10 = (Integer)object3;
            }
            object3 = String.valueOf(n10);
            bundle.putString((String)object4, (String)object3);
            object4 = "expiry_date";
            object2 = ((MemberDetail)object2).getMemberInfo();
            if (object2 != null) {
                object2 = ((MemberInfo)object2).getExpiryDate();
            } else {
                bl = false;
                object2 = null;
            }
            bundle.putString((String)object4, (String)object2);
        }
        if ((object2 = this.d()) != null && (object2 = object2.m()) != null) {
            object4 = "membership_status";
            bundle.putString((String)object4, (String)object2);
        }
        if (bl = ((HashSet)(object2 = this.a)).contains(string2)) {
            object2 = this.b;
            object2 = bundle.getString((String)object2);
            object4 = bundle.getString("net_state");
            object3 = lg.a.a;
            string4 = "report";
            object = new StringBuilder();
            string3 = "event ";
            ((StringBuilder)object).append(string3);
            ((StringBuilder)object).append(string2);
            ((StringBuilder)object).append(" netState:");
            ((StringBuilder)object).append((String)object4);
            ((StringBuilder)object).append(" ");
            ((StringBuilder)object).append((String)object2);
            string2 = ((StringBuilder)object).toString();
            ((a$a)object3).c(string4, string2, n8 != 0);
        }
        return bundle;
    }

    public void b(String string2, String string3, Map map2) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(string3, "event");
        Intrinsics.h(map2, "map");
        wj.b.a.d(string2, string3, map2);
    }

    public Pair getAccount() {
        Object object = this.c;
        Pair pair = null;
        if ((object = object != null ? object.i() : null) != null) {
            short s8 = (short)((UserInfo)object).getUserType();
            Short s9 = s8;
            object = String.valueOf(((UserInfo)object).getUserId());
            pair = new Pair(s9, object);
        }
        return pair;
    }
}

