package com.transsion.room.sub.viewmodel.subscription;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.cloud.config.utils.CommonUtils;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import zg.c;

/* compiled from: source */
public final class SubscriptionViewModel extends b {

    /* renamed from: k  reason: collision with root package name */
    public static final a f60641k = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private final b0 f60642b = new b0();

    /* renamed from: c  reason: collision with root package name */
    private final b0 f60643c = new b0();

    /* renamed from: d  reason: collision with root package name */
    private final b0 f60644d = new b0();

    /* renamed from: e  reason: collision with root package name */
    private final b0 f60645e = new b0();

    /* renamed from: f  reason: collision with root package name */
    private final b0 f60646f = new b0();

    /* renamed from: g  reason: collision with root package name */
    private final b0 f60647g = new b0();

    /* renamed from: h  reason: collision with root package name */
    private int f60648h = 1;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public final lq.a f60649i = ((lq.a) c.f2522e.a().h(lq.a.class));

    /* renamed from: j  reason: collision with root package name */
    private String f60650j;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SubscriptionViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    public final b0 d() {
        return this.f60642b;
    }

    public final void e(String str) {
        Intrinsics.h(str, CommonUtils.PARAM_UID);
        this.f60650j = str;
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new SubscriptionViewModel$getSubscriptionStatsData$1(this, str, (Continuation<? super SubscriptionViewModel$getSubscriptionStatsData$1>) null), 2, (Object) null);
    }
}
