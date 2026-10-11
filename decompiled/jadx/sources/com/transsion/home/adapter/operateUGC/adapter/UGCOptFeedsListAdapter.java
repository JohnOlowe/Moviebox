package com.transsion.home.adapter.operateUGC.adapter;

import ak.k;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.j;
import com.transsion.home.R$dimen;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import com.transsion.web.api.WebConstants;
import ej.f;
import hl.d;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import ov.c;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/transsion/home/adapter/operateUGC/adapter/UGCOptFeedsListAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/ugcvideodetail/api/bean/UGCContent;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lcom/transsion/home/bean/OperateItem;", "operateItem", "", "tabId", "<init>", "(Lcom/transsion/home/bean/OperateItem;I)V", "holder", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "ugcVideo", "", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;)V", "item", "pos", "G1", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;I)V", "F1", "D1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/ugcvideodetail/api/bean/UGCContent;)V", "F", "Lcom/transsion/home/bean/OperateItem;", "G", "I", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCOptFeedsListAdapter extends BaseQuickAdapter {
    public static final int H = 8;
    private final OperateItem F;
    private final int G;

    public UGCOptFeedsListAdapter(OperateItem operateItem, int i11) {
        super(R$layout.item_ugc_feeds_list, (List) null, 2, (DefaultConstructorMarker) null);
        this.F = operateItem;
        this.G = i11;
    }

    private final void C1(BaseViewHolder baseViewHolder, UGCVideo uGCVideo) {
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getViewOrNull(R$id.recyclerTag);
        if (recyclerView != null) {
            List<UGCVideoHashTag> filteredHashTags = uGCVideo.getFilteredHashTags();
            Collection collection = filteredHashTags;
            if (collection == null || collection.isEmpty()) {
                recyclerView.setAdapter((RecyclerView.Adapter) null);
                recyclerView.setVisibility(8);
                return;
            }
            recyclerView.setVisibility(0);
            if (recyclerView.getLayoutManager() == null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
                recyclerView.setNestedScrollingEnabled(false);
            }
            recyclerView.setAdapter(new f(filteredHashTags));
        }
    }

    /* access modifiers changed from: private */
    public static final void E1(UGCVideo uGCVideo, UGCOptFeedsListAdapter uGCOptFeedsListAdapter, int i11, View view) {
        String str;
        Integer valueOf = Integer.valueOf(uGCOptFeedsListAdapter.G);
        OperateItem operateItem = uGCOptFeedsListAdapter.F;
        if (operateItem != null) {
            str = operateItem.getOpId();
        } else {
            str = null;
        }
        c.h(uGCVideo, valueOf, str);
        uGCOptFeedsListAdapter.F1(uGCVideo, i11);
    }

    private final void F1(UGCVideo uGCVideo, int i11) {
        d.a.g(d.f61692c, this.G, i11, this.F, uGCVideo, (Map) null, 16, (Object) null);
    }

    private final void G1(UGCVideo uGCVideo, int i11) {
        d.a.e(d.f61692c, this.G, i11, this.F, uGCVideo, (Map) null, 16, (Object) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: D1 */
    public void F(BaseViewHolder baseViewHolder, UGCContent uGCContent) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        long j11;
        String str;
        String thumbnail;
        int i11;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(uGCContent, WebConstants.FIELD_ITEM);
        int e11 = k.e(getData(), uGCContent);
        ViewGroup.LayoutParams layoutParams = baseViewHolder.itemView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            if (e11 == CollectionsKt.n(getData())) {
                i11 = 0;
            } else {
                i11 = baseViewHolder.itemView.getContext().getResources().getDimensionPixelSize(R$dimen.dp_10);
            }
            marginLayoutParams.bottomMargin = i11;
            baseViewHolder.itemView.setLayoutParams(marginLayoutParams);
        }
        z(baseViewHolder, getItemViewType(e11));
        UGCVideo video = uGCContent.getVideo();
        if (video != null) {
            ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getViewOrNull(R$id.feedsListCover);
            if (shapeableImageView != null) {
                if (video.getBuiltIn()) {
                    t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new UGCOptFeedsListAdapter$convert$1$1(video, shapeableImageView, (Continuation<? super UGCOptFeedsListAdapter$convert$1$1>) null), 3, (Object) null);
                } else {
                    f.a aVar = f.f61182a;
                    Context context = shapeableImageView.getContext();
                    Intrinsics.g(context, "getContext(...)");
                    f.b m11 = aVar.m(context);
                    Cover cover = video.getCover();
                    String str2 = "";
                    if (cover == null || (str = cover.getUrl()) == null) {
                        str = str2;
                    }
                    f.b g11 = m11.g(str);
                    Cover cover2 = video.getCover();
                    if (!(cover2 == null || (thumbnail = cover2.getThumbnail()) == null)) {
                        str2 = thumbnail;
                    }
                    g11.l(str2).d(shapeableImageView);
                }
            }
            baseViewHolder.setText(R$id.feedsListCorner, (CharSequence) video.getCorner());
            int e12 = UGCVideoTypeKt.e(video.getCategory());
            ImageView imageView = (ImageView) baseViewHolder.getViewOrNull(R$id.feedsListTypeIcon);
            if (imageView != null) {
                imageView.setImageResource(e12);
            }
            baseViewHolder.setText(R$id.feedsListDuration, (CharSequence) video.getTimeOrCount(getContext()));
            baseViewHolder.setText(R$id.feedsListTitle, (CharSequence) video.getTitle());
            C1(baseViewHolder, video);
            ImageView imageView2 = (ImageView) baseViewHolder.getViewOrNull(R$id.feedsListStatsIcon);
            if (imageView2 != null) {
                imageView2.setImageResource(e12);
            }
            baseViewHolder.setText(R$id.feedsListViews, (CharSequence) j.c(video.getWatchNum(), getContext()));
            int i12 = R$id.feedsListTime;
            Long publishTime = video.getPublishTime();
            if (publishTime != null) {
                j11 = publishTime.longValue();
            } else {
                j11 = 0;
            }
            baseViewHolder.setText(i12, (CharSequence) TimeUtilKt.i(j11));
            G1(video, e11);
            baseViewHolder.itemView.setOnClickListener(new g(video, this, e11));
        }
    }
}
