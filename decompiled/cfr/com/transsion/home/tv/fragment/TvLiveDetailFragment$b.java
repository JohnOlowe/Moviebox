/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.fragment;

import android.view.View;
import com.transsion.base.report.athena.BrowseType;
import com.transsion.home.tv.bean.StreamItem;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.home.tv.fragment.TvLiveDetailFragment;
import hj.i;
import hl.a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.collections.CollectionsKt;

public final class TvLiveDetailFragment$b
implements a {
    final /* synthetic */ TvLiveDetailFragment a;

    TvLiveDetailFragment$b(TvLiveDetailFragment tvLiveDetailFragment) {
        this.a = tvLiveDetailFragment;
    }

    public void a(int n8, long l8, View object) {
        Object object2 = (TvChannelItem)CollectionsKt.l0(TvLiveDetailFragment.C0(this.a).getData(), n8);
        if (object2 == null) {
            return;
        }
        if ((object2 = ((TvChannelItem)object2).getStreams()) != null) {
            boolean bl = false;
            Cloneable cloneable = null;
            if ((object2 = (StreamItem)object2.get(0)) != null && (object2 = ((StreamItem)object2).getUrl()) != null) {
                cloneable = TvLiveDetailFragment.D0(this.a);
                bl = ((HashSet)cloneable).contains(object2);
                if (bl) {
                    return;
                }
                TvLiveDetailFragment.D0(this.a).add(object2);
                cloneable = new HashMap();
                cloneable.put("content_id", object2);
                Object object3 = String.valueOf(++n8);
                cloneable.put("position", object3);
                object3 = i.a;
                object2 = "tv_channel_detail";
                object = BrowseType.CONTENT;
                ((i)object3).E((String)object2, (Map)((Object)cloneable), (BrowseType)((Object)object));
            }
        }
    }
}

