package com.transsion.push.utils;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.gslb.GslbSdk;
import com.transsion.json.b;
import com.transsion.push.PushConstants;
import com.transsion.push.PushManager;
import com.transsion.push.R$drawable;
import com.transsion.push.bean.PushMessage;
import com.transsion.push.bean.PushNotification;
import com.transsion.push.bean.PushRequest;
import com.transsion.pushui.activity.TransparentActivity;
import java.util.HashMap;
import java.util.UUID;
import qk.a;

/* compiled from: source */
public class z {
    public static void a(PushMessage pushMessage) {
        if (pushMessage != null) {
            PushNotification d11 = d.d(pushMessage.notiType, pushMessage.layoutStyleId);
            String str = pushMessage.channelId;
            try {
                if (TextUtils.isEmpty(str)) {
                    str = d11.getChannelId();
                }
                if (TextUtils.isEmpty(str)) {
                    str = "";
                }
            } catch (Exception unused) {
            }
            pushMessage.channelId = str;
        }
    }

    public static PendingIntent b(Context context, PushMessage pushMessage) {
        Intent intent = new Intent(context, TransparentActivity.class);
        intent.setPackage(context.getPackageName());
        intent.putExtra("message", b.b(pushMessage));
        intent.putExtra(PushConstants.EXTRA_PUSH_NOTI_CLICK, true);
        return PendingIntent.getActivity(context, UUID.randomUUID().hashCode(), intent, 67108864);
    }

    public static int c() {
        return 0;
    }

