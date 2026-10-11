/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.repository;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.home.HomePreferencesIntervalTimeDbBean;
import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.bean.HomePreferencesIntervalTime;
import com.transsion.home.bean.HomePreferencesList;
import com.transsion.home.bean.HomePreferencesShowStyle;
import com.transsion.home.bean.HomePreferencesState;
import com.transsion.home.bean.HomePreferencesSubmitRequest;
import com.transsion.home.repository.HomePreferencesRepository$a;
import com.transsion.home.repository.HomePreferencesRepository$loadPreferencesState$1;
import com.transsion.home.repository.HomePreferencesRepository$submitPreferences$1;
import com.transsion.home.repository.HomePreferencesRepository$updateIntervalRecord$1;
import com.transsion.home.repository.a;
import com.transsion.home.repository.b;
import com.transsion.home.repository.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a$a;
import ol.b$a;

public final class HomePreferencesRepository {
    public static final HomePreferencesRepository$a c;
    public static final int d;
    private final ol.b a;
    private final mj.a b;

    static {
        HomePreferencesRepository$a homePreferencesRepository$a;
        c = homePreferencesRepository$a = new HomePreferencesRepository$a(null);
        d = 8;
    }

    public HomePreferencesRepository(ol.b object, AppDatabase appDatabase) {
        Intrinsics.h(object, "api");
        Intrinsics.h(appDatabase, "appDatabase");
        this.a = object;
        this.b = object = appDatabase.r1();
    }

    public static /* synthetic */ Unit a(HomePreferencesIntervalTimeDbBean homePreferencesIntervalTimeDbBean, long l8) {
        return HomePreferencesRepository.j(homePreferencesIntervalTimeDbBean, l8);
    }

    public static /* synthetic */ Unit b(HomePreferencesIntervalTimeDbBean homePreferencesIntervalTimeDbBean, long l8) {
        return HomePreferencesRepository.l(homePreferencesIntervalTimeDbBean, l8);
    }

    public static /* synthetic */ Unit c(HomePreferencesIntervalTimeDbBean homePreferencesIntervalTimeDbBean, long l8) {
        return HomePreferencesRepository.h(homePreferencesIntervalTimeDbBean, l8);
    }

    public static final /* synthetic */ Object d(HomePreferencesRepository homePreferencesRepository, HomePreferencesConfig homePreferencesConfig, Function2 function2, Continuation continuation) {
        return homePreferencesRepository.n(homePreferencesConfig, function2, continuation);
    }

