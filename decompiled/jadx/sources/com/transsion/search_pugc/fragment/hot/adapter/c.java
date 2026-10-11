package com.transsion.search_pugc.fragment.hot.adapter;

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
import com.transsion.search_pugc.g;
import com.transsion.web.api.WebConstants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.f;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002'(B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0015\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u001b\u0010%\u001a\u00020 8BX\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006)"}, d2 = {"Lcom/transsion/search_pugc/fragment/hot/adapter/c;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/search_pugc/fragment/hot/adapter/a;", "Lr6/i;", "<init>", "()V", "Lkotlin/Function0;", "", "listener", "Y1", "(Lkotlin/jvm/functions/Function0;)V", "", "moreShow", "isExpand", "", "moreIndex", "Z1", "(ZZI)V", "", "data", "position", "N1", "(Ljava/util/List;I)I", "G", "Lkotlin/jvm/functions/Function0;", "H", "Z", "showMode", "I", "expandMode", "J", "showMoreIndex", "Lcom/transsion/search_pugc/g;", "K", "Lkotlin/Lazy;", "W1", "()Lcom/transsion/search_pugc/g;", "searchReporter", "L", "a", "b", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class c extends BaseProviderMultiAdapter<a> implements i {
    public static final a L = new a((DefaultConstructorMarker) null);
    public static final int M = 1;
    public static final int N = 2;
    /* access modifiers changed from: private */
    public Function0<Unit> G;
    /* access modifiers changed from: private */
    public boolean H;
    /* access modifiers changed from: private */
    public boolean I;
    /* access modifiers changed from: private */
    public int J = -1;
    private final Lazy K = LazyKt.b(new b(this));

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
        public static final void A(c cVar, int i11, View view) {
            if (cVar.H && i11 == cVar.J) {
                Function0 S1 = cVar.G;
                if (S1 != null) {
                    S1.invoke();
                }
                cVar.W1().n(!cVar.I);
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
            int g02 = c.this.g0(aVar);
            baseViewHolder.setText(R$id.search_history_text, (CharSequence) aVar.a());
            int i12 = 0;
            if (!c.this.H || g02 != c.this.J) {
                z10 = false;
            } else {
                z10 = true;
            }
            View view = baseViewHolder.getView(R$id.search_hot_history_more_image);
            c cVar = c.this;
            ImageView imageView = (ImageView) view;
            if (!z10) {
                i12 = 8;
            }
            imageView.setVisibility(i12);
            if (cVar.I) {
                i11 = R$drawable.ic_hide;
            } else {
                i11 = R$drawable.ic_more;
            }
            imageView.setImageResource(i11);
            imageView.setOnClickListener(new d(cVar, g02));
        }
    }

    public c() {
        super((List) null, 1, (DefaultConstructorMarker) null);
        F1(new b());
    }

    /* access modifiers changed from: private */
    public final g W1() {
        return (g) this.K.getValue();
    }

    /* access modifiers changed from: private */
    public static final g X1(c cVar) {
        return g.f61110h.a(cVar.getContext());
    }

    public static /* synthetic */ void a2(c cVar, boolean z10, boolean z11, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = -1;
        }
        cVar.Z1(z10, z11, i11);
    }

    /* access modifiers changed from: protected */
    public int N1(List<a> list, int i11) {
        Intrinsics.h(list, "data");
        return list.get(i11).b();
    }

    public final void Y1(Function0<Unit> function0) {
        Intrinsics.h(function0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.G = function0;
    }

    @SuppressLint({"Range"})
    public final void Z1(boolean z10, boolean z11, int i11) {
        int i12;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("setShowMoreMode, moreShow:");
        sb2.append(z10);
        sb2.append(", isExpand:");
        sb2.append(z11);
        sb2.append(",  moreIndex:");
        sb2.append(i11);
        this.H = z10;
        this.I = z11;
        this.J = i11;
        if (getItemCount() > 0 && i11 >= 0) {
            if (z10) {
                i12 = i11 + 1;
            } else {
                i12 = getItemCount();
            }
            for (int i13 = 0; i13 < i12; i13++) {
                if (i13 < getItemCount()) {
                    W1().o(((a) getItem(i13)).a(), i13);
                }
            }
        }
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }
}
