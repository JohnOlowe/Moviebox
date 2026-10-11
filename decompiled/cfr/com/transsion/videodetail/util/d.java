/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.util;

import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.videodetail.VideoDetailViewModel;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class d {
    public static final d a;

    static {
        d d9;
        a = d9 = new d();
    }

    private d() {
    }

    public final List a(VideoDetailViewModel iterator, int n8) {
        Intrinsics.h(iterator, "viewModel");
        Object object = (ResourcesSeasonList)((VideoDetailViewModel)((Object)iterator)).z().f();
        int n9 = 1;
        int n10 = object != null && (object = ((ResourcesSeasonList)object).getSeasons()) != null ? object.size() : n9;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        iterator = (List)((VideoDetailViewModel)((Object)iterator)).s().f();
        if (iterator != null) {
            if (n10 <= n9) {
                iterator = (Collection)((Object)iterator);
                arrayList.addAll((Collection<Object>)((Object)iterator));
            } else {
                iterator = ((Iterable)((Object)iterator)).iterator();
                while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                    object = (VideoDetailMediaSource)iterator.next();
                    n9 = ((VideoDetailMediaSource)object).getSe();
                    if (n9 != n8) continue;
                    arrayList.add(object);
                }
            }
        }
        return arrayList;
    }
}

