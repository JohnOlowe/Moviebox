package com.transsion.search.fragment.hot.adapter;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.search.R$drawable;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.web.api.WebConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.f;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0014\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002)*B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0015\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010\"R\u0016\u0010'\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010!¨\u0006+"}, d2 = {"Lcom/transsion/search/fragment/hot/adapter/d;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/search/fragment/hot/adapter/a;", "Lr6/i;", "<init>", "()V", "Lkotlin/Function0;", "", "listener", "V1", "(Lkotlin/jvm/functions/Function0;)V", "", "moreShow", "isExpand", "", "moreIndex", "W1", "(ZZI)V", "", "data", "position", "N1", "(Ljava/util/List;I)I", "", "G", "Ljava/lang/String;", "U1", "()Ljava/lang/String;", "Y1", "(Ljava/lang/String;)V", "sugSource", "H", "Lkotlin/jvm/functions/Function0;", "I", "Z", "showMode", "J", "expandMode", "K", "showMoreIndex", "L", "a", "b", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class d extends BaseProviderMultiAdapter<a> implements i {
    public static final a L = new a((DefaultConstructorMarker) null);
    public static final int M = 1;
    public static final int N = 2;
    private String G = "mb_sug";
    /* access modifiers changed from: private */
    public Function0<Unit> H;
    /* access modifiers changed from: private */
    public boolean I;
    /* access modifiers changed from: private */
    public boolean J;
    /* access modifiers changed from: private */
    public int K = -1;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public final class b extends BaseItemProvider {
        public b() {
        }

        /* access modifiers changed from: private */
        public static final void A(d dVar, int i11, View view) {
            if (dVar.I && i11 == dVar.K) {
                Function0 R1 = dVar.H;
                if (R1 != null) {
                    R1.invoke();
                }
                com.transsion.search.widget.d.f61074a.d(!dVar.J, dVar.U1());
            }
        }

        public int l() {
            return 1;
        }

        public int m() {
            return R$layout.item_search_history_word;
        }

        /* renamed from: z */
        public void b(BaseViewHolder baseViewHolder, a aVar) {
            boolean z10;
            int i11;
            Intrinsics.h(baseViewHolder, "helper");
            Intrinsics.h(aVar, WebConstants.FIELD_ITEM);
            int g02 = d.this.g0(aVar);
            baseViewHolder.setText(R$id.search_history_text, (CharSequence) aVar.a());
            int i12 = 0;
            if (!d.this.I || g02 != d.this.K) {
                z10 = false;
            } else {
                z10 = true;
            }
            View view = baseViewHolder.getView(R$id.search_hot_history_more_image);
            d dVar = d.this;
            ImageView imageView = (ImageView) view;
            if (!z10) {
                i12 = 8;
            }
            imageView.setVisibility(i12);
            if (dVar.J) {
                i11 = R$drawable.ic_hide;
            } else {
                i11 = R$drawable.ic_more;
            }
            imageView.setImageResource(i11);
            imageView.setOnClickListener(new e(dVar, g02));
        }
    }

    public d() {
        super((List) null, 1, (DefaultConstructorMarker) null);
        F1(new b());
    }

    public static /* synthetic */ void X1(d dVar, boolean z10, boolean z11, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = -1;
        }
        dVar.W1(z10, z11, i11);
    }

    /* access modifiers changed from: protected */
    public int N1(List<a> list, int i11) {
        Intrinsics.h(list, "data");
        return list.get(i11).b();
    }

    public final String U1() {
        return this.G;
    }

    public final void V1(Function0<Unit> function0) {
        Intrinsics.h(function0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.H = function0;
    }

    @SuppressLint({"Range"})
    public final void W1(boolean z10, boolean z11, int i11) {
        int i12;
        this.I = z10;
        this.J = z11;
        this.K = i11;
        if (getItemCount() > 0 && i11 >= 0) {
            if (z10) {
                i12 = i11 + 1;
            } else {
                i12 = getItemCount();
            }
            for (int i13 = 0; i13 < i12; i13++) {
                if (i13 < getItemCount()) {
                    com.transsion.search.widget.d.f61074a.e(((a) getItem(i13)).a(), i13, this.G);
                }
            }
        }
    }

    public final void Y1(String str) {
        Intrinsics.h(str, "<set-?>");
        this.G = str;
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }
}
