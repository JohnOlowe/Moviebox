package com.transsion.shorttv._channel.ui.adapter;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv._channel.model.ShortTvLayoutStyle;
import com.transsion.shorttv._channel.model.ShortTvMovieItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import r6.f;
import r6.h;
import r6.i;
import xr.b;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B1\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0015R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/transsion/shorttv/_channel/ui/adapter/c;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/shorttv/_channel/model/ShortTvMovieItem;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "", "dataList", "Lxr/b;", "listExposureHelper", "Lcom/transsion/shorttv/_channel/model/ShortTvLayoutStyle;", "style", "", "rowCount", "<init>", "(Ljava/util/List;Lxr/b;Lcom/transsion/shorttv/_channel/model/ShortTvLayoutStyle;I)V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/shorttv/_channel/model/ShortTvMovieItem;)V", "B0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "E1", "F", "Lxr/b;", "G", "Lcom/transsion/shorttv/_channel/model/ShortTvLayoutStyle;", "D1", "()Lcom/transsion/shorttv/_channel/model/ShortTvLayoutStyle;", "F1", "(Lcom/transsion/shorttv/_channel/model/ShortTvLayoutStyle;)V", "H", "I", "C1", "()I", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class c extends BaseQuickAdapter implements i {
    private final b F;
    private ShortTvLayoutStyle G;
    private final int H;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(List<ShortTvMovieItem> list, b bVar, ShortTvLayoutStyle shortTvLayoutStyle, int i11) {
        super(R$layout.short_tv_home_adapter_movie, list);
        Intrinsics.h(list, "dataList");
        this.F = bVar;
        this.G = shortTvLayoutStyle;
        this.H = i11;
    }

    /* renamed from: B0 */
    public void onViewAttachedToWindow(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.onViewAttachedToWindow(baseViewHolder);
        int bindingAdapterPosition = baseViewHolder.getBindingAdapterPosition();
        b bVar = this.F;
        if (bVar != null) {
            RecyclerView.m layoutManager = getRecyclerView().getLayoutManager();
            Intrinsics.f(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
            b.h(bVar, (GridLayoutManager) layoutManager, bindingAdapterPosition, true, false, 8, (Object) null);
        }
    }

    /* JADX WARNING: type inference failed for: r8v3, types: [java.lang.String] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: B1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void F(com.chad.library.adapter.base.viewholder.BaseViewHolder r10, com.transsion.shorttv._channel.model.ShortTvMovieItem r11) {
        /*
            r9 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.h(r10, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.h(r11, r0)
            r0 = 1121320960(0x42d60000, float:107.0)
            int r0 = com.blankj.utilcode.util.a0.a(r0)
            r1 = 1125449728(0x43150000, float:149.0)
            int r1 = com.blankj.utilcode.util.a0.a(r1)
            int r2 = r9.H
            int r2 = r2 + -1
            float r2 = (float) r2
            r3 = 1090519040(0x41000000, float:8.0)
            float r2 = r2 * r3
            r4 = 1103101952(0x41c00000, float:24.0)
            float r2 = r2 + r4
            int r2 = com.blankj.utilcode.util.a0.a(r2)
            int r5 = com.blankj.utilcode.util.y.e()
            int r2 = r5 - r2
            int r6 = r9.H
            int r2 = r2 / r6
            float r7 = (float) r2
            float r1 = (float) r1
            r8 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 * r8
            float r0 = (float) r0
            float r1 = r1 / r0
            float r7 = r7 * r1
            int r0 = (int) r7
            int r6 = r6 + -1
            float r1 = (float) r6
            float r1 = r1 * r3
            float r1 = r1 + r4
            int r1 = com.blankj.utilcode.util.a0.a(r1)
            r3 = 1121583104(0x42da0000, float:109.0)
            com.blankj.utilcode.util.a0.a(r3)
            com.blankj.utilcode.util.a0.a(r3)
            int r5 = r5 - r1
            int r1 = r9.H
            int r1 = r5 / r1
            r3 = 1126432768(0x43240000, float:164.0)
            int r3 = com.blankj.utilcode.util.a0.a(r3)
            r4 = 1119354880(0x42b80000, float:92.0)
            int r4 = com.blankj.utilcode.util.a0.a(r4)
            int r6 = r9.H
            int r5 = r5 / r6
            float r6 = (float) r5
            float r4 = (float) r4
            float r4 = r4 * r8
            float r3 = (float) r3
            float r4 = r4 / r3
            float r6 = r6 * r4
            int r3 = (int) r6
            com.transsion.ad.bidding.nativead.BiddingNativeManager r4 = r11.getNonAdDelegate()
            r6 = 8
            r7 = 0
            r8 = 0
            if (r4 == 0) goto L_0x00b5
            or.a r0 = or.a.f76105a
            android.content.Context r1 = r9.getContext()
            com.transsion.ad.bidding.nativead.BiddingNativeManager r2 = r11.getNonAdDelegate()
            if (r2 == 0) goto L_0x007e
            java.lang.String r2 = r2.getSceneId()
            goto L_0x007f
        L_0x007e:
            r2 = r8
        L_0x007f:
            com.transsion.ad.bidding.base.r r0 = r0.a(r1, r2)
            int r1 = com.transsion.shorttv.R$id.nativeView
            android.view.View r1 = r10.getViewOrNull(r1)
            com.transsion.ad.view.native_ad.NativeWrapperAdView r1 = (com.transsion.ad.view.native_ad.NativeWrapperAdView) r1
            if (r1 == 0) goto L_0x009e
            com.transsion.ad.bidding.nativead.BiddingNativeManager r2 = r11.getNonAdDelegate()
            com.transsion.ad.bidding.nativead.BiddingNativeManager r11 = r11.getNonAdDelegate()
            if (r11 == 0) goto L_0x009b
            com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r8 = r11.n0()
        L_0x009b:
            r1.bindNativeView(r2, r0, r8)
        L_0x009e:
            int r11 = com.transsion.shorttv.R$id.nativeView
            android.view.View r11 = r10.getView(r11)
            android.widget.FrameLayout r11 = (android.widget.FrameLayout) r11
            r11.setVisibility(r7)
            int r11 = com.transsion.shorttv.R$id.group
            android.view.View r10 = r10.getView(r11)
            androidx.constraintlayout.widget.Group r10 = (androidx.constraintlayout.widget.Group) r10
            r10.setVisibility(r6)
            return
        L_0x00b5:
            int r4 = com.transsion.shorttv.R$id.nativeView
            android.view.View r4 = r10.getView(r4)
            android.widget.FrameLayout r4 = (android.widget.FrameLayout) r4
            r4.setVisibility(r6)
            int r4 = com.transsion.shorttv.R$id.group
            android.view.View r4 = r10.getView(r4)
            androidx.constraintlayout.widget.Group r4 = (androidx.constraintlayout.widget.Group) r4
            r4.setVisibility(r7)
            int r4 = com.transsion.shorttv.R$id.iv_cover
            android.view.View r4 = r10.getView(r4)
            com.google.android.material.imageview.ShapeableImageView r4 = (com.google.android.material.imageview.ShapeableImageView) r4
            com.transsion.shorttv._channel.model.ShortTvLayoutStyle r6 = r9.G
            if (r6 != 0) goto L_0x00d8
            goto L_0x00fb
        L_0x00d8:
            if (r6 == 0) goto L_0x00de
            java.lang.String r8 = r6.getShape()
        L_0x00de:
            com.transsion.shorttv._channel.model.ShortTvLayoutStyleEnum r6 = com.transsion.shorttv._channel.model.ShortTvLayoutStyleEnum.Horizontal
            java.lang.String r6 = r6.getValue()
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r8, r6)
            if (r6 == 0) goto L_0x00ed
            r0 = r3
            r2 = r5
            goto L_0x00fb
        L_0x00ed:
            com.transsion.shorttv._channel.model.ShortTvLayoutStyleEnum r3 = com.transsion.shorttv._channel.model.ShortTvLayoutStyleEnum.Square
            java.lang.String r3 = r3.getValue()
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r8, r3)
            if (r3 == 0) goto L_0x00fb
            r0 = r1
            r2 = r0
        L_0x00fb:
            android.view.ViewGroup$LayoutParams r1 = r4.getLayoutParams()
            java.lang.String r3 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams"
            kotlin.jvm.internal.Intrinsics.f(r1, r3)
            androidx.constraintlayout.widget.ConstraintLayout$b r1 = (androidx.constraintlayout.widget.ConstraintLayout.b) r1
            r1.height = r0
            r4.setLayoutParams(r1)
            ej.f$a r1 = ej.f.f61182a
            android.content.Context r3 = r9.getContext()
            ej.f$b r1 = r1.m(r3)
            com.transsion.shorttv.bean.Cover r3 = r11.getCover()
            java.lang.String r5 = ""
            if (r3 == 0) goto L_0x0123
            java.lang.String r3 = r3.getUrl()
            if (r3 != 0) goto L_0x0124
        L_0x0123:
            r3 = r5
        L_0x0124:
            ej.f$b r1 = r1.g(r3)
            int r3 = com.transsion.shorttv.R$color.short_tv_cl37
            ej.f$b r1 = r1.i(r3)
            ej.f$b r1 = r1.m(r2)
            ej.f$b r0 = r1.c(r0)
            com.transsion.shorttv.bean.Cover r1 = r11.getCover()
            if (r1 == 0) goto L_0x0144
            java.lang.String r1 = r1.getThumbnail()
            if (r1 != 0) goto L_0x0143
            goto L_0x0144
        L_0x0143:
            r5 = r1
        L_0x0144:
            ej.f$b r0 = r0.l(r5)
            r0.d(r4)
            int r0 = com.transsion.shorttv.R$id.tv_title
            java.lang.String r1 = r11.getTitle()
            r10.setText((int) r0, (java.lang.CharSequence) r1)
            int r0 = com.transsion.shorttv.R$id.tv_tabs
            java.lang.String r1 = r11.getGenre()
            java.lang.String r2 = r11.getCountryName()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            java.lang.String r1 = "•"
            r3.append(r1)
            r3.append(r2)
            java.lang.String r1 = r3.toString()
            r10.setText((int) r0, (java.lang.CharSequence) r1)
            int r0 = com.transsion.shorttv.R$id.tv_score
            java.lang.String r1 = r11.getImdbRatingValue()
            r10.setText((int) r0, (java.lang.CharSequence) r1)
            int r0 = com.transsion.shorttv.R$id.tv_tips
            android.view.View r10 = r10.getView(r0)
            com.transsion.shorttv.base.widget.CornerTextView r10 = (com.transsion.shorttv.base.widget.CornerTextView) r10
            java.lang.String r0 = r11.getCorner()
            java.lang.Integer r11 = r11.getSubjectType()
            r10.setTextWithType(r0, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv._channel.ui.adapter.c.F(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.transsion.shorttv._channel.model.ShortTvMovieItem):void");
    }

    public final int C1() {
        return this.H;
    }

    public final ShortTvLayoutStyle D1() {
        return this.G;
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [android.content.Context] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* renamed from: E1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onViewRecycled(com.chad.library.adapter.base.viewholder.BaseViewHolder r5) {
        /*
            r4 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.h(r5, r0)
            super.onViewRecycled(r5)
            int r0 = com.transsion.shorttv.R$id.iv_cover
            android.view.View r5 = r5.getViewOrNull(r0)
            com.google.android.material.imageview.ShapeableImageView r5 = (com.google.android.material.imageview.ShapeableImageView) r5
            if (r5 == 0) goto L_0x004f
            android.content.Context r0 = r5.getContext()
            if (r0 == 0) goto L_0x004f
            android.content.Context r0 = r5.getContext()
            boolean r1 = r0 instanceof android.app.Activity
            r2 = 0
            if (r1 == 0) goto L_0x0024
            android.app.Activity r0 = (android.app.Activity) r0
            goto L_0x0025
        L_0x0024:
            r0 = r2
        L_0x0025:
            r1 = 1
            if (r0 == 0) goto L_0x002f
            boolean r0 = r0.isDestroyed()
            if (r0 != r1) goto L_0x002f
            goto L_0x004f
        L_0x002f:
            android.content.Context r0 = r5.getContext()
            boolean r3 = r0 instanceof android.app.Activity
            if (r3 == 0) goto L_0x003a
            r2 = r0
            android.app.Activity r2 = (android.app.Activity) r2
        L_0x003a:
            if (r2 == 0) goto L_0x0043
            boolean r0 = r2.isFinishing()
            if (r0 != r1) goto L_0x0043
            goto L_0x004f
        L_0x0043:
            android.content.Context r0 = r5.getContext()
            com.bumptech.glide.RequestManager r0 = com.bumptech.glide.Glide.with((android.content.Context) r0)
            r0.clear((android.view.View) r5)
        L_0x004f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv._channel.ui.adapter.c.onViewRecycled(com.chad.library.adapter.base.viewholder.BaseViewHolder):void");
    }

    public final void F1(ShortTvLayoutStyle shortTvLayoutStyle) {
        this.G = shortTvLayoutStyle;
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }
}
