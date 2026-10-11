package com.transsion.room.sub.viewmodel.subscription;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import zg.c;

/* compiled from: source */
public final class SubscriptionFeedListViewModel extends b {

    /* renamed from: f  reason: collision with root package name */
    public static final a f60635f = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static int f60636g = 8;

    /* renamed from: b  reason: collision with root package name */
    private String f60637b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f60638c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final lq.a f60639d = ((lq.a) c.f2522e.a().h(lq.a.class));

    /* renamed from: e  reason: collision with root package name */
    private final b0 f60640e = new b0();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SubscriptionFeedListViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    public final b0 e() {
        return this.f60640e;
    }

    public final void f(String str) {
        this.f60637b = str;
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new SubscriptionFeedListViewModel$getSubscriptionFeedData$1(this, str, (Continuation<? super SubscriptionFeedListViewModel$getSubscriptionFeedData$1>) null), 2, (Object) null);
    }

    public final boolean g() {
        return this.f60638c;
    }

    public final void h(String str) {
        this.f60638c = false;
        if (str == null || str.length() == 0) {
            lg.a.f27369a.x("SubscriptionFeedListViewModel", "loadMore: nextCursor is null or empty, cannot load more", true);
            this.f60640e.n((Object) null);
            return;
        }
        a.C0299a aVar = lg.a.f27369a;
        aVar.c("SubscriptionFeedListViewModel", "loadMore: load nextCursor=" + str, true);
        f(str);
    }

    public final void i() {
        lg.a.f27369a.c("SubscriptionFeedListViewModel", "refresh: reset page to 1 and load first page", true);
        this.f60638c = true;
        f("");
    }
}
