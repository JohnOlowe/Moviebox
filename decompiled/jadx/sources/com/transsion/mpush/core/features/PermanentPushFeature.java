package com.transsion.mpush.core.features;

import android.content.Context;
import com.transsion.mpush.api.IPushFeature;
import com.transsion.mpush.api.PermanentPushMessage;
import com.transsion.mpush.core.config.PermanentConfig;
import com.transsion.mpush.core.db.PushDatabase;
import com.transsion.mpush.core.net.PushNetworkApi;
import com.transsion.mpush.core.renderer.v;
import com.transsion.mpush.core.utils.PushPreference;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import zg.c;

/* compiled from: source */
public final class PermanentPushFeature implements IPushFeature {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f56421a = "PUSH_SHOW";
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public Context f56422b;

    /* renamed from: c  reason: collision with root package name */
    private final n0 f56423c = o0.a(l2.b((t1) null, 1, (Object) null).plus(y0.b()));

    /* renamed from: d  reason: collision with root package name */
    private v f56424d = new v();

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f56425e = LazyKt.b(new b());
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public CopyOnWriteArrayList f56426f = new CopyOnWriteArrayList();

    /* renamed from: g  reason: collision with root package name */
    private PermanentConfig f56427g;

    /* renamed from: h  reason: collision with root package name */
    private String f56428h = "1";
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public final int f56429i = 10;

    /* renamed from: j  reason: collision with root package name */
    private t1 f56430j;

