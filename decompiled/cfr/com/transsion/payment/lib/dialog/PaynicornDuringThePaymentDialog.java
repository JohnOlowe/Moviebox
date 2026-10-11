/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.dialog;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.dialog.BaseMemberLoadingDialog;
import com.transsion.payment.lib.PaymentClientHelper;
import com.transsion.payment.lib.PaymentService;
import com.transsion.payment.lib.bean.CheckPaymentBean;
import com.transsion.payment.lib.bean.CreateOrderReq;
import com.transsion.payment.lib.bean.CreateOrderRes;
import com.transsion.payment.lib.bean.PrePayInfo;
import com.transsion.payment.lib.dialog.PaynicornDuringThePaymentDialog$orderCheck4Paynicorn$1;
import com.transsion.payment.lib.dialog.PaynicornDuringThePaymentDialog$requestPay$1;
import com.transsion.payment.lib.dialog.PaynicornDuringThePaymentDialog$retry$1;
import com.transsion.payment.lib.dialog.PaynicornDuringThePaymentDialog$special$$inlined$viewModels$default$1;
import com.transsion.payment.lib.dialog.PaynicornDuringThePaymentDialog$special$$inlined$viewModels$default$2;
import com.transsion.payment.lib.dialog.PaynicornDuringThePaymentDialog$special$$inlined$viewModels$default$3;
import com.transsion.payment.lib.dialog.a;
import com.transsion.payment.lib.dialog.b;
import com.transsion.payment.lib.dialog.c;
import com.transsion.payment.lib.dialog.d;
import com.transsion.payment.lib.dialog.e;
import com.transsion.wrapperad.R$drawable;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

