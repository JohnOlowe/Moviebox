/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.aethna.anehat;

import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.transsion.athena.aethna.aethna;
import com.transsion.athena.config.data.model.TidConfigBean;
import com.transsion.athena.config.data.model.anehat;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.config.data.model.enatha;
import com.transsion.athena.hatnea.atenha;
import com.transsion.athena.hatnea.athaen;
import com.transsion.ga.AthenaAnalytics;
import com.transsion.ga.anateh;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class athena {
    private static volatile athena a;
    private com.transsion.athena.aethna.anehat.aethna.athena b;
    private com.transsion.athena.config.data.model.anateh c;

    private athena(com.transsion.athena.aethna.anehat.aethna.athena athena2) {
        com.transsion.athena.config.data.model.anateh anateh2;
        this.c = anateh2 = new com.transsion.athena.config.data.model.anateh();
        this.b = athena2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static athena a(com.transsion.athena.aethna.anehat.aethna.athena athena2) {
        Object object = a;
        if (object != null) return a;
        object = athena.class;
        synchronized (object) {
            try {
                athena athena3 = a;
                if (athena3 != null) return a;
                a = athena3 = new athena(athena2);
                return a;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c() {
        block10: {
            block7: {
                block9: {
                    block8: {
                        try {
                            var1_1 = this.b;
                            var1_1.getClass();
                            var1_1 = "63D4BEBEBC7ABCA4BC6A796B6AB06B766A6C7D706B6B756F70B07B6F71A4A5AEBCB2D4BEBEBC6A69BCA4BC7A6B69B16A796B6AB06B767D72726A6C65B07B6F71BCB2D4BEBEBC6A7BBCA4BC7A6B7BB16A796B6AB06B767D72726A6C65B07B6F71BCB2D4BEBEBC6F69BCA4BC7A6B69B06B767D72726A6C65B07B6F71BCB2D4BEBEBC6F7BBCA4BC7A6B7BB06B767D72726A6C65B07B6F71BCB2D4BEBEBC7BBCA4BCAF726F777B6F7078AF68A8AF696E726F7D7A7B6F7078BCB2D4BEBEBC77BCA4BCAF726F777B6F7078AF68ADAF6B797B6C796ABCB2D4BEBEBC69BCA4BCAF7D6A7679707DAF7B76797B736E6F75706AAF68ACAF696E726F7D7ABCB2D4BEBEBC787BBCA4BC68AEAC7BBCB2D4BEBEBC787ABCA4BC68AEAC7ABCB2D4BEBEBC7879BCA4BC68AEAC79BCB2D4BEBEBC7568BCA4BC7D7C7B7A79787776757473AD71706F6EBCB2D4BEBEBC67BCA4BCABA7ADA899A99B9CAD9CA5A6AC9BAEABA9AEADAB99A9ACADA8A79D9D98A9AA9DBCD461D4D4";
                            var1_1 = anehat.a((String)var1_1);
                            if (var1_1 == null) {
                                var1_1 = "";
                                break block7;
                            }
                            var2_5 = 0;
                            var3_6 = null;
lbl12:
                            // 2 sources

                            while (var2_5 < (var4_7 = ((Object)var1_1).length)) {
                                var4_7 = (char)var1_1[var2_5];
                                break block8;
                            }
                            break block9;
                        }
                        catch (Throwable var1_2) {
                            break block10;
                        }
                        catch (Exception var1_3) {
                            ** GOTO lbl-1000
                        }
                    }
                    var4_7 = (byte)(222 - var4_7);
                    var1_1[var2_5] = var4_7;
                    ++var2_5;
                    ** GOTO lbl12
                }
                var1_1 = var3_6 = new String((byte[])var1_1);
            }
            ehanat.c((String)var1_1);
            var1_1 = this.b;
            var3_6 = ehanat.j;
            var1_1.a((String)var3_6);
            var1_1 = this.b;
            var3_6 = ehanat.m;
            var1_1.a((byte[])var3_6);
            return;
lbl-1000:
            // 1 sources

            {
                var3_6 = Log.getStackTraceString(var1_3);
                com.transsion.athena.taaneh.aethna.b((String)var3_6);
                var3_6 = "initSDKConfig";
                anateh.a((String)var3_6, var1_3);
                var1_4 = this.b;
                var3_6 = ehanat.j;
                var1_4.a((String)var3_6);
                var1_4 = this.b;
            }
            var3_6 = ehanat.m;
            var1_4.a((byte[])var3_6);
            return;
        }
        var3_6 = this.b;
        var5_8 = ehanat.j;
        var3_6.a((String)var5_8);
        var3_6 = this.b;
        var5_8 = ehanat.m;
        var3_6.a((byte[])var5_8);
        throw var1_2;
    }

    public com.transsion.athena.config.data.model.aethna a(long l8) {
        com.transsion.athena.config.data.model.aethna aethna2 = new com.transsion.athena.config.data.model.aethna();
        com.transsion.athena.config.data.model.anateh anateh2 = this.c;
        Object object = anateh2.a(l8);
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (bl) {
            boolean bl2 = true;
            object = ehanat.a(bl2);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        object = ehanat.h;
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        aethna2.a = object;
        aethna2.b = object = this.e();
        aethna2.c = l8 = this.c.b().f();
        return aethna2;
    }

    public List a() {
        return this.c.a();
    }

    public void a(int n8) {
        int n9;
        List list2 = this.c.a();
        Object object = list2.iterator();
        while ((n9 = object.hasNext()) != 0) {
            com.transsion.athena.config.data.model.athena athena2 = (com.transsion.athena.config.data.model.athena)object.next();
            n9 = athena2.b();
            if (n9 != n8) continue;
            return;
        }
        object = new com.transsion.athena.config.data.model.athena();
        ((com.transsion.athena.config.data.model.athena)object).a(n8);
        list2.add(object);
    }

    public void a(Handler object, aethna aethna2) {
        Object object2;
        int n8;
        boolean bl = ehanat.r();
        if (!bl) {
            return;
        }
        enatha enatha2 = this.c.b();
        boolean bl2 = enatha2.a(n8 = 32);
        if (bl2) {
            object2 = com.transsion.athena.hatnea.athena.a();
            atenha atenha2 = new atenha((Handler)object, enatha2, aethna2);
            ((com.transsion.athena.hatnea.athena)object2).a(atenha2);
        }
        object = this.c.a().iterator();
        while (bl2 = object.hasNext()) {
            boolean bl3;
            long l8;
            object2 = (com.transsion.athena.config.data.model.athena)object.next();
            int n9 = ((com.transsion.athena.config.data.model.athena)object2).e();
            if (n9 > 0) {
                l8 = n9;
                long l9 = 3600000L;
                l8 *= l9;
            } else {
                l8 = enatha2.c();
            }
            if (!(bl3 = ((com.transsion.athena.config.data.model.athena)object2).a(l8, n8))) continue;
            com.transsion.athena.hatnea.athena athena2 = com.transsion.athena.hatnea.athena.a();
            athaen athaen2 = new athaen((com.transsion.athena.config.data.model.athena)object2, l8, aethna2);
            athena2.a(athaen2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(com.transsion.athena.config.data.model.athena var1_1, String var2_2) {
        block35: {
            var3_3 = var1_1;
            var4_7 = "cfg";
            var5_8 = "data";
            var6_9 = "url_config";
            var7_10 = "offline";
            var8_11 = "interval";
            var9_12 = "url";
            var10_13 = "ver";
            var11_14 = "frq";
            var12_15 = "ur";
            var13_16 = "iw";
            var14_17 = "s";
            var15_18 = "gpct";
            var16_19 = "num";
            var17_20 = "upct";
            var18_21 = "gmax";
            var19_22 = "pr";
            var20_23 = "gmin";
            var21_24 = "stats";
            var22_25 = "cv";
            var23_26 = var11_14;
            try {
                var24_27 = var12_15;
                var12_15 = var2_2;
                var11_14 = new JSONObject(var2_2);
                var25_28 = var11_14.has((String)var10_13);
                if (var25_28 != 0) {
                    var26_29 = var13_16;
                    var27_30 = var11_14.getLong((String)var10_13);
                    var1_1.c(var27_30);
                } else {
                    var26_29 = var13_16;
                }
                var29_31 = var11_14.has((String)var9_12);
                if (var29_31) {
                    var9_12 = var11_14.getString((String)var9_12);
                    var3_3.e((String)var9_12);
                }
                if ((var30_32 = var11_14.has(var8_11)) != 0) {
                    var31_33 = var11_14.getInt(var8_11);
                    var3_3.c(var31_33);
                }
                if ((var31_33 = (int)var11_14.has((String)var7_10)) != 0) {
                    var32_34 = var11_14.getInt((String)var7_10);
                    var3_3.d(var32_34);
                }
                if ((var32_34 = (int)var11_14.has((String)var6_9)) != 0) {
                    var6_9 = var11_14.getString((String)var6_9);
                    var3_3.c((String)var6_9);
                }
                if ((var33_35 = var11_14.has((String)var5_8)) != 0 && (var33_35 = (var5_8 = var11_14.getJSONArray((String)var5_8)).length()) > 0) {
                    var33_35 = 0;
                    var6_9 = null;
                    var7_10 = var5_8.getJSONObject(0);
                    var7_10 = var7_10.getJSONObject((String)var4_7);
                    var31_33 = 0;
                    var8_11 = null;
                }
                ** GOTO lbl-1000
            }
            catch (Exception var3_4) {
                var4_7 = this;
                break block35;
            }
            while (true) {
                if (var31_33 < (var30_32 = var5_8.length())) {
                    var9_12 = var5_8.getJSONObject(var31_33);
                    var9_12 = var9_12.getJSONObject((String)var4_7);
                    var10_13 = var5_8.getJSONObject(var31_33);
                    var12_15 = "tids";
                    var10_13 = var10_13.getJSONArray(var12_15);
                    var12_15 = null;
                } else lbl-1000:
                // 2 sources

                {
                    var42_42 = var11_14;
                    var3_3 = "table";
                    var4_7 = var11_14;
                    var48_47 = var11_14.has((String)var3_3);
                    if (var48_47 != 0) {
                        var3_3 = "table";
                        var3_3 = var11_14.getJSONObject((String)var3_3);
                        var4_7 = var1_1.j();
                        var4_7 = var4_7.iterator();
                        while ((var57_54 = (int)var4_7.hasNext()) != 0) {
                            var5_8 = var4_7.next();
                            var5_8 = (TidConfigBean)var5_8;
                            var35_37 = var5_8.getTid();
                            var6_9 = String.valueOf(var35_37);
                            var7_10 = "";
                            var32_34 = (var6_9 = var3_3.optString((String)var6_9, (String)var7_10)).length();
                            if (var32_34 <= 0) continue;
                            var5_8.setEvent((String)var6_9);
                        }
                    }
                    var4_7 = this;
                    try {
                        var3_3 = this.c;
                        var57_54 = com.transsion.athena.data.athena.b();
                        var3_3 = var3_3.a(var57_54);
                        if (var3_3 == null) {
                            return;
                        }
                        var58_55 = var3_3.i();
                        ehanat.a(var58_55);
                        return;
                    }
                    catch (Exception var3_5) {
                        // empty catch block
                        break;
                    }
                }
                for (var25_28 = 0; var25_28 < (var34_36 = var10_13.length()); ++var25_28) {
                    var13_16 = var7_10;
                    var35_37 = var10_13.getLong(var25_28);
                    var37_38 = var3_3.a(var35_37);
                    if (var37_38 == null) {
                        var38_39 = var4_7;
                        var4_7 = new Iterator<E>();
                        var4_7.setTid(var35_37);
                        var3_3.a((TidConfigBean)var4_7);
                        var37_38 = var4_7;
                    } else {
                        var38_39 = var4_7;
                    }
                    var6_9 = var13_16;
                    var39_40 = 0;
                    var4_7 = null;
                    var32_34 = var13_16.optInt((String)var22_25, 0);
                    var39_40 = var9_12.has((String)var22_25);
                    if (var39_40 != 0) {
                        var32_34 = var9_12.getInt((String)var22_25);
                    }
                    var4_7 = var37_38.getTidConfig();
                    var40_41 = 60000L;
                    var13_16 = var22_25;
                    var42_42 = var11_14;
                    var43_43 = var32_34;
                    if (var32_34 <= 0) ** GOTO lbl-1000
                    var43_43 *= var40_41;
lbl-1000:
                    // 2 sources

                    {
                        var4_7.b(var43_43);
                        var39_40 = 0;
                        var4_7 = null;
                        var32_34 = var6_9.optInt(var20_23, 0);
                        var39_40 = var9_12.has(var20_23);
                        if (var39_40 != 0) {
                            var32_34 = var9_12.getInt(var20_23);
                        }
                        var4_7 = var37_38.getTidConfig();
                        var4_7.c(var32_34);
                        var39_40 = 100;
                        var39_40 = var6_9.optInt(var18_21, var39_40);
                        var32_34 = (int)var9_12.has(var18_21);
                        if (var32_34 != 0) {
                            var39_40 = var9_12.getInt(var18_21);
                        }
                        var7_10 = var37_38.getTidConfig();
                        var7_10.b(var39_40);
                        var39_40 = 0;
                        var4_7 = null;
                        var32_34 = var6_9.optInt(var16_19, 0);
                        var39_40 = (int)var9_12.has(var16_19);
                        if (var39_40 != 0) {
                            var32_34 = var9_12.getInt(var16_19);
                        }
                        var4_7 = var37_38.getTidConfig();
                        var4_7.e(var32_34);
                        var39_40 = 10;
                        var39_40 = var6_9.optInt(var14_17, var39_40);
                        var32_34 = (int)var9_12.has(var14_17);
                        if (var32_34 != 0) {
                            var39_40 = var9_12.getInt(var14_17);
                        }
                        var7_10 = var37_38.getTidConfig();
                    }
                    var43_43 = (long)var39_40 * var40_41;
                    {
                        var7_10.d(var43_43);
                        var4_7 = var26_29;
                        var32_34 = 0;
                        var7_10 = null;
                        var45_44 = var6_9.optInt((String)var26_29, 0);
                        var32_34 = (int)var9_12.has((String)var26_29);
                        if (var32_34 != 0) {
                            var45_44 = var9_12.getInt((String)var26_29);
                        }
                        var7_10 = var37_38.getTidConfig();
                        var7_10.f(var45_44);
                        var32_34 = 100;
                        var22_25 = var24_27;
                        var32_34 = var6_9.optInt((String)var24_27, var32_34);
                        var46_45 = var9_12.has((String)var24_27);
                        if (var46_45 != 0) {
                            var32_34 = var9_12.getInt((String)var24_27);
                        }
                        var11_14 = var37_38.getTidConfig();
                        var11_14.j(var32_34);
                        var7_10 = var23_26;
                        var46_45 = 0;
                        var11_14 = null;
                        var47_46 = var6_9.optInt((String)var23_26, 0);
                        var46_45 = var9_12.has((String)var23_26);
                        if (var46_45 != 0) {
                            var47_46 = var9_12.getInt((String)var23_26);
                        }
                        var11_14 = var37_38.getTidConfig();
                        var48_47 = var47_46 * 60;
                        var26_29 = var4_7;
                    }
                    var49_48 = var48_47;
                    var51_49 = 1000L;
                    var11_14.a(var49_48 *= var51_49);
                    var3_3 = var21_24;
                    var39_40 = 0;
                    var4_7 = null;
                    var46_45 = var6_9.optInt((String)var21_24, 0);
                    var39_40 = (int)var9_12.has((String)var21_24);
                    if (var39_40 != 0) {
                        var46_45 = var9_12.getInt((String)var21_24);
                    }
                    var4_7 = var37_38.getTidConfig();
                    var4_7.h(var46_45);
                    var4_7 = var19_22;
                    var46_45 = 0;
                    var11_14 = null;
                    var53_50 = var6_9.optInt((String)var19_22, 0);
                    var54_51 = var9_12.has((String)var19_22);
                    if (var54_51) {
                        var53_50 = var9_12.getInt((String)var19_22);
                    }
                    var21_24 = var3_3;
                    var46_45 = var53_50;
                    var3_3 = var37_38.getTidConfig();
                    var3_3.g(var53_50);
                    var48_47 = 1;
                    var11_14 = var17_20;
                    var55_52 = var6_9.optInt((String)var17_20, var48_47);
                    var53_50 = (int)var9_12.has((String)var17_20);
                    if (var53_50 != 0) {
                        var55_52 = var9_12.getInt((String)var17_20);
                    }
                    var48_47 = var55_52;
                    var17_20 = var4_7;
                    var4_7 = var37_38.getTidConfig();
                    var4_7.i(var55_52);
                    var3_3 = var15_18;
                    var39_40 = 1;
                    var39_40 = var6_9.optInt((String)var15_18, var39_40);
                    var56_53 = var9_12.has((String)var15_18);
                    if (var56_53) {
                        var39_40 = var9_12.getInt((String)var15_18);
                    }
                    var15_18 = var3_3;
                    var3_3 = var37_38.getTidConfig();
                    var3_3.d(var39_40);
                    var3_3 = var1_1;
                    var23_26 = var7_10;
                    var24_27 = var22_25;
                    var22_25 = var13_16;
                    var19_22 = var17_20;
                    var4_7 = var38_39;
                    var7_10 = var6_9;
                    var17_20 = var11_14;
                    var11_14 = var42_42;
                    var33_35 = 0;
                    var6_9 = null;
                }
                var38_39 = var4_7;
                var6_9 = var7_10;
                var13_16 = var22_25;
                var42_42 = var11_14;
                var11_14 = var17_20;
                var17_20 = var19_22;
                var7_10 = var23_26;
                var22_25 = var24_27;
                ++var31_33;
                var3_3 = var1_1;
                var22_25 = var13_16;
                var7_10 = var6_9;
                var17_20 = var11_14;
                var11_14 = var42_42;
                var33_35 = 0;
                var6_9 = null;
            }
        }
        com.transsion.athena.taaneh.aethna.b(Log.getStackTraceString((Throwable)var3_6));
        var5_8 = "updateAppConfig";
        anateh.a((String)var5_8, (Throwable)var3_6);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(String object) {
        Exception exception2;
        String string2;
        block11: {
            long l8;
            long l9;
            JSONObject jSONObject;
            Object object2;
            string2 = "dlt";
            String string3 = "tz";
            String string4 = "delays";
            String string5 = "ver";
            String string6 = "p";
            String string7 = "networks";
            try {
                object2 = this.c;
                object2 = ((com.transsion.athena.config.data.model.anateh)object2).b();
                jSONObject = new JSONObject((String)object);
                object = "cv";
                l9 = jSONObject.getLong((String)object);
                l8 = 3600000L;
            }
            catch (Exception exception2) {
                break block11;
            }
            ((enatha)object2).d(l9 *= l8);
            object = "threshold";
            l9 = jSONObject.getLong((String)object);
            ((enatha)object2).e(l9);
            object = "once";
            int n8 = jSONObject.getInt((String)object);
            int n9 = 1;
            if (n8 == n9) {
                n8 = n9;
            } else {
                n8 = 0;
                object = null;
            }
            ((enatha)object2).b(n8 != 0);
            n8 = jSONObject.has(string7);
            if (n8 != 0) {
                object = jSONObject.getJSONObject(string7);
                string7 = "url";
                string7 = object.getString(string7);
                ((enatha)object2).c(string7);
                string7 = "tids";
                object = object.getJSONObject(string7);
                ((enatha)object2).b((JSONObject)object);
            }
            if ((n8 = jSONObject.has(string6)) != 0) {
                object = jSONObject.getJSONArray(string6);
                ((enatha)object2).a((JSONArray)object);
            }
            if ((n8 = jSONObject.has(string5)) != 0) {
                long l10 = jSONObject.getLong(string5);
                ((enatha)object2).f(l10);
            }
            if ((n8 = jSONObject.has(string4)) != 0) {
                object = jSONObject.getString(string4);
                string4 = ",";
                object = object.split(string4);
                string4 = object[0];
                int n10 = Integer.parseInt(string4);
                object = object[n9];
                n8 = Integer.parseInt((String)object);
                ((enatha)object2).a(n10, n8);
            }
            if ((n8 = jSONObject.has(string3)) != 0) {
                object = jSONObject.getString(string3);
                ((enatha)object2).b((String)object);
            }
            if ((n8 = jSONObject.has(string2)) != 0) {
                n8 = jSONObject.getInt(string2);
                ((enatha)object2).d(n8);
            }
            object = "geo";
            int n11 = 6;
            n8 = jSONObject.optInt((String)object, n11);
            ((enatha)object2).b(n8);
            return;
        }
        com.transsion.athena.taaneh.aethna.b(Log.getStackTraceString(exception2));
        string2 = "updateGlobalConfig";
        anateh.a(string2, exception2);
    }

    public void a(List list2) {
        this.c.a(list2);
    }

    public com.transsion.athena.config.data.model.anateh b() {
        return this.c;
    }

    public List b(int n8) {
        int n9 = -1;
        if (n8 == n9) {
            return this.c.c();
        }
        com.transsion.athena.config.data.model.anateh anateh2 = this.c;
        com.transsion.athena.config.data.model.athena athena2 = anateh2.a(n8);
        if (athena2 != null) {
            return athena2.j();
        }
        return Collections.emptyList();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d() {
        Exception exception2;
        block5: {
            Object object;
            block4: {
                block3: {
                    try {
                        this.c();
                        object = this.b;
                        object = ((com.transsion.athena.aethna.anehat.aethna.athena)object).c();
                        object = com.transsion.athena.config.data.model.anateh.a((String)object);
                        if (object != null) break block3;
                        object = this.b;
                        Object object2 = this.c;
                        object2 = ((com.transsion.athena.config.data.model.anateh)object2).e();
                        ((com.transsion.athena.aethna.anehat.aethna.athena)object).b((String)object2);
                        break block4;
                    }
                    catch (Exception exception2) {
                        break block5;
                    }
                }
                this.c = object;
            }
            object = this.c;
            int n8 = com.transsion.athena.data.athena.b();
            object = ((com.transsion.athena.config.data.model.anateh)object).a(n8);
            if (object == null) {
                return;
            }
            long l8 = ((com.transsion.athena.config.data.model.athena)object).i();
            ehanat.a(l8);
            return;
        }
        String string2 = Log.getStackTraceString(exception2);
        com.transsion.athena.taaneh.aethna.b(string2);
    }

    public Pair e() {
        Object object = this.c.b().b();
        int n8 = anehat.b((Collection)object);
        if (n8 != 0) {
            long l8 = System.currentTimeMillis();
            long l9 = object.size();
            n8 = (int)(l8 % l9);
            Integer n9 = n8;
            object = (byte[])object.get(n8);
            Pair<Integer, Object> pair = new Pair<Integer, Object>(n9, object);
            return pair;
        }
        Integer n10 = 0;
        byte[] byArray = ehanat.n;
        object = new Pair(n10, byArray);
        return object;
    }

    public void f() {
        this.c.d();
        com.transsion.athena.aethna.anehat.aethna.athena athena2 = this.b;
        String string2 = this.c.e();
        athena2.b(string2);
    }

    public void g() {
        Object object = this.c.b();
        String string2 = com.transsion.athena.taaneh.athena.j(AthenaAnalytics.J());
        ((enatha)object).a(string2);
        ((enatha)object).a(true);
        object = this.b;
        string2 = this.c.e();
        ((com.transsion.athena.aethna.anehat.aethna.athena)object).b(string2);
    }

    public void h() {
        com.transsion.athena.aethna.anehat.aethna.athena athena2 = this.b;
        if (athena2 != null) {
            String string2 = this.c.e();
            athena2.b(string2);
        }
    }
}

