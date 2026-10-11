/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import com.transsion.push.bean.PushMessage;
import com.transsion.push.utils.BitmapDownloadUtils$1;
import com.transsion.push.utils.BitmapDownloadUtils$a;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.m$d;
import java.util.HashMap;

class BitmapDownloadUtils$1$a
implements m$d {
    final /* synthetic */ BitmapDownloadUtils$1 a;

    BitmapDownloadUtils$1$a(BitmapDownloadUtils$1 var1_1) {
        this.a = var1_1;
    }

    public void a(HashMap hashMap) {
        PushLogUtils.LOG.g("images download complete");
        Object object = this.a;
        BitmapDownloadUtils$a bitmapDownloadUtils$a = ((BitmapDownloadUtils$1)object).val$listener;
        if (bitmapDownloadUtils$a != null) {
            object = ((BitmapDownloadUtils$1)object).val$message;
            bitmapDownloadUtils$a.a((PushMessage)object, hashMap);
        }
    }
}

