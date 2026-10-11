/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.therouter.TheRouter;
import com.tn.lib.widget.toast.core.h;
import com.transsion.member.R$string;
import com.transsion.member.promotion.i;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.SkuPromotionItem;
import com.transsion.payment.lib.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class i$a
implements b {
    final /* synthetic */ SkuPromotionItem a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;
    final /* synthetic */ Function0 d;
    final /* synthetic */ Context e;
    final /* synthetic */ Function0 f;

    i$a(SkuPromotionItem skuPromotionItem, String string2, String string3, Function0 function0, Context context, Function0 function02) {
        this.a = skuPromotionItem;
        this.b = string2;
        this.c = string3;
        this.d = function0;
        this.e = context;
        this.f = function02;
    }

    public void a(Integer object, String object2, boolean n8, String string2) {
        int n9;
        Object object3 = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("Payment failed ");
        charSequence.append((String)object2);
        charSequence.append(", ");
        charSequence.append(object);
        Object object4 = charSequence.toString();
        int n10 = 4;
        CharSequence charSequence2 = null;
        Object object5 = "premium_";
        Object object6 = null;
        a$a.l((a$a)object3, (String)object5, (String)object4, false, n10, null);
        if (object != null && (n8 = ((Integer)object).intValue()) == (n9 = -30)) {
            object = h.a;
            object2 = (AppCompatActivity)this.e;
            n8 = R$string.member_pay_pending;
            object2 = ((Context)object2).getString(n8);
            ((h)object).l((CharSequence)object2);
        } else {
            int n11;
            charSequence = "";
            if (object != null && (n9 = ((Integer)object).intValue()) == (n11 = 1003)) {
                object4 = i.a;
                charSequence2 = string2 == null ? charSequence : string2;
                SkuPromotionItem skuPromotionItem = this.a;
                String string3 = this.c;
                String string4 = this.b;
                object6 = object;
                Object object7 = object2;
                i.b((i)object4, (Integer)object, (String)object2, charSequence2, skuPromotionItem, string3, string4);
                object = h.a;
                object2 = (AppCompatActivity)this.e;
                n8 = R$string.member_pay_processing;
                object2 = ((Context)object2).getString(n8);
                ((h)object).l((CharSequence)object2);
            } else {
                object3 = i.a;
                object6 = string2 == null ? charSequence : string2;
                SkuPromotionItem skuPromotionItem = this.a;
                charSequence2 = this.c;
                String string5 = this.b;
                object5 = object;
                object4 = object2;
                i.b((i)object3, (Integer)object, (String)object2, (String)object6, skuPromotionItem, charSequence2, string5);
                object = h.a;
                object2 = (AppCompatActivity)this.e;
                n8 = R$string.member_pay_failed;
                object2 = ((Context)object2).getString(n8);
                ((h)object).l((CharSequence)object2);
            }
        }
        object = this.f;
        if (object != null) {
            object = (Unit)object.invoke();
        }
    }

    public void b(boolean bl) {
    }

    public void c(int n8, String clazz, String string2) {
        Intrinsics.h(clazz, "balance");
        Object object = i.a;
        clazz = this.a;
        String string3 = this.b;
        String string4 = this.c;
        i.c((i)object, (SkuPromotionItem)((Object)clazz), string2, string3, string4);
        object = new Object[]{};
        clazz = IPremiumApi.class;
        object = (IPremiumApi)TheRouter.d(clazz, (Object[])object);
        if (object != null) {
            clazz = null;
            object.g(null);
        }
        if ((object = this.d) != null) {
            object = (Unit)object.invoke();
        }
    }
}

