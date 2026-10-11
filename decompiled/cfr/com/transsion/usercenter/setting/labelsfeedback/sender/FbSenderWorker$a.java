/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback.sender;

import com.transsion.upload.bean.UploadTstTokenStorageType;
import cw.a;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

public final class FbSenderWorker$a
implements a {
    private boolean a;
    final /* synthetic */ Continuation b;

    FbSenderWorker$a(Continuation continuation) {
        this.b = continuation;
    }

    public void a(String string2, long l8, long l9) {
        Intrinsics.h(string2, "localFilePath");
    }

    public void b(String object, String object2, String string2) {
        Object object3 = "localFilePath";
        Intrinsics.h(object, (String)object3);
        Intrinsics.h(object2, "url");
        object = "bucket";
        Intrinsics.h(string2, (String)object);
        boolean bl = this.a;
        if (!bl) {
            object = this.b;
            object3 = Result.Companion;
            object3 = new Pair(object2, string2);
            object2 = Result.constructor-impl(object3);
            object.resumeWith(object2);
            this.a = bl = true;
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

