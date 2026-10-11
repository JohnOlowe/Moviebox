package com.transsion.home.tv.adapter;

import android.view.View;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$layout;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.moviedetailapi.bean.PostItemType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class k extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final Function2 f54681e;

    /* renamed from: f  reason: collision with root package name */
    private final Function0 f54682f;

    public k(Function2 function2, Function0 function0) {
        Intrinsics.h(function2, "click");
        Intrinsics.h(function0, "firstChannelId");
        this.f54681e = function2;
        this.f54682f = function0;
    }

    /* access modifiers changed from: private */
    public static final void A(k kVar, TvChannelItem tvChannelItem, BaseViewHolder baseViewHolder, View view) {
        kVar.f54681e.invoke(tvChannelItem, Integer.valueOf(baseViewHolder.getBindingAdapterPosition()));
    }

    public int l() {
        return PostItemType.TV_CHANNEL_ITEM.ordinal();
    }

    public int m() {
        return R$layout.item_tv_channel;
    }

    /* JADX WARNING: type inference failed for: r4v6, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* renamed from: z */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(com.chad.library.adapter.base.viewholder.BaseViewHolder r7, com.transsion.home.bean.OperateItem r8) {
        /*
            r6 = this;
            java.lang.String r0 = "helper"
            kotlin.jvm.internal.Intrinsics.h(r7, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.h(r8, r0)
            com.transsion.home.tv.bean.TvChannelItem r8 = r8.getTvChannelItem()
            if (r8 != 0) goto L_0x0011
            return
        L_0x0011:
            int r0 = com.transsion.home.R$id.tvChannelName
            android.view.View r0 = r7.getView(r0)
            com.noober.background.view.BLTextView r0 = (com.noober.background.view.BLTextView) r0
            java.lang.String r1 = r8.getTitle()
            java.lang.String r2 = ""
            if (r1 != 0) goto L_0x0022
            r1 = r2
        L_0x0022:
            r0.setText(r1)
            int r0 = com.transsion.home.R$id.tvLanguage
            android.view.View r0 = r7.getView(r0)
            com.noober.background.view.BLTextView r0 = (com.noober.background.view.BLTextView) r0
            java.util.List r1 = r8.getLanguageCodes()
            r3 = 0
            if (r1 == 0) goto L_0x003b
            java.lang.Object r1 = kotlin.collections.CollectionsKt.k0(r1)
            java.lang.String r1 = (java.lang.String) r1
            goto L_0x003c
        L_0x003b:
            r1 = r3
        L_0x003c:
            if (r1 != 0) goto L_0x003f
            r1 = r2
        L_0x003f:
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r1 = r1.toUpperCase(r4)
            java.lang.String r4 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.g(r1, r4)
            r0.setText(r1)
            int r0 = com.transsion.home.R$id.ivChannelFlag
            android.view.View r0 = r7.getView(r0)
            com.google.android.material.imageview.ShapeableImageView r0 = (com.google.android.material.imageview.ShapeableImageView) r0
            com.transsion.home.tv.bean.ImageInfo r1 = r8.getCountryFlagImage()
            if (r1 == 0) goto L_0x0060
            java.lang.String r1 = r1.getUrl()
            goto L_0x0061
        L_0x0060:
            r1 = r3
        L_0x0061:
            if (r1 != 0) goto L_0x0064
            goto L_0x0065
        L_0x0064:
            r2 = r1
        L_0x0065:
            boolean r1 = android.text.TextUtils.isEmpty(r2)
            if (r1 == 0) goto L_0x0071
            int r1 = com.transsion.home.R$drawable.ic_tv_country_flag_default
            r0.setImageResource(r1)
            goto L_0x008c
        L_0x0071:
            ej.f$a r1 = ej.f.f61182a
            android.content.Context r4 = r6.k()
            ej.f$b r1 = r1.m(r4)
            ej.f$b r1 = r1.g(r2)
            ej.f$b r1 = r1.l(r2)
            int r2 = com.transsion.home.R$drawable.ic_tv_country_flag_default
            ej.f$b r1 = r1.i(r2)
            r1.d(r0)
        L_0x008c:
            int r0 = com.transsion.home.R$id.btnWatch
            android.view.View r0 = r7.getView(r0)
            com.noober.background.view.BLFrameLayout r0 = (com.noober.background.view.BLFrameLayout) r0
            java.lang.String r1 = r8.getChannelId()
            if (r1 == 0) goto L_0x00ac
            java.lang.String r1 = r8.getChannelId()
            kotlin.jvm.functions.Function0 r2 = r6.f54682f
            java.lang.Object r2 = r2.invoke()
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r2)
            if (r1 == 0) goto L_0x00ac
            r1 = 1
            goto L_0x00ad
        L_0x00ac:
            r1 = 0
        L_0x00ad:
            android.content.Context r2 = r6.k()
            android.content.res.Resources r2 = r2.getResources()
            if (r1 == 0) goto L_0x00be
            int r4 = com.transsion.home.R$dimen.dp_4
        L_0x00b9:
            int r2 = r2.getDimensionPixelSize(r4)
            goto L_0x00c1
        L_0x00be:
            int r4 = com.transsion.home.R$dimen.dp_16
            goto L_0x00b9
        L_0x00c1:
            if (r1 == 0) goto L_0x00d2
            android.content.Context r1 = r6.k()
            android.content.res.Resources r1 = r1.getResources()
            int r4 = com.transsion.home.R$dimen.dp_8
        L_0x00cd:
            int r1 = r1.getDimensionPixelSize(r4)
            goto L_0x00dd
        L_0x00d2:
            android.content.Context r1 = r6.k()
            android.content.res.Resources r1 = r1.getResources()
            int r4 = com.transsion.home.R$dimen.dp_16
            goto L_0x00cd
        L_0x00dd:
            android.view.ViewGroup$LayoutParams r4 = r0.getLayoutParams()
            boolean r5 = r4 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r5 == 0) goto L_0x00e8
            r3 = r4
            androidx.constraintlayout.widget.ConstraintLayout$b r3 = (androidx.constraintlayout.widget.ConstraintLayout.b) r3
        L_0x00e8:
            if (r3 == 0) goto L_0x00f1
            r3.topMargin = r2
            r3.bottomMargin = r1
            r0.setLayoutParams(r3)
        L_0x00f1:
            android.view.View r0 = r7.itemView
            com.transsion.home.tv.adapter.j r1 = new com.transsion.home.tv.adapter.j
            r1.<init>(r6, r8, r7)
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.tv.adapter.k.b(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.transsion.home.bean.OperateItem):void");
    }
}
