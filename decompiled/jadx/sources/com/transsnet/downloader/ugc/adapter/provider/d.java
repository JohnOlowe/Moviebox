package com.transsnet.downloader.ugc.adapter.provider;

import android.view.View;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter;
import kotlin.jvm.functions.Function0;

/* compiled from: source */
public final class d extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final Function0 f71607e;

    /* renamed from: f  reason: collision with root package name */
    private View f71608f;

    public d(Function0 function0) {
        this.f71607e = function0;
    }

    public int l() {
        return UGCDownloadStaggeredAdapter.ItemType.EMPTY.ordinal();
    }

    public int m() {
        return R$layout.adapter_ugc_empty_item;
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [android.view.ViewParent] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* renamed from: y */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(com.chad.library.adapter.base.viewholder.BaseViewHolder r4, com.transsnet.downloader.ugc.adapter.c r5) {
        /*
            r3 = this;
            java.lang.String r0 = "helper"
            kotlin.jvm.internal.Intrinsics.h(r4, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.h(r5, r0)
            android.view.View r5 = r4.itemView
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            boolean r0 = r5 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager.b
            if (r0 == 0) goto L_0x001a
            androidx.recyclerview.widget.StaggeredGridLayoutManager$b r5 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.b) r5
            r0 = 1
            r5.c(r0)
        L_0x001a:
            android.view.View r4 = r4.itemView
            boolean r5 = r4 instanceof android.view.ViewGroup
            r0 = 0
            if (r5 == 0) goto L_0x0024
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            goto L_0x0025
        L_0x0024:
            r4 = r0
        L_0x0025:
            if (r4 != 0) goto L_0x0028
            return
        L_0x0028:
            int r5 = r4.getChildCount()
            if (r5 != 0) goto L_0x0067
            android.view.View r5 = r3.f71608f
            if (r5 != 0) goto L_0x0040
            kotlin.jvm.functions.Function0 r5 = r3.f71607e
            if (r5 == 0) goto L_0x003d
            java.lang.Object r5 = r5.invoke()
            android.view.View r5 = (android.view.View) r5
            goto L_0x003e
        L_0x003d:
            r5 = r0
        L_0x003e:
            r3.f71608f = r5
        L_0x0040:
            android.view.View r5 = r3.f71608f
            if (r5 == 0) goto L_0x0067
            android.view.ViewParent r1 = r5.getParent()
            if (r1 == 0) goto L_0x005a
            android.view.ViewParent r1 = r5.getParent()
            boolean r2 = r1 instanceof android.view.ViewGroup
            if (r2 == 0) goto L_0x0055
            r0 = r1
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
        L_0x0055:
            if (r0 == 0) goto L_0x005a
            r0.removeView(r5)
        L_0x005a:
            android.view.ViewGroup$LayoutParams r0 = new android.view.ViewGroup$LayoutParams
            r1 = -1
            r2 = -2
            r0.<init>(r1, r2)
            r5.setLayoutParams(r0)
            r4.addView(r5)
        L_0x0067:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.ugc.adapter.provider.d.b(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.transsnet.downloader.ugc.adapter.c):void");
    }
}
