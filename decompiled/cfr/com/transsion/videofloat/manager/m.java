/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.manager;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.graphics.drawable.Icon;

public abstract class m {
    public static /* synthetic */ RemoteAction a(Icon icon, CharSequence charSequence, CharSequence charSequence2, PendingIntent pendingIntent) {
        RemoteAction remoteAction = new RemoteAction(icon, charSequence, charSequence2, pendingIntent);
        return remoteAction;
    }
}

