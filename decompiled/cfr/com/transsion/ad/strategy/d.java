/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import android.text.TextUtils;
import com.tencent.mmkv.MMKV;
import com.transsion.ad.monopoly.model.MbAdPlansBean;
import com.transsion.ad.strategy.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import oi.a;
import ti.k;

public final class d {
    public static final d a;

    static {
        d d9;
        a = d9 = new d();
    }

    private d() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final List c() {
        ArrayList<String> arrayList = new ArrayList<String>();
        try {
            Object object = Result.Companion;
            String string2 = this.b();
            object = ",";
            Object object2 = new String[]{object};
            int n8 = 6;
            object = StringsKt.S0(string2, object2, false, 0, n8, null);
            object = (Iterable)object;
            object = object.iterator();
            while (true) {
                boolean bl;
                if (!(bl = object.hasNext())) {
                    object = Unit.a;
                    Result.constructor-impl(object);
                    return arrayList;
                }
                string2 = object.next();
                object2 = Locale.ROOT;
                string2 = string2.toUpperCase((Locale)object2);
                object2 = "toUpperCase(...)";
                Intrinsics.g(string2, (String)object2);
                arrayList.add(string2);
            }
        }
        catch (Throwable throwable) {}
        Result$Companion result$Companion = Result.Companion;
        Object object = ResultKt.a(throwable);
        Result.constructor-impl(object);
        return arrayList;
    }

    public final Map a(String string2) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        if (string2 == null) {
            string2 = "";
        }
        linkedHashMap.put("genre", string2);
        return linkedHashMap;
    }

    public final String b() {
        Object object = f.a.c();
        String string2 = "ad_plan_genre";
        Object object2 = "";
        if ((object = ((MMKV)object).getString(string2, (String)object2)) != null) {
            object2 = object;
        }
        return object2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean d(Map var1_1) {
        block23: {
            block22: {
                try {
                    var2_3 /* !! */  = Result.Companion;
                    if (var1_1 != null) {
                        var2_3 /* !! */  = "genre";
                        var2_3 /* !! */  = var1_1.get(var2_3 /* !! */ );
                    }
                    ** GOTO lbl74
                }
                catch (Throwable var1_2) {
                    break block22;
                }
                var3_4 = var2_3 /* !! */  instanceof String;
                var4_5 /* !! */  = null;
                if (var3_4) {
                    var2_3 /* !! */  = (String)var2_3 /* !! */ ;
                } else {
                    var5_6 = false;
                    var2_3 /* !! */  = null;
                }
                var6_7 = "toUpperCase(...)";
                if (var2_3 /* !! */  != null) {
                    var7_8 = Locale.ROOT;
                    var2_3 /* !! */  = var2_3 /* !! */ .toUpperCase((Locale)var7_8);
                    Intrinsics.g(var2_3 /* !! */ , (String)var6_7);
                    var7_8 = var2_3 /* !! */ ;
                } else {
                    var8_9 = false;
                    var7_8 = null;
                }
                if (var7_8 != null) {
                    var9_10 = " ";
                    var10_11 = "";
                    var11_12 = 4;
                    var2_3 /* !! */  = StringsKt.Q((String)var7_8, (String)var9_10, var10_11, false, var11_12, null);
                    var7_8 = var2_3 /* !! */ ;
                } else {
                    var8_9 = false;
                    var7_8 = null;
                }
                if (var7_8 != null) {
                    var2_3 /* !! */  = ",";
                    var9_10 = new String[]{var2_3 /* !! */ };
                    var11_12 = 6;
                    var10_11 = null;
                    var2_3 /* !! */  = StringsKt.S0((CharSequence)var7_8, var9_10, false, 0, var11_12, null);
                } else {
                    var5_6 = false;
                    var2_3 /* !! */  = null;
                }
                var7_8 = "channelId";
                var1_1 = var1_1.get(var7_8);
                var8_9 = var1_1 instanceof String;
                if (!var8_9) ** GOTO lbl50
                {
                    block27: {
                        block26: {
                            block25: {
                                block24: {
                                    var1_1 = (String)var1_1;
                                    break block24;
lbl50:
                                    // 1 sources

                                    var12_13 = false;
                                    var1_1 = null;
                                }
                                if (var1_1 == null) break block25;
                                var7_8 = Locale.ROOT;
                                var1_1 = var1_1.toUpperCase((Locale)var7_8);
                                Intrinsics.g(var1_1, (String)var6_7);
                                if (var1_1 != null) break block26;
                            }
                            var1_1 = "";
                        }
                        if (var2_3 /* !! */  != null) {
                            var2_3 /* !! */  = var2_3 /* !! */ ;
                            var4_5 /* !! */  = CollectionsKt.U0(var2_3 /* !! */ );
                        }
                        if (!(var5_6 = TextUtils.isEmpty((CharSequence)var1_1)) && var4_5 /* !! */  != null) {
                            var4_5 /* !! */ .add(var1_1);
                        }
                        var1_1 = k.a;
                        if (var4_5 /* !! */  == null || (var2_3 /* !! */  = CollectionsKt.U0(var4_5 /* !! */  = (Collection)var4_5 /* !! */ )) == null) {
                            var2_3 /* !! */  = new ArrayList<E>();
                        }
                        var6_7 = d.a;
                        var6_7 = super.c();
                        var12_13 = var1_1.a(var2_3 /* !! */ , (List)var6_7);
                        break block27;
lbl74:
                        // 1 sources

                        var12_13 = false;
                        var1_1 = null;
                    }
                    var1_1 = var12_13;
                    var1_1 = Result.constructor-impl(var1_1);
                    break block23;
                }
            }
            var2_3 /* !! */  = Result.Companion;
            var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        }
        var2_3 /* !! */  = Result.exceptionOrNull-impl(var1_1);
        if (var2_3 /* !! */  == null) {
            return (Boolean)var1_1;
        }
        var1_1 = Boolean.FALSE;
        return (Boolean)var1_1;
    }

    public final void e(MbAdPlansBean object) {
        Object object2 = f.a.c();
        String string2 = null;
        String string3 = object != null ? ((MbAdPlansBean)object).getGenre() : null;
        String string4 = "ad_plan_genre";
        ((MMKV)object2).putString(string4, string3);
        a a9 = oi.a.a;
        object2 = d.class.getSimpleName();
        if (object != null) {
            string2 = ((MbAdPlansBean)object).getGenre();
        }
        object = new StringBuilder();
        ((StringBuilder)object).append((String)object2);
        ((StringBuilder)object).append(" --> saveGenre() --> genre = ");
        ((StringBuilder)object).append(string2);
        String string5 = ((StringBuilder)object).toString();
        oi.a.c(a9, string5, 0, false, 6, null);
    }
}

