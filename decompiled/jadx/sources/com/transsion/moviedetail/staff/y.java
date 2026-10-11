package com.transsion.moviedetail.staff;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import com.cloud.tmc.integration.event.EventConstants;
import com.google.gson.JsonObject;
import com.transsion.moviedetail.staff.a;
import com.transsion.moviedetail.staff.bean.MovieStaffList;
import com.transsion.moviedetail.staff.bean.MovieStaffSubjectList;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.postdetail.bean.Pager;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.m;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import lz.h;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* compiled from: source */
public final class y extends t0 {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final b0 f56258a = new b0();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final b0 f56259b = new b0();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final b0 f56260c = new b0();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final b0 f56261d = new b0();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final b0 f56262e = new b0();

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f56263f = LazyKt.b(new x());
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public int f56264g = 1;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public boolean f56265h = true;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public io.reactivex.rxjava3.disposables.c f56266i;

    /* compiled from: source */
    public static final class a extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ y f56267d;

        a(y yVar) {
            this.f56267d = yVar;
        }

        public void a(String str, String str2) {
            this.f56267d.f56262e.q((Object) null);
        }

        /* renamed from: e */
        public void c(MovieStaffList movieStaffList) {
            super.c(movieStaffList);
            this.f56267d.f56262e.q(movieStaffList);
        }
    }

    /* compiled from: source */
    public static final class b extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ y f56268d;

        b(y yVar) {
            this.f56268d = yVar;
        }

        public void a(String str, String str2) {
            this.f56268d.f56258a.q((Object) null);
        }

        /* renamed from: e */
        public void c(Staff staff) {
            super.c(staff);
            this.f56268d.f56258a.q(staff);
        }
    }

    /* compiled from: source */
    public static final class c extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ y f56269d;

        c(y yVar) {
            this.f56269d = yVar;
        }

        public void a(String str, String str2) {
            io.reactivex.rxjava3.disposables.c c11;
            this.f56269d.f56260c.q((Object) null);
            io.reactivex.rxjava3.disposables.c c12 = this.f56269d.f56266i;
            if (c12 != null && !c12.isDisposed() && (c11 = this.f56269d.f56266i) != null) {
                c11.dispose();
            }
        }

        /* renamed from: e */
        public void c(MovieStaffSubjectList movieStaffSubjectList) {
            io.reactivex.rxjava3.disposables.c c11;
            Pager pager;
            Boolean hasMore;
            super.c(movieStaffSubjectList);
            if (!(movieStaffSubjectList == null || (pager = movieStaffSubjectList.getPager()) == null || (hasMore = pager.getHasMore()) == null)) {
                this.f56269d.f56265h = hasMore.booleanValue();
            }
            this.f56269d.f56260c.q(movieStaffSubjectList);
            if (movieStaffSubjectList != null) {
                y yVar = this.f56269d;
                List list = (List) yVar.f56259b.f();
                if (list == null) {
                    list = new ArrayList();
                }
                list.add(movieStaffSubjectList);
                yVar.f56259b.q(list);
            }
            this.f56269d.f56264g = this.f56269d.f56264g + 1;
            io.reactivex.rxjava3.disposables.c c12 = this.f56269d.f56266i;
            if (c12 != null && !c12.isDisposed() && (c11 = this.f56269d.f56266i) != null) {
                c11.dispose();
            }
        }

        public void onSubscribe(io.reactivex.rxjava3.disposables.c cVar) {
            Intrinsics.h(cVar, "d");
            super.onSubscribe(cVar);
            this.f56269d.f56266i = cVar;
        }
    }

    /* compiled from: source */
    static final class d implements h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ JsonObject f56270a;

        d(JsonObject jsonObject) {
            this.f56270a = jsonObject;
        }

        /* renamed from: a */
        public final RequestBody apply(JsonObject jsonObject) {
            Intrinsics.h(jsonObject, "it");
            RequestBody.Companion companion = RequestBody.Companion;
            String jsonElement = this.f56270a.toString();
            Intrinsics.g(jsonElement, "toString(...)");
            return companion.create(jsonElement, MediaType.Companion.parse("application/json"));
        }
    }

    /* compiled from: source */
    static final class e implements h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ y f56271a;

        e(y yVar) {
            this.f56271a = yVar;
        }

        /* renamed from: a */
        public final m apply(RequestBody requestBody) {
            Intrinsics.h(requestBody, "it");
            return a.C0686a.d(this.f56271a.r(), requestBody, (String) null, 2, (Object) null);
        }
    }

    /* compiled from: source */
    public static final class f extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ y f56272d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ int f56273e;

        f(y yVar, int i11) {
            this.f56272d = yVar;
            this.f56273e = i11;
        }

        public void a(String str, String str2) {
            this.f56272d.f56261d.q(-1);
        }

        /* renamed from: e */
        public void c(String str) {
            super.c(str);
            this.f56272d.f56261d.q(Integer.valueOf(this.f56273e));
        }
    }

    /* access modifiers changed from: private */
    public final a r() {
        return (a) this.f56263f.getValue();
    }

    /* access modifiers changed from: private */
    public static final a x() {
        return (a) zg.c.f2522e.a().h(a.class);
    }

    public final void n() {
        this.f56260c.q((Object) null);
    }

    public final void o(String str) {
        if (str != null) {
            a.C0686a.b(r(), str, (String) null, 2, (Object) null).f(sg.d.f27513a.c()).subscribe(new a(this));
        }
    }

    public final void p(String str) {
        if (str != null) {
            a.C0686a.a(r(), str, (String) null, 2, (Object) null).f(sg.d.f27513a.c()).subscribe(new b(this));
        }
    }

    public final void q(String str, int i11) {
        if (str != null && this.f56265h) {
            io.reactivex.rxjava3.disposables.c cVar = this.f56266i;
            if (cVar == null || cVar.isDisposed()) {
                int i12 = this.f56264g;
                int i13 = 1;
                if (i12 > 1) {
                    i13 = i11 + 1 + ((i12 - 2) * 60);
                    i11 = i13 + 59;
                }
                a.C0686a.c(r(), str, i13, i11, 1, (String) null, 16, (Object) null).f(sg.d.f27513a.c()).subscribe(new c(this));
            }
        }
    }

    public final LiveData s() {
        return this.f56262e;
    }

    public final LiveData t() {
        return this.f56258a;
    }

    public final LiveData u() {
        return this.f56259b;
    }

    public final LiveData v() {
        return this.f56260c;
    }

    public final LiveData w() {
        return this.f56261d;
    }

    public final void y(String str, int i11) {
        if (str != null) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("staffId", str);
            jsonObject.addProperty(EventConstants.KEY_ACTION, (Number) Integer.valueOf(i11));
            j.t(jsonObject).u(new d(jsonObject)).n(new e(this)).f(sg.d.f27513a.c()).subscribe(new f(this, i11));
        }
    }
}
