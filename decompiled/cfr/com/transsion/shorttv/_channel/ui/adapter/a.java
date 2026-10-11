/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.adapter;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv._channel.ui.adapter.a$a;
import com.transsion.shorttv.bean.Staff;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import r6.i;
import rr.b;

public final class a
extends BaseProviderMultiAdapter
implements i {
    public static final a$a H;
    public static final int I = 1;
    public static final int J = 2;
    private final xr.b G;

    static {
        a$a a$a;
        H = a$a = new a$a(null);
    }

    public a(List object, xr.b b9) {
        Intrinsics.h(object, "datas");
        super((List)object);
        this.G = b9;
        object = new b();
        this.F1((BaseItemProvider)object);
        object = new rr.a();
        this.F1((BaseItemProvider)object);
    }

    public void B0(BaseViewHolder object) {
        String string2 = "holder";
        Intrinsics.h(object, string2);
        super.B0((BaseViewHolder)object);
        int n8 = ((RecyclerView$b0)object).getBindingAdapterPosition();
        xr.b b9 = this.G;
        if (b9 != null) {
            object = this.getRecyclerView().getLayoutManager();
            string2 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager";
            Intrinsics.f(object, string2);
            Object object2 = object;
            object2 = (LinearLayoutManager)object;
            int n9 = 8;
            boolean bl = true;
            xr.b.h(b9, (LinearLayoutManager)object2, n8, bl, false, n9, null);
        }
    }

    protected int N1(List object, int n8) {
        String string2 = "data";
        Intrinsics.h(object, string2);
        object = ((Staff)object.get(n8)).getNonAdDelegate();
        if (object != null) {
            return 2;
        }
        return 1;
    }
}

