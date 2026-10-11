/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.upload.bean.UploadTstTokenStorageType;
import cw.a;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class CommentFragment$g
implements a {
    final /* synthetic */ Function2 a;

    CommentFragment$g(Function2 function2) {
        this.a = function2;
    }

    public void a(String string2, long l8, long l9) {
        Intrinsics.h(string2, "localFilePath");
    }

    public void b(String string2, String string3, String string4) {
        Intrinsics.h(string2, "localFilePath");
        Intrinsics.h(string3, "url");
        Intrinsics.h(string4, "bucket");
        this.a.invoke(string3, string4);
    }

    public void c(String string2, String string3, String string4, UploadTstTokenStorageType object) {
        object = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("uploadKey: ");
        stringBuilder.append(string2);
        stringBuilder.append("; clientMessage:");
        stringBuilder.append(string3);
        stringBuilder.append("; serviceMessage: ");
        stringBuilder.append(string4);
        string2 = stringBuilder.toString();
        a$a.g((a$a)object, string2, false, 2, null);
    }
}

