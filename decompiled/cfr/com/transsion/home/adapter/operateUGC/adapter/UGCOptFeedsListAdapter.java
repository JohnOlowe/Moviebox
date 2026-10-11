/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.adapter;

import ak.k;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.j;
import com.transsion.home.R$dimen;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.operateUGC.adapter.UGCOptFeedsListAdapter$convert$1$1;
import com.transsion.home.adapter.operateUGC.adapter.f;
import com.transsion.home.adapter.operateUGC.adapter.g;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import ej.f$a;
import ej.f$b;
import hl.d;
import hl.d$a;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import ov.c;

public final class UGCOptFeedsListAdapter
extends BaseQuickAdapter {
    public static final int H = 8;
    private final OperateItem F;
    private final int G;

    public UGCOptFeedsListAdapter(OperateItem operateItem, int n8) {
        int n9 = R$layout.item_ugc_feeds_list;
        super(n9, null, 2, null);
        this.F = operateItem;
        this.G = n8;
    }

    public static /* synthetic */ void B1(UGCVideo uGCVideo, UGCOptFeedsListAdapter uGCOptFeedsListAdapter, int n8, View view) {
        UGCOptFeedsListAdapter.E1(uGCVideo, uGCOptFeedsListAdapter, n8, view);
    }

    private final void C1(BaseViewHolder object, UGCVideo object2) {
        int n8 = R$id.recyclerTag;
        if ((object = (RecyclerView)((BaseViewHolder)object).getViewOrNull(n8)) == null) {
            return;
        }
        Object object3 = object2 = ((UGCVideo)object2).getFilteredHashTags();
        object3 = (Collection)object2;
        if (object3 != null && (n8 = (int)(object3.isEmpty() ? 1 : 0)) == 0) {
            n8 = 0;
            object3 = null;
            ((View)object).setVisibility(0);
            RecyclerView$m recyclerView$m = ((RecyclerView)object).getLayoutManager();
            if (recyclerView$m == null) {
                Context context = this.getContext();
                recyclerView$m = new LinearLayoutManager(context, 0, false);
                ((RecyclerView)object).setLayoutManager(recyclerView$m);
                ((RecyclerView)object).setNestedScrollingEnabled(false);
            }
            object3 = new f((List)object2);
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object3);
            return;
        }
        ((RecyclerView)object).setAdapter(null);
        ((View)object).setVisibility(8);
    }

    private static final void E1(UGCVideo uGCVideo, UGCOptFeedsListAdapter uGCOptFeedsListAdapter, int n8, View object) {
        int n9 = uGCOptFeedsListAdapter.G;
        object = n9;
        Object object2 = uGCOptFeedsListAdapter.F;
        object2 = object2 != null ? ((OperateItem)object2).getOpId() : null;
        c.h(uGCVideo, (Integer)object, (String)object2);
        uGCOptFeedsListAdapter.F1(uGCVideo, n8);
    }

    private final void F1(UGCVideo uGCVideo, int n8) {
        d$a d$a = d.c;
        int n9 = this.G;
        OperateItem operateItem = this.F;
        d$a.g(d$a, n9, n8, operateItem, uGCVideo, null, 16, null);
    }

    private final void G1(UGCVideo uGCVideo, int n8) {
        d$a d$a = d.c;
        int n9 = this.G;
        OperateItem operateItem = this.F;
        d$a.e(d$a, n9, n8, operateItem, uGCVideo, null, 16, null);
    }

    protected void D1(BaseViewHolder object, UGCContent object2) {
        Object object3;
        int n8;
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        List list2 = this.getData();
        int n9 = k.e(list2, object2);
        Object object4 = ((RecyclerView$b0)object).itemView.getLayoutParams();
        int n10 = object4 instanceof ViewGroup.MarginLayoutParams;
        Object object5 = null;
        if (n10 != 0) {
            object4 = (ViewGroup.MarginLayoutParams)object4;
        } else {
            n8 = 0;
            object4 = null;
        }
        if (object4 != null) {
            object3 = this.getData();
            n10 = CollectionsKt.n((List)object3);
            if (n9 == n10) {
                n10 = 0;
                object3 = null;
            } else {
                object3 = ((RecyclerView$b0)object).itemView.getContext().getResources();
                int n11 = R$dimen.dp_10;
                n10 = ((Resources)object3).getDimensionPixelSize(n11);
            }
            ((ViewGroup.MarginLayoutParams)object4).bottomMargin = n10;
            object3 = ((RecyclerView$b0)object).itemView;
            ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object4);
        }
        n8 = this.getItemViewType(n9);
        this.z((BaseViewHolder)object, n8);
        object2 = ((UGCContent)object2).getVideo();
        if (object2 == null) {
            return;
        }
        n8 = R$id.feedsListCover;
        object4 = (ShapeableImageView)((BaseViewHolder)object).getViewOrNull(n8);
        if (object4 != null) {
            n10 = ((UGCVideo)object2).getBuiltIn() ? 1 : 0;
            if (n10 != 0) {
                object3 = y0.c();
                n0 n02 = o0.a((CoroutineContext)object3);
                UGCOptFeedsListAdapter$convert$1$1 uGCOptFeedsListAdapter$convert$1$1 = new UGCOptFeedsListAdapter$convert$1$1((UGCVideo)object2, (ShapeableImageView)object4, null);
                int n12 = 3;
                i.d(n02, null, null, uGCOptFeedsListAdapter$convert$1$1, n12, null);
            } else {
                object3 = ej.f.a;
                object5 = ((View)object4).getContext();
                Intrinsics.g(object5, "getContext(...)");
                object3 = ((f$a)object3).m((Context)object5);
                object5 = ((UGCVideo)object2).getCover();
                Object object6 = "";
                if (object5 == null || (object5 = ((Cover)object5).getUrl()) == null) {
                    object5 = object6;
                }
                object3 = ((f$b)object3).g((String)object5);
                object5 = ((UGCVideo)object2).getCover();
                if (object5 != null && (object5 = ((Cover)object5).getThumbnail()) != null) {
                    object6 = object5;
                }
                object3 = ((f$b)object3).l((String)object6);
                ((f$b)object3).d((ImageView)object4);
            }
        }
        n8 = R$id.feedsListCorner;
        object3 = ((UGCVideo)object2).getCorner();
        ((BaseViewHolder)object).setText(n8, (CharSequence)object3);
        object4 = ((UGCVideo)object2).getCategory();
        n8 = UGCVideoTypeKt.e((String)object4);
        n10 = R$id.feedsListTypeIcon;
        object3 = (ImageView)((BaseViewHolder)object).getViewOrNull(n10);
        if (object3 != null) {
            ((ImageView)object3).setImageResource(n8);
        }
        n10 = R$id.feedsListDuration;
        object5 = this.getContext();
        object5 = ((UGCVideo)object2).getTimeOrCount((Context)object5);
        ((BaseViewHolder)object).setText(n10, (CharSequence)object5);
        n10 = R$id.feedsListTitle;
        object5 = ((UGCVideo)object2).getTitle();
        ((BaseViewHolder)object).setText(n10, (CharSequence)object5);
        this.C1((BaseViewHolder)object, (UGCVideo)object2);
        n10 = R$id.feedsListStatsIcon;
        object3 = (ImageView)((BaseViewHolder)object).getViewOrNull(n10);
        if (object3 != null) {
            ((ImageView)object3).setImageResource(n8);
        }
        n8 = R$id.feedsListViews;
        object3 = ((UGCVideo)object2).getWatchNum();
        object5 = this.getContext();
        object3 = j.c((String)object3, (Context)object5);
        ((BaseViewHolder)object).setText(n8, (CharSequence)object3);
        n8 = R$id.feedsListTime;
        object3 = ((UGCVideo)object2).getPublishTime();
        long l8 = object3 != null ? (Long)object3 : 0L;
        object3 = TimeUtilKt.i(l8);
        ((BaseViewHolder)object).setText(n8, (CharSequence)object3);
        this.G1((UGCVideo)object2, n9);
        object = ((RecyclerView$b0)object).itemView;
        object4 = new g((UGCVideo)object2, this, n9);
        ((View)object).setOnClickListener((View.OnClickListener)object4);
    }
}

