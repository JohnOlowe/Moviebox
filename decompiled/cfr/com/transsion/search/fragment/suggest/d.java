/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.suggest;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.search.bean.SuggestEntity;
import com.transsion.search.fragment.suggest.d$a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class d
extends BaseProviderMultiAdapter {
    public static final d$a H;
    public static final int I = 3;
    public static final int J = 2;
    public static final int K = 1;
    public static final int L;
    private String G;

    static {
        d$a d$a;
        H = d$a = new d$a(null);
    }

    public d() {
        super(null, 1, null);
        BaseItemProvider baseItemProvider = new wq.d();
        this.F1(baseItemProvider);
        super();
        this.F1(baseItemProvider);
        super();
        this.F1(baseItemProvider);
        super();
        this.F1(baseItemProvider);
        this.G = "";
    }

    protected int N1(List object, int n8) {
        int n9;
        int n10;
        String string2 = "data";
        Intrinsics.h(object, string2);
        object = ((SuggestEntity)object.get(n8)).getType();
        if (object != null && (n8 = ((Integer)object).intValue()) == (n10 = 2)) {
            return n10;
        }
        if (object != null && (n8 = ((Integer)object).intValue()) == (n10 = 1)) {
            return n10;
        }
        n8 = 0;
        if (object != null && (n10 = ((Integer)object).intValue()) == 0) {
            return 0;
        }
        if (object != null && (n9 = ((Integer)object).intValue()) == (n10 = 3)) {
            return n10;
        }
        return 0;
    }

    public final String Q1() {
        return this.G;
    }

    public final void R1(String string2) {
        Intrinsics.h(string2, "keyWord");
        this.G = string2;
    }

    public final void S1(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.G = string2;
    }
}

