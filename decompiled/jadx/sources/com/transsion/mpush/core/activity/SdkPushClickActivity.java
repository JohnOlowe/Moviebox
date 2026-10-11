package com.transsion.mpush.core.activity;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0012\u0010\bJ\u000f\u0010\u0013\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0013\u0010\u0003J\u001f\u0010\u0018\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/transsion/mpush/core/activity/SdkPushClickActivity;", "Landroid/app/Activity;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "c", "(Landroid/content/Intent;)V", "", "value", "", "b", "(Ljava/lang/Object;)Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onNewIntent", "onDestroy", "Landroid/content/Context;", "context", "", "notificationId", "a", "(Landroid/content/Context;I)V", "Lkotlinx/coroutines/n0;", "Lkotlinx/coroutines/n0;", "activityScope", "MBPush_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class SdkPushClickActivity extends Activity {

    /* renamed from: a  reason: collision with root package name */
    private final n0 f56368a = o0.a(l2.b((t1) null, 1, (Object) null).plus(y0.b()));

    private final String b(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if ((obj instanceof CharSequence) || (obj instanceof Number) || (obj instanceof Boolean) || (obj instanceof Character)) {
            return obj.toString();
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:58:0x0222  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0233  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0255  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x02b2 A[Catch:{ Exception -> 0x02c8 }] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x02ca A[Catch:{ Exception -> 0x02c8 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void c(android.content.Intent r35) {
        /*
            r34 = this;
            r1 = r34
            r2 = r35
            java.lang.String r3 = "，异常："
            java.lang.String r0 = "msg_id"
            java.lang.String r14 = r2.getStringExtra(r0)
            if (r14 != 0) goto L_0x000f
            return
        L_0x000f:
            java.lang.String r0 = "msg_uri"
            java.lang.String r13 = r2.getStringExtra(r0)
            java.lang.String r4 = "is_permanent"
            r12 = 0
            boolean r27 = r2.getBooleanExtra(r4, r12)
            if (r27 == 0) goto L_0x0021
            java.lang.String r0 = "常驻消息"
            goto L_0x0023
        L_0x0021:
            java.lang.String r0 = "本地消息"
        L_0x0023:
            lg.a$a r5 = lg.a.f27369a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "【点击处理】收到通知点击事件，消息ID："
            r6.append(r7)
            r6.append(r14)
            java.lang.String r7 = "，消息类型："
            r6.append(r7)
            r6.append(r0)
            java.lang.String r0 = "，跳转链接："
            r6.append(r0)
            r6.append(r13)
            java.lang.String r7 = r6.toString()
            r9 = 4
            r10 = 0
            java.lang.String r6 = "M_PUSH_SDK"
            r8 = 0
            lg.a.C0299a.l(r5, r6, r7, r8, r9, r10)
            java.util.LinkedHashMap r15 = new java.util.LinkedHashMap
            r15.<init>()
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x005e }
            android.os.Bundle r0 = r35.getExtras()     // Catch:{ all -> 0x005e }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x005e }
            goto L_0x0069
        L_0x005e:
            r0 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x0069:
            boolean r5 = kotlin.Result.m7isFailureimpl(r0)
            r11 = 0
            if (r5 == 0) goto L_0x0071
            r0 = r11
        L_0x0071:
            r5 = r0
            android.os.Bundle r5 = (android.os.Bundle) r5
            if (r5 == 0) goto L_0x00bc
            java.util.Set r0 = r5.keySet()
            java.lang.String r6 = "keySet(...)"
            kotlin.jvm.internal.Intrinsics.g(r0, r6)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r6 = r0.iterator()
        L_0x0085:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x00bc
            java.lang.Object r0 = r6.next()
            r7 = r0
            java.lang.String r7 = (java.lang.String) r7
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x009d }
            java.lang.Object r0 = r5.get(r7)     // Catch:{ all -> 0x009d }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x009d }
            goto L_0x00a8
        L_0x009d:
            r0 = move-exception
            kotlin.Result$Companion r8 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x00a8:
            boolean r8 = kotlin.Result.m7isFailureimpl(r0)
            if (r8 == 0) goto L_0x00af
            r0 = r11
        L_0x00af:
            if (r0 != 0) goto L_0x00b2
            goto L_0x0085
        L_0x00b2:
            java.lang.String r0 = r1.b(r0)
            if (r0 == 0) goto L_0x0085
            r15.put(r7, r0)
            goto L_0x0085
        L_0x00bc:
            lg.a$a r0 = lg.a.f27369a     // Catch:{ Exception -> 0x01f2 }
            java.lang.String r17 = "M_PUSH_SDK"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01f2 }
            r5.<init>()     // Catch:{ Exception -> 0x01f2 }
            java.lang.String r6 = "【点击处理】开始上报点击埋点，消息ID："
            r5.append(r6)     // Catch:{ Exception -> 0x01f2 }
            r5.append(r14)     // Catch:{ Exception -> 0x01f2 }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x01f2 }
            java.lang.String[] r18 = new java.lang.String[]{r5}     // Catch:{ Exception -> 0x01f2 }
            r20 = 4
            r21 = 0
            r19 = 0
            r16 = r0
            lg.a.C0299a.r(r16, r17, r18, r19, r20, r21)     // Catch:{ Exception -> 0x01f2 }
            boolean r4 = r2.getBooleanExtra(r4, r12)     // Catch:{ Exception -> 0x01f2 }
            java.lang.String r5 = "channel_id"
            java.lang.String r10 = r2.getStringExtra(r5)     // Catch:{ Exception -> 0x01f2 }
            java.lang.String r5 = "msg_source"
            java.lang.String r9 = r2.getStringExtra(r5)     // Catch:{ Exception -> 0x01f2 }
            if (r4 == 0) goto L_0x014d
            com.transsion.mpush.api.PermanentPushMessage r8 = new com.transsion.mpush.api.PermanentPushMessage     // Catch:{ Exception -> 0x0149 }
            r16 = 1
            r17 = 0
            r5 = 0
            r18 = 0
            r19 = 0
            r4 = r8
            r6 = r13
            r7 = r14
            r12 = r8
            r8 = r18
            r22 = r15
            r15 = r9
            r9 = r19
            r28 = r10
            r10 = r16
            r11 = r17
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)     // Catch:{ Exception -> 0x0141 }
            ln.b r4 = ln.b.f62645a     // Catch:{ Exception -> 0x0141 }
            r9 = r28
            r4.h(r1, r12, r9, r15)     // Catch:{ Exception -> 0x0141 }
            java.lang.String r17 = "M_PUSH_SDK"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0141 }
            r4.<init>()     // Catch:{ Exception -> 0x0141 }
            java.lang.String r5 = "【点击处理】常驻消息点击埋点已上报，消息ID："
            r4.append(r5)     // Catch:{ Exception -> 0x0141 }
            r4.append(r14)     // Catch:{ Exception -> 0x0141 }
            java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x0141 }
            java.lang.String[] r18 = new java.lang.String[]{r4}     // Catch:{ Exception -> 0x0141 }
            r20 = 4
            r21 = 0
            r19 = 0
            r16 = r0
            lg.a.C0299a.r(r16, r17, r18, r19, r20, r21)     // Catch:{ Exception -> 0x0141 }
        L_0x013a:
            r33 = r13
            r2 = r14
            r30 = r22
            goto L_0x021c
        L_0x0141:
            r0 = move-exception
        L_0x0142:
            r33 = r13
            r2 = r14
            r30 = r22
            goto L_0x01f8
        L_0x0149:
            r0 = move-exception
            r22 = r15
            goto L_0x0142
        L_0x014d:
            r22 = r15
            r15 = r9
            r9 = r10
            java.lang.String r4 = "push_message"
            android.os.Parcelable r4 = r2.getParcelableExtra(r4)     // Catch:{ Exception -> 0x0141 }
            com.transsion.mpush.api.LocalPushMessage r4 = (com.transsion.mpush.api.LocalPushMessage) r4     // Catch:{ Exception -> 0x0141 }
            if (r4 == 0) goto L_0x0183
            ln.b r5 = ln.b.f62645a     // Catch:{ Exception -> 0x0141 }
            r5.g(r1, r4, r9, r15)     // Catch:{ Exception -> 0x0141 }
            java.lang.String r17 = "M_PUSH_SDK"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0141 }
            r4.<init>()     // Catch:{ Exception -> 0x0141 }
            java.lang.String r5 = "【点击处理】本地消息点击埋点已上报，消息ID："
            r4.append(r5)     // Catch:{ Exception -> 0x0141 }
            r4.append(r14)     // Catch:{ Exception -> 0x0141 }
            java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x0141 }
            java.lang.String[] r18 = new java.lang.String[]{r4}     // Catch:{ Exception -> 0x0141 }
            r20 = 4
            r21 = 0
            r19 = 0
            r16 = r0
            lg.a.C0299a.r(r16, r17, r18, r19, r20, r21)     // Catch:{ Exception -> 0x0141 }
            goto L_0x013a
        L_0x0183:
            java.lang.String r17 = "M_PUSH_SDK"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0141 }
            r4.<init>()     // Catch:{ Exception -> 0x0141 }
            java.lang.String r5 = "【点击处理】PushMessage对象丢失，使用降级处理，消息ID："
            r4.append(r5)     // Catch:{ Exception -> 0x0141 }
            r4.append(r14)     // Catch:{ Exception -> 0x0141 }
            java.lang.String r18 = r4.toString()     // Catch:{ Exception -> 0x0141 }
            r20 = 4
            r21 = 0
            r19 = 0
            r16 = r0
            lg.a.C0299a.l(r16, r17, r18, r19, r20, r21)     // Catch:{ Exception -> 0x0141 }
            java.lang.String r0 = "msg_type"
            java.lang.String r0 = r2.getStringExtra(r0)     // Catch:{ Exception -> 0x0141 }
            java.lang.String r4 = "msg_style"
            java.lang.String r28 = r2.getStringExtra(r4)     // Catch:{ Exception -> 0x0141 }
            com.transsion.mpush.api.LocalPushMessage r12 = new com.transsion.mpush.api.LocalPushMessage     // Catch:{ Exception -> 0x0141 }
            r25 = 261229(0x3fc6d, float:3.6606E-40)
            r26 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r16 = 0
            r4 = r15
            r6 = r22
            r15 = r16
            r17 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r29 = r4
            r4 = r12
            r30 = r6
            r6 = r14
            r31 = r9
            r9 = r13
            r32 = r12
            r12 = r29
            r33 = r13
            r13 = r28
            r2 = r14
            r14 = r0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r17, r18, r20, r21, r22, r23, r24, r25, r26)     // Catch:{ Exception -> 0x01f0 }
            ln.b r0 = ln.b.f62645a     // Catch:{ Exception -> 0x01f0 }
            r5 = r29
            r4 = r31
            r6 = r32
            r0.g(r1, r6, r4, r5)     // Catch:{ Exception -> 0x01f0 }
            goto L_0x021c
        L_0x01f0:
            r0 = move-exception
            goto L_0x01f8
        L_0x01f2:
            r0 = move-exception
            r33 = r13
            r2 = r14
            r30 = r15
        L_0x01f8:
            lg.a$a r4 = lg.a.f27369a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "【点击处理】埋点上报异常，消息ID："
            r5.append(r6)
            r5.append(r2)
            r5.append(r3)
            r5.append(r0)
            java.lang.String r6 = r5.toString()
            r8 = 4
            r9 = 0
            java.lang.String r5 = "M_PUSH_SDK"
            r7 = 0
            lg.a.C0299a.l(r4, r5, r6, r7, r8, r9)
            r0.printStackTrace()
        L_0x021c:
            int r0 = r2.length()
            if (r0 <= 0) goto L_0x0231
            kotlinx.coroutines.n0 r4 = r1.f56368a
            com.transsion.mpush.core.activity.SdkPushClickActivity$handleIntent$3 r7 = new com.transsion.mpush.core.activity.SdkPushClickActivity$handleIntent$3
            r5 = 0
            r7.<init>(r2, r1, r5)
            r8 = 3
            r9 = 0
            r5 = 0
            r6 = 0
            kotlinx.coroutines.t1 unused = kotlinx.coroutines.k.d(r4, r5, r6, r7, r8, r9)
        L_0x0231:
            if (r27 == 0) goto L_0x0255
            java.lang.String r0 = "permanent_id"
            r4 = r2
            r2 = r35
            java.lang.String r0 = r2.getStringExtra(r0)
            if (r0 == 0) goto L_0x027f
            int r2 = r0.length()
            if (r2 != 0) goto L_0x0245
            goto L_0x027f
        L_0x0245:
            ln.a r2 = ln.a.f62636a
            java.lang.Class<com.transsion.mpush.core.features.PermanentPushFeature> r5 = com.transsion.mpush.core.features.PermanentPushFeature.class
            com.transsion.mpush.api.IPushFeature r2 = r2.e(r5)
            com.transsion.mpush.core.features.PermanentPushFeature r2 = (com.transsion.mpush.core.features.PermanentPushFeature) r2
            if (r2 == 0) goto L_0x027f
            r2.j(r0)
            goto L_0x027f
        L_0x0255:
            r4 = r2
            r2 = r35
            java.lang.String r0 = "notification_id"
            r5 = 0
            int r0 = r2.getIntExtra(r0, r5)
            if (r0 == 0) goto L_0x027f
            lg.a$a r5 = lg.a.f27369a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r6 = "SdkPushClickActivity: clearing notification id="
            r2.append(r6)
            r2.append(r0)
            java.lang.String r7 = r2.toString()
            r9 = 4
            r10 = 0
            java.lang.String r6 = "M_PUSH_SDK"
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            r1.a(r1, r0)
        L_0x027f:
            lg.a$a r0 = lg.a.f27369a     // Catch:{ Exception -> 0x02c8 }
            java.lang.String r12 = "M_PUSH_SDK"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x02c8 }
            r2.<init>()     // Catch:{ Exception -> 0x02c8 }
            java.lang.String r5 = "【点击处理】开始路由跳转，消息ID："
            r2.append(r5)     // Catch:{ Exception -> 0x02c8 }
            r2.append(r4)     // Catch:{ Exception -> 0x02c8 }
            java.lang.String r5 = "，链接："
            r2.append(r5)     // Catch:{ Exception -> 0x02c8 }
            r5 = r33
            r2.append(r5)     // Catch:{ Exception -> 0x02c8 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x02c8 }
            java.lang.String[] r13 = new java.lang.String[]{r2}     // Catch:{ Exception -> 0x02c8 }
            r15 = 4
            r16 = 0
            r14 = 0
            r11 = r0
            lg.a.C0299a.r(r11, r12, r13, r14, r15, r16)     // Catch:{ Exception -> 0x02c8 }
            ln.a r2 = ln.a.f62636a     // Catch:{ Exception -> 0x02c8 }
            com.transsion.mpush.api.IPushRouteHandler r2 = r2.h()     // Catch:{ Exception -> 0x02c8 }
            if (r2 == 0) goto L_0x02ca
            java.lang.String r12 = "M_PUSH_SDK"
            java.lang.String r6 = "【点击处理】使用自定义路由处理器"
            java.lang.String[] r13 = new java.lang.String[]{r6}     // Catch:{ Exception -> 0x02c8 }
            r15 = 4
            r16 = 0
            r14 = 0
            r11 = r0
            lg.a.C0299a.r(r11, r12, r13, r14, r15, r16)     // Catch:{ Exception -> 0x02c8 }
            r6 = r30
            r2.onHandleRoute(r1, r5, r6)     // Catch:{ Exception -> 0x02c8 }
            return
        L_0x02c8:
            r0 = move-exception
            goto L_0x032a
        L_0x02ca:
            r6 = r30
            if (r5 == 0) goto L_0x031d
            int r2 = r5.length()     // Catch:{ Exception -> 0x02c8 }
            if (r2 != 0) goto L_0x02d5
            goto L_0x031d
        L_0x02d5:
            java.lang.String r12 = "M_PUSH_SDK"
            java.lang.String r2 = "【点击处理】使用默认Intent路由"
            java.lang.String[] r13 = new java.lang.String[]{r2}     // Catch:{ Exception -> 0x02c8 }
            r15 = 4
            r16 = 0
            r14 = 0
            r11 = r0
            lg.a.C0299a.r(r11, r12, r13, r14, r15, r16)     // Catch:{ Exception -> 0x02c8 }
            android.content.Intent r0 = new android.content.Intent     // Catch:{ Exception -> 0x02c8 }
            java.lang.String r2 = "android.intent.action.VIEW"
            android.net.Uri r5 = android.net.Uri.parse(r5)     // Catch:{ Exception -> 0x02c8 }
            r0.<init>(r2, r5)     // Catch:{ Exception -> 0x02c8 }
            r2 = 268435456(0x10000000, float:2.524355E-29)
            r0.addFlags(r2)     // Catch:{ Exception -> 0x02c8 }
            java.util.Set r2 = r6.entrySet()     // Catch:{ Exception -> 0x02c8 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ Exception -> 0x02c8 }
        L_0x02fd:
            boolean r5 = r2.hasNext()     // Catch:{ Exception -> 0x02c8 }
            if (r5 == 0) goto L_0x0319
            java.lang.Object r5 = r2.next()     // Catch:{ Exception -> 0x02c8 }
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5     // Catch:{ Exception -> 0x02c8 }
            java.lang.Object r6 = r5.getKey()     // Catch:{ Exception -> 0x02c8 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x02c8 }
            java.lang.Object r5 = r5.getValue()     // Catch:{ Exception -> 0x02c8 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x02c8 }
            r0.putExtra(r6, r5)     // Catch:{ Exception -> 0x02c8 }
            goto L_0x02fd
        L_0x0319:
            r1.startActivity(r0)     // Catch:{ Exception -> 0x02c8 }
            goto L_0x034e
        L_0x031d:
            java.lang.String r12 = "M_PUSH_SDK"
            java.lang.String r13 = "【点击处理】跳转链接为空，跳过路由"
            r15 = 4
            r16 = 0
            r14 = 0
            r11 = r0
            lg.a.C0299a.f(r11, r12, r13, r14, r15, r16)     // Catch:{ Exception -> 0x02c8 }
            return
        L_0x032a:
            lg.a$a r5 = lg.a.f27369a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r6 = "【点击处理】路由跳转异常，消息ID："
            r2.append(r6)
            r2.append(r4)
            r2.append(r3)
            r2.append(r0)
            java.lang.String r7 = r2.toString()
            r9 = 4
            r10 = 0
            java.lang.String r6 = "M_PUSH_SDK"
            r8 = 0
            lg.a.C0299a.l(r5, r6, r7, r8, r9, r10)
            r0.printStackTrace()
        L_0x034e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mpush.core.activity.SdkPushClickActivity.c(android.content.Intent):void");
    }

    public final void a(Context context, int i11) {
        NotificationManager notificationManager;
        if (context != null) {
            Object systemService = context.getSystemService("notification");
            if (systemService instanceof NotificationManager) {
                notificationManager = (NotificationManager) systemService;
            } else {
                notificationManager = null;
            }
            if (notificationManager != null) {
                try {
                    notificationManager.cancel(i11);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        Intrinsics.g(intent, "getIntent(...)");
        c(intent);
        finish();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        o0.d(this.f56368a, (CancellationException) null, 1, (Object) null);
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent != null) {
            c(intent);
        }
        finish();
    }
}
