package com.transsion.moviedetail.adapter;

import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/transsion/moviedetail/adapter/b;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/Staff;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "staffList", "<init>", "(Ljava/util/List;)V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/bean/Staff;)V", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class b extends BaseQuickAdapter {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(List<? extends Staff> list) {
        super(R$layout.adapter_crew_related, CollectionsKt.U0(list));
        Intrinsics.h(list, "staffList");
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, Staff staff) {
        boolean z10;
        int i11;
        float f11;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(staff, WebConstants.FIELD_ITEM);
        boolean a11 = com.transsion.baseui.util.b.a(getContext());
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_staff_name);
        String name = staff.getName();
        boolean z11 = true;
        int i12 = 0;
        if (name == null || name.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        textView.setVisibility(i11);
        textView.setText(staff.getName());
        TextView textView2 = (TextView) baseViewHolder.getView(R$id.tv_staff_job);
        String character = staff.getCharacter();
        if (!(character == null || character.length() == 0)) {
            z11 = false;
        }
        if (z11) {
            i12 = 8;
        }
        textView2.setVisibility(i12);
        textView2.setText(staff.getCharacter());
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_staff_avatar);
        float f12 = 1.0f;
        if (a11) {
            f11 = 2.0f;
        } else {
            f11 = 1.0f;
        }
        int a12 = a0.a(f11 * 118.0f);
        if (a11) {
            f12 = 2.0f;
        }
        int a13 = a0.a(f12 * 88.0f);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.height = a12;
        layoutParams.width = a13;
        imageView.setLayoutParams(layoutParams);
        String avatarUrl = staff.getAvatarUrl();
        if (avatarUrl != null && avatarUrl.length() != 0) {
            f.f61182a.m(getContext()).g(staff.getAvatarUrl()).m(a13).c(a12).d(imageView);
        }
    }
}
