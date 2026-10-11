/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.b0;
import com.transsion.shorttv.order.BasePayLoadingDialog;
import com.transsion.shorttv.order.PayLoadingVM;
import com.transsion.shorttv.order.PurchaseDialog$a;
import com.transsion.shorttv.order.b;
import com.transsion.shorttv.order.bean.CenterCreateTradingOrderRespEntity;
import com.transsion.shorttv.order.bean.CreatePaynicornOrderReqBean;
import com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity;
import com.transsion.shorttv.order.bean.HttpErrorBodyBean;
import com.transsion.shorttv.order.c;
import com.transsion.shorttv.order.d;
import com.transsion.shorttv.order.i;
import com.transsion.shorttv.order.j;
import com.transsion.shorttv.order.k;
import com.transsion.shorttv.order.l;
import com.transsion.shorttv.order.m;
import com.transsion.shorttv.order.n;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

public final class PurchaseDialog
extends BasePayLoadingDialog {
    private CreatePaynicornOrderReqBean d;
    private final Lazy e;

    public PurchaseDialog() {
        Object object = new l();
        this.e = object = LazyKt.b((Function0)object);
    }

    private static final Unit A0(PurchaseDialog purchaseDialog, int n8, String string2) {
        Intrinsics.h(string2, "msg");
        String string3 = String.valueOf(n8);
        HttpErrorBodyBean httpErrorBodyBean = new HttpErrorBodyBean(string2, string3, null, 4, null);
        purchaseDialog.D0(httpErrorBodyBean);
        return Unit.a;
    }

    private static final Unit B0(PurchaseDialog object, CenterCreateTradingOrderRespEntity object2) {
        boolean bl;
        PayLoadingVM payLoadingVM = ((PurchaseDialog)object).w0();
        String string2 = null;
        object2 = object2 != null ? ((CenterCreateTradingOrderRespEntity)object2).getTradingOrderId() : null;
        CreatePaynicornOrderReqBean createPaynicornOrderReqBean = ((PurchaseDialog)object).d;
        if (createPaynicornOrderReqBean != null) {
            string2 = createPaynicornOrderReqBean.getProjectName();
        }
        if ((object = ((PurchaseDialog)object).d) != null) {
            bl = ((CreatePaynicornOrderReqBean)object).isDebug();
        } else {
            bl = false;
            object = null;
        }
        payLoadingVM.i((String)object2, string2, bl);
        return Unit.a;
    }

    private static final Unit C0(PurchaseDialog purchaseDialog, GetPaynicornOrderStatusRespEntity getPaynicornOrderStatusRespEntity) {
        boolean bl;
        b b9 = purchaseDialog.o0();
        if (b9 != null) {
            b9.b(getPaynicornOrderStatusRespEntity);
        }
        if (bl = purchaseDialog.isAdded()) {
            purchaseDialog.dismissAllowingStateLoss();
        }
        return Unit.a;
    }

    private final void D0(HttpErrorBodyBean object) {
        boolean bl;
        Object object2 = c.a;
        String string2 = this.getClassTag();
        String string3 = ((HttpErrorBodyBean)object).getCode();
        String string4 = ((HttpErrorBodyBean)object).getMessage();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> initVM() --> code = ");
        stringBuilder.append(string3);
        stringBuilder.append(" -- message = ");
        stringBuilder.append(string4);
        string2 = stringBuilder.toString();
        ((c)object2).a(string2);
        object2 = this.o0();
        if (object2 != null) {
            string2 = ((HttpErrorBodyBean)object).getCode();
            object = ((HttpErrorBodyBean)object).getMessage();
            object2.a(string2, (String)object);
        }
        if (bl = this.isAdded()) {
            this.dismissAllowingStateLoss();
        }
    }

    private static final PayLoadingVM E0() {
        PayLoadingVM payLoadingVM = new PayLoadingVM();
        return payLoadingVM;
    }

    public static /* synthetic */ PayLoadingVM q0() {
        return PurchaseDialog.E0();
    }

    public static /* synthetic */ Unit r0(PurchaseDialog purchaseDialog, CenterCreateTradingOrderRespEntity centerCreateTradingOrderRespEntity) {
        return PurchaseDialog.z0(purchaseDialog, centerCreateTradingOrderRespEntity);
    }

    public static /* synthetic */ Unit s0(PurchaseDialog purchaseDialog, HttpErrorBodyBean httpErrorBodyBean) {
        return PurchaseDialog.y0(purchaseDialog, httpErrorBodyBean);
    }

    public static /* synthetic */ Unit t0(PurchaseDialog purchaseDialog, int n8, String string2) {
        return PurchaseDialog.A0(purchaseDialog, n8, string2);
    }

    public static /* synthetic */ Unit u0(PurchaseDialog purchaseDialog, CenterCreateTradingOrderRespEntity centerCreateTradingOrderRespEntity) {
        return PurchaseDialog.B0(purchaseDialog, centerCreateTradingOrderRespEntity);
    }

    public static /* synthetic */ Unit v0(PurchaseDialog purchaseDialog, GetPaynicornOrderStatusRespEntity getPaynicornOrderStatusRespEntity) {
        return PurchaseDialog.C0(purchaseDialog, getPaynicornOrderStatusRespEntity);
    }

    private final PayLoadingVM w0() {
        return (PayLoadingVM)this.e.getValue();
    }

    private final void x0() {
        b0 b02 = this.w0().n();
        Function1 function1 = new i(this);
        PurchaseDialog$a purchaseDialog$a = new PurchaseDialog$a(function1);
        b02.j(this, purchaseDialog$a);
        b02 = this.w0().l();
        function1 = new j(this);
        purchaseDialog$a = new PurchaseDialog$a(function1);
        b02.j(this, purchaseDialog$a);
        b02 = this.w0().m();
        function1 = new k(this);
        purchaseDialog$a = new PurchaseDialog$a(function1);
        b02.j(this, purchaseDialog$a);
    }

    private static final Unit y0(PurchaseDialog purchaseDialog, HttpErrorBodyBean httpErrorBodyBean) {
        Intrinsics.e(httpErrorBodyBean);
        purchaseDialog.D0(httpErrorBodyBean);
        return Unit.a;
    }

    private static final Unit z0(PurchaseDialog purchaseDialog, CenterCreateTradingOrderRespEntity centerCreateTradingOrderRespEntity) {
        Object object = c.a;
        Object object2 = purchaseDialog.getClassTag();
        Object object3 = centerCreateTradingOrderRespEntity != null ? centerCreateTradingOrderRespEntity.getTradingOrderId() : null;
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object2);
        ((StringBuilder)object4).append(" --> initVM() --> \u521b\u5efa\u652f\u4ed8\u8ba2\u5355\u6210\u529f --> tradingOrderId = ");
        ((StringBuilder)object4).append((String)object3);
        object2 = ((StringBuilder)object4).toString();
        ((c)object).a((String)object2);
        object = com.transsion.shorttv.order.d.a;
        object2 = purchaseDialog.getContext();
        object3 = new m(purchaseDialog);
        object4 = new n(purchaseDialog, centerCreateTradingOrderRespEntity);
        ((d)object).c((Context)object2, centerCreateTradingOrderRespEntity, (Function2)object3, (Function0)object4);
        return Unit.a;
    }

    public final PurchaseDialog F0(CreatePaynicornOrderReqBean createPaynicornOrderReqBean) {
        this.d = createPaynicornOrderReqBean;
        return this;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.x0();
    }

    public void onViewCreated(View object, Bundle parcelable) {
        Intrinsics.h(object, "view");
        super.onViewCreated((View)object, (Bundle)parcelable);
        this.n0(true);
        object = this.w0();
        parcelable = this.d;
        ((PayLoadingVM)object).j((CreatePaynicornOrderReqBean)parcelable);
    }
}

