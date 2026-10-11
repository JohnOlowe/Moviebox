package com.transsion.search_pugc.fragment.result.provider;

import android.animation.ValueAnimator;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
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
import com.transsion.search_pugc.constant.a;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.web.api.WebConstants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: source */
public final class s extends BaseItemProvider implements t {

    /* renamed from: e  reason: collision with root package name */
    private final /* synthetic */ t f64685e;

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f64686f = LazyKt.b(new m());

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f64687g = LazyKt.b(new n());

    /* renamed from: h  reason: collision with root package name */
    private final float f64688h = 0.95f;

    public s(t tVar) {
        Intrinsics.h(tVar, "reportable");
        this.f64685e = tVar;
    }

    private final void E(View view, int i11, int i12) {
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{i11, i12});
        ofInt.setDuration(200);
        ofInt.addUpdateListener(new r(view));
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
    public static final void H(SearchResultItem searchResultItem, s sVar, BaseViewHolder baseViewHolder, View view) {
        UGCVerticalRank verticalRank = searchResultItem.getVerticalRank();
        if (verticalRank != null) {
            a.f(verticalRank, searchResultItem.getOps());
        }
        sVar.d(searchResultItem, baseViewHolder.getBindingAdapterPosition());
    }

    /* access modifiers changed from: private */
    public static final void I(com.transsion.search_pugc.fragment.result.adapter.a aVar, s sVar, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        UGCVideo a11 = ((ResultCollectItemWrapper) aVar.getData().get(i11)).a();
        if (a11 != null) {
            a.h(a11, false, 1, (Object) null);
            sVar.a(a11, i11);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0023, code lost:
        if (r2 != 3) goto L_0x0150;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean J(com.transsion.search_pugc.fragment.result.provider.FooterStretchRecyclerView r6, com.transsion.search_pugc.fragment.result.adapter.a r7, kotlin.jvm.internal.Ref.FloatRef r8, kotlin.jvm.internal.Ref.BooleanRef r9, com.transsion.search_pugc.fragment.result.provider.s r10, com.transsion.search_pugc.bean.SearchResultItem r11, com.chad.library.adapter.base.viewholder.BaseViewHolder r12, android.view.View r13, android.view.MotionEvent r14) {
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
            if (r2 == 0) goto L_0x0129
            if (r2 == r0) goto L_0x00dc
            r5 = 2
            if (r2 == r5) goto L_0x0027
            r6 = 3
            if (r2 == r6) goto L_0x00dc
            goto L_0x0150
        L_0x0027:
            boolean r6 = r6.canScrollHorizontally(r0)
            if (r6 != 0) goto L_0x00db
            if (r1 == 0) goto L_0x00db
            float r6 = r8.element
            r7 = 0
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 != 0) goto L_0x003e
            float r6 = r14.getX()
            r8.element = r6
            r9.element = r4
        L_0x003e:
            float r6 = r8.element
            float r7 = r14.getX()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "startX = "
            r11.append(r12)
            r11.append(r6)
            java.lang.String r6 = ", event.x= "
            r11.append(r6)
            r11.append(r7)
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
            if (r7 <= r8) goto L_0x008b
            int r7 = r10.K()
        L_0x008b:
            int r8 = r10.L()
            int r11 = r10.K()
            int r12 = r10.L()
            int r11 = r11 - r12
            float r11 = (float) r11
            float r12 = r10.f64688h
            float r11 = r11 * r12
            int r11 = (int) r11
            int r8 = r8 + r11
            if (r7 < r8) goto L_0x00a1
            goto L_0x00a2
        L_0x00a1:
            r0 = r4
        L_0x00a2:
            r9.element = r0
            android.view.ViewGroup$LayoutParams r8 = r1.getLayoutParams()
            java.lang.String r11 = "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams"
            kotlin.jvm.internal.Intrinsics.f(r8, r11)
            androidx.recyclerview.widget.RecyclerView$n r8 = (androidx.recyclerview.widget.RecyclerView.n) r8
            int r10 = r10.L()
            int r10 = java.lang.Math.max(r7, r10)
            r8.width = r10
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
        L_0x00db:
            return r4
        L_0x00dc:
            android.view.View r6 = r13.findViewByPosition(r7)
            boolean r7 = r9.element
            if (r6 == 0) goto L_0x00ec
            int r8 = r6.getWidth()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r8)
        L_0x00ec:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r13 = "UP atMax="
            r8.append(r13)
            r8.append(r7)
            java.lang.String r7 = ", 宽="
            r8.append(r7)
            r8.append(r3)
            if (r6 == 0) goto L_0x0126
            boolean r7 = r9.element
            if (r7 == 0) goto L_0x011b
            com.transsion.ugcvideodetail.api.bean.UGCVerticalRank r7 = r11.getVerticalRank()
            if (r7 == 0) goto L_0x0114
            java.lang.String r8 = r11.getOps()
            com.transsion.search_pugc.constant.a.f(r7, r8)
        L_0x0114:
            int r7 = r12.getBindingAdapterPosition()
            r10.d(r11, r7)
        L_0x011b:
            int r7 = r6.getWidth()
            int r8 = r10.L()
            r10.E(r6, r7, r8)
        L_0x0126:
            r9.element = r4
            goto L_0x0150
        L_0x0129:
            float r6 = r14.getX()
            r8.element = r6
            r9.element = r4
            if (r1 == 0) goto L_0x013b
            int r7 = r1.getWidth()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
        L_0x013b:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "--------------------------------DOWN startX="
            r7.append(r8)
            r7.append(r6)
            java.lang.String r6 = " 初始宽="
            r7.append(r6)
            r7.append(r3)
        L_0x0150:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.search_pugc.fragment.result.provider.s.J(com.transsion.search_pugc.fragment.result.provider.FooterStretchRecyclerView, com.transsion.search_pugc.fragment.result.adapter.a, kotlin.jvm.internal.Ref$FloatRef, kotlin.jvm.internal.Ref$BooleanRef, com.transsion.search_pugc.fragment.result.provider.s, com.transsion.search_pugc.bean.SearchResultItem, com.chad.library.adapter.base.viewholder.BaseViewHolder, android.view.View, android.view.MotionEvent):boolean");
    }

