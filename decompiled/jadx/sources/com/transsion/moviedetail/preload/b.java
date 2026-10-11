package com.transsion.moviedetail.preload;

import androidx.lifecycle.b0;
import com.transsion.moviedetailapi.bean.Subject;
import io.reactivex.rxjava3.disposables.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sg.d;

/* compiled from: source */
public final class b extends qm.b {

    /* renamed from: f  reason: collision with root package name */
    private String f56192f;

    /* renamed from: g  reason: collision with root package name */
    private Integer f56193g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f56194h;

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f56195i;

    /* compiled from: source */
    public static final class a extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ b f56196d;

        a(b bVar) {
            this.f56196d = bVar;
        }

        public void a(String str, String str2) {
            this.f56196d.c(new Pair(str, null));
        }

        /* renamed from: e */
        public void c(Subject subject) {
            if (subject != null) {
                subject.setRefreshViewOnly(this.f56196d.m());
            }
            this.f56196d.d(new Pair("0", subject));
        }

        public void onSubscribe(c cVar) {
            Intrinsics.h(cVar, "d");
            super.onSubscribe(cVar);
            this.f56196d.i(cVar);
        }
    }

    public b(String str, Integer num, boolean z10) {
        Intrinsics.h(str, "subjectId");
        this.f56192f = str;
        this.f56193g = num;
        this.f56194h = z10;
        this.f56195i = LazyKt.a(LazyThreadSafetyMode.NONE, new a());
    }

    private final fn.a l() {
        return (fn.a) this.f56195i.getValue();
    }

    /* access modifiers changed from: private */
    public static final fn.a n() {
        return (fn.a) zg.c.f2522e.a().h(fn.a.class);
    }

    public void h(b0 b0Var) {
        l().g(vg.a.f27554a.a(), this.f56192f, this.f56193g).f(d.f27513a.c()).subscribe(new a(this));
    }

    public final boolean m() {
        return this.f56194h;
    }

    public final void o(boolean z10) {
        this.f56194h = z10;
    }

    public final void p(Integer num) {
        this.f56193g = num;
    }

    public final void q(String str) {
        Intrinsics.h(str, "<set-?>");
        this.f56192f = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(String str, Integer num, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? false : z10);
    }
}
