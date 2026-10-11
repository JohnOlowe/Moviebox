package com.transsion.search_pugc.fragment.result.provider;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.search.R$layout;
import com.transsion.search_pugc.constant.ResultCollectItemWrapper;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: source */
public final class b extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final boolean f64651e;

    /* renamed from: f  reason: collision with root package name */
    private final int f64652f;

    public b() {
        this(false, 1, (DefaultConstructorMarker) null);
    }

    public int l() {
        return this.f64652f;
    }

    public int m() {
        return R$layout.item_search_collection;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0097, code lost:
        if (r1 == null) goto L_0x0099;
     */
    /* renamed from: y */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(com.chad.library.adapter.base.viewholder.BaseViewHolder r7, com.transsion.search_pugc.constant.ResultCollectItemWrapper r8) {
        /*
            r6 = this;
            java.lang.String r0 = "helper"
            kotlin.jvm.internal.Intrinsics.h(r7, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.h(r8, r0)
            int r0 = com.transsion.search.R$id.v_corner
            com.transsion.ugcvideodetail.api.bean.UGCVideo r1 = r8.a()
            r2 = 0
            if (r1 == 0) goto L_0x0018
            java.lang.String r1 = r1.getCorner()
            goto L_0x0019
        L_0x0018:
            r1 = r2
        L_0x0019:
            r3 = 1
            if (r1 == 0) goto L_0x0025
            int r1 = r1.length()
            if (r1 != 0) goto L_0x0023
            goto L_0x0025
        L_0x0023:
            r1 = 0
            goto L_0x0026
        L_0x0025:
            r1 = r3
        L_0x0026:
            r1 = r1 ^ r3
            r7.setVisible(r0, r1)
            int r0 = com.transsion.search.R$id.tv_view_resource_corner
            com.transsion.ugcvideodetail.api.bean.UGCVideo r1 = r8.a()
            if (r1 == 0) goto L_0x0037
            java.lang.String r1 = r1.getCorner()
            goto L_0x0038
        L_0x0037:
            r1 = r2
        L_0x0038:
            r7.setText((int) r0, (java.lang.CharSequence) r1)
            int r0 = com.transsion.search.R$id.tv_view_resource_tag
            com.transsion.ugcvideodetail.api.bean.UGCVideo r1 = r8.a()
            if (r1 == 0) goto L_0x0052
            java.lang.Long r1 = r1.getDuration()
            if (r1 == 0) goto L_0x0052
            long r4 = r1.longValue()
            java.lang.String r1 = com.transsion.search_pugc.constant.a.j(r4)
            goto L_0x0053
        L_0x0052:
            r1 = r2
        L_0x0053:
            r7.setText((int) r0, (java.lang.CharSequence) r1)
            com.transsion.ugcvideodetail.api.bean.UGCVideo r0 = r8.a()
            if (r0 == 0) goto L_0x0069
            int r1 = com.transsion.search.R$id.iv_view_resource_tag
            android.view.View r1 = r7.getView(r1)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            r4 = 4
            com.transsion.ugcvideodetail.api.UGCVideoTypeKt.i(r1, r0, r2, r4, r2)
            goto L_0x0072
        L_0x0069:
            int r0 = com.transsion.search.R$id.iv_view_resource_tag
            int r1 = com.transsion.ugcvideodetail.api.UGCVideoTypeKt.e(r2)
            r7.setImageResource(r0, r1)
        L_0x0072:
            int r0 = com.transsion.search.R$id.tv_title
            android.view.View r0 = r7.getView(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            boolean r1 = r6.f64651e
            java.lang.String r4 = "getContext(...)"
            if (r1 == 0) goto L_0x00c1
            r0.setLines(r3)
            com.transsion.ugcvideodetail.api.bean.UGCVideo r1 = r8.a()
            if (r1 == 0) goto L_0x0099
            java.lang.String r1 = r1.getEpTitle()
            if (r1 == 0) goto L_0x0099
            boolean r3 = kotlin.text.StringsKt.q0(r1)
            if (r3 != 0) goto L_0x0096
            goto L_0x0097
        L_0x0096:
            r1 = r2
        L_0x0097:
            if (r1 != 0) goto L_0x00a5
        L_0x0099:
            com.transsion.ugcvideodetail.api.bean.UGCVideo r1 = r8.a()
            if (r1 == 0) goto L_0x00a4
            java.lang.String r1 = r1.getTitle()
            goto L_0x00a5
        L_0x00a4:
            r1 = r2
        L_0x00a5:
            if (r1 == 0) goto L_0x00ea
            android.content.Context r2 = r0.getContext()
            kotlin.jvm.internal.Intrinsics.g(r2, r4)
            com.transsion.search_pugc.g$b r3 = com.transsion.search_pugc.g.f61110h
            android.content.Context r4 = r0.getContext()
            com.transsion.search_pugc.g r3 = r3.a(r4)
            java.lang.String r3 = r3.e()
            android.text.SpannableString r2 = com.transsion.search_pugc.constant.a.d(r1, r2, r3)
            goto L_0x00ea
        L_0x00c1:
            r1 = 2
            r0.setLines(r1)
            com.transsion.ugcvideodetail.api.bean.UGCVideo r1 = r8.a()
            if (r1 == 0) goto L_0x00ea
            java.lang.String r1 = r1.getTitle()
            if (r1 == 0) goto L_0x00ea
            android.content.Context r2 = r0.getContext()
            kotlin.jvm.internal.Intrinsics.g(r2, r4)
            com.transsion.search_pugc.g$b r3 = com.transsion.search_pugc.g.f61110h
            android.content.Context r4 = r0.getContext()
            com.transsion.search_pugc.g r3 = r3.a(r4)
            java.lang.String r3 = r3.e()
            android.text.SpannableString r2 = com.transsion.search_pugc.constant.a.d(r1, r2, r3)
        L_0x00ea:
            r0.setText(r2)
            ej.f$a r0 = ej.f.f61182a
            android.content.Context r1 = r6.k()
            ej.f$b r0 = r0.m(r1)
            com.transsion.ugcvideodetail.api.bean.UGCVideo r1 = r8.a()
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x010b
            com.transsion.moviedetailapi.bean.Cover r1 = r1.getCover()
            if (r1 == 0) goto L_0x010b
            java.lang.String r1 = r1.getThumbnail()
            if (r1 != 0) goto L_0x010c
        L_0x010b:
            r1 = r2
        L_0x010c:
            ej.f$b r0 = r0.l(r1)
            com.transsion.ugcvideodetail.api.bean.UGCVideo r8 = r8.a()
            if (r8 == 0) goto L_0x0124
            com.transsion.moviedetailapi.bean.Cover r8 = r8.getCover()
            if (r8 == 0) goto L_0x0124
            java.lang.String r8 = r8.getUrl()
            if (r8 != 0) goto L_0x0123
            goto L_0x0124
        L_0x0123:
            r2 = r8
        L_0x0124:
            ej.f$b r8 = r0.g(r2)
            int r0 = com.transsion.search.R$id.iv_cover
            android.view.View r7 = r7.getView(r0)
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r8.d(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.search_pugc.fragment.result.provider.b.b(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.transsion.search_pugc.constant.ResultCollectItemWrapper):void");
    }

    public b(boolean z10) {
        this.f64651e = z10;
        this.f64652f = ResultCollectItemWrapper.Type.DATA.ordinal();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z10);
    }
}
