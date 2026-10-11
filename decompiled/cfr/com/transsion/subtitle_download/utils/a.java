/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.utils;

import android.util.Log;
import com.transsion.subtitle_download.utils.b;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import kotlin.jvm.internal.Intrinsics;

public final class a {
    public static final a a;

    static {
        a a9;
        a = a9 = new a();
    }

    private a() {
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean a(String var1_1, String var2_5) {
        block22: {
            Intrinsics.h(var1_1, "zipFilePath");
            Intrinsics.h(var2_5, "destFilePath");
            var3_6 = 1024;
            var4_7 = new byte[var3_6];
            var5_14 = false;
            var6_15 = 0;
            var7_16 = null;
            try {
                var8_17 = new FileOutputStream((String)var2_5);
            }
            catch (Throwable var4_12) {
                var1_1 = null;
                var2_5 = null;
                break block22;
            }
            try {
                var2_5 = new FileInputStream((String)var1_1);
            }
            catch (Throwable var4_11) {
                var1_1 = null;
                var2_5 = null;
                ** GOTO lbl-1000
            }
            var1_1 = new GZIPInputStream((InputStream)var2_5);
            try {
                while ((var6_15 = var1_1.read(var4_7)) != (var9_18 = -1)) {
                    var8_17.write(var4_7, 0, var6_15);
                }
            }
            catch (Throwable var4_8) lbl-1000:
            // 3 sources

            {
                while (true) {
                    var7_16 = var8_17;
                    break block22;
                    break;
                }
            }
            try {
                var1_1.close();
                var8_17.close();
                var2_5.close();
                return true;
            }
            catch (Throwable var1_2) {
                var1_2.printStackTrace();
            }
            return true;
            catch (Throwable var4_10) {
                var1_1 = null;
                ** continue;
            }
        }
        try {
            var8_17 = b.a;
            var4_9 = Log.getStackTraceString((Throwable)var4_9);
            var10_19 = new StringBuilder();
            var11_20 = "GzipUti --> unGzip() --> ";
            var10_19.append(var11_20);
            var10_19.append(var4_9);
            var4_9 = var10_19.toString();
            var8_17.b(var4_9);
            return var5_14;
        }
        finally {
            block24: {
                block23: {
                    if (var1_1 != null) {
                        try {
                            var1_1.close();
                        }
                        catch (Throwable var1_3) {
                            break block23;
                        }
                    }
                    if (var7_16 != null) {
                        var7_16.close();
                    }
                    if (var2_5 != null) {
                        var2_5.close();
                    }
                    break block24;
                }
                var1_3.printStackTrace();
            }
        }
    }
}

