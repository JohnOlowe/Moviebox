package com.transsion.push;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.app.NotificationCompat;
import androidx.core.app.t;
import androidx.core.content.b;
import androidx.lifecycle.v;
import androidx.media3.common.util.g0;
import com.blankj.utilcode.util.o;
import com.transsion.lib.push.R$drawable;
import com.transsion.lib.push.R$id;
import com.transsion.lib.push.R$layout;
import com.transsion.lib.push.R$string;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.api.PermanentPushMessage;
import com.transsion.mpush.core.config.PermanentConfig;
import com.transsion.mpush.core.config.PushMsgSource;
import com.transsion.mpush.core.net.SdkPullMsgResp;
import com.transsion.mpush.core.renderer.s;
import com.transsion.push.feature.activate.ActivatePushFeature;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import m.f;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 &2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u0010\u0010\u0015\u001a\u00020\u0014H@¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\bJ\u0019\u0010$\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/transsion/push/PushTestActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "", "initView", "", "d0", "()Ljava/lang/String;", "x0", "u0", "w0", "", "grouped", "t0", "(Z)V", "c0", "o0", "()Z", "v0", "", "s0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/transsion/mpush/api/LocalPushMessage;", "p0", "()Ljava/util/List;", "Lcom/transsion/mpush/core/net/SdkPullMsgResp;", "q0", "()Lcom/transsion/mpush/core/net/SdkPullMsgResp;", "path", "r0", "(Ljava/lang/String;)Ljava/lang/String;", "e0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "a", "push_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class PushTestActivity extends AppCompatActivity {

    /* renamed from: a  reason: collision with root package name */
    public static final a f59670a = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private static final AtomicInteger f59671b = new AtomicInteger(200000);

    /* renamed from: c  reason: collision with root package name */
    private static final AtomicInteger f59672c = new AtomicInteger(0);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final void c0() {
        NotificationManager notificationManager;
        if (Build.VERSION.SDK_INT >= 26 && (notificationManager = (NotificationManager) getSystemService(NotificationManager.class)) != null && notificationManager.getNotificationChannel("push_test_independent_channel") == null) {
            g0.a();
            NotificationChannel a11 = f.a("push_test_independent_channel", "Push Test Independent", 4);
            a11.setDescription("Push independent test channel");
            a11.setShowBadge(true);
            notificationManager.createNotificationChannel(a11);
        }
    }

    private final String d0() {
        Editable editable;
        EditText editText = (EditText) findViewById(R$id.edTitle);
        if (editText != null) {
            editable = editText.getText();
        } else {
            editable = null;
        }
        if (editable == null || editable.length() == 0) {
            return "Notification Title Test ------- Notification Title Test ------- Notification Title Test";
        }
        return editable.toString();
    }

    private final String e0() {
        return "push/notification.json";
    }

    /* access modifiers changed from: private */
    public static final void f0(PushTestActivity pushTestActivity, View view) {
        pushTestActivity.v0();
    }

    /* access modifiers changed from: private */
    public static final void g0(PushTestActivity pushTestActivity, View view) {
        pushTestActivity.w0();
    }

    /* access modifiers changed from: private */
    public static final void h0(PushTestActivity pushTestActivity, View view) {
        pushTestActivity.t0(false);
    }

    /* access modifiers changed from: private */
    public static final void i0(PushTestActivity pushTestActivity, View view) {
        pushTestActivity.t0(true);
    }

    private final void initView() {
        AppCompatButton appCompatButton = (AppCompatButton) findViewById(R$id.simulate_schedule_push);
        ((AppCompatButton) findViewById(R$id.show_permanent_notification)).setOnClickListener(new g(this));
        ((AppCompatButton) findViewById(R$id.show_notification)).setOnClickListener(new h(this));
        ((AppCompatButton) findViewById(R$id.show_independent_notification_no_group)).setOnClickListener(new i(this));
        ((AppCompatButton) findViewById(R$id.show_independent_notification_group)).setOnClickListener(new j(this));
        ((AppCompatButton) findViewById(R$id.pull_local_push)).setOnClickListener(new k(this, appCompatButton));
        ((AppCompatButton) findViewById(R$id.pull_local_push_mock)).setOnClickListener(new l(this, appCompatButton));
        ((AppCompatButton) findViewById(R$id.simulate_schedule_push)).setOnClickListener(new m(this));
        ((AppCompatButton) findViewById(R$id.show_local_list)).setOnClickListener(new n(this));
        ((AppCompatButton) findViewById(R$id.btn_test_activate_push)).setOnClickListener(new o(this));
    }

    /* access modifiers changed from: private */
    public static final void j0(PushTestActivity pushTestActivity, AppCompatButton appCompatButton, View view) {
        t1 unused = k.d(v.a(pushTestActivity), (CoroutineContext) null, (CoroutineStart) null, new PushTestActivity$initView$5$1(appCompatButton, pushTestActivity, (Continuation<? super PushTestActivity$initView$5$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void k0(PushTestActivity pushTestActivity, AppCompatButton appCompatButton, View view) {
        t1 unused = k.d(v.a(pushTestActivity), (CoroutineContext) null, (CoroutineStart) null, new PushTestActivity$initView$6$1(appCompatButton, pushTestActivity, (Continuation<? super PushTestActivity$initView$6$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void l0(PushTestActivity pushTestActivity, View view) {
        pushTestActivity.x0();
    }

    /* access modifiers changed from: private */
    public static final void m0(PushTestActivity pushTestActivity, View view) {
        pushTestActivity.u0();
    }

    /* access modifiers changed from: private */
    public static final void n0(PushTestActivity pushTestActivity, View view) {
        Toast.makeText(pushTestActivity, "触发激活广告推送", 0).show();
        ActivatePushFeature activatePushFeature = new ActivatePushFeature();
        activatePushFeature.init(pushTestActivity);
        activatePushFeature.onTrigger(4);
    }

    private final boolean o0() {
        if (Build.VERSION.SDK_INT >= 33 && b.checkSelfPermission(this, "android.permission.POST_NOTIFICATIONS") != 0) {
            return false;
        }
        return true;
    }

    private final List p0() {
        List<LocalPushMessage> list;
        SdkPullMsgResp q02 = q0();
        if (q02 != null) {
            list = q02.getItems();
        } else {
            list = null;
        }
        if (list == null) {
            return CollectionsKt.l();
        }
        return list;
    }

    private final SdkPullMsgResp q0() {
        Object obj;
        SdkPullMsgResp sdkPullMsgResp = null;
        try {
            Result.Companion companion = Result.Companion;
            String r02 = r0(e0());
            if (r02 == null) {
                return null;
            }
            obj = Result.m1constructorimpl((SdkPullMsgResp) o.d(r02, SdkPullMsgResp.class));
            if (!Result.m7isFailureimpl(obj)) {
                sdkPullMsgResp = obj;
            }
            return sdkPullMsgResp;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002e, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        kotlin.io.CloseableKt.a(r6, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0032, code lost:
        throw r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0071, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        kotlin.io.CloseableKt.a(r6, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0075, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String r0(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "open(...)"
            r1 = 8192(0x2000, float:1.148E-41)
            r2 = 0
            kotlin.Result$Companion r3 = kotlin.Result.Companion     // Catch:{ all -> 0x002a }
            android.content.res.AssetManager r3 = r5.getAssets()     // Catch:{ all -> 0x002a }
            java.io.InputStream r6 = r3.open(r6)     // Catch:{ all -> 0x002a }
            kotlin.jvm.internal.Intrinsics.g(r6, r0)     // Catch:{ all -> 0x002a }
            java.nio.charset.Charset r3 = kotlin.text.Charsets.f74831b     // Catch:{ all -> 0x002a }
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch:{ all -> 0x002a }
            r4.<init>(r6, r3)     // Catch:{ all -> 0x002a }
            java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch:{ all -> 0x002a }
            r6.<init>(r4, r1)     // Catch:{ all -> 0x002a }
            java.lang.String r3 = kotlin.io.TextStreamsKt.e(r6)     // Catch:{ all -> 0x002c }
            kotlin.io.CloseableKt.a(r6, r2)     // Catch:{ all -> 0x002a }
            java.lang.Object r6 = kotlin.Result.m1constructorimpl(r3)     // Catch:{ all -> 0x002a }
            goto L_0x003d
        L_0x002a:
            r6 = move-exception
            goto L_0x0033
        L_0x002c:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x002e }
        L_0x002e:
            r4 = move-exception
            kotlin.io.CloseableKt.a(r6, r3)     // Catch:{ all -> 0x002a }
            throw r4     // Catch:{ all -> 0x002a }
        L_0x0033:
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r6 = kotlin.ResultKt.a(r6)
            java.lang.Object r6 = kotlin.Result.m1constructorimpl(r6)
        L_0x003d:
            boolean r3 = kotlin.Result.m7isFailureimpl(r6)
            if (r3 == 0) goto L_0x0044
            r6 = r2
        L_0x0044:
            java.lang.String r6 = (java.lang.String) r6
            if (r6 != 0) goto L_0x008b
            android.content.res.AssetManager r6 = r5.getAssets()     // Catch:{ all -> 0x006d }
            java.lang.String r3 = "push/1/notification.json"
            java.io.InputStream r6 = r6.open(r3)     // Catch:{ all -> 0x006d }
            kotlin.jvm.internal.Intrinsics.g(r6, r0)     // Catch:{ all -> 0x006d }
            java.nio.charset.Charset r0 = kotlin.text.Charsets.f74831b     // Catch:{ all -> 0x006d }
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch:{ all -> 0x006d }
            r3.<init>(r6, r0)     // Catch:{ all -> 0x006d }
            java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch:{ all -> 0x006d }
            r6.<init>(r3, r1)     // Catch:{ all -> 0x006d }
            java.lang.String r0 = kotlin.io.TextStreamsKt.e(r6)     // Catch:{ all -> 0x006f }
            kotlin.io.CloseableKt.a(r6, r2)     // Catch:{ all -> 0x006d }
            java.lang.Object r6 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x006d }
            goto L_0x0080
        L_0x006d:
            r6 = move-exception
            goto L_0x0076
        L_0x006f:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0071 }
        L_0x0071:
            r1 = move-exception
            kotlin.io.CloseableKt.a(r6, r0)     // Catch:{ all -> 0x006d }
            throw r1     // Catch:{ all -> 0x006d }
        L_0x0076:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r6 = kotlin.ResultKt.a(r6)
            java.lang.Object r6 = kotlin.Result.m1constructorimpl(r6)
        L_0x0080:
            boolean r0 = kotlin.Result.m7isFailureimpl(r6)
            if (r0 == 0) goto L_0x0087
            goto L_0x0088
        L_0x0087:
            r2 = r6
        L_0x0088:
            r6 = r2
            java.lang.String r6 = (java.lang.String) r6
        L_0x008b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.push.PushTestActivity.r0(java.lang.String):java.lang.String");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object s0(kotlin.coroutines.Continuation r37) {
        /*
            r36 = this;
            r0 = r36
            r1 = r37
            boolean r2 = r1 instanceof com.transsion.push.PushTestActivity$seedLocalPushFromPreset$1
            if (r2 == 0) goto L_0x0017
            r2 = r1
            com.transsion.push.PushTestActivity$seedLocalPushFromPreset$1 r2 = (com.transsion.push.PushTestActivity$seedLocalPushFromPreset$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.label = r3
            goto L_0x001c
        L_0x0017:
            com.transsion.push.PushTestActivity$seedLocalPushFromPreset$1 r2 = new com.transsion.push.PushTestActivity$seedLocalPushFromPreset$1
            r2.<init>(r0, r1)
        L_0x001c:
            java.lang.Object r1 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r4 = r2.label
            r5 = 1
            if (r4 == 0) goto L_0x0040
            if (r4 != r5) goto L_0x0038
            long r3 = r2.J$0
            java.lang.Object r5 = r2.L$1
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r2 = r2.L$0
            com.transsion.mpush.core.net.SdkPullMsgResp r2 = (com.transsion.mpush.core.net.SdkPullMsgResp) r2
            kotlin.ResultKt.b(r1)
            goto L_0x011c
        L_0x0038:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0040:
            kotlin.ResultKt.b(r1)
            com.transsion.mpush.core.net.SdkPullMsgResp r1 = r36.q0()
            r4 = 0
            if (r1 != 0) goto L_0x004f
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.d(r4)
            return r1
        L_0x004f:
            java.util.List r6 = r1.getItems()
            if (r6 != 0) goto L_0x0059
            java.util.List r6 = kotlin.collections.CollectionsKt.l()
        L_0x0059:
            boolean r7 = r6.isEmpty()
            if (r7 == 0) goto L_0x0064
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.d(r4)
            return r1
        L_0x0064:
            long r7 = java.lang.System.currentTimeMillis()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r9 = new java.util.ArrayList
            r10 = 10
            int r10 = kotlin.collections.CollectionsKt.v(r6, r10)
            r9.<init>(r10)
            java.util.Iterator r6 = r6.iterator()
        L_0x0079:
            boolean r10 = r6.hasNext()
            r11 = 0
            if (r10 == 0) goto L_0x0101
            java.lang.Object r10 = r6.next()
            int r12 = r4 + 1
            if (r4 >= 0) goto L_0x008b
            kotlin.collections.CollectionsKt.u()
        L_0x008b:
            r13 = r10
            com.transsion.mpush.api.LocalPushMessage r13 = (com.transsion.mpush.api.LocalPushMessage) r13
            java.lang.String r10 = r13.getMessageId()
            if (r10 != 0) goto L_0x00a8
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r7)
            java.lang.String r14 = "_"
            r10.append(r14)
            r10.append(r4)
            java.lang.String r10 = r10.toString()
        L_0x00a8:
            java.lang.String r14 = r13.getSource()
            if (r14 != 0) goto L_0x00b0
            java.lang.String r14 = "push"
        L_0x00b0:
            r21 = r14
            java.lang.String r14 = r13.getType()
            if (r14 != 0) goto L_0x00ba
            java.lang.String r14 = "1"
        L_0x00ba:
            r23 = r14
            long r14 = (long) r4
            long r24 = r7 + r14
            r34 = 192892(0x2f17c, float:2.70299E-40)
            r35 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r26 = 0
            r27 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 1
            r33 = 0
            r15 = r10
            com.transsion.mpush.api.LocalPushMessage r4 = com.transsion.mpush.api.LocalPushMessage.copy$default(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r26, r27, r29, r30, r31, r32, r33, r34, r35)
            java.lang.String r14 = r4.getDeeplink()
            if (r14 == 0) goto L_0x00f8
            r18 = 4
            r19 = 0
            java.lang.String r15 = "%MSGID%"
            r17 = 0
            r16 = r10
            java.lang.String r11 = kotlin.text.StringsKt.Q(r14, r15, r16, r17, r18, r19)
        L_0x00f8:
            r4.setDeeplink(r11)
            r9.add(r4)
            r4 = r12
            goto L_0x0079
        L_0x0101:
            kotlinx.coroutines.i0 r4 = kotlinx.coroutines.y0.b()
            com.transsion.push.PushTestActivity$seedLocalPushFromPreset$2 r6 = new com.transsion.push.PushTestActivity$seedLocalPushFromPreset$2
            r6.<init>(r9, r11)
            r2.L$0 = r1
            r2.L$1 = r9
            r2.J$0 = r7
            r2.label = r5
            java.lang.Object r2 = kotlinx.coroutines.i.g(r4, r6, r2)
            if (r2 != r3) goto L_0x0119
            return r3
        L_0x0119:
            r2 = r1
            r3 = r7
            r5 = r9
        L_0x011c:
            com.transsion.mpush.core.config.PushConfig r1 = r2.getConfig()
            if (r1 == 0) goto L_0x0127
            com.transsion.mpush.core.utils.PushPreference r2 = com.transsion.mpush.core.utils.PushPreference.f56497a
            r2.o(r0, r1)
        L_0x0127:
            com.transsion.mpush.core.utils.PushPreference r1 = com.transsion.mpush.core.utils.PushPreference.f56497a
            r1.x(r0, r3)
            int r1 = r5.size()
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.d(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.push.PushTestActivity.s0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void t0(boolean z10) {
        String str;
        int i11;
        if (!o0()) {
            Toast.makeText(this, getString(R$string.push_test_no_notification_permission), 0).show();
            return;
        }
        c0();
        if (z10) {
            str = "RAW-GROUP";
        } else {
            str = "RAW-NO-GROUP";
        }
        int i12 = 0;
        while (i12 < 4) {
            int incrementAndGet = f59672c.incrementAndGet();
            int incrementAndGet2 = f59671b.incrementAndGet();
            i12++;
            String str2 = "pkg=" + getPackageName() + ", seq=" + incrementAndGet + ", idx=" + i12 + "/4, grouped=" + z10;
            NotificationCompat.m I = new NotificationCompat.m(this, "push_test_independent_channel").J(R$drawable.push_small_logo).l(true).G(1).q(str + " " + d0() + " #" + incrementAndGet).p(str2).L(new NotificationCompat.k().q(str2)).P(System.currentTimeMillis()).I(true);
            Intrinsics.g(I, "setShowWhen(...)");
            if (z10) {
                I.y("push_test_independent_group_key").z(false);
            }
            t.d(this).f(incrementAndGet2, I.c());
        }
        if (z10) {
            i11 = R$string.push_test_raw_group_sent;
        } else {
            i11 = R$string.push_test_raw_no_group_sent;
        }
        Toast.makeText(this, getString(i11), 0).show();
    }

    private final void u0() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new PushTestActivity$showLocalPushList$1(this, (Continuation<? super PushTestActivity$showLocalPushList$1>) null), 3, (Object) null);
    }

    private final void v0() {
        String str;
        List p02 = p0();
        if (p02.isEmpty()) {
            Toast.makeText(this, getString(R$string.push_test_pull_parse_failed), 0).show();
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        Iterable K0 = CollectionsKt.K0(p02, 10);
        ArrayList arrayList = new ArrayList(CollectionsKt.v(K0, 10));
        int i11 = 0;
        for (Object next : K0) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.u();
            }
            LocalPushMessage localPushMessage = (LocalPushMessage) next;
            String messageId = localPushMessage.getMessageId();
            if (messageId == null) {
                messageId = currentTimeMillis + "_" + i11;
            }
            String deeplink = localPushMessage.getDeeplink();
            if (deeplink != null) {
                str = StringsKt.Q(deeplink, "%MSGID%", messageId, false, 4, (Object) null);
            } else {
                str = null;
            }
            arrayList.add(new PermanentPushMessage(0, str, messageId, (String) CollectionsKt.k0(localPushMessage.getImageArray()), localPushMessage.getTitle(), 1, (DefaultConstructorMarker) null));
            i11 = i12;
        }
        new com.transsion.mpush.core.renderer.v().J(this, arrayList, new PermanentConfig(true, (String) null, 0, d0(), 4, (DefaultConstructorMarker) null));
        Toast.makeText(this, "show permanent size=" + arrayList.size(), 0).show();
    }

    private final void w0() {
        String str;
        LocalPushMessage localPushMessage = (LocalPushMessage) CollectionsKt.k0(p0());
        if (localPushMessage == null) {
            Toast.makeText(this, getString(R$string.push_test_pull_parse_failed), 0).show();
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        String valueOf = String.valueOf(currentTimeMillis);
        String d02 = d0();
        String source = localPushMessage.getSource();
        if (source == null) {
            source = PushMsgSource.SOURCE_PUSH;
        }
        String str2 = source;
        String type = localPushMessage.getType();
        if (type == null) {
            type = "1";
        }
        String str3 = valueOf;
        LocalPushMessage copy$default = LocalPushMessage.copy$default(localPushMessage, 0, valueOf, d02, (String) null, (String) null, (String) null, (String) null, str2, (String) null, type, currentTimeMillis, 0, 0, false, false, (String) null, true, 0, 192888, (Object) null);
        String deeplink = copy$default.getDeeplink();
        if (deeplink != null) {
            str = StringsKt.Q(deeplink, "%MSGID%", str3, false, 4, (Object) null);
        } else {
            str = null;
        }
        copy$default.setDeeplink(str);
        new s().show(this, copy$default);
        Toast.makeText(this, "show standard msgId=" + str3, 0).show();
    }

    private final void x0() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new PushTestActivity$simulateSchedulePush$1(this, (Continuation<? super PushTestActivity$simulateSchedulePush$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.activity_push_test);
        initView();
    }
}
