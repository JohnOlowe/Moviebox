/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sdk.oneid.data;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.transsion.sdk.oneid.a;
import com.transsion.sdk.oneid.b;
import com.transsion.sdk.oneid.data.IdChangeInfo;
import com.transsion.sdk.oneid.data.OneBaseInfo;
import com.transsion.sdk.oneid.e;
import java.io.File;
import java.io.Serializable;
import java.util.UUID;
import org.json.JSONObject;

public class UniqueIdInfo
extends OneBaseInfo
implements Serializable {
    public String oaid;
    public String opid;
    public String tsid;

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public UniqueIdInfo(Context var1_1, Handler.Callback var2_4) {
        block42: {
            block44: {
                block43: {
                    block41: {
                        block38: {
                            var3_7 = "oneid_time";
                            var4_11 = "oneid";
                            var5_12 = "oaid";
                            var6_13 = "opid";
                            super();
                            this.tsid = var7_14 = "";
                            this.opid = var7_14;
                            this.oaid = var7_14;
                            var8_15 = b.r((Context)var1_1);
                            var9_16 = null;
                            if (var8_15) {
                                var10_17 = n00.b.b((Context)var1_1);
                                try {
                                    this.tsid = var11_18 = var10_17.f((String)var4_11);
                                    var12_19 = var10_17.a((String)var3_7);
                                }
                                catch (Exception v0) {
                                    b.m(Log.getStackTraceString(v0));
                                    var12_19 = 0;
                                    var11_18 = null;
                                }
                                var13_20 = System.currentTimeMillis();
                                var15_21 = 1000L;
                                var17_22 = var13_20 /= var15_21;
                                var18_23 = var17_22.intValue();
                                var19_24 = this.tsid;
                                var20_25 = TextUtils.isEmpty(var19_24);
                                if (var20_25 || (var12_19 = (int)((cfr_temp_0 = (var21_26 = (long)Math.abs(var18_23 - var12_19)) - (var23_27 = 86400L)) == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1))) >= 0) {
                                    block40: {
                                        block39: {
                                            var11_18 = b.d((Context)var1_1, null);
                                            var20_25 = TextUtils.isEmpty(var11_18);
                                            if (var20_25 || (var20_25 = TextUtils.equals(var11_18, var19_24 = "UNKNOWN"))) break block38;
                                            var19_24 = this.tsid;
                                            var20_25 = TextUtils.isEmpty(var19_24);
                                            if (!var20_25) break block39;
                                            this.tsid = var11_18;
                                            {
                                                catch (Exception var3_9) {
                                                    break block40;
                                                }
                                            }
                                            try {
                                                var10_17.d((String)var4_11, var11_18);
                                                var10_17.c((String)var3_7, var18_23);
                                                break block38;
                                            }
                                            catch (Exception var3_8) {
                                                var3_7 = Log.getStackTraceString(var3_8);
                                                b.m(var3_7);
                                                break block38;
                                            }
                                        }
                                        var3_7 = this.tsid;
                                        var25_28 = (int)TextUtils.equals((CharSequence)var3_7, var11_18);
                                        if (var25_28 == 0) {
                                            var3_7 = e.a((Context)var1_1);
                                            var10_17 = "tsid";
                                            var17_22 = this.tsid;
                                            var4_11 = new IdChangeInfo((String)var10_17, (String)var17_22, var11_18);
                                            var3_7.e((IdChangeInfo)var4_11);
                                            this.tsid = var11_18;
                                        }
                                        break block38;
                                    }
                                    var4_11 = Log.getStackTraceString(var3_9);
                                    b.m(var4_11);
                                    var26_29 = var3_9 instanceof SecurityException;
                                    if (var26_29 != 0) {
                                        try {
                                            b.d((Context)var1_1, (Handler.Callback)var2_4);
                                        }
                                        catch (Exception v1) {
                                            var2_4 = Log.getStackTraceString(var3_9);
                                            b.m(var2_4);
                                        }
                                    }
                                }
                            }
                        }
                        try {
                            var2_4 = n00.b.b((Context)var1_1);
                            this.opid = var2_4 = var2_4.f(var6_13);
                            var27_30 = TextUtils.isEmpty((CharSequence)var2_4);
                            var3_7 = "android.permission.READ_EXTERNAL_STORAGE";
                            if (var27_30 == 0) break block41;
                        }
                        catch (Exception var2_5) {}
                        try {
                            var27_30 = var1_1.checkCallingOrSelfPermission((String)var3_7);
                            if (var27_30 == 0 && (var26_29 = (var2_4 = new File((String)(var4_11 = a.a()))).exists()) != 0 && (var2_4 = b.f((File)var2_4)) != null && (var26_29 = var2_4.length()) > 0) {
                                var4_11 = new JSONObject((String)var2_4);
                                this.opid = var2_4 = var4_11.optString(var6_13, var7_14);
                            }
                        }
                        catch (Exception v2) {}
                        var2_4 = this.opid;
                        var27_30 = (int)TextUtils.isEmpty((CharSequence)var2_4);
                        if (var27_30 == 0) ** GOTO lbl119
                        var27_30 = Build.VERSION.SDK_INT;
                        var26_29 = 26;
                        if (var27_30 >= var26_29) ** GOTO lbl104
                        try {
                            var2_4 = var1_1.getContentResolver();
                            var4_11 = "android_id";
                            this.opid = var2_4 = Settings.Secure.getString((ContentResolver)var2_4, (String)var4_11);
                        }
                        catch (Exception v3) {}
                        var2_4 = this.opid;
                        var27_30 = (int)TextUtils.isEmpty((CharSequence)var2_4);
                        if (var27_30 == 0) {
                            var2_4 = this.opid;
                            this.opid = var2_4 = b.g((String)var2_4);
                        }
lbl104:
                        // 4 sources

                        if ((var27_30 = (int)TextUtils.isEmpty((CharSequence)(var2_4 = this.opid))) == 0) ** GOTO lbl119
                        try {
                            var4_11 = "/proc/sys/kernel/random/boot_id";
                            var2_4 = new File((String)var4_11);
                            this.opid = var2_4 = b.f((File)var2_4);
                        }
                        catch (Exception v4) {}
                        var2_4 = this.opid;
                        var27_30 = (int)TextUtils.isEmpty((CharSequence)var2_4);
                        if (var27_30 != 0) {
                            var2_4 = UUID.randomUUID();
                            this.opid = var2_4 = var2_4.toString();
                        }
                        var2_4 = this.opid;
                        this.opid = var2_4 = b.g((String)var2_4);
lbl119:
                        // 3 sources

                        var2_4 = n00.b.b((Context)var1_1);
                        var4_11 = this.opid;
                        var2_4.d(var6_13, (String)var4_11);
                    }
                    try {
                        var4_11 = a.a();
                        var2_4 = new File((String)var4_11);
                        var25_28 = var1_1.checkCallingOrSelfPermission((String)var3_7);
                        if (var25_28 != 0 || (var25_28 = var1_1.checkCallingOrSelfPermission((String)(var3_7 = "android.permission.WRITE_EXTERNAL_STORAGE"))) != 0) break block42;
                        var25_28 = (int)var2_4.exists();
                        if (var25_28 == 0 || (var2_4 = b.f((File)var2_4)) == null || (var25_28 = var2_4.length()) <= 0) break block43;
                        var3_7 = "read opid success";
                        b.i(var3_7);
                        var3_7 = new JSONObject((String)var2_4);
                        var7_14 = var3_7.optString(var6_13, var7_14);
                    }
                    catch (Exception var2_6) {
                        break block44;
                    }
                }
                if ((var27_30 = (int)TextUtils.equals(var7_14, (CharSequence)(var2_4 = this.opid))) == 0) {
                    var2_4 = e.a((Context)var1_1);
                    var4_11 = this.opid;
                    var3_7 = new IdChangeInfo(var6_13, var7_14, (String)var4_11);
                    var2_4.e((IdChangeInfo)var3_7);
                    var27_30 = (int)TextUtils.isEmpty(var7_14);
                    if (var27_30 == 0) {
                        this.opid = var7_14;
                    }
                }
                break block42;
            }
            var2_4 = var2_6.getMessage();
            b.m(var2_4);
            break block42;
            var2_4 = Log.getStackTraceString(var2_5);
            b.m(var2_4);
        }
        var2_4 = n00.b.b((Context)var1_1);
        var3_7 = var2_4.h(var5_12);
        this.oaid = var3_7;
        {
            catch (Exception var1_2) {}
        }
        try {
            var3_7 = n00.e.a((Context)var1_1);
            var9_16 = var3_7.a();
            ** GOTO lbl169
        }
        catch (Exception var3_10) {
            var3_7 = Log.getStackTraceString(var3_10);
            b.m(var3_7);
lbl169:
            // 2 sources

            var25_28 = (int)TextUtils.isEmpty(var9_16);
            if (var25_28 != 0) return;
            var3_7 = this.oaid;
            var25_28 = (int)TextUtils.isEmpty((CharSequence)var3_7);
            if (var25_28 != 0) {
                this.oaid = var9_16;
                var2_4.g(var5_12, var9_16);
                return;
            }
            var2_4 = this.oaid;
            var27_30 = (int)TextUtils.equals((CharSequence)var2_4, var9_16);
            if (var27_30 != 0) return;
            var1_1 = e.a((Context)var1_1);
            var3_7 = this.oaid;
            var2_4 = new IdChangeInfo(var5_12, (String)var3_7, var9_16);
            var1_1.e((IdChangeInfo)var2_4);
            this.oaid = var9_16;
            return;
        }
        var1_3 = Log.getStackTraceString(var1_2);
        b.m(var1_3);
    }
}

