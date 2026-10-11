/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback.sender;

import com.transsion.upload.bean.UploadTstTokenStorageType;
import cw.a;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

public final class FbSenderWorker$b
implements a {
    private boolean a;
    final /* synthetic */ Continuation b;

    FbSenderWorker$b(Continuation continuation) {
        this.b = continuation;
    }

    public void a(String string2, long l8, long l9) {
        Intrinsics.h(string2, "uploadKey");
    }

    public void b(String object, String object2, String string2) {
        Intrinsics.h(object, "uploadKey");
        String string3 = "url";
        Intrinsics.h(object2, string3);
        object2 = "bucket";
        Intrinsics.h(string2, (String)object2);
        boolean bl = this.a;
        if (!bl) {
            boolean bl2;
            object2 = this.b;
            object = Result.constructor-impl(object);
            object2.resumeWith(object);
            this.a = bl2 = true;
        }
    }

    public void c(String object, String object2, String string2, UploadTstTokenStorageType uploadTstTokenStorageType) {
        boolean bl = this.a;
        if (!bl) {
            object = this.b;
            object2 = Result.Companion;
            string2 = "unable to upload log";
            object2 = new Error(string2);
            object2 = Result.constructor-impl(ResultKt.a((Throwable)object2));
            object.resumeWith(object2);
            this.a = bl = true;
        }
    }
}

