/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.mediasession;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.transsion.player.mediasession.MusicNotificationBroadcastReceiver$a;
import com.transsion.player.mediasession.h;
import ko.l0;
import kotlin.jvm.internal.Intrinsics;

public final class MusicNotificationBroadcastReceiver
extends BroadcastReceiver {
    public static final MusicNotificationBroadcastReceiver$a a;

    static {
        MusicNotificationBroadcastReceiver$a musicNotificationBroadcastReceiver$a;
        a = musicNotificationBroadcastReceiver$a = new MusicNotificationBroadcastReceiver$a(null);
    }

    public void onReceive(Context object, Intent object2) {
        int n8;
        int n9;
        boolean bl;
        String string2 = "context";
        Intrinsics.h(object, string2);
        if (object2 != null) {
            object = ((Intent)object2).getAction();
        } else {
            bl = false;
            object = null;
        }
        if (object != null && (n9 = ((String)object).hashCode()) == (n8 = -1731612133) && (bl = ((String)object).equals(object2 = "com.transsion.player.mediasession.NotificationUtil.DeleteIntent"))) {
            object = l0.a.h();
            if (object != null) {
                object.release();
            }
            object = h.a;
            n9 = 0;
            object2 = null;
            ((h)object).r(false);
        }
    }
}

