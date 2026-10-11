package com.transsion.mpush.core.features;

import android.content.Context;
import android.graphics.Bitmap;
import com.blankj.utilcode.util.NetworkUtils;
import com.transsion.mpush.api.INotificationRenderer;
import com.transsion.mpush.api.IPushFeature;
import com.transsion.mpush.api.IPushImageLoader;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.config.PushConfig;
import com.transsion.mpush.core.interceptor.LocalFrequencyController;
import com.transsion.mpush.core.net.PushNetworkApi;
import com.transsion.mpush.core.renderer.i;
import com.transsion.mpush.core.renderer.s;
import com.transsion.mpush.core.utils.PushPreference;
import com.transsion.mpush.core.utils.b;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import zg.c;

/* compiled from: source */
public final class LocalPushFeature implements IPushFeature {

    /* renamed from: g  reason: collision with root package name */
    public static final a f56413g = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private Context f56414a;

    /* renamed from: b  reason: collision with root package name */
    private final n0 f56415b = o0.a(l2.b((t1) null, 1, (Object) null).plus(y0.b()));

    /* renamed from: c  reason: collision with root package name */
    private INotificationRenderer f56416c = new s();

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f56417d = LazyKt.b(new a());

    /* renamed from: e  reason: collision with root package name */
    private volatile List f56418e;

    /* renamed from: f  reason: collision with root package name */
    private volatile boolean f56419f = true;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements IPushImageLoader.Callback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f56420a;

        b(String str) {
            this.f56420a = str;
        }

        public void onFailed(Exception exc) {
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f56420a;
            a.C0299a.f(aVar, "M_PUSH_SDK", "【本地推送】图片预加载失败：" + str, false, 4, (Object) null);
        }

