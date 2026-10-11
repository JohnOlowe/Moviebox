/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.utils;

import com.transsion.shorttv.bean.ShortTvItemType;
import com.transsion.shorttv.utils.a$a;
import hj.i;
import java.util.HashSet;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import ks.b;

public final class a {
    public static final a$a e;
    private final String a;
    private final HashSet b;
    private final HashSet c;
    private final HashSet d;

    static {
        a$a a$a;
        e = a$a = new a$a(null);
    }

    public a(String hashSet) {
        Intrinsics.h(hashSet, "pageName");
        this.a = hashSet;
        this.b = hashSet = new HashSet();
        this.c = hashSet = new HashSet();
        this.d = hashSet = new HashSet();
    }

    public static /* synthetic */ void b(a a9, String string2, String string3, String string4, String string5, String string6, String string7, Boolean bl, String string8, Integer n8, String string9, long l8, Boolean bl2, String string10, int n9, Object object) {
        String string11;
        Integer n10;
        String string12;
        Boolean bl3;
        String string13;
        String string14;
        String string15;
        String string16;
        String string17;
        String string18;
        int n11 = n9;
        int n12 = n9 & 1;
        String string19 = null;
        if (n12 != 0) {
            n12 = 0;
            string18 = null;
        } else {
            string18 = string2;
        }
        int n13 = n11 & 2;
        if (n13 != 0) {
            n13 = 0;
            string17 = null;
        } else {
            string17 = string3;
        }
        int n14 = n11 & 4;
        if (n14 != 0) {
            n14 = 0;
            string16 = null;
        } else {
            string16 = string4;
        }
        int n15 = n11 & 8;
        if (n15 != 0) {
            n15 = 0;
            string15 = null;
        } else {
            string15 = string5;
        }
        int n16 = n11 & 0x10;
        if (n16 != 0) {
            n16 = 0;
            string14 = null;
        } else {
            string14 = string6;
        }
        int n17 = n11 & 0x20;
        if (n17 != 0) {
            n17 = 0;
            string13 = null;
        } else {
            string13 = string7;
        }
        int n18 = n11 & 0x40;
        if (n18 != 0) {
            n18 = 0;
            bl3 = null;
        } else {
            bl3 = bl;
        }
        int n19 = n11 & 0x80;
        if (n19 != 0) {
            n19 = 0;
            string12 = null;
        } else {
            string12 = string8;
        }
        int n20 = n11 & 0x100;
        if (n20 != 0) {
            n20 = 0;
            n10 = null;
        } else {
            n10 = n8;
        }
        int n21 = n11 & 0x200;
        if (n21 != 0) {
            n21 = 0;
            string11 = null;
        } else {
            string11 = string9;
        }
        int n22 = n11 & 0x400;
        long l9 = n22 != 0 ? 0L : l8;
        int n23 = n11 & 0x800;
        Boolean bl4 = n23 != 0 ? Boolean.FALSE : bl2;
        if ((n11 &= 0x1000) == 0) {
            string19 = string10;
        }
        string2 = string18;
        string3 = string17;
        string4 = string16;
        string5 = string15;
        string6 = string14;
        string7 = string13;
        bl = bl3;
        string8 = string12;
        n8 = n10;
        string9 = string11;
        l8 = l9;
        bl2 = bl4;
        string10 = string19;
        a9.a(string18, string17, string16, string15, string14, string13, bl3, string12, n10, string11, l9, bl4, string19);
    }

    public static /* synthetic */ void d(a a9, String string2, String string3, String string4, String string5, String string6, String string7, Boolean bl, Boolean bl2, String string8, Integer n8, String string9, Boolean bl3, String string10, int n9, Object object) {
        Boolean bl4;
        int n10 = n9;
        int n11 = n9 & 8;
        String string11 = n11 != 0 ? null : string5;
        n11 = n10 & 0x10;
        String string12 = n11 != 0 ? null : string6;
        n11 = n10 & 0x20;
        String string13 = n11 != 0 ? null : string7;
        n11 = n10 & 0x40;
        Boolean bl5 = n11 != 0 ? null : bl;
        n11 = n10 & 0x80;
        Boolean bl6 = n11 != 0 ? null : bl2;
        n11 = n10 & 0x100;
        String string14 = n11 != 0 ? null : string8;
        n11 = n10 & 0x200;
        Integer n12 = n11 != 0 ? null : n8;
        n11 = n10 & 0x400;
        String string15 = n11 != 0 ? null : string9;
        n11 = n10 & 0x800;
        Boolean bl7 = n11 != 0 ? (bl4 = Boolean.FALSE) : bl3;
        String string16 = (n10 &= 0x1000) != 0 ? null : string10;
        a9.c(string2, string3, string4, string11, string12, string13, bl5, bl6, string14, n12, string15, bl7, string16);
    }

