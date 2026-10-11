package com.transsion.tinker.lib.custom.download;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import com.transsion.tinker.lib.custom.api.DownloadPolicy;
import java.io.File;
import ru.c;
import ru.d;

/* compiled from: source */
public class DownloadManager {

    /* renamed from: a  reason: collision with root package name */
    private final Context f67213a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f67214b;

    /* renamed from: c  reason: collision with root package name */
    private int f67215c = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;

    /* renamed from: d  reason: collision with root package name */
    private int f67216d = 30000;

    /* renamed from: e  reason: collision with root package name */
    private int f67217e = -1;

    /* renamed from: f  reason: collision with root package name */
    private long f67218f = -1;

    /* renamed from: g  reason: collision with root package name */
    private volatile boolean f67219g = false;

    /* renamed from: h  reason: collision with root package name */
    private volatile Thread f67220h;

    /* compiled from: source */
    public static final class NetworkPolicyException extends RuntimeException {
        public NetworkPolicyException(String str) {
            super(str);
        }
    }

    /* compiled from: source */
    public interface a {
        void a(long j11, long j12);

        void b(Exception exc);

        void onSuccess(String str);
    }

    public DownloadManager(Context context) {
        this.f67213a = context.getApplicationContext();
        this.f67214b = new Handler(Looper.getMainLooper());
        ou.a s11 = ou.a.s();
        this.f67215c = s11.z();
        this.f67216d = s11.A();
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:58|59|60|61|62|64) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:60:0x00fb */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x015e A[SYNTHETIC, Splitter:B:85:0x015e] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0163 A[SYNTHETIC, Splitter:B:89:0x0163] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0168  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void e(java.lang.String r21, java.io.File r22, com.transsion.tinker.lib.custom.download.DownloadManager.a r23) {
        /*
            r20 = this;
            r1 = r20
            r0 = r22
            r2 = 0
            r3 = 1
            r4 = 0
            boolean r5 = r22.exists()     // Catch:{ all -> 0x0014 }
            r6 = 0
            if (r5 == 0) goto L_0x0019
            long r8 = r22.length()     // Catch:{ all -> 0x0014 }
            goto L_0x001a
        L_0x0014:
            r0 = move-exception
            r3 = r4
            r11 = r3
            goto L_0x015c
        L_0x0019:
            r8 = r6
        L_0x001a:
            int r5 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            java.lang.String r10 = "Tinker.DownloadManager"
            if (r5 <= 0) goto L_0x003a
            long r11 = r20.g(r21)     // Catch:{ all -> 0x0014 }
            int r13 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r13 <= 0) goto L_0x003a
            int r11 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r11 < 0) goto L_0x003a
            java.lang.String r0 = "local file already complete (%d bytes), skip download"
            java.lang.Long r5 = java.lang.Long.valueOf(r8)     // Catch:{ all -> 0x0014 }
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch:{ all -> 0x0014 }
            r3[r2] = r5     // Catch:{ all -> 0x0014 }
            com.tencent.tinker.loader.shareutil.ShareTinkerLog.i(r10, r0, r3)     // Catch:{ all -> 0x0014 }
            return
        L_0x003a:
            if (r5 <= 0) goto L_0x003e
            r5 = r3
            goto L_0x003f
        L_0x003e:
            r5 = r2
        L_0x003f:
            java.net.URL r11 = new java.net.URL     // Catch:{ all -> 0x0014 }
            r12 = r21
            r11.<init>(r12)     // Catch:{ all -> 0x0014 }
            java.net.URLConnection r11 = r11.openConnection()     // Catch:{ all -> 0x0014 }
            java.lang.Object r11 = com.google.firebase.perf.network.FirebasePerfUrlConnection.instrument(r11)     // Catch:{ all -> 0x0014 }
            java.net.URLConnection r11 = (java.net.URLConnection) r11     // Catch:{ all -> 0x0014 }
            java.net.HttpURLConnection r11 = (java.net.HttpURLConnection) r11     // Catch:{ all -> 0x0014 }
            java.lang.String r12 = "GET"
            r11.setRequestMethod(r12)     // Catch:{ all -> 0x008c }
            int r12 = r1.f67215c     // Catch:{ all -> 0x008c }
            r11.setConnectTimeout(r12)     // Catch:{ all -> 0x008c }
            int r12 = r1.f67216d     // Catch:{ all -> 0x008c }
            r11.setReadTimeout(r12)     // Catch:{ all -> 0x008c }
            if (r5 == 0) goto L_0x0090
            java.lang.String r12 = "Range"
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ all -> 0x008c }
            r13.<init>()     // Catch:{ all -> 0x008c }
            java.lang.String r14 = "bytes="
            r13.append(r14)     // Catch:{ all -> 0x008c }
            r13.append(r8)     // Catch:{ all -> 0x008c }
            java.lang.String r14 = "-"
            r13.append(r14)     // Catch:{ all -> 0x008c }
            java.lang.String r13 = r13.toString()     // Catch:{ all -> 0x008c }
            r11.setRequestProperty(r12, r13)     // Catch:{ all -> 0x008c }
            java.lang.String r12 = "resuming download from byte %d"
            java.lang.Long r13 = java.lang.Long.valueOf(r8)     // Catch:{ all -> 0x008c }
            java.lang.Object[] r14 = new java.lang.Object[r3]     // Catch:{ all -> 0x008c }
            r14[r2] = r13     // Catch:{ all -> 0x008c }
            com.tencent.tinker.loader.shareutil.ShareTinkerLog.i(r10, r12, r14)     // Catch:{ all -> 0x008c }
            goto L_0x0090
        L_0x008c:
            r0 = move-exception
            r3 = r4
            goto L_0x015c
        L_0x0090:
            r11.connect()     // Catch:{ all -> 0x008c }
            int r12 = r11.getResponseCode()     // Catch:{ all -> 0x008c }
            r13 = 200(0xc8, float:2.8E-43)
            if (r12 != r13) goto L_0x009e
            r5 = r2
            r8 = r6
            goto L_0x00a2
        L_0x009e:
            r13 = 206(0xce, float:2.89E-43)
            if (r12 != r13) goto L_0x0104
        L_0x00a2:
            long r12 = r11.getContentLengthLong()     // Catch:{ all -> 0x008c }
            int r3 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r3 <= 0) goto L_0x00ac
            long r12 = r12 + r8
            goto L_0x00ae
        L_0x00ac:
            r12 = -1
        L_0x00ae:
            java.io.InputStream r3 = r11.getInputStream()     // Catch:{ all -> 0x008c }
            java.io.FileOutputStream r10 = new java.io.FileOutputStream     // Catch:{ all -> 0x0102 }
            r10.<init>(r0, r5)     // Catch:{ all -> 0x0102 }
            r0 = 8192(0x2000, float:1.148E-41)
            byte[] r0 = new byte[r0]     // Catch:{ all -> 0x00ed }
        L_0x00bb:
            int r4 = r3.read(r0)     // Catch:{ all -> 0x00ed }
            r5 = -1
            if (r4 == r5) goto L_0x00f8
            boolean r5 = r1.f67219g     // Catch:{ all -> 0x00ed }
            if (r5 != 0) goto L_0x00f0
            java.lang.Thread r5 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x00ed }
            boolean r5 = r5.isInterrupted()     // Catch:{ all -> 0x00ed }
            if (r5 != 0) goto L_0x00f0
            r10.write(r0, r2, r4)     // Catch:{ all -> 0x00ed }
            long r4 = (long) r4     // Catch:{ all -> 0x00ed }
            long r8 = r8 + r4
            if (r23 == 0) goto L_0x00bb
            int r4 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r4 <= 0) goto L_0x00bb
            android.os.Handler r4 = r1.f67214b     // Catch:{ all -> 0x00ed }
            ru.b r5 = new ru.b     // Catch:{ all -> 0x00ed }
            r14 = r5
            r15 = r23
            r16 = r8
            r18 = r12
            r14.<init>(r15, r16, r18)     // Catch:{ all -> 0x00ed }
            r4.post(r5)     // Catch:{ all -> 0x00ed }
            goto L_0x00bb
        L_0x00ed:
            r0 = move-exception
            r4 = r10
            goto L_0x015c
        L_0x00f0:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException     // Catch:{ all -> 0x00ed }
            java.lang.String r2 = "download_cancelled"
            r0.<init>(r2)     // Catch:{ all -> 0x00ed }
            throw r0     // Catch:{ all -> 0x00ed }
        L_0x00f8:
            r10.close()     // Catch:{ Exception -> 0x00fb }
        L_0x00fb:
            r3.close()     // Catch:{ Exception -> 0x00fe }
        L_0x00fe:
            r11.disconnect()
            return
        L_0x0102:
            r0 = move-exception
            goto L_0x015c
        L_0x0104:
            r5 = 416(0x1a0, float:5.83E-43)
            java.lang.String r6 = "HTTP "
            if (r12 != r5) goto L_0x0147
            java.lang.String r5 = "HTTP 416: range offset %d exceeds server file size, deleting partial file"
            java.lang.Long r7 = java.lang.Long.valueOf(r8)     // Catch:{ all -> 0x008c }
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch:{ all -> 0x008c }
            r3[r2] = r7     // Catch:{ all -> 0x008c }
            com.tencent.tinker.loader.shareutil.ShareTinkerLog.w(r10, r5, r3)     // Catch:{ all -> 0x008c }
            boolean r3 = r22.exists()     // Catch:{ all -> 0x008c }
            if (r3 == 0) goto L_0x0132
            boolean r3 = r22.delete()     // Catch:{ all -> 0x008c }
            if (r3 != 0) goto L_0x0132
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x012b }
            r3.<init>(r0)     // Catch:{ Exception -> 0x012b }
            r3.close()     // Catch:{ Exception -> 0x012b }
        L_0x012b:
            java.lang.String r0 = "HTTP 416: delete failed, truncated file instead"
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch:{ all -> 0x008c }
            com.tencent.tinker.loader.shareutil.ShareTinkerLog.w(r10, r0, r2)     // Catch:{ all -> 0x008c }
        L_0x0132:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch:{ all -> 0x008c }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x008c }
            r2.<init>()     // Catch:{ all -> 0x008c }
            r2.append(r6)     // Catch:{ all -> 0x008c }
            r2.append(r12)     // Catch:{ all -> 0x008c }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x008c }
            r0.<init>(r2)     // Catch:{ all -> 0x008c }
            throw r0     // Catch:{ all -> 0x008c }
        L_0x0147:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch:{ all -> 0x008c }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x008c }
            r2.<init>()     // Catch:{ all -> 0x008c }
            r2.append(r6)     // Catch:{ all -> 0x008c }
            r2.append(r12)     // Catch:{ all -> 0x008c }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x008c }
            r0.<init>(r2)     // Catch:{ all -> 0x008c }
            throw r0     // Catch:{ all -> 0x008c }
        L_0x015c:
            if (r4 == 0) goto L_0x0161
            r4.close()     // Catch:{ Exception -> 0x0161 }
        L_0x0161:
            if (r3 == 0) goto L_0x0166
            r3.close()     // Catch:{ Exception -> 0x0166 }
        L_0x0166:
            if (r11 == 0) goto L_0x016b
            r11.disconnect()
        L_0x016b:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.tinker.lib.custom.download.DownloadManager.e(java.lang.String, java.io.File, com.transsion.tinker.lib.custom.download.DownloadManager$a):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private long g(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 0
            java.net.URL r1 = new java.net.URL     // Catch:{ Exception -> 0x0041, all -> 0x003c }
            r1.<init>(r7)     // Catch:{ Exception -> 0x0041, all -> 0x003c }
            java.net.URLConnection r7 = r1.openConnection()     // Catch:{ Exception -> 0x0041, all -> 0x003c }
            java.lang.Object r7 = com.google.firebase.perf.network.FirebasePerfUrlConnection.instrument(r7)     // Catch:{ Exception -> 0x0041, all -> 0x003c }
            java.net.URLConnection r7 = (java.net.URLConnection) r7     // Catch:{ Exception -> 0x0041, all -> 0x003c }
            java.net.HttpURLConnection r7 = (java.net.HttpURLConnection) r7     // Catch:{ Exception -> 0x0041, all -> 0x003c }
            java.lang.String r0 = "HEAD"
            r7.setRequestMethod(r0)     // Catch:{ Exception -> 0x0036 }
            int r0 = r6.f67215c     // Catch:{ Exception -> 0x0036 }
            r7.setConnectTimeout(r0)     // Catch:{ Exception -> 0x0036 }
            int r0 = r6.f67216d     // Catch:{ Exception -> 0x0036 }
            r7.setReadTimeout(r0)     // Catch:{ Exception -> 0x0036 }
            r7.connect()     // Catch:{ Exception -> 0x0036 }
            int r0 = r7.getResponseCode()     // Catch:{ Exception -> 0x0036 }
            r1 = 200(0xc8, float:2.8E-43)
            if (r0 != r1) goto L_0x0038
            long r0 = r7.getContentLengthLong()     // Catch:{ Exception -> 0x0036 }
            r7.disconnect()
            return r0
        L_0x0034:
            r0 = move-exception
            goto L_0x005c
        L_0x0036:
            r0 = move-exception
            goto L_0x0045
        L_0x0038:
            r7.disconnect()
            goto L_0x0059
        L_0x003c:
            r7 = move-exception
            r5 = r0
            r0 = r7
            r7 = r5
            goto L_0x005c
        L_0x0041:
            r7 = move-exception
            r5 = r0
            r0 = r7
            r7 = r5
        L_0x0045:
            java.lang.String r1 = "Tinker.DownloadManager"
            java.lang.String r2 = "fetchContentLength failed: %s"
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x0034 }
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch:{ all -> 0x0034 }
            r4 = 0
            r3[r4] = r0     // Catch:{ all -> 0x0034 }
            com.tencent.tinker.loader.shareutil.ShareTinkerLog.w(r1, r2, r3)     // Catch:{ all -> 0x0034 }
            if (r7 == 0) goto L_0x0059
            goto L_0x0038
        L_0x0059:
            r0 = -1
            return r0
        L_0x005c:
            if (r7 == 0) goto L_0x0061
            r7.disconnect()
        L_0x0061:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.tinker.lib.custom.download.DownloadManager.g(java.lang.String):long");
    }

    private boolean h() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f67213a.getSystemService("connectivity");
            if (connectivityManager == null) {
                return true;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected() || activeNetworkInfo.getType() != 1) {
                return false;
            }
            return true;
        } catch (SecurityException unused) {
            ShareTinkerLog.w("Tinker.DownloadManager", "ACCESS_NETWORK_STATE not granted, skip wifi check", new Object[0]);
            return true;
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't wrap try/catch for region: R(9:13|14|15|16|17|18|19|20|21) */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0092, code lost:
        m(r3, new java.lang.InterruptedException("download_cancelled"));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x009a, code lost:
        r1.f67220h = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x009c, code lost:
        return;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:18:0x0050 */
    /* JADX WARNING: Removed duplicated region for block: B:36:? A[ExcHandler: InterruptedException (unused java.lang.InterruptedException), SYNTHETIC, Splitter:B:22:0x005b] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void j(int r17, com.transsion.tinker.lib.custom.download.DownloadManager.a r18, long r19, ou.d r21, java.io.File r22) {
        /*
            r16 = this;
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = 2
            r5 = 0
            r6 = 1
            r7 = 0
            r8 = r5
            r0 = r7
        L_0x000c:
            if (r8 > r2) goto L_0x009d
            boolean r0 = r1.f67219g     // Catch:{ all -> 0x001f }
            java.lang.String r9 = "download_cancelled"
            if (r0 == 0) goto L_0x0022
            java.lang.InterruptedException r0 = new java.lang.InterruptedException     // Catch:{ all -> 0x001f }
            r0.<init>(r9)     // Catch:{ all -> 0x001f }
            r1.m(r3, r0)     // Catch:{ all -> 0x001f }
            r1.f67220h = r7
            return
        L_0x001f:
            r0 = move-exception
            goto L_0x00ad
        L_0x0022:
            java.lang.String r10 = "Tinker.DownloadManager"
            if (r8 <= 0) goto L_0x005b
            int r0 = r8 + -1
            r11 = 1
            long r11 = r11 << r0
            long r11 = r11 * r19
            ou.a r0 = ou.a.s()     // Catch:{ all -> 0x001f }
            long r13 = r0.E()     // Catch:{ all -> 0x001f }
            long r11 = java.lang.Math.min(r11, r13)     // Catch:{ all -> 0x001f }
            java.lang.String r0 = "retry #%d in %dms"
            java.lang.Integer r13 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x001f }
            java.lang.Long r14 = java.lang.Long.valueOf(r11)     // Catch:{ all -> 0x001f }
            java.lang.Object[] r15 = new java.lang.Object[r4]     // Catch:{ all -> 0x001f }
            r15[r5] = r13     // Catch:{ all -> 0x001f }
            r15[r6] = r14     // Catch:{ all -> 0x001f }
            com.tencent.tinker.loader.shareutil.ShareTinkerLog.w(r10, r0, r15)     // Catch:{ all -> 0x001f }
            java.lang.Thread.sleep(r11)     // Catch:{ InterruptedException -> 0x0050 }
            goto L_0x005b
        L_0x0050:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException     // Catch:{ all -> 0x001f }
            r0.<init>(r9)     // Catch:{ all -> 0x001f }
            r1.m(r3, r0)     // Catch:{ all -> 0x001f }
            r1.f67220h = r7
            return
        L_0x005b:
            java.lang.String r0 = r21.c()     // Catch:{ InterruptedException -> 0x0092, Exception -> 0x0070 }
            r11 = r22
            r1.e(r0, r11, r3)     // Catch:{ InterruptedException -> 0x0092, Exception -> 0x006e }
            java.lang.String r0 = r22.getAbsolutePath()     // Catch:{ InterruptedException -> 0x0092, Exception -> 0x006e }
            r1.n(r3, r0)     // Catch:{ InterruptedException -> 0x0092, Exception -> 0x006e }
            r1.f67220h = r7
            return
        L_0x006e:
            r0 = move-exception
            goto L_0x0073
        L_0x0070:
            r0 = move-exception
            r11 = r22
        L_0x0073:
            java.lang.String r9 = "download attempt %d/%d failed: %s"
            int r8 = r8 + r6
            java.lang.Integer r12 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x001f }
            int r13 = r2 + 1
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch:{ all -> 0x001f }
            java.lang.String r14 = r0.getMessage()     // Catch:{ all -> 0x001f }
            r15 = 3
            java.lang.Object[] r15 = new java.lang.Object[r15]     // Catch:{ all -> 0x001f }
            r15[r5] = r12     // Catch:{ all -> 0x001f }
            r15[r6] = r13     // Catch:{ all -> 0x001f }
            r15[r4] = r14     // Catch:{ all -> 0x001f }
            com.tencent.tinker.loader.shareutil.ShareTinkerLog.w(r10, r9, r15)     // Catch:{ all -> 0x001f }
            goto L_0x000c
        L_0x0092:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException     // Catch:{ all -> 0x001f }
            r0.<init>(r9)     // Catch:{ all -> 0x001f }
            r1.m(r3, r0)     // Catch:{ all -> 0x001f }
            r1.f67220h = r7
            return
        L_0x009d:
            if (r0 == 0) goto L_0x00a0
            goto L_0x00a7
        L_0x00a0:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch:{ all -> 0x001f }
            java.lang.String r2 = "Unknown error"
            r0.<init>(r2)     // Catch:{ all -> 0x001f }
        L_0x00a7:
            r1.m(r3, r0)     // Catch:{ all -> 0x001f }
            r1.f67220h = r7
            return
        L_0x00ad:
            r1.f67220h = r7
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.tinker.lib.custom.download.DownloadManager.j(int, com.transsion.tinker.lib.custom.download.DownloadManager$a, long, ou.d, java.io.File):void");
    }

    private void m(a aVar, Exception exc) {
        if (aVar != null) {
            this.f67214b.post(new c(aVar, exc));
        }
    }

    private void n(a aVar, String str) {
        if (aVar != null) {
            this.f67214b.post(new d(aVar, str));
        }
    }

    public void f(ou.d dVar, File file, a aVar) {
        int i11;
        long j11;
        if (dVar == null || dVar.c() == null || dVar.c().isEmpty()) {
            m(aVar, new IllegalArgumentException("PatchInfo or url is null"));
        } else if (!dVar.c().toLowerCase().startsWith("https://")) {
            m(aVar, new SecurityException("Only HTTPS URLs are allowed: " + dVar.c()));
        } else if (dVar.b() != DownloadPolicy.WIFI_ONLY || h()) {
            this.f67219g = false;
            if (file.exists() || file.mkdirs()) {
                String replaceAll = dVar.f().replaceAll("[^a-zA-Z0-9._\\-]", "_");
                File file2 = new File(file, "patch_" + replaceAll + ".apk");
                if (dVar.i() <= 0 || !file2.exists() || file2.length() != dVar.i()) {
                    ou.a s11 = ou.a.s();
                    if (dVar.g() > 0) {
                        i11 = dVar.g();
                    } else {
                        i11 = this.f67217e;
                        if (i11 < 0) {
                            i11 = s11.x();
                        }
                    }
                    if (dVar.h() > 0) {
                        j11 = dVar.h();
                    } else {
                        j11 = this.f67218f;
                        if (j11 < 0) {
                            j11 = s11.y();
                        }
                    }
                    Thread thread = new Thread(new ru.a(this, i11, aVar, j11, dVar, file2), "tinker-download");
                    this.f67220h = thread;
                    thread.start();
                    return;
                }
                ShareTinkerLog.i("Tinker.DownloadManager", "local file already complete (size=%d), skip download", Long.valueOf(file2.length()));
                n(aVar, file2.getAbsolutePath());
                return;
            }
            m(aVar, new IllegalStateException("Cannot create dir: " + file));
        } else {
            m(aVar, new NetworkPolicyException("DownloadPolicy.WIFI_ONLY: current network is not Wi-Fi"));
        }
    }
}
