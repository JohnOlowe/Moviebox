/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.adapter;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.category.adapter.l;
import com.transsion.home.category.adapter.m;
import com.transsion.shorttv._channel.model.ShortTvCategoryItemBean;
import com.transsion.shorttv._channel.ui.adapter.b$a;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.bean.SubjectType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class b
extends BaseProviderMultiAdapter
implements i {
    public static final b$a I;
    public static final int J = 1;
    public static final int K = 2;
    public static final int L = 3;
    private final xr.b G;
    private final String H;

    static {
        b$a b$a;
        I = b$a = new b$a(null);
    }

    public b(List object, String string2, xr.b b9, String string3) {
        Intrinsics.h(object, "datas");
        Intrinsics.h(string2, "pageName");
        super((List)object);
        this.G = b9;
        this.H = string3;
        object = new m(string2);
        this.F1((BaseItemProvider)object);
        object = new l();
        this.F1((BaseItemProvider)object);
    }

    public void B0(BaseViewHolder baseViewHolder) {
        Object object = "holder";
        Intrinsics.h(baseViewHolder, (String)object);
        super.B0(baseViewHolder);
        xr.b b9 = this.G;
        if (b9 != null) {
            object = this.getRecyclerView().getLayoutManager();
            Intrinsics.f(object, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            Object object2 = object;
            object2 = (LinearLayoutManager)object;
            int n8 = baseViewHolder.getAdapterPosition();
            int n9 = 8;
            boolean bl = true;
            xr.b.h(b9, (LinearLayoutManager)object2, n8, bl, false, n9, null);
        }
    }

    protected int N1(List object, int n8) {
        String string2 = "data";
        Intrinsics.h(object, string2);
        object = ((ShortTvCategoryItemBean)object.get(n8)).getSubject();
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

