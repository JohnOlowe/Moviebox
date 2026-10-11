/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.guard;

import android.app.Notification;
import android.content.Context;
import androidx.core.app.NotificationCompat$m;
import androidx.core.app.t;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.guard.DownloadGuard;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class DownloadGuard$progress$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $downloadInfo;
    final /* synthetic */ int $nofId;
    int label;

    DownloadGuard$progress$1(DownloadBean downloadBean, int n8, Continuation continuation) {
        this.$downloadInfo = downloadBean;
        this.$nofId = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadBean downloadBean = this.$downloadInfo;
        int n8 = this.$nofId;
        object = new DownloadGuard$progress$1(downloadBean, n8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadGuard$progress$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadGuard$progress$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block13: {
            block14: {
                Object object2;
                int n8;
                block12: {
                    block11: {
                        IntrinsicsKt.f();
                        n8 = this.label;
                        if (n8 != 0) break block13;
                        ResultKt.b(object);
                        object = DownloadGuard.a;
                        object2 = this.$downloadInfo;
                        object = DownloadGuard.c((DownloadGuard)object, (DownloadBean)object2);
                        if (object == null) break block11;
                        object = ((NotificationCompat$m)object).c();
                        break block12;
                    }
                    object = null;
                }
                if (object == null) break block14;
                n8 = this.$nofId;
                Object object3 = Utils.a();
                object3 = t.d((Context)object3);
                try {
                    ((t)object3).f(n8, (Notification)object);
                    object = Unit.a;
                }
                catch (Throwable throwable) {
                    try {
                        object = Unit.a;
                    }
                    catch (Throwable throwable2) {
                        object2 = a.a;
                        object3 = new StringBuilder();
                        ((StringBuilder)object3).append("DownloadGuard {");
                        ((StringBuilder)object3).append(throwable2);
                        String string2 = "}";
                        ((StringBuilder)object3).append(string2);
                        String string3 = ((StringBuilder)object3).toString();
                        int n9 = 4;
                        object3 = "notify";
                        a$a.f((a$a)object2, (String)object3, string3, false, n9, null);
                    }
                }
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

