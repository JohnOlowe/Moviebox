package com.transsion.sdk.oneid.data;

import java.io.Serializable;

/* compiled from: source */
public class GroupFpInfo extends OneBaseInfo implements Serializable {
    public DeviceInfo device;
    public UniqueIdInfo dids;
    public EnvironInfo env;

    /* renamed from: fp  reason: collision with root package name */
    public FingerprintInfo f2040fp;
    public PackageInfo pkg;
    public RomInfo rom;
    public UserIdInfo user;
    public String vaid;

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x005e */
    /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0013 */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0066 A[Catch:{ Exception -> 0x00d3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00bd A[Catch:{ Exception -> 0x00b3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x001d A[SYNTHETIC, Splitter:B:7:0x001d] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public GroupFpInfo(android.content.Context r6, android.os.Handler.Callback r7) {
        /*
            r5 = this;
            java.lang.String r0 = "vaid"
            r5.<init>()
            java.lang.String r1 = r6.getPackageName()
            n00.b r2 = n00.b.b(r6)     // Catch:{ Exception -> 0x0013 }
            java.lang.String r2 = r2.f(r0)     // Catch:{ Exception -> 0x0013 }
            r5.vaid = r2     // Catch:{ Exception -> 0x0013 }
        L_0x0013:
            java.lang.String r2 = r5.vaid     // Catch:{ Exception -> 0x00d3 }
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x00d3 }
            java.lang.String r3 = ""
            if (r2 == 0) goto L_0x0079
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x00d3 }
            r4 = 26
            if (r2 < r4) goto L_0x005e
            android.content.ContentResolver r2 = r6.getContentResolver()     // Catch:{ Exception -> 0x005e }
            java.lang.String r4 = "android_id"
            java.lang.String r2 = android.provider.Settings.Secure.getString(r2, r4)     // Catch:{ Exception -> 0x005e }
            boolean r4 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x005e }
            if (r4 != 0) goto L_0x005e
            boolean r4 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x005e }
            if (r4 != 0) goto L_0x005e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x005e }
            r4.<init>()     // Catch:{ Exception -> 0x005e }
            r4.append(r1)     // Catch:{ Exception -> 0x005e }
            r4.append(r2)     // Catch:{ Exception -> 0x005e }
            java.lang.String r2 = r4.toString()     // Catch:{ Exception -> 0x005e }
            java.lang.String r4 = "[^a-zA-Z0-9._-]"
            java.lang.String r2 = r2.replaceAll(r4, r3)     // Catch:{ Exception -> 0x005e }
            java.nio.charset.Charset r4 = java.nio.charset.StandardCharsets.UTF_8     // Catch:{ Exception -> 0x005e }
            byte[] r2 = r2.getBytes(r4)     // Catch:{ Exception -> 0x005e }
            java.util.UUID r2 = java.util.UUID.nameUUIDFromBytes(r2)     // Catch:{ Exception -> 0x005e }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x005e }
            r5.vaid = r2     // Catch:{ Exception -> 0x005e }
        L_0x005e:
            java.lang.String r2 = r5.vaid     // Catch:{ Exception -> 0x00d3 }
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x00d3 }
            if (r2 == 0) goto L_0x0070
            java.util.UUID r2 = java.util.UUID.randomUUID()     // Catch:{ Exception -> 0x00d3 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x00d3 }
            r5.vaid = r2     // Catch:{ Exception -> 0x00d3 }
        L_0x0070:
            n00.b r2 = n00.b.b(r6)     // Catch:{ Exception -> 0x00d3 }
            java.lang.String r4 = r5.vaid     // Catch:{ Exception -> 0x00d3 }
            r2.d(r0, r4)     // Catch:{ Exception -> 0x00d3 }
        L_0x0079:
            java.io.File r2 = new java.io.File     // Catch:{ Exception -> 0x00b3 }
            java.lang.String r4 = com.transsion.sdk.oneid.a.a()     // Catch:{ Exception -> 0x00b3 }
            r2.<init>(r4)     // Catch:{ Exception -> 0x00b3 }
            java.lang.String r4 = "android.permission.READ_EXTERNAL_STORAGE"
            int r4 = r6.checkCallingOrSelfPermission(r4)     // Catch:{ Exception -> 0x00b3 }
            if (r4 != 0) goto L_0x00d3
            java.lang.String r4 = "android.permission.WRITE_EXTERNAL_STORAGE"
            int r4 = r6.checkCallingOrSelfPermission(r4)     // Catch:{ Exception -> 0x00b3 }
            if (r4 != 0) goto L_0x00d3
            boolean r4 = r2.exists()     // Catch:{ Exception -> 0x00b3 }
            if (r4 == 0) goto L_0x00b5
            java.lang.String r2 = com.transsion.sdk.oneid.b.f(r2)     // Catch:{ Exception -> 0x00b3 }
            if (r2 == 0) goto L_0x00b5
            int r4 = r2.length()     // Catch:{ Exception -> 0x00b3 }
            if (r4 <= 0) goto L_0x00b5
            java.lang.String r4 = "read vaid success"
            com.transsion.sdk.oneid.b.i(r4)     // Catch:{ Exception -> 0x00b3 }
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ Exception -> 0x00b3 }
            r4.<init>(r2)     // Catch:{ Exception -> 0x00b3 }
            java.lang.String r3 = r4.optString(r1, r3)     // Catch:{ Exception -> 0x00b3 }
            goto L_0x00b5
        L_0x00b3:
            r0 = move-exception
            goto L_0x00cc
        L_0x00b5:
            java.lang.String r1 = r5.vaid     // Catch:{ Exception -> 0x00b3 }
            boolean r1 = android.text.TextUtils.equals(r3, r1)     // Catch:{ Exception -> 0x00b3 }
            if (r1 != 0) goto L_0x00d3
            com.transsion.sdk.oneid.e r1 = com.transsion.sdk.oneid.e.a(r6)     // Catch:{ Exception -> 0x00b3 }
            com.transsion.sdk.oneid.data.IdChangeInfo r2 = new com.transsion.sdk.oneid.data.IdChangeInfo     // Catch:{ Exception -> 0x00b3 }
            java.lang.String r4 = r5.vaid     // Catch:{ Exception -> 0x00b3 }
            r2.<init>(r0, r3, r4)     // Catch:{ Exception -> 0x00b3 }
            r1.e(r2)     // Catch:{ Exception -> 0x00b3 }
            goto L_0x00d3
        L_0x00cc:
            java.lang.String r0 = r0.getMessage()     // Catch:{ Exception -> 0x00d3 }
            com.transsion.sdk.oneid.b.m(r0)     // Catch:{ Exception -> 0x00d3 }
        L_0x00d3:
            com.transsion.sdk.oneid.data.UniqueIdInfo r0 = new com.transsion.sdk.oneid.data.UniqueIdInfo
            r0.<init>(r6, r7)
            r5.dids = r0
            com.transsion.sdk.oneid.data.UserIdInfo r7 = new com.transsion.sdk.oneid.data.UserIdInfo
            r7.<init>(r6)
            r5.user = r7
            com.transsion.sdk.oneid.data.PackageInfo r7 = new com.transsion.sdk.oneid.data.PackageInfo
            r7.<init>(r6)
            r5.pkg = r7
            com.transsion.sdk.oneid.data.EnvironInfo r7 = new com.transsion.sdk.oneid.data.EnvironInfo
            r7.<init>(r6)
            r5.env = r7
            com.transsion.sdk.oneid.data.DeviceInfo r7 = new com.transsion.sdk.oneid.data.DeviceInfo
            r7.<init>(r6)
            r5.device = r7
            com.transsion.sdk.oneid.data.FingerprintInfo r7 = new com.transsion.sdk.oneid.data.FingerprintInfo
            r7.<init>(r6)
            r5.f2040fp = r7
            com.transsion.sdk.oneid.data.RomInfo r7 = new com.transsion.sdk.oneid.data.RomInfo
            r7.<init>(r6)
            r5.rom = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.sdk.oneid.data.GroupFpInfo.<init>(android.content.Context, android.os.Handler$Callback):void");
    }
}