    private final void i(PermanentConfig permanentConfig) {
        long interval = ((long) (permanentConfig.getInterval() * 60)) * 1000;
        PushPreference pushPreference = PushPreference.f56497a;
        Context context = this.f56422b;
        if (context == null) {
            Intrinsics.z("context");
            context = null;
        }
        if (System.currentTimeMillis() - pushPreference.d(context) >= interval) {
            t1 t1Var = this.f56430j;
            if (t1Var != null) {
                t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
            }
            this.f56430j = k.d(this.f56423c, (CoroutineContext) null, (CoroutineStart) null, new PermanentPushFeature$checkRequest$1(this, (Continuation<? super PermanentPushFeature$checkRequest$1>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x017f A[Catch:{ Exception -> 0x0037 }] */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x026a A[Catch:{ Exception -> 0x0037 }] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0286 A[Catch:{ Exception -> 0x0037 }] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x028b A[Catch:{ Exception -> 0x0037 }] */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x02a0 A[Catch:{ Exception -> 0x0037 }] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x02a1 A[Catch:{ Exception -> 0x0037 }] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x02aa A[Catch:{ Exception -> 0x0037 }] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x02b7 A[Catch:{ Exception -> 0x0037 }] */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x02bb A[Catch:{ Exception -> 0x0037 }] */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x02c7 A[Catch:{ Exception -> 0x0037 }] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object k(kotlin.coroutines.Continuation r25) {
        /*
            r24 = this;
            r1 = r24
            r0 = r25
            boolean r2 = r0 instanceof com.transsion.mpush.core.features.PermanentPushFeature$fetchPushData$1
            if (r2 == 0) goto L_0x0018
            r2 = r0
            com.transsion.mpush.core.features.PermanentPushFeature$fetchPushData$1 r2 = (com.transsion.mpush.core.features.PermanentPushFeature$fetchPushData$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0018
            int r3 = r3 - r4
            r2.label = r3
        L_0x0016:
            r8 = r2
            goto L_0x001e
        L_0x0018:
            com.transsion.mpush.core.features.PermanentPushFeature$fetchPushData$1 r2 = new com.transsion.mpush.core.features.PermanentPushFeature$fetchPushData$1
            r2.<init>(r1, r0)
            goto L_0x0016
        L_0x001e:
            java.lang.Object r0 = r8.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r3 = r8.label
            java.lang.String r11 = "1"
            r12 = 1
            java.lang.String r13 = "context"
            r14 = 0
            if (r3 == 0) goto L_0x0042
            if (r3 != r12) goto L_0x003a
            boolean r2 = r8.Z$0
            kotlin.ResultKt.b(r0)     // Catch:{ Exception -> 0x0037 }
            goto L_0x014d
        L_0x0037:
            r0 = move-exception
            goto L_0x02e6
        L_0x003a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0042:
            kotlin.ResultKt.b(r0)
            com.transsion.mpush.core.utils.PushPreference r0 = com.transsion.mpush.core.utils.PushPreference.f56497a
            android.content.Context r3 = r1.f56422b
            if (r3 != 0) goto L_0x004f
            kotlin.jvm.internal.Intrinsics.z(r13)
            r3 = r14
        L_0x004f:
            boolean r0 = r0.m(r3)
            java.lang.String r3 = r1.f56428h
            if (r3 == 0) goto L_0x0060
            int r3 = r3.length()
            if (r3 != 0) goto L_0x005e
            goto L_0x0060
        L_0x005e:
            if (r0 != 0) goto L_0x0062
        L_0x0060:
            r1.f56428h = r11
        L_0x0062:
            com.transsion.mpush.core.utils.b r0 = com.transsion.mpush.core.utils.b.f56498a
            android.content.Context r3 = r1.f56422b
            if (r3 != 0) goto L_0x006e
            kotlin.jvm.internal.Intrinsics.z(r13)
            r16 = r14
            goto L_0x0070
        L_0x006e:
            r16 = r3
        L_0x0070:
            com.transsion.mpush.core.config.PermanentConfig r3 = r1.f56427g
            if (r3 == 0) goto L_0x007b
            java.lang.String r3 = r3.getStartTime()
            r17 = r3
            goto L_0x007d
        L_0x007b:
            r17 = r14
        L_0x007d:
            r22 = 32
            r23 = 0
            r18 = 480(0x1e0, float:6.73E-43)
            r19 = 60
            r20 = 0
            r21 = 0
            r15 = r0
            com.transsion.mpush.core.utils.b$c r3 = com.transsion.mpush.core.utils.b.c(r15, r16, r17, r18, r19, r20, r21, r22, r23)
            boolean r4 = r3.e()
            if (r4 != 0) goto L_0x00fb
            lg.a$a r15 = lg.a.f27369a
            java.lang.String r2 = r1.f56421a
            int r4 = r3.c()
            java.lang.String r4 = r0.f(r4)
            int r5 = r3.a()
            java.lang.String r5 = r0.f(r5)
            int r6 = r3.d()
            int r7 = r3.b()
            java.lang.String r7 = r0.f(r7)
            int r3 = r3.f()
            java.lang.String r0 = r0.u(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r8 = "【常驻推送】未到达请求时间，跳过网络拉取，当前："
            r3.append(r8)
            r3.append(r4)
            java.lang.String r4 = "，基准时间："
            r3.append(r4)
            r3.append(r5)
            java.lang.String r4 = "，散列偏移："
            r3.append(r4)
            r3.append(r6)
            java.lang.String r4 = "min，实际请求时间："
            r3.append(r4)
            r3.append(r7)
            java.lang.String r4 = "，seed来源："
            r3.append(r4)
            r3.append(r0)
            java.lang.String r17 = r3.toString()
            r19 = 4
            r20 = 0
            r18 = 0
            r16 = r2
            lg.a.C0299a.f(r15, r16, r17, r18, r19, r20)
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x00fb:
            java.lang.String r0 = r1.f56428h
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r11)
            lg.a$a r15 = lg.a.f27369a
            java.lang.String r3 = r1.f56421a
            java.lang.String r4 = r1.f56428h
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "【常驻推送】开始网络拉取数据，页码："
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = "，首页请求："
            r5.append(r4)
            r5.append(r0)
            java.lang.String r17 = r5.toString()
            r19 = 4
            r20 = 0
            r18 = 0
            r16 = r3
            lg.a.C0299a.l(r15, r16, r17, r18, r19, r20)
            com.transsion.mpush.core.net.PushNetworkApi r3 = r24.l()     // Catch:{ Exception -> 0x0037 }
            ln.a r4 = ln.a.f62636a     // Catch:{ Exception -> 0x0037 }
            com.transsion.mpush.core.config.PushSdkConfig r4 = r4.i()     // Catch:{ Exception -> 0x0037 }
            java.lang.String r4 = r4.getApiPathPrefix()     // Catch:{ Exception -> 0x0037 }
            java.lang.String r6 = r1.f56428h     // Catch:{ Exception -> 0x0037 }
            r8.Z$0 = r0     // Catch:{ Exception -> 0x0037 }
            r8.label = r12     // Catch:{ Exception -> 0x0037 }
            r5 = 0
            r7 = 0
            r9 = 10
            r10 = 0
            java.lang.Object r3 = com.transsion.mpush.core.net.PushNetworkApi.DefaultImpls.getPermanentPushData$default(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch:{ Exception -> 0x0037 }
            if (r3 != r2) goto L_0x014b
            return r2
        L_0x014b:
            r2 = r0
            r0 = r3
        L_0x014d:
            com.transsion.mpush.core.net.SdkBaseDto r0 = (com.transsion.mpush.core.net.SdkBaseDto) r0     // Catch:{ Exception -> 0x0037 }
            lg.a$a r9 = lg.a.f27369a     // Catch:{ Exception -> 0x0037 }
            java.lang.String r4 = r1.f56421a     // Catch:{ Exception -> 0x0037 }
            java.lang.String r3 = r0.getCode()     // Catch:{ Exception -> 0x0037 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0037 }
            r5.<init>()     // Catch:{ Exception -> 0x0037 }
            java.lang.String r6 = "【常驻推送】网络请求响应，响应码："
            r5.append(r6)     // Catch:{ Exception -> 0x0037 }
            r5.append(r3)     // Catch:{ Exception -> 0x0037 }
            java.lang.String r3 = r5.toString()     // Catch:{ Exception -> 0x0037 }
            java.lang.String[] r5 = new java.lang.String[]{r3}     // Catch:{ Exception -> 0x0037 }
            r7 = 4
            r8 = 0
            r6 = 0
            r3 = r9
            lg.a.C0299a.r(r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x0037 }
            java.lang.String r3 = r0.getCode()     // Catch:{ Exception -> 0x0037 }
            java.lang.String r4 = "0"
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r3, r4)     // Catch:{ Exception -> 0x0037 }
            if (r3 == 0) goto L_0x02c7
            java.lang.Object r0 = r0.getData()     // Catch:{ Exception -> 0x0037 }
            com.transsion.mpush.core.net.SdkPermanentMsgResp r0 = (com.transsion.mpush.core.net.SdkPermanentMsgResp) r0     // Catch:{ Exception -> 0x0037 }
            if (r0 == 0) goto L_0x0309
            java.util.List r10 = r0.getItems()     // Catch:{ Exception -> 0x0037 }
            r3 = r10
            java.util.Collection r3 = (java.util.Collection) r3     // Catch:{ Exception -> 0x0037 }
            if (r3 == 0) goto L_0x0259
            boolean r3 = r3.isEmpty()     // Catch:{ Exception -> 0x0037 }
            if (r3 == 0) goto L_0x0198
            goto L_0x0259
        L_0x0198:
            java.lang.String r4 = r1.f56421a     // Catch:{ Exception -> 0x0037 }
            int r3 = r10.size()     // Catch:{ Exception -> 0x0037 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0037 }
            r5.<init>()     // Catch:{ Exception -> 0x0037 }
            java.lang.String r6 = "【常驻推送】网络拉取成功，获取 "
            r5.append(r6)     // Catch:{ Exception -> 0x0037 }
            r5.append(r3)     // Catch:{ Exception -> 0x0037 }
            java.lang.String r3 = " 条消息"
            r5.append(r3)     // Catch:{ Exception -> 0x0037 }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x0037 }
            r7 = 4
            r8 = 0
            r6 = 0
            r3 = r9
            lg.a.C0299a.l(r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x0037 }
            if (r2 == 0) goto L_0x01e6
            java.util.concurrent.CopyOnWriteArrayList r2 = r1.f56426f     // Catch:{ Exception -> 0x0037 }
            r2.clear()     // Catch:{ Exception -> 0x0037 }
            com.transsion.mpush.core.db.PushDatabase$b r2 = com.transsion.mpush.core.db.PushDatabase.f56369p     // Catch:{ Exception -> 0x0037 }
            android.content.Context r3 = r1.f56422b     // Catch:{ Exception -> 0x0037 }
            if (r3 != 0) goto L_0x01cc
            kotlin.jvm.internal.Intrinsics.z(r13)     // Catch:{ Exception -> 0x0037 }
            r3 = r14
        L_0x01cc:
            com.transsion.mpush.core.db.PushDatabase r2 = r2.b(r3)     // Catch:{ Exception -> 0x0037 }
            mn.j r2 = r2.k0()     // Catch:{ Exception -> 0x0037 }
            r2.clear()     // Catch:{ Exception -> 0x0037 }
            java.lang.String r4 = r1.f56421a     // Catch:{ Exception -> 0x0037 }
            java.lang.String r2 = "【常驻推送】首页请求，已清空旧数据"
            java.lang.String[] r5 = new java.lang.String[]{r2}     // Catch:{ Exception -> 0x0037 }
            r7 = 4
            r8 = 0
            r6 = 0
            r3 = r9
            lg.a.C0299a.r(r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x0037 }
        L_0x01e6:
            java.util.concurrent.CopyOnWriteArrayList r2 = r1.f56426f     // Catch:{ Exception -> 0x0037 }
            java.util.Collection r10 = (java.util.Collection) r10     // Catch:{ Exception -> 0x0037 }
            r3 = 0
            r2.addAll(r3, r10)     // Catch:{ Exception -> 0x0037 }
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap     // Catch:{ Exception -> 0x0037 }
            r2.<init>()     // Catch:{ Exception -> 0x0037 }
            java.util.concurrent.CopyOnWriteArrayList r3 = r1.f56426f     // Catch:{ Exception -> 0x0037 }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ Exception -> 0x0037 }
        L_0x01f9:
            boolean r4 = r3.hasNext()     // Catch:{ Exception -> 0x0037 }
            if (r4 == 0) goto L_0x0213
            java.lang.Object r4 = r3.next()     // Catch:{ Exception -> 0x0037 }
            com.transsion.mpush.api.PermanentPushMessage r4 = (com.transsion.mpush.api.PermanentPushMessage) r4     // Catch:{ Exception -> 0x0037 }
            java.lang.String r5 = r4.getSubjectId()     // Catch:{ Exception -> 0x0037 }
            boolean r6 = r2.containsKey(r5)     // Catch:{ Exception -> 0x0037 }
            if (r6 != 0) goto L_0x01f9
            r2.put(r5, r4)     // Catch:{ Exception -> 0x0037 }
            goto L_0x01f9
        L_0x0213:
            java.util.concurrent.CopyOnWriteArrayList r3 = new java.util.concurrent.CopyOnWriteArrayList     // Catch:{ Exception -> 0x0037 }
            java.util.Collection r2 = r2.values()     // Catch:{ Exception -> 0x0037 }
            r3.<init>(r2)     // Catch:{ Exception -> 0x0037 }
            r1.f56426f = r3     // Catch:{ Exception -> 0x0037 }
            lg.a$a r4 = lg.a.f27369a     // Catch:{ Exception -> 0x0037 }
            java.lang.String r5 = r1.f56421a     // Catch:{ Exception -> 0x0037 }
            int r2 = r3.size()     // Catch:{ Exception -> 0x0037 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0037 }
            r3.<init>()     // Catch:{ Exception -> 0x0037 }
            java.lang.String r6 = "【常驻推送】去重后缓存消息数："
            r3.append(r6)     // Catch:{ Exception -> 0x0037 }
            r3.append(r2)     // Catch:{ Exception -> 0x0037 }
            java.lang.String r2 = r3.toString()     // Catch:{ Exception -> 0x0037 }
            java.lang.String[] r6 = new java.lang.String[]{r2}     // Catch:{ Exception -> 0x0037 }
            r8 = 4
            r9 = 0
            r7 = 0
            lg.a.C0299a.r(r4, r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x0037 }
            com.transsion.mpush.core.db.PushDatabase$b r2 = com.transsion.mpush.core.db.PushDatabase.f56369p     // Catch:{ Exception -> 0x0037 }
            android.content.Context r3 = r1.f56422b     // Catch:{ Exception -> 0x0037 }
            if (r3 != 0) goto L_0x024b
            kotlin.jvm.internal.Intrinsics.z(r13)     // Catch:{ Exception -> 0x0037 }
            r3 = r14
        L_0x024b:
            com.transsion.mpush.core.db.PushDatabase r2 = r2.b(r3)     // Catch:{ Exception -> 0x0037 }
            mn.j r2 = r2.k0()     // Catch:{ Exception -> 0x0037 }
            java.util.concurrent.CopyOnWriteArrayList r3 = r1.f56426f     // Catch:{ Exception -> 0x0037 }
            r2.b(r3)     // Catch:{ Exception -> 0x0037 }
            goto L_0x0264
        L_0x0259:
            java.lang.String r4 = r1.f56421a     // Catch:{ Exception -> 0x0037 }
            java.lang.String r5 = "【常驻推送】网络拉取成功，但消息列表为空"
            r7 = 4
            r8 = 0
            r6 = 0
            r3 = r9
            lg.a.C0299a.f(r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x0037 }
        L_0x0264:
            com.transsion.mpush.core.config.PermanentConfig r2 = r0.getCfg()     // Catch:{ Exception -> 0x0037 }
            if (r2 == 0) goto L_0x0280
            java.lang.String r3 = r0.getTitle()     // Catch:{ Exception -> 0x0037 }
            r2.setTitle(r3)     // Catch:{ Exception -> 0x0037 }
            r1.f56427g = r2     // Catch:{ Exception -> 0x0037 }
            com.transsion.mpush.core.utils.PushPreference r3 = com.transsion.mpush.core.utils.PushPreference.f56497a     // Catch:{ Exception -> 0x0037 }
            android.content.Context r4 = r1.f56422b     // Catch:{ Exception -> 0x0037 }
            if (r4 != 0) goto L_0x027d
            kotlin.jvm.internal.Intrinsics.z(r13)     // Catch:{ Exception -> 0x0037 }
            r4 = r14
        L_0x027d:
            r3.p(r4, r2)     // Catch:{ Exception -> 0x0037 }
        L_0x0280:
            com.transsion.mpush.core.config.PagerConfig r2 = r0.getPager()     // Catch:{ Exception -> 0x0037 }
            if (r2 == 0) goto L_0x028b
            java.lang.String r2 = r2.getNextPage()     // Catch:{ Exception -> 0x0037 }
            goto L_0x028c
        L_0x028b:
            r2 = r14
        L_0x028c:
            com.transsion.mpush.core.config.PagerConfig r0 = r0.getPager()     // Catch:{ Exception -> 0x0037 }
            if (r0 == 0) goto L_0x02a2
            boolean r0 = r0.getHasMore()     // Catch:{ Exception -> 0x0037 }
            if (r0 != r12) goto L_0x02a2
            if (r2 == 0) goto L_0x02a2
            int r0 = r2.length()     // Catch:{ Exception -> 0x0037 }
            if (r0 != 0) goto L_0x02a1
            goto L_0x02a2
        L_0x02a1:
            r11 = r2
        L_0x02a2:
            r1.f56428h = r11     // Catch:{ Exception -> 0x0037 }
            com.transsion.mpush.core.utils.PushPreference r0 = com.transsion.mpush.core.utils.PushPreference.f56497a     // Catch:{ Exception -> 0x0037 }
            android.content.Context r2 = r1.f56422b     // Catch:{ Exception -> 0x0037 }
            if (r2 != 0) goto L_0x02ae
            kotlin.jvm.internal.Intrinsics.z(r13)     // Catch:{ Exception -> 0x0037 }
            r2 = r14
        L_0x02ae:
            java.lang.String r3 = r1.f56428h     // Catch:{ Exception -> 0x0037 }
            r0.q(r2, r3)     // Catch:{ Exception -> 0x0037 }
            android.content.Context r2 = r1.f56422b     // Catch:{ Exception -> 0x0037 }
            if (r2 != 0) goto L_0x02bb
            kotlin.jvm.internal.Intrinsics.z(r13)     // Catch:{ Exception -> 0x0037 }
            goto L_0x02bc
        L_0x02bb:
            r14 = r2
        L_0x02bc:
            long r2 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0037 }
            r0.y(r14, r2)     // Catch:{ Exception -> 0x0037 }
            r24.o()     // Catch:{ Exception -> 0x0037 }
            goto L_0x0309
        L_0x02c7:
            java.lang.String r4 = r1.f56421a     // Catch:{ Exception -> 0x0037 }
            java.lang.String r0 = r0.getCode()     // Catch:{ Exception -> 0x0037 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0037 }
            r2.<init>()     // Catch:{ Exception -> 0x0037 }
            java.lang.String r3 = "【常驻推送】网络拉取失败，响应码："
            r2.append(r3)     // Catch:{ Exception -> 0x0037 }
            r2.append(r0)     // Catch:{ Exception -> 0x0037 }
            java.lang.String r5 = r2.toString()     // Catch:{ Exception -> 0x0037 }
            r7 = 4
            r8 = 0
            r6 = 0
            r3 = r9
            lg.a.C0299a.l(r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x0037 }
            goto L_0x0309
        L_0x02e6:
            r0.printStackTrace()
            lg.a$a r2 = lg.a.f27369a
            java.lang.String r3 = r1.f56421a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "【常驻推送】网络拉取异常："
            r4.append(r5)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            r6 = 4
            r7 = 0
            r5 = 0
            lg.a.C0299a.l(r2, r3, r4, r5, r6, r7)
            java.util.concurrent.CopyOnWriteArrayList r0 = r1.f56426f
            java.util.Collections.shuffle(r0)
        L_0x0309:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mpush.core.features.PermanentPushFeature.k(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final PushNetworkApi l() {
        return (PushNetworkApi) this.f56425e.getValue();
    }

    /* access modifiers changed from: private */
    public static final PushNetworkApi m() {
        return (PushNetworkApi) c.f2522e.a().h(PushNetworkApi.class);
    }

    /* access modifiers changed from: private */
    public final Object n(int i11, Continuation continuation) {
        boolean z10;
        a.C0299a aVar = a.f27369a;
        a.C0299a.r(aVar, this.f56421a, new String[]{"【常驻推送】开始处理触发，触发源：" + i11}, false, 4, (Object) null);
        Context context = null;
        if (this.f56426f.isEmpty()) {
            PushDatabase.b bVar = PushDatabase.f56369p;
            Context context2 = this.f56422b;
            if (context2 == null) {
                Intrinsics.z("context");
                context2 = null;
            }
            List all = bVar.b(context2).k0().getAll();
            Collection collection = all;
            if (!collection.isEmpty()) {
                this.f56426f.addAll(collection);
                a.C0299a.r(aVar, this.f56421a, new String[]{"【常驻推送】从数据库加载 " + all.size() + " 条缓存消息"}, false, 4, (Object) null);
            }
        }
        PushPreference pushPreference = PushPreference.f56497a;
        Context context3 = this.f56422b;
        if (context3 == null) {
            Intrinsics.z("context");
        } else {
            context = context3;
        }
        boolean m11 = pushPreference.m(context);
        if (this.f56426f.size() < this.f56429i || !m11) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z11 = z10;
        a.C0299a.r(aVar, this.f56421a, new String[]{"【常驻推送】检查拉取需求，需要拉取：" + z11 + "，缓存数：" + this.f56426f.size() + "，今日已拉取：" + m11}, false, 4, (Object) null);
        if (z11) {
            Object k11 = k(continuation);
            if (k11 == IntrinsicsKt.f()) {
                return k11;
            }
            return Unit.f74408a;
        }
        o();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void o() {
        PermanentConfig permanentConfig = this.f56427g;
        if (permanentConfig == null) {
            permanentConfig = new PermanentConfig(true, (String) null, 0, (String) null, 12, (DefaultConstructorMarker) null);
        }
        a.C0299a aVar = a.f27369a;
        String str = this.f56421a;
        boolean enable = permanentConfig.getEnable();
        int size = this.f56426f.size();
        a.C0299a.r(aVar, str, new String[]{"【常驻推送】开始展示常驻通知，启用状态：" + enable + "，消息数：" + size}, false, 4, (Object) null);
        Context context = null;
        if (!permanentConfig.getEnable()) {
            a.C0299a.f(aVar, this.f56421a, "【常驻推送】常驻推送未启用，取消通知", false, 4, (Object) null);
            v vVar = this.f56424d;
            Context context2 = this.f56422b;
            if (context2 == null) {
                Intrinsics.z("context");
            } else {
                context = context2;
            }
            vVar.t(context);
        } else if (!p(permanentConfig)) {
            a.C0299a.f(aVar, this.f56421a, "【常驻推送】未到展示时间，跳过展示", false, 4, (Object) null);
        } else {
            if (permanentConfig.getInterval() > 0) {
                i(permanentConfig);
            }
            String str2 = this.f56421a;
            int size2 = this.f56426f.size();
            a.C0299a.r(aVar, str2, new String[]{"【常驻推送】调用渲染器展示通知，传递 " + size2 + " 条消息"}, false, 4, (Object) null);
            v vVar2 = this.f56424d;
            Context context3 = this.f56422b;
            if (context3 == null) {
                Intrinsics.z("context");
            } else {
                context = context3;
            }
            vVar2.J(context, CollectionsKt.R0(this.f56426f), permanentConfig);
        }
    }

    private final boolean p(PermanentConfig permanentConfig) {
        String startTime = permanentConfig.getStartTime();
        if (startTime == null || startTime.length() == 0) {
            return true;
        }
        try {
            List S0 = StringsKt.S0(startTime, new String[]{":"}, false, 0, 6, (Object) null);
            if (S0.size() < 2) {
                return true;
            }
            int parseInt = Integer.parseInt((String) S0.get(0));
            int parseInt2 = Integer.parseInt((String) S0.get(1));
            Calendar instance = Calendar.getInstance();
            int i11 = instance.get(11);
            int i12 = instance.get(12);
            a.C0299a aVar = a.f27369a;
            String str = this.f56421a;
            a.C0299a.f(aVar, str, "timeReady, cur:" + i11 + ":" + i12 + ",time:" + parseInt, false, 4, (Object) null);
            if (i11 > parseInt) {
                return true;
            }
            if (i11 != parseInt || i12 < parseInt2) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    private final void q() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            v vVar = this.f56424d;
            Context context = this.f56422b;
            if (context == null) {
                Intrinsics.z("context");
                context = null;
            }
            vVar.l(context);
            obj = Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r02 = Result.m4exceptionOrNullimpl(obj);
        if (r02 != null) {
            a.C0299a aVar = a.f27369a;
            String str = this.f56421a;
            a.C0299a.l(aVar, str, "【常驻推送】预创建通知渠道失败：" + r02, false, 4, (Object) null);
        }
    }

    public void destroy() {
        o0.d(this.f56423c, (CancellationException) null, 1, (Object) null);
    }

    public void init(Context context) {
        Intrinsics.h(context, "context");
        this.f56422b = context;
        q();
        PushPreference pushPreference = PushPreference.f56497a;
        this.f56427g = pushPreference.c(context);
        String e11 = pushPreference.e(context);
        if (e11 == null) {
            e11 = "1";
        }
        this.f56428h = e11;
        if (this.f56426f.isEmpty()) {
            t1 unused = k.d(this.f56423c, (CoroutineContext) null, (CoroutineStart) null, new PermanentPushFeature$init$1(context, this, (Continuation<? super PermanentPushFeature$init$1>) null), 3, (Object) null);
        }
    }

    public final void j(String str) {
        Intrinsics.h(str, "id");
        t1 unused = k.d(this.f56423c, (CoroutineContext) null, (CoroutineStart) null, new PermanentPushFeature$consumeMessage$1(this, str, (Continuation<? super PermanentPushFeature$consumeMessage$1>) null), 3, (Object) null);
    }

    public void onMessageReceive(String str, Object obj) {
        IPushFeature.DefaultImpls.onMessageReceive(this, str, obj);
    }

    public void onTrigger(int i11) {
        a.C0299a aVar = a.f27369a;
        String str = this.f56421a;
        a.C0299a.l(aVar, str, "【常驻推送】收到触发事件，触发源：" + i11 + "，开始处理", false, 4, (Object) null);
        t1 unused = k.d(this.f56423c, (CoroutineContext) null, (CoroutineStart) null, new PermanentPushFeature$onTrigger$1(this, i11, (Continuation<? super PermanentPushFeature$onTrigger$1>) null), 3, (Object) null);
    }

    public boolean refreshMessage(Object obj) {
        Object obj2;
        Intrinsics.h(obj, "message");
        if (!(obj instanceof PermanentPushMessage)) {
            return false;
        }
        Iterator it = this.f56426f.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (Intrinsics.c(((PermanentPushMessage) obj2).getSubjectId(), ((PermanentPushMessage) obj).getSubjectId())) {
                break;
            }
        }
        PermanentPushMessage permanentPushMessage = (PermanentPushMessage) obj2;
        if (permanentPushMessage != null) {
            permanentPushMessage.setRefresh(true);
        }
        o();
        return true;
    }
}
