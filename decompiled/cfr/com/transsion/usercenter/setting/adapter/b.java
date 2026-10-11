/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.usercenter.setting.adapter.a;
import com.transsion.usercenter.setting.adapter.b$a;
import com.transsion.usercenter.setting.adapter.c;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class b
extends BaseProviderMultiAdapter
implements i {
    public static final b$a G;
    public static final int H = 1;
    public static final int I = 2;

    static {
        b$a b$a;
        G = b$a = new b$a(null);
    }

    public b(List object) {
        Intrinsics.h(object, "dataList");
        object = CollectionsKt.U0((Collection)object);
        super((List)object);
        object = new a();
        this.F1((BaseItemProvider)object);
        object = new c();
        this.F1((BaseItemProvider)object);
    }

    protected int N1(List list2, int n8) {
        String string2 = "data";
        Intrinsics.h(list2, string2);
        int n9 = n8 == 0 ? 1 : 2;
        return n9;
    }
}

