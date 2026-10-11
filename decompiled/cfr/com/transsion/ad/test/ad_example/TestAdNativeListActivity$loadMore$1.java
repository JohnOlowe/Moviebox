/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.ad.test.ad_example.TestAdNativeListActivity;
import com.transsion.ad.test.ad_example.TestAdNativeListActivity$b;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import r6.f;

final class TestAdNativeListActivity$loadMore$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ TestAdNativeListActivity this$0;

    TestAdNativeListActivity$loadMore$1(TestAdNativeListActivity testAdNativeListActivity, Continuation continuation) {
        this.this$0 = testAdNativeListActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TestAdNativeListActivity testAdNativeListActivity = this.this$0;
        object = new TestAdNativeListActivity$loadMore$1(testAdNativeListActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TestAdNativeListActivity$loadMore$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TestAdNativeListActivity$loadMore$1)object).invokeSuspend(object2);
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
            this.label = n9;
            long l8 = 1000L;
            object = u0.a(l8, this);
            if (object == object2) {
                return object2;
            }
        }
        object = new ArrayList();
        object2 = null;
        for (int i8 = 0; i8 < (n8 = 5); ++i8) {
            String string2 = "";
            TestAdNativeListActivity$b testAdNativeListActivity$b = new TestAdNativeListActivity$b(string2, null);
            object.add(testAdNativeListActivity$b);
        }
        object2 = TestAdNativeListActivity.U(this.this$0);
        if (object2 != null) {
            ((BaseQuickAdapter)object2).q((Collection)object);
        }
        if ((object = TestAdNativeListActivity.U(this.this$0)) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).s();
        }
        return Unit.a;
    }
}

