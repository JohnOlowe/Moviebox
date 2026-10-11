package com.transsion.mpush.core.renderer;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.core.app.t;
import androidx.media3.common.util.g0;
import com.cloud.tmc.integration.params.TmcStartParams;
import com.transsion.mpush.api.IPushImageLoader;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.activity.SdkPushClickActivity;
import com.transsion.mpush.core.config.PushSdkConfig;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import ln.b;
import m.f;
import org.mvel2.ast.ASTNode;

/* compiled from: source */
public abstract class i {

    /* renamed from: a  reason: collision with root package name */
    private final ConcurrentHashMap f56457a = new ConcurrentHashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Object f56458b = new Object();

    /* compiled from: source */
    public static final class a implements IPushImageLoader.Callback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f56459a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Continuation f56460b;

        a(AtomicBoolean atomicBoolean, Continuation continuation) {
            this.f56459a = atomicBoolean;
            this.f56460b = continuation;
        }

        public void onFailed(Exception exc) {
            if (this.f56459a.compareAndSet(false, true)) {
                a.C0299a aVar = lg.a.f27369a;
                a.C0299a.l(aVar, "M_PUSH_SDK", "suspendLoadImage: failed " + exc, false, 4, (Object) null);
                this.f56460b.resumeWith(Result.m1constructorimpl((Object) null));
            }
        }

