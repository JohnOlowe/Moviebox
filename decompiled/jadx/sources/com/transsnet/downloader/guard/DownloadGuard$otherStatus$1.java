package com.transsnet.downloader.guard;

import android.app.Notification;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.core.app.t;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.download.DownloadBean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import lg.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.guard.DownloadGuard$otherStatus$1", f = "DownloadGuard.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadGuard$otherStatus$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ DownloadBean $downloadInfo;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadGuard$otherStatus$1(DownloadBean downloadBean, Continuation<? super DownloadGuard$otherStatus$1> continuation) {
        super(2, continuation);
        this.$downloadInfo = downloadBean;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadGuard$otherStatus$1(this.$downloadInfo, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Notification notification;
        NotificationCompat.m s11;
        NotificationCompat.m r11;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            try {
                String packageName = Utils.a().getPackageName();
                DownloadGuard downloadGuard = DownloadGuard.f71449a;
                RemoteViews remoteViews = new RemoteViews(packageName, downloadGuard.g());
                NotificationCompat.m c11 = downloadGuard.j(this.$downloadInfo);
                if (c11 == null || (s11 = c11.s(remoteViews)) == null || (r11 = s11.r(remoteViews)) == null) {
                    notification = null;
                } else {
                    notification = r11.c();
                }
                if (notification != null) {
                    t.d(Utils.a()).f(10086, notification);
                }
            } catch (Throwable th2) {
                a.C0299a aVar = a.f27369a;
                a.C0299a.f(aVar, "notify", "DownloadGuard {" + th2 + "}", false, 4, (Object) null);
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadGuard$otherStatus$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
