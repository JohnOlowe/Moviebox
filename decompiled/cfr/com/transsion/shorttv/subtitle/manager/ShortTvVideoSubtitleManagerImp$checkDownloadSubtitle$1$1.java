/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.subtitle.manager;

import com.transsion.shorttv.subtitle.manager.ShortTvVideoSubtitleManagerImp;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import vs.a;

final class ShortTvVideoSubtitleManagerImp$checkDownloadSubtitle$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $hasSubtitle;
    final /* synthetic */ Function1 $resultCallback;
    int label;
    final /* synthetic */ ShortTvVideoSubtitleManagerImp this$0;

    ShortTvVideoSubtitleManagerImp$checkDownloadSubtitle$1$1(Function1 function1, boolean bl, ShortTvVideoSubtitleManagerImp shortTvVideoSubtitleManagerImp, Continuation continuation) {
        this.$resultCallback = function1;
        this.$hasSubtitle = bl;
        this.this$0 = shortTvVideoSubtitleManagerImp;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function1 function1 = this.$resultCallback;
        boolean bl = this.$hasSubtitle;
        ShortTvVideoSubtitleManagerImp shortTvVideoSubtitleManagerImp = this.this$0;
        object = new ShortTvVideoSubtitleManagerImp$checkDownloadSubtitle$1$1(function1, bl, shortTvVideoSubtitleManagerImp, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvVideoSubtitleManagerImp$checkDownloadSubtitle$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvVideoSubtitleManagerImp$checkDownloadSubtitle$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object iterator) {
        IntrinsicsKt.f();
        int bl = this.label;
        if (bl == 0) {
            boolean bl2;
            ResultKt.b(iterator);
            iterator = this.$resultCallback;
            if (iterator != null) {
                boolean bl3 = this.$hasSubtitle;
                Boolean bl4 = Boxing.a(bl3);
                iterator.invoke(bl4);
            }
            iterator = ShortTvVideoSubtitleManagerImp.l(this.this$0);
            boolean bl5 = this.$hasSubtitle;
            iterator = iterator.iterator();
            while (bl2 = iterator.hasNext()) {
                a a9 = (a)iterator.next();
                a9.g(bl5);
            }
            return Unit.a;
        }
        iterator = new Iterator("call to 'resume' before 'invoke' with coroutine");
        throw iterator;
    }
}

