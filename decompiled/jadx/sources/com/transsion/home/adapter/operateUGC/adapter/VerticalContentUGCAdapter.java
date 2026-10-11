package com.transsion.home.adapter.operateUGC.adapter;

import ak.k;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.web.api.WebConstants;
import com.transsion.wrapperad.R$color;
import dk.a;
import ej.f;
import gl.k0;
import hl.d;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import ov.c;

@SourceDebugExtension
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\"B#\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010!\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001e¨\u0006#"}, d2 = {"Lcom/transsion/home/adapter/operateUGC/adapter/VerticalContentUGCAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/ugcvideodetail/api/bean/UGCContent;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lcom/transsion/home/bean/OperateItem;", "operateItem", "", "tabId", "layoutResId", "<init>", "(Lcom/transsion/home/bean/OperateItem;II)V", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "item", "pos", "", "G1", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;I)V", "F1", "Landroid/view/ViewGroup;", "parent", "viewType", "Lcom/transsion/home/adapter/operateUGC/adapter/VerticalContentUGCAdapter$VerticalContentItemVH;", "E1", "(Landroid/view/ViewGroup;I)Lcom/transsion/home/adapter/operateUGC/adapter/VerticalContentUGCAdapter$VerticalContentItemVH;", "holder", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/ugcvideodetail/api/bean/UGCContent;)V", "F", "Lcom/transsion/home/bean/OperateItem;", "G", "I", "H", "imageWidth", "imageHeight", "VerticalContentItemVH", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class VerticalContentUGCAdapter extends BaseQuickAdapter {
    public static final int J = 8;
    private final OperateItem F;
    private final int G;
    private final int H;
    private final int I;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/transsion/home/adapter/operateUGC/adapter/VerticalContentUGCAdapter$VerticalContentItemVH;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lgl/k0;", "viewBinding", "<init>", "(Lgl/k0;)V", "a", "Lgl/k0;", "f", "()Lgl/k0;", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class VerticalContentItemVH extends BaseViewHolder {

        /* renamed from: a  reason: collision with root package name */
        private final k0 f53406a;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public VerticalContentItemVH(gl.k0 r3) {
            /*
                r2 = this;
                java.lang.String r0 = "viewBinding"
                kotlin.jvm.internal.Intrinsics.h(r3, r0)
                com.noober.background.view.BLConstraintLayout r0 = r3.getRoot()
                java.lang.String r1 = "getRoot(...)"
                kotlin.jvm.internal.Intrinsics.g(r0, r1)
                r2.<init>(r0)
                r2.f53406a = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.adapter.operateUGC.adapter.VerticalContentUGCAdapter.VerticalContentItemVH.<init>(gl.k0):void");
        }

        public final k0 f() {
            return this.f53406a;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VerticalContentUGCAdapter(OperateItem operateItem, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(operateItem, i11, (i13 & 4) != 0 ? R$layout.item_ugc_vertical_content : i12);
    }

    /* access modifiers changed from: private */
    public static final void D1(UGCVideo uGCVideo, VerticalContentUGCAdapter verticalContentUGCAdapter, int i11, View view) {
        String str;
        Integer valueOf = Integer.valueOf(verticalContentUGCAdapter.G);
        OperateItem operateItem = verticalContentUGCAdapter.F;
        if (operateItem != null) {
            str = operateItem.getOpId();
        } else {
            str = null;
        }
        c.h(uGCVideo, valueOf, str);
        verticalContentUGCAdapter.F1(uGCVideo, i11);
    }

    private final void F1(UGCVideo uGCVideo, int i11) {
        d.a.g(d.f61692c, HomeTabId.UGC_Trending.getValue(), i11, this.F, uGCVideo, (Map) null, 16, (Object) null);
    }

    private final void G1(UGCVideo uGCVideo, int i11) {
        d.a.e(d.f61692c, HomeTabId.UGC_Trending.getValue(), i11, this.F, uGCVideo, (Map) null, 16, (Object) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void F(BaseViewHolder baseViewHolder, UGCContent uGCContent) {
        String str;
        String thumbnail;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(uGCContent, WebConstants.FIELD_ITEM);
        VerticalContentItemVH verticalContentItemVH = (VerticalContentItemVH) baseViewHolder;
        int e11 = k.e(getData(), uGCContent);
        z(baseViewHolder, getItemViewType(e11));
        UGCVideo video = uGCContent.getVideo();
        if (video != null) {
            ShapeableImageView shapeableImageView = verticalContentItemVH.f().f61459b;
            if (video.getBuiltIn()) {
                t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new VerticalContentUGCAdapter$convert$1$1(video, shapeableImageView, (Continuation<? super VerticalContentUGCAdapter$convert$1$1>) null), 3, (Object) null);
            } else {
                f.a aVar = f.f61182a;
                Context context = shapeableImageView.getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b m11 = aVar.m(context);
                Cover coverVertical = video.getCoverVertical();
                String str2 = "";
                if (coverVertical == null || (str = coverVertical.getUrl()) == null) {
                    Cover cover = video.getCover();
                    if (cover != null) {
                        str = cover.getUrl();
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        str = str2;
                    }
                }
                f.b g11 = m11.g(str);
                Cover coverVertical2 = video.getCoverVertical();
                if (!(coverVertical2 == null || (thumbnail = coverVertical2.getThumbnail()) == null)) {
                    str2 = thumbnail;
                }
                f.b m12 = g11.l(str2).i(R$color.module_01).m(this.H);
                Intrinsics.e(shapeableImageView);
                m12.d(shapeableImageView);
            }
            verticalContentItemVH.f().f61461d.setText(video.getTimeOrCount(getContext()));
            ImageView imageView = verticalContentItemVH.f().f61460c;
            Intrinsics.g(imageView, "ivTypeIcon");
            UGCVideoTypeKt.i(imageView, video, (Integer) null, 4, (Object) null);
            verticalContentItemVH.f().f61462e.setText(video.getTitle());
            G1(video, e11);
            baseViewHolder.itemView.setOnClickListener(new h(video, this, e11));
        }
    }

    /* renamed from: E1 */
    public VerticalContentItemVH z0(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        k0 c11 = k0.c(LayoutInflater.from(getContext()), viewGroup, false);
        Intrinsics.g(c11, "inflate(...)");
        ShapeableImageView shapeableImageView = c11.f61459b;
        Intrinsics.g(shapeableImageView, "ivCover");
        ViewGroup.LayoutParams layoutParams = shapeableImageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = this.I;
            shapeableImageView.setLayoutParams(layoutParams);
            return new VerticalContentItemVH(c11);
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public VerticalContentUGCAdapter(OperateItem operateItem, int i11, int i12) {
        super(i12, (List) null, 2, (DefaultConstructorMarker) null);
        this.F = operateItem;
        this.G = i11;
        int e11 = (y.e() - a.b(40)) / 3;
        this.H = e11;
        this.I = (e11 * 150) / 107;
    }
}
