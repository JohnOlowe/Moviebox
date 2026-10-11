/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import android.content.Context;
import com.transsnet.downloader.util.DownloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1$1;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class DownloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $url;
    int label;

    DownloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1(String string2, Context context, Continuation continuation) {
        this.$url = string2;
        this.$context = context;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$url;
        Context context = this.$context;
        object = new DownloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1(string2, context, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        int n8;
        String string2;
        Object object2;
        String string3;
        Object object3;
        TimeoutCancellationException timeoutCancellationException2;
        String string4;
        Object object4;
        block8: {
            Exception exception2;
            block7: {
                object4 = IntrinsicsKt.f();
                int n9 = this.label;
                string4 = "\uff0c ";
                int n10 = 1;
                if (n9 != 0) {
                    if (n9 != n10) {
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    try {
                        ResultKt.b(object);
                        return (Pair)object;
                    }
                    catch (Exception exception2) {
                        break block7;
                    }
                    catch (TimeoutCancellationException timeoutCancellationException2) {
                        break block8;
                    }
                }
                ResultKt.b(object);
                {
                    object3 = a.a;
                    string3 = "Transfer_d";
                    object = this.$url;
                    object2 = new StringBuilder();
                    string2 = "\u5c01\u9762\u52a0\u8f7d, url:";
                    ((StringBuilder)object2).append(string2);
                    ((StringBuilder)object2).append((String)object);
                    string2 = ((StringBuilder)object2).toString();
                    n8 = 4;
                    a$a.f((a$a)object3, string3, string2, false, n8, null);
                    object2 = this.$context;
                    object3 = this.$url;
                    object = new DownloadTransferUtils$loadPath$1$networkBitmapDeferreds$1$1$1((Context)object2, (String)object3, null);
                    this.label = n10;
                    long l8 = 300L;
                    object = TimeoutKt.c(l8, (Function2)object, this);
                    if (object != object4) return (Pair)object;
                    return object4;
                }
            }
            exception2.printStackTrace();
            object3 = a.a;
            object4 = this.$url;
            object2 = new StringBuilder();
            String string5 = "\u5c01\u9762\u52a0\u8f7d\u5931\u8d25 ";
            ((StringBuilder)object2).append(string5);
            ((StringBuilder)object2).append(exception2);
            ((StringBuilder)object2).append(string4);
            ((StringBuilder)object2).append((String)object4);
            string2 = ((StringBuilder)object2).toString();
            n8 = 4;
            string3 = "Transfer_d";
            a$a.l((a$a)object3, string3, string2, false, n8, null);
            return TuplesKt.a(this.$url, null);
        }
        timeoutCancellationException2.printStackTrace();
        object3 = a.a;
        object4 = this.$url;
        object2 = new StringBuilder();
        String string6 = "\u5c01\u9762\u52a0\u8f7d\u8d85\u65f6 ";
        ((StringBuilder)object2).append(string6);
        ((StringBuilder)object2).append(timeoutCancellationException2);
        ((StringBuilder)object2).append(string4);
        ((StringBuilder)object2).append((String)object4);
        string2 = ((StringBuilder)object2).toString();
        n8 = 4;
        string3 = "Transfer_d";
        a$a.l((a$a)object3, string3, string2, false, n8, null);
        return TuplesKt.a(this.$url, null);
    }
}

