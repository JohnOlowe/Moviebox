package com.transsion.usercenter.setting.adapter;

import android.view.View;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.TnTextView;
import com.transsion.baseui.widget.text.GradientTextView;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.web.api.WebConstants;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import vw.b;

/* compiled from: source */
public final class e extends BaseItemProvider {
    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.user_item_setting;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, b bVar) {
        int i11;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(bVar, WebConstants.FIELD_ITEM);
        ((TnTextView) baseViewHolder.getView(R$id.tv_title)).setTextById(bVar.i());
        boolean z10 = true;
        baseViewHolder.setText(R$id.tv_content, (CharSequence) bVar.b()).setGone(R$id.progress_bar, !bVar.c()).setGone(R$id.tv_content, bVar.c());
        View viewOrNull = baseViewHolder.getViewOrNull(R$id.divider);
        if (viewOrNull != null) {
            c.j(viewOrNull, bVar.d());
        }
        View viewOrNull2 = baseViewHolder.getViewOrNull(R$id.bgView);
        int i12 = 0;
        if (viewOrNull2 != null) {
            Integer a11 = bVar.a();
            if (a11 != null) {
                i11 = a11.intValue();
            } else {
                i11 = 0;
            }
            viewOrNull2.setBackgroundResource(i11);
        }
        GradientTextView gradientTextView = (GradientTextView) baseViewHolder.getView(R$id.tv_tips);
        gradientTextView.setEnableGradientColor(bVar.h());
        gradientTextView.setTextColor(k().getResources().getColor(R$color.white_60));
        String g11 = bVar.g();
        if (g11 == null) {
            g11 = "";
        }
        gradientTextView.setText(g11);
        String g12 = bVar.g();
        if (g12 == null || g12.length() <= 0) {
            z10 = false;
        }
        if (!z10) {
            i12 = 8;
        }
        gradientTextView.setVisibility(i12);
    }
}
