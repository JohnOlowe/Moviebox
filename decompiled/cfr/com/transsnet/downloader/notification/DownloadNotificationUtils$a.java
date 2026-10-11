/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.notification;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat$m;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$drawable;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.R$string;
import com.transsion.lib.push.R$dimen;
import com.transsion.lib.push.R$id;
import com.transsion.lib.push.R$layout;
import com.transsion.push.api.IPushProvider;
import com.transsion.push.utils.t;
import com.transsnet.downloader.notification.DownloadNotificationUtils;
import com.transsnet.downloader.notification.a;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class DownloadNotificationUtils$a
extends CustomTarget {
    final /* synthetic */ DownloadBean a;
    final /* synthetic */ boolean b;
    final /* synthetic */ String c;
    final /* synthetic */ String d;

    DownloadNotificationUtils$a(DownloadBean downloadBean, boolean bl, String string2, String string3) {
        this.a = downloadBean;
        this.b = bl;
        this.c = string2;
        this.d = string3;
    }

    public void onLoadCleared(Drawable drawable2) {
        a$a.f(lg.a.a, "download_notify", "onFailure", false, 4, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onResourceReady(Bitmap bitmap2, Transition transition) {
        Object object = this;
        Object object2 = bitmap2;
        int n8 = 1;
        Object object3 = "resource";
        Intrinsics.h(bitmap2, (String)object3);
        Object object4 = lg.a.a;
        int n9 = 4;
        int n10 = 0;
        Object object5 = null;
        Object object6 = "download_notify";
        String string2 = "onSuccess";
        int n11 = 0;
        Object object7 = null;
        a$a.f((a$a)object4, (String)object6, string2, false, n9, null);
        int n12 = Build.VERSION.SDK_INT;
        int n13 = 31;
        int n14 = n12 >= n13 ? 0x4000000 : 0x8000000;
        DownloadNotificationUtils downloadNotificationUtils = DownloadNotificationUtils.a;
        DownloadBean downloadBean = ((DownloadNotificationUtils$a)object).a;
        int n15 = downloadNotificationUtils.z(downloadBean);
        int n16 = n15 + 1;
        int n17 = 0;
        Object[] objectArray = new Object[]{};
        object7 = IPushProvider.class;
        IPushProvider iPushProvider = (IPushProvider)TheRouter.d(object7, objectArray);
        if (iPushProvider != null) {
            long l8;
            int n18;
            object7 = ((DownloadNotificationUtils$a)object).a;
            object7 = DownloadNotificationUtils.g(downloadNotificationUtils, (DownloadBean)object7);
            Object object8 = ((DownloadNotificationUtils$a)object).a;
            n9 = ((DownloadBean)object8).getStatus();
            object5 = ((DownloadNotificationUtils$a)object).a;
            PendingIntent pendingIntent = DownloadNotificationUtils.f(downloadNotificationUtils, iPushProvider, n16, (DownloadBean)object5, n14);
            object5 = ((DownloadNotificationUtils$a)object).a;
            n10 = ((DownloadBean)object5).getType();
            if (n10 == n8) {
                object5 = ((DownloadNotificationUtils$a)object).a;
                object6 = DownloadNotificationUtils.e(downloadNotificationUtils, iPushProvider, n16, (DownloadBean)object5, n14);
            } else {
                object5 = ((DownloadNotificationUtils$a)object).a;
                object6 = DownloadNotificationUtils.i(downloadNotificationUtils, iPushProvider, n16, (DownloadBean)object5, n14);
            }
            Object object9 = object6;
            n14 = ((DownloadNotificationUtils$a)object).b ? 1 : 0;
            object6 = n14 != 0 ? DownloadNotificationUtils.j(downloadNotificationUtils, n9) : ((DownloadNotificationUtils$a)object).c;
            Object object10 = object6;
            n14 = ((DownloadNotificationUtils$a)object).b ? 1 : 0;
            if (n14 == 0) {
                object7 = ((DownloadNotificationUtils$a)object).d;
            }
            object5 = object7;
            if (n12 >= n13) {
                object3 = ((Context)Utils.a()).getPackageName();
                int n19 = R$layout.push_notification_custom_left_pic_s_small;
                object8 = new RemoteViews((String)object3, n19);
                int n20 = R$id.notification_title_tv;
                ((RemoteViews)object8).setTextViewText(n20, (CharSequence)object10);
                int n21 = R$id.notification_content_tv;
                ((RemoteViews)object8).setTextViewText(n21, (CharSequence)object7);
                int n22 = R$id.iv_icon;
                int n23 = R$mipmap.icon_play_white;
                ((RemoteViews)object8).setImageViewResource(n22, n23);
                int n24 = R$id.tv_tips;
                object4 = Utils.a();
                n14 = R$string.play;
                object4 = ((Context)object4).getString(n14);
                ((RemoteViews)object8).setTextViewText(n24, (CharSequence)object4);
                int n25 = R$id.ll_download;
                ((RemoteViews)object8).setOnClickPendingIntent(n25, (PendingIntent)object9);
                object3 = ((Context)Utils.a()).getResources();
                int n26 = R$dimen.push_notification_transition_rectangle_img_width;
                n17 = (int)((Resources)object3).getDimension(n26);
                object3 = ((Context)Utils.a()).getResources();
                int n27 = R$dimen.push_notification_transition_rectangle_img_height;
                n11 = (int)((Resources)object3).getDimension(n27);
                object3 = com.transsnet.downloader.notification.a.a;
                object4 = Utils.a();
                Intrinsics.g(object4, "getApp(...)");
                int n28 = 32;
                object6 = bitmap2;
                object2 = object8;
                n9 = 0;
                object8 = null;
                n10 = 0;
                object5 = null;
                object = object9;
                object9 = null;
                object3 = com.transsnet.downloader.notification.a.d((a)object3, (Context)object4, bitmap2, n17, n11, false, 0, n28, null);
                object6 = ((Context)Utils.a()).getPackageName();
                n17 = R$layout.push_notification_custom_left_pic_s_big;
                object4 = new RemoteViews((String)object6, n17);
                n14 = R$id.notification_title_tv;
                Object object11 = object10;
                ((RemoteViews)object4).setTextViewText(n14, (CharSequence)object10);
                n14 = R$id.notification_content_tv;
                ((RemoteViews)object4).setTextViewText(n14, (CharSequence)object7);
                n14 = R$id.notification_content_image;
                ((RemoteViews)object4).setImageViewBitmap(n14, (Bitmap)object3);
                int n29 = R$id.iv_icon;
                n14 = R$mipmap.icon_play_white;
                ((RemoteViews)object4).setImageViewResource(n29, n14);
                int n30 = R$id.tv_tips;
                object6 = Utils.a();
                n11 = R$string.play;
                object6 = ((Context)object6).getString(n11);
                ((RemoteViews)object4).setTextViewText(n30, (CharSequence)object6);
                int n31 = R$id.ll_download;
                ((RemoteViews)object4).setOnClickPendingIntent(n31, (PendingIntent)object);
                object3 = Utils.a();
                object6 = "download_service";
                object = new NotificationCompat$m((Context)object3, (String)object6);
                int n32 = R$drawable.push_small_logo;
                object = ((NotificationCompat$m)object).J(n32).q((CharSequence)object10).p((CharSequence)object7).o(pendingIntent);
                boolean bl = true;
                object = ((NotificationCompat$m)object).l(bl);
                object2 = ((NotificationCompat$m)object).s((RemoteViews)object2).r((RemoteViews)object4);
            } else {
                Object object12 = object10;
                object = object9;
                object4 = ((Context)Utils.a()).getPackageName();
                n14 = R$layout.push_notification_custom_left_pic;
                object3 = new RemoteViews((String)object4, n14);
                int n33 = R$id.notification_title_tv;
                ((RemoteViews)object3).setTextViewText(n33, (CharSequence)object10);
                int n34 = R$id.notification_content_tv;
                ((RemoteViews)object3).setTextViewText(n34, (CharSequence)object7);
                int n35 = R$id.notification_content_image;
                ((RemoteViews)object3).setImageViewBitmap(n35, (Bitmap)object2);
                n18 = R$id.iv_icon;
                int n36 = R$mipmap.icon_play_white;
                ((RemoteViews)object3).setImageViewResource(n18, n36);
                n18 = R$id.tv_tips;
                object4 = Utils.a();
                n14 = R$string.play;
                object4 = ((Context)object4).getString(n14);
                ((RemoteViews)object3).setTextViewText(n18, (CharSequence)object4);
                n18 = R$id.ll_download;
                ((RemoteViews)object3).setOnClickPendingIntent(n18, (PendingIntent)object9);
                n18 = R$id.time;
                l8 = System.currentTimeMillis();
                ((RemoteViews)object3).setLong(n18, "setTime", l8);
                object = Utils.a();
                object4 = "download_service_high";
                object2 = new NotificationCompat$m((Context)object, (String)object4);
                int n37 = R$drawable.push_small_logo;
                object2 = ((NotificationCompat$m)object2).J(n37).o(pendingIntent).q((CharSequence)object10).p((CharSequence)object7);
                boolean bl = true;
                object2 = ((NotificationCompat$m)object2).l(bl).s((RemoteViews)object3);
            }
            Intrinsics.e(object2);
            object = DownloadNotificationUtils.h(downloadNotificationUtils);
            ((NotificationManager)object).cancel(n15);
            try {
                object = Result.Companion;
                object = Utils.a();
                object = androidx.core.app.t.d((Context)object);
                object2 = ((NotificationCompat$m)object2).c();
                ((androidx.core.app.t)object).f(n16, (Notification)object2);
                object2 = Unit.a;
                Result.constructor-impl(object2);
            }
            catch (Throwable throwable) {
                object = Result.Companion;
                object2 = ResultKt.a(throwable);
                Result.constructor-impl(object2);
            }
            object = this;
            n18 = this.b ? 1 : 0;
            if (n18 == 0) {
                object2 = t.a.b();
                object3 = "download_play_notification_time";
                l8 = System.currentTimeMillis();
                ((MMKV)object2).putLong((String)object3, l8);
            }
        }
    }
}

