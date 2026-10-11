/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.filter;

import android.app.Activity;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$m;
import cl.b;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.home.R$id;
import com.transsion.home.bean.LayoutStyle;
import com.transsion.home.bean.UGCFilterVideoItem;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class a
extends BaseProviderMultiAdapter
implements i {
    public static final int L = 8;
    private final hl.b G;
    private LayoutStyle H;
    private final int I;
    private b J;
    private boolean K;

    public a(List object, hl.b b9, LayoutStyle layoutStyle, int n8, boolean bl) {
        Intrinsics.h(object, "dataList");
        super((List)object);
        this.G = b9;
        this.H = layoutStyle;
        this.I = n8;
        this.K = bl;
        layoutStyle = this.H;
        this.J = object = new b(b9, layoutStyle, n8, bl);
        this.F1((BaseItemProvider)object);
        object = new cl.a(b9);
        this.F1((BaseItemProvider)object);
    }

    public /* synthetic */ a(List list2, hl.b b9, LayoutStyle layoutStyle, int n8, boolean bl, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 0x10) != 0) {
            bl = false;
        }
        this(list2, b9, layoutStyle, n8, bl);
    }

    public void B0(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.B0(baseViewHolder);
        int n8 = baseViewHolder.getBindingAdapterPosition();
        hl.b b9 = this.G;
        if (b9 != null) {
            RecyclerView$m recyclerView$m = this.getRecyclerView().getLayoutManager();
            String string2 = "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager";
            Intrinsics.f(recyclerView$m, string2);
            recyclerView$m = (GridLayoutManager)recyclerView$m;
            boolean bl = true;
            b9.h((LinearLayoutManager)recyclerView$m, n8, bl);
        }
    }

    protected int N1(List object, int n8) {
        String string2 = "data";
        Intrinsics.h(object, string2);
        object = (UGCFilterVideoItem)object.get(n8);
        n8 = ((UGCFilterVideoItem)object).isAd() ? 1 : 0;
        if (n8 != 0) {
            return 4;
        }
        Intrinsics.c(((UGCFilterVideoItem)object).getContent().getTopicType(), "UGC_VIDEO");
        return 1;
    }

    public final int Q1() {
        return this.I;
    }

    public final LayoutStyle R1() {
        return this.H;
    }

    public final boolean S1() {
        return this.K;
    }

    public void T1(BaseViewHolder object) {
        Object object2 = "holder";
        Intrinsics.h(object, (String)object2);
        super.onViewRecycled((RecyclerView$b0)object);
        int n8 = R$id.iv_cover;
        object = (ShapeableImageView)((BaseViewHolder)object).getViewOrNull(n8);
        if (object != null && (object2 = ((View)object).getContext()) != null) {
            object2 = ((View)object).getContext();
            int n9 = object2 instanceof Activity;
            Object object3 = null;
            if (n9 != 0) {
                object2 = (Activity)object2;
            } else {
                n8 = 0;
                object2 = null;
            }
            n9 = 1;
            if (object2 == null || (n8 = (int)(((Activity)object2).isDestroyed() ? 1 : 0)) != n9) {
                object2 = ((View)object).getContext();
                boolean bl = object2 instanceof Activity;
                if (bl) {
                    object3 = object2;
                    object3 = (Activity)object2;
                }
                if (object3 == null || (n8 = (int)(((Activity)object3).isFinishing() ? 1 : 0)) != n9) {
                    object2 = Glide.with(((View)object).getContext());
                    ((RequestManager)object2).clear((View)object);
                }
            }
        }
    }

    public final void U1(boolean bl) {
        this.K = bl;
        b b9 = this.J;
        if (b9 != null) {
            b9.z(bl);
        }
        int n8 = this.getData().size();
        this.notifyItemRangeChanged(0, n8);
    }

    public final void V1(LayoutStyle layoutStyle) {
        this.H = layoutStyle;
    }
}

