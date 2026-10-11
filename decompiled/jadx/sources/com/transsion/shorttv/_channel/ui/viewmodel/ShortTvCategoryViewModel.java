package com.transsion.shorttv._channel.ui.viewmodel;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.shorttv._channel.model.ShortTvCategoryBean;
import com.transsion.shorttv._channel.model.ShortTvCategoryItemBean;
import com.transsion.shorttv.bean.Subject;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import nr.a;
import zg.c;

/* compiled from: source */
public final class ShortTvCategoryViewModel extends b {

    /* renamed from: b  reason: collision with root package name */
    private int f64840b = 1;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f64841c = 10;

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f64842d = LazyKt.b(new a());

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f64843e = LazyKt.b(new b());

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTvCategoryViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public static final b0 h() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public final a l() {
        return (a) this.f64842d.getValue();
    }

    /* access modifiers changed from: private */
    public final void m(ShortTvCategoryBean shortTvCategoryBean) {
        List<ShortTvCategoryItemBean> list;
        String str;
        Subject subject;
        if (shortTvCategoryBean != null && (list = shortTvCategoryBean.getList()) != null) {
            for (ShortTvCategoryItemBean shortTvCategoryItemBean : list) {
                Subject subject2 = shortTvCategoryItemBean.getSubject();
                if (subject2 != null) {
                    str = subject2.getOps();
                } else {
                    str = null;
                }
                if ((str == null || str.length() == 0) && (subject = shortTvCategoryItemBean.getSubject()) != null) {
                    subject.setOps(shortTvCategoryBean.getOps());
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final a n() {
        return (a) c.f2522e.a().h(a.class);
    }

    public final void i(String str) {
        Intrinsics.h(str, NativeComponentConstants.KEY_COMPONENT_TYPE);
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new ShortTvCategoryViewModel$getCategoryList$1(str, this, (Continuation<? super ShortTvCategoryViewModel$getCategoryList$1>) null), 2, (Object) null);
    }

    public final b0 j() {
        return (b0) this.f64843e.getValue();
    }

    public final int k() {
        return this.f64840b;
    }

    public final void o(int i11) {
        this.f64840b = i11;
    }
}
