package com.transsion.mbwidget;

import android.content.Context;
import android.widget.RemoteViews;
import com.transsion.mbwidget.PlayWidgetProvider;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.mbwidget.PlayWidgetProvider$Companion", f = "PlayWidgetProvider.kt", l = {87, 91}, m = "bindHistory")
/* compiled from: source */
final class PlayWidgetProvider$Companion$bindHistory$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PlayWidgetProvider.Companion this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PlayWidgetProvider$Companion$bindHistory$1(PlayWidgetProvider.Companion companion, Continuation<? super PlayWidgetProvider$Companion$bindHistory$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.b((Context) null, (RemoteViews) null, 0, this);
    }
}
