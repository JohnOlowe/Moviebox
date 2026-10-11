package com.transsion.search_pugc.fragment.result.provider;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.i;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search.R$layout;
import com.transsion.search_pugc.bean.SearchResultItem;
import com.transsion.search_pugc.constant.ResultCollectItemWrapper;
import com.transsion.search_pugc.constant.SearchType;
import com.transsion.search_pugc.fragment.result.adapter.a;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.web.api.WebConstants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class k extends BaseItemProvider implements t {

    /* renamed from: e  reason: collision with root package name */
    private final /* synthetic */ t f64668e;

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f64669f = LazyKt.b(new h());

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f64670g = LazyKt.b(new i());

    /* renamed from: h  reason: collision with root package name */
    private final float f64671h = 0.95f;

    public k(t tVar) {
        Intrinsics.h(tVar, "reportable");
        this.f64668e = tVar;
    }

    private final void E(View view, int i11, int i12) {
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{i11, i12});
        ofInt.setDuration(200);
        ofInt.addUpdateListener(new j(view));
        ofInt.start();
    }

    /* access modifiers changed from: private */
    public static final void F(View view, ValueAnimator valueAnimator) {
        Intrinsics.h(valueAnimator, "animation");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.n nVar = (RecyclerView.n) layoutParams;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.f(animatedValue, "null cannot be cast to non-null type kotlin.Number");
        nVar.width = ((Number) animatedValue).intValue();
        view.setLayoutParams(nVar);
    }

    /* access modifiers changed from: private */
    public static final void H(a aVar, k kVar, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        UGCVideo a11 = ((ResultCollectItemWrapper) aVar.getData().get(i11)).a();
        if (a11 != null) {
            com.transsion.search_pugc.constant.a.g(a11, true);
            kVar.c(a11, i11);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0023, code lost:
        if (r2 != 3) goto L_0x012a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean I(com.transsion.search_pugc.fragment.result.provider.FooterStretchRecyclerView r6, com.transsion.search_pugc.fragment.result.adapter.a r7, kotlin.jvm.internal.Ref.FloatRef r8, kotlin.jvm.internal.Ref.BooleanRef r9, com.transsion.search_pugc.fragment.result.provider.k r10, com.transsion.search_pugc.bean.SearchResultItem r11, com.chad.library.adapter.base.viewholder.BaseViewHolder r12, android.view.View r13, android.view.MotionEvent r14) {
        /*
            androidx.recyclerview.widget.RecyclerView$m r13 = r6.getLayoutManager()
            java.lang.String r0 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager"
            kotlin.jvm.internal.Intrinsics.f(r13, r0)
            androidx.recyclerview.widget.LinearLayoutManager r13 = (androidx.recyclerview.widget.LinearLayoutManager) r13
            int r7 = r7.getItemCount()
            r0 = 1
            int r7 = r7 - r0
            android.view.View r1 = r13.findViewByPosition(r7)
            int r2 = r14.getAction()
            r3 = 0
            r4 = 0
            if (r2 == 0) goto L_0x0103
            if (r2 == r0) goto L_0x00aa
            r5 = 2
            if (r2 == r5) goto L_0x0027
            r6 = 3
            if (r2 == r6) goto L_0x00aa
            goto L_0x012a
        L_0x0027:
            boolean r6 = r6.canScrollHorizontally(r0)
            if (r6 != 0) goto L_0x00a9
            if (r1 == 0) goto L_0x00a9
            float r6 = r8.element
            float r7 = r14.getX()
            float r6 = r6 - r7
            r7 = 1101004800(0x41a00000, float:20.0)
            int r7 = com.blankj.utilcode.util.i.e(r7)
            double r11 = (double) r0
            double r13 = (double) r6
            double r13 = -r13
            double r7 = (double) r7
            double r13 = r13 / r7
            double r7 = java.lang.Math.exp(r13)
            double r11 = r11 - r7
            int r7 = r10.L()
            int r8 = r10.K()
            int r13 = r10.L()
            int r8 = r8 - r13
            double r13 = (double) r8
            double r13 = r13 * r11
            int r8 = (int) r13
            int r7 = r7 + r8
            int r8 = r10.K()
            if (r7 <= r8) goto L_0x0061
            int r7 = r10.K()
        L_0x0061:
            int r8 = r10.L()
            int r11 = r10.K()
            int r12 = r10.L()
            int r11 = r11 - r12
            float r11 = (float) r11
            float r10 = r10.f64671h
            float r11 = r11 * r10
            int r10 = (int) r11
            int r8 = r8 + r10
            if (r7 < r8) goto L_0x0077
            goto L_0x0078
        L_0x0077:
            r0 = r4
        L_0x0078:
            r9.element = r0
            android.view.ViewGroup$LayoutParams r8 = r1.getLayoutParams()
            java.lang.String r10 = "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams"
            kotlin.jvm.internal.Intrinsics.f(r8, r10)
            androidx.recyclerview.widget.RecyclerView$n r8 = (androidx.recyclerview.widget.RecyclerView.n) r8
            r8.width = r7
            r1.setLayoutParams(r8)
            boolean r8 = r9.element
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "MOVE dist="
            r9.append(r10)
            r9.append(r6)
            java.lang.String r6 = ", width="
            r9.append(r6)
            r9.append(r7)
            java.lang.String r6 = ", atMax="
            r9.append(r6)
            r9.append(r8)
        L_0x00a9:
            return r4
        L_0x00aa:
            android.view.View r6 = r13.findViewByPosition(r7)
            boolean r7 = r9.element
            if (r6 == 0) goto L_0x00bb
            int r8 = r6.getWidth()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            goto L_0x00bc
        L_0x00bb:
            r8 = r3
        L_0x00bc:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = "UP atMax="
            r13.append(r14)
            r13.append(r7)
            java.lang.String r7 = ", 宽="
            r13.append(r7)
            r13.append(r8)
            if (r6 == 0) goto L_0x0100
            boolean r7 = r9.element
            if (r7 == 0) goto L_0x00f5
            com.transsion.ugcvideodetail.api.bean.UGCCollection r7 = r11.getCollection()
            if (r7 == 0) goto L_0x00ee
            java.util.List r7 = r7.getVideos()
            if (r7 == 0) goto L_0x00ee
            java.lang.Object r7 = kotlin.collections.CollectionsKt.k0(r7)
            com.transsion.ugcvideodetail.api.bean.UGCVideo r7 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r7
            if (r7 == 0) goto L_0x00ee
            com.transsion.search_pugc.constant.a.h(r7, r4, r0, r3)
        L_0x00ee:
            int r7 = r12.getBindingAdapterPosition()
            r10.d(r11, r7)
        L_0x00f5:
            int r7 = r6.getWidth()
            int r8 = r10.L()
            r10.E(r6, r7, r8)
        L_0x0100:
            r9.element = r4
            goto L_0x012a
        L_0x0103:
            float r6 = r14.getX()
            r8.element = r6
            r9.element = r4
            if (r1 == 0) goto L_0x0115
            int r7 = r1.getWidth()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
        L_0x0115:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "DOWN startX="
            r7.append(r8)
            r7.append(r6)
            java.lang.String r6 = " 初始宽="
            r7.append(r6)
            r7.append(r3)
        L_0x012a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.search_pugc.fragment.result.provider.k.I(com.transsion.search_pugc.fragment.result.provider.FooterStretchRecyclerView, com.transsion.search_pugc.fragment.result.adapter.a, kotlin.jvm.internal.Ref$FloatRef, kotlin.jvm.internal.Ref$BooleanRef, com.transsion.search_pugc.fragment.result.provider.k, com.transsion.search_pugc.bean.SearchResultItem, com.chad.library.adapter.base.viewholder.BaseViewHolder, android.view.View, android.view.MotionEvent):boolean");
    }

    /* access modifiers changed from: private */
    public static final void J(SearchResultItem searchResultItem, k kVar, BaseViewHolder baseViewHolder, View view) {
        List<UGCVideo> videos;
        UGCVideo uGCVideo;
        UGCCollection collection = searchResultItem.getCollection();
        if (!(collection == null || (videos = collection.getVideos()) == null || (uGCVideo = (UGCVideo) CollectionsKt.k0(videos)) == null)) {
            com.transsion.search_pugc.constant.a.h(uGCVideo, false, 1, (Object) null);
        }
        kVar.d(searchResultItem, baseViewHolder.getBindingAdapterPosition());
    }

    private final int K() {
        return ((Number) this.f64670g.getValue()).intValue();
    }

    private final int L() {
        return ((Number) this.f64669f.getValue()).intValue();
    }

    /* access modifiers changed from: private */
    public static final int M() {
        return i.e(52.0f);
    }

    /* access modifiers changed from: private */
    public static final int N() {
        return i.e(26.0f);
    }

    private final void O(SearchResultItem searchResultItem) {
        List<UGCVideo> videos;
        UGCCollection collection = searchResultItem.getCollection();
        if (collection != null && (videos = collection.getVideos()) != null) {
            int i11 = 0;
            for (Object next : videos) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.u();
                }
                e((UGCVideo) next, i11);
                i11 = i12;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x0136  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0150  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0177  */
    /* renamed from: G */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(com.chad.library.adapter.base.viewholder.BaseViewHolder r13, com.transsion.search_pugc.bean.SearchResultItem r14) {
        /*
            r12 = this;
            r0 = 0
            r1 = 1
            java.lang.String r2 = "helper"
            kotlin.jvm.internal.Intrinsics.h(r13, r2)
            java.lang.String r2 = "item"
            kotlin.jvm.internal.Intrinsics.h(r14, r2)
            com.transsion.ugcvideodetail.api.bean.UGCCollection r2 = r14.getCollection()
            r3 = 0
            if (r2 == 0) goto L_0x002e
            java.util.List r2 = r2.getVideos()
            if (r2 == 0) goto L_0x002e
            java.lang.Object r2 = kotlin.collections.CollectionsKt.k0(r2)
            com.transsion.ugcvideodetail.api.bean.UGCVideo r2 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r2
            if (r2 == 0) goto L_0x002e
            int r4 = com.transsion.search.R$id.iv_ic
            android.view.View r4 = r13.getView(r4)
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r5 = 4
            com.transsion.ugcvideodetail.api.UGCVideoTypeKt.i(r4, r2, r3, r5, r3)
            goto L_0x0037
        L_0x002e:
            int r2 = com.transsion.search.R$id.iv_ic
            int r4 = com.transsion.ugcvideodetail.api.UGCVideoTypeKt.e(r3)
            r13.setImageResource(r2, r4)
        L_0x0037:
            int r2 = com.transsion.search.R$id.tv_collection_info
            com.transsion.ugcvideodetail.api.bean.UGCCollection r4 = r14.getCollection()
            if (r4 == 0) goto L_0x005c
            java.lang.String r4 = r4.getTitle()
            if (r4 == 0) goto L_0x005c
            android.content.Context r5 = r12.k()
            com.transsion.search_pugc.g$b r6 = com.transsion.search_pugc.g.f61110h
            android.content.Context r7 = r12.k()
            com.transsion.search_pugc.g r6 = r6.a(r7)
            java.lang.String r6 = r6.e()
            android.text.SpannableString r4 = com.transsion.search_pugc.constant.a.d(r4, r5, r6)
            goto L_0x005d
        L_0x005c:
            r4 = r3
        L_0x005d:
            r13.setText((int) r2, (java.lang.CharSequence) r4)
            android.text.SpannableStringBuilder r2 = new android.text.SpannableStringBuilder
            r2.<init>()
            com.transsion.ugcvideodetail.api.bean.UGCCollection r4 = r14.getCollection()
            if (r4 == 0) goto L_0x008e
            java.lang.Integer r4 = r4.getVideoNum()
            if (r4 == 0) goto L_0x008e
            int r4 = r4.intValue()
            android.content.Context r5 = r12.k()
            android.content.res.Resources r5 = r5.getResources()
            int r6 = com.transsion.baseui.R$plurals.videos_count_text
            java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r8 = new java.lang.Object[r1]
            r8[r0] = r7
            java.lang.String r4 = r5.getQuantityString(r6, r4, r8)
            r2.append(r4)
        L_0x008e:
            java.lang.String r4 = "￼"
            r2.append(r4)
            android.content.Context r4 = r12.k()
            android.text.style.ImageSpan r4 = com.transsion.search_pugc.h.a(r4)
            int r5 = r2.length()
            int r5 = r5 - r1
            int r6 = r2.length()
            r7 = 33
            r2.setSpan(r4, r5, r6, r7)
            com.transsion.ugcvideodetail.api.bean.UGCCollection r4 = r14.getCollection()
            if (r4 == 0) goto L_0x00ba
            java.lang.String r4 = r4.getWatchNum()
            if (r4 == 0) goto L_0x00ba
            java.lang.String r4 = com.transsion.search_pugc.constant.a.l(r4)
            goto L_0x00bb
        L_0x00ba:
            r4 = r3
        L_0x00bb:
            android.content.Context r5 = r12.k()
            int r6 = com.transsion.search.R$string.views
            java.lang.String r5 = r5.getString(r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r4)
            java.lang.String r4 = " "
            r6.append(r4)
            r6.append(r5)
            java.lang.String r4 = r6.toString()
            r2.append(r4)
            int r4 = com.transsion.search.R$id.tv_info
            android.view.View r4 = r13.getView(r4)
            android.widget.TextView r4 = (android.widget.TextView) r4
            r4.setText(r2)
            int r2 = com.transsion.search.R$id.view_into
            android.view.View r2 = r13.getView(r2)
            com.transsion.search_pugc.fragment.result.provider.e r4 = new com.transsion.search_pugc.fragment.result.provider.e
            r4.<init>(r14, r12, r13)
            r2.setOnClickListener(r4)
            int r2 = com.transsion.search.R$id.f33512rv
            android.view.View r2 = r13.getView(r2)
            com.transsion.search_pugc.fragment.result.provider.FooterStretchRecyclerView r2 = (com.transsion.search_pugc.fragment.result.provider.FooterStretchRecyclerView) r2
            androidx.recyclerview.widget.LinearLayoutManager r4 = new androidx.recyclerview.widget.LinearLayoutManager
            android.content.Context r5 = r2.getContext()
            r4.<init>(r5, r0, r0)
            r2.setLayoutManager(r4)
            com.transsion.search_pugc.fragment.result.adapter.a r6 = new com.transsion.search_pugc.fragment.result.adapter.a
            r6.<init>(r1)
            com.transsion.ugcvideodetail.api.bean.UGCCollection r4 = r14.getCollection()
            if (r4 == 0) goto L_0x0119
            java.util.List r4 = r4.getVideos()
            goto L_0x011a
        L_0x0119:
            r4 = r3
        L_0x011a:
            r5 = r4
            java.util.Collection r5 = (java.util.Collection) r5
            r7 = 5
            if (r5 == 0) goto L_0x0133
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L_0x0127
            goto L_0x0133
        L_0x0127:
            if (r4 == 0) goto L_0x012e
            int r5 = r4.size()
            goto L_0x012f
        L_0x012e:
            r5 = r0
        L_0x012f:
            if (r5 <= r7) goto L_0x0133
            r5 = r1
            goto L_0x0134
        L_0x0133:
            r5 = r0
        L_0x0134:
            if (r5 == 0) goto L_0x013e
            if (r4 == 0) goto L_0x013d
            java.util.List r4 = r4.subList(r0, r7)
            goto L_0x013e
        L_0x013d:
            r4 = r3
        L_0x013e:
            if (r4 == 0) goto L_0x015b
            java.util.List r0 = com.transsion.search_pugc.constant.a.k(r4)
            if (r0 == 0) goto L_0x015b
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.List r0 = kotlin.collections.CollectionsKt.U0(r0)
            if (r0 == 0) goto L_0x015b
            if (r5 == 0) goto L_0x015a
            com.transsion.search_pugc.constant.ResultCollectItemWrapper r4 = new com.transsion.search_pugc.constant.ResultCollectItemWrapper
            com.transsion.search_pugc.constant.ResultCollectItemWrapper$Type r7 = com.transsion.search_pugc.constant.ResultCollectItemWrapper.Type.FOOTER
            r4.<init>(r3, r7, r1, r3)
            r0.add(r4)
        L_0x015a:
            r3 = r0
        L_0x015b:
            java.util.Collection r3 = (java.util.Collection) r3
            r6.n1(r3)
            com.transsion.search_pugc.fragment.result.provider.f r0 = new com.transsion.search_pugc.fragment.result.provider.f
            r0.<init>(r6, r12)
            r6.w1(r0)
            r2.setAdapter(r6)
            kotlin.jvm.internal.Ref$FloatRef r7 = new kotlin.jvm.internal.Ref$FloatRef
            r7.<init>()
            kotlin.jvm.internal.Ref$BooleanRef r8 = new kotlin.jvm.internal.Ref$BooleanRef
            r8.<init>()
            if (r5 == 0) goto L_0x0184
            com.transsion.search_pugc.fragment.result.provider.g r0 = new com.transsion.search_pugc.fragment.result.provider.g
            r4 = r0
            r5 = r2
            r9 = r12
            r10 = r14
            r11 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r2.setOnTouchListener(r0)
        L_0x0184:
            r12.O(r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.search_pugc.fragment.result.provider.k.b(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.transsion.search_pugc.bean.SearchResultItem):void");
    }

    public void a(UGCVideo uGCVideo, int i11) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.f64668e.a(uGCVideo, i11);
    }

    public void c(UGCVideo uGCVideo, int i11) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.f64668e.c(uGCVideo, i11);
    }

    public void d(SearchResultItem searchResultItem, int i11) {
        Intrinsics.h(searchResultItem, WebConstants.FIELD_ITEM);
        this.f64668e.d(searchResultItem, i11);
    }

    public void e(UGCVideo uGCVideo, int i11) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.f64668e.e(uGCVideo, i11);
    }

    public int l() {
        return SearchType.UGC_COLLECTION.ordinal();
    }

    public int m() {
        return R$layout.provider_result_collection;
    }
}
