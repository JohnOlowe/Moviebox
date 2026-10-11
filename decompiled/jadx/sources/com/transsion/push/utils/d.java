package com.transsion.push.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.gslb.Utils;
import com.transsion.push.R$id;
import com.transsion.push.R$layout;
import com.transsion.push.bean.PushMessage;
import com.transsion.push.bean.PushNotification;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;

/* compiled from: source */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private static HashMap f59791a = new HashMap();

    public static void a(PushNotification pushNotification) {
        if (pushNotification != null) {
            f59791a.put(c(pushNotification.getType(), pushNotification.getStyleId()), pushNotification);
        }
    }

    public static RemoteViews b(Context context, PushMessage pushMessage, HashMap hashMap, boolean z10) {
        if (pushMessage.notiType != 3) {
            return null;
        }
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R$layout.tpush_notification_expand_31);
        if (hashMap == null || hashMap.get(pushMessage.notiIcon) == null) {
            remoteViews.setViewVisibility(R$id.tpush_largeIconImg, 0);
            if (Build.VERSION.SDK_INT >= 31) {
                remoteViews.setViewLayoutWidth(R$id.tpush_largeIconImg, 1.0f, 1);
            }
        } else {
            remoteViews.setImageViewBitmap(R$id.tpush_largeIconImg, (Bitmap) hashMap.get(pushMessage.notiIcon));
            remoteViews.setViewVisibility(R$id.tpush_largeIconImg, 0);
        }
        remoteViews.setTextViewText(R$id.tpush_titleTv, pushMessage.notiTitle);
        remoteViews.setTextViewText(R$id.tpush_descriptionTv, pushMessage.notiDes);
        if (!TextUtils.isEmpty(pushMessage.notiBtn)) {
            remoteViews.setTextViewText(R$id.tpush_actionBtn, pushMessage.notiBtn);
            remoteViews.setViewVisibility(R$id.tpush_actionBtn, 0);
        } else {
            remoteViews.setViewVisibility(R$id.tpush_actionBtn, 8);
        }
        return remoteViews;
    }

    public static String c(int i11, int i12) {
        return i11 + Utils.SEPARATOR + i12;
    }

    public static PushNotification d(int i11, int i12) {
        return (PushNotification) f59791a.get(c(i11, i12));
    }

    public static RemoteViews e(Context context, PushMessage pushMessage, HashMap hashMap, boolean z10) {
        String str;
        if (pushMessage.notiType != 3) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R$layout.tpush_notification_31);
            remoteViews.setTextViewText(R$id.tpush_titleTv, pushMessage.notiTitle);
            remoteViews.setTextViewText(R$id.tpush_descriptionTv, pushMessage.notiDes);
            if (!TextUtils.isEmpty(pushMessage.notiBtn)) {
                remoteViews.setTextViewText(R$id.tpush_actionBtn, pushMessage.notiBtn);
                remoteViews.setViewVisibility(R$id.tpush_actionBtn, 0);
            } else {
                remoteViews.setViewVisibility(R$id.tpush_actionBtn, 8);
            }
            return remoteViews;
        }
        RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), R$layout.tpush_custom_button_style);
        if (TextUtils.isEmpty(pushMessage.rpkg)) {
            str = context.getPackageName();
        } else {
            str = pushMessage.rpkg;
        }
        try {
            remoteViews2.setImageViewBitmap(R$id.tpush_smallIconImg, a.d(context, PushUtils.g(context, str)));
        } catch (Exception e11) {
            ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
            objectLogUtils.g("set imageview Exception" + e11);
        }
        String h11 = PushUtils.h(context, pushMessage);
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(h11)) {
            sb2.append(h11);
        }
        try {
            String format = new SimpleDateFormat("h:mm a", Locale.getDefault()).format(new Date());
            sb2.append(" · ");
            sb2.append(format);
        } catch (Exception e12) {
            PushLogUtils.LOG.i(e12);
        }
        remoteViews2.setTextViewText(R$id.tpush_smallTitleTv, sb2.toString());
        if (hashMap == null || hashMap.get(pushMessage.notiIcon) == null || f()) {
            remoteViews2.setViewVisibility(R$id.tpush_largeIconImg, 8);
        } else {
            remoteViews2.setImageViewBitmap(R$id.tpush_largeIconImg, (Bitmap) hashMap.get(pushMessage.notiIcon));
            remoteViews2.setViewVisibility(R$id.tpush_largeIconImg, 0);
        }
        remoteViews2.setTextViewText(R$id.tpush_titleTv, pushMessage.notiTitle);
        remoteViews2.setTextViewText(R$id.tpush_descriptionTv, pushMessage.notiDes);
        if (!TextUtils.isEmpty(pushMessage.notiBtn)) {
            remoteViews2.setTextViewText(R$id.tpush_actionBtn, pushMessage.notiBtn);
            remoteViews2.setViewVisibility(R$id.tpush_actionBtn, 0);
        } else {
            remoteViews2.setViewVisibility(R$id.tpush_actionBtn, 8);
        }
        return remoteViews2;
    }

    public static boolean f() {
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                return true;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
