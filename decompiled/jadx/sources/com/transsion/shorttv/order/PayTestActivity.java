package com.transsion.shorttv.order;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.order.b;
import com.transsion.shorttv.order.bean.CreatePaynicornOrderReqBean;
import com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\b"}, d2 = {"Lcom/transsion/shorttv/order/PayTestActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PayTestActivity extends AppCompatActivity {

    /* compiled from: source */
    public static final class a implements b {
        a() {
        }

        public void a(String str, String str2) {
            Intrinsics.h(str, "errorCode");
            Intrinsics.h(str2, "errorMsg");
            b.a.a(this, str, str2);
            c cVar = c.f65252a;
            cVar.b("PayTestActivity --> onPayFail() --> errorCode = " + str + " --> errorMsg = " + str2);
        }

        public void b(GetPaynicornOrderStatusRespEntity getPaynicornOrderStatusRespEntity) {
            String str;
            b.a.b(this, getPaynicornOrderStatusRespEntity);
            c cVar = c.f65252a;
            String str2 = null;
            if (getPaynicornOrderStatusRespEntity != null) {
                str = getPaynicornOrderStatusRespEntity.getOrderStatus();
            } else {
                str = null;
            }
            if (getPaynicornOrderStatusRespEntity != null) {
                str2 = getPaynicornOrderStatusRespEntity.getDescription();
            }
            cVar.b("PayTestActivity --> onPurchase() --> orderStatus = " + str + " --> description = " + str2);
        }
    }

    /* access modifiers changed from: private */
    public static final void T(PayTestActivity payTestActivity, View view) {
        d.f65253a.d(payTestActivity, new CreatePaynicornOrderReqBean("MovieBox", "3180939149599363896", "7260396449953797608", (String) null, (String) null, (String) null, (Map) null, true, (EnumPayChannel) null, 376, (DefaultConstructorMarker) null), new a());
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.activity_test_pay_layout);
        Button button = (Button) findViewById(R$id.btnPay);
        if (button != null) {
            button.setOnClickListener(new h(this));
        }
    }
}
