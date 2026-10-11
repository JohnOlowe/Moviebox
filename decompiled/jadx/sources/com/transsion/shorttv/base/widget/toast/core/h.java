package com.transsion.shorttv.base.widget.toast.core;

import android.app.Application;
import android.content.res.Resources;
import gs.b;
import gs.c;
import hs.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public static final h f65196a = new h();

    /* renamed from: b  reason: collision with root package name */
    private static Application f65197b;

    /* renamed from: c  reason: collision with root package name */
    private static b f65198c;

    /* renamed from: d  reason: collision with root package name */
    private static c f65199d;

    private h() {
    }

    public static /* synthetic */ void b(h hVar, Application application, c cVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            cVar = f65199d;
        }
        hVar.a(application, cVar);
    }

    public final void a(Application application, c cVar) {
        f65197b = application;
        if (f65198c == null) {
            e(new g());
        }
        if (cVar == null) {
            cVar = new a();
        }
        f65196a.f(cVar);
    }

    public final void c(int i11, int i12, int i13) {
        d(i11, i12, i13, 0.0f, 0.0f);
    }

    public final void d(int i11, int i12, int i13, float f11, float f12) {
        b bVar = f65198c;
        Intrinsics.e(bVar);
        c cVar = f65199d;
        Intrinsics.e(cVar);
        bVar.b(new hs.b(cVar, i11, i12, i13, f11, f12));
    }

    public final void e(b bVar) {
        f65198c = bVar;
        Intrinsics.e(bVar);
        bVar.registerStrategy(f65197b);
    }

    public final void f(c cVar) {
        f65199d = cVar;
        b bVar = f65198c;
        Intrinsics.e(bVar);
        bVar.b(cVar);
    }

    public final void g(int i11) {
        if (i11 > 0) {
            f(new hs.c(i11, f65199d));
        }
    }

    public final void h(int i11) {
        try {
            Application application = f65197b;
            Intrinsics.e(application);
            i(application.getResources().getText(i11));
        } catch (Resources.NotFoundException unused) {
            i(String.valueOf(i11));
        }
    }

    public final void i(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() != 0) {
            b bVar = f65198c;
            Intrinsics.e(bVar);
            bVar.a(charSequence);
        }
    }
}
