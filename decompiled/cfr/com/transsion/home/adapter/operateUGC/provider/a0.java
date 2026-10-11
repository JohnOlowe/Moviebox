/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.operateUGC.provider.RoomUGCProvider;
import com.transsion.home.adapter.operateUGC.provider.RoomUGCProvider$PostAdapter;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RoomEntranceResponse;
import kotlin.jvm.functions.Function1;

public final class a0
implements Function1 {
    public final /* synthetic */ OperateItem a;
    public final /* synthetic */ BaseViewHolder b;
    public final /* synthetic */ RoomUGCProvider$PostAdapter c;
    public final /* synthetic */ RoomUGCProvider d;

    public /* synthetic */ a0(OperateItem operateItem, BaseViewHolder baseViewHolder, RoomUGCProvider$PostAdapter roomUGCProvider$PostAdapter, RoomUGCProvider roomUGCProvider) {
        this.a = operateItem;
        this.b = baseViewHolder;
        this.c = roomUGCProvider$PostAdapter;
        this.d = roomUGCProvider;
    }

    public final Object invoke(Object object) {
        OperateItem operateItem = this.a;
        BaseViewHolder baseViewHolder = this.b;
        RoomUGCProvider$PostAdapter roomUGCProvider$PostAdapter = this.c;
        RoomUGCProvider roomUGCProvider = this.d;
        object = (RoomEntranceResponse)object;
        return RoomUGCProvider.y(operateItem, baseViewHolder, roomUGCProvider$PostAdapter, roomUGCProvider, (RoomEntranceResponse)object);
    }
}

