/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.anateh;

import android.util.Base64;
import android.util.Log;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.taaneh.aethna;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class anehat {
    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String a(File var0, byte[] var1_5) {
        block28: {
            block30: {
                block29: {
                    block31: {
                        block32: {
                            block27: {
                                var2_8 = var0.exists();
                                var3_9 = "";
                                if (var2_8 == 0) return var3_9;
                                var2_8 = var0.isFile();
                                if (var2_8 == 0) {
                                    return var3_9;
                                }
                                var2_8 = 0;
                                var4_10 = null;
                                var5_11 = new FileInputStream((File)var0);
                                ** try [egrp 1[TRYBLOCK] [5, 4 : 40->48)] { 
lbl12:
                                // 1 sources

                                break block32;
lbl13:
                                // 1 sources

                                catch (Throwable var0_1) {
                                    var1_5 /* !! */  = (byte[])var0_1;
                                    break block27;
                                }
lbl16:
                                // 1 sources

                                catch (Exception var0_2) {
                                    var1_5 /* !! */  = (byte[])var0_2;
                                    ** GOTO lbl-1000
                                }
lbl19:
                                // 2 sources

                                while (true) {
                                    var4_10 = var5_11;
                                    break block28;
                                    break;
                                }
                            }
                            var0 = var4_10;
                            ** GOTO lbl19
                            catch (Throwable var0_3) {
                                var1_5 /* !! */  = (byte[])var0_3;
                                break block29;
                            }
                            catch (Exception var0_4) {
                                var1_5 /* !! */  = (byte[])var0_4;
                                break block30;
                            }
                        }
                        var0 = new ByteArrayOutputStream();
                        var2_8 = 1024;
                        try {
                            var4_10 = new byte[var2_8];
                            while ((var6_12 = var5_11.read((byte[])var4_10)) != (var7_13 = -1)) {
                                var7_13 = 0;
                                var0.write((byte[])var4_10, 0, var6_12);
                            }
                        }
                        catch (Throwable var1_6) {
                            ** continue;
                        }
                        catch (Exception var1_7) {
                            break block31;
                        }
                        var4_10 = var0.toByteArray();
                        var6_12 = ((Object)var4_10).length;
                        if (var6_12 != 0) ** GOTO lbl-1000
                        try {
                            var5_11.close();
                        }
                        catch (IOException v0) {
                            var1_5 /* !! */  = (byte[])v0.getMessage();
                            aethna.b((String)var1_5 /* !! */ );
                        }
                        try {
                            var0.close();
                            return var3_9;
                        }
                        catch (IOException v1) {
                            var0 = v1.getMessage();
                            aethna.b((String)var0);
                        }
                        return var3_9;
lbl-1000:
                        // 1 sources

                        {
                            var1_5 /* !! */  = anehat.a(var1_5 /* !! */ , (byte[])var4_10);
                            var3_9 = new String(var1_5 /* !! */ );
                        }
                        try {
                            var5_11.close();
                        }
                        catch (IOException v2) {
                            var1_5 /* !! */  = (byte[])v2.getMessage();
                            aethna.b((String)var1_5 /* !! */ );
                        }
                        try {
                            var0.close();
                            return var3_9;
                        }
                        catch (IOException v3) {
                            var0 = v3.getMessage();
                            aethna.b((String)var0);
                        }
                        return var3_9;
                    }
                    var4_10 = var0;
                    ** GOTO lbl-1000
                }
                var0 = null;
                break block28;
            }
            var5_11 = null;
lbl-1000:
            // 3 sources

            {
                var0 = Log.getStackTraceString((Throwable)var1_5 /* !! */ );
                aethna.b((String)var0);
                throw var1_5 /* !! */ ;
            }
        }
        if (var4_10 != null) {
            try {
                var4_10.close();
            }
            catch (IOException v4) {
                var4_10 = v4.getMessage();
                aethna.b((String)var4_10);
            }
        }
        if (var0 == null) throw var1_5 /* !! */ ;
        try {
            var0.close();
            throw var1_5 /* !! */ ;
        }
        catch (IOException v5) {
            var0 = v5.getMessage();
            aethna.b((String)var0);
        }
        throw var1_5 /* !! */ ;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String a(String object, byte[] byArray) {
        Exception exception2;
        if (byArray == null) {
            object = "encryptEventData password is null";
            try {
                aethna.b((String)object);
                return null;
            }
            catch (Exception exception2) {}
        } else {
            object = anehat.a(byArray, (String)object);
            int n8 = 2;
            object = Base64.encode((byte[])object, n8);
            return new String((byte[])object);
        }
        aethna.b(Log.getStackTraceString(exception2));
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String a(String object, byte[] byArray, int n8) {
        Exception exception2;
        if (byArray == null) {
            object = "decryptEventData password is null";
            try {
                aethna.b((String)object);
                return null;
            }
            catch (Exception exception2) {}
        } else {
            int n9 = 2;
            object = Base64.decode((String)object, n9);
            object = anehat.a(byArray, (byte[])object);
            return new String((byte[])object);
        }
        aethna.b(Log.getStackTraceString(exception2));
        return null;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(File serializable, String object, byte[] object2) {
        Throwable throwable222222;
        Object object3;
        block13: {
            Object object4;
            block12: {
                int n8;
                object3 = null;
                object4 = anehat.a(object2, (String)object);
                if (object4 == null || (n8 = ((byte[])object4).length) == 0) break block12;
                boolean bl = ((File)serializable).exists();
                if (!bl) {
                    bl = ((File)serializable).createNewFile();
                    if (!bl) {
                        object = "createNewFile failed";
                        serializable = new IOException((String)object);
                        throw serializable;
                    }
                    object = new FileOutputStream((File)serializable);
                } else {
                    object = new FileOutputStream((File)serializable);
                }
                object3 = object;
                ((FileOutputStream)object).write((byte[])object4);
                ((OutputStream)object).flush();
                try {
                    ((FileOutputStream)object).close();
                    return;
                }
                catch (IOException iOException) {
                    return;
                }
            }
            try {
            }
            catch (Throwable throwable222222) {
                break block13;
            }
            object4 = new StringBuilder;
            ((StringBuilder)object4)();
            String string2 = "encode failed p = ";
            ((StringBuilder)object4).append(string2);
            object2 = com.transsion.athena.config.data.model.anehat.c(object2);
            ((StringBuilder)object4).append((String)object2);
            object2 = ", m = ";
            ((StringBuilder)object4).append((String)object2);
            int n9 = ((String)object).length();
            ((StringBuilder)object4).append(n9);
            object = ((StringBuilder)object4).toString();
            serializable = new Exception((String)object);
            throw serializable;
            catch (Exception exception) {}
            object = Log.getStackTraceString(exception);
            aethna.b((String)object);
            throw exception;
        }
        if (object3 == null) throw throwable222222;
        try {
            ((FileOutputStream)object3).close();
        }
        catch (IOException iOException) {
            throw throwable222222;
        }
        throw throwable222222;
    }

    public static byte[] a(byte[] object, String object2) {
        Object object3 = new SecretKeySpec((byte[])object, "AES");
        object = Cipher.getInstance("AES/CBC/PKCS5Padding");
        byte[] byArray = ehanat.o;
        IvParameterSpec ivParameterSpec = new IvParameterSpec(byArray);
        int n8 = 1;
        ((Cipher)object).init(n8, (Key)object3, ivParameterSpec);
        object3 = "UTF-8";
        try {
            object2 = ((String)object2).getBytes((String)object3);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            throw exception;
        }
        return ((Cipher)object).doFinal((byte[])object2);
    }

    public static byte[] a(byte[] object, byte[] byArray) {
        SecretKeySpec secretKeySpec = new SecretKeySpec((byte[])object, "AES");
        object = Cipher.getInstance("AES/CBC/PKCS5Padding");
        byte[] byArray2 = ehanat.o;
        IvParameterSpec ivParameterSpec = new IvParameterSpec(byArray2);
        int n8 = 2;
        ((Cipher)object).init(n8, (Key)secretKeySpec, ivParameterSpec);
        try {
            return ((Cipher)object).doFinal(byArray);
        }
        catch (Exception exception) {
            aethna.b(Log.getStackTraceString(exception));
            throw exception;
        }
    }
}