public final class PaynicornDuringThePaymentDialog
extends BaseMemberLoadingDialog {
    private CreateOrderRes c;
    private CreateOrderReq d;
    private com.transsion.payment.lib.b e;
    private Function1 f;
    private final Lazy g;
    private final Lazy h;
    private int i;
    private long j;
    private long k;

    public PaynicornDuringThePaymentDialog() {
        long l8;
        Object object = new b();
        this.g = object = LazyKt.b((Function0)object);
        object = new PaynicornDuringThePaymentDialog$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(a.class);
        PaynicornDuringThePaymentDialog$special$$inlined$viewModels$default$2 paynicornDuringThePaymentDialog$special$$inlined$viewModels$default$2 = new PaynicornDuringThePaymentDialog$special$$inlined$viewModels$default$2((Function0)object);
        PaynicornDuringThePaymentDialog$special$$inlined$viewModels$default$3 paynicornDuringThePaymentDialog$special$$inlined$viewModels$default$3 = new PaynicornDuringThePaymentDialog$special$$inlined$viewModels$default$3((Function0)object, this);
        this.h = object = FragmentViewModelLazyKt.a(this, kClass, paynicornDuringThePaymentDialog$special$$inlined$viewModels$default$2, paynicornDuringThePaymentDialog$special$$inlined$viewModels$default$3);
        this.j = l8 = 3000L;
        this.k = l8;
    }

    public static final /* synthetic */ void A0(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog, int n8, String string2) {
        paynicornDuringThePaymentDialog.J0(n8, string2);
    }

    public static final /* synthetic */ void B0(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog, BaseDto baseDto) {
        paynicornDuringThePaymentDialog.K0(baseDto);
    }

    public static final /* synthetic */ void C0(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog, CreateOrderRes createOrderRes) {
        paynicornDuringThePaymentDialog.M0(createOrderRes);
    }

    public static final /* synthetic */ void D0(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog, String string2, int n8) {
        paynicornDuringThePaymentDialog.Q0(string2, n8);
    }

    public static final /* synthetic */ void E0(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog, long l8) {
        paynicornDuringThePaymentDialog.k = l8;
    }

    private final PaymentService F0() {
        return (PaymentService)this.g.getValue();
    }

    private final a G0() {
        return (a)this.h.getValue();
    }

    private static final Unit H0(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog, uy.e object) {
        String string2 = "it";
        Intrinsics.h(object, string2);
        int n8 = ((uy.e)object).a();
        if (n8 < 0) {
            paynicornDuringThePaymentDialog.J0(1002, "observe() --> \u53d6\u6d88\u652f\u4ed8");
            return Unit.a;
        }
        object = com.transsion.payment.lib.d.a;
        string2 = paynicornDuringThePaymentDialog.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> observe() --> paynicorn result --> \u8f6e\u8be2Paynicorn\u652f\u4ed8\u7ed3\u679c ....");
        string2 = stringBuilder.toString();
        ((com.transsion.payment.lib.d)object).a(string2);
        paynicornDuringThePaymentDialog.I0();
        return Unit.a;
    }

    private final void I0() {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        PaynicornDuringThePaymentDialog$orderCheck4Paynicorn$1 paynicornDuringThePaymentDialog$orderCheck4Paynicorn$1 = new PaynicornDuringThePaymentDialog$orderCheck4Paynicorn$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, paynicornDuringThePaymentDialog$orderCheck4Paynicorn$1, 3, null);
    }

    private final void J0(int n8, String string2) {
        Object object = com.transsion.payment.lib.d.a;
        Object object2 = this.getClassTag();
        CharSequence charSequence = new StringBuilder();
        charSequence.append((String)object2);
        object2 = " --> payFail() --> msg = ";
        charSequence.append((String)object2);
        charSequence.append(string2);
        charSequence = charSequence.toString();
        ((com.transsion.payment.lib.d)object).b((String)charSequence);
        object = this.G0().b();
        if (object != null) {
            Integer n9 = n8;
            charSequence = this.getClassTag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)charSequence);
            stringBuilder.append((String)object2);
            stringBuilder.append(string2);
            string2 = stringBuilder.toString();
            object2 = this.c;
            object2 = object2 != null && (object2 = ((CreateOrderRes)object2).getPrePayInfo()) != null ? ((PrePayInfo)object2).getOrderId() : null;
            charSequence = null;
            object.a(n9, string2, false, (String)object2);
        }
        if ((n8 = (int)(this.isAdded() ? 1 : 0)) != 0) {
            this.dismissAllowingStateLoss();
        }
    }

    private final void K0(BaseDto object) {
        boolean bl;
        Object object2 = com.transsion.payment.lib.d.a;
        Object object3 = this.getClassTag();
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append(" --> orderCheck4Paynicorn() --> paynicorn \u53d1\u8d27\u6210\u529f");
        object3 = ((StringBuilder)object4).toString();
        ((com.transsion.payment.lib.d)object2).a((String)object3);
        object2 = this.G0().b();
        if (object2 != null) {
            int n8;
            object3 = (CheckPaymentBean)((BaseDto)object).getData();
            if (object3 != null && (object3 = ((CheckPaymentBean)object3).getAddCoin()) != null) {
                n8 = Integer.parseInt((String)object3);
            } else {
                n8 = 0;
                object3 = null;
            }
            object = (CheckPaymentBean)((BaseDto)object).getData();
            if (object == null || (object = ((CheckPaymentBean)object).getBalanceCoin()) == null) {
                object = "";
            }
            object4 = (object4 = this.c) != null ? ((CreateOrderRes)object4).getTradingOrderId() : null;
            object2.c(n8, (String)object, (String)object4);
        }
        if (bl = this.isAdded()) {
            this.dismissAllowingStateLoss();
        }
    }

    private static final PaymentService L0() {
        PaymentService paymentService = new PaymentService();
        return paymentService;
    }

    private final void M0(CreateOrderRes createOrderRes) {
        Object object = com.transsion.payment.lib.d.a;
        Object object2 = this.getClassTag();
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(" --> requestPay() --> \u8bf7\u6c42\u5230\u6570\u636e --> realPay() --> \u6253\u5f00\u7aef\u5185WebView --> \u5c55\u793a\u6536\u94f6\u53f0");
        object2 = ((StringBuilder)object3).toString();
        ((com.transsion.payment.lib.d)object).a((String)object2);
        this.c = createOrderRes;
        object = PaymentClientHelper.a;
        object2 = this.getActivity();
        boolean bl = object2 instanceof AppCompatActivity;
        object2 = bl ? (AppCompatActivity)object2 : null;
        object3 = new d(this);
        e e9 = new e(this);
        ((PaymentClientHelper)object).e((AppCompatActivity)object2, createOrderRes, (Function2)object3, e9);
    }

    private static final Unit N0(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog, int n8, String string2) {
        Intrinsics.h(string2, "msg");
        paynicornDuringThePaymentDialog.J0(n8, string2);
        return Unit.a;
    }

    private static final Unit O0(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog) {
        paynicornDuringThePaymentDialog.I0();
        return Unit.a;
    }

    private final void P0() {
        com.transsion.payment.lib.d d9 = com.transsion.payment.lib.d.a;
        String string2 = this.getClassTag();
        Object object = new StringBuilder();
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(" --> requestPay() --> \u8bf7\u6c42\u63a5\u53e3\u521b\u5efa\u8ba2\u5355....");
        string2 = ((StringBuilder)object).toString();
        d9.a(string2);
        object = v.a(this);
        PaynicornDuringThePaymentDialog$requestPay$1 paynicornDuringThePaymentDialog$requestPay$1 = new PaynicornDuringThePaymentDialog$requestPay$1(this, null);
        kotlinx.coroutines.i.d((n0)object, null, null, paynicornDuringThePaymentDialog$requestPay$1, 3, null);
    }

    private final void Q0(String string2, int n8) {
        int n9 = this.i;
        int n10 = 3;
        if (n9 >= n10) {
            this.J0(n8, string2);
            return;
        }
        this.i = ++n9;
        com.transsion.payment.lib.d d9 = com.transsion.payment.lib.d.a;
        Object object = this.getClassTag();
        n10 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> retry() --> msg = ");
        stringBuilder.append(string2);
        stringBuilder.append(" --> retryCount = ");
        stringBuilder.append(n10);
        string2 = stringBuilder.toString();
        d9.a(string2);
        long l8 = SystemClock.elapsedRealtime();
        object = v.a(this);
        PaynicornDuringThePaymentDialog$retry$1 paynicornDuringThePaymentDialog$retry$1 = new PaynicornDuringThePaymentDialog$retry$1(this, l8, null);
        kotlinx.coroutines.i.d((n0)object, null, null, paynicornDuringThePaymentDialog$retry$1, 3, null);
    }

    static /* synthetic */ void R0(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog, String string2, int n8, int n9, Object object) {
        if ((n9 &= 2) != 0) {
            n8 = 1007;
        }
        paynicornDuringThePaymentDialog.Q0(string2, n8);
    }

    private final void observe() {
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        c c9 = new c(this);
        a2 a22 = y0.c().d();
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = uy.e.class.getName();
        Intrinsics.g(string2, "getName(...)");
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, c9);
    }

    public static /* synthetic */ Unit p0(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog, uy.e e9) {
        return PaynicornDuringThePaymentDialog.H0(paynicornDuringThePaymentDialog, e9);
    }

    public static /* synthetic */ Unit q0(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog) {
        return PaynicornDuringThePaymentDialog.O0(paynicornDuringThePaymentDialog);
    }

    public static /* synthetic */ PaymentService r0() {
        return PaynicornDuringThePaymentDialog.L0();
    }

    public static /* synthetic */ Unit s0(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog, int n8, String string2) {
        return PaynicornDuringThePaymentDialog.N0(paynicornDuringThePaymentDialog, n8, string2);
    }

    public static final /* synthetic */ long t0(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog) {
        return paynicornDuringThePaymentDialog.k;
    }

    public static final /* synthetic */ long u0(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog) {
        return paynicornDuringThePaymentDialog.j;
    }

    public static final /* synthetic */ CreateOrderReq v0(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog) {
        return paynicornDuringThePaymentDialog.d;
    }

    public static final /* synthetic */ CreateOrderRes w0(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog) {
        return paynicornDuringThePaymentDialog.c;
    }

    public static final /* synthetic */ PaymentService x0(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog) {
        return paynicornDuringThePaymentDialog.F0();
    }

    public static final /* synthetic */ a y0(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog) {
        return paynicornDuringThePaymentDialog.G0();
    }

    public static final /* synthetic */ void z0(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog) {
        paynicornDuringThePaymentDialog.I0();
    }

    public final void S0(com.transsion.payment.lib.b b9) {
        Intrinsics.h(b9, "callback");
        this.e = b9;
    }

    public final void T0(Function1 function1) {
        this.f = function1;
    }

    public final void U0(CreateOrderReq createOrderReq) {
        Intrinsics.h(createOrderReq, "orderRequest");
        this.d = createOrderReq;
    }

    public void o0(View object, ProgressBar progressBar, TextView textView) {
        int n8;
        Intrinsics.h(progressBar, "viewLoad");
        String string2 = "tvLoading";
        Intrinsics.h(textView, string2);
        super.o0((View)object, progressBar, textView);
        if (object != null) {
            n8 = R$drawable.ad_shape_dp_8;
            ((View)object).setBackgroundResource(n8);
        }
        object = this.getResources();
        n8 = R$color.color_d6101114;
        int n9 = ((Resources)object).getColor(n8);
        textView.setTextColor(n9);
        object = this.getResources();
        int n10 = R$color.base_color_999999;
        object = ColorStateList.valueOf(((Resources)object).getColor(n10));
        progressBar.setIndeterminateTintList((ColorStateList)object);
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = com.transsion.payment.lib.d.a;
        String string2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onCreate()");
        string2 = stringBuilder.toString();
        ((com.transsion.payment.lib.d)object).a(string2);
    }

    public void onDestroy() {
        super.onDestroy();
        this.e = null;
        this.d = null;
    }

    public void onViewCreated(View object, Bundle object2) {
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.onViewCreated((View)object, (Bundle)object2);
        object = this.G0().b();
        if (object == null) {
            object = this.G0();
            object2 = this.e;
            ((a)object).d((com.transsion.payment.lib.b)object2);
        }
        if ((object = this.G0().c()) == null) {
            object = this.G0();
            object2 = this.f;
            ((a)object).e((Function1)object2);
        }
        this.observe();
        this.P0();
    }
}

