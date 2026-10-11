/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.viewmodel;

import android.app.Application;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.transsion.shorttv._channel.model.ShortTvCategoryBean;
import com.transsion.shorttv._channel.model.ShortTvCategoryItemBean;
import com.transsion.shorttv._channel.ui.viewmodel.ShortTvCategoryViewModel$getCategoryList$1;
import com.transsion.shorttv._channel.ui.viewmodel.a;
import com.transsion.shorttv._channel.ui.viewmodel.b;
import com.transsion.shorttv.bean.Subject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import zg.c;

public final class ShortTvCategoryViewModel
extends androidx.lifecycle.b {
    private int b;
    private int c;
    private final Lazy d;
    private final Lazy e;

    public ShortTvCategoryViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        this.b = 1;
        this.c = 10;
        object = new a();
        this.d = object = LazyKt.b((Function0)object);
        object = new b();
        this.e = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ b0 c() {
        return ShortTvCategoryViewModel.h();
    }

    public static /* synthetic */ nr.a d() {
        return ShortTvCategoryViewModel.n();
    }

    public static final /* synthetic */ int e(ShortTvCategoryViewModel shortTvCategoryViewModel) {
        return shortTvCategoryViewModel.c;
    }

    public static final /* synthetic */ nr.a f(ShortTvCategoryViewModel shortTvCategoryViewModel) {
        return shortTvCategoryViewModel.l();
    }

    public static final /* synthetic */ void g(ShortTvCategoryViewModel shortTvCategoryViewModel, ShortTvCategoryBean shortTvCategoryBean) {
        shortTvCategoryViewModel.m(shortTvCategoryBean);
    }

    private static final b0 h() {
        b0 b02 = new b0();
        return b02;
    }

    private final nr.a l() {
        return (nr.a)this.d.getValue();
    }

    private final void m(ShortTvCategoryBean shortTvCategoryBean) {
        Object object;
        if (shortTvCategoryBean != null && (object = shortTvCategoryBean.getList()) != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                int n8;
                Object object2 = (ShortTvCategoryItemBean)object.next();
                Object object3 = ((ShortTvCategoryItemBean)object2).getSubject();
                if (object3 != null) {
                    object3 = ((Subject)object3).getOps();
                } else {
                    n8 = 0;
                    object3 = null;
                }
                if (object3 != null && (n8 = object3.length()) != 0 || (object2 = ((ShortTvCategoryItemBean)object2).getSubject()) == null) continue;
                object3 = shortTvCategoryBean.getOps();
                ((Subject)object2).setOps((String)object3);
            }
        }
    }

    private static final nr.a n() {
        return (nr.a)zg.c.e.a().h(nr.a.class);
    }

    public final void i(String string2) {
        Intrinsics.h(string2, "type");
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        ShortTvCategoryViewModel$getCategoryList$1 shortTvCategoryViewModel$getCategoryList$1 = new ShortTvCategoryViewModel$getCategoryList$1(string2, this, null);
        i.d(n02, i02, null, shortTvCategoryViewModel$getCategoryList$1, 2, null);
    }

    public final b0 j() {
        return (b0)this.e.getValue();
    }

    public final int k() {
        return this.b;
    }

    public final void o(int n8) {
        this.b = n8;
    }
}

