/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.adapter;

import android.content.Context;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.search.adapter.b$a;
import com.transsion.search.bean.SearchSubject;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import oq.a;
import oq.d;
import r6.i;

public final class b
extends BaseProviderMultiAdapter
implements i {
    public static final b$a G;
    public static final int H = 0;
    public static final int I = 1;
    private static String J;

    static {
        b$a b$a;
        G = b$a = new b$a(null);
        J = "";
    }

    public b(Context object, List object2) {
        Intrinsics.h(object, "context");
        Intrinsics.h(object2, "datas");
        super((List)object2);
        object2 = new d((Context)object);
        this.F1((BaseItemProvider)object2);
        object = new a();
        this.F1((BaseItemProvider)object);
    }

    public static final /* synthetic */ String Q1() {
        return J;
    }

    public static final /* synthetic */ void R1(String string2) {
        J = string2;
    }

    protected int N1(List list2, int n8) {
        Intrinsics.h(list2, "data");
        return ((SearchSubject)list2.get(n8)).getViewType();
    }
}

