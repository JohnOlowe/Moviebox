package com.transsion.ad.bidding.gemini;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.blankj.utilcode.util.Utils;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.h5.BiddingBuyOutH5AdSourceActivity;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oi.b;

/* compiled from: source */
public abstract class AbsBiddingBuyOutGemini implements b {

    /* renamed from: g  reason: collision with root package name */
    public static final a f51276g = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private di.a f51277a;

    /* renamed from: b  reason: collision with root package name */
    private String f51278b = "";

    /* renamed from: c  reason: collision with root package name */
    private Integer f51279c;

    /* renamed from: d  reason: collision with root package name */
    private Boolean f51280d = Boolean.TRUE;

    /* renamed from: e  reason: collision with root package name */
    private boolean f51281e;

    /* renamed from: f  reason: collision with root package name */
    private final BroadcastReceiver f51282f = new AbsBiddingBuyOutGemini$myReceiver$1(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final Class d(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        AdPlans adPlans;
        AdPlanSourceManager adPlanSourceManager = AdPlanSourceManager.f51524a;
        if (biddingIntermediateMaterialBean != null) {
            adPlans = biddingIntermediateMaterialBean.getPlans();
        } else {
            adPlans = null;
        }
        if (adPlanSourceManager.c(adPlans)) {
            return BiddingBuyOutH5AdSourceActivity.class;
        }
        return c();
    }

    private final String g() {
        String f11 = f();
        return "com.transsion.ad.bidding." + f11 + ".click";
    }

    private final String h() {
        String f11 = f();
        return "com.transsion.ad.bidding." + f11 + ".close";
    }

    private final String i() {
        String f11 = f();
        return "com.transsion.ad.bidding." + f11 + ".display";
    }

    private final String j() {
        String f11 = f();
        return "com.transsion.ad.bidding." + f11 + ".display_timestamp";
    }

    private final di.a k() {
        return this.f51277a;
    }

    private final String l() {
        String f11 = f();
        return "com.transsion.ad.bidding." + f11 + ".resume";
    }

    private final String m() {
        String f11 = f();
        return "com.transsion.ad.bidding." + f11 + ".rewarded";
    }

    private final String n() {
        String f11 = f();
        return "com.transsion.ad.bidding." + f11 + ".show_error";
    }

    /* access modifiers changed from: private */
    public final void p(Context context, Intent intent) {
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean;
        di.a k11;
        if (Build.VERSION.SDK_INT >= 33) {
            biddingIntermediateMaterialBean = (BiddingIntermediateMaterialBean) intent.getParcelableExtra("ad_max_ecpm_object", BiddingIntermediateMaterialBean.class);
        } else {
            biddingIntermediateMaterialBean = (BiddingIntermediateMaterialBean) intent.getParcelableExtra("ad_max_ecpm_object");
        }
        long longExtra = intent.getLongExtra("display_timestamp", 0);
        String action = intent.getAction();
        if (Intrinsics.c(action, l())) {
            di.a k12 = k();
            if (k12 != null) {
                k12.f(biddingIntermediateMaterialBean);
            }
        } else if (Intrinsics.c(action, i())) {
            di.a k13 = k();
            if (k13 != null) {
                k13.c(biddingIntermediateMaterialBean);
            }
        } else if (Intrinsics.c(action, g())) {
            di.a k14 = k();
            if (k14 != null) {
                k14.a(biddingIntermediateMaterialBean);
            }
        } else if (Intrinsics.c(action, m())) {
            di.a k15 = k();
            if (k15 != null) {
                k15.g(biddingIntermediateMaterialBean);
            }
        } else if (Intrinsics.c(action, j())) {
            di.a k16 = k();
            if (k16 != null) {
                k16.d(biddingIntermediateMaterialBean, longExtra);
            }
        } else if (Intrinsics.c(action, h())) {
            di.a k17 = k();
            if (k17 != null) {
                k17.b(biddingIntermediateMaterialBean);
            }
        } else if (Intrinsics.c(action, n()) && (k11 = k()) != null) {
            k11.h((TAdErrorCode) null, biddingIntermediateMaterialBean);
        }
    }

    public final void b() {
        r1.a.b(Utils.a()).e(this.f51282f);
        s((di.a) null);
        this.f51281e = false;
    }

    public abstract Class c();

    public final String e() {
        return com.transsion.ad.scene.a.f51559a.a(getSceneId());
    }

    public abstract String f();

    public String getClassTag() {
        return b.a.a(this);
    }

    public String getSceneId() {
        return this.f51278b;
    }

    public final AbsBiddingBuyOutGemini o(Boolean bool) {
        this.f51280d = bool;
        return this;
    }

    public void onLog(int i11, String str, String str2, boolean z10) {
        b.a.b(this, i11, str, str2, z10);
    }

    public final AbsBiddingBuyOutGemini q() {
        if (!this.f51281e) {
            this.f51281e = true;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(l());
            intentFilter.addAction(i());
            intentFilter.addAction(g());
            intentFilter.addAction(m());
            intentFilter.addAction(j());
            intentFilter.addAction(h());
            intentFilter.addAction(n());
            r1.a.b(Utils.a()).c(this.f51282f, intentFilter);
        }
        return this;
    }

    public final AbsBiddingBuyOutGemini r(Integer num) {
        this.f51279c = num;
        return this;
    }

    public final AbsBiddingBuyOutGemini s(di.a aVar) {
        this.f51277a = aVar;
        return this;
    }

    public final AbsBiddingBuyOutGemini t(String str) {
        Intrinsics.h(str, "sceneId");
        this.f51278b = str;
        return this;
    }

    public final void u(Context context, String str, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        Object obj;
        di.a k11;
        Unit unit;
        Intrinsics.h(str, "sceneId");
        try {
            Result.Companion companion = Result.Companion;
            if (context != null) {
                Intent intent = new Intent(context, d(biddingIntermediateMaterialBean));
                intent.putExtra("scene_id", str);
                intent.putExtra("ad_max_ecpm_object", biddingIntermediateMaterialBean);
                intent.putExtra("app_layout_id", this.f51279c);
                intent.putExtra("is_show_member_btn", this.f51280d);
                intent.putExtra("action_resume", l());
                intent.putExtra("action_display", i());
                intent.putExtra("action_click", g());
                intent.putExtra("action_display_timestamp", j());
                intent.putExtra("action_rewarded", m());
                intent.putExtra("action_close", h());
                intent.putExtra("show_error", n());
                context.startActivity(intent);
                unit = Unit.f74408a;
            } else {
                unit = null;
            }
            obj = Result.m1constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r42 = Result.m4exceptionOrNullimpl(obj);
        if (r42 != null && (k11 = k()) != null) {
            k11.h(new TAdErrorCode(102, String.valueOf(r42.getMessage())), (BiddingIntermediateMaterialBean) null);
        }
    }
}
