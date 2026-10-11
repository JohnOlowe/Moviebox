/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.media3.common.util.g0;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.gslb.GslbSdk;
import com.transsion.json.b;
import com.transsion.mpush.core.renderer.e;
import com.transsion.push.PushManager;
import com.transsion.push.R$drawable;
import com.transsion.push.bean.PushMessage;
import com.transsion.push.bean.PushNotification;
import com.transsion.push.bean.PushRequest$ReportContentData;
import com.transsion.push.service.PushServiceHelper;
import com.transsion.push.tracker.Tracker;
import com.transsion.push.utils.NotificationAssistUtils;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.d;
import com.transsion.push.utils.r;
import com.transsion.push.utils.w;
import com.transsion.push.utils.x;
import com.transsion.push.utils.y;
import com.transsion.pushui.activity.TransparentActivity;
import java.util.HashMap;
import java.util.UUID;
import m.c;
import m.f;
import qk.a;

public class z {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(PushMessage pushMessage) {
        if (pushMessage == null) {
            return;
        }
        int n8 = pushMessage.notiType;
        int n9 = pushMessage.layoutStyleId;
        PushNotification pushNotification = d.d(n8, n9);
        String string2 = pushMessage.channelId;
        try {
            boolean bl = TextUtils.isEmpty(string2);
            if (bl) {
                string2 = pushNotification.getChannelId();
            }
            if ((n8 = (int)(TextUtils.isEmpty(string2) ? 1 : 0)) != 0) {
                string2 = "";
            }
        }
        catch (Exception exception) {}
        pushMessage.channelId = string2;
    }

    public static PendingIntent b(Context context, PushMessage object) {
        Intent intent = new Intent(context, TransparentActivity.class);
        String string2 = context.getPackageName();
        intent.setPackage(string2);
        object = b.b(object);
        intent.putExtra("message", (String)object);
        intent.putExtra("extra_noti_click", true);
        int n8 = UUID.randomUUID().hashCode();
        return PendingIntent.getActivity(context, n8, intent, 0x4000000);
    }

