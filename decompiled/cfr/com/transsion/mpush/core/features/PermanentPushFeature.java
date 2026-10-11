/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.features;

import android.content.Context;
import com.transsion.mpush.api.IPushFeature;
import com.transsion.mpush.api.IPushFeature$DefaultImpls;
import com.transsion.mpush.api.PermanentPushMessage;
import com.transsion.mpush.core.config.PermanentConfig;
import com.transsion.mpush.core.db.PushDatabase;
import com.transsion.mpush.core.db.PushDatabase$b;
import com.transsion.mpush.core.features.PermanentPushFeature$checkRequest$1;
import com.transsion.mpush.core.features.PermanentPushFeature$consumeMessage$1;
import com.transsion.mpush.core.features.PermanentPushFeature$fetchPushData$1;
import com.transsion.mpush.core.features.PermanentPushFeature$init$1;
import com.transsion.mpush.core.features.PermanentPushFeature$onTrigger$1;
import com.transsion.mpush.core.net.PushNetworkApi;
import com.transsion.mpush.core.net.PushNetworkApi$DefaultImpls;
import com.transsion.mpush.core.net.SdkBaseDto;
import com.transsion.mpush.core.net.SdkPermanentMsgResp;
import com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer;
import com.transsion.mpush.core.renderer.v;
import com.transsion.mpush.core.utils.PushPreference;
import com.transsion.mpush.core.utils.b;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;
import kotlinx.coroutines.y0;
import lg.a$a;
import ln.a;
import zg.c;

