/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.gemini;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Parcelable;
import com.blankj.utilcode.util.Utils;
import com.cloud.hisavana.sdk.common.activity.c;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.gemini.AbsBiddingBuyOutGemini$a;
import com.transsion.ad.bidding.gemini.AbsBiddingBuyOutGemini$myReceiver$1;
import com.transsion.ad.bidding.h5.BiddingBuyOutH5AdSourceActivity;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.scene.a;
import java.io.Serializable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import oi.b;
import oi.b$a;

public abstract class AbsBiddingBuyOutGemini
implements b {
    public static final AbsBiddingBuyOutGemini$a g;
    private di.a a;
    private String b = "";
    private Integer c;
    private Boolean d;
    private boolean e;
    private final BroadcastReceiver f;

    static {
        AbsBiddingBuyOutGemini$a absBiddingBuyOutGemini$a;
        g = absBiddingBuyOutGemini$a = new AbsBiddingBuyOutGemini$a(null);
    }

    public AbsBiddingBuyOutGemini() {
        Object object = Boolean.TRUE;
        this.d = object;
        this.f = object = new AbsBiddingBuyOutGemini$myReceiver$1(this);
    }

    public static final /* synthetic */ void a(AbsBiddingBuyOutGemini absBiddingBuyOutGemini, Context context, Intent intent) {
        absBiddingBuyOutGemini.p(context, intent);
    }

    private final Class d(BiddingIntermediateMaterialBean parcelable) {
        boolean bl;
        AdPlanSourceManager adPlanSourceManager = AdPlanSourceManager.a;
        if (parcelable != null) {
            parcelable = parcelable.getPlans();
        } else {
            bl = false;
            parcelable = null;
        }
        bl = adPlanSourceManager.c((AdPlans)parcelable);
        if (bl) {
            return BiddingBuyOutH5AdSourceActivity.class;
        }
        return this.c();
    }

    private final String g() {
        String string2 = this.f();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("com.transsion.ad.bidding.");
        stringBuilder.append(string2);
        stringBuilder.append(".click");
        return stringBuilder.toString();
    }

    private final String h() {
        String string2 = this.f();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("com.transsion.ad.bidding.");
        stringBuilder.append(string2);
        stringBuilder.append(".close");
        return stringBuilder.toString();
    }

    private final String i() {
        String string2 = this.f();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("com.transsion.ad.bidding.");
        stringBuilder.append(string2);
        stringBuilder.append(".display");
        return stringBuilder.toString();
    }

    private final String j() {
        String string2 = this.f();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("com.transsion.ad.bidding.");
        stringBuilder.append(string2);
        stringBuilder.append(".display_timestamp");
        return stringBuilder.toString();
    }

    private final di.a k() {
        return this.a;
    }

    private final String l() {
        String string2 = this.f();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("com.transsion.ad.bidding.");
        stringBuilder.append(string2);
        stringBuilder.append(".resume");
        return stringBuilder.toString();
    }

    private final String m() {
        String string2 = this.f();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("com.transsion.ad.bidding.");
        stringBuilder.append(string2);
        stringBuilder.append(".rewarded");
        return stringBuilder.toString();
    }

    private final String n() {
        String string2 = this.f();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("com.transsion.ad.bidding.");
        stringBuilder.append(string2);
        stringBuilder.append(".show_error");
        return stringBuilder.toString();
    }

    private final void p(Context object, Intent object2) {
        String string2;
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 33;
        String string3 = "ad_max_ecpm_object";
        object = n8 >= n9 ? (BiddingIntermediateMaterialBean)com.cloud.hisavana.sdk.common.activity.c.a((Intent)object2, string3, BiddingIntermediateMaterialBean.class) : (BiddingIntermediateMaterialBean)((Intent)object2).getParcelableExtra(string3);
        String string4 = "display_timestamp";
        long l8 = 0L;
        long l9 = ((Intent)object2).getLongExtra(string4, l8);
        boolean bl = Intrinsics.c(object2 = ((Intent)object2).getAction(), string2 = this.l());
        if (bl) {
            object2 = this.k();
            if (object2 != null) {
                ((di.a)object2).f((BiddingIntermediateMaterialBean)object);
            }
        } else {
            string2 = this.i();
            bl = Intrinsics.c(object2, string2);
            if (bl) {
                object2 = this.k();
                if (object2 != null) {
                    ((di.a)object2).c((BiddingIntermediateMaterialBean)object);
                }
            } else {
                string2 = this.g();
                bl = Intrinsics.c(object2, string2);
                if (bl) {
                    object2 = this.k();
                    if (object2 != null) {
                        ((di.a)object2).a((BiddingIntermediateMaterialBean)object);
                    }
                } else {
                    string2 = this.m();
                    bl = Intrinsics.c(object2, string2);
                    if (bl) {
                        object2 = this.k();
                        if (object2 != null) {
                            ((di.a)object2).g((BiddingIntermediateMaterialBean)object);
                        }
                    } else {
                        string2 = this.j();
                        bl = Intrinsics.c(object2, string2);
                        if (bl) {
                            object2 = this.k();
                            if (object2 != null) {
                                ((di.a)object2).d((BiddingIntermediateMaterialBean)object, l9);
                            }
                        } else {
                            string4 = this.h();
                            n9 = Intrinsics.c(object2, string4) ? 1 : 0;
                            if (n9 != 0) {
                                object2 = this.k();
                                if (object2 != null) {
                                    ((di.a)object2).b((BiddingIntermediateMaterialBean)object);
                                }
                            } else {
                                string4 = this.n();
                                boolean bl2 = Intrinsics.c(object2, string4);
                                if (bl2 && (object2 = this.k()) != null) {
                                    n9 = 0;
                                    string4 = null;
                                    ((di.a)object2).h(null, (BiddingIntermediateMaterialBean)object);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void b() {
        r1.a a9 = r1.a.b(Utils.a());
        BroadcastReceiver broadcastReceiver = this.f;
        a9.e(broadcastReceiver);
        this.s(null);
        this.e = false;
    }

    public abstract Class c();

    public final String e() {
        a a9 = com.transsion.ad.scene.a.a;
        String string2 = this.getSceneId();
        return a9.a(string2);
    }

    public abstract String f();

    public String getClassTag() {
        return b$a.a(this);
    }

    public String getSceneId() {
        return this.b;
    }

    public final AbsBiddingBuyOutGemini o(Boolean bl) {
        this.d = bl;
        return this;
    }

    public void onLog(int n8, String string2, String string3, boolean bl) {
        b$a.b(this, n8, string2, string3, bl);
    }

    public final AbsBiddingBuyOutGemini q() {
        boolean bl = this.e;
        if (!bl) {
            this.e = bl = true;
            IntentFilter intentFilter = new IntentFilter();
            Object object = this.l();
            intentFilter.addAction((String)object);
            object = this.i();
            intentFilter.addAction((String)object);
            object = this.g();
            intentFilter.addAction((String)object);
            object = this.m();
            intentFilter.addAction((String)object);
            object = this.j();
            intentFilter.addAction((String)object);
            object = this.h();
            intentFilter.addAction((String)object);
            object = this.n();
            intentFilter.addAction((String)object);
            object = r1.a.b(Utils.a());
            BroadcastReceiver broadcastReceiver = this.f;
            ((r1.a)object).c(broadcastReceiver, intentFilter);
        }
        return this;
    }

    public final AbsBiddingBuyOutGemini r(Integer n8) {
        this.c = n8;
        return this;
    }

    public final AbsBiddingBuyOutGemini s(di.a a9) {
        this.a = a9;
        return this;
    }

    public final AbsBiddingBuyOutGemini t(String string2) {
        Intrinsics.h(string2, "sceneId");
        this.b = string2;
        return this;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void u(Context object, String object2, BiddingIntermediateMaterialBean object3) {
        block6: {
            Throwable throwable2;
            block5: {
                block4: {
                    block3: {
                        Intrinsics.h(object2, "sceneId");
                        try {
                            Object object4 = Result.Companion;
                            if (object == null) break block3;
                            Object object5 = this.d((BiddingIntermediateMaterialBean)object3);
                            object4 = new Intent((Context)object, (Class<?>)object5);
                            object5 = "scene_id";
                            ((Intent)object4).putExtra((String)object5, (String)object2);
                            object2 = "ad_max_ecpm_object";
                            ((Intent)object4).putExtra((String)object2, (Parcelable)object3);
                            object2 = "app_layout_id";
                            object3 = this.c;
                            ((Intent)object4).putExtra((String)object2, (Serializable)object3);
                            object2 = "is_show_member_btn";
                            object3 = this.d;
                            ((Intent)object4).putExtra((String)object2, (Serializable)object3);
                            object2 = "action_resume";
                            object3 = this.l();
                            ((Intent)object4).putExtra((String)object2, (String)object3);
                            object2 = "action_display";
                            object3 = this.i();
                            ((Intent)object4).putExtra((String)object2, (String)object3);
                            object2 = "action_click";
                            object3 = this.g();
                            ((Intent)object4).putExtra((String)object2, (String)object3);
                            object2 = "action_display_timestamp";
                            object3 = this.j();
                            ((Intent)object4).putExtra((String)object2, (String)object3);
                            object2 = "action_rewarded";
                            object3 = this.m();
                            ((Intent)object4).putExtra((String)object2, (String)object3);
                            object2 = "action_close";
                            object3 = this.h();
                            ((Intent)object4).putExtra((String)object2, (String)object3);
                            object2 = "show_error";
                            object3 = this.n();
                            ((Intent)object4).putExtra((String)object2, (String)object3);
                            ((Context)object).startActivity((Intent)object4);
                            object = Unit.a;
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    object = null;
                }
                object = Result.constructor-impl(object);
                break block6;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object == null) {
            return;
        }
        object2 = this.k();
        if (object2 == null) return;
        object = String.valueOf(((Throwable)object).getMessage());
        int n8 = 102;
        object3 = new TAdErrorCode(n8, (String)object);
        ((di.a)object2).h((TAdErrorCode)object3, null);
    }
}

