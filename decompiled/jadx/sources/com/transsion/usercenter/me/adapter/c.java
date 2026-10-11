package com.transsion.usercenter.me.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class c implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f69053a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HistoryMineItemProvider f69054b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MeItemInfo f69055c;

    public /* synthetic */ c(BaseViewHolder baseViewHolder, HistoryMineItemProvider historyMineItemProvider, MeItemInfo meItemInfo) {
        this.f69053a = baseViewHolder;
        this.f69054b = historyMineItemProvider;
        this.f69055c = meItemInfo;
    }

    public final Object invoke(Object obj) {
        return HistoryMineItemProvider.C(this.f69053a, this.f69054b, this.f69055c, (View) obj);
    }
}
