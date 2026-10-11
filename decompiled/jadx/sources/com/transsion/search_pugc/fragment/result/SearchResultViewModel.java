package com.transsion.search_pugc.fragment.result;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.search_pugc.bean.SecondTab;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import zg.c;

/* compiled from: source */
public final class SearchResultViewModel extends b {

    /* renamed from: i  reason: collision with root package name */
    public static final a f64626i = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f64627b = LazyKt.b(new o());

    /* renamed from: c  reason: collision with root package name */
    private final b0 f64628c = new b0();

    /* renamed from: d  reason: collision with root package name */
    private final b0 f64629d = new b0();

    /* renamed from: e  reason: collision with root package name */
    private final b0 f64630e = new b0();

    /* renamed from: f  reason: collision with root package name */
    private String f64631f;

    /* renamed from: g  reason: collision with root package name */
    private final b0 f64632g = new b0(Boolean.FALSE);
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public int f64633h = 1;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SearchResultViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public final fr.a j() {
        return (fr.a) this.f64627b.getValue();
    }

    public static /* synthetic */ void n(SearchResultViewModel searchResultViewModel, String str, String str2, String str3, boolean z10, SecondTab secondTab, int i11, Object obj) {
        String str4;
        SecondTab secondTab2;
        if ((i11 & 2) != 0) {
            str4 = null;
        } else {
            str4 = str2;
        }
        if ((i11 & 8) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i11 & 16) != 0) {
            secondTab2 = null;
        } else {
            secondTab2 = secondTab;
        }
        searchResultViewModel.m(str, str4, str3, z11, secondTab2);
    }

    /* access modifiers changed from: private */
    public static final fr.a o() {
        return (fr.a) c.f2522e.a().h(fr.a.class);
    }

    public final String g() {
        return this.f64631f;
    }

    public final b0 h() {
        return this.f64630e;
    }

    public final b0 i() {
        return this.f64632g;
    }

    public final b0 k() {
        return this.f64629d;
    }

    public final b0 l() {
        return this.f64628c;
    }

    public final void m(String str, String str2, String str3, boolean z10, SecondTab secondTab) {
        Intrinsics.h(str, "keyword");
        Intrinsics.h(str3, "pageFrom");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new SearchResultViewModel$requestUGCSearchResult$1(this, str, str3, str2, secondTab, z10, (Continuation<? super SearchResultViewModel$requestUGCSearchResult$1>) null), 3, (Object) null);
    }

    public final void p(String str) {
        this.f64631f = str;
    }

    public final void q(int i11) {
        this.f64633h = i11;
    }
}
