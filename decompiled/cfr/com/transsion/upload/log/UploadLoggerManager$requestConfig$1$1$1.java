/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upload.log;

import com.transsion.upload.bean.LoggerSwitchBean;
import com.transsion.upload.log.UploadLoggerManager;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

final class UploadLoggerManager$requestConfig$1$1$1
extends Lambda
implements Function1 {
    public static final UploadLoggerManager$requestConfig$1$1$1 INSTANCE;

    static {
        UploadLoggerManager$requestConfig$1$1$1 uploadLoggerManager$requestConfig$1$1$1;
        INSTANCE = uploadLoggerManager$requestConfig$1$1$1 = new UploadLoggerManager$requestConfig$1$1$1();
    }

    UploadLoggerManager$requestConfig$1$1$1() {
        super(1);
    }

    public final void invoke(LoggerSwitchBean object) {
        boolean bl;
        int n8;
        Boolean bl2;
        if (object != null) {
            bl2 = ((LoggerSwitchBean)object).getRetrieve();
        } else {
            n8 = 0;
            bl2 = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "retrieve=";
        stringBuilder.append(string2);
        stringBuilder.append(bl2);
        if (object != null) {
            object = ((LoggerSwitchBean)object).getRetrieve();
            bl2 = Boolean.TRUE;
            bl = Intrinsics.c(object, bl2);
        } else {
            bl = false;
            object = null;
        }
        if (bl) {
            object = UploadLoggerManager.a;
            n8 = 1;
            UploadLoggerManager.l((UploadLoggerManager)object, null, n8, null);
        }
    }
}