    public static String d() {
        if (PushManager.getInstance().getTestEnv()) {
            return PushConstants.BASE_TEST_URL_V2;
        }
        if (PushManager.getInstance().getDebug()) {
            return PushConstants.BASE_DEBUG_URL_V2;
        }
        try {
            String domain = GslbSdk.getDomain(PushConstants.BASE_RELEASE_URL_V2, false);
            if (!TextUtils.isEmpty(domain)) {
                ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
                objectLogUtils.g("gslb domain is" + domain);
                return domain;
            }
            PushLogUtils.LOG.g("gslb domain is empty");
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean e() {
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x00b3 A[Catch:{ Exception -> 0x0074 }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00b5 A[Catch:{ Exception -> 0x0074 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00bc A[Catch:{ Exception -> 0x0074 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void g(com.transsion.push.bean.PushMessage r12, java.util.HashMap r13) {
        /*
            android.content.Context r0 = qk.a.a()     // Catch:{ Exception -> 0x0005 }
            goto L_0x0006
        L_0x0005:
            r0 = 0
        L_0x0006:
            if (r0 != 0) goto L_0x0019
            com.transsion.push.tracker.Tracker r1 = com.transsion.push.tracker.Tracker.getInstance()
            long r2 = r12.messageId
            int r4 = r12.type
            java.lang.String r5 = r12.timeStamp
            r6 = 1
            r7 = 2
            r8 = r12
            r1.trackShow(r2, r4, r5, r6, r7, r8)
            return
        L_0x0019:
            boolean r9 = com.transsion.push.utils.NotificationAssistUtils.isOpenNotification(r0)
            java.lang.String r1 = "notification"
            java.lang.Object r1 = r0.getSystemService(r1)
            android.app.NotificationManager r1 = (android.app.NotificationManager) r1
            if (r1 != 0) goto L_0x0038
            com.transsion.push.tracker.Tracker r1 = com.transsion.push.tracker.Tracker.getInstance()
            long r2 = r12.messageId
            int r4 = r12.type
            java.lang.String r5 = r12.timeStamp
            r7 = 3
            r6 = r9
            r8 = r12
            r1.trackShow(r2, r4, r5, r6, r7, r8)
            return
        L_0x0038:
            a(r12)
            android.app.Notification$Builder r2 = com.transsion.push.utils.r.e(r0, r12)
            if (r2 != 0) goto L_0x0052
            com.transsion.push.tracker.Tracker r1 = com.transsion.push.tracker.Tracker.getInstance()
            long r2 = r12.messageId
            int r4 = r12.type
            java.lang.String r5 = r12.timeStamp
            r7 = 4
            r6 = r9
            r8 = r12
            r1.trackShow(r2, r4, r5, r6, r7, r8)
            return
        L_0x0052:
            android.app.Notification r0 = j(r0, r12, r13, r2)
            if (r0 != 0) goto L_0x0069
            com.transsion.push.tracker.Tracker r1 = com.transsion.push.tracker.Tracker.getInstance()
            long r2 = r12.messageId
            int r4 = r12.type
            java.lang.String r5 = r12.timeStamp
            r7 = 5
            r6 = r9
            r8 = r12
            r1.trackShow(r2, r4, r5, r6, r7, r8)
            return
        L_0x0069:
            java.lang.String r3 = r12.channelId     // Catch:{ Exception -> 0x0074 }
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x0074 }
            if (r3 == 0) goto L_0x0077
            java.lang.String r3 = "twibida"
            goto L_0x0079
        L_0x0074:
            r0 = move-exception
            goto L_0x0143
        L_0x0077:
            java.lang.String r3 = r12.channelId     // Catch:{ Exception -> 0x0074 }
        L_0x0079:
            java.lang.String r4 = r12.channelName     // Catch:{ Exception -> 0x0074 }
            boolean r4 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x0074 }
            if (r4 == 0) goto L_0x0084
            java.lang.String r4 = "cloud messaging"
            goto L_0x0086
        L_0x0084:
            java.lang.String r4 = r12.channelName     // Catch:{ Exception -> 0x0074 }
        L_0x0086:
            int r5 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x0074 }
            r6 = 26
            r7 = 0
            if (r5 < r6) goto L_0x010c
            java.lang.String r6 = r12.floatNotice     // Catch:{ Exception -> 0x0074 }
            boolean r6 = android.text.TextUtils.isEmpty(r6)     // Catch:{ Exception -> 0x0074 }
            java.lang.String r8 = "1"
            r10 = 1
            if (r6 != 0) goto L_0x00ad
            java.lang.String r6 = r12.floatNotice     // Catch:{ Exception -> 0x0074 }
            boolean r6 = r6.equals(r8)     // Catch:{ Exception -> 0x0074 }
            if (r6 == 0) goto L_0x00ad
            java.lang.String r3 = "headup"
            java.lang.String r4 = "head up messaging"
            com.transsion.core.log.ObjectLogUtils r6 = com.transsion.push.utils.PushLogUtils.LOG     // Catch:{ Exception -> 0x0074 }
            java.lang.String r11 = "float notice"
            r6.g(r11)     // Catch:{ Exception -> 0x0074 }
            r6 = r10
            goto L_0x00ae
        L_0x00ad:
            r6 = r7
        L_0x00ae:
            androidx.media3.common.util.g0.a()     // Catch:{ Exception -> 0x0074 }
            if (r6 == 0) goto L_0x00b5
            r11 = 4
            goto L_0x00b6
        L_0x00b5:
            r11 = 3
        L_0x00b6:
            android.app.NotificationChannel r3 = m.f.a(r3, r4, r11)     // Catch:{ Exception -> 0x0074 }
            if (r6 == 0) goto L_0x00ec
            r3.setShowBadge(r10)     // Catch:{ Exception -> 0x0074 }
            r3.setLockscreenVisibility(r10)     // Catch:{ Exception -> 0x0074 }
            r4 = 36
            if (r5 < r4) goto L_0x00ec
            java.lang.String r4 = r12.floatNotice     // Catch:{ Exception -> 0x0074 }
            boolean r4 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x0074 }
            if (r4 != 0) goto L_0x00ec
            java.lang.String r4 = r12.floatNotice     // Catch:{ Exception -> 0x0074 }
            boolean r4 = r4.equals(r8)     // Catch:{ Exception -> 0x0074 }
            if (r4 == 0) goto L_0x00ec
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0074 }
            r4.<init>()     // Catch:{ Exception -> 0x0074 }
            java.lang.String r5 = "float_"
            r4.append(r5)     // Catch:{ Exception -> 0x0074 }
            long r5 = r12.messageId     // Catch:{ Exception -> 0x0074 }
            r4.append(r5)     // Catch:{ Exception -> 0x0074 }
            java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x0074 }
            r2.setGroup(r4)     // Catch:{ Exception -> 0x0074 }
        L_0x00ec:
            com.transsion.core.log.ObjectLogUtils r2 = com.transsion.push.utils.PushLogUtils.LOG     // Catch:{ Exception -> 0x0074 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0074 }
            r4.<init>()     // Catch:{ Exception -> 0x0074 }
            java.lang.String r5 = "message.channelId"
            r4.append(r5)     // Catch:{ Exception -> 0x0074 }
            java.lang.String r5 = r12.channelId     // Catch:{ Exception -> 0x0074 }
            r4.append(r5)     // Catch:{ Exception -> 0x0074 }
            java.lang.String r5 = r12.channelName     // Catch:{ Exception -> 0x0074 }
            r4.append(r5)     // Catch:{ Exception -> 0x0074 }
            java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x0074 }
            r2.g(r4)     // Catch:{ Exception -> 0x0074 }
            r1.createNotificationChannel(r3)     // Catch:{ Exception -> 0x0074 }
        L_0x010c:
            com.transsion.push.service.PushServiceHelper.c(r12, r1)     // Catch:{ Exception -> 0x0074 }
            long r2 = r12.messageId     // Catch:{ Exception -> 0x0074 }
            int r2 = (int) r2     // Catch:{ Exception -> 0x0074 }
            r1.notify(r2, r0)     // Catch:{ Exception -> 0x0074 }
            com.transsion.push.tracker.Tracker r1 = com.transsion.push.tracker.Tracker.getInstance()     // Catch:{ Exception -> 0x0074 }
            long r2 = r12.messageId     // Catch:{ Exception -> 0x0074 }
            int r4 = r12.type     // Catch:{ Exception -> 0x0074 }
            java.lang.String r5 = r12.timeStamp     // Catch:{ Exception -> 0x0074 }
            if (r9 == 0) goto L_0x0122
            goto L_0x0124
        L_0x0122:
            r0 = 6
            r7 = r0
        L_0x0124:
            r6 = r9
            r8 = r12
            r1.trackShow(r2, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x0074 }
            com.transsion.push.PushManager r0 = com.transsion.push.PushManager.getInstance()     // Catch:{ Exception -> 0x0074 }
            com.transsion.push.TPushListener r0 = r0.getPushListener()     // Catch:{ Exception -> 0x0074 }
            if (r0 == 0) goto L_0x0158
            com.transsion.push.PushManager r0 = com.transsion.push.PushManager.getInstance()     // Catch:{ Exception -> 0x0074 }
            com.transsion.push.TPushListener r0 = r0.getPushListener()     // Catch:{ Exception -> 0x0074 }
            long r1 = r12.messageId     // Catch:{ Exception -> 0x0074 }
            java.lang.String r3 = r12.notiOpenContent     // Catch:{ Exception -> 0x0074 }
            r0.onNotificationShow(r1, r3)     // Catch:{ Exception -> 0x0074 }
            goto L_0x0158
        L_0x0143:
            com.transsion.core.log.ObjectLogUtils r1 = com.transsion.push.utils.PushLogUtils.LOG
            r1.i(r0)
            com.transsion.push.tracker.Tracker r1 = com.transsion.push.tracker.Tracker.getInstance()
            long r2 = r12.messageId
            int r4 = r12.type
            java.lang.String r5 = r12.timeStamp
            r7 = 7
            r6 = r9
            r8 = r12
            r1.trackShow(r2, r4, r5, r6, r7, r8)
        L_0x0158:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.push.utils.z.g(com.transsion.push.bean.PushMessage, java.util.HashMap):void");
    }

    private static void i(Notification.Builder builder, PushMessage pushMessage) {
        try {
            if (!TextUtils.isEmpty(pushMessage.iconColor)) {
                builder.setColor(Color.parseColor(pushMessage.iconColor));
                return;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        PushNotification d11 = d.d(pushMessage.notiType, pushMessage.layoutStyleId);
        try {
            if (!TextUtils.isEmpty(d11.getIconColor())) {
                builder.setColor(Color.parseColor(d11.getIconColor()));
            }
        } catch (Exception unused) {
        }
    }

    public static Notification j(Context context, PushMessage pushMessage, HashMap hashMap, Notification.Builder builder) {
        if (pushMessage == null || builder == null) {
            return null;
        }
        PushNotification d11 = d.d(pushMessage.notiType, pushMessage.layoutStyleId);
        if (hashMap != null && hashMap.get(pushMessage.notiSmallIcon) != null) {
            builder.setSmallIcon(Icon.createWithBitmap((Bitmap) hashMap.get(pushMessage.notiSmallIcon)));
        } else if (d11 == null || d11.getSmallIcon() <= 0) {
            builder.setSmallIcon(R$drawable.tpush_notify_icon);
        } else {
            builder.setSmallIcon(d11.getSmallIcon());
        }
        if (!(hashMap == null || hashMap.get(pushMessage.notiOptionalIcon) == null)) {
            builder.setLargeIcon(Icon.createWithBitmap((Bitmap) hashMap.get(pushMessage.notiOptionalIcon)));
        }
        i(builder, pushMessage);
        if (pushMessage.notiType == 1) {
            builder.setContentTitle(pushMessage.notiTitle).setContentText(pushMessage.notiDes);
            int i11 = pushMessage.notiExType;
            if (i11 == 2) {
                builder.setStyle(new Notification.BigTextStyle().bigText(pushMessage.notiTxtEx));
            } else if (!(i11 != 3 || hashMap == null || hashMap.get(pushMessage.notiImgEx) == null)) {
                builder.setLargeIcon((Bitmap) hashMap.get(pushMessage.notiImgEx));
                builder.setStyle(new Notification.BigPictureStyle().bigPicture((Bitmap) hashMap.get(pushMessage.notiImgEx)).bigLargeIcon((Bitmap) null));
            }
            builder.setContentIntent(b(a.a(), pushMessage));
            return builder.build();
        }
        RemoteViews e11 = d.e(context, pushMessage, hashMap, false);
        if (e11 == null) {
            return builder.build();
        }
        builder.setContentTitle(pushMessage.notiTitle);
        builder.setContentText(pushMessage.notiDes);
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 24) {
            Notification.Builder unused = builder.setCustomContentView(e11);
        } else {
            builder.setContent(e11);
        }
        if (i12 >= 31) {
            builder.setStyle(w.a());
            Notification.Builder unused2 = builder.setCustomBigContentView(d.b(context, pushMessage, hashMap, false));
        }
        return builder.build();
    }

    public static void h(PushRequest.ReportContentData reportContentData) {
    }

    public static void f(String[] strArr, int i11) {
    }
}
