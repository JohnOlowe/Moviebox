/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.shorttv.ui.adapter.provider.a;
import com.transsion.shorttv.ui.adapter.provider.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class h
extends BaseProviderMultiAdapter
implements i {
    private final String G;
    private final boolean H;

    public h(String object, boolean bl) {
        Intrinsics.h(object, "pageName");
        super(null, 1, null);
        this.G = object;
        this.H = bl;
        BaseItemProvider baseItemProvider = new a((String)object);
        this.F1(baseItemProvider);
        super((String)object, bl);
        this.F1(baseItemProvider);
        object = new b();
        this.F1((BaseItemProvider)object);
    }

    protected int N1(List object, int n8) {
        String string2 = "data";
        Intrinsics.h(object, string2);
        object = (xs.a)CollectionsKt.l0((List)object, n8);
        int n9 = object != null ? ((xs.a)object).d() : -1;
        return n9;
    }

    public final int Q1() {
        boolean bl;
        Object object = this.getData();
        ArrayList arrayList = new ArrayList();
        object = object.iterator();
        while (bl = object.hasNext()) {
            Object e9 = object.next();
            Object object2 = e9;
            object2 = (xs.a)e9;
            int n8 = ((xs.a)object2).d();
            if (n8 != 0) continue;
            arrayList.add(e9);
        }
        return arrayList.size();
    }

    public final String R1() {
        return this.G;
    }

    public final boolean S1() {
        return this.H;
    }
}

