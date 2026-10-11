/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json.b;

import com.transsion.json.b.a;
import com.transsion.json.b.g;
import com.transsion.json.b.n;
import com.transsion.json.k;
import java.util.Map;

public class i
extends a {
    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object var1_1) {
        block16: {
            block15: {
                block14: {
                    var2_3 = this.b();
                    var3_4 = var2_3.x();
                    var1_1 = (Map)var1_1;
                    try {
                        var4_5 = this.b();
                        var4_5 = var4_5.H();
                        var5_6 = var1_1.keySet();
                        var5_6 = var5_6.iterator();
lbl9:
                        // 2 sources

                        while (var6_7 = var5_6.hasNext()) {
                            var7_8 /* !! */  = var5_6.next();
                            var8_9 = null;
                            if (var7_8 /* !! */  == null) break block14;
                            var9_10 = var7_8 /* !! */ .toString();
                            break block15;
                        }
                        ** GOTO lbl61
                    }
                    catch (Exception var1_2) {
                        break block16;
                    }
                }
                var10_11 = false;
                var9_10 = null;
            }
            var3_4.a((String)var9_10);
            if (var7_8 /* !! */  != null) {
                var9_10 = var7_8 /* !! */ .toString();
            } else {
                var10_11 = false;
                var9_10 = null;
            }
            var11_12 = var1_1.get(var7_8 /* !! */ );
            var10_11 = var2_3.o((String)var9_10, var11_12);
            if (!var10_11) ** GOTO lbl58
            var9_10 = var1_1.get(var7_8 /* !! */ );
            var12_13 = (var9_10 = var2_3.a(null, var9_10)) instanceof g;
            if (!var12_13) ** GOTO lbl39
            var11_12 = var9_10;
            {
                block17: {
                    var11_12 = (g)var9_10;
                    var12_13 = (var11_12 = var11_12.a()).booleanValue();
                    if (var12_13) break block17;
lbl39:
                    // 2 sources

                    if (var12_13 = var4_5.e()) {
                        var11_12 = this.b();
                        var11_12.E();
                    }
                    var4_5.d();
                    if (var7_8 /* !! */  != null) {
                        var11_12 = this.b();
                        var13_14 = var7_8 /* !! */ .toString();
                        var11_12.u(var13_14);
                    } else {
                        var11_12 = this.b();
                        var11_12.u(null);
                    }
                }
                if (var7_8 /* !! */  != null) {
                    var8_9 = var7_8 /* !! */ .toString();
                    var4_5.b(var8_9);
                } else {
                    var4_5.b(null);
                }
                var7_8 /* !! */  = var1_1.get(var7_8 /* !! */ );
                ((n)var9_10).a(var7_8 /* !! */ );
lbl58:
                // 2 sources

                var3_4.d();
                ** GOTO lbl9
lbl61:
                // 1 sources

                var1_1 = this.b();
                var1_1.D();
                return;
            }
        }
        var4_5 = new Object[]{var3_4};
        var3_4 = String.format("%s: Error while trying to serialize.", var4_5);
        var2_3 = new k((String)var3_4, var1_2);
        throw var2_3;
    }
}

