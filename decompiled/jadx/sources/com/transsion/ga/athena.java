package com.transsion.ga;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Window;
import android.view.WindowManager;
import com.transsion.athena.config.data.model.ehanat;
import java.util.LinkedList;

/* compiled from: source */
public class athena implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    private final Handler f53316a = new Handler(Looper.getMainLooper());

    /* renamed from: b  reason: collision with root package name */
    private int f53317b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public boolean f53318c = true;

    /* renamed from: d  reason: collision with root package name */
    private Runnable f53319d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public long f53320e = 0;

    /* renamed from: f  reason: collision with root package name */
    private int f53321f = 0;

    /* renamed from: g  reason: collision with root package name */
    private String f53322g = null;

    /* renamed from: h  reason: collision with root package name */
    private long f53323h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public int f53324i = 0;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public final LinkedList f53325j = new LinkedList();

    /* renamed from: k  reason: collision with root package name */
    private long f53326k;

    /* compiled from: source */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        int f53327a;

        /* renamed from: b  reason: collision with root package name */
        String f53328b;

        /* renamed from: c  reason: collision with root package name */
        long f53329c;

        a(int i11, String str, long j11) {
            this.f53327a = i11;
            this.f53328b = str;
            this.f53329c = j11;
        }
    }

    /* renamed from: com.transsion.ga.athena$athena  reason: collision with other inner class name */
    /* compiled from: source */
    class C0676athena implements Runnable {
        C0676athena() {
        }

        public void run() {
            try {
                int unused = athena.this.f53324i = 0;
                athena.this.f53325j.clear();
                boolean unused2 = athena.this.f53318c = true;
                long unused3 = athena.this.f53320e = 0;
                ehanat.d("");
            } catch (Exception unused4) {
            }
        }
    }

    private boolean e(Activity activity) {
        Window window;
        if (activity == null || AthenaAnalytics.r(activity.getClass()) || (window = activity.getWindow()) == null) {
            return false;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes.width == 1 && attributes.height == 1) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public void d(long j11) {
        this.f53326k = j11;
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        com.transsion.athena.taaneh.athena.b(activity);
    }

    public void onActivityDestroyed(Activity activity) {
        com.transsion.athena.taaneh.athena.a();
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:14|15) */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        r1 = java.lang.String.valueOf(java.lang.System.currentTimeMillis());
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:14:0x0047 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onActivityStarted(android.app.Activity r8) {
        /*
            r7 = this;
            boolean r0 = r7.e(r8)
            if (r0 == 0) goto L_0x00fe
            java.lang.Class r0 = r8.getClass()     // Catch:{ Exception -> 0x0029 }
            java.lang.String r0 = r0.getSimpleName()     // Catch:{ Exception -> 0x0029 }
            boolean r1 = com.transsion.athena.config.data.model.ehanat.s()     // Catch:{ Exception -> 0x0029 }
            r2 = 1
            if (r1 == 0) goto L_0x002c
            int r1 = r7.f53324i     // Catch:{ Exception -> 0x0029 }
            int r1 = r1 + r2
            r7.f53324i = r1     // Catch:{ Exception -> 0x0029 }
            java.util.LinkedList r3 = r7.f53325j     // Catch:{ Exception -> 0x0029 }
            com.transsion.ga.athena$a r4 = new com.transsion.ga.athena$a     // Catch:{ Exception -> 0x0029 }
            long r5 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Exception -> 0x0029 }
            r4.<init>(r1, r0, r5)     // Catch:{ Exception -> 0x0029 }
            r3.addLast(r4)     // Catch:{ Exception -> 0x0029 }
            goto L_0x002c
        L_0x0029:
            r8 = move-exception
            goto L_0x00f7
        L_0x002c:
            int r1 = r7.f53317b     // Catch:{ Exception -> 0x0029 }
            int r1 = r1 + r2
            r7.f53317b = r1     // Catch:{ Exception -> 0x0029 }
            r3 = 0
            if (r1 > r2) goto L_0x00e8
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Exception -> 0x0029 }
            r7.f53323h = r4     // Catch:{ Exception -> 0x0029 }
            boolean r1 = r7.f53318c     // Catch:{ Exception -> 0x0029 }
            if (r1 == 0) goto L_0x00e8
            java.util.UUID r1 = java.util.UUID.randomUUID()     // Catch:{ Exception -> 0x0047 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x0047 }
            goto L_0x004f
        L_0x0047:
            long r4 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0029 }
            java.lang.String r1 = java.lang.String.valueOf(r4)     // Catch:{ Exception -> 0x0029 }
        L_0x004f:
            com.transsion.athena.config.data.model.ehanat.d((java.lang.String) r1)     // Catch:{ Exception -> 0x0029 }
            long r4 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0029 }
            r7.f53320e = r4     // Catch:{ Exception -> 0x0029 }
            android.net.Uri r1 = r8.getReferrer()     // Catch:{ Exception -> 0x0065 }
            if (r1 == 0) goto L_0x0067
            java.lang.String r1 = r1.getAuthority()     // Catch:{ Exception -> 0x0065 }
            r7.f53322g = r1     // Catch:{ Exception -> 0x0065 }
            goto L_0x0067
        L_0x0065:
            r8 = move-exception
            goto L_0x00a8
        L_0x0067:
            android.content.Intent r1 = r8.getIntent()     // Catch:{ Exception -> 0x0065 }
            java.lang.String r4 = r7.f53322g     // Catch:{ Exception -> 0x0065 }
            int r5 = com.transsion.athena.taaneh.anehat.f52104e     // Catch:{ Exception -> 0x0065 }
            if (r1 != 0) goto L_0x0072
            goto L_0x0096
        L_0x0072:
            java.util.Set r5 = r1.getCategories()     // Catch:{ Exception -> 0x0065 }
            java.lang.String r1 = r1.getAction()     // Catch:{ Exception -> 0x0065 }
            java.lang.String r6 = "android.intent.action.MAIN"
            boolean r1 = r6.equals(r1)     // Catch:{ Exception -> 0x0065 }
            if (r1 == 0) goto L_0x008d
            if (r5 == 0) goto L_0x008d
            java.lang.String r1 = "android.intent.category.LAUNCHER"
            boolean r1 = r5.contains(r1)     // Catch:{ Exception -> 0x0065 }
            if (r1 == 0) goto L_0x008d
            goto L_0x0096
        L_0x008d:
            boolean r1 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x0065 }
            if (r1 == 0) goto L_0x0095
            r2 = r3
            goto L_0x0096
        L_0x0095:
            r2 = 2
        L_0x0096:
            r7.f53321f = r2     // Catch:{ Exception -> 0x0065 }
            java.lang.String r1 = r7.f53322g     // Catch:{ Exception -> 0x0065 }
            java.lang.String r8 = r8.getPackageName()     // Catch:{ Exception -> 0x0065 }
            boolean r8 = android.text.TextUtils.equals(r1, r8)     // Catch:{ Exception -> 0x0065 }
            if (r8 == 0) goto L_0x00af
            r8 = 3
            r7.f53321f = r8     // Catch:{ Exception -> 0x0065 }
            goto L_0x00af
        L_0x00a8:
            java.lang.String r8 = android.util.Log.getStackTraceString(r8)     // Catch:{ Exception -> 0x0029 }
            com.transsion.athena.taaneh.aethna.b(r8)     // Catch:{ Exception -> 0x0029 }
        L_0x00af:
            java.util.concurrent.CopyOnWriteArrayList r8 = com.transsion.athena.data.athena.a()     // Catch:{ Exception -> 0x0029 }
            java.util.Iterator r8 = r8.iterator()     // Catch:{ Exception -> 0x0029 }
        L_0x00b7:
            boolean r1 = r8.hasNext()     // Catch:{ Exception -> 0x0029 }
            if (r1 == 0) goto L_0x00e8
            java.lang.Object r1 = r8.next()     // Catch:{ Exception -> 0x0029 }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ Exception -> 0x0029 }
            int r2 = r1.intValue()     // Catch:{ Exception -> 0x0029 }
            r4 = 9999(0x270f, float:1.4012E-41)
            if (r2 == r4) goto L_0x00b7
            com.transsion.athena.data.TrackData r2 = new com.transsion.athena.data.TrackData     // Catch:{ Exception -> 0x0029 }
            r2.<init>()     // Catch:{ Exception -> 0x0029 }
            java.lang.String r4 = "purl"
            com.transsion.athena.data.TrackData r2 = r2.add((java.lang.String) r4, (java.lang.String) r0)     // Catch:{ Exception -> 0x0029 }
            int r4 = r1.intValue()     // Catch:{ Exception -> 0x0029 }
            com.transsion.ga.AthenaAnalytics r4 = com.transsion.ga.AthenaAnalytics.K(r4)     // Catch:{ Exception -> 0x0029 }
            java.lang.String r5 = "page_enter"
            int r1 = r1.intValue()     // Catch:{ Exception -> 0x0029 }
            r4.g0(r5, r2, r1)     // Catch:{ Exception -> 0x0029 }
            goto L_0x00b7
        L_0x00e8:
            r7.f53318c = r3     // Catch:{ Exception -> 0x0029 }
            java.lang.Runnable r8 = r7.f53319d     // Catch:{ Exception -> 0x0029 }
            if (r8 == 0) goto L_0x00fe
            android.os.Handler r0 = r7.f53316a     // Catch:{ Exception -> 0x0029 }
            r0.removeCallbacks(r8)     // Catch:{ Exception -> 0x0029 }
            r8 = 0
            r7.f53319d = r8     // Catch:{ Exception -> 0x0029 }
            goto L_0x00fe
        L_0x00f7:
            java.lang.String r8 = android.util.Log.getStackTraceString(r8)
            com.transsion.athena.taaneh.aethna.b(r8)
        L_0x00fe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ga.athena.onActivityStarted(android.app.Activity):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x003e, code lost:
        r7 = android.os.SystemClock.elapsedRealtime() - r6.f53329c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
        r1 = new com.transsion.athena.data.TrackData().add("s_id", com.transsion.athena.config.data.model.ehanat.m()).add("url", r6.f53328b).add("no", r6.f53327a);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0066, code lost:
        if (r7 <= 0) goto L_0x0069;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0069, code lost:
        r7 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006a, code lost:
        r1 = r1.add("t", r7).add("ext", "");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0076, code lost:
        if (r12.getIntent() == null) goto L_0x008b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0078, code lost:
        r12 = r12.getIntent().getBundleExtra("athena");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0082, code lost:
        if (r12 == null) goto L_0x008b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0084, code lost:
        r1.add("ext", r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        com.transsion.ga.AthenaAnalytics.L(r11.f53326k).h0("page_view", r1, r11.f53326k);
        r11.f53325j.remove(r6);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onActivityStopped(android.app.Activity r12) {
        /*
            r11 = this;
            java.lang.String r0 = "ext"
            boolean r1 = r11.e(r12)
            if (r1 == 0) goto L_0x013b
            boolean r1 = com.transsion.athena.config.data.model.ehanat.s()     // Catch:{ Exception -> 0x0088 }
            java.lang.String r2 = ""
            java.lang.String r3 = "t"
            java.lang.String r4 = "s_id"
            if (r1 == 0) goto L_0x009d
            java.util.LinkedList r1 = r11.f53325j     // Catch:{ Exception -> 0x0088 }
            int r1 = r1.size()     // Catch:{ Exception -> 0x0088 }
            if (r1 <= 0) goto L_0x009d
            java.lang.Class r1 = r12.getClass()     // Catch:{ Exception -> 0x0088 }
            java.lang.String r1 = r1.getSimpleName()     // Catch:{ Exception -> 0x0088 }
            java.util.LinkedList r5 = r11.f53325j     // Catch:{ Exception -> 0x0088 }
            java.util.Iterator r5 = r5.iterator()     // Catch:{ Exception -> 0x0088 }
        L_0x002a:
            boolean r6 = r5.hasNext()     // Catch:{ Exception -> 0x0088 }
            if (r6 == 0) goto L_0x009d
            java.lang.Object r6 = r5.next()     // Catch:{ Exception -> 0x0088 }
            com.transsion.ga.athena$a r6 = (com.transsion.ga.athena.a) r6     // Catch:{ Exception -> 0x0088 }
            java.lang.String r7 = r6.f53328b     // Catch:{ Exception -> 0x0088 }
            boolean r7 = r1.equals(r7)     // Catch:{ Exception -> 0x0088 }
            if (r7 == 0) goto L_0x002a
            long r7 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Exception -> 0x0088 }
            long r9 = r6.f53329c     // Catch:{ Exception -> 0x0088 }
            long r7 = r7 - r9
            com.transsion.athena.data.TrackData r1 = new com.transsion.athena.data.TrackData     // Catch:{ Exception -> 0x0088 }
            r1.<init>()     // Catch:{ Exception -> 0x0088 }
            java.lang.String r5 = com.transsion.athena.config.data.model.ehanat.m()     // Catch:{ Exception -> 0x0088 }
            com.transsion.athena.data.TrackData r1 = r1.add((java.lang.String) r4, (java.lang.String) r5)     // Catch:{ Exception -> 0x0088 }
            java.lang.String r5 = "url"
            java.lang.String r9 = r6.f53328b     // Catch:{ Exception -> 0x0088 }
            com.transsion.athena.data.TrackData r1 = r1.add((java.lang.String) r5, (java.lang.String) r9)     // Catch:{ Exception -> 0x0088 }
            java.lang.String r5 = "no"
            int r9 = r6.f53327a     // Catch:{ Exception -> 0x0088 }
            com.transsion.athena.data.TrackData r1 = r1.add((java.lang.String) r5, (int) r9)     // Catch:{ Exception -> 0x0088 }
            r9 = 0
            int r5 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r5 <= 0) goto L_0x0069
            goto L_0x006a
        L_0x0069:
            r7 = r9
        L_0x006a:
            com.transsion.athena.data.TrackData r1 = r1.add((java.lang.String) r3, (long) r7)     // Catch:{ Exception -> 0x0088 }
            com.transsion.athena.data.TrackData r1 = r1.add((java.lang.String) r0, (java.lang.String) r2)     // Catch:{ Exception -> 0x0088 }
            android.content.Intent r5 = r12.getIntent()     // Catch:{ Exception -> 0x0088 }
            if (r5 == 0) goto L_0x008b
            android.content.Intent r12 = r12.getIntent()     // Catch:{ Exception -> 0x0088 }
            java.lang.String r5 = "athena"
            android.os.Bundle r12 = r12.getBundleExtra(r5)     // Catch:{ Exception -> 0x0088 }
            if (r12 == 0) goto L_0x008b
            r1.add((java.lang.String) r0, (android.os.Bundle) r12)     // Catch:{ Exception -> 0x0088 }
            goto L_0x008b
        L_0x0088:
            r12 = move-exception
            goto L_0x0134
        L_0x008b:
            long r7 = r11.f53326k     // Catch:{ Exception -> 0x0088 }
            com.transsion.ga.AthenaAnalytics r12 = com.transsion.ga.AthenaAnalytics.L(r7)     // Catch:{ Exception -> 0x0088 }
            java.lang.String r0 = "page_view"
            long r7 = r11.f53326k     // Catch:{ Exception -> 0x0088 }
            r12.h0(r0, r1, r7)     // Catch:{ Exception -> 0x0088 }
            java.util.LinkedList r12 = r11.f53325j     // Catch:{ Exception -> 0x0088 }
            r12.remove(r6)     // Catch:{ Exception -> 0x0088 }
        L_0x009d:
            int r12 = r11.f53317b     // Catch:{ Exception -> 0x0088 }
            int r12 = r12 + -1
            r11.f53317b = r12     // Catch:{ Exception -> 0x0088 }
            if (r12 != 0) goto L_0x013b
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Exception -> 0x0088 }
            long r5 = r11.f53323h     // Catch:{ Exception -> 0x0088 }
            long r0 = r0 - r5
            r5 = 1000(0x3e8, double:4.94E-321)
            int r12 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r12 <= 0) goto L_0x0117
            r5 = 86400000(0x5265c00, double:4.2687272E-316)
            int r12 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r12 >= 0) goto L_0x0117
            java.util.concurrent.CopyOnWriteArrayList r12 = com.transsion.athena.data.athena.a()     // Catch:{ Exception -> 0x0088 }
            java.util.Iterator r12 = r12.iterator()     // Catch:{ Exception -> 0x0088 }
        L_0x00c1:
            boolean r5 = r12.hasNext()     // Catch:{ Exception -> 0x0088 }
            if (r5 == 0) goto L_0x0117
            java.lang.Object r5 = r12.next()     // Catch:{ Exception -> 0x0088 }
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch:{ Exception -> 0x0088 }
            int r6 = r5.intValue()     // Catch:{ Exception -> 0x0088 }
            r7 = 9999(0x270f, float:1.4012E-41)
            if (r6 == r7) goto L_0x00c1
            com.transsion.athena.data.TrackData r6 = new com.transsion.athena.data.TrackData     // Catch:{ Exception -> 0x0088 }
            r6.<init>()     // Catch:{ Exception -> 0x0088 }
            java.lang.String r7 = com.transsion.athena.config.data.model.ehanat.m()     // Catch:{ Exception -> 0x0088 }
            com.transsion.athena.data.TrackData r6 = r6.add((java.lang.String) r4, (java.lang.String) r7)     // Catch:{ Exception -> 0x0088 }
            java.lang.String r7 = "s_t"
            int r8 = r11.f53321f     // Catch:{ Exception -> 0x0088 }
            com.transsion.athena.data.TrackData r6 = r6.add((java.lang.String) r7, (int) r8)     // Catch:{ Exception -> 0x0088 }
            java.lang.String r7 = "pkg"
            int r8 = r11.f53321f     // Catch:{ Exception -> 0x0088 }
            r9 = 2
            if (r8 != r9) goto L_0x00f4
            java.lang.String r8 = r11.f53322g     // Catch:{ Exception -> 0x0088 }
            goto L_0x00f5
        L_0x00f4:
            r8 = r2
        L_0x00f5:
            com.transsion.athena.data.TrackData r6 = r6.add((java.lang.String) r7, (java.lang.String) r8)     // Catch:{ Exception -> 0x0088 }
            java.lang.String r7 = "s_s"
            long r8 = r11.f53320e     // Catch:{ Exception -> 0x0088 }
            com.transsion.athena.data.TrackData r6 = r6.add((java.lang.String) r7, (long) r8)     // Catch:{ Exception -> 0x0088 }
            com.transsion.athena.data.TrackData r6 = r6.add((java.lang.String) r3, (long) r0)     // Catch:{ Exception -> 0x0088 }
            int r7 = r5.intValue()     // Catch:{ Exception -> 0x0088 }
            com.transsion.ga.AthenaAnalytics r7 = com.transsion.ga.AthenaAnalytics.K(r7)     // Catch:{ Exception -> 0x0088 }
            java.lang.String r8 = "app_active"
            int r5 = r5.intValue()     // Catch:{ Exception -> 0x0088 }
            r7.g0(r8, r6, r5)     // Catch:{ Exception -> 0x0088 }
            goto L_0x00c1
        L_0x0117:
            java.lang.Runnable r12 = r11.f53319d     // Catch:{ Exception -> 0x0088 }
            if (r12 == 0) goto L_0x0120
            android.os.Handler r0 = r11.f53316a     // Catch:{ Exception -> 0x0088 }
            r0.removeCallbacks(r12)     // Catch:{ Exception -> 0x0088 }
        L_0x0120:
            android.os.Handler r12 = r11.f53316a     // Catch:{ Exception -> 0x0088 }
            com.transsion.ga.athena$athena r0 = new com.transsion.ga.athena$athena     // Catch:{ Exception -> 0x0088 }
            r0.<init>()     // Catch:{ Exception -> 0x0088 }
            r11.f53319d = r0     // Catch:{ Exception -> 0x0088 }
            long r1 = com.transsion.athena.config.data.model.ehanat.n()     // Catch:{ Exception -> 0x0088 }
            r12.postDelayed(r0, r1)     // Catch:{ Exception -> 0x0088 }
            com.transsion.ga.AthenaAnalytics.X()     // Catch:{ Exception -> 0x0088 }
            goto L_0x013b
        L_0x0134:
            java.lang.String r12 = android.util.Log.getStackTraceString(r12)
            com.transsion.athena.taaneh.aethna.b(r12)
        L_0x013b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ga.athena.onActivityStopped(android.app.Activity):void");
    }

    public void onActivityPaused(Activity activity) {
    }

    public void onActivityResumed(Activity activity) {
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
