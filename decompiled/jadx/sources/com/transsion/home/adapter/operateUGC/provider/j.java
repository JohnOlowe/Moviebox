package com.transsion.home.adapter.operateUGC.provider;

import ak.k;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.FilterItem;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.web.api.WebConstants;
import ej.f;
import hj.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: source */
public final class j extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final Integer f53487e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f53488f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f53489g = LazyKt.b(new h());

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\f2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\f2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/transsion/home/adapter/operateUGC/provider/j$a;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/home/bean/FilterItem;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "tabId", "Lcom/transsion/home/bean/OperateItem;", "operateItem", "<init>", "(Ljava/lang/Integer;Lcom/transsion/home/bean/OperateItem;)V", "item", "position", "", "F1", "(Lcom/transsion/home/bean/FilterItem;I)V", "E1", "holder", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/home/bean/FilterItem;)V", "F", "Ljava/lang/Integer;", "G", "Lcom/transsion/home/bean/OperateItem;", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class a extends BaseQuickAdapter {
        public static final int H = 8;
        private final Integer F;
        private final OperateItem G;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(Integer num, OperateItem operateItem) {
            super(R$layout.item_ugc_education_filter, (List) null, 2, (DefaultConstructorMarker) null);
            Intrinsics.h(operateItem, "operateItem");
            this.F = num;
            this.G = operateItem;
        }

        /* access modifiers changed from: private */
        public static final void D1(FilterItem filterItem, a aVar, BaseViewHolder baseViewHolder, View view) {
            String deepLink = filterItem.getDeepLink();
            if (deepLink != null) {
                k.h(deepLink, (String) null, 1, (Object) null);
            }
            aVar.F1(filterItem, baseViewHolder.getLayoutPosition());
        }

        private final void E1(FilterItem filterItem, int i11) {
            String str;
            int i12;
            HashMap hashMap = new HashMap();
            hashMap.put("module_name", WebConstants.FIELD_ITEM);
            if (filterItem == null || (str = filterItem.getTitle()) == null) {
                str = "";
            }
            hashMap.put(CampaignEx.JSON_KEY_TITLE, str);
            hashMap.put(RequestParameters.POSITION, String.valueOf(i11));
            il.b.a(this.G, hashMap);
            i iVar = i.f61672a;
            SubTabFragment.a aVar = SubTabFragment.f54435u;
            Integer num = this.F;
            if (num != null) {
                i12 = num.intValue();
            } else {
                i12 = 1;
            }
            iVar.D(aVar.a(i12), hashMap);
        }

        private final void F1(FilterItem filterItem, int i11) {
            String str;
            int i12;
            HashMap hashMap = new HashMap();
            hashMap.put("module_name", WebConstants.FIELD_ITEM);
            if (filterItem == null || (str = filterItem.getTitle()) == null) {
                str = "";
            }
            hashMap.put(CampaignEx.JSON_KEY_TITLE, str);
            hashMap.put(RequestParameters.POSITION, String.valueOf(i11));
            il.b.a(this.G, hashMap);
            i iVar = i.f61672a;
            SubTabFragment.a aVar = SubTabFragment.f54435u;
            Integer num = this.F;
            if (num != null) {
                i12 = num.intValue();
            } else {
                i12 = 1;
            }
            iVar.p(aVar.a(i12), hashMap);
        }

        /* access modifiers changed from: protected */
        /* renamed from: C1 */
        public void F(BaseViewHolder baseViewHolder, FilterItem filterItem) {
            String str;
            String thumbnail;
            Intrinsics.h(baseViewHolder, "holder");
            Intrinsics.h(filterItem, WebConstants.FIELD_ITEM);
            baseViewHolder.setText(R$id.tv_op_ugc_item_filter, (CharSequence) filterItem.getTitle());
            f.b m11 = f.f61182a.m(getContext());
            Cover image = filterItem.getImage();
            String str2 = "";
            if (image == null || (str = image.getUrl()) == null) {
                str = str2;
            }
            f.b g11 = m11.g(str);
            Cover image2 = filterItem.getImage();
            if (!(image2 == null || (thumbnail = image2.getThumbnail()) == null)) {
                str2 = thumbnail;
            }
            g11.l(str2).m(a0.a(32.0f)).d((ImageView) baseViewHolder.getView(R$id.iv_op_ugc_item_filter));
            baseViewHolder.itemView.setOnClickListener(new i(filterItem, this, baseViewHolder));
            E1(filterItem, baseViewHolder.getLayoutPosition());
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.s {
        b() {
            m(0, 4);
        }
    }

    public j(Integer num, boolean z10) {
        this.f53487e = num;
        this.f53488f = z10;
    }

    /* access modifiers changed from: private */
    public static final b A() {
        return new b();
    }

    private final b B() {
        return (b) this.f53489g.getValue();
    }

    public int l() {
        return PostItemType.UGC_FILTER.ordinal();
    }

    public int m() {
        return R$layout.item_sub_operation_filter;
    }

    /* renamed from: z */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        String str;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        List filters = operateItem.getFilters();
        if (filters == null) {
            filters = new ArrayList();
        }
        if (filters.isEmpty()) {
            View view = baseViewHolder.itemView;
            Intrinsics.g(view, "itemView");
            c.g(view);
            return;
        }
        View view2 = baseViewHolder.itemView;
        Intrinsics.g(view2, "itemView");
        c.k(view2);
        TextView textView = (TextView) baseViewHolder.getView(R$id.sub_operation_filter_title);
        String title = operateItem.getTitle();
        if (title != null) {
            str = StringsKt.n1(title).toString();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            c.g(textView);
        } else {
            textView.setText(operateItem.getTitle());
            c.k(textView);
        }
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.itemView.findViewById(R$id.sub_operation_filter_recycler);
        recyclerView.setLayoutManager(new GridLayoutManager(k(), 5));
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new ig.b(a0.a(12.0f), a0.a(4.0f), a0.a(8.0f), a0.a(8.0f)));
        }
        if (!Intrinsics.c(recyclerView.getRecycledViewPool(), B())) {
            recyclerView.setRecycledViewPool(B());
        }
        a aVar = new a(this.f53487e, operateItem);
        aVar.n1(filters);
        recyclerView.setAdapter(aVar);
    }
}
