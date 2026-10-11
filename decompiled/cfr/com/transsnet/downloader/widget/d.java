/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.widget.e;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class d
extends BaseQuickAdapter {
    public d() {
        int n8 = R$layout.item_download_re_resolution;
        super(n8, null, 2, null);
    }

    private final void D1(BaseViewHolder object, boolean bl) {
        ((RecyclerView$b0)object).itemView.setSelected(bl);
        int n8 = R$id.tv_resolution;
        View view = ((BaseViewHolder)object).getView(n8);
        int n9 = 8;
        int n10 = !bl ? 0 : n9;
        view.setVisibility(n10);
        n8 = R$id.tv_resolution_selected;
        object = ((BaseViewHolder)object).getView(n8);
        if (bl) {
            n9 = 0;
        }
        ((View)object).setVisibility(n9);
    }

    protected void B1(BaseViewHolder baseViewHolder, e object) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(object, "item");
        boolean n8 = ((e)object).b();
        this.D1(baseViewHolder, n8);
        int n9 = R$id.tv_resolution;
        String string2 = ((e)object).a();
        baseViewHolder.setText(n9, string2);
        int n10 = R$id.tv_resolution_selected;
        object = ((e)object).a();
        baseViewHolder.setText(n10, (CharSequence)object);
    }

    protected void C1(BaseViewHolder baseViewHolder, e object, List list2) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(object, "item");
        String string2 = "payloads";
        Intrinsics.h(list2, string2);
        super.G(baseViewHolder, object, list2);
        boolean bl = list2.isEmpty();
        if (bl) {
            return;
        }
        int n8 = list2.size() + -1;
        object = list2.get(n8);
        boolean bl2 = object instanceof Boolean;
        if (bl2) {
            object = (Boolean)object;
            boolean bl3 = (Boolean)object;
            this.D1(baseViewHolder, bl3);
        }
    }
}

