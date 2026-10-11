package com.transsion.athena.hatnea;

import com.transsion.athena.anateh.athena;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: source */
public class anehat {

    /* renamed from: a  reason: collision with root package name */
    private static SSLSocketFactory f52064a;

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x007a, code lost:
        r11 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x007b, code lost:
        r3 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0111, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        com.transsion.athena.taaneh.aethna.b("print request config exception:%s", r12.getMessage());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x019c, code lost:
        r3.disconnect();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x007a A[Catch:{ Exception -> 0x007e, all -> 0x007a }, ExcHandler: all (th java.lang.Throwable), Splitter:B:3:0x0065] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0193  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x019c  */
    /* JADX WARNING: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static com.transsion.athena.hatnea.ehanat<java.lang.String> a(java.lang.String r11, java.lang.String r12, long r13) {
        /*
            r0 = 0
            r1 = 1
            r2 = -1
            r3 = 0
            java.lang.String r4 = "AES"
            javax.crypto.KeyGenerator r4 = javax.crypto.KeyGenerator.getInstance(r4)     // Catch:{ Exception -> 0x0187 }
            r5 = 128(0x80, float:1.8E-43)
            r4.init(r5)     // Catch:{ Exception -> 0x0187 }
            javax.crypto.SecretKey r4 = r4.generateKey()     // Catch:{ Exception -> 0x0187 }
            byte[] r4 = r4.getEncoded()     // Catch:{ Exception -> 0x0187 }
            java.lang.String r4 = com.transsion.athena.config.data.model.anehat.c((byte[]) r4)     // Catch:{ Exception -> 0x0187 }
            com.transsion.athena.anateh.athena r5 = new com.transsion.athena.anateh.athena     // Catch:{ Exception -> 0x0187 }
            byte[] r6 = r4.getBytes()     // Catch:{ Exception -> 0x0187 }
            r5.<init>(r6)     // Catch:{ Exception -> 0x0187 }
            byte[] r6 = r5.a((java.lang.String) r12)     // Catch:{ Exception -> 0x0187 }
            nq.a r7 = new nq.a     // Catch:{ Exception -> 0x0187 }
            java.lang.String r8 = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEArNrm4jErOdstd1P5L1X/\nCGSS6NKf4glPrFbTM97aE9ZKGUiMALIV8W7FClAgLZdtTZkL5XEQdbX4RB/C6edc\nnN2ifla6sVu23y78FMiL6smp9ayE7Y3gSEfB3md4nvEUpyRUu4wYLIf9nVR36okK\nGCerxYdLtDbJ69Rux4lgE5C9a6qLfV6BzjJYONk/vQhGQYT6qes+TFtXV0hvF8UM\nDG+0GfA3MiQue/Ny8uIPBykDPS1dcIADzVos2fXs/o2aFTrkdVjiX8irwYBze69K\nzFx18H12iZ9gG1VztMbHetvImBoXeCOwjTc5RnGIz+Hya96pxJLK2DcSlAaHEs1H\nOQIDAQAB"
            r7.<init>(r8)     // Catch:{ Exception -> 0x0187 }
            byte[] r4 = r7.d(r4)     // Catch:{ Exception -> 0x0187 }
            r7 = 2
            java.lang.String r4 = android.util.Base64.encodeToString(r4, r7)     // Catch:{ Exception -> 0x0187 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0187 }
            r8.<init>()     // Catch:{ Exception -> 0x0187 }
            java.lang.String r6 = android.util.Base64.encodeToString(r6, r7)     // Catch:{ Exception -> 0x0187 }
            r8.append(r6)     // Catch:{ Exception -> 0x0187 }
            java.lang.String r6 = ","
            r8.append(r6)     // Catch:{ Exception -> 0x0187 }
            r8.append(r4)     // Catch:{ Exception -> 0x0187 }
            java.lang.String r4 = r8.toString()     // Catch:{ Exception -> 0x0187 }
            java.net.URL r6 = new java.net.URL     // Catch:{ Exception -> 0x0187 }
            java.lang.String r8 = com.transsion.gslb.GslbSdk.getDomain((java.lang.String) r11, (boolean) r1)     // Catch:{ Exception -> 0x0187 }
            r6.<init>(r8)     // Catch:{ Exception -> 0x0187 }
            java.net.URLConnection r8 = r6.openConnection()     // Catch:{ Exception -> 0x0187 }
            java.lang.Object r8 = com.google.firebase.perf.network.FirebasePerfUrlConnection.instrument(r8)     // Catch:{ Exception -> 0x0187 }
            java.net.URLConnection r8 = (java.net.URLConnection) r8     // Catch:{ Exception -> 0x0187 }
            java.net.HttpURLConnection r8 = (java.net.HttpURLConnection) r8     // Catch:{ Exception -> 0x0187 }
            boolean r9 = r8 instanceof javax.net.ssl.HttpsURLConnection     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            if (r9 == 0) goto L_0x0094
            javax.net.ssl.SSLSocketFactory r9 = f52064a     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            if (r9 != 0) goto L_0x0082
            javax.net.ssl.SSLContext r9 = com.transsion.athena.ehanat.athena.a()     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            if (r9 == 0) goto L_0x0082
            javax.net.ssl.SSLSocketFactory r9 = r9.getSocketFactory()     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            f52064a = r9     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            goto L_0x0082
        L_0x007a:
            r11 = move-exception
            r3 = r8
            goto L_0x019a
        L_0x007e:
            r11 = move-exception
            r3 = r8
            goto L_0x0188
        L_0x0082:
            javax.net.ssl.SSLSocketFactory r9 = f52064a     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            if (r9 == 0) goto L_0x0094
            r10 = r8
            javax.net.ssl.HttpsURLConnection r10 = (javax.net.ssl.HttpsURLConnection) r10     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            r10.setSSLSocketFactory(r9)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            r9 = r8
            javax.net.ssl.HttpsURLConnection r9 = (javax.net.ssl.HttpsURLConnection) r9     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            com.transsion.athena.ehanat.athena$aethna r10 = com.transsion.athena.ehanat.athena.f52006a     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            r9.setHostnameVerifier(r10)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
        L_0x0094:
            java.lang.String r9 = "accept"
            java.lang.String r10 = "*/*"
            r8.setRequestProperty(r9, r10)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            java.lang.String r9 = "Content-Length"
            int r10 = r4.length()     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            java.lang.String r10 = java.lang.String.valueOf(r10)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            r8.setRequestProperty(r9, r10)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            java.lang.String r9 = "encrypt-level"
            java.lang.String r10 = "2"
            r8.setRequestProperty(r9, r10)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            java.lang.String r9 = "ver"
            java.lang.String r10 = java.lang.String.valueOf(r13)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            r8.setRequestProperty(r9, r10)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            java.lang.String r9 = "vn"
            java.lang.String r10 = "1"
            r8.setRequestProperty(r9, r10)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            java.lang.String r9 = "POST"
            r8.setRequestMethod(r9)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            r9 = 20000(0x4e20, float:2.8026E-41)
            r8.setReadTimeout(r9)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            r9 = 30000(0x7530, float:4.2039E-41)
            r8.setConnectTimeout(r9)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            r8.setDoInput(r1)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            r8.setDoOutput(r1)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            java.io.PrintWriter r9 = new java.io.PrintWriter     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            java.io.OutputStream r10 = r8.getOutputStream()     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            r9.<init>(r10)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            r9.write(r4)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            r9.flush()     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            r9.close()     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            int r4 = r8.getResponseCode()     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch:{ Exception -> 0x0111, all -> 0x007a }
            r9.<init>()     // Catch:{ Exception -> 0x0111, all -> 0x007a }
            java.lang.String r10 = "url"
            r9.put(r10, r6)     // Catch:{ Exception -> 0x0111, all -> 0x007a }
            java.lang.String r6 = "params"
            r9.put(r6, r12)     // Catch:{ Exception -> 0x0111, all -> 0x007a }
            java.lang.String r12 = "version"
            r9.put(r12, r13)     // Catch:{ Exception -> 0x0111, all -> 0x007a }
            java.lang.String r12 = "code"
            r9.put(r12, r4)     // Catch:{ Exception -> 0x0111, all -> 0x007a }
            java.lang.String r12 = "--> request config:%s"
            java.lang.String r13 = r9.toString()     // Catch:{ Exception -> 0x0111, all -> 0x007a }
            java.lang.Object[] r14 = new java.lang.Object[r1]     // Catch:{ Exception -> 0x0111, all -> 0x007a }
            r14[r0] = r13     // Catch:{ Exception -> 0x0111, all -> 0x007a }
            com.transsion.athena.taaneh.aethna.c(r12, r14)     // Catch:{ Exception -> 0x0111, all -> 0x007a }
            goto L_0x011f
        L_0x0111:
            r12 = move-exception
            java.lang.String r13 = "print request config exception:%s"
            java.lang.String r12 = r12.getMessage()     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            java.lang.Object[] r14 = new java.lang.Object[r1]     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            r14[r0] = r12     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            com.transsion.athena.taaneh.aethna.b(r13, r14)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
        L_0x011f:
            r12 = 200(0xc8, float:2.8E-43)
            if (r4 != r12) goto L_0x0176
            java.io.InputStream r12 = r8.getInputStream()     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            java.lang.String r12 = com.transsion.athena.config.data.model.anehat.a((java.io.InputStream) r12)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            java.lang.String r13 = "{}"
            boolean r13 = android.text.TextUtils.equals(r13, r12)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            if (r13 == 0) goto L_0x0139
            com.transsion.athena.hatnea.ehanat r11 = new com.transsion.athena.hatnea.ehanat     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            r11.<init>(r1, r3)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            goto L_0x0195
        L_0x0139:
            boolean r13 = android.text.TextUtils.isEmpty(r12)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            if (r13 == 0) goto L_0x0145
            com.transsion.athena.hatnea.ehanat r11 = new com.transsion.athena.hatnea.ehanat     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            r11.<init>(r2, r3)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            goto L_0x0195
        L_0x0145:
            java.lang.String r13 = "secret"
            boolean r11 = r11.contains(r13)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            if (r11 == 0) goto L_0x015d
            byte[] r11 = android.util.Base64.decode(r12, r7)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            byte[] r11 = r5.a((byte[]) r11)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            java.lang.String r12 = new java.lang.String     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            java.nio.charset.Charset r13 = java.nio.charset.StandardCharsets.UTF_8     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            r12.<init>(r11, r13)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            goto L_0x0170
        L_0x015d:
            byte[] r11 = android.util.Base64.decode(r12, r7)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            byte[] r11 = r5.a((byte[]) r11)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            byte[] r11 = com.transsion.athena.config.data.model.anehat.d(r11)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            java.lang.String r12 = new java.lang.String     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            java.nio.charset.Charset r13 = java.nio.charset.StandardCharsets.UTF_8     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            r12.<init>(r11, r13)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
        L_0x0170:
            com.transsion.athena.hatnea.ehanat r11 = new com.transsion.athena.hatnea.ehanat     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            r11.<init>(r0, r12)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            goto L_0x0195
        L_0x0176:
            java.io.InputStream r11 = r8.getErrorStream()     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            java.lang.String r11 = com.transsion.athena.config.data.model.anehat.a((java.io.InputStream) r11)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            com.transsion.athena.hatnea.ehanat r12 = new com.transsion.athena.hatnea.ehanat     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            r12.<init>(r2, r11)     // Catch:{ Exception -> 0x007e, all -> 0x007a }
            r11 = r12
            goto L_0x0195
        L_0x0185:
            r11 = move-exception
            goto L_0x019a
        L_0x0187:
            r11 = move-exception
        L_0x0188:
            com.transsion.athena.hatnea.ehanat r12 = new com.transsion.athena.hatnea.ehanat     // Catch:{ all -> 0x0185 }
            java.lang.String r11 = r11.getMessage()     // Catch:{ all -> 0x0185 }
            r12.<init>(r2, r11)     // Catch:{ all -> 0x0185 }
            if (r3 == 0) goto L_0x0199
            r11 = r12
            r8 = r3
        L_0x0195:
            r8.disconnect()
            r12 = r11
        L_0x0199:
            return r12
        L_0x019a:
            if (r3 == 0) goto L_0x019f
            r3.disconnect()
        L_0x019f:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.hatnea.anehat.a(java.lang.String, java.lang.String, long):com.transsion.athena.hatnea.ehanat");
    }

    private static athena a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return new athena(bArr);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0080, code lost:
        if (r4 == null) goto L_0x0085;
     */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0071 A[Catch:{ all -> 0x0027 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0079 A[Catch:{ all -> 0x0027 }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0094  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static com.transsion.athena.hatnea.ehanat<java.lang.Long> a(java.lang.String r4) {
        /*
            r0 = 0
            java.net.URL r1 = new java.net.URL     // Catch:{ Exception -> 0x0069, all -> 0x0064 }
            r1.<init>(r4)     // Catch:{ Exception -> 0x0069, all -> 0x0064 }
            java.net.URLConnection r4 = r1.openConnection()     // Catch:{ Exception -> 0x0069, all -> 0x0064 }
            java.lang.Object r4 = com.google.firebase.perf.network.FirebasePerfUrlConnection.instrument(r4)     // Catch:{ Exception -> 0x0069, all -> 0x0064 }
            java.net.URLConnection r4 = (java.net.URLConnection) r4     // Catch:{ Exception -> 0x0069, all -> 0x0064 }
            java.net.HttpURLConnection r4 = (java.net.HttpURLConnection) r4     // Catch:{ Exception -> 0x0069, all -> 0x0064 }
            boolean r0 = r4 instanceof javax.net.ssl.HttpsURLConnection     // Catch:{ Exception -> 0x002a }
            if (r0 == 0) goto L_0x003e
            javax.net.ssl.SSLSocketFactory r0 = f52064a     // Catch:{ Exception -> 0x002a }
            if (r0 != 0) goto L_0x002c
            javax.net.ssl.SSLContext r0 = com.transsion.athena.ehanat.athena.a()     // Catch:{ Exception -> 0x002a }
            if (r0 == 0) goto L_0x002c
            javax.net.ssl.SSLSocketFactory r0 = r0.getSocketFactory()     // Catch:{ Exception -> 0x002a }
            f52064a = r0     // Catch:{ Exception -> 0x002a }
            goto L_0x002c
        L_0x0027:
            r0 = move-exception
            goto L_0x0092
        L_0x002a:
            r0 = move-exception
            goto L_0x006d
        L_0x002c:
            javax.net.ssl.SSLSocketFactory r0 = f52064a     // Catch:{ Exception -> 0x002a }
            if (r0 == 0) goto L_0x003e
            r1 = r4
            javax.net.ssl.HttpsURLConnection r1 = (javax.net.ssl.HttpsURLConnection) r1     // Catch:{ Exception -> 0x002a }
            r1.setSSLSocketFactory(r0)     // Catch:{ Exception -> 0x002a }
            r0 = r4
            javax.net.ssl.HttpsURLConnection r0 = (javax.net.ssl.HttpsURLConnection) r0     // Catch:{ Exception -> 0x002a }
            com.transsion.athena.ehanat.athena$aethna r1 = com.transsion.athena.ehanat.athena.f52006a     // Catch:{ Exception -> 0x002a }
            r0.setHostnameVerifier(r1)     // Catch:{ Exception -> 0x002a }
        L_0x003e:
            r0 = 10000(0x2710, float:1.4013E-41)
            r4.setReadTimeout(r0)     // Catch:{ Exception -> 0x002a }
            r4.setConnectTimeout(r0)     // Catch:{ Exception -> 0x002a }
            int r0 = r4.getResponseCode()     // Catch:{ Exception -> 0x002a }
            r1 = 200(0xc8, float:2.8E-43)
            if (r0 < r1) goto L_0x0082
            r1 = 400(0x190, float:5.6E-43)
            if (r0 >= r1) goto L_0x0082
            com.transsion.athena.hatnea.ehanat r0 = new com.transsion.athena.hatnea.ehanat     // Catch:{ Exception -> 0x002a }
            long r1 = r4.getDate()     // Catch:{ Exception -> 0x002a }
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch:{ Exception -> 0x002a }
            r2 = 0
            r0.<init>(r2, r1)     // Catch:{ Exception -> 0x002a }
            r4.disconnect()
            return r0
        L_0x0064:
            r4 = move-exception
            r3 = r0
            r0 = r4
            r4 = r3
            goto L_0x0092
        L_0x0069:
            r4 = move-exception
            r3 = r0
            r0 = r4
            r4 = r3
        L_0x006d:
            boolean r1 = r0 instanceof java.net.UnknownHostException     // Catch:{ all -> 0x0027 }
            if (r1 == 0) goto L_0x0079
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x0027 }
            com.transsion.athena.taaneh.aethna.b(r0)     // Catch:{ all -> 0x0027 }
            goto L_0x0080
        L_0x0079:
            java.lang.String r0 = android.util.Log.getStackTraceString(r0)     // Catch:{ all -> 0x0027 }
            com.transsion.athena.taaneh.aethna.b(r0)     // Catch:{ all -> 0x0027 }
        L_0x0080:
            if (r4 == 0) goto L_0x0085
        L_0x0082:
            r4.disconnect()
        L_0x0085:
            com.transsion.athena.hatnea.ehanat r4 = new com.transsion.athena.hatnea.ehanat
            r0 = 0
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r1 = -1
            r4.<init>(r1, r0)
            return r4
        L_0x0092:
            if (r4 == 0) goto L_0x0097
            r4.disconnect()
        L_0x0097:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.hatnea.anehat.a(java.lang.String):com.transsion.athena.hatnea.ehanat");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0033, code lost:
        r10 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0034, code lost:
        r4 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x010b, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:?, code lost:
        com.transsion.athena.taaneh.aethna.b("print request config exception:%s", r10.getMessage());
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0033 A[Catch:{ Exception -> 0x0037, all -> 0x0033 }, ExcHandler: all (th java.lang.Throwable), Splitter:B:3:0x001e] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0171  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x017a  */
    /* JADX WARNING: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static com.transsion.athena.hatnea.ehanat<java.lang.String> a(java.lang.String r9, java.lang.String r10, long r11, int r13) {
        /*
            r0 = 0
            r1 = 1
            com.transsion.athena.hatnea.ehanat r2 = new com.transsion.athena.hatnea.ehanat
            r3 = -1
            r4 = 0
            r2.<init>(r3, r4)
            java.net.URL r5 = new java.net.URL     // Catch:{ Exception -> 0x0165 }
            java.lang.String r9 = com.transsion.gslb.GslbSdk.getDomain((java.lang.String) r9, (boolean) r1)     // Catch:{ Exception -> 0x0165 }
            r5.<init>(r9)     // Catch:{ Exception -> 0x0165 }
            java.net.URLConnection r9 = r5.openConnection()     // Catch:{ Exception -> 0x0165 }
            java.lang.Object r9 = com.google.firebase.perf.network.FirebasePerfUrlConnection.instrument(r9)     // Catch:{ Exception -> 0x0165 }
            java.net.URLConnection r9 = (java.net.URLConnection) r9     // Catch:{ Exception -> 0x0165 }
            java.net.HttpURLConnection r9 = (java.net.HttpURLConnection) r9     // Catch:{ Exception -> 0x0165 }
            boolean r6 = r9 instanceof javax.net.ssl.HttpsURLConnection     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            if (r6 == 0) goto L_0x004d
            javax.net.ssl.SSLSocketFactory r6 = f52064a     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            if (r6 != 0) goto L_0x003b
            javax.net.ssl.SSLContext r6 = com.transsion.athena.ehanat.athena.a()     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            if (r6 == 0) goto L_0x003b
            javax.net.ssl.SSLSocketFactory r6 = r6.getSocketFactory()     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            f52064a = r6     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            goto L_0x003b
        L_0x0033:
            r10 = move-exception
            r4 = r9
            goto L_0x0178
        L_0x0037:
            r10 = move-exception
            r4 = r9
            goto L_0x0166
        L_0x003b:
            javax.net.ssl.SSLSocketFactory r6 = f52064a     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            if (r6 == 0) goto L_0x004d
            r7 = r9
            javax.net.ssl.HttpsURLConnection r7 = (javax.net.ssl.HttpsURLConnection) r7     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            r7.setSSLSocketFactory(r6)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            r6 = r9
            javax.net.ssl.HttpsURLConnection r6 = (javax.net.ssl.HttpsURLConnection) r6     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            com.transsion.athena.ehanat.athena$aethna r7 = com.transsion.athena.ehanat.athena.f52006a     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            r6.setHostnameVerifier(r7)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
        L_0x004d:
            byte[] r6 = r10.getBytes()     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            com.transsion.athena.aethna.athena r7 = com.transsion.athena.aethna.athena.c()     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            android.util.Pair r7 = r7.i()     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            java.lang.Object r8 = r7.second     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            byte[] r8 = (byte[]) r8     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            com.transsion.athena.anateh.athena r8 = a((byte[]) r8)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            if (r8 != 0) goto L_0x0069
            if (r9 == 0) goto L_0x0068
            r9.disconnect()
        L_0x0068:
            return r2
        L_0x0069:
            byte[] r2 = r8.b(r6)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            r6 = 2
            java.lang.String r2 = android.util.Base64.encodeToString(r2, r6)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            byte[] r2 = r2.getBytes()     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            java.lang.String r8 = "index"
            java.lang.Object r7 = r7.first     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            java.lang.Integer r7 = (java.lang.Integer) r7     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            int r7 = r7.intValue()     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            int r7 = r7 + r1
            java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            r9.setRequestProperty(r8, r7)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            java.lang.String r7 = "accept"
            java.lang.String r8 = "*/*"
            r9.setRequestProperty(r7, r8)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            java.lang.String r7 = "Content-Length"
            int r8 = r2.length     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            java.lang.String r8 = java.lang.String.valueOf(r8)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            r9.setRequestProperty(r7, r8)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            java.lang.String r7 = "ver"
            java.lang.String r8 = java.lang.String.valueOf(r11)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            r9.setRequestProperty(r7, r8)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            java.lang.String r7 = "vn"
            java.lang.String r8 = "1"
            r9.setRequestProperty(r7, r8)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            java.lang.String r7 = "app"
            java.lang.String r13 = java.lang.String.valueOf(r13)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            r9.setRequestProperty(r7, r13)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            java.lang.String r13 = "model"
            java.lang.String r7 = android.os.Build.MODEL     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            r9.setRequestProperty(r13, r7)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            java.lang.String r13 = "POST"
            r9.setRequestMethod(r13)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            r13 = 20000(0x4e20, float:2.8026E-41)
            r9.setReadTimeout(r13)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            r13 = 30000(0x7530, float:4.2039E-41)
            r9.setConnectTimeout(r13)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            r9.setDoInput(r1)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            r9.setDoOutput(r1)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            java.io.DataOutputStream r13 = new java.io.DataOutputStream     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            java.io.OutputStream r7 = r9.getOutputStream()     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            r13.<init>(r7)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            r13.write(r2)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            r13.flush()     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            r13.close()     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            int r13 = r9.getResponseCode()     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ Exception -> 0x010b, all -> 0x0033 }
            r2.<init>()     // Catch:{ Exception -> 0x010b, all -> 0x0033 }
            java.lang.String r7 = "url"
            r2.put(r7, r5)     // Catch:{ Exception -> 0x010b, all -> 0x0033 }
            java.lang.String r5 = "params"
            r2.put(r5, r10)     // Catch:{ Exception -> 0x010b, all -> 0x0033 }
            java.lang.String r10 = "version"
            r2.put(r10, r11)     // Catch:{ Exception -> 0x010b, all -> 0x0033 }
            java.lang.String r10 = "code"
            r2.put(r10, r13)     // Catch:{ Exception -> 0x010b, all -> 0x0033 }
            java.lang.String r10 = "--> request config:%s"
            java.lang.String r11 = r2.toString()     // Catch:{ Exception -> 0x010b, all -> 0x0033 }
            java.lang.Object[] r12 = new java.lang.Object[r1]     // Catch:{ Exception -> 0x010b, all -> 0x0033 }
            r12[r0] = r11     // Catch:{ Exception -> 0x010b, all -> 0x0033 }
            com.transsion.athena.taaneh.aethna.c(r10, r12)     // Catch:{ Exception -> 0x010b, all -> 0x0033 }
            goto L_0x0119
        L_0x010b:
            r10 = move-exception
            java.lang.String r11 = "print request config exception:%s"
            java.lang.String r10 = r10.getMessage()     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            java.lang.Object[] r12 = new java.lang.Object[r1]     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            r12[r0] = r10     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            com.transsion.athena.taaneh.aethna.b(r11, r12)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
        L_0x0119:
            r10 = 200(0xc8, float:2.8E-43)
            if (r13 != r10) goto L_0x0154
            java.io.InputStream r10 = r9.getInputStream()     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            java.lang.String r10 = com.transsion.athena.config.data.model.anehat.a((java.io.InputStream) r10)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            java.lang.String r11 = "{}"
            boolean r11 = android.text.TextUtils.equals(r11, r10)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            if (r11 == 0) goto L_0x0133
            com.transsion.athena.hatnea.ehanat r10 = new com.transsion.athena.hatnea.ehanat     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            r10.<init>(r1, r4)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            goto L_0x0173
        L_0x0133:
            boolean r11 = android.text.TextUtils.isEmpty(r10)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            if (r11 == 0) goto L_0x013f
            com.transsion.athena.hatnea.ehanat r10 = new com.transsion.athena.hatnea.ehanat     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            r10.<init>(r3, r4)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            goto L_0x0173
        L_0x013f:
            byte[] r10 = android.util.Base64.decode(r10, r6)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            byte[] r10 = com.transsion.athena.config.data.model.anehat.d(r10)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            java.lang.String r11 = new java.lang.String     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            java.nio.charset.Charset r12 = java.nio.charset.StandardCharsets.UTF_8     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            r11.<init>(r10, r12)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            com.transsion.athena.hatnea.ehanat r10 = new com.transsion.athena.hatnea.ehanat     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            r10.<init>(r0, r11)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            goto L_0x0173
        L_0x0154:
            java.io.InputStream r10 = r9.getErrorStream()     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            java.lang.String r10 = com.transsion.athena.config.data.model.anehat.a((java.io.InputStream) r10)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            com.transsion.athena.hatnea.ehanat r11 = new com.transsion.athena.hatnea.ehanat     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            r11.<init>(r3, r10)     // Catch:{ Exception -> 0x0037, all -> 0x0033 }
            r10 = r11
            goto L_0x0173
        L_0x0163:
            r10 = move-exception
            goto L_0x0178
        L_0x0165:
            r10 = move-exception
        L_0x0166:
            com.transsion.athena.hatnea.ehanat r9 = new com.transsion.athena.hatnea.ehanat     // Catch:{ all -> 0x0163 }
            java.lang.String r10 = r10.getMessage()     // Catch:{ all -> 0x0163 }
            r9.<init>(r3, r10)     // Catch:{ all -> 0x0163 }
            if (r4 == 0) goto L_0x0177
            r10 = r9
            r9 = r4
        L_0x0173:
            r9.disconnect()
            r9 = r10
        L_0x0177:
            return r9
        L_0x0178:
            if (r4 == 0) goto L_0x017d
            r4.disconnect()
        L_0x017d:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.hatnea.anehat.a(java.lang.String, java.lang.String, long, int):com.transsion.athena.hatnea.ehanat");
    }

    /* JADX WARNING: Removed duplicated region for block: B:92:0x025c A[Catch:{ all -> 0x0255 }] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0264 A[Catch:{ all -> 0x0255 }] */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x026d  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x027d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static com.transsion.athena.hatnea.ehanat<com.transsion.athena.hatnea.aatnhe> a(long r17, byte[] r19, int r20, com.transsion.athena.config.data.model.aethna r21) {
        /*
            r0 = r17
            r2 = r20
            r3 = r21
            r4 = 0
            r5 = 1
            java.lang.String r6 = ""
            com.transsion.athena.hatnea.ehanat r7 = new com.transsion.athena.hatnea.ehanat
            com.transsion.athena.hatnea.aatnhe r8 = new com.transsion.athena.hatnea.aatnhe
            java.lang.String r9 = "sdk_error"
            r8.<init>(r9)
            r9 = 2
            r7.<init>(r9, r8)
            r8 = -1
            r10 = 0
            java.net.URL r11 = new java.net.URL     // Catch:{ Exception -> 0x0257 }
            java.lang.String r12 = r3.f51894a     // Catch:{ Exception -> 0x0257 }
            java.lang.String r12 = com.transsion.gslb.GslbSdk.getDomain((java.lang.String) r12, (boolean) r5)     // Catch:{ Exception -> 0x0257 }
            r11.<init>(r12)     // Catch:{ Exception -> 0x0257 }
            java.net.URLConnection r12 = r11.openConnection()     // Catch:{ Exception -> 0x0257 }
            java.lang.Object r12 = com.google.firebase.perf.network.FirebasePerfUrlConnection.instrument(r12)     // Catch:{ Exception -> 0x0257 }
            java.net.URLConnection r12 = (java.net.URLConnection) r12     // Catch:{ Exception -> 0x0257 }
            java.net.HttpURLConnection r12 = (java.net.HttpURLConnection) r12     // Catch:{ Exception -> 0x0257 }
            boolean r10 = r12 instanceof javax.net.ssl.HttpsURLConnection     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            if (r10 == 0) goto L_0x005f
            javax.net.ssl.SSLSocketFactory r10 = f52064a     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            if (r10 != 0) goto L_0x004d
            javax.net.ssl.SSLContext r10 = com.transsion.athena.ehanat.athena.a()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            if (r10 == 0) goto L_0x004d
            javax.net.ssl.SSLSocketFactory r10 = r10.getSocketFactory()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            f52064a = r10     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            goto L_0x004d
        L_0x0045:
            r0 = move-exception
            r10 = r12
            goto L_0x027b
        L_0x0049:
            r0 = move-exception
            r10 = r12
            goto L_0x0258
        L_0x004d:
            javax.net.ssl.SSLSocketFactory r10 = f52064a     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            if (r10 == 0) goto L_0x005f
            r13 = r12
            javax.net.ssl.HttpsURLConnection r13 = (javax.net.ssl.HttpsURLConnection) r13     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r13.setSSLSocketFactory(r10)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r10 = r12
            javax.net.ssl.HttpsURLConnection r10 = (javax.net.ssl.HttpsURLConnection) r10     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            com.transsion.athena.ehanat.athena$aethna r13 = com.transsion.athena.ehanat.athena.f52006a     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r10.setHostnameVerifier(r13)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
        L_0x005f:
            r10 = 20000(0x4e20, float:2.8026E-41)
            r12.setReadTimeout(r10)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r10 = 30000(0x7530, float:4.2039E-41)
            r12.setConnectTimeout(r10)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r12.setDoOutput(r5)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r12.setUseCaches(r4)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r10 = "POST"
            r12.setRequestMethod(r10)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r12.setInstanceFollowRedirects(r5)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            long r13 = r3.f51896c     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r15 = 1024(0x400, double:5.06E-321)
            long r13 = r13 * r15
            r10 = r19
            int r15 = r10.length     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            long r4 = (long) r15
            int r4 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            java.lang.String r5 = "1"
            java.lang.String r13 = "zip"
            java.lang.String r14 = "Accept-Encoding"
            if (r4 > 0) goto L_0x0097
            java.lang.String r4 = "gzip, deflate"
            r12.setRequestProperty(r14, r4)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r12.setRequestProperty(r13, r5)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            byte[] r4 = com.transsion.athena.config.data.model.anehat.b((byte[]) r19)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            goto L_0x00a2
        L_0x0097:
            java.lang.String r4 = "text/example"
            r12.setRequestProperty(r14, r4)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r4 = "0"
            r12.setRequestProperty(r13, r4)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r4 = r10
        L_0x00a2:
            java.lang.String r10 = "fixed"
            r12.setRequestProperty(r10, r5)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r5 = "record-id"
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r10.<init>()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r10.append(r0)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r10.append(r6)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r10 = r10.toString()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r12.setRequestProperty(r5, r10)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r5 = "count"
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r10.<init>()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r10.append(r2)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r10.append(r6)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r6 = r10.toString()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r12.setRequestProperty(r5, r6)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r5 = "ver"
            java.lang.String r6 = "3.1.1.4"
            r12.setRequestProperty(r5, r6)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            com.transsion.athena.aethna.athena r5 = com.transsion.athena.aethna.athena.c()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            com.transsion.athena.config.data.model.TidConfigBean r5 = r5.b((long) r0)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            if (r5 != 0) goto L_0x0105
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r2.<init>()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r3 = "requestByPost TidConfigBean "
            r2.append(r3)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r2.append(r0)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r0 = " is missing, maybe cancelled"
            r2.append(r0)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r0 = r2.toString()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            com.transsion.athena.taaneh.aethna.a((java.lang.String) r0)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            T r0 = r7.f52078b     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            com.transsion.athena.hatnea.aatnhe r0 = (com.transsion.athena.hatnea.aatnhe) r0     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r1 = "tid not found"
            r0.f52057d = r1     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r12.disconnect()
            return r7
        L_0x0105:
            com.transsion.athena.config.data.model.aatnhe r5 = r5.getTidConfig()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r5.getClass()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            android.util.Pair<java.lang.Integer, byte[]> r5 = r3.f51895b     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.Object r5 = r5.second     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            byte[] r5 = (byte[]) r5     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            com.transsion.athena.anateh.athena r5 = a((byte[]) r5)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            if (r5 != 0) goto L_0x0124
            T r0 = r7.f52078b     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            com.transsion.athena.hatnea.aatnhe r0 = (com.transsion.athena.hatnea.aatnhe) r0     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r1 = "encrypt error"
            r0.f52057d = r1     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r12.disconnect()
            return r7
        L_0x0124:
            byte[] r4 = r5.b(r4)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r4 = android.util.Base64.encodeToString(r4, r9)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            byte[] r4 = r4.getBytes()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            if (r4 != 0) goto L_0x0143
            java.lang.String r0 = "requestByPost buffer is null"
            com.transsion.athena.taaneh.aethna.b(r0)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            T r0 = r7.f52078b     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            com.transsion.athena.hatnea.aatnhe r0 = (com.transsion.athena.hatnea.aatnhe) r0     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r1 = "base64 error"
            r0.f52057d = r1     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r12.disconnect()
            return r7
        L_0x0143:
            java.lang.String r5 = com.transsion.athena.config.data.model.anehat.a((byte[]) r4)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            boolean r6 = android.text.TextUtils.isEmpty(r5)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r7 = "md5"
            if (r6 == 0) goto L_0x0155
            java.lang.String r5 = "error"
            r12.setRequestProperty(r7, r5)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            goto L_0x0158
        L_0x0155:
            r12.setRequestProperty(r7, r5)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
        L_0x0158:
            java.lang.String r5 = "encrypt-level"
            r6 = 3
            java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r12.setRequestProperty(r5, r6)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r5 = "encrypt-index"
            android.util.Pair<java.lang.Integer, byte[]> r3 = r3.f51895b     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.Object r3 = r3.first     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            int r3 = r3.intValue()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r6 = 1
            int r3 = r3 + r6
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r12.setRequestProperty(r5, r3)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r3.<init>()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r3.append(r11)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r5 = " tid = "
            r3.append(r5)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r3.append(r0)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r5 = " count = "
            r3.append(r5)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r3.append(r2)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            com.transsion.athena.taaneh.aethna.c(r3)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r12.connect()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.io.DataOutputStream r3 = new java.io.DataOutputStream     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.io.OutputStream r5 = r12.getOutputStream()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r3.<init>(r5)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r3.write(r4)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r3.flush()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r3.close()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            int r3 = r12.getResponseCode()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r4 = 200(0xc8, float:2.8E-43)
            java.lang.String r5 = "rc_"
            if (r3 != r4) goto L_0x0230
            java.io.InputStream r3 = r12.getInputStream()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r3 = com.transsion.athena.config.data.model.anehat.a((java.io.InputStream) r3)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.util.Locale r4 = java.util.Locale.ENGLISH     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r6 = "post tid: %s response: %s"
            java.lang.Long r0 = java.lang.Long.valueOf(r17)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.Object[] r1 = new java.lang.Object[r9]     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r7 = 0
            r1[r7] = r0     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r0 = 1
            r1[r0] = r3     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r0 = java.lang.String.format(r4, r6, r1)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            com.transsion.athena.taaneh.aethna.c(r0)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            boolean r0 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            if (r0 != 0) goto L_0x0213
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r0.<init>(r3)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r1 = "code"
            int r0 = r0.optInt(r1)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            if (r0 != 0) goto L_0x01f6
            com.transsion.athena.hatnea.aatnhe r0 = new com.transsion.athena.hatnea.aatnhe     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r0.<init>()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            com.transsion.athena.hatnea.ehanat r1 = new com.transsion.athena.hatnea.ehanat     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r2 = 0
            r1.<init>(r2, r0)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r12.disconnect()
            return r1
        L_0x01f6:
            com.transsion.athena.hatnea.ehanat r1 = new com.transsion.athena.hatnea.ehanat     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            com.transsion.athena.hatnea.aatnhe r2 = new com.transsion.athena.hatnea.aatnhe     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r3.<init>()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r3.append(r5)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r3.append(r0)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r0 = r3.toString()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r2.<init>(r0)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r1.<init>(r8, r2)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r12.disconnect()
            return r1
        L_0x0213:
            com.transsion.athena.hatnea.ehanat r0 = new com.transsion.athena.hatnea.ehanat     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            com.transsion.athena.hatnea.aatnhe r1 = new com.transsion.athena.hatnea.aatnhe     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r3.<init>()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r3.append(r5)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r3.append(r2)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r2 = r3.toString()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r1.<init>(r2)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r0.<init>(r8, r1)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r12.disconnect()
            return r0
        L_0x0230:
            java.io.InputStream r0 = r12.getErrorStream()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r0 = com.transsion.athena.config.data.model.anehat.a((java.io.InputStream) r0)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            com.transsion.athena.hatnea.ehanat r1 = new com.transsion.athena.hatnea.ehanat     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            com.transsion.athena.hatnea.aatnhe r2 = new com.transsion.athena.hatnea.aatnhe     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r3.<init>()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r3.append(r5)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r3.append(r0)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            java.lang.String r0 = r3.toString()     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r2.<init>(r0)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r1.<init>(r8, r2)     // Catch:{ Exception -> 0x0049, all -> 0x0045 }
            r12.disconnect()
            return r1
        L_0x0255:
            r0 = move-exception
            goto L_0x027b
        L_0x0257:
            r0 = move-exception
        L_0x0258:
            boolean r1 = r0 instanceof java.net.UnknownHostException     // Catch:{ all -> 0x0255 }
            if (r1 == 0) goto L_0x0264
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x0255 }
            com.transsion.athena.taaneh.aethna.b(r0)     // Catch:{ all -> 0x0255 }
            goto L_0x026b
        L_0x0264:
            java.lang.String r0 = android.util.Log.getStackTraceString(r0)     // Catch:{ all -> 0x0255 }
            com.transsion.athena.taaneh.aethna.b(r0)     // Catch:{ all -> 0x0255 }
        L_0x026b:
            if (r10 == 0) goto L_0x0270
            r10.disconnect()
        L_0x0270:
            com.transsion.athena.hatnea.ehanat r0 = new com.transsion.athena.hatnea.ehanat
            com.transsion.athena.hatnea.aatnhe r1 = new com.transsion.athena.hatnea.aatnhe
            r1.<init>()
            r0.<init>(r8, r1)
            return r0
        L_0x027b:
            if (r10 == 0) goto L_0x0280
            r10.disconnect()
        L_0x0280:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.hatnea.anehat.a(long, byte[], int, com.transsion.athena.config.data.model.aethna):com.transsion.athena.hatnea.ehanat");
    }

    /* JADX WARNING: Removed duplicated region for block: B:79:0x0202  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0212  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static com.transsion.athena.hatnea.ehanat<com.transsion.athena.hatnea.aatnhe> a(java.lang.String r9, byte[] r10, int r11, java.util.List<java.lang.Integer> r12, java.lang.String r13, java.lang.String r14) {
        /*
            java.lang.String r0 = "ver"
            java.lang.String r1 = "1"
            com.transsion.athena.hatnea.ehanat r2 = new com.transsion.athena.hatnea.ehanat
            com.transsion.athena.hatnea.aatnhe r3 = new com.transsion.athena.hatnea.aatnhe
            java.lang.String r4 = "sdk_error"
            r3.<init>(r4)
            r4 = 2
            r2.<init>(r4, r3)
            r3 = -1
            r5 = 0
            java.net.URL r6 = new java.net.URL     // Catch:{ Exception -> 0x01f8 }
            r6.<init>(r9)     // Catch:{ Exception -> 0x01f8 }
            java.net.URLConnection r9 = r6.openConnection()     // Catch:{ Exception -> 0x01f8 }
            java.lang.Object r9 = com.google.firebase.perf.network.FirebasePerfUrlConnection.instrument(r9)     // Catch:{ Exception -> 0x01f8 }
            java.net.URLConnection r9 = (java.net.URLConnection) r9     // Catch:{ Exception -> 0x01f8 }
            java.net.HttpURLConnection r9 = (java.net.HttpURLConnection) r9     // Catch:{ Exception -> 0x01f8 }
            boolean r5 = r9 instanceof javax.net.ssl.HttpsURLConnection     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            if (r5 == 0) goto L_0x0053
            javax.net.ssl.SSLSocketFactory r5 = f52064a     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            if (r5 != 0) goto L_0x0041
            javax.net.ssl.SSLContext r5 = com.transsion.athena.ehanat.athena.a()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            if (r5 == 0) goto L_0x0041
            javax.net.ssl.SSLSocketFactory r5 = r5.getSocketFactory()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            f52064a = r5     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            goto L_0x0041
        L_0x0039:
            r10 = move-exception
            r5 = r9
            goto L_0x0210
        L_0x003d:
            r10 = move-exception
            r5 = r9
            goto L_0x01f9
        L_0x0041:
            javax.net.ssl.SSLSocketFactory r5 = f52064a     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            if (r5 == 0) goto L_0x0053
            r6 = r9
            javax.net.ssl.HttpsURLConnection r6 = (javax.net.ssl.HttpsURLConnection) r6     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r6.setSSLSocketFactory(r5)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r5 = r9
            javax.net.ssl.HttpsURLConnection r5 = (javax.net.ssl.HttpsURLConnection) r5     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            com.transsion.athena.ehanat.athena$aethna r6 = com.transsion.athena.ehanat.athena.f52006a     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r5.setHostnameVerifier(r6)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
        L_0x0053:
            r5 = 20000(0x4e20, float:2.8026E-41)
            r9.setReadTimeout(r5)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r5 = 30000(0x7530, float:4.2039E-41)
            r9.setConnectTimeout(r5)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r5 = 1
            r9.setDoOutput(r5)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r6 = 0
            r9.setUseCaches(r6)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.String r7 = "POST"
            r9.setRequestMethod(r7)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r9.setInstanceFollowRedirects(r5)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            int r7 = r10.length     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.String r7 = "Accept-Encoding"
            java.lang.String r8 = "gzip, deflate"
            r9.setRequestProperty(r7, r8)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.String r7 = "zip"
            r9.setRequestProperty(r7, r1)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            byte[] r10 = com.transsion.athena.config.data.model.anehat.b((byte[]) r10)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.String r7 = "fixed"
            r9.setRequestProperty(r7, r1)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.String r1 = "count"
            int r7 = r12.size()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r9.setRequestProperty(r1, r7)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.String r1 = "appids"
            java.lang.String r7 = "_"
            java.lang.String r12 = com.transsion.athena.config.data.model.anehat.a((java.util.Collection<? extends java.lang.Object>) r12, (java.lang.String) r7)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r9.setRequestProperty(r1, r12)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.String r12 = "3.1.1.4"
            r9.setRequestProperty(r0, r12)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.String r12 = "uuid"
            r9.setRequestProperty(r12, r13)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.String r12 = "dupid"
            r9.setRequestProperty(r12, r14)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            com.transsion.athena.aethna.athena r12 = com.transsion.athena.aethna.athena.c()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            android.util.Pair r12 = r12.i()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.Object r13 = r12.second     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            byte[] r13 = (byte[]) r13     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            com.transsion.athena.anateh.athena r13 = a((byte[]) r13)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            if (r13 != 0) goto L_0x00c8
            T r10 = r2.f52078b     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            com.transsion.athena.hatnea.aatnhe r10 = (com.transsion.athena.hatnea.aatnhe) r10     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.String r11 = "encrypt error"
            r10.f52057d = r11     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r9.disconnect()
            return r2
        L_0x00c8:
            byte[] r10 = r13.b(r10)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.String r10 = android.util.Base64.encodeToString(r10, r4)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            byte[] r10 = r10.getBytes()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            if (r10 != 0) goto L_0x00e7
            java.lang.String r10 = "requestByPost buffer is null"
            com.transsion.athena.taaneh.aethna.b(r10)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            T r10 = r2.f52078b     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            com.transsion.athena.hatnea.aatnhe r10 = (com.transsion.athena.hatnea.aatnhe) r10     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.String r11 = "base64 error"
            r10.f52057d = r11     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r9.disconnect()
            return r2
        L_0x00e7:
            java.lang.String r13 = "encrypt-level"
            java.lang.String r14 = "3"
            r9.setRequestProperty(r13, r14)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.String r13 = "encrypt-index"
            java.lang.Object r12 = r12.first     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.Integer r12 = (java.lang.Integer) r12     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            int r12 = r12.intValue()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            int r12 = r12 + r5
            java.lang.String r12 = java.lang.String.valueOf(r12)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r9.setRequestProperty(r13, r12)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r9.connect()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.io.DataOutputStream r12 = new java.io.DataOutputStream     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.io.OutputStream r13 = r9.getOutputStream()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r12.<init>(r13)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r12.write(r10)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r12.flush()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r12.close()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            int r10 = r9.getResponseCode()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r12 = 200(0xc8, float:2.8E-43)
            java.lang.String r13 = "rc_"
            if (r10 != r12) goto L_0x01d1
            java.io.InputStream r10 = r9.getInputStream()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.String r10 = com.transsion.athena.config.data.model.anehat.a((java.io.InputStream) r10)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            boolean r12 = android.text.TextUtils.isEmpty(r10)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            if (r12 != 0) goto L_0x01b4
            org.json.JSONObject r11 = new org.json.JSONObject     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r11.<init>(r10)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.String r10 = "code"
            int r10 = r11.optInt(r10)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.String r12 = "message"
            java.lang.String r14 = ""
            java.lang.String r12 = r11.optString(r12, r14)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            com.transsion.athena.hatnea.aatnhe r14 = new com.transsion.athena.hatnea.aatnhe     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r14.<init>()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r14.f52054a = r10     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r14.f52055b = r12     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            if (r10 != 0) goto L_0x019a
            java.lang.String r10 = "app"
            org.json.JSONObject r10 = r11.optJSONObject(r10)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            if (r10 == 0) goto L_0x0191
            java.util.Iterator r11 = r10.keys()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
        L_0x0157:
            boolean r12 = r11.hasNext()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            if (r12 == 0) goto L_0x0191
            java.lang.Object r12 = r11.next()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            org.json.JSONObject r13 = r10.getJSONObject(r12)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            long r1 = r13.getLong(r0)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            org.json.JSONObject r13 = r10.getJSONObject(r12)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.String r4 = "type"
            int r13 = r13.getInt(r4)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            if (r13 == 0) goto L_0x0157
            com.transsion.athena.hatnea.aatnhe$athena r4 = new com.transsion.athena.hatnea.aatnhe$athena     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            int r12 = java.lang.Integer.parseInt(r12)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r4.<init>(r12, r13, r1)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.util.List<com.transsion.athena.hatnea.aatnhe$athena> r12 = r14.f52056c     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            if (r12 != 0) goto L_0x018b
            java.util.ArrayList r12 = new java.util.ArrayList     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r12.<init>()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r14.f52056c = r12     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
        L_0x018b:
            java.util.List<com.transsion.athena.hatnea.aatnhe$athena> r12 = r14.f52056c     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r12.add(r4)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            goto L_0x0157
        L_0x0191:
            com.transsion.athena.hatnea.ehanat r10 = new com.transsion.athena.hatnea.ehanat     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r10.<init>(r6, r14)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r9.disconnect()
            return r10
        L_0x019a:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r11.<init>()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r11.append(r13)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r11.append(r10)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.String r10 = r11.toString()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r14.f52057d = r10     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            com.transsion.athena.hatnea.ehanat r10 = new com.transsion.athena.hatnea.ehanat     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r10.<init>(r3, r14)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r9.disconnect()
            return r10
        L_0x01b4:
            com.transsion.athena.hatnea.ehanat r10 = new com.transsion.athena.hatnea.ehanat     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            com.transsion.athena.hatnea.aatnhe r12 = new com.transsion.athena.hatnea.aatnhe     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r14.<init>()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r14.append(r13)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r14.append(r11)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.String r11 = r14.toString()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r12.<init>(r11)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r10.<init>(r3, r12)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r9.disconnect()
            return r10
        L_0x01d1:
            java.io.InputStream r10 = r9.getErrorStream()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.String r10 = com.transsion.athena.config.data.model.anehat.a((java.io.InputStream) r10)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            com.transsion.athena.hatnea.ehanat r11 = new com.transsion.athena.hatnea.ehanat     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            com.transsion.athena.hatnea.aatnhe r12 = new com.transsion.athena.hatnea.aatnhe     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r14.<init>()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r14.append(r13)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r14.append(r10)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            java.lang.String r10 = r14.toString()     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r12.<init>(r10)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r11.<init>(r3, r12)     // Catch:{ Exception -> 0x003d, all -> 0x0039 }
            r9.disconnect()
            return r11
        L_0x01f6:
            r10 = move-exception
            goto L_0x0210
        L_0x01f8:
            r10 = move-exception
        L_0x01f9:
            java.lang.String r9 = r10.getMessage()     // Catch:{ all -> 0x01f6 }
            com.transsion.athena.taaneh.aethna.b(r9)     // Catch:{ all -> 0x01f6 }
            if (r5 == 0) goto L_0x0205
            r5.disconnect()
        L_0x0205:
            com.transsion.athena.hatnea.ehanat r9 = new com.transsion.athena.hatnea.ehanat
            com.transsion.athena.hatnea.aatnhe r10 = new com.transsion.athena.hatnea.aatnhe
            r10.<init>()
            r9.<init>(r3, r10)
            return r9
        L_0x0210:
            if (r5 == 0) goto L_0x0215
            r5.disconnect()
        L_0x0215:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.hatnea.anehat.a(java.lang.String, byte[], int, java.util.List, java.lang.String, java.lang.String):com.transsion.athena.hatnea.ehanat");
    }
}
