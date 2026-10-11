package com.transsion.fission;

import android.content.Context;
import com.transsion.fissionapi.IFissionProvider;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import xk.b;
import zg.c;

/* compiled from: source */
public final class FissionProvider implements IFissionProvider {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f1741a = LazyKt.b(new m());

    /* access modifiers changed from: private */
    public final b l() {
        return (b) this.f1741a.getValue();
    }

    /* access modifiers changed from: private */
    public static final b m() {
        return (b) c.f2522e.a().h(b.class);
    }

    public void a(String str) {
        Intrinsics.h(str, "inviteCode");
        l.f53297a.c(str);
    }

    public void b(boolean z10) {
        c.f17203a.b().putBoolean("kv_task_is_exists", z10);
        a.C0299a aVar = a.f27369a;
        a.C0299a.g(aVar, "updatePalmPayTask() ---> isExists = " + z10, false, 2, (Object) null);
    }

    public void c(boolean z10) {
    }

    public String d() {
        return k.f1742a.c();
    }

    public void e(Context context) {
        Intrinsics.h(context, "context");
        new zk.b(context).show();
    }

    public boolean enable() {
        String str;
        boolean z10;
        FissionConfig d11 = k.f1742a.d();
        if (d11 != null) {
            str = d11.getHtmlUrl();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        return !z10;
    }

    public void f(int i11) {
        if (c.f17203a.b().getBoolean("kv_task_is_exists", false)) {
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new FissionProvider$finishPalmPayTask$1(i11, this, (Continuation<? super FissionProvider$finishPalmPayTask$1>) null), 3, (Object) null);
        }
    }

    public boolean g() {
        c cVar = c.f17203a;
        boolean z10 = cVar.b().getBoolean("kv_task_is_exists", false);
        boolean z11 = cVar.b().getBoolean("kv_task_is_finished", false);
        if (!z10 || z11) {
            return false;
        }
        return true;
    }

    public String h() {
        return l.f53297a.a();
    }

    public void i(boolean z10) {
    }
}
