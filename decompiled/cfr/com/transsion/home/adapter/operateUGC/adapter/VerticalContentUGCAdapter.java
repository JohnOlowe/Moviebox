/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.adapter;

import ak.k;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.operateUGC.adapter.VerticalContentUGCAdapter$VerticalContentItemVH;
import com.transsion.home.adapter.operateUGC.adapter.VerticalContentUGCAdapter$convert$1$1;
import com.transsion.home.adapter.operateUGC.adapter.h;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.enum.HomeTabId;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.wrapperad.R$color;
import dk.a;
import ej.f;
import ej.f$a;
import ej.f$b;
import gl.k0;
import hl.d;
import hl.d$a;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import ov.c;

public final class VerticalContentUGCAdapter
extends BaseQuickAdapter {
    public static final int J = 8;
    private final OperateItem F;
    private final int G;
    private final int H;
    private final int I;

    public VerticalContentUGCAdapter(OperateItem operateItem, int n8, int n9) {
        super(n9, null, 2, null);
        this.F = operateItem;
        this.G = n8;
        int n10 = y.e();
        n8 = a.b(40);
        this.H = n10 = (n10 - n8) / 3;
        this.I = n10 = n10 * 150 / 107;
    }

    public /* synthetic */ VerticalContentUGCAdapter(OperateItem operateItem, int n8, int n9, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n10 &= 4) != 0) {
            n9 = R$layout.item_ugc_vertical_content;
        }
        this(operateItem, n8, n9);
    }

    public static /* synthetic */ void B1(UGCVideo uGCVideo, VerticalContentUGCAdapter verticalContentUGCAdapter, int n8, View view) {
        VerticalContentUGCAdapter.D1(uGCVideo, verticalContentUGCAdapter, n8, view);
    }

    private static final void D1(UGCVideo uGCVideo, VerticalContentUGCAdapter verticalContentUGCAdapter, int n8, View object) {
        int n9 = verticalContentUGCAdapter.G;
        object = n9;
        Object object2 = verticalContentUGCAdapter.F;
        object2 = object2 != null ? ((OperateItem)object2).getOpId() : null;
        c.h(uGCVideo, (Integer)object, (String)object2);
        verticalContentUGCAdapter.F1(uGCVideo, n8);
    }

    private final void F1(UGCVideo uGCVideo, int n8) {
        d$a d$a = d.c;
        int n9 = HomeTabId.UGC_Trending.getValue();
        OperateItem operateItem = this.F;
        d$a.g(d$a, n9, n8, operateItem, uGCVideo, null, 16, null);
    }

    private final void G1(UGCVideo uGCVideo, int n8) {
        d$a d$a = d.c;
        int n9 = HomeTabId.UGC_Trending.getValue();
        OperateItem operateItem = this.F;
        d$a.e(d$a, n9, n8, operateItem, uGCVideo, null, 16, null);
    }

    protected void C1(BaseViewHolder object, UGCContent object2) {
        Object object3;
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        Object object4 = object;
        object4 = (VerticalContentUGCAdapter$VerticalContentItemVH)object;
        List list2 = this.getData();
        int n8 = k.e(list2, object2);
        int n9 = this.getItemViewType(n8);
        this.z((BaseViewHolder)object, n9);
        object2 = ((UGCContent)object2).getVideo();
        if (object2 == null) {
            return;
        }
        Object object5 = ((VerticalContentUGCAdapter$VerticalContentItemVH)object4).f().b;
        boolean bl = ((UGCVideo)object2).getBuiltIn();
        if (bl) {
            object3 = y0.c();
            n0 n02 = o0.a((CoroutineContext)object3);
            VerticalContentUGCAdapter$convert$1$1 verticalContentUGCAdapter$convert$1$1 = new VerticalContentUGCAdapter$convert$1$1((UGCVideo)object2, (ShapeableImageView)object5, null);
            int n10 = 3;
            Object var13_14 = null;
            i.d(n02, null, null, verticalContentUGCAdapter$convert$1$1, n10, null);
        } else {
            int n11;
            object3 = f.a;
            Object object6 = ((View)object5).getContext();
            Intrinsics.g(object6, "getContext(...)");
            object3 = ((f$a)object3).m((Context)object6);
            object6 = ((UGCVideo)object2).getCoverVertical();
            Object object7 = "";
            if (object6 == null || (object6 = ((Cover)object6).getUrl()) == null) {
                object6 = ((UGCVideo)object2).getCover();
                if (object6 != null) {
                    object6 = ((Cover)object6).getUrl();
                } else {
                    n11 = 0;
                    object6 = null;
                }
                if (object6 == null) {
                    object6 = object7;
                }
            }
            object3 = ((f$b)object3).g((String)object6);
            object6 = ((UGCVideo)object2).getCoverVertical();
            if (object6 != null && (object6 = ((Cover)object6).getThumbnail()) != null) {
                object7 = object6;
            }
            object3 = ((f$b)object3).l((String)object7);
            n11 = R$color.module_01;
            object3 = ((f$b)object3).i(n11);
            n11 = this.H;
            object3 = ((f$b)object3).m(n11);
            Intrinsics.e(object5);
            ((f$b)object3).d((ImageView)object5);
        }
        object5 = ((VerticalContentUGCAdapter$VerticalContentItemVH)object4).f().d;
        object3 = this.getContext();
        object3 = ((UGCVideo)object2).getTimeOrCount((Context)object3);
        ((TextView)object5).setText((CharSequence)object3);
        object5 = ((VerticalContentUGCAdapter$VerticalContentItemVH)object4).f().c;
        Intrinsics.g(object5, "ivTypeIcon");
        UGCVideoTypeKt.i((ImageView)object5, (UGCVideo)object2, null, 4, null);
        object4 = ((VerticalContentUGCAdapter$VerticalContentItemVH)object4).f().e;
        object5 = ((UGCVideo)object2).getTitle();
        ((TextView)object4).setText((CharSequence)object5);
        this.G1((UGCVideo)object2, n8);
        object = ((RecyclerView$b0)object).itemView;
        object4 = new h((UGCVideo)object2, this, n8);
        ((View)object).setOnClickListener((View.OnClickListener)object4);
    }

    public VerticalContentUGCAdapter$VerticalContentItemVH E1(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        object = k0.c(LayoutInflater.from(this.getContext()), (ViewGroup)object, false);
        Intrinsics.g(object, "inflate(...)");
        Object object2 = ((k0)object).b;
        Intrinsics.g(object2, "ivCover");
        ViewGroup.LayoutParams layoutParams = ((View)object2).getLayoutParams();
        if (layoutParams != null) {
            int n9;
            layoutParams.height = n9 = this.I;
            ((View)object2).setLayoutParams(layoutParams);
            object2 = new VerticalContentUGCAdapter$VerticalContentItemVH((k0)object);
            return object2;
        }
        object = new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        throw object;
    }
}

