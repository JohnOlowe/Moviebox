/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.kids;

import ak.o;
import com.google.gson.Gson;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.transsion.baselib.kids.ConsumeJudgeItem;
import com.transsion.baselib.kids.ConsumeJudgeRequest;
import com.transsion.baselib.kids.ConsumeJudgeResponse;
import com.transsion.baselib.kids.KidsAccountManager$a;
import com.transsion.baselib.kids.KidsAccountManager$shouldShowAutoPopup$1;
import com.transsion.baselib.kids.KidsProfile;
import com.transsion.baselib.kids.a;
import com.transsion.baselib.kids.a$a;
import com.transsion.baselib.report.launch.b;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import java.util.List;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.RequestBody;
import sm.f;
import zg.c;

public final class KidsAccountManager {
    public static final KidsAccountManager a;
    private static final Gson b;

    static {
        Object object = new KidsAccountManager();
        a = object;
        b = object = new Gson();
    }

    private KidsAccountManager() {
    }

    private final String a() {
        int n8;
        Object object = new Object[]{};
        Class<ILoginApi> clazz = ILoginApi.class;
        if ((object = (object = (ILoginApi)TheRouter.d(clazz, (Object[])object)) != null && (object = object.i()) != null ? ((UserInfo)object).getUserId() : null) == null || (n8 = object.length()) == 0) {
            object = "visitor";
        }
        return object;
    }

    private final boolean h(String object) {
        MMKV mMKV = com.transsion.baselib.report.launch.b.a.b();
        long l8 = 0L;
        long l9 = mMKV.h((String)object, l8);
        long l10 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
        boolean bl = false;
        mMKV = null;
        if (l10 == false) {
            return false;
        }
        object = f.c.a();
        String string2 = "pk_kids_dialog_suppress_duration";
        l8 = (object = ((f)object).c(string2, false)) != null && (object = ((ConfigBean)object).getValue()) != null && (object = StringsKt.x((String)object)) != null ? (Long)object : 604800000L;
        long l11 = System.currentTimeMillis() - l9;
        long l12 = l11 - l8;
        l10 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (l10 < 0) {
            bl = true;
        }
        return bl;
    }

