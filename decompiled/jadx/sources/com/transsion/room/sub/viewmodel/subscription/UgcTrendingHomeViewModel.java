package com.transsion.room.sub.viewmodel.subscription;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.room.sub.fragment.subscription.SubscriptionFragment;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import lq.c;

/* compiled from: source */
public final class UgcTrendingHomeViewModel extends b {

    /* renamed from: i  reason: collision with root package name */
    public static final a f60651i = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private Integer f60652b = 1;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public Integer f60653c = 8;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final c f60654d = ((c) zg.c.f2522e.a().h(c.class));

    /* renamed from: e  reason: collision with root package name */
    private String f60655e = "";

    /* renamed from: f  reason: collision with root package name */
    private SubscriptionFragment.TabType f60656f = SubscriptionFragment.TabType.HOTTEST;

    /* renamed from: g  reason: collision with root package name */
    private boolean f60657g;

    /* renamed from: h  reason: collision with root package name */
    private final b0 f60658h = new b0();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UgcTrendingHomeViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    public final void e(Integer num, String str) {
        this.f60655e = str;
        this.f60652b = num;
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new UgcTrendingHomeViewModel$getUgcHomeTrendingData$1(num, this, str, (Continuation<? super UgcTrendingHomeViewModel$getUgcHomeTrendingData$1>) null), 2, (Object) null);
    }

    public final b0 f() {
        return this.f60658h;
    }

    public final boolean g() {
        return this.f60657g;
    }

    public final void h(Integer num) {
        this.f60657g = false;
        if (num == null || num.intValue() > 0) {
            a.C0299a aVar = lg.a.f27369a;
            aVar.c("UgcTrendingHomeViewModel", "loadMore: load nextPage=" + num, true);
            e(num, this.f60655e);
            return;
        }
        lg.a.f27369a.x("UgcTrendingHomeViewModel", "loadMore: nextPage is null or empty, cannot load more", true);
        this.f60658h.n((Object) null);
    }

    public final void i() {
        lg.a.f27369a.c("UgcTrendingHomeViewModel", "refresh: reset page to 1 and load first page", true);
        this.f60652b = 1;
        String apiValue = this.f60656f.getApiValue();
        this.f60655e = apiValue;
        this.f60657g = true;
        e(this.f60652b, apiValue);
    }
}
