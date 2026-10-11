package com.transsion.athena.enatha;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseArray;
import androidx.core.app.NotificationCompat;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.cloud.tmc.offline.download.constants.OfflineConstantsKt;
import com.tencent.mmkv.MMKV;
import com.transsion.api.gateway.utils.SafeStringUtils;
import com.transsion.athena.config.data.model.TidConfigBean;
import com.transsion.athena.data.AppIdData;
import com.transsion.athena.data.Track;
import com.transsion.athena.data.TrackData;
import com.transsion.athena.data.TrackDataWrapper;
import com.transsion.athena.hatnea.atnhae;
import com.transsion.ga.AthenaAnalytics;
import com.transsion.ga.i;
import com.transsion.gslb.GslbSdk;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k4.a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: source */
public class enatha extends athena implements Handler.Callback {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: c  reason: collision with root package name */
    private static volatile enatha f52025c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f52026d = false;

    /* renamed from: e  reason: collision with root package name */
    private boolean f52027e = false;

    /* renamed from: f  reason: collision with root package name */
    private int f52028f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f52029g;

    /* renamed from: h  reason: collision with root package name */
    private int f52030h;

    /* renamed from: i  reason: collision with root package name */
    private ArrayList<Track> f52031i;

    /* renamed from: j  reason: collision with root package name */
    private long f52032j;

    /* renamed from: k  reason: collision with root package name */
    private final SparseArray<String> f52033k = new SparseArray<>();
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public String f52034l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f52035m;

    /* renamed from: n  reason: collision with root package name */
    private long f52036n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f52037o;

    /* renamed from: p  reason: collision with root package name */
    private long f52038p = 0;

    /* renamed from: q  reason: collision with root package name */
    private final com.transsion.athena.aethna.aethna f52039q = new athena();

    /* renamed from: r  reason: collision with root package name */
    private final Runnable f52040r = new anehat();

    /* renamed from: s  reason: collision with root package name */
    private long f52041s = 0;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public final Runnable f52042t = new ehatna();
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public final LocationListener f52043u = new hatnea();

    /* compiled from: source */
    class anehat implements Runnable {
        anehat() {
        }

        public void run() {
            if (!com.transsion.athena.config.data.model.ehanat.r()) {
                com.transsion.athena.taaneh.aethna.c("Athena SDK isAthenaEnable = false");
                return;
            }
            try {
                MMKV J = MMKV.J("AthenaKV", 2);
                String[] a11 = J.a();
                if (a11 != null && a11.length > 0) {
                    enatha.this.a(J);
                }
                enatha.this.f52023b.postDelayed(this, 300000);
            } catch (Exception e11) {
                com.transsion.athena.taaneh.aethna.b(Log.getStackTraceString(e11));
            }
        }
    }

    /* compiled from: source */
    class athena extends com.transsion.athena.aethna.aethna {
        athena() {
        }

        public void a(int i11, boolean z10) {
            if (i11 > 0) {
                try {
                    enatha.this.a(i11, z10);
                } catch (Exception e11) {
                    com.transsion.athena.taaneh.aethna.b("onConfigChanged exception : %s", e11.getMessage());
                }
            } else {
                enatha.a(enatha.this);
            }
        }
    }

    /* compiled from: source */
    class ehatna implements Runnable {
        ehatna() {
        }

