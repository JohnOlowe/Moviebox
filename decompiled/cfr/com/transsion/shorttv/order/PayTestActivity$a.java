/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order;

import com.transsion.shorttv.order.b;
import com.transsion.shorttv.order.b$a;
import com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity;
import com.transsion.shorttv.order.c;
import kotlin.jvm.internal.Intrinsics;

public final class PayTestActivity$a
implements b {
    PayTestActivity$a() {
    }

    public void a(String string2, String string3) {
        Intrinsics.h(string2, "errorCode");
        Intrinsics.h(string3, "errorMsg");
        b$a.a(this, string2, string3);
        c c9 = c.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PayTestActivity --> onPayFail() --> errorCode = ");
        stringBuilder.append(string2);
        stringBuilder.append(" --> errorMsg = ");
        stringBuilder.append(string3);
        string2 = stringBuilder.toString();
        c9.b(string2);
    }

    public void b(GetPaynicornOrderStatusRespEntity object) {
        b$a.b(this, (GetPaynicornOrderStatusRespEntity)object);
        c c9 = c.a;
        String string2 = null;
        String string3 = object != null ? ((GetPaynicornOrderStatusRespEntity)object).getOrderStatus() : null;
        if (object != null) {
            string2 = ((GetPaynicornOrderStatusRespEntity)object).getDescription();
        }
        object = new StringBuilder();
        ((StringBuilder)object).append("PayTestActivity --> onPurchase() --> orderStatus = ");
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(" --> description = ");
        ((StringBuilder)object).append(string2);
        object = ((StringBuilder)object).toString();
        c9.b((String)object);
    }
}

