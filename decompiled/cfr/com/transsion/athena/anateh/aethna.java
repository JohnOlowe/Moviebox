/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.anateh;

import android.util.Log;
import com.transsion.athena.anateh.athena;
import com.transsion.athena.config.data.model.anehat;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.Collection;
import org.json.JSONObject;

public class aethna {
    private static ByteBuffer a;
    private File b;

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public aethna(String var1_1) {
        block47: {
            block43: {
                block34: {
                    block46: {
                        block42: {
                            block41: {
                                block39: {
                                    block45: {
                                        block40: {
                                            block38: {
                                                block35: {
                                                    super();
                                                    var2_7 = new File((String)var1_1);
                                                    this.b = var2_7;
                                                    var3_10 = var2_7.exists();
                                                    if (var3_10 == 0) {
                                                        try {
                                                            var1_1 = this.b;
                                                            var3_10 = (int)var1_1.createNewFile();
                                                            if (var3_10 != 0) {
                                                                var1_1 = "EncryptFile created";
                                                                com.transsion.athena.taaneh.aethna.c((String)var1_1);
                                                            }
                                                        }
                                                        catch (Exception v0) {
                                                            var1_1 = Log.getStackTraceString(v0);
                                                            com.transsion.athena.taaneh.aethna.b((String)var1_1);
                                                        }
                                                    }
                                                    if ((var1_1 = aethna.a) == null) {
                                                        var3_10 = 32808;
                                                        aethna.a = var1_1 = ByteBuffer.allocate(var3_10);
                                                    }
                                                    var3_10 = 0;
                                                    var1_1 = null;
                                                    var2_7 = this.b;
                                                    var4_11 = var2_7.length();
                                                    var6_12 = 8192L;
                                                    var8_13 = var4_11 == var6_12 ? 0 : (var4_11 < var6_12 ? -1 : 1);
                                                    if (var8_13 >= 0) ** GOTO lbl58
                                                    var9_16 = this.b;
                                                    var10_17 = "rw";
                                                    var2_7 = new RandomAccessFile((File)var9_16, (String)var10_17);
                                                    var9_16 = var2_7.getChannel();
                                                    try {
                                                        block44: {
                                                            block37: {
                                                                block36: {
                                                                    var1_1 = var9_16.lock();
                                                                    var10_17 = aethna.a;
                                                                    var10_17.putInt(0, 0);
                                                                    var10_17 = com.transsion.athena.aethna.athena.c();
                                                                    var10_17 = var10_17.i();
                                                                    var10_17 = var10_17.first;
                                                                    var10_17 = (Integer)var10_17;
                                                                    var12_26 = var10_17.intValue();
                                                                    var13_27 = aethna.a;
                                                                    var14_28 = 4;
                                                                    var13_27.putInt(var14_28, var12_26);
                                                                    break block44;
                                                                    catch (Throwable var10_20) {
                                                                        var9_16 = null;
                                                                        break block34;
                                                                    }
                                                                    catch (Exception var10_21) {
                                                                        var9_16 = null;
                                                                        break block35;
                                                                    }
                                                                    catch (Throwable var2_8) {
                                                                        break block36;
                                                                    }
                                                                    catch (Exception var2_9) {
                                                                        var10_22 = var2_9;
                                                                        break block37;
                                                                    }
lbl58:
                                                                    // 1 sources

                                                                    var8_13 = 0;
                                                                    var2_7 = null;
                                                                    var9_16 = null;
                                                                    break block38;
                                                                }
                                                                var9_16 = null;
                                                                var10_23 = var2_8;
                                                                var8_14 = false;
                                                                var2_7 = null;
                                                                break block34;
                                                            }
                                                            var8_15 = false;
                                                            var2_7 = null;
                                                            var9_16 = null;
                                                            break block39;
                                                        }
                                                        for (var11_25 = 0; var11_25 < (var12_26 = 8192); var11_25 += 4) {
                                                            var10_17 = aethna.a;
                                                            var15_29 = (var11_25 + 10) * var14_28;
                                                            var10_17.putInt(var15_29, var11_25);
                                                        }
                                                    }
                                                    catch (Throwable var10_18) {
                                                        break block34;
                                                    }
                                                    catch (Exception var10_19) {
                                                        var16_30 = var9_16;
                                                        var9_16 = var1_1;
                                                        var1_1 = var16_30;
                                                        break block35;
                                                    }
                                                    var6_12 = 0L;
                                                    var2_7.seek(var6_12);
                                                    var10_17 = aethna.a;
                                                    var10_17 = var10_17.array();
                                                    var2_7.write((byte[])var10_17);
                                                    break block38;
                                                }
                                                var16_30 = var2_7;
                                                var2_7 = var1_1;
                                                var1_1 = var9_16;
                                                var9_16 = var16_30;
                                                break block39;
                                            }
                                            if (var1_1 != null) {
                                                try {
                                                    var1_1.release();
                                                }
                                                catch (IOException var1_2) {
                                                    break block40;
                                                }
                                            }
                                            if (var9_16 != null) {
                                                var9_16.close();
                                            }
                                            break block45;
                                        }
                                        var1_1 = Log.getStackTraceString(var1_2);
                                        com.transsion.athena.taaneh.aethna.b((String)var1_1);
                                    }
                                    if (var2_7 == null) return;
                                    try {
                                        var2_7.close();
                                        return;
                                    }
                                    catch (IOException var1_3) {}
                                }
                                var10_22 = Log.getStackTraceString((Throwable)var10_22);
                                com.transsion.athena.taaneh.aethna.b((String)var10_22);
                                if (var1_1 == null) break block41;
                                try {
                                    var1_1.release();
                                }
                                catch (IOException var1_4) {
                                    break block42;
                                }
                            }
                            if (var2_7 != null) {
                                var2_7.close();
                            }
                            break block46;
                        }
                        var1_1 = Log.getStackTraceString(var1_4);
                        com.transsion.athena.taaneh.aethna.b((String)var1_1);
                    }
                    if (var9_16 == null) return;
                    var9_16.close();
                    return;
                    var1_5 = Log.getStackTraceString(var1_3);
                    com.transsion.athena.taaneh.aethna.b(var1_5);
                    return;
                    catch (Throwable var10_24) {
                        var16_30 = var9_16;
                        var9_16 = var2_7;
                        var2_7 = var16_30;
                    }
                }
                if (var1_1 != null) {
                    try {
                        var1_1.release();
                    }
                    catch (IOException var1_6) {
                        break block43;
                    }
                }
                if (var9_16 != null) {
                    var9_16.close();
                }
                break block47;
            }
            var1_1 = Log.getStackTraceString(var1_6);
            com.transsion.athena.taaneh.aethna.b((String)var1_1);
        }
        if (var2_7 == null) throw var10_23;
        try {
            var2_7.close();
            throw var10_23;
        }
        catch (IOException v1) {
            var1_1 = Log.getStackTraceString(v1);
            com.transsion.athena.taaneh.aethna.b((String)var1_1);
        }
        throw var10_23;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String a() {
        block53: {
            block49: {
                block45: {
                    block43: {
                        block51: {
                            block52: {
                                block48: {
                                    block47: {
                                        block44: {
                                            block40: {
                                                block50: {
                                                    block46: {
                                                        block39: {
                                                            block41: {
                                                                block42: {
                                                                    var1_1 = new StringBuilder();
                                                                    var2_8 = com.transsion.athena.aethna.athena.c().d();
                                                                    var3_17 = anehat.a((Collection)var2_8);
                                                                    if (var3_17) {
                                                                        com.transsion.athena.taaneh.aethna.a("readBuffer passwords is empty");
                                                                        return "";
                                                                    }
                                                                    var3_17 = false;
                                                                    var4_18 = null;
                                                                    var6_20 = this.b;
                                                                    var7_21 = "rw";
                                                                    var5_19 = new RandomAccessFile((File)var6_20, (String)var7_21);
                                                                    var6_20 = var5_19.getChannel();
                                                                    var4_18 = var6_20.lock();
                                                                    var8_22 = 0L;
                                                                    var5_19.seek(var8_22);
                                                                    var7_21 = aethna.a;
                                                                    var7_21 = var7_21.array();
                                                                    var10_23 = 32808;
                                                                    var5_19.read((byte[])var7_21, 0, var10_23);
                                                                    var7_21 = aethna.a;
                                                                    var10_23 = 4;
                                                                    var11_24 = var7_21.getInt(var10_23);
                                                                    var2_8 = var2_8.get(var11_24);
                                                                    var2_8 = (byte[])var2_8;
                                                                    if (var2_8 == null) break block39;
                                                                    var7_21 = new athena((byte[])var2_8);
                                                                    var12_25 = true;
                                                                    var13_28 = 0;
lbl33:
                                                                    // 2 sources

                                                                    while (var13_28 < (var15_31 = (var14_29 = aethna.a).getInt(0))) {
                                                                        if (var13_28 != 0) ** GOTO lbl49
                                                                        var14_29 = aethna.a;
                                                                        var16_32 = (var13_28 + 10) * var10_23;
                                                                        var15_31 = var14_29.getInt(var16_32);
                                                                        var17_33 = new byte[var15_31];
                                                                        var5_19.read((byte[])var17_33, 0, var15_31);
                                                                        ** GOTO lbl58
                                                                    }
                                                                    break block39;
                                                                    {
                                                                        catch (Throwable var1_2) {
                                                                            var2_8 = var4_18;
                                                                            var4_18 = var6_20;
                                                                            break block40;
                                                                        }
                                                                        catch (Exception var2_9) {
                                                                            break block41;
                                                                        }
lbl49:
                                                                        // 1 sources

                                                                        var14_29 = aethna.a;
                                                                        var16_32 = (var13_28 + 10) * var10_23;
                                                                        {
                                                                            var15_31 = var14_29.getInt(var16_32);
                                                                            var17_33 = aethna.a;
                                                                            var18_34 = (var13_28 + 9) * var10_23;
                                                                        }
                                                                        {
                                                                            var16_32 = var17_33.getInt(var18_34);
                                                                        }
                                                                        {
                                                                            var17_33 = new byte[var15_31 -= var16_32];
                                                                            var5_19.read((byte[])var17_33, 0, var15_31);
lbl58:
                                                                            // 2 sources

                                                                            var14_29 = var7_21.a((byte[])var17_33);
                                                                            var17_33 = new String((byte[])var14_29);
                                                                        }
                                                                        var14_29 = new JSONObject((String)var17_33);
                                                                        var19_35 = "tid";
                                                                        var18_34 = (int)var14_29.has(var19_35);
                                                                        if (var18_34 == 0 || (var15_31 = (int)var14_29.has(var19_35 = "event")) == 0) break block42;
                                                                        if (var12_25) ** GOTO lbl86
                                                                        var2_8 = "\n";
                                                                        ** GOTO lbl-1000
                                                                        catch (Throwable var1_6) {
                                                                            var12_27 = false;
                                                                            var2_8 = null;
                                                                            var6_20 = null;
                                                                            break block43;
                                                                        }
                                                                        catch (Exception var2_13) {
                                                                            var5_19 = null;
                                                                            var6_20 = null;
                                                                            break block44;
                                                                        }
                                                                        catch (Throwable var1_4) {
                                                                            var12_26 = false;
                                                                            var2_8 = null;
                                                                            break block40;
                                                                        }
                                                                        catch (Exception var2_12) {
                                                                            var6_20 = null;
                                                                            break block44;
                                                                        }
lbl-1000:
                                                                        // 1 sources

                                                                        {
                                                                            var1_1.append((String)var2_8);
lbl86:
                                                                            // 2 sources

                                                                            var1_1.append((String)var17_33);
                                                                            var12_25 = false;
                                                                            var2_8 = null;
                                                                            break block42;
                                                                        }
                                                                        {
                                                                            catch (Throwable var1_3) {
                                                                                break block45;
                                                                            }
                                                                            catch (Exception var14_30) {}
                                                                            {
                                                                                var14_29 = Log.getStackTraceString(var14_30);
                                                                                com.transsion.athena.taaneh.aethna.b((String)var14_29);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                ++var13_28;
                                                                ** GOTO lbl33
                                                            }
                                                            var20_36 = var6_20;
                                                            var6_20 = var4_18;
                                                            var4_18 = var20_36;
                                                            break block44;
                                                        }
                                                        if (var4_18 != null) {
                                                            try {
                                                                var4_18.release();
                                                            }
                                                            catch (IOException var2_10) {
                                                                break block46;
                                                            }
                                                        }
                                                        var6_20.close();
                                                        break block50;
                                                    }
                                                    var2_8 = Log.getStackTraceString(var2_10);
                                                    com.transsion.athena.taaneh.aethna.b((String)var2_8);
                                                }
                                                try {
                                                    var5_19.close();
                                                    return var1_1.toString();
                                                }
                                                catch (IOException var2_11) {}
                                                break block51;
                                            }
                                            var6_20 = var4_18;
                                            var4_18 = var2_8;
                                            break block45;
                                        }
                                        try {
                                            var2_8 = Log.getStackTraceString((Throwable)var2_8);
                                            com.transsion.athena.taaneh.aethna.b((String)var2_8);
                                            var2_8 = this.b;
                                            var12_25 = var2_8.delete();
                                            if (!var12_25) break block47;
                                            var2_8 = "file deleted";
                                            com.transsion.athena.taaneh.aethna.c((String)var2_8);
                                        }
                                        catch (Throwable var1_7) {
                                            var2_8 = var4_18;
                                            var4_18 = var5_19;
                                            break block43;
                                        }
                                    }
                                    if (var6_20 != null) {
                                        try {
                                            var6_20.release();
                                        }
                                        catch (IOException var2_14) {
                                            break block48;
                                        }
                                    }
                                    if (var4_18 != null) {
                                        var4_18.close();
                                    }
                                    break block52;
                                }
                                var2_8 = Log.getStackTraceString(var2_14);
                                com.transsion.athena.taaneh.aethna.b((String)var2_8);
                            }
                            if (var5_19 == null) return var1_1.toString();
                            {
                                var5_19.close();
                                return var1_1.toString();
                            }
                        }
                        var2_15 = Log.getStackTraceString(var2_11);
                        com.transsion.athena.taaneh.aethna.b(var2_15);
                        return var1_1.toString();
                    }
                    var5_19 = var4_18;
                    var4_18 = var6_20;
                    var6_20 = var2_8;
                }
                if (var4_18 != null) {
                    try {
                        var4_18.release();
                    }
                    catch (IOException var2_16) {
                        break block49;
                    }
                }
                if (var6_20 != null) {
                    var6_20.close();
                }
                break block53;
            }
            var2_8 = Log.getStackTraceString(var2_16);
            com.transsion.athena.taaneh.aethna.b((String)var2_8);
        }
        if (var5_19 == null) throw var1_5;
        try {
            var5_19.close();
            throw var1_5;
        }
        catch (IOException v0) {
            var2_8 = Log.getStackTraceString(v0);
            com.transsion.athena.taaneh.aethna.b((String)var2_8);
        }
        throw var1_5;
    }
}

