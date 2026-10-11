/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.hatnea;

import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.transsion.athena.anateh.athena;
import com.transsion.athena.hatnea.aatnhe;
import com.transsion.athena.hatnea.aatnhe$athena;
import com.transsion.athena.hatnea.ehanat;
import com.transsion.athena.taaneh.aethna;
import com.transsion.gslb.GslbSdk;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONObject;

public class anehat {
    private static SSLSocketFactory a;

    private static athena a(byte[] byArray) {
        if (byArray == null) {
            return null;
        }
        athena athena2 = new athena(byArray);
        return athena2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static ehanat a(long var0, byte[] var2_1, int var3_2, com.transsion.athena.config.data.model.aethna var4_3) {
        block21: {
            block22: {
                var5_4 = var0;
                var7_5 = var3_2;
                var8_6 = var4_3;
                var9_7 = 0;
                var10_8 = null;
                var11_9 = true;
                var12_10 = "";
                var15_13 = "sdk_error";
                var14_12 = new aatnhe(var15_13);
                var16_14 = 2;
                var13_11 = new ehanat(var16_14, var14_12);
                var17_15 = -1;
                var18_16 = 0;
                var19_17 = null;
                try {
                    var21_19 = var4_3.a;
                    var21_19 = GslbSdk.getDomain((String)var21_19, var11_9);
                    var20_18 = new URL((String)var21_19);
                    var21_19 = var20_18.openConnection();
                    var21_19 = FirebasePerfUrlConnection.instrument(var21_19);
                    var21_19 = (URLConnection)var21_19;
                    var21_19 = (HttpURLConnection)var21_19;
                }
                catch (Throwable var22_27) {
                    break block21;
                }
                catch (Exception var22_28) {
                    // empty catch block
                    break block22;
                }
                var18_16 = var21_19 instanceof HttpsURLConnection;
                if (var18_16 != 0) {
                    block23: {
                        try {
                            var19_17 = anehat.a;
                            if (var19_17 != null || (var19_17 = com.transsion.athena.ehanat.athena.a()) == null) break block23;
                            anehat.a = var19_17 = var19_17.getSocketFactory();
                        }
                        catch (Throwable var22_20) {
                            var19_17 = var21_19;
                            break block21;
                        }
                        catch (Exception var22_21) {
                            var19_17 = var21_19;
                            break block22;
                        }
                    }
                    if ((var19_17 = anehat.a) != null) {
                        var23_36 = var21_19;
                        var23_36 = (HttpsURLConnection)var21_19;
                        var23_36.setSSLSocketFactory((SSLSocketFactory)var19_17);
                        var19_17 = var21_19;
                        var19_17 = (HttpsURLConnection)var21_19;
                        var23_36 = com.transsion.athena.ehanat.athena.a;
                        var19_17.setHostnameVerifier((HostnameVerifier)var23_36);
                    }
                }
                var18_16 = 20000;
                ((URLConnection)var21_19).setReadTimeout(var18_16);
                var18_16 = 30000;
                ((URLConnection)var21_19).setConnectTimeout(var18_16);
                ((URLConnection)var21_19).setDoOutput(var11_9);
                ((URLConnection)var21_19).setUseCaches(false);
                var19_17 = "POST";
                ((HttpURLConnection)var21_19).setRequestMethod((String)var19_17);
                ((HttpURLConnection)var21_19).setInstanceFollowRedirects(var11_9);
                var24_37 = var8_6.c;
                var26_38 = 1024L;
                var19_17 = var2_1;
                {
                    var28_39 = var2_1.length;
                    var29_40 = var28_39;
                    cfr_temp_0 = (var24_37 *= var26_38) - var29_40;
                    var9_7 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                    var31_41 = "1";
                    var23_36 = "zip";
                    var32_42 = "Accept-Encoding";
                    if (var9_7 <= 0) {
                        var10_8 = "gzip, deflate";
                        ((URLConnection)var21_19).setRequestProperty(var32_42, (String)var10_8);
                        ((URLConnection)var21_19).setRequestProperty((String)var23_36, (String)var31_41);
                        var10_8 = com.transsion.athena.config.data.model.anehat.b(var2_1);
                    } else {
                        var10_8 = "text/example";
                        ((URLConnection)var21_19).setRequestProperty(var32_42, (String)var10_8);
                        var10_8 = "0";
                        ((URLConnection)var21_19).setRequestProperty((String)var23_36, (String)var10_8);
                        var10_8 = var2_1;
                    }
                    var19_17 = "fixed";
                    ((URLConnection)var21_19).setRequestProperty((String)var19_17, (String)var31_41);
                    var31_41 = "record-id";
                    var19_17 = new StringBuilder();
                    var19_17.append(var5_4);
                    var19_17.append(var12_10);
                    var19_17 = var19_17.toString();
                    ((URLConnection)var21_19).setRequestProperty((String)var31_41, (String)var19_17);
                    var31_41 = "count";
                    var19_17 = new StringBuilder();
                    var19_17.append(var7_5);
                    var19_17.append(var12_10);
                    var12_10 = var19_17.toString();
                    ((URLConnection)var21_19).setRequestProperty((String)var31_41, var12_10);
                    var31_41 = "ver";
                    var12_10 = "3.1.1.4";
                    ((URLConnection)var21_19).setRequestProperty((String)var31_41, var12_10);
                    var31_41 = com.transsion.athena.aethna.athena.c();
                    var31_41 = var31_41.b(var5_4);
                    if (var31_41 != null) ** GOTO lbl-1000
                    var33_43 = new StringBuilder();
                    var8_6 = "requestByPost TidConfigBean ";
                    var33_43.append((String)var8_6);
                    var33_43.append(var5_4);
                    var22_22 = " is missing, maybe cancelled";
                    var33_43.append((String)var22_22);
                    var22_22 = var33_43.toString();
                    aethna.a((String)var22_22);
                    var22_22 = var13_11.b;
                    var22_22 = (aatnhe)var22_22;
                    var22_22.d = var34_32 = "tid not found";
                    ((HttpURLConnection)var21_19).disconnect();
                    return var13_11;
                }
lbl-1000:
                // 1 sources

                {
                    var31_41 = var31_41.getTidConfig();
                    var31_41.getClass();
                    var31_41 = var8_6.b;
                    var31_41 = var31_41.second;
                    var31_41 = (byte[])var31_41;
                    var31_41 = anehat.a((byte[])var31_41);
                    if (var31_41 != null) ** GOTO lbl-1000
                    var22_23 = var13_11.b;
                    var22_23 = (aatnhe)var22_23;
                    var22_23.d = var34_33 = "encrypt error";
                    ((HttpURLConnection)var21_19).disconnect();
                    return var13_11;
                }
lbl-1000:
                // 1 sources

                {
                    var10_8 = var31_41.b((byte[])var10_8);
                    var10_8 = Base64.encodeToString((byte[])var10_8, var16_14);
                    if ((var10_8 = (Object)var10_8.getBytes()) != null) ** GOTO lbl-1000
                    var22_24 = "requestByPost buffer is null";
                    aethna.b((String)var22_24);
                    var22_24 = var13_11.b;
                    var22_24 = (aatnhe)var22_24;
                    var22_24.d = var34_34 = "base64 error";
                    ((HttpURLConnection)var21_19).disconnect();
                    return var13_11;
                }
lbl-1000:
                // 1 sources

                {
                    var31_41 = com.transsion.athena.config.data.model.anehat.a((byte[])var10_8);
                    var35_48 = TextUtils.isEmpty((CharSequence)var31_41);
                    var13_11 = "md5";
                    if (var35_48 != 0) {
                        var31_41 = "error";
                        ((URLConnection)var21_19).setRequestProperty((String)var13_11, (String)var31_41);
                    } else {
                        ((URLConnection)var21_19).setRequestProperty((String)var13_11, (String)var31_41);
                    }
                    var31_41 = "encrypt-level";
                    var35_48 = 3;
                    var12_10 = String.valueOf(var35_48);
                    ((URLConnection)var21_19).setRequestProperty((String)var31_41, var12_10);
                    var31_41 = "encrypt-index";
                    var8_6 = var8_6.b;
                    var8_6 = var8_6.first;
                    var8_6 = (Integer)var8_6;
                    var36_49 = var8_6.intValue();
                    var35_48 = 1;
                    var8_6 = String.valueOf(var36_49 += var35_48);
                    ((URLConnection)var21_19).setRequestProperty((String)var31_41, (String)var8_6);
                    var8_6 = new StringBuilder();
                    var8_6.append(var20_18);
                    var31_41 = " tid = ";
                    var8_6.append((String)var31_41);
                    var8_6.append(var5_4);
                    var31_41 = " count = ";
                    var8_6.append((String)var31_41);
                    var8_6.append(var7_5);
                    var8_6 = var8_6.toString();
                    aethna.c((String)var8_6);
                    ((URLConnection)var21_19).connect();
                    var31_41 = ((URLConnection)var21_19).getOutputStream();
                    var8_6 = new DataOutputStream((OutputStream)var31_41);
                    var8_6.write((byte[])var10_8);
                    var8_6.flush();
                    var8_6.close();
                    var36_49 = ((HttpURLConnection)var21_19).getResponseCode();
                    var9_7 = 200;
                    var31_41 = "rc_";
                    if (var36_49 != var9_7) ** GOTO lbl-1000
                    var8_6 = ((URLConnection)var21_19).getInputStream();
                    var8_6 = com.transsion.athena.config.data.model.anehat.a((InputStream)var8_6);
                    var10_8 = Locale.ENGLISH;
                    var12_10 = "post tid: %s response: %s";
                    var22_25 = var0;
                    var34_31 /* !! */  = new Object[var16_14];
                    var13_11 = null;
                    var34_31 /* !! */ [0] = var22_25;
                    var37_50 = 1;
                    var34_31 /* !! */ [var37_50] = var8_6;
                    var22_25 = String.format((Locale)var10_8, var12_10, var34_31 /* !! */ );
                    aethna.c((String)var22_25);
                    var37_50 = (int)TextUtils.isEmpty((CharSequence)var8_6);
                    if (var37_50 != 0) ** GOTO lbl-1000
                    var22_25 = new JSONObject((String)var8_6);
                    var34_31 /* !! */  = "code";
                    var37_50 = var22_25.optInt((String)var34_31 /* !! */ );
                    if (var37_50 != 0) ** GOTO lbl-1000
                    var22_25 = new aatnhe();
                    var7_5 = 0;
                    var33_44 = null;
                    var34_31 /* !! */  = new ehanat(0, var22_25);
                    ((HttpURLConnection)var21_19).disconnect();
                    return var34_31 /* !! */ ;
                }
lbl-1000:
                // 1 sources

                {
                    var8_6 = new StringBuilder();
                    var8_6.append((String)var31_41);
                    var8_6.append(var37_50);
                    var22_25 = var8_6.toString();
                    var33_45 = new aatnhe((String)var22_25);
                    var34_31 /* !! */  = new ehanat(var17_15, var33_45);
                    ((HttpURLConnection)var21_19).disconnect();
                    return var34_31 /* !! */ ;
                }
lbl-1000:
                // 1 sources

                {
                    var8_6 = new StringBuilder();
                    var8_6.append((String)var31_41);
                    var8_6.append(var7_5);
                    var33_46 = var8_6.toString();
                    var34_31 /* !! */  = new aatnhe(var33_46);
                    var22_25 = new ehanat(var17_15, var34_31 /* !! */ );
                    ((HttpURLConnection)var21_19).disconnect();
                    return var22_25;
                }
lbl-1000:
                // 1 sources

                {
                    var22_26 = ((HttpURLConnection)var21_19).getErrorStream();
                    var22_26 = com.transsion.athena.config.data.model.anehat.a((InputStream)var22_26);
                    var8_6 = new StringBuilder();
                    var8_6.append((String)var31_41);
                    var8_6.append((String)var22_26);
                    var22_26 = var8_6.toString();
                    var33_47 = new aatnhe((String)var22_26);
                    var34_35 = new ehanat(var17_15, var33_47);
                    ((HttpURLConnection)var21_19).disconnect();
                    return var34_35;
                }
            }
            var38_51 = var22_29 instanceof UnknownHostException;
            if (!var38_51) ** GOTO lbl251
            {
                block24: {
                    var22_29 = ((Throwable)var22_29).getMessage();
                    aethna.b((String)var22_29);
                    break block24;
lbl251:
                    // 1 sources

                    var22_29 = Log.getStackTraceString((Throwable)var22_29);
                    aethna.b((String)var22_29);
                }
                if (var19_17 != null) {
                    ((HttpURLConnection)var19_17).disconnect();
                }
                var34_31 /* !! */  = new aatnhe();
                return new ehanat(var17_15, var34_31 /* !! */ );
            }
        }
        if (var19_17 == null) throw var22_30;
        ((HttpURLConnection)var19_17).disconnect();
        throw var22_30;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static ehanat a(String var0) {
        block13: {
            block15: {
                block17: {
                    block14: {
                        block16: {
                            block12: {
                                var1_1 = 0;
                                var2_2 = null;
                                try {
                                    var3_8 = new URL((String)var0);
                                    var0 = var3_8.openConnection();
                                    var0 = FirebasePerfUrlConnection.instrument(var0);
                                    var0 = (URLConnection)var0;
                                    var0 = (HttpURLConnection)var0;
                                }
                                catch (Throwable var2_5) {
                                    var0 = null;
                                    break block13;
                                }
                                catch (Exception var2_6) {
                                    var0 = null;
                                    break block14;
                                }
                                var1_1 = var0 instanceof HttpsURLConnection;
                                if (var1_1 != 0) {
                                    try {}
                                    catch (Exception var2_4) {}
                                    finally {
                                        break block12;
                                    }
                                }
                                break block16;
                            }
                            var2_2 = anehat.a;
                            if (var2_2 == null && (var2_2 = com.transsion.athena.ehanat.athena.a()) != null) {
                                anehat.a = var2_2 = var2_2.getSocketFactory();
                            }
                            if ((var2_2 = anehat.a) != null) {
                                var3_8 = var0;
                                var3_8 = (HttpsURLConnection)var0;
                                var3_8.setSSLSocketFactory((SSLSocketFactory)var2_2);
                                var2_2 = var0;
                                var2_2 = (HttpsURLConnection)var0;
                                var3_8 = com.transsion.athena.ehanat.athena.a;
                                var2_2.setHostnameVerifier((HostnameVerifier)var3_8);
                            }
                        }
                        var1_1 = 10000;
                        ((URLConnection)var0).setReadTimeout(var1_1);
                        ((URLConnection)var0).setConnectTimeout(var1_1);
                        var1_1 = ((HttpURLConnection)var0).getResponseCode();
                        var4_9 = 200;
                        if (var1_1 >= var4_9 && var1_1 < (var4_9 = 400)) {
                            var5_11 = ((URLConnection)var0).getDate();
                            var3_8 = var5_11;
                            var2_2 = new ehanat(0, var3_8);
                            ((HttpURLConnection)var0).disconnect();
                            return var2_2;
                        }
                        break block17;
                    }
                    var4_10 = var2_2 instanceof UnknownHostException;
                    if (!var4_10) ** GOTO lbl53
                    {
                        block18: {
                            var2_2 = ((Throwable)var2_2).getMessage();
                            aethna.b((String)var2_2);
                            break block18;
lbl53:
                            // 1 sources

                            var2_2 = Log.getStackTraceString(var2_2);
                            aethna.b((String)var2_2);
                        }
                        if (var0 == null) break block15;
                    }
                }
                ((HttpURLConnection)var0).disconnect();
            }
            var2_2 = 0L;
            return new ehanat(-1, var2_2);
        }
        if (var0 == null) throw var2_7;
        ((HttpURLConnection)var0).disconnect();
        throw var2_7;
    }

    /*
     * Exception decompiling
     */
    static ehanat a(String var0, String var1_6, long var2_8) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 28[TRYBLOCK] [63, 62 : 287->290)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static ehanat a(String var0, String var1_1, long var2_8, int var4_9) {
        block19: {
            block20: {
                var5_10 = 1;
                var7_12 = -1;
                var8_13 = null;
                var6_11 = new ehanat(var7_12, null);
                var0 = GslbSdk.getDomain((String)var0, (boolean)var5_10);
                var9_14 = new URL((String)var0);
                var0 = var9_14.openConnection();
                var0 = FirebasePerfUrlConnection.instrument(var0);
                var0 = (URLConnection)var0;
                var0 = (HttpURLConnection)var0;
                var10_15 = var0 instanceof HttpsURLConnection;
                if (var10_15 == 0) ** GOTO lbl26
                try {
                    var11_16 = anehat.a;
                    if (var11_16 == null && (var11_16 = com.transsion.athena.ehanat.athena.a()) != null) {
                        anehat.a = var11_16 = var11_16.getSocketFactory();
                    }
                    if ((var11_16 = anehat.a) != null) {
                        var12_17 = var0;
                        var12_17 = (HttpsURLConnection)var0;
                        var12_17.setSSLSocketFactory((SSLSocketFactory)var11_16);
                        var11_16 = var0;
                        var11_16 = (HttpsURLConnection)var0;
                        var12_17 = com.transsion.athena.ehanat.athena.a;
                        var11_16.setHostnameVerifier((HostnameVerifier)var12_17);
                    }
lbl26:
                    // 4 sources

                    var11_16 = var1_1.getBytes();
                    var12_17 = com.transsion.athena.aethna.athena.c();
                    var12_17 = var12_17.i();
                    var13_18 = var12_17.second;
                    var13_18 = (byte[])var13_18;
                    if ((var13_18 = anehat.a(var13_18)) == null) {
                        if (var0 == null) return var6_11;
                        ((HttpURLConnection)var0).disconnect();
                        return var6_11;
                    }
                }
                catch (Throwable var1_2) {
                    var8_13 = var0;
                    break block19;
                }
                var6_11 = var13_18.b((byte[])var11_16);
                var10_15 = 2;
                var6_11 = Base64.encodeToString((byte[])var6_11, var10_15);
                var6_11 = var6_11.getBytes();
                var13_18 = "index";
                var12_17 = var12_17.first;
                var12_17 = (Integer)var12_17;
                var14_19 = var12_17.intValue() + var5_10;
                var12_17 = String.valueOf(var14_19);
                ((URLConnection)var0).setRequestProperty((String)var13_18, (String)var12_17);
                var12_17 = "accept";
                var13_18 = "*/*";
                ((URLConnection)var0).setRequestProperty((String)var12_17, (String)var13_18);
                var12_17 = "Content-Length";
                var15_20 = ((Object)var6_11).length;
                var13_18 = String.valueOf(var15_20);
                ((URLConnection)var0).setRequestProperty((String)var12_17, (String)var13_18);
                var12_17 = "ver";
                var13_18 = String.valueOf(var2_8);
                ((URLConnection)var0).setRequestProperty((String)var12_17, (String)var13_18);
                var12_17 = "vn";
                var13_18 = "1";
                ((URLConnection)var0).setRequestProperty((String)var12_17, (String)var13_18);
                var12_17 = "app";
                var16_21 = String.valueOf(var4_9);
                ((URLConnection)var0).setRequestProperty((String)var12_17, (String)var16_21);
                var16_21 = "model";
                var12_17 = Build.MODEL;
                ((URLConnection)var0).setRequestProperty((String)var16_21, (String)var12_17);
                var16_21 = "POST";
                ((HttpURLConnection)var0).setRequestMethod((String)var16_21);
                var4_9 = 20000;
                ((URLConnection)var0).setReadTimeout(var4_9);
                var4_9 = 30000;
                ((URLConnection)var0).setConnectTimeout(var4_9);
                ((URLConnection)var0).setDoInput((boolean)var5_10);
                ((URLConnection)var0).setDoOutput((boolean)var5_10);
                var12_17 = ((URLConnection)var0).getOutputStream();
                var16_21 = new DataOutputStream((OutputStream)var12_17);
                var16_21.write((byte[])var6_11);
                var16_21.flush();
                var16_21.close();
                var4_9 = ((HttpURLConnection)var0).getResponseCode();
                try {
                    var6_11 = new JSONObject();
                    var12_17 = "url";
                    var6_11.put((String)var12_17, var9_14);
                    var9_14 = "params";
                    var6_11.put((String)var9_14, var1_1);
                    var1_1 = "version";
                    var6_11.put((String)var1_1, var2_8);
                    var1_1 = "code";
                    var6_11.put((String)var1_1, var4_9);
                    var1_1 = "--> request config:%s";
                    var17_22 = var6_11.toString();
                    var18_23 /* !! */  = new Object[var5_10];
                    var18_23 /* !! */ [0] = var17_22;
                    aethna.c((String)var1_1, var18_23 /* !! */ );
                }
                catch (Exception var1_4) {
                    var17_22 = "print request config exception:%s";
                    try {
                        var1_1 = var1_4.getMessage();
                        var18_23 /* !! */  = new Object[var5_10];
                        var18_23 /* !! */ [0] = var1_1;
                        aethna.b((String)var17_22, var18_23 /* !! */ );
                    }
                    catch (Exception var1_3) {
                        var8_13 = var0;
                        ** GOTO lbl-1000
                    }
                }
                var19_24 = 200;
                if (var4_9 == var19_24) {
                    var1_1 = ((URLConnection)var0).getInputStream();
                    var17_22 = "{}";
                    var20_25 = TextUtils.equals((CharSequence)var17_22, (CharSequence)(var1_1 = com.transsion.athena.config.data.model.anehat.a((InputStream)var1_1)));
                    if (var20_25) {
                        var1_1 = new ehanat(var5_10, null);
                        break block20;
                    }
                    var20_25 = TextUtils.isEmpty((CharSequence)var1_1);
                    if (var20_25) {
                        var1_1 = new ehanat(var7_12, null);
                        break block20;
                    } else {
                        var1_1 = Base64.decode((String)var1_1, var10_15);
                        var1_1 = com.transsion.athena.config.data.model.anehat.d((byte[])var1_1);
                        var18_23 /* !! */  = StandardCharsets.UTF_8;
                        var17_22 = new String((byte[])var1_1, (Charset)var18_23 /* !! */ );
                        var1_1 = new ehanat(0, var17_22);
                    }
                    break block20;
                }
                var1_1 = ((HttpURLConnection)var0).getErrorStream();
                var1_1 = com.transsion.athena.config.data.model.anehat.a((InputStream)var1_1);
                var1_1 = var17_22 = new ehanat(var7_12, var1_1);
                break block20;
                catch (Throwable var1_5) {
                    break block19;
                }
                catch (Exception var1_6) {
                    // empty catch block
                }
lbl-1000:
                // 2 sources

                {
                    var1_1 = var1_1.getMessage();
                    var0 = new ehanat(var7_12, var1_1);
                    if (var8_13 == null) return var0;
                    var1_1 = var0;
                    var0 = var8_13;
                }
            }
            ((HttpURLConnection)var0).disconnect();
            return var1_1;
        }
        if (var8_13 == null) throw var1_7;
        ((HttpURLConnection)var8_13).disconnect();
        throw var1_7;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static ehanat a(String var0, byte[] var1_1, int var2_7, List var3_8, String var4_9, String var5_10) {
        block18: {
            block20: {
                block21: {
                    block19: {
                        var6_11 = "ver";
                        var7_12 = "1";
                        var10_15 = "sdk_error";
                        var9_14 = new aatnhe((String)var10_15);
                        var11_16 = 2;
                        var8_13 = new ehanat(var11_16, var9_14);
                        var12_17 = -1;
                        var13_18 = 0;
                        var14_19 = null;
                        try {
                            var15_20 = new URL((String)var0);
                            var0 = var15_20.openConnection();
                            var0 = FirebasePerfUrlConnection.instrument(var0);
                            var0 = (URLConnection)var0;
                            var0 = (HttpURLConnection)var0;
                        }
                        catch (Throwable var1_4) {
                            break block18;
                        }
                        catch (Exception var1_5) {
                            // empty catch block
                            ** GOTO lbl-1000
                        }
                        var13_18 = var0 instanceof HttpsURLConnection;
                        if (var13_18 == 0) break block21;
                        try {
                            var14_19 = anehat.a;
                            if (var14_19 != null || (var14_19 = com.transsion.athena.ehanat.athena.a()) == null) break block19;
                            anehat.a = var14_19 = var14_19.getSocketFactory();
                        }
                        catch (Throwable var1_2) {
                            var14_19 = var0;
                            break block18;
                        }
                        catch (Exception var1_3) {
                            var14_19 = var0;
                            ** GOTO lbl-1000
                        }
                    }
                    if ((var14_19 = anehat.a) != null) {
                        var15_20 = var0;
                        var15_20 = (HttpsURLConnection)var0;
                        var15_20.setSSLSocketFactory((SSLSocketFactory)var14_19);
                        var14_19 = var0;
                        var14_19 = (HttpsURLConnection)var0;
                        var15_20 = com.transsion.athena.ehanat.athena.a;
                        var14_19.setHostnameVerifier((HostnameVerifier)var15_20);
                    }
                }
                var13_18 = 20000;
                ((URLConnection)var0).setReadTimeout(var13_18);
                var13_18 = 30000;
                ((URLConnection)var0).setConnectTimeout(var13_18);
                var13_18 = 1;
                ((URLConnection)var0).setDoOutput((boolean)var13_18);
                var15_20 = null;
                ((URLConnection)var0).setUseCaches(false);
                var16_21 = "POST";
                ((HttpURLConnection)var0).setRequestMethod(var16_21);
                ((HttpURLConnection)var0).setInstanceFollowRedirects((boolean)var13_18);
                var17_22 = ((byte[])var1_1).length;
                var16_21 = "Accept-Encoding";
                var18_23 = "gzip, deflate";
                ((URLConnection)var0).setRequestProperty(var16_21, var18_23);
                var16_21 = "zip";
                ((URLConnection)var0).setRequestProperty(var16_21, var7_12);
                var1_1 = com.transsion.athena.config.data.model.anehat.b((byte[])var1_1);
                var16_21 = "fixed";
                ((URLConnection)var0).setRequestProperty(var16_21, var7_12);
                var7_12 = "count";
                var17_22 = var3_8 /* !! */ .size();
                var16_21 = String.valueOf(var17_22);
                ((URLConnection)var0).setRequestProperty(var7_12, var16_21);
                var7_12 = "appids";
                var16_21 = "_";
                var3_8 /* !! */  = com.transsion.athena.config.data.model.anehat.a((Collection)var3_8 /* !! */ , var16_21);
                ((URLConnection)var0).setRequestProperty(var7_12, (String)var3_8 /* !! */ );
                var3_8 /* !! */  = "3.1.1.4";
                ((URLConnection)var0).setRequestProperty(var6_11, (String)var3_8 /* !! */ );
                var3_8 /* !! */  = "uuid";
                ((URLConnection)var0).setRequestProperty((String)var3_8 /* !! */ , (String)var4_9);
                var3_8 /* !! */  = "dupid";
                ((URLConnection)var0).setRequestProperty((String)var3_8 /* !! */ , (String)var5_10);
                var3_8 /* !! */  = com.transsion.athena.aethna.athena.c();
                var3_8 /* !! */  = var3_8 /* !! */ .i();
                var4_9 = var3_8 /* !! */ .second;
                var4_9 = (byte[])var4_9;
                var4_9 = anehat.a((byte[])var4_9);
                if (var4_9 == null) {
                    var1_1 = var8_13.b;
                    var1_1 = (aatnhe)var1_1;
                    var1_1.d = var19_24 = "encrypt error";
                    ((HttpURLConnection)var0).disconnect();
                    return var8_13;
                }
                var1_1 = var4_9.b((byte[])var1_1);
                var1_1 = Base64.encodeToString((byte[])var1_1, var11_16);
                if ((var1_1 = (Object)var1_1.getBytes()) == null) {
                    var1_1 = "requestByPost buffer is null";
                    aethna.b((String)var1_1);
                    var1_1 = var8_13.b;
                    var1_1 = (aatnhe)var1_1;
                    var1_1.d = var19_25 = "base64 error";
                    ((HttpURLConnection)var0).disconnect();
                    return var8_13;
                }
                var4_9 = "encrypt-level";
                var5_10 = "3";
                {
                    ((URLConnection)var0).setRequestProperty((String)var4_9, (String)var5_10);
                    var4_9 = "encrypt-index";
                    var3_8 /* !! */  = var3_8 /* !! */ .first;
                    var3_8 /* !! */  = (Integer)var3_8 /* !! */ ;
                    var20_29 = var3_8 /* !! */ .intValue() + var13_18;
                    var3_8 /* !! */  = String.valueOf(var20_29);
                    ((URLConnection)var0).setRequestProperty((String)var4_9, (String)var3_8 /* !! */ );
                    ((URLConnection)var0).connect();
                    var4_9 = ((URLConnection)var0).getOutputStream();
                    var3_8 /* !! */  = new ArrayList<Object>((OutputStream)var4_9);
                    var3_8 /* !! */ .write((byte[])var1_1);
                    var3_8 /* !! */ .flush();
                    var3_8 /* !! */ .close();
                    var21_30 = ((HttpURLConnection)var0).getResponseCode();
                    var20_29 = 200;
                    var4_9 = "rc_";
                    if (var21_30 != var20_29) ** GOTO lbl-1000
                    var1_1 = ((URLConnection)var0).getInputStream();
                    var20_29 = (int)TextUtils.isEmpty((CharSequence)(var1_1 = (Object)com.transsion.athena.config.data.model.anehat.a((InputStream)var1_1)));
                    if (var20_29 != 0) ** GOTO lbl-1000
                    var19_26 = new Iterator<String>((String)var1_1);
                    var1_1 = "code";
                    var21_30 = var19_26.optInt((String)var1_1);
                    var3_8 /* !! */  = "message";
                    var5_10 = "";
                    var3_8 /* !! */  = var19_26.optString((String)var3_8 /* !! */ , (String)var5_10);
                    var5_10 = new aatnhe();
                    var5_10.a = var21_30;
                    var5_10.b = var3_8 /* !! */ ;
                    if (var21_30 != 0) ** GOTO lbl-1000
                    var1_1 = "app";
                    if ((var1_1 = (Object)var19_26.optJSONObject((String)var1_1)) != null) {
                        var19_26 = var1_1.keys();
                        while ((var20_29 = (int)var19_26.hasNext()) != 0) {
                            var3_8 /* !! */  = var19_26.next();
                            var3_8 /* !! */  = (String)var3_8 /* !! */ ;
                            var4_9 = var1_1.getJSONObject((String)var3_8 /* !! */ );
                            var22_31 = var4_9.getLong(var6_11);
                            var4_9 = var1_1.getJSONObject((String)var3_8 /* !! */ );
                            var24_32 = var4_9.getInt((String)(var10_15 = "type"));
                            if (var24_32 == 0) continue;
                            var20_29 = Integer.parseInt((String)var3_8 /* !! */ );
                            var10_15 = new aatnhe$athena(var20_29, var24_32, var22_31);
                            var3_8 /* !! */  = var5_10.c;
                            if (var3_8 /* !! */  == null) {
                                var5_10.c = var3_8 /* !! */  = new ArrayList<Object>();
                            }
                            var3_8 /* !! */  = var5_10.c;
                            var3_8 /* !! */ .add(var10_15);
                        }
                    }
                    var1_1 = new ehanat(0, var5_10);
                    ((HttpURLConnection)var0).disconnect();
                    return var1_1;
                }
lbl-1000:
                // 1 sources

                {
                    var19_26 = new Iterator<String>();
                    var19_26.append((String)var4_9);
                    var19_26.append(var21_30);
                    var5_10.d = var1_1 = var19_26.toString();
                    var1_1 = new ehanat(var12_17, var5_10);
                    ((HttpURLConnection)var0).disconnect();
                    return var1_1;
                }
lbl-1000:
                // 1 sources

                {
                    var1_1 = new ehanat;
                    var5_10 = new StringBuilder();
                    var5_10.append((String)var4_9);
                    var5_10.append(var2_7);
                    var19_27 = var5_10.toString();
                    var3_8 /* !! */  = new ArrayList<Object>(var19_27);
                    var1_1 = new ehanat(var12_17, var3_8 /* !! */ );
                    ((HttpURLConnection)var0).disconnect();
                    return var1_1;
                }
lbl-1000:
                // 1 sources

                {
                    var1_1 = ((HttpURLConnection)var0).getErrorStream();
                    var1_1 = com.transsion.athena.config.data.model.anehat.a((InputStream)var1_1);
                    var5_10 = new StringBuilder();
                    var5_10.append((String)var4_9);
                    var5_10.append((String)var1_1);
                    var1_1 = var5_10.toString();
                    var3_8 /* !! */  = new ArrayList<Object>((String)var1_1);
                    var19_28 = new ehanat(var12_17, var3_8 /* !! */ );
                    ((HttpURLConnection)var0).disconnect();
                    return var19_28;
                }
lbl-1000:
                // 2 sources

                {
                    var0 = var1_1.getMessage();
                    aethna.b((String)var0);
                    if (var14_19 == null) break block20;
                    ((HttpURLConnection)var14_19).disconnect();
                }
            }
            var1_1 = new aatnhe;
            var1_1 = new aatnhe();
            return new ehanat(var12_17, var1_1);
        }
        if (var14_19 == null) throw var1_6;
        ((HttpURLConnection)var14_19).disconnect();
        throw var1_6;
    }
}

