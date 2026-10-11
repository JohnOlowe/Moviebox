/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.task;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.task.b;
import java.io.IOException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

public final class b$b
implements Callback {
    final /* synthetic */ b a;
    final /* synthetic */ SubtitleDownloadTable b;
    final /* synthetic */ Function0 c;

    b$b(b b9, SubtitleDownloadTable subtitleDownloadTable, Function0 function0) {
        this.a = b9;
        this.b = subtitleDownloadTable;
        this.c = function0;
    }

    public void onFailure(Call object, IOException object2) {
        Intrinsics.h(object, "call");
        Intrinsics.h(object2, "e");
        object = this.a;
        SubtitleDownloadTable subtitleDownloadTable = this.b;
        object2 = ((Throwable)object2).getMessage();
        RuntimeException runtimeException = new RuntimeException((String)object2);
        ((b)object).h(subtitleDownloadTable, runtimeException);
        this.c.invoke();
    }

    public void onResponse(Call object, Response object2) {
        Object object3 = "call";
        Intrinsics.h(object, (String)object3);
        object = "response";
        Intrinsics.h(object2, (String)object);
        boolean n8 = ((Response)object2).isSuccessful();
        if (n8) {
            object = this.a;
            object3 = this.b;
            ((b)object).i((Response)object2, (SubtitleDownloadTable)object3);
            object = this.c;
            object.invoke();
        } else {
            int n9;
            int n10;
            int n11 = ((Response)object2).code();
            if (n11 != (n10 = 404) && (n10 = 400) <= (n9 = ((Response)object2).code()) && n9 < (n10 = 600)) {
                object = this.a;
                object3 = this.b;
                Function0 function0 = this.c;
                com.transsion.subtitle_download.task.b.b((b)object, (Response)object2, (SubtitleDownloadTable)object3, function0);
            } else {
                object = this.a;
                object3 = this.b;
                object2 = ((Response)object2).message();
                RuntimeException runtimeException = new RuntimeException((String)object2);
                ((b)object).h((SubtitleDownloadTable)object3, runtimeException);
                object = this.c;
                object.invoke();
            }
        }
    }
}

