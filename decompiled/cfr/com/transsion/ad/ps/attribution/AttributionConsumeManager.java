/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.attribution;

import android.text.TextUtils;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.transsion.ad.db.pslink.AttributionPoint;
import com.transsion.ad.db.pslink.AttributionPoint$AttributionType;
import com.transsion.ad.ps.PSReportUtil;
import com.transsion.ad.ps.attribution.AttributionConsumeManager$consume$1;
import com.transsion.ad.ps.attribution.AttributionConsumeManager$doNetWork$1;
import com.transsion.ad.ps.attribution.AttributionConsumeManager$safeCall$1;
import com.transsion.ad.ps.attribution.BaseAttributionProvider;
import hi.f;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import nh.m;
import ni.b;
import oi.a;
import okhttp3.Request;
import okhttp3.Request$Builder;

public final class AttributionConsumeManager
extends BaseAttributionProvider {
    public static final AttributionConsumeManager c;
    private static AtomicBoolean d;
    private static AttributionPoint e;

    static {
        Object object = new AttributionConsumeManager();
        c = object;
        d = object = new AtomicBoolean(false);
    }

    private AttributionConsumeManager() {
    }

    public static final /* synthetic */ Object k(AttributionConsumeManager attributionConsumeManager, Continuation continuation) {
        return attributionConsumeManager.o(continuation);
    }

    public static final /* synthetic */ void l(AttributionConsumeManager attributionConsumeManager) {
        attributionConsumeManager.p();
    }

    public static final /* synthetic */ Object m(AttributionConsumeManager attributionConsumeManager, Continuation continuation) {
        return attributionConsumeManager.q(continuation);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object o(Continuation var1_1) {
        block44: {
            block46: {
                block45: {
                    block42: {
                        block43: {
                            var2_2 = var1_1;
                            var3_3 = var1_1 instanceof AttributionConsumeManager$doNetWork$1;
                            if (!var3_3) ** GOTO lbl-1000
                            var4_4 /* !! */  = var1_1;
                            var4_4 /* !! */  = (AttributionConsumeManager$doNetWork$1)var1_1;
                            var5_5 = var4_4 /* !! */ .label;
                            var6_6 = -1 << -1;
                            var7_7 = var5_5 & var6_6;
                            if (var7_7 != 0) {
                                var4_4 /* !! */ .label = var5_5 -= var6_6;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var4_4 /* !! */  = new AttributionConsumeManager$doNetWork$1(this, (Continuation)var2_2);
                            }
                            var2_2 = var4_4 /* !! */ .result;
                            var8_8 = IntrinsicsKt.f();
                            var7_7 = var4_4 /* !! */ .label;
                            var9_9 = 3;
                            var10_10 = 2;
                            var11_11 = 1;
                            if (var7_7 == 0) break block42;
                            if (var7_7 == var11_11) break block43;
                            if (var7_7 != var10_10 && var7_7 != var9_9) {
                                var2_2 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var2_2;
                            }
                            ResultKt.b(var2_2);
                            break block44;
                        }
                        ResultKt.b(var2_2);
                        break block45;
                    }
                    ResultKt.b(var2_2);
                    var2_2 = f.a;
                    var7_7 = (int)var2_2.b();
                    var12_12 = " --> url = ";
                    var13_13 = " --> psId = ";
                    var14_14 = " --> id = ";
                    if (var7_7 != 0) {
                        var15_15 = a.a;
                        var16_16 = this.e();
                        var17_17 = AttributionConsumeManager.e;
                        if (var17_17 != null) {
                            var17_17 = var17_17.getType();
                        } else {
                            var18_18 = 0;
                            var17_17 = null;
                        }
                        var19_19 = AttributionConsumeManager.e;
                        if (var19_19 != null) {
                            var20_20 = var19_19.getId();
                            var19_19 = Boxing.d(var20_20);
                        } else {
                            var20_20 = 0;
                            var19_19 = null;
                        }
                        var21_21 = AttributionConsumeManager.e;
                        if (var21_21 != null) {
                            var22_22 = var21_21.getFailCount();
                            var21_21 = Boxing.d(var22_22);
                        } else {
                            var22_22 = 0;
                            var21_21 = null;
                        }
                        var23_23 = AttributionConsumeManager.e;
                        if (var23_23 != null) {
                            var24_24 = var23_23 = var23_23.getPsId();
                        } else {
                            var25_25 = 0;
                            var24_24 = null;
                        }
                        var23_23 = AttributionConsumeManager.e;
                        if (var23_23 != null) {
                            var26_26 /* !! */  = var23_23 = var23_23.getReportUrl();
                        } else {
                            var9_9 = 0;
                            var26_26 /* !! */  = null;
                        }
                        var27_27 = new StringBuilder();
                        var27_27.append((String)var16_16);
                        var27_27.append(" --> consume() --> \u5f00\u59cb\u5f52\u56e0 --> type = ");
                        var27_27.append(var17_17);
                        var27_27.append(var14_14);
                        var27_27.append(var19_19);
                        var16_16 = " --> failCount = ";
                        var27_27.append((String)var16_16);
                        var27_27.append(var21_21);
                        var27_27.append(var13_13);
                        var27_27.append((String)var24_24);
                        var27_27.append((String)var12_12);
                        var27_27.append((String)var26_26 /* !! */ );
                        var17_17 = var27_27.toString();
                        var28_28 = 6;
                        var20_20 = 0;
                        var19_19 = null;
                        var22_22 = 0;
                        var21_21 = null;
                        a.k((a)var15_15, (String)var17_17, 0, false, var28_28, null);
                    }
                    var16_16 = new Request$Builder();
                    var26_26 /* !! */  = AttributionConsumeManager.e;
                    if (var26_26 /* !! */  == null || (var26_26 /* !! */  = var26_26 /* !! */ .getReportUrl()) == null) {
                        var26_26 /* !! */  = "";
                    }
                    var16_16 = var16_16.url((String)var26_26 /* !! */ ).build();
                    var26_26 /* !! */  = ni.b.a.d();
                    var16_16 = FirebasePerfOkHttpClient.execute(var26_26 /* !! */ .newCall((Request)var16_16));
                    var9_9 = (int)var16_16.isSuccessful();
                    var27_27 = " --> response = ";
                    if (var9_9 != 0) {
                        var29_29 = var2_2.b();
                        if (var29_29) {
                            var15_15 = a.a;
                            var2_2 = this.e();
                            var26_26 /* !! */  = AttributionConsumeManager.e;
                            if (var26_26 /* !! */  != null) {
                                var26_26 /* !! */  = var26_26 /* !! */ .getType();
                            } else {
                                var9_9 = 0;
                                var26_26 /* !! */  = null;
                            }
                            var24_24 = AttributionConsumeManager.e;
                            if (var24_24 != null) {
                                var25_25 = var24_24.getId();
                                var24_24 = Boxing.d(var25_25);
                            } else {
                                var25_25 = 0;
                                var24_24 = null;
                            }
                            var17_17 = AttributionConsumeManager.e;
                            if (var17_17 != null) {
                                var17_17 = var17_17.getPsId();
                            } else {
                                var18_18 = 0;
                                var17_17 = null;
                            }
                            var19_19 = AttributionConsumeManager.e;
                            if (var19_19 != null) {
                                var19_19 = var19_19.getReportUrl();
                            } else {
                                var20_20 = 0;
                                var19_19 = null;
                            }
                            var16_16 = var16_16.message();
                            var21_21 = new StringBuilder();
                            var21_21.append((String)var2_2);
                            var2_2 = " --> consume() --> \u5f52\u56e0\u6210\u529f --> type = ";
                            var21_21.append((String)var2_2);
                            var21_21.append(var26_26 /* !! */ );
                            var21_21.append(var14_14);
                            var21_21.append(var24_24);
                            var21_21.append(var13_13);
                            var21_21.append((String)var17_17);
                            var21_21.append((String)var12_12);
                            var21_21.append((String)var19_19);
                            var21_21.append((String)var27_27);
                            var21_21.append((String)var16_16);
                            var17_17 = var21_21.toString();
                            var28_28 = 6;
                            var20_20 = 0;
                            var19_19 = null;
                            var22_22 = 0;
                            var21_21 = null;
                            a.k((a)var15_15, (String)var17_17, 0, false, var28_28, null);
                        }
                        if ((var2_2 = AttributionConsumeManager.e) != null) {
                            var16_16 = AttributionConsumeManager.c;
                            var4_4 /* !! */ .label = var11_11;
                            if ((var2_2 = var16_16.c((AttributionPoint)var2_2, (Continuation)var4_4 /* !! */ )) == var8_8) {
                                return var8_8;
                            } else {
                                ** GOTO lbl179
                            }
                        } else {
                            ** GOTO lbl179
                        }
                    }
                    break block46;
                }
                var2_2 = PSReportUtil.a;
                var4_4 /* !! */  = AttributionConsumeManager.e;
                if (var4_4 /* !! */  != null) {
                    var4_4 /* !! */  = var4_4 /* !! */ .getType();
                } else {
                    var3_3 = false;
                    var4_4 /* !! */  = null;
                }
                var8_8 = AttributionConsumeManager.e;
                if (var8_8 != null) {
                    var24_24 = var8_8.getPsId();
                } else {
                    var25_25 = 0;
                    var24_24 = null;
                }
                var2_2.a((AttributionPoint$AttributionType)var4_4 /* !! */ , (String)var24_24);
                break block44;
            }
            var12_12 = a.a;
            var2_2 = this.e();
            var26_26 /* !! */  = AttributionConsumeManager.e;
            if (var26_26 /* !! */  != null) {
                var26_26 /* !! */  = var26_26 /* !! */ .getType();
            } else {
                var9_9 = 0;
                var26_26 /* !! */  = null;
            }
            var24_24 = AttributionConsumeManager.e;
            if (var24_24 != null) {
                var25_25 = var24_24.getId();
                var24_24 = Boxing.d(var25_25);
            } else {
                var25_25 = 0;
                var24_24 = null;
            }
            var15_15 = AttributionConsumeManager.e;
            var15_15 = var15_15 != null ? var15_15.getPsId() : null;
            var17_17 = AttributionConsumeManager.e;
            if (var17_17 != null) {
                var17_17 = var17_17.getReportUrl();
            } else {
                var18_18 = 0;
                var17_17 = null;
            }
            var16_16 = var16_16.message();
            var19_19 = new StringBuilder();
            var19_19.append((String)var2_2);
            var19_19.append(" --> consume() --> \u5f52\u56e0\u5931\u8d25 --> type = ");
            var19_19.append(var26_26 /* !! */ );
            var19_19.append(var14_14);
            var19_19.append(var24_24);
            var19_19.append(var13_13);
            var19_19.append((String)var15_15);
            var19_19.append("--> url = ");
            var19_19.append((String)var17_17);
            var19_19.append((String)var27_27);
            var19_19.append((String)var16_16);
            var13_13 = var19_19.toString();
            var18_18 = 6;
            var20_20 = 0;
            var19_19 = null;
            var14_14 = null;
            var15_15 = null;
            a.k((a)var12_12, var13_13, 0, false, var18_18, null);
            var2_2 = AttributionConsumeManager.e;
            if (var2_2 != null) {
                var7_7 = var2_2.getFailCount() + var11_11;
                var2_2.setFailCount(var7_7);
                var7_7 = var2_2.getFailCount();
                var9_9 = 5;
                if (var7_7 >= var9_9) {
                    var16_16 = AttributionConsumeManager.c;
                    var4_4 /* !! */ .label = var9_9 = 2;
                    if ((var2_2 = var16_16.c((AttributionPoint)var2_2, (Continuation)var4_4 /* !! */ )) == var8_8) {
                        return var8_8;
                    }
                } else {
                    var16_16 = AttributionConsumeManager.c;
                    var4_4 /* !! */ .label = var9_9 = 3;
                    if ((var2_2 = var16_16.j((AttributionPoint)var2_2, (Continuation)var4_4 /* !! */ )) == var8_8) {
                        return var8_8;
                    }
                }
            }
        }
        this.p();
        return Unit.a;
    }

    private final void p() {
        d.set(false);
        this.n();
    }

    /*
     * Unable to fully structure code
     */
    private final Object q(Continuation var1_1) {
        block16: {
            block19: {
                block17: {
                    block18: {
                        block12: {
                            block13: {
                                block14: {
                                    block15: {
                                        var2_2 = var1_1 instanceof AttributionConsumeManager$safeCall$1;
                                        if (!var2_2) ** GOTO lbl-1000
                                        var3_3 = var1_1;
                                        var3_3 = (AttributionConsumeManager$safeCall$1)var1_1;
                                        var4_4 = var3_3.label;
                                        var5_5 = -1 << -1;
                                        var6_6 = var4_4 & var5_5;
                                        if (var6_6 != 0) {
                                            var3_3.label = var4_4 -= var5_5;
                                        } else lbl-1000:
                                        // 2 sources

                                        {
                                            var3_3 = new AttributionConsumeManager$safeCall$1(this, (Continuation)var1_1);
                                        }
                                        var1_1 = var3_3.result;
                                        var7_7 = IntrinsicsKt.f();
                                        var5_5 = var3_3.label;
                                        var6_6 = 0;
                                        var8_8 = 3;
                                        var9_9 = 2;
                                        var10_10 = 1;
                                        if (var5_5 == 0) break block12;
                                        if (var5_5 == var10_10) break block13;
                                        if (var5_5 == var9_9) break block14;
                                        if (var5_5 != var8_8) break block15;
                                        ResultKt.b(var1_1);
                                        break block16;
                                    }
                                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw var1_1;
                                }
                                ResultKt.b(var1_1);
                                break block17;
                            }
                            ResultKt.b(var1_1);
                            break block18;
                        }
                        ResultKt.b(var1_1);
                        var1_1 = m.a;
                        var11_11 = var1_1.e();
                        if (!var11_11) {
                            return Unit.a;
                        }
                        var1_1 = AttributionConsumeManager.d;
                        var11_11 = var1_1.compareAndSet(false, (boolean)var10_10);
                        if (!var11_11) {
                            return Unit.a;
                        }
                        var3_3.label = var10_10;
                        var1_1 = this.d(var3_3);
                        if (var1_1 == var7_7) {
                            return var7_7;
                        }
                    }
                    AttributionConsumeManager.e = var1_1 = (AttributionPoint)var1_1;
                    if (var1_1 == null) {
                        AttributionConsumeManager.d.set(false);
                        return Unit.a;
                    }
                    if (var1_1 != null) {
                        var1_1 = var1_1.getReportUrl();
                    } else {
                        var11_11 = false;
                        var1_1 = null;
                    }
                    var11_11 = TextUtils.isEmpty((CharSequence)var1_1);
                    if (var11_11) {
                        var1_1 = AttributionConsumeManager.e;
                        if (var1_1 != null) {
                            var12_12 = AttributionConsumeManager.c;
                            var3_3.label = var9_9;
                            if ((var1_1 = var12_12.c((AttributionPoint)var1_1, var3_3)) == var7_7) {
                                return var7_7;
                            } else {
                                ** GOTO lbl67
                            }
                        } else {
                            ** GOTO lbl67
                        }
                    }
                    break block19;
                }
                this.p();
                return Unit.a;
            }
            var3_3.label = var8_8;
            var1_1 = this.o(var3_3);
            if (var1_1 == var7_7) {
                return var7_7;
            }
        }
        return Unit.a;
    }

    public final void n() {
        n0 n02 = o0.a(y0.b());
        AttributionConsumeManager$consume$1 attributionConsumeManager$consume$1 = new AttributionConsumeManager$consume$1(null);
        i.d(n02, null, null, attributionConsumeManager$consume$1, 3, null);
    }
}

