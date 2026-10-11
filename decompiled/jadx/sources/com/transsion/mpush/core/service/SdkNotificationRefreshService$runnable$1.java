package com.transsion.mpush.core.service;

import java.lang.ref.SoftReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/transsion/mpush/core/service/SdkNotificationRefreshService$runnable$1", "Ljava/lang/Runnable;", "run", "", "MBPush_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SdkNotificationRefreshService$runnable$1 implements Runnable {
    final /* synthetic */ SdkNotificationRefreshService this$0;

    SdkNotificationRefreshService$runnable$1(SdkNotificationRefreshService sdkNotificationRefreshService) {
        this.this$0 = sdkNotificationRefreshService;
    }

    /* access modifiers changed from: private */
    public static final boolean run$lambda$0(SoftReference softReference) {
        Intrinsics.h(softReference, "it");
        if (softReference.get() == null) {
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: com.transsion.mpush.api.PermanentPushMessage} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: com.transsion.mpush.api.LocalPushMessage} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0061 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
            r18 = this;
            r1 = r18
            com.transsion.mpush.core.service.SdkNotificationRefreshService r0 = r1.this$0
            java.util.List r0 = r0.f56475a
            com.transsion.mpush.core.service.a r2 = new com.transsion.mpush.core.service.a
            r2.<init>()
            kotlin.collections.CollectionsKt.I(r0, r2)
            r2 = 0
            com.transsion.mpush.core.service.SdkNotificationRefreshService r0 = r1.this$0     // Catch:{ Exception -> 0x001e }
            android.app.NotificationManager r0 = r0.f56476b     // Catch:{ Exception -> 0x001e }
            if (r0 == 0) goto L_0x0022
            android.service.notification.StatusBarNotification[] r0 = r0.getActiveNotifications()     // Catch:{ Exception -> 0x001e }
            goto L_0x0023
        L_0x001e:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0022:
            r0 = r2
        L_0x0023:
            lg.a$a r3 = lg.a.f27369a
            if (r0 == 0) goto L_0x002d
            int r4 = r0.length
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L_0x002e
        L_0x002d:
            r4 = r2
        L_0x002e:
            com.transsion.mpush.core.service.SdkNotificationRefreshService r5 = r1.this$0
            java.util.List r5 = r5.f56475a
            int r5 = r5.size()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "[SdkNotificationRefreshService] onRepeat -> Active: "
            r6.append(r7)
            r6.append(r4)
            java.lang.String r4 = ", Cached: "
            r6.append(r4)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r7 = 4
            r8 = 0
            java.lang.String r4 = "SdkNoticeRefresh"
            r6 = 0
            lg.a.C0299a.f(r3, r4, r5, r6, r7, r8)
            r3 = 0
            if (r0 == 0) goto L_0x005e
            int r4 = r0.length
            goto L_0x005f
        L_0x005e:
            r4 = r3
        L_0x005f:
            if (r3 >= r4) goto L_0x00ec
            if (r0 == 0) goto L_0x00e8
            r5 = r0[r3]
            if (r5 != 0) goto L_0x0069
            goto L_0x00e8
        L_0x0069:
            int r5 = r5.getId()
            com.transsion.mpush.core.service.SdkNotificationRefreshService r6 = r1.this$0
            java.util.List r6 = r6.f56475a
            java.util.Iterator r6 = r6.iterator()
            r7 = r2
        L_0x0078:
            boolean r8 = r6.hasNext()
            r9 = 1
            if (r8 == 0) goto L_0x00d2
            java.lang.Object r8 = r6.next()
            java.lang.ref.SoftReference r8 = (java.lang.ref.SoftReference) r8
            java.lang.Object r8 = r8.get()
            boolean r10 = r8 instanceof com.transsion.mpush.api.LocalPushMessage
            if (r10 == 0) goto L_0x00c6
            com.transsion.mpush.core.service.SdkNotificationRefreshService r10 = r1.this$0
            r11 = r8
            com.transsion.mpush.api.LocalPushMessage r11 = (com.transsion.mpush.api.LocalPushMessage) r11
            java.lang.String r12 = r11.getMessageId()
            int r10 = r10.g(r12)
            if (r10 != r5) goto L_0x0078
            lg.a$a r12 = lg.a.f27369a
            java.lang.String r10 = r11.getMessageId()
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = "[SdkNotificationRefreshService] onRepeat -> Refreshing Local: "
            r13.append(r14)
            r13.append(r10)
            java.lang.String r14 = r13.toString()
            r16 = 4
            r17 = 0
            java.lang.String r13 = "SdkNoticeRefresh"
            r15 = 0
            lg.a.C0299a.f(r12, r13, r14, r15, r16, r17)
            r11.setRefresh(r9)
            ln.a r9 = ln.a.f62636a
            r9.n(r8)
            goto L_0x0078
        L_0x00c6:
            boolean r9 = r8 instanceof com.transsion.mpush.api.PermanentPushMessage
            if (r9 == 0) goto L_0x0078
            r9 = 10010(0x271a, float:1.4027E-41)
            if (r5 != r9) goto L_0x0078
            r7 = r8
            com.transsion.mpush.api.PermanentPushMessage r7 = (com.transsion.mpush.api.PermanentPushMessage) r7
            goto L_0x0078
        L_0x00d2:
            if (r7 == 0) goto L_0x00e8
            lg.a$a r10 = lg.a.f27369a
            r14 = 4
            r15 = 0
            java.lang.String r11 = "SdkNoticeRefresh"
            java.lang.String r12 = "[SdkNotificationRefreshService] onRepeat -> Refreshing Permanent"
            r13 = 0
            lg.a.C0299a.f(r10, r11, r12, r13, r14, r15)
            r7.setRefresh(r9)
            ln.a r5 = ln.a.f62636a
            r5.n(r7)
        L_0x00e8:
            int r3 = r3 + 1
            goto L_0x005f
        L_0x00ec:
            com.transsion.mpush.core.service.SdkNotificationRefreshService r0 = r1.this$0
            android.os.Handler r0 = r0.f56477c
            if (r0 == 0) goto L_0x00fd
            com.transsion.mpush.core.service.SdkNotificationRefreshService r2 = r1.this$0
            long r2 = r2.h()
            r0.postDelayed(r1, r2)
        L_0x00fd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mpush.core.service.SdkNotificationRefreshService$runnable$1.run():void");
    }
}
