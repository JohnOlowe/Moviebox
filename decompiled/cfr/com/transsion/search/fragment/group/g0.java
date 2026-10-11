/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.group;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.search.bean.SearchSubject;
import com.transsion.search.fragment.group.g0$a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import oq.b;
import r6.i;

public final class g0
extends BaseProviderMultiAdapter
implements i {
    public static final g0$a G;
    private static String H;

    static {
        g0$a g0$a;
        G = g0$a = new g0$a(null);
        H = "";
    }

    public g0(List object) {
        Intrinsics.h(object, "datas");
        super((List)object);
        object = new b();
        this.F1((BaseItemProvider)object);
    }

    public static final /* synthetic */ String Q1() {
        return H;
    }

    public static final /* synthetic */ void R1(String string2) {
        H = string2;
    }

    protected int N1(List list2, int n8) {
        Intrinsics.h(list2, "data");
        return ((SearchSubject)list2.get(n8)).getViewType();
    }
}

