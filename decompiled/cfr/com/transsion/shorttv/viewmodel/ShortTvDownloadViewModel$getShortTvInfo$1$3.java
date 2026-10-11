/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ShortTvDownloadViewModel$getShortTvInfo$1$3
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $forLoginRefresh;
    final /* synthetic */ Subject $subject;
    int label;
    final /* synthetic */ ShortTvDownloadViewModel this$0;

    ShortTvDownloadViewModel$getShortTvInfo$1$3(ShortTvDownloadViewModel shortTvDownloadViewModel, Subject subject, boolean bl, Continuation continuation) {
        this.this$0 = shortTvDownloadViewModel;
        this.$subject = subject;
        this.$forLoginRefresh = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvDownloadViewModel shortTvDownloadViewModel = this.this$0;
        Subject subject = this.$subject;
        boolean bl = this.$forLoginRefresh;
        object = new ShortTvDownloadViewModel$getShortTvInfo$1$3(shortTvDownloadViewModel, subject, bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvDownloadViewModel$getShortTvInfo$1$3)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvDownloadViewModel$getShortTvInfo$1$3)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0.p();
            Object object2 = this.$subject;
            ((b0)object).q(object2);
            boolean bl = this.$forLoginRefresh;
            if (bl) {
                object = this.this$0.j();
                object2 = Unit.a;
                ((b0)object).q(object2);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