        public void onSuccess(Bitmap bitmap) {
            Intrinsics.h(bitmap, "bitmap");
            if (this.f56459a.compareAndSet(false, true)) {
                a.C0299a.r(lg.a.f27369a, "M_PUSH_SDK", new String[]{"suspendLoadImage: success"}, false, 4, (Object) null);
                this.f56460b.resumeWith(Result.m1constructorimpl(bitmap));
            }
        }
    }

    private final boolean h(Context context, String str) {
        NotificationManager notificationManager;
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        Object systemService = context.getSystemService("notification");
        if (systemService instanceof NotificationManager) {
            notificationManager = (NotificationManager) systemService;
        } else {
            notificationManager = null;
        }
        if (notificationManager == null) {
            return false;
        }
        if (notificationManager.getNotificationChannel(str) != null) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ Object k(i iVar, Context context, String str, Integer num, Continuation continuation, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 4) != 0) {
                num = null;
            }
            return iVar.j(context, str, num, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: suspendLoadImage");
    }

    public static /* synthetic */ PendingIntent n(i iVar, Context context, Intent intent, int i11, boolean z10, int i12, Object obj) {
        if (obj == null) {
            if ((i12 & 8) != 0) {
                z10 = false;
            }
            return iVar.m(context, intent, i11, z10);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: wrapPendingIntent");
    }

    /* access modifiers changed from: protected */
    public NotificationCompat.m a(Context context, String str) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, TmcStartParams.KEY_CHANNEL_ID);
        NotificationCompat.m I = new NotificationCompat.m(context, str).J(g()).G(2).l(true).y(str).z(false).P(System.currentTimeMillis()).I(true);
        Intrinsics.g(I, "setShowWhen(...)");
        return I;
    }

    /* access modifiers changed from: protected */
    public final Intent b(Context context, LocalPushMessage localPushMessage, int i11, String str) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        Intent intent = new Intent(context, SdkPushClickActivity.class);
        intent.putExtra("msg_id", localPushMessage.getMessageId());
        intent.putExtra("msg_uri", localPushMessage.getDeeplink());
        intent.putExtra("msg_type", localPushMessage.getType());
        intent.putExtra("push_message", localPushMessage);
        intent.putExtra("notification_id", i11);
        if (str != null) {
            intent.putExtra("channel_id", str);
        }
        intent.putExtra("screen_status", b.f62645a.e(context));
        intent.putExtra("msg_source", localPushMessage.getSource());
        intent.putExtra("msg_style", localPushMessage.getStyle());
        intent.addFlags(ASTNode.DEOP);
        return intent;
    }

    /* access modifiers changed from: protected */
    public void c(Context context, String str, String str2, int i11, String str3) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, TmcStartParams.KEY_CHANNEL_ID);
        Intrinsics.h(str2, "name");
        if (Build.VERSION.SDK_INT >= 26) {
            Object systemService = context.getSystemService("notification");
            Intrinsics.f(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager notificationManager = (NotificationManager) systemService;
            if (notificationManager.getNotificationChannel(str) == null) {
                a.C0299a aVar = lg.a.f27369a;
                a.C0299a.f(aVar, "M_PUSH_SDK", "createNotificationChannel: creating channel " + str + " (" + str2 + ")", false, 4, (Object) null);
                g0.a();
                NotificationChannel a11 = f.a(str, str2, i11);
                a11.setDescription(str3);
                a11.enableLights(true);
                a11.enableVibration(true);
                a11.setShowBadge(true);
                a11.setLockscreenVisibility(1);
                notificationManager.createNotificationChannel(a11);
            }
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00af, code lost:
        return r9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String d(android.content.Context r8, java.lang.String r9, kotlin.jvm.functions.Function0 r10) {
        /*
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.h(r8, r0)
            java.lang.String r0 = "channelId"
            kotlin.jvm.internal.Intrinsics.h(r9, r0)
            java.lang.String r0 = "createChannelAction"
            kotlin.jvm.internal.Intrinsics.h(r10, r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 >= r1) goto L_0x0016
            return r9
        L_0x0016:
            java.util.concurrent.ConcurrentHashMap r0 = r7.f56457a
            java.lang.Object r0 = r0.get(r9)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r1)
            if (r0 == 0) goto L_0x0025
            return r9
        L_0x0025:
            java.lang.Object r0 = r7.f56458b
            monitor-enter(r0)
            java.util.concurrent.ConcurrentHashMap r2 = r7.f56457a     // Catch:{ all -> 0x0043 }
            java.lang.Object r2 = r2.get(r9)     // Catch:{ all -> 0x0043 }
            boolean r2 = kotlin.jvm.internal.Intrinsics.c(r2, r1)     // Catch:{ all -> 0x0043 }
            if (r2 == 0) goto L_0x0036
            monitor-exit(r0)
            return r9
        L_0x0036:
            boolean r2 = r7.h(r8, r9)     // Catch:{ all -> 0x0043 }
            if (r2 == 0) goto L_0x0045
            java.util.concurrent.ConcurrentHashMap r8 = r7.f56457a     // Catch:{ all -> 0x0043 }
            r8.put(r9, r1)     // Catch:{ all -> 0x0043 }
            monitor-exit(r0)
            return r9
        L_0x0043:
            r8 = move-exception
            goto L_0x00b0
        L_0x0045:
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch:{ all -> 0x0051 }
            r10.invoke()     // Catch:{ all -> 0x0051 }
            kotlin.Unit r10 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0051 }
            java.lang.Object r10 = kotlin.Result.m1constructorimpl(r10)     // Catch:{ all -> 0x0051 }
            goto L_0x005c
        L_0x0051:
            r10 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch:{ all -> 0x0043 }
            java.lang.Object r10 = kotlin.ResultKt.a(r10)     // Catch:{ all -> 0x0043 }
            java.lang.Object r10 = kotlin.Result.m1constructorimpl(r10)     // Catch:{ all -> 0x0043 }
        L_0x005c:
            java.lang.Throwable r10 = kotlin.Result.m4exceptionOrNullimpl(r10)     // Catch:{ all -> 0x0043 }
            if (r10 == 0) goto L_0x0085
            lg.a$a r1 = lg.a.f27369a     // Catch:{ all -> 0x0043 }
            java.lang.String r2 = "M_PUSH_SDK"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0043 }
            r3.<init>()     // Catch:{ all -> 0x0043 }
            java.lang.String r4 = "ensureChannelIdForRender: create channel failed, channelId="
            r3.append(r4)     // Catch:{ all -> 0x0043 }
            r3.append(r9)     // Catch:{ all -> 0x0043 }
            java.lang.String r4 = ", error="
            r3.append(r4)     // Catch:{ all -> 0x0043 }
            r3.append(r10)     // Catch:{ all -> 0x0043 }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x0043 }
            r5 = 4
            r6 = 0
            r4 = 0
            lg.a.C0299a.l(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0043 }
        L_0x0085:
            boolean r8 = r7.h(r8, r9)     // Catch:{ all -> 0x0043 }
            if (r8 == 0) goto L_0x0093
            java.util.concurrent.ConcurrentHashMap r8 = r7.f56457a     // Catch:{ all -> 0x0043 }
            java.lang.Boolean r10 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x0043 }
            r8.put(r9, r10)     // Catch:{ all -> 0x0043 }
            goto L_0x00ae
        L_0x0093:
            lg.a$a r1 = lg.a.f27369a     // Catch:{ all -> 0x0043 }
            java.lang.String r2 = "M_PUSH_SDK"
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0043 }
            r8.<init>()     // Catch:{ all -> 0x0043 }
            java.lang.String r10 = "ensureChannelIdForRender: channel still missing after create, channelId="
            r8.append(r10)     // Catch:{ all -> 0x0043 }
            r8.append(r9)     // Catch:{ all -> 0x0043 }
            java.lang.String r3 = r8.toString()     // Catch:{ all -> 0x0043 }
            r5 = 4
            r6 = 0
            r4 = 0
            lg.a.C0299a.z(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0043 }
        L_0x00ae:
            monitor-exit(r0)
            return r9
        L_0x00b0:
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mpush.core.renderer.i.d(android.content.Context, java.lang.String, kotlin.jvm.functions.Function0):java.lang.String");
    }

    /* access modifiers changed from: protected */
    public final int e(String str) {
        int i11;
        if (TextUtils.isEmpty(str)) {
            return Math.abs((int) System.currentTimeMillis());
        }
        if (str != null) {
            i11 = str.hashCode();
        } else {
            i11 = 0;
        }
        return Math.abs(i11);
    }

    /* access modifiers changed from: protected */
    public final int f(boolean z10) {
        if (Build.VERSION.SDK_INT < 31) {
            return ASTNode.NOJIT;
        }
        if (z10) {
            return 167772160;
        }
        return 201326592;
    }

    public final int g() {
        PushSdkConfig i11 = ln.a.f62636a.i();
        if (i11.getSmallIconRes() != 0) {
            return i11.getSmallIconRes();
        }
        return 17301545;
    }

    /* access modifiers changed from: protected */
    public final void i(Context context, int i11, NotificationCompat.m mVar) {
        Intrinsics.h(context, "context");
        Intrinsics.h(mVar, "builder");
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "M_PUSH_SDK", "notify id: " + i11, false, 4, (Object) null);
        try {
            if (Build.VERSION.SDK_INT < 33 || androidx.core.content.b.checkSelfPermission(context, "android.permission.POST_NOTIFICATIONS") == 0) {
                t.d(context).f(i11, mVar.c());
            } else {
                a.C0299a.z(aVar, "M_PUSH_SDK", "notify skipped: POST_NOTIFICATIONS permission not granted", false, 4, (Object) null);
            }
        } catch (Exception e11) {
            a.C0299a aVar2 = lg.a.f27369a;
            a.C0299a.l(aVar2, "M_PUSH_SDK", "notify error: " + e11, false, 4, (Object) null);
            e11.printStackTrace();
        }
    }

    /* access modifiers changed from: protected */
    public final Object j(Context context, String str, Integer num, Continuation continuation) {
        if (str.length() == 0) {
            return null;
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.r(aVar, "M_PUSH_SDK", new String[]{"suspendLoadImage: loading " + str}, false, 4, (Object) null);
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.c(continuation));
        int i11 = 0;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        IPushImageLoader f11 = ln.a.f62636a.f();
        if (num != null) {
            i11 = num.intValue();
        }
        f11.loadImage(context, str, Boxing.d(i11), new a(atomicBoolean, safeContinuation));
        Object a11 = safeContinuation.a();
        if (a11 == IntrinsicsKt.f()) {
            DebugProbesKt.c(continuation);
        }
        return a11;
    }

    public void l(Context context) {
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: protected */
    public final PendingIntent m(Context context, Intent intent, int i11, boolean z10) {
        Intrinsics.h(context, "context");
        Intrinsics.h(intent, "intent");
        PendingIntent activity = PendingIntent.getActivity(context, i11, intent, f(z10));
        Intrinsics.g(activity, "getActivity(...)");
        return activity;
    }
}
