package com.transsion.search_pugc.adapter;

import android.app.Application;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.R$string;
import com.transsion.search_pugc.bean.Season;
import com.transsion.web.api.WebConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oh.h;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0012R\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0012R\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0012R\u0014\u0010\u001e\u001a\u00020\u00048\u0002XD¢\u0006\u0006\n\u0004\b\u001d\u0010\u0012R\u0016\u0010!\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/transsion/search_pugc/adapter/a;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/search_pugc/bean/Season;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "layoutResId", "<init>", "(I)V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/search_pugc/bean/Season;)V", "", "showMore", "C1", "(Z)V", "F", "I", "movieDesignW", "G", "movieDesignH", "H", "size40", "screenW", "J", "movieW", "K", "movieH", "L", "MAX_VALUE", "M", "Z", "mShowMore", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class a extends BaseQuickAdapter {
    private final int F;
    private final int G;
    private final int H;
    private final int I;
    private final int J;
    private final int K;
    private final int L;
    private boolean M;

    public a() {
        this(0, 1, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, Season season) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(season, WebConstants.FIELD_ITEM);
        int g02 = g0(season);
        ViewGroup.LayoutParams layoutParams = baseViewHolder.itemView.getLayoutParams();
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ((RecyclerView.n) layoutParams).height = this.K;
        if (g02 < this.L || !this.M) {
            baseViewHolder.setVisible(R$id.tvName, true);
            baseViewHolder.setVisible(R$id.tvMore, false);
            baseViewHolder.setText(R$id.tvName, (CharSequence) getContext().getString(R$string.seasons, new Object[]{String.valueOf(season.getSe())}));
            return;
        }
        baseViewHolder.setVisible(R$id.tvName, false);
        baseViewHolder.setVisible(R$id.tvMore, true);
    }

    public final void C1(boolean z10) {
        this.M = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? R$layout.item_accurate_subject_seasons : i11);
    }

    public a(int i11) {
        super(i11, (List) null, 2, (DefaultConstructorMarker) null);
        int a11 = a0.a(104.0f);
        this.F = a11;
        int a12 = a0.a(32.0f);
        this.G = a12;
        int a13 = a0.a(40.0f);
        this.H = a13;
        h hVar = h.f34729a;
        Application a14 = Utils.a();
        Intrinsics.g(a14, "getApp(...)");
        int e11 = hVar.e(a14);
        this.I = e11;
        int i12 = (e11 - a13) / 3;
        this.J = i12;
        this.K = (int) (((float) i12) * ((((float) a12) * 1.0f) / ((float) a11)));
        this.L = 5;
        this.M = true;
    }
}
