/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import com.transsion.gslb.GslbSdk;
import com.transsion.mbwidget.SportSchedulePreviewWidgetProvider;
import com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class SportWidgetDataManager$forceRefresh$1$1
extends SuspendLambda
implements Function2 {
    int label;

    SportWidgetDataManager$forceRefresh$1$1(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new SportWidgetDataManager$forceRefresh$1$1(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SportWidgetDataManager$forceRefresh$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SportWidgetDataManager$forceRefresh$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = GslbSdk.context.getApplicationContext();
            Object object2 = AppWidgetManager.getInstance((Context)object);
            Object object3 = SportSchedulePreviewWidgetProvider.class;
            Object object4 = new ComponentName((Context)object, (Class<?>)object3);
            object4 = ((AppWidgetManager)object2).getAppWidgetIds((ComponentName)object4);
            Intrinsics.e(object4);
            boolean bl = ((Object)object4).length;
            boolean bl2 = false;
            boolean bl3 = true;
            if (!bl) {
                bl = bl3;
            } else {
                bl = false;
                object3 = null;
            }
            if (!bl) {
                bl = ((Object)object4).length;
                while (bl2 < bl) {
                    Object object5 = object4[bl2];
                    SportSchedulePreviewWidgetProvider$Companion sportSchedulePreviewWidgetProvider$Companion = SportSchedulePreviewWidgetProvider.a;
                    Intrinsics.e(object);
                    Intrinsics.e(object2);
                    sportSchedulePreviewWidgetProvider$Companion.q((Context)object, (AppWidgetManager)object2, (int)object5, bl3);
                    bl2 += 1;
                }
                object = a.a;
                n8 = ((Object)object4).length;
                object4 = new StringBuilder();
                object3 = "Force refresh: updated ";
                ((StringBuilder)object4).append((String)object3);
                ((StringBuilder)object4).append(n8);
                ((StringBuilder)object4).append(" sport widget(s)");
                object2 = ((StringBuilder)object4).toString();
                object4 = "SportWidget";
                ((a$a)object).c((String)object4, (String)object2, bl3);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

