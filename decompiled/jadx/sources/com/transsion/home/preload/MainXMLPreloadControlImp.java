package com.transsion.home.preload;

import android.app.Activity;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class MainXMLPreloadControlImp implements b, f {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public View f1797a;

    /* renamed from: b  reason: collision with root package name */
    private View f1798b;

    /* renamed from: c  reason: collision with root package name */
    private View f1799c;

    /* renamed from: d  reason: collision with root package name */
    private View f1800d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public View f1801e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public View f1802f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f1803g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1804h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f1805i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f1806j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f1807k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f1808l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f1809m;

    /* renamed from: n  reason: collision with root package name */
    private final n0 f1810n;

    /* renamed from: o  reason: collision with root package name */
    private final u f1811o;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsion.home.preload.MainXMLPreloadControlImp$1", f = "MainXMLPreloadControlImp.kt", l = {71, 78, 85}, m = "invokeSuspend")
    /* renamed from: com.transsion.home.preload.MainXMLPreloadControlImp$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MainXMLPreloadControlImp this$0;

        {
            this.this$0 = r1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 r02 = new AnonymousClass1(this.this$0, activity, continuation);
            r02.L$0 = obj;
            return r02;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v23, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: kotlinx.coroutines.n0} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:28:0x00c6  */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x00c9  */
        /* JADX WARNING: Removed duplicated region for block: B:36:0x0117  */
        /* JADX WARNING: Removed duplicated region for block: B:38:0x011a  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r1 = r12.label
                r2 = 3
                r3 = 2
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L_0x0034
                if (r1 == r5) goto L_0x002c
                if (r1 == r3) goto L_0x0023
                if (r1 != r2) goto L_0x001b
                java.lang.Object r0 = r12.L$0
                kotlinx.coroutines.n0 r0 = (kotlinx.coroutines.n0) r0
                kotlin.ResultKt.b(r13)
                goto L_0x010f
            L_0x001b:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L_0x0023:
                java.lang.Object r1 = r12.L$0
                kotlinx.coroutines.n0 r1 = (kotlinx.coroutines.n0) r1
                kotlin.ResultKt.b(r13)
                goto L_0x00be
            L_0x002c:
                java.lang.Object r1 = r12.L$0
                kotlinx.coroutines.n0 r1 = (kotlinx.coroutines.n0) r1
                kotlin.ResultKt.b(r13)
                goto L_0x006d
            L_0x0034:
                kotlin.ResultKt.b(r13)
                java.lang.Object r13 = r12.L$0
                r1 = r13
                kotlinx.coroutines.n0 r1 = (kotlinx.coroutines.n0) r1
                int r13 = android.os.Build.VERSION.SDK_INT
                r6 = 30
                if (r13 != r6) goto L_0x004f
                java.lang.String r13 = android.os.Build.MANUFACTURER
                java.lang.String r6 = "TCL"
                boolean r13 = kotlin.text.StringsKt.H(r13, r6, r5)
                if (r13 == 0) goto L_0x004f
                kotlin.Unit r13 = kotlin.Unit.f74408a
                return r13
            L_0x004f:
                kotlinx.coroutines.i0 r7 = kotlinx.coroutines.y0.b()
                com.transsion.home.preload.MainXMLPreloadControlImp$1$postListResult$1 r9 = new com.transsion.home.preload.MainXMLPreloadControlImp$1$postListResult$1
                android.app.Activity r13 = r9
                r9.<init>(r13, r4)
                r10 = 2
                r11 = 0
                r8 = 0
                r6 = r1
                kotlinx.coroutines.r0 r13 = kotlinx.coroutines.k.b(r6, r7, r8, r9, r10, r11)
                r12.L$0 = r1
                r12.label = r5
                java.lang.Object r13 = r13.i(r12)
                if (r13 != r0) goto L_0x006d
                return r0
            L_0x006d:
                android.view.View r13 = (android.view.View) r13
                boolean r5 = kotlinx.coroutines.o0.g(r1)
                if (r5 != 0) goto L_0x0078
                kotlin.Unit r13 = kotlin.Unit.f74408a
                return r13
            L_0x0078:
                com.transsion.home.preload.MainXMLPreloadControlImp r5 = r12.this$0
                r5.f1797a = r13
                lg.a$a r6 = lg.a.f27369a
                java.lang.Thread r13 = java.lang.Thread.currentThread()
                java.lang.String r13 = r13.getName()
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                java.lang.String r7 = "---- postListView preload success, ThreadName = "
                r5.append(r7)
                r5.append(r13)
                java.lang.String r8 = r5.toString()
                r10 = 4
                r11 = 0
                java.lang.String r7 = "MainXMLPreload"
                r9 = 0
                lg.a.C0299a.f(r6, r7, r8, r9, r10, r11)
                kotlinx.coroutines.i0 r6 = kotlinx.coroutines.y0.b()
                com.transsion.home.preload.MainXMLPreloadControlImp$1$rankingResult$1 r8 = new com.transsion.home.preload.MainXMLPreloadControlImp$1$rankingResult$1
                android.app.Activity r13 = r9
                r8.<init>(r13, r4)
                r9 = 2
                r10 = 0
                r7 = 0
                r5 = r1
                kotlinx.coroutines.r0 r13 = kotlinx.coroutines.k.b(r5, r6, r7, r8, r9, r10)
                r12.L$0 = r1
                r12.label = r3
                java.lang.Object r13 = r13.i(r12)
                if (r13 != r0) goto L_0x00be
                return r0
            L_0x00be:
                android.view.View r13 = (android.view.View) r13
                boolean r3 = kotlinx.coroutines.o0.g(r1)
                if (r3 != 0) goto L_0x00c9
                kotlin.Unit r13 = kotlin.Unit.f74408a
                return r13
            L_0x00c9:
                com.transsion.home.preload.MainXMLPreloadControlImp r3 = r12.this$0
                r3.f1801e = r13
                lg.a$a r5 = lg.a.f27369a
                java.lang.Thread r13 = java.lang.Thread.currentThread()
                java.lang.String r13 = r13.getName()
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r6 = "---- itemRanking preload success, ThreadName = "
                r3.append(r6)
                r3.append(r13)
                java.lang.String r7 = r3.toString()
                r9 = 4
                r10 = 0
                java.lang.String r6 = "MainXMLPreload"
                r8 = 0
                lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
                kotlinx.coroutines.i0 r6 = kotlinx.coroutines.y0.b()
                com.transsion.home.preload.MainXMLPreloadControlImp$1$opMovieRankResult$1 r8 = new com.transsion.home.preload.MainXMLPreloadControlImp$1$opMovieRankResult$1
                android.app.Activity r13 = r9
                r8.<init>(r13, r4)
                r9 = 2
                r7 = 0
                r5 = r1
                kotlinx.coroutines.r0 r13 = kotlinx.coroutines.k.b(r5, r6, r7, r8, r9, r10)
                r12.L$0 = r1
                r12.label = r2
                java.lang.Object r13 = r13.i(r12)
                if (r13 != r0) goto L_0x010e
                return r0
            L_0x010e:
                r0 = r1
            L_0x010f:
                android.view.View r13 = (android.view.View) r13
                boolean r0 = kotlinx.coroutines.o0.g(r0)
                if (r0 != 0) goto L_0x011a
                kotlin.Unit r13 = kotlin.Unit.f74408a
                return r13
            L_0x011a:
                com.transsion.home.preload.MainXMLPreloadControlImp r0 = r12.this$0
                r0.f1802f = r13
                lg.a$a r1 = lg.a.f27369a
                java.lang.Thread r13 = java.lang.Thread.currentThread()
                java.lang.String r13 = r13.getName()
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r2 = "---- itemSubjectOpView preload success, ThreadName = "
                r0.append(r2)
                r0.append(r13)
                java.lang.String r3 = r0.toString()
                r5 = 4
                r6 = 0
                java.lang.String r2 = "MainXMLPreload"
                r4 = 0
                lg.a.C0299a.f(r1, r2, r3, r4, r5, r6)
                kotlin.Unit r13 = kotlin.Unit.f74408a
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.preload.MainXMLPreloadControlImp.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    public MainXMLPreloadControlImp(final Activity activity) {
        u uVar;
        Lifecycle lifecycle;
        Intrinsics.h(activity, "activity");
        n0 a11 = o0.a(l2.b((t1) null, 1, (Object) null).plus(y0.a()));
        this.f1810n = a11;
        if (activity instanceof u) {
            uVar = (u) activity;
        } else {
            uVar = null;
        }
        this.f1811o = uVar;
        if (!(uVar == null || (lifecycle = uVar.getLifecycle()) == null)) {
            lifecycle.a(this);
        }
        t1 unused = k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(this, (Continuation<? super AnonymousClass1>) null), 3, (Object) null);
    }

    public boolean a() {
        return this.f1809m;
    }

    public boolean b() {
        return this.f1806j;
    }

    public View c() {
        this.f1809m = true;
        return this.f1802f;
    }

    public View d() {
        this.f1806j = true;
        return this.f1801e;
    }

    public boolean e() {
        return this.f1803g;
    }

    public View f() {
        this.f1803g = true;
        return this.f1797a;
    }

    public /* synthetic */ void onCreate(u uVar) {
        e.a(this, uVar);
    }

    public void onDestroy(u uVar) {
        Intrinsics.h(uVar, "owner");
        e.b(this, uVar);
        uVar.getLifecycle().d(this);
        reset();
    }

    public /* synthetic */ void onPause(u uVar) {
        e.c(this, uVar);
    }

    public /* synthetic */ void onResume(u uVar) {
        e.d(this, uVar);
    }

    public /* synthetic */ void onStart(u uVar) {
        e.e(this, uVar);
    }

    public /* synthetic */ void onStop(u uVar) {
        e.f(this, uVar);
    }

    public void reset() {
        o0.d(this.f1810n, (CancellationException) null, 1, (Object) null);
        this.f1797a = null;
        this.f1800d = null;
        this.f1801e = null;
        this.f1798b = null;
        this.f1799c = null;
        this.f1802f = null;
        this.f1803g = false;
        this.f1807k = false;
        this.f1808l = false;
        this.f1804h = false;
        this.f1805i = false;
        this.f1806j = false;
        this.f1809m = false;
    }
}
