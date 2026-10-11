package com.transsion.ga;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.cloud.tmc.miniapp.bridge.PermissionScopeBridge;
import com.tencent.mmkv.MMKV;
import com.transsion.athena.aidl.AthenaTrackService;
import com.transsion.athena.attribution.ReferrerTask;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.data.TrackData;
import com.transsion.athena.data.TrackDataWrapper;
import com.transsion.athena.enatha.enatha;
import com.transsion.athena.taaneh.ehatna;
import com.transsion.core.log.ObjectLogUtils;
import java.lang.reflect.Constructor;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: source */
public class AthenaAnalytics {

    /* renamed from: f  reason: collision with root package name */
    private static b f1748f = new b();

    /* renamed from: g  reason: collision with root package name */
    private static volatile int f1749g = 1;

    /* renamed from: h  reason: collision with root package name */
    private static volatile AthenaAnalytics f1750h;

    /* renamed from: i  reason: collision with root package name */
    private static long f1751i = 0;

    /* renamed from: j  reason: collision with root package name */
    private static volatile int f1752j = -1;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public static volatile long f1753k = 0;

    /* renamed from: l  reason: collision with root package name */
    private static String f1754l = null;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public static Context f1755m = null;

    /* renamed from: n  reason: collision with root package name */
    private static List f1756n;

    /* renamed from: o  reason: collision with root package name */
    private static athena f1757o;

    /* renamed from: p  reason: collision with root package name */
    public static int f1758p;

    /* renamed from: q  reason: collision with root package name */
    private static boolean f1759q;

    /* renamed from: r  reason: collision with root package name */
    private static boolean f1760r;

    /* renamed from: a  reason: collision with root package name */
    private com.transsion.athena.enatha.athena f1761a;

    /* renamed from: b  reason: collision with root package name */
    ExecutorService f1762b = null;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public com.transsion.athena.athena f1763c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public boolean f1764d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final CopyOnWriteArrayList f1765e = new CopyOnWriteArrayList();

    /* compiled from: source */
    public interface a {
    }

    /* compiled from: source */
    private static class aethna implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private com.transsion.athena.enatha.athena f53302a;

        /* synthetic */ aethna(com.transsion.athena.enatha.athena athena, athena athena2) {
            this(athena);
        }

        public void run() {
            if (ehanat.v()) {
                com.transsion.athena.taaneh.anehat.a("Athena is in Test mode，should not release this APK（测试模式）[" + AthenaAnalytics.f1755m.getPackageName() + "]");
                this.f53302a.a((Runnable) this, 60000);
            } else if (ehanat.t() && ehanat.q()) {
                com.transsion.athena.taaneh.anehat.a("  - Athena is in Release mode with log enabled. Please set AthenaAnalytics.setDebug(false) to release this APK （Debug模式）[" + AthenaAnalytics.f1755m.getPackageName() + "]");
                this.f53302a.a((Runnable) this, 60000);
            }
        }

