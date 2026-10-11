/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.suggest;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.transsion.search_pugc.fragment.suggest.e$a;
import er.a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class e
extends BaseProviderMultiAdapter {
    public static final e$a H;
    private String G;

    static {
        e$a e$a;
        H = e$a = new e$a(null);
    }

    public e() {
        super(null, 1, null);
        a a9 = new a();
        this.F1(a9);
        this.G = "";
    }

    protected int N1(List list2, int n8) {
        Intrinsics.h(list2, "data");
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

