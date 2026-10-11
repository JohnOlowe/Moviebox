package com.transsion.sdk.oneid;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.cloud.tmc.integration.event.EventConstants;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.transsion.sdk.oneid.data.AppIdInfo;
import com.transsion.sdk.oneid.data.GroupFpInfo;
import com.transsion.sdk.oneid.data.GroupHashInfo;
import com.transsion.sdk.oneid.data.IdChangeInfo;
import com.transsion.sdk.oneid.data.OdIdInfo;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;

/* compiled from: source */
public class e implements Handler.Callback {

    /* renamed from: n  reason: collision with root package name */
    private static volatile e f2042n;

    /* renamed from: a  reason: collision with root package name */
    private Handler f2043a;

    /* renamed from: b  reason: collision with root package name */
    private HandlerThread f2044b = null;

    /* renamed from: c  reason: collision with root package name */
    private GroupFpInfo f2045c;

    /* renamed from: d  reason: collision with root package name */
    private GroupHashInfo f2046d;

    /* renamed from: e  reason: collision with root package name */
    private long f2047e = 0;

    /* renamed from: f  reason: collision with root package name */
    private long f2048f = 0;

    /* renamed from: g  reason: collision with root package name */
    private c f2049g;

    /* renamed from: h  reason: collision with root package name */
    private final List f2050h;

    /* renamed from: i  reason: collision with root package name */
    private final ReentrantLock f2051i = new ReentrantLock();

    /* renamed from: j  reason: collision with root package name */
    private final Context f2052j;

    /* renamed from: k  reason: collision with root package name */
    private OdIdInfo f2053k;

    /* renamed from: l  reason: collision with root package name */
    private ConcurrentHashMap f2054l;

    /* renamed from: m  reason: collision with root package name */
    private final AtomicBoolean f2055m = new AtomicBoolean(false);

    /* compiled from: source */
    class a extends TypeToken<ConcurrentHashMap<Integer, AppIdInfo>> {
        a(e eVar) {
        }
    }

    /* compiled from: source */
    class b extends TypeToken<ConcurrentHashMap<Integer, AppIdInfo>> {
        b(e eVar) {
        }
    }

    private e(Context context) {
        this.f2052j = context;
        this.f2050h = new CopyOnWriteArrayList();
        j();
        Handler handler = this.f2043a;
        if (handler != null) {
            handler.sendEmptyMessage(200);
        }
    }

