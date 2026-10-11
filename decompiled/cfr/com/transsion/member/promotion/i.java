/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.transsion.baselib.helper.f;
import com.transsion.member.promotion.i$a;
import com.transsion.memberapi.SkuPromotionItem;
import com.transsion.memberapi.SkuPromotionSku;
import com.transsion.payment.lib.f$a;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class i {
    public static final i a;

    static {
        i i8;
        a = i8 = new i();
    }

    private i() {
    }

    public static /* synthetic */ Unit a(String string2, SkuPromotionItem skuPromotionItem, String string3, String string4, String string5, String string6) {
        return i.g(string2, skuPromotionItem, string3, string4, string5, string6);
    }

    public static final /* synthetic */ void b(i i8, Integer n8, String string2, String string3, SkuPromotionItem skuPromotionItem, String string4, String string5) {
        i8.d(n8, string2, string3, skuPromotionItem, string4, string5);
    }

    public static final /* synthetic */ void c(i i8, SkuPromotionItem skuPromotionItem, String string2, String string3, String string4) {
        i8.e(skuPromotionItem, string2, string3, string4);
    }

    private final void d(Integer object, String object2, String object3, SkuPromotionItem object4, String object5, String string2) {
        HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
        hashMap.put("opt_type", "pay_result");
        String string3 = "result_fail";
        hashMap.put("result_type", string3);
        object = String.valueOf(object);
        String string4 = "fail_code";
        hashMap.put(string4, object);
        object = "";
        if (object2 == null) {
            object2 = object;
        }
        string4 = "fail_message";
        hashMap.put(string4, object2);
        if (object4 == null || (object2 = ((SkuPromotionItem)object4).getSku()) == null || (object2 = ((SkuPromotionSku)object2).getSkuId()) == null) {
            object2 = object;
        }
        object4 = "sku_id";
        hashMap.put(object4, object2);
        if (object3 == null) {
            object3 = object;
        }
        hashMap.put("order_id", object3);
        hashMap.put("trace_id", string2);
        object2 = hj.i.a;
        if (object5 == null) {
            object5 = object;
        }
        ((hj.i)object2).s((String)object5, "purchase", hashMap);
    }

    private final void e(SkuPromotionItem object, String string2, String string3, String string4) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        hashMap.put("opt_type", "pay_result");
        String string5 = "result_success";
        hashMap.put("result_type", string5);
        String string6 = "";
        if (object == null || (object = ((SkuPromotionItem)object).getSku()) == null || (object = ((SkuPromotionSku)object).getSkuId()) == null) {
            object = string6;
        }
        string5 = "sku_id";
        hashMap.put(string5, object);
        if (string2 == null) {
            string2 = string6;
        }
        hashMap.put("order_id", string2);
        hashMap.put("trace_id", string3);
        object = hj.i.a;
        if (string4 == null) {
            string4 = string6;
        }
        ((hj.i)object).s(string4, "purchase", hashMap);
    }

    private static final Unit g(String object, SkuPromotionItem skuPromotionItem, String string2, String string3, String string4, String string5) {
        Intrinsics.h(string5, "orderId");
        f f9 = f.a;
        String string6 = "";
        Object object2 = object == null ? string6 : object;
        Object object3 = skuPromotionItem != null && (object = skuPromotionItem.getSku()) != null && (object = ((SkuPromotionSku)object).getSkuId()) != null ? object : string6;
        f9.a((String)object2, string2, string5, string3, (String)object3, string4);
        return Unit.a;
    }

    public final void f(Context context, SkuPromotionItem skuPromotionItem, String string2, String string3, String string4, String string5, Function0 function0, Function0 function02) {
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2 = "traceId";
        Intrinsics.h(string5, (String)((Object)linkedHashMap2));
        boolean bl = context instanceof AppCompatActivity;
        Object object = null;
        if (bl) {
            linkedHashMap2 = context;
            linkedHashMap = linkedHashMap2 = (AppCompatActivity)context;
        } else {
            linkedHashMap = null;
        }
        if (linkedHashMap != null) {
            i$a i$a;
            LinkedHashMap linkedHashMap3;
            Object object2 = new LinkedHashMap();
            linkedHashMap2 = "";
            if (skuPromotionItem == null || (linkedHashMap3 = skuPromotionItem.getMarketingActivityId()) == null) {
                linkedHashMap3 = linkedHashMap2;
            }
            Object object3 = "marketingActivityId";
            object2.put(object3, linkedHashMap3);
            linkedHashMap3 = com.transsion.payment.lib.f.b;
            Object object4 = ((f$a)((Object)linkedHashMap3)).a();
            LinkedHashMap linkedHashMap4 = skuPromotionItem != null && (linkedHashMap3 = skuPromotionItem.getSku()) != null && (linkedHashMap3 = ((SkuPromotionSku)((Object)linkedHashMap3)).getSkuId()) != null ? linkedHashMap3 : linkedHashMap2;
            if (skuPromotionItem != null && (linkedHashMap2 = skuPromotionItem.getSku()) != null) {
                object = ((SkuPromotionSku)((Object)linkedHashMap2)).getDiscountPrice();
            }
            Double d9 = object;
            linkedHashMap2 = i$a;
            object = skuPromotionItem;
            linkedHashMap3 = string5;
            object3 = string2;
            i$a = new i$a(skuPromotionItem, string5, string2, function0, context, function02);
            object = linkedHashMap2;
            linkedHashMap3 = string2;
            object3 = skuPromotionItem;
            linkedHashMap2 = new LinkedHashMap(string2, skuPromotionItem, string4, string5, string3);
            linkedHashMap3 = object4;
            object3 = linkedHashMap;
            linkedHashMap = object2;
            object2 = i$a;
            object4 = linkedHashMap2;
            ((com.transsion.payment.lib.f)((Object)linkedHashMap3)).e((AppCompatActivity)object3, (String)((Object)linkedHashMap4), d9, null, false, linkedHashMap, i$a, (Function1)((Object)linkedHashMap2));
        }
    }
}