public final class PermanentPushFeature
implements IPushFeature {
    private final String a;
    private Context b;
    private final n0 c;
    private v d;
    private final Lazy e;
    private CopyOnWriteArrayList f;
    private PermanentConfig g;
    private String h;
    private final int i;
    private t1 j;

    public PermanentPushFeature() {
        this.a = "PUSH_SHOW";
        CopyOnWriteArrayList copyOnWriteArrayList = l2.b(null, 1, null);
        i0 i02 = y0.b();
        copyOnWriteArrayList = o0.a(copyOnWriteArrayList.plus(i02));
        this.c = copyOnWriteArrayList;
        copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.d = copyOnWriteArrayList;
        copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList = LazyKt.b((Function0)((Object)copyOnWriteArrayList));
        this.e = copyOnWriteArrayList;
        this.f = copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.h = "1";
        this.i = 10;
    }

    public static /* synthetic */ PushNetworkApi a() {
        return PermanentPushFeature.m();
    }

    public static final /* synthetic */ Object b(PermanentPushFeature permanentPushFeature, Continuation continuation) {
        return permanentPushFeature.k(continuation);
    }

    public static final /* synthetic */ Context c(PermanentPushFeature permanentPushFeature) {
        return permanentPushFeature.b;
    }

    public static final /* synthetic */ int d(PermanentPushFeature permanentPushFeature) {
        return permanentPushFeature.i;
    }

    public static final /* synthetic */ CopyOnWriteArrayList e(PermanentPushFeature permanentPushFeature) {
        return permanentPushFeature.f;
    }

    public static final /* synthetic */ String f(PermanentPushFeature permanentPushFeature) {
        return permanentPushFeature.a;
    }

    public static final /* synthetic */ Object g(PermanentPushFeature permanentPushFeature, int n8, Continuation continuation) {
        return permanentPushFeature.n(n8, continuation);
    }

    public static final /* synthetic */ void h(PermanentPushFeature permanentPushFeature) {
        permanentPushFeature.o();
    }

    private final void i(PermanentConfig object) {
        int n8 = ((PermanentConfig)object).getInterval() * 60;
        long l8 = n8;
        long l9 = 1000L;
        l8 *= l9;
        object = PushPreference.a;
        Context context = this.b;
        if (context == null) {
            Intrinsics.z("context");
            context = null;
        }
        long l10 = ((PushPreference)object).d(context);
        long l11 = System.currentTimeMillis() - l10;
        long l12 = l11 - l8;
        n8 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (n8 >= 0) {
            object = this.j;
            if (object != null) {
                int n9 = 1;
                t1$a.b((t1)object, null, n9, null);
            }
            n0 n02 = this.c;
            PermanentPushFeature$checkRequest$1 permanentPushFeature$checkRequest$1 = new PermanentPushFeature$checkRequest$1(this, null);
            int n10 = 3;
            this.j = object = kotlinx.coroutines.i.d(n02, null, null, permanentPushFeature$checkRequest$1, n10, null);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object k(Continuation var1_1) {
        block30: {
            block31: {
                var2_2 = this;
                var3_3 = var1_1;
                var4_6 = var1_1 instanceof PermanentPushFeature$fetchPushData$1;
                if (var4_6 == 0) ** GOTO lbl-1000
                var5_7 = var1_1;
                var5_7 = (PermanentPushFeature$fetchPushData$1)var1_1;
                var6_8 = var5_7.label;
                var7_9 = -1 << -1;
                var8_10 = var6_8 & var7_9;
                if (var8_10 != 0) {
                    var5_7.label = var6_8 -= var7_9;
                } else lbl-1000:
                // 2 sources

                {
                    var5_7 = new PermanentPushFeature$fetchPushData$1(var2_2, (Continuation)var3_3);
                }
                var9_11 = var5_7;
                var3_3 = var5_7.result;
                var5_7 = IntrinsicsKt.f();
                var6_8 = var9_11.label;
                var10_12 = "1";
                var11_13 = 1;
                var12_14 = "context";
                var13_15 = null;
                if (var6_8 == 0) break block31;
                if (var6_8 != var11_13) {
                    var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var3_3;
                }
                var4_6 = var9_11.Z$0;
                try {
                    ResultKt.b(var3_3);
                    ** GOTO lbl-1000
                }
                catch (Exception var3_4) {
                    break block30;
                }
            }
            ResultKt.b(var3_3);
            var3_3 = PushPreference.a;
            var14_16 = var2_2.b;
            if (var14_16 == null) {
                Intrinsics.z(var12_14);
                var6_8 = 0;
                var14_16 = null;
            }
            var15_25 = var3_3.m((Context)var14_16);
            var14_16 = var2_2.h;
            if (var14_16 == null || (var6_8 = var14_16.length()) == 0 || var15_25 == 0) {
                var2_2.h = var10_12;
            }
            var3_3 = com.transsion.mpush.core.utils.b.a;
            var14_16 = var2_2.b;
            if (var14_16 == null) {
                Intrinsics.z(var12_14);
                var16_26 = null;
            } else {
                var16_26 = var14_16;
            }
            var14_16 = var2_2.g;
            if (var14_16 != null) {
                var14_16 = var14_16.getStartTime();
                var17_27 = var14_16;
            } else {
                var17_27 = null;
            }
            var18_28 = 32;
            var19_29 = 480;
            var20_30 = 60;
            var21_31 = var3_3;
            var14_16 = com.transsion.mpush.core.utils.b.c((b)var3_3, (Context)var16_26, (String)var17_27, var19_29, var20_30, 0, null, var18_28, null);
            var7_9 = (int)var14_16.e();
            if (var7_9 == 0) {
                var21_31 = lg.a.a;
                var5_7 = var2_2.a;
                var7_9 = var14_16.c();
                var22_18 = var3_3.f(var7_9);
                var8_10 = var14_16.a();
                var23_20 = var3_3.f(var8_10);
                var24_32 = var14_16.d();
                var25_22 = var14_16.b();
                var26_24 = var3_3.f(var25_22);
                var6_8 = var14_16.f();
                var3_3 = var3_3.u(var6_8);
                var14_16 = new StringBuilder();
                var14_16.append("\u3010\u5e38\u9a7b\u63a8\u9001\u3011\u672a\u5230\u8fbe\u8bf7\u6c42\u65f6\u95f4\uff0c\u8df3\u8fc7\u7f51\u7edc\u62c9\u53d6\uff0c\u5f53\u524d\uff1a");
                var14_16.append(var22_18);
                var14_16.append("\uff0c\u57fa\u51c6\u65f6\u95f4\uff1a");
                var14_16.append(var23_20);
                var14_16.append("\uff0c\u6563\u5217\u504f\u79fb\uff1a");
                var14_16.append(var24_32);
                var14_16.append("min\uff0c\u5b9e\u9645\u8bf7\u6c42\u65f6\u95f4\uff1a");
                var14_16.append(var26_24);
                var14_16.append("\uff0cseed\u6765\u6e90\uff1a");
                var14_16.append((String)var3_3);
                var17_27 = var14_16.toString();
                var16_26 = var5_7;
                a$a.f((a$a)var21_31, (String)var5_7, (String)var17_27, false, 4, null);
                return Unit.a;
            }
            var3_3 = var2_2.h;
            var15_25 = Intrinsics.c(var3_3, var10_12);
            var21_31 = lg.a.a;
            var14_16 = var2_2.a;
            var22_17 = var2_2.h;
            var23_19 = new StringBuilder();
            var27_35 = "\u3010\u5e38\u9a7b\u63a8\u9001\u3011\u5f00\u59cb\u7f51\u7edc\u62c9\u53d6\u6570\u636e\uff0c\u9875\u7801\uff1a";
            var23_19.append((String)var27_35);
            var23_19.append((String)var22_17);
            var22_17 = "\uff0c\u9996\u9875\u8bf7\u6c42\uff1a";
            var23_19.append((String)var22_17);
            var23_19.append((boolean)var15_25);
            var17_27 = var23_19.toString();
            var20_30 = 4;
            var19_29 = 0;
            var16_26 = var14_16;
            a$a.l((a$a)var21_31, (String)var14_16, (String)var17_27, false, var20_30, null);
            {
                var14_16 = this.l();
                var22_17 = ln.a.a;
                var22_17 = var22_17.i();
                var22_17 = var22_17.getApiPathPrefix();
                var27_35 = var2_2.h;
                var9_11.Z$0 = var15_25;
                var9_11.label = var11_13;
                var8_10 = 0;
                var23_19 = null;
                var25_21 = 0;
                var26_23 = null;
                var28_36 = 10;
                var29_37 /* !! */  = null;
                var14_16 = PushNetworkApi$DefaultImpls.getPermanentPushData$default((PushNetworkApi)var14_16, (String)var22_17, null, (String)var27_35, null, var9_11, var28_36, null);
                if (var14_16 == var5_7) {
                    return var5_7;
                }
                var4_6 = var15_25;
                var3_3 = var14_16;
            }
lbl-1000:
            // 2 sources

            {
                var3_3 = (SdkBaseDto)var3_3;
                var30_38 = lg.a.a;
                var22_17 = var2_2.a;
                var14_16 = var3_3.getCode();
                var23_19 = new StringBuilder();
                var27_35 = "\u3010\u5e38\u9a7b\u63a8\u9001\u3011\u7f51\u7edc\u8bf7\u6c42\u54cd\u5e94\uff0c\u54cd\u5e94\u7801\uff1a";
                var23_19.append((String)var27_35);
                var23_19.append((String)var14_16);
                var14_16 = var23_19.toString();
                var23_19 = new String[]{var14_16};
                var25_21 = 4;
                var31_39 = 0;
                var9_11 = null;
                var24_33 = false;
                var27_35 = null;
                var14_16 = var30_38;
                a$a.r(var30_38, (String)var22_17, (String[])var23_19, false, var25_21, null);
                var14_16 = var3_3.getCode();
                var22_17 = "0";
                var6_8 = (int)Intrinsics.c(var14_16, var22_17);
                if (var6_8 == 0) {
                    var22_17 = var2_2.a;
                    var3_3 = var3_3.getCode();
                    var5_7 = new StringBuilder();
                    var14_16 = "\u3010\u5e38\u9a7b\u63a8\u9001\u3011\u7f51\u7edc\u62c9\u53d6\u5931\u8d25\uff0c\u54cd\u5e94\u7801\uff1a";
                    var5_7.append((String)var14_16);
                    var5_7.append((String)var3_3);
                    var23_19 = var5_7.toString();
                    var25_21 = 4;
                    var31_39 = 0;
                    var9_11 = null;
                    var24_33 = false;
                    var27_35 = null;
                    var14_16 = var30_38;
                    a$a.l(var30_38, (String)var22_17, (String)var23_19, false, var25_21, null);
                    return Unit.a;
                }
                var3_3 = var3_3.getData();
                if ((var3_3 = (SdkPermanentMsgResp)var3_3) == null) return Unit.a;
                var29_37 /* !! */  = var3_3.getItems();
                var14_16 = var29_37 /* !! */ ;
                var14_16 = var29_37 /* !! */ ;
                if (var14_16 != null && (var6_8 = (int)var14_16.isEmpty()) == 0) {
                    var22_17 = var2_2.a;
                    var6_8 = var29_37 /* !! */ .size();
                    var23_19 = new StringBuilder();
                    var27_35 = "\u3010\u5e38\u9a7b\u63a8\u9001\u3011\u7f51\u7edc\u62c9\u53d6\u6210\u529f\uff0c\u83b7\u53d6 ";
                    var23_19.append((String)var27_35);
                    var23_19.append(var6_8);
                    var14_16 = " \u6761\u6d88\u606f";
                    var23_19.append((String)var14_16);
                    var23_19 = var23_19.toString();
                    var25_21 = 4;
                    var31_39 = 0;
                    var9_11 = null;
                    var24_33 = false;
                    var27_35 = null;
                    var14_16 = var30_38;
                    a$a.l(var30_38, (String)var22_17, (String)var23_19, false, var25_21, null);
                    if (var4_6 != 0) {
                        var5_7 = var2_2.f;
                        var5_7.clear();
                        var5_7 = PushDatabase.p;
                        var14_16 = var2_2.b;
                        if (var14_16 == null) {
                            Intrinsics.z(var12_14);
                            var6_8 = 0;
                            var14_16 = null;
                        }
                        var5_7 = var5_7.b((Context)var14_16);
                        var5_7 = var5_7.k0();
                        var5_7.clear();
                        var22_17 = var2_2.a;
                        var5_7 = "\u3010\u5e38\u9a7b\u63a8\u9001\u3011\u9996\u9875\u8bf7\u6c42\uff0c\u5df2\u6e05\u7a7a\u65e7\u6570\u636e";
                        var23_19 = new String[]{var5_7};
                        var25_21 = 4;
                        var31_39 = 0;
                        var9_11 = null;
                        var24_33 = false;
                        var27_35 = null;
                        var14_16 = var30_38;
                        a$a.r(var30_38, (String)var22_17, (String[])var23_19, false, var25_21, null);
                    }
                    var5_7 = var2_2.f;
                    var29_37 /* !! */  = var29_37 /* !! */ ;
                    var6_8 = 0;
                    var14_16 = null;
                    var5_7.addAll(0, var29_37 /* !! */ );
                    var5_7 = new LinkedHashMap();
                    var14_16 = var2_2.f;
                    var14_16 = var14_16.iterator();
                    while ((var7_9 = (int)var14_16.hasNext()) != 0) {
                        var22_17 = var14_16.next();
                        var23_19 = (var22_17 = (PermanentPushMessage)var22_17).getSubjectId();
                        var24_33 = var5_7.containsKey(var23_19);
                        if (var24_33) continue;
                        var5_7.put(var23_19, var22_17);
                    }
                    var5_7 = var5_7.values();
                    var14_16 = new CopyOnWriteArrayList(var5_7);
                    var2_2.f = var14_16;
                    var22_17 = lg.a.a;
                    var23_19 = var2_2.a;
                    var4_6 = var14_16.size();
                    var14_16 = new StringBuilder();
                    var27_35 = "\u3010\u5e38\u9a7b\u63a8\u9001\u3011\u53bb\u91cd\u540e\u7f13\u5b58\u6d88\u606f\u6570\uff1a";
                    var14_16.append((String)var27_35);
                    var14_16.append(var4_6);
                    var5_7 = var14_16.toString();
                    var27_35 = new String[]{var5_7};
                    var31_39 = 4;
                    var28_36 = 0;
                    var30_38 = null;
                    var25_21 = 0;
                    var26_23 = null;
                    a$a.r((a$a)var22_17, (String)var23_19, var27_35, false, var31_39, null);
                    var5_7 = PushDatabase.p;
                    var14_16 = var2_2.b;
                    if (var14_16 == null) {
                        Intrinsics.z(var12_14);
                        var6_8 = 0;
                        var14_16 = null;
                    }
                    var5_7 = var5_7.b((Context)var14_16);
                    var5_7 = var5_7.k0();
                    var14_16 = var2_2.f;
                    var5_7.b((List)var14_16);
                } else {
                    var22_17 = var2_2.a;
                    var23_19 = "\u3010\u5e38\u9a7b\u63a8\u9001\u3011\u7f51\u7edc\u62c9\u53d6\u6210\u529f\uff0c\u4f46\u6d88\u606f\u5217\u8868\u4e3a\u7a7a";
                    var25_21 = 4;
                    var31_39 = 0;
                    var9_11 = null;
                    var24_33 = false;
                    var27_35 = null;
                    var14_16 = var30_38;
                    a$a.f(var30_38, (String)var22_17, (String)var23_19, false, var25_21, null);
                }
                var5_7 = var3_3.getCfg();
                if (var5_7 != null) {
                    var14_16 = var3_3.getTitle();
                    var5_7.setTitle((String)var14_16);
                    var2_2.g = var5_7;
                    var14_16 = PushPreference.a;
                    var22_17 = var2_2.b;
                    if (var22_17 == null) {
                        Intrinsics.z(var12_14);
                        var7_9 = 0;
                        var22_17 = null;
                    }
                    var14_16.p((Context)var22_17, (PermanentConfig)var5_7);
                }
                if ((var5_7 = var3_3.getPager()) != null) {
                    var5_7 = var5_7.getNextPage();
                } else {
                    var4_6 = 0;
                    var5_7 = null;
                }
                var3_3 = var3_3.getPager();
                if (var3_3 != null && (var15_25 = var3_3.getHasMore()) == var11_13 && var5_7 != null && (var15_25 = var5_7.length()) != 0) {
                    var10_12 = var5_7;
                }
                var2_2.h = var10_12;
                var3_3 = PushPreference.a;
                var5_7 = var2_2.b;
                if (var5_7 == null) {
                    Intrinsics.z(var12_14);
                    var4_6 = 0;
                    var5_7 = null;
                }
                var14_16 = var2_2.h;
                var3_3.q((Context)var5_7, (String)var14_16);
                var5_7 = var2_2.b;
                if (var5_7 == null) {
                    Intrinsics.z(var12_14);
                } else {
                    var13_15 = var5_7;
                }
                var32_40 = System.currentTimeMillis();
                var3_3.y((Context)var13_15, var32_40);
                this.o();
                return Unit.a;
            }
        }
        var3_4.printStackTrace();
        var5_7 = lg.a.a;
        var14_16 = var2_2.a;
        var22_17 = new StringBuilder();
        var22_17.append("\u3010\u5e38\u9a7b\u63a8\u9001\u3011\u7f51\u7edc\u62c9\u53d6\u5f02\u5e38\uff1a");
        var22_17.append(var3_4);
        var22_17 = var22_17.toString();
        var24_34 = 4;
        var25_21 = 0;
        var26_23 = null;
        var8_10 = 0;
        var23_19 = null;
        a$a.l((a$a)var5_7, (String)var14_16, (String)var22_17, false, var24_34, null);
        var3_5 = var2_2.f;
        Collections.shuffle(var3_5);
        return Unit.a;
    }

    private final PushNetworkApi l() {
        return (PushNetworkApi)this.e.getValue();
    }

    private static final PushNetworkApi m() {
        return (PushNetworkApi)zg.c.e.a().h(PushNetworkApi.class);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final Object n(int n8, Continuation object) {
        int n9;
        int n10;
        a$a a$a = lg.a.a;
        String string2 = this.a;
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("\u3010\u5e38\u9a7b\u63a8\u9001\u3011\u5f00\u59cb\u5904\u7406\u89e6\u53d1\uff0c\u89e6\u53d1\u6e90\uff1a");
        ((StringBuilder)object2).append(n8);
        Object object3 = ((StringBuilder)object2).toString();
        Object object4 = new String[]{object3};
        int n11 = 4;
        object2 = a$a;
        a$a.r(a$a, string2, (String[])object4, false, n11, null);
        object3 = this.f;
        n8 = ((CopyOnWriteArrayList)object3).isEmpty() ? 1 : 0;
        int n12 = 0;
        Object object5 = null;
        String string3 = "context";
        if (n8 != 0) {
            object3 = PushDatabase.p;
            object2 = this.b;
            if (object2 == null) {
                Intrinsics.z(string3);
                n10 = 0;
                object2 = null;
            }
            object2 = object3 = ((PushDatabase$b)object3).b((Context)object2).k0().getAll();
            object2 = (Collection)object3;
            n9 = object2.isEmpty();
            if (n9 == 0) {
                this.f.addAll(object2);
                string2 = this.a;
                n8 = object3.size();
                object2 = new StringBuilder();
                ((StringBuilder)object2).append("\u3010\u5e38\u9a7b\u63a8\u9001\u3011\u4ece\u6570\u636e\u5e93\u52a0\u8f7d ");
                ((StringBuilder)object2).append(n8);
                ((StringBuilder)object2).append(" \u6761\u7f13\u5b58\u6d88\u606f");
                object3 = ((StringBuilder)object2).toString();
                object4 = new String[]{object3};
                n11 = 4;
                object2 = a$a;
                a$a.r(a$a, string2, (String[])object4, false, n11, null);
            }
        }
        object3 = PushPreference.a;
        object2 = this.b;
        if (object2 == null) {
            Intrinsics.z(string3);
        } else {
            object5 = object2;
        }
        n8 = ((PushPreference)object3).m((Context)object5) ? 1 : 0;
        object2 = this.f;
        n10 = ((CopyOnWriteArrayList)object2).size();
        n9 = this.i;
        if (n10 >= n9 && n8 != 0) {
            n10 = 0;
            object2 = null;
        } else {
            n10 = 1;
        }
        n12 = n10;
        string2 = this.a;
        n10 = this.f.size();
        object4 = new StringBuilder();
        ((StringBuilder)object4).append("\u3010\u5e38\u9a7b\u63a8\u9001\u3011\u68c0\u67e5\u62c9\u53d6\u9700\u6c42\uff0c\u9700\u8981\u62c9\u53d6\uff1a");
        ((StringBuilder)object4).append(n12 != 0);
        ((StringBuilder)object4).append("\uff0c\u7f13\u5b58\u6570\uff1a");
        ((StringBuilder)object4).append(n10);
        ((StringBuilder)object4).append("\uff0c\u4eca\u65e5\u5df2\u62c9\u53d6\uff1a");
        ((StringBuilder)object4).append(n8 != 0);
        object3 = ((StringBuilder)object4).toString();
        object4 = new String[]{object3};
        n11 = 4;
        object2 = a$a;
        a$a.r(a$a, string2, (String[])object4, false, n11, null);
        if (n12 == 0) {
            this.o();
            return Unit.a;
        }
        object3 = this.k((Continuation)object);
        if (object3 == (object = IntrinsicsKt.f())) {
            return object3;
        }
        return Unit.a;
    }

    private final void o() {
        Object object;
        String string2;
        int n8;
        StringBuilder stringBuilder;
        Object object2;
        int n9;
        a$a a$a;
        int n10;
        Object object3 = this.g;
        if (object3 == null) {
            n10 = 12;
            a$a = null;
            boolean bl = true;
            n9 = 0;
            object2 = null;
            stringBuilder = null;
            n8 = 0;
            string2 = null;
            object = object3;
            object3 = new PermanentConfig(bl, null, 0, null, n10, null);
        }
        a$a = lg.a.a;
        Object object4 = this.a;
        boolean n11 = ((PermanentConfig)object3).getEnable();
        n9 = this.f.size();
        stringBuilder = new StringBuilder();
        string2 = "\u3010\u5e38\u9a7b\u63a8\u9001\u3011\u5f00\u59cb\u5c55\u793a\u5e38\u9a7b\u901a\u77e5\uff0c\u542f\u7528\u72b6\u6001\uff1a";
        stringBuilder.append(string2);
        stringBuilder.append(n11);
        stringBuilder.append("\uff0c\u6d88\u606f\u6570\uff1a");
        stringBuilder.append(n9);
        object = stringBuilder.toString();
        object2 = new String[]{object};
        n8 = 4;
        n10 = 0;
        stringBuilder = null;
        object = a$a;
        a$a.r(a$a, (String)object4, (String[])object2, false, n8, null);
        boolean bl = ((PermanentConfig)object3).getEnable();
        Object object5 = null;
        String string3 = "context";
        if (!bl) {
            object4 = this.a;
            n8 = 4;
            n10 = 0;
            object2 = "\u3010\u5e38\u9a7b\u63a8\u9001\u3011\u5e38\u9a7b\u63a8\u9001\u672a\u542f\u7528\uff0c\u53d6\u6d88\u901a\u77e5";
            stringBuilder = null;
            a$a.f(a$a, (String)object4, (String)object2, false, n8, null);
            object3 = this.d;
            object = this.b;
            if (object == null) {
                Intrinsics.z(string3);
            } else {
                object5 = object;
            }
            ((AbsPermanentNotificationRenderer)object3).t((Context)object5);
            return;
        }
        boolean bl2 = this.p((PermanentConfig)object3);
        if (!bl2) {
            object4 = this.a;
            a$a.f(a$a, (String)object4, "\u3010\u5e38\u9a7b\u63a8\u9001\u3011\u672a\u5230\u5c55\u793a\u65f6\u95f4\uff0c\u8df3\u8fc7\u5c55\u793a", false, 4, null);
            return;
        }
        int n12 = ((PermanentConfig)object3).getInterval();
        if (n12 > 0) {
            this.i((PermanentConfig)object3);
        }
        object4 = this.a;
        int n13 = this.f.size();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("\u3010\u5e38\u9a7b\u63a8\u9001\u3011\u8c03\u7528\u6e32\u67d3\u5668\u5c55\u793a\u901a\u77e5\uff0c\u4f20\u9012 ");
        ((StringBuilder)object2).append(n13);
        ((StringBuilder)object2).append(" \u6761\u6d88\u606f");
        object = ((StringBuilder)object2).toString();
        object2 = new String[]{object};
        n8 = 4;
        n10 = 0;
        stringBuilder = null;
        object = a$a;
        a$a.r(a$a, (String)object4, (String[])object2, false, n8, null);
        object = this.d;
        object4 = this.b;
        if (object4 == null) {
            Intrinsics.z(string3);
        } else {
            object5 = object4;
        }
        object4 = CollectionsKt.R0(this.f);
        ((AbsPermanentNotificationRenderer)object).J((Context)object5, (List)object4, (PermanentConfig)object3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final boolean p(PermanentConfig permanentConfig) {
        String string2 = ":";
        Object object = permanentConfig.getStartTime();
        int n8 = 1;
        if (object == null) return n8 != 0;
        int n9 = object.length();
        if (n9 == 0) {
            return n8 != 0;
        }
        try {
            String[] stringArray = new String[]{string2};
            int n10 = 6;
            int n11 = 0;
            a$a a$a = null;
            int n12 = 0;
            String string3 = null;
            int n13 = 0;
            Calendar calendar = null;
            object = StringsKt.S0((CharSequence)object, stringArray, false, 0, n10, null);
            n9 = object.size();
            n12 = 2;
            if (n9 < n12) {
                return n8 != 0;
            }
            n9 = 0;
            stringArray = null;
            string3 = (String)object.get(0);
            string3 = string3;
            n12 = Integer.parseInt(string3);
            object = object.get(n8);
            object = (String)object;
            int n14 = Integer.parseInt((String)object);
            calendar = Calendar.getInstance();
            n10 = 11;
            n10 = calendar.get(n10);
            n11 = 12;
            n13 = calendar.get(n11);
            a$a = lg.a.a;
            String string4 = this.a;
            StringBuilder stringBuilder = new StringBuilder();
            String string5 = "timeReady, cur:";
            stringBuilder.append(string5);
            stringBuilder.append(n10);
            stringBuilder.append(string2);
            stringBuilder.append(n13);
            string2 = ",time:";
            stringBuilder.append(string2);
            stringBuilder.append(n12);
            String string6 = stringBuilder.toString();
            int n15 = 4;
            string5 = null;
            a$a.f(a$a, string4, string6, false, n15, null);
            if (n10 > n12) return n8 != 0;
            if (n10 != n12) return 0 != 0;
            if (n13 < n14) return 0 != 0;
            return n8 != 0;
        }
        catch (Exception exception) {
            return n8 != 0;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void q() {
        Object object;
        Object object2;
        block5: {
            Throwable throwable2;
            block4: {
                block3: {
                    try {
                        object2 = Result.Companion;
                        object2 = this.d;
                        object = this.b;
                        if (object != null) break block3;
                        object = "context";
                        Intrinsics.z((String)object);
                        object = null;
                    }
                    catch (Throwable throwable2) {
                        break block4;
                    }
                }
                ((AbsPermanentNotificationRenderer)object2).l((Context)object);
                object2 = Unit.a;
                object2 = Result.constructor-impl(object2);
                break block5;
            }
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object2);
        if (object2 != null) {
            object = lg.a.a;
            String string2 = this.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("\u3010\u5e38\u9a7b\u63a8\u9001\u3011\u9884\u521b\u5efa\u901a\u77e5\u6e20\u9053\u5931\u8d25\uff1a");
            charSequence.append(object2);
            charSequence = charSequence.toString();
            int n8 = 4;
            a$a.l((a$a)object, string2, (String)charSequence, false, n8, null);
        }
    }

    public void destroy() {
        o0.d(this.c, null, 1, null);
    }

    public void init(Context context) {
        Intrinsics.h(context, "context");
        this.b = context;
        this.q();
        Object object = PushPreference.a;
        Object object2 = ((PushPreference)object).c(context);
        this.g = object2;
        object = ((PushPreference)object).e(context);
        if (object == null) {
            object = "1";
        }
        this.h = object;
        object = this.f;
        boolean bl = ((CopyOnWriteArrayList)object).isEmpty();
        if (bl) {
            object2 = this.c;
            bl = false;
            object = null;
            PermanentPushFeature$init$1 permanentPushFeature$init$1 = new PermanentPushFeature$init$1(context, this, null);
            int n8 = 3;
            kotlinx.coroutines.i.d((n0)object2, null, null, permanentPushFeature$init$1, n8, null);
        }
    }

    public final void j(String string2) {
        Intrinsics.h(string2, "id");
        n0 n02 = this.c;
        PermanentPushFeature$consumeMessage$1 permanentPushFeature$consumeMessage$1 = new PermanentPushFeature$consumeMessage$1(this, string2, null);
        kotlinx.coroutines.i.d(n02, null, null, permanentPushFeature$consumeMessage$1, 3, null);
    }

    public void onMessageReceive(String string2, Object object) {
        IPushFeature$DefaultImpls.onMessageReceive(this, string2, object);
    }

    public void onTrigger(int n8) {
        a$a a$a = lg.a.a;
        String string2 = this.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("\u3010\u5e38\u9a7b\u63a8\u9001\u3011\u6536\u5230\u89e6\u53d1\u4e8b\u4ef6\uff0c\u89e6\u53d1\u6e90\uff1a");
        charSequence.append(n8);
        charSequence.append("\uff0c\u5f00\u59cb\u5904\u7406");
        charSequence = charSequence.toString();
        a$a.l(a$a, string2, (String)charSequence, false, 4, null);
        n0 n02 = this.c;
        PermanentPushFeature$onTrigger$1 permanentPushFeature$onTrigger$1 = new PermanentPushFeature$onTrigger$1(this, n8, null);
        kotlinx.coroutines.i.d(n02, null, null, permanentPushFeature$onTrigger$1, 3, null);
    }

    public boolean refreshMessage(Object object) {
        Object object2 = "message";
        Intrinsics.h(object, (String)object2);
        boolean bl = object instanceof PermanentPushMessage;
        if (bl) {
            Object object3;
            block3: {
                boolean bl2;
                object2 = this.f.iterator();
                while (bl2 = object2.hasNext()) {
                    object3 = object2.next();
                    Object object4 = object3;
                    object4 = ((PermanentPushMessage)object3).getSubjectId();
                    Object object5 = object;
                    object5 = ((PermanentPushMessage)object).getSubjectId();
                    boolean bl3 = Intrinsics.c(object4, object5);
                    if (!bl3) continue;
                    break block3;
                }
                bl2 = false;
                object3 = null;
            }
            object3 = (PermanentPushMessage)object3;
            boolean bl4 = true;
            if (object3 != null) {
                ((PermanentPushMessage)object3).setRefresh(bl4);
            }
            this.o();
            return bl4;
        }
        return false;
    }
}

