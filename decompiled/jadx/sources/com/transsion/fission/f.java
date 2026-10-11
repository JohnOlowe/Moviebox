package com.transsion.fission;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import com.tn.lib.net.bean.BaseDto;
import io.reactivex.rxjava3.core.j;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import sg.d;
import xk.a;
import zg.c;

/* compiled from: source */
public final class f extends t0 {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f53294a = LazyKt.b(new e());
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final b0 f53295b = new b0();

    /* compiled from: source */
    public static final class a extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ f f53296d;

        a(f fVar) {
            this.f53296d = fVar;
        }

        public void a(String str, String str2) {
            b0 c11 = this.f53296d.f53295b;
            if (str2 == null) {
                str2 = "";
            }
            if (str == null) {
                str = "";
            }
            c11.q(new BaseDto(str2, str, null, ""));
        }

        public void d(BaseDto baseDto) {
            Intrinsics.h(baseDto, "baseDto");
            super.d(baseDto);
            this.f53296d.f53295b.q(baseDto);
        }
    }

    private final xk.a d() {
        return (xk.a) this.f53294a.getValue();
    }

    /* access modifiers changed from: private */
    public static final xk.a f() {
        return (xk.a) c.f2522e.a().h(xk.a.class);
    }

    public final LiveData e() {
        return this.f53295b;
    }

    public final void g(String str) {
        j a11;
        j f11;
        Intrinsics.h(str, "code");
        String str2 = "{\"inviteCode\": \"" + str + "\"}";
        xk.a d11 = d();
        if (d11 != null && (a11 = a.C0730a.a(d11, (String) null, RequestBody.Companion.create(str2, MediaType.Companion.parse("application/json")), 1, (Object) null)) != null && (f11 = a11.f(d.f27513a.c())) != null) {
            f11.subscribe(new a(this));
        }
    }
}
