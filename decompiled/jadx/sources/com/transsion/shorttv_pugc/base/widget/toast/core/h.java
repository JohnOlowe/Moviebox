package com.transsion.shorttv_pugc.base.widget.toast.core;

import android.app.Application;
import android.content.res.Resources;
import kotlin.jvm.internal.Intrinsics;
import lt.b;
import lt.c;
import mt.a;

/* compiled from: source */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public static final h f66177a = new h();

    /* renamed from: b  reason: collision with root package name */
    private static Application f66178b;

    /* renamed from: c  reason: collision with root package name */
    private static b f66179c;

    /* renamed from: d  reason: collision with root package name */
    private static c f66180d;

    private h() {
    }

    public static /* synthetic */ void b(h hVar, Application application, c cVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            cVar = f66180d;
        }
        hVar.a(application, cVar);
    }

    public final void a(Application application, c cVar) {
        f66178b = application;
        if (f66179c == null) {
            e(new g());
        }
        if (cVar == null) {
            cVar = new a();
        }
        f66177a.f(cVar);
    }

    public final void c(int i11, int i12, int i13) {
        d(i11, i12, i13, 0.0f, 0.0f);
    }

    public final void d(int i11, int i12, int i13, float f11, float f12) {
        b bVar = f66179c;
        Intrinsics.e(bVar);
        c cVar = f66180d;
        Intrinsics.e(cVar);
        bVar.b(new mt.b(cVar, i11, i12, i13, f11, f12));
    }

    public final void e(b bVar) {
        f66179c = bVar;
        Intrinsics.e(bVar);
        bVar.registerStrategy(f66178b);
    }

    public final void f(c cVar) {
        f66180d = cVar;
        b bVar = f66179c;
        Intrinsics.e(bVar);
        bVar.b(cVar);
    }

    public final void g(int i11) {
        if (i11 > 0) {
            f(new mt.c(i11, f66180d));
        }
    }

    public final void h(int i11) {
        try {
            Application application = f66178b;
            Intrinsics.e(application);
            i(application.getResources().getText(i11));
        } catch (Resources.NotFoundException unused) {
            i(String.valueOf(i11));
        }
    }

    public final void i(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() != 0) {
            b bVar = f66179c;
            Intrinsics.e(bVar);
            bVar.a(charSequence);
        }
    }
}
