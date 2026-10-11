/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.group.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import r6.i;
import zq.a;

public final class c
extends BaseProviderMultiAdapter
implements i {
    public c(List object) {
        Intrinsics.h(object, "datas");
        super((List)object);
        object = new a();
        this.F1((BaseItemProvider)object);
    }

    protected int N1(List list2, int n8) {
        Intrinsics.h(list2, "data");
        return 1;
    }
}

