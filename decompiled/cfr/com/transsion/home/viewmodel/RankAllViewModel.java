/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.home.bean.RankAllData;
import com.transsion.home.viewmodel.RankAllViewModel$startRequest$1;
import com.transsion.moviedetailapi.bean.Subject;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import ol.d;
import zg.c;

public final class RankAllViewModel
extends t0 {
    private final b0 a;
    private final b0 b;
    private int c;
    private final d d;
    private String e;
    private int f;
    private String g;

    public RankAllViewModel() {
        Object object = new b0();
        this.a = object;
        object = new b0();
        this.b = object;
        this.c = 1;
        this.d = object = (d)zg.c.e.a().h(d.class);
    }

    public static final /* synthetic */ String b(RankAllViewModel rankAllViewModel) {
        return rankAllViewModel.e;
    }

    public static final /* synthetic */ int c(RankAllViewModel rankAllViewModel) {
        return rankAllViewModel.c;
    }

    public static final /* synthetic */ String d(RankAllViewModel rankAllViewModel) {
        return rankAllViewModel.g;
    }

    public static final /* synthetic */ d e(RankAllViewModel rankAllViewModel) {
        return rankAllViewModel.d;
    }

    public static final /* synthetic */ int f(RankAllViewModel rankAllViewModel) {
        return rankAllViewModel.f;
    }

    public static final /* synthetic */ void g(RankAllViewModel rankAllViewModel, RankAllData rankAllData) {
        rankAllViewModel.m(rankAllData);
    }

    public static final /* synthetic */ void h(RankAllViewModel rankAllViewModel, int n8) {
        rankAllViewModel.c = n8;
    }

    private final void m(RankAllData iterator) {
        int n8;
        String string2 = iterator != null ? ((RankAllData)((Object)iterator)).getOps() : null;
        if (string2 != null && (n8 = string2.length()) != 0 && iterator != null && (iterator = ((RankAllData)((Object)iterator)).getSubjects()) != null) {
            iterator = ((Iterable)((Object)iterator)).iterator();
            while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                int n9;
                Subject subject = (Subject)iterator.next();
                String string3 = subject.getOps();
                if (string3 != null && (n9 = string3.length()) != 0) continue;
                subject.setOps(string2);
            }
        }
    }

    private final void n(boolean bl) {
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        RankAllViewModel$startRequest$1 rankAllViewModel$startRequest$1 = new RankAllViewModel$startRequest$1(bl, this, null);
        i.d(n02, i02, null, rankAllViewModel$startRequest$1, 2, null);
    }

    public final b0 i() {
        return this.b;
    }

    public final b0 j() {
        return this.a;
    }

    public final void k(String string2, int n8, String string3) {
        this.e = string2;
        this.f = n8;
        this.g = string3;
        this.c = 1;
        this.n(false);
    }

    public final void l() {
        this.n(true);
    }
}

