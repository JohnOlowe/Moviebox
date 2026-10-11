package com.transsion.rewardscenter.model;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.rewardscenterapi.ClaimReceiverRequest;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

/* compiled from: source */
public final class ClaimRewardViewModel extends b {

    /* renamed from: b  reason: collision with root package name */
    private final b0 f59807b = new b0(Boolean.FALSE);

    /* renamed from: c  reason: collision with root package name */
    private final b0 f59808c = new b0();

    /* renamed from: d  reason: collision with root package name */
    private final b0 f59809d = new b0();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ClaimRewardViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public final void d(String str) {
        if (str.length() == 0) {
            this.f59807b.n(Boolean.FALSE);
            this.f59808c.n(new Pair(null, null));
            return;
        }
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ClaimRewardViewModel$claim$1(str, this, (Continuation<? super ClaimRewardViewModel$claim$1>) null), 3, (Object) null);
    }

    public final b0 e() {
        return this.f59809d;
    }

    public final b0 f() {
        return this.f59808c;
    }

    public final b0 g() {
        return this.f59807b;
    }

    public final void h(ClaimReceiverRequest claimReceiverRequest) {
        Intrinsics.h(claimReceiverRequest, "requestBody");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ClaimRewardViewModel$submitAndClaim$1(this, claimReceiverRequest, (Continuation<? super ClaimRewardViewModel$submitAndClaim$1>) null), 3, (Object) null);
    }
}
