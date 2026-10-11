package com.transsion.search.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.widget.toast.core.h;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.search.bean.HotSubjectEntity;
import com.transsion.search.bean.JoinGroupEntity;
import com.transsion.search.bean.SearchSuggestEntity;
import com.transsion.search.net.RequestJoinGroupEntity;
import com.transsion.search.net.RequestSearchEntity;
import com.transsion.search.widget.BoundaryLinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import yq.j;

/* compiled from: source */
public final class SearchViewModel extends androidx.lifecycle.b {
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final b0 f61033b = new b0();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final b0 f61034c = new b0();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final b0 f61035d = new b0();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final b0 f61036e = new b0();

    /* renamed from: f  reason: collision with root package name */
    private final b0 f61037f = new b0();

    /* renamed from: g  reason: collision with root package name */
    private final b0 f61038g = new b0();

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f61039h = LazyKt.b(new a());

    /* renamed from: i  reason: collision with root package name */
    private io.reactivex.rxjava3.disposables.c f61040i;

    /* renamed from: j  reason: collision with root package name */
    private final BoundaryLinkedHashMap f61041j = new BoundaryLinkedHashMap();

    /* renamed from: k  reason: collision with root package name */
    private final BoundaryLinkedHashMap f61042k = new BoundaryLinkedHashMap();

    /* renamed from: l  reason: collision with root package name */
    private final b0 f61043l = new b0();

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f61044m = LazyKt.b(new b());

    /* compiled from: source */
    public static final class a extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ SearchViewModel f61045d;

        a(SearchViewModel searchViewModel) {
            this.f61045d = searchViewModel;
        }

        public void a(String str, String str2) {
            this.f61045d.l().n((Object) null);
        }

