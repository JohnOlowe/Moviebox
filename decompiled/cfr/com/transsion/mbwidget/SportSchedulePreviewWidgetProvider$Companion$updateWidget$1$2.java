/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget;

import android.appwidget.AppWidgetManager;
import android.widget.RemoteViews;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SportSchedulePreviewWidgetProvider$Companion$updateWidget$1$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $appWidgetId;
    final /* synthetic */ AppWidgetManager $appWidgetManager;
    final /* synthetic */ RemoteViews $errorViews;
    int label;

    SportSchedulePreviewWidgetProvider$Companion$updateWidget$1$2(AppWidgetManager appWidgetManager, int n8, RemoteViews remoteViews, Continuation continuation) {
        this.$appWidgetManager = appWidgetManager;
        this.$appWidgetId = n8;
        this.$errorViews = remoteViews;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        AppWidgetManager appWidgetManager = this.$appWidgetManager;
        int n8 = this.$appWidgetId;
        RemoteViews remoteViews = this.$errorViews;
        object = new SportSchedulePreviewWidgetProvider$Companion$updateWidget$1$2(appWidgetManager, n8, remoteViews, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SportSchedulePreviewWidgetProvider$Companion$updateWidget$1$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SportSchedulePreviewWidgetProvider$Companion$updateWidget$1$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$appWidgetManager;
            n8 = this.$appWidgetId;
            RemoteViews remoteViews = this.$errorViews;
            ((AppWidgetManager)object).updateAppWidget(n8, remoteViews);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

