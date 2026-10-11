package com.transsion.usercenter.setting.adapter;

import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.web.api.WebConstants;
import kotlin.jvm.internal.Intrinsics;
import vw.a;

/* compiled from: source */
public final class c extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final int f69479e = 2;

    /* renamed from: f  reason: collision with root package name */
    private final int f69480f = R$layout.dialog_locale_language_item;

    public int l() {
        return this.f69479e;
    }

    public int m() {
        return this.f69480f;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, a aVar) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(aVar, WebConstants.FIELD_ITEM);
        ((TextView) baseViewHolder.getView(R$id.tv_language)).setText(aVar.a());
    }
}
