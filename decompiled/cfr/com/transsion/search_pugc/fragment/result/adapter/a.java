/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search_pugc.constant.ResultCollectItemWrapper;
import com.transsion.search_pugc.fragment.result.provider.b;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class a
extends BaseProviderMultiAdapter
implements i {
    public a() {
        this(false, 1, null);
    }

    public a(boolean bl) {
        super(null, 1, null);
        b b9 = new b(bl);
        this.F1(b9);
        com.transsion.search_pugc.fragment.result.provider.a a9 = new com.transsion.search_pugc.fragment.result.provider.a();
        this.F1(a9);
    }

    public /* synthetic */ a(boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        this(bl);
    }

    public void B0(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.B0(baseViewHolder);
    }

    protected int N1(List list2, int n8) {
        Intrinsics.h(list2, "data");
        return ((ResultCollectItemWrapper)list2.get(n8)).b().ordinal();
    }
}

