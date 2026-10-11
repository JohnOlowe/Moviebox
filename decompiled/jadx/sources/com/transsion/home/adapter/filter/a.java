package com.transsion.home.adapter.filter;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.bean.LayoutStyle;
import com.transsion.home.bean.UGCFilterVideoItem;
import hl.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.f;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B;\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0013\u001a\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u0012\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u0019R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b#\u0010#\u001a\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R*\u0010\r\u001a\u00020\f2\u0006\u0010*\u001a\u00020\f8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00061"}, d2 = {"Lcom/transsion/home/adapter/filter/a;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/home/bean/UGCFilterVideoItem;", "Lr6/i;", "", "dataList", "Lhl/b;", "listExposureHelper", "Lcom/transsion/home/bean/LayoutStyle;", "style", "", "rowCount", "", "isEducationList", "<init>", "(Ljava/util/List;Lhl/b;Lcom/transsion/home/bean/LayoutStyle;IZ)V", "", "data", "position", "N1", "(Ljava/util/List;I)I", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "", "B0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "T1", "G", "Lhl/b;", "H", "Lcom/transsion/home/bean/LayoutStyle;", "R1", "()Lcom/transsion/home/bean/LayoutStyle;", "V1", "(Lcom/transsion/home/bean/LayoutStyle;)V", "I", "Q1", "()I", "Lcl/b;", "J", "Lcl/b;", "videoProvider", "value", "K", "Z", "S1", "()Z", "U1", "(Z)V", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class a extends BaseProviderMultiAdapter<UGCFilterVideoItem> implements i {
    public static final int L = 8;
    private final b G;
    private LayoutStyle H;
    private final int I;
    private cl.b J;
    private boolean K;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(List list, b bVar, LayoutStyle layoutStyle, int i11, boolean z10, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, bVar, layoutStyle, i11, (i12 & 16) != 0 ? false : z10);
    }

    /* renamed from: B0 */
    public void onViewAttachedToWindow(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.onViewAttachedToWindow(baseViewHolder);
        int bindingAdapterPosition = baseViewHolder.getBindingAdapterPosition();
        b bVar = this.G;
        if (bVar != null) {
            RecyclerView.m layoutManager = getRecyclerView().getLayoutManager();
            Intrinsics.f(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
            bVar.h((GridLayoutManager) layoutManager, bindingAdapterPosition, true);
        }
    }

    /* access modifiers changed from: protected */
    public int N1(List<UGCFilterVideoItem> list, int i11) {
        Intrinsics.h(list, "data");
        UGCFilterVideoItem uGCFilterVideoItem = list.get(i11);
        if (uGCFilterVideoItem.isAd()) {
            return 4;
        }
        Intrinsics.c(uGCFilterVideoItem.getContent().getTopicType(), "UGC_VIDEO");
        return 1;
    }

    public final int Q1() {
        return this.I;
    }

    public final LayoutStyle R1() {
        return this.H;
    }

    public final boolean S1() {
        return this.K;
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [android.content.Context] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* renamed from: T1 */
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
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.adapter.filter.a.onViewRecycled(com.chad.library.adapter.base.viewholder.BaseViewHolder):void");
    }

    public final void U1(boolean z10) {
        this.K = z10;
        cl.b bVar = this.J;
        if (bVar != null) {
            bVar.z(z10);
        }
        notifyItemRangeChanged(0, getData().size());
    }

    public final void V1(LayoutStyle layoutStyle) {
        this.H = layoutStyle;
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(List<UGCFilterVideoItem> list, b bVar, LayoutStyle layoutStyle, int i11, boolean z10) {
        super(list);
        Intrinsics.h(list, "dataList");
        this.G = bVar;
        this.H = layoutStyle;
        this.I = i11;
        this.K = z10;
        cl.b bVar2 = new cl.b(bVar, this.H, i11, z10);
        this.J = bVar2;
        F1(bVar2);
        F1(new cl.a(bVar));
    }
}
