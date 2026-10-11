/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.strategy;

import android.app.Activity;
import android.app.Application;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.b0;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.h;
import com.android.billingclient.api.m;
import com.android.billingclient.api.m$b;
import com.android.billingclient.api.m$b$a;
import com.android.billingclient.api.n;
import com.android.billingclient.api.r;
import com.android.billingclient.api.r$d;
import com.android.billingclient.api.v;
import com.android.billingclient.api.w;
import com.android.billingclient.api.w$a;
import com.android.billingclient.api.w$b;
import com.android.billingclient.api.x;
import com.android.billingclient.api.x$a;
import com.blankj.utilcode.util.Utils;
import com.transsion.payment.lib.PayUtils;
import com.transsion.payment.lib.PaymentService;
import com.transsion.payment.lib.b$a;
import com.transsion.payment.lib.bean.CreateOrderReq;
import com.transsion.payment.lib.strategy.GoogleStrategy$fetchSkuList$1;
import com.transsion.payment.lib.strategy.GoogleStrategy$handlePurchase$1;
import com.transsion.payment.lib.strategy.GoogleStrategy$handlePurchase$2$1;
import com.transsion.payment.lib.strategy.GoogleStrategy$orderCheck$1$1;
import com.transsion.payment.lib.strategy.GoogleStrategy$purchasesUpdatedListener$1$1;
import com.transsion.payment.lib.strategy.GoogleStrategy$requestPay$1$2;
import com.transsion.payment.lib.strategy.GoogleStrategy$retryCheck$1;
import com.transsion.payment.lib.strategy.GoogleStrategy$startConnectPlatform$1;
import com.transsion.payment.lib.strategy.a;
import com.transsion.payment.lib.strategy.b;
import com.transsion.payment.lib.strategy.c;
import com.transsion.payment.lib.strategy.d;
import com.transsion.payment.lib.strategy.e;
import com.transsion.payment.lib.strategy.f;
import com.transsion.payment.lib.strategy.g;
import com.transsion.payment.lib.strategy.g$a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u0;
import kotlinx.coroutines.y0;
import nh.l;
import nh.n$a;
import retrofit2.HttpException;
import retrofit2.j0;

