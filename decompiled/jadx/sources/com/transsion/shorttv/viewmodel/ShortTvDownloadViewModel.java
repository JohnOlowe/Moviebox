package com.transsion.shorttv.viewmodel;

import android.app.Application;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.transsion.shorttv.bean.ShortTVFavInfo;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.db.ShortTvAdUnlockDao;
import com.transsion.shorttv.db.ShortTvDatabase;
import com.transsion.web.api.WebConstants;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import js.d;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import zg.c;

/* compiled from: source */
public final class ShortTvDownloadViewModel extends t0 {

    /* renamed from: k  reason: collision with root package name */
    public static final a f65870k = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f65871a = LazyKt.b(new a());

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f65872b = LazyKt.b(new b(this));

    /* renamed from: c  reason: collision with root package name */
    private final b0 f65873c = new b0();

    /* renamed from: d  reason: collision with root package name */
    private final b0 f65874d = new b0();

    /* renamed from: e  reason: collision with root package name */
    private final b0 f65875e = new b0();

    /* renamed from: f  reason: collision with root package name */
    private final b0 f65876f = new b0();

    /* renamed from: g  reason: collision with root package name */
    private final b0 f65877g = new b0();

    /* renamed from: h  reason: collision with root package name */
    private final b0 f65878h = new b0();

    /* renamed from: i  reason: collision with root package name */
    private final b0 f65879i = new b0();

    /* renamed from: j  reason: collision with root package name */
    private final b0 f65880j = new b0();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final ShortTvAdUnlockDao f(ShortTvDownloadViewModel shortTvDownloadViewModel) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            ShortTvDatabase.b bVar = ShortTvDatabase.f65214p;
            Application a11 = Utils.a();
            Intrinsics.g(a11, "getApp(...)");
            obj = Result.m1constructorimpl(bVar.b(a11).j0());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r02 = Result.m4exceptionOrNullimpl(obj);
        if (r02 != null) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.l(aVar, "ShortTvDownload", "adUnlockDao init failed: " + r02, false, 4, (Object) null);
        }
        if (Result.m7isFailureimpl(obj)) {
            obj = null;
        }
        return (ShortTvAdUnlockDao) obj;
    }

    /* access modifiers changed from: private */
    public final ShortTvAdUnlockDao h() {
        return (ShortTvAdUnlockDao) this.f65872b.getValue();
    }

    /* access modifiers changed from: private */
    public final os.a k() {
        return (os.a) this.f65871a.getValue();
    }

    public static /* synthetic */ void o(ShortTvDownloadViewModel shortTvDownloadViewModel, String str, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        shortTvDownloadViewModel.n(str, z10);
    }

    /* access modifiers changed from: private */
    public static final os.a u() {
        return (os.a) c.f2522e.a().h(os.a.class);
    }

    public final void g(Subject subject) {
        ShortTVFavInfo shortTVFavInfo;
        if (subject != null && (shortTVFavInfo = subject.getShortTVFavInfo()) != null) {
            boolean hasFavorite = shortTVFavInfo.getHasFavorite();
            t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTvDownloadViewModel$favorite$1(subject, hasFavorite, this, shortTVFavInfo, (Continuation<? super ShortTvDownloadViewModel$favorite$1>) null), 3, (Object) null);
        }
    }

    public final void i(String str, int i11, int i12) {
        Intrinsics.h(str, "subjectId");
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new ShortTvDownloadViewModel$getEpisodeList$1(this, str, i11, i12, (Continuation<? super ShortTvDownloadViewModel$getEpisodeList$1>) null), 2, (Object) null);
    }

    public final b0 j() {
        return this.f65880j;
    }

    public final b0 l() {
        return this.f65878h;
    }

    public final b0 m() {
        return this.f65877g;
    }

    public final void n(String str, boolean z10) {
        Intrinsics.h(str, "subjectId");
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new ShortTvDownloadViewModel$getShortTvInfo$1(str, this, z10, (Continuation<? super ShortTvDownloadViewModel$getShortTvInfo$1>) null), 2, (Object) null);
    }

    public final b0 p() {
        return this.f65879i;
    }

    public final b0 q() {
        return this.f65873c;
    }

    public final b0 r() {
        return this.f65874d;
    }

    public final void s(int i11) {
        Subject subject = (Subject) this.f65879i.f();
        if (subject != null) {
            subject.setPaid(i11);
        }
        this.f65879i.n(subject);
    }

    public final void t(String str) {
        Set<Integer> set;
        Set<Integer> adUnlockedEps;
        Intrinsics.h(str, "subjectId");
        a.C0299a aVar = lg.a.f27369a;
        Subject subject = (Subject) this.f65879i.f();
        if (subject != null) {
            set = subject.getAdUnlockedEps();
        } else {
            set = null;
        }
        a.C0299a.r(aVar, "ShortTvDownload", new String[]{"will saveAdUnlockedEps, eps: " + set}, false, 4, (Object) null);
        Subject subject2 = (Subject) this.f65879i.f();
        if (subject2 != null && (adUnlockedEps = subject2.getAdUnlockedEps()) != null && !adUnlockedEps.isEmpty()) {
            t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTvDownloadViewModel$saveAdUnlockedEps$1(str, adUnlockedEps, this, (Continuation<? super ShortTvDownloadViewModel$saveAdUnlockedEps$1>) null), 3, (Object) null);
        }
    }

    public final void v(d dVar) {
        Intrinsics.h(dVar, WebConstants.FIELD_ITEM);
        Map map = (Map) this.f65873c.f();
        if (map == null) {
            map = new LinkedHashMap();
        }
        if (dVar.d()) {
            map.remove(Integer.valueOf(dVar.b()));
        } else {
            map.put(Integer.valueOf(dVar.b()), dVar);
        }
        this.f65873c.q(map);
    }

    public final void w(String str, List list) {
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new ShortTvDownloadViewModel$startDownloadResource$1(list, this, str, (Continuation<? super ShortTvDownloadViewModel$startDownloadResource$1>) null), 2, (Object) null);
        }
    }
}
