package com.transsion.member.promotion;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.therouter.TheRouter;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baselib.helper.f;
import com.transsion.member.R$string;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.SkuPromotionItem;
import com.transsion.memberapi.SkuPromotionSku;
import com.transsion.payment.lib.b;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import zm.j;

/* compiled from: source */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public static final i f55601a = new i();

    private i() {
    }

    /* access modifiers changed from: private */
    public final void d(Integer num, String str, String str2, SkuPromotionItem skuPromotionItem, String str3, String str4) {
        String str5;
        SkuPromotionSku sku;
        HashMap hashMap = new HashMap();
        hashMap.put("opt_type", "pay_result");
        hashMap.put("result_type", "result_fail");
        hashMap.put("fail_code", String.valueOf(num));
        if (str == null) {
            str = "";
        }
        hashMap.put("fail_message", str);
        if (skuPromotionItem == null || (sku = skuPromotionItem.getSku()) == null || (str5 = sku.getSkuId()) == null) {
            str5 = "";
        }
        hashMap.put("sku_id", str5);
        if (str2 == null) {
            str2 = "";
        }
        hashMap.put("order_id", str2);
        hashMap.put("trace_id", str4);
        hj.i iVar = hj.i.f61672a;
        if (str3 == null) {
            str3 = "";
        }
        iVar.s(str3, "purchase", hashMap);
    }

    /* access modifiers changed from: private */
    public final void e(SkuPromotionItem skuPromotionItem, String str, String str2, String str3) {
        String str4;
        SkuPromotionSku sku;
        HashMap hashMap = new HashMap();
        hashMap.put("opt_type", "pay_result");
        hashMap.put("result_type", "result_success");
        if (skuPromotionItem == null || (sku = skuPromotionItem.getSku()) == null || (str4 = sku.getSkuId()) == null) {
            str4 = "";
        }
        hashMap.put("sku_id", str4);
        if (str == null) {
            str = "";
        }
        hashMap.put("order_id", str);
        hashMap.put("trace_id", str2);
        hj.i iVar = hj.i.f61672a;
        if (str3 == null) {
            str3 = "";
        }
        iVar.s(str3, "purchase", hashMap);
    }

    /* access modifiers changed from: private */
    public static final Unit g(String str, SkuPromotionItem skuPromotionItem, String str2, String str3, String str4, String str5) {
        String str6;
        String str7;
        SkuPromotionSku sku;
        String skuId;
        Intrinsics.h(str5, "orderId");
        f fVar = f.f52521a;
        if (str == null) {
            str6 = "";
        } else {
            str6 = str;
        }
        if (skuPromotionItem == null || (sku = skuPromotionItem.getSku()) == null || (skuId = sku.getSkuId()) == null) {
            str7 = "";
        } else {
            str7 = skuId;
        }
        fVar.a(str6, str2, str5, str3, str7, str4);
        return Unit.f74408a;
    }

    public final void f(Context context, SkuPromotionItem skuPromotionItem, String str, String str2, String str3, String str4, Function0 function0, Function0 function02) {
        AppCompatActivity appCompatActivity;
        String str5;
        String str6;
        SkuPromotionSku sku;
        SkuPromotionSku sku2;
        String skuId;
        Context context2 = context;
        Intrinsics.h(str4, "traceId");
        Double d11 = null;
        if (context2 instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context2;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (skuPromotionItem == null || (str5 = skuPromotionItem.getMarketingActivityId()) == null) {
                str5 = "";
            }
            linkedHashMap.put("marketingActivityId", str5);
            com.transsion.payment.lib.f a11 = com.transsion.payment.lib.f.f56683b.a();
            if (skuPromotionItem == null || (sku2 = skuPromotionItem.getSku()) == null || (skuId = sku2.getSkuId()) == null) {
                str6 = "";
            } else {
                str6 = skuId;
            }
            if (!(skuPromotionItem == null || (sku = skuPromotionItem.getSku()) == null)) {
                d11 = sku.getDiscountPrice();
            }
            a11.e(appCompatActivity, str6, d11, (String) null, false, linkedHashMap, new a(skuPromotionItem, str4, str, function0, context, function02), new h(str, skuPromotionItem, str3, str4, str2));
        }
    }

    /* compiled from: source */
    public static final class a implements b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SkuPromotionItem f55602a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f55603b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f55604c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Function0 f55605d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Context f55606e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Function0 f55607f;

        a(SkuPromotionItem skuPromotionItem, String str, String str2, Function0 function0, Context context, Function0 function02) {
            this.f55602a = skuPromotionItem;
            this.f55603b = str;
            this.f55604c = str2;
            this.f55605d = function0;
            this.f55606e = context;
            this.f55607f = function02;
        }

        public void a(Integer num, String str, boolean z10, String str2) {
            String str3;
            String str4;
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.l(aVar, "premium_", "Payment failed " + str + ", " + num, false, 4, (Object) null);
            if (num != null && num.intValue() == -30) {
                h.f33286a.l(((AppCompatActivity) this.f55606e).getString(R$string.member_pay_pending));
            } else if (num != null && num.intValue() == 1003) {
                i iVar = i.f55601a;
                if (str2 == null) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                iVar.d(num, str, str4, this.f55602a, this.f55604c, this.f55603b);
                h.f33286a.l(((AppCompatActivity) this.f55606e).getString(R$string.member_pay_processing));
            } else {
                i iVar2 = i.f55601a;
                if (str2 == null) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                iVar2.d(num, str, str3, this.f55602a, this.f55604c, this.f55603b);
                h.f33286a.l(((AppCompatActivity) this.f55606e).getString(R$string.member_pay_failed));
            }
            Function0 function0 = this.f55607f;
            if (function0 != null) {
                Unit unit = (Unit) function0.invoke();
            }
        }

        public void c(int i11, String str, String str2) {
            Intrinsics.h(str, "balance");
            i.f55601a.e(this.f55602a, str2, this.f55603b, this.f55604c);
            IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
            if (iPremiumApi != null) {
                iPremiumApi.g((j) null);
            }
            Function0 function0 = this.f55605d;
            if (function0 != null) {
                Unit unit = (Unit) function0.invoke();
            }
        }

        public void b(boolean z10) {
        }
    }
}
