/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.app.Notification;
import android.widget.RemoteViews;

public abstract class y {
    public static /* bridge */ /* synthetic */ Notification.Builder a(Notification.Builder builder, RemoteViews remoteViews) {
        return builder.setCustomBigContentView(remoteViews);
    }
}

