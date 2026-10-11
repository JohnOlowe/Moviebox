/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.manager;

import android.app.Application;
import android.os.SystemClock;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.o;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.db.MbAdDatabase$n;
import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.intercept.AdPlanIntercept;
import com.transsion.ad.monopoly.manager.AdPlansStorageManager$deleteExpireVersion$1;
import com.transsion.ad.monopoly.manager.AdPlansStorageManager$getAdPlan$1;
import com.transsion.ad.monopoly.manager.AdPlansStorageManager$getAllAdPlans$1;
import com.transsion.ad.monopoly.manager.AdPlansStorageManager$insert$1;
import com.transsion.ad.monopoly.manager.AdPlansStorageManager$insert$2;
import com.transsion.ad.monopoly.manager.AdPlansStorageManager$invalidatePlanCache$1;
import com.transsion.ad.monopoly.manager.AdPlansStorageManager$queryAdPlansBySceneIdFromDb$1;
import com.transsion.ad.monopoly.manager.AdPlansStorageManager$queryAllAdPlansFromDb$1;
import com.transsion.ad.monopoly.manager.AdPlansStorageManager$updateAllValid$1;
import com.transsion.ad.monopoly.model.AdPlansHitResponse;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum;
import com.transsion.ad.monopoly.plan.AdPlansTransform;
import hi.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.sync.a;
import kotlinx.coroutines.sync.g;
import li.b;

