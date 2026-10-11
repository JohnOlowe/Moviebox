/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upload.log;

import com.transsion.upload.bean.UploadTstTokenStorageType;
import com.transsion.upload.log.UploadLoggerManager;
import com.transsion.upload.log.UploadLoggerManager$packLoggerFile$1$1$1$onSuccess$1;
import cw.a;
import kotlin.jvm.internal.Intrinsics;

public final class UploadLoggerManager$packLoggerFile$1$1$1
implements a {
    final /* synthetic */ a a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;

    UploadLoggerManager$packLoggerFile$1$1$1(a a9, String string2, String string3) {
        this.a = a9;
        this.b = string2;
        this.c = string3;
    }

    public void a(String string2, long l8, long l9) {
        String string3 = "localFilePath";
        Intrinsics.h(string2, string3);
        a a9 = this.a;
        if (a9 != null) {
            a9.a(string2, l8, l9);
        }
    }

    public void b(String charSequence, String string2, String string3) {
        Intrinsics.h(charSequence, "localFilePath");
        Intrinsics.h(string2, "url");
        Intrinsics.h(string3, "bucket");
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("upload file success url=");
        ((StringBuilder)charSequence).append(string2);
        UploadLoggerManager uploadLoggerManager = UploadLoggerManager.a;
        String string4 = this.b;
        String string5 = this.c;
        a a9 = this.a;
        UploadLoggerManager$packLoggerFile$1$1$1$onSuccess$1 uploadLoggerManager$packLoggerFile$1$1$1$onSuccess$1 = new UploadLoggerManager$packLoggerFile$1$1$1$onSuccess$1(a9, string2);
        UploadLoggerManager.b(uploadLoggerManager, string2, string4, string5, a9, string3, uploadLoggerManager$packLoggerFile$1$1$1$onSuccess$1);
    }

    public void c(String string2, String string3, String string4, UploadTstTokenStorageType uploadTstTokenStorageType) {
        a a9 = this.a;
        if (a9 != null) {
            a9.c(string2, string3, string4, uploadTstTokenStorageType);
        }
    }
}

