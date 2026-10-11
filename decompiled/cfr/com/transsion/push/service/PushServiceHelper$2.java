/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.service;

import android.service.notification.StatusBarNotification;
import java.util.Comparator;

class PushServiceHelper$2
implements Comparator {
    PushServiceHelper$2() {
    }

    public int compare(StatusBarNotification statusBarNotification, StatusBarNotification statusBarNotification2) {
        long l8 = statusBarNotification2.getPostTime();
        long l9 = statusBarNotification.getPostTime();
        return (int)(l8 - l9);
    }
}

