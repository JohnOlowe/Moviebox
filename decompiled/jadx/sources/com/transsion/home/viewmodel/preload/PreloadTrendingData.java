package com.transsion.home.viewmodel.preload;

import android.content.Context;
import androidx.lifecycle.b0;
import com.blankj.utilcode.util.o;
import com.google.gson.Gson;
import com.therouter.TheRouter;
import com.transsion.home.bean.AppTab;
import com.transsion.home.bean.BottomTabItem;
import com.transsion.home.bean.HomeTabItem;
import com.transsion.home.bean.HotSubjectEntity;
import com.transsion.home.bean.MainOperateData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.p000enum.BottomTabType;
import com.transsion.home.p000enum.HomeTabType;
import com.transsion.memberapi.IMemberApi;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import ol.e;
import zg.c;

/* compiled from: source */
public final class PreloadTrendingData {

    /* renamed from: n  reason: collision with root package name */
    public static final a f1831n = new a((DefaultConstructorMarker) null);

    /* renamed from: o  reason: collision with root package name */
    public static final int f1832o = 8;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public static final Lazy f1833p = LazyKt.a(LazyThreadSafetyMode.SYNCHRONIZED, new a());

    /* renamed from: a  reason: collision with root package name */
    private int f1834a = 1;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public volatile boolean f1835b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public volatile boolean f1836c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final e f1837d = ((e) c.f2522e.a().h(e.class));

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f1838e = LazyKt.b(new b());

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f1839f = LazyKt.b(new c());

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f1840g = LazyKt.b(new d());

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f1841h = LazyKt.b(new e());

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f1842i = LazyKt.b(new f());

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f1843j = LazyKt.b(new g());
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public AppTab f1844k;

    /* renamed from: l  reason: collision with root package name */
    private List f1845l;

