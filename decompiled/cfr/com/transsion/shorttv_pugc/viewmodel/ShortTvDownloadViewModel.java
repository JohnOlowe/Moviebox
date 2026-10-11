/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.viewmodel;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.shorttv_pugc.bean.ShortTVFavInfo;
import com.transsion.shorttv_pugc.bean.Subject;
import com.transsion.shorttv_pugc.viewmodel.ShortTvDownloadViewModel$a;
import com.transsion.shorttv_pugc.viewmodel.ShortTvDownloadViewModel$favorite$1;
import com.transsion.shorttv_pugc.viewmodel.a;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import ot.c;

public final class ShortTvDownloadViewModel
extends t0 {
    public static final ShortTvDownloadViewModel$a k;
    private final Lazy a;
    private final b0 b;
    private final b0 c;
    private final b0 d;
    private final b0 e;
    private final b0 f;
    private final b0 g;
    private final b0 h;
    private final b0 i;
    private final b0 j;

    static {
        ShortTvDownloadViewModel$a shortTvDownloadViewModel$a;
        k = shortTvDownloadViewModel$a = new ShortTvDownloadViewModel$a(null);
    }

    public ShortTvDownloadViewModel() {
        Object object = new a();
        this.a = object = LazyKt.b((Function0)object);
        this.b = object = new b0();
        this.c = object = new b0();
        this.d = object = new b0();
        this.e = object = new b0();
        this.f = object = new b0();
        this.g = object = new b0();
        this.h = object = new b0();
        this.i = object = new b0();
        this.j = object = new b0();
    }

    public static /* synthetic */ rt.a b() {
        return ShortTvDownloadViewModel.p();
    }

    public static final /* synthetic */ rt.a c(ShortTvDownloadViewModel shortTvDownloadViewModel) {
        return shortTvDownloadViewModel.f();
    }

    private final rt.a f() {
        return (rt.a)this.a.getValue();
    }

    private static final rt.a p() {
        return (rt.a)zg.c.e.a().h(rt.a.class);
    }

    public final void d(Subject subject) {
        ShortTVFavInfo shortTVFavInfo;
        if (subject != null && (shortTVFavInfo = subject.getShortTVFavInfo()) != null) {
            boolean bl = shortTVFavInfo.getHasFavorite();
            n0 n02 = u0.a(this);
            ShortTvDownloadViewModel$favorite$1 shortTvDownloadViewModel$favorite$1 = new ShortTvDownloadViewModel$favorite$1(subject, bl, this, shortTVFavInfo, null);
            int n8 = 3;
            subject = null;
            n0 n03 = n02;
            n02 = null;
            kotlinx.coroutines.i.d(n03, null, null, shortTvDownloadViewModel$favorite$1, n8, null);
        }
    }

    public final b0 e() {
        return this.b;
    }

    public final void g(String string2, int n8, int n9) {
        Intrinsics.h(string2, "subjectId");
    }

    public final b0 h() {
        return this.f;
    }

    public final b0 i() {
        return this.i;
    }

    public final b0 j() {
        return this.h;
    }

    public final b0 k() {
        return this.j;
    }

    public final b0 l() {
        return this.c;
    }

    public final b0 m() {
        return this.d;
    }

    public final b0 n() {
        return this.g;
    }

    public final b0 o() {
        return this.e;
    }

    public final void q(c object) {
        int n8;
        Intrinsics.h(object, "item");
        LinkedHashMap<Integer, Object> linkedHashMap = (LinkedHashMap<Integer, Object>)this.c.f();
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<Integer, Object>();
        }
        if ((n8 = ((c)object).d()) != 0) {
            int n9 = ((c)object).a();
            object = n9;
            linkedHashMap.remove(object);
        } else {
            n8 = ((c)object).a();
            Integer n10 = n8;
            linkedHashMap.put(n10, object);
        }
        this.c.q(linkedHashMap);
    }
}

