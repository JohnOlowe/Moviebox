/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b;
import androidx.lifecycle.u0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.home.bean.ugc.UGCFilterItem;
import com.transsion.home.bean.ugc.UGCFilterResponse;
import com.transsion.home.viewmodel.UGCFilterViewModel$a;
import com.transsion.home.viewmodel.UGCFilterViewModel$getFilterItems$1;
import com.transsion.home.viewmodel.UGCFilterViewModel$getUGCContentList$1;
import com.transsion.home.viewmodel.a0;
import com.transsion.home.viewmodel.b0;
import com.transsion.home.viewmodel.z;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import ol.c;

public final class UGCFilterViewModel
extends b {
    public static final UGCFilterViewModel$a f;
    public static final int g;
    private final Lazy b;
    private final Lazy c;
    private final Lazy d;
    private final c e;

    static {
        UGCFilterViewModel$a uGCFilterViewModel$a;
        f = uGCFilterViewModel$a = new UGCFilterViewModel$a(null);
        g = 8;
    }

    public UGCFilterViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        object = new z();
        this.b = object = LazyKt.b((Function0)object);
        object = new a0();
        this.c = object = LazyKt.b((Function0)object);
        object = new b0();
        this.d = object = LazyKt.b((Function0)object);
        this.e = object = (c)zg.c.e.a().h(c.class);
    }

    public static /* synthetic */ androidx.lifecycle.b0 c() {
        return UGCFilterViewModel.q();
    }

    public static /* synthetic */ androidx.lifecycle.b0 d() {
        return UGCFilterViewModel.p();
    }

    public static /* synthetic */ androidx.lifecycle.b0 e() {
        return UGCFilterViewModel.g();
    }

    public static final /* synthetic */ c f(UGCFilterViewModel uGCFilterViewModel) {
        return uGCFilterViewModel.e;
    }

    private static final androidx.lifecycle.b0 g() {
        androidx.lifecycle.b0 b02 = new androidx.lifecycle.b0();
        return b02;
    }

    private static final androidx.lifecycle.b0 p() {
        androidx.lifecycle.b0 b02 = new androidx.lifecycle.b0();
        return b02;
    }

    private static final androidx.lifecycle.b0 q() {
        androidx.lifecycle.b0 b02 = new androidx.lifecycle.b0();
        return b02;
    }

    public final UGCFilterItem h(String string2) {
        List list2 = (BaseDto)this.k().f();
        UGCFilterItem uGCFilterItem = null;
        if ((list2 = list2 != null && (list2 = (UGCFilterResponse)((BaseDto)((Object)list2)).getData()) != null ? ((UGCFilterResponse)((Object)list2)).getItems() : null) != null) {
            boolean bl;
            list2 = ((Iterable)list2).iterator();
            while (bl = list2.hasNext()) {
                Object e9;
                Object object = e9 = list2.next();
                object = ((UGCFilterItem)e9).getCategoryId();
                boolean bl2 = Intrinsics.c(object, string2);
                if (!bl2) continue;
                uGCFilterItem = e9;
                break;
            }
            uGCFilterItem = uGCFilterItem;
        }
        return uGCFilterItem;
    }

    public final void i(String string2) {
        Intrinsics.h(string2, "category");
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        UGCFilterViewModel$getFilterItems$1 uGCFilterViewModel$getFilterItems$1 = new UGCFilterViewModel$getFilterItems$1(string2, this, null);
        i.d(n02, i02, null, uGCFilterViewModel$getFilterItems$1, 2, null);
    }

    public final LiveData j() {
        return this.k();
    }

    public final androidx.lifecycle.b0 k() {
        return (androidx.lifecycle.b0)this.b.getValue();
    }

    public final androidx.lifecycle.b0 l() {
        return (androidx.lifecycle.b0)this.d.getValue();
    }

    public final void m(String object, int n8, int n9, String object2, Integer n10, Integer n11, Integer n12, String string2, boolean bl) {
        String string3;
        Object object3 = "category";
        Intrinsics.h(object, (String)object3);
        int n13 = object.length();
        if (n13 == 0) {
            object3 = "Education";
            string3 = object3;
        } else {
            string3 = object;
        }
        object3 = u0.a(this);
        i0 i02 = y0.b();
        UGCFilterViewModel$getUGCContentList$1 uGCFilterViewModel$getUGCContentList$1 = new UGCFilterViewModel$getUGCContentList$1(string3, n8, (String)object2, n10, n11, n12, bl, this, n9, string2, null);
        object = object3;
        object2 = uGCFilterViewModel$getUGCContentList$1;
        int n14 = 2;
        i.d((n0)object3, i02, null, uGCFilterViewModel$getUGCContentList$1, n14, null);
    }

    public final LiveData n() {
        return this.o();
    }

    public final androidx.lifecycle.b0 o() {
        return (androidx.lifecycle.b0)this.c.getValue();
    }
}

