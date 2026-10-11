/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import js.e;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import qs.d;

final class ShortTvViewModel$updateLiveHistory$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ long $progress;
    final /* synthetic */ e $shortTVItem;
    final /* synthetic */ Subject $subject;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$updateLiveHistory$1(ShortTvViewModel shortTvViewModel, Subject subject, e e9, long l8, Continuation continuation) {
        this.this$0 = shortTvViewModel;
        this.$subject = subject;
        this.$shortTVItem = e9;
        this.$progress = l8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvViewModel shortTvViewModel = this.this$0;
        Subject subject = this.$subject;
        e e9 = this.$shortTVItem;
        long l8 = this.$progress;
        object = new ShortTvViewModel$updateLiveHistory$1(shortTvViewModel, subject, e9, l8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvViewModel$updateLiveHistory$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$updateLiveHistory$1)object).invokeSuspend(object2);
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
        object = this.this$0;
        d d9 = ((ShortTvViewModel)object).s0();
        if (d9 == null) return Unit.a;
        object = this.$subject.getSubjectId();
        if (object == null) {
            object = "";
        }
        Object object3 = object;
        int n10 = this.$shortTVItem.c();
        long l8 = this.$progress;
        this.label = n9;
        object = d9.d((String)object3, n10, l8, this);
        if (object != object2) return Unit.a;
        return object2;
    }
}

