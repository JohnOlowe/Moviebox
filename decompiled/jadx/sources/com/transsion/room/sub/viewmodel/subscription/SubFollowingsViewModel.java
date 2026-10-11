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
public final class SubFollowingsViewModel extends b {

    /* renamed from: g  reason: collision with root package name */
    public static final a f60629g = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private String f60630b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f60631c = 8;

    /* renamed from: d  reason: collision with root package name */
    private boolean f60632d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final lq.b f60633e = ((lq.b) c.f2522e.a().h(lq.b.class));

    /* renamed from: f  reason: collision with root package name */
    private final b0 f60634f = new b0();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SubFollowingsViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    public final b0 e() {
        return this.f60634f;
    }

    public final void f(String str) {
        this.f60630b = str;
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new SubFollowingsViewModel$getSubscriptionFollowingsData$1(this, str, (Continuation<? super SubFollowingsViewModel$getSubscriptionFollowingsData$1>) null), 2, (Object) null);
    }

    public final boolean g() {
        return this.f60632d;
    }

    public final void h(String str) {
        this.f60632d = false;
        if (str == null || str.length() == 0) {
            lg.a.f27369a.x("SubFollowingsViewModel", "loadMore: nextPage is null or empty, cannot load more", true);
            this.f60634f.n((Object) null);
            return;
        }
        a.C0299a aVar = lg.a.f27369a;
        aVar.c("SubFollowingsViewModel", "loadMore: load nextCursor=" + str, true);
        f(str);
    }

    public final void i() {
        lg.a.f27369a.c("SubFollowingsViewModel", "refresh: reset page to 1 and load first page", true);
        this.f60630b = "";
        this.f60632d = true;
        f("");
    }
}
