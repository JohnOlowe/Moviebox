/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.viewmodel;

import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$getOpenSubNewApiDownloadInfo$1$1;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$getOpenSubNewApiDownloadInfo$1$2;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$getOpenSubNewApiDownloadInfo$1$a;
import eu.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;

final class SubtitleDownloadViewModel$getOpenSubNewApiDownloadInfo$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ a $item;
    int label;
    final /* synthetic */ SubtitleDownloadViewModel this$0;

    SubtitleDownloadViewModel$getOpenSubNewApiDownloadInfo$1(a a9, SubtitleDownloadViewModel subtitleDownloadViewModel, Continuation continuation) {
        this.$item = a9;
        this.this$0 = subtitleDownloadViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        a a9 = this.$item;
        SubtitleDownloadViewModel subtitleDownloadViewModel = this.this$0;
        object = new SubtitleDownloadViewModel$getOpenSubNewApiDownloadInfo$1(a9, subtitleDownloadViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubtitleDownloadViewModel$getOpenSubNewApiDownloadInfo$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubtitleDownloadViewModel$getOpenSubNewApiDownloadInfo$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            Object object3 = this.$item;
            object = new SubtitleDownloadViewModel$getOpenSubNewApiDownloadInfo$1$1((a)object3, null);
            object = d.s((Function2)object);
            object3 = new SubtitleDownloadViewModel$getOpenSubNewApiDownloadInfo$1$2(null);
            object = d.f((b)object, (Function3)object3);
            a a9 = this.$item;
            SubtitleDownloadViewModel subtitleDownloadViewModel = this.this$0;
            object3 = new SubtitleDownloadViewModel$getOpenSubNewApiDownloadInfo$1$a(a9, subtitleDownloadViewModel);
            this.label = n9;
            object = object.a((c)object3, this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

