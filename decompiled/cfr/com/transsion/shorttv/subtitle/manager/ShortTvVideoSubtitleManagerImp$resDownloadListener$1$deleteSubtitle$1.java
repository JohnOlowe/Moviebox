/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.subtitle.manager;

import com.transsion.subtitle_download.SubtitleDownloadManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ShortTvVideoSubtitleManagerImp$resDownloadListener$1$deleteSubtitle$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $subtitleResId;
    int label;

    ShortTvVideoSubtitleManagerImp$resDownloadListener$1$deleteSubtitle$1(String string2, Continuation continuation) {
        this.$subtitleResId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$subtitleResId;
        object = new ShortTvVideoSubtitleManagerImp$resDownloadListener$1$deleteSubtitle$1(string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvVideoSubtitleManagerImp$resDownloadListener$1$deleteSubtitle$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvVideoSubtitleManagerImp$resDownloadListener$1$deleteSubtitle$1)object).invokeSuspend(object2);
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
            object = SubtitleDownloadManager.a;
            String string2 = this.$subtitleResId;
            this.label = n9;
            object = ((SubtitleDownloadManager)object).c(string2, this);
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

