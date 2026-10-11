/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.content.Context;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.strategy.d;
import com.transsion.ad.test.ad_example.TestAdInterstitialActivity;
import di.a;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class TestAdInterstitialActivity$onCreate$1$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ TestAdInterstitialActivity this$0;

    TestAdInterstitialActivity$onCreate$1$1(TestAdInterstitialActivity testAdInterstitialActivity, Continuation continuation) {
        this.this$0 = testAdInterstitialActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TestAdInterstitialActivity testAdInterstitialActivity = this.this$0;
        object = new TestAdInterstitialActivity$onCreate$1$1(testAdInterstitialActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TestAdInterstitialActivity$onCreate$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TestAdInterstitialActivity$onCreate$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                ResultKt.b(object);
                return Unit.a;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = TestAdInterstitialActivity.U(this.this$0);
        String string2 = "interstitialManager";
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        Object object3 = "MBInterstitialTestId";
        ((AbsAdBidding)object).O0((String)object3);
        object = TestAdInterstitialActivity.U(this.this$0);
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        ((AbsAdBidding)object).M0(null);
        object = TestAdInterstitialActivity.U(this.this$0);
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object3 = this.this$0;
        ((AbsAdBidding)object).L0((Context)object3);
        object = TestAdInterstitialActivity.U(this.this$0);
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object3 = TestAdInterstitialActivity.T(this.this$0);
        ((AbsAdBidding)object).N0((a)object3);
        object = d.a.a("test4");
        String string3 = "3";
        object.put("channelId", string3);
        object3 = TestAdInterstitialActivity.U(this.this$0);
        if (object3 == null) {
            Intrinsics.z(string2);
            object3 = null;
        }
        ((AbsAdBidding)object3).M0((Map)object);
        object = TestAdInterstitialActivity.U(this.this$0);
        if (object == null) {
            Intrinsics.z(string2);
            object3 = null;
        } else {
            object3 = object;
        }
        this.label = n9;
        string3 = null;
        int n10 = 3;
        object = AbsAdBidding.w0((AbsAdBidding)object3, 0, false, this, n10, null);
        if (object != object2) return Unit.a;
        return object2;
    }
}

