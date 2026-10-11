package com.transsion.edcation;

import androidx.fragment.app.FragmentManager;
import com.transsion.baselib.report.launch.b;
import com.transsion.edcation.bean.CourseBean;
import com.transsion.edcation.c;
import com.transsion.edcation.dialog.InterestSelectDialog;
import com.transsion.moviedetailapi.bean.Subject;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.m;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.d1;
import kotlinx.coroutines.flow.j1;
import kotlinx.coroutines.flow.x0;
import kotlinx.coroutines.flow.y0;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import lz.h;
import sg.d;
import zg.c;

/* compiled from: source */
public final class CourseManager implements n0 {

    /* renamed from: a  reason: collision with root package name */
    public static final CourseManager f53240a = new CourseManager();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f53241b = LazyKt.b(new a());

    /* renamed from: c  reason: collision with root package name */
    private static final Lazy f53242c = LazyKt.b(new b());

    /* renamed from: d  reason: collision with root package name */
    private static boolean f53243d = true;

    /* renamed from: e  reason: collision with root package name */
    private static final x0 f53244e = d1.b(0, 0, (BufferOverflow) null, 7, (Object) null);

    /* renamed from: f  reason: collision with root package name */
    private static final y0 f53245f = j1.a((Object) null);

    /* renamed from: g  reason: collision with root package name */
    private static final y0 f53246g = j1.a(new ArrayList());

    /* renamed from: h  reason: collision with root package name */
    private static final x0 f53247h = d1.b(0, 0, (BufferOverflow) null, 7, (Object) null);

    /* renamed from: i  reason: collision with root package name */
    private static t1 f53248i;

    /* renamed from: j  reason: collision with root package name */
    private static final CoroutineContext f53249j = kotlinx.coroutines.y0.b().plus(l2.b((t1) null, 1, (Object) null));

    /* compiled from: source */
    static final class a implements h {

        /* renamed from: a  reason: collision with root package name */
        public static final a f53250a = new a();

        a() {
        }

        /* renamed from: a */
        public final m apply(Throwable th2) {
            Intrinsics.h(th2, "it");
            return j.l(th2);
        }
    }

    private CourseManager() {
    }

    /* access modifiers changed from: private */
    public final c l() {
        return (c) f53241b.getValue();
    }

    private final boolean n() {
        return ((Boolean) f53242c.getValue()).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final boolean o() {
        return b.f1681a.b().getBoolean("edu_interest_dialog", true);
    }

    /* access modifiers changed from: private */
    public static final c p() {
        return (c) c.f2522e.a().h(c.class);
    }

    /* access modifiers changed from: private */
    public final void q(CourseBean courseBean) {
        t1 t1Var = f53248i;
        if (t1Var != null) {
            t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
        }
        f53248i = k.d(this, (CoroutineContext) null, (CoroutineStart) null, new CourseManager$notifyCourse$1(courseBean, (Continuation<? super CourseManager$notifyCourse$1>) null), 3, (Object) null);
    }

    public static /* synthetic */ void s(CourseManager courseManager, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "1";
        }
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        courseManager.r(str, str2);
    }

