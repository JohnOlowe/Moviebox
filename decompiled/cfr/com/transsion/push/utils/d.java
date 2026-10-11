/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.transsion.mbwidget.e;
import com.transsion.push.R$id;
import com.transsion.push.R$layout;
import com.transsion.push.bean.PushMessage;
import com.transsion.push.bean.PushNotification;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.PushUtils;
import com.transsion.push.utils.a;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;

public final class d {
    private static HashMap a;

    static {
        HashMap hashMap;
        a = hashMap = new HashMap();
    }

    public static void a(PushNotification pushNotification) {
        if (pushNotification == null) {
            return;
        }
        HashMap hashMap = a;
        int n8 = pushNotification.getType();
        int n9 = pushNotification.getStyleId();
        String string2 = d.c(n8, n9);
        hashMap.put(string2, pushNotification);
    }

    public static RemoteViews b(Context object, PushMessage object2, HashMap object3, boolean n8) {
        int n9;
        String string2;
        Object v8;
        n8 = ((PushMessage)object2).notiType;
        int n10 = 3;
        float f9 = 4.2E-45f;
        if (n8 != n10) {
            return null;
        }
        object = ((Context)object).getPackageName();
        n10 = R$layout.tpush_notification_expand_31;
        RemoteViews remoteViews = new RemoteViews((String)object, n10);
        int n11 = 0;
        object = null;
        if (object3 != null && (v8 = ((HashMap)object3).get(string2 = ((PushMessage)object2).notiIcon)) != null) {
            n10 = R$id.tpush_largeIconImg;
            String string3 = ((PushMessage)object2).notiIcon;
            object3 = (Bitmap)((HashMap)object3).get(string3);
            remoteViews.setImageViewBitmap(n10, (Bitmap)object3);
            n9 = R$id.tpush_largeIconImg;
            remoteViews.setViewVisibility(n9, 0);
        } else {
            n9 = R$id.tpush_largeIconImg;
            remoteViews.setViewVisibility(n9, 0);
            n9 = Build.VERSION.SDK_INT;
            n10 = 31;
            f9 = 4.3E-44f;
            if (n9 >= n10) {
                n9 = R$id.tpush_largeIconImg;
                n10 = 1065353216;
                f9 = 1.0f;
                int n12 = 1;
                e.a(remoteViews, n9, f9, n12);
            }
        }
        n9 = R$id.tpush_titleTv;
        String string4 = ((PushMessage)object2).notiTitle;
        remoteViews.setTextViewText(n9, string4);
        n9 = R$id.tpush_descriptionTv;
        String string5 = ((PushMessage)object2).notiDes;
        remoteViews.setTextViewText(n9, string5);
        object3 = ((PushMessage)object2).notiBtn;
        n9 = TextUtils.isEmpty((CharSequence)object3) ? 1 : 0;
        if (n9 == 0) {
            n9 = R$id.tpush_actionBtn;
            object2 = ((PushMessage)object2).notiBtn;
            remoteViews.setTextViewText(n9, (CharSequence)object2);
            int n13 = R$id.tpush_actionBtn;
            remoteViews.setViewVisibility(n13, 0);
        } else {
            n11 = R$id.tpush_actionBtn;
            int n14 = 8;
            remoteViews.setViewVisibility(n11, n14);
        }
        return remoteViews;
    }

