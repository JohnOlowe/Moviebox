/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import android.app.Application;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.transsion.home.bean.CategoryBean;
import com.transsion.home.viewmodel.CategoryViewModel$getCategoryList$1;
import com.transsion.home.viewmodel.a;
import com.transsion.home.viewmodel.b;
import com.transsion.moviedetailapi.bean.CategoryItemBean;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import zg.c;

public final class CategoryViewModel
extends androidx.lifecycle.b {
    private int b;
    private int c;
    private final Lazy d;
    private final Lazy e;

    public CategoryViewModel(Application object) {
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
        return CategoryViewModel.h();
    }

    public static /* synthetic */ ol.b d() {
        return CategoryViewModel.n();
    }

    public static final /* synthetic */ int e(CategoryViewModel categoryViewModel) {
        return categoryViewModel.c;
    }

    public static final /* synthetic */ ol.b f(CategoryViewModel categoryViewModel) {
        return categoryViewModel.l();
    }

    public static final /* synthetic */ void g(CategoryViewModel categoryViewModel, CategoryBean categoryBean) {
        categoryViewModel.m(categoryBean);
    }

    private static final b0 h() {
        b0 b02 = new b0();
        return b02;
    }

    private final ol.b l() {
        return (ol.b)this.d.getValue();
    }

    private final void m(CategoryBean categoryBean) {
        Object object;
        if (categoryBean != null && (object = categoryBean.getList()) != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                int n8;
                Object object2 = (CategoryItemBean)object.next();
                Object object3 = ((CategoryItemBean)object2).getSubject();
                if (object3 != null) {
                    object3 = ((Subject)object3).getOps();
                } else {
                    n8 = 0;
                    object3 = null;
                }
                if (object3 != null && (n8 = object3.length()) != 0 || (object2 = ((CategoryItemBean)object2).getSubject()) == null) continue;
                object3 = categoryBean.getOps();
                ((Subject)object2).setOps((String)object3);
            }
        }
    }

    private static final ol.b n() {
        return (ol.b)zg.c.e.a().h(ol.b.class);
    }

    public final void i(String string2) {
        Intrinsics.h(string2, "type");
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        CategoryViewModel$getCategoryList$1 categoryViewModel$getCategoryList$1 = new CategoryViewModel$getCategoryList$1(string2, this, null);
        i.d(n02, i02, null, categoryViewModel$getCategoryList$1, 2, null);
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

