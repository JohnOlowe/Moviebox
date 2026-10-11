/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.service;

import android.app.NotificationManager;
import android.os.Handler;
import android.service.notification.StatusBarNotification;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.api.PermanentPushMessage;
import com.transsion.mpush.core.service.SdkNotificationRefreshService;
import com.transsion.mpush.core.service.a;
import java.lang.ref.SoftReference;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class SdkNotificationRefreshService$runnable$1
implements Runnable {
    final /* synthetic */ SdkNotificationRefreshService this$0;

    SdkNotificationRefreshService$runnable$1(SdkNotificationRefreshService sdkNotificationRefreshService) {
        this.this$0 = sdkNotificationRefreshService;
    }

    public static /* synthetic */ boolean a(SoftReference softReference) {
        return SdkNotificationRefreshService$runnable$1.run$lambda$0(softReference);
    }

    private static final boolean run$lambda$0(SoftReference softReference) {
        boolean bl;
        String string2 = "it";
        Intrinsics.h(softReference, string2);
        softReference = softReference.get();
        if (softReference == null) {
            bl = true;
        } else {
            bl = false;
            softReference = null;
        }
        return bl;
    }

    public void run() {
        Object object;
        int n8;
        Object object2;
        Object object3;
        SdkNotificationRefreshService$runnable$1 sdkNotificationRefreshService$runnable$1;
        block15: {
            block14: {
                sdkNotificationRefreshService$runnable$1 = this;
                object3 = SdkNotificationRefreshService.c(this.this$0);
                object2 = new a();
                CollectionsKt.I((List)object3, (Function1)object2);
                object2 = null;
                object3 = this.this$0;
                object3 = SdkNotificationRefreshService.b((SdkNotificationRefreshService)object3);
                if (object3 == null) break block14;
                try {
                    object3 = ((NotificationManager)object3).getActiveNotifications();
                    break block15;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
            object3 = null;
        }
        a$a a$a = lg.a.a;
        if (object3 != null) {
            n8 = ((Object)object3).length;
            object = n8;
        } else {
            n8 = 0;
            object = null;
        }
        int n9 = SdkNotificationRefreshService.c(sdkNotificationRefreshService$runnable$1.this$0).size();
        Object object4 = new StringBuilder();
        Object object5 = "[SdkNotificationRefreshService] onRepeat -> Active: ";
        ((StringBuilder)object4).append((String)object5);
        ((StringBuilder)object4).append(object);
        ((StringBuilder)object4).append(", Cached: ");
        ((StringBuilder)object4).append(n9);
        Object object6 = ((StringBuilder)object4).toString();
        int n10 = 4;
        boolean bl = false;
        Object var13_14 = null;
        object = "SdkNoticeRefresh";
        object4 = null;
        a$a.f(a$a, (String)object, (String)object6, false, n10, null);
        int n11 = 0;
        a$a = null;
        if (object3 != null) {
            n8 = ((StatusBarNotification[])object3).length;
        } else {
            n8 = 0;
            object = null;
        }
        while (n11 < n8) {
            if (object3 != null && (object6 = object3[n11]) != null) {
                CharSequence charSequence;
                Object object7;
                Object object8;
                Object object9;
                int n12;
                n9 = ((StatusBarNotification)object6).getId();
                object4 = SdkNotificationRefreshService.c(sdkNotificationRefreshService$runnable$1.this$0).iterator();
                n10 = 0;
                object5 = null;
                while (true) {
                    bl = object4.hasNext();
                    n12 = 1;
                    if (!bl) break;
                    var13_14 = ((SoftReference)object4.next()).get();
                    int n13 = var13_14 instanceof LocalPushMessage;
                    if (n13) {
                        object9 = sdkNotificationRefreshService$runnable$1.this$0;
                        object8 = var13_14;
                        object8 = var13_14;
                        object7 = ((LocalPushMessage)object8).getMessageId();
                        n13 = SdkNotificationRefreshService.d((SdkNotificationRefreshService)object9, (String)object7);
                        if (n13 != n9) continue;
                        object7 = lg.a.a;
                        object9 = ((LocalPushMessage)object8).getMessageId();
                        charSequence = new StringBuilder();
                        charSequence.append("[SdkNotificationRefreshService] onRepeat -> Refreshing Local: ");
                        charSequence.append((String)object9);
                        String string2 = charSequence.toString();
                        int n14 = 4;
                        charSequence = "SdkNoticeRefresh";
                        a$a.f((a$a)object7, (String)charSequence, string2, false, n14, null);
                        ((LocalPushMessage)object8).setRefresh(n12 != 0);
                        ln.a a9 = ln.a.a;
                        a9.n(var13_14);
                        continue;
                    }
                    n12 = var13_14 instanceof PermanentPushMessage;
                    if (!n12 || n9 != (n12 = 10010)) continue;
                    object5 = var13_14;
                    object5 = var13_14;
                }
                if (object5 != null) {
                    object9 = lg.a.a;
                    int n15 = 4;
                    object8 = "SdkNoticeRefresh";
                    object7 = "[SdkNotificationRefreshService] onRepeat -> Refreshing Permanent";
                    charSequence = null;
                    a$a.f((a$a)object9, (String)object8, (String)object7, false, n15, null);
                    ((PermanentPushMessage)object5).setRefresh(n12 != 0);
                    object6 = ln.a.a;
                    ((ln.a)object6).n(object5);
                }
            }
            ++n11;
        }
        object3 = SdkNotificationRefreshService.a(sdkNotificationRefreshService$runnable$1.this$0);
        if (object3 != null) {
            object2 = sdkNotificationRefreshService$runnable$1.this$0;
            long l8 = SdkNotificationRefreshService.e((SdkNotificationRefreshService)object2);
            ((Handler)object3).postDelayed(sdkNotificationRefreshService$runnable$1, l8);
        }
    }
}

