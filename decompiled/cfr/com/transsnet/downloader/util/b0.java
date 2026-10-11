/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class b0 {
    public static final b0 a;

    static {
        b0 b02;
        a = b02 = new b0();
    }

    private b0() {
    }

    /*
     * Unable to fully structure code
     */
    public final int a(String var1_1) {
        block4: {
            block8: {
                block5: {
                    block6: {
                        block7: {
                            var2_2 = 0;
                            if (var1_1 == null || (var3_3 = StringsKt.q0((CharSequence)var1_1)) != 0) break block4;
                            var1_1 = StringsKt.n1((CharSequence)var1_1).toString();
                            var4_4 = Locale.ROOT;
                            var1_1 = var1_1.toUpperCase((Locale)var4_4);
                            var4_4 = "toUpperCase(...)";
                            Intrinsics.g(var1_1, (String)var4_4);
                            var3_3 = var1_1.hashCode();
                            var5_5 = 1625;
                            if (var3_3 == var5_5) break block5;
                            var5_5 = 1687;
                            if (var3_3 == var5_5) break block6;
                            var5_5 = 1718;
                            if (var3_3 == var5_5) break block7;
                            var5_5 = 1811;
                            if (var3_3 != var5_5 || (var3_3 = (int)var1_1.equals(var4_4 = "8K")) == 0) ** GOTO lbl-1000
                            var3_3 = 4320;
                            var4_4 = var3_3;
                            break block8;
                        }
                        var4_4 = "5K";
                        var3_3 = (int)var1_1.equals(var4_4);
                        if (var3_3 == 0) ** GOTO lbl-1000
                        var3_3 = 2880;
                        var4_4 = var3_3;
                        break block8;
                    }
                    var4_4 = "4K";
                    var3_3 = (int)var1_1.equals(var4_4);
                    if (var3_3 == 0) ** GOTO lbl-1000
                    var3_3 = 2160;
                    var4_4 = var3_3;
                    break block8;
                }
                var4_4 = "2K";
                var3_3 = (int)var1_1.equals(var4_4);
                if (var3_3 != 0) {
                    var3_3 = 1440;
                    var4_4 = var3_3;
                } else lbl-1000:
                // 4 sources

                {
                    var3_3 = 0;
                    var4_4 = null;
                }
            }
            if (var4_4 != null) {
                return var4_4.intValue();
            }
            var4_4 = "P";
            if ((var1_1 = StringsKt.v(StringsKt.J0((String)var1_1, (CharSequence)var4_4))) != null) {
                var2_2 = var1_1.intValue();
            }
        }
        return var2_2;
    }
}

