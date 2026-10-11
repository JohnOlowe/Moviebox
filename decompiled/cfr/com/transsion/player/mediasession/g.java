/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.mediasession;

import android.app.NotificationChannel;
import android.media.AudioAttributes;
import android.net.Uri;

public abstract class g {
    public static /* bridge */ /* synthetic */ void a(NotificationChannel notificationChannel, Uri uri, AudioAttributes audioAttributes) {
        notificationChannel.setSound(uri, audioAttributes);
    }
}

