/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import com.transsion.shorttv_pugc.bean.ShortTvInnerPlayBean;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class ShortTvDetailListFragment$loadData$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ ShortTvDetailListFragment this$0;

    ShortTvDetailListFragment$loadData$1(ShortTvDetailListFragment shortTvDetailListFragment, Continuation continuation) {
        this.this$0 = shortTvDetailListFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvDetailListFragment shortTvDetailListFragment = this.this$0;
        object = new ShortTvDetailListFragment$loadData$1(shortTvDetailListFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvDetailListFragment$loadData$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvDetailListFragment$loadData$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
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
            object = ShortTvDetailListFragment.t0(this.this$0);
            object2 = ShortTvDetailListFragment.o0(this.this$0);
            Intrinsics.e(object2);
            ((ShortTvViewModel)object).e0((String)object2);
            object = ShortTvDetailListFragment.t0(this.this$0);
            object2 = ShortTvDetailListFragment.s0(this.this$0);
            this.label = n9;
            object = ((ShortTvViewModel)object).C((String)object2, this);
            if (object == object3) {
                return object3;
            }
        }
        object = (ShortTvInnerPlayBean)object;
        int n10 = object != null ? ((ShortTvInnerPlayBean)object).getPosition() : n9;
        n10 += -2;
        n10 = Math.max(n9, n10);
        int n11 = n10 + 10;
        object2 = ShortTvDetailListFragment.t0(this.this$0);
        String string2 = ShortTvDetailListFragment.o0(this.this$0);
        Intrinsics.e(string2);
        ((ShortTvViewModel)object2).Z(string2, n10, n11);
        return Unit.a;
    }
}

