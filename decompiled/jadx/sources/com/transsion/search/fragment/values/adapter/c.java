package com.transsion.search.fragment.values.adapter;

import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetailapi.R$mipmap;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.StaffType;
import com.transsion.search.R$drawable;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.R$string;
import com.transsion.search.bean.SearchValuesRelatedCollectionEntity;
import com.transsion.search.fragment.values.SearchValuesFragment;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class c extends BaseItemProvider {
    public int l() {
        return 2;
    }

    public int m() {
        return R$layout.item_search_values_staff_layout;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, SearchValuesRelatedCollectionEntity searchValuesRelatedCollectionEntity) {
        String str;
        String str2;
        Integer num;
        ImageSpan imageSpan;
        List<StaffType> staffTypes;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(searchValuesRelatedCollectionEntity, WebConstants.FIELD_ITEM);
        f.b m11 = f.f61182a.m(k());
        Staff staff = searchValuesRelatedCollectionEntity.getStaff();
        if (staff == null || (str = staff.getAvatarUrl()) == null) {
            str = "";
        }
        m11.g(str).i(R$mipmap.movie_staff_default_avatar).d((ImageView) baseViewHolder.getView(R$id.ivCover));
        int i11 = R$id.tvTitle;
        Staff staff2 = searchValuesRelatedCollectionEntity.getStaff();
        String str3 = null;
        if (staff2 != null) {
            str2 = staff2.getName();
        } else {
            str2 = null;
        }
        baseViewHolder.setText(i11, (CharSequence) str2);
        AppCompatTextView appCompatTextView = (AppCompatTextView) baseViewHolder.getViewOrNull(R$id.tvDes);
        if (appCompatTextView != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Staff staff3 = searchValuesRelatedCollectionEntity.getStaff();
            if (!(staff3 == null || (staffTypes = staff3.getStaffTypes()) == null)) {
                int i12 = 0;
                for (Object next : staffTypes) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        CollectionsKt.u();
                    }
                    spannableStringBuilder.append(String.valueOf(((StaffType) next).getName()));
                    if (i12 < staffTypes.size() - 1) {
                        spannableStringBuilder.append(" · ");
                    }
                    i12 = i13;
                }
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append("  ");
            spannableStringBuilder2.append(spannableStringBuilder.toString());
            int i14 = R$drawable.search_suggest_staff;
            if (Build.VERSION.SDK_INT >= 29) {
                imageSpan = new ImageSpan(appCompatTextView.getContext(), i14, 2);
            } else {
                imageSpan = new ImageSpan(appCompatTextView.getContext(), i14, 1);
            }
            spannableStringBuilder2.setSpan(imageSpan, 0, 1, 34);
            appCompatTextView.setText(spannableStringBuilder2);
        }
        int i15 = R$id.tvWorks;
        Staff staff4 = searchValuesRelatedCollectionEntity.getStaff();
        if (staff4 != null) {
            num = staff4.getSubjectNum();
        } else {
            num = null;
        }
        baseViewHolder.setText(i15, (CharSequence) num + " " + k().getString(R$string.search_works));
        SearchValuesFragment.a aVar = SearchValuesFragment.f60957j;
        Staff staff5 = searchValuesRelatedCollectionEntity.getStaff();
        if (staff5 != null) {
            str3 = staff5.getStaffId();
        }
        aVar.d("", "", str3, "", baseViewHolder.getBindingAdapterPosition(), 2);
    }
}
