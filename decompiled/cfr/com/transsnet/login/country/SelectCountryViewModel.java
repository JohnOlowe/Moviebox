/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.country;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.transsnet.login.country.SelectCountryViewModel$initData$1;
import com.transsnet.login.country.f;
import com.transsnet.login.country.g;
import com.transsnet.loginapi.bean.Country;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import xy.a;

public final class SelectCountryViewModel
extends b {
    private final b0 b;
    private final b0 c;
    private final b0 d;
    private final b0 e;
    private HashMap f;

    public SelectCountryViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        this.b = object = new b0();
        this.c = object = new b0();
        this.d = object = new b0();
        this.e = object = new b0();
        this.l();
    }

    public static /* synthetic */ int c(Country country, Country country2) {
        return SelectCountryViewModel.n(country, country2);
    }

    public static /* synthetic */ int d(Function2 function2, Object object, Object object2) {
        return SelectCountryViewModel.o(function2, object, object2);
    }

    public static final /* synthetic */ void e(SelectCountryViewModel selectCountryViewModel) {
        selectCountryViewModel.m();
    }

    private final Integer g(String object) {
        HashMap hashMap = this.f;
        if (hashMap == null) {
            object = null;
        } else {
            Intrinsics.e(hashMap);
            object = (Integer)hashMap.get(object);
        }
        return object;
    }

    private final String h(String string2) {
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) {
            string2 = null;
        } else {
            bl = false;
            int n8 = 1;
            string2 = string2.substring(0, n8);
            Intrinsics.g(string2, "substring(...)");
            Object object = Locale.getDefault();
            String string3 = "getDefault(...)";
            Intrinsics.g(object, string3);
            string2 = string2.toUpperCase((Locale)object);
            object = "toUpperCase(...)";
            Intrinsics.g(string2, (String)object);
        }
        return string2;
    }

    private final void l() {
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        SelectCountryViewModel$initData$1 selectCountryViewModel$initData$1 = new SelectCountryViewModel$initData$1(this, null);
        i.d(n02, i02, null, selectCountryViewModel$initData$1, 2, null);
    }

    private final void m() {
        Object object = yy.b.b();
        Object object2 = this.b();
        object = ((yy.b)object).a((Context)object2);
        Intrinsics.g(object, "getCountryList_toArrayList(...)");
        object2 = new f();
        g g9 = new g((Function2)object2);
        CollectionsKt.A((List)object, g9);
        this.p((List)object);
    }

    private static final int n(Country country, Country country2) {
        Intrinsics.h(country, "obj");
        return country.compareTo(country2);
    }

    private static final int o(Function2 function2, Object object, Object object2) {
        return ((Number)function2.invoke(object, object2)).intValue();
    }

    private final void p(List object) {
        boolean bl;
        if (object != null && !(bl = object.isEmpty())) {
            Serializable serializable;
            boolean bl2;
            Cloneable cloneable = this.f;
            if (cloneable == null) {
                cloneable = new HashMap();
                this.f = cloneable;
            }
            cloneable = new ArrayList();
            Object object2 = object.iterator();
            int n8 = 0;
            Integer n9 = null;
            while (bl2 = object2.hasNext()) {
                serializable = (Country)object2.next();
                String string2 = ((Country)serializable).getCountry();
                Object object3 = "getCountry(...)";
                Intrinsics.g(string2, (String)object3);
                string2 = this.h(string2);
                boolean bl3 = TextUtils.isEmpty(string2);
                if (!bl3 && !(bl3 = CollectionsKt.b0((Iterable)((Object)cloneable), string2))) {
                    ((Country)serializable).setIndex(string2);
                    Intrinsics.e(string2);
                    cloneable.add(string2);
                    serializable = Integer.valueOf(n8);
                    object3 = this.f;
                    Intrinsics.e(object3);
                    object3.put(string2, serializable);
                }
                ++n8;
            }
            object2 = "#";
            cloneable.add(object2);
            serializable = this.f;
            Intrinsics.e(serializable);
            n9 = n8 += -1;
            serializable.put(object2, n9);
            object2 = this.b;
            ((b0)object2).n(object);
            object = this.c;
            ((b0)object).n(cloneable);
        } else {
            object = this.c;
            bl = false;
            Object var3_4 = null;
            ((b0)object).n(null);
        }
    }

    public final LiveData f() {
        return this.b;
    }

    public final LiveData i() {
        return this.d;
    }

    public final LiveData j() {
        return this.e;
    }

    public final LiveData k() {
        return this.c;
    }

    public final void q(String object) {
        Intrinsics.h(object, "index");
        b0 b02 = this.d;
        object = this.g((String)object);
        b02.q(object);
    }

    public final void r(Country country) {
        if (country != null) {
            b0 b02 = this.e;
            a a9 = new a(country);
            b02.q(a9);
        }
    }
}

