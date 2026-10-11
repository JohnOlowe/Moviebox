/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.base.report.athena.BrowseType;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.tv.bean.StreamItem;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.home.tv.fragment.TVChannelHomeFragment;
import com.transsion.moviedetailapi.bean.PostItemType;
import hj.i;
import hl.a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class TVChannelHomeFragment$b
implements a {
    final /* synthetic */ TVChannelHomeFragment a;

    TVChannelHomeFragment$b(TVChannelHomeFragment tVChannelHomeFragment) {
        this.a = tVChannelHomeFragment;
    }

    public void a(int n8, long l8, View object) {
        HashMap<Object, Object> hashMap;
        boolean bl;
        Object object2 = TVChannelHomeFragment.y0(this.a);
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (object2 = (OperateItem)CollectionsKt.l0((List)object2, n8)) != null && (bl = Intrinsics.c(hashMap = ((OperateItem)object2).getType(), object = PostItemType.TV_CHANNEL_ITEM.getValue())) && (hashMap = ((OperateItem)object2).getTvChannelItem()) != null && (hashMap = ((TvChannelItem)((Object)hashMap)).getStreams()) != null) {
            object = null;
            if ((hashMap = (StreamItem)hashMap.get(0)) != null && (hashMap = ((StreamItem)((Object)hashMap)).getUrl()) != null) {
                Object object3 = TVChannelHomeFragment.z0(this.a);
                boolean bl2 = ((HashSet)object3).contains(hashMap);
                if (bl2) {
                    return;
                }
                TVChannelHomeFragment.z0(this.a).add(hashMap);
                hashMap = new HashMap<Object, Object>();
                object3 = ((OperateItem)object2).getTvChannelItem();
                Object object4 = "";
                if (object3 == null || (object3 = ((TvChannelItem)object3).getStreams()) == null || (object = (StreamItem)object3.get(0)) == null || (object = ((StreamItem)object).getUrl()) == null) {
                    object = object4;
                }
                object3 = "content_id";
                hashMap.put(object3, object);
                object2 = ((OperateItem)object2).getTitle();
                if (object2 != null) {
                    object4 = object2;
                }
                hashMap.put("opt_title", object4);
                Object object5 = String.valueOf(n8);
                hashMap.put("position", object5);
                object5 = i.a;
                object2 = TVChannelHomeFragment.k.a();
                object = BrowseType.CONTENT;
                ((i)object5).E((String)object2, hashMap, (BrowseType)((Object)object));
            }
        }
    }
}

