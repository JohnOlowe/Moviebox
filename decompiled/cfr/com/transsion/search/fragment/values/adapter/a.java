/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.values.adapter;

import android.content.Context;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.search.bean.SearchSubject;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import oq.d;
import r6.i;

public final class a
extends BaseProviderMultiAdapter
implements i {
    public a(Context object) {
        Intrinsics.h(object, "context");
        super(null, 1, null);
        d d9 = new d((Context)object);
        this.F1(d9);
        object = new oq.a();
        this.F1((BaseItemProvider)object);
    }

    protected int N1(List list2, int n8) {
        Intrinsics.h(list2, "data");
        return ((SearchSubject)list2.get(n8)).getViewType();
    }
}

