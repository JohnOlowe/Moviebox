/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.activity;

import com.transsion.upload.bean.UploadTstTokenStorageType;
import cw.a;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

public final class PostFeedbackInputActivity$b
implements a {
    private boolean a;
    final /* synthetic */ Continuation b;

    PostFeedbackInputActivity$b(Continuation continuation) {
        this.b = continuation;
    }

    public void a(String string2, long l8, long l9) {
        Intrinsics.h(string2, "localFilePath");
    }

    public void b(String object, String object2, String string2) {
        String string3 = "localFilePath";
        Intrinsics.h(object, string3);
        Intrinsics.h(object2, "url");
        object = "bucket";
        Intrinsics.h(string2, (String)object);
        boolean bl = this.a;
        if (!bl) {
            object = this.b;
            object2 = Result.constructor-impl(object2);
            object.resumeWith(object2);
            this.a = bl = true;
        }
    }

    public void c(String object, String object2, String object3, UploadTstTokenStorageType object4) {
        boolean bl = this.a;
        if (!bl) {
            object = this.b;
            object3 = Result.Companion;
            object4 = new StringBuilder();
            String string2 = "upload image failed: ";
            ((StringBuilder)object4).append(string2);
            ((StringBuilder)object4).append((String)object2);
            object2 = ((StringBuilder)object4).toString();
            object3 = new Exception((String)object2);
            object2 = Result.constructor-impl(ResultKt.a((Throwable)object3));
            object.resumeWith(object2);
            this.a = bl = true;
        }
    }
}