    private final int K() {
        return ((Number) this.f64687g.getValue()).intValue();
    }

    private final int L() {
        return ((Number) this.f64686f.getValue()).intValue();
    }

    private final SpannableStringBuilder M(String str, String str2, int i11) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int o02 = StringsKt.o0(str, str2, 0, false, 6, (Object) null);
        if (o02 >= 0) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i11), o02, str2.length() + o02, 33);
        }
        return spannableStringBuilder;
    }

    /* access modifiers changed from: private */
    public static final int N() {
        return i.e(52.0f);
    }

    /* access modifiers changed from: private */
    public static final int O() {
        return i.e(26.0f);
    }

    private final void P(SearchResultItem searchResultItem) {
        List<UGCVideo> videos;
        UGCVerticalRank verticalRank = searchResultItem.getVerticalRank();
        if (verticalRank != null && (videos = verticalRank.getVideos()) != null) {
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

    /* JADX WARNING: Removed duplicated region for block: B:30:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0115  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x013c  */
    /* renamed from: G */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(com.chad.library.adapter.base.viewholder.BaseViewHolder r11, com.transsion.search_pugc.bean.SearchResultItem r12) {
        /*
            r10 = this;
            r0 = 0
            r1 = 1
            java.lang.String r2 = "helper"
            kotlin.jvm.internal.Intrinsics.h(r11, r2)
            java.lang.String r2 = "item"
            kotlin.jvm.internal.Intrinsics.h(r12, r2)
            int r2 = com.transsion.search.R$id.tv_collection_info
            android.content.Context r3 = r10.k()
            int r4 = com.transsion.search.R$string.collection
            java.lang.String r3 = r3.getString(r4)
            com.transsion.ugcvideodetail.api.bean.UGCVerticalRank r4 = r12.getVerticalRank()
            r5 = 0
            if (r4 == 0) goto L_0x0024
            java.lang.String r4 = r4.getTitle()
            goto L_0x0025
        L_0x0024:
            r4 = r5
        L_0x0025:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r3)
            java.lang.String r3 = " • "
            r6.append(r3)
            r6.append(r4)
            java.lang.String r3 = r6.toString()
            com.transsion.ugcvideodetail.api.bean.UGCVerticalRank r4 = r12.getVerticalRank()
            if (r4 == 0) goto L_0x005c
            java.lang.String r4 = r4.getTitle()
            if (r4 == 0) goto L_0x005c
            android.content.Context r6 = r10.k()
            com.transsion.search_pugc.g$b r8 = com.transsion.search_pugc.g.f61110h
            android.content.Context r9 = r10.k()
            com.transsion.search_pugc.g r8 = r8.a(r9)
            java.lang.String r8 = r8.e()
            android.text.SpannableString r4 = com.transsion.search_pugc.constant.a.d(r4, r6, r8)
            goto L_0x005d
        L_0x005c:
            r4 = r5
        L_0x005d:
            java.lang.String r4 = java.lang.String.valueOf(r4)
            android.content.Context r6 = r10.k()
            int r8 = com.tn.lib.widget.R$color.white
            int r6 = r6.getColor(r8)
            android.text.SpannableStringBuilder r3 = r10.M(r3, r4, r6)
            r11.setText((int) r2, (java.lang.CharSequence) r3)
            android.text.SpannableStringBuilder r2 = new android.text.SpannableStringBuilder
            r2.<init>()
            com.transsion.ugcvideodetail.api.bean.UGCVerticalRank r3 = r12.getVerticalRank()
            if (r3 == 0) goto L_0x00a0
            java.lang.Integer r3 = r3.getCount()
            if (r3 == 0) goto L_0x00a0
            int r3 = r3.intValue()
            android.content.Context r4 = r10.k()
            android.content.res.Resources r4 = r4.getResources()
            int r6 = com.transsion.baseui.R$plurals.videos_count_text
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r9 = new java.lang.Object[r1]
            r9[r0] = r8
            java.lang.String r3 = r4.getQuantityString(r6, r3, r9)
            r2.append(r3)
        L_0x00a0:
            int r3 = com.transsion.search.R$id.tv_info
            android.view.View r3 = r11.getView(r3)
            android.widget.TextView r3 = (android.widget.TextView) r3
            r3.setText(r2)
            int r2 = com.transsion.search.R$id.view_into
            android.view.View r2 = r11.getView(r2)
            com.transsion.search_pugc.fragment.result.provider.o r3 = new com.transsion.search_pugc.fragment.result.provider.o
            r3.<init>(r12, r10, r11)
            r2.setOnClickListener(r3)
            int r2 = com.transsion.search.R$id.f33512rv
            android.view.View r2 = r11.getView(r2)
            r8 = r2
            com.transsion.search_pugc.fragment.result.provider.FooterStretchRecyclerView r8 = (com.transsion.search_pugc.fragment.result.provider.FooterStretchRecyclerView) r8
            androidx.recyclerview.widget.LinearLayoutManager r2 = new androidx.recyclerview.widget.LinearLayoutManager
            android.content.Context r3 = r8.getContext()
            r2.<init>(r3, r0, r0)
            r8.setLayoutManager(r2)
            com.transsion.search_pugc.fragment.result.adapter.a r2 = new com.transsion.search_pugc.fragment.result.adapter.a
            r2.<init>(r0, r1, r5)
            com.transsion.ugcvideodetail.api.bean.UGCVerticalRank r3 = r12.getVerticalRank()
            if (r3 == 0) goto L_0x00de
            java.util.List r3 = r3.getVideos()
            goto L_0x00df
        L_0x00de:
            r3 = r5
        L_0x00df:
            r4 = r3
            java.util.Collection r4 = (java.util.Collection) r4
            r6 = 5
            if (r4 == 0) goto L_0x00f8
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L_0x00ec
            goto L_0x00f8
        L_0x00ec:
            if (r3 == 0) goto L_0x00f3
            int r4 = r3.size()
            goto L_0x00f4
        L_0x00f3:
            r4 = r0
        L_0x00f4:
            if (r4 < r6) goto L_0x00f8
            r4 = r1
            goto L_0x00f9
        L_0x00f8:
            r4 = r0
        L_0x00f9:
            if (r4 == 0) goto L_0x0103
            if (r3 == 0) goto L_0x0102
            java.util.List r3 = r3.subList(r0, r6)
            goto L_0x0103
        L_0x0102:
            r3 = r5
        L_0x0103:
            if (r3 == 0) goto L_0x0120
            java.util.List r0 = com.transsion.search_pugc.constant.a.k(r3)
            if (r0 == 0) goto L_0x0120
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.List r0 = kotlin.collections.CollectionsKt.U0(r0)
            if (r0 == 0) goto L_0x0120
            if (r4 == 0) goto L_0x011f
            com.transsion.search_pugc.constant.ResultCollectItemWrapper r3 = new com.transsion.search_pugc.constant.ResultCollectItemWrapper
            com.transsion.search_pugc.constant.ResultCollectItemWrapper$Type r6 = com.transsion.search_pugc.constant.ResultCollectItemWrapper.Type.FOOTER
            r3.<init>(r5, r6, r1, r5)
            r0.add(r3)
        L_0x011f:
            r5 = r0
        L_0x0120:
            java.util.Collection r5 = (java.util.Collection) r5
            r2.n1(r5)
            com.transsion.search_pugc.fragment.result.provider.p r0 = new com.transsion.search_pugc.fragment.result.provider.p
            r0.<init>(r2, r10)
            r2.w1(r0)
            r8.setAdapter(r2)
            kotlin.jvm.internal.Ref$FloatRef r3 = new kotlin.jvm.internal.Ref$FloatRef
            r3.<init>()
            kotlin.jvm.internal.Ref$BooleanRef r5 = new kotlin.jvm.internal.Ref$BooleanRef
            r5.<init>()
            if (r4 == 0) goto L_0x014a
            com.transsion.search_pugc.fragment.result.provider.q r9 = new com.transsion.search_pugc.fragment.result.provider.q
            r0 = r9
            r1 = r8
            r4 = r5
            r5 = r10
            r6 = r12
            r7 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.setOnTouchListener(r9)
        L_0x014a:
            r10.P(r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.search_pugc.fragment.result.provider.s.b(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.transsion.search_pugc.bean.SearchResultItem):void");
    }

    public void a(UGCVideo uGCVideo, int i11) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.f64685e.a(uGCVideo, i11);
    }

    public void c(UGCVideo uGCVideo, int i11) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.f64685e.c(uGCVideo, i11);
    }

    public void d(SearchResultItem searchResultItem, int i11) {
        Intrinsics.h(searchResultItem, WebConstants.FIELD_ITEM);
        this.f64685e.d(searchResultItem, i11);
    }

    public void e(UGCVideo uGCVideo, int i11) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.f64685e.e(uGCVideo, i11);
    }

    public int l() {
        return SearchType.VERTICAL_RANK.ordinal();
    }

    public int m() {
        return R$layout.provider_result_collection;
    }
}
