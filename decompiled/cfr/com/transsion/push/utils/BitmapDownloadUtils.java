/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.transsion.push.bean.PushMessage;
import com.transsion.push.utils.BitmapDownloadUtils$1;
import com.transsion.push.utils.BitmapDownloadUtils$a;

public class BitmapDownloadUtils {
    public static boolean a(PushMessage object) {
        boolean bl;
        String string2 = ((PushMessage)object).notiIcon;
        boolean bl2 = TextUtils.isEmpty(string2);
        if (!bl2 && (bl2 = URLUtil.isValidUrl(string2 = ((PushMessage)object).notiIcon)) || !(bl2 = TextUtils.isEmpty(string2 = ((PushMessage)object).notiSmallIcon)) && (bl2 = URLUtil.isValidUrl(string2 = ((PushMessage)object).notiSmallIcon)) || !(bl2 = TextUtils.isEmpty(string2 = ((PushMessage)object).notiImgEx)) && (bl = URLUtil.isValidUrl((String)(object = ((PushMessage)object).notiImgEx)))) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    public static void b(PushMessage pushMessage, BitmapDownloadUtils$a bitmapDownloadUtils$a) {
        Object object = Looper.getMainLooper();
        Handler handler = new Handler((Looper)object);
        object = new BitmapDownloadUtils$1(pushMessage, bitmapDownloadUtils$a);
        handler.post((Runnable)object);
    }
}

