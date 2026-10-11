/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.adapter;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv._channel.ui.adapter.d;
import com.transsion.shorttv._channel.ui.adapter.e$a;
import com.transsion.shorttv.bean.Subject;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import r6.i;
import rr.c;
import xr.b;

public final class e
extends BaseProviderMultiAdapter
implements i {
    public static final e$a I;
    public static final int J = 1;
    public static final int K = 2;
    private final b G;
    private final Lazy H;

    static {
        e$a e$a;
        I = e$a = new e$a(null);
    }

    public e(List object, b b9) {
        Intrinsics.h(object, "datas");
        super((List)object);
        this.G = b9;
        object = new d();
        this.H = object = LazyKt.b((Function0)object);
        object = this.R1();
        this.F1((BaseItemProvider)object);
        object = new c();
        this.F1((BaseItemProvider)object);
    }

    public static /* synthetic */ rr.d Q1() {
        return e.S1();
    }

    private final rr.d R1() {
        return (rr.d)this.H.getValue();
    }

    private static final rr.d S1() {
        rr.d d9 = new rr.d();
        return d9;
    }

    public void B0(BaseViewHolder object) {
        String string2 = "holder";
        Intrinsics.h(object, string2);
        super.B0((BaseViewHolder)object);
        int n8 = ((RecyclerView$b0)object).getBindingAdapterPosition();
        b b9 = this.G;
        if (b9 != null) {
            object = this.getRecyclerView().getLayoutManager();
            string2 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager";
            Intrinsics.f(object, string2);
            Object object2 = object;
            object2 = (LinearLayoutManager)object;
            int n9 = 8;
            boolean bl = true;
            b.h(b9, (LinearLayoutManager)object2, n8, bl, false, n9, null);
        }
    }

    protected int N1(List object, int n8) {
        String string2 = "data";
        Intrinsics.h(object, string2);
        object = ((Subject)object.get(n8)).getNonAdDelegate();
        if (object != null) {
            return 2;
        }
        return 1;
    }

    public final void T1(boolean bl) {
        this.R1().z(bl);
    }
}

