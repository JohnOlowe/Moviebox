/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upload.log;

import com.transsion.upload.bean.LoggerBean;
import com.transsion.upload.log.UploadLoggerManager;
import cw.a;
import cw.a$a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class UploadLoggerManager$reportUploadLogsResult$1$1
extends Lambda
implements Function1 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ String $sourcePath;
    final /* synthetic */ a $uploadCallback;
    final /* synthetic */ String $zipFileName;

    UploadLoggerManager$reportUploadLogsResult$1$1(a a9, String string2, Function1 function1, String string3) {
        this.$uploadCallback = a9;
        this.$sourcePath = string2;
        this.$callback = function1;
        this.$zipFileName = string3;
        super(1);
    }

    public final void invoke(LoggerBean object) {
        Object object2 = new StringBuilder();
        Object object3 = "reportUploadLogsResult code=";
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append(object);
        if (object != null) {
            if ((object = ((LoggerBean)object).getLogId()) != null) {
                object2 = this.$callback;
                if (object2 != null) {
                    object2.invoke(object);
                }
            } else {
                object3 = this.$uploadCallback;
                if (object3 != null) {
                    int n8 = 8;
                    boolean bl = false;
                    String string2 = "";
                    String string3 = "";
                    String string4 = "";
                    Object var9_14 = null;
                    a$a.a((a)object3, string2, string3, string4, null, n8, null);
                }
            }
            if ((object = this.$sourcePath) != null) {
                object2 = this.$zipFileName;
                object3 = UploadLoggerManager.a;
                UploadLoggerManager.a((UploadLoggerManager)object3, (String)object, (String)object2);
            }
        } else {
            a a9 = this.$uploadCallback;
            if (a9 != null) {
                int n9 = 8;
                String string5 = "";
                String string6 = "";
                String string7 = "";
                boolean bl = false;
                a$a.a(a9, string5, string6, string7, null, n9, null);
            }
        }
    }
}

