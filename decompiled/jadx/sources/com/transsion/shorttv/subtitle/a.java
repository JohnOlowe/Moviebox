package com.transsion.shorttv.subtitle;

import androidx.fragment.app.FragmentActivity;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import js.e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.k0;
import ts.b;

/* compiled from: source */
public interface a {

    /* renamed from: a  reason: collision with root package name */
    public static final C0748a f65282a = C0748a.f65283a;

    /* renamed from: com.transsion.shorttv.subtitle.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0748a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ C0748a f65283a = new C0748a();

        private C0748a() {
        }

        public final a a(FragmentActivity fragmentActivity, k0 k0Var, ShortTvViewModel shortTvViewModel, e eVar, String str) {
            Intrinsics.h(fragmentActivity, "activity");
            Intrinsics.h(k0Var, "viewBinding");
            Intrinsics.h(eVar, "epItem");
            return new ShortTVSubtitleControlImp(fragmentActivity, k0Var, shortTvViewModel, eVar, str);
        }
    }

    void a(Function1 function1);

    void b(Function1 function1);

    void c(boolean z10);

    void d(long j11);

    void e();

    void f();

    void h(b bVar);

    void onDestroy();
}
