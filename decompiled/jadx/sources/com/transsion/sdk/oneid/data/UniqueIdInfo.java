package com.transsion.sdk.oneid.data;

import java.io.Serializable;

/* compiled from: source */
public class UniqueIdInfo extends OneBaseInfo implements Serializable {
    public String oaid;
    public String opid;
    public String tsid;

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:52:0x00f4 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:60:0x010e */
    /* JADX WARNING: Missing exception handler attribute for start block: B:70:0x0137 */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00fc A[Catch:{ Exception -> 0x011f }] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0116 A[Catch:{ Exception -> 0x011f }] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x013f A[Catch:{ Exception -> 0x011f }] */
    @android.annotation.SuppressLint({"HardwareIds"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public UniqueIdInfo(android.content.Context r14, android.os.Handler.Callback r15) {
        /*
            r13 = this;
            java.lang.String r0 = "oneid_time"
            java.lang.String r1 = "oneid"
            java.lang.String r2 = "oaid"
            java.lang.String r3 = "opid"
            r13.<init>()
            java.lang.String r4 = ""
            r13.tsid = r4
            r13.opid = r4
            r13.oaid = r4
            boolean r5 = com.transsion.sdk.oneid.b.r(r14)
            r6 = 0
            if (r5 == 0) goto L_0x00b6
            n00.b r5 = n00.b.b(r14)
            java.lang.String r7 = r5.f(r1)     // Catch:{ Exception -> 0x0029 }
            r13.tsid = r7     // Catch:{ Exception -> 0x0029 }
            int r7 = r5.a(r0)     // Catch:{ Exception -> 0x0029 }
            goto L_0x0032
        L_0x0029:
            r7 = move-exception
            java.lang.String r7 = android.util.Log.getStackTraceString(r7)
            com.transsion.sdk.oneid.b.m(r7)
            r7 = 0
        L_0x0032:
            long r8 = java.lang.System.currentTimeMillis()
            r10 = 1000(0x3e8, double:4.94E-321)
            long r8 = r8 / r10
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            int r8 = r8.intValue()
            java.lang.String r9 = r13.tsid
            boolean r9 = android.text.TextUtils.isEmpty(r9)
            if (r9 != 0) goto L_0x0057
            int r7 = r8 - r7
            int r7 = java.lang.Math.abs(r7)
            long r9 = (long) r7
            r11 = 86400(0x15180, double:4.26873E-319)
            int r7 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r7 < 0) goto L_0x00b6
        L_0x0057:
            java.lang.String r7 = com.transsion.sdk.oneid.b.d(r14, r6)     // Catch:{ Exception -> 0x0083 }
            boolean r9 = android.text.TextUtils.isEmpty(r7)     // Catch:{ Exception -> 0x0083 }
            if (r9 != 0) goto L_0x00b6
            java.lang.String r9 = "UNKNOWN"
            boolean r9 = android.text.TextUtils.equals(r7, r9)     // Catch:{ Exception -> 0x0083 }
            if (r9 != 0) goto L_0x00b6
            java.lang.String r9 = r13.tsid     // Catch:{ Exception -> 0x0083 }
            boolean r9 = android.text.TextUtils.isEmpty(r9)     // Catch:{ Exception -> 0x0083 }
            if (r9 == 0) goto L_0x0085
            r13.tsid = r7     // Catch:{ Exception -> 0x0083 }
            r5.d(r1, r7)     // Catch:{ Exception -> 0x007a }
            r5.c(r0, r8)     // Catch:{ Exception -> 0x007a }
            goto L_0x00b6
        L_0x007a:
            r0 = move-exception
            java.lang.String r0 = android.util.Log.getStackTraceString(r0)     // Catch:{ Exception -> 0x0083 }
            com.transsion.sdk.oneid.b.m(r0)     // Catch:{ Exception -> 0x0083 }
            goto L_0x00b6
        L_0x0083:
            r0 = move-exception
            goto L_0x00a0
        L_0x0085:
            java.lang.String r0 = r13.tsid     // Catch:{ Exception -> 0x0083 }
            boolean r0 = android.text.TextUtils.equals(r0, r7)     // Catch:{ Exception -> 0x0083 }
            if (r0 != 0) goto L_0x00b6
            com.transsion.sdk.oneid.e r0 = com.transsion.sdk.oneid.e.a(r14)     // Catch:{ Exception -> 0x0083 }
            com.transsion.sdk.oneid.data.IdChangeInfo r1 = new com.transsion.sdk.oneid.data.IdChangeInfo     // Catch:{ Exception -> 0x0083 }
            java.lang.String r5 = "tsid"
            java.lang.String r8 = r13.tsid     // Catch:{ Exception -> 0x0083 }
            r1.<init>(r5, r8, r7)     // Catch:{ Exception -> 0x0083 }
            r0.e(r1)     // Catch:{ Exception -> 0x0083 }
            r13.tsid = r7     // Catch:{ Exception -> 0x0083 }
            goto L_0x00b6
        L_0x00a0:
            java.lang.String r1 = android.util.Log.getStackTraceString(r0)
            com.transsion.sdk.oneid.b.m(r1)
            boolean r1 = r0 instanceof java.lang.SecurityException
            if (r1 == 0) goto L_0x00b6
            com.transsion.sdk.oneid.b.d(r14, r15)     // Catch:{ Exception -> 0x00af }
            goto L_0x00b6
        L_0x00af:
            java.lang.String r15 = android.util.Log.getStackTraceString(r0)
            com.transsion.sdk.oneid.b.m(r15)
        L_0x00b6:
            n00.b r15 = n00.b.b(r14)     // Catch:{ Exception -> 0x011f }
            java.lang.String r15 = r15.f(r3)     // Catch:{ Exception -> 0x011f }
            r13.opid = r15     // Catch:{ Exception -> 0x011f }
            boolean r15 = android.text.TextUtils.isEmpty(r15)     // Catch:{ Exception -> 0x011f }
            java.lang.String r0 = "android.permission.READ_EXTERNAL_STORAGE"
            if (r15 == 0) goto L_0x015a
            int r15 = r14.checkCallingOrSelfPermission(r0)     // Catch:{ Exception -> 0x00f4 }
            if (r15 != 0) goto L_0x00f4
            java.io.File r15 = new java.io.File     // Catch:{ Exception -> 0x00f4 }
            java.lang.String r1 = com.transsion.sdk.oneid.a.a()     // Catch:{ Exception -> 0x00f4 }
            r15.<init>(r1)     // Catch:{ Exception -> 0x00f4 }
            boolean r1 = r15.exists()     // Catch:{ Exception -> 0x00f4 }
            if (r1 == 0) goto L_0x00f4
            java.lang.String r15 = com.transsion.sdk.oneid.b.f(r15)     // Catch:{ Exception -> 0x00f4 }
            if (r15 == 0) goto L_0x00f4
            int r1 = r15.length()     // Catch:{ Exception -> 0x00f4 }
            if (r1 <= 0) goto L_0x00f4
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ Exception -> 0x00f4 }
            r1.<init>(r15)     // Catch:{ Exception -> 0x00f4 }
            java.lang.String r15 = r1.optString(r3, r4)     // Catch:{ Exception -> 0x00f4 }
            r13.opid = r15     // Catch:{ Exception -> 0x00f4 }
        L_0x00f4:
            java.lang.String r15 = r13.opid     // Catch:{ Exception -> 0x011f }
            boolean r15 = android.text.TextUtils.isEmpty(r15)     // Catch:{ Exception -> 0x011f }
            if (r15 == 0) goto L_0x0151
            int r15 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x011f }
            r1 = 26
            if (r15 >= r1) goto L_0x0122
            android.content.ContentResolver r15 = r14.getContentResolver()     // Catch:{ Exception -> 0x010e }
            java.lang.String r1 = "android_id"
            java.lang.String r15 = android.provider.Settings.Secure.getString(r15, r1)     // Catch:{ Exception -> 0x010e }
            r13.opid = r15     // Catch:{ Exception -> 0x010e }
        L_0x010e:
            java.lang.String r15 = r13.opid     // Catch:{ Exception -> 0x011f }
            boolean r15 = android.text.TextUtils.isEmpty(r15)     // Catch:{ Exception -> 0x011f }
            if (r15 != 0) goto L_0x0122
            java.lang.String r15 = r13.opid     // Catch:{ Exception -> 0x011f }
            java.lang.String r15 = com.transsion.sdk.oneid.b.g(r15)     // Catch:{ Exception -> 0x011f }
            r13.opid = r15     // Catch:{ Exception -> 0x011f }
            goto L_0x0122
        L_0x011f:
            r15 = move-exception
            goto L_0x01bb
        L_0x0122:
            java.lang.String r15 = r13.opid     // Catch:{ Exception -> 0x011f }
            boolean r15 = android.text.TextUtils.isEmpty(r15)     // Catch:{ Exception -> 0x011f }
            if (r15 == 0) goto L_0x0151
            java.io.File r15 = new java.io.File     // Catch:{ Exception -> 0x0137 }
            java.lang.String r1 = "/proc/sys/kernel/random/boot_id"
            r15.<init>(r1)     // Catch:{ Exception -> 0x0137 }
            java.lang.String r15 = com.transsion.sdk.oneid.b.f(r15)     // Catch:{ Exception -> 0x0137 }
            r13.opid = r15     // Catch:{ Exception -> 0x0137 }
        L_0x0137:
            java.lang.String r15 = r13.opid     // Catch:{ Exception -> 0x011f }
            boolean r15 = android.text.TextUtils.isEmpty(r15)     // Catch:{ Exception -> 0x011f }
            if (r15 == 0) goto L_0x0149
            java.util.UUID r15 = java.util.UUID.randomUUID()     // Catch:{ Exception -> 0x011f }
            java.lang.String r15 = r15.toString()     // Catch:{ Exception -> 0x011f }
            r13.opid = r15     // Catch:{ Exception -> 0x011f }
        L_0x0149:
            java.lang.String r15 = r13.opid     // Catch:{ Exception -> 0x011f }
            java.lang.String r15 = com.transsion.sdk.oneid.b.g(r15)     // Catch:{ Exception -> 0x011f }
            r13.opid = r15     // Catch:{ Exception -> 0x011f }
        L_0x0151:
            n00.b r15 = n00.b.b(r14)     // Catch:{ Exception -> 0x011f }
            java.lang.String r1 = r13.opid     // Catch:{ Exception -> 0x011f }
            r15.d(r3, r1)     // Catch:{ Exception -> 0x011f }
        L_0x015a:
            java.io.File r15 = new java.io.File     // Catch:{ Exception -> 0x0192 }
            java.lang.String r1 = com.transsion.sdk.oneid.a.a()     // Catch:{ Exception -> 0x0192 }
            r15.<init>(r1)     // Catch:{ Exception -> 0x0192 }
            int r0 = r14.checkCallingOrSelfPermission(r0)     // Catch:{ Exception -> 0x0192 }
            if (r0 != 0) goto L_0x01c2
            java.lang.String r0 = "android.permission.WRITE_EXTERNAL_STORAGE"
            int r0 = r14.checkCallingOrSelfPermission(r0)     // Catch:{ Exception -> 0x0192 }
            if (r0 != 0) goto L_0x01c2
            boolean r0 = r15.exists()     // Catch:{ Exception -> 0x0192 }
            if (r0 == 0) goto L_0x0194
            java.lang.String r15 = com.transsion.sdk.oneid.b.f(r15)     // Catch:{ Exception -> 0x0192 }
            if (r15 == 0) goto L_0x0194
            int r0 = r15.length()     // Catch:{ Exception -> 0x0192 }
            if (r0 <= 0) goto L_0x0194
            java.lang.String r0 = "read opid success"
            com.transsion.sdk.oneid.b.i(r0)     // Catch:{ Exception -> 0x0192 }
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ Exception -> 0x0192 }
            r0.<init>(r15)     // Catch:{ Exception -> 0x0192 }
            java.lang.String r4 = r0.optString(r3, r4)     // Catch:{ Exception -> 0x0192 }
            goto L_0x0194
        L_0x0192:
            r15 = move-exception
            goto L_0x01b3
        L_0x0194:
            java.lang.String r15 = r13.opid     // Catch:{ Exception -> 0x0192 }
            boolean r15 = android.text.TextUtils.equals(r4, r15)     // Catch:{ Exception -> 0x0192 }
            if (r15 != 0) goto L_0x01c2
            com.transsion.sdk.oneid.e r15 = com.transsion.sdk.oneid.e.a(r14)     // Catch:{ Exception -> 0x0192 }
            com.transsion.sdk.oneid.data.IdChangeInfo r0 = new com.transsion.sdk.oneid.data.IdChangeInfo     // Catch:{ Exception -> 0x0192 }
            java.lang.String r1 = r13.opid     // Catch:{ Exception -> 0x0192 }
            r0.<init>(r3, r4, r1)     // Catch:{ Exception -> 0x0192 }
            r15.e(r0)     // Catch:{ Exception -> 0x0192 }
            boolean r15 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x0192 }
            if (r15 != 0) goto L_0x01c2
            r13.opid = r4     // Catch:{ Exception -> 0x0192 }
            goto L_0x01c2
        L_0x01b3:
            java.lang.String r15 = r15.getMessage()     // Catch:{ Exception -> 0x011f }
            com.transsion.sdk.oneid.b.m(r15)     // Catch:{ Exception -> 0x011f }
            goto L_0x01c2
        L_0x01bb:
            java.lang.String r15 = android.util.Log.getStackTraceString(r15)
            com.transsion.sdk.oneid.b.m(r15)
        L_0x01c2:
            n00.b r15 = n00.b.b(r14)     // Catch:{ Exception -> 0x01f1 }
            java.lang.String r0 = r15.h(r2)     // Catch:{ Exception -> 0x01f1 }
            r13.oaid = r0     // Catch:{ Exception -> 0x01f1 }
            n00.e$b r0 = n00.e.a(r14)     // Catch:{ Exception -> 0x01d5 }
            java.lang.String r6 = r0.a()     // Catch:{ Exception -> 0x01d5 }
            goto L_0x01dd
        L_0x01d5:
            r0 = move-exception
            java.lang.String r0 = android.util.Log.getStackTraceString(r0)     // Catch:{ Exception -> 0x01f1 }
            com.transsion.sdk.oneid.b.m(r0)     // Catch:{ Exception -> 0x01f1 }
        L_0x01dd:
            boolean r0 = android.text.TextUtils.isEmpty(r6)     // Catch:{ Exception -> 0x01f1 }
            if (r0 != 0) goto L_0x0213
            java.lang.String r0 = r13.oaid     // Catch:{ Exception -> 0x01f1 }
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x01f1 }
            if (r0 == 0) goto L_0x01f3
            r13.oaid = r6     // Catch:{ Exception -> 0x01f1 }
            r15.g(r2, r6)     // Catch:{ Exception -> 0x01f1 }
            goto L_0x0213
        L_0x01f1:
            r14 = move-exception
            goto L_0x020c
        L_0x01f3:
            java.lang.String r15 = r13.oaid     // Catch:{ Exception -> 0x01f1 }
            boolean r15 = android.text.TextUtils.equals(r15, r6)     // Catch:{ Exception -> 0x01f1 }
            if (r15 != 0) goto L_0x0213
            com.transsion.sdk.oneid.e r14 = com.transsion.sdk.oneid.e.a(r14)     // Catch:{ Exception -> 0x01f1 }
            com.transsion.sdk.oneid.data.IdChangeInfo r15 = new com.transsion.sdk.oneid.data.IdChangeInfo     // Catch:{ Exception -> 0x01f1 }
            java.lang.String r0 = r13.oaid     // Catch:{ Exception -> 0x01f1 }
            r15.<init>(r2, r0, r6)     // Catch:{ Exception -> 0x01f1 }
            r14.e(r15)     // Catch:{ Exception -> 0x01f1 }
            r13.oaid = r6     // Catch:{ Exception -> 0x01f1 }
            goto L_0x0213
        L_0x020c:
            java.lang.String r14 = android.util.Log.getStackTraceString(r14)
            com.transsion.sdk.oneid.b.m(r14)
        L_0x0213:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.sdk.oneid.data.UniqueIdInfo.<init>(android.content.Context, android.os.Handler$Callback):void");
    }
}
