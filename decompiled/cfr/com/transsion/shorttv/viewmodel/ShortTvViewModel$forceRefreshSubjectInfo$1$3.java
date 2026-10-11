/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.shorttv.bean.ShortTVFavInfo;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ShortTvViewModel$forceRefreshSubjectInfo$1$3
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Subject $newSubject;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$forceRefreshSubjectInfo$1$3(ShortTvViewModel shortTvViewModel, Subject subject, Continuation continuation) {
        this.this$0 = shortTvViewModel;
        this.$newSubject = subject;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvViewModel shortTvViewModel = this.this$0;
        Subject subject = this.$newSubject;
        object = new ShortTvViewModel$forceRefreshSubjectInfo$1$3(shortTvViewModel, subject, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvViewModel$forceRefreshSubjectInfo$1$3)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$forceRefreshSubjectInfo$1$3)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int bl = this.label;
        if (bl == 0) {
            ResultKt.b(object);
            object = ShortTvViewModel.C(this.this$0);
            Object object2 = this.$newSubject;
            ((b0)object).q(object2);
            object = ShortTvViewModel.x(this.this$0);
            object2 = this.$newSubject.getShortTVFavInfo();
            if (object2 != null) {
                boolean bl2 = ((ShortTVFavInfo)object2).getHasFavorite();
                object2 = Boxing.a(bl2);
            } else {
                boolean bl3 = false;
                object2 = null;
            }
            ((b0)object).q(object2);
            object = this.this$0.l0();
            object2 = Unit.a;
            ((b0)object).q(object2);
            return object2;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

