package com.transsion.athena.enatha;

import android.os.Handler;

/* compiled from: source */
public class anehat implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final Handler f52021a;

    public anehat(Handler handler) {
        this.f52021a = handler;
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0060  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
            r10 = this;
            r0 = 0
            r1 = 1
            java.lang.String r2 = "%s"
            android.content.Context r3 = com.transsion.ga.AthenaAnalytics.J()
            k4.a r4 = k4.a.a(r3)
            java.lang.String r5 = "athena_id"
            java.lang.String r6 = r4.i(r5)
            com.transsion.athena.taaneh.athena$aethna r7 = com.transsion.athena.taaneh.athena.a((android.content.Context) r3)     // Catch:{ Exception -> 0x001b }
            java.lang.String r7 = r7.a()     // Catch:{ Exception -> 0x001b }
            goto L_0x0028
        L_0x001b:
            r7 = move-exception
            java.lang.String r7 = r7.getMessage()
            java.lang.Object[] r8 = new java.lang.Object[r1]
            r8[r0] = r7
            com.transsion.athena.taaneh.aethna.a(r2, r8)
            r7 = 0
        L_0x0028:
            boolean r8 = android.text.TextUtils.isEmpty(r7)
            if (r8 != 0) goto L_0x00a7
            boolean r8 = android.text.TextUtils.equals(r6, r7)
            if (r8 != 0) goto L_0x00a7
            r4.g(r5, r7)
            boolean r4 = android.text.TextUtils.isEmpty(r6)
            if (r4 != 0) goto L_0x00a6
            java.lang.String r4 = "android.permission.READ_PHONE_STATE"
            boolean r4 = com.transsion.athena.taaneh.anehat.a(r3, r4)     // Catch:{ Exception -> 0x005d }
            if (r4 != 0) goto L_0x0050
            java.lang.String r4 = "android.permission.READ_PRIVILEGED_PHONE_STATE"
            boolean r4 = com.transsion.athena.taaneh.anehat.a(r3, r4)     // Catch:{ Exception -> 0x005d }
            if (r4 == 0) goto L_0x004e
            goto L_0x0050
        L_0x004e:
            r4 = r0
            goto L_0x005e
        L_0x0050:
            boolean r4 = com.transsion.ga.AthenaAnalytics.S()     // Catch:{ Exception -> 0x005d }
            if (r4 == 0) goto L_0x0057
            goto L_0x005d
        L_0x0057:
            boolean r4 = com.transsion.athena.taaneh.anehat.c(r3)     // Catch:{ Exception -> 0x005d }
            r4 = r4 ^ r1
            goto L_0x005e
        L_0x005d:
            r4 = r1
        L_0x005e:
            if (r4 == 0) goto L_0x00a6
            java.lang.String r4 = com.transsion.athena.taaneh.athena.c()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            java.lang.String r5 = "device_id_transfer"
            r8 = 9999(0x270f, float:1.4012E-41)
            if (r4 == 0) goto L_0x008a
            com.transsion.athena.data.TrackData r4 = new com.transsion.athena.data.TrackData
            r4.<init>()
            java.lang.String r6 = "en"
            r9 = 2
            com.transsion.athena.data.TrackData r4 = r4.add((java.lang.String) r6, (java.lang.String) r5, (int) r9)
            java.lang.String r5 = "cnt"
            com.transsion.athena.data.TrackData r4 = r4.add((java.lang.String) r5, (int) r1, (int) r1)
            com.transsion.ga.AthenaAnalytics r5 = com.transsion.ga.AthenaAnalytics.K(r8)
            java.lang.String r6 = "data_discard"
            r5.g0(r6, r4, r8)
            goto L_0x00a6
        L_0x008a:
            com.transsion.athena.data.TrackData r4 = new com.transsion.athena.data.TrackData
            r4.<init>()
            java.lang.String r9 = "pre_gaid"
            com.transsion.athena.data.TrackData r4 = r4.add((java.lang.String) r9, (java.lang.String) r6)
            java.lang.String r6 = com.transsion.athena.taaneh.athena.c()
            java.lang.String r9 = "sn"
            com.transsion.athena.data.TrackData r4 = r4.add((java.lang.String) r9, (java.lang.String) r6)
            com.transsion.ga.AthenaAnalytics r6 = com.transsion.ga.AthenaAnalytics.K(r8)
            r6.g0(r5, r4, r8)
        L_0x00a6:
            r6 = r7
        L_0x00a7:
            boolean r4 = android.text.TextUtils.isEmpty(r6)
            if (r4 != 0) goto L_0x00b0
            com.transsion.athena.taaneh.anehat.b((java.lang.String) r6)
        L_0x00b0:
            boolean r4 = android.text.TextUtils.isEmpty(r6)
            if (r4 == 0) goto L_0x00c3
            java.lang.String r3 = com.transsion.athena.taaneh.athena.a((android.content.Context) r3, (int) r0)
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L_0x00c1
            goto L_0x00c3
        L_0x00c1:
            r3 = r0
            goto L_0x00c4
        L_0x00c3:
            r3 = r1
        L_0x00c4:
            if (r3 != 0) goto L_0x00cf
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r3 = "device gaid and iid are null"
            r1[r0] = r3
            com.transsion.athena.taaneh.aethna.a(r2, r1)
        L_0x00cf:
            android.os.Handler r0 = r10.f52021a
            r1 = 7200000(0x6ddd00, double:3.5572727E-317)
            r0.postDelayed(r10, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.enatha.anehat.run():void");
    }
}
