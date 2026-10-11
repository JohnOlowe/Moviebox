/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.hatnea;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.hatnea.aatnhe;
import com.transsion.athena.hatnea.anateh;
import com.transsion.athena.hatnea.anehat;
import com.transsion.athena.taaneh.athena;
import com.transsion.athena.taaneh.ehatna;
import com.transsion.athena.taaneh.hatnea;
import com.transsion.ga.AthenaAnalytics;
import com.transsion.gslb.GslbSdk;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import k4.a;
import org.json.JSONArray;
import org.json.JSONObject;

public class aethna
extends anateh {
    private final String c;

    public aethna(Handler handler, String string2) {
        super(handler);
        this.c = string2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void a() {
        block38: {
            block37: {
                block35: {
                    block36: {
                        block34: {
                            var1_1 = null;
                            var2_2 = 1;
                            var3_3 = "opid";
                            var4_4 = "ins";
                            var5_7 = "vc";
                            var6_8 = "vn";
                            var7_9 = "pkg";
                            var8_10 = "";
                            var9_11 = AthenaAnalytics.J();
                            var10_12 = com.transsion.athena.taaneh.anehat.b(var9_11);
                            var11_13 = this.c;
                            var12_14 = StandardCharsets.UTF_8;
                            var13_15 = com.transsion.athena.config.data.model.anehat.a(var11_13.getBytes((Charset)var12_14));
                            var11_13 = new JSONArray();
                            var14_16 = 9999;
                            var15_17 = new JSONObject();
                            var16_18 /* !! */  = "appid";
                            var15_17 = var15_17.put((String)var16_18 /* !! */ , var14_16);
                            var16_18 /* !! */  = "hostid";
                            var15_17 = var15_17.put((String)var16_18 /* !! */ , var14_16);
                            var15_17 = var15_17.put((String)var7_9, var8_10);
                            var15_17 = var15_17.put((String)var6_8, var8_10);
                            var15_17 = var15_17.put(var5_7, var8_10);
                            var15_17 = var15_17.put((String)var4_4, var8_10);
                            var16_18 /* !! */  = "sdkv";
                            var17_19 = "3.1.1.4";
                            var15_17 = var15_17.put((String)var16_18 /* !! */ , var17_19);
                            var16_18 /* !! */  = "isfl";
                            var15_17 = var15_17.put((String)var16_18 /* !! */ , var10_12);
                            var16_18 /* !! */  = "cnt";
                            var15_17 = var15_17.put((String)var16_18 /* !! */ , var2_2);
                            var16_18 /* !! */  = "events";
                            var17_19 = new List<Object>();
                            var18_20 = this.c;
                            var12_14 = new JSONObject((String)var18_20);
                            var18_20 = var17_19.put(var12_14);
                            var18_20 = var15_17.put((String)var16_18 /* !! */ , var18_20);
                            {
                                catch (Exception v0) {
                                    var4_4 = Log.getStackTraceString(v0);
                                    com.transsion.athena.taaneh.aethna.b((String)var4_4);
                                    break block34;
                                }
                                try {
                                    var12_14 = var9_11.getPackageManager();
                                    var15_17 = var9_11.getPackageName();
                                    var16_18 /* !! */  = var15_17 == null ? var8_10 : var15_17;
                                    var7_9 = var18_20.put((String)var7_9, var16_18 /* !! */ );
                                    var16_18 /* !! */  = var12_14.getInstallerPackageName((String)var15_17);
                                    if (var16_18 /* !! */  == null) {
                                        var16_18 /* !! */  = var8_10;
                                    }
                                    var7_9.put((String)var4_4, var16_18 /* !! */ );
                                    var4_4 = var12_14.getPackageInfo((String)var15_17, 0);
                                    if (var4_4 != null) {
                                        var7_9 = var4_4.versionName;
                                        if (var7_9 == null) {
                                            var7_9 = var8_10;
                                        }
                                        var6_8 = var18_20.put((String)var6_8, var7_9);
                                        var19_21 = var4_4.versionCode;
                                        var4_4 = String.valueOf(var19_21);
                                        if (var4_4 == null) {
                                            var4_4 = var8_10;
                                        }
                                        var6_8.put(var5_7, var4_4);
                                    }
                                    ** GOTO lbl69
                                }
                                catch (Exception var4_5) {}
                                {
                                    var4_5.printStackTrace();
lbl69:
                                    // 2 sources

                                    var11_13.put(var18_20);
                                }
                            }
                        }
                        var18_20 = athena.a(var9_11, 0);
                        var5_7 = null;
                        try {
                            var4_4 = new JSONObject();
                            var6_8 = "channel";
                            var7_9 = ehanat.g();
                            if (var7_9 == null) {
                                var7_9 = var8_10;
                            }
                            var4_4 = var4_4.put((String)var6_8, var7_9);
                            var6_8 = com.transsion.athena.taaneh.anehat.b(var9_11, (String)var3_3);
                            if (var6_8 == null) {
                                var6_8 = var8_10;
                            }
                            var4_4 = var4_4.put((String)var3_3, var6_8);
                            var3_3 = "tsid";
                            var6_8 = "oneid";
                            if ((var6_8 = com.transsion.athena.taaneh.anehat.b(var9_11, (String)var6_8)) == null) {
                                var6_8 = var8_10;
                            }
                            var4_4 = var4_4.put((String)var3_3, var6_8);
                            var3_3 = "vaid";
                            var6_8 = ehatna.a();
                            if (var6_8 == null) {
                                var6_8 = var8_10;
                            }
                            var4_4 = var4_4.put((String)var3_3, var6_8);
                            var3_3 = new JSONObject();
                            var6_8 = "tz";
                            var7_9 = athena.b();
                            if (var7_9 == null) {
                                var7_9 = var8_10;
                            }
                            var3_3 = var3_3.put((String)var6_8, var7_9);
                            var6_8 = "gaid";
                            var7_9 = com.transsion.athena.taaneh.anehat.a();
                            if (var7_9 == null) {
                                var7_9 = var8_10;
                            }
                            var3_3 = var3_3.put((String)var6_8, var7_9);
                            var6_8 = "tuid";
                            var7_9 = ehanat.b();
                            if (var7_9 == null) {
                                var7_9 = var8_10;
                            }
                            var3_3 = var3_3.put((String)var6_8, var7_9);
                            var6_8 = "actype";
                            var20_22 = ehanat.c();
                            var3_3 = var3_3.put((String)var6_8, var20_22);
                            var6_8 = "osver";
                            var7_9 = hatnea.a();
                            if (var7_9 == null) {
                                var7_9 = var8_10;
                            }
                            var3_3 = var3_3.put((String)var6_8, var7_9);
                            var6_8 = "aver";
                            var7_9 = Build.VERSION.RELEASE;
                            if (var7_9 == null) {
                                var7_9 = var8_10;
                            }
                            var3_3 = var3_3.put((String)var6_8, var7_9);
                            var6_8 = "build";
                            var7_9 = Build.DISPLAY;
                            if (var7_9 == null) {
                                var7_9 = var8_10;
                            }
                            var3_3 = var3_3.put((String)var6_8, var7_9);
                            var6_8 = "lang";
                            var7_9 = Locale.getDefault();
                            if ((var7_9 = var7_9.getLanguage()) == null) {
                                var7_9 = var8_10;
                            }
                            var3_3 = var3_3.put((String)var6_8, var7_9);
                            var6_8 = "brand";
                            var7_9 = Build.BRAND;
                            if (var7_9 == null) {
                                var7_9 = var8_10;
                            }
                            var3_3 = var3_3.put((String)var6_8, var7_9);
                            var6_8 = "model";
                            var7_9 = Build.MODEL;
                            if (var7_9 == null) {
                                var7_9 = var8_10;
                            }
                            var3_3 = var3_3.put((String)var6_8, var7_9);
                            var6_8 = "net";
                            var20_22 = com.transsion.athena.taaneh.aatnhe.b(var9_11);
                            var3_3 = var3_3.put((String)var6_8, var20_22);
                            var6_8 = "uts";
                            var21_23 = System.currentTimeMillis();
                            var3_3 = var3_3.put((String)var6_8, var21_23);
                            var6_8 = "try";
                            var3_3 = var3_3.put((String)var6_8, 0);
                            var6_8 = "mcc";
                            var7_9 = athena.f(var9_11);
                            if (var7_9 == null) {
                                var7_9 = var8_10;
                            }
                            var3_3 = var3_3.put((String)var6_8, var7_9);
                            var6_8 = "mnc";
                            var7_9 = athena.g(var9_11);
                            if (var7_9 == null) {
                                var7_9 = var8_10;
                            }
                            var3_3 = var3_3.put((String)var6_8, var7_9);
                            var6_8 = "ekey";
                            var7_9 = var4_4.toString();
                            var3_3 = var3_3.put((String)var6_8, var7_9);
                            var6_8 = "appids";
                            var3_3 = var3_3.put((String)var6_8, var11_13);
                            var6_8 = ehanat.h();
                            if (var6_8 == null || (var20_22 = var6_8.length()) <= 0) break block35;
                            var7_9 = var6_8.toString();
                            var11_13 = StandardCharsets.UTF_8;
                            var7_9 = var7_9.getBytes((Charset)var11_13);
                            var20_22 = ((Object)var7_9).length;
                            var23_24 = 2000;
                            var12_14 = "cparam";
                            if (var20_22 <= var23_24) break block36;
                            var6_8 = Locale.getDefault();
                            var11_13 = "custom param is too long,limit is 2000 bytes(now is %d bytes)";
                            var7_9 = var20_22;
                            var24_25 = 1;
                            var16_18 /* !! */  = new Object[var24_25];
                            var16_18 /* !! */ [0] = var7_9;
                            var6_8 = String.format((Locale)var6_8, (String)var11_13, var16_18 /* !! */ );
                            com.transsion.athena.taaneh.aethna.b((String)var6_8);
                            var7_9 = new JSONObject();
                            var11_13 = "errorMsg";
                            var7_9.put((String)var11_13, var6_8);
                            var6_8 = var7_9.toString();
                            var4_4.put((String)var12_14, var6_8);
                            break block35;
                        }
                        catch (Exception var4_6) {
                            break block37;
                        }
                    }
                    var6_8 = var6_8.toString();
                    var4_4.put((String)var12_14, var6_8);
                }
                if ((var19_21 = (int)ehanat.C) != 0) {
                    var4_4 = "iid";
                    var6_8 = var18_20 == null ? var8_10 : var18_20;
                    var3_3.put((String)var4_4, var6_8);
                }
                var4_4 = var3_3.toString();
                var3_3 = StandardCharsets.UTF_8;
                var15_17 = var4_4 = (Object)var4_4.getBytes((Charset)var3_3);
                break block38;
            }
            var4_4 = Log.getStackTraceString(var4_6);
            com.transsion.athena.taaneh.aethna.b((String)var4_4);
            var24_26 = false;
            var15_17 = null;
        }
        var19_21 = TextUtils.isEmpty((CharSequence)var18_20);
        if (var19_21 != 0) {
            var18_20 = com.transsion.athena.taaneh.anehat.a();
        }
        if ((var19_21 = TextUtils.isEmpty((CharSequence)var18_20)) != 0) {
            var4_4 = AthenaAnalytics.J();
            var18_20 = athena.b((Context)var4_4);
        }
        var4_4 = new StringBuilder();
        var4_4.append((String)var18_20);
        var18_20 = "_";
        var4_4.append((String)var18_20);
        var2_2 = com.transsion.athena.data.athena.b();
        var4_4.append(var2_2);
        var4_4 = var4_4.toString();
        var2_2 = (int)TextUtils.isEmpty(null);
        if (var2_2 != 0) {
            var18_20 = ehanat.o();
            var25_27 = true;
            var18_20 = GslbSdk.getDomain((String)var18_20, var25_27);
        } else {
            var25_28 = true;
            var18_20 = GslbSdk.getDomain(ehanat.b(null), var25_28);
        }
        var12_14 = var18_20;
        var2_2 = 9999;
        var18_20 = var2_2;
        var17_19 = Collections.singletonList(var18_20);
        var26_29 = 1;
        var4_4 = anehat.a((String)var12_14, (byte[])var15_17, var26_29, var17_19, var13_15, (String)var4_4);
        var2_2 = var4_4.a;
        if (var2_2 == 0) {
            var4_4 = k4.a.a(var9_11);
            var1_1 = "gdpr_close";
            var4_4.g(var1_1, var8_10);
        } else {
            var4_4 = ((aatnhe)var4_4.b).d;
            var2_2 = 1;
            var18_20 = new Object[var2_2];
            var18_20[0] = var4_4;
            var4_4 = "PostGdprEventTask requestByPost error : %s";
            com.transsion.athena.taaneh.aethna.b((String)var4_4, (Object[])var18_20);
        }
        if (var10_12) {
            var4_4 = k4.a.a(var9_11);
            var1_1 = "first_launch";
            var18_20 = "false";
            var4_4.g(var1_1, (String)var18_20);
        }
    }

    protected String c() {
        return "GDPR";
    }
}

