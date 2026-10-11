package com.transsion.shorttv.order;

import android.os.Bundle;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.c0;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.shorttv.order.bean.CenterCreateTradingOrderRespEntity;
import com.transsion.shorttv.order.bean.CreatePaynicornOrderReqBean;
import com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity;
import com.transsion.shorttv.order.bean.HttpErrorBodyBean;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/transsion/shorttv/order/PurchaseDialog;", "Lcom/transsion/shorttv/order/BasePayLoadingDialog;", "<init>", "()V", "Lcom/transsion/shorttv/order/bean/HttpErrorBodyBean;", "it", "", "D0", "(Lcom/transsion/shorttv/order/bean/HttpErrorBodyBean;)V", "x0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/transsion/shorttv/order/bean/CreatePaynicornOrderReqBean;", "orderReq", "F0", "(Lcom/transsion/shorttv/order/bean/CreatePaynicornOrderReqBean;)Lcom/transsion/shorttv/order/PurchaseDialog;", "d", "Lcom/transsion/shorttv/order/bean/CreatePaynicornOrderReqBean;", "Lcom/transsion/shorttv/order/PayLoadingVM;", "e", "Lkotlin/Lazy;", "w0", "()Lcom/transsion/shorttv/order/PayLoadingVM;", "payVM", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PurchaseDialog extends BasePayLoadingDialog {

    /* renamed from: d  reason: collision with root package name */
    private CreatePaynicornOrderReqBean f65249d;

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f65250e = LazyKt.b(new l());

    /* compiled from: source */
    static final class a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f65251a;

        a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f65251a = function1;
        }

        public final Function a() {
            return this.f65251a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f65251a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit A0(PurchaseDialog purchaseDialog, int i11, String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        purchaseDialog.D0(new HttpErrorBodyBean(str, String.valueOf(i11), (String) null, 4, (DefaultConstructorMarker) null));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit B0(PurchaseDialog purchaseDialog, CenterCreateTradingOrderRespEntity centerCreateTradingOrderRespEntity) {
        String str;
        boolean z10;
        PayLoadingVM w02 = purchaseDialog.w0();
        String str2 = null;
        if (centerCreateTradingOrderRespEntity != null) {
            str = centerCreateTradingOrderRespEntity.getTradingOrderId();
        } else {
            str = null;
        }
        CreatePaynicornOrderReqBean createPaynicornOrderReqBean = purchaseDialog.f65249d;
        if (createPaynicornOrderReqBean != null) {
            str2 = createPaynicornOrderReqBean.getProjectName();
        }
        CreatePaynicornOrderReqBean createPaynicornOrderReqBean2 = purchaseDialog.f65249d;
        if (createPaynicornOrderReqBean2 != null) {
            z10 = createPaynicornOrderReqBean2.isDebug();
        } else {
            z10 = false;
        }
        w02.i(str, str2, z10);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit C0(PurchaseDialog purchaseDialog, GetPaynicornOrderStatusRespEntity getPaynicornOrderStatusRespEntity) {
        b o02 = purchaseDialog.o0();
        if (o02 != null) {
            o02.b(getPaynicornOrderStatusRespEntity);
        }
        if (purchaseDialog.isAdded()) {
            purchaseDialog.dismissAllowingStateLoss();
        }
        return Unit.f74408a;
    }

    private final void D0(HttpErrorBodyBean httpErrorBodyBean) {
        c cVar = c.f65252a;
        String classTag = getClassTag();
        String code = httpErrorBodyBean.getCode();
        String message = httpErrorBodyBean.getMessage();
        cVar.a(classTag + " --> initVM() --> code = " + code + " -- message = " + message);
        b o02 = o0();
        if (o02 != null) {
            o02.a(httpErrorBodyBean.getCode(), httpErrorBodyBean.getMessage());
        }
        if (isAdded()) {
            dismissAllowingStateLoss();
        }
    }

    /* access modifiers changed from: private */
    public static final PayLoadingVM E0() {
        return new PayLoadingVM();
    }

    private final PayLoadingVM w0() {
        return (PayLoadingVM) this.f65250e.getValue();
    }

    private final void x0() {
        w0().n().j(this, new a(new i(this)));
        w0().l().j(this, new a(new j(this)));
        w0().m().j(this, new a(new k(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit y0(PurchaseDialog purchaseDialog, HttpErrorBodyBean httpErrorBodyBean) {
        Intrinsics.e(httpErrorBodyBean);
        purchaseDialog.D0(httpErrorBodyBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit z0(PurchaseDialog purchaseDialog, CenterCreateTradingOrderRespEntity centerCreateTradingOrderRespEntity) {
        String str;
        c cVar = c.f65252a;
        String classTag = purchaseDialog.getClassTag();
        if (centerCreateTradingOrderRespEntity != null) {
            str = centerCreateTradingOrderRespEntity.getTradingOrderId();
        } else {
            str = null;
        }
        cVar.a(classTag + " --> initVM() --> 创建支付订单成功 --> tradingOrderId = " + str);
        d.f65253a.c(purchaseDialog.getContext(), centerCreateTradingOrderRespEntity, new m(purchaseDialog), new n(purchaseDialog, centerCreateTradingOrderRespEntity));
        return Unit.f74408a;
    }

    public final PurchaseDialog F0(CreatePaynicornOrderReqBean createPaynicornOrderReqBean) {
        this.f65249d = createPaynicornOrderReqBean;
        return this;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        x0();
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        n0(true);
        w0().j(this.f65249d);
    }
}
