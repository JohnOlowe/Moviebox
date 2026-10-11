package com.transsion.athena.anateh;

import android.util.Base64;
import android.util.Log;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.taaneh.aethna;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: source */
public class anehat {
    public static byte[] a(byte[] bArr, String str) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
        instance.init(1, secretKeySpec, new IvParameterSpec(ehanat.f51924o));
        try {
            return instance.doFinal(str.getBytes("UTF-8"));
        } catch (Exception e11) {
            e11.printStackTrace();
            throw e11;
        }
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
        instance.init(2, secretKeySpec, new IvParameterSpec(ehanat.f51924o));
        try {
            return instance.doFinal(bArr2);
        } catch (Exception e11) {
            aethna.b(Log.getStackTraceString(e11));
            throw e11;
        }
    }

    public static void a(File file, String str, byte[] bArr) throws Exception {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            byte[] a11 = a(bArr, str);
            if (a11 == null || a11.length == 0) {
                throw new Exception("encode failed p = " + com.transsion.athena.config.data.model.anehat.c(bArr) + ", m = " + str.length());
            }
            if (file.exists()) {
                fileOutputStream = new FileOutputStream(file);
            } else if (file.createNewFile()) {
                fileOutputStream = new FileOutputStream(file);
            } else {
                throw new IOException("createNewFile failed");
            }
            FileOutputStream fileOutputStream3 = fileOutputStream;
            fileOutputStream3.write(a11);
            fileOutputStream3.flush();
            try {
                fileOutputStream3.close();
            } catch (IOException unused) {
            }
        } catch (Exception e11) {
            aethna.b(Log.getStackTraceString(e11));
            throw e11;
        } catch (Throwable th2) {
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused2) {
                }
            }
            throw th2;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v6, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v12, resolved type: java.io.ByteArrayOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v18, resolved type: java.io.FileInputStream} */
    /* JADX WARNING: type inference failed for: r5v1, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARNING: type inference failed for: r5v9 */
    /* JADX WARNING: type inference failed for: r5v17 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0090 A[SYNTHETIC, Splitter:B:58:0x0090] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x009e A[SYNTHETIC, Splitter:B:63:0x009e] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a(java.io.File r5, byte[] r6) throws java.lang.Exception {
        /*
            boolean r0 = r5.exists()
            java.lang.String r1 = ""
            if (r0 == 0) goto L_0x00ab
            boolean r0 = r5.isFile()
            if (r0 != 0) goto L_0x0010
            goto L_0x00ab
        L_0x0010:
            r0 = 0
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ Exception -> 0x0080, all -> 0x007d }
            r2.<init>(r5)     // Catch:{ Exception -> 0x0080, all -> 0x007d }
            java.io.ByteArrayOutputStream r5 = new java.io.ByteArrayOutputStream     // Catch:{ Exception -> 0x0078 }
            r5.<init>()     // Catch:{ Exception -> 0x0078 }
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r0 = new byte[r0]     // Catch:{ Exception -> 0x002d, all -> 0x002b }
        L_0x001f:
            int r3 = r2.read(r0)     // Catch:{ Exception -> 0x002d, all -> 0x002b }
            r4 = -1
            if (r3 == r4) goto L_0x002f
            r4 = 0
            r5.write(r0, r4, r3)     // Catch:{ Exception -> 0x002d, all -> 0x002b }
            goto L_0x001f
        L_0x002b:
            r6 = move-exception
            goto L_0x0071
        L_0x002d:
            r6 = move-exception
            goto L_0x0073
        L_0x002f:
            byte[] r0 = r5.toByteArray()     // Catch:{ Exception -> 0x002d, all -> 0x002b }
            int r3 = r0.length     // Catch:{ Exception -> 0x002d, all -> 0x002b }
            if (r3 != 0) goto L_0x004f
            r2.close()     // Catch:{ IOException -> 0x003a }
            goto L_0x0042
        L_0x003a:
            r6 = move-exception
            java.lang.String r6 = r6.getMessage()
            com.transsion.athena.taaneh.aethna.b(r6)
        L_0x0042:
            r5.close()     // Catch:{ IOException -> 0x0046 }
            goto L_0x004e
        L_0x0046:
            r5 = move-exception
            java.lang.String r5 = r5.getMessage()
            com.transsion.athena.taaneh.aethna.b(r5)
        L_0x004e:
            return r1
        L_0x004f:
            java.lang.String r1 = new java.lang.String     // Catch:{ Exception -> 0x002d, all -> 0x002b }
            byte[] r6 = a((byte[]) r6, (byte[]) r0)     // Catch:{ Exception -> 0x002d, all -> 0x002b }
            r1.<init>(r6)     // Catch:{ Exception -> 0x002d, all -> 0x002b }
            r2.close()     // Catch:{ IOException -> 0x005c }
            goto L_0x0064
        L_0x005c:
            r6 = move-exception
            java.lang.String r6 = r6.getMessage()
            com.transsion.athena.taaneh.aethna.b(r6)
        L_0x0064:
            r5.close()     // Catch:{ IOException -> 0x0068 }
            goto L_0x0070
        L_0x0068:
            r5 = move-exception
            java.lang.String r5 = r5.getMessage()
            com.transsion.athena.taaneh.aethna.b(r5)
        L_0x0070:
            return r1
        L_0x0071:
            r0 = r2
            goto L_0x008e
        L_0x0073:
            r0 = r5
            goto L_0x0086
        L_0x0075:
            r5 = move-exception
            r6 = r5
            goto L_0x007b
        L_0x0078:
            r5 = move-exception
            r6 = r5
            goto L_0x0086
        L_0x007b:
            r5 = r0
            goto L_0x0071
        L_0x007d:
            r5 = move-exception
            r6 = r5
            goto L_0x0083
        L_0x0080:
            r5 = move-exception
            r6 = r5
            goto L_0x0085
        L_0x0083:
            r5 = r0
            goto L_0x008e
        L_0x0085:
            r2 = r0
        L_0x0086:
            java.lang.String r5 = android.util.Log.getStackTraceString(r6)     // Catch:{ all -> 0x0075 }
            com.transsion.athena.taaneh.aethna.b(r5)     // Catch:{ all -> 0x0075 }
            throw r6     // Catch:{ all -> 0x0075 }
        L_0x008e:
            if (r0 == 0) goto L_0x009c
            r0.close()     // Catch:{ IOException -> 0x0094 }
            goto L_0x009c
        L_0x0094:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            com.transsion.athena.taaneh.aethna.b(r0)
        L_0x009c:
            if (r5 == 0) goto L_0x00aa
            r5.close()     // Catch:{ IOException -> 0x00a2 }
            goto L_0x00aa
        L_0x00a2:
            r5 = move-exception
            java.lang.String r5 = r5.getMessage()
            com.transsion.athena.taaneh.aethna.b(r5)
        L_0x00aa:
            throw r6
        L_0x00ab:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.anateh.anehat.a(java.io.File, byte[]):java.lang.String");
    }

    public static String a(String str, byte[] bArr) {
        if (bArr != null) {
            return new String(Base64.encode(a(bArr, str), 2));
        }
        try {
            aethna.b("encryptEventData password is null");
            return null;
        } catch (Exception e11) {
            aethna.b(Log.getStackTraceString(e11));
            return null;
        }
    }

    public static String a(String str, byte[] bArr, int i11) {
        if (bArr != null) {
            return new String(a(bArr, Base64.decode(str, 2)));
        }
        try {
            aethna.b("decryptEventData password is null");
            return null;
        } catch (Exception e11) {
            aethna.b(Log.getStackTraceString(e11));
            return null;
        }
    }
}
