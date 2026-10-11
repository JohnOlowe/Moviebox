/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import aq.i;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.home.adapter.trending.provider.RoomProvider$PostAdapter$PostItemProvider;
import com.transsion.home.adapter.trending.provider.RoomProvider$PostAdapter$a;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RoomProvider$PostAdapter
extends BaseProviderMultiAdapter {
    public static final int G = 8;

    public RoomProvider$PostAdapter(String string2, i object) {
        Intrinsics.h(object, "trendingRoomsViewModel");
        super(null, 1, null);
        RoomProvider$PostAdapter$PostItemProvider roomProvider$PostAdapter$PostItemProvider = new RoomProvider$PostAdapter$PostItemProvider(string2, (i)object);
        this.F1(roomProvider$PostAdapter$PostItemProvider);
        object = new RoomProvider$PostAdapter$a(string2);
        this.F1((BaseItemProvider)object);
    }

    public /* synthetic */ RoomProvider$PostAdapter(String string2, i i8, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            string2 = null;
        }
        this(string2, i8);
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