        @SuppressLint({"MissingPermission"})
        public void run() {
            try {
                enatha.this.a((Location) null);
                LocationManager locationManager = (LocationManager) enatha.this.f52022a.getApplicationContext().getSystemService(RequestParameters.SUBRESOURCE_LOCATION);
                if (locationManager != null) {
                    locationManager.removeUpdates(enatha.this.f52043u);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: com.transsion.athena.enatha.enatha$enatha  reason: collision with other inner class name */
    /* compiled from: source */
    class C0664enatha implements com.transsion.athena.data.anateh.enatha<String> {
        C0664enatha(enatha enatha) {
        }

        public void a(Object obj) {
            Bundle bundle = new Bundle();
            bundle.putString("v", (String) obj);
            i.a().c(new com.transsion.ga.anateh("cleanupEvents_oom", bundle));
        }
    }

    private enatha(Context context) {
        super(context);
        HandlerThread handlerThread = new HandlerThread("Athena-Worker", 10);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper(), this);
        this.f52023b = handler;
        handler.sendEmptyMessage(303);
    }

    private void j() {
        boolean z10;
        this.f52036n = System.currentTimeMillis();
        this.f52035m = com.transsion.athena.taaneh.aatnhe.c(this.f52022a);
        com.transsion.athena.ehatna.aethna.b().d();
        com.transsion.athena.aethna.athena.c().h();
        com.transsion.athena.data.anateh.aethna.a(this.f52022a).a((com.transsion.athena.data.anateh.enatha<SparseArray<com.transsion.athena.config.data.model.athena>>) new a());
        AthenaAnalytics.I();
        int b11 = com.transsion.athena.data.athena.b();
        if (b11 != 0) {
            if (com.transsion.athena.aethna.athena.c().a(b11, "page_view", 1.0f) == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            com.transsion.athena.config.data.model.ehanat.e(z10);
        }
        if (!com.transsion.athena.taaneh.anehat.c(this.f52022a) || !g() || !com.transsion.athena.config.data.model.ehanat.r()) {
            com.transsion.athena.taaneh.aethna.c("%s", "Dcs unavailable because of not support or conf disable");
        } else {
            com.transsion.athena.taaneh.aethna.c("%s", "Dcs available");
            f();
        }
        GslbSdk.init(this.f52022a, com.transsion.athena.anehat.athena.f51871a, (GslbSdk.InitListener) new aethna());
        Handler handler = this.f52023b;
        handler.postDelayed(new anehat(handler), 7200000);
        if (AthenaAnalytics.V()) {
            this.f52023b.post(this.f52040r);
        }
        try {
            a a11 = a.a(this.f52022a);
            Iterator<Integer> it = com.transsion.athena.data.athena.a().iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                String str = "first_page_enter_" + next;
                if (a11.d(str)) {
                    this.f52033k.put(next.intValue(), a11.i(str));
                }
            }
            File filesDir = this.f52022a.getFilesDir();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(filesDir);
            String str2 = File.separator;
            sb2.append(str2);
            sb2.append(com.transsion.athena.config.data.model.ehanat.f51920k);
            File file = new File(sb2.toString());
            File file2 = new File(filesDir + str2 + com.transsion.athena.config.data.model.ehanat.f51921l);
            if (AthenaAnalytics.S()) {
                this.f52027e = true;
            } else if (file.exists()) {
                String[] list = file.list();
                if (list != null) {
                    if (list.length != 0) {
                        this.f52027e = true;
                    }
                }
                if (file.delete()) {
                    com.transsion.athena.taaneh.aethna.a("%s", "dataFile deleted");
                }
            }
            if (file2.exists()) {
                com.transsion.athena.taaneh.athena.a(this.f52022a, file2.getPath());
            }
        } catch (Exception e11) {
            com.transsion.athena.taaneh.aethna.a("%s", e11.getMessage());
            a("handleInit", (Throwable) e11);
        }
        Message obtainMessage = this.f52023b.obtainMessage(502);
        obtainMessage.arg1 = 1;
        this.f52023b.sendMessageDelayed(obtainMessage, 3000);
        if (!this.f52029g) {
            this.f52028f = com.transsion.athena.aethna.athena.c().g() * 1000;
        }
    }

    public void d() {
        Handler handler = this.f52023b;
        if (handler != null) {
            this.f52023b.sendMessageAtFrontOfQueue(handler.obtainMessage(504));
        }
    }

    public void e() {
        a(true, (long) this.f52028f);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean handleMessage(android.os.Message r14) {
        /*
            r13 = this;
            r0 = 0
            java.lang.String r1 = "first_init"
            java.lang.String r2 = "_eparam"
            r3 = 1
            r13.f52026d = r3
            int r4 = r14.what     // Catch:{ Exception -> 0x0048 }
            r5 = 298(0x12a, float:4.18E-43)
            r6 = 299(0x12b, float:4.19E-43)
            if (r4 == r5) goto L_0x0242
            if (r4 == r6) goto L_0x023e
            r5 = 302(0x12e, float:4.23E-43)
            r7 = 0
            if (r4 == r5) goto L_0x00e1
            r2 = 303(0x12f, float:4.25E-43)
            if (r4 == r2) goto L_0x00c1
            r2 = 308(0x134, float:4.32E-43)
            if (r4 == r2) goto L_0x009f
            r2 = 400(0x190, float:5.6E-43)
            if (r4 == r2) goto L_0x0094
            r2 = 600(0x258, float:8.41E-43)
            if (r4 == r2) goto L_0x0242
            switch(r4) {
                case 502: goto L_0x0088;
                case 503: goto L_0x004b;
                case 504: goto L_0x002d;
                default: goto L_0x002b;
            }
        L_0x002b:
            goto L_0x02af
        L_0x002d:
            android.content.Context r14 = r13.f52022a     // Catch:{ Exception -> 0x0040 }
            com.transsion.athena.data.anateh.aethna r14 = com.transsion.athena.data.anateh.aethna.a((android.content.Context) r14)     // Catch:{ Exception -> 0x0040 }
            if (r14 == 0) goto L_0x02af
            android.content.Context r14 = r13.f52022a     // Catch:{ Exception -> 0x0040 }
            com.transsion.athena.data.anateh.aethna r14 = com.transsion.athena.data.anateh.aethna.a((android.content.Context) r14)     // Catch:{ Exception -> 0x0040 }
            r14.b()     // Catch:{ Exception -> 0x0040 }
            goto L_0x02af
        L_0x0040:
            r14 = move-exception
            java.lang.String r1 = "disconnectDB"
            r13.a((java.lang.String) r1, (java.lang.Throwable) r14)     // Catch:{ Exception -> 0x0048 }
            goto L_0x02af
        L_0x0048:
            r14 = move-exception
            goto L_0x0297
        L_0x004b:
            com.transsion.athena.ehatna.aethna r1 = com.transsion.athena.ehatna.aethna.b()     // Catch:{ Exception -> 0x0048 }
            java.lang.Object r14 = r14.obj     // Catch:{ Exception -> 0x0048 }
            java.lang.Long r14 = (java.lang.Long) r14     // Catch:{ Exception -> 0x0048 }
            long r4 = r14.longValue()     // Catch:{ Exception -> 0x0048 }
            boolean r14 = r1.a((long) r4)     // Catch:{ Exception -> 0x0048 }
            if (r14 == 0) goto L_0x0080
            com.transsion.athena.ehatna.aethna r14 = com.transsion.athena.ehatna.aethna.b()     // Catch:{ Exception -> 0x0048 }
            java.lang.String r14 = r14.a()     // Catch:{ Exception -> 0x0048 }
            com.transsion.athena.ehatna.aethna r1 = com.transsion.athena.ehatna.aethna.b()     // Catch:{ Exception -> 0x0048 }
            long r1 = r1.c()     // Catch:{ Exception -> 0x0048 }
            int r4 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r4 <= 0) goto L_0x0080
            boolean r4 = android.text.TextUtils.isEmpty(r14)     // Catch:{ Exception -> 0x0048 }
            if (r4 != 0) goto L_0x0080
            android.content.Context r4 = r13.f52022a     // Catch:{ Exception -> 0x0048 }
            com.transsion.athena.data.anateh.aethna r4 = com.transsion.athena.data.anateh.aethna.a((android.content.Context) r4)     // Catch:{ Exception -> 0x0048 }
            r4.a((java.lang.String) r14, (long) r1)     // Catch:{ Exception -> 0x0048 }
        L_0x0080:
            int r14 = r13.f52028f     // Catch:{ Exception -> 0x0048 }
            long r1 = (long) r14     // Catch:{ Exception -> 0x0048 }
            r13.a((boolean) r0, (long) r1)     // Catch:{ Exception -> 0x0048 }
            goto L_0x02af
        L_0x0088:
            int r14 = r14.arg1     // Catch:{ Exception -> 0x0048 }
            if (r14 != r3) goto L_0x008e
            r14 = r3
            goto L_0x008f
        L_0x008e:
            r14 = r0
        L_0x008f:
            r13.a((boolean) r14)     // Catch:{ Exception -> 0x0048 }
            goto L_0x02af
        L_0x0094:
            int r1 = r14.arg1     // Catch:{ Exception -> 0x0048 }
            java.lang.Object r14 = r14.obj     // Catch:{ Exception -> 0x0048 }
            java.lang.String r14 = (java.lang.String) r14     // Catch:{ Exception -> 0x0048 }
            r13.a((int) r1, (java.lang.String) r14)     // Catch:{ Exception -> 0x0048 }
            goto L_0x02af
        L_0x009f:
            com.transsion.athena.aethna.athena r14 = com.transsion.athena.aethna.athena.c()     // Catch:{ Exception -> 0x00b9 }
            r14.j()     // Catch:{ Exception -> 0x00b9 }
            android.content.Context r14 = r13.f52022a     // Catch:{ Exception -> 0x00b9 }
            com.transsion.athena.data.anateh.aethna r14 = com.transsion.athena.data.anateh.aethna.a((android.content.Context) r14)     // Catch:{ Exception -> 0x00b9 }
            if (r14 == 0) goto L_0x02af
            android.content.Context r14 = r13.f52022a     // Catch:{ Exception -> 0x00b9 }
            com.transsion.athena.data.anateh.aethna r14 = com.transsion.athena.data.anateh.aethna.a((android.content.Context) r14)     // Catch:{ Exception -> 0x00b9 }
            r14.a()     // Catch:{ Exception -> 0x00b9 }
            goto L_0x02af
        L_0x00b9:
            r14 = move-exception
            java.lang.String r1 = "handleCleanupData"
            r13.a((java.lang.String) r1, (java.lang.Throwable) r14)     // Catch:{ Exception -> 0x0048 }
            goto L_0x02af
        L_0x00c1:
            com.transsion.core.log.ObjectLogUtils r14 = com.transsion.athena.taaneh.aethna.f52099a     // Catch:{ Exception -> 0x0048 }
            com.transsion.core.log.ObjectLogUtils$a r14 = r14.m()     // Catch:{ Exception -> 0x0048 }
            boolean r1 = com.transsion.athena.config.data.model.ehanat.q()     // Catch:{ Exception -> 0x0048 }
            r14.r(r1)     // Catch:{ Exception -> 0x0048 }
            java.lang.String r14 = "Athena init, SDK Version is [%s]"
            java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch:{ Exception -> 0x0048 }
            java.lang.String r2 = "3.1.1.4"
            r1[r0] = r2     // Catch:{ Exception -> 0x0048 }
            com.transsion.athena.taaneh.aethna.c(r14, r1)     // Catch:{ Exception -> 0x0048 }
            r13.j()     // Catch:{ Exception -> 0x0048 }
            r13.h()     // Catch:{ Exception -> 0x0048 }
            goto L_0x02af
        L_0x00e1:
            java.lang.Object r14 = r14.obj     // Catch:{ Exception -> 0x0048 }
            com.transsion.athena.data.Track r14 = (com.transsion.athena.data.Track) r14     // Catch:{ Exception -> 0x0048 }
            com.transsion.athena.data.TrackData r1 = r14.getTrackData()     // Catch:{ Exception -> 0x0048 }
            java.lang.String r4 = r14.getEventName()     // Catch:{ Exception -> 0x0109 }
            java.lang.String r5 = "page_enter"
            boolean r4 = r4.equals(r5)     // Catch:{ Exception -> 0x0109 }
            if (r4 == 0) goto L_0x0111
            android.app.Activity r4 = com.transsion.athena.taaneh.athena.d()     // Catch:{ Exception -> 0x0109 }
            if (r4 == 0) goto L_0x0111
            android.app.Activity r4 = com.transsion.athena.taaneh.athena.d()     // Catch:{ Exception -> 0x0109 }
            int r4 = com.transsion.athena.taaneh.athena.a((android.app.Activity) r4)     // Catch:{ Exception -> 0x0109 }
            java.lang.String r5 = "fromsite"
            r1.add((java.lang.String) r5, (int) r4)     // Catch:{ Exception -> 0x0109 }
            goto L_0x0111
        L_0x0109:
            r4 = move-exception
            java.lang.String r4 = android.util.Log.getStackTraceString(r4)     // Catch:{ Exception -> 0x0048 }
            com.transsion.athena.taaneh.aethna.b(r4)     // Catch:{ Exception -> 0x0048 }
        L_0x0111:
            org.json.JSONObject r4 = r1.a()     // Catch:{ JSONException -> 0x0131 }
            java.lang.String r5 = com.transsion.athena.config.data.model.ehanat.f51917h     // Catch:{ JSONException -> 0x0131 }
            boolean r5 = r4.has(r2)     // Catch:{ JSONException -> 0x0131 }
            if (r5 == 0) goto L_0x0137
            java.lang.Object r5 = r4.get(r2)     // Catch:{ JSONException -> 0x0131 }
            boolean r6 = r5 instanceof org.json.JSONArray     // Catch:{ JSONException -> 0x0131 }
            if (r6 == 0) goto L_0x0133
            int r6 = r4.length()     // Catch:{ JSONException -> 0x0131 }
            if (r6 <= r3) goto L_0x0133
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0131 }
            r5.<init>()     // Catch:{ JSONException -> 0x0131 }
            goto L_0x013c
        L_0x0131:
            r1 = move-exception
            goto L_0x0192
        L_0x0133:
            r4.remove(r2)     // Catch:{ JSONException -> 0x0131 }
            goto L_0x013c
        L_0x0137:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0131 }
            r5.<init>()     // Catch:{ JSONException -> 0x0131 }
        L_0x013c:
            boolean r6 = r5 instanceof org.json.JSONObject     // Catch:{ JSONException -> 0x0131 }
            if (r6 == 0) goto L_0x0164
            int r6 = r4.length()     // Catch:{ JSONException -> 0x0131 }
            if (r6 <= 0) goto L_0x0164
            org.json.JSONArray r6 = r4.names()     // Catch:{ JSONException -> 0x0131 }
            r9 = r0
        L_0x014b:
            int r10 = r6.length()     // Catch:{ JSONException -> 0x0131 }
            if (r9 >= r10) goto L_0x0164
            java.lang.String r10 = r6.getString(r9)     // Catch:{ JSONException -> 0x0131 }
            r11 = r5
            org.json.JSONObject r11 = (org.json.JSONObject) r11     // Catch:{ JSONException -> 0x0131 }
            java.lang.Object r12 = r4.get(r10)     // Catch:{ JSONException -> 0x0131 }
            r11.put(r10, r12)     // Catch:{ JSONException -> 0x0131 }
            r4.remove(r10)     // Catch:{ JSONException -> 0x0131 }
            int r9 = r9 + r3
            goto L_0x014b
        L_0x0164:
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0131 }
            java.lang.String r9 = r5.toString()     // Catch:{ JSONException -> 0x0131 }
            r6.<init>(r9)     // Catch:{ JSONException -> 0x0131 }
            r4.put(r2, r5)     // Catch:{ JSONException -> 0x0131 }
            java.lang.String r2 = "net"
            android.content.Context r5 = r13.f52022a     // Catch:{ JSONException -> 0x0131 }
            int r5 = com.transsion.athena.taaneh.aatnhe.b((android.content.Context) r5)     // Catch:{ JSONException -> 0x0131 }
            r4.put(r2, r5)     // Catch:{ JSONException -> 0x0131 }
            java.lang.String r2 = "event"
            java.lang.String r5 = r14.getEventName()     // Catch:{ JSONException -> 0x0131 }
            r4.put(r2, r5)     // Catch:{ JSONException -> 0x0131 }
            r14.setJsonData(r4)     // Catch:{ JSONException -> 0x0131 }
            r14.setOriginJsonData(r6)     // Catch:{ JSONException -> 0x0131 }
            int r1 = r1.d()     // Catch:{ JSONException -> 0x0131 }
            r14.setTrackFlag(r1)     // Catch:{ JSONException -> 0x0131 }
            goto L_0x019f
        L_0x0192:
            java.lang.String r2 = "Record track exception : %s"
            java.lang.String r1 = r1.getMessage()     // Catch:{ Exception -> 0x0048 }
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ Exception -> 0x0048 }
            r4[r0] = r1     // Catch:{ Exception -> 0x0048 }
            com.transsion.athena.taaneh.aethna.b(r2, r4)     // Catch:{ Exception -> 0x0048 }
        L_0x019f:
            long r1 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0048 }
            long r4 = r13.f52036n     // Catch:{ Exception -> 0x0048 }
            long r4 = r1 - r4
            long r4 = java.lang.Math.abs(r4)     // Catch:{ Exception -> 0x0048 }
            r9 = 3600000(0x36ee80, double:1.7786363E-317)
            int r4 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r4 <= 0) goto L_0x01bc
            r13.f52036n = r1     // Catch:{ Exception -> 0x0048 }
            android.content.Context r1 = r13.f52022a     // Catch:{ Exception -> 0x0048 }
            boolean r1 = com.transsion.athena.taaneh.aatnhe.c((android.content.Context) r1)     // Catch:{ Exception -> 0x0048 }
            r13.f52035m = r1     // Catch:{ Exception -> 0x0048 }
        L_0x01bc:
            int r1 = r13.f52030h     // Catch:{ Exception -> 0x0048 }
            int r1 = r1 - r3
            r13.f52030h = r1     // Catch:{ Exception -> 0x0048 }
            boolean r1 = r13.f52035m     // Catch:{ Exception -> 0x0048 }
            if (r1 != 0) goto L_0x01ef
            boolean r1 = r13.f52037o     // Catch:{ Exception -> 0x0048 }
            if (r1 == 0) goto L_0x01ef
            boolean r1 = com.transsion.athena.config.data.model.ehanat.R     // Catch:{ Exception -> 0x0048 }
            if (r1 == 0) goto L_0x01ef
            boolean r1 = com.transsion.ga.AthenaAnalytics.S()     // Catch:{ Exception -> 0x0048 }
            if (r1 != 0) goto L_0x01ef
            long r1 = r14.getTid()     // Catch:{ Exception -> 0x0048 }
            int r1 = com.transsion.athena.taaneh.anehat.a((long) r1)     // Catch:{ Exception -> 0x0048 }
            com.transsion.athena.aethna.athena r2 = com.transsion.athena.aethna.athena.c()     // Catch:{ Exception -> 0x0048 }
            com.transsion.athena.config.data.model.athena r1 = r2.b((int) r1)     // Catch:{ Exception -> 0x0048 }
            if (r1 == 0) goto L_0x01ef
            boolean r1 = r1.a()     // Catch:{ Exception -> 0x0048 }
            if (r1 == 0) goto L_0x01ef
            r13.b((com.transsion.athena.data.Track) r14)     // Catch:{ Exception -> 0x0048 }
            goto L_0x0201
        L_0x01ef:
            java.lang.String r1 = "ev_athena"
            java.lang.String r2 = r14.getEventName()     // Catch:{ Exception -> 0x0048 }
            boolean r1 = r1.equals(r2)     // Catch:{ Exception -> 0x0048 }
            if (r1 != 0) goto L_0x01fe
            r13.h()     // Catch:{ Exception -> 0x0048 }
        L_0x01fe:
            r13.a((com.transsion.athena.data.Track) r14)     // Catch:{ Exception -> 0x0048 }
        L_0x0201:
            boolean r14 = r13.f52035m     // Catch:{ Exception -> 0x0048 }
            if (r14 != 0) goto L_0x02af
            boolean r14 = r13.f52037o     // Catch:{ Exception -> 0x0048 }
            if (r14 != 0) goto L_0x02af
            boolean r14 = com.transsion.athena.config.data.model.ehanat.R     // Catch:{ Exception -> 0x0048 }
            if (r14 == 0) goto L_0x02af
            boolean r14 = com.transsion.athena.config.data.model.ehanat.r()     // Catch:{ Exception -> 0x0048 }
            if (r14 == 0) goto L_0x02af
            long r1 = r13.f52038p     // Catch:{ Exception -> 0x0048 }
            r4 = 1
            long r1 = r1 + r4
            r13.f52038p = r1     // Catch:{ Exception -> 0x0048 }
            boolean r14 = r13.g()     // Catch:{ Exception -> 0x0048 }
            if (r14 == 0) goto L_0x02af
            long r1 = r13.f52038p     // Catch:{ Exception -> 0x0048 }
            r14 = 20
            long r4 = (long) r14     // Catch:{ Exception -> 0x0048 }
            long r9 = r1 % r4
            int r14 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r14 != 0) goto L_0x02af
            long r1 = r1 / r4
            r4 = 3
            int r14 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r14 > 0) goto L_0x02af
            android.content.Context r14 = r13.f52022a     // Catch:{ Exception -> 0x0048 }
            boolean r14 = com.transsion.athena.taaneh.anehat.c(r14)     // Catch:{ Exception -> 0x0048 }
            if (r14 == 0) goto L_0x02af
            r13.f()     // Catch:{ Exception -> 0x0048 }
            goto L_0x02af
        L_0x023e:
            r13.i()     // Catch:{ Exception -> 0x0048 }
            goto L_0x02af
        L_0x0242:
            int r14 = r14.arg1     // Catch:{ Exception -> 0x0048 }
            if (r14 != r3) goto L_0x0249
            r13.h()     // Catch:{ Exception -> 0x0048 }
        L_0x0249:
            android.os.Handler r14 = r13.f52023b     // Catch:{ Exception -> 0x0048 }
            boolean r14 = r14.hasMessages(r6)     // Catch:{ Exception -> 0x0048 }
            if (r14 != 0) goto L_0x02af
            android.content.Context r14 = r13.f52022a     // Catch:{ Exception -> 0x0048 }
            int r2 = com.transsion.athena.taaneh.anehat.f52104e     // Catch:{ Exception -> 0x0048 }
            k4.a r14 = k4.a.a(r14)     // Catch:{ Exception -> 0x0048 }
            java.lang.String r14 = r14.i(r1)     // Catch:{ Exception -> 0x0048 }
            boolean r14 = android.text.TextUtils.isEmpty(r14)     // Catch:{ Exception -> 0x0048 }
            if (r14 == 0) goto L_0x028d
            boolean r14 = com.transsion.athena.config.data.model.ehanat.K     // Catch:{ Exception -> 0x0048 }
            if (r14 == 0) goto L_0x028d
            java.lang.String r14 = "First init delay %d s upload!"
            int r2 = com.transsion.ga.AthenaAnalytics.f1758p     // Catch:{ Exception -> 0x0048 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ Exception -> 0x0048 }
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ Exception -> 0x0048 }
            r4[r0] = r2     // Catch:{ Exception -> 0x0048 }
            com.transsion.athena.taaneh.aethna.a(r14, r4)     // Catch:{ Exception -> 0x0048 }
            android.os.Handler r14 = r13.f52023b     // Catch:{ Exception -> 0x0048 }
            int r2 = com.transsion.ga.AthenaAnalytics.f1758p     // Catch:{ Exception -> 0x0048 }
            long r4 = (long) r2     // Catch:{ Exception -> 0x0048 }
            r7 = 1000(0x3e8, double:4.94E-321)
            long r4 = r4 * r7
            r14.sendEmptyMessageDelayed(r6, r4)     // Catch:{ Exception -> 0x0048 }
            android.content.Context r14 = r13.f52022a     // Catch:{ Exception -> 0x0048 }
            k4.a r14 = k4.a.a(r14)     // Catch:{ Exception -> 0x0048 }
            java.lang.String r2 = "false"
            r14.g(r1, r2)     // Catch:{ Exception -> 0x0048 }
            goto L_0x02af
        L_0x028d:
            android.os.Handler r14 = r13.f52023b     // Catch:{ Exception -> 0x0048 }
            android.os.Message r1 = android.os.Message.obtain(r14, r6)     // Catch:{ Exception -> 0x0048 }
            r14.sendMessageAtFrontOfQueue(r1)     // Catch:{ Exception -> 0x0048 }
            goto L_0x02af
        L_0x0297:
            boolean r1 = com.transsion.athena.taaneh.anehat.b()
            if (r1 == 0) goto L_0x02aa
            java.lang.String r1 = r14.getMessage()
            java.lang.Object[] r2 = new java.lang.Object[r3]
            r2[r0] = r1
            java.lang.String r1 = "Worker handle message exception : %s"
            com.transsion.athena.taaneh.aethna.b(r1, r2)
        L_0x02aa:
            java.lang.String r1 = "handleMessage"
            r13.a((java.lang.String) r1, (java.lang.Throwable) r14)
        L_0x02af:
            r13.f52026d = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.enatha.enatha.handleMessage(android.os.Message):boolean");
    }

    private void b(Track track) {
        String str;
        if (!com.transsion.athena.config.data.model.ehanat.r()) {
            com.transsion.athena.taaneh.aethna.c("Athena SDK isAthenaEnable = false");
        } else if (c(track)) {
            int a11 = com.transsion.athena.taaneh.anehat.a(track.getTid());
            String str2 = "";
            if (this.f52033k.indexOfKey(a11) >= 0) {
                String str3 = this.f52033k.get(a11, str2);
                if (!TextUtils.isEmpty(str3)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str3);
                        String string = jSONObject.has("eparam") ? jSONObject.getString("eparam") : str2;
                        JSONObject jSONObject2 = TextUtils.isEmpty(string) ? new JSONObject() : new JSONObject(string);
                        Track track2 = new Track();
                        track2.setEventName(jSONObject.getString(NotificationCompat.CATEGORY_EVENT));
                        track2.setTid(jSONObject.getLong("tid"));
                        track2.setTrackTs(jSONObject.getLong("ts"));
                        track2.setTrackErTs(SystemClock.elapsedRealtime());
                        track2.setOriginJsonData(jSONObject2);
                        this.f52033k.put(a11, str2);
                        a.a(AthenaAnalytics.J()).g("first_page_enter_" + a11, str2);
                        b(track2);
                    } catch (Exception unused) {
                    }
                }
            }
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put(NotificationCompat.CATEGORY_EVENT, track.getEventName());
                jSONObject3.put("tid", track.getTid());
                jSONObject3.put(NativeComponentConstants.KEY_COMPONENT_TYPE, track.getTrackFlag());
                JSONObject originJsonData = track.getOriginJsonData();
                a(originJsonData, "_apkg", (Object) com.transsion.athena.taaneh.athena.h(this.f52022a));
                a(originJsonData, "_avn", (Object) com.transsion.athena.taaneh.athena.j(this.f52022a));
                a(originJsonData, "_avc", (Object) Integer.valueOf(com.transsion.athena.taaneh.athena.i(this.f52022a)));
                a(originJsonData, "_atutp", (Object) Short.valueOf(com.transsion.athena.config.data.model.ehanat.c()));
                String b11 = com.transsion.athena.config.data.model.ehanat.b();
                if (b11 != null) {
                    str2 = b11;
                }
                a(originJsonData, "_atuid", (Object) str2);
                a(originJsonData, "_achannel", (Object) com.transsion.athena.config.data.model.ehanat.g());
                if (TextUtils.isEmpty(com.transsion.athena.taaneh.athena.e(this.f52022a))) {
                    str = " ";
                } else {
                    str = com.transsion.athena.taaneh.athena.e(this.f52022a);
                }
                a(originJsonData, "_ainstallchnl", (Object) str);
                jSONObject3.put("_eparam", originJsonData);
            } catch (JSONException e11) {
                com.transsion.athena.taaneh.aethna.b("Track by DCS exception : ", e11.getMessage());
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("trackObject", jSONObject3.toString());
            this.f52022a.getContentResolver().insert(Uri.parse("content://com.transsion.dataservice.provider/track"), contentValues);
            com.transsion.athena.taaneh.aethna.c("track by DCS:%s", jSONObject3.toString());
        }
    }

    private boolean c(Track track) {
        if (!"app_launch".equals(track.getEventName())) {
            return true;
        }
        a a11 = a.a(this.f52022a);
        String str = "app_launch_" + com.transsion.athena.taaneh.anehat.a(track.getTid());
        int e11 = a11.e(str);
        if (e11 != 0 && Math.abs((track.getTrackTs() / 1000) - ((long) e11)) <= 7200) {
            return false;
        }
        a11.b(str, Long.valueOf(track.getTrackTs() / 1000).intValue());
        return true;
    }

    private void f() {
        Cursor cursor = null;
        try {
            String h11 = com.transsion.athena.taaneh.athena.h(this.f52022a);
            cursor = this.f52022a.getContentResolver().query(Uri.parse("content://com.transsion.dataservice.provider/authorize"), (String[]) null, "pkg = ?", new String[]{h11}, (String) null);
            if (cursor != null) {
                boolean z10 = cursor.getCount() == 1;
                this.f52037o = z10;
                com.transsion.athena.taaneh.aethna.c("Pkg [%s] DCS authorize [%s]", h11, z10 ? OfflineConstantsKt.OFFLINE_CONFIG_ENABLE : "disable");
            } else {
                com.transsion.athena.taaneh.aethna.c("Cursor is null, Pkg [%s] may not on the DCS white list", h11);
            }
            if (cursor == null) {
                return;
            }
        } catch (Exception e11) {
            com.transsion.athena.taaneh.aethna.b("Dcs applyForAccess exception : %s", e11.getMessage());
            if (cursor == null) {
                return;
            }
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
        cursor.close();
    }

    private boolean g() {
        List<com.transsion.athena.config.data.model.athena> a11 = com.transsion.athena.aethna.athena.c().a();
        if (com.transsion.athena.config.data.model.anehat.a((Collection<?>) a11)) {
            return false;
        }
        for (com.transsion.athena.config.data.model.athena next : a11) {
            if (next != null && next.a()) {
                return true;
            }
        }
        return false;
    }

    private void h() {
        if (!com.transsion.athena.taaneh.aatnhe.c(this.f52022a)) {
            com.transsion.athena.taaneh.aethna.c("%s", "CheckConfig cancel, network is not available");
        } else if (!GslbSdk.isInitSuccess(com.transsion.athena.config.data.model.ehanat.a(false))) {
            com.transsion.athena.taaneh.aethna.c("%s", "CheckConfig cancel, GslbSdk is not inited");
        } else {
            com.transsion.athena.aethna.athena.c().a(this.f52023b, this.f52039q);
        }
    }

    private void i() {
        String str;
        if (!com.transsion.athena.taaneh.aatnhe.c(this.f52022a)) {
            com.transsion.athena.taaneh.aethna.a("%s", "checkUpload network unavailable");
        } else if (com.transsion.athena.ehatna.aethna.b().f()) {
            if (!com.transsion.athena.ehatna.aethna.b().e()) {
                com.transsion.athena.taaneh.aethna.a("%s", "checkUpload sync baseTime");
                com.transsion.athena.ehatna.aethna.b().a(true);
                com.transsion.athena.hatnea.athena.a().a((com.transsion.athena.hatnea.anateh) new atnhae(this.f52023b));
            }
        } else if (!com.transsion.athena.config.data.model.ehanat.r()) {
            com.transsion.athena.taaneh.aethna.a("%s", "checkUpload sdk disable or gaid invalid");
            String i11 = a.a(this.f52022a).i("gdpr_close");
            if (!TextUtils.isEmpty(i11)) {
                com.transsion.athena.hatnea.athena.a().a((com.transsion.athena.hatnea.anateh) new com.transsion.athena.hatnea.aethna(this.f52023b, i11));
            }
        } else if (!GslbSdk.isInitSuccess(com.transsion.athena.config.data.model.ehanat.o())) {
            com.transsion.athena.taaneh.aethna.a("%s", "checkUpload GSLB is not ready");
        } else if (com.transsion.athena.config.data.model.anehat.a((Collection<?>) com.transsion.athena.aethna.athena.c().d())) {
            com.transsion.athena.taaneh.aethna.a("%s", "checkUpload global config is not ready");
        } else {
            List<AppIdData> c11 = com.transsion.athena.data.anateh.aethna.a(this.f52022a).c();
            if (com.transsion.athena.config.data.model.anehat.a((Collection<?>) c11)) {
                List<com.transsion.athena.config.data.model.athena> a11 = com.transsion.athena.aethna.athena.c().a();
                if (com.transsion.athena.config.data.model.anehat.a((Collection<?>) a11)) {
                    com.transsion.athena.taaneh.aethna.a("%s", "checkUpload appid config list is null");
                    return;
                }
                for (com.transsion.athena.config.data.model.athena b11 : a11) {
                    AppIdData a12 = AppIdData.a(this.f52022a, b11.b());
                    if (c11 == null) {
                        c11 = new ArrayList<>();
                    }
                    c11.add(a12);
                    com.transsion.athena.data.anateh.aethna.a(this.f52022a).a(a12);
                }
            }
            HashSet hashSet = new HashSet();
            for (AppIdData next : c11) {
                com.transsion.athena.config.data.model.athena b12 = com.transsion.athena.aethna.athena.c().b(next.f1583a);
                if (b12 != null) {
                    if (TextUtils.isEmpty(b12.h())) {
                        str = GslbSdk.getDomain(com.transsion.athena.config.data.model.ehanat.o(), true);
                    } else {
                        str = GslbSdk.getDomain(com.transsion.athena.config.data.model.ehanat.b(b12.h()), true);
                    }
                    next.f1588f = str;
                    hashSet.add(str);
                }
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                com.transsion.athena.hatnea.athena.a().a((com.transsion.athena.hatnea.anateh) new com.transsion.athena.hatnea.hatnea(this.f52023b, (String) it.next(), c11, this.f52027e, this.f52033k));
            }
        }
    }

    public static enatha a(Context context) {
        if (f52025c == null) {
            synchronized (enatha.class) {
                try {
                    if (f52025c == null) {
                        f52025c = new enatha(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f52025c;
    }

    public boolean c() {
        return !this.f52026d;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a(SparseArray sparseArray) {
        ArrayList arrayList = new ArrayList(sparseArray.size());
        for (int i11 = 0; i11 < sparseArray.size(); i11++) {
            arrayList.add((com.transsion.athena.config.data.model.athena) sparseArray.valueAt(i11));
        }
        com.transsion.athena.aethna.athena.c().a((List<com.transsion.athena.config.data.model.athena>) arrayList);
    }

    /* compiled from: source */
    class aatnhe implements GslbSdk.InitListener {
        aatnhe(enatha enatha) {
        }

        public void onInitFail() {
        }

        public void onInitSuccess(Map<String, String> map) {
        }
    }

    /* compiled from: source */
    class aethna implements GslbSdk.InitListener {
        aethna() {
        }

        public void onInitSuccess(Map<String, String> map) {
            String str;
            enatha enatha = enatha.this;
            if (map == null) {
                str = "";
            } else {
                str = map.toString();
            }
            String unused = enatha.f52034l = str;
        }

        public void onInitFail() {
        }
    }

    /* compiled from: source */
    class anateh implements GslbSdk.InitListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f52045a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f52046b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ com.transsion.athena.config.data.model.athena f52047c;

        anateh(String str, int i11, com.transsion.athena.config.data.model.athena athena) {
            this.f52045a = str;
            this.f52046b = i11;
            this.f52047c = athena;
        }

        public void onInitSuccess(Map<String, String> map) {
            String str;
            enatha enatha = enatha.this;
            String str2 = this.f52045a;
            int i11 = this.f52046b;
            com.transsion.athena.config.data.model.athena athena = this.f52047c;
            if (map == null) {
                str = "";
            } else {
                str = map.toString();
            }
            enatha.a(str2, i11, athena, str);
        }

        public void onInitFail() {
        }
    }

    /* compiled from: source */
    class ehanat implements GslbSdk.ResultListener {
        ehanat(enatha enatha) {
        }

        public void onGslbFail() {
        }

        public void onGslbSuccess(String str) {
        }
    }

    /* access modifiers changed from: private */
    public void a(MMKV mmkv) {
        try {
            String[] a11 = mmkv.a();
            if (a11 == null) {
                return;
            }
            if (a11.length >= 1) {
                ArrayList arrayList = new ArrayList();
                String[] strArr = new String[100];
                for (int i11 = 0; i11 < a11.length; i11++) {
                    TrackDataWrapper trackDataWrapper = (TrackDataWrapper) mmkv.i(a11[i11], TrackDataWrapper.class);
                    if (trackDataWrapper != null) {
                        if (arrayList.size() < 100) {
                            arrayList.add(a(trackDataWrapper));
                            strArr[i11] = a11[i11];
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    a((List<Track>) arrayList);
                    mmkv.removeValuesForKeys(strArr);
                }
                if (mmkv.a() != null && mmkv.a().length > 0) {
                    a(mmkv);
                }
            }
        } catch (Exception e11) {
            com.transsion.athena.taaneh.aethna.b(Log.getStackTraceString(e11));
        }
    }

    /* compiled from: source */
    class hatnea implements LocationListener {
        hatnea() {
        }

        @SuppressLint({"MissingPermission"})
        public void onLocationChanged(Location location) {
            enatha enatha = enatha.this;
            Handler handler = enatha.f52023b;
            if (handler != null) {
                handler.removeCallbacks(enatha.f52042t);
            }
            try {
                enatha.this.a(location);
                LocationManager locationManager = (LocationManager) enatha.this.f52022a.getApplicationContext().getSystemService(RequestParameters.SUBRESOURCE_LOCATION);
                if (locationManager != null) {
                    locationManager.removeUpdates(enatha.this.f52043u);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        public void onProviderDisabled(String str) {
        }

        public void onProviderEnabled(String str) {
        }

        public void onStatusChanged(String str, int i11, Bundle bundle) {
        }
    }

    private Track a(TrackDataWrapper trackDataWrapper) {
        Object obj;
        Track track = new Track();
        track.setEventName(trackDataWrapper.a());
        track.setTid(trackDataWrapper.b());
        track.setTrackTs(System.currentTimeMillis());
        track.setTrackErTs(SystemClock.elapsedRealtime());
        TrackData c11 = trackDataWrapper.c();
        try {
            JSONObject a11 = c11.a();
            String str = com.transsion.athena.config.data.model.ehanat.f51917h;
            if (a11.has("_eparam")) {
                obj = a11.get("_eparam");
                if (!(obj instanceof JSONArray) || a11.length() <= 1) {
                    a11.remove("_eparam");
                } else {
                    obj = new JSONObject();
                }
            } else {
                obj = new JSONObject();
            }
            if ((obj instanceof JSONObject) && a11.length() > 0) {
                JSONArray names = a11.names();
                for (int i11 = 0; i11 < names.length(); i11++) {
                    String string = names.getString(i11);
                    ((JSONObject) obj).put(string, a11.get(string));
                    a11.remove(string);
                }
            }
            JSONObject jSONObject = new JSONObject(obj.toString());
            a11.put("_eparam", obj);
            a11.put("net", com.transsion.athena.taaneh.aatnhe.b(this.f52022a));
            a11.put(NotificationCompat.CATEGORY_EVENT, track.getEventName());
            track.setJsonData(a11);
            track.setOriginJsonData(jSONObject);
            track.setTrackFlag(c11.d());
            TidConfigBean a12 = com.transsion.athena.aethna.athena.c().a((int) track.getTid(), track.getEventName());
            if (a12 != null) {
                track.setTid(a12.getTid());
            }
        } catch (JSONException e11) {
            com.transsion.athena.taaneh.aethna.b("Convert to Track exception : %s", e11.getMessage());
        }
        return track;
    }

    /* access modifiers changed from: private */
    public static void b(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("v", str);
        i.a().c(new com.transsion.ga.anateh("cleanupEvents_oom", bundle));
    }

    private void a(boolean z10, long j11) {
        if (!this.f52023b.hasMessages(298)) {
            Message obtainMessage = this.f52023b.obtainMessage(298);
            if (z10) {
                obtainMessage.arg1 = 1;
                this.f52023b.sendMessage(obtainMessage);
                return;
            }
            obtainMessage.arg1 = 0;
            this.f52023b.sendMessageDelayed(obtainMessage, j11);
        }
    }

    private void a(Track track) {
        TidConfigBean tidConfigBean;
        int a11 = com.transsion.athena.taaneh.anehat.a(track.getTid());
        if (!"".equals(this.f52033k.get(a11, (Object) null)) && "page_enter".equals(track.getEventName())) {
            try {
                String jSONObject = new JSONObject().put(NotificationCompat.CATEGORY_EVENT, track.getEventName()).put("ts", track.getTrackTs()).put("tid", track.getTid()).put("net", track.getJsonData().getInt("net")).put("eparam", track.getJsonData().getJSONObject("_eparam").toString()).toString();
                this.f52033k.put(a11, jSONObject);
                a.a(this.f52022a).g("first_page_enter_" + a11, jSONObject);
                com.transsion.athena.taaneh.aethna.a("save [%d] fpe to sp : %s", Integer.valueOf(a11), jSONObject);
                return;
            } catch (Exception e11) {
                com.transsion.athena.taaneh.aethna.b("saveFpeForAppId exception : %s", e11.getMessage());
            }
        }
        if (!com.transsion.athena.config.data.model.ehanat.r()) {
            com.transsion.athena.taaneh.aethna.c("%s", "Athena SDK Enable : [false]");
            return;
        }
        String jSONObject2 = track.getJsonData().toString();
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(SafeStringUtils.SP_APPID, com.transsion.athena.taaneh.anehat.a(track.getTid()));
            jSONObject3.put(NotificationCompat.CATEGORY_EVENT, track.getEventName());
            jSONObject3.put("ts", track.getTrackTs());
            jSONObject3.put("params", track.getJsonData());
            com.transsion.athena.taaneh.aethna.c("track event:%s", jSONObject3.toString());
        } catch (Exception e12) {
            com.transsion.athena.taaneh.aethna.b("handleSaveData exception:%s", e12.getMessage());
        }
        if (jSONObject2.length() >= 716800) {
            com.transsion.athena.taaneh.aethna.b("track [%d]-[%s], save2DB failed due to eparam out of limit [%d]", Long.valueOf(track.getTid()), track.getEventName(), 716800);
        } else if (c(track)) {
            if (track.getTid() > 9999) {
                tidConfigBean = com.transsion.athena.aethna.athena.c().b(track.getTid());
            } else {
                tidConfigBean = com.transsion.athena.aethna.athena.c().a((int) track.getTid(), track.getEventName());
                if (tidConfigBean != null) {
                    track.setTid(tidConfigBean.getTid());
                }
            }
            boolean z10 = track.getTrackFlag() == 0 && tidConfigBean != null && tidConfigBean.isCacheEnable();
            int j11 = com.transsion.athena.config.data.model.ehanat.j();
            if (j11 <= 0 || !z10) {
                a(track, tidConfigBean);
                return;
            }
            try {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("tid", track.getTid());
                jSONObject4.put(NotificationCompat.CATEGORY_EVENT, track.getEventName());
                com.transsion.athena.taaneh.aethna.c("save event to memory:%s", jSONObject4.toString());
            } catch (Exception e13) {
                com.transsion.athena.taaneh.aethna.b("print saveTrack2Mem exception:%s", e13.getMessage());
            }
            if (this.f52031i == null) {
                this.f52031i = new ArrayList<>();
            }
            if (this.f52031i.size() >= j11 - 1) {
                this.f52031i.add(track);
                a((List<Track>) this.f52031i);
                this.f52032j = 0;
                return;
            }
            long trackTs = track.getTrackTs();
            if (tidConfigBean.allowTrack(trackTs)) {
                tidConfigBean.setLastTTime(trackTs);
                this.f52031i.add(track);
                long j12 = this.f52032j;
                if (j12 == 0) {
                    this.f52032j = trackTs;
                } else if (trackTs - j12 >= 600000) {
                    a((List<Track>) this.f52031i);
                    this.f52032j = 0;
                }
            } else {
                com.transsion.athena.taaneh.aethna.c("save [%d]-[%s] to DB failed due to limit in one-life-cycle", Long.valueOf(track.getTid()), track.getEventName());
            }
        }
    }

    private void a(Track track, TidConfigBean tidConfigBean) {
        int i11;
        int i12;
        if (track.getTid() > 9999) {
            i11 = com.transsion.athena.aethna.athena.c().a(track.getTid(), track.getTrackData().b());
        } else {
            i11 = com.transsion.athena.aethna.athena.c().a((int) track.getTid(), track.getEventName(), track.getTrackData().b());
        }
        if (i11 == 0) {
            if (tidConfigBean == null || tidConfigBean.allowTrack(track.getTrackTs())) {
                com.transsion.athena.ehatna.aethna.b().a(track);
                i12 = com.transsion.athena.data.anateh.aethna.a(this.f52022a).a(track);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("tid", track.getTid());
                    jSONObject.put(NotificationCompat.CATEGORY_EVENT, track.getEventName());
                    jSONObject.put("ts", track.getTrackTs());
                    jSONObject.put("db_count", i12);
                    com.transsion.athena.taaneh.aethna.c("save event to DB:%s", jSONObject.toString());
                } catch (Exception e11) {
                    com.transsion.athena.taaneh.aethna.b("saveTrack2DB exception:%s", e11.getMessage());
                }
            } else {
                com.transsion.athena.taaneh.aethna.b("save [%d]-[%s] to DB failed due to limit in one-life-cycle", Long.valueOf(track.getTid()), track.getEventName());
                i12 = 0;
            }
            if (i12 == -1) {
                com.transsion.athena.taaneh.aethna.b("DB_UPDATE_ERROR");
            } else if (i12 == -2) {
                com.transsion.athena.taaneh.aethna.c("save [%d]-[%s] to DB failed due to DB_OUT_OF_MEMORY_ERROR", Long.valueOf(track.getTid()), track.getEventName());
                com.transsion.athena.taaneh.aethna.c("Clean up DB due to DB_OUT_OF_MEMORY_ERROR, Count [%d]", Integer.valueOf(com.transsion.athena.data.anateh.aethna.a(this.f52022a).a(1000, (com.transsion.athena.data.anateh.enatha<String>) new b())));
            }
            if (!"ev_athena".equals(track.getEventName())) {
                if (i12 > 0) {
                    if (tidConfigBean != null) {
                        tidConfigBean.setLastTTime(track.getTrackTs());
                        tidConfigBean.getTidConfig().a(i12);
                    }
                    if ("device".equals(track.getEventName()) && 9999 == com.transsion.athena.taaneh.anehat.a(track.getTid())) {
                        com.transsion.athena.aethna.athena.c().k();
                    }
                }
                a(false, (long) this.f52028f);
                return;
            }
            return;
        }
        com.transsion.athena.taaneh.aethna.b("recordTrackFailed reason : %d", Integer.valueOf(i11));
    }

    private void a(List<Track> list) {
        ArrayList arrayList = new ArrayList();
        for (Track next : list) {
            if (com.transsion.athena.aethna.athena.c().a(next.getTid(), next.getTrackData().b()) == 0) {
                com.transsion.athena.ehatna.aethna.b().a(next);
                arrayList.add(next);
            }
        }
        if (arrayList.size() > 0) {
            int a11 = com.transsion.athena.data.anateh.aethna.a(this.f52022a).a((ArrayList<Track>) arrayList, (com.transsion.athena.data.anateh.enatha<LongSparseArray<Integer>>) new c(list));
            com.transsion.athena.taaneh.aethna.c("saveMemCacheToDb Count = " + a11);
            if (a11 == -2) {
                int a12 = com.transsion.athena.data.anateh.aethna.a(this.f52022a).a(1000, (com.transsion.athena.data.anateh.enatha<String>) new C0664enatha(this));
                com.transsion.athena.taaneh.aethna.b("saveToDB out of memory cleanCount = " + a12);
            }
            a(false, (long) this.f52028f);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a(List list, LongSparseArray longSparseArray) {
        com.transsion.athena.taaneh.aethna.c("saveMemCacheToDb tidCountArray = " + longSparseArray);
        list.clear();
        for (int i11 = 0; i11 < longSparseArray.size(); i11++) {
            long keyAt = longSparseArray.keyAt(i11);
            TidConfigBean b11 = com.transsion.athena.aethna.athena.c().b(keyAt);
            if (b11 != null) {
                b11.getTidConfig().a(((Integer) longSparseArray.valueAt(i11)).intValue());
                if ("device".equals(b11.getEvent()) && 9999 == com.transsion.athena.taaneh.anehat.a(keyAt)) {
                    com.transsion.athena.aethna.athena.c().k();
                }
            }
        }
    }

    static void a(enatha enatha) {
        if (!enatha.f52029g) {
            enatha.f52028f = com.transsion.athena.aethna.athena.c().g() * 1000;
        }
        enatha.h();
    }

    /* access modifiers changed from: private */
    public void a(String str, int i11, com.transsion.athena.config.data.model.athena athena2, String str2) {
        String str3;
        if (TextUtils.isEmpty(str)) {
            str3 = GslbSdk.getDomain(com.transsion.athena.config.data.model.ehanat.o(), true);
        } else {
            str3 = GslbSdk.getDomain(com.transsion.athena.config.data.model.ehanat.b(str), true);
        }
        Bundle bundle = new Bundle();
        bundle.putInt("app_id", i11);
        bundle.putString("url", str3);
        bundle.putLong("ver", athena2.k());
        bundle.putString("gslb_data", str2);
        new yi.a("app_cfg_log", 9999).c(bundle, (Bundle) null).b();
    }

    /* access modifiers changed from: private */
    public void a(int i11, boolean z10) {
        boolean z11 = false;
        com.transsion.athena.config.data.model.athena b11 = com.transsion.athena.aethna.athena.c().b(i11);
        if (b11 != null) {
            com.transsion.athena.taaneh.aethna.a("handleTidChange appconf : %s", b11.m());
            com.transsion.athena.data.anateh.aethna.a(this.f52022a).a(b11, z10);
            String h11 = b11.h();
            if (!TextUtils.isEmpty(h11)) {
                if (!GslbSdk.isInitSuccess(h11)) {
                    GslbSdk.init(this.f52022a, new String[]{h11}, (GslbSdk.InitListener) new anateh(h11, i11, b11));
                } else {
                    a(h11, i11, b11, this.f52034l);
                }
                GslbSdk.getDomain(h11, (GslbSdk.ResultListener) new ehanat(this));
            }
            String c11 = b11.c();
            if (!TextUtils.isEmpty(c11)) {
                GslbSdk.init(this.f52022a, new String[]{c11}, (GslbSdk.InitListener) new aatnhe(this));
                GslbSdk.getDomain(c11, (GslbSdk.ResultListener) null);
            }
        }
        if (z10) {
            List<TidConfigBean> j11 = b11.j();
            if (com.transsion.athena.config.data.model.anehat.a((Collection<?>) j11)) {
                com.transsion.athena.taaneh.aethna.c("%s", "handleTidChange tid config is null");
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (TidConfigBean next : j11) {
                if (next.getTidConfig().i() == -1) {
                    arrayList.add(Long.valueOf(next.getTid()));
                }
            }
            if (!arrayList.isEmpty()) {
                try {
                    com.transsion.athena.data.anateh.aethna.a(this.f52022a).a(arrayList, this.f52027e, new d());
                } catch (Exception e11) {
                    com.transsion.athena.taaneh.aethna.b("Handle tid change exception : %s", e11.getMessage());
                    a("handleTidChange", (Throwable) e11);
                }
            }
            AthenaAnalytics.I();
            if (com.transsion.athena.data.athena.b() == i11) {
                if (com.transsion.athena.aethna.athena.c().a(i11, "page_view", 1.0f) == 0) {
                    z11 = true;
                }
                com.transsion.athena.config.data.model.ehanat.e(z11);
            }
        }
    }

    /* access modifiers changed from: private */
    public static void a(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("v", str);
        i.a().c(new com.transsion.ga.anateh("cleanupEvents_off", bundle));
        com.transsion.athena.taaneh.aethna.c("handleTidChange cleanupList : %s", str);
    }

    private void a(int i11, String str) {
        com.transsion.athena.aethna.athena.c().a(i11);
        if (com.transsion.athena.data.anateh.aethna.a(this.f52022a) == null) {
            return;
        }
        if (str == null) {
            com.transsion.athena.data.anateh.aethna.a(this.f52022a).a(AppIdData.a(this.f52022a, i11));
            return;
        }
        com.transsion.athena.data.anateh.aethna a11 = com.transsion.athena.data.anateh.aethna.a(this.f52022a);
        AppIdData appIdData = new AppIdData();
        appIdData.f1583a = i11;
        appIdData.f1584b = str;
        a11.a(appIdData);
    }

    private void a(String str, Throwable th2) {
        i.a().c(new com.transsion.ga.anateh(str, th2));
    }

    private void a(JSONObject jSONObject, String str, Object obj) throws JSONException {
        try {
            jSONObject.getString(str);
        } catch (JSONException unused) {
            jSONObject.put(str, obj);
        }
    }

    @SuppressLint({"MissingPermission"})
    private void a(boolean z10) {
        long currentTimeMillis = System.currentTimeMillis();
        if ((!z10 || !TextUtils.isEmpty(com.transsion.athena.config.data.model.ehanat.m())) && Math.abs(currentTimeMillis - this.f52041s) >= 3600000) {
            if (com.transsion.athena.aethna.athena.c().a(9999, RequestParameters.SUBRESOURCE_LOCATION, 1.0f) != 0) {
                return;
            }
            if (com.transsion.athena.taaneh.anehat.a(this.f52022a, "android.permission.ACCESS_COARSE_LOCATION") || com.transsion.athena.taaneh.anehat.a(this.f52022a, "android.permission.ACCESS_FINE_LOCATION")) {
                LocationManager locationManager = (LocationManager) this.f52022a.getApplicationContext().getSystemService(RequestParameters.SUBRESOURCE_LOCATION);
                if (locationManager == null) {
                    a((Location) null);
                    return;
                }
                String str = "network";
                if (!locationManager.isProviderEnabled(str)) {
                    str = "passive";
                    if (!locationManager.isProviderEnabled(str)) {
                        str = "gps";
                        if (!locationManager.isProviderEnabled(str)) {
                            str = null;
                        }
                    }
                }
                if (str != null) {
                    this.f52023b.removeCallbacks(this.f52042t);
                    this.f52023b.postDelayed(this.f52042t, 30000);
                    locationManager.requestSingleUpdate(str, this.f52043u, (Looper) null);
                    this.f52041s = currentTimeMillis;
                }
                if (!this.f52023b.hasMessages(502)) {
                    this.f52023b.sendMessageDelayed(this.f52023b.obtainMessage(502), 3600000);
                }
            }
        } else if (!this.f52023b.hasMessages(502)) {
            this.f52023b.sendMessageDelayed(this.f52023b.obtainMessage(502), 3600000);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    @android.annotation.SuppressLint({"MissingPermission"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(android.location.Location r13) {
        /*
            r12 = this;
            r0 = 0
            com.transsion.athena.data.TrackData r1 = new com.transsion.athena.data.TrackData
            r1.<init>()
            r2 = 1
            java.lang.String r3 = "lat"
            java.lang.String r4 = "lng"
            if (r13 == 0) goto L_0x0057
            double r5 = r13.getLongitude()
            java.math.BigDecimal r5 = java.math.BigDecimal.valueOf(r5)
            java.math.RoundingMode r6 = java.math.RoundingMode.HALF_UP
            r7 = 2
            java.math.BigDecimal r5 = r5.setScale(r7, r6)
            double r8 = r5.doubleValue()
            double r10 = r13.getLatitude()
            java.math.BigDecimal r13 = java.math.BigDecimal.valueOf(r10)
            java.math.BigDecimal r13 = r13.setScale(r7, r6)
            double r5 = r13.doubleValue()
            com.transsion.athena.data.TrackData r13 = r1.add((java.lang.String) r4, (double) r8)
            r13.add((java.lang.String) r3, (double) r5)
            com.transsion.athena.aethna.athena r13 = com.transsion.athena.aethna.athena.c()     // Catch:{ Exception -> 0x004d }
            int r13 = r13.b()     // Catch:{ Exception -> 0x004d }
            com.transsion.athena.aatnhe.aethna r13 = com.transsion.athena.aatnhe.aethna.a(r5, r8, r13)     // Catch:{ Exception -> 0x004d }
            java.lang.String r13 = r13.a()     // Catch:{ Exception -> 0x004d }
            java.lang.String r3 = "geono"
            r1.add((java.lang.String) r3, (java.lang.String) r13)     // Catch:{ Exception -> 0x004d }
            goto L_0x0055
        L_0x004d:
            r13 = move-exception
            java.lang.String r13 = android.util.Log.getStackTraceString(r13)
            com.transsion.athena.taaneh.aethna.b(r13)
        L_0x0055:
            r13 = r2
            goto L_0x005f
        L_0x0057:
            com.transsion.athena.data.TrackData r13 = r1.add((java.lang.String) r4, (int) r0)
            r13.add((java.lang.String) r3, (int) r0)
            r13 = r0
        L_0x005f:
            android.content.Context r3 = r12.f52022a
            java.lang.String r4 = "android.permission.ACCESS_FINE_LOCATION"
            boolean r3 = com.transsion.athena.taaneh.anehat.a(r3, r4)
            if (r3 == 0) goto L_0x00c5
            android.content.Context r3 = r12.f52022a
            java.util.List r3 = com.transsion.athena.taaneh.athena.c(r3)
            org.json.JSONArray r4 = new org.json.JSONArray
            r4.<init>()
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            java.util.Iterator r3 = r3.iterator()
        L_0x007a:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x00b0
            java.lang.Object r5 = r3.next()
            com.transsion.athena.aatnhe.athena r5 = (com.transsion.athena.aatnhe.athena) r5
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch:{ JSONException -> 0x00a1 }
            r6.<init>()     // Catch:{ JSONException -> 0x00a1 }
            java.lang.String r7 = "cellid"
            java.lang.String r8 = r5.a()     // Catch:{ JSONException -> 0x00a1 }
            org.json.JSONObject r6 = r6.put(r7, r8)     // Catch:{ JSONException -> 0x00a1 }
            java.lang.String r7 = "level"
            int r5 = r5.f51852e     // Catch:{ JSONException -> 0x00a1 }
            org.json.JSONObject r5 = r6.put(r7, r5)     // Catch:{ JSONException -> 0x00a1 }
            r4.put(r5)     // Catch:{ JSONException -> 0x00a1 }
            goto L_0x007a
        L_0x00a1:
            r5 = move-exception
            java.lang.String r5 = android.util.Log.getStackTraceString(r5)
            java.lang.Object[] r6 = new java.lang.Object[r2]
            r6[r0] = r5
            java.lang.String r5 = "%s"
            com.transsion.athena.taaneh.aethna.b(r5, r6)
            goto L_0x007a
        L_0x00b0:
            int r0 = r4.length()
            java.lang.String r3 = "cellidlist"
            if (r0 <= 0) goto L_0x00c0
            java.lang.String r13 = r4.toString()
            r1.add((java.lang.String) r3, (java.lang.String) r13)
            goto L_0x00c6
        L_0x00c0:
            java.lang.String r0 = ""
            r1.add((java.lang.String) r3, (java.lang.String) r0)
        L_0x00c5:
            r2 = r13
        L_0x00c6:
            if (r2 == 0) goto L_0x00d3
            r13 = 9999(0x270f, float:1.4012E-41)
            com.transsion.ga.AthenaAnalytics r0 = com.transsion.ga.AthenaAnalytics.K(r13)
            java.lang.String r2 = "location"
            r0.g0(r2, r1, r13)
        L_0x00d3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.enatha.enatha.a(android.location.Location):void");
    }

    public void a(int i11) {
        this.f52028f = Math.max(i11, 2000);
        this.f52029g = true;
    }

    public void a(String str, TrackData trackData, long j11) {
        Track track = new Track();
        track.setEventName(str);
        track.setTid(j11);
        track.setTrackTs(System.currentTimeMillis());
        track.setTrackErTs(SystemClock.elapsedRealtime());
        track.setTrackData(trackData);
        int i11 = this.f52030h;
        if (i11 < 5000) {
            this.f52030h = i11 + 1;
            Message obtainMessage = this.f52023b.obtainMessage(Sdk$SDKError.Reason.INVALID_IFA_STATUS_VALUE);
            obtainMessage.obj = track;
            this.f52023b.sendMessage(obtainMessage);
        }
    }

    public void a(Runnable runnable) {
        Handler handler = this.f52023b;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    public void a(Runnable runnable, long j11) {
        Handler handler = this.f52023b;
        if (handler != null) {
            handler.postDelayed(runnable, j11);
        }
    }

    public void a(Message message, long j11) {
        Handler handler = this.f52023b;
        if (handler != null) {
            if (j11 > 0) {
                handler.removeMessages(message.what);
            }
            this.f52023b.sendMessageDelayed(message, j11);
        }
    }

    public void a() {
        Handler handler = this.f52023b;
        if (handler != null) {
            this.f52023b.sendMessageAtFrontOfQueue(handler.obtainMessage(308));
        }
    }
}
