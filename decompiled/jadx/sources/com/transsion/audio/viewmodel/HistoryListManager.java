package com.transsion.audio.viewmodel;

import android.app.Application;
import androidx.lifecycle.b0;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.audio.AudioBean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import zg.c;

/* compiled from: source */
public final class HistoryListManager {

    /* renamed from: e  reason: collision with root package name */
    public static final a f52262e = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public static final Lazy f52263f = LazyKt.a(LazyThreadSafetyMode.SYNCHRONIZED, new e());
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static boolean f52264g;

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f52265a = LazyKt.b(new a());

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f52266b = LazyKt.b(new b());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f52267c = LazyKt.b(new c());

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f52268d = LazyKt.b(new d());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a() {
            return HistoryListManager.f52264g;
        }

        public final HistoryListManager b() {
            return (HistoryListManager) HistoryListManager.f52263f.getValue();
        }

        public final void c(boolean z10) {
            HistoryListManager.f52264g = z10;
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final b0 l() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final jj.a m() {
        Application a11 = Utils.a();
        if (a11 != null) {
            return AppDatabase.f1616p.b(a11).o1();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final jj.a q() {
        return (jj.a) this.f52265a.getValue();
    }

    public static /* synthetic */ void t(HistoryListManager historyListManager, String str, String str2, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = 10;
        }
        historyListManager.s(str, str2, i11);
    }

    /* access modifiers changed from: private */
    public final cj.a u() {
        return (cj.a) this.f52266b.getValue();
    }

    /* access modifiers changed from: private */
    public static final HistoryListManager x() {
        return new HistoryListManager();
    }

    /* access modifiers changed from: private */
    public static final cj.a y() {
        return (cj.a) c.f2522e.a().h(cj.a.class);
    }

    /* access modifiers changed from: private */
    public static final b0 z() {
        return new b0();
    }

    public final void k(AudioBean audioBean) {
        Intrinsics.h(audioBean, "audioBean");
        a.C0299a aVar = lg.a.f27369a;
        String title = audioBean.getTitle();
        a.C0299a.g(aVar, "audio insert name " + title, false, 2, (Object) null);
        Object unused = j.b((CoroutineContext) null, new HistoryListManager$addToList$1(audioBean, this, (Continuation<? super HistoryListManager$addToList$1>) null), 1, (Object) null);
    }

    public final void n() {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new HistoryListManager$deleteAll$1(this, (Continuation<? super HistoryListManager$deleteAll$1>) null), 3, (Object) null);
    }

    public final void o(AudioBean audioBean) {
        Intrinsics.h(audioBean, "audioItem");
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new HistoryListManager$deleteItem$1(this, audioBean, (Continuation<? super HistoryListManager$deleteItem$1>) null), 3, (Object) null);
    }

    public final b0 p() {
        return (b0) this.f52267c.getValue();
    }

    public final void r() {
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new HistoryListManager$getAudioList$1(this, (Continuation<? super HistoryListManager$getAudioList$1>) null), 3, (Object) null);
    }

    public final void s(String str, String str2, int i11) {
        Intrinsics.h(str, "subjectId");
        Intrinsics.h(str2, "postId");
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new HistoryListManager$getResourcePosition$1(this, str, str2, i11, (Continuation<? super HistoryListManager$getResourcePosition$1>) null), 3, (Object) null);
    }

    public final b0 v() {
        return (b0) this.f52268d.getValue();
    }

    public final void w(AudioBean audioBean) {
        Intrinsics.h(audioBean, "audioBean");
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new HistoryListManager$insert$1(audioBean, this, (Continuation<? super HistoryListManager$insert$1>) null), 3, (Object) null);
    }
}
