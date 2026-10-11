package com.transsion.rewardscenter.model;

import android.app.Application;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.cloud.tmc.integration.event.EventConstants;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.payment.lib.f;
import com.transsion.rewardscenter.utils.q;
import com.transsion.rewardscenterapi.Banner;
import com.transsion.rewardscenterapi.Lottery;
import com.transsion.rewardscenterapi.SkuPoint;
import com.transsion.rewardscenterapi.User;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import up.a;
import zg.c;

/* compiled from: source */
public final class RewardsCenterModel extends b {

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f59810b = LazyKt.b(new e());

    /* renamed from: c  reason: collision with root package name */
    private final b0 f59811c = new b0();

    /* renamed from: d  reason: collision with root package name */
    private final b0 f59812d = new b0();

    /* renamed from: e  reason: collision with root package name */
    private final b0 f59813e = new b0();

    /* renamed from: f  reason: collision with root package name */
    private final b0 f59814f = new b0();

    /* renamed from: g  reason: collision with root package name */
    private final b0 f59815g = new b0();

    /* renamed from: h  reason: collision with root package name */
    private final b0 f59816h = new b0(Boolean.FALSE);

    /* renamed from: i  reason: collision with root package name */
    private final b0 f59817i = new b0();

    /* renamed from: j  reason: collision with root package name */
    private String f59818j;

    /* renamed from: k  reason: collision with root package name */
    private final b0 f59819k = new b0();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RewardsCenterModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    public static /* synthetic */ void h(RewardsCenterModel rewardsCenterModel, String str, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        rewardsCenterModel.g(str, z10);
    }

    public static /* synthetic */ void j(RewardsCenterModel rewardsCenterModel, Function0 function0, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            function0 = null;
        }
        rewardsCenterModel.i(function0);
    }

    /* access modifiers changed from: private */
    public final a s() {
        return (a) this.f59810b.getValue();
    }

    /* access modifiers changed from: private */
    public static final a z() {
        return (a) c.f2522e.a().h(a.class);
    }

    public final void A(String str) {
        this.f59818j = str;
    }

    public final void B(String str, String str2, String str3) {
        Intrinsics.h(str, "cc");
        Intrinsics.h(str2, "number");
        Intrinsics.h(str3, "iso");
        String str4 = this.f59818j;
        if (str4 != null && str4.length() != 0) {
            t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new RewardsCenterModel$submitAndClaim$1(this, str4, str, str2, str3, (Continuation<? super RewardsCenterModel$submitAndClaim$1>) null), 3, (Object) null);
        }
    }

    public final void C(int i11) {
        User user = (User) this.f59812d.f();
        if (user != null) {
            this.f59812d.q(User.copy$default(user, i11, (String) null, (String) null, false, 14, (Object) null));
        }
    }

    public final void e(String str) {
        Intrinsics.h(str, "drawResultId");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new RewardsCenterModel$claim$1(str, this, (Continuation<? super RewardsCenterModel$claim$1>) null), 3, (Object) null);
    }

    public final void f(String str) {
        Intrinsics.h(str, "drawResultId");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new RewardsCenterModel$claimVip$1(this, str, (Continuation<? super RewardsCenterModel$claimVip$1>) null), 3, (Object) null);
    }

    public final void g(String str, boolean z10) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new RewardsCenterModel$drawTask$1(this, str, z10, (Continuation<? super RewardsCenterModel$drawTask$1>) null), 3, (Object) null);
    }

    public final void i(Function0 function0) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new RewardsCenterModel$fetchRewardsCenterData$1(function0, this, (Continuation<? super RewardsCenterModel$fetchRewardsCenterData$1>) null), 3, (Object) null);
    }

    public final String k() {
        Lottery lottery = (Lottery) this.f59811c.f();
        if (lottery != null) {
            return lottery.getActivityId();
        }
        return null;
    }

    public final SkuPoint l() {
        Banner banner;
        Lottery lottery = (Lottery) this.f59811c.f();
        if (lottery == null || (banner = lottery.getBanner()) == null) {
            return null;
        }
        return banner.getSku();
    }

    public final b0 m() {
        return this.f59817i;
    }

    public final b0 n() {
        return this.f59819k;
    }

    public final b0 o() {
        return this.f59816h;
    }

    public final b0 p() {
        return this.f59811c;
    }

    public final String q() {
        return this.f59818j;
    }

    public final b0 r() {
        return this.f59813e;
    }

    public final b0 t() {
        return this.f59815g;
    }

    public final String u() {
        Banner banner;
        Lottery lottery = (Lottery) this.f59811c.f();
        if (lottery == null || (banner = lottery.getBanner()) == null) {
            return null;
        }
        return banner.getSkuId();
    }

    public final b0 v() {
        return this.f59814f;
    }

    public final User w() {
        return (User) this.f59812d.f();
    }

    public final b0 x() {
        return this.f59812d;
    }

    public final void y(AppCompatActivity appCompatActivity, String str, int i11) {
        String str2 = str;
        AppCompatActivity appCompatActivity2 = appCompatActivity;
        Intrinsics.h(appCompatActivity, "activity");
        Intrinsics.h(str, "phone");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("phone", str);
        linkedHashMap.put("activity", "lottery");
        linkedHashMap.put(EventConstants.KEY_SOURCE, String.valueOf(i11));
        q.a("payment", linkedHashMap);
        f a11 = f.f56683b.a();
        String u11 = u();
        if (u11 == null) {
            u11 = "";
        }
        String str3 = u11;
        f.f(a11, appCompatActivity, str3, (Double) null, (String) null, false, linkedHashMap, new RewardsCenterModel$payment$1(this), (Function1) null, 148, (Object) null);
    }
}
