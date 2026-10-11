/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.s$a;
import com.transsion.mbwidget.data.WidgetDataManager;
import com.transsion.mbwidget.data.WidgetRefreshWorker$a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class WidgetRefreshWorker
extends CoroutineWorker {
    public static final WidgetRefreshWorker$a g;

    static {
        WidgetRefreshWorker$a widgetRefreshWorker$a;
        g = widgetRefreshWorker$a = new WidgetRefreshWorker$a(null);
    }

    public WidgetRefreshWorker(Context context, WorkerParameters workerParameters) {
        Intrinsics.h(context, "context");
        Intrinsics.h(workerParameters, "params");
        super(context, workerParameters);
    }

    public Object n(Continuation object) {
        a$a a$a = a.a;
        boolean bl = WidgetDataManager.a.y();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("doWork, refresh:");
        stringBuilder.append(bl);
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "DeskWidget_", string2, false, 4, null);
        g.a();
        object = s$a.c();
        Intrinsics.g(object, "success(...)");
        return object;
    }
}

