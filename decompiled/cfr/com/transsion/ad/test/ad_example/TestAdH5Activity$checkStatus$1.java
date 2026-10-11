/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.transsion.ad.test.ad_example.TestAdH5Activity;
import com.transsion.ad.test.ad_example.TestAdH5Activity$checkStatus$1$1;
import com.transsion.lib_web.cache.TWebViewAdCacheManager;
import ji.l;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

final class TestAdH5Activity$checkStatus$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ TestAdH5Activity this$0;

    TestAdH5Activity$checkStatus$1(TestAdH5Activity testAdH5Activity, Continuation continuation) {
        this.this$0 = testAdH5Activity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TestAdH5Activity testAdH5Activity = this.this$0;
        object = new TestAdH5Activity$checkStatus$1(testAdH5Activity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TestAdH5Activity$checkStatus$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TestAdH5Activity$checkStatus$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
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
            object = TWebViewAdCacheManager.a;
            this.label = n9;
            object = ((TWebViewAdCacheManager)object).e(this);
            if (object == object2) {
                return object2;
            }
        }
        object = (String)object;
        object2 = TestAdH5Activity.X(this.this$0);
        n8 = 0;
        if (object2 == null) {
            Intrinsics.z("binding");
            object2 = null;
        }
        ((l)object2).g.setText((CharSequence)object);
        object2 = "success";
        boolean bl = Intrinsics.c(object2, object);
        if (bl) {
            LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this.this$0);
            object = this.this$0;
            TestAdH5Activity$checkStatus$1$1 testAdH5Activity$checkStatus$1$1 = new TestAdH5Activity$checkStatus$1$1((TestAdH5Activity)object, null);
            int n10 = 3;
            i.d(lifecycleCoroutineScope, null, null, testAdH5Activity$checkStatus$1$1, n10, null);
        }
        return Unit.a;
    }
}

