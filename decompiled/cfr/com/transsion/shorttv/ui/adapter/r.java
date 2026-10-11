/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.widget.ShortTvDownloadEpItemView;
import java.util.Collection;
import java.util.List;
import js.e;
import kotlin.jvm.internal.Intrinsics;
import zr.b;

public final class r
extends BaseQuickAdapter {
    private int F;
    private Subject G;

    public r() {
        int n8 = R$layout.short_tv_item_episode;
        super(n8, null, 2, null);
        this.F = -1;
    }

    private final void E1(e e9, BaseViewHolder object) {
        int n8 = R$id.v_ep;
        object = (ShortTvDownloadEpItemView)((BaseViewHolder)object).getView(n8);
        b b9 = b.a;
        Subject subject = this.G;
        ShortTVItem shortTVItem = e9.d();
        n8 = b9.c(subject, shortTVItem) ? 1 : 0;
        ((ShortTvDownloadEpItemView)object).showLockedImg(n8 != 0);
        int n9 = e9.c();
        n8 = this.F;
        if (n9 == n8) {
            n9 = 1;
        } else {
            n9 = 0;
            e9 = null;
        }
        ((ShortTvDownloadEpItemView)object).showPlayingImg(n9 != 0);
    }

    protected void B1(BaseViewHolder baseViewHolder, e e9) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(e9, "item");
        int n8 = R$id.v_ep;
        ShortTvDownloadEpItemView shortTvDownloadEpItemView = (ShortTvDownloadEpItemView)baseViewHolder.getView(n8);
        shortTvDownloadEpItemView.useForEpList();
        int n9 = e9.c();
        shortTvDownloadEpItemView.showIndex(n9);
        this.E1(e9, baseViewHolder);
    }

    protected void C1(BaseViewHolder baseViewHolder, e e9, List list2) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(e9, "item");
        Intrinsics.h(list2, "payloads");
        super.G(baseViewHolder, e9, list2);
        Collection collection = list2;
        collection = list2;
        boolean bl = collection.isEmpty();
        if (!bl) {
            bl = false;
            collection = null;
            boolean bl2 = (list2 = list2.get(0)) instanceof e;
            if (bl2) {
                this.E1(e9, baseViewHolder);
            }
        }
    }

    public final void D1(int n8) {
        int n9;
        e e9;
        int n10;
        int n11;
        Object object;
        block7: {
            int n12 = this.F;
            if (n8 == n12) {
                return;
            }
            object = this.getData().iterator();
            n11 = 0;
            n10 = 0;
            e9 = null;
            while (true) {
                int n13;
                int n14 = object.hasNext();
                n9 = -1;
                if (n14 == 0) break;
                e e10 = (e)object.next();
                n14 = e10.c();
                if (n14 != (n13 = this.F)) {
                    ++n10;
                    continue;
                }
                break block7;
                break;
            }
            n10 = n9;
        }
        this.F = n8;
        if (n10 >= 0) {
            object = (e)this.getData().get(n10);
            this.notifyItemChanged(n10, object);
        }
        object = this.getData().iterator();
        while ((n10 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            e9 = (e)object.next();
            n10 = e9.c();
            if (n10 == n8) {
                n9 = n11;
                break;
            }
            ++n11;
        }
        if (n9 >= 0) {
            e e11 = (e)this.getData().get(n9);
            this.notifyItemChanged(n9, e11);
        }
    }

    public final void F1(Subject subject) {
        this.G = subject;
        this.notifyDataSetChanged();
    }
}