    /*
     * Unable to fully structure code
     */
    public final void a(String var1_1, String var2_2, String var3_3, String var4_4, String var5_5, String var6_6, Boolean var7_7, String var8_8, Integer var9_9, String var10_10, long var11_11, Boolean var13_12, String var14_13) {
        block5: {
            block7: {
                block8: {
                    block6: {
                        var15_14 = this;
                        var16_15 = var3_3;
                        var17_16 = var4_4;
                        var18_17 = var9_9;
                        if (var1_1 == null || (var19_18 = var1_1.length()) == 0) break block5;
                        var20_19 = new LinkedHashMap<Object, Object>();
                        var21_20 = "";
                        var22_21 = var2_2 == null ? var21_20 : var2_2;
                        var23_22 = "item_type";
                        var20_19.put(var23_22, var22_21);
                        var22_21 = var16_15 == null ? var21_20 : var16_15;
                        var23_22 = "opt_type";
                        var20_19.put(var23_22, var22_21);
                        var22_21 = ShortTvItemType.OP_SUBJECTS_MOVIE.getValue();
                        var24_23 = Intrinsics.c(var3_3, var22_21);
                        if (!var24_23) break block6;
                        if (var17_16 == null) ** GOTO lbl-1000
                        var16_15 = var15_14.b;
                        var25_24 = var16_15.contains(var4_4);
                        var22_21 = var15_14.b;
                        var22_21.add(var4_4);
                        break block7;
                    }
                    var22_21 = ShortTvItemType.BANNER.getValue();
                    var24_23 = Intrinsics.c(var3_3, var22_21);
                    if (!var24_23) break block8;
                    if (var18_17 == null) ** GOTO lbl-1000
                    var16_15 = var15_14.c;
                    var25_24 = var16_15.contains(var18_17);
                    var22_21 = var15_14.c;
                    var22_21.add(var18_17);
                    break block7;
                }
                var22_21 = ShortTvItemType.OP_RANKING.getValue();
                var25_24 = Intrinsics.c(var3_3, var22_21);
                if (var25_24 && var17_16 != null) {
                    var16_15 = var15_14.d;
                    var25_24 = var16_15.contains(var4_4);
                    var22_21 = var15_14.d;
                    var22_21.add(var4_4);
                } else lbl-1000:
                // 3 sources

                {
                    var25_24 = false;
                    var16_15 = null;
                }
            }
            if (var25_24) {
                return;
            }
            if (var17_16 == null) {
                var17_16 = var21_20;
            }
            var16_15 = "subject_id";
            var20_19.put(var16_15, var17_16);
            var16_15 = var5_5 == null ? var21_20 : var5_5;
            var17_16 = "group_id";
            var20_19.put(var17_16, var16_15);
            if (var6_6 != null) {
                var21_20 = var6_6;
            }
            var20_19.put("ops", var21_20);
            var16_15 = String.valueOf(var7_7);
            var20_19.put("has_resource", var16_15);
            var16_15 = new StringBuilder();
            var17_16 = var8_8;
            var16_15.append(var8_8);
            var16_15 = var16_15.toString();
            var20_19.put("deeplink", var16_15);
            var16_15 = new StringBuilder();
            var16_15.append(var18_17);
            var16_15 = var16_15.toString();
            var20_19.put("position", var16_15);
            var16_15 = new StringBuilder();
            var17_16 = var10_10;
            var16_15.append(var10_10);
            var16_15 = var16_15.toString();
            var20_19.put("cover", var16_15);
            var17_16 = String.valueOf(var11_11);
            var20_19.put("browse_duration", var17_16);
            var16_15 = Boolean.TRUE;
            var17_16 = var13_12;
            var25_24 = Intrinsics.c(var13_12, var16_15);
            var16_15 = var25_24 != false ? "1" : "0";
            var20_19.put("builtin", var16_15);
            var16_15 = String.valueOf(var14_13);
            var17_16 = "tag";
            var20_19.put(var17_16, var16_15);
            ks.b.a.a();
            var16_15 = i.a;
            var16_15.D(var1_1, var20_19);
        }
    }

    public final void c(String string2, String string3, String string4, String string5, String string6, String string7, Boolean bl, Boolean bl2, String string8, Integer n8, String string9, Boolean bl3, String string10) {
        int n9;
        if (string2 != null && (n9 = string2.length()) != 0) {
            LinkedHashMap<Object, Object> linkedHashMap = new LinkedHashMap<Object, Object>();
            Object object = "";
            Object object2 = string3 == null ? object : string3;
            String string11 = "item_type";
            linkedHashMap.put(string11, object2);
            object2 = string4 == null ? object : string4;
            string11 = "opt_type";
            linkedHashMap.put(string11, object2);
            object2 = string5 == null ? object : string5;
            string11 = "subject_id";
            linkedHashMap.put(string11, object2);
            object2 = string6 == null ? object : string6;
            string11 = "group_id";
            linkedHashMap.put(string11, object2);
            if (string7 != null) {
                object = string7;
            }
            linkedHashMap.put("ops", object);
            object = String.valueOf(bl);
            linkedHashMap.put("has_resource", object);
            object = String.valueOf(bl2);
            linkedHashMap.put("check_in", object);
            object = new StringBuilder();
            object2 = string8;
            ((StringBuilder)object).append(string8);
            object = ((StringBuilder)object).toString();
            linkedHashMap.put("deeplink", object);
            object = new StringBuilder();
            object2 = n8;
            ((StringBuilder)object).append(n8);
            object = ((StringBuilder)object).toString();
            linkedHashMap.put("position", object);
            object = new StringBuilder();
            object2 = string9;
            ((StringBuilder)object).append(string9);
            object = ((StringBuilder)object).toString();
            linkedHashMap.put("cover", object);
            object = Boolean.TRUE;
            object2 = bl3;
            boolean bl4 = Intrinsics.c(bl3, object);
            object = bl4 ? "1" : "0";
            linkedHashMap.put("builtin", object);
            object = String.valueOf(string10);
            object2 = "tag";
            linkedHashMap.put(object2, object);
            ks.b.a.a();
            object = i.a;
            ((i)object).p(string2, linkedHashMap);
        }
    }
}

