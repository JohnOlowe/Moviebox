/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import android.content.Context;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import java.io.File;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class DownloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $url;
    int label;

    DownloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1$1(Context context, String string2, Continuation continuation) {
        this.$context = context;
        this.$url = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Context context = this.$context;
        String string2 = this.$url;
        object = new DownloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1$1(context, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = Glide.with(this.$context).asFile();
            Object object2 = this.$url;
            object = (File)((RequestBuilder)object).load((String)object2).submit().get();
            object2 = a.a;
            String string2 = this.$url;
            String[] stringArray = new StringBuilder();
            stringArray.append("\u5c01\u9762\u52a0\u8f7d--\u5b8c\u6210, url:");
            stringArray.append(string2);
            string2 = stringArray.toString();
            stringArray = new String[]{string2};
            a$a.r((a$a)object2, "Transfer_d", stringArray, false, 4, null);
            return TuplesKt.a(this.$url, object);
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

