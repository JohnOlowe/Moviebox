package com.transsion.home.viewmodel;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.home.bean.CategoryBean;
import com.transsion.moviedetailapi.bean.CategoryItemBean;
import com.transsion.moviedetailapi.bean.Subject;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import zg.c;

/* compiled from: source */
public final class CategoryViewModel extends b {

    /* renamed from: b  reason: collision with root package name */
    private int f54870b = 1;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f54871c = 10;

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f54872d = LazyKt.b(new a());

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f54873e = LazyKt.b(new b());

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CategoryViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public static final b0 h() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public final ol.b l() {
        return (ol.b) this.f54872d.getValue();
    }

    /* access modifiers changed from: private */
    public final void m(CategoryBean categoryBean) {
        List<CategoryItemBean> list;
        String str;
        Subject subject;
        if (categoryBean != null && (list = categoryBean.getList()) != null) {
            for (CategoryItemBean categoryItemBean : list) {
                Subject subject2 = categoryItemBean.getSubject();
                if (subject2 != null) {
                    str = subject2.getOps();
                } else {
                    str = null;
                }
                if ((str == null || str.length() == 0) && (subject = categoryItemBean.getSubject()) != null) {
                    subject.setOps(categoryBean.getOps());
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final ol.b n() {
        return (ol.b) c.f2522e.a().h(ol.b.class);
    }

    public final void i(String str) {
        Intrinsics.h(str, NativeComponentConstants.KEY_COMPONENT_TYPE);
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new CategoryViewModel$getCategoryList$1(str, this, (Continuation<? super CategoryViewModel$getCategoryList$1>) null), 2, (Object) null);
    }

    public final b0 j() {
        return (b0) this.f54873e.getValue();
    }

    public final int k() {
        return this.f54870b;
    }

    public final void o(int i11) {
        this.f54870b = i11;
    }
}
