/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import android.util.Log;
import com.transsion.api.gateway.utils.ObjectLogUtils;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;

public class ObjectLogUtils$1
implements Runnable {
    public final /* synthetic */ ObjectLogUtils this$0;
    public final /* synthetic */ String val$content;
    public final /* synthetic */ String val$fullPath;
    public final /* synthetic */ String val$tag;

    public ObjectLogUtils$1(ObjectLogUtils objectLogUtils, String string2, String string3, String string4) {
        this.this$0 = objectLogUtils;
        this.val$fullPath = string2;
        this.val$content = string3;
        this.val$tag = string4;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void run() {
        block12: {
            block13: {
                var1_1 = "log to ";
                var2_6 = null;
                var5_11 = this.val$fullPath;
                var6_12 = true;
                var4_10 = new FileWriter(var5_11, var6_12);
                var3_9 = new BufferedWriter((Writer)var4_10);
                ** try [egrp 1[TRYBLOCK] [11, 10 : 38->86)] { 
lbl9:
                // 1 sources

                break block13;
lbl10:
                // 1 sources

                catch (Throwable var1_3) {
                    var2_6 = var3_9;
                    break block12;
                }
lbl13:
                // 1 sources

                catch (IOException var2_7) {
                    ** GOTO lbl-1000
                }
                catch (Throwable var1_4) {
                    break block12;
                }
                catch (IOException var7_13) {
                    var3_9 = null;
                    var2_6 = var7_13;
                    ** GOTO lbl-1000
                }
            }
            var2_6 = this.val$content;
            var3_9.write((String)var2_6);
            var2_6 = new StringBuilder();
            var2_6.append(var1_1);
            var4_10 = this.val$fullPath;
            var2_6.append((String)var4_10);
            var4_10 = " success!";
            var2_6.append((String)var4_10);
            {
                var3_9.close();
                return;
            }
lbl-1000:
            // 2 sources

            {
                var2_6.printStackTrace();
                var2_6 = this.val$tag;
                var4_10 = new StringBuilder();
                var4_10.append(var1_1);
                var1_1 = this.val$fullPath;
                var4_10.append(var1_1);
                var1_1 = " failed!";
                var4_10.append(var1_1);
                var1_1 = var4_10.toString();
                Log.e((String)var2_6, var1_1);
                if (var3_9 == null) return;
            }
            {
                var3_9.close();
                return;
            }
        }
        if (var2_6 == null) throw var1_5;
        try {
            var2_6.close();
            throw var1_5;
        }
        catch (IOException var2_8) {
            var2_8.printStackTrace();
        }
        throw var1_5;
    }
}