    private final boolean e(long l8, HomePreferencesIntervalTimeDbBean homePreferencesIntervalTimeDbBean, HomePreferencesIntervalTime homePreferencesIntervalTime) {
        String string2;
        boolean bl;
        long l9;
        long l10;
        long l11;
        long l12 = l8;
        boolean bl2 = true;
        if (homePreferencesIntervalTimeDbBean == null) {
            return bl2;
        }
        long l13 = homePreferencesIntervalTime.getShowInterval();
        long l14 = homePreferencesIntervalTime.getCloseInterval();
        long l15 = homePreferencesIntervalTime.getChooseInterval();
        long l16 = homePreferencesIntervalTimeDbBean.getShowTime();
        long l17 = 0L;
        long l18 = l16 == l17 ? 0 : (l16 < l17 ? -1 : 1);
        int n8 = 1000;
        if (l18 > 0 && (l18 = l13 == l17 ? 0 : (l13 < l17 ? -1 : 1)) > 0) {
            long l19;
            l11 = homePreferencesIntervalTimeDbBean.getShowTime();
            l17 = n8;
            l11 += (l13 *= l17);
            l13 = 0L;
            l17 = l19 = Math.max(l13, l11);
        } else {
            l13 = l17;
        }
        l11 = homePreferencesIntervalTimeDbBean.getCloseTime();
        l18 = l11 == l13 ? 0 : (l11 < l13 ? -1 : 1);
        if (l18 > 0 && (l18 = l14 == l13 ? 0 : (l14 < l13 ? -1 : 1)) > 0) {
            l13 = homePreferencesIntervalTimeDbBean.getCloseTime();
            l11 = n8;
            l17 = Math.max(l17, l13 += (l14 *= l11));
        }
        if ((l10 = (l9 = (l13 = homePreferencesIntervalTimeDbBean.getChooseTime()) - (l14 = 0L)) == 0L ? 0 : (l9 < 0L ? -1 : 1)) > 0 && (l10 = l15 == l14 ? 0 : (l15 < l14 ? -1 : 1)) > 0) {
            l13 = homePreferencesIntervalTimeDbBean.getChooseTime();
            l14 = n8;
            l17 = Math.max(l17, l13 += (l15 *= l14));
        }
        a$a a$a = lg.a.a;
        l18 = l12 == l17 ? 0 : (l12 < l17 ? -1 : 1);
        n8 = 0;
        if (l18 >= 0) {
            bl = bl2;
        } else {
            bl = false;
            string2 = null;
        }
        String string3 = homePreferencesIntervalTimeDbBean.getId();
        long l20 = homePreferencesIntervalTimeDbBean.getShowTime();
        l17 = homePreferencesIntervalTimeDbBean.getCloseTime();
        l11 = homePreferencesIntervalTimeDbBean.getChooseTime();
        StringBuilder stringBuilder = new StringBuilder();
        String string4 = "----canShow:>>>> ";
        stringBuilder.append(string4);
        stringBuilder.append(bl);
        stringBuilder.append(" <<<<<, id:");
        stringBuilder.append(string3);
        stringBuilder.append(",now:");
        stringBuilder.append(l12);
        stringBuilder.append(", showTime:");
        stringBuilder.append(l20);
        stringBuilder.append(", closeTime:");
        stringBuilder.append(l17);
        String string5 = ", chooseTime:";
        stringBuilder.append(string5);
        stringBuilder.append(l11);
        string3 = stringBuilder.toString();
        int n9 = 4;
        stringBuilder = null;
        string2 = "HomePreferencesRepository";
        a$a.l(a$a, string2, string3, false, n9, null);
        if (l18 < 0) {
            bl2 = false;
        }
        return bl2;
    }

    private static final Unit h(HomePreferencesIntervalTimeDbBean homePreferencesIntervalTimeDbBean, long l8) {
        Intrinsics.h(homePreferencesIntervalTimeDbBean, "bean");
        homePreferencesIntervalTimeDbBean.setChooseTime(l8);
        return Unit.a;
    }

    private static final Unit j(HomePreferencesIntervalTimeDbBean homePreferencesIntervalTimeDbBean, long l8) {
        Intrinsics.h(homePreferencesIntervalTimeDbBean, "bean");
        homePreferencesIntervalTimeDbBean.setCloseTime(l8);
        return Unit.a;
    }

