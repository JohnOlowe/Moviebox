/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.adapter;

import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.subtitle.R$id;
import com.transsion.subtitle.R$layout;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class a
extends BaseQuickAdapter
implements i {
    public a(List list2) {
        Intrinsics.h(list2, "dataList");
        int n8 = R$layout.dialog_audio_lan_list_item;
        super(n8, list2);
    }

    protected void B1(BaseViewHolder object, DubsInfo dubsInfo) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(dubsInfo, "item");
        int n8 = R$id.tv_subtitle;
        TextView textView = (TextView)((BaseViewHolder)object).getView(n8);
        String string2 = dubsInfo.getLanName();
        textView.setText(string2);
        int n9 = dubsInfo.isSelected();
        n9 = n9 != 0 ? R$color.brand_new_50 : R$color.white;
        Resources resources = textView.getResources();
        n9 = resources.getColor(n9);
        textView.setTextColor(n9);
        n8 = R$id.checked;
        object = (ImageView)((BaseViewHolder)object).getView(n8);
        int n10 = dubsInfo.isSelected();
        if (n10 != 0) {
            n10 = 0;
            dubsInfo = null;
        } else {
            n10 = 8;
        }
        ((ImageView)object).setVisibility(n10);
    }
}

