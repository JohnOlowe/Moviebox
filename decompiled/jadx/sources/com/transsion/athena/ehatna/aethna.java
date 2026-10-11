package com.transsion.athena.ehatna;

import android.annotation.SuppressLint;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.transsion.athena.data.Track;
import com.transsion.ga.AthenaAnalytics;
import k4.a;
import org.json.JSONObject;

/* compiled from: source */
public class aethna {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a  reason: collision with root package name */
    private static volatile aethna f52008a;

    /* renamed from: b  reason: collision with root package name */
    private athena f52009b;

    /* renamed from: c  reason: collision with root package name */
    private String f52010c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f52011d;

    /* renamed from: e  reason: collision with root package name */
    private long f52012e = -1;

    /* renamed from: f  reason: collision with root package name */
    private volatile boolean f52013f;

    private aethna() {
    }

    public static aethna b() {
        if (f52008a == null) {
            synchronized (aethna.class) {
                try {
                    if (f52008a == null) {
                        f52008a = new aethna();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f52008a;
    }

    public void a(Track track) {
        if (this.f52011d) {
            long trackErTs = this.f52009b.f52014a + (track.getTrackErTs() - this.f52009b.f52015b);
            if (trackErTs < 1633017600000L) {
                trackErTs = track.getTrackTs();
            }
            track.setTrackTs(trackErTs);
        } else if (!TextUtils.isEmpty(this.f52010c)) {
            track.setBootId(this.f52010c);
        }
    }

    public long c() {
        athena athena = this.f52009b;
        if (athena != null) {
            return athena.f52014a - athena.f52015b;
        }
        return 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0063, code lost:
        if (r2 != null) goto L_0x0065;
     */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x005e A[SYNTHETIC, Splitter:B:21:0x005e] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d() {
        /*
            r8 = this;
            java.lang.String r0 = "base_time"
            android.content.Context r1 = com.transsion.ga.AthenaAnalytics.J()     // Catch:{ Exception -> 0x0030 }
            k4.a r1 = k4.a.a(r1)     // Catch:{ Exception -> 0x0030 }
            java.lang.String r1 = r1.i(r0)     // Catch:{ Exception -> 0x0030 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0030 }
            r2.<init>()     // Catch:{ Exception -> 0x0030 }
            java.lang.String r3 = "baseTimeJs = "
            r2.append(r3)     // Catch:{ Exception -> 0x0030 }
            r2.append(r1)     // Catch:{ Exception -> 0x0030 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x0030 }
            com.transsion.athena.taaneh.aethna.a((java.lang.String) r2)     // Catch:{ Exception -> 0x0030 }
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x0030 }
            if (r2 != 0) goto L_0x0038
            com.transsion.athena.ehatna.athena r2 = new com.transsion.athena.ehatna.athena     // Catch:{ Exception -> 0x0030 }
            r2.<init>(r1)     // Catch:{ Exception -> 0x0030 }
            r8.f52009b = r2     // Catch:{ Exception -> 0x0030 }
            goto L_0x0038
        L_0x0030:
            r1 = move-exception
            java.lang.String r1 = android.util.Log.getStackTraceString(r1)
            com.transsion.athena.taaneh.aethna.b(r1)
        L_0x0038:
            r1 = 0
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ Exception -> 0x0062, all -> 0x005b }
            java.lang.String r3 = "/proc/sys/kernel/random/boot_id"
            r2.<init>(r3)     // Catch:{ Exception -> 0x0062, all -> 0x005b }
            r3 = 1024(0x400, float:1.435E-42)
            byte[] r3 = new byte[r3]     // Catch:{ Exception -> 0x0063, all -> 0x0058 }
            int r4 = r2.read(r3)     // Catch:{ Exception -> 0x0063, all -> 0x0058 }
            if (r4 <= 0) goto L_0x0065
            java.lang.String r5 = new java.lang.String     // Catch:{ Exception -> 0x0063, all -> 0x0058 }
            r6 = 0
            r5.<init>(r3, r6, r4)     // Catch:{ Exception -> 0x0063, all -> 0x0058 }
            java.lang.String r3 = r5.trim()     // Catch:{ Exception -> 0x0063, all -> 0x0058 }
            r2.close()     // Catch:{ IOException -> 0x0069 }
            goto L_0x0069
        L_0x0058:
            r0 = move-exception
            r1 = r2
            goto L_0x005c
        L_0x005b:
            r0 = move-exception
        L_0x005c:
            if (r1 == 0) goto L_0x0061
            r1.close()     // Catch:{ IOException -> 0x0061 }
        L_0x0061:
            throw r0
        L_0x0062:
            r2 = r1
        L_0x0063:
            if (r2 == 0) goto L_0x0068
        L_0x0065:
            r2.close()     // Catch:{ IOException -> 0x0068 }
        L_0x0068:
            r3 = r1
        L_0x0069:
            r8.f52010c = r3
            com.transsion.athena.ehatna.athena r2 = r8.f52009b
            if (r2 == 0) goto L_0x00b2
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L_0x00b2
            java.lang.String r2 = r8.f52010c
            com.transsion.athena.ehatna.athena r3 = r8.f52009b
            java.lang.String r3 = r3.f52016c
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x00a3
            long r0 = java.lang.System.currentTimeMillis()
            com.transsion.athena.ehatna.athena r2 = r8.f52009b
            long r2 = r2.f52014a
            long r4 = android.os.SystemClock.elapsedRealtime()
            com.transsion.athena.ehatna.athena r6 = r8.f52009b
            long r6 = r6.f52015b
            long r4 = r4 - r6
            long r2 = r2 + r4
            long r2 = r2 - r0
            long r0 = java.lang.Math.abs(r2)
            r2 = 600000(0x927c0, double:2.964394E-318)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x00b2
            r0 = 1
            r8.f52011d = r0
            goto L_0x00b2
        L_0x00a3:
            r8.f52009b = r1
            android.content.Context r1 = com.transsion.ga.AthenaAnalytics.J()
            k4.a r1 = k4.a.a(r1)
            java.lang.String r2 = ""
            r1.g(r0, r2)
        L_0x00b2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.ehatna.aethna.d():void");
    }

    public boolean e() {
        return this.f52013f;
    }

    public boolean f() {
        if (this.f52012e > 0 && SystemClock.elapsedRealtime() - this.f52012e > 60000) {
            return false;
        }
        athena athena = this.f52009b;
        if (athena == null || !TextUtils.equals(athena.f52016c, this.f52010c)) {
            return true;
        }
        return false;
    }

    public long a(long j11, long j12) {
        if (!this.f52011d) {
            return j11;
        }
        athena athena = this.f52009b;
        return (athena.f52014a + j12) - athena.f52015b;
    }

    public String a() {
        return this.f52010c;
    }

    public void a(boolean z10) {
        this.f52013f = z10;
        if (z10) {
            this.f52012e = SystemClock.elapsedRealtime();
        }
    }

    public boolean a(long j11) {
        this.f52013f = false;
        this.f52012e = -1;
        if (j11 > 1633017600000L) {
            long currentTimeMillis = System.currentTimeMillis();
            this.f52009b = new athena(j11, SystemClock.elapsedRealtime(), this.f52010c);
            if (Math.abs(currentTimeMillis - j11) > 600000) {
                this.f52011d = true;
            }
            try {
                if (!TextUtils.isEmpty(this.f52010c)) {
                    a a11 = a.a(AthenaAnalytics.J());
                    athena athena = this.f52009b;
                    athena.getClass();
                    a11.g("base_time", new JSONObject().put("serverTime", athena.f52014a).put("elapsedRealtime", athena.f52015b).put("bootId", athena.f52016c).toString());
                }
            } catch (Exception e11) {
                com.transsion.athena.taaneh.aethna.b(Log.getStackTraceString(e11));
            }
        } else {
            this.f52009b = new athena(System.currentTimeMillis(), SystemClock.elapsedRealtime(), this.f52010c);
            this.f52011d = false;
        }
        return this.f52011d;
    }
}
