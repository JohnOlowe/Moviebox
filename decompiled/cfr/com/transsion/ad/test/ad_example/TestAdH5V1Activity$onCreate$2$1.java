/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.content.Context;
import android.text.TextUtils;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.test.ad_example.TestAdH5V1Activity;
import com.transsion.lib_web.cache.TWebViewAdCacheManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import oi.a;

final class TestAdH5V1Activity$onCreate$2$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ TestAdH5V1Activity this$0;

    TestAdH5V1Activity$onCreate$2$1(TestAdH5V1Activity testAdH5V1Activity, Continuation continuation) {
        this.this$0 = testAdH5V1Activity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TestAdH5V1Activity testAdH5V1Activity = this.this$0;
        object = new TestAdH5V1Activity$onCreate$2$1(testAdH5V1Activity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TestAdH5V1Activity$onCreate$2$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TestAdH5V1Activity$onCreate$2$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3;
        Object object4 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object3 = a.a;
            int n10 = 12;
            object2 = "SplashH5";
            String string2 = "fetchH5LinkIfH5Ad start";
            a.g((a)object3, (String)object2, string2, 0, false, n10, null);
            object = TestAdH5V1Activity.X(this.this$0);
            String string3 = "splashManager";
            object3 = null;
            if (object == null) {
                Intrinsics.z(string3);
                object = null;
            }
            object2 = "MBInterstitialTestId";
            ((AbsAdBidding)object).O0((String)object2);
            object = TestAdH5V1Activity.X(this.this$0);
            if (object == null) {
                Intrinsics.z(string3);
                object = null;
            }
            ((AbsAdBidding)object).M0(null);
            object = TestAdH5V1Activity.X(this.this$0);
            if (object == null) {
                Intrinsics.z(string3);
                object = null;
            }
            object2 = this.this$0;
            ((AbsAdBidding)object).L0((Context)object2);
            object = TestAdH5V1Activity.X(this.this$0);
            if (object == null) {
                Intrinsics.z(string3);
            } else {
                object3 = object;
            }
            this.label = n9;
            object = ((AbsAdBidding)object3).X(this);
            if (object == object4) {
                return object4;
            }
        }
        object = (String)object;
        object4 = a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("fetchH5LinkIfH5Ad end:");
        stringBuilder.append((String)object);
        String string4 = stringBuilder.toString();
        int n11 = 12;
        String string5 = "SplashH5";
        object3 = null;
        object2 = null;
        a.g((a)object4, string5, string4, 0, false, n11, null);
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (!bl) {
            object4 = TWebViewAdCacheManager.a;
            ((TWebViewAdCacheManager)object4).k((String)object);
        }
        return Unit.a;
    }
}

