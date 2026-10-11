/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.adapter;

import androidx.fragment.app.Fragment;
import bp.b0;
import bp.c0;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.ui.adapter.l$a;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class l
extends BaseProviderMultiAdapter
implements i {
    public static final l$a G;
    public static final int H = 1;
    public static final int I = 2;

    static {
        l$a l$a;
        G = l$a = new l$a(null);
    }

    public l(List object, Fragment fragment, String string2, String string3, boolean bl) {
        Intrinsics.h(object, "dataList");
        Intrinsics.h(fragment, "fragment");
        object = CollectionsKt.U0((Collection)object);
        super((List)object);
        object = new c0(fragment, string2, string3, bl);
        this.F1((BaseItemProvider)object);
        object = new b0();
        this.F1((BaseItemProvider)object);
    }

    protected int N1(List object, int n8) {
        String string2 = "data";
        Intrinsics.h(object, string2);
        object = ((Subject)object.get(n8)).getNonAdDelegate();
        int n9 = object == null ? 1 : 2;
        return n9;
    }
}

