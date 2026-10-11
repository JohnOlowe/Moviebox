package com.transsion.home.adapter;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$layout;
import com.transsion.home.bean.LayoutStyle;
import com.transsion.home.bean.MovieItem;
import hl.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r6.f;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B1\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0015R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/transsion/home/adapter/a;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/home/bean/MovieItem;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "", "dataList", "Lhl/b;", "listExposureHelper", "Lcom/transsion/home/bean/LayoutStyle;", "style", "", "rowCount", "<init>", "(Ljava/util/List;Lhl/b;Lcom/transsion/home/bean/LayoutStyle;I)V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/home/bean/MovieItem;)V", "B0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "E1", "F", "Lhl/b;", "G", "Lcom/transsion/home/bean/LayoutStyle;", "D1", "()Lcom/transsion/home/bean/LayoutStyle;", "F1", "(Lcom/transsion/home/bean/LayoutStyle;)V", "H", "I", "C1", "()I", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class a extends BaseQuickAdapter implements i {
    public static final int I = 8;
    private final b F;
    private LayoutStyle G;
    private final int H;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(List<MovieItem> list, b bVar, LayoutStyle layoutStyle, int i11) {
        super(R$layout.home_adapter_movie, list);
        Intrinsics.h(list, "dataList");
        this.F = bVar;
        this.G = layoutStyle;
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
            bVar.h((GridLayoutManager) layoutManager, bindingAdapterPosition, true);
        }
    }

    /* JADX WARNING: type inference failed for: r9v3, types: [java.lang.String] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0133, code lost:
        if (r9.intValue() != r11) goto L_0x0159;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0144, code lost:
        if (r4.intValue() != r6) goto L_0x016a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0166, code lost:
        if (kotlin.jvm.internal.Intrinsics.c(r9, com.transsion.home.p000enum.LayoutStyleEnum.Square.getValue()) != false) goto L_0x0168;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0168, code lost:
        r0 = r1;
        r2 = r0;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x01d4  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0201  */
    /* renamed from: B1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void F(com.chad.library.adapter.base.viewholder.BaseViewHolder r13, com.transsion.home.bean.MovieItem r14) {
        /*
            r12 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.h(r13, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.h(r14, r0)
            r0 = 1121320960(0x42d60000, float:107.0)
            int r0 = com.blankj.utilcode.util.a0.a(r0)
            r1 = 1125449728(0x43150000, float:149.0)
            int r1 = com.blankj.utilcode.util.a0.a(r1)
            int r2 = r12.H
            r3 = 1
            int r2 = r2 - r3
            float r2 = (float) r2
            r4 = 1090519040(0x41000000, float:8.0)
            float r2 = r2 * r4
            r5 = 1103101952(0x41c00000, float:24.0)
            float r2 = r2 + r5
            int r2 = com.blankj.utilcode.util.a0.a(r2)
            int r6 = com.blankj.utilcode.util.y.e()
            int r2 = r6 - r2
            int r7 = r12.H
            int r2 = r2 / r7
            float r8 = (float) r2
            float r1 = (float) r1
            r9 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 * r9
            float r0 = (float) r0
            float r1 = r1 / r0
            float r8 = r8 * r1
            int r0 = (int) r8
            int r7 = r7 - r3
            float r1 = (float) r7
            float r1 = r1 * r4
            float r1 = r1 + r5
            int r1 = com.blankj.utilcode.util.a0.a(r1)
            r4 = 1121583104(0x42da0000, float:109.0)
            com.blankj.utilcode.util.a0.a(r4)
            com.blankj.utilcode.util.a0.a(r4)
            int r6 = r6 - r1
            int r1 = r12.H
            int r1 = r6 / r1
            r4 = 1126432768(0x43240000, float:164.0)
            int r4 = com.blankj.utilcode.util.a0.a(r4)
            r5 = 1119354880(0x42b80000, float:92.0)
            int r5 = com.blankj.utilcode.util.a0.a(r5)
            int r7 = r12.H
            int r6 = r6 / r7
            float r7 = (float) r6
            float r5 = (float) r5
            float r5 = r5 * r9
            float r4 = (float) r4
            float r5 = r5 / r4
            float r7 = r7 * r5
            int r4 = (int) r7
            com.transsion.ad.bidding.nativead.BiddingNativeManager r5 = r14.getNonAdDelegate()
            r7 = 8
            r8 = 0
            r9 = 0
            if (r5 == 0) goto L_0x00b4
            cy.b r0 = cy.b.f72870a
            android.content.Context r1 = r12.getContext()
            com.transsion.ad.bidding.nativead.BiddingNativeManager r2 = r14.getNonAdDelegate()
            if (r2 == 0) goto L_0x007d
            java.lang.String r2 = r2.getSceneId()
            goto L_0x007e
        L_0x007d:
            r2 = r9
        L_0x007e:
            com.transsion.ad.bidding.base.r r0 = r0.a(r1, r2)
            int r1 = com.transsion.home.R$id.nativeView
            android.view.View r1 = r13.getViewOrNull(r1)
            com.transsion.ad.view.native_ad.NativeWrapperAdView r1 = (com.transsion.ad.view.native_ad.NativeWrapperAdView) r1
            if (r1 == 0) goto L_0x009d
            com.transsion.ad.bidding.nativead.BiddingNativeManager r2 = r14.getNonAdDelegate()
            com.transsion.ad.bidding.nativead.BiddingNativeManager r14 = r14.getNonAdDelegate()
            if (r14 == 0) goto L_0x009a
            com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r9 = r14.n0()
        L_0x009a:
            r1.bindNativeView(r2, r0, r9)
        L_0x009d:
            int r14 = com.transsion.home.R$id.nativeView
            android.view.View r14 = r13.getView(r14)
            android.widget.FrameLayout r14 = (android.widget.FrameLayout) r14
            r14.setVisibility(r8)
            int r14 = com.transsion.home.R$id.group
            android.view.View r13 = r13.getView(r14)
            androidx.constraintlayout.widget.Group r13 = (androidx.constraintlayout.widget.Group) r13
            r13.setVisibility(r7)
            return
        L_0x00b4:
            int r5 = com.transsion.home.R$id.nativeView
            android.view.View r5 = r13.getView(r5)
            android.widget.FrameLayout r5 = (android.widget.FrameLayout) r5
            r5.setVisibility(r7)
            int r5 = com.transsion.home.R$id.group
            android.view.View r5 = r13.getView(r5)
            androidx.constraintlayout.widget.Group r5 = (androidx.constraintlayout.widget.Group) r5
            r5.setVisibility(r8)
            int r5 = com.transsion.home.R$id.iv_cover
            android.view.View r5 = r13.getView(r5)
            com.google.android.material.imageview.ShapeableImageView r5 = (com.google.android.material.imageview.ShapeableImageView) r5
            com.transsion.home.bean.LayoutStyle r10 = r12.G
            if (r10 != 0) goto L_0x0147
            java.lang.Integer r9 = r14.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r10 = com.transsion.moviedetailapi.SubjectType.AUDIO
            int r11 = r10.getValue()
            if (r9 != 0) goto L_0x00e3
            goto L_0x00e9
        L_0x00e3:
            int r9 = r9.intValue()
            if (r9 == r11) goto L_0x0135
        L_0x00e9:
            java.lang.Integer r9 = r14.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r11 = com.transsion.moviedetailapi.SubjectType.MOVIE
            int r11 = r11.getValue()
            if (r9 != 0) goto L_0x00f6
            goto L_0x00fc
        L_0x00f6:
            int r9 = r9.intValue()
            if (r9 == r11) goto L_0x0135
        L_0x00fc:
            java.lang.Integer r9 = r14.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r11 = com.transsion.moviedetailapi.SubjectType.VSHOW
            int r11 = r11.getValue()
            if (r9 != 0) goto L_0x0109
            goto L_0x010f
        L_0x0109:
            int r9 = r9.intValue()
            if (r9 == r11) goto L_0x0135
        L_0x010f:
            java.lang.Integer r9 = r14.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r11 = com.transsion.moviedetailapi.SubjectType.TV
            int r11 = r11.getValue()
            if (r9 != 0) goto L_0x011c
            goto L_0x0122
        L_0x011c:
            int r9 = r9.intValue()
            if (r9 == r11) goto L_0x0135
        L_0x0122:
            java.lang.Integer r9 = r14.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r11 = com.transsion.moviedetailapi.SubjectType.SHORT_TV
            int r11 = r11.getValue()
            if (r9 != 0) goto L_0x012f
            goto L_0x0159
        L_0x012f:
            int r9 = r9.intValue()
            if (r9 != r11) goto L_0x0159
        L_0x0135:
            java.lang.Integer r4 = r14.getSubjectType()
            int r6 = r10.getValue()
            if (r4 != 0) goto L_0x0140
            goto L_0x016a
        L_0x0140:
            int r4 = r4.intValue()
            if (r4 != r6) goto L_0x016a
            goto L_0x0168
        L_0x0147:
            if (r10 == 0) goto L_0x014d
            java.lang.String r9 = r10.getShape()
        L_0x014d:
            com.transsion.home.enum.LayoutStyleEnum r10 = com.transsion.home.p000enum.LayoutStyleEnum.Horizontal
            java.lang.String r10 = r10.getValue()
            boolean r10 = kotlin.jvm.internal.Intrinsics.c(r9, r10)
            if (r10 == 0) goto L_0x015c
        L_0x0159:
            r0 = r4
            r2 = r6
            goto L_0x016a
        L_0x015c:
            com.transsion.home.enum.LayoutStyleEnum r4 = com.transsion.home.p000enum.LayoutStyleEnum.Square
            java.lang.String r4 = r4.getValue()
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r9, r4)
            if (r4 == 0) goto L_0x016a
        L_0x0168:
            r0 = r1
            r2 = r0
        L_0x016a:
            android.view.ViewGroup$LayoutParams r1 = r5.getLayoutParams()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams"
            kotlin.jvm.internal.Intrinsics.f(r1, r4)
            androidx.constraintlayout.widget.ConstraintLayout$b r1 = (androidx.constraintlayout.widget.ConstraintLayout.b) r1
            r1.height = r0
            r5.setLayoutParams(r1)
            ej.f$a r1 = ej.f.f61182a
            android.content.Context r4 = r12.getContext()
            ej.f$b r1 = r1.m(r4)
            com.transsion.moviedetailapi.bean.Cover r4 = r14.getCover()
            java.lang.String r6 = ""
            if (r4 == 0) goto L_0x0192
            java.lang.String r4 = r4.getUrl()
            if (r4 != 0) goto L_0x0193
        L_0x0192:
            r4 = r6
        L_0x0193:
            ej.f$b r1 = r1.g(r4)
            int r4 = com.tn.lib.widget.R$color.cl37
            ej.f$b r1 = r1.i(r4)
            ej.f$b r1 = r1.m(r2)
            ej.f$b r0 = r1.c(r0)
            com.transsion.moviedetailapi.bean.Cover r1 = r14.getCover()
            if (r1 == 0) goto L_0x01b1
            java.lang.String r1 = r1.getThumbnail()
            if (r1 != 0) goto L_0x01b2
        L_0x01b1:
            r1 = r6
        L_0x01b2:
            ej.f$b r0 = r0.l(r1)
            r0.d(r5)
            int r0 = com.transsion.home.R$id.iv_vip_type
            android.view.View r0 = r13.getView(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            com.transsion.baselib.db.download.VipInfo r1 = r14.getVipInfo()
            if (r1 == 0) goto L_0x0201
            java.lang.Integer r1 = r1.getRequireMemberType()
            if (r1 != 0) goto L_0x01ce
            goto L_0x0201
        L_0x01ce:
            int r1 = r1.intValue()
            if (r1 != r3) goto L_0x0201
            r0.setVisibility(r8)
            android.content.Context r1 = r12.getContext()
            com.bumptech.glide.RequestManager r1 = com.bumptech.glide.Glide.with((android.content.Context) r1)
            com.transsion.baselib.db.download.VipInfo r2 = r14.getVipInfo()
            if (r2 == 0) goto L_0x01ed
            java.lang.String r2 = r2.getMemberIcon()
            if (r2 != 0) goto L_0x01ec
            goto L_0x01ed
        L_0x01ec:
            r6 = r2
        L_0x01ed:
            com.bumptech.glide.RequestBuilder r1 = r1.load((java.lang.String) r6)
            int r2 = com.tn.lib.widget.R$drawable.icon_subject_premium
            com.bumptech.glide.request.BaseRequestOptions r1 = r1.placeholder((int) r2)
            com.bumptech.glide.RequestBuilder r1 = (com.bumptech.glide.RequestBuilder) r1
            com.bumptech.glide.request.target.ViewTarget r0 = r1.into((android.widget.ImageView) r0)
            kotlin.jvm.internal.Intrinsics.e(r0)
            goto L_0x0204
        L_0x0201:
            r0.setVisibility(r7)
        L_0x0204:
            int r0 = com.transsion.home.R$id.tv_title
            java.lang.String r1 = r14.getTitle()
            r13.setText((int) r0, (java.lang.CharSequence) r1)
            int r0 = com.transsion.home.R$id.tv_tabs
            java.lang.String r1 = r14.getGenre()
            java.lang.String r2 = r14.getCountryName()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            java.lang.String r1 = "•"
            r3.append(r1)
            r3.append(r2)
            java.lang.String r1 = r3.toString()
            r13.setText((int) r0, (java.lang.CharSequence) r1)
            int r0 = com.transsion.home.R$id.tv_score
            java.lang.String r1 = r14.getImdbRatingValue()
            r13.setText((int) r0, (java.lang.CharSequence) r1)
            int r0 = com.transsion.home.R$id.tv_tips
            android.view.View r13 = r13.getView(r0)
            com.tn.lib.view.CornerTextView r13 = (com.tn.lib.view.CornerTextView) r13
            java.lang.String r0 = r14.getCorner()
            java.lang.Integer r14 = r14.getSubjectType()
            r13.setTextWithType(r0, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.adapter.a.F(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.transsion.home.bean.MovieItem):void");
    }

    public final int C1() {
        return this.H;
    }

    public final LayoutStyle D1() {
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
            int r0 = com.transsion.home.R$id.iv_cover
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
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.adapter.a.onViewRecycled(com.chad.library.adapter.base.viewholder.BaseViewHolder):void");
    }

    public final void F1(LayoutStyle layoutStyle) {
        this.G = layoutStyle;
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }
}