public final class GoogleStrategy
implements g,
nh.n {
    private final b0 a;
    private final HashSet b;
    private final HashSet c;
    private final int d;
    private int e;
    private int f;
    private boolean g;
    private boolean h;
    private n0 i;
    private com.transsion.payment.lib.b j;
    private final v k;
    private final h l;
    private final Lazy m;
    private long n;

    public GoogleStrategy() {
        HashSet<HashSet<Integer>> hashSet;
        Object object = new b0();
        this.a = object;
        object = new HashSet();
        this.b = object;
        this.c = hashSet = new HashSet<HashSet<Integer>>();
        nh.l.g.a().F(this);
        int n8 = 3;
        Integer n9 = n8;
        ((HashSet)object).add(n9);
        n9 = 5;
        ((HashSet)object).add(n9);
        n9 = -2;
        ((HashSet)object).add(n9);
        n9 = 7;
        ((HashSet)object).add(n9);
        object = 4;
        hashSet.add((HashSet<Integer>)object);
        object = -3;
        hashSet.add((HashSet<Integer>)object);
        object = 6;
        hashSet.add((HashSet<Integer>)object);
        object = -1;
        hashSet.add((HashSet<Integer>)object);
        object = 2;
        hashSet.add((HashSet<Integer>)object);
        object = 12;
        hashSet.add((HashSet<Integer>)object);
        this.d = n8;
        this.f = 2000;
        this.i = object = o0.a(y0.b());
        this.k = object = new a(this);
        object = com.android.billingclient.api.h.c(Utils.a()).c((v)object).b().a();
        Intrinsics.g(object, "build(...)");
        this.l = object;
        object = new b();
        this.m = object = LazyKt.b((Function0)object);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object B(Purchase var1_1, Continuation var2_2) {
        block33: {
            block30: {
                block29: {
                    block31: {
                        var3_3 = this;
                        var4_4 = var2_2;
                        var5_7 = var2_2 instanceof GoogleStrategy$handlePurchase$1;
                        if (var5_7 == 0) ** GOTO lbl-1000
                        var6_8 = var2_2;
                        var6_8 = (GoogleStrategy$handlePurchase$1)var2_2;
                        var7_9 = var6_8.label;
                        var8_10 = -1 << -1;
                        var9_11 = var7_9 & var8_10;
                        if (var9_11 != 0) {
                            var6_8.label = var7_9 -= var8_10;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var6_8 = new GoogleStrategy$handlePurchase$1(var3_3, (Continuation)var4_4);
                        }
                        var10_12 = var6_8;
                        var4_4 = var6_8.result;
                        var11_13 = IntrinsicsKt.f();
                        var5_7 = var6_8.label;
                        var12_14 = "";
                        var13_15 = -30;
                        var14_16 = 1;
                        var15_17 = null;
                        if (var5_7 != 0) {
                            if (var5_7 != var14_16) {
                                var4_4 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var4_4;
                            }
                            var6_8 = (String)var6_8.L$0;
                            ResultKt.b(var4_4);
                            var16_18 = null;
                            break block29;
                        }
                        ResultKt.b(var4_4);
                        try {
                            var4_4 = Result.Companion;
                            if (var1_1 == null) ** GOTO lbl43
                            var18_22 = var4_4 = var1_1.g();
                            ** GOTO lbl45
                        }
                        catch (Throwable var4_5) {
                            var16_19 = null;
                            break block30;
                        }
                        catch (Exception v0) {
                            block32: {
                                var4_4 = var6_8;
                                break block32;
lbl43:
                                // 1 sources

                                var9_11 = 0;
                                var18_22 = null;
lbl45:
                                // 2 sources

                                if (var1_1 != null && (var4_4 = var1_1.d()) != null) {
                                    var4_4 = var4_4.get(0);
                                    var19_23 = var4_4 = (String)var4_4;
                                } else {
                                    var8_10 = 0;
                                    var19_23 = null;
                                }
                                var4_4 = var1_1 != null && (var4_4 = var1_1.a()) != null ? var4_4.a() : null;
                                var16_20 = var1_1 != null ? (var6_8 = var1_1.b()) : null;
                                var5_7 = (int)TextUtils.isEmpty((CharSequence)var18_22);
                                if (var5_7 != 0 || (var5_7 = (int)TextUtils.isEmpty((CharSequence)var19_23)) != 0 || (var5_7 = (int)TextUtils.isEmpty((CharSequence)var4_4)) != 0 || var1_1 == null || (var5_7 = var1_1.e()) != var14_16) ** GOTO lbl105
                                var6_8 = com.transsion.payment.lib.d.a;
                                var17_21 = new StringBuilder();
                                var20_24 = "handlePurchase \u652f\u4ed8\u7ed3\u679c orderId:";
                                var17_21.append((String)var20_24);
                                var17_21.append((String)var4_4);
                                var20_24 = " purchaseToken ";
                                var17_21.append((String)var20_24);
                                var17_21.append((String)var18_22);
                                var20_24 = " productId ";
                                var17_21.append((String)var20_24);
                                var17_21.append((String)var19_23);
                                var20_24 = " gpOrderId ";
                                var17_21.append((String)var20_24);
                                var17_21.append((String)var16_20);
                                var17_21 = var17_21.toString();
                                var6_8.a((String)var17_21);
                                try {
                                    var21_25 = PayUtils.a;
                                    var6_8 = var22_26;
                                    var17_21 = this;
                                    var20_24 = var4_4;
                                    var22_26 = new GoogleStrategy$handlePurchase$2$1(this, (String)var19_23, (String)var18_22, (String)var4_4, (String)var16_20, null);
                                    var10_12.L$0 = var4_4;
                                    var10_12.label = var14_16;
                                    var23_27 = 0L;
                                    var8_10 = 0;
                                    var9_11 = 3;
                                    var20_24 = null;
                                    var25_28 = var21_25;
                                    var16_20 = null;
                                    var5_7 = 0;
                                    var6_8 = null;
                                    var17_21 = var12_14;
                                    var12_14 = var22_26;
                                    var19_23 = var11_13;
                                    var22_26 = null;
                                }
                                catch (Exception v1) {}
                                var4_4 = PayUtils.b((PayUtils)var21_25, var23_27, 0, (Function1)var12_14, var10_12, var9_11, null);
                                if (var4_4 == var11_13) {
                                    return var11_13;
                                }
                                break block29;
lbl105:
                                // 1 sources

                                var16_20 = null;
                                var5_7 = 0;
                                var6_8 = null;
                                var17_21 = var12_14;
                                var19_23 = com.transsion.payment.lib.d.a;
                                var18_22 = "handlePurchase \u5931\u8d25";
                                var19_23.b((String)var18_22);
                                var19_23 = var3_3.j;
                                if (var19_23 != null) {
                                    if (var1_1 != null) {
                                        var9_11 = var1_1.e();
                                        var15_17 = Boxing.d(var9_11);
                                    } else {
                                        var15_17 = null;
                                    }
                                    var19_23.a(var15_17, (String)var17_21, false, (String)var4_4);
                                }
                                var3_3.j = null;
                                break block29;
                            }
                            var16_20 = null;
                            var5_7 = 0;
                            var6_8 = null;
                            var17_21 = var12_14;
                            break block31;
                        }
                        catch (Throwable var4_6) {
                            break block30;
                        }
                        catch (Exception v2) {}
                    }
                    var19_23 = var3_3.j;
                    if (var19_23 != null) {
                        var19_23.b(false);
                    }
                    if ((var19_23 = var3_3.j) != null) {
                        var18_22 = Boxing.d(var13_15);
                        var19_23.a((Integer)var18_22, (String)var17_21, false, (String)var4_4);
                    }
                    var3_3.j = null;
                    var4_4 = com.transsion.payment.lib.d.a;
                    var6_8 = "handlePurchase \u53d1\u8d27\u8fdb\u884c\u4e2ding";
                    var4_4.b((String)var6_8);
                }
                var4_4 = Unit.a;
                var4_4 = Result.constructor-impl(var4_4);
                break block33;
            }
            var6_8 = Result.Companion;
            var4_4 = Result.constructor-impl(ResultKt.a((Throwable)var4_4));
        }
        var4_4 = Result.exceptionOrNull-impl(var4_4);
        if (var4_4 == null) {
            return Unit.a;
        }
        var5_7 = var4_4 instanceof HttpException;
        if (var5_7 != 0) {
            var25_28 = var3_3.j;
            if (var25_28 != null) {
                var6_8 = var4_4;
                var6_8 = (HttpException)var4_4;
                var17_21 = var6_8.response();
                if (var17_21 != null) {
                    var7_9 = var17_21.b();
                    var15_17 = Boxing.d(var7_9);
                } else {
                    var15_17 = null;
                }
                var6_8 = var6_8.response();
                var21_25 = var6_8 != null ? (var6_8 = var6_8.f()) : null;
                var26_29 = 8;
                var11_13 = null;
                var12_14 = null;
                b$a.a((com.transsion.payment.lib.b)var25_28, var15_17, (String)var21_25, false, null, var26_29, null);
            }
        } else {
            var6_8 = var3_3.j;
            if (var6_8 != null) {
                var27_30 = Boxing.d(var13_15);
                var28_31 = var4_4.getMessage();
                var29_32 = 8;
                var22_26 = var6_8;
                b$a.a((com.transsion.payment.lib.b)var6_8, var27_30, var28_31, false, null, var29_32, null);
            }
        }
        var6_8 = com.transsion.payment.lib.d.a;
        var17_21 = new StringBuilder();
        var19_23 = "throwable ";
        var17_21.append((String)var19_23);
        var17_21.append(var4_4);
        var4_4 = var17_21.toString();
        var6_8.b((String)var4_4);
        var3_3.j = null;
        return Unit.a;
    }

    private static final void D(GoogleStrategy googleStrategy, n n8, List list2) {
        Intrinsics.h(n8, "billingResult");
        Intrinsics.h(list2, "purchaseList");
        n0 n02 = googleStrategy.i;
        GoogleStrategy$orderCheck$1$1 googleStrategy$orderCheck$1$1 = new GoogleStrategy$orderCheck$1$1(list2, googleStrategy, null);
        kotlinx.coroutines.i.d(n02, null, null, googleStrategy$orderCheck$1$1, 3, null);
    }

    private static final PaymentService E() {
        PaymentService paymentService = new PaymentService();
        return paymentService;
    }

    private static final void F(GoogleStrategy googleStrategy, n n8, List list2) {
        Object object;
        int n9;
        GoogleStrategy googleStrategy2 = googleStrategy;
        Object object2 = list2;
        Intrinsics.h(n8, "billingResult");
        Object object3 = com.transsion.payment.lib.d.a;
        int n10 = n8.b();
        if (list2 != null) {
            n9 = list2.size();
            object = n9;
        } else {
            n9 = 0;
            object = null;
        }
        Object object4 = new StringBuilder();
        Object object5 = "PurchasesUpdatedListener responseCode:";
        ((StringBuilder)object4).append((String)object5);
        ((StringBuilder)object4).append(n10);
        ((StringBuilder)object4).append(" ");
        ((StringBuilder)object4).append(object);
        CharSequence charSequence = ((StringBuilder)object4).toString();
        ((com.transsion.payment.lib.d)object3).a((String)charSequence);
        charSequence = new StringBuilder();
        object = "purchases: ";
        ((StringBuilder)charSequence).append((String)object);
        ((StringBuilder)charSequence).append(object2);
        charSequence = ((StringBuilder)charSequence).toString();
        ((com.transsion.payment.lib.d)object3).a((String)charSequence);
        n10 = n8.b();
        n9 = 1;
        if (n10 == 0 && object2 != null) {
            googleStrategy2.e = 0;
            object3 = googleStrategy2.j;
            if (object3 != null) {
                object3.b(n9 != 0);
            }
            object3 = y0.b();
            object = o0.a((CoroutineContext)object3);
            GoogleStrategy$purchasesUpdatedListener$1$1 googleStrategy$purchasesUpdatedListener$1$1 = new GoogleStrategy$purchasesUpdatedListener$1$1((List)object2, googleStrategy2, null);
            int n11 = 3;
            object4 = null;
            object5 = null;
            kotlinx.coroutines.i.d((n0)object, null, null, googleStrategy$purchasesUpdatedListener$1$1, n11, null);
        } else {
            int n12 = n8.b();
            if (n12 == n9) {
                object2 = "PurchasesUpdatedListener USER_CANCELED";
                ((com.transsion.payment.lib.d)object3).a((String)object2);
                object4 = googleStrategy2.j;
                if (object4 != null) {
                    object5 = n9;
                    int n13 = 8;
                    String string2 = "User Cancelled";
                    boolean bl = false;
                    b$a.a((com.transsion.payment.lib.b)object4, (Integer)object5, string2, false, null, n13, null);
                }
                googleStrategy2.j = null;
            } else {
                com.transsion.payment.lib.b b9 = googleStrategy2.j;
                if (b9 != null) {
                    n12 = n8.b();
                    Integer n14 = n12;
                    String string3 = n8.a();
                    int n15 = 8;
                    b$a.a(b9, n14, string3, false, null, n15, null);
                }
                googleStrategy2.j = null;
            }
        }
    }

    private final void G(Activity activity, String object, String string2, boolean bl, com.transsion.payment.lib.b b9) {
        f f9;
        Object object2 = bl ? "subs" : "inapp";
        object = w$b.a().b((String)object).c((String)object2).a();
        object2 = "build(...)";
        Intrinsics.g(object, (String)object2);
        Object object3 = w.a();
        Object[] objectArray = new w$b[]{object};
        object = CollectionsKt.q(objectArray);
        object = ((w$a)object3).b((List)object).a();
        Intrinsics.g(object, (String)object2);
        object2 = this.l;
        object3 = f9;
        f9 = new f(bl, string2, this, b9, activity);
        ((h)object2).d((w)object, f9);
    }

    /*
     * WARNING - void declaration
     */
    private static final void H(boolean bl, String object, GoogleStrategy object2, com.transsion.payment.lib.b object3, Activity activity, n arrayList, List object4) {
        CharSequence charSequence;
        String string2;
        Object object5;
        Object object6;
        ArrayList<Object> arrayList2;
        Intrinsics.h(arrayList2, "billingResult");
        Intrinsics.h(object6, "productDetailsList");
        com.transsion.payment.lib.d d9 = com.transsion.payment.lib.d.a;
        int n8 = ((n)((Object)arrayList2)).b();
        int n9 = object6.size();
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "queryProductDetailsAsync resultCode: ";
        stringBuilder.append(string3);
        stringBuilder.append(n8);
        stringBuilder.append(" result size: ");
        stringBuilder.append(n9);
        Object object7 = stringBuilder.toString();
        d9.a((String)object7);
        n8 = object6.size();
        n9 = 0;
        String string4 = null;
        if (n8 > 0) {
            if ((object6 = (r)object6.get(0)) != null) {
                void var4_6;
                Object object72;
                arrayList2 = new ArrayList<Object>();
                object7 = new StringBuilder();
                ((StringBuilder)object7).append("productDetail is ");
                ((StringBuilder)object7).append(object6);
                object7 = ((StringBuilder)object7).toString();
                d9.a((String)object7);
                object7 = m$b.a().c((r)object6);
                string4 = "setProductDetails(...)";
                Intrinsics.g(object7, string4);
                if (bl) {
                    object72 = ((r)object6).d();
                    if (object72 == null || (object72 = (r$d)CollectionsKt.i0((List)object72)) == null || (object72 = ((r$d)object72).a()) == null) {
                        object72 = "";
                    }
                    ((m$b$a)object7).b((String)object72);
                }
                object72 = ((m$b$a)object7).a();
                object6 = "build(...)";
                Intrinsics.g(object72, (String)object6);
                arrayList2.add(object72);
                object72 = com.android.billingclient.api.m.a().c(arrayList2).b((String)object5).a();
                Intrinsics.g(object72, (String)object6);
                ((GoogleStrategy)((Object)charSequence)).j = string2;
                d9.a("Launch billing flow");
                object5 = ((GoogleStrategy)((Object)charSequence)).l;
                ((h)object5).b((Activity)var4_6, (m)object72);
            } else {
                d9.b("billingFlowParams productDetail null");
                int n10 = ((n)((Object)arrayList2)).b();
                Integer n11 = n10;
                charSequence = ((n)((Object)arrayList2)).a();
                string2.a(n11, (String)charSequence, false, (String)object5);
            }
        } else {
            Object object8 = ((n)((Object)arrayList2)).b();
            charSequence = ((n)((Object)arrayList2)).a();
            string2.a((Integer)object8, (String)charSequence, false, (String)object5);
            int n12 = ((n)((Object)arrayList2)).b();
            object5 = ((n)((Object)arrayList2)).a();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("queryProductDetailsAsync failed list: ");
            ((StringBuilder)charSequence).append(object6);
            string2 = ", code: ";
            ((StringBuilder)charSequence).append(string2);
            ((StringBuilder)charSequence).append(n12);
            ((StringBuilder)charSequence).append(", message: ");
            ((StringBuilder)charSequence).append((String)object5);
            object8 = ((StringBuilder)charSequence).toString();
            d9.b((String)object8);
        }
    }

    private static final Unit I(GoogleStrategy googleStrategy, AppCompatActivity appCompatActivity, CreateOrderReq createOrderReq, boolean bl, com.transsion.payment.lib.b b9, Function1 function1) {
        googleStrategy.b(appCompatActivity, createOrderReq, bl, b9, function1);
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    private final Object J(long var1_1, Function1 var3_2, Continuation var4_3) {
        block6: {
            block7: {
                block8: {
                    block9: {
                        var5_4 = var4_3 instanceof GoogleStrategy$retryCheck$1;
                        if (!var5_4) ** GOTO lbl-1000
                        var6_5 = var4_3;
                        var6_5 = (GoogleStrategy$retryCheck$1)var4_3;
                        var7_6 = var6_5.label;
                        var8_7 = -1 << -1;
                        var9_8 = var7_6 & var8_7;
                        if (var9_8 != 0) {
                            var6_5.label = var7_6 -= var8_7;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var6_5 = new GoogleStrategy$retryCheck$1(this, (Continuation)var4_3);
                        }
                        var4_3 = var6_5.result;
                        var10_9 = IntrinsicsKt.f();
                        var8_7 = var6_5.label;
                        var9_8 = 2;
                        var11_10 = 1;
                        if (var8_7 == 0) break block7;
                        if (var8_7 == var11_10) break block8;
                        if (var8_7 != var9_8) break block9;
                        var1_1 = var6_5.J$0;
                        var3_2 = (Function1)var6_5.L$0;
                        break block7;
                    }
                    var12_11 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var12_11;
                }
                var1_1 = var6_5.J$0;
                var3_2 = (Function1)var6_5.L$0;
                ResultKt.b(var4_3);
                ** GOTO lbl49
            }
            ResultKt.b(var4_3);
            do {
                var13_12 = this.e;
                this.e = var8_7 = var13_12 + 1;
                var8_7 = this.d;
                if (var13_12 < var8_7 && (var13_12 = (int)this.h) == 0) {
                    var14_13 = 0L;
                    cfr_temp_0 = var1_1 - var14_13;
                    var13_12 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                    if (var13_12 > 0) {
                        var6_5.L$0 = var3_2;
                        var6_5.J$0 = var1_1;
                        var6_5.label = var11_10;
                        var4_3 = u0.a(var1_1, var6_5);
                        if (var4_3 == var10_9) {
                            return var10_9;
                        } else {
                            ** GOTO lbl49
                        }
                    } else {
                        ** GOTO lbl49
                    }
                }
                break block6;
lbl49:
                // 5 sources

                var6_5.L$0 = var3_2;
                var6_5.J$0 = var1_1;
                var6_5.label = var9_8;
            } while ((var4_3 = var3_2.invoke(var6_5)) != var10_9);
            return var10_9;
        }
        return Unit.a;
    }

    private final void K() {
        boolean bl;
        h h9 = this.l;
        if (h9 != null && !(bl = h9.a())) {
            c c9 = new c(this);
            int n8 = 3;
            g$a.b(this, null, null, c9, n8, null);
        }
    }

    private static final Unit L(GoogleStrategy googleStrategy) {
        boolean bl;
        boolean bl2;
        Object object = googleStrategy.a.f();
        if (object == null || (object = (List)googleStrategy.a.f()) != null && (bl2 = object.isEmpty()) == (bl = true)) {
            googleStrategy.w();
        }
        return Unit.a;
    }

    public static /* synthetic */ void c(GoogleStrategy googleStrategy, n n8, List list2) {
        GoogleStrategy.D(googleStrategy, n8, list2);
    }

    public static /* synthetic */ void d(boolean bl, String string2, GoogleStrategy googleStrategy, com.transsion.payment.lib.b b9, Activity activity, n n8, List list2) {
        GoogleStrategy.H(bl, string2, googleStrategy, b9, activity, n8, list2);
    }

    public static /* synthetic */ PaymentService e() {
        return GoogleStrategy.E();
    }

    public static /* synthetic */ void f(GoogleStrategy googleStrategy, n n8, List list2) {
        GoogleStrategy.F(googleStrategy, n8, list2);
    }

    public static /* synthetic */ Unit g(GoogleStrategy googleStrategy) {
        return GoogleStrategy.L(googleStrategy);
    }

    public static /* synthetic */ Unit h(GoogleStrategy googleStrategy, AppCompatActivity appCompatActivity, CreateOrderReq createOrderReq, boolean bl, com.transsion.payment.lib.b b9, Function1 function1) {
        return GoogleStrategy.I(googleStrategy, appCompatActivity, createOrderReq, bl, b9, function1);
    }

    public static final /* synthetic */ n0 i(GoogleStrategy googleStrategy) {
        return googleStrategy.i;
    }

    public static final /* synthetic */ int j(GoogleStrategy googleStrategy) {
        return googleStrategy.f;
    }

    public static final /* synthetic */ int k(GoogleStrategy googleStrategy) {
        return googleStrategy.d;
    }

    public static final /* synthetic */ com.transsion.payment.lib.b l(GoogleStrategy googleStrategy) {
        return googleStrategy.j;
    }

    public static final /* synthetic */ PaymentService m(GoogleStrategy googleStrategy) {
        return googleStrategy.z();
    }

    public static final /* synthetic */ b0 n(GoogleStrategy googleStrategy) {
        return googleStrategy.a;
    }

    public static final /* synthetic */ int o(GoogleStrategy googleStrategy) {
        return googleStrategy.e;
    }

    public static final /* synthetic */ Object p(GoogleStrategy googleStrategy, Purchase purchase, Continuation continuation) {
        return googleStrategy.B(purchase, continuation);
    }

    public static final /* synthetic */ void q(GoogleStrategy googleStrategy, Activity activity, String string2, String string3, boolean bl, com.transsion.payment.lib.b b9) {
        googleStrategy.G(activity, string2, string3, bl, b9);
    }

    public static final /* synthetic */ Object r(GoogleStrategy googleStrategy, long l8, Function1 function1, Continuation continuation) {
        return googleStrategy.J(l8, function1, continuation);
    }

    public static final /* synthetic */ void s(GoogleStrategy googleStrategy, boolean bl) {
        googleStrategy.h = bl;
    }

    public static final /* synthetic */ void t(GoogleStrategy googleStrategy, com.transsion.payment.lib.b b9) {
        googleStrategy.j = b9;
    }

    public static final /* synthetic */ void u(GoogleStrategy googleStrategy, boolean bl) {
        googleStrategy.g = bl;
    }

    public static final /* synthetic */ void v(GoogleStrategy googleStrategy, int n8) {
        googleStrategy.e = n8;
    }

    private final PaymentService z() {
        return (PaymentService)this.m.getValue();
    }

    public final long A() {
        return this.n;
    }

    public void C() {
        Object object = x.a().b("inapp");
        Intrinsics.g(object, "setProductType(...)");
        h h9 = this.l;
        object = ((x$a)object).a();
        e e9 = new e(this);
        h9.e((x)object, e9);
    }

    public void a(Boolean bl, com.transsion.payment.lib.b b9, Function0 function0) {
        long l8;
        boolean bl2 = this.g;
        if (bl2) {
            return;
        }
        this.g = true;
        com.transsion.payment.lib.d.a.a("startBillingConnection start");
        this.n = l8 = SystemClock.elapsedRealtime();
        h h9 = this.l;
        GoogleStrategy$startConnectPlatform$1 googleStrategy$startConnectPlatform$1 = new GoogleStrategy$startConnectPlatform$1(this, function0, bl, b9);
        h9.f(googleStrategy$startConnectPlatform$1);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(AppCompatActivity object, CreateOrderReq object2, boolean n8, com.transsion.payment.lib.b b9, Function1 function1) {
        int n9;
        int n10;
        Object object3;
        Object object4;
        Object object5;
        block9: {
            Throwable throwable2;
            block8: {
                GoogleStrategy$requestPay$1$2 googleStrategy$requestPay$1$2;
                Intrinsics.h(object, "activity");
                Intrinsics.h(object2, "createOrderReq");
                Intrinsics.h(b9, "payCallback");
                object5 = com.transsion.payment.lib.d.a;
                object4 = this.x();
                object3 = new StringBuilder();
                ((StringBuilder)object3).append((String)object4);
                ((StringBuilder)object3).append(" --> requestPay() --> \u8bf7\u6c42\u63a5\u53e3\u521b\u5efa\u8ba2\u5355....");
                object4 = ((StringBuilder)object3).toString();
                ((com.transsion.payment.lib.d)object5).a((String)object4);
                boolean bl = true;
                b9.b(bl);
                try {
                    object5 = Result.Companion;
                    object5 = this.l;
                    bl = ((h)object5).a();
                    if (!bl) {
                        d d9;
                        object5 = Boolean.FALSE;
                        object4 = d9;
                        object3 = this;
                        int n11 = n8;
                        d9 = new d(this, (AppCompatActivity)object, (CreateOrderReq)object2, n8 != 0, b9, function1);
                        this.a((Boolean)object5, b9, d9);
                        return;
                    }
                }
                catch (Throwable throwable2) {
                    break block8;
                }
                object5 = this.i;
                Object var10_12 = null;
                object4 = googleStrategy$requestPay$1$2;
                object3 = this;
                n10 = n8;
                googleStrategy$requestPay$1$2 = new GoogleStrategy$requestPay$1$2(this, (CreateOrderReq)object2, (AppCompatActivity)object, n8 != 0, b9, function1, null);
                n9 = 3;
                n10 = 0;
                object4 = null;
                object3 = null;
                object = kotlinx.coroutines.i.d((n0)object5, null, null, googleStrategy$requestPay$1$2, n9, null);
                object = Result.constructor-impl(object);
                break block9;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object == null) {
            return;
        }
        int n12 = object instanceof HttpException;
        if (n12 == 0) {
            n12 = -10;
            object4 = n12;
            object3 = ((Throwable)object).getMessage();
            n10 = 8;
            n9 = 0;
            object5 = b9;
            b$a.a(b9, (Integer)object4, (String)object3, false, null, n10, null);
            return;
        }
        object = (HttpException)object;
        object2 = ((HttpException)object).response();
        n8 = 0;
        String string2 = null;
        if (object2 != null) {
            n12 = ((j0)object2).b();
            object4 = object2 = Integer.valueOf(n12);
        } else {
            object4 = null;
        }
        object = ((HttpException)object).response();
        if (object != null) {
            string2 = ((j0)object).f();
        }
        object3 = string2;
        n10 = 8;
        n9 = 0;
        object5 = b9;
        b$a.a(b9, (Integer)object4, string2, false, null, n10, null);
    }

    public void init(Application application) {
        Intrinsics.h(application, "application");
        nh.l.g.a().F(this);
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        this.K();
    }

    public void onDisconnected() {
    }

    public void w() {
        n0 n02 = this.i;
        GoogleStrategy$fetchSkuList$1 googleStrategy$fetchSkuList$1 = new GoogleStrategy$fetchSkuList$1(this, null);
        kotlinx.coroutines.i.d(n02, null, null, googleStrategy$fetchSkuList$1, 3, null);
    }

    public String x() {
        return g$a.a(this);
    }

    public final HashSet y() {
        return this.c;
    }
}