    public static /* synthetic */ void n(KidsAccountManager kidsAccountManager, KidsProfile kidsProfile, boolean bl, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = false;
        }
        kidsAccountManager.m(kidsProfile, bl);
    }

    public final void b() {
        com.transsion.baselib.report.launch.b.a.b().M("kids_profile");
        Object object = MMKV.I("kv_search_list");
        Intrinsics.g(object, "mmkvWithID(...)");
        ((MMKV)object).M("kv_kids_search_work");
        ((MMKV)object).M("kv_kids_search_group");
        lg.a$a.f(lg.a.a, "KidsAccountManager", "deleteKidsProfile: profile and search history cleared", false, 4, null);
        object = new KidsAccountManager$a(2);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = KidsAccountManager$a.class.getName();
        Intrinsics.g(string2, "getName(...)");
        flowEventBus.postEvent(string2, object, 0L);
    }

    public final void c(KidsProfile object) {
        Intrinsics.h(object, "profile");
        lg.a$a.f(lg.a.a, "KidsAccountManager", "enter kids mode.", false, 4, null);
        o o8 = o.a;
        object = ((KidsProfile)object).getKidsId();
        o8.a((String)object);
    }

    public final void d() {
        lg.a$a.f(lg.a.a, "KidsAccountManager", "exit kids mode.", false, 4, null);
        o.a.b();
    }

    public final String e() {
        Object object = o.a.d();
        if (object == null) {
            object = this.f();
            object = object != null ? ((KidsProfile)object).getKidsId() : null;
        }
        return object;
    }

    public final KidsProfile f() {
        Object object = com.transsion.baselib.report.launch.b.a.b();
        String string2 = "kids_profile";
        if ((object = ((MMKV)object).k(string2)) == null) {
            return null;
        }
        return (KidsProfile)b.fromJson((String)object, KidsProfile.class);
    }

    public final boolean g() {
        String string2 = this.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("kids_create_dialog_dismiss_");
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        return this.h(string2);
    }

    public final boolean i() {
        int n8;
        Object object = this.f();
        boolean bl = false;
        if (object == null) {
            return false;
        }
        object = ((KidsProfile)object).getPinHash();
        boolean bl2 = true;
        if (object == null || (n8 = object.length()) == 0) {
            bl = bl2;
        }
        return bl ^ true;
    }

    public final boolean j() {
        String string2 = this.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("kids_switch_dialog_dismiss_");
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        return this.h(string2);
    }

    public final void k() {
        String string2 = this.a();
        Object object = new StringBuilder();
        ((StringBuilder)object).append("kids_create_dialog_dismiss_");
        ((StringBuilder)object).append(string2);
        string2 = ((StringBuilder)object).toString();
        object = com.transsion.baselib.report.launch.b.a.b();
        long l8 = System.currentTimeMillis();
        ((MMKV)object).t(string2, l8);
    }

    public final void l() {
        String string2 = this.a();
        Object object = new StringBuilder();
        ((StringBuilder)object).append("kids_switch_dialog_dismiss_");
        ((StringBuilder)object).append(string2);
        string2 = ((StringBuilder)object).toString();
        object = com.transsion.baselib.report.launch.b.a.b();
        long l8 = System.currentTimeMillis();
        ((MMKV)object).t(string2, l8);
    }

    public final void m(KidsProfile object, boolean bl) {
        Intrinsics.h(object, "profile");
        Object object2 = com.transsion.baselib.report.launch.b.a.b();
        object = b.toJson(object);
        String string2 = "kids_profile";
        ((MMKV)object2).v(string2, (String)object);
        if (bl) {
            bl = true;
            object = new KidsAccountManager$a(bl ? 1 : 0);
            FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            object2 = KidsAccountManager$a.class.getName();
            string2 = "getName(...)";
            Intrinsics.g(object2, string2);
            long l8 = 0L;
            flowEventBus.postEvent((String)object2, object, l8);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object o(Continuation var1_1) {
        block11: {
            block13: {
                var2_4 = var1_1 instanceof KidsAccountManager$shouldShowAutoPopup$1;
                if (!var2_4) ** GOTO lbl-1000
                var3_5 = var1_1;
                var3_5 = (KidsAccountManager$shouldShowAutoPopup$1)var1_1;
                var4_6 = var3_5.label;
                var5_7 = -1 << -1;
                var6_8 = var4_6 & var5_7;
                if (var6_8 != 0) {
                    var3_5.label = var4_6 -= var5_7;
                } else lbl-1000:
                // 2 sources

                {
                    var3_5 = new KidsAccountManager$shouldShowAutoPopup$1(this, (Continuation)var1_1);
                }
                var7_9 = var3_5;
                var1_1 = var3_5.result;
                var3_5 = IntrinsicsKt.f();
                var4_6 = var7_9.label;
                var8_10 = "USER_CONSUME_EDUCATION";
                var9_11 = false;
                var10_12 = 1;
                if (var4_6 == 0) break block13;
                if (var4_6 != var10_12) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                try {
                    ResultKt.b(var1_1);
                    ** GOTO lbl-1000
                }
                catch (Exception var1_2) {
                    break block11;
                }
            }
            ResultKt.b(var1_1);
            {
                var1_1 = bh.b.a;
                var11_13 = new Gson();
                var13_15 = CollectionsKt.e(var8_10);
                var12_14 = new ConsumeJudgeRequest((List)var13_15);
                var11_13 = var11_13.toJson(var12_14);
                var12_14 = "toJson(...)";
                Intrinsics.g(var11_13, (String)var12_14);
                var13_15 = var1_1.a(var11_13);
                if (var13_15 == null) {
                    return Boxing.a(false);
                }
                var1_1 = c.e;
                var1_1 = var1_1.a();
                var11_13 = a.class;
                var11_13 = var1_1 = var1_1.h((Class)var11_13);
                var11_13 = (a)var1_1;
                var7_9.label = var10_12;
                var5_7 = 0;
                var12_14 = null;
                var14_16 = 1;
                var1_1 = a$a.a((a)var11_13, null, (RequestBody)var13_15, var7_9, var14_16, null);
                if (var1_1 != var3_5) ** GOTO lbl-1000
                return var3_5;
            }
lbl-1000:
            // 2 sources

            {
                block12: {
                    var1_1 = (ConsumeJudgeResponse)var1_1;
                    var1_1 = var1_1.getList();
                    if (var1_1 == null) ** GOTO lbl-1000
                    var1_1 = (Iterable)var1_1;
                    var1_1 = var1_1.iterator();
                    while (var2_4 = var1_1.hasNext()) {
                        var11_13 = var3_5 = var1_1.next();
                        var11_13 = (ConsumeJudgeItem)var3_5;
                        var4_6 = Intrinsics.c(var11_13 = var11_13.getConsumeType(), var8_10);
                        if (var4_6 == 0) continue;
                        break block12;
                    }
                    var2_4 = false;
                    var3_5 = null;
                }
                var3_5 = (ConsumeJudgeItem)var3_5;
                if (var3_5 != null && (var1_1 = var3_5.isConsume()) != null) {
                    var15_17 = var1_1.booleanValue();
                } else lbl-1000:
                // 2 sources

                {
                    var15_17 = false;
                    var1_1 = null;
                }
                var3_5 = lg.a.a;
                var11_13 = "KidsAccountManager";
                var12_14 = new StringBuilder();
                var13_15 = "shouldShowAutoPopup response result: ";
                var12_14.append((String)var13_15);
                var12_14.append(var15_17);
                var12_14 = var12_14.toString();
                var16_18 = 4;
                var14_16 = 0;
                var6_8 = 0;
                var13_15 = null;
                lg.a$a.f((lg.a$a)var3_5, (String)var11_13, (String)var12_14, false, var16_18, null);
                var9_11 = var15_17;
                return Boxing.a(var9_11);
            }
        }
        var3_5 = lg.a.a;
        var1_3 = var1_2.getMessage();
        var11_13 = new StringBuilder();
        var12_14 = "shouldShowAutoPopup error: ";
        var11_13.append((String)var12_14);
        var11_13.append(var1_3);
        var1_3 = var11_13.toString();
        var11_13 = "KidsAccountManager";
        var3_5.i((String)var11_13, var1_3, (boolean)var10_12);
        return Boxing.a(var9_11);
    }

    public final void p(String object) {
        Object object2 = "pinHash";
        Intrinsics.h(object, (String)object2);
        KidsProfile kidsProfile = this.f();
        if (kidsProfile == null) {
            return;
        }
        object2 = com.transsion.baselib.report.launch.b.a.b();
        Gson gson = b;
        object = KidsProfile.copy$default(kidsProfile, null, null, 0, null, null, (String)object, null, null, null, 479, null);
        object = gson.toJson(object);
        ((MMKV)object2).v("kids_profile", (String)object);
    }

    public final boolean q(String string2) {
        Intrinsics.h(string2, "inputPin");
        KidsProfile kidsProfile = this.f();
        if (kidsProfile == null) {
            return false;
        }
        return Intrinsics.c(kidsProfile.getPinHash(), string2);
    }
}

