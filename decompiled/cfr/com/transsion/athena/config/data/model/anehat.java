/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.config.data.model;

import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import android.util.Log;
import androidx.core.util.j;
import com.transsion.athena.taaneh.aethna;
import com.transsion.athena.taaneh.athena;
import com.transsion.core.log.ObjectLogUtils;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

public class anehat {
    public static int a(Collection object, j j8) {
        boolean bl = anehat.a((Collection)object);
        int n8 = 0;
        if (bl) {
            return 0;
        }
        object = object.iterator();
        while (bl = object.hasNext()) {
            Object e9 = object.next();
            bl = j8.a(e9);
            if (!bl) continue;
            ++n8;
        }
        return n8;
    }

    public static Boolean a(Context object, String string2, boolean bl) {
        IllegalArgumentException illegalArgumentException2;
        block14: {
            int n8 = 1;
            int n9 = 2;
            object = ((Context)object).getClassLoader();
            Object object2 = "android.os.SystemProperties";
            object = ((ClassLoader)object).loadClass((String)object2);
            object2 = new Class[n9];
            Object object3 = String.class;
            object2[0] = object3;
            object3 = Boolean.TYPE;
            object2[n8] = object3;
            object3 = "getBoolean";
            object2 = ((Class)object).getMethod((String)object3, (Class<?>)object2);
            object3 = bl;
            Object[] objectArray = new Object[n9];
            objectArray[0] = string2;
            objectArray[n8] = object3;
            object = ((Method)object2).invoke(object, objectArray);
            try {
                object = (Boolean)object;
            }
            catch (IllegalArgumentException illegalArgumentException2) {
                break block14;
            }
            catch (Exception exception) {
                object = bl;
            }
            return object;
        }
        throw illegalArgumentException2;
    }

