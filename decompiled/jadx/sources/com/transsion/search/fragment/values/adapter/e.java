package com.transsion.search.fragment.values.adapter;

import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.bean.SearchValuesRelatedCollectionEntity;
import com.transsion.search.bean.VerticalRank;
import com.transsion.search.fragment.suggest.d;
import com.transsion.search.fragment.values.SearchValuesFragment;
import com.transsion.web.api.WebConstants;
import ej.f;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class e extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final int f60986e = a0.a(72.0f);

    /* renamed from: f  reason: collision with root package name */
    private final int f60987f = a0.a(96.0f);

    private final String z() {
        b bVar;
        String Q1;
        BaseProviderMultiAdapter g11 = g();
        if (g11 instanceof b) {
            bVar = (b) g11;
        } else {
            bVar = null;
        }
        if (bVar == null || (Q1 = bVar.Q1()) == null) {
            return "";
        }
        return Q1;
    }

    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.item_search_values_vertical_rank_layout;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, SearchValuesRelatedCollectionEntity searchValuesRelatedCollectionEntity) {
        String str;
        String str2;
        String str3;
        Cover cover;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(searchValuesRelatedCollectionEntity, WebConstants.FIELD_ITEM);
        int i11 = R$id.tvTitle;
        d.a aVar = d.H;
        String z10 = z();
        VerticalRank verticalRank = searchValuesRelatedCollectionEntity.getVerticalRank();
        String str4 = null;
        if (verticalRank != null) {
            str = verticalRank.getTitle();
        } else {
            str = null;
        }
        baseViewHolder.setText(i11, aVar.a(z10, str));
        int i12 = R$id.tvSubTitle;
        VerticalRank verticalRank2 = searchValuesRelatedCollectionEntity.getVerticalRank();
        if (verticalRank2 != null) {
            str2 = verticalRank2.getDescription();
        } else {
            str2 = null;
        }
        baseViewHolder.setText(i12, (CharSequence) str2);
        ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getView(R$id.ivCover);
        f.a aVar2 = f.f61182a;
        VerticalRank verticalRank3 = searchValuesRelatedCollectionEntity.getVerticalRank();
        if (verticalRank3 == null || (cover = verticalRank3.getCover()) == null || (str3 = cover.getUrl()) == null) {
            str3 = "";
        }
        aVar2.m(k()).g(f.a.e(aVar2, str3, this.f60986e, false, false, 12, (Object) null)).d(shapeableImageView);
        SearchValuesFragment.a aVar3 = SearchValuesFragment.f60957j;
        Staff staff = searchValuesRelatedCollectionEntity.getStaff();
        if (staff != null) {
            str4 = staff.getStaffId();
        }
        aVar3.d("", "", str4, "", baseViewHolder.getBindingAdapterPosition(), 1);
    }
}
