package com.transsion.moviedetail.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.y;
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

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/transsion/moviedetail/adapter/a;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/Staff;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "staffList", "<init>", "(Ljava/util/List;)V", "holder", "", "position", "", "w0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;I)V", "item", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/bean/Staff;)V", "F", "I", "screenWidth", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class a extends BaseQuickAdapter {
    private final int F = y.e();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(List<? extends Staff> list) {
        super(R$layout.adapter_crew, CollectionsKt.U0(list));
        Intrinsics.h(list, "staffList");
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, Staff staff) {
        boolean z10;
        int i11;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(staff, WebConstants.FIELD_ITEM);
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
        int i13 = this.F / 4;
        f.f61182a.m(getContext()).g(staff.getAvatarUrl()).m(i13).c((i13 * 4) / 3).d((ImageView) baseViewHolder.getView(R$id.iv_staff_avatar));
    }

    /* renamed from: w0 */
    public void onBindViewHolder(BaseViewHolder baseViewHolder, int i11) {
        Intrinsics.h(baseViewHolder, "holder");
        super.onBindViewHolder(baseViewHolder, i11);
    }
}
