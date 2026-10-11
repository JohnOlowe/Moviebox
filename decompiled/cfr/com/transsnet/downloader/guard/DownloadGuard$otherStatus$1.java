/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.guard;

import android.app.Notification;
import android.content.Context;
import android.widget.RemoteViews;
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

final class DownloadGuard$otherStatus$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $downloadInfo;
    int label;

    DownloadGuard$otherStatus$1(DownloadBean downloadBean, Continuation continuation) {
        this.$downloadInfo = downloadBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadBean downloadBean = this.$downloadInfo;
        object = new DownloadGuard$otherStatus$1(downloadBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadGuard$otherStatus$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadGuard$otherStatus$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        block3: {
            Object object2;
            IntrinsicsKt.f();
            int n8 = this.label;
            if (n8 != 0) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
            try {
                object2 = Utils.a();
                object2 = ((Context)object2).getPackageName();
                DownloadGuard downloadGuard = DownloadGuard.a;
                int n9 = DownloadGuard.b(downloadGuard);
                object = new RemoteViews((String)object2, n9);
                object2 = this.$downloadInfo;
                object2 = DownloadGuard.c(downloadGuard, (DownloadBean)object2);
                object = object2 != null && (object2 = ((NotificationCompat$m)object2).s((RemoteViews)object)) != null && (object = ((NotificationCompat$m)object2).r((RemoteViews)object)) != null ? ((NotificationCompat$m)object).c() : null;
            }
            catch (Throwable throwable2) {
                break block3;
            }
            if (object == null) return Unit.a;
            object2 = Utils.a();
            object2 = t.d((Context)object2);
            int n10 = 10086;
            ((t)object2).f(n10, (Notification)object);
            return Unit.a;
        }
        a$a a$a = a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("DownloadGuard {");
        charSequence.append(throwable2);
        String string2 = "}";
        charSequence.append(string2);
        String string3 = charSequence.toString();
        int n11 = 4;
        charSequence = "notify";
        a$a.f(a$a, (String)charSequence, string3, false, n11, null);
        return Unit.a;
    }
}

