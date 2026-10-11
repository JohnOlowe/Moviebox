/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upload.log;

import com.transsion.upload.bean.UploadFileType;
import com.transsion.upload.log.UploadLoggerManager$packLoggerFile$1$1$1;
import cw.a;
import cw.a$a;
import cw.c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class UploadLoggerManager$packLoggerFile$1$1
extends Lambda
implements Function1 {
    final /* synthetic */ String $destFileName;
    final /* synthetic */ String $sourcePath;
    final /* synthetic */ a $uploadCallback;

    UploadLoggerManager$packLoggerFile$1$1(String string2, a a9, String string3) {
        this.$destFileName = string2;
        this.$uploadCallback = a9;
        this.$sourcePath = string3;
        super(1);
    }

    public final void invoke(boolean bl) {
        CharSequence charSequence = new StringBuilder();
        Object object = "logger compress result=";
        charSequence.append((String)object);
        charSequence.append(bl);
        if (bl) {
            c c9 = c.a;
            charSequence = this.$destFileName;
            object = UploadFileType.OBJECT_NAME_LOGGER;
            a a9 = this.$uploadCallback;
            String string2 = this.$sourcePath;
            UploadLoggerManager$packLoggerFile$1$1$1 uploadLoggerManager$packLoggerFile$1$1$1 = new UploadLoggerManager$packLoggerFile$1$1$1(a9, string2, (String)charSequence);
            a9 = null;
            c9.f((String)charSequence, (UploadFileType)((Object)object), false, uploadLoggerManager$packLoggerFile$1$1$1);
        } else {
            a a10 = this.$uploadCallback;
            if (a10 != null) {
                String string3 = this.$sourcePath;
                int n8 = 8;
                String string4 = "\u538b\u7f29\u5931\u8d25";
                String string5 = "";
                a$a.a(a10, string3, string4, string5, null, n8, null);
            }
        }
    }
}

