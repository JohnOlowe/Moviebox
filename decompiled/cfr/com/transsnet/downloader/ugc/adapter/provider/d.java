/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.adapter.provider;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.StaggeredGridLayoutManager$b;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter$ItemType;
import com.transsnet.downloader.ugc.adapter.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class d
extends BaseItemProvider {
    private final Function0 e;
    private View f;

    public d(Function0 function0) {
        this.e = function0;
    }

    public int l() {
        return UGCDownloadStaggeredAdapter$ItemType.EMPTY.ordinal();
    }

    public int m() {
        return R$layout.adapter_ugc_empty_item;
    }

    public void y(BaseViewHolder object, c object2) {
        Intrinsics.h(object, "helper");
        Object object3 = "item";
        Intrinsics.h(object2, (String)object3);
        object2 = ((RecyclerView$b0)object).itemView.getLayoutParams();
        boolean bl = object2 instanceof StaggeredGridLayoutManager$b;
        if (bl) {
            object2 = (StaggeredGridLayoutManager$b)object2;
            bl = true;
            ((StaggeredGridLayoutManager$b)object2).c(bl);
        }
        object = ((RecyclerView$b0)object).itemView;
        int n8 = object instanceof ViewGroup;
        bl = false;
        object3 = null;
        object = n8 != 0 ? (ViewGroup)object : null;
        if (object == null) {
            return;
        }
        n8 = ((ViewGroup)object).getChildCount();
        if (n8 == 0) {
            object2 = this.f;
            if (object2 == null) {
                object2 = this.e;
                if (object2 != null) {
                    object2 = (View)object2.invoke();
                } else {
                    n8 = 0;
                    object2 = null;
                }
                this.f = object2;
            }
            if ((object2 = this.f) != null) {
                int n9;
                ViewParent viewParent = ((View)object2).getParent();
                if (viewParent != null) {
                    viewParent = ((View)object2).getParent();
                    n9 = viewParent instanceof ViewGroup;
                    if (n9 != 0) {
                        object3 = viewParent;
                        object3 = (ViewGroup)viewParent;
                    }
                    if (object3 != null) {
                        ((ViewGroup)object3).removeView((View)object2);
                    }
                }
                int n10 = -1;
                n9 = -2;
                object3 = new ViewGroup.LayoutParams(n10, n9);
                ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object3);
                ((ViewGroup)object).addView((View)object2);
            }
        }
    }
}

