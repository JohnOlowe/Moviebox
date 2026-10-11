/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.adapter;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ugcvideodetail.R$layout;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class i
extends BaseQuickAdapter {
    /*
     * WARNING - void declaration
     */
    public i(List list2, boolean bl) {
        void var2_5;
        String string2 = "dataList";
        Intrinsics.h(list2, string2);
        if (bl) {
            int n8 = R$layout.item_ugc_imm_video_detail_tag;
        } else {
            int n9 = R$layout.item_ugc_video_detail_tag;
        }
        super((int)var2_5, list2);
    }

    public /* synthetic */ i(List list2, boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            bl = false;
        }
        this(list2, bl);
    }

    protected void B1(BaseViewHolder object, UGCVideoHashTag object2) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        object = ((RecyclerView$b0)object).itemView;
        Intrinsics.f(object, "null cannot be cast to non-null type android.widget.TextView");
        object = (TextView)object;
        object2 = ((UGCVideoHashTag)object2).getTitle();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("#");
        stringBuilder.append((String)object2);
        object2 = stringBuilder.toString();
        ((TextView)object).setText((CharSequence)object2);
    }
}

