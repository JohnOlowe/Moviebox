/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.adapter;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import dk.a;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oh.b;
import r6.i;

public final class c
extends BaseQuickAdapter
implements i {
    private final boolean F;
    private final int G;
    private final int H;

    public c(List list2, boolean bl) {
        int n8;
        Intrinsics.h(list2, "dataList");
        int n9 = R$layout.item_local_video_middle_ep;
        super(n9, list2);
        this.F = bl;
        this.G = n8 = y.e();
        this.H = n8 = a.b(8);
    }

    public /* synthetic */ c(List list2, boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            bl = false;
        }
        this(list2, bl);
    }

    private final void D1(BaseViewHolder baseViewHolder, boolean bl) {
        int n8 = R$id.tv_title_selected;
        View view = baseViewHolder.getView(n8);
        int n9 = 8;
        int n10 = bl ? 0 : n9;
        view.setVisibility(n10);
        n8 = R$id.tv_size_selected;
        view = baseViewHolder.getView(n8);
        n10 = bl ? 0 : n9;
        view.setVisibility(n10);
        n8 = R$id.tv_title;
        view = baseViewHolder.getView(n8);
        n10 = !bl ? 0 : n9;
        view.setVisibility(n10);
        n8 = R$id.tv_size;
        view = baseViewHolder.getView(n8);
        if (!bl) {
            n9 = 0;
        }
        view.setVisibility(n9);
        baseViewHolder.itemView.setSelected(bl);
    }

    protected void B1(BaseViewHolder baseViewHolder, DownloadBean downloadBean) {
        int n8;
        int n9;
        Intrinsics.h(baseViewHolder, "holder");
        Object object = "item";
        Intrinsics.h(downloadBean, (String)object);
        int n10 = this.F;
        if (n10 == 0) {
            object = baseViewHolder.itemView.getLayoutParams();
            n9 = this.G;
            n8 = this.H;
            int n11 = n8 * 6;
            ((ViewGroup.LayoutParams)object).width = n9 = (n9 - n11) / 3 - n8;
        }
        if ((n10 = TextUtils.isEmpty((CharSequence)(object = downloadBean.getSizeFormat()))) != 0) {
            object = downloadBean.getSize();
            if (object != null) {
                long l8 = ((Number)object).longValue();
                n8 = 1;
                object = b.a(l8, n8);
            } else {
                n10 = 0;
                object = null;
            }
        } else {
            object = downloadBean.getSizeFormat();
        }
        n9 = R$id.tv_size;
        ((TextView)baseViewHolder.getView(n9)).setText((CharSequence)object);
        n9 = R$id.tv_size_selected;
        ((TextView)baseViewHolder.getView(n9)).setText((CharSequence)object);
        n10 = R$id.tv_title;
        object = (TextView)baseViewHolder.getView(n10);
        String string2 = downloadBean.getEpName();
        ((TextView)object).setText(string2);
        n10 = R$id.tv_title_selected;
        object = (TextView)baseViewHolder.getView(n10);
        string2 = downloadBean.getEpName();
        ((TextView)object).setText(string2);
        boolean bl = downloadBean.isVideoPlaying();
        this.D1(baseViewHolder, bl);
    }

    protected void C1(BaseViewHolder baseViewHolder, DownloadBean object, List list2) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(object, "item");
        String string2 = "payloads";
        Intrinsics.h(list2, string2);
        super.G(baseViewHolder, object, list2);
        int bl = list2.size() + -1;
        object = list2.get(bl);
        boolean bl2 = object instanceof Boolean;
        if (bl2) {
            object = (Boolean)object;
            boolean bl3 = (Boolean)object;
            this.D1(baseViewHolder, bl3);
        }
    }
}

