package com.transsion.usercenter.setting.adapter;

import android.view.View;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.view.SwitchButton;
import com.tn.lib.widget.TnTextView;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.web.api.WebConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import vw.b;

/* compiled from: source */
public final class g extends BaseItemProvider {
    /* access modifiers changed from: private */
    public static final void B(BaseViewHolder baseViewHolder, View view) {
        baseViewHolder.getView(R$id.llRoot).performClick();
    }

    /* renamed from: A */
    public void f(BaseViewHolder baseViewHolder, b bVar, List list) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(bVar, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        super.f(baseViewHolder, bVar, list);
        SwitchButton switchButton = (SwitchButton) baseViewHolder.getViewOrNull(R$id.switchBtn);
        if (switchButton != null) {
            switchButton.setChecked(bVar.f());
        }
    }

    public int l() {
        return 3;
    }

    public int m() {
        return R$layout.user_item_switch_setting;
    }

    /* renamed from: z */
    public void b(BaseViewHolder baseViewHolder, b bVar) {
        boolean z10;
        int i11;
        int i12;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(bVar, WebConstants.FIELD_ITEM);
        ((TnTextView) baseViewHolder.getView(R$id.tvTitle)).setTextById(bVar.i());
        TnTextView tnTextView = (TnTextView) baseViewHolder.getView(R$id.tvDes);
        String b11 = bVar.b();
        int i13 = 0;
        if (b11 == null || b11.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i14 = 8;
        if (!z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        tnTextView.setVisibility(i11);
        if (tnTextView.getVisibility() == 0) {
            tnTextView.setText(bVar.b());
        }
        View view = baseViewHolder.getView(R$id.divider);
        if (bVar.d()) {
            i12 = 0;
        } else {
            i12 = 8;
        }
        view.setVisibility(i12);
        View view2 = baseViewHolder.getView(R$id.tvNew);
        if (bVar.e()) {
            i14 = 0;
        }
        view2.setVisibility(i14);
        SwitchButton switchButton = (SwitchButton) baseViewHolder.getView(R$id.switchBtn);
        switchButton.setOnClickListener(new f(baseViewHolder));
        switchButton.setChecked(bVar.f());
        View viewOrNull = baseViewHolder.getViewOrNull(R$id.bgView);
        if (viewOrNull != null) {
            Integer a11 = bVar.a();
            if (a11 != null) {
                i13 = a11.intValue();
            }
            viewOrNull.setBackgroundResource(i13);
        }
    }
}