    public static Long a(Context object, String string2, long l8) {
        IllegalArgumentException illegalArgumentException2;
        block14: {
            int n8 = 1;
            int n9 = 2;
            object = ((Context)object).getClassLoader();
            Object object2 = "android.os.SystemProperties";
            object = ((ClassLoader)object).loadClass((String)object2);
            object2 = new Class[n9];
            Object object3 = String.class;
            object2[0] = object3;
            object3 = Long.TYPE;
            object2[n8] = object3;
            object3 = "getLong";
            object2 = ((Class)object).getMethod((String)object3, (Class<?>)object2);
            object3 = l8;
            Object[] objectArray = new Object[n9];
            objectArray[0] = string2;
            objectArray[n8] = object3;
            object = ((Method)object2).invoke(object, objectArray);
            try {
                object = (Long)object;
            }
            catch (IllegalArgumentException illegalArgumentException2) {
                break block14;
            }
            catch (Exception exception) {
                object = l8;
            }
            return object;
        }
        throw illegalArgumentException2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String a(InputStream inputStream) {
        try {
            StringBuilder stringBuilder = new StringBuilder();
            Object object = new InputStreamReader(inputStream);
            BufferedReader bufferedReader = new BufferedReader((Reader)object);
            while (true) {
                if ((object = bufferedReader.readLine()) == null) {
                    bufferedReader.close();
                    inputStream.close();
                    return stringBuilder.toString();
                }
                stringBuilder.append((String)object);
            }
        }
        catch (IOException iOException) {}
        ObjectLogUtils objectLogUtils = aethna.a;
        aethna.b(Log.getStackTraceString(iOException));
        return null;
    }

    public static String a(Collection object, String string2) {
        boolean bl;
        StringBuilder stringBuilder = new StringBuilder();
        object = object.iterator();
        boolean bl2 = true;
        while (bl = object.hasNext()) {
            Object object2 = object.next();
            if (bl2) {
                bl2 = false;
            } else {
                stringBuilder.append(string2);
            }
            object2 = object2.toString();
            stringBuilder.append((String)object2);
        }
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String a(byte[] byArray) {
        Object object = "MD5";
        try {
            object = MessageDigest.getInstance((String)object);
            ((MessageDigest)object).update(byArray);
            byArray = ((MessageDigest)object).digest();
            object = new StringBuilder();
            int n8 = byArray.length;
            int n9 = 0;
            while (true) {
                String string2;
                int n10;
                if (n9 >= n8) {
                    return ((StringBuilder)object).toString();
                }
                int n11 = byArray[n9] & 0xFF;
                String string3 = Integer.toHexString(n11);
                int n12 = string3.length();
                if (n12 == (n10 = 1)) {
                    string3 = "0";
                    ((StringBuilder)object).append(string3);
                    string2 = Integer.toHexString(n11);
                    ((StringBuilder)object).append(string2);
                } else {
                    string2 = Integer.toHexString(n11);
                    ((StringBuilder)object).append(string2);
                }
                ++n9;
            }
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            return "";
        }
    }

    public static JSONObject a(Context object) {
        JSONObject jSONObject = new JSONObject();
        String string2 = "model";
        Object object2 = Build.MODEL;
        jSONObject.put(string2, object2);
        string2 = "brand";
        object2 = Build.BRAND;
        jSONObject.put(string2, object2);
        string2 = "appver";
        int n8 = athena.i((Context)object);
        object2 = String.valueOf(n8);
        jSONObject.put(string2, object2);
        string2 = "anver";
        object2 = Build.VERSION.RELEASE;
        jSONObject.put(string2, object2);
        string2 = "apppkg";
        object2 = athena.h((Context)object);
        jSONObject.put(string2, object2);
        string2 = "gaid";
        object2 = com.transsion.athena.taaneh.anehat.a();
        jSONObject.put(string2, object2);
        string2 = "mcc";
        object2 = athena.f((Context)object);
        jSONObject.put(string2, object2);
        string2 = "lang";
        object2 = Locale.getDefault();
        object2 = ((Locale)object2).getLanguage();
        jSONObject.put(string2, object2);
        string2 = "installer";
        object = athena.e((Context)object);
        try {
            jSONObject.put(string2, object);
        }
        catch (Exception exception) {
            object = Log.getStackTraceString(exception);
            aethna.b((String)object);
        }
        return jSONObject;
    }

    public static void a(StringBuilder stringBuilder, Object object) {
        int n8 = stringBuilder.length();
        if (n8 == 0) {
            stringBuilder.append(object);
        } else {
            String string2 = ",";
            stringBuilder.append(string2);
            stringBuilder.append(object);
        }
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null && jSONObject2 != null) {
            boolean bl;
            Iterator<String> iterator = jSONObject.keys();
            while (bl = iterator.hasNext()) {
                String string2 = iterator.next();
                Object object = jSONObject.get(string2);
                Object object2 = "&";
                boolean bl2 = string2.contains((CharSequence)object2);
                if (bl2) {
                    Object object3;
                    bl2 = jSONObject2.has(string2);
                    if (!bl2) {
                        jSONObject2.put(string2, object);
                        continue;
                    }
                    object2 = "&add";
                    bl2 = string2.endsWith((String)object2);
                    if (bl2) {
                        long l8 = jSONObject2.getLong(string2);
                        object = object.toString();
                        long l9 = Long.parseLong((String)object) + l8;
                        jSONObject2.put(string2, l9);
                        continue;
                    }
                    object2 = "&append";
                    bl2 = string2.endsWith((String)object2);
                    if (!bl2) continue;
                    object2 = jSONObject2.get(string2);
                    boolean bl3 = object2 instanceof JSONArray;
                    if (bl3) {
                        object3 = object2;
                        object3 = (JSONArray)object2;
                        ((JSONArray)object3).put(object);
                    } else {
                        object3 = new JSONArray();
                        object2 = ((JSONArray)object3).put(object2).put(object);
                    }
                    jSONObject2.put(string2, object2);
                    continue;
                }
                jSONObject2.put(string2, object);
            }
        }
    }

    public static boolean a(Collection collection) {
        boolean bl;
        if (collection != null && !(bl = collection.isEmpty())) {
            bl = false;
            collection = null;
        } else {
            bl = true;
        }
        return bl;
    }

    public static byte[] a(String string2) {
        int n8;
        int n9;
        int n10 = string2.length();
        if (n10 < (n9 = 1)) {
            return null;
        }
        n10 = string2.length() / 2;
        byte[] byArray = new byte[n10];
        for (n9 = 0; n9 < (n8 = string2.length() / 2); ++n9) {
            n8 = n9 * 2;
            int n11 = n8 + 1;
            String string3 = string2.substring(n8, n11);
            int n12 = 16;
            int n13 = Integer.parseInt(string3, n12);
            String string4 = string2.substring(n11, n8 += 2);
            n8 = Integer.parseInt(string4, n12);
            n13 = n13 * n12 + n8;
            byArray[n9] = n8 = (int)((byte)n13);
        }
        return byArray;
    }

    public static int b(Context object) {
        String string2;
        StringBuilder stringBuilder;
        block12: {
            stringBuilder = new StringBuilder();
            string2 = athena.e((Context)object);
            String string3 = Build.MODEL;
            stringBuilder.append(string3);
            string3 = Build.BRAND;
            stringBuilder.append(string3);
            int n8 = athena.i((Context)object);
            stringBuilder.append(n8);
            string3 = Build.VERSION.RELEASE;
            stringBuilder.append(string3);
            string3 = athena.h((Context)object);
            stringBuilder.append(string3);
            object = athena.f((Context)object);
            stringBuilder.append((String)object);
            object = Locale.getDefault();
            object = ((Locale)object).getLanguage();
            stringBuilder.append((String)object);
            if (string2 != null) break block12;
            string2 = "";
        }
        try {
            stringBuilder.append(string2);
        }
        catch (Exception exception) {
            object = Log.getStackTraceString(exception);
            aethna.b((String)object);
        }
        return stringBuilder.toString().hashCode();
    }

    public static boolean b(Collection collection) {
        boolean bl;
        if (collection != null && !(bl = collection.isEmpty())) {
            bl = true;
        } else {
            bl = false;
            collection = null;
        }
        return bl;
    }

    public static byte[] b(byte[] byArray) {
        GZIPOutputStream gZIPOutputStream;
        Object object = new ByteArrayOutputStream();
        try {
            gZIPOutputStream = new GZIPOutputStream((OutputStream)object);
        }
        catch (Exception exception) {
            object = aethna.a;
            aethna.b(Log.getStackTraceString(exception));
            return null;
        }
        ((OutputStream)gZIPOutputStream).write(byArray);
        ((OutputStream)gZIPOutputStream).close();
        byArray = ((ByteArrayOutputStream)object).toByteArray();
        ((ByteArrayOutputStream)object).close();
        ((ByteArrayOutputStream)object).reset();
        return byArray;
    }

    public static String c(byte[] byArray) {
        int n8;
        if (byArray == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i8 = 0; i8 < (n8 = byArray.length); ++i8) {
            int n9;
            n8 = byArray[i8] & 0xFF;
            String string2 = Integer.toHexString(n8);
            int n10 = string2.length();
            if (n10 == (n9 = 1)) {
                StringBuilder stringBuilder = new StringBuilder();
                n9 = 48;
                stringBuilder.append((char)n9);
                stringBuilder.append(string2);
                string2 = stringBuilder.toString();
            }
            string2 = string2.toUpperCase();
            stringBuffer.append(string2);
        }
        return stringBuffer.toString();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean c(Context object) {
        boolean bl = false;
        String string2 = "power";
        try {
            object = ((Context)object).getSystemService(string2);
        }
        catch (Exception exception) {
            return bl;
        }
        object = (PowerManager)object;
        if (object == null) return bl;
        boolean bl2 = ((PowerManager)object).isScreenOn();
        if (!bl2) return bl;
        return true;
    }

    /*
     * Exception decompiling
     */
    public static byte[] d(byte[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 7[TRYBLOCK] [15, 14 : 92->96)] java.lang.Throwable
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
}

