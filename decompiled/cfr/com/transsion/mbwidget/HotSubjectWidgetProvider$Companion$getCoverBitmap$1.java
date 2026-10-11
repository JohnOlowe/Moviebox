/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget;

import com.transsion.mbwidget.HotSubjectWidgetProvider$Companion;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class HotSubjectWidgetProvider$Companion$getCoverBitmap$1
extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HotSubjectWidgetProvider$Companion this$0;

    HotSubjectWidgetProvider$Companion$getCoverBitmap$1(HotSubjectWidgetProvider$Companion hotSubjectWidgetProvider$Companion, Continuation continuation) {
        this.this$0 = hotSubjectWidgetProvider$Companion;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return HotSubjectWidgetProvider$Companion.b(this.this$0, null, 0, this);
    }
}