        /* renamed from: e */
        public void c(HotSubjectEntity hotSubjectEntity) {
            this.f61045d.l().n(hotSubjectEntity);
        }
    }

    /* compiled from: source */
    public static final class b extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ SearchViewModel f61046d;

        b(SearchViewModel searchViewModel) {
            this.f61046d = searchViewModel;
        }

        public void a(String str, String str2) {
            if (str2 != null) {
                h.f33286a.l(str2);
            }
            this.f61046d.f61036e.n("");
        }

        public void d(BaseDto baseDto) {
            Intrinsics.h(baseDto, "baseDto");
        }

        /* renamed from: e */
        public void c(JoinGroupEntity joinGroupEntity) {
            String str;
            String str2 = null;
            if (joinGroupEntity != null) {
                str = joinGroupEntity.getM();
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                this.f61046d.f61036e.n("succeed");
                return;
            }
            b0 f11 = this.f61046d.f61036e;
            if (joinGroupEntity != null) {
                str2 = joinGroupEntity.getM();
            }
            f11.n(str2);
        }
    }

    /* compiled from: source */
    static final class c implements lz.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchViewModel f61047a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f61048b;

        c(SearchViewModel searchViewModel, String str) {
            this.f61047a = searchViewModel;
            this.f61048b = str;
        }

        /* renamed from: a */
        public final void accept(SearchSuggestEntity searchSuggestEntity) {
            Intrinsics.h(searchSuggestEntity, "data");
            this.f61047a.v(this.f61048b, searchSuggestEntity);
        }
    }

    /* compiled from: source */
    static final class d implements lz.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchViewModel f61049a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f61050b;

        d(SearchViewModel searchViewModel, String str) {
            this.f61049a = searchViewModel;
            this.f61050b = str;
        }

        /* renamed from: a */
        public final void accept(Throwable th2) {
            Intrinsics.h(th2, "it");
            this.f61049a.t().n(this.f61050b);
        }
    }

    /* compiled from: source */
    public static final class e extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ SearchViewModel f61051d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f61052e;

        e(SearchViewModel searchViewModel, String str) {
            this.f61051d = searchViewModel;
            this.f61052e = str;
        }

        public void a(String str, String str2) {
            this.f61051d.t().n(this.f61052e);
        }

        /* renamed from: e */
        public void c(SearchSuggestEntity searchSuggestEntity) {
            this.f61051d.v(this.f61052e, searchSuggestEntity);
        }
    }

    /* compiled from: source */
    public static final class f extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ SearchViewModel f61053d;

        f(SearchViewModel searchViewModel) {
            this.f61053d = searchViewModel;
        }

        public void a(String str, String str2) {
            if (str2 != null) {
                h.f33286a.l(str2);
            }
            this.f61053d.f61033b.n((Object) null);
        }

        public void d(BaseDto baseDto) {
            Intrinsics.h(baseDto, "baseDto");
            this.f61053d.f61033b.n(baseDto.getData());
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SearchViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    private final void A(String str) {
        n().e(str).E(qz.a.c()).subscribe(new e(this, str));
    }

    /* access modifiers changed from: private */
    public static final j B() {
        return new j();
    }

    private final boolean F() {
        return w();
    }

    /* access modifiers changed from: private */
    public final j n() {
        return (j) this.f61039h.getValue();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0010, code lost:
        if (r0 == null) goto L_0x0012;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void v(java.lang.String r3, com.transsion.search.bean.SearchSuggestEntity r4) {
        /*
            r2 = this;
            if (r4 != 0) goto L_0x0003
            return
        L_0x0003:
            java.lang.String r0 = r4.getKeyword()
            if (r0 == 0) goto L_0x0012
            boolean r1 = kotlin.text.StringsKt.q0(r0)
            if (r1 == 0) goto L_0x0010
            r0 = r3
        L_0x0010:
            if (r0 != 0) goto L_0x0013
        L_0x0012:
            r0 = r3
        L_0x0013:
            com.transsion.search.widget.BoundaryLinkedHashMap r1 = r2.f61041j
            r1.put(r3, r4)
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r0, r3)
            if (r1 != 0) goto L_0x0023
            com.transsion.search.widget.BoundaryLinkedHashMap r1 = r2.f61041j
            r1.put(r0, r4)
        L_0x0023:
            androidx.lifecycle.b0 r1 = r2.f61043l
            r1.n(r3)
            java.util.List r3 = r4.getItems()
            if (r3 == 0) goto L_0x0083
            boolean r3 = r3.isEmpty()
            r1 = 1
            if (r3 != r1) goto L_0x0083
            int r3 = r0.length()
            r1 = 2
            if (r3 < r1) goto L_0x0083
            com.transsion.search.widget.BoundaryLinkedHashMap r3 = r2.f61042k
            boolean r3 = r3.containsKey(r0)
            if (r3 != 0) goto L_0x0083
            com.transsion.search.widget.BoundaryLinkedHashMap r3 = r2.f61042k
            r1 = 0
            r3.put(r0, r1)
            com.transsion.search.activity.SearchManagerActivity$a r3 = com.transsion.search.activity.SearchManagerActivity.f48637m
            java.lang.String r1 = "no associative word results when the user enters query longer than 2 characters"
            r3.a(r1)
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.lang.String r1 = "key_word"
            r3.put(r1, r0)
            java.lang.String r4 = r4.getOps()
            if (r4 != 0) goto L_0x0063
            java.lang.String r4 = ""
        L_0x0063:
            java.lang.String r0 = "ops"
            r3.put(r0, r4)
            java.lang.String r4 = "sug_source"
            java.lang.String r0 = r2.s()
            r3.put(r4, r0)
            com.transsion.search.fragment.BaseSearchMainFragment$a r4 = com.transsion.search.fragment.BaseSearchMainFragment.Companion
            java.lang.String r4 = r4.a()
            java.lang.String r0 = "search_id"
            r3.put(r0, r4)
            hj.i r4 = hj.i.f61672a
            java.lang.String r0 = "search_suggest"
            r4.D(r0, r3)
        L_0x0083:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.search.viewmodel.SearchViewModel.v(java.lang.String, com.transsion.search.bean.SearchSuggestEntity):void");
    }

    /* access modifiers changed from: private */
    public static final boolean x() {
        String value;
        ConfigBean c11 = sm.f.f2508c.a().c("sa_search_suggest_use_google", true);
        if (c11 == null || (value = c11.getValue()) == null) {
            return false;
        }
        return Intrinsics.c(StringsKt.m1(value), Boolean.TRUE);
    }

    private final void z(String str) {
        n().b(str).E(qz.a.c()).B(new c(this, str), new d(this, str));
    }

    public final void C(int i11, int i12, String str) {
        Intrinsics.h(str, "keyword");
        n().h(new RequestSearchEntity(i11, i12, str)).E(qz.a.c()).subscribe(new f(this));
    }

    public final void D(int i11, int i12, String str) {
        Intrinsics.h(str, "keyword");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new SearchViewModel$searchWork$1(this, new RequestSearchEntity(i11, i12, str), (Continuation<? super SearchViewModel$searchWork$1>) null), 3, (Object) null);
    }

    public final void E(int i11, int i12, String str, int i13) {
        Intrinsics.h(str, "keyword");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new SearchViewModel$searchWorkV2$1(this, new RequestSearchEntity(i11, i12, str, i13), (Continuation<? super SearchViewModel$searchWorkV2$1>) null), 3, (Object) null);
    }

    public final void k() {
        n().d().E(qz.a.c()).subscribe(new a(this));
    }

    public final b0 l() {
        return this.f61038g;
    }

    public final b0 m() {
        return this.f61036e;
    }

    public final b0 o() {
        return this.f61033b;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        io.reactivex.rxjava3.disposables.c cVar;
        super.onCleared();
        io.reactivex.rxjava3.disposables.c cVar2 = this.f61040i;
        if (cVar2 != null && !cVar2.isDisposed() && (cVar = this.f61040i) != null) {
            cVar.dispose();
        }
    }

    public final void p(String str) {
        Intrinsics.h(str, "keyword");
        if (F()) {
            z(str);
        } else {
            A(str);
        }
    }

    public final b0 q() {
        return this.f61034c;
    }

    public final b0 r() {
        return this.f61035d;
    }

    public final String s() {
        if (w()) {
            return "gp_sug";
        }
        return "mb_sug";
    }

    public final b0 t() {
        return this.f61043l;
    }

    public final BoundaryLinkedHashMap u() {
        return this.f61041j;
    }

    public final boolean w() {
        return ((Boolean) this.f61044m.getValue()).booleanValue();
    }

    public final void y(String str) {
        Intrinsics.h(str, "groupId");
        n().g(new RequestJoinGroupEntity(str)).E(qz.a.c()).subscribe(new b(this));
    }
}