    private static final Unit l(HomePreferencesIntervalTimeDbBean homePreferencesIntervalTimeDbBean, long l8) {
        Intrinsics.h(homePreferencesIntervalTimeDbBean, "bean");
        homePreferencesIntervalTimeDbBean.setShowTime(l8);
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    private final Object n(HomePreferencesConfig var1_1, Function2 var2_2, Continuation var3_3) {
        block8: {
            block9: {
                block5: {
                    block6: {
                        block7: {
                            var4_4 = this;
                            var5_5 = var3_3;
                            var6_6 = var3_3 instanceof HomePreferencesRepository$updateIntervalRecord$1;
                            if (!var6_6) ** GOTO lbl-1000
                            var7_7 = var3_3;
                            var7_7 = (HomePreferencesRepository$updateIntervalRecord$1)var3_3;
                            var8_8 = var7_7.label;
                            var9_9 = -1 << -1;
                            var10_10 = var8_8 & var9_9;
                            if (var10_10 != 0) {
                                var7_7.label = var8_8 -= var9_9;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var7_7 = new HomePreferencesRepository$updateIntervalRecord$1(var4_4, (Continuation)var5_5);
                            }
                            var5_5 = var7_7.result;
                            var11_11 = IntrinsicsKt.f();
                            var9_9 = var7_7.label;
                            var10_10 = 2;
                            var12_12 = 1;
                            if (var9_9 == 0) break block5;
                            if (var9_9 == var12_12) break block6;
                            if (var9_9 != var10_10) break block7;
                            ResultKt.b(var5_5);
                            break block8;
                        }
                        var5_5 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var5_5;
                    }
                    var13_13 = var7_7.J$0;
                    var15_14 = (String)var7_7.L$2;
                    var16_15 = (Function2)var7_7.L$1;
                    var17_16 = (HomePreferencesConfig)var7_7.L$0;
                    ResultKt.b(var5_5);
                    var18_17 = var15_14;
                    break block9;
                }
                ResultKt.b(var5_5);
                var19_18 = System.currentTimeMillis();
                var15_14 = var1_1.getLabelId();
                var5_5 = var4_4.b;
                var17_16 = var1_1;
                var7_7.L$0 = var1_1;
                var7_7.L$1 = var2_2;
                var7_7.L$2 = var15_14;
                var7_7.J$0 = var19_18;
                var7_7.label = var12_12;
                var5_5 = var5_5.b((String)var15_14, var7_7);
                if (var5_5 == var11_11) {
                    return var11_11;
                }
                var18_17 = var15_14;
                var13_13 = var19_18;
                var16_15 = var2_2;
            }
            var5_5 = (HomePreferencesIntervalTimeDbBean)var5_5;
            if (var5_5 == null) {
                var21_19 = var17_16.getIntervalTime().getShowInterval();
                var23_20 = var17_16.getIntervalTime().getCloseInterval();
                var15_14 = var17_16.getIntervalTime();
                var25_21 = var15_14.getChooseInterval();
                var27_22 = 0L;
                var29_23 = 0L;
                var31_24 = 0L;
                var5_5 = new HomePreferencesIntervalTimeDbBean(var18_17, var27_22, var29_23, var31_24, var21_19, var23_20, var25_21);
            }
            var33_25 = var5_5;
            var34_26 = var17_16.getIntervalTime().getShowInterval();
            var36_27 = var17_16.getIntervalTime().getCloseInterval();
            var38_28 = var17_16.getIntervalTime().getChooseInterval();
            var40_29 = 15;
            var41_30 = 0L;
            var43_31 = 0L;
            var45_32 = 0L;
            var5_5 = HomePreferencesIntervalTimeDbBean.copy$default((HomePreferencesIntervalTimeDbBean)var33_25, null, var41_30, var43_31, var45_32, var34_26, var36_27, var38_28, var40_29, null);
            var15_14 = Boxing.e(var13_13);
            var16_15.invoke(var5_5, var15_14);
            var15_14 = var4_4.b;
            var12_12 = 0;
            var7_7.L$0 = null;
            var7_7.L$1 = null;
            var7_7.L$2 = null;
            var7_7.label = var10_10;
            var5_5 = var15_14.a((HomePreferencesIntervalTimeDbBean)var5_5, var7_7);
            if (var5_5 == var11_11) {
                return var11_11;
            }
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object f(String var1_1, Continuation var2_2) {
        block23: {
            block22: {
                block25: {
                    block26: {
                        var3_3 = this;
                        var4_4 = var2_2;
                        var5_6 = var2_2 instanceof HomePreferencesRepository$loadPreferencesState$1;
                        if (!var5_6) ** GOTO lbl-1000
                        var6_7 = var2_2;
                        var6_7 = (HomePreferencesRepository$loadPreferencesState$1)var2_2;
                        var7_8 = var6_7.label;
                        var8_9 = -1 << -1;
                        var9_10 = var7_8 & var8_9;
                        if (var9_10 != 0) {
                            var6_7.label = var7_8 -= var8_9;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var6_7 = new ArrayList<ArrayList<E>>(var3_3, (Continuation)var4_4);
                        }
                        var4_4 = var6_7.result;
                        var10_11 = IntrinsicsKt.f();
                        var8_9 = var6_7.label;
                        var9_10 = 2;
                        var11_12 = "HomePreferencesRepository";
                        var12_13 = null;
                        var13_14 = 1;
                        if (var8_9 == 0) ** GOTO lbl39
                        if (var8_9 == var13_14) ** GOTO lbl36
                        if (var8_9 != var9_10) {
                            var4_4 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var4_4;
                        }
                        var14_15 = var6_7.J$0;
                        var16_16 = (HomePreferencesRepository)var6_7.L$3;
                        var12_13 = (HomePreferencesConfig)var6_7.L$2;
                        var17_17 /* !! */  = (Iterator)var6_7.L$1;
                        var18_18 = (ArrayList<Iterator<T>>)var6_7.L$0;
                        ResultKt.b(var4_4);
                        break block25;
                        finally {
                            break block22;
                        }
lbl36:
                        // 1 sources

                        var16_16 = (String)var6_7.L$0;
                        ResultKt.b(var4_4);
                        break block26;
lbl39:
                        // 1 sources

                        ResultKt.b(var4_4);
                        var4_4 = var3_3.a;
                        var16_16 = var1_1;
                        var6_7.L$0 = var1_1;
                        var6_7.label = var13_14;
                        var4_4 = b$a.a((ol.b)var4_4, null, (Continuation)var6_7, var13_14, null);
                        if (var4_4 == var10_11) {
                            return var10_11;
                        }
                    }
                    var4_4 = (HomePreferencesList)((BaseDto)var4_4).getData();
                    if (var4_4 != null) {
                        var12_13 = var4_4.getPreferences();
                    }
                    if (var12_13 == null) {
                        var12_13 = CollectionsKt.l();
                    }
                    if ((var19_19 = var12_13.isEmpty()) != 0) {
                        lg.a.a.i((String)var11_12, "loadPreferencesState config is empty ~", (boolean)var13_14);
                        var6_7 = CollectionsKt.l();
                        var10_11 = CollectionsKt.l();
                        var16_16 = CollectionsKt.l();
                        var20_29 = CollectionsKt.l();
                        var4_4 = new HomePreferencesState(var6_7, var10_11, (List)var16_16, var20_29);
                        return var4_4;
                    }
                    var4_4 = lg.a.a;
                    var21_20 = var12_13.size();
                    var22_21 = new StringBuilder();
                    var17_17 /* !! */  = "loadPreferencesState success ";
                    var22_21.append((String)var17_17 /* !! */ );
                    var22_21.append(var21_20);
                    var23_22 = var22_21.toString();
                    var4_4.c((String)var11_12, var23_22, (boolean)var13_14);
                    var14_15 = System.currentTimeMillis();
                    if (var16_16 != null && (var19_19 = var16_16.length()) != 0) {
                        var12_13 = (Iterable)var12_13;
                        var4_4 = new ArrayList();
                        var12_13 = var12_13.iterator();
                        while (var24_23 = var12_13.hasNext()) {
                            var17_17 /* !! */  = var12_13.next();
                            var18_18 = var17_17 /* !! */ ;
                            var18_18 = ((HomePreferencesConfig)var17_17 /* !! */ ).getTabCode();
                            var25_24 = StringsKt.H((String)var18_18, (String)var16_16, (boolean)var13_14);
                            if (!var25_24) continue;
                            var4_4.add(var17_17 /* !! */ );
                        }
                        var12_13 = var4_4;
                    }
                    var4_4 = new ArrayList();
                    var16_16 = var12_13.iterator();
                    var18_18 = var4_4;
                    var17_17 /* !! */  = var16_16;
                    break block23;
                }
lbl92:
                // 2 sources

                while (true) {
                    var26_25 = var12_13.getIntervalTime();
                    var19_19 = super.e(var14_15, (HomePreferencesIntervalTimeDbBean)(var4_4 = (HomePreferencesIntervalTimeDbBean)var4_4), (HomePreferencesIntervalTime)var26_25);
                    if (var19_19 != 0) {
                        var18_18.add(var12_13);
                        var4_4 = lg.a.a;
                        var16_16 = var12_13.getTabCode();
                        var26_25 = var12_13.getShowStyle();
                        var27_26 = new StringBuilder();
                        var28_27 = "loadPreferencesState  tabCode:";
                        var27_26.append(var28_27);
                        var27_26.append((String)var16_16);
                        var16_16 = ", showStyle:";
                        var27_26.append((String)var16_16);
                        var27_26.append((String)var26_25);
                        var16_16 = var27_26.toString();
                        var4_4.c((String)var11_12, (String)var16_16, (boolean)var13_14);
                    }
                    var4_4 = Unit.a;
                    var4_4 = Result.constructor-impl(var4_4);
                    return var4_4;
                }
            }
            var16_16 = Result.Companion;
            var4_4 = Result.constructor-impl(ResultKt.a(var4_5));
            if ((var4_4 = Result.exceptionOrNull-impl(var4_4)) != null) {
                var26_25 = lg.a.a;
                var4_4 = var4_4.getMessage();
                var16_16 = new StringBuilder();
                var16_16.append("loadPreferencesState canShow error: ");
                var16_16.append((String)var4_4);
                var28_27 = var16_16.toString();
                var29_28 = 4;
                var27_26 = "HomePreferencesRepository";
                a$a.l((a$a)var26_25, (String)var27_26, var28_27, false, var29_28, null);
                var18_18.add(var12_13);
            }
        }
        if ((var19_19 = var17_17 /* !! */ .hasNext()) != 0) {
            block24: {
                var12_13 = var4_4 = var17_17 /* !! */ .next();
                var12_13 = (HomePreferencesConfig)var4_4;
                try {
                    var4_4 = Result.Companion;
                    var4_4 = var12_13.getLabelId();
                    var16_16 = var3_3.b;
                    var6_7.L$0 = var18_18;
                    var6_7.L$1 = var17_17 /* !! */ ;
                    var6_7.L$2 = var12_13;
                    var6_7.L$3 = var3_3;
                    var6_7.J$0 = var14_15;
                    var6_7.label = var9_10;
                    var4_4 = var16_16.b((String)var4_4, (Continuation)var6_7);
                    if (var4_4 != var10_11) break block24;
                    return var10_11;
                }
                catch (Throwable var4_5) {}
            }
            var16_16 = var3_3;
            ** continue;
        }
        var4_4 = var18_18;
        var4_4 = (Iterable)var18_18;
        var6_7 = new ArrayList<ArrayList<E>>();
        var10_11 = var4_4.iterator();
        while ((var8_9 = var10_11.hasNext()) != 0) {
            var20_30 = var16_16 = var10_11.next();
            var20_30 = ((HomePreferencesConfig)var16_16).getShowStyle();
            var9_10 = (int)Intrinsics.c(var20_30, var11_12 = HomePreferencesShowStyle.OPT_INSERT.getValue());
            if (var9_10 == 0) continue;
            var6_7.add(var16_16);
        }
        var10_11 = new ArrayList<Object>();
        var16_16 = var4_4.iterator();
        while ((var9_10 = (int)var16_16.hasNext()) != 0) {
            var11_12 = var20_30 = var16_16.next();
            var11_12 = ((HomePreferencesConfig)var20_30).getShowStyle();
            var30_31 = Intrinsics.c(var11_12, var12_13 = HomePreferencesShowStyle.POPUP.getValue());
            if (!var30_31) continue;
            var10_11.add(var20_30);
        }
        var16_16 = new ArrayList();
        var4_4 = var4_4.iterator();
        while (true) {
            if ((var9_10 = (int)var4_4.hasNext()) == 0) {
                return new HomePreferencesState((List)var18_18, var6_7, var10_11, (List)var16_16);
            }
            var11_12 = var20_30 = var4_4.next();
            var11_12 = ((HomePreferencesConfig)var20_30).getShowStyle();
            var30_31 = Intrinsics.c(var11_12, var12_13 = HomePreferencesShowStyle.ENTER_POP.getValue());
            if (!var30_31) continue;
            var16_16.add(var20_30);
        }
    }

    public final Object g(HomePreferencesConfig object, Continuation object2) {
        b b9 = new b();
        if ((object = this.n((HomePreferencesConfig)object, b9, (Continuation)object2)) == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }

    public final Object i(HomePreferencesConfig object, Continuation object2) {
        a a9 = new a();
        if ((object = this.n((HomePreferencesConfig)object, a9, (Continuation)object2)) == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }

    public final Object k(HomePreferencesConfig object, Continuation object2) {
        c c9 = new c();
        if ((object = this.n((HomePreferencesConfig)object, c9, (Continuation)object2)) == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object m(String var1_1, List var2_2, Continuation var3_3) {
        block12: {
            block11: {
                var4_5 = var3_3 instanceof HomePreferencesRepository$submitPreferences$1;
                if (!var4_5) ** GOTO lbl-1000
                var5_6 = var3_3;
                var5_6 = (HomePreferencesRepository$submitPreferences$1)var3_3;
                var6_7 = var5_6.label;
                var7_8 = -1 << -1;
                var8_9 = var6_7 & var7_8;
                if (var8_9 != 0) {
                    var5_6.label = var6_7 -= var7_8;
                } else lbl-1000:
                // 2 sources

                {
                    var5_6 = new HomePreferencesRepository$submitPreferences$1(this, (Continuation)var3_3);
                }
                var9_10 = var5_6;
                var3_3 = var5_6.result;
                var5_6 = IntrinsicsKt.f();
                var6_7 = var9_10.label;
                var7_8 = 1;
                if (var6_7 != 0) {
                    if (var6_7 != var7_8) {
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    var2_2 = var1_1 = var9_10.L$1;
                    var2_2 = (List)var1_1;
                    var1_1 = (String)var9_10.L$0;
                    try {
                        ResultKt.b(var3_3);
                        break block11;
                    }
                    finally {
                        break block12;
                    }
                }
                ResultKt.b(var3_3);
                var10_15 = var2_2.isEmpty();
                if (var10_15) {
                    var11_16 = lg.a.a;
                    var2_2 = new StringBuilder();
                    var2_2.append("submitPreferences skip: empty options, labelId=");
                    var2_2.append((String)var1_1);
                    var12_18 = var2_2.toString();
                    a$a.f(var11_16, "HomePreferencesRepository", var12_18, false, 4, null);
                    return Unit.a;
                }
                var13_11 = new HomePreferencesSubmitRequest((String)var1_1, (List)var2_2);
                try {
                    var3_3 = Result.Companion;
                    var14_12 = this.a;
                    var9_10.L$0 = var1_1;
                    var9_10.L$1 = var2_2;
                    var9_10.label = var7_8;
                    var7_8 = 0;
                    var15_13 = null;
                    var16_14 = 1;
                    var3_3 = b$a.c((ol.b)var14_12, null, (HomePreferencesSubmitRequest)var13_11, var9_10, var16_14, null);
                    if (var3_3 != var5_6) break block11;
                    return var5_6;
                }
                catch (Throwable var3_4) {}
            }
            var3_3 = (BaseDto)var3_3;
            return Result.constructor-impl(var3_3);
        }
        var5_6 = Result.Companion;
        var3_3 = Result.constructor-impl(ResultKt.a(var3_4));
        var4_5 = Result.isSuccess-impl(var3_3);
        if (var4_5) {
            var5_6 = var3_3;
            var5_6 = (BaseDto)var3_3;
            var14_12 = lg.a.a;
            var5_6 = new StringBuilder();
            var5_6.append("submitPreferences success, labelId=");
            var5_6.append((String)var1_1);
            var5_6.append(", options=");
            var5_6.append(var2_2);
            var2_2 = var5_6.toString();
            var13_11 = new String[]{var2_2};
            var16_14 = 4;
            var15_13 = "HomePreferencesRepository";
            var17_19 = 0;
            var9_10 = null;
            a$a.r((a$a)var14_12, var15_13, var13_11, false, var16_14, null);
        }
        if ((var2_2 = Result.exceptionOrNull-impl(var3_3)) == null) return Unit.a;
        var5_6 = lg.a.a;
        var2_2 = var2_2.getMessage();
        var3_3 = new StringBuilder();
        var3_3.append("submitPreferences error, labelId=");
        var3_3.append((String)var1_1);
        var1_1 = ", msg=";
        var3_3.append((String)var1_1);
        var3_3.append((String)var2_2);
        var15_13 = var3_3.toString();
        var17_19 = 4;
        var16_14 = 0;
        var11_17 = null;
        var14_12 = "HomePreferencesRepository";
        var8_9 = 0;
        var13_11 = null;
        a$a.l((a$a)var5_6, (String)var14_12, var15_13, false, var17_19, null);
        return Unit.a;
    }
}

