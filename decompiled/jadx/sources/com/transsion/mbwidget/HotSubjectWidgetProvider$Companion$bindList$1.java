package com.transsion.mbwidget;

import android.content.Context;
import android.widget.RemoteViews;
import com.transsion.mbwidget.HotSubjectWidgetProvider;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.mbwidget.HotSubjectWidgetProvider$Companion", f = "HotSubjectWidgetProvider.kt", l = {148, 149, 162, 174}, m = "bindList")
/* compiled from: source */
final class HotSubjectWidgetProvider$Companion$bindList$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HotSubjectWidgetProvider.Companion this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    HotSubjectWidgetProvider$Companion$bindList$1(HotSubjectWidgetProvider.Companion companion, Continuation<? super HotSubjectWidgetProvider$Companion$bindList$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.c((Context) null, (RemoteViews) null, 0, (String) null, this);
    }
}
