/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import android.app.Application;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.transsion.home.viewmodel.UGCFilmListViewModel$a;
import com.transsion.home.viewmodel.UGCFilmListViewModel$getFilmList$1;
import com.transsion.moviedetailapi.bean.Pager;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import ol.b;
import zg.c;

public final class UGCFilmListViewModel
extends androidx.lifecycle.b {
    public static final UGCFilmListViewModel$a j;
    public static final int k;
    private final b b;
    private String c;
    private int d;
    private Pager e;
    private boolean f;
    private final b0 g;
    private final b0 h;
    private boolean i;

    static {
        UGCFilmListViewModel$a uGCFilmListViewModel$a;
        j = uGCFilmListViewModel$a = new UGCFilmListViewModel$a(null);
        k = 8;
    }

    public UGCFilmListViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        this.b = object = (b)zg.c.e.a().h(b.class);
        this.c = "";
        this.d = 1;
        this.g = object = new b0();
        this.h = object = new b0();
    }

    public static final /* synthetic */ String c(UGCFilmListViewModel uGCFilmListViewModel) {
        return uGCFilmListViewModel.c;
    }

    public static final /* synthetic */ boolean d(UGCFilmListViewModel uGCFilmListViewModel) {
        return uGCFilmListViewModel.i;
    }

    public static final /* synthetic */ Pager e(UGCFilmListViewModel uGCFilmListViewModel) {
        return uGCFilmListViewModel.e;
    }

    public static final /* synthetic */ b f(UGCFilmListViewModel uGCFilmListViewModel) {
        return uGCFilmListViewModel.b;
    }

    public static final /* synthetic */ void g(UGCFilmListViewModel uGCFilmListViewModel, boolean bl) {
        uGCFilmListViewModel.i = bl;
    }

    public static final /* synthetic */ void h(UGCFilmListViewModel uGCFilmListViewModel, Pager pager) {
        uGCFilmListViewModel.e = pager;
    }

    private final void i(int n8) {
        a$a a$a = a.a;
        String string2 = this.c;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("getFilmList: start loading, page=");
        charSequence.append(n8);
        charSequence.append(", filmType=");
        charSequence.append(string2);
        charSequence = charSequence.toString();
        a$a.f(a$a, "FilmListViewModel", (String)charSequence, false, 4, null);
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        UGCFilmListViewModel$getFilmList$1 uGCFilmListViewModel$getFilmList$1 = new UGCFilmListViewModel$getFilmList$1(this, n8, null);
        kotlinx.coroutines.i.d(n02, i02, null, uGCFilmListViewModel$getFilmList$1, 2, null);
    }

    public final b0 j() {
        return this.h;
    }

    public final b0 k() {
        return this.g;
    }

    public final boolean l() {
        boolean bl;
        Serializable serializable = this.e;
        if (serializable != null) {
            serializable = serializable.getHasMore();
            Boolean bl2 = Boolean.TRUE;
            bl = Intrinsics.c(serializable, bl2);
        } else {
            bl = false;
            serializable = null;
        }
        return bl;
    }

    public final void m(String string2) {
        Intrinsics.h(string2, "filmType");
        this.c = string2;
        a$a a$a = a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("init: filmType=");
        stringBuilder.append(string2);
        String string3 = stringBuilder.toString();
        a$a.f(a$a, "FilmListViewModel", string3, false, 4, null);
    }

    public final boolean n() {
        return this.f;
    }

    public final void o() {
        int n8;
        int n9;
        Object object = this.e;
        StringBuilder stringBuilder = null;
        if (object != null) {
            object = ((Pager)object).getNextPage();
        } else {
            n9 = 0;
            object = null;
        }
        if (object != null && (n8 = object.length()) != 0) {
            a$a a$a = a.a;
            stringBuilder = new StringBuilder();
            String string2 = "loadMore: load nextPage=";
            stringBuilder.append(string2);
            stringBuilder.append((String)object);
            String string3 = stringBuilder.toString();
            int n10 = 4;
            String string4 = "FilmListViewModel";
            a$a.f(a$a, string4, string3, false, n10, null);
            stringBuilder = null;
            this.f = false;
            object = StringsKt.v((String)object);
            n9 = object != null ? (Integer)object : 1;
            this.i(n9);
            return;
        }
        a$a.z(a.a, "FilmListViewModel", "loadMore: nextPage is null or empty, cannot load more", false, 4, null);
        this.g.n(null);
    }

    public final void p() {
        int n8;
        a$a.f(a.a, "FilmListViewModel", "refresh: reset page to 1 and load first page", false, 4, null);
        this.d = n8 = 1;
        this.e = null;
        this.f = n8;
        this.i(n8);
    }
}

