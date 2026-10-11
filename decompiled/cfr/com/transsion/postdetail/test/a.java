/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.test;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.ninegridview.R$id;
import com.transsion.ninegridview.video.NineGridVideoView;
import com.transsion.ninegridview.video.NineGridVideoViewAdapter;
import com.transsion.postdetail.R$layout;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class a
extends BaseQuickAdapter {
    public a(List list2) {
        Intrinsics.h(list2, "datas");
        int n8 = R$layout.adapter_test;
        super(n8, list2);
    }

    protected void B1(BaseViewHolder object, PostSubjectItem list2) {
        Intrinsics.h(object, "holder");
        Object object2 = "item";
        Intrinsics.h(list2, (String)object2);
        int n8 = R$id.nine_grid;
        object = (NineGridVideoView)((BaseViewHolder)object).getViewOrNull(n8);
        if (object != null && (list2 = (list2 = ((PostSubjectItem)((Object)list2)).getMedia()) != null ? ((Media)((Object)list2)).getImage() : null) != null) {
            object2 = list2;
            object2 = list2;
            n8 = object2.isEmpty() ? 1 : 0;
            int n9 = 1;
            if ((n8 ^= n9) == n9) {
                object2 = new NineGridVideoViewAdapter(list2);
                ((NineGridVideoView)object).setAdapter((NineGridVideoViewAdapter)object2);
            }
        }
    }
}