    public static String c(int n8, int n9) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n8);
        stringBuilder.append("#");
        stringBuilder.append(n9);
        return stringBuilder.toString();
    }

    public static PushNotification d(int n8, int n9) {
        HashMap hashMap = a;
        String string2 = d.c(n8, n9);
        return (PushNotification)hashMap.get(string2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static RemoteViews e(Context var0, PushMessage var1_2, HashMap var2_3, boolean var3_4) {
        var3_4 = var1_2.notiType;
        var4_5 = 3;
        if (var3_4 != var4_5) {
            return null;
        }
        var3_4 = Build.VERSION.SDK_INT;
        var4_5 = 31;
        var5_6 = 8;
        if (var3_4 >= var4_5) {
            var0 = var0.getPackageName();
            var3_4 = R$layout.tpush_notification_31;
            var2_3 = new RemoteViews((String)var0, var3_4);
            var6_7 = R$id.tpush_titleTv;
            var7_9 = var1_2.notiTitle;
            var2_3.setTextViewText(var6_7, var7_9);
            var6_7 = R$id.tpush_descriptionTv;
            var7_9 = var1_2.notiDes;
            var2_3.setTextViewText(var6_7, var7_9);
            var0 = var1_2.notiBtn;
            var6_7 = (int)TextUtils.isEmpty((CharSequence)var0);
            if (var6_7 == 0) {
                var6_7 = R$id.tpush_actionBtn;
                var1_2 = var1_2.notiBtn;
                var2_3.setTextViewText(var6_7, (CharSequence)var1_2);
                var6_7 = R$id.tpush_actionBtn;
                var2_3.setViewVisibility(var6_7, 0);
            } else {
                var6_7 = R$id.tpush_actionBtn;
                var2_3.setViewVisibility(var6_7, var5_6);
            }
            return var2_3;
        }
        var8_11 = var0.getPackageName();
        var9_13 = R$layout.tpush_custom_button_style;
        var7_10 = new RemoteViews((String)var8_11, var9_13);
        var8_11 = var1_2.rpkg;
        var4_5 = (int)TextUtils.isEmpty((CharSequence)var8_11);
        var8_11 = var4_5 != 0 ? var0.getPackageName() : var1_2.rpkg;
        var9_13 = R$id.tpush_smallIconImg;
        var8_11 = PushUtils.g((Context)var0, (String)var8_11);
        var8_11 = com.transsion.push.utils.a.d((Context)var0, (Bitmap)var8_11);
        try {
            var7_10.setImageViewBitmap(var9_13, (Bitmap)var8_11);
        }
        catch (Exception var8_12) {
            var10_14 = PushLogUtils.LOG;
            var11_15 /* !! */  = new StringBuilder();
            var12_16 = "set imageview Exception";
            var11_15 /* !! */ .append(var12_16);
            var11_15 /* !! */ .append(var8_12);
            var8_11 = var11_15 /* !! */ .toString();
            var10_14.g(var8_11);
        }
        var0 = PushUtils.h((Context)var0, (PushMessage)var1_2);
        var8_11 = new StringBuilder();
        var9_13 = (int)TextUtils.isEmpty((CharSequence)var0);
        if (var9_13 == 0) {
            var8_11.append((String)var0);
        }
        var10_14 = "h:mm a";
        var11_15 /* !! */  = Locale.getDefault();
        var0 = new SimpleDateFormat((String)var10_14, (Locale)var11_15 /* !! */ );
        var10_14 = new Date();
        var0 = var0.format((Date)var10_14);
        var10_14 = " \u00b7 ";
        var8_11.append((String)var10_14);
        try {
            var8_11.append((String)var0);
        }
        catch (Exception var0_1) {
            var10_14 = PushLogUtils.LOG;
            var10_14.i(var0_1);
        }
        var6_8 = R$id.tpush_smallTitleTv;
        var8_11 = var8_11.toString();
        var7_10.setTextViewText(var6_8, (CharSequence)var8_11);
        if (var2_3 == null) ** GOTO lbl-1000
        var0 = var1_2.notiIcon;
        if ((var0 = var2_3.get(var0)) != null && (var6_8 = (int)d.f()) == 0) {
            var6_8 = R$id.tpush_largeIconImg;
            var8_11 = var1_2.notiIcon;
            var2_3 = (Bitmap)var2_3.get(var8_11);
            var7_10.setImageViewBitmap(var6_8, (Bitmap)var2_3);
            var6_8 = R$id.tpush_largeIconImg;
            var7_10.setViewVisibility(var6_8, 0);
        } else lbl-1000:
        // 2 sources

        {
            var6_8 = R$id.tpush_largeIconImg;
            var7_10.setViewVisibility(var6_8, var5_6);
        }
        var6_8 = R$id.tpush_titleTv;
        var2_3 = var1_2.notiTitle;
        var7_10.setTextViewText(var6_8, (CharSequence)var2_3);
        var6_8 = R$id.tpush_descriptionTv;
        var2_3 = var1_2.notiDes;
        var7_10.setTextViewText(var6_8, (CharSequence)var2_3);
        var0 = var1_2.notiBtn;
        var6_8 = (int)TextUtils.isEmpty((CharSequence)var0);
        if (var6_8 == 0) {
            var6_8 = R$id.tpush_actionBtn;
            var1_2 = var1_2.notiBtn;
            var7_10.setTextViewText(var6_8, (CharSequence)var1_2);
            var6_8 = R$id.tpush_actionBtn;
            var7_10.setViewVisibility(var6_8, 0);
        } else {
            var6_8 = R$id.tpush_actionBtn;
            var7_10.setViewVisibility(var6_8, var5_6);
        }
        return var7_10;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean f() {
        boolean bl = false;
        try {
            int n8 = Build.VERSION.SDK_INT;
            int n9 = 31;
            if (n8 < n9) return bl;
            return true;
        }
        catch (Exception exception) {
            return bl;
        }
    }
}

