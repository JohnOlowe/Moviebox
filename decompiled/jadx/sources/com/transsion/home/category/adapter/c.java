package com.transsion.home.category.adapter;

import android.content.Context;
import android.view.View;
import androidx.core.content.b;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.R$color;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.R$string;
import com.transsion.moviedetailapi.R$mipmap;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.StaffType;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* compiled from: source */
public final class c extends BaseItemProvider {
    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.item_cast;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, Staff staff) {
        Integer num;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(staff, WebConstants.FIELD_ITEM);
        ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getViewOrNull(R$id.iv_cover);
        if (shapeableImageView != null) {
            int i11 = R$mipmap.movie_staff_default_avatar;
            String avatarUrl = staff.getAvatarUrl();
            if (avatarUrl == null || avatarUrl.length() == 0) {
                shapeableImageView.setImageResource(i11);
            } else {
                f.a aVar = f.f61182a;
                Context context = shapeableImageView.getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b m11 = aVar.m(context);
                String avatarUrl2 = staff.getAvatarUrl();
                if (avatarUrl2 == null) {
                    avatarUrl2 = "";
                }
                m11.g(avatarUrl2).i(i11).d(shapeableImageView);
            }
        }
        baseViewHolder.setText(R$id.tv_title, (CharSequence) staff.getName());
        int i12 = R$id.tv_subject_num;
        StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
        String string = k().getString(R$string.subject_num);
        Intrinsics.g(string, "getString(...)");
        String format = String.format(string, Arrays.copyOf(new Object[]{staff.getSubjectNum()}, 1));
        Intrinsics.g(format, "format(...)");
        baseViewHolder.setText(i12, (CharSequence) format);
        StringBuilder sb2 = new StringBuilder();
        List<StaffType> staffTypes = staff.getStaffTypes();
        if (staffTypes != null) {
            for (StaffType name : staffTypes) {
                sb2.append(name.getName());
                sb2.append("•");
            }
        }
        baseViewHolder.setText(R$id.tv_desc, StringsKt.q1(sb2, 8226));
        BaseProviderMultiAdapter g11 = g();
        if (g11 != null) {
            num = Integer.valueOf(g11.g0(staff));
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 0) {
            View viewOrNull = baseViewHolder.getViewOrNull(R$id.divider);
            if (viewOrNull != null) {
                jg.c.k(viewOrNull);
            }
            View viewOrNull2 = baseViewHolder.getViewOrNull(R$id.bg_gradient);
            if (viewOrNull2 != null) {
                jg.c.k(viewOrNull2);
            }
            View viewOrNull3 = baseViewHolder.getViewOrNull(R$id.item_root);
            if (viewOrNull3 != null) {
                viewOrNull3.setBackgroundResource(R$drawable.bg_category_first_item);
                return;
            }
            return;
        }
        View viewOrNull4 = baseViewHolder.getViewOrNull(R$id.divider);
        if (viewOrNull4 != null) {
            jg.c.g(viewOrNull4);
        }
        View viewOrNull5 = baseViewHolder.getViewOrNull(R$id.bg_gradient);
        if (viewOrNull5 != null) {
            jg.c.g(viewOrNull5);
        }
        View viewOrNull6 = baseViewHolder.getViewOrNull(R$id.item_root);
        if (viewOrNull6 != null) {
            viewOrNull6.setBackgroundColor(b.getColor(k(), R$color.bg_01));
        }
    }
}