public final class AdPlansStorageManager {
    public static final AdPlansStorageManager a;
    private static final Lazy b;
    private static volatile List c;
    private static final Map d;
    private static final a e;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        b = LazyKt.b((Function0)((Object)linkedHashMap));
        d = linkedHashMap = new LinkedHashMap();
        e = g.b(false, 1, null);
    }

    private AdPlansStorageManager() {
    }

    public static /* synthetic */ b a() {
        return AdPlansStorageManager.e();
    }

    public static final /* synthetic */ Object b(AdPlansStorageManager adPlansStorageManager, Continuation continuation) {
        return adPlansStorageManager.r(continuation);
    }

    public static final /* synthetic */ Object c(AdPlansStorageManager adPlansStorageManager, String string2, Continuation continuation) {
        return adPlansStorageManager.s(string2, continuation);
    }

    public static final /* synthetic */ Object d(AdPlansStorageManager adPlansStorageManager, Continuation continuation) {
        return adPlansStorageManager.t(continuation);
    }

    private static final b e() {
        MbAdDatabase$n mbAdDatabase$n = MbAdDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return mbAdDatabase$n.b(application).z0();
    }

    /*
     * Enabled aggressive block sorting
     */
    private final List g(List iterator, String string2) {
        iterator = (Iterable)((Object)iterator);
        ArrayList arrayList = new ArrayList();
        iterator = iterator.iterator();
        boolean bl;
        block0: while (bl = iterator.hasNext()) {
            boolean bl2;
            Object t8 = iterator.next();
            Object object = t8;
            Object object2 = object = ((MbAdDbPlans)t8).getScenes();
            object2 = (Collection)object;
            if (object2 != null && !(bl2 = object2.isEmpty())) {
                boolean bl3;
                bl2 = (object = (Iterable)object) instanceof Collection;
                if (bl2) {
                    object2 = object;
                    object2 = (Collection)object;
                    bl2 = object2.isEmpty();
                    if (bl2) continue;
                }
                object = ((Iterable)object).iterator();
                do {
                    if (!(bl2 = object.hasNext())) continue block0;
                } while (!(bl2 = StringsKt.H((String)(object2 = (String)object.next()), string2, bl3 = true)));
            }
            arrayList.add(t8);
        }
        return arrayList;
    }

    public static /* synthetic */ Object i(AdPlansStorageManager adPlansStorageManager, String string2, Map map2, String string3, AdPlanSourceManager$AdPlanEnum[] adPlanSourceManager$AdPlanEnumArray, Continuation continuation, int n8, Object object) {
        if ((n8 &= 4) != 0) {
            string3 = "";
        }
        return adPlansStorageManager.h(string2, map2, string3, adPlanSourceManager$AdPlanEnumArray, continuation);
    }

    private final b k() {
        return (b)b.getValue();
    }

    public static /* synthetic */ Object m(AdPlansStorageManager adPlansStorageManager, String string2, Continuation continuation, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = null;
        }
        return adPlansStorageManager.l(string2, continuation);
    }

    /*
     * Unable to fully structure code
     */
    private final Object r(Continuation var1_1) {
        var2_3 = var1_1 instanceof AdPlansStorageManager$invalidatePlanCache$1;
        if (!var2_3) ** GOTO lbl-1000
        var3_4 = var1_1;
        var3_4 = (AdPlansStorageManager$invalidatePlanCache$1)var1_1;
        var4_5 = var3_4.label;
        var5_6 = -1 << -1;
        var6_7 = var4_5 & var5_6;
        if (var6_7 != 0) {
            var3_4.label = var4_5 -= var5_6;
        } else lbl-1000:
        // 2 sources

        {
            var3_4 = new AdPlansStorageManager$invalidatePlanCache$1(this, (Continuation)var1_1);
        }
        var1_1 = var3_4.result;
        var7_8 = IntrinsicsKt.f();
        var5_6 = var3_4.label;
        var6_7 = 1;
        if (var5_6 == 0) ** GOTO lbl23
        if (var5_6 == var6_7) {
            var3_4 = (a)var3_4.L$0;
            ResultKt.b(var1_1);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl23:
            // 1 sources

            ResultKt.b(var1_1);
            var3_4.L$0 = var1_1 = AdPlansStorageManager.e;
            var3_4.label = var6_7;
            var3_4 = var1_1.h(null, (Continuation)var3_4);
            if (var3_4 == var7_8) {
                return var7_8;
            }
            var3_4 = var1_1;
        }
        try {
            AdPlansStorageManager.c = null;
            var1_1 = AdPlansStorageManager.d;
            var1_1.clear();
            var1_1 = Unit.a;
            return Unit.a;
        }
        finally {
            var3_4.unlock(null);
        }
    }

    /*
     * Unable to fully structure code
     */
    private final Object s(String var1_1, Continuation var2_2) {
        var3_3 = var2_2 instanceof AdPlansStorageManager$queryAdPlansBySceneIdFromDb$1;
        if (!var3_3) ** GOTO lbl-1000
        var4_4 = var2_2;
        var4_4 = (AdPlansStorageManager$queryAdPlansBySceneIdFromDb$1)var2_2;
        var5_5 = var4_4.label;
        var6_6 = -1 << -1;
        var7_7 = var5_5 & var6_6;
        if (var7_7 != 0) {
            var4_4.label = var5_5 -= var6_6;
        } else lbl-1000:
        // 2 sources

        {
            var4_4 = new AdPlansStorageManager$queryAdPlansBySceneIdFromDb$1(this, (Continuation)var2_2);
        }
        var2_2 = var4_4.result;
        var8_8 = IntrinsicsKt.f();
        var6_6 = var4_4.label;
        var7_7 = 1;
        if (var6_6 == 0) ** GOTO lbl24
        if (var6_6 == var7_7) {
            var9_9 = var4_4.J$0;
            var1_1 = (String)var4_4.L$0;
            ResultKt.b(var2_2);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl24:
            // 1 sources

            ResultKt.b(var2_2);
            var11_10 = SystemClock.elapsedRealtime();
            var2_2 = this.k();
            var13_11 = o.j(var1_1);
            var14_12 = "toJson(...)";
            Intrinsics.g(var13_11, var14_12);
            var4_4.L$0 = var1_1;
            var4_4.J$0 = var11_10;
            var4_4.label = var7_7;
            var2_2 = var2_2.c((String)var13_11, (Continuation)var4_4);
            if (var2_2 == var8_8) {
                return var8_8;
            }
            var9_9 = var11_10;
        }
        var2_2 = (List)var2_2;
        var4_4 = oi.a.a;
        var15_13 = SystemClock.elapsedRealtime() - var9_9;
        if (var2_2 != null) {
            var5_5 = var2_2.size();
            var8_8 = Boxing.d(var5_5);
        } else {
            var5_5 = 0;
            var8_8 = null;
        }
        var13_11 = new StringBuilder();
        var13_11.append("AdPlansStorageManager --> getAllAdPlans() --> sceneId = ");
        var13_11.append((String)var1_1);
        var13_11.append(" --> dbCost = ");
        var13_11.append(var15_13);
        var13_11.append("ms --> size = ");
        var13_11.append(var8_8);
        var1_1 = var13_11.toString();
        var4_4.b((String)var1_1, 3, false);
        return var2_2;
    }

    /*
     * Unable to fully structure code
     */
    private final Object t(Continuation var1_1) {
        var2_2 = var1_1 instanceof AdPlansStorageManager$queryAllAdPlansFromDb$1;
        if (var2_2 == 0) ** GOTO lbl-1000
        var3_3 = var1_1;
        var3_3 = (AdPlansStorageManager$queryAllAdPlansFromDb$1)var1_1;
        var4_4 = var3_3.label;
        var5_5 = -1 << -1;
        var6_6 = var4_4 & var5_5;
        if (var6_6 != 0) {
            var3_3.label = var4_4 -= var5_5;
        } else lbl-1000:
        // 2 sources

        {
            var3_3 = new AdPlansStorageManager$queryAllAdPlansFromDb$1(this, (Continuation)var1_1);
        }
        var1_1 = var3_3.result;
        var7_7 = IntrinsicsKt.f();
        var5_5 = var3_3.label;
        var6_6 = 1;
        if (var5_5 == 0) ** GOTO lbl23
        if (var5_5 == var6_6) {
            var8_8 = var3_3.J$0;
            ResultKt.b(var1_1);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl23:
            // 1 sources

            ResultKt.b(var1_1);
            var10_9 = SystemClock.elapsedRealtime();
            var1_1 = this.k();
            var3_3.J$0 = var10_9;
            var3_3.label = var6_6;
            var1_1 = var1_1.b((Continuation)var3_3);
            if (var1_1 == var7_7) {
                return var7_7;
            }
            var8_8 = var10_9;
        }
        var1_1 = (List)var1_1;
        var12_10 = oi.a.a;
        var13_11 = SystemClock.elapsedRealtime() - var8_8;
        if (var1_1 != null) {
            var2_2 = var1_1.size();
            var3_3 = Boxing.d(var2_2);
        } else {
            var2_2 = 0;
            var3_3 = null;
        }
        var7_7 = new StringBuilder();
        var7_7.append("AdPlansStorageManager --> getAllAdPlans() --> dbCost = ");
        var7_7.append(var13_11);
        var7_7.append("ms --> size = ");
        var7_7.append(var3_3);
        var3_3 = var7_7.toString();
        var12_10.b((String)var3_3, 3, false);
        return var1_1;
    }

    /*
     * Unable to fully structure code
     */
    public final Object f(String var1_1, Continuation var2_2) {
        block7: {
            block8: {
                block4: {
                    block5: {
                        block6: {
                            var3_3 = var2_2 instanceof AdPlansStorageManager$deleteExpireVersion$1;
                            if (!var3_3) ** GOTO lbl-1000
                            var4_4 = var2_2;
                            var4_4 = (AdPlansStorageManager$deleteExpireVersion$1)var2_2;
                            var5_5 = var4_4.label;
                            var6_6 = -1 << -1;
                            var7_7 = var5_5 & var6_6;
                            if (var7_7 != 0) {
                                var4_4.label = var5_5 -= var6_6;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var4_4 = new AdPlansStorageManager$deleteExpireVersion$1(this, (Continuation)var2_2);
                            }
                            var2_2 = var4_4.result;
                            var8_8 = IntrinsicsKt.f();
                            var6_6 = var4_4.label;
                            var7_7 = 2;
                            var9_9 = 1;
                            if (var6_6 == 0) break block4;
                            if (var6_6 == var9_9) break block5;
                            if (var6_6 != var7_7) break block6;
                            ResultKt.b(var2_2);
                            break block7;
                        }
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    ResultKt.b(var2_2);
                    break block8;
                }
                ResultKt.b(var2_2);
                var2_2 = this.k();
                var4_4.label = var9_9;
                var1_1 = var2_2.f((String)var1_1, var4_4);
                if (var1_1 == var8_8) {
                    return var8_8;
                }
            }
            var4_4.label = var7_7;
            var1_1 = this.r(var4_4);
            if (var1_1 == var8_8) {
                return var8_8;
            }
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object h(String var1_1, Map var2_2, String var3_3, AdPlanSourceManager$AdPlanEnum[] var4_4, Continuation var5_5) {
        block30: {
            block28: {
                block29: {
                    block27: {
                        var6_6 = this;
                        var7_7 = var1_1;
                        var8_8 = var4_4;
                        var9_9 /* !! */  = var5_5;
                        var10_10 = var5_5 instanceof AdPlansStorageManager$getAdPlan$1;
                        if (!var10_10) ** GOTO lbl-1000
                        var11_11 = var5_5;
                        var11_11 = (AdPlansStorageManager$getAdPlan$1)var5_5;
                        var12_12 = var11_11.label;
                        var13_13 = -1 << -1;
                        var14_14 = var12_12 & var13_13;
                        if (var14_14 != 0) {
                            var11_11.label = var12_12 -= var13_13;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var11_11 = new AdPlansStorageManager$getAdPlan$1(var6_6, (Continuation)var9_9 /* !! */ );
                        }
                        var9_9 /* !! */  = var11_11.result;
                        var15_15 = IntrinsicsKt.f();
                        var13_13 = var11_11.label;
                        var14_14 = 0;
                        var16_16 = null;
                        var17_17 = 2;
                        var18_18 = 1;
                        if (var13_13 != 0) {
                            if (var13_13 != var18_18) {
                                if (var13_13 == var17_17) {
                                    var7_7 = (MbAdDbPlans)var11_11.L$5;
                                    var8_8 = (Iterator)var11_11.L$4;
                                    var19_19 = (Collection)var11_11.L$3;
                                    var16_16 = (String)var11_11.L$2;
                                    var20_20 = (Map)var11_11.L$1;
                                    var21_21 /* !! */  = (String)var11_11.L$0;
                                    ResultKt.b(var9_9 /* !! */ );
                                    while (true) {
                                        var22_22 = var20_20;
                                        var23_23 /* !! */  = var21_21 /* !! */ ;
                                        break block27;
                                        break;
                                    }
                                }
                                var7_7 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var7_7;
                            }
                            var7_7 = (Set)var11_11.L$3;
                            var8_8 = (String)var11_11.L$2;
                            var19_19 = (Map)var11_11.L$1;
                            var20_20 = (String)var11_11.L$0;
                            ResultKt.b(var9_9 /* !! */ );
                            var24_24 = var19_19;
                            var19_19 = var9_9 /* !! */ ;
                            var9_9 /* !! */  = var24_24;
                        } else {
                            ResultKt.b(var9_9 /* !! */ );
                            var25_25 = ((AdPlanSourceManager$AdPlanEnum[])var8_8).length;
                            if (var25_25 == 0) {
                                var8_8 = null;
                            } else {
                                var9_9 /* !! */  = new ArrayList();
                                var13_13 = ((AdPlanSourceManager$AdPlanEnum[])var8_8).length;
                                var20_20 = null;
                                for (var26_26 = 0; var26_26 < var13_13; ++var26_26) {
                                    var21_21 /* !! */  = var8_8[var26_26];
                                    if (var21_21 /* !! */  != null) {
                                        var21_21 /* !! */  = var21_21 /* !! */ .getValue();
                                    } else {
                                        var27_27 = false;
                                        var21_21 /* !! */  = null;
                                    }
                                    if (var21_21 /* !! */  == null) continue;
                                    var9_9 /* !! */ .add(var21_21 /* !! */ );
                                }
                                var8_8 = CollectionsKt.W0((Iterable)var9_9 /* !! */ );
                            }
                            var11_11.L$0 = var7_7;
                            var9_9 /* !! */  = var2_2;
                            var11_11.L$1 = var2_2;
                            var19_19 = var3_3;
                            var11_11.L$2 = var3_3;
                            var11_11.L$3 = var8_8;
                            var11_11.label = var18_18;
                            var20_20 = var6_6.l((String)var7_7, var11_11);
                            if (var20_20 == var15_15) {
                                return var15_15;
                            }
                            var24_24 = var20_20;
                            var20_20 = var7_7;
                            var7_7 = var8_8;
                            var8_8 = var3_3;
                            var19_19 = var24_24;
                        }
                        var19_19 = (List)var19_19;
                        var21_21 /* !! */  = oi.a.a;
                        if (var19_19 != null) {
                            var28_28 = var19_19.size();
                            var29_29 = Boxing.d(var28_28);
                        } else {
                            var28_28 = 0;
                            var29_29 = null;
                        }
                        var30_30 = new StringBuilder();
                        var30_30.append("AdPlansStorageManager --> getAdPlan() --> sceneId = ");
                        var30_30.append((String)var20_20);
                        var23_23 /* !! */  = " --> allPlans = ";
                        var30_30.append((String)var23_23 /* !! */ );
                        var30_30.append(var29_29);
                        var29_29 = var30_30.toString();
                        var31_31 = 5;
                        var21_21 /* !! */ .n((String)var8_8, (String)var29_29, var31_31, false);
                        if (var19_19 == null) break block28;
                        var19_19 = (Iterable)var19_19;
                        var16_16 = new ArrayList();
                        var19_19 = var19_19.iterator();
                        while (var27_27 = var19_19.hasNext()) {
                            var29_29 = var21_21 /* !! */  = var19_19.next();
                            var29_29 = (MbAdDbPlans)var21_21 /* !! */ ;
                            if (var7_7 != null) {
                                var30_30 = var7_7;
                                var30_30 = (Iterable)var7_7;
                                var28_28 = (int)CollectionsKt.b0((Iterable)var30_30, var29_29 = var29_29.getAdSource());
                                if (var28_28 == 0) continue;
                            }
                            var16_16.add(var21_21 /* !! */ );
                        }
                        var7_7 = new ArrayList();
                        var19_19 = var16_16.iterator();
                        var16_16 = var8_8;
                        var8_8 = var19_19;
                        var21_21 /* !! */  = var20_20;
                        var19_19 = var7_7;
                        var20_20 = var9_9 /* !! */ ;
lbl126:
                        // 2 sources

                        while (var32_32 = var8_8.hasNext()) {
                            var7_7 = (MbAdDbPlans)var8_8.next();
                            var9_9 /* !! */  = AdPlanIntercept.a;
                            var11_11.L$0 = var21_21 /* !! */ ;
                            var11_11.L$1 = var20_20;
                            var11_11.L$2 = var16_16;
                            var11_11.L$3 = var19_19;
                            var11_11.L$4 = var8_8;
                            var11_11.L$5 = var7_7;
                            var11_11.label = var17_17;
                            if ((var9_9 /* !! */  = var9_9 /* !! */ .d((String)var21_21 /* !! */ , (MbAdDbPlans)var7_7, (Map)var20_20, var11_11)) != var15_15) ** continue;
                            return var15_15;
                        }
                        break block29;
                    }
                    var9_9 /* !! */  = (AdPlansHitResponse)var9_9 /* !! */ ;
                    var26_26 = (int)var9_9 /* !! */ .isHit();
                    if (var26_26 != 0) {
                        var7_7 = AdPlansTransform.a.b((MbAdDbPlans)var7_7);
                        var9_9 /* !! */  = var21_21 /* !! */ ;
                    } else {
                        var20_20 = f.a.d();
                        var26_26 = Intrinsics.c(var20_20, (Object)(var21_21 /* !! */  = Boxing.a((boolean)var18_18)));
                        if (var26_26 != 0) {
                            var20_20 = oi.a.a;
                            var9_9 /* !! */  = var9_9 /* !! */ .getRejectMsg();
                            var7_7 = var7_7.getName();
                            var21_21 /* !! */  = new StringBuilder();
                            var21_21 /* !! */ .append("AdPlansStorageManager --> sceneId = ");
                            var21_21 /* !! */ .append((String)var23_23 /* !! */ );
                            var21_21 /* !! */ .append(" --> rejectMsg = ");
                            var21_21 /* !! */ .append((String)var9_9 /* !! */ );
                            var21_21 /* !! */ .append(" --> dbPlans.name = ");
                            var21_21 /* !! */ .append((String)var7_7);
                            var29_29 = var21_21 /* !! */ .toString();
                            var33_33 = 8;
                            var31_31 = 5;
                            var32_32 = false;
                            var7_7 = null;
                            var21_21 /* !! */  = var16_16;
                            var9_9 /* !! */  = var23_23 /* !! */ ;
                            var23_23 /* !! */  = null;
                            oi.a.o((oi.a)var20_20, (String)var16_16, (String)var29_29, var31_31, false, var33_33, null);
                        } else {
                            var9_9 /* !! */  = var23_23 /* !! */ ;
                        }
                        var32_32 = false;
                        var7_7 = null;
                    }
                    if (var7_7 != null) {
                        var19_19.add(var7_7);
                    }
                    var21_21 /* !! */  = var9_9 /* !! */ ;
                    var20_20 = var22_22;
                    ** GOTO lbl126
                }
                if ((var19_19 = (List)var19_19) != null && (var7_7 = CollectionsKt.U0((Collection)(var19_19 = (Collection)var19_19))) != null) break block30;
            }
            var7_7 = new ArrayList();
        }
        return var7_7;
    }

    public final Object j(Continuation continuation) {
        return this.k().d(continuation);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object l(String var1_1, Continuation var2_2) {
        block19: {
            block21: {
                block26: {
                    block18: {
                        block20: {
                            block22: {
                                block23: {
                                    block24: {
                                        block25: {
                                            var3_5 = var2_2 instanceof AdPlansStorageManager$getAllAdPlans$1;
                                            if (!var3_5) ** GOTO lbl-1000
                                            var4_6 = var2_2;
                                            var4_6 = (AdPlansStorageManager$getAllAdPlans$1)var2_2;
                                            var5_7 = var4_6.label;
                                            var6_8 = -1 << -1;
                                            var7_9 = var5_7 & var6_8;
                                            if (var7_9 != 0) {
                                                var4_6.label = var5_7 -= var6_8;
                                            } else lbl-1000:
                                            // 2 sources

                                            {
                                                var4_6 = new AdPlansStorageManager$getAllAdPlans$1(this, (Continuation)var2_2);
                                            }
                                            var2_2 = var4_6.result;
                                            var8_10 = IntrinsicsKt.f();
                                            var6_8 = var4_6.label;
                                            var7_9 = 4;
                                            var9_11 = 3;
                                            var10_12 = 2;
                                            var11_13 = 1;
                                            if (var6_8 == 0) break block22;
                                            if (var6_8 == var11_13) break block23;
                                            if (var6_8 == var10_12) break block24;
                                            if (var6_8 == var9_11) break block25;
                                            if (var6_8 != var7_9) {
                                                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                throw var1_1;
                                            }
                                            var1_1 = (a)var4_6.L$1;
                                            var4_6 = (String)var4_6.L$0;
                                            try {
                                                ResultKt.b(var2_2);
                                                ** GOTO lbl-1000
                                            }
                                            catch (Throwable var2_3) {
                                                break block18;
                                            }
                                        }
                                        var1_1 = (a)var4_6.L$1;
                                        var12_14 = (String)var4_6.L$0;
                                        ResultKt.b(var2_2);
                                        ** GOTO lbl-1000
                                    }
                                    var1_1 = (a)var4_6.L$0;
                                    try {
                                        ResultKt.b(var2_2);
                                        ** GOTO lbl-1000
                                    }
                                    catch (Throwable var2_4) {
                                        break block19;
                                    }
                                }
                                var1_1 = (a)var4_6.L$0;
                                ResultKt.b(var2_2);
                                ** GOTO lbl-1000
                            }
                            ResultKt.b(var2_2);
                            if (var1_1 == null || (var13_15 = StringsKt.q0((CharSequence)var1_1))) break block26;
                            var2_2 = AdPlansStorageManager.c;
                            if (var2_2 != null) {
                                return AdPlansStorageManager.a.g((List)var2_2, (String)var1_1);
                            }
                            var2_2 = Locale.ROOT;
                            var1_1 = var1_1.toLowerCase((Locale)var2_2);
                            Intrinsics.g(var1_1, "toLowerCase(...)");
                            var2_2 = AdPlansStorageManager.e;
                            var4_6.L$0 = var1_1;
                            var4_6.L$1 = var2_2;
                            var4_6.label = var9_11;
                            var12_14 = var2_2.h(null, (Continuation)var4_6);
                            if (var12_14 == var8_10) {
                                return var8_10;
                            }
                            var12_14 = var1_1;
                            var1_1 = var2_2;
lbl-1000:
                            // 2 sources

                            {
                                var2_2 = AdPlansStorageManager.d;
                                var2_2 = var2_2.get(var12_14);
                                var2_2 = (List)var2_2;
                                if (var2_2 != null) break block20;
                                var2_2 = AdPlansStorageManager.a;
                                var4_6.L$0 = var12_14;
                                var4_6.L$1 = var1_1;
                                var4_6.label = var7_9;
                                if ((var2_2 = super.s((String)var12_14, (Continuation)var4_6)) == var8_10) {
                                    return var8_10;
                                }
                                var4_6 = var12_14;
                            }
lbl-1000:
                            // 2 sources

                            {
                                var2_2 = (List)var2_2;
                                if (var2_2 != null) {
                                    var8_10 = AdPlansStorageManager.d;
                                    var8_10.put(var4_6, var2_2);
                                    break block20;
                                }
                                var13_15 = false;
                                var2_2 = null;
                            }
                        }
                        var1_1.unlock(null);
                        return var2_2;
                    }
                    var1_1.unlock(null);
                    throw var2_3;
                }
                var1_1 = AdPlansStorageManager.c;
                if (var1_1 != null) {
                    return var1_1;
                }
                var4_6.L$0 = var1_1 = AdPlansStorageManager.e;
                var4_6.label = var11_13;
                var2_2 = var1_1.h(null, (Continuation)var4_6);
                if (var2_2 != var8_10) ** GOTO lbl-1000
                return var8_10;
lbl-1000:
                // 2 sources

                {
                    var2_2 = AdPlansStorageManager.c;
                    if (var2_2 != null) break block21;
                    var2_2 = AdPlansStorageManager.a;
                    var4_6.L$0 = var1_1;
                    var4_6.label = var10_12;
                    if ((var2_2 = super.t((Continuation)var4_6)) != var8_10) ** GOTO lbl-1000
                    return var8_10;
                }
lbl-1000:
                // 2 sources

                {
                    var2_2 = (List)var2_2;
                    if (var2_2 != null) {
                        AdPlansStorageManager.c = var2_2;
                        break block21;
                    }
                    var13_15 = false;
                    var2_2 = null;
                }
            }
            var1_1.unlock(null);
            return var2_2;
        }
        var1_1.unlock(null);
        throw var2_4;
    }

    public final Object n(String string2, Continuation continuation) {
        return this.k().h(string2, continuation);
    }

    public final Object o(String string2, Continuation continuation) {
        return this.k().j(string2, continuation);
    }

    /*
     * Unable to fully structure code
     */
    public final Object p(MbAdDbPlans var1_1, Continuation var2_2) {
        block7: {
            block8: {
                block4: {
                    block5: {
                        block6: {
                            var3_3 = var2_2 instanceof AdPlansStorageManager$insert$1;
                            if (!var3_3) ** GOTO lbl-1000
                            var4_4 = var2_2;
                            var4_4 = (AdPlansStorageManager$insert$1)var2_2;
                            var5_5 = var4_4.label;
                            var6_6 = -1 << -1;
                            var7_7 = var5_5 & var6_6;
                            if (var7_7 != 0) {
                                var4_4.label = var5_5 -= var6_6;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var4_4 = new AdPlansStorageManager$insert$1(this, (Continuation)var2_2);
                            }
                            var2_2 = var4_4.result;
                            var8_8 = IntrinsicsKt.f();
                            var6_6 = var4_4.label;
                            var7_7 = 2;
                            var9_9 = 1;
                            if (var6_6 == 0) break block4;
                            if (var6_6 == var9_9) break block5;
                            if (var6_6 != var7_7) break block6;
                            ResultKt.b(var2_2);
                            break block7;
                        }
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    ResultKt.b(var2_2);
                    break block8;
                }
                ResultKt.b(var2_2);
                var2_2 = this.k();
                var4_4.label = var9_9;
                var1_1 = var2_2.e((MbAdDbPlans)var1_1, var4_4);
                if (var1_1 == var8_8) {
                    return var8_8;
                }
            }
            var4_4.label = var7_7;
            var1_1 = this.r(var4_4);
            if (var1_1 == var8_8) {
                return var8_8;
            }
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    public final Object q(List var1_1, Continuation var2_2) {
        block7: {
            block8: {
                block4: {
                    block5: {
                        block6: {
                            var3_3 = var2_2 instanceof AdPlansStorageManager$insert$2;
                            if (!var3_3) ** GOTO lbl-1000
                            var4_4 = var2_2;
                            var4_4 = (AdPlansStorageManager$insert$2)var2_2;
                            var5_5 = var4_4.label;
                            var6_6 = -1 << -1;
                            var7_7 = var5_5 & var6_6;
                            if (var7_7 != 0) {
                                var4_4.label = var5_5 -= var6_6;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var4_4 = new AdPlansStorageManager$insert$2(this, (Continuation)var2_2);
                            }
                            var2_2 = var4_4.result;
                            var8_8 = IntrinsicsKt.f();
                            var6_6 = var4_4.label;
                            var7_7 = 2;
                            var9_9 = 1;
                            if (var6_6 == 0) break block4;
                            if (var6_6 == var9_9) break block5;
                            if (var6_6 != var7_7) break block6;
                            ResultKt.b(var2_2);
                            break block7;
                        }
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    ResultKt.b(var2_2);
                    break block8;
                }
                ResultKt.b(var2_2);
                var2_2 = this.k();
                var4_4.label = var9_9;
                var1_1 = var2_2.a((List)var1_1, var4_4);
                if (var1_1 == var8_8) {
                    return var8_8;
                }
            }
            var4_4.label = var7_7;
            var1_1 = this.r(var4_4);
            if (var1_1 == var8_8) {
                return var8_8;
            }
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    public final Object u(boolean var1_1, String var2_2, Continuation var3_3) {
        block7: {
            block8: {
                block4: {
                    block5: {
                        block6: {
                            var4_4 = var3_3 instanceof AdPlansStorageManager$updateAllValid$1;
                            if (!var4_4) ** GOTO lbl-1000
                            var5_5 = var3_3;
                            var5_5 = (AdPlansStorageManager$updateAllValid$1)var3_3;
                            var6_6 = var5_5.label;
                            var7_7 = -1 << -1;
                            var8_8 = var6_6 & var7_7;
                            if (var8_8 != 0) {
                                var5_5.label = var6_6 -= var7_7;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var5_5 = new AdPlansStorageManager$updateAllValid$1(this, (Continuation)var3_3);
                            }
                            var3_3 = var5_5.result;
                            var9_9 = IntrinsicsKt.f();
                            var7_7 = var5_5.label;
                            var8_8 = 2;
                            var10_10 = 1;
                            if (var7_7 == 0) break block4;
                            if (var7_7 == var10_10) break block5;
                            if (var7_7 != var8_8) break block6;
                            ResultKt.b(var3_3);
                            break block7;
                        }
                        var11_11 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var11_11;
                    }
                    ResultKt.b(var3_3);
                    break block8;
                }
                ResultKt.b(var3_3);
                var3_3 = this.k();
                var5_5.label = var10_10;
                var11_12 = var3_3.g(var1_1, var2_2, var5_5);
                if (var11_12 == var9_9) {
                    return var9_9;
                }
            }
            var5_5.label = var8_8;
            var11_12 = this.r(var5_5);
            if (var11_12 == var9_9) {
                return var9_9;
            }
        }
        return Unit.a;
    }
}

