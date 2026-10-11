/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel.ugcfavorite;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.transsion.postdetail.viewmodel.ugcfavorite.UgcFavoriteViewModel$a;
import com.transsion.postdetail.viewmodel.ugcfavorite.UgcFavoriteViewModel$getUgcVideoFavoriteList$1;
import jq.a;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a$a;
import zg.c;

public final class UgcFavoriteViewModel
extends b {
    public static final UgcFavoriteViewModel$a h;
    private static int i;
    private final b0 b;
    private final b0 c;
    private final a d;
    private String e;
    private String f;
    private boolean g;

    static {
        UgcFavoriteViewModel$a ugcFavoriteViewModel$a;
        h = ugcFavoriteViewModel$a = new UgcFavoriteViewModel$a(null);
        i = 10;
    }

    public UgcFavoriteViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        this.b = object = new b0();
        this.c = object = new b0();
        this.d = object = (a)zg.c.e.a().h(a.class);
    }

    public static final /* synthetic */ int c() {
        return i;
    }

    public static final /* synthetic */ a d(UgcFavoriteViewModel ugcFavoriteViewModel) {
        return ugcFavoriteViewModel.d;
    }

    public final b0 e() {
        return this.b;
    }

    public final void f(String string2, String string3) {
        Intrinsics.h(string2, "page");
        Intrinsics.h(string3, "userId");
        this.e = string2;
        this.f = string3;
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        UgcFavoriteViewModel$getUgcVideoFavoriteList$1 ugcFavoriteViewModel$getUgcVideoFavoriteList$1 = new UgcFavoriteViewModel$getUgcVideoFavoriteList$1(this, string2, string3, null);
        kotlinx.coroutines.i.d(n02, i02, null, ugcFavoriteViewModel$getUgcVideoFavoriteList$1, 2, null);
    }

    public final boolean g() {
        return this.g;
    }

    public final void h(String string2) {
        int n8;
        String string3 = null;
        this.g = false;
        boolean bl = true;
        String string4 = "UgcFavoriteViewModel";
        if (string2 != null && (n8 = string2.length()) != 0) {
            a$a a$a = lg.a.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("loadMore: load nextPage=");
            charSequence.append(string2);
            charSequence = charSequence.toString();
            a$a.c(string4, (String)charSequence, bl);
            string2 = string2.toString();
            string3 = String.valueOf(this.f);
            this.f(string2, string3);
            return;
        }
        lg.a.a.x(string4, "loadMore: nextPage is null or empty, cannot load more", bl);
        this.b.n(null);
    }

    public final void i() {
        Object object = lg.a.a;
        boolean bl = true;
        ((a$a)object).c("UgcFavoriteViewModel", "refresh: reset page to 1 and load first page", bl);
        this.e = object = "1";
        this.g = bl;
        object = String.valueOf(object);
        String string2 = String.valueOf(this.f);
        this.f((String)object, string2);
    }
}

