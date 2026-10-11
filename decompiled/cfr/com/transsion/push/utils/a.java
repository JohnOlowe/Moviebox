/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import com.transsion.push.R$dimen;

public class a {
    private static Bitmap a;

    public static Bitmap a(Context object, Bitmap bitmap2) {
        Resources resources = ((Context)object).getResources();
        int n8 = R$dimen.tpush_notification_icon_corner_large;
        int n9 = resources.getDimensionPixelSize(n8);
        object = ((Context)object).getResources();
        n8 = R$dimen.tpush_notification_large_icon_size;
        int n10 = ((Resources)object).getDimensionPixelSize(n8);
        n8 = bitmap2.getWidth();
        n10 = com.transsion.push.utils.a.c(n9, n10, n8);
        return com.transsion.push.utils.a.b(bitmap2, n10);
    }

    private static Bitmap b(Bitmap bitmap2, int n8) {
        int n9 = bitmap2.getWidth();
        int n10 = bitmap2.getHeight();
        Object object = Bitmap.Config.ARGB_8888;
        Bitmap bitmap3 = Bitmap.createBitmap(n9, n10, (Bitmap.Config)((Object)object));
        Canvas canvas = new Canvas(bitmap3);
        object = new Paint();
        int n11 = bitmap2.getWidth();
        int n12 = bitmap2.getHeight();
        Rect rect = new Rect(0, 0, n11, n12);
        Object object2 = new RectF(rect);
        float f9 = n8;
        ((Paint)object).setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        ((Paint)object).setColor(-1);
        canvas.drawRoundRect((RectF)object2, f9, f9, (Paint)object);
        object2 = PorterDuff.Mode.SRC_IN;
        PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode((PorterDuff.Mode)((Object)object2));
        ((Paint)object).setXfermode(porterDuffXfermode);
        canvas.drawBitmap(bitmap2, rect, rect, (Paint)object);
        bitmap2.recycle();
        return bitmap3;
    }

    private static int c(int n8, int n9, int n10) {
        if (n9 != n10) {
            n8 = n8 * n10 / n9;
        }
        return n8;
    }

    public static Bitmap d(Context object, Bitmap bitmap2) {
        Object object2 = a;
        if (object2 != null) {
            return object2;
        }
        object2 = ((Context)object).getResources();
        int n8 = R$dimen.tpush_notification_icon_corner_small;
        int n9 = ((Resources)object2).getDimensionPixelSize(n8);
        object = ((Context)object).getResources();
        n8 = R$dimen.tpush_notification_small_icon_size;
        int n10 = ((Resources)object).getDimensionPixelSize(n8);
        n8 = bitmap2.getWidth();
        n10 = com.transsion.push.utils.a.c(n9, n10, n8);
        a = object = com.transsion.push.utils.a.b(bitmap2, n10);
        return object;
    }
}

