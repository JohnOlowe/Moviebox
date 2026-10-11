package com.transsion.usercenter.laboratory;

import android.widget.LinearLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.web.api.WebConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/transsion/usercenter/laboratory/f1;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/usercenter/laboratory/g1;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "<init>", "()V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/usercenter/laboratory/g1;)V", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class f1 extends BaseQuickAdapter {
    public f1() {
        super(R$layout.item_national_information_layout, (List) null, 2, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, g1 g1Var) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(g1Var, WebConstants.FIELD_ITEM);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R$id.llRoot);
        if (g1Var.b()) {
            linearLayout.setBackgroundResource(R$color.brand_trans_20);
        } else {
            linearLayout.setBackgroundResource(R$color.black_10);
        }
        int i11 = R$id.tvCountry;
        String country = g1Var.a().getCountry();
        baseViewHolder.setText(i11, (CharSequence) "Country : " + country);
        int i12 = R$id.tvMcc;
        String mcc = g1Var.a().getMcc();
        baseViewHolder.setText(i12, (CharSequence) "Mcc : " + mcc);
        int i13 = R$id.tvIso;
        String iso = g1Var.a().getIso();
        baseViewHolder.setText(i13, (CharSequence) "Iso : " + iso);
        int i14 = R$id.tvCountryCode;
        String countryCode = g1Var.a().getCountryCode();
        baseViewHolder.setText(i14, (CharSequence) "CountryCode : " + countryCode);
    }
}
