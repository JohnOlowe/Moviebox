/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.hashtag;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.hashtag.a$a;
import com.transsion.home.adapter.hashtag.a$b;
import com.transsion.home.hashtag.model.HashTagItem;
import com.transsion.home.hashtag.model.HashTagItemType;
import dl.d;
import hl.b;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class a
extends BaseProviderMultiAdapter
implements i {
    public static final int I = 8;
    private final a$a G;
    private final b H;

    public a(a$a a$a, b object) {
        Intrinsics.h(a$a, "callbacks");
        super(null, 1, null);
        this.G = a$a;
        this.H = object;
        object = new d(a$a);
        this.F1((BaseItemProvider)object);
        object = new dl.b(a$a);
        this.F1((BaseItemProvider)object);
    }

    public void B0(BaseViewHolder baseViewHolder) {
        b b9;
        Intrinsics.h(baseViewHolder, "holder");
        super.B0(baseViewHolder);
        int n8 = baseViewHolder.getBindingAdapterPosition();
        RecyclerView$m recyclerView$m = this.getRecyclerView().getLayoutManager();
        boolean bl = recyclerView$m instanceof GridLayoutManager;
        if (bl && (b9 = this.H) != null) {
            recyclerView$m = (LinearLayoutManager)recyclerView$m;
            boolean bl2 = true;
            b9.h((LinearLayoutManager)recyclerView$m, n8, bl2);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected int N1(List object, int n8) {
        String string2 = "data";
        Intrinsics.h(object, string2);
        object = ((HashTagItem)object.get(n8)).getType();
        int[] nArray = a$b.a;
        int n9 = ((Enum)object).ordinal();
        n9 = nArray[n9];
        n8 = 1;
        if (n9 != n8) {
            n8 = 2;
            if (n9 == n8) {
                object = HashTagItemType.HASHTAG_CARD;
                return ((Enum)object).ordinal();
            }
            object = new NoWhenBranchMatchedException();
            throw object;
        }
        object = HashTagItemType.TAGS;
        return ((Enum)object).ordinal();
    }
}

