package com.transsion.usercenter.setting.adapter;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.usercenter.R$layout;
import com.transsion.web.api.WebConstants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class a extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final int f69477e = 1;

    /* renamed from: f  reason: collision with root package name */
    private final int f69478f = R$layout.dialog_locale_language_item_auto;

    public int l() {
        return this.f69477e;
    }

    public int m() {
        return this.f69478f;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, vw.a aVar) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(aVar, WebConstants.FIELD_ITEM);
    }
}
