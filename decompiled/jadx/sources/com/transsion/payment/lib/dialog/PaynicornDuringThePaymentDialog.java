package com.transsion.payment.lib.dialog;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.view.PointerIconCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.v;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.dialog.BaseMemberLoadingDialog;
import com.transsion.payment.lib.PaymentClientHelper;
import com.transsion.payment.lib.PaymentService;
import com.transsion.payment.lib.b;
import com.transsion.payment.lib.bean.CheckPaymentBean;
import com.transsion.payment.lib.bean.CreateOrderReq;
import com.transsion.payment.lib.bean.CreateOrderRes;
import com.transsion.payment.lib.bean.PrePayInfo;
import com.transsion.payment.lib.d;
import com.transsion.wrapperad.R$drawable;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import uy.e;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J)\u0010\u0013\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001c\u001a\u00020\u00062\u0016\b\u0002\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u0019\u0010%\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010\u0003J\u001f\u0010,\u001a\u00020\u00062\u000e\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0)H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u00101\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u001aH\u0002¢\u0006\u0004\b1\u00102J!\u00103\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u001a2\b\b\u0002\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b3\u00104R\u0018\u00107\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R$\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u001b\u0010E\u001a\u00020@8BX\u0002¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001b\u0010J\u001a\u00020F8BX\u0002¢\u0006\f\n\u0004\bG\u0010B\u001a\u0004\bH\u0010IR\u0016\u0010M\u001a\u00020.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010Q\u001a\u00020N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010S\u001a\u00020N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010P¨\u0006T"}, d2 = {"Lcom/transsion/payment/lib/dialog/PaynicornDuringThePaymentDialog;", "Lcom/transsion/baseui/dialog/BaseMemberLoadingDialog;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroy", "viewBg", "Landroid/widget/ProgressBar;", "viewLoad", "Landroid/widget/TextView;", "tvLoading", "o0", "(Landroid/view/View;Landroid/widget/ProgressBar;Landroid/widget/TextView;)V", "Lcom/transsion/payment/lib/b;", "callback", "S0", "(Lcom/transsion/payment/lib/b;)V", "Lkotlin/Function1;", "", "createOrderCallback", "T0", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/transsion/payment/lib/bean/CreateOrderReq;", "orderRequest", "U0", "(Lcom/transsion/payment/lib/bean/CreateOrderReq;)V", "P0", "Lcom/transsion/payment/lib/bean/CreateOrderRes;", "createOrderRes", "M0", "(Lcom/transsion/payment/lib/bean/CreateOrderRes;)V", "observe", "I0", "Lcom/tn/lib/net/bean/BaseDto;", "Lcom/transsion/payment/lib/bean/CheckPaymentBean;", "orderCheckResult", "K0", "(Lcom/tn/lib/net/bean/BaseDto;)V", "", "errorCode", "msg", "J0", "(ILjava/lang/String;)V", "Q0", "(Ljava/lang/String;I)V", "c", "Lcom/transsion/payment/lib/bean/CreateOrderRes;", "mCreateOrderRes", "d", "Lcom/transsion/payment/lib/bean/CreateOrderReq;", "mCreateOrderReq", "e", "Lcom/transsion/payment/lib/b;", "mCallback", "f", "Lkotlin/jvm/functions/Function1;", "Lcom/transsion/payment/lib/PaymentService;", "g", "Lkotlin/Lazy;", "F0", "()Lcom/transsion/payment/lib/PaymentService;", "paymentService", "Lcom/transsion/payment/lib/dialog/a;", "h", "G0", "()Lcom/transsion/payment/lib/dialog/a;", "viewModel", "i", "I", "retryCount", "", "j", "J", "initialDelayMillis", "k", "currentDelay", "LibPayment_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class PaynicornDuringThePaymentDialog extends BaseMemberLoadingDialog {
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public CreateOrderRes f56669c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public CreateOrderReq f56670d;

    /* renamed from: e  reason: collision with root package name */
    private b f56671e;

    /* renamed from: f  reason: collision with root package name */
    private Function1 f56672f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f56673g = LazyKt.b(new b());

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f56674h;

    /* renamed from: i  reason: collision with root package name */
    private int f56675i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public long f56676j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public long f56677k;

    public PaynicornDuringThePaymentDialog() {
        PaynicornDuringThePaymentDialog$special$$inlined$viewModels$default$1 paynicornDuringThePaymentDialog$special$$inlined$viewModels$default$1 = new PaynicornDuringThePaymentDialog$special$$inlined$viewModels$default$1(this);
        this.f56674h = FragmentViewModelLazyKt.a(this, Reflection.b(a.class), new PaynicornDuringThePaymentDialog$special$$inlined$viewModels$default$2(paynicornDuringThePaymentDialog$special$$inlined$viewModels$default$1), new PaynicornDuringThePaymentDialog$special$$inlined$viewModels$default$3(paynicornDuringThePaymentDialog$special$$inlined$viewModels$default$1, this));
        this.f56676j = 3000;
        this.f56677k = 3000;
    }

    /* access modifiers changed from: private */
    public final PaymentService F0() {
        return (PaymentService) this.f56673g.getValue();
    }

    /* access modifiers changed from: private */
    public final a G0() {
        return (a) this.f56674h.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit H0(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog, e eVar) {
        Intrinsics.h(eVar, "it");
        if (eVar.a() < 0) {
            paynicornDuringThePaymentDialog.J0(1002, "observe() --> 取消支付");
            return Unit.f74408a;
        }
        d dVar = d.f56668a;
        String classTag = paynicornDuringThePaymentDialog.getClassTag();
        dVar.a(classTag + " --> observe() --> paynicorn result --> 轮询Paynicorn支付结果 ....");
        paynicornDuringThePaymentDialog.I0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void I0() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new PaynicornDuringThePaymentDialog$orderCheck4Paynicorn$1(this, (Continuation<? super PaynicornDuringThePaymentDialog$orderCheck4Paynicorn$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void J0(int i11, String str) {
        String str2;
        PrePayInfo prePayInfo;
        d.f56668a.b(getClassTag() + " --> payFail() --> msg = " + str);
        b b11 = G0().b();
        if (b11 != null) {
            Integer valueOf = Integer.valueOf(i11);
            String str3 = getClassTag() + " --> payFail() --> msg = " + str;
            CreateOrderRes createOrderRes = this.f56669c;
            if (createOrderRes == null || (prePayInfo = createOrderRes.getPrePayInfo()) == null) {
                str2 = null;
            } else {
                str2 = prePayInfo.getOrderId();
            }
            b11.a(valueOf, str3, false, str2);
        }
        if (isAdded()) {
            dismissAllowingStateLoss();
        }
    }

    /* access modifiers changed from: private */
    public final void K0(BaseDto baseDto) {
        int i11;
        String str;
        String str2;
        String addCoin;
        d dVar = d.f56668a;
        String classTag = getClassTag();
        dVar.a(classTag + " --> orderCheck4Paynicorn() --> paynicorn 发货成功");
        b b11 = G0().b();
        if (b11 != null) {
            CheckPaymentBean checkPaymentBean = (CheckPaymentBean) baseDto.getData();
            if (checkPaymentBean == null || (addCoin = checkPaymentBean.getAddCoin()) == null) {
                i11 = 0;
            } else {
                i11 = Integer.parseInt(addCoin);
            }
            CheckPaymentBean checkPaymentBean2 = (CheckPaymentBean) baseDto.getData();
            if (checkPaymentBean2 == null || (str = checkPaymentBean2.getBalanceCoin()) == null) {
                str = "";
            }
            CreateOrderRes createOrderRes = this.f56669c;
            if (createOrderRes != null) {
                str2 = createOrderRes.getTradingOrderId();
            } else {
                str2 = null;
            }
            b11.c(i11, str, str2);
        }
        if (isAdded()) {
            dismissAllowingStateLoss();
        }
    }

    /* access modifiers changed from: private */
    public static final PaymentService L0() {
        return new PaymentService();
    }

    /* access modifiers changed from: private */
    public final void M0(CreateOrderRes createOrderRes) {
        AppCompatActivity appCompatActivity;
        d dVar = d.f56668a;
        String classTag = getClassTag();
        dVar.a(classTag + " --> requestPay() --> 请求到数据 --> realPay() --> 打开端内WebView --> 展示收银台");
        this.f56669c = createOrderRes;
        PaymentClientHelper paymentClientHelper = PaymentClientHelper.f56658a;
        FragmentActivity activity = getActivity();
        if (activity instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) activity;
        } else {
            appCompatActivity = null;
        }
        paymentClientHelper.e(appCompatActivity, createOrderRes, new d(this), new e(this));
    }

    /* access modifiers changed from: private */
    public static final Unit N0(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog, int i11, String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        paynicornDuringThePaymentDialog.J0(i11, str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit O0(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog) {
        paynicornDuringThePaymentDialog.I0();
        return Unit.f74408a;
    }

    private final void P0() {
        d dVar = d.f56668a;
        String classTag = getClassTag();
        dVar.a(classTag + " --> requestPay() --> 请求接口创建订单....");
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new PaynicornDuringThePaymentDialog$requestPay$1(this, (Continuation<? super PaynicornDuringThePaymentDialog$requestPay$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void Q0(String str, int i11) {
        int i12 = this.f56675i;
        if (i12 >= 3) {
            J0(i11, str);
            return;
        }
        this.f56675i = i12 + 1;
        d dVar = d.f56668a;
        String classTag = getClassTag();
        int i13 = this.f56675i;
        dVar.a(classTag + " --> retry() --> msg = " + str + " --> retryCount = " + i13);
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new PaynicornDuringThePaymentDialog$retry$1(this, SystemClock.elapsedRealtime(), (Continuation<? super PaynicornDuringThePaymentDialog$retry$1>) null), 3, (Object) null);
    }

    static /* synthetic */ void R0(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog, String str, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = PointerIconCompat.TYPE_CROSSHAIR;
        }
        paynicornDuringThePaymentDialog.Q0(str, i11);
    }

    private final void observe() {
        Lifecycle.State state = Lifecycle.State.CREATED;
        c cVar = new c(this);
        a2 d11 = y0.c().d();
        String name = e.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, state, d11, false, cVar);
    }

    public final void S0(b bVar) {
        Intrinsics.h(bVar, "callback");
        this.f56671e = bVar;
    }

    public final void T0(Function1 function1) {
        this.f56672f = function1;
    }

    public final void U0(CreateOrderReq createOrderReq) {
        Intrinsics.h(createOrderReq, "orderRequest");
        this.f56670d = createOrderReq;
    }

    public void o0(View view, ProgressBar progressBar, TextView textView) {
        Intrinsics.h(progressBar, "viewLoad");
        Intrinsics.h(textView, "tvLoading");
        super.o0(view, progressBar, textView);
        if (view != null) {
            view.setBackgroundResource(R$drawable.ad_shape_dp_8);
        }
        textView.setTextColor(getResources().getColor(R$color.color_d6101114));
        progressBar.setIndeterminateTintList(ColorStateList.valueOf(getResources().getColor(R$color.base_color_999999)));
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        d dVar = d.f56668a;
        String classTag = getClassTag();
        dVar.a(classTag + " --> onCreate()");
    }

    public void onDestroy() {
        super.onDestroy();
        this.f56671e = null;
        this.f56670d = null;
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        if (G0().b() == null) {
            G0().d(this.f56671e);
        }
        if (G0().c() == null) {
            G0().e(this.f56672f);
        }
        observe();
        P0();
    }
}
