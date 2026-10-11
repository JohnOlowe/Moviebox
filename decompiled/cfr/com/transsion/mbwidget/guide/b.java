/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.guide;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.os.Bundle;

public abstract class b {
    public static /* bridge */ /* synthetic */ boolean a(AppWidgetManager appWidgetManager, ComponentName componentName, Bundle bundle, PendingIntent pendingIntent) {
        return appWidgetManager.requestPinAppWidget(componentName, bundle, pendingIntent);
    }
}

