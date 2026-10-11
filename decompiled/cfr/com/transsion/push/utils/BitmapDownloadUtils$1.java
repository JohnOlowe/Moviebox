/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.text.TextUtils;
import com.transsion.push.bean.PushMessage;
import com.transsion.push.utils.BitmapDownloadUtils$1$a;
import com.transsion.push.utils.BitmapDownloadUtils$a;
import com.transsion.push.utils.m;
import java.util.ArrayList;
import java.util.List;

class BitmapDownloadUtils$1
implements Runnable {
    final /* synthetic */ BitmapDownloadUtils$a val$listener;
    final /* synthetic */ PushMessage val$message;

    BitmapDownloadUtils$1(PushMessage pushMessage, BitmapDownloadUtils$a bitmapDownloadUtils$a) {
        this.val$message = pushMessage;
        this.val$listener = bitmapDownloadUtils$a;
    }

    public void run() {
        Object object = new ArrayList();
        Object object2 = this.val$message.notiIcon;
        int n8 = TextUtils.isEmpty((CharSequence)object2);
        if (n8 == 0) {
            object2 = this.val$message.notiIcon;
            object.add(object2);
        }
        if ((n8 = TextUtils.isEmpty((CharSequence)(object2 = this.val$message.notiImgEx))) == 0) {
            object2 = this.val$message.notiImgEx;
            object.add(object2);
        }
        if ((n8 = TextUtils.isEmpty((CharSequence)(object2 = this.val$message.notiSmallIcon))) == 0) {
            object2 = this.val$message.notiSmallIcon;
            object.add(object2);
        }
        if ((n8 = TextUtils.isEmpty((CharSequence)(object2 = this.val$message.notiOptionalIcon))) == 0) {
            object2 = this.val$message.notiOptionalIcon;
            object.add(object2);
        }
        if ((n8 = object.size()) <= 0) {
            object = this.val$listener;
            if (object != null) {
                object2 = this.val$message;
                Object var4_4 = null;
                object.a((PushMessage)object2, null);
            }
            return;
        }
        n8 = this.val$message.notiType;
        BitmapDownloadUtils$1$a bitmapDownloadUtils$1$a = new BitmapDownloadUtils$1$a(this);
        m.b(n8, (List)object, bitmapDownloadUtils$1$a);
    }
}

