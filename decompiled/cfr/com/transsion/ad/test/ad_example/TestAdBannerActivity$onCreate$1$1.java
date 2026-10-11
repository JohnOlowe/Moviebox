/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.content.Context;
import com.transsion.ad.bidding.banner.a;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.test.ad_example.TestAdBannerActivity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class TestAdBannerActivity$onCreate$1$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ TestAdBannerActivity this$0;

    TestAdBannerActivity$onCreate$1$1(TestAdBannerActivity testAdBannerActivity, Continuation continuation) {
        this.this$0 = testAdBannerActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TestAdBannerActivity testAdBannerActivity = this.this$0;
        object = new TestAdBannerActivity$onCreate$1$1(testAdBannerActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TestAdBannerActivity$onCreate$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TestAdBannerActivity$onCreate$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        a a9;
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
        object = TestAdBannerActivity.U(this.this$0);
        if (object != null) {
            ((a)object).V();
        }
        object = this.this$0;
        Object object3 = new a();
        TestAdBannerActivity.W((TestAdBannerActivity)object, (a)object3);
        object = TestAdBannerActivity.U(this.this$0);
        if (object != null) {
            object3 = "MBBannerTestId";
            ((AbsAdBidding)object).O0((String)object3);
        }
        if ((object = TestAdBannerActivity.U(this.this$0)) != null) {
            n8 = 0;
            object3 = null;
            ((AbsAdBidding)object).M0(null);
        }
        if ((object = TestAdBannerActivity.U(this.this$0)) != null) {
            object3 = this.this$0;
            ((AbsAdBidding)object).L0((Context)object3);
        }
        if ((object = TestAdBannerActivity.U(this.this$0)) != null) {
            object3 = TestAdBannerActivity.T(this.this$0);
            ((AbsAdBidding)object).N0((di.a)object3);
        }
        if ((a9 = TestAdBannerActivity.U((TestAdBannerActivity)(object = this.this$0))) == null) return Unit.a;
        this.label = n9;
        int n10 = 3;
        object = AbsAdBidding.w0(a9, 0, false, this, n10, null);
        if (object != object2) return Unit.a;
        return object2;
    }
}

