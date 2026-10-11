package com.transsion.shorttv.order;

import com.transsion.shorttv.order.bean.HttpErrorBodyBean;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class i implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PurchaseDialog f65260a;

    public /* synthetic */ i(PurchaseDialog purchaseDialog) {
        this.f65260a = purchaseDialog;
    }

    public final Object invoke(Object obj) {
        return PurchaseDialog.y0(this.f65260a, (HttpErrorBodyBean) obj);
    }
}