    /* renamed from: m  reason: collision with root package name */
    private final j0 f1846m = new b(j0.f75208k1);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PreloadTrendingData a() {
            return (PreloadTrendingData) PreloadTrendingData.f1833p.getValue();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends AbstractCoroutineContextElement implements j0 {
        public b(j0.a aVar) {
            super(aVar);
        }

        public void o(CoroutineContext coroutineContext, Throwable th2) {
            a.C0299a aVar = lg.a.f27369a;
            String message = th2.getMessage();
            aVar.i("PreloadTrending", "coroutineExceptionHandler " + message, true);
            th2.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x002c A[Catch:{ all -> 0x000f }] */
    /* JADX WARNING: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.transsion.home.bean.AppTab B() {
        /*
            r6 = this;
            java.lang.String r0 = "app_tab"
            java.lang.String r1 = r6.Y(r0)     // Catch:{ all -> 0x000f }
            if (r1 == 0) goto L_0x0011
            int r2 = r1.length()     // Catch:{ all -> 0x000f }
            if (r2 != 0) goto L_0x0026
            goto L_0x0011
        L_0x000f:
            r1 = move-exception
            goto L_0x0035
        L_0x0011:
            com.transsion.home.viewmodel.preload.PreloadTrendingBuiltInHelper r1 = r6.E()     // Catch:{ all -> 0x000f }
            android.app.Application r2 = com.blankj.utilcode.util.Utils.a()     // Catch:{ all -> 0x000f }
            java.lang.String r3 = "getApp(...)"
            kotlin.jvm.internal.Intrinsics.g(r2, r3)     // Catch:{ all -> 0x000f }
            java.lang.String r1 = r1.d(r2)     // Catch:{ all -> 0x000f }
            if (r1 != 0) goto L_0x0026
            java.lang.String r1 = ""
        L_0x0026:
            int r2 = r1.length()     // Catch:{ all -> 0x000f }
            if (r2 <= 0) goto L_0x005e
            java.lang.Class<com.transsion.home.bean.AppTab> r2 = com.transsion.home.bean.AppTab.class
            java.lang.Object r1 = com.blankj.utilcode.util.o.d(r1, r2)     // Catch:{ all -> 0x000f }
            com.transsion.home.bean.AppTab r1 = (com.transsion.home.bean.AppTab) r1     // Catch:{ all -> 0x000f }
            return r1
        L_0x0035:
            lg.a$a r2 = lg.a.f27369a
            java.lang.String r3 = r1.getMessage()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "getAppTabCache error: "
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r4 = 1
            java.lang.String r5 = "PreloadTrending"
            r2.i(r5, r3, r4)
            com.transsion.baselib.report.launch.b r2 = com.transsion.baselib.report.launch.b.f1681a
            com.tencent.mmkv.MMKV r2 = r2.b()
            r2.M(r0)
            r1.printStackTrace()
        L_0x005e:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.viewmodel.preload.PreloadTrendingData.B():com.transsion.home.bean.AppTab");
    }

    /* access modifiers changed from: private */
    public final PreloadTrendingBuiltInHelper E() {
        return (PreloadTrendingBuiltInHelper) this.f1838e.getValue();
    }

    /* access modifiers changed from: private */
    public final HotSubjectEntity I() {
        String string = com.transsion.baselib.report.launch.b.f1681a.b().getString("hot_search_words", (String) null);
        if (string != null) {
            return (HotSubjectEntity) o.d(string, HotSubjectEntity.class);
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final b0 N() {
        return new b0();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: com.transsion.home.bean.HomeTabItem} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: com.transsion.home.bean.HomeTabItem} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: com.transsion.home.bean.HomeTabItem} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: com.transsion.home.bean.HomeTabItem} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: com.transsion.home.bean.HomeTabItem} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void O(com.transsion.home.bean.AppTab r10) {
        /*
            r9 = this;
            r0 = 0
            if (r10 == 0) goto L_0x002d
            java.util.List r1 = r10.getBottomTabs()
            if (r1 == 0) goto L_0x002d
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L_0x000f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0029
            java.lang.Object r2 = r1.next()
            r3 = r2
            com.transsion.home.bean.BottomTabItem r3 = (com.transsion.home.bean.BottomTabItem) r3
            java.lang.String r3 = r3.getBtTabCode()
            java.lang.String r4 = "COMMUNITY"
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r3, r4)
            if (r3 == 0) goto L_0x000f
            goto L_0x002a
        L_0x0029:
            r2 = r0
        L_0x002a:
            com.transsion.home.bean.BottomTabItem r2 = (com.transsion.home.bean.BottomTabItem) r2
            goto L_0x002e
        L_0x002d:
            r2 = r0
        L_0x002e:
            r1 = 1
            if (r2 == 0) goto L_0x0044
            lg.a$a r3 = lg.a.f27369a
            r7 = 4
            r8 = 0
            java.lang.String r4 = "PreloadTrending"
            java.lang.String r5 = "has bottom room tab"
            r6 = 0
            lg.a.C0299a.f(r3, r4, r5, r6, r7, r8)
            aq.h r10 = aq.h.f50200a
            r10.l(r1)
            goto L_0x00db
        L_0x0044:
            if (r10 == 0) goto L_0x0070
            java.util.List r10 = r10.getBottomTabs()
            if (r10 == 0) goto L_0x0070
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r10 = r10.iterator()
        L_0x0052:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L_0x006c
            java.lang.Object r2 = r10.next()
            r3 = r2
            com.transsion.home.bean.BottomTabItem r3 = (com.transsion.home.bean.BottomTabItem) r3
            java.lang.String r3 = r3.getBtTabCode()
            java.lang.String r4 = "HOME"
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r3, r4)
            if (r3 == 0) goto L_0x0052
            goto L_0x006d
        L_0x006c:
            r2 = r0
        L_0x006d:
            com.transsion.home.bean.BottomTabItem r2 = (com.transsion.home.bean.BottomTabItem) r2
            goto L_0x0071
        L_0x0070:
            r2 = r0
        L_0x0071:
            r10 = 0
            if (r2 != 0) goto L_0x0086
            lg.a$a r3 = lg.a.f27369a
            r7 = 4
            r8 = 0
            java.lang.String r4 = "PreloadTrending"
            java.lang.String r5 = "has no room tab"
            r6 = 0
            lg.a.C0299a.f(r3, r4, r5, r6, r7, r8)
            aq.h r0 = aq.h.f50200a
            r0.l(r10)
            goto L_0x00db
        L_0x0086:
            java.util.List r2 = r2.getSubTabs()
            if (r2 == 0) goto L_0x00b2
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L_0x0092:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x00b0
            java.lang.Object r3 = r2.next()
            r4 = r3
            com.transsion.home.bean.HomeTabItem r4 = (com.transsion.home.bean.HomeTabItem) r4
            if (r4 == 0) goto L_0x00a6
            java.lang.String r4 = r4.getTabCode()
            goto L_0x00a7
        L_0x00a6:
            r4 = r0
        L_0x00a7:
            java.lang.String r5 = "Community"
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r4, r5)
            if (r4 == 0) goto L_0x0092
            r0 = r3
        L_0x00b0:
            com.transsion.home.bean.HomeTabItem r0 = (com.transsion.home.bean.HomeTabItem) r0
        L_0x00b2:
            lg.a$a r2 = lg.a.f27369a
            if (r0 == 0) goto L_0x00b8
            r3 = r1
            goto L_0x00b9
        L_0x00b8:
            r3 = r10
        L_0x00b9:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "has top room tab:"
            r4.append(r5)
            r4.append(r3)
            java.lang.String r4 = r4.toString()
            r6 = 4
            r7 = 0
            java.lang.String r3 = "PreloadTrending"
            r5 = 0
            lg.a.C0299a.f(r2, r3, r4, r5, r6, r7)
            aq.h r2 = aq.h.f50200a
            if (r0 == 0) goto L_0x00d7
            goto L_0x00d8
        L_0x00d7:
            r1 = r10
        L_0x00d8:
            r2.l(r1)
        L_0x00db:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.viewmodel.preload.PreloadTrendingData.O(com.transsion.home.bean.AppTab):void");
    }

    /* access modifiers changed from: private */
    public static final PreloadTrendingData P() {
        return new PreloadTrendingData();
    }

    /* access modifiers changed from: private */
    public static final b0 R() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 S() {
        return new b0();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0066 A[Catch:{ Exception -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x006f A[Catch:{ Exception -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0096 A[Catch:{ Exception -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00d6 A[Catch:{ Exception -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object T(java.lang.String r13, kotlin.coroutines.Continuation r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.transsion.home.viewmodel.preload.PreloadTrendingData$preloadMainOperation$1
            if (r0 == 0) goto L_0x0014
            r0 = r14
            com.transsion.home.viewmodel.preload.PreloadTrendingData$preloadMainOperation$1 r0 = (com.transsion.home.viewmodel.preload.PreloadTrendingData$preloadMainOperation$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.label = r1
        L_0x0012:
            r6 = r0
            goto L_0x001a
        L_0x0014:
            com.transsion.home.viewmodel.preload.PreloadTrendingData$preloadMainOperation$1 r0 = new com.transsion.home.viewmodel.preload.PreloadTrendingData$preloadMainOperation$1
            r0.<init>(r12, r14)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r14 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r6.label
            java.lang.String r9 = "PreloadTrending"
            r10 = 0
            r11 = 1
            if (r1 == 0) goto L_0x003d
            if (r1 != r11) goto L_0x0035
            java.lang.Object r13 = r6.L$0
            java.lang.String r13 = (java.lang.String) r13
            kotlin.ResultKt.b(r14)     // Catch:{ Exception -> 0x0032 }
            goto L_0x0054
        L_0x0032:
            r13 = move-exception
            goto L_0x00de
        L_0x0035:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x003d:
            kotlin.ResultKt.b(r14)
            ol.e r1 = r12.f1837d     // Catch:{ Exception -> 0x0032 }
            int r3 = r12.f1834a     // Catch:{ Exception -> 0x0032 }
            r6.L$0 = r13     // Catch:{ Exception -> 0x0032 }
            r6.label = r11     // Catch:{ Exception -> 0x0032 }
            r2 = 0
            r4 = 0
            r7 = 5
            r8 = 0
            r5 = r13
            java.lang.Object r14 = ol.e.a.b(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x0032 }
            if (r14 != r0) goto L_0x0054
            return r0
        L_0x0054:
            com.tn.lib.net.bean.BaseDto r14 = (com.tn.lib.net.bean.BaseDto) r14     // Catch:{ Exception -> 0x0032 }
            lg.a$a r0 = lg.a.f27369a     // Catch:{ Exception -> 0x0032 }
            java.lang.Object r1 = r14.getData()     // Catch:{ Exception -> 0x0032 }
            com.transsion.home.bean.MainOperateData r1 = (com.transsion.home.bean.MainOperateData) r1     // Catch:{ Exception -> 0x0032 }
            if (r1 == 0) goto L_0x006f
            java.util.List r1 = r1.getItems()     // Catch:{ Exception -> 0x0032 }
            if (r1 == 0) goto L_0x006f
            int r1 = r1.size()     // Catch:{ Exception -> 0x0032 }
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.d(r1)     // Catch:{ Exception -> 0x0032 }
            goto L_0x0070
        L_0x006f:
            r1 = r10
        L_0x0070:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0032 }
            r2.<init>()     // Catch:{ Exception -> 0x0032 }
            java.lang.String r3 = "get operating data from net size = "
            r2.append(r3)     // Catch:{ Exception -> 0x0032 }
            r2.append(r1)     // Catch:{ Exception -> 0x0032 }
            java.lang.String r1 = r2.toString()     // Catch:{ Exception -> 0x0032 }
            r0.c(r9, r1, r11)     // Catch:{ Exception -> 0x0032 }
            java.lang.String r0 = r14.getCode()     // Catch:{ Exception -> 0x0032 }
            java.lang.String r1 = "0"
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r1)     // Catch:{ Exception -> 0x0032 }
            if (r0 == 0) goto L_0x00d6
            java.lang.Object r0 = r14.getData()     // Catch:{ Exception -> 0x0032 }
            if (r0 == 0) goto L_0x00d6
            java.lang.Object r14 = r14.getData()     // Catch:{ Exception -> 0x0032 }
            com.transsion.home.bean.MainOperateData r14 = (com.transsion.home.bean.MainOperateData) r14     // Catch:{ Exception -> 0x0032 }
            if (r14 == 0) goto L_0x00cc
            java.lang.String r0 = "from_net"
            r14.setSourceFrom(r0)     // Catch:{ Exception -> 0x0032 }
            androidx.lifecycle.b0 r0 = r12.K()     // Catch:{ Exception -> 0x0032 }
            r0.n(r14)     // Catch:{ Exception -> 0x0032 }
            java.lang.String r0 = r14.getVersion()     // Catch:{ Exception -> 0x0032 }
            if (r0 == 0) goto L_0x00cc
            java.lang.String r0 = r14.getVersion()     // Catch:{ Exception -> 0x0032 }
            boolean r13 = kotlin.jvm.internal.Intrinsics.c(r0, r13)     // Catch:{ Exception -> 0x0032 }
            if (r13 != 0) goto L_0x00cc
            java.util.List r13 = r14.getItems()     // Catch:{ Exception -> 0x0032 }
            java.util.Collection r13 = (java.util.Collection) r13     // Catch:{ Exception -> 0x0032 }
            if (r13 == 0) goto L_0x00cc
            boolean r13 = r13.isEmpty()     // Catch:{ Exception -> 0x0032 }
            if (r13 == 0) goto L_0x00c9
            goto L_0x00cc
        L_0x00c9:
            r12.Z(r14)     // Catch:{ Exception -> 0x0032 }
        L_0x00cc:
            int r13 = r12.f1834a     // Catch:{ Exception -> 0x0032 }
            int r14 = r13 + 1
            r12.f1834a = r14     // Catch:{ Exception -> 0x0032 }
            kotlin.coroutines.jvm.internal.Boxing.d(r13)     // Catch:{ Exception -> 0x0032 }
            goto L_0x010b
        L_0x00d6:
            androidx.lifecycle.b0 r13 = r12.K()     // Catch:{ Exception -> 0x0032 }
            r13.n(r10)     // Catch:{ Exception -> 0x0032 }
            goto L_0x010b
        L_0x00de:
            lg.a$a r14 = lg.a.f27369a
            java.lang.String r0 = r13.getMessage()
            java.lang.Throwable r13 = r13.getCause()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "get Operating List msg="
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = " cause="
            r1.append(r0)
            r1.append(r13)
            java.lang.String r13 = r1.toString()
            r14.i(r9, r13, r11)
            androidx.lifecycle.b0 r13 = r12.K()
            r13.n(r10)
        L_0x010b:
            kotlin.Unit r13 = kotlin.Unit.f74408a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.viewmodel.preload.PreloadTrendingData.T(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void V(Context context) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new PreloadTrendingData$preloadSkuDataCache$1(context, (Continuation<? super PreloadTrendingData$preloadSkuDataCache$1>) null), 3, (Object) null);
    }

    private final void W(Context context) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new PreloadTrendingData$preloadVideoCache$1(this, context, (Continuation<? super PreloadTrendingData$preloadVideoCache$1>) null), 3, (Object) null);
    }

    private final String Y(String str) {
        boolean z10;
        try {
            byte[] e11 = com.transsion.baselib.report.launch.b.f1681a.b().e(str);
            if (e11 == null) {
                return null;
            }
            if (e11.length == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                return new String(e11, Charsets.f74831b);
            }
            return null;
        } catch (Throwable th2) {
            lg.a.f27369a.i("PreloadTrending", "safeGetMmkvString failed for key: " + str + ", " + th2.getMessage(), true);
            return null;
        }
    }

    private final void Z(MainOperateData mainOperateData) {
        List<OperateItem> items = mainOperateData.getItems();
        if (items != null && (!items.isEmpty())) {
            com.transsion.baselib.report.launch.b.f1681a.b().putString("main_operating_data", new Gson().toJson((Object) mainOperateData));
        }
    }

    /* access modifiers changed from: private */
    public final void a0(AppTab appTab) {
        List<BottomTabItem> list;
        if (appTab != null) {
            list = appTab.getBottomTabs();
        } else {
            list = null;
        }
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            com.transsion.baselib.report.launch.b.f1681a.b().putString("app_tab", o.j(appTab));
        }
    }

    /* access modifiers changed from: private */
    public static final b0 u() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 v() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final PreloadTrendingBuiltInHelper w() {
        return new PreloadTrendingBuiltInHelper();
    }

    /* access modifiers changed from: private */
    public final List x(AppTab appTab) {
        boolean z10;
        List<BottomTabItem> bottomTabs;
        boolean z11;
        ArrayList arrayList = new ArrayList();
        for (BottomTabType value : BottomTabType.values()) {
            CollectionsKt.B(arrayList, CollectionsKt.e(value.getValue()));
        }
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            z10 = iMemberApi.B();
        } else {
            z10 = false;
        }
        if (!z10) {
            a.C0299a.f(lg.a.f27369a, "co_mem", "MainActivity --> getTabEntities() --> 当前没有开启会员功能 --> 不展示会员Tab", false, 4, (Object) null);
        }
        if (appTab == null || (bottomTabs = appTab.getBottomTabs()) == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object next : bottomTabs) {
            BottomTabItem bottomTabItem = (BottomTabItem) next;
            if (!Intrinsics.c(bottomTabItem.getBtTabType(), BottomTabType.PREMIUM.getValue())) {
                z11 = CollectionsKt.b0(arrayList, bottomTabItem.getBtTabType());
            } else if (!CollectionsKt.b0(arrayList, bottomTabItem.getBtTabType()) || !z10) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11) {
                arrayList2.add(next);
            }
        }
        return CollectionsKt.U0(arrayList2);
    }

    /* access modifiers changed from: private */
    public final List y(List list) {
        ArrayList arrayList = new ArrayList();
        for (HomeTabType value : HomeTabType.values()) {
            CollectionsKt.B(arrayList, CollectionsKt.e(value.getValue()));
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object next : list) {
            HomeTabItem homeTabItem = (HomeTabItem) next;
            if (homeTabItem != null && CollectionsKt.b0(arrayList, homeTabItem.getType())) {
                arrayList2.add(next);
            }
        }
        return CollectionsKt.U0(arrayList2);
    }

    public final AppTab A(Context context) {
        Intrinsics.h(context, "context");
        try {
            String d11 = E().d(context);
            if (d11 == null) {
                return null;
            }
            if (d11.length() == 0) {
                return null;
            }
            return (AppTab) o.d(d11, AppTab.class);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public final b0 C() {
        return (b0) this.f1842i.getValue();
    }

    public final b0 D() {
        return (b0) this.f1841h.getValue();
    }

    public final AppTab F() {
        return this.f1844k;
    }

    public final void G() {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new PreloadTrendingData$getHotSearch$1(this, (Continuation<? super PreloadTrendingData$getHotSearch$1>) null), 3, (Object) null);
    }

    public final b0 H() {
        return (b0) this.f1843j.getValue();
    }

    public final b0 J() {
        return (b0) this.f1840g.getValue();
    }

    public final b0 K() {
        return (b0) this.f1839f.getValue();
    }

    public final List L() {
        List list = this.f1845l;
        this.f1845l = null;
        return list;
    }

    public final boolean M() {
        return this.f1836c;
    }

    public final boolean Q(String str) {
        Intrinsics.h(str, "version");
        if (this.f1835b) {
            return false;
        }
        this.f1835b = true;
        t1 unused = k.d(o0.a(y0.b()), this.f1846m, (CoroutineStart) null, new PreloadTrendingData$loadOperatingDataFromNet$1(this, str, (Continuation<? super PreloadTrendingData$loadOperatingDataFromNet$1>) null), 2, (Object) null);
        return true;
    }

    public final void U(Context context) {
        Intrinsics.h(context, "context");
        lg.a.f27369a.c("PreloadTrending", "preloadOperatingCache() called", true);
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new PreloadTrendingData$preloadOperating$1(this, context, (Continuation<? super PreloadTrendingData$preloadOperating$1>) null), 3, (Object) null);
        W(context);
        V(context);
    }

    public final boolean X(Context context, String str) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, "operationVersion");
        if (J().f() != null) {
            return Q(str);
        }
        U(context);
        return true;
    }

    public final void b0(List list) {
        Intrinsics.h(list, "list");
        this.f1845l = list;
    }

    public final void z() {
        this.f1836c = true;
        lg.a.f27369a.c("PreloadTrending", "getAppTab() called", true);
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new PreloadTrendingData$getAppTab$1(this, (Continuation<? super PreloadTrendingData$getAppTab$1>) null), 3, (Object) null);
    }
}