    public static e a(Context context) {
        if (f2042n == null) {
            synchronized (e.class) {
                try {
                    if (f2042n == null) {
                        f2042n = new e(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f2042n;
    }

    private void c(int i11, AppIdInfo appIdInfo) {
        if (b.q(this.f2052j)) {
            b.i("onOdidRequestRetry");
            appIdInfo.retryTimes++;
            long j11 = appIdInfo.retryRequestDelay;
            if (j11 == 0) {
                appIdInfo.retryRequestDelay = 3000;
            } else {
                appIdInfo.retryRequestDelay = Math.min((j11 * 2) + 1000, 600000);
            }
            Message obtain = Message.obtain(this.f2043a, 303);
            obtain.obj = appIdInfo;
            obtain.arg1 = i11;
            this.f2043a.sendMessageDelayed(obtain, appIdInfo.retryRequestDelay);
        }
    }

    private void d(Message message) {
        if (b.q(this.f2052j)) {
            long j11 = this.f2047e;
            if (j11 == 0) {
                this.f2047e = 3000;
            } else {
                this.f2047e = Math.min((j11 * 2) + 1000, 600000);
            }
            this.f2043a.sendMessageDelayed(message, this.f2047e);
        }
    }

    private void f(String str) {
        b.i("onFpPostComplete");
        this.f2048f = System.currentTimeMillis();
        try {
            n00.b b11 = n00.b.b(this.f2052j);
            b11.c("last_post_time", Long.valueOf(this.f2048f / 1000).intValue());
            if (!TextUtils.isEmpty(str)) {
                b11.d("fp_hash", str);
            }
        } catch (Exception e11) {
            b.m(Log.getStackTraceString(e11));
        }
    }

    private void g(String str, int i11, AppIdInfo appIdInfo) {
        b.i("onOdidRequestComplete appId : " + i11);
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.optInt("code", 0);
            String optString = jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE, "");
            long optLong = jSONObject.optLong(EventConstants.KEY_TIME, 0);
            appIdInfo.odid = jSONObject.optString("odid", "");
            appIdInfo.retryTimes = 0;
            appIdInfo.retryRequestDelay = 0;
            appIdInfo.lastRequestTime = System.currentTimeMillis();
            long j11 = optLong * 1000;
            appIdInfo.waitTime = j11;
            appIdInfo.msg = optString;
            n00.b b11 = n00.b.b(this.f2052j);
            String json = new Gson().toJson((Object) this.f2054l, new b(this).getType());
            b.i("appIdInfoListJson : " + json);
            b11.g("appid_info_list", json);
            Message obtain = Message.obtain(this.f2043a, 303);
            obtain.obj = appIdInfo;
            obtain.arg1 = i11;
            this.f2043a.sendMessageDelayed(obtain, j11);
        } catch (Exception e11) {
            b.m(Log.getStackTraceString(e11));
        }
    }

    private void j() {
        if (this.f2051i.tryLock()) {
            try {
                Handler handler = this.f2043a;
                if (handler != null) {
                    if (this.f2044b != null) {
                        if (handler.hasMessages(201)) {
                            this.f2043a.removeMessages(201);
                        }
                        this.f2051i.unlock();
                    }
                }
                HandlerThread handlerThread = new HandlerThread("OneID Worker", 10);
                this.f2044b = handlerThread;
                handlerThread.start();
                this.f2043a = new Handler(this.f2044b.getLooper(), this);
            } catch (Exception e11) {
                b.m(Log.getStackTraceString(e11));
            } catch (Throwable th2) {
                this.f2051i.unlock();
                throw th2;
            }
            this.f2051i.unlock();
        }
    }

    private void k() {
        ConcurrentHashMap concurrentHashMap = this.f2054l;
        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
            String h11 = n00.b.b(this.f2052j).h("appid_info_list");
            if (!TextUtils.isEmpty(h11)) {
                b.i("AppId Records : " + h11);
                try {
                    this.f2054l = (ConcurrentHashMap) new Gson().fromJson(h11, new a(this).getType());
                } catch (Exception e11) {
                    b.m(Log.getStackTraceString(e11));
                }
            }
            if (this.f2054l == null) {
                this.f2054l = new ConcurrentHashMap();
            }
        }
    }

    public void b(int i11) {
        b.i("Check appId record : " + i11);
        HandlerThread handlerThread = this.f2044b;
        if (handlerThread != null && handlerThread.isAlive()) {
            Message obtain = Message.obtain(this.f2043a, Sdk$SDKError.Reason.AD_EXPIRED_VALUE);
            obtain.obj = Integer.valueOf(i11);
            if (this.f2055m.get()) {
                this.f2043a.sendMessage(obtain);
            } else {
                this.f2043a.sendMessageDelayed(obtain, ((long) OneID.f2030d) * 1000);
            }
        }
    }

    public void e(IdChangeInfo idChangeInfo) {
        IdChangeInfo idChangeInfo2;
        b.i("onFpIdChanged type = " + idChangeInfo.id_type);
        List list = this.f2050h;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    idChangeInfo2 = null;
                    break;
                }
                idChangeInfo2 = (IdChangeInfo) it.next();
                if (idChangeInfo2.id_type.equals(idChangeInfo.id_type)) {
                    break;
                }
            }
            if (idChangeInfo2 != null) {
                this.f2050h.remove(idChangeInfo2);
            }
            this.f2050h.add(idChangeInfo);
        }
    }

    public String h() {
        try {
            GroupFpInfo groupFpInfo = this.f2045c;
            if (groupFpInfo != null) {
                return groupFpInfo.vaid;
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Can't wrap try/catch for region: R(5:142|143|144|145|146) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:145:0x03b6 */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:134:0x0370=Splitter:B:134:0x0370, B:120:0x0313=Splitter:B:120:0x0313, B:145:0x03b6=Splitter:B:145:0x03b6} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean handleMessage(android.os.Message r18) {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            java.lang.String r2 = "oneid"
            java.lang.String r3 = "one_id_first_launch"
            r4 = 0
            int r5 = r0.what     // Catch:{ Exception -> 0x006a }
            r6 = 100
            r7 = 1000(0x3e8, double:4.94E-321)
            if (r5 == r6) goto L_0x04ba
            r2 = 200(0xc8, float:2.8E-43)
            r14 = 0
            r9 = 201(0xc9, float:2.82E-43)
            if (r5 == r2) goto L_0x037d
            if (r5 == r9) goto L_0x0356
            java.lang.String r2 = "code"
            r3 = 301(0x12d, float:4.22E-43)
            r10 = 302(0x12e, float:4.23E-43)
            r11 = 4
            java.lang.String r12 = " data = "
            java.lang.String r6 = "code = "
            java.lang.String r16 = "OneID disable or network unavailable"
            r13 = 303(0x12f, float:4.25E-43)
            switch(r5) {
                case 300: goto L_0x02cc;
                case 301: goto L_0x0238;
                case 302: goto L_0x0179;
                case 303: goto L_0x00dc;
                case 304: goto L_0x002f;
                default: goto L_0x002d;
            }
        L_0x002d:
            goto L_0x054a
        L_0x002f:
            java.lang.Object r0 = r0.obj     // Catch:{ Exception -> 0x006a }
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch:{ Exception -> 0x006a }
            int r2 = r0.intValue()     // Catch:{ Exception -> 0x006a }
            android.os.Handler r3 = r1.f2043a     // Catch:{ Exception -> 0x006a }
            r5 = 304(0x130, float:4.26E-43)
            r3.removeMessages(r5, r0)     // Catch:{ Exception -> 0x006a }
            boolean r3 = com.transsion.sdk.oneid.OneID.f2029c     // Catch:{ Exception -> 0x006a }
            if (r3 == 0) goto L_0x00d3
            android.content.Context r3 = r1.f2052j     // Catch:{ Exception -> 0x006a }
            boolean r3 = com.transsion.sdk.oneid.b.p(r3)     // Catch:{ Exception -> 0x006a }
            if (r3 != 0) goto L_0x004c
            goto L_0x00d3
        L_0x004c:
            r17.k()     // Catch:{ Exception -> 0x006a }
            java.util.concurrent.ConcurrentHashMap r3 = r1.f2054l     // Catch:{ Exception -> 0x006a }
            java.lang.Object r3 = r3.get(r0)     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.data.AppIdInfo r3 = (com.transsion.sdk.oneid.data.AppIdInfo) r3     // Catch:{ Exception -> 0x006a }
            if (r3 != 0) goto L_0x006d
            com.transsion.sdk.oneid.data.AppIdInfo r3 = new com.transsion.sdk.oneid.data.AppIdInfo     // Catch:{ Exception -> 0x006a }
            r3.<init>()     // Catch:{ Exception -> 0x006a }
            java.util.concurrent.ConcurrentHashMap r5 = r1.f2054l     // Catch:{ Exception -> 0x006a }
            r5.put(r0, r3)     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.data.OdIdInfo r0 = r1.f2053k     // Catch:{ Exception -> 0x006a }
            if (r0 == 0) goto L_0x006d
            r0.appid = r2     // Catch:{ Exception -> 0x006a }
            goto L_0x006d
        L_0x006a:
            r0 = move-exception
            goto L_0x0543
        L_0x006d:
            android.os.Handler r0 = r1.f2043a     // Catch:{ Exception -> 0x006a }
            android.os.Message r0 = android.os.Message.obtain(r0, r13)     // Catch:{ Exception -> 0x006a }
            r0.arg1 = r2     // Catch:{ Exception -> 0x006a }
            r0.obj = r3     // Catch:{ Exception -> 0x006a }
            long r5 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x006a }
            n00.l r7 = n00.l.d()     // Catch:{ Exception -> 0x006a }
            java.lang.String r7 = r7.c()     // Catch:{ Exception -> 0x006a }
            boolean r7 = com.transsion.gslb.GslbSdk.isInitSuccess(r7)     // Catch:{ Exception -> 0x006a }
            if (r7 == 0) goto L_0x008c
            r9 = 3000(0xbb8, double:1.482E-320)
            goto L_0x008e
        L_0x008c:
            r9 = 6000(0x1770, double:2.9644E-320)
        L_0x008e:
            long r7 = r3.lastRequestTime     // Catch:{ Exception -> 0x006a }
            int r11 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r11 < 0) goto L_0x00a3
            long r11 = r5 - r7
            long r14 = r3.waitTime     // Catch:{ Exception -> 0x006a }
            int r11 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r11 < 0) goto L_0x009d
            goto L_0x00a3
        L_0x009d:
            long r7 = r7 + r14
            long r7 = r7 - r5
            long r9 = java.lang.Math.max(r7, r9)     // Catch:{ Exception -> 0x006a }
        L_0x00a3:
            android.os.Handler r5 = r1.f2043a     // Catch:{ Exception -> 0x006a }
            boolean r3 = r5.hasMessages(r13, r3)     // Catch:{ Exception -> 0x006a }
            if (r3 != 0) goto L_0x054a
            android.os.Handler r3 = r1.f2043a     // Catch:{ Exception -> 0x006a }
            r3.sendMessageDelayed(r0, r9)     // Catch:{ Exception -> 0x006a }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x006a }
            r0.<init>()     // Catch:{ Exception -> 0x006a }
            java.lang.String r3 = "Appid : "
            r0.append(r3)     // Catch:{ Exception -> 0x006a }
            r0.append(r2)     // Catch:{ Exception -> 0x006a }
            java.lang.String r2 = " delay "
            r0.append(r2)     // Catch:{ Exception -> 0x006a }
            r0.append(r9)     // Catch:{ Exception -> 0x006a }
            java.lang.String r2 = " ms refresh odid "
            r0.append(r2)     // Catch:{ Exception -> 0x006a }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.b.i(r0)     // Catch:{ Exception -> 0x006a }
            goto L_0x054a
        L_0x00d3:
            com.transsion.sdk.oneid.b.i(r16)     // Catch:{ Exception -> 0x006a }
            android.os.Handler r0 = r1.f2043a     // Catch:{ Exception -> 0x006a }
            r0.sendEmptyMessage(r9)     // Catch:{ Exception -> 0x006a }
            return r4
        L_0x00dc:
            java.lang.String r2 = "-->WHAT_REQUEST_ODID"
            com.transsion.sdk.oneid.b.i(r2)     // Catch:{ Exception -> 0x006a }
            int r2 = r0.arg1     // Catch:{ Exception -> 0x006a }
            java.lang.Object r0 = r0.obj     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.data.AppIdInfo r0 = (com.transsion.sdk.oneid.data.AppIdInfo) r0     // Catch:{ Exception -> 0x006a }
            android.os.Handler r3 = r1.f2043a     // Catch:{ Exception -> 0x006a }
            r3.removeMessages(r13, r0)     // Catch:{ Exception -> 0x006a }
            boolean r3 = com.transsion.sdk.oneid.OneID.f2029c     // Catch:{ Exception -> 0x006a }
            if (r3 == 0) goto L_0x0170
            android.content.Context r3 = r1.f2052j     // Catch:{ Exception -> 0x006a }
            boolean r3 = com.transsion.sdk.oneid.b.p(r3)     // Catch:{ Exception -> 0x006a }
            if (r3 != 0) goto L_0x00fa
            goto L_0x0170
        L_0x00fa:
            com.transsion.sdk.oneid.data.OdIdInfo r3 = r1.f2053k     // Catch:{ Exception -> 0x006a }
            if (r3 == 0) goto L_0x054a
            r3.appid = r2     // Catch:{ Exception -> 0x006a }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x006a }
            r3.<init>()     // Catch:{ Exception -> 0x006a }
            java.lang.String r5 = "--> mOdidInfo set appID :"
            r3.append(r5)     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.data.OdIdInfo r5 = r1.f2053k     // Catch:{ Exception -> 0x006a }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x006a }
            r3.append(r5)     // Catch:{ Exception -> 0x006a }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.b.i(r3)     // Catch:{ Exception -> 0x006a }
            n00.j r3 = new n00.j     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.data.OdIdInfo r5 = r1.f2053k     // Catch:{ Exception -> 0x006a }
            r3.<init>(r5)     // Catch:{ Exception -> 0x006a }
            n00.i r3 = r3.a()     // Catch:{ Exception -> 0x006a }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x006a }
            r5.<init>()     // Catch:{ Exception -> 0x006a }
            r5.append(r6)     // Catch:{ Exception -> 0x006a }
            int r6 = r3.f78251a     // Catch:{ Exception -> 0x006a }
            r5.append(r6)     // Catch:{ Exception -> 0x006a }
            r5.append(r12)     // Catch:{ Exception -> 0x006a }
            java.lang.Object r6 = r3.f78252b     // Catch:{ Exception -> 0x006a }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x006a }
            r5.append(r6)     // Catch:{ Exception -> 0x006a }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.b.i(r5)     // Catch:{ Exception -> 0x006a }
            int r5 = r3.f78251a     // Catch:{ Exception -> 0x006a }
            if (r5 != 0) goto L_0x0150
            java.lang.Object r3 = r3.f78252b     // Catch:{ Exception -> 0x006a }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x006a }
            r1.g(r3, r2, r0)     // Catch:{ Exception -> 0x006a }
            goto L_0x054a
        L_0x0150:
            r3 = 3
            if (r5 != r3) goto L_0x0169
            java.lang.String r3 = "onOdidRequestGatewayError"
            com.transsion.sdk.oneid.b.i(r3)     // Catch:{ Exception -> 0x006a }
            android.os.Handler r3 = r1.f2043a     // Catch:{ Exception -> 0x006a }
            android.os.Message r3 = android.os.Message.obtain(r3, r13)     // Catch:{ Exception -> 0x006a }
            r3.obj = r0     // Catch:{ Exception -> 0x006a }
            r3.arg1 = r2     // Catch:{ Exception -> 0x006a }
            android.os.Handler r0 = r1.f2043a     // Catch:{ Exception -> 0x006a }
            r0.sendMessageDelayed(r3, r7)     // Catch:{ Exception -> 0x006a }
            goto L_0x054a
        L_0x0169:
            if (r5 == r11) goto L_0x054a
            r1.c(r2, r0)     // Catch:{ Exception -> 0x006a }
            goto L_0x054a
        L_0x0170:
            com.transsion.sdk.oneid.b.i(r16)     // Catch:{ Exception -> 0x006a }
            android.os.Handler r0 = r1.f2043a     // Catch:{ Exception -> 0x006a }
            r0.sendEmptyMessage(r9)     // Catch:{ Exception -> 0x006a }
            return r4
        L_0x0179:
            java.lang.String r3 = "-->WHAT_POST_ID_CHANGE"
            com.transsion.sdk.oneid.b.i(r3)     // Catch:{ Exception -> 0x006a }
            android.os.Handler r3 = r1.f2043a     // Catch:{ Exception -> 0x006a }
            r3.removeMessages(r10)     // Catch:{ Exception -> 0x006a }
            java.lang.Object r0 = r0.obj     // Catch:{ Exception -> 0x006a }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x006a }
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ Exception -> 0x006a }
            r3.<init>()     // Catch:{ Exception -> 0x006a }
            java.util.List r5 = r1.f2050h     // Catch:{ Exception -> 0x006a }
            java.util.Iterator r5 = r5.iterator()     // Catch:{ Exception -> 0x006a }
        L_0x0192:
            boolean r7 = r5.hasNext()     // Catch:{ Exception -> 0x006a }
            if (r7 == 0) goto L_0x01aa
            java.lang.Object r7 = r5.next()     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.data.IdChangeInfo r7 = (com.transsion.sdk.oneid.data.IdChangeInfo) r7     // Catch:{ Exception -> 0x006a }
            java.lang.String r8 = r7.pre_id     // Catch:{ Exception -> 0x006a }
            boolean r8 = android.text.TextUtils.isEmpty(r8)     // Catch:{ Exception -> 0x006a }
            if (r8 != 0) goto L_0x0192
            r3.add(r7)     // Catch:{ Exception -> 0x006a }
            goto L_0x0192
        L_0x01aa:
            int r5 = r3.size()     // Catch:{ Exception -> 0x006a }
            if (r5 <= 0) goto L_0x021f
            n00.h r5 = new n00.h     // Catch:{ Exception -> 0x0207 }
            r5.<init>(r3)     // Catch:{ Exception -> 0x0207 }
            n00.i r3 = r5.a()     // Catch:{ Exception -> 0x0207 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0207 }
            r5.<init>()     // Catch:{ Exception -> 0x0207 }
            r5.append(r6)     // Catch:{ Exception -> 0x0207 }
            int r6 = r3.f78251a     // Catch:{ Exception -> 0x0207 }
            r5.append(r6)     // Catch:{ Exception -> 0x0207 }
            r5.append(r12)     // Catch:{ Exception -> 0x0207 }
            java.lang.Object r6 = r3.f78252b     // Catch:{ Exception -> 0x0207 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x0207 }
            r5.append(r6)     // Catch:{ Exception -> 0x0207 }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x0207 }
            com.transsion.sdk.oneid.b.i(r5)     // Catch:{ Exception -> 0x0207 }
            int r5 = r3.f78251a     // Catch:{ Exception -> 0x0207 }
            if (r5 != 0) goto L_0x0209
            r1.f2047e = r14     // Catch:{ Exception -> 0x0207 }
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ Exception -> 0x01fd }
            java.lang.Object r3 = r3.f78252b     // Catch:{ Exception -> 0x01fd }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x01fd }
            r5.<init>(r3)     // Catch:{ Exception -> 0x01fd }
            int r2 = r5.optInt(r2, r4)     // Catch:{ Exception -> 0x01fd }
            if (r2 != 0) goto L_0x054a
            android.content.Context r2 = r1.f2052j     // Catch:{ Exception -> 0x01fd }
            java.util.List r3 = r1.f2050h     // Catch:{ Exception -> 0x01fd }
            com.transsion.sdk.oneid.b.h(r2, r3)     // Catch:{ Exception -> 0x01fd }
            java.util.List r2 = r1.f2050h     // Catch:{ Exception -> 0x01fd }
            r2.clear()     // Catch:{ Exception -> 0x01fd }
            r1.f(r0)     // Catch:{ Exception -> 0x01fd }
            goto L_0x054a
        L_0x01fd:
            r0 = move-exception
            java.lang.String r0 = android.util.Log.getStackTraceString(r0)     // Catch:{ Exception -> 0x0207 }
            com.transsion.sdk.oneid.b.m(r0)     // Catch:{ Exception -> 0x0207 }
            goto L_0x054a
        L_0x0207:
            r0 = move-exception
            goto L_0x0216
        L_0x0209:
            if (r5 == r11) goto L_0x054a
            android.os.Handler r2 = r1.f2043a     // Catch:{ Exception -> 0x0207 }
            android.os.Message r0 = android.os.Message.obtain(r2, r10, r0)     // Catch:{ Exception -> 0x0207 }
            r1.d(r0)     // Catch:{ Exception -> 0x0207 }
            goto L_0x054a
        L_0x0216:
            java.lang.String r0 = android.util.Log.getStackTraceString(r0)     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.b.m(r0)     // Catch:{ Exception -> 0x006a }
            goto L_0x054a
        L_0x021f:
            java.util.List r2 = r1.f2050h     // Catch:{ Exception -> 0x006a }
            int r2 = r2.size()     // Catch:{ Exception -> 0x006a }
            if (r2 <= 0) goto L_0x0233
            android.content.Context r2 = r1.f2052j     // Catch:{ Exception -> 0x006a }
            java.util.List r3 = r1.f2050h     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.b.h(r2, r3)     // Catch:{ Exception -> 0x006a }
            java.util.List r2 = r1.f2050h     // Catch:{ Exception -> 0x006a }
            r2.clear()     // Catch:{ Exception -> 0x006a }
        L_0x0233:
            r1.f(r0)     // Catch:{ Exception -> 0x006a }
            goto L_0x054a
        L_0x0238:
            java.lang.String r5 = "-->WHAT_POST_FP_DATA"
            com.transsion.sdk.oneid.b.i(r5)     // Catch:{ Exception -> 0x006a }
            android.os.Handler r5 = r1.f2043a     // Catch:{ Exception -> 0x006a }
            r5.removeMessages(r3)     // Catch:{ Exception -> 0x006a }
            boolean r5 = com.transsion.sdk.oneid.OneID.f2029c     // Catch:{ Exception -> 0x006a }
            if (r5 == 0) goto L_0x02c1
            android.content.Context r5 = r1.f2052j     // Catch:{ Exception -> 0x006a }
            boolean r5 = com.transsion.sdk.oneid.b.p(r5)     // Catch:{ Exception -> 0x006a }
            if (r5 != 0) goto L_0x024f
            goto L_0x02c1
        L_0x024f:
            java.lang.Object r0 = r0.obj     // Catch:{ Exception -> 0x006a }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x006a }
            n00.g r5 = new n00.g     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.data.GroupFpInfo r7 = r1.f2045c     // Catch:{ Exception -> 0x006a }
            r5.<init>(r7)     // Catch:{ Exception -> 0x006a }
            n00.i r5 = r5.a()     // Catch:{ Exception -> 0x006a }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x006a }
            r7.<init>()     // Catch:{ Exception -> 0x006a }
            r7.append(r6)     // Catch:{ Exception -> 0x006a }
            int r6 = r5.f78251a     // Catch:{ Exception -> 0x006a }
            r7.append(r6)     // Catch:{ Exception -> 0x006a }
            r7.append(r12)     // Catch:{ Exception -> 0x006a }
            java.lang.Object r6 = r5.f78252b     // Catch:{ Exception -> 0x006a }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x006a }
            r7.append(r6)     // Catch:{ Exception -> 0x006a }
            java.lang.String r6 = r7.toString()     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.b.i(r6)     // Catch:{ Exception -> 0x006a }
            int r6 = r5.f78251a     // Catch:{ Exception -> 0x006a }
            if (r6 != 0) goto L_0x02b4
            r1.f2047e = r14     // Catch:{ Exception -> 0x006a }
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ Exception -> 0x029e }
            java.lang.Object r5 = r5.f78252b     // Catch:{ Exception -> 0x029e }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x029e }
            r3.<init>(r5)     // Catch:{ Exception -> 0x029e }
            int r2 = r3.optInt(r2, r4)     // Catch:{ Exception -> 0x029e }
            if (r2 != 0) goto L_0x054a
            java.util.List r2 = r1.f2050h     // Catch:{ Exception -> 0x029e }
            boolean r2 = r2.isEmpty()     // Catch:{ Exception -> 0x029e }
            if (r2 == 0) goto L_0x02a0
            r1.f(r0)     // Catch:{ Exception -> 0x029e }
            goto L_0x054a
        L_0x029e:
            r0 = move-exception
            goto L_0x02ab
        L_0x02a0:
            android.os.Handler r2 = r1.f2043a     // Catch:{ Exception -> 0x029e }
            android.os.Message r0 = android.os.Message.obtain(r2, r10, r0)     // Catch:{ Exception -> 0x029e }
            r0.sendToTarget()     // Catch:{ Exception -> 0x029e }
            goto L_0x054a
        L_0x02ab:
            java.lang.String r0 = android.util.Log.getStackTraceString(r0)     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.b.m(r0)     // Catch:{ Exception -> 0x006a }
            goto L_0x054a
        L_0x02b4:
            if (r6 == r11) goto L_0x054a
            android.os.Handler r2 = r1.f2043a     // Catch:{ Exception -> 0x006a }
            android.os.Message r0 = android.os.Message.obtain(r2, r3, r0)     // Catch:{ Exception -> 0x006a }
            r1.d(r0)     // Catch:{ Exception -> 0x006a }
            goto L_0x054a
        L_0x02c1:
            com.transsion.sdk.oneid.b.i(r16)     // Catch:{ Exception -> 0x006a }
            r1.f2047e = r14     // Catch:{ Exception -> 0x006a }
            android.os.Handler r0 = r1.f2043a     // Catch:{ Exception -> 0x006a }
            r0.sendEmptyMessage(r9)     // Catch:{ Exception -> 0x006a }
            return r4
        L_0x02cc:
            java.lang.String r0 = "-->WHAT_POST_FP_HASH"
            com.transsion.sdk.oneid.b.i(r0)     // Catch:{ Exception -> 0x006a }
            android.os.Handler r0 = r1.f2043a     // Catch:{ Exception -> 0x006a }
            r2 = 300(0x12c, float:4.2E-43)
            r0.removeMessages(r2)     // Catch:{ Exception -> 0x006a }
            boolean r0 = com.transsion.sdk.oneid.OneID.f2029c     // Catch:{ Exception -> 0x006a }
            if (r0 == 0) goto L_0x034b
            android.content.Context r0 = r1.f2052j     // Catch:{ Exception -> 0x006a }
            boolean r0 = com.transsion.sdk.oneid.b.p(r0)     // Catch:{ Exception -> 0x006a }
            if (r0 != 0) goto L_0x02e5
            goto L_0x034b
        L_0x02e5:
            n00.l r0 = n00.l.d()     // Catch:{ Exception -> 0x006a }
            java.lang.String r0 = r0.c()     // Catch:{ Exception -> 0x006a }
            boolean r0 = com.transsion.gslb.GslbSdk.isInitSuccess(r0)     // Catch:{ Exception -> 0x006a }
            if (r0 != 0) goto L_0x0304
            java.lang.String r0 = "GslbSdk new domain is not ready"
            com.transsion.sdk.oneid.b.i(r0)     // Catch:{ Exception -> 0x006a }
            android.os.Handler r0 = r1.f2043a     // Catch:{ Exception -> 0x006a }
            r2 = 300(0x12c, float:4.2E-43)
            android.os.Message r0 = android.os.Message.obtain(r0, r2)     // Catch:{ Exception -> 0x006a }
            r1.d(r0)     // Catch:{ Exception -> 0x006a }
            return r4
        L_0x0304:
            android.content.Context r0 = r1.f2052j     // Catch:{ Exception -> 0x0311 }
            n00.b r0 = n00.b.b(r0)     // Catch:{ Exception -> 0x0311 }
            java.lang.String r2 = "fp_hash"
            java.lang.String r0 = r0.f(r2)     // Catch:{ Exception -> 0x0311 }
            goto L_0x0313
        L_0x0311:
            java.lang.String r0 = ""
        L_0x0313:
            com.transsion.sdk.oneid.data.GroupHashInfo r2 = r1.f2046d     // Catch:{ Exception -> 0x006a }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x006a }
            java.lang.String r2 = com.transsion.sdk.oneid.b.g(r2)     // Catch:{ Exception -> 0x006a }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x006a }
            r5.<init>()     // Catch:{ Exception -> 0x006a }
            r5.append(r0)     // Catch:{ Exception -> 0x006a }
            java.lang.String r6 = " vs "
            r5.append(r6)     // Catch:{ Exception -> 0x006a }
            r5.append(r2)     // Catch:{ Exception -> 0x006a }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.b.i(r5)     // Catch:{ Exception -> 0x006a }
            boolean r0 = android.text.TextUtils.equals(r0, r2)     // Catch:{ Exception -> 0x006a }
            if (r0 != 0) goto L_0x0345
            android.os.Handler r0 = r1.f2043a     // Catch:{ Exception -> 0x006a }
            android.os.Message r0 = android.os.Message.obtain(r0, r3, r2)     // Catch:{ Exception -> 0x006a }
            r0.sendToTarget()     // Catch:{ Exception -> 0x006a }
            goto L_0x054a
        L_0x0345:
            r2 = 0
            r1.f(r2)     // Catch:{ Exception -> 0x006a }
            goto L_0x054a
        L_0x034b:
            com.transsion.sdk.oneid.b.i(r16)     // Catch:{ Exception -> 0x006a }
            r1.f2047e = r14     // Catch:{ Exception -> 0x006a }
            android.os.Handler r0 = r1.f2043a     // Catch:{ Exception -> 0x006a }
            r0.sendEmptyMessage(r9)     // Catch:{ Exception -> 0x006a }
            return r4
        L_0x0356:
            java.lang.String r0 = "-->WHAT_QUIT"
            com.transsion.sdk.oneid.b.i(r0)     // Catch:{ Exception -> 0x006a }
            java.util.concurrent.locks.ReentrantLock r0 = r1.f2051i     // Catch:{ Exception -> 0x006a }
            boolean r0 = r0.tryLock()     // Catch:{ Exception -> 0x006a }
            if (r0 == 0) goto L_0x054a
            android.os.HandlerThread r0 = r1.f2044b     // Catch:{ all -> 0x036e }
            if (r0 == 0) goto L_0x0370
            r0.quit()     // Catch:{ all -> 0x036e }
            r2 = 0
            r1.f2044b = r2     // Catch:{ all -> 0x036e }
            goto L_0x0370
        L_0x036e:
            r0 = move-exception
            goto L_0x0377
        L_0x0370:
            java.util.concurrent.locks.ReentrantLock r0 = r1.f2051i     // Catch:{ Exception -> 0x006a }
            r0.unlock()     // Catch:{ Exception -> 0x006a }
            goto L_0x054a
        L_0x0377:
            java.util.concurrent.locks.ReentrantLock r2 = r1.f2051i     // Catch:{ Exception -> 0x006a }
            r2.unlock()     // Catch:{ Exception -> 0x006a }
            throw r0     // Catch:{ Exception -> 0x006a }
        L_0x037d:
            com.transsion.sdk.oneid.b.o()     // Catch:{ Exception -> 0x006a }
            android.content.Context r0 = r1.f2052j     // Catch:{ Exception -> 0x006a }
            n00.b r0 = n00.b.b(r0)     // Catch:{ Exception -> 0x006a }
            java.lang.String r0 = r0.h(r3)     // Catch:{ Exception -> 0x006a }
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x006a }
            if (r0 == 0) goto L_0x03c7
            int r0 = com.transsion.sdk.oneid.OneID.f2030d     // Catch:{ Exception -> 0x006a }
            if (r0 <= 0) goto L_0x03c7
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x006a }
            r0.<init>()     // Catch:{ Exception -> 0x006a }
            java.lang.String r2 = "First launch delay "
            r0.append(r2)     // Catch:{ Exception -> 0x006a }
            int r2 = com.transsion.sdk.oneid.OneID.f2030d     // Catch:{ Exception -> 0x006a }
            r0.append(r2)     // Catch:{ Exception -> 0x006a }
            java.lang.String r2 = " sec init"
            r0.append(r2)     // Catch:{ Exception -> 0x006a }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.b.i(r0)     // Catch:{ Exception -> 0x006a }
            int r0 = com.transsion.sdk.oneid.OneID.f2030d     // Catch:{ InterruptedException -> 0x03b6 }
            long r5 = (long) r0     // Catch:{ InterruptedException -> 0x03b6 }
            long r5 = r5 * r7
            java.lang.Thread.sleep(r5)     // Catch:{ InterruptedException -> 0x03b6 }
        L_0x03b6:
            android.content.Context r0 = r1.f2052j     // Catch:{ Exception -> 0x006a }
            n00.b r0 = n00.b.b(r0)     // Catch:{ Exception -> 0x006a }
            long r5 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x006a }
            java.lang.String r2 = java.lang.String.valueOf(r5)     // Catch:{ Exception -> 0x006a }
            r0.g(r3, r2)     // Catch:{ Exception -> 0x006a }
        L_0x03c7:
            java.lang.String r0 = "-->WHAT_INIT 2.0.2.1"
            com.transsion.sdk.oneid.b.i(r0)     // Catch:{ Exception -> 0x006a }
            android.content.Context r0 = r1.f2052j     // Catch:{ Exception -> 0x006a }
            android.content.res.Resources r0 = r0.getResources()     // Catch:{ Exception -> 0x006a }
            int r2 = com.transsion.sdk.oneid.R$string.oneid_process_name     // Catch:{ Exception -> 0x006a }
            java.lang.String r0 = r0.getString(r2)     // Catch:{ Exception -> 0x006a }
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x006a }
            if (r2 == 0) goto L_0x03e4
            android.content.Context r0 = r1.f2052j     // Catch:{ Exception -> 0x006a }
            java.lang.String r0 = r0.getPackageName()     // Catch:{ Exception -> 0x006a }
        L_0x03e4:
            android.content.Context r2 = r1.f2052j     // Catch:{ Exception -> 0x006a }
            java.lang.String r2 = com.transsion.sdk.oneid.b.k(r2)     // Catch:{ Exception -> 0x006a }
            boolean r0 = android.text.TextUtils.equals(r0, r2)     // Catch:{ Exception -> 0x006a }
            if (r0 != 0) goto L_0x03fb
            java.lang.String r0 = "Only works in the main process"
            com.transsion.sdk.oneid.b.i(r0)     // Catch:{ Exception -> 0x006a }
            android.os.Handler r0 = r1.f2043a     // Catch:{ Exception -> 0x006a }
            r0.sendEmptyMessageDelayed(r9, r7)     // Catch:{ Exception -> 0x006a }
            return r4
        L_0x03fb:
            com.transsion.sdk.oneid.c r0 = r1.f2049g     // Catch:{ Exception -> 0x0418 }
            if (r0 != 0) goto L_0x0420
            com.transsion.sdk.oneid.c r0 = new com.transsion.sdk.oneid.c     // Catch:{ Exception -> 0x0418 }
            r0.<init>()     // Catch:{ Exception -> 0x0418 }
            r1.f2049g = r0     // Catch:{ Exception -> 0x0418 }
            android.content.IntentFilter r0 = new android.content.IntentFilter     // Catch:{ Exception -> 0x0418 }
            java.lang.String r2 = "android.net.conn.CONNECTIVITY_CHANGE"
            r0.<init>(r2)     // Catch:{ Exception -> 0x0418 }
            android.content.Context r2 = r1.f2052j     // Catch:{ Exception -> 0x0418 }
            com.transsion.sdk.oneid.c r3 = r1.f2049g     // Catch:{ Exception -> 0x0418 }
            android.os.Handler r5 = r1.f2043a     // Catch:{ Exception -> 0x0418 }
            r6 = 0
            r2.registerReceiver(r3, r0, r6, r5)     // Catch:{ Exception -> 0x0418 }
            goto L_0x0420
        L_0x0418:
            r0 = move-exception
            java.lang.String r0 = android.util.Log.getStackTraceString(r0)     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.b.m(r0)     // Catch:{ Exception -> 0x006a }
        L_0x0420:
            android.content.Context r0 = r1.f2052j     // Catch:{ Exception -> 0x006a }
            java.lang.String r2 = "ire-oneid.shalltry.com"
            java.lang.String r3 = "oneid-dev-sg.shalltry.com"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3}     // Catch:{ Exception -> 0x006a }
            r3 = 0
            com.transsion.gslb.GslbSdk.init((android.content.Context) r0, (java.lang.String[]) r2, (com.transsion.gslb.GslbSdk.InitListener) r3)     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.data.GroupFpInfo r0 = new com.transsion.sdk.oneid.data.GroupFpInfo     // Catch:{ Exception -> 0x006a }
            android.content.Context r2 = r1.f2052j     // Catch:{ Exception -> 0x006a }
            r0.<init>(r2, r1)     // Catch:{ Exception -> 0x006a }
            r1.f2045c = r0     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.data.GroupHashInfo r2 = new com.transsion.sdk.oneid.data.GroupHashInfo     // Catch:{ Exception -> 0x006a }
            r2.<init>(r0)     // Catch:{ Exception -> 0x006a }
            r1.f2046d = r2     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.data.OdIdInfo r0 = new com.transsion.sdk.oneid.data.OdIdInfo     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.data.GroupFpInfo r2 = r1.f2045c     // Catch:{ Exception -> 0x006a }
            r0.<init>(r2)     // Catch:{ Exception -> 0x006a }
            r1.f2053k = r0     // Catch:{ Exception -> 0x006a }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x006a }
            r0.<init>()     // Catch:{ Exception -> 0x006a }
            java.lang.String r2 = "--> new OdidInfo "
            r0.append(r2)     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.data.OdIdInfo r2 = r1.f2053k     // Catch:{ Exception -> 0x006a }
            r0.append(r2)     // Catch:{ Exception -> 0x006a }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.b.i(r0)     // Catch:{ Exception -> 0x006a }
            long r2 = r1.f2048f     // Catch:{ Exception -> 0x006a }
            int r0 = (r2 > r14 ? 1 : (r2 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0473
            android.content.Context r0 = r1.f2052j     // Catch:{ Exception -> 0x006a }
            n00.b r0 = n00.b.b(r0)     // Catch:{ Exception -> 0x006a }
            java.lang.String r2 = "last_post_time"
            int r0 = r0.a(r2)     // Catch:{ Exception -> 0x006a }
            long r2 = (long) r0     // Catch:{ Exception -> 0x006a }
            long r2 = r2 * r7
            r1.f2048f = r2     // Catch:{ Exception -> 0x006a }
        L_0x0473:
            long r2 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x006a }
            long r5 = r1.f2048f     // Catch:{ Exception -> 0x006a }
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 < 0) goto L_0x048c
            long r2 = r2 - r5
            r5 = 86400000(0x5265c00, double:4.2687272E-316)
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 < 0) goto L_0x0486
            goto L_0x048c
        L_0x0486:
            java.lang.String r0 = "Post time not yet reached"
            com.transsion.sdk.oneid.b.i(r0)     // Catch:{ Exception -> 0x006a }
            goto L_0x04b2
        L_0x048c:
            android.os.Handler r0 = r1.f2043a     // Catch:{ Exception -> 0x006a }
            r2 = 300(0x12c, float:4.2E-43)
            boolean r0 = r0.hasMessages(r2)     // Catch:{ Exception -> 0x006a }
            if (r0 != 0) goto L_0x04b2
            android.os.Handler r0 = r1.f2043a     // Catch:{ Exception -> 0x006a }
            n00.l r2 = n00.l.d()     // Catch:{ Exception -> 0x006a }
            java.lang.String r2 = r2.c()     // Catch:{ Exception -> 0x006a }
            boolean r2 = com.transsion.gslb.GslbSdk.isInitSuccess(r2)     // Catch:{ Exception -> 0x006a }
            if (r2 == 0) goto L_0x04ab
            r2 = 300(0x12c, float:4.2E-43)
            r9 = 3000(0xbb8, double:1.482E-320)
            goto L_0x04af
        L_0x04ab:
            r2 = 300(0x12c, float:4.2E-43)
            r9 = 6000(0x1770, double:2.9644E-320)
        L_0x04af:
            r0.sendEmptyMessageDelayed(r2, r9)     // Catch:{ Exception -> 0x006a }
        L_0x04b2:
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.f2055m     // Catch:{ Exception -> 0x006a }
            r2 = 1
            r0.set(r2)     // Catch:{ Exception -> 0x006a }
            goto L_0x054a
        L_0x04ba:
            java.lang.String r3 = "-->WHAT_GET_PROP_RET"
            com.transsion.sdk.oneid.b.i(r3)     // Catch:{ Exception -> 0x006a }
            android.os.Bundle r0 = r18.getData()     // Catch:{ Exception -> 0x006a }
            java.lang.String r0 = r0.getString(r2)     // Catch:{ Exception -> 0x006a }
            boolean r3 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x006a }
            if (r3 != 0) goto L_0x054a
            java.lang.String r3 = "UNKNOWN"
            boolean r3 = android.text.TextUtils.equals(r0, r3)     // Catch:{ Exception -> 0x006a }
            if (r3 != 0) goto L_0x054a
            com.transsion.sdk.oneid.data.GroupFpInfo r3 = r1.f2045c     // Catch:{ Exception -> 0x006a }
            if (r3 == 0) goto L_0x054a
            com.transsion.sdk.oneid.data.UniqueIdInfo r3 = r3.dids     // Catch:{ Exception -> 0x006a }
            java.lang.String r3 = r3.tsid     // Catch:{ Exception -> 0x006a }
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x006a }
            if (r3 == 0) goto L_0x0517
            com.transsion.sdk.oneid.data.GroupFpInfo r3 = r1.f2045c     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.data.UniqueIdInfo r3 = r3.dids     // Catch:{ Exception -> 0x006a }
            r3.tsid = r0     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.data.GroupHashInfo r5 = r1.f2046d     // Catch:{ Exception -> 0x006a }
            r5.updateDidsHash(r3)     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.data.OdIdInfo r3 = r1.f2053k     // Catch:{ Exception -> 0x006a }
            r3.tsid = r0     // Catch:{ Exception -> 0x006a }
            android.content.Context r3 = r1.f2052j     // Catch:{ Exception -> 0x006a }
            n00.b r3 = n00.b.b(r3)     // Catch:{ Exception -> 0x006a }
            long r5 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x006a }
            long r5 = r5 / r7
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ Exception -> 0x006a }
            int r5 = r5.intValue()     // Catch:{ Exception -> 0x006a }
            r3.d(r2, r0)     // Catch:{ Exception -> 0x050e }
            java.lang.String r0 = "oneid_time"
            r3.c(r0, r5)     // Catch:{ Exception -> 0x050e }
            goto L_0x054a
        L_0x050e:
            r0 = move-exception
            java.lang.String r0 = android.util.Log.getStackTraceString(r0)     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.b.m(r0)     // Catch:{ Exception -> 0x006a }
            goto L_0x054a
        L_0x0517:
            com.transsion.sdk.oneid.data.GroupFpInfo r2 = r1.f2045c     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.data.UniqueIdInfo r2 = r2.dids     // Catch:{ Exception -> 0x006a }
            java.lang.String r2 = r2.tsid     // Catch:{ Exception -> 0x006a }
            boolean r2 = android.text.TextUtils.equals(r2, r0)     // Catch:{ Exception -> 0x006a }
            if (r2 != 0) goto L_0x054a
            com.transsion.sdk.oneid.data.IdChangeInfo r2 = new com.transsion.sdk.oneid.data.IdChangeInfo     // Catch:{ Exception -> 0x006a }
            java.lang.String r3 = "tsid"
            com.transsion.sdk.oneid.data.GroupFpInfo r5 = r1.f2045c     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.data.UniqueIdInfo r5 = r5.dids     // Catch:{ Exception -> 0x006a }
            java.lang.String r5 = r5.tsid     // Catch:{ Exception -> 0x006a }
            r2.<init>(r3, r5, r0)     // Catch:{ Exception -> 0x006a }
            r1.e(r2)     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.data.GroupFpInfo r2 = r1.f2045c     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.data.UniqueIdInfo r2 = r2.dids     // Catch:{ Exception -> 0x006a }
            r2.tsid = r0     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.data.GroupHashInfo r3 = r1.f2046d     // Catch:{ Exception -> 0x006a }
            r3.updateDidsHash(r2)     // Catch:{ Exception -> 0x006a }
            com.transsion.sdk.oneid.data.OdIdInfo r2 = r1.f2053k     // Catch:{ Exception -> 0x006a }
            r2.tsid = r0     // Catch:{ Exception -> 0x006a }
            goto L_0x054a
        L_0x0543:
            java.lang.String r0 = android.util.Log.getStackTraceString(r0)
            com.transsion.sdk.oneid.b.m(r0)
        L_0x054a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.sdk.oneid.e.handleMessage(android.os.Message):boolean");
    }

    public String i(int i11) {
        AppIdInfo appIdInfo;
        String str;
        ConcurrentHashMap concurrentHashMap = this.f2054l;
        if (concurrentHashMap == null || (appIdInfo = (AppIdInfo) concurrentHashMap.get(Integer.valueOf(i11))) == null || (str = appIdInfo.odid) == null) {
            return "";
        }
        return str;
    }

    public void l() {
        String str;
        if (b.q(this.f2052j)) {
            b.i("retry");
            long currentTimeMillis = System.currentTimeMillis();
            boolean z10 = OneID.f2029c;
            if (z10) {
                long j11 = this.f2048f;
                if (currentTimeMillis < j11 || currentTimeMillis - j11 >= 86400000) {
                    if (this.f2051i.tryLock()) {
                        try {
                            if (this.f2044b == null) {
                                j();
                            }
                        } finally {
                            this.f2051i.unlock();
                        }
                    }
                    Handler handler = this.f2043a;
                    if (handler != null) {
                        handler.removeCallbacksAndMessages((Object) null);
                        this.f2043a.sendEmptyMessage(200);
                        return;
                    }
                    return;
                }
            }
            if (z10) {
                str = "Post time not yet reached";
            } else {
                str = "OneID disable";
            }
            b.i(str);
        }
    }
}
