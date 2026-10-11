package com.transsion.push.feature.tpush;

import com.therouter.TheRouter;
import com.transsion.mpush.api.IFcmMessageInterceptor;
import com.transsion.push.feature.sport.SportsNotificationRenderer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import zg.c;

/* compiled from: source */
public final class FcmPushInterceptor implements IFcmMessageInterceptor {

    /* renamed from: c  reason: collision with root package name */
    public static final a f59719c = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f59720a = LazyKt.b(new a());

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f59721b = LazyKt.b(new b());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final com.transsion.push.feature.sport.a d() {
        return (com.transsion.push.feature.sport.a) this.f59721b.getValue();
    }

    private final SportsNotificationRenderer e() {
        return (SportsNotificationRenderer) this.f59720a.getValue();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v4, resolved type: com.transsion.mpush.api.LocalPushMessage} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x007f A[Catch:{ Exception -> 0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x008d A[Catch:{ Exception -> 0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object f(android.content.Context r9, com.transsion.mpush.api.LocalPushMessage r10, kotlin.coroutines.Continuation r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.transsion.push.feature.tpush.FcmPushInterceptor$handleSportsMessage$1
            if (r0 == 0) goto L_0x0014
            r0 = r11
            com.transsion.push.feature.tpush.FcmPushInterceptor$handleSportsMessage$1 r0 = (com.transsion.push.feature.tpush.FcmPushInterceptor$handleSportsMessage$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.label = r1
        L_0x0012:
            r4 = r0
            goto L_0x001a
        L_0x0014:
            com.transsion.push.feature.tpush.FcmPushInterceptor$handleSportsMessage$1 r0 = new com.transsion.push.feature.tpush.FcmPushInterceptor$handleSportsMessage$1
            r0.<init>(r8, r11)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r11 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r4.label
            r7 = 0
            r2 = 1
            if (r1 == 0) goto L_0x003f
            if (r1 != r2) goto L_0x0037
            java.lang.Object r9 = r4.L$1
            r10 = r9
            com.transsion.mpush.api.LocalPushMessage r10 = (com.transsion.mpush.api.LocalPushMessage) r10
            java.lang.Object r9 = r4.L$0
            android.content.Context r9 = (android.content.Context) r9
            kotlin.ResultKt.b(r11)     // Catch:{ Exception -> 0x0035 }
            goto L_0x006b
        L_0x0035:
            r11 = move-exception
            goto L_0x0095
        L_0x0037:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x003f:
            kotlin.ResultKt.b(r11)
            com.transsion.mpush.core.utils.c r11 = com.transsion.mpush.core.utils.c.f56514a
            java.lang.String r1 = r10.getDeeplink()
            java.lang.String r3 = "id"
            java.lang.String r3 = r11.e(r1, r3)
            if (r3 == 0) goto L_0x00a2
            int r11 = r3.length()
            if (r11 != 0) goto L_0x0057
            goto L_0x00a2
        L_0x0057:
            com.transsion.push.feature.sport.a r1 = r8.d()     // Catch:{ Exception -> 0x0035 }
            r4.L$0 = r9     // Catch:{ Exception -> 0x0035 }
            r4.L$1 = r10     // Catch:{ Exception -> 0x0035 }
            r4.label = r2     // Catch:{ Exception -> 0x0035 }
            r2 = 0
            r5 = 1
            r6 = 0
            java.lang.Object r11 = com.transsion.push.feature.sport.a.C0698a.a(r1, r2, r3, r4, r5, r6)     // Catch:{ Exception -> 0x0035 }
            if (r11 != r0) goto L_0x006b
            return r0
        L_0x006b:
            com.tn.lib.net.bean.BaseDto r11 = (com.tn.lib.net.bean.BaseDto) r11     // Catch:{ Exception -> 0x0035 }
            java.lang.String r0 = r11.getCode()     // Catch:{ Exception -> 0x0035 }
            java.lang.String r1 = "0"
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r1)     // Catch:{ Exception -> 0x0035 }
            if (r0 == 0) goto L_0x008d
            java.lang.Object r0 = r11.getData()     // Catch:{ Exception -> 0x0035 }
            if (r0 == 0) goto L_0x008d
            com.transsion.push.feature.sport.SportsNotificationRenderer r0 = r8.e()     // Catch:{ Exception -> 0x0035 }
            java.lang.Object r11 = r11.getData()     // Catch:{ Exception -> 0x0035 }
            com.transsion.push.feature.sport.ServerMatchListItemData r11 = (com.transsion.push.feature.sport.ServerMatchListItemData) r11     // Catch:{ Exception -> 0x0035 }
            r0.J(r9, r10, r11)     // Catch:{ Exception -> 0x0035 }
            goto L_0x009f
        L_0x008d:
            com.transsion.push.feature.sport.SportsNotificationRenderer r11 = r8.e()     // Catch:{ Exception -> 0x0035 }
            r11.J(r9, r10, r7)     // Catch:{ Exception -> 0x0035 }
            goto L_0x009f
        L_0x0095:
            r11.printStackTrace()
            com.transsion.push.feature.sport.SportsNotificationRenderer r11 = r8.e()
            r11.J(r9, r10, r7)
        L_0x009f:
            kotlin.Unit r9 = kotlin.Unit.f74408a
            return r9
        L_0x00a2:
            kotlin.Unit r9 = kotlin.Unit.f74408a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.push.feature.tpush.FcmPushInterceptor.f(android.content.Context, com.transsion.mpush.api.LocalPushMessage, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public static final com.transsion.push.feature.sport.a g() {
        return (com.transsion.push.feature.sport.a) c.f2522e.a().h(com.transsion.push.feature.sport.a.class);
    }

    /* access modifiers changed from: private */
    public static final SportsNotificationRenderer j() {
        return new SportsNotificationRenderer();
    }

    public final void h() {
        IRefreshConfig iRefreshConfig = (IRefreshConfig) TheRouter.d(IRefreshConfig.class, new Object[0]);
        if (iRefreshConfig != null) {
            iRefreshConfig.a();
        }
    }

    public final void i(boolean z10) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new FcmPushInterceptor$onLogRetrieve$1(z10, (Continuation<? super FcmPushInterceptor$onLogRetrieve$1>) null), 3, (Object) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object intercept(android.content.Context r12, java.lang.String r13, kotlin.coroutines.Continuation r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof com.transsion.push.feature.tpush.FcmPushInterceptor$intercept$1
            if (r0 == 0) goto L_0x0013
            r0 = r14
            com.transsion.push.feature.tpush.FcmPushInterceptor$intercept$1 r0 = (com.transsion.push.feature.tpush.FcmPushInterceptor$intercept$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.push.feature.tpush.FcmPushInterceptor$intercept$1 r0 = new com.transsion.push.feature.tpush.FcmPushInterceptor$intercept$1
            r0.<init>(r11, r14)
        L_0x0018:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0032
            if (r2 != r3) goto L_0x002a
            kotlin.ResultKt.b(r14)
            goto L_0x010f
        L_0x002a:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x0032:
            kotlin.ResultKt.b(r14)
            java.lang.String r14 = "clientLogsRetrieve"
            r2 = 0
            r4 = 2
            r5 = 0
            boolean r6 = kotlin.text.StringsKt.c0(r13, r14, r2, r4, r5)
            if (r6 == 0) goto L_0x0081
            kotlin.Result$Companion r12 = kotlin.Result.Companion     // Catch:{ all -> 0x0050 }
            org.json.JSONObject r12 = new org.json.JSONObject     // Catch:{ all -> 0x0050 }
            r12.<init>(r13)     // Catch:{ all -> 0x0050 }
            java.lang.String r12 = r12.optString(r14)     // Catch:{ all -> 0x0050 }
            java.lang.Object r12 = kotlin.Result.m1constructorimpl(r12)     // Catch:{ all -> 0x0050 }
            goto L_0x005b
        L_0x0050:
            r12 = move-exception
            kotlin.Result$Companion r13 = kotlin.Result.Companion
            java.lang.Object r12 = kotlin.ResultKt.a(r12)
            java.lang.Object r12 = kotlin.Result.m1constructorimpl(r12)
        L_0x005b:
            boolean r13 = kotlin.Result.m7isFailureimpl(r12)
            if (r13 == 0) goto L_0x0062
            r12 = r5
        L_0x0062:
            java.lang.String r12 = (java.lang.String) r12
            if (r12 == 0) goto L_0x0071
            java.util.Locale r13 = java.util.Locale.ROOT
            java.lang.String r5 = r12.toLowerCase(r13)
            java.lang.String r12 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.g(r5, r12)
        L_0x0071:
            java.lang.String r12 = "true"
            boolean r12 = kotlin.jvm.internal.Intrinsics.c(r5, r12)
            if (r12 == 0) goto L_0x007c
            r11.i(r3)
        L_0x007c:
            java.lang.Boolean r12 = kotlin.coroutines.jvm.internal.Boxing.a(r3)
            return r12
        L_0x0081:
            java.lang.String r14 = "configRefreshPush"
            boolean r14 = kotlin.text.StringsKt.c0(r13, r14, r2, r4, r5)
            if (r14 == 0) goto L_0x0091
            r11.h()
            java.lang.Boolean r12 = kotlin.coroutines.jvm.internal.Boxing.a(r3)
            return r12
        L_0x0091:
            java.lang.Class<com.transsion.mpush.api.LocalPushMessage> r14 = com.transsion.mpush.api.LocalPushMessage.class
            java.lang.Object r13 = com.blankj.utilcode.util.o.d(r13, r14)
            com.transsion.mpush.api.LocalPushMessage r13 = (com.transsion.mpush.api.LocalPushMessage) r13
            if (r13 != 0) goto L_0x00a0
            java.lang.Boolean r12 = kotlin.coroutines.jvm.internal.Boxing.a(r2)
            return r12
        L_0x00a0:
            com.transsion.mpush.core.utils.c r14 = com.transsion.mpush.core.utils.c.f56514a
            java.lang.String r4 = r13.getDeeplink()
            java.lang.String r5 = "msg_type"
            java.lang.String r4 = r14.e(r4, r5)
            java.lang.String r5 = "SportsLiveEventRemind"
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r4, r5)
            if (r4 == 0) goto L_0x0114
            lg.a$a r5 = lg.a.f27369a
            java.lang.String r2 = r13.getDeeplink()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = "接收到SportsLiveEventRemind的通知，deeplink:"
            r4.append(r6)
            r4.append(r2)
            java.lang.String r7 = r4.toString()
            r9 = 4
            r10 = 0
            java.lang.String r6 = "FcmPushInterceptor"
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            java.lang.String r2 = r13.getDeeplink()
            java.lang.String r4 = "msgId"
            java.lang.String r14 = r14.e(r2, r4)
            if (r14 != 0) goto L_0x00e1
            java.lang.String r14 = ""
        L_0x00e1:
            r13.setMessageId(r14)
            java.lang.String r2 = "fcm_push"
            r13.setSource(r2)
            com.transsion.mpush.core.config.PushMsgType r2 = com.transsion.mpush.core.config.PushMsgType.ONLINE_JSON_PUSH
            java.lang.String r2 = r2.getType()
            r13.setType(r2)
            com.transsion.push.PushManager r2 = com.transsion.push.PushManager.getInstance()
            java.lang.Long r14 = kotlin.text.StringsKt.x(r14)
            if (r14 == 0) goto L_0x0101
            long r4 = r14.longValue()
            goto L_0x0103
        L_0x0101:
            r4 = 0
        L_0x0103:
            r2.trackArrive(r4)
            r0.label = r3
            java.lang.Object r12 = r11.f(r12, r13, r0)
            if (r12 != r1) goto L_0x010f
            return r1
        L_0x010f:
            java.lang.Boolean r12 = kotlin.coroutines.jvm.internal.Boxing.a(r3)
            return r12
        L_0x0114:
            java.lang.Boolean r12 = kotlin.coroutines.jvm.internal.Boxing.a(r2)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.push.feature.tpush.FcmPushInterceptor.intercept(android.content.Context, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
