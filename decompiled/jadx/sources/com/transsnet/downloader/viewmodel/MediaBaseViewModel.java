package com.transsnet.downloader.viewmodel;

import android.text.TextUtils;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.moviedetailapi.SubjectType;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import okhttp3.internal.http2.Settings;

/* compiled from: source */
public abstract class MediaBaseViewModel extends t0 {

    /* renamed from: a  reason: collision with root package name */
    private final String f72038a = "LocalFile";
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final b0 f72039b = new b0();

    /* renamed from: c  reason: collision with root package name */
    private final CopyOnWriteArrayList f72040c = new CopyOnWriteArrayList();

    /* access modifiers changed from: protected */
    public final DownloadBean c(j0 j0Var) {
        String str;
        j0 j0Var2 = j0Var;
        Intrinsics.h(j0Var2, "video");
        a0 a0Var = a0.f72043a;
        String j11 = a0Var.j(j0Var2);
        if (TextUtils.isEmpty(j11)) {
            this.f72040c.add(j0Var2);
        }
        String e11 = j0Var.e();
        String str2 = "";
        if (e11 == null) {
            str = str2;
        } else {
            str = e11;
        }
        String e12 = j0Var.e();
        String d11 = j0Var.d();
        String e13 = j0Var.e();
        if (e13 == null) {
            e13 = str2;
        }
        long f11 = a0Var.f(e13);
        String e14 = j0Var.e();
        Long a11 = j0Var.a();
        String e15 = j0Var.e();
        if (e15 != null) {
            str2 = e15;
        }
        long e16 = a0Var.e(str2);
        return new DownloadBean(str, e12, d11, j11, Long.valueOf(f11), (String) null, (String) null, e14, a11, Long.valueOf(e16), 0, 0, 0, 2, 0, 0, 1, 0, 0, 0, 0, 0, 0, j0Var.f(), j0Var.b(), 0, 0, (String) null, (String) null, (String) null, (String) null, 0, 2, 0, (String) null, (String) null, 0, (String) null, (String) null, 0, 0, 0, (String) null, 0, (String) null, (String) null, false, false, SubjectType.OUTSIDE_FILE.getValue(), (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Long) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, 108789760, -65538, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (DefaultConstructorMarker) null);
    }

    public final CopyOnWriteArrayList d() {
        return this.f72040c;
    }

    public final b0 e() {
        return this.f72039b;
    }

    /* access modifiers changed from: protected */
    public final String f() {
        return this.f72038a;
    }

    /* access modifiers changed from: protected */
    public final void g() {
        if (!this.f72040c.isEmpty()) {
            t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new MediaBaseViewModel$loadLocalVideoCover$1(this, (Continuation<? super MediaBaseViewModel$loadLocalVideoCover$1>) null), 2, (Object) null);
        }
    }
}