        private aethna(com.transsion.athena.enatha.athena athena) {
            this.f53302a = athena;
        }
    }

    /* compiled from: source */
    private static class anehat implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final Handler f53303a;

        /* renamed from: b  reason: collision with root package name */
        private SimpleDateFormat f53304b;

        /* renamed from: c  reason: collision with root package name */
        private String f53305c;

        /* synthetic */ anehat(Handler handler, athena athena) {
            this(handler);
        }

        public void run() {
            if (AthenaAnalytics.f1753k > 0) {
                if (com.transsion.athena.config.data.model.anehat.c(AthenaAnalytics.f1755m)) {
                    if (this.f53304b == null) {
                        this.f53304b = new SimpleDateFormat("yyyy/MM/dd", Locale.ENGLISH);
                    }
                    String format = this.f53304b.format(new Date());
                    if (!format.equals(this.f53305c)) {
                        Iterator<Integer> it = com.transsion.athena.data.athena.a().iterator();
                        while (it.hasNext()) {
                            Integer next = it.next();
                            if (next.intValue() != 9999) {
                                AthenaAnalytics.K(next.intValue()).g0("app_heartbeat", (TrackData) null, next.intValue());
                            }
                        }
                        this.f53305c = format;
                    }
                }
                this.f53303a.postDelayed(this, 3600000);
            }
        }

        private anehat(Handler handler) {
            this.f53305c = "";
            this.f53303a = handler;
        }
    }

    /* compiled from: source */
    class athena implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f53306a;

        athena(boolean z10) {
            this.f53306a = z10;
        }

        public void run() {
            com.transsion.athena.taaneh.aethna.f52099a.m().r(this.f53306a);
        }
    }

    /* compiled from: source */
    public interface b {
        String a(String str);
    }

    /* compiled from: source */
    public interface c {
    }

    private AthenaAnalytics() {
    }

    /* access modifiers changed from: private */
    public void A(String str, TrackData trackData, long j11) {
        try {
            if (this.f1763c == null || !this.f1764d) {
                if (V()) {
                    x(str, trackData, j11);
                } else if (this.f1765e.size() < 100) {
                    this.f1765e.add(new TrackDataWrapper(str, trackData, j11));
                }
            } else if (trackData.c() < 524288) {
                this.f1762b.submit(new a(this, str, trackData, j11));
            } else {
                com.transsion.athena.taaneh.aethna.b("TrackByAidl trackData size is too large, ignored !!");
            }
        } catch (Exception e11) {
            com.transsion.athena.taaneh.aethna.b(Log.getStackTraceString(e11));
        }
    }

    private static boolean B() {
        if (f1755m.checkCallingOrSelfPermission("android.permission.READ_PRIVILEGED_PHONE_STATE") == 0) {
            return true;
        }
        return false;
    }

    private com.transsion.athena.enatha.athena C() {
        com.transsion.athena.enatha.athena athena2;
        if (this.f1761a == null && f1755m != null) {
            if (f1749g == 2 && !com.transsion.athena.taaneh.anehat.c(f1755m)) {
                f1749g = 1;
            }
            Context context = f1755m;
            int i11 = f1749g;
            if (i11 != 1) {
                if (i11 == 2) {
                    athena2 = com.transsion.athena.enatha.aethna.a(context);
                } else if (i11 != 3) {
                    athena2 = null;
                }
                this.f1761a = athena2;
            }
            athena2 = enatha.a(context);
            this.f1761a = athena2;
        }
        return this.f1761a;
    }

    public static void D(boolean z10) {
        com.transsion.athena.enatha.athena C;
        ehanat.d(z10);
        if (f1750h == null) {
            com.transsion.athena.taaneh.aethna.a("Init method not called.");
        } else if (f1752j == 0 && (C = f1750h.C()) != null && !z10) {
            C.a();
        }
    }

    static void E() {
        if ((f1749g == 3 || F()) && f1752j == 0) {
            com.transsion.athena.hatnea.athena.a().b();
        }
    }

    private static boolean F() {
        if (f1755m == null || f1750h == null || !ehanat.r()) {
            return false;
        }
        return true;
    }

    public static String G(Context context) {
        return ehatna.a();
    }

    public static String H(Context context, boolean z10) {
        if (z10) {
            return ehatna.b(context);
        }
        return ehatna.a();
    }

    public static a I() {
        return null;
    }

    public static Context J() {
        return f1755m;
    }

    public static AthenaAnalytics K(int i11) {
        return L((long) i11);
    }

    public static AthenaAnalytics L(long j11) {
        if (f1750h == null) {
            synchronized (AthenaAnalytics.class) {
                try {
                    if (f1750h == null) {
                        f1750h = new AthenaAnalytics();
                        if (f1752j == 0) {
                            com.transsion.athena.enatha.athena C = f1750h.C();
                            Handler handler = new Handler(Looper.getMainLooper());
                            w(C);
                            C.a((Runnable) new aethna(C, (athena) null), 3000);
                            z(C);
                            m(handler);
                            handler.postDelayed(new anehat(handler, (athena) null), 3600000);
                            u(C);
                        } else {
                            AthenaAnalytics athenaAnalytics = f1750h;
                            Context context = f1755m;
                            athenaAnalytics.getClass();
                            com.transsion.athena.taaneh.aethna.c("AthenaAnalytics bindTrackService");
                            Intent intent = new Intent(context, AthenaTrackService.class);
                            intent.setPackage(context.getApplicationInfo().packageName);
                            context.bindService(intent, new g(athenaAnalytics), 1);
                        }
                    }
                } catch (Exception e11) {
                    com.transsion.athena.taaneh.aethna.b(Log.getStackTraceString(e11));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (com.transsion.athena.taaneh.anehat.b(j11)) {
            int i11 = (int) j11;
            if (f1752j == 0 && com.transsion.athena.data.athena.a(i11)) {
                Message message = new Message();
                message.what = 400;
                message.arg1 = i11;
                f1750h.C().a(message, 0);
            } else if (f1752j == 1 && com.transsion.athena.data.athena.a(i11)) {
                com.transsion.athena.taaneh.aethna.a("multi process appid " + i11 + " register successful");
            }
        }
        return f1750h;
    }

    public static b M() {
        return f1748f;
    }

    /* access modifiers changed from: private */
    public static void O() {
        if (f1753k > 0) {
            AthenaAnalytics athenaAnalytics = f1750h;
            athenaAnalytics.getClass();
            if (!F()) {
                com.transsion.athena.taaneh.aethna.a("Athena SDK isAthenaEnable = false");
                return;
            }
            Iterator<Integer> it = com.transsion.athena.data.athena.a().iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                if (next.intValue() != 9999) {
                    athenaAnalytics.g0("app_launch", (TrackData) null, next.intValue());
                }
            }
        }
    }

    public static void P(Context context, String str, int i11, boolean z10) {
        Q(context, str, i11, z10, false);
    }

    public static void Q(Context context, String str, int i11, boolean z10, boolean z11) {
        boolean z12;
        String str2;
        if (context == null || i11 < 1000 || i11 > 9999) {
            throw new IllegalArgumentException("The parameter is illegal.");
        }
        if (f1755m == null) {
            f1755m = context.getApplicationContext();
        }
        ehanat.c(z10);
        ehanat.a(str, z11);
        boolean z13 = false;
        if (z11) {
            com.transsion.athena.data.athena.b(i11);
            l((long) i11, false);
        }
        i.b(f1755m);
        if (f1752j == -1) {
            String str3 = f1754l;
            try {
                str2 = context.getApplicationContext().getApplicationInfo().processName;
            } catch (Exception e11) {
                try {
                    ObjectLogUtils objectLogUtils = com.transsion.athena.taaneh.aethna.f52099a;
                    com.transsion.athena.taaneh.aethna.b(Log.getStackTraceString(e11));
                    str2 = "";
                } catch (Exception unused) {
                    z12 = true;
                }
            }
            if (TextUtils.isEmpty(str3)) {
                str3 = str2;
            }
            z12 = TextUtils.equals(str3, com.transsion.athena.taaneh.athena.d(context));
            f1752j = z12 ^ true ? 1 : 0;
            if (f1752j == 0 && f1758p == 0 && ehanat.K) {
                f1758p = new Random().nextInt(PermissionScopeBridge.ERROR_CODE_SCOPE_NAME_IS_EMPTY) + 300;
            }
        }
        K(9999);
        K(i11);
        ehatna.a(context, i11, f1758p);
        int i12 = com.transsion.athena.taaneh.anehat.f52104e;
        try {
            int i13 = MMKV.f1504j;
            z13 = true;
        } catch (ClassNotFoundException unused2) {
        }
        f1760r = z13;
    }

    public static boolean R() {
        if (Build.VERSION.SDK_INT >= 29) {
            if (!ehanat.J || !B()) {
                return false;
            }
            return true;
        } else if (!ehanat.F || !y()) {
            return false;
        } else {
            return true;
        }
    }

    public static boolean S() {
        if (f1749g == 3) {
            return true;
        }
        return false;
    }

    public static boolean T() {
        if (Build.VERSION.SDK_INT >= 29) {
            if (!ehanat.G || !B()) {
                return false;
            }
            return true;
        } else if (!ehanat.C || !y()) {
            return false;
        } else {
            return true;
        }
    }

    public static boolean U() {
        if (Build.VERSION.SDK_INT >= 29) {
            if (!ehanat.H || !B()) {
                return false;
            }
            return true;
        } else if (!ehanat.D || !y()) {
            return false;
        } else {
            return true;
        }
    }

    public static boolean V() {
        if (!f1759q || !f1760r) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0090 A[SYNTHETIC, Splitter:B:26:0x0090] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00b9  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00ec A[Catch:{ Exception -> 0x010c }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void W() {
        /*
            com.transsion.ga.AthenaAnalytics r0 = f1750h
            r0.getClass()
            boolean r0 = F()
            if (r0 != 0) goto L_0x0012
            java.lang.String r0 = "Athena SDK isAthenaEnable = false"
            com.transsion.athena.taaneh.aethna.a((java.lang.String) r0)
            goto L_0x013a
        L_0x0012:
            com.transsion.athena.data.TrackData r0 = new com.transsion.athena.data.TrackData
            r0.<init>()
            boolean r1 = T()
            r2 = 1
            if (r1 == 0) goto L_0x0036
            android.content.Context r1 = f1755m
            r3 = 0
            java.lang.String r1 = com.transsion.athena.taaneh.athena.a((android.content.Context) r1, (int) r3)
            java.lang.String r3 = "iid"
            com.transsion.athena.data.TrackData r1 = r0.add((java.lang.String) r3, (java.lang.String) r1)
            android.content.Context r3 = f1755m
            java.lang.String r3 = com.transsion.athena.taaneh.athena.a((android.content.Context) r3, (int) r2)
            java.lang.String r4 = "iid2"
            r1.add((java.lang.String) r4, (java.lang.String) r3)
        L_0x0036:
            boolean r1 = U()
            java.lang.String r3 = "isd2"
            java.lang.String r4 = "isd"
            if (r1 == 0) goto L_0x0054
            android.content.Context r1 = f1755m
            java.lang.String r1 = com.transsion.athena.taaneh.athena.b((android.content.Context) r1, (int) r2)
            com.transsion.athena.data.TrackData r1 = r0.add((java.lang.String) r4, (java.lang.String) r1)
            android.content.Context r5 = f1755m
            r6 = 2
            java.lang.String r5 = com.transsion.athena.taaneh.athena.b((android.content.Context) r5, (int) r6)
            r1.add((java.lang.String) r3, (java.lang.String) r5)
        L_0x0054:
            boolean r1 = R()
            if (r1 == 0) goto L_0x0065
            android.content.Context r1 = f1755m
            java.lang.String r1 = com.transsion.athena.taaneh.athena.b((android.content.Context) r1)
            java.lang.String r5 = "aid"
            r0.add((java.lang.String) r5, (java.lang.String) r1)
        L_0x0065:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r5 = 0
            java.io.FileInputStream r6 = new java.io.FileInputStream     // Catch:{ Exception -> 0x009d, all -> 0x008d }
            java.io.File r7 = new java.io.File     // Catch:{ Exception -> 0x009d, all -> 0x008d }
            java.lang.String r8 = "proc/rid"
            r7.<init>(r8)     // Catch:{ Exception -> 0x009d, all -> 0x008d }
            r6.<init>(r7)     // Catch:{ Exception -> 0x009d, all -> 0x008d }
            byte[] r5 = new byte[r2]     // Catch:{ Exception -> 0x008b, all -> 0x0088 }
        L_0x0079:
            int r7 = r6.read(r5)     // Catch:{ Exception -> 0x008b, all -> 0x0088 }
            r8 = -1
            if (r7 == r8) goto L_0x00a0
            java.lang.String r7 = com.transsion.athena.config.data.model.anehat.c((byte[]) r5)     // Catch:{ Exception -> 0x008b, all -> 0x0088 }
            r1.append(r7)     // Catch:{ Exception -> 0x008b, all -> 0x0088 }
            goto L_0x0079
        L_0x0088:
            r0 = move-exception
            r5 = r6
            goto L_0x008e
        L_0x008b:
            r5 = r6
            goto L_0x009d
        L_0x008d:
            r0 = move-exception
        L_0x008e:
            if (r5 == 0) goto L_0x009c
            r5.close()     // Catch:{ Exception -> 0x0094 }
            goto L_0x009c
        L_0x0094:
            r1 = move-exception
            java.lang.String r1 = r1.getMessage()
            com.transsion.athena.taaneh.aethna.b(r1)
        L_0x009c:
            throw r0
        L_0x009d:
            if (r5 == 0) goto L_0x00ac
            r6 = r5
        L_0x00a0:
            r6.close()     // Catch:{ Exception -> 0x00a4 }
            goto L_0x00ac
        L_0x00a4:
            r5 = move-exception
            java.lang.String r5 = r5.getMessage()
            com.transsion.athena.taaneh.aethna.b(r5)
        L_0x00ac:
            java.lang.String r1 = r1.toString()
            boolean r5 = android.text.TextUtils.isEmpty(r1)
            if (r5 == 0) goto L_0x00b9
            java.lang.String r1 = ""
            goto L_0x00bd
        L_0x00b9:
            java.lang.String r1 = com.transsion.core.utils.c.a(r1)
        L_0x00bd:
            java.lang.String r5 = "chip"
            com.transsion.athena.data.TrackData r1 = r0.add((java.lang.String) r5, (java.lang.String) r1)
            java.lang.String r5 = com.transsion.athena.taaneh.athena.c()
            java.lang.String r6 = "sn"
            r1.add((java.lang.String) r6, (java.lang.String) r5)
            android.content.Context r1 = f1755m     // Catch:{ Exception -> 0x010c }
            java.lang.String r5 = "telephony_subscription_service"
            java.lang.Object r1 = r1.getSystemService(r5)     // Catch:{ Exception -> 0x010c }
            android.telephony.SubscriptionManager r1 = (android.telephony.SubscriptionManager) r1     // Catch:{ Exception -> 0x010c }
            java.util.List r1 = r1.getActiveSubscriptionInfoList()     // Catch:{ Exception -> 0x010c }
            if (r1 == 0) goto L_0x012f
            int r5 = r1.size()     // Catch:{ Exception -> 0x010c }
            if (r5 <= 0) goto L_0x012f
            java.util.Iterator r1 = r1.iterator()     // Catch:{ Exception -> 0x010c }
        L_0x00e6:
            boolean r5 = r1.hasNext()     // Catch:{ Exception -> 0x010c }
            if (r5 == 0) goto L_0x012f
            java.lang.Object r5 = r1.next()     // Catch:{ Exception -> 0x010c }
            android.telephony.SubscriptionInfo r5 = (android.telephony.SubscriptionInfo) r5     // Catch:{ Exception -> 0x010c }
            int r6 = r5.getSimSlotIndex()     // Catch:{ Exception -> 0x010c }
            if (r6 != 0) goto L_0x010e
            boolean r6 = U()     // Catch:{ Exception -> 0x010c }
            if (r6 == 0) goto L_0x010e
            android.content.Context r6 = f1755m     // Catch:{ Exception -> 0x010c }
            int r5 = r5.getSubscriptionId()     // Catch:{ Exception -> 0x010c }
            java.lang.String r5 = com.transsion.athena.taaneh.athena.b((android.content.Context) r6, (int) r5)     // Catch:{ Exception -> 0x010c }
            r0.add((java.lang.String) r4, (java.lang.String) r5)     // Catch:{ Exception -> 0x010c }
            goto L_0x00e6
        L_0x010c:
            r1 = move-exception
            goto L_0x0128
        L_0x010e:
            int r6 = r5.getSimSlotIndex()     // Catch:{ Exception -> 0x010c }
            if (r6 != r2) goto L_0x00e6
            boolean r6 = U()     // Catch:{ Exception -> 0x010c }
            if (r6 == 0) goto L_0x00e6
            android.content.Context r6 = f1755m     // Catch:{ Exception -> 0x010c }
            int r5 = r5.getSubscriptionId()     // Catch:{ Exception -> 0x010c }
            java.lang.String r5 = com.transsion.athena.taaneh.athena.b((android.content.Context) r6, (int) r5)     // Catch:{ Exception -> 0x010c }
            r0.add((java.lang.String) r3, (java.lang.String) r5)     // Catch:{ Exception -> 0x010c }
            goto L_0x00e6
        L_0x0128:
            java.lang.String r1 = r1.getMessage()
            com.transsion.athena.taaneh.aethna.b(r1)
        L_0x012f:
            r1 = 9999(0x270f, float:1.4012E-41)
            com.transsion.ga.AthenaAnalytics r2 = K(r1)
            java.lang.String r3 = "device"
            r2.g0(r3, r0, r1)
        L_0x013a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ga.AthenaAnalytics.W():void");
    }

    static void X() {
        if (f1752j == 0 && f1750h != null && f1750h.C() != null) {
            Message obtain = Message.obtain();
            obtain.what = 600;
            f1750h.C().a(obtain, 100);
        }
    }

    public static void Y(int i11) {
        if (f1755m != null) {
            int i12 = com.transsion.athena.taaneh.anehat.f52104e;
            Class<ReferrerTask> cls = ReferrerTask.class;
            try {
                Constructor<ReferrerTask> constructor = cls.getConstructor(new Class[]{Context.class, Integer.TYPE});
                Object[] objArr = {f1755m, Integer.valueOf(i11)};
                K(i11).C().a((Runnable) constructor.newInstance(objArr), 3000);
            } catch (Exception e11) {
                ObjectLogUtils objectLogUtils = com.transsion.athena.taaneh.aethna.f52099a;
                com.transsion.athena.taaneh.aethna.b(Log.getStackTraceString(e11));
            }
        } else {
            throw new RuntimeException("init Athena SDK first!");
        }
    }

    public static void Z(short s11, String str) {
        ehanat.a(s11, str);
    }

    public static void a0(int i11, String str) {
        if (i11 < 1000 || i11 > 9999) {
            com.transsion.athena.taaneh.aethna.b("appId %d is illegal", Integer.valueOf(i11));
        } else if (TextUtils.isEmpty(str)) {
            com.transsion.athena.taaneh.aethna.b("sdkVersion can not be null or empty");
        } else {
            ehanat.a(i11, str);
        }
    }

    public static void b0(boolean z10) {
        ehanat.c(z10);
        if (f1752j != 0) {
            return;
        }
        if (f1750h == null) {
            com.transsion.athena.taaneh.aethna.a("Init method not called.");
            return;
        }
        com.transsion.athena.enatha.athena C = f1750h.C();
        if (C != null) {
            C.a((Runnable) new athena(z10));
        }
    }

    public static void c0(int i11) {
        com.transsion.athena.enatha.athena C;
        if (f1752j == 0 && (C = f1750h.C()) != null) {
            C.a(i11);
        }
    }

    public static void d0(boolean z10) {
        ehanat.f(z10);
    }

    public static void e0(int i11) {
        f1749g = i11;
    }

    public static void f0() {
        if (f1750h != null) {
            AthenaAnalytics athenaAnalytics = f1750h;
            athenaAnalytics.getClass();
            if ((f1749g == 3 || F()) && f1752j == 0 && athenaAnalytics.C() != null) {
                athenaAnalytics.C().e();
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String i(String str) {
        return str;
    }

    private static void l(long j11, boolean z10) {
        if (f1755m != null) {
            if (f1753k == 0 || z10) {
                f1753k = j11;
            }
            athena athena2 = f1757o;
            if (athena2 == null) {
                athena athena3 = new athena();
                f1757o = athena3;
                athena3.d(f1753k);
                ((Application) f1755m).registerActivityLifecycleCallbacks(f1757o);
                return;
            }
            athena2.d(f1753k);
        }
    }

    private static void m(Handler handler) {
        handler.postDelayed(new c(), 6000);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void n(com.transsion.athena.enatha.athena athena2) {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            intentFilter.addAction("android.location.PROVIDERS_CHANGED");
            if (Build.VERSION.SDK_INT >= 33) {
                Intent unused = f1755m.registerReceiver(new h(), intentFilter, (String) null, athena2.b(), 4);
            } else {
                f1755m.registerReceiver(new h(), intentFilter, (String) null, athena2.b());
            }
        } catch (Exception e11) {
            com.transsion.athena.taaneh.aethna.b(Log.getStackTraceString(e11));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(String str, TrackData trackData, long j11) {
        try {
            this.f1763c.a(str, trackData, j11);
            Locale locale = Locale.getDefault();
            com.transsion.athena.taaneh.aethna.a(String.format(locale, "TrackByAidl tid : %d, eventName : %s", new Object[]{Long.valueOf(j11), str}));
        } catch (RemoteException e11) {
            com.transsion.athena.taaneh.aethna.b("TrackByAidl " + e11.getMessage());
        }
    }

    static boolean r(Class cls) {
        List list;
        if (cls == null || (list = f1756n) == null || !list.contains(Integer.valueOf(cls.hashCode()))) {
            return false;
        }
        return true;
    }

    public static void s(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            ehanat.d(str, obj);
        }
    }

    private static void u(com.transsion.athena.enatha.athena athena2) {
        athena2.a((Runnable) new f());
    }

    private void v(String str, TrackData trackData, long j11) {
        if (f1752j == 0 || f1749g == 2) {
            C().a(str, trackData, j11);
        } else if (f1755m != null) {
            String str2 = ehanat.f51917h;
            try {
                if (!TextUtils.isEmpty("")) {
                    trackData.a().put("scode", "");
                }
                if (this.f1762b == null) {
                    this.f1762b = Executors.newSingleThreadExecutor();
                }
                A(str, trackData, j11);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    private static void w(com.transsion.athena.enatha.athena athena2) {
        athena2.a((Runnable) new d(athena2));
    }

    private static void x(String str, TrackData trackData, long j11) {
        try {
            if (trackData.c() > 524288) {
                com.transsion.athena.taaneh.aethna.b("TrackData size is too large, ignored !!");
                return;
            }
            MMKV J = MMKV.J("AthenaKV", 2);
            J.u(Process.myPid() + "_" + j11 + "_" + str + "_" + System.currentTimeMillis(), new TrackDataWrapper(str, trackData, j11));
            Locale locale = Locale.getDefault();
            com.transsion.athena.taaneh.aethna.a(String.format(locale, "SaveToMMKV tid : %d, eventName : %s", new Object[]{Long.valueOf(j11), str}));
        } catch (Exception e11) {
            com.transsion.athena.taaneh.aethna.b(Log.getStackTraceString(e11));
        }
    }

    private static boolean y() {
        if (f1755m.checkCallingOrSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
            return true;
        }
        return false;
    }

    private static void z(com.transsion.athena.enatha.athena athena2) {
        athena2.a((Runnable) new e(), 6000);
    }

    public void g0(String str, TrackData trackData, int i11) {
        h0(str, trackData, (long) i11);
    }

    public void h0(String str, TrackData trackData, long j11) {
        int i11 = com.transsion.athena.taaneh.anehat.f52104e;
        int length = String.valueOf(j11).length();
        if ((length != 8 && length != 12 && length != 4) || TextUtils.isEmpty(str)) {
            com.transsion.athena.taaneh.aethna.a("The parameter tid : " + j11 + " or event name : " + str + " is illegal.");
        } else if (!com.transsion.athena.data.athena.a(j11)) {
            com.transsion.athena.taaneh.aethna.a("The tid " + j11 + " is not belong the app");
        } else if (trackData != null) {
            try {
                v(str, trackData, j11);
            } catch (Exception e11) {
                com.transsion.athena.taaneh.aethna.b(Log.getStackTraceString(e11));
            }
        } else {
            v(str, new TrackData(), j11);
        }
    }

    /* access modifiers changed from: package-private */
    public void k(int i11, long j11) {
        if (F() && f1752j == 0 && C() != null) {
            Message message = new Message();
            message.what = i11;
            C().a(message, j11);
        }
    }
}
