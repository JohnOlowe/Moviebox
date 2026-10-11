package com.transsion.ad.bidding.splash;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.blankj.utilcode.util.Utils;
import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.bean.TAdRequestBody;
import com.hisavana.common.interfacz.OnSkipListener;
import com.hisavana.mediation.ad.TSplashAd;
import com.hisavana.mediation.ad.TSplashView;
import com.transsion.ad.MBAd;
import com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager;
import gi.d;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class a extends AbsBiddingInterceptHiSavanaAdManager {

    /* renamed from: n  reason: collision with root package name */
    public static final C0655a f51390n = new C0655a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public static final Lazy f51391o = LazyKt.b(new d());

    /* renamed from: i  reason: collision with root package name */
    private TSplashAd f51392i;

    /* renamed from: j  reason: collision with root package name */
    private String f51393j;

    /* renamed from: k  reason: collision with root package name */
    private Integer f51394k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public WeakReference f51395l;

    /* renamed from: m  reason: collision with root package name */
    private WeakReference f51396m;

    /* renamed from: com.transsion.ad.bidding.splash.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0655a {
        public /* synthetic */ C0655a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final HashMap b() {
            return (HashMap) a.f51391o.getValue();
        }

        public final a a(String str) {
            String h11;
            if (TextUtils.isEmpty(str) || (h11 = com.transsion.ad.scene.a.f51559a.h(str)) == null) {
                return null;
            }
            a aVar = (a) b().get(h11);
            if (aVar == null) {
                aVar = new a();
                aVar.q(h11);
                b().put(h11, aVar);
            }
            aVar.y(str);
            return aVar;
        }

        private C0655a() {
        }
    }

    /* compiled from: source */
    public static final class b implements OnSkipListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f51397a;

        b(a aVar) {
            this.f51397a = aVar;
        }

        public void onClick() {
            Context context;
            oi.a.o(oi.a.f62864a, "ad_s", "BiddingHisavanaSplashActivity --> onSkipClick()", 0, false, 12, (Object) null);
            WeakReference w11 = this.f51397a.f51395l;
            BiddingHisavanaSplashActivity biddingHisavanaSplashActivity = null;
            if (w11 != null) {
                context = (Activity) w11.get();
            } else {
                context = null;
            }
            if (context instanceof BiddingHisavanaSplashActivity) {
                biddingHisavanaSplashActivity = (BiddingHisavanaSplashActivity) context;
            }
            if (biddingHisavanaSplashActivity != null) {
                biddingHisavanaSplashActivity.R();
            }
        }

        public void onTimeReach() {
            Context context;
            oi.a.o(oi.a.f62864a, "ad_s", "BiddingHisavanaSplashActivity --> onTimeReach()", 0, false, 12, (Object) null);
            WeakReference w11 = this.f51397a.f51395l;
            BiddingHisavanaSplashActivity biddingHisavanaSplashActivity = null;
            if (w11 != null) {
                context = (Activity) w11.get();
            } else {
                context = null;
            }
            if (context instanceof BiddingHisavanaSplashActivity) {
                biddingHisavanaSplashActivity = (BiddingHisavanaSplashActivity) context;
            }
            if (biddingHisavanaSplashActivity != null) {
                biddingHisavanaSplashActivity.T();
            }
        }
    }

    public static /* synthetic */ void A(a aVar, BiddingHisavanaSplashActivity biddingHisavanaSplashActivity, TSplashView tSplashView, View view, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            view = null;
        }
        aVar.z(biddingHisavanaSplashActivity, tSplashView, view);
    }

    /* access modifiers changed from: private */
    public static final HashMap x() {
        return new HashMap();
    }

    public ce.b e() {
        String str;
        boolean z10;
        if (this.f51392i == null) {
            TSplashAd tSplashAd = new TSplashAd(Utils.a(), i());
            this.f51392i = tSplashAd;
            tSplashAd.setRequestBody(new TAdRequestBody.AdRequestBodyBuild().setAdditionalListener(this).build());
            TSplashAd tSplashAd2 = this.f51392i;
            if (tSplashAd2 != null) {
                tSplashAd2.setSplashMode(2);
            }
            TSplashAd tSplashAd3 = this.f51392i;
            if (tSplashAd3 != null) {
                tSplashAd3.setOnSkipListener(new b(this));
            }
            TSplashAd tSplashAd4 = this.f51392i;
            if (tSplashAd4 != null) {
                MBAd mBAd = MBAd.f51109a;
                MBAd.a c11 = mBAd.c();
                if (c11 == null || (str = c11.f()) == null) {
                    str = "";
                }
                MBAd.a c12 = mBAd.c();
                if (c12 != null) {
                    z10 = c12.l();
                } else {
                    z10 = false;
                }
                tSplashAd4.setOnlySourceAdx(str, z10);
            }
        }
        return this.f51392i;
    }

    public int f() {
        return 5;
    }

    public String getLogTag() {
        return "ad_s";
    }

    public void o() {
        TSplashAd tSplashAd = this.f51392i;
        if (tSplashAd != null) {
            tSplashAd.destroy();
        }
        this.f51392i = null;
    }

    public void r(Activity activity, String str, Integer num, Map map) {
        Object obj;
        TSplashAd tSplashAd;
        Intrinsics.h(activity, "topActivity");
        Intrinsics.h(str, "sceneId");
        this.f51394k = num;
        this.f51396m = new WeakReference(activity);
        if (com.transsion.ad.strategy.d.f51589a.d(map) && (tSplashAd = this.f51392i) != null) {
            tSplashAd.setContainVulgarContent(true);
        }
        try {
            Result.Companion companion = Result.Companion;
            Intent intent = new Intent(activity, BiddingHisavanaSplashActivity.class);
            intent.putExtra("key_scene_id", str);
            activity.startActivity(intent);
            obj = Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r82 = Result.m4exceptionOrNullimpl(obj);
        if (r82 != null) {
            oi.a aVar = oi.a.f62864a;
            String message = r82.getMessage();
            oi.a.o(aVar, "ad_s", "程序化开屏 show 异常 --> " + message, 0, false, 12, (Object) null);
            di.a h11 = h();
            if (h11 != null) {
                String message2 = r82.getMessage();
                h11.onShowError(new TAdErrorCode(-1, "程序化开屏 show 异常 --> " + message2), new AdditionalInfo());
            }
        }
    }

    public final void y(String str) {
        this.f51393j = str;
    }

    public final void z(BiddingHisavanaSplashActivity biddingHisavanaSplashActivity, TSplashView tSplashView, View view) {
        TSplashAd tSplashAd;
        Intrinsics.h(biddingHisavanaSplashActivity, "activity");
        this.f51395l = new WeakReference(biddingHisavanaSplashActivity);
        if (tSplashView != null && (tSplashAd = this.f51392i) != null) {
            tSplashAd.showAd(tSplashView, view);
        }
    }
}