    public static /* synthetic */ void v(CourseManager courseManager, Subject subject, Boolean bool, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            bool = null;
        }
        courseManager.u(subject, bool);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00ac A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object x(com.transsion.edcation.bean.CourseBean r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.transsion.edcation.CourseManager$updateCourse$1
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.transsion.edcation.CourseManager$updateCourse$1 r0 = (com.transsion.edcation.CourseManager$updateCourse$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.edcation.CourseManager$updateCourse$1 r0 = new com.transsion.edcation.CourseManager$updateCourse$1
            r0.<init>(r9, r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x003e
            if (r2 == r4) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            kotlin.ResultKt.b(r11)
            goto L_0x00ad
        L_0x002e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x0036:
            java.lang.Object r10 = r0.L$0
            java.util.List r10 = (java.util.List) r10
            kotlin.ResultKt.b(r11)
            goto L_0x0096
        L_0x003e:
            kotlin.ResultKt.b(r11)
            kotlinx.coroutines.flow.y0 r11 = f53246g
            java.lang.Object r11 = r11.getValue()
            java.util.List r11 = (java.util.List) r11
            if (r11 == 0) goto L_0x0072
            r2 = r11
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L_0x0052:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L_0x006e
            java.lang.Object r6 = r2.next()
            r7 = r6
            com.transsion.edcation.bean.CourseBean r7 = (com.transsion.edcation.bean.CourseBean) r7
            java.lang.String r7 = r7.getSubjectId()
            java.lang.String r8 = r10.getSubjectId()
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r8)
            if (r7 == 0) goto L_0x0052
            goto L_0x006f
        L_0x006e:
            r6 = r5
        L_0x006f:
            com.transsion.edcation.bean.CourseBean r6 = (com.transsion.edcation.bean.CourseBean) r6
            goto L_0x0073
        L_0x0072:
            r6 = r5
        L_0x0073:
            if (r6 == 0) goto L_0x007c
            boolean r2 = r11.remove(r6)
            kotlin.coroutines.jvm.internal.Boxing.a(r2)
        L_0x007c:
            int r2 = r10.getSeenStatus()
            if (r2 != r4) goto L_0x0088
            if (r11 == 0) goto L_0x0088
            r2 = 0
            r11.add(r2, r10)
        L_0x0088:
            kotlinx.coroutines.flow.y0 r10 = f53246g
            r0.L$0 = r11
            r0.label = r4
            java.lang.Object r10 = r10.emit(r11, r0)
            if (r10 != r1) goto L_0x0095
            return r1
        L_0x0095:
            r10 = r11
        L_0x0096:
            kotlinx.coroutines.flow.y0 r11 = f53245f
            if (r10 == 0) goto L_0x00a1
            java.lang.Object r10 = kotlin.collections.CollectionsKt.k0(r10)
            com.transsion.edcation.bean.CourseBean r10 = (com.transsion.edcation.bean.CourseBean) r10
            goto L_0x00a2
        L_0x00a1:
            r10 = r5
        L_0x00a2:
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r10 = r11.emit(r10, r0)
            if (r10 != r1) goto L_0x00ad
            return r1
        L_0x00ad:
            kotlin.Unit r10 = kotlin.Unit.f74408a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.edcation.CourseManager.x(com.transsion.edcation.bean.CourseBean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final void y(List list, String str) {
        t1 unused = k.d(this, (CoroutineContext) null, (CoroutineStart) null, new CourseManager$updateCourseList$1(str, list, (Continuation<? super CourseManager$updateCourseList$1>) null), 3, (Object) null);
    }

    public CoroutineContext getCoroutineContext() {
        return f53249j;
    }

    public final void h(FragmentManager fragmentManager) {
        Intrinsics.h(fragmentManager, "fragmentManager");
        if (n() && f53243d) {
            new InterestSelectDialog().show(fragmentManager, "InterestSelectDialog");
        }
    }

    public final y0 i() {
        return f53246g;
    }

    public final x0 j() {
        return f53247h;
    }

    public final x0 k() {
        return f53244e;
    }

    public final y0 m() {
        return f53245f;
    }

    public final void r(String str, String str2) {
        Intrinsics.h(str, "page");
        c.a.b(l(), (String) null, str, 0, 5, (Object) null).v(qz.a.c()).x(a.f53250a).f(d.f27513a.c()).subscribe(new CourseManager$refreshCourseList$2(str, str2));
    }

    public final void t(boolean z10) {
        f53243d = z10;
    }

    public final void u(Subject subject, Boolean bool) {
        if (subject != null) {
            t1 unused = k.d(this, (CoroutineContext) null, (CoroutineStart) null, new CourseManager$subscribeCourse$1(subject, bool, (Continuation<? super CourseManager$subscribeCourse$1>) null), 3, (Object) null);
        }
    }

    public final void w(String str, Integer num) {
        if (str != null) {
            t1 unused = k.d(this, (CoroutineContext) null, (CoroutineStart) null, new CourseManager$subscribeCourseById$1(num, str, (Continuation<? super CourseManager$subscribeCourseById$1>) null), 3, (Object) null);
        }
    }
}
