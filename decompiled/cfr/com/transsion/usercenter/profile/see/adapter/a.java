/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.see.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.usercenter.profile.see.adapter.a$a;
import com.transsion.usercenter.profile.see.adapter.a$d;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class a
extends BaseProviderMultiAdapter
implements i {
    public static final a$a G;
    public static final int H = 1;
    public static final int I = 2;
    public static final int J = 3;

    static {
        a$a a$a;
        G = a$a = new a$a(null);
    }

    public a() {
        super(null, 1, null);
        BaseItemProvider baseItemProvider = new a$d();
        this.F1(baseItemProvider);
        super();
        this.F1(baseItemProvider);
        super();
        this.F1(baseItemProvider);
    }

    protected int N1(List list2, int n8) {
        Intrinsics.h(list2, "data");
        return ((n6.a)list2.get(n8)).getItemType();
    }
}

