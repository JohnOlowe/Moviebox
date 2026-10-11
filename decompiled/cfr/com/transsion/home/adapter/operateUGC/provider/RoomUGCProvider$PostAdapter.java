/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.transsion.home.adapter.operateUGC.provider.RoomUGCProvider$PostAdapter$PostItemProvider;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class RoomUGCProvider$PostAdapter
extends BaseProviderMultiAdapter {
    public static final int H = 8;
    private final int G;

    public RoomUGCProvider$PostAdapter(int n8, OperateItem operateItem) {
        super(null, 1, null);
        this.G = n8;
        RoomUGCProvider$PostAdapter$PostItemProvider roomUGCProvider$PostAdapter$PostItemProvider = new RoomUGCProvider$PostAdapter$PostItemProvider(n8, operateItem);
        this.F1(roomUGCProvider$PostAdapter$PostItemProvider);
    }

    /*
     * WARNING - void declaration
     */
    protected int N1(List object, int n8) {
        void var4_7;
        String string2 = "data";
        Intrinsics.h(object, string2);
        object = (PostSubjectItem)object.get(n8);
        boolean n9 = ((PostSubjectItem)object).isMore();
        if (n9) {
            int n10 = 2;
        } else {
            boolean bl = true;
        }
        return (int)var4_7;
    }
}

