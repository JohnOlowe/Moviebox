package com.transsion.mpush.core.features;

import android.content.Context;
import com.transsion.mpush.api.IFcmMessageInterceptor;
import com.transsion.mpush.api.INotificationRenderer;
import com.transsion.mpush.api.IPushFeature;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.config.PushMsgSource;
import com.transsion.mpush.core.fcm.m;
import com.transsion.mpush.core.renderer.i;
import com.transsion.mpush.core.renderer.k;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;

/* compiled from: source */
public final class FcmPushFeature implements IPushFeature {

    /* renamed from: f  reason: collision with root package name */
    public static final a f56407f = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private Context f56408a;

    /* renamed from: b  reason: collision with root package name */
    private final n0 f56409b = o0.a(l2.b((t1) null, 1, (Object) null).plus(y0.b()));

    /* renamed from: c  reason: collision with root package name */
    private INotificationRenderer f56410c = new k();

    /* renamed from: d  reason: collision with root package name */
    private IFcmMessageInterceptor f56411d;

    /* renamed from: e  reason: collision with root package name */
    private Function0 f56412e;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r9v0 */
    /* JADX WARNING: type inference failed for: r9v1, types: [android.content.Context] */
    /* JADX WARNING: type inference failed for: r9v2 */
    /* JADX WARNING: type inference failed for: r9v5 */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0108 A[Catch:{ Exception -> 0x003e }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x010b A[Catch:{ Exception -> 0x003e }] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x010e A[Catch:{ Exception -> 0x003e }] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0135 A[Catch:{ Exception -> 0x003e }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(java.lang.String r19, java.lang.Object r20, kotlin.coroutines.Continuation r21) {
        /*
            r18 = this;
            r1 = r18
            r2 = r19
            r0 = r20
            r3 = r21
            boolean r4 = r3 instanceof com.transsion.mpush.core.features.FcmPushFeature$handleMessage$1
            if (r4 == 0) goto L_0x001b
            r4 = r3
            com.transsion.mpush.core.features.FcmPushFeature$handleMessage$1 r4 = (com.transsion.mpush.core.features.FcmPushFeature$handleMessage$1) r4
            int r5 = r4.label
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L_0x001b
            int r5 = r5 - r6
            r4.label = r5
            goto L_0x0020
        L_0x001b:
            com.transsion.mpush.core.features.FcmPushFeature$handleMessage$1 r4 = new com.transsion.mpush.core.features.FcmPushFeature$handleMessage$1
            r4.<init>(r1, r3)
        L_0x0020:
            java.lang.Object r3 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r6 = r4.label
            r7 = 0
            java.lang.String r8 = "context"
            r9 = 0
            r10 = 1
            if (r6 == 0) goto L_0x0049
            if (r6 != r10) goto L_0x0041
            java.lang.Object r0 = r4.L$1
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r2 = r4.L$0
            java.lang.String r2 = (java.lang.String) r2
            kotlin.ResultKt.b(r3)     // Catch:{ Exception -> 0x003e }
            goto L_0x0100
        L_0x003e:
            r0 = move-exception
            goto L_0x01f0
        L_0x0041:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0049:
            kotlin.ResultKt.b(r3)
            boolean r3 = r0 instanceof com.google.firebase.messaging.RemoteMessage     // Catch:{ Exception -> 0x003e }
            java.lang.String r6 = "null cannot be cast to non-null type kotlin.collections.Map<*, *>"
            if (r3 == 0) goto L_0x0066
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ Exception -> 0x003e }
            r11 = r0
            com.google.firebase.messaging.RemoteMessage r11 = (com.google.firebase.messaging.RemoteMessage) r11     // Catch:{ Exception -> 0x003e }
            java.util.Map r11 = r11.getData()     // Catch:{ Exception -> 0x003e }
            kotlin.jvm.internal.Intrinsics.f(r11, r6)     // Catch:{ Exception -> 0x003e }
            r3.<init>(r11)     // Catch:{ Exception -> 0x003e }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x003e }
            goto L_0x0083
        L_0x0066:
            boolean r3 = r0 instanceof java.util.Map     // Catch:{ Exception -> 0x003e }
            if (r3 == 0) goto L_0x007a
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ Exception -> 0x003e }
            kotlin.jvm.internal.Intrinsics.f(r0, r6)     // Catch:{ Exception -> 0x003e }
            r6 = r0
            java.util.Map r6 = (java.util.Map) r6     // Catch:{ Exception -> 0x003e }
            r3.<init>(r6)     // Catch:{ Exception -> 0x003e }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x003e }
            goto L_0x0083
        L_0x007a:
            boolean r3 = r0 instanceof java.lang.String     // Catch:{ Exception -> 0x003e }
            if (r3 == 0) goto L_0x0082
            r3 = r0
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x003e }
            goto L_0x0083
        L_0x0082:
            r3 = r9
        L_0x0083:
            if (r3 != 0) goto L_0x00b6
            lg.a$a r11 = lg.a.f27369a     // Catch:{ Exception -> 0x003e }
            java.lang.String r12 = "FcmPushFeature"
            if (r0 == 0) goto L_0x0093
            java.lang.Class r0 = r20.getClass()     // Catch:{ Exception -> 0x003e }
            java.lang.String r9 = r0.getSimpleName()     // Catch:{ Exception -> 0x003e }
        L_0x0093:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003e }
            r0.<init>()     // Catch:{ Exception -> 0x003e }
            java.lang.String r3 = "【FCM推送】消息解析失败，消息ID："
            r0.append(r3)     // Catch:{ Exception -> 0x003e }
            r0.append(r2)     // Catch:{ Exception -> 0x003e }
            java.lang.String r3 = "，消息类型不支持："
            r0.append(r3)     // Catch:{ Exception -> 0x003e }
            r0.append(r9)     // Catch:{ Exception -> 0x003e }
            java.lang.String r13 = r0.toString()     // Catch:{ Exception -> 0x003e }
            r15 = 4
            r16 = 0
            r14 = 0
            lg.a.C0299a.l(r11, r12, r13, r14, r15, r16)     // Catch:{ Exception -> 0x003e }
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ Exception -> 0x003e }
            return r0
        L_0x00b6:
            lg.a$a r11 = lg.a.f27369a     // Catch:{ Exception -> 0x003e }
            java.lang.String r12 = "FcmPushFeature"
            int r0 = r3.length()     // Catch:{ Exception -> 0x003e }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003e }
            r6.<init>()     // Catch:{ Exception -> 0x003e }
            java.lang.String r13 = "【FCM推送】消息解析成功，消息ID："
            r6.append(r13)     // Catch:{ Exception -> 0x003e }
            r6.append(r2)     // Catch:{ Exception -> 0x003e }
            java.lang.String r13 = "，Payload长度："
            r6.append(r13)     // Catch:{ Exception -> 0x003e }
            r6.append(r0)     // Catch:{ Exception -> 0x003e }
            java.lang.String r0 = r6.toString()     // Catch:{ Exception -> 0x003e }
            java.lang.String[] r13 = new java.lang.String[]{r0}     // Catch:{ Exception -> 0x003e }
            r15 = 4
            r16 = 0
            r14 = 0
            lg.a.C0299a.r(r11, r12, r13, r14, r15, r16)     // Catch:{ Exception -> 0x003e }
            com.transsion.mpush.api.IFcmMessageInterceptor r0 = r1.f56411d     // Catch:{ Exception -> 0x003e }
            if (r0 == 0) goto L_0x010c
            android.content.Context r6 = r1.f56408a     // Catch:{ Exception -> 0x003e }
            if (r6 != 0) goto L_0x00ee
            kotlin.jvm.internal.Intrinsics.z(r8)     // Catch:{ Exception -> 0x003e }
            r6 = r9
        L_0x00ee:
            r4.L$0 = r2     // Catch:{ Exception -> 0x003e }
            r4.L$1 = r3     // Catch:{ Exception -> 0x003e }
            r4.label = r10     // Catch:{ Exception -> 0x003e }
            java.lang.Object r0 = r0.intercept(r6, r3, r4)     // Catch:{ Exception -> 0x003e }
            if (r0 != r5) goto L_0x00fb
            return r5
        L_0x00fb:
            r17 = r3
            r3 = r0
            r0 = r17
        L_0x0100:
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ Exception -> 0x003e }
            boolean r3 = r3.booleanValue()     // Catch:{ Exception -> 0x003e }
            if (r3 != r10) goto L_0x010b
            r3 = r0
            r7 = r10
            goto L_0x010c
        L_0x010b:
            r3 = r0
        L_0x010c:
            if (r7 == 0) goto L_0x0135
            lg.a$a r10 = lg.a.f27369a     // Catch:{ Exception -> 0x003e }
            java.lang.String r11 = "FcmPushFeature"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003e }
            r0.<init>()     // Catch:{ Exception -> 0x003e }
            java.lang.String r3 = "【FCM推送】消息已被拦截器处理，消息ID："
            r0.append(r3)     // Catch:{ Exception -> 0x003e }
            r0.append(r2)     // Catch:{ Exception -> 0x003e }
            java.lang.String r3 = "，处理结束"
            r0.append(r3)     // Catch:{ Exception -> 0x003e }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x003e }
            java.lang.String[] r12 = new java.lang.String[]{r0}     // Catch:{ Exception -> 0x003e }
            r14 = 4
            r15 = 0
            r13 = 0
            lg.a.C0299a.r(r10, r11, r12, r13, r14, r15)     // Catch:{ Exception -> 0x003e }
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ Exception -> 0x003e }
            return r0
        L_0x0135:
            java.lang.Class<com.transsion.mpush.api.LocalPushMessage> r0 = com.transsion.mpush.api.LocalPushMessage.class
            java.lang.Object r0 = com.blankj.utilcode.util.o.d(r3, r0)     // Catch:{ Exception -> 0x003e }
            com.transsion.mpush.api.LocalPushMessage r0 = (com.transsion.mpush.api.LocalPushMessage) r0     // Catch:{ Exception -> 0x003e }
            if (r0 != 0) goto L_0x0162
            lg.a$a r10 = lg.a.f27369a     // Catch:{ Exception -> 0x003e }
            java.lang.String r11 = "FcmPushFeature"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003e }
            r0.<init>()     // Catch:{ Exception -> 0x003e }
            java.lang.String r3 = "【FCM推送】消息解析为LocalPushMessage失败，消息ID："
            r0.append(r3)     // Catch:{ Exception -> 0x003e }
            r0.append(r2)     // Catch:{ Exception -> 0x003e }
            java.lang.String r3 = "，消息终止"
            r0.append(r3)     // Catch:{ Exception -> 0x003e }
            java.lang.String r12 = r0.toString()     // Catch:{ Exception -> 0x003e }
            r14 = 4
            r15 = 0
            r13 = 0
            lg.a.C0299a.l(r10, r11, r12, r13, r14, r15)     // Catch:{ Exception -> 0x003e }
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ Exception -> 0x003e }
            return r0
        L_0x0162:
            com.transsion.push.PushManager r3 = com.transsion.push.PushManager.getInstance()     // Catch:{ Exception -> 0x003e }
            java.lang.Long r4 = kotlin.text.StringsKt.x(r2)     // Catch:{ Exception -> 0x003e }
            if (r4 == 0) goto L_0x0171
            long r4 = r4.longValue()     // Catch:{ Exception -> 0x003e }
            goto L_0x0173
        L_0x0171:
            r4 = 0
        L_0x0173:
            r3.trackArrive(r4)     // Catch:{ Exception -> 0x003e }
            r0.setMessageId(r2)     // Catch:{ Exception -> 0x003e }
            java.lang.String r3 = "fcm_push"
            r0.setSource(r3)     // Catch:{ Exception -> 0x003e }
            com.transsion.mpush.core.config.PushMsgType r3 = com.transsion.mpush.core.config.PushMsgType.ONLINE_JSON_PUSH     // Catch:{ Exception -> 0x003e }
            java.lang.String r3 = r3.getType()     // Catch:{ Exception -> 0x003e }
            r0.setType(r3)     // Catch:{ Exception -> 0x003e }
            com.transsion.mpush.core.utils.c r3 = com.transsion.mpush.core.utils.c.f56514a     // Catch:{ Exception -> 0x003e }
            java.lang.String r4 = r0.getDeeplink()     // Catch:{ Exception -> 0x003e }
            java.lang.String r5 = "msg_type"
            java.lang.String r3 = r3.e(r4, r5)     // Catch:{ Exception -> 0x003e }
            lg.a$a r4 = lg.a.f27369a     // Catch:{ Exception -> 0x003e }
            java.lang.String r11 = "FcmPushFeature"
            java.lang.String r5 = r0.getTitle()     // Catch:{ Exception -> 0x003e }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003e }
            r6.<init>()     // Catch:{ Exception -> 0x003e }
            java.lang.String r7 = "【FCM推送】识别为本地推送消息，消息ID："
            r6.append(r7)     // Catch:{ Exception -> 0x003e }
            r6.append(r2)     // Catch:{ Exception -> 0x003e }
            java.lang.String r7 = "，消息类型："
            r6.append(r7)     // Catch:{ Exception -> 0x003e }
            r6.append(r3)     // Catch:{ Exception -> 0x003e }
            java.lang.String r3 = "，标题："
            r6.append(r3)     // Catch:{ Exception -> 0x003e }
            r6.append(r5)     // Catch:{ Exception -> 0x003e }
            java.lang.String r12 = r6.toString()     // Catch:{ Exception -> 0x003e }
            r14 = 4
            r15 = 0
            r13 = 0
            r10 = r4
            lg.a.C0299a.l(r10, r11, r12, r13, r14, r15)     // Catch:{ Exception -> 0x003e }
            java.lang.String r11 = "FcmPushFeature"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003e }
            r3.<init>()     // Catch:{ Exception -> 0x003e }
            java.lang.String r5 = "【FCM推送】开始展示通知，消息ID："
            r3.append(r5)     // Catch:{ Exception -> 0x003e }
            r3.append(r2)     // Catch:{ Exception -> 0x003e }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x003e }
            java.lang.String[] r12 = new java.lang.String[]{r3}     // Catch:{ Exception -> 0x003e }
            r14 = 4
            r15 = 0
            r13 = 0
            r10 = r4
            lg.a.C0299a.r(r10, r11, r12, r13, r14, r15)     // Catch:{ Exception -> 0x003e }
            com.transsion.mpush.api.INotificationRenderer r3 = r1.f56410c     // Catch:{ Exception -> 0x003e }
            android.content.Context r4 = r1.f56408a     // Catch:{ Exception -> 0x003e }
            if (r4 != 0) goto L_0x01eb
            kotlin.jvm.internal.Intrinsics.z(r8)     // Catch:{ Exception -> 0x003e }
            goto L_0x01ec
        L_0x01eb:
            r9 = r4
        L_0x01ec:
            r3.show(r9, r0)     // Catch:{ Exception -> 0x003e }
            goto L_0x0216
        L_0x01f0:
            lg.a$a r3 = lg.a.f27369a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "【FCM推送】消息处理异常，消息ID："
            r4.append(r5)
            r4.append(r2)
            java.lang.String r2 = "，异常："
            r4.append(r2)
            r4.append(r0)
            java.lang.String r5 = r4.toString()
            r7 = 4
            r8 = 0
            java.lang.String r4 = "FcmPushFeature"
            r6 = 0
            lg.a.C0299a.l(r3, r4, r5, r6, r7, r8)
            r0.printStackTrace()
        L_0x0216:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mpush.core.features.FcmPushFeature.c(java.lang.String, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void e() {
        i iVar;
        Object obj;
        INotificationRenderer iNotificationRenderer = this.f56410c;
        Context context = null;
        if (iNotificationRenderer instanceof i) {
            iVar = (i) iNotificationRenderer;
        } else {
            iVar = null;
        }
        if (iVar != null) {
            try {
                Result.Companion companion = Result.Companion;
                Context context2 = this.f56408a;
                if (context2 == null) {
                    Intrinsics.z("context");
                } else {
                    context = context2;
                }
                iVar.l(context);
                obj = Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            Throwable r02 = Result.m4exceptionOrNullimpl(obj);
            if (r02 != null) {
                a.C0299a.l(lg.a.f27369a, "FcmPushFeature", "【FCM推送】预创建通知渠道失败：" + r02, false, 4, (Object) null);
            }
        }
    }

    public final Function0 b() {
        return this.f56412e;
    }

    public final void d(IFcmMessageInterceptor iFcmMessageInterceptor) {
        Intrinsics.h(iFcmMessageInterceptor, "interceptor");
        this.f56411d = iFcmMessageInterceptor;
    }

    public void destroy() {
        o0.d(this.f56409b, (CancellationException) null, 1, (Object) null);
    }

    public void init(Context context) {
        Intrinsics.h(context, "context");
        this.f56408a = context;
        e();
    }

    public void onMessageReceive(String str, Object obj) {
        Intrinsics.h(str, "msgId");
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.l(aVar, "FcmPushFeature", "【FCM推送】收到FCM消息，消息ID：" + str + "，开始处理", false, 4, (Object) null);
        t1 unused = k.d(this.f56409b, (CoroutineContext) null, (CoroutineStart) null, new FcmPushFeature$onMessageReceive$1(this, str, obj, (Continuation<? super FcmPushFeature$onMessageReceive$1>) null), 3, (Object) null);
    }

    public void onTrigger(int i11) {
        if (i11 == 3) {
            a.C0299a.r(lg.a.f27369a, "FcmPushFeature", new String[]{"【FCM推送】NETWORK_CONNECTED，执行 token 校验上报"}, false, 4, (Object) null);
            m.f56400a.h();
        }
    }

    public boolean refreshMessage(Object obj) {
        Intrinsics.h(obj, "message");
        if (!(obj instanceof LocalPushMessage)) {
            return false;
        }
        LocalPushMessage localPushMessage = (LocalPushMessage) obj;
        if (!Intrinsics.c(localPushMessage.getSource(), PushMsgSource.SOURCE_FCM_PUSH)) {
            return false;
        }
        INotificationRenderer iNotificationRenderer = this.f56410c;
        Context context = this.f56408a;
        if (context == null) {
            Intrinsics.z("context");
            context = null;
        }
        iNotificationRenderer.show(context, localPushMessage);
        return true;
    }
}
