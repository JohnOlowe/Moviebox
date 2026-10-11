/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.order.PayTestActivity$a;
import com.transsion.shorttv.order.b;
import com.transsion.shorttv.order.bean.CreatePaynicornOrderReqBean;
import com.transsion.shorttv.order.d;
import com.transsion.shorttv.order.h;

public final class PayTestActivity
extends AppCompatActivity {
    public static /* synthetic */ void R(PayTestActivity payTestActivity, View view) {
        PayTestActivity.T(payTestActivity, view);
    }

    private static final void T(PayTestActivity payTestActivity, View object) {
        CreatePaynicornOrderReqBean createPaynicornOrderReqBean;
        object = d.a;
        Object object2 = createPaynicornOrderReqBean;
        createPaynicornOrderReqBean = new CreatePaynicornOrderReqBean("MovieBox", "3180939149599363896", "7260396449953797608", null, null, null, null, true, null, 376, null);
        object2 = new PayTestActivity$a();
        ((d)object).d(payTestActivity, createPaynicornOrderReqBean, (b)object2);
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        int n8 = R$layout.activity_test_pay_layout;
        this.setContentView(n8);
        n8 = R$id.btnPay;
        object = (Button)this.findViewById(n8);
        if (object != null) {
            h h9 = new h(this);
            ((View)object).setOnClickListener(h9);
        }
    }
}

