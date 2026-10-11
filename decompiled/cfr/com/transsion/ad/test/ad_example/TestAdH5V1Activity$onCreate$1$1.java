/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.content.Context;
import com.transsion.ad.R$layout;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.test.ad_example.TestAdH5V1Activity;
import di.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class TestAdH5V1Activity$onCreate$1$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ TestAdH5V1Activity this$0;

    TestAdH5V1Activity$onCreate$1$1(TestAdH5V1Activity testAdH5V1Activity, Continuation continuation) {
        this.this$0 = testAdH5V1Activity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TestAdH5V1Activity testAdH5V1Activity = this.this$0;
        object = new TestAdH5V1Activity$onCreate$1$1(testAdH5V1Activity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TestAdH5V1Activity$onCreate$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TestAdH5V1Activity$onCreate$1$1)object).invokeSuspend(object2);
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
        object = TestAdH5V1Activity.X(this.this$0);
        String string2 = "splashManager";
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        Object object3 = "MBInterstitialTestId";
        ((AbsAdBidding)object).O0((String)object3);
        object = TestAdH5V1Activity.X(this.this$0);
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        ((AbsAdBidding)object).M0(null);
        object = TestAdH5V1Activity.X(this.this$0);
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object3 = this.this$0;
        ((AbsAdBidding)object).L0((Context)object3);
        object = TestAdH5V1Activity.X(this.this$0);
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object3 = TestAdH5V1Activity.W(this.this$0);
        ((AbsAdBidding)object).N0((a)object3);
        object = TestAdH5V1Activity.X(this.this$0);
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        int n10 = R$layout.ad_splash_app_layout;
        object3 = Boxing.d(n10);
        ((AbsAdBidding)object).K0((Integer)object3);
        object = TestAdH5V1Activity.X(this.this$0);
        if (object == null) {
            Intrinsics.z(string2);
            n10 = 0;
            object3 = null;
        } else {
            object3 = object;
        }
        this.label = n9;
        int n11 = 3;
        object = AbsAdBidding.w0((AbsAdBidding)object3, 0, false, this, n11, null);
        if (object != object2) return Unit.a;
        return object2;
    }
}