        public void onSuccess(Bitmap bitmap) {
            Intrinsics.h(bitmap, "bitmap");
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f56420a;
            a.C0299a.f(aVar, "M_PUSH_SDK", "【本地推送】图片预加载成功：" + str, false, 4, (Object) null);
        }
    }

    private final PushNetworkApi e() {
        return (PushNetworkApi) this.f56417d.getValue();
    }

    private final boolean f() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m1constructorimpl(Boolean.valueOf(NetworkUtils.n()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m7isFailureimpl(obj)) {
            obj = null;
        }
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00be A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00c6  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(int r14, kotlin.coroutines.Continuation r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof com.transsion.mpush.core.features.LocalPushFeature$loadPresetData$1
            if (r0 == 0) goto L_0x0013
            r0 = r15
            com.transsion.mpush.core.features.LocalPushFeature$loadPresetData$1 r0 = (com.transsion.mpush.core.features.LocalPushFeature$loadPresetData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.mpush.core.features.LocalPushFeature$loadPresetData$1 r0 = new com.transsion.mpush.core.features.LocalPushFeature$loadPresetData$1
            r0.<init>(r13, r15)
        L_0x0018:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            java.lang.String r3 = "context"
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L_0x004e
            if (r2 == r5) goto L_0x003e
            if (r2 != r4) goto L_0x0036
            int r14 = r0.I$0
            java.lang.Object r0 = r0.L$0
            java.util.List r0 = (java.util.List) r0
            kotlin.ResultKt.b(r15)
            goto L_0x00c0
        L_0x0036:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L_0x003e:
            int r14 = r0.I$0
            java.lang.Object r2 = r0.L$1
            mn.a r2 = (mn.a) r2
            java.lang.Object r5 = r0.L$0
            java.util.List r5 = (java.util.List) r5
            kotlin.ResultKt.b(r15)
            r15 = r2
            r2 = r5
            goto L_0x00b0
        L_0x004e:
            kotlin.ResultKt.b(r15)
            ln.a r15 = ln.a.f62636a
            com.transsion.mpush.core.config.PushSdkConfig r15 = r15.i()
            java.lang.String r15 = r15.getPresetAssetPath()
            int r2 = r15.length()
            if (r2 != 0) goto L_0x0070
            lg.a$a r7 = lg.a.f27369a
            r11 = 4
            r12 = 0
            java.lang.String r8 = "M_PUSH_SDK"
            java.lang.String r9 = "【本地推送】未设置预置数据路径，跳过预置数据加载"
            r10 = 0
            lg.a.C0299a.f(r7, r8, r9, r10, r11, r12)
            kotlin.Unit r14 = kotlin.Unit.f74408a
            return r14
        L_0x0070:
            java.util.List r2 = r13.f56418e
            if (r2 != 0) goto L_0x007a
            java.util.List r2 = r13.j(r15)
            r13.f56418e = r2
        L_0x007a:
            boolean r15 = r2.isEmpty()
            if (r15 == 0) goto L_0x008f
            lg.a$a r7 = lg.a.f27369a
            r11 = 4
            r12 = 0
            java.lang.String r8 = "M_PUSH_SDK"
            java.lang.String r9 = "【本地推送】预置数据为空，跳过展示"
            r10 = 0
            lg.a.C0299a.f(r7, r8, r9, r10, r11, r12)
            kotlin.Unit r14 = kotlin.Unit.f74408a
            return r14
        L_0x008f:
            com.transsion.mpush.core.db.PushDatabase$b r15 = com.transsion.mpush.core.db.PushDatabase.f56369p
            android.content.Context r7 = r13.f56414a
            if (r7 != 0) goto L_0x0099
            kotlin.jvm.internal.Intrinsics.z(r3)
            r7 = r6
        L_0x0099:
            com.transsion.mpush.core.db.PushDatabase r15 = r15.b(r7)
            mn.a r15 = r15.j0()
            r0.L$0 = r2
            r0.L$1 = r15
            r0.I$0 = r14
            r0.label = r5
            java.lang.Object r5 = r15.a(r0)
            if (r5 != r1) goto L_0x00b0
            return r1
        L_0x00b0:
            r0.L$0 = r2
            r0.L$1 = r6
            r0.I$0 = r14
            r0.label = r4
            java.lang.Object r15 = r15.b(r2, r0)
            if (r15 != r1) goto L_0x00bf
            return r1
        L_0x00bf:
            r0 = r2
        L_0x00c0:
            com.transsion.mpush.core.utils.PushPreference r15 = com.transsion.mpush.core.utils.PushPreference.f56497a
            android.content.Context r1 = r13.f56414a
            if (r1 != 0) goto L_0x00ca
            kotlin.jvm.internal.Intrinsics.z(r3)
            goto L_0x00cb
        L_0x00ca:
            r6 = r1
        L_0x00cb:
            long r1 = java.lang.System.currentTimeMillis()
            r15.x(r6, r1)
            lg.a$a r7 = lg.a.f27369a
            int r15 = r0.size()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "【本地推送】使用预置数据，共 "
            r1.append(r2)
            r1.append(r15)
            java.lang.String r15 = " 条"
            r1.append(r15)
            java.lang.String r15 = r1.toString()
            java.lang.String[] r9 = new java.lang.String[]{r15}
            r11 = 4
            r12 = 0
            java.lang.String r8 = "M_PUSH_SDK"
            r10 = 0
            lg.a.C0299a.r(r7, r8, r9, r10, r11, r12)
            r13.l(r0, r14)
            kotlin.Unit r14 = kotlin.Unit.f74408a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mpush.core.features.LocalPushFeature.g(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void h(PushConfig pushConfig) {
        String str;
        String str2;
        String str3 = null;
        if (pushConfig == null) {
            PushPreference pushPreference = PushPreference.f56497a;
            Context context = this.f56414a;
            if (context == null) {
                Intrinsics.z("context");
                context = null;
            }
            pushConfig = pushPreference.a(context);
        }
        a.C0299a aVar = lg.a.f27369a;
        if (pushConfig != null) {
            str = pushConfig.getStartTime();
        } else {
            str = null;
        }
        if (pushConfig != null) {
            str2 = pushConfig.getEndTime();
        } else {
            str2 = null;
        }
        if (pushConfig != null) {
            str3 = pushConfig.getPushGap();
        }
        a.C0299a.r(aVar, "M_PUSH_SDK", new String[]{"【本地推送】网络拉取成功，当前配置时间：startTime=" + str + "，endTime=" + str2 + "，pushGap=" + str3}, false, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final PushNetworkApi i() {
        return (PushNetworkApi) c.f2522e.a().h(PushNetworkApi.class);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00be, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:?, code lost:
        kotlin.io.CloseableKt.a(r0, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00c2, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.util.List j(java.lang.String r11) {
        /*
            r10 = this;
            android.content.Context r0 = r10.f56414a     // Catch:{ Exception -> 0x000c }
            java.lang.String r1 = "context"
            r2 = 0
            if (r0 != 0) goto L_0x000f
            kotlin.jvm.internal.Intrinsics.z(r1)     // Catch:{ Exception -> 0x000c }
            r0 = r2
            goto L_0x000f
        L_0x000c:
            r0 = move-exception
            goto L_0x00c3
        L_0x000f:
            android.content.res.AssetManager r0 = r0.getAssets()     // Catch:{ Exception -> 0x000c }
            java.io.InputStream r0 = r0.open(r11)     // Catch:{ Exception -> 0x000c }
            java.lang.String r3 = "open(...)"
            kotlin.jvm.internal.Intrinsics.g(r0, r3)     // Catch:{ Exception -> 0x000c }
            java.nio.charset.Charset r3 = kotlin.text.Charsets.f74831b     // Catch:{ Exception -> 0x000c }
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch:{ Exception -> 0x000c }
            r4.<init>(r0, r3)     // Catch:{ Exception -> 0x000c }
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch:{ Exception -> 0x000c }
            r3 = 8192(0x2000, float:1.148E-41)
            r0.<init>(r4, r3)     // Catch:{ Exception -> 0x000c }
            java.lang.String r3 = kotlin.io.TextStreamsKt.e(r0)     // Catch:{ all -> 0x00bc }
            kotlin.io.CloseableKt.a(r0, r2)     // Catch:{ Exception -> 0x000c }
            com.transsion.mpush.core.features.LocalPushFeature$parsePresetFromAsset$type$1 r0 = new com.transsion.mpush.core.features.LocalPushFeature$parsePresetFromAsset$type$1     // Catch:{ Exception -> 0x000c }
            r0.<init>()     // Catch:{ Exception -> 0x000c }
            java.lang.reflect.Type r0 = r0.getType()     // Catch:{ Exception -> 0x000c }
            com.google.gson.Gson r4 = new com.google.gson.Gson     // Catch:{ Exception -> 0x000c }
            r4.<init>()     // Catch:{ Exception -> 0x000c }
            java.lang.Object r0 = r4.fromJson((java.lang.String) r3, (java.lang.reflect.Type) r0)     // Catch:{ Exception -> 0x000c }
            com.transsion.mpush.core.net.SdkPullMsgResp r0 = (com.transsion.mpush.core.net.SdkPullMsgResp) r0     // Catch:{ Exception -> 0x000c }
            if (r0 != 0) goto L_0x004c
            java.util.List r11 = kotlin.collections.CollectionsKt.l()     // Catch:{ Exception -> 0x000c }
            return r11
        L_0x004c:
            java.util.List r3 = r0.getItems()     // Catch:{ Exception -> 0x000c }
            com.transsion.mpush.core.utils.PushPreference r4 = com.transsion.mpush.core.utils.PushPreference.f56497a     // Catch:{ Exception -> 0x000c }
            android.content.Context r5 = r10.f56414a     // Catch:{ Exception -> 0x000c }
            if (r5 != 0) goto L_0x005a
            kotlin.jvm.internal.Intrinsics.z(r1)     // Catch:{ Exception -> 0x000c }
            r5 = r2
        L_0x005a:
            com.transsion.mpush.core.config.PushConfig r5 = r4.a(r5)     // Catch:{ Exception -> 0x000c }
            if (r5 == 0) goto L_0x0072
            com.transsion.mpush.core.config.PushConfig r0 = r0.getConfig()     // Catch:{ Exception -> 0x000c }
            if (r0 == 0) goto L_0x0072
            android.content.Context r5 = r10.f56414a     // Catch:{ Exception -> 0x000c }
            if (r5 != 0) goto L_0x006e
            kotlin.jvm.internal.Intrinsics.z(r1)     // Catch:{ Exception -> 0x000c }
            goto L_0x006f
        L_0x006e:
            r2 = r5
        L_0x006f:
            r4.o(r2, r0)     // Catch:{ Exception -> 0x000c }
        L_0x0072:
            com.transsion.mpush.core.interceptor.LocalFrequencyController r0 = com.transsion.mpush.core.interceptor.LocalFrequencyController.f56431a     // Catch:{ Exception -> 0x000c }
            if (r3 != 0) goto L_0x007a
            java.util.List r3 = kotlin.collections.CollectionsKt.l()     // Catch:{ Exception -> 0x000c }
        L_0x007a:
            java.util.List r0 = r0.j(r3)     // Catch:{ Exception -> 0x000c }
            long r1 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x000c }
            r3 = r0
            java.lang.Iterable r3 = (java.lang.Iterable) r3     // Catch:{ Exception -> 0x000c }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ Exception -> 0x000c }
            r4 = 0
            r5 = r4
        L_0x008b:
            boolean r6 = r3.hasNext()     // Catch:{ Exception -> 0x000c }
            if (r6 == 0) goto L_0x00ed
            java.lang.Object r6 = r3.next()     // Catch:{ Exception -> 0x000c }
            int r7 = r5 + 1
            if (r5 >= 0) goto L_0x009c
            kotlin.collections.CollectionsKt.u()     // Catch:{ Exception -> 0x000c }
        L_0x009c:
            com.transsion.mpush.api.LocalPushMessage r6 = (com.transsion.mpush.api.LocalPushMessage) r6     // Catch:{ Exception -> 0x000c }
            r8 = 1
            r6.setBuiltIn(r8)     // Catch:{ Exception -> 0x000c }
            com.transsion.mpush.core.config.PushMsgType r8 = com.transsion.mpush.core.config.PushMsgType.LOCAL_PUSH     // Catch:{ Exception -> 0x000c }
            java.lang.String r8 = r8.getType()     // Catch:{ Exception -> 0x000c }
            r6.setType(r8)     // Catch:{ Exception -> 0x000c }
            long r8 = (long) r5     // Catch:{ Exception -> 0x000c }
            long r8 = r1 - r8
            r6.setReceiveTime(r8)     // Catch:{ Exception -> 0x000c }
            int r5 = r6.getMsgStatus()     // Catch:{ Exception -> 0x000c }
            if (r5 != 0) goto L_0x00ba
            r6.setMsgStatus(r4)     // Catch:{ Exception -> 0x000c }
        L_0x00ba:
            r5 = r7
            goto L_0x008b
        L_0x00bc:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x00be }
        L_0x00be:
            r2 = move-exception
            kotlin.io.CloseableKt.a(r0, r1)     // Catch:{ Exception -> 0x000c }
            throw r2     // Catch:{ Exception -> 0x000c }
        L_0x00c3:
            lg.a$a r1 = lg.a.f27369a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "【本地推送】解析预置数据异常，路径："
            r2.append(r3)
            r2.append(r11)
            java.lang.String r11 = "，异常："
            r2.append(r11)
            r2.append(r0)
            java.lang.String r3 = r2.toString()
            r5 = 4
            r6 = 0
            java.lang.String r2 = "M_PUSH_SDK"
            r4 = 0
            lg.a.C0299a.l(r1, r2, r3, r4, r5, r6)
            r0.printStackTrace()
            java.util.List r0 = kotlin.collections.CollectionsKt.l()
        L_0x00ed:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mpush.core.features.LocalPushFeature.j(java.lang.String):java.util.List");
    }

    private final void k(List list) {
        String str;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LocalPushMessage localPushMessage = (LocalPushMessage) it.next();
            if (!localPushMessage.getBuiltIn() && (str = (String) CollectionsKt.k0(localPushMessage.getImageArray())) != null) {
                IPushImageLoader f11 = ln.a.f62636a.f();
                Context context = this.f56414a;
                if (context == null) {
                    Intrinsics.z("context");
                    context = null;
                }
                f11.loadImage(context, str, (Integer) null, new b(str));
            }
        }
    }

    private final void l(List list, int i11) {
        LocalFrequencyController localFrequencyController = LocalFrequencyController.f56431a;
        Context context = this.f56414a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.z("context");
            context = null;
        }
        LocalPushMessage h11 = localFrequencyController.h(context, list);
        if (h11 != null) {
            Context context3 = this.f56414a;
            if (context3 == null) {
                Intrinsics.z("context");
            } else {
                context2 = context3;
            }
            if (localFrequencyController.i(context2, h11, i11)) {
                p(h11);
            }
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00fc  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0141  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0145  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0179 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m(int r18, kotlin.coroutines.Continuation r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            boolean r3 = r2 instanceof com.transsion.mpush.core.features.LocalPushFeature$processTrigger$1
            if (r3 == 0) goto L_0x0019
            r3 = r2
            com.transsion.mpush.core.features.LocalPushFeature$processTrigger$1 r3 = (com.transsion.mpush.core.features.LocalPushFeature$processTrigger$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.label = r4
            goto L_0x001e
        L_0x0019:
            com.transsion.mpush.core.features.LocalPushFeature$processTrigger$1 r3 = new com.transsion.mpush.core.features.LocalPushFeature$processTrigger$1
            r3.<init>(r0, r2)
        L_0x001e:
            java.lang.Object r2 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r5 = r3.label
            r6 = 2
            r7 = 0
            java.lang.String r8 = "context"
            r9 = 3
            r10 = 1
            if (r5 == 0) goto L_0x004c
            if (r5 == r10) goto L_0x0046
            if (r5 == r6) goto L_0x0041
            if (r5 != r9) goto L_0x0039
            kotlin.ResultKt.b(r2)
            goto L_0x0128
        L_0x0039:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0041:
            kotlin.ResultKt.b(r2)
            goto L_0x017a
        L_0x0046:
            int r1 = r3.I$0
            kotlin.ResultKt.b(r2)
            goto L_0x008c
        L_0x004c:
            kotlin.ResultKt.b(r2)
            lg.a$a r11 = lg.a.f27369a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r5 = "【本地推送】开始处理触发，触发源："
            r2.append(r5)
            r2.append(r1)
            java.lang.String r2 = r2.toString()
            java.lang.String[] r13 = new java.lang.String[]{r2}
            r15 = 4
            r16 = 0
            java.lang.String r12 = "M_PUSH_SDK"
            r14 = 0
            lg.a.C0299a.r(r11, r12, r13, r14, r15, r16)
            com.transsion.mpush.core.db.PushDatabase$b r2 = com.transsion.mpush.core.db.PushDatabase.f56369p
            android.content.Context r5 = r0.f56414a
            if (r5 != 0) goto L_0x0079
            kotlin.jvm.internal.Intrinsics.z(r8)
            r5 = r7
        L_0x0079:
            com.transsion.mpush.core.db.PushDatabase r2 = r2.b(r5)
            mn.a r2 = r2.j0()
            r3.I$0 = r1
            r3.label = r10
            java.lang.Object r2 = r2.d(r3)
            if (r2 != r4) goto L_0x008c
            return r4
        L_0x008c:
            java.util.List r2 = (java.util.List) r2
            lg.a$a r5 = lg.a.f27369a
            int r11 = r2.size()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = "【本地推送】从本地数据库查询到 "
            r12.append(r13)
            r12.append(r11)
            java.lang.String r11 = " 条消息"
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            java.lang.String[] r13 = new java.lang.String[]{r11}
            r15 = 4
            r16 = 0
            java.lang.String r12 = "M_PUSH_SDK"
            r14 = 0
            r11 = r5
            lg.a.C0299a.r(r11, r12, r13, r14, r15, r16)
            r11 = r2
            java.util.Collection r11 = (java.util.Collection) r11
            boolean r11 = r11.isEmpty()
            if (r11 != 0) goto L_0x00c5
            r0.l(r2, r1)
            goto L_0x00d1
        L_0x00c5:
            r15 = 4
            r16 = 0
            java.lang.String r12 = "M_PUSH_SDK"
            java.lang.String r13 = "【本地推送】本地数据库无消息，准备网络拉取"
            r14 = 0
            r11 = r5
            lg.a.C0299a.f(r11, r12, r13, r14, r15, r16)
        L_0x00d1:
            if (r1 == 0) goto L_0x00f6
            if (r1 == r10) goto L_0x00f6
            if (r1 == r9) goto L_0x00f6
            r10 = 4
            if (r1 == r10) goto L_0x00f6
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "【本地推送】触发源不需要网络拉取，触发源："
            r2.append(r3)
            r2.append(r1)
            java.lang.String r13 = r2.toString()
            r15 = 4
            r16 = 0
            java.lang.String r12 = "M_PUSH_SDK"
            r14 = 0
            r11 = r5
            lg.a.C0299a.f(r11, r12, r13, r14, r15, r16)
            goto L_0x0134
        L_0x00f6:
            boolean r10 = r2.isEmpty()
            if (r10 != 0) goto L_0x0137
            com.transsion.mpush.core.utils.PushPreference r10 = com.transsion.mpush.core.utils.PushPreference.f56497a
            android.content.Context r11 = r0.f56414a
            if (r11 != 0) goto L_0x0106
            kotlin.jvm.internal.Intrinsics.z(r8)
            r11 = r7
        L_0x0106:
            boolean r10 = r10.n(r11)
            if (r10 != 0) goto L_0x010d
            goto L_0x0137
        L_0x010d:
            java.lang.Object r2 = kotlin.collections.CollectionsKt.i0(r2)
            com.transsion.mpush.api.LocalPushMessage r2 = (com.transsion.mpush.api.LocalPushMessage) r2
            boolean r2 = r2.getBuiltIn()
            if (r2 == 0) goto L_0x0134
            boolean r2 = r17.f()
            if (r2 == 0) goto L_0x0134
            r3.label = r9
            java.lang.Object r1 = r0.n(r1, r3)
            if (r1 != r4) goto L_0x0128
            return r4
        L_0x0128:
            lg.a$a r5 = lg.a.f27369a
            r9 = 4
            r10 = 0
            java.lang.String r6 = "M_PUSH_SDK"
            java.lang.String r7 = "【本地推送】预置数据，网络已经恢复，重新获取数据"
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
        L_0x0134:
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        L_0x0137:
            int r2 = r2.size()
            com.transsion.mpush.core.utils.PushPreference r9 = com.transsion.mpush.core.utils.PushPreference.f56497a
            android.content.Context r10 = r0.f56414a
            if (r10 != 0) goto L_0x0145
            kotlin.jvm.internal.Intrinsics.z(r8)
            goto L_0x0146
        L_0x0145:
            r7 = r10
        L_0x0146:
            boolean r7 = r9.n(r7)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "【本地推送】触发网络拉取，本地消息数："
            r8.append(r9)
            r8.append(r2)
            java.lang.String r2 = "，今日已拉取："
            r8.append(r2)
            r8.append(r7)
            java.lang.String r2 = r8.toString()
            java.lang.String[] r13 = new java.lang.String[]{r2}
            r15 = 4
            r16 = 0
            java.lang.String r12 = "M_PUSH_SDK"
            r14 = 0
            r11 = r5
            lg.a.C0299a.r(r11, r12, r13, r14, r15, r16)
            r3.label = r6
            java.lang.Object r1 = r0.n(r1, r3)
            if (r1 != r4) goto L_0x017a
            return r4
        L_0x017a:
            kotlin.Unit r1 = kotlin.Unit.f74408a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mpush.core.features.LocalPushFeature.m(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00f4 A[Catch:{ Exception -> 0x003f }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01f8 A[Catch:{ Exception -> 0x003f }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01f9 A[Catch:{ Exception -> 0x003f }] */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x021d A[Catch:{ Exception -> 0x003f }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object n(int r21, kotlin.coroutines.Continuation r22) {
        /*
            r20 = this;
            r1 = r20
            r0 = r21
            r2 = r22
            boolean r3 = r2 instanceof com.transsion.mpush.core.features.LocalPushFeature$pullFromNetwork$1
            if (r3 == 0) goto L_0x0019
            r3 = r2
            com.transsion.mpush.core.features.LocalPushFeature$pullFromNetwork$1 r3 = (com.transsion.mpush.core.features.LocalPushFeature$pullFromNetwork$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.label = r4
            goto L_0x001e
        L_0x0019:
            com.transsion.mpush.core.features.LocalPushFeature$pullFromNetwork$1 r3 = new com.transsion.mpush.core.features.LocalPushFeature$pullFromNetwork$1
            r3.<init>(r1, r2)
        L_0x001e:
            java.lang.Object r2 = r3.result
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r4 = r3.label
            r11 = 4
            r12 = 3
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L_0x0064
            if (r4 == r6) goto L_0x0060
            if (r4 == r5) goto L_0x005a
            if (r4 == r12) goto L_0x004a
            if (r4 != r11) goto L_0x0042
            int r0 = r3.I$0
            java.lang.Object r3 = r3.L$0
            java.util.List r3 = (java.util.List) r3
            kotlin.ResultKt.b(r2)     // Catch:{ Exception -> 0x003f }
            goto L_0x01fa
        L_0x003f:
            r0 = move-exception
            goto L_0x0248
        L_0x0042:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x004a:
            int r0 = r3.I$0
            java.lang.Object r4 = r3.L$1
            mn.a r4 = (mn.a) r4
            java.lang.Object r5 = r3.L$0
            java.util.List r5 = (java.util.List) r5
            kotlin.ResultKt.b(r2)     // Catch:{ Exception -> 0x003f }
            r2 = r5
            goto L_0x01e9
        L_0x005a:
            int r0 = r3.I$0
            kotlin.ResultKt.b(r2)     // Catch:{ Exception -> 0x003f }
            goto L_0x00c2
        L_0x0060:
            kotlin.ResultKt.b(r2)
            goto L_0x00a1
        L_0x0064:
            kotlin.ResultKt.b(r2)
            lg.a$a r2 = lg.a.f27369a
            r18 = 4
            r19 = 0
            java.lang.String r15 = "M_PUSH_SDK"
            java.lang.String r16 = "【本地推送】开始网络拉取消息"
            r17 = 0
            r14 = r2
            lg.a.C0299a.l(r14, r15, r16, r17, r18, r19)
            boolean r4 = r20.o()
            if (r4 == 0) goto L_0x0080
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x0080:
            boolean r4 = r20.f()
            if (r4 != 0) goto L_0x00a4
            java.lang.String r4 = "【本地推送】当前无网络，尝试使用预置数据"
            java.lang.String[] r16 = new java.lang.String[]{r4}
            r18 = 4
            r19 = 0
            java.lang.String r15 = "M_PUSH_SDK"
            r17 = 0
            r14 = r2
            lg.a.C0299a.r(r14, r15, r16, r17, r18, r19)
            r3.label = r6
            java.lang.Object r0 = r1.g(r0, r3)
            if (r0 != r10) goto L_0x00a1
            return r10
        L_0x00a1:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x00a4:
            com.transsion.mpush.core.net.PushNetworkApi r4 = r20.e()     // Catch:{ Exception -> 0x003f }
            ln.a r2 = ln.a.f62636a     // Catch:{ Exception -> 0x003f }
            com.transsion.mpush.core.config.PushSdkConfig r2 = r2.i()     // Catch:{ Exception -> 0x003f }
            java.lang.String r2 = r2.getApiPathPrefix()     // Catch:{ Exception -> 0x003f }
            r3.I$0 = r0     // Catch:{ Exception -> 0x003f }
            r3.label = r5     // Catch:{ Exception -> 0x003f }
            r6 = 0
            r8 = 2
            r9 = 0
            r5 = r2
            r7 = r3
            java.lang.Object r2 = com.transsion.mpush.core.net.PushNetworkApi.DefaultImpls.getLocalNotifications$default(r4, r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x003f }
            if (r2 != r10) goto L_0x00c2
            return r10
        L_0x00c2:
            com.transsion.mpush.core.net.SdkBaseDto r2 = (com.transsion.mpush.core.net.SdkBaseDto) r2     // Catch:{ Exception -> 0x003f }
            lg.a$a r14 = lg.a.f27369a     // Catch:{ Exception -> 0x003f }
            java.lang.String r5 = "M_PUSH_SDK"
            java.lang.String r4 = r2.getCode()     // Catch:{ Exception -> 0x003f }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003f }
            r6.<init>()     // Catch:{ Exception -> 0x003f }
            java.lang.String r7 = "【本地推送】网络请求响应，响应码："
            r6.append(r7)     // Catch:{ Exception -> 0x003f }
            r6.append(r4)     // Catch:{ Exception -> 0x003f }
            java.lang.String r4 = r6.toString()     // Catch:{ Exception -> 0x003f }
            java.lang.String[] r6 = new java.lang.String[]{r4}     // Catch:{ Exception -> 0x003f }
            r8 = 4
            r9 = 0
            r7 = 0
            r4 = r14
            lg.a.C0299a.r(r4, r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x003f }
            java.lang.String r4 = r2.getCode()     // Catch:{ Exception -> 0x003f }
            java.lang.String r5 = "0"
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r4, r5)     // Catch:{ Exception -> 0x003f }
            if (r4 == 0) goto L_0x021d
            java.lang.Object r4 = r2.getData()     // Catch:{ Exception -> 0x003f }
            com.transsion.mpush.core.net.SdkPullMsgResp r4 = (com.transsion.mpush.core.net.SdkPullMsgResp) r4     // Catch:{ Exception -> 0x003f }
            if (r4 == 0) goto L_0x0101
            com.transsion.mpush.core.config.PushConfig r4 = r4.getConfig()     // Catch:{ Exception -> 0x003f }
            goto L_0x0102
        L_0x0101:
            r4 = 0
        L_0x0102:
            java.lang.String r15 = "context"
            if (r4 == 0) goto L_0x0113
            com.transsion.mpush.core.utils.PushPreference r5 = com.transsion.mpush.core.utils.PushPreference.f56497a     // Catch:{ Exception -> 0x003f }
            android.content.Context r6 = r1.f56414a     // Catch:{ Exception -> 0x003f }
            if (r6 != 0) goto L_0x0110
            kotlin.jvm.internal.Intrinsics.z(r15)     // Catch:{ Exception -> 0x003f }
            r6 = 0
        L_0x0110:
            r5.o(r6, r4)     // Catch:{ Exception -> 0x003f }
        L_0x0113:
            r1.h(r4)     // Catch:{ Exception -> 0x003f }
            com.transsion.mpush.core.utils.PushPreference r4 = com.transsion.mpush.core.utils.PushPreference.f56497a     // Catch:{ Exception -> 0x003f }
            android.content.Context r5 = r1.f56414a     // Catch:{ Exception -> 0x003f }
            if (r5 != 0) goto L_0x0120
            kotlin.jvm.internal.Intrinsics.z(r15)     // Catch:{ Exception -> 0x003f }
            r5 = 0
        L_0x0120:
            java.lang.Object r6 = r2.getData()     // Catch:{ Exception -> 0x003f }
            com.transsion.mpush.core.net.SdkPullMsgResp r6 = (com.transsion.mpush.core.net.SdkPullMsgResp) r6     // Catch:{ Exception -> 0x003f }
            if (r6 == 0) goto L_0x012d
            java.util.List r6 = r6.getSeekingItems()     // Catch:{ Exception -> 0x003f }
            goto L_0x012e
        L_0x012d:
            r6 = 0
        L_0x012e:
            r4.s(r5, r6)     // Catch:{ Exception -> 0x003f }
            java.lang.Object r2 = r2.getData()     // Catch:{ Exception -> 0x003f }
            com.transsion.mpush.core.net.SdkPullMsgResp r2 = (com.transsion.mpush.core.net.SdkPullMsgResp) r2     // Catch:{ Exception -> 0x003f }
            if (r2 == 0) goto L_0x013e
            java.util.List r2 = r2.getItems()     // Catch:{ Exception -> 0x003f }
            goto L_0x013f
        L_0x013e:
            r2 = 0
        L_0x013f:
            android.content.Context r5 = r1.f56414a     // Catch:{ Exception -> 0x003f }
            if (r5 != 0) goto L_0x0147
            kotlin.jvm.internal.Intrinsics.z(r15)     // Catch:{ Exception -> 0x003f }
            r5 = 0
        L_0x0147:
            long r6 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x003f }
            r4.x(r5, r6)     // Catch:{ Exception -> 0x003f }
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4     // Catch:{ Exception -> 0x003f }
            if (r4 == 0) goto L_0x0211
            boolean r4 = r4.isEmpty()     // Catch:{ Exception -> 0x003f }
            if (r4 == 0) goto L_0x015b
            goto L_0x0211
        L_0x015b:
            java.lang.String r5 = "M_PUSH_SDK"
            int r4 = r2.size()     // Catch:{ Exception -> 0x003f }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003f }
            r6.<init>()     // Catch:{ Exception -> 0x003f }
            java.lang.String r7 = "【本地推送】网络拉取成功，获取 "
            r6.append(r7)     // Catch:{ Exception -> 0x003f }
            r6.append(r4)     // Catch:{ Exception -> 0x003f }
            java.lang.String r4 = " 条消息"
            r6.append(r4)     // Catch:{ Exception -> 0x003f }
            java.lang.String r6 = r6.toString()     // Catch:{ Exception -> 0x003f }
            r8 = 4
            r9 = 0
            r7 = 0
            r4 = r14
            lg.a.C0299a.l(r4, r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x003f }
            com.transsion.mpush.core.interceptor.LocalFrequencyController r4 = com.transsion.mpush.core.interceptor.LocalFrequencyController.f56431a     // Catch:{ Exception -> 0x003f }
            java.util.List r2 = r4.j(r2)     // Catch:{ Exception -> 0x003f }
            long r4 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x003f }
            r6 = r2
            java.lang.Iterable r6 = (java.lang.Iterable) r6     // Catch:{ Exception -> 0x003f }
            java.util.Iterator r6 = r6.iterator()     // Catch:{ Exception -> 0x003f }
            r7 = 0
            r8 = r7
        L_0x0191:
            boolean r9 = r6.hasNext()     // Catch:{ Exception -> 0x003f }
            if (r9 == 0) goto L_0x01c8
            java.lang.Object r9 = r6.next()     // Catch:{ Exception -> 0x003f }
            int r14 = r8 + 1
            if (r8 >= 0) goto L_0x01a2
            kotlin.collections.CollectionsKt.u()     // Catch:{ Exception -> 0x003f }
        L_0x01a2:
            com.transsion.mpush.api.LocalPushMessage r9 = (com.transsion.mpush.api.LocalPushMessage) r9     // Catch:{ Exception -> 0x003f }
            r21 = r14
            long r13 = (long) r8     // Catch:{ Exception -> 0x003f }
            long r13 = r4 - r13
            r9.setReceiveTime(r13)     // Catch:{ Exception -> 0x003f }
            r9.setMsgStatus(r7)     // Catch:{ Exception -> 0x003f }
            com.transsion.mpush.core.config.PushMsgType r8 = com.transsion.mpush.core.config.PushMsgType.LOCAL_PUSH     // Catch:{ Exception -> 0x003f }
            java.lang.String r8 = r8.getType()     // Catch:{ Exception -> 0x003f }
            r9.setType(r8)     // Catch:{ Exception -> 0x003f }
            ln.b r8 = ln.b.f62645a     // Catch:{ Exception -> 0x003f }
            android.content.Context r13 = r1.f56414a     // Catch:{ Exception -> 0x003f }
            if (r13 != 0) goto L_0x01c2
            kotlin.jvm.internal.Intrinsics.z(r15)     // Catch:{ Exception -> 0x003f }
            r13 = 0
        L_0x01c2:
            r8.j(r13, r9)     // Catch:{ Exception -> 0x003f }
            r8 = r21
            goto L_0x0191
        L_0x01c8:
            com.transsion.mpush.core.db.PushDatabase$b r4 = com.transsion.mpush.core.db.PushDatabase.f56369p     // Catch:{ Exception -> 0x003f }
            android.content.Context r5 = r1.f56414a     // Catch:{ Exception -> 0x003f }
            if (r5 != 0) goto L_0x01d2
            kotlin.jvm.internal.Intrinsics.z(r15)     // Catch:{ Exception -> 0x003f }
            r5 = 0
        L_0x01d2:
            com.transsion.mpush.core.db.PushDatabase r4 = r4.b(r5)     // Catch:{ Exception -> 0x003f }
            mn.a r4 = r4.j0()     // Catch:{ Exception -> 0x003f }
            r3.L$0 = r2     // Catch:{ Exception -> 0x003f }
            r3.L$1 = r4     // Catch:{ Exception -> 0x003f }
            r3.I$0 = r0     // Catch:{ Exception -> 0x003f }
            r3.label = r12     // Catch:{ Exception -> 0x003f }
            java.lang.Object r5 = r4.a(r3)     // Catch:{ Exception -> 0x003f }
            if (r5 != r10) goto L_0x01e9
            return r10
        L_0x01e9:
            r3.L$0 = r2     // Catch:{ Exception -> 0x003f }
            r5 = 0
            r3.L$1 = r5     // Catch:{ Exception -> 0x003f }
            r3.I$0 = r0     // Catch:{ Exception -> 0x003f }
            r3.label = r11     // Catch:{ Exception -> 0x003f }
            java.lang.Object r3 = r4.b(r2, r3)     // Catch:{ Exception -> 0x003f }
            if (r3 != r10) goto L_0x01f9
            return r10
        L_0x01f9:
            r3 = r2
        L_0x01fa:
            lg.a$a r4 = lg.a.f27369a     // Catch:{ Exception -> 0x003f }
            java.lang.String r5 = "M_PUSH_SDK"
            java.lang.String r2 = "【本地推送】消息已保存到数据库，开始处理"
            java.lang.String[] r6 = new java.lang.String[]{r2}     // Catch:{ Exception -> 0x003f }
            r8 = 4
            r9 = 0
            r7 = 0
            lg.a.C0299a.r(r4, r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x003f }
            r1.l(r3, r0)     // Catch:{ Exception -> 0x003f }
            r1.k(r3)     // Catch:{ Exception -> 0x003f }
            goto L_0x0266
        L_0x0211:
            java.lang.String r5 = "M_PUSH_SDK"
            java.lang.String r6 = "【本地推送】网络拉取成功，但消息列表为空"
            r8 = 4
            r9 = 0
            r7 = 0
            r4 = r14
            lg.a.C0299a.f(r4, r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x003f }
            goto L_0x0266
        L_0x021d:
            java.lang.String r5 = "M_PUSH_SDK"
            java.lang.String r0 = r2.getCode()     // Catch:{ Exception -> 0x003f }
            java.lang.String r2 = r2.getMsg()     // Catch:{ Exception -> 0x003f }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003f }
            r3.<init>()     // Catch:{ Exception -> 0x003f }
            java.lang.String r4 = "【本地推送】网络拉取失败，响应码："
            r3.append(r4)     // Catch:{ Exception -> 0x003f }
            r3.append(r0)     // Catch:{ Exception -> 0x003f }
            java.lang.String r0 = "，错误信息："
            r3.append(r0)     // Catch:{ Exception -> 0x003f }
            r3.append(r2)     // Catch:{ Exception -> 0x003f }
            java.lang.String r6 = r3.toString()     // Catch:{ Exception -> 0x003f }
            r8 = 4
            r9 = 0
            r7 = 0
            r4 = r14
            lg.a.C0299a.l(r4, r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x003f }
            goto L_0x0266
        L_0x0248:
            lg.a$a r2 = lg.a.f27369a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "【本地推送】网络拉取异常："
            r3.append(r4)
            r3.append(r0)
            java.lang.String r4 = r3.toString()
            r6 = 4
            r7 = 0
            java.lang.String r3 = "M_PUSH_SDK"
            r5 = 0
            lg.a.C0299a.l(r2, r3, r4, r5, r6, r7)
            r0.printStackTrace()
        L_0x0266:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mpush.core.features.LocalPushFeature.n(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final boolean o() {
        Context context;
        com.transsion.mpush.core.utils.b bVar = com.transsion.mpush.core.utils.b.f56498a;
        Context context2 = this.f56414a;
        String str = null;
        if (context2 == null) {
            Intrinsics.z("context");
            context = null;
        } else {
            context = context2;
        }
        PushPreference pushPreference = PushPreference.f56497a;
        Context context3 = this.f56414a;
        if (context3 == null) {
            Intrinsics.z("context");
            context3 = null;
        }
        PushConfig a11 = pushPreference.a(context3);
        if (a11 != null) {
            str = a11.getStartTime();
        }
        b.d d11 = bVar.d(context, str, 480, 60, 30);
        if (d11.d()) {
            return false;
        }
        a.C0299a.f(lg.a.f27369a, "M_PUSH_SDK", "【本地推送】未到达请求时间，跳过网络拉取，当前：" + bVar.g(d11.b()) + "，散列偏移：" + d11.c() + "s（窗口：-3600s~+1800s），实际请求时间：" + bVar.g(d11.a()) + "，seed来源：" + bVar.u(d11.e()), false, 4, (Object) null);
        return true;
    }

    private final void p(LocalPushMessage localPushMessage) {
        if (!this.f56419f) {
            a.C0299a aVar = lg.a.f27369a;
            String messageId = localPushMessage.getMessageId();
            a.C0299a.r(aVar, "M_PUSH_SDK", new String[]{"【本地推送】发送处理开关关闭，跳过展示，msgId=" + messageId}, false, 4, (Object) null);
            return;
        }
        INotificationRenderer iNotificationRenderer = this.f56416c;
        Context context = this.f56414a;
        if (context == null) {
            Intrinsics.z("context");
            context = null;
        }
        iNotificationRenderer.show(context, localPushMessage);
    }

    private final void q() {
        i iVar;
        Object obj;
        INotificationRenderer iNotificationRenderer = this.f56416c;
        Context context = null;
        if (iNotificationRenderer instanceof i) {
            iVar = (i) iNotificationRenderer;
        } else {
            iVar = null;
        }
        if (iVar != null) {
            try {
                Result.Companion companion = Result.Companion;
                Context context2 = this.f56414a;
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
                a.C0299a.l(lg.a.f27369a, "M_PUSH_SDK", "【本地推送】预创建通知渠道失败：" + r02, false, 4, (Object) null);
            }
        }
    }

    public void destroy() {
        o0.d(this.f56415b, (CancellationException) null, 1, (Object) null);
    }

    public void init(Context context) {
        Intrinsics.h(context, "context");
        this.f56414a = context;
        q();
    }

    public void onMessageReceive(String str, Object obj) {
        IPushFeature.DefaultImpls.onMessageReceive(this, str, obj);
    }

    public void onTrigger(int i11) {
        if (!this.f56419f) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.r(aVar, "M_PUSH_SDK", new String[]{"【本地推送】发送处理开关关闭，忽略触发，触发源：" + i11}, false, 4, (Object) null);
            return;
        }
        a.C0299a aVar2 = lg.a.f27369a;
        a.C0299a.l(aVar2, "M_PUSH_SDK", "【本地推送】收到触发事件，触发源：" + i11 + "，开始处理", false, 4, (Object) null);
        t1 unused = k.d(this.f56415b, (CoroutineContext) null, (CoroutineStart) null, new LocalPushFeature$onTrigger$1(this, i11, (Continuation<? super LocalPushFeature$onTrigger$1>) null), 3, (Object) null);
    }

    public boolean refreshMessage(Object obj) {
        Intrinsics.h(obj, "message");
        if (!this.f56419f) {
            a.C0299a.f(lg.a.f27369a, "M_PUSH_SDK", "【本地推送】发送处理开关关闭，忽略刷新消息", false, 4, (Object) null);
            return false;
        }
        if (obj instanceof LocalPushMessage) {
            LocalPushMessage localPushMessage = (LocalPushMessage) obj;
            if (!Intrinsics.c(localPushMessage.getSource(), "2")) {
                p(localPushMessage);
                return true;
            }
        }
        return false;
    }
}
