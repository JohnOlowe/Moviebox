/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetailapi.SubjectType;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.bean.SeasonListBean;
import java.util.List;
import jn.f;
import kotlin.jvm.internal.Intrinsics;

public final class s
extends BaseQuickAdapter {
    private final Integer F;

    public s(Integer n8) {
        int n9 = R$layout.item_download_sel_dialog;
        super(n9, null, 2, null);
        this.F = n8;
    }

    private final void D1(BaseViewHolder object, boolean bl) {
        ((RecyclerView$b0)object).itemView.setSelected(bl);
        int n8 = R$id.tv_name;
        View view = ((BaseViewHolder)object).getView(n8);
        int n9 = 8;
        int n10 = !bl ? 0 : n9;
        view.setVisibility(n10);
        n8 = R$id.tv_name_selected;
        object = ((BaseViewHolder)object).getView(n8);
        if (bl) {
            n9 = 0;
        }
        ((View)object).setVisibility(n9);
    }

    protected void B1(BaseViewHolder baseViewHolder, SeasonListBean object) {
        int n8;
        int n82 = 0;
        int n9 = 1;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(object, "item");
        boolean n10 = ((SeasonListBean)object).isSelected();
        this.D1(baseViewHolder, n10);
        Object object2 = this.F;
        SubjectType subjectType = SubjectType.EDUCATION;
        int n11 = subjectType.getValue();
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == n11) {
            object2 = this.getContext();
            n11 = R$string.download_video_detail_unit_index;
            int n13 = ((SeasonListBean)object).getSeason();
            object = f.a(n13);
            Object[] objectArray = new Object[n9];
            objectArray[0] = object;
            object = ((Context)object2).getString(n11, objectArray);
            Intrinsics.e(object);
        } else {
            object2 = this.getContext();
            n11 = R$string.download_video_detail_season_index;
            int n12 = ((SeasonListBean)object).getSeason();
            object = f.a(n12);
            Object[] objectArray = new Object[n9];
            objectArray[0] = object;
            object = ((Context)object2).getString(n11, objectArray);
            Intrinsics.e(object);
        }
        n82 = R$id.tv_name;
        baseViewHolder.setText(n82, (CharSequence)object);
        n82 = R$id.tv_name_selected;
        baseViewHolder.setText(n82, (CharSequence)object);
    }

    protected void C1(BaseViewHolder baseViewHolder, SeasonListBean serializable, List list2) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(serializable, "item");
        String string2 = "payloads";
        Intrinsics.h(list2, string2);
        super.G(baseViewHolder, serializable, list2);
        boolean bl = list2.isEmpty();
        if (bl) {
            return;
        }
        int n8 = list2.size() + -1;
        serializable = list2.get(n8);
        boolean bl2 = serializable instanceof Boolean;
        if (bl2) {
            serializable = (Boolean)serializable;
            boolean bl3 = (Boolean)serializable;
            this.D1(baseViewHolder, bl3);
        }
    }
}

