/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class e
extends BaseQuickAdapter {
    public e() {
        int n8 = R$layout.item_download_sel_dialog;
        super(n8, null, 2, null);
    }

    private final void D1(BaseViewHolder object, boolean bl) {
        int n8 = R$id.tv_name_selected;
        View view = ((BaseViewHolder)object).getView(n8);
        int n9 = 8;
        int n10 = bl ? 0 : n9;
        view.setVisibility(n10);
        n8 = R$id.tv_name;
        object = ((BaseViewHolder)object).getView(n8);
        if (!bl) {
            n9 = 0;
        }
        ((View)object).setVisibility(n9);
    }

    protected void B1(BaseViewHolder baseViewHolder, DubsInfo dubsInfo) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(dubsInfo, "item");
        View view = baseViewHolder.itemView;
        boolean bl = dubsInfo.isSelected();
        view.setSelected(bl);
        int n8 = R$id.tv_name;
        view = (TextView)baseViewHolder.getView(n8);
        String string2 = dubsInfo.getLanName();
        String string3 = "";
        if (string2 == null) {
            string2 = string3;
        }
        ((TextView)view).setText(string2);
        n8 = R$id.tv_name_selected;
        view = (TextView)baseViewHolder.getView(n8);
        string2 = dubsInfo.getLanName();
        if (string2 != null) {
            string3 = string2;
        }
        ((TextView)view).setText(string3);
        boolean bl2 = dubsInfo.isSelected();
        this.D1(baseViewHolder, bl2);
    }

    protected void C1(BaseViewHolder baseViewHolder, DubsInfo object, List list2) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(object, "item");
        String string2 = "payloads";
        Intrinsics.h(list2, string2);
        super.G(baseViewHolder, object, list2);
        object = list2;
        object = list2;
        boolean bl = object.isEmpty();
        if (!bl) {
            bl = false;
            object = list2.get(0);
            boolean bl2 = object instanceof Boolean;
            if (bl2) {
                object = (Boolean)object;
                bl = (Boolean)object;
                this.D1(baseViewHolder, bl);
            }
        }
    }
}

