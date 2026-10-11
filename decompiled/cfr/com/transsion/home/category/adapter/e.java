/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.category.adapter;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.category.adapter.d;
import com.transsion.home.category.adapter.e$a;
import com.transsion.home.category.adapter.f;
import com.transsion.home.category.adapter.g;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.CategoryItemBean;
import com.transsion.moviedetailapi.bean.Subject;
import hl.b;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class e
extends BaseProviderMultiAdapter
implements i {
    public static final e$a I;
    public static final int J = 0;
    public static final int K = 1;
    public static final int L = 2;
    public static final int M = 3;
    private final b G;
    private final String H;

    static {
        e$a e$a;
        I = e$a = new e$a(null);
        J = 8;
    }

    public e(List object, String string2, b b9, String string3) {
        Intrinsics.h(object, "datas");
        Intrinsics.h(string2, "pageName");
        super((List)object);
        this.G = b9;
        this.H = string3;
        object = new f(string2);
        this.F1((BaseItemProvider)object);
        boolean bl = Intrinsics.c(string3, "2");
        object = new g(string2, bl);
        this.F1((BaseItemProvider)object);
        object = new d();
        this.F1((BaseItemProvider)object);
    }

    public void B0(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.B0(baseViewHolder);
        b b9 = this.G;
        if (b9 != null) {
            RecyclerView$m recyclerView$m = this.getRecyclerView().getLayoutManager();
            String string2 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager";
            Intrinsics.f(recyclerView$m, string2);
            recyclerView$m = (LinearLayoutManager)recyclerView$m;
            int n8 = baseViewHolder.getAdapterPosition();
            boolean bl = true;
            b9.h((LinearLayoutManager)recyclerView$m, n8, bl);
        }
    }

    protected int N1(List object, int n8) {
        String string2 = "data";
        Intrinsics.h(object, string2);
        object = ((CategoryItemBean)object.get(n8)).getSubject();
        if (object != null) {
            int n9;
            Object object2 = ((Subject)object).getNonAdDelegate();
            if (object2 != null) {
                return 3;
            }
            object = ((Subject)object).getSubjectType();
            object2 = SubjectType.MUSIC;
            n8 = ((SubjectType)((Object)object2)).getValue();
            if (object != null && (n9 = ((Integer)object).intValue()) == n8 || (n9 = (int)(Intrinsics.c(object = this.H, object2 = "3") ? 1 : 0)) != 0 || (n9 = (int)(Intrinsics.c(object = this.H, object2 = "2") ? 1 : 0)) != 0) {
                return 2;
            }
        }
        return 1;
    }
}

