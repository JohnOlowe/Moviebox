/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.values.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.search.bean.SearchValuesRelatedCollectionEntity;
import com.transsion.search.fragment.values.adapter.d;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class b
extends BaseProviderMultiAdapter {
    private String G;

    public b() {
        super(null, 1, null);
        BaseItemProvider baseItemProvider = new d();
        this.F1(baseItemProvider);
        super();
        this.F1(baseItemProvider);
        super();
        this.F1(baseItemProvider);
        this.G = "";
    }

    protected int N1(List object, int n8) {
        int n9;
        String string2 = "data";
        Intrinsics.h(object, string2);
        object = (SearchValuesRelatedCollectionEntity)object.get(n8);
        int n10 = ((SearchValuesRelatedCollectionEntity)object).getType();
        n8 = 0;
        if (n10 != 0 && (n10 == (n9 = 1) || n10 == (n9 = 2))) {
            n8 = n9;
        }
        return n8;
    }

    public final String Q1() {
        return this.G;
    }

    public final void R1(String string2) {
        Intrinsics.h(string2, "keyword");
        this.G = string2;
    }
}

