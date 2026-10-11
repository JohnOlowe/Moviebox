/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class m
extends BaseQuickAdapter
implements i {
    public m() {
        int n8 = R$layout.item_download_re_audio;
        super(n8, null, 2, null);
    }

    private final void D1(BaseViewHolder baseViewHolder, boolean bl, DubsInfo dubsInfo) {
        baseViewHolder.itemView.setSelected(bl);
        int n8 = R$id.tv_audio;
        ((TextView)baseViewHolder.getView(n8)).setSelected(bl);
        n8 = R$id.tv_audio_tag;
        ((TextView)baseViewHolder.getView(n8)).setSelected(bl);
    }

    protected void B1(BaseViewHolder baseViewHolder, DubsInfo dubsInfo) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(dubsInfo, "item");
        int n8 = dubsInfo.isSelected();
        this.D1(baseViewHolder, n8 != 0, dubsInfo);
        n8 = R$id.tv_audio;
        String string2 = String.valueOf(dubsInfo.getLanName());
        baseViewHolder.setText(n8, string2);
        n8 = R$id.tv_audio_tag;
        boolean bl = dubsInfo.getOriginal() ^ true;
        baseViewHolder.setGone(n8, bl);
    }

    protected void C1(BaseViewHolder baseViewHolder, DubsInfo dubsInfo, List object) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(dubsInfo, "item");
        String string2 = "payloads";
        Intrinsics.h(object, string2);
        super.G(baseViewHolder, dubsInfo, (List)object);
        int n8 = object.isEmpty();
        if (n8 != 0) {
            return;
        }
        n8 = object.size() + -1;
        if ((n8 = (object = object.get(n8)) instanceof Boolean) != 0) {
            object = (Boolean)object;
            boolean bl = (Boolean)object;
            this.D1(baseViewHolder, bl, dubsInfo);
        }
    }
}

