/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.staff;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.moviedetail.staff.s$a;
import com.transsion.moviedetail.staff.s$b;
import com.transsion.moviedetail.staff.s$d;
import com.transsion.moviedetailapi.bean.Subject;
import hn.a;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

public final class s
extends BaseProviderMultiAdapter {
    public static final s$a H;
    public static final int I = 1;
    public static final int J = 2;
    public static final int K = 3;
    private final Integer G;

    static {
        s$a s$a;
        H = s$a = new s$a(null);
    }

    public s(String object, Integer n8, Function2 function2) {
        Intrinsics.h(function2, "staffScrollCallback");
        super(null, 1, null);
        this.G = n8;
        BaseItemProvider baseItemProvider = new s$b();
        this.F1(baseItemProvider);
        super((String)object, function2);
        this.F1(baseItemProvider);
        object = new s$d(n8);
        this.F1((BaseItemProvider)object);
    }

    protected int N1(List list2, int n8) {
        Intrinsics.h(list2, "data");
        Object e9 = list2.get(n8);
        boolean bl = e9 instanceof Subject;
        if (bl) {
            return 1;
        }
        boolean bl2 = (list2 = list2.get(n8)) instanceof a;
        if (bl2) {
            return 2;
        }
        return 3;
    }
}