    public static int c() {
        return 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static String d() {
        Object object;
        Object object2;
        block14: {
            object2 = PushManager.getInstance();
            boolean bl = ((PushManager)object2).getTestEnv();
            if (bl) {
                return "https://test-api.twibida.com/tcm/v2/instance/";
            }
            object2 = PushManager.getInstance();
            bl = ((PushManager)object2).getDebug();
            if (bl) {
                return "https://devtest-api.twibida.com/tcm/v2/instance/";
            }
            object2 = "https://api.twibida.com/tcm/v2/instance/";
            boolean bl2 = false;
            object = null;
            try {
                object2 = GslbSdk.getDomain((String)object2, false);
            }
            catch (Exception exception) {
                return "";
            }
            bl2 = TextUtils.isEmpty((CharSequence)object2);
            if (bl2) break block14;
            object = PushLogUtils.LOG;
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "gslb domain is";
            stringBuilder.append(string2);
            stringBuilder.append((String)object2);
            String string3 = stringBuilder.toString();
            ((ObjectLogUtils)object).g(string3);
            return object2;
        }
        object2 = PushLogUtils.LOG;
        object = "gslb domain is empty";
        ((ObjectLogUtils)object2).g(object);
        return "";
    }

    public static boolean e() {
        return false;
    }

    public static void f(String[] stringArray, int n8) {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void g(PushMessage pushMessage, HashMap hashMap) {
        Exception exception3;
        Object object;
        boolean bl;
        block14: {
            String string2;
            Object object2;
            Object object3;
            int n8;
            Object object4;
            try {
                object4 = a.a();
            }
            catch (Exception exception2) {
                n8 = 0;
                object4 = null;
            }
            if (object4 == null) {
                Tracker tracker = Tracker.getInstance();
                long l8 = pushMessage.messageId;
                int n9 = pushMessage.type;
                String string3 = pushMessage.timeStamp;
                PushMessage pushMessage2 = pushMessage;
                tracker.trackShow(l8, n9, string3, true, 2, pushMessage);
                return;
            }
            bl = NotificationAssistUtils.isOpenNotification((Context)object4);
            object = (NotificationManager)((Context)object4).getSystemService("notification");
            if (object == null) {
                object = Tracker.getInstance();
                long l9 = pushMessage.messageId;
                int n10 = pushMessage.type;
                String string4 = pushMessage.timeStamp;
                boolean bl2 = bl;
                PushMessage pushMessage3 = pushMessage;
                ((Tracker)object).trackShow(l9, n10, string4, bl, 3, pushMessage);
                return;
            }
            z.a(pushMessage);
            Object object5 = r.e((Context)object4, pushMessage);
            if (object5 == null) {
                object = Tracker.getInstance();
                long l10 = pushMessage.messageId;
                int n11 = pushMessage.type;
                String string5 = pushMessage.timeStamp;
                boolean bl3 = bl;
                PushMessage pushMessage4 = pushMessage;
                ((Tracker)object).trackShow(l10, n11, string5, bl, 4, pushMessage);
                return;
            }
            if ((object4 = z.j((Context)object4, pushMessage, hashMap, (Notification.Builder)object5)) == null) {
                object = Tracker.getInstance();
                long l11 = pushMessage.messageId;
                int n12 = pushMessage.type;
                String string6 = pushMessage.timeStamp;
                boolean bl4 = bl;
                PushMessage pushMessage5 = pushMessage;
                ((Tracker)object).trackShow(l11, n12, string6, bl, 5, pushMessage);
                return;
            }
            try {
                object3 = pushMessage.channelId;
                boolean bl5 = TextUtils.isEmpty((CharSequence)object3);
                object3 = bl5 ? "twibida" : pushMessage.channelId;
            }
            catch (Exception exception3) {
                break block14;
            }
            CharSequence charSequence = pushMessage.channelName;
            int n13 = TextUtils.isEmpty(charSequence);
            charSequence = n13 != 0 ? "cloud messaging" : pushMessage.channelName;
            int n14 = Build.VERSION.SDK_INT;
            int n15 = 26;
            int n16 = 0;
            if (n14 >= n15) {
                Object object6 = pushMessage.floatNotice;
                n15 = TextUtils.isEmpty((CharSequence)object6) ? 1 : 0;
                object2 = "1";
                int n17 = 1;
                if (n15 == 0 && (n15 = (int)(((String)(object6 = pushMessage.floatNotice)).equals(object2) ? 1 : 0)) != 0) {
                    object3 = "headup";
                    charSequence = "head up messaging";
                    object6 = PushLogUtils.LOG;
                    String string7 = "float notice";
                    ((ObjectLogUtils)object6).g(string7);
                    n15 = n17;
                } else {
                    n15 = 0;
                    object6 = null;
                }
                g0.a();
                int n18 = n15 != 0 ? 4 : 3;
                object3 = f.a((String)object3, charSequence, n18);
                if (n15 != 0) {
                    e.a((NotificationChannel)object3, n17 != 0);
                    com.transsion.mpush.core.renderer.f.a((NotificationChannel)object3, n17);
                    n13 = 36;
                    if (n14 >= n13 && (n13 = (int)(TextUtils.isEmpty(charSequence = pushMessage.floatNotice) ? 1 : 0)) == 0 && (n13 = (int)(((String)(charSequence = pushMessage.floatNotice)).equals(object2) ? 1 : 0)) != 0) {
                        charSequence = new StringBuilder();
                        string2 = "float_";
                        ((StringBuilder)charSequence).append(string2);
                        long l12 = pushMessage.messageId;
                        ((StringBuilder)charSequence).append(l12);
                        charSequence = ((StringBuilder)charSequence).toString();
                        ((Notification.Builder)object5).setGroup((String)charSequence);
                    }
                }
                object5 = PushLogUtils.LOG;
                charSequence = new StringBuilder();
                string2 = "message.channelId";
                ((StringBuilder)charSequence).append(string2);
                string2 = pushMessage.channelId;
                ((StringBuilder)charSequence).append(string2);
                string2 = pushMessage.channelName;
                ((StringBuilder)charSequence).append(string2);
                charSequence = ((StringBuilder)charSequence).toString();
                ((ObjectLogUtils)object5).g(charSequence);
                c.a((NotificationManager)object, (NotificationChannel)object3);
            }
            PushServiceHelper.c(pushMessage, (NotificationManager)object);
            long l13 = pushMessage.messageId;
            int n19 = (int)l13;
            ((NotificationManager)object).notify(n19, (Notification)object4);
            object = Tracker.getInstance();
            l13 = pushMessage.messageId;
            n13 = pushMessage.type;
            string2 = pushMessage.timeStamp;
            if (!bl) {
                n16 = n8 = 6;
            }
            n15 = bl ? 1 : 0;
            object2 = pushMessage;
            ((Tracker)object).trackShow(l13, n13, string2, bl, n16, pushMessage);
            object4 = PushManager.getInstance();
            object4 = ((PushManager)object4).getPushListener();
            if (object4 == null) return;
            object4 = PushManager.getInstance();
            object4 = ((PushManager)object4).getPushListener();
            long l14 = pushMessage.messageId;
            object3 = pushMessage.notiOpenContent;
            object4.onNotificationShow(l14, (String)object3);
            return;
        }
        PushLogUtils.LOG.i(exception3);
        object = Tracker.getInstance();
        long l15 = pushMessage.messageId;
        int n20 = pushMessage.type;
        String string8 = pushMessage.timeStamp;
        int n21 = 7;
        boolean bl6 = bl;
        PushMessage pushMessage6 = pushMessage;
        ((Tracker)object).trackShow(l15, n20, string8, bl, n21, pushMessage);
    }

    public static void h(PushRequest$ReportContentData pushRequest$ReportContentData) {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void i(Notification.Builder builder, PushMessage object) {
        int n8;
        String string2;
        try {
            string2 = ((PushMessage)object).iconColor;
            n8 = TextUtils.isEmpty(string2);
            if (n8 == 0) {
                string2 = ((PushMessage)object).iconColor;
                n8 = Color.parseColor(string2);
                builder.setColor(n8);
                return;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        n8 = ((PushMessage)object).notiType;
        int n9 = ((PushMessage)object).layoutStyleId;
        object = d.d(n8, n9);
        try {
            string2 = ((PushNotification)object).getIconColor();
            n8 = TextUtils.isEmpty(string2) ? 1 : 0;
            if (n8 != 0) return;
            object = ((PushNotification)object).getIconColor();
            n9 = Color.parseColor((String)object);
            builder.setColor(n9);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static Notification j(Context object, PushMessage pushMessage, HashMap object2, Notification.Builder builder) {
        if (pushMessage != null && builder != null) {
            String string2;
            Object v8;
            int n8 = pushMessage.notiType;
            int n9 = pushMessage.layoutStyleId;
            Object object3 = d.d(n8, n9);
            if (object2 != null && (v8 = ((HashMap)object2).get(string2 = pushMessage.notiSmallIcon)) != null) {
                object3 = pushMessage.notiSmallIcon;
                object3 = Icon.createWithBitmap((Bitmap)((HashMap)object2).get(object3));
                builder.setSmallIcon((Icon)object3);
            } else if (object3 != null && (n9 = ((PushNotification)object3).getSmallIcon()) > 0) {
                n8 = ((PushNotification)object3).getSmallIcon();
                builder.setSmallIcon(n8);
            } else {
                n8 = R$drawable.tpush_notify_icon;
                builder.setSmallIcon(n8);
            }
            if (object2 != null) {
                object3 = pushMessage.notiOptionalIcon;
                if ((object3 = ((HashMap)object2).get(object3)) != null) {
                    object3 = pushMessage.notiOptionalIcon;
                    object3 = Icon.createWithBitmap((Bitmap)((HashMap)object2).get(object3));
                    builder.setLargeIcon((Icon)object3);
                }
            }
            z.i(builder, pushMessage);
            n8 = pushMessage.notiType;
            n9 = 1;
            if (n8 == n9) {
                object = pushMessage.notiTitle;
                object = builder.setContentTitle((CharSequence)object);
                object3 = pushMessage.notiDes;
                ((Notification.Builder)object).setContentText((CharSequence)object3);
                int n10 = pushMessage.notiExType;
                n8 = 2;
                if (n10 == n8) {
                    object = new Notification.BigTextStyle();
                    object2 = pushMessage.notiTxtEx;
                    object = ((Notification.BigTextStyle)object).bigText((CharSequence)object2);
                    builder.setStyle((Notification.Style)object);
                } else {
                    n8 = 3;
                    if (n10 == n8 && object2 != null) {
                        object = pushMessage.notiImgEx;
                        if ((object = ((HashMap)object2).get(object)) != null) {
                            object = pushMessage.notiImgEx;
                            object = (Bitmap)((HashMap)object2).get(object);
                            builder.setLargeIcon((Bitmap)object);
                            object = new Notification.BigPictureStyle();
                            object3 = pushMessage.notiImgEx;
                            object2 = (Bitmap)((HashMap)object2).get(object3);
                            object = ((Notification.BigPictureStyle)object).bigPicture((Bitmap)object2).bigLargeIcon((Bitmap)null);
                            builder.setStyle((Notification.Style)object);
                        }
                    }
                }
                object = z.b(a.a(), pushMessage);
                builder.setContentIntent((PendingIntent)object);
                return builder.build();
            }
            object3 = d.e((Context)object, pushMessage, (HashMap)object2, false);
            if (object3 == null) {
                return builder.build();
            }
            String string3 = pushMessage.notiTitle;
            builder.setContentTitle(string3);
            String string4 = pushMessage.notiDes;
            builder.setContentText(string4);
            n9 = Build.VERSION.SDK_INT;
            int n11 = 24;
            if (n9 >= n11) {
                x.a(builder, (RemoteViews)object3);
            } else {
                builder.setContent((RemoteViews)object3);
            }
            n8 = 31;
            if (n9 >= n8) {
                object3 = w.a();
                builder.setStyle((Notification.Style)object3);
                object = d.b((Context)object, pushMessage, (HashMap)object2, false);
                y.a(builder, (RemoteViews)object);
            }
            return builder.build();
        }
        return null;
    }
}

