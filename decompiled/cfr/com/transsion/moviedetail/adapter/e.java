/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.adapter;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetail.adapter.i;
import com.transsion.moviedetail.adapter.i$a;
import com.transsion.moviedetailapi.bean.RoomEntranceResponse;
import kotlin.jvm.functions.Function1;

public final class e
implements Function1 {
    public final /* synthetic */ BaseViewHolder a;
    public final /* synthetic */ i.a b;
    public final /* synthetic */ i c;

    public /* synthetic */ e(BaseViewHolder baseViewHolder, i.a a9, i i8) {
        this.a = baseViewHolder;
        this.b = a9;
        this.c = i8;
    }

    public final Object invoke(Object object) {
        BaseViewHolder baseViewHolder = this.a;
        i.a a9 = this.b;
        i i8 = this.c;
        object = (RoomEntranceResponse)object;
        return i.z(baseViewHolder, a9, i8, (RoomEntranceResponse)object);
    }
}

