package com.transsion.athena.hatnea;

import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.transsion.api.gateway.utils.SafeStringUtils;
import com.transsion.athena.config.data.model.TidConfigBean;
import com.transsion.athena.config.data.model.anehat;
import com.transsion.athena.data.AppIdData;
import com.transsion.athena.data.enatha;
import com.transsion.athena.ehatna.aethna;
import com.transsion.athena.hatnea.aatnhe;
import com.transsion.ga.AthenaAnalytics;
import com.transsion.ga.anateh;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import k4.a;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: source */
public class hatnea extends enatha {

    /* renamed from: c  reason: collision with root package name */
    private final boolean f52085c;

    /* renamed from: d  reason: collision with root package name */
    private final String f52086d;

    /* renamed from: e  reason: collision with root package name */
    private final List<AppIdData> f52087e;

    /* renamed from: f  reason: collision with root package name */
    private final SparseArray<String> f52088f;

    /* renamed from: g  reason: collision with root package name */
    boolean f52089g = false;

    /* compiled from: source */
    static class athena {

        /* renamed from: a  reason: collision with root package name */
        public byte[] f52090a;

        /* renamed from: b  reason: collision with root package name */
        public int f52091b;

        /* renamed from: c  reason: collision with root package name */
        public List<Integer> f52092c;

        private athena(byte[] bArr, int i11, List<Integer> list, int i12) {
            this.f52090a = bArr;
            this.f52091b = i11;
            this.f52092c = list;
        }

        public static athena a(byte[] bArr, int i11, List<Integer> list, int i12) {
            return new athena(bArr, i11, list, i12);
        }
    }

    public hatnea(Handler handler, String str, @NonNull List<AppIdData> list, boolean z10, @NonNull SparseArray<String> sparseArray) {
        super(handler);
        this.f52086d = str;
        this.f52087e = list;
        this.f52085c = z10;
        this.f52088f = sparseArray;
    }

    public void a() {
        long a11 = aethna.b().a(System.currentTimeMillis(), SystemClock.elapsedRealtime());
        Iterator<AppIdData> it = this.f52087e.iterator();
        int i11 = 0;
        AppIdData appIdData = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AppIdData next = it.next();
            if (!TextUtils.isEmpty(next.f1585c) && TextUtils.equals(next.f1588f, this.f52086d)) {
                if (appIdData == null) {
                    i11++;
                    appIdData = next;
                } else if (!TextUtils.equals(appIdData.f1585c, next.f1585c)) {
                    i11++;
                    break;
                }
            }
        }
        if (i11 != 1) {
            if (i11 > 1) {
                ArrayList arrayList = new ArrayList();
                for (AppIdData next2 : this.f52087e) {
                    if (!TextUtils.isEmpty(next2.f1585c) && TextUtils.equals(next2.f1588f, this.f52086d)) {
                        arrayList.add(next2);
                    }
                }
                com.transsion.athena.data.anateh.aethna.a(AthenaAnalytics.J()).a((List<AppIdData>) arrayList);
            }
            appIdData = null;
        }
        long e11 = ((long) com.transsion.athena.aethna.athena.c().e()) * 1000;
        if (appIdData != null) {
            Pair<String, List<AppIdData>> a12 = a(0, appIdData.f1585c);
            List list = (List) a12.second;
            if (anehat.b((Collection<?>) list)) {
                a(list, (String) a12.first, a11, e11, appIdData.f1586d);
                return;
            }
            return;
        }
        Pair<String, List<AppIdData>> a13 = a(a11, (String) null);
        String str = (String) a13.first;
        List list2 = (List) a13.second;
        if (anehat.b((Collection<?>) list2)) {
            a(list2, str, a11, e11, 0);
        }
    }

    /* access modifiers changed from: protected */
    public String c() {
        if (TextUtils.isEmpty(this.f52086d)) {
            return "Default";
        }
        try {
            String[] split = this.f52086d.split("//");
            if (split.length > 0) {
                return split[1].split("\\.")[0];
            }
        } catch (Exception e11) {
            com.transsion.athena.taaneh.aethna.b("get domain exception : %s", e11.getMessage());
        }
        return "Default";
    }

    /* JADX WARNING: type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:323:0x0577  */
    /* JADX WARNING: Removed duplicated region for block: B:324:0x057c  */
    /* JADX WARNING: Removed duplicated region for block: B:327:0x058a  */
    /* JADX WARNING: Removed duplicated region for block: B:342:0x05e1 A[Catch:{ Exception -> 0x0613 }] */
    /* JADX WARNING: Removed duplicated region for block: B:354:0x061d A[SYNTHETIC, Splitter:B:354:0x061d] */
    /* JADX WARNING: Removed duplicated region for block: B:359:0x0632  */
    /* JADX WARNING: Removed duplicated region for block: B:376:0x069a A[SYNTHETIC, Splitter:B:376:0x069a] */
    /* JADX WARNING: Removed duplicated region for block: B:408:0x0674 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x016b A[Catch:{ Exception -> 0x014c }] */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x018c A[Catch:{ Exception -> 0x014c }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(java.util.List<com.transsion.athena.data.AppIdData> r33, java.lang.String r34, long r35, long r37, int r39) {
        /*
            r32 = this;
            r1 = r32
            r3 = 0
            r4 = 1
            java.lang.String r5 = "requestId"
            java.lang.String r6 = "opid"
            java.lang.String r7 = "app_active"
            r8 = r35
            r10 = r37
            r12 = r39
        L_0x0010:
            android.content.Context r0 = com.transsion.ga.AthenaAnalytics.J()
            boolean r0 = com.transsion.athena.taaneh.aatnhe.c((android.content.Context) r0)
            if (r0 != 0) goto L_0x0027
            java.lang.Object[] r0 = new java.lang.Object[r4]
            java.lang.String r2 = "network unavailable"
            r0[r3] = r2
            java.lang.String r2 = "tryUploadEvents interrupted : %s"
            com.transsion.athena.taaneh.aethna.a(r2, r0)
            goto L_0x0747
        L_0x0027:
            android.content.Context r0 = com.transsion.ga.AthenaAnalytics.J()
            boolean r13 = com.transsion.athena.taaneh.anehat.b((android.content.Context) r0)
            java.util.LinkedList r14 = new java.util.LinkedList
            r14.<init>()
            org.json.JSONArray r15 = new org.json.JSONArray
            r15.<init>()
            java.util.Iterator r16 = r33.iterator()
            r17 = r3
        L_0x003f:
            boolean r0 = r16.hasNext()
            java.lang.String r3 = "events"
            r18 = -1
            java.lang.String r2 = "net"
            java.lang.String r4 = "Assemble events packet exception : %s"
            r35 = r10
            java.lang.String r10 = "tid"
            java.lang.String r11 = "event"
            r37 = r8
            java.lang.String r8 = ""
            if (r0 == 0) goto L_0x0369
            java.lang.Object r0 = r16.next()
            r9 = r0
            com.transsion.athena.data.AppIdData r9 = (com.transsion.athena.data.AppIdData) r9
            r19 = r5
            org.json.JSONArray r5 = new org.json.JSONArray
            r5.<init>()
            java.util.List<com.transsion.athena.data.anehat> r0 = r9.f1587e
            java.util.Iterator r20 = r0.iterator()
            r21 = 0
        L_0x006d:
            boolean r0 = r20.hasNext()
            r39 = r12
            java.lang.String r12 = "eparam"
            if (r0 == 0) goto L_0x01ed
            java.lang.Object r0 = r20.next()
            r22 = r6
            r6 = r0
            com.transsion.athena.data.anehat r6 = (com.transsion.athena.data.anehat) r6
            java.util.List<com.transsion.athena.data.anehat$athena> r0 = r6.f51990c
            java.util.Iterator r23 = r0.iterator()
        L_0x0086:
            boolean r0 = r23.hasNext()
            if (r0 == 0) goto L_0x01d3
            java.lang.Object r0 = r23.next()
            com.transsion.athena.data.anehat$athena r0 = (com.transsion.athena.data.anehat.athena) r0
            r24 = r14
            org.json.JSONObject r14 = new org.json.JSONObject     // Catch:{ Exception -> 0x01bb }
            r14.<init>()     // Catch:{ Exception -> 0x01bb }
            r25 = r8
            r26 = r9
            long r8 = r6.f51988a     // Catch:{ Exception -> 0x01af }
            org.json.JSONObject r8 = r14.put(r10, r8)     // Catch:{ Exception -> 0x01af }
            java.lang.String r9 = r0.f51996a     // Catch:{ Exception -> 0x01af }
            if (r9 != 0) goto L_0x00a9
            r9 = r25
        L_0x00a9:
            org.json.JSONObject r8 = r8.put(r11, r9)     // Catch:{ Exception -> 0x01af }
            java.lang.String r9 = "ts"
            r27 = r15
            long r14 = r0.f51997b     // Catch:{ Exception -> 0x01a8 }
            org.json.JSONObject r8 = r8.put(r9, r14)     // Catch:{ Exception -> 0x01a8 }
            int r9 = r0.f51999d     // Catch:{ Exception -> 0x01a8 }
            org.json.JSONObject r8 = r8.put(r2, r9)     // Catch:{ Exception -> 0x01a8 }
            java.lang.String r9 = r0.f51998c     // Catch:{ Exception -> 0x01a8 }
            if (r9 != 0) goto L_0x00c3
            r9 = r25
        L_0x00c3:
            java.lang.String r14 = r0.f51996a     // Catch:{ Exception -> 0x01a8 }
            if (r14 != 0) goto L_0x00c9
            r14 = r25
        L_0x00c9:
            boolean r14 = r14.equals(r7)     // Catch:{ Exception -> 0x01a8 }
            java.lang.String r15 = "app_heartbeat"
            r28 = r2
            java.lang.String r2 = "app_launch"
            r29 = r3
            java.lang.String r3 = "page_enter"
            if (r14 != 0) goto L_0x010e
            java.lang.String r14 = r0.f51996a     // Catch:{ Exception -> 0x0107 }
            if (r14 != 0) goto L_0x00df
            r14 = r25
        L_0x00df:
            boolean r14 = r14.equals(r3)     // Catch:{ Exception -> 0x0107 }
            if (r14 != 0) goto L_0x010e
            java.lang.String r14 = r0.f51996a     // Catch:{ Exception -> 0x0107 }
            if (r14 != 0) goto L_0x00eb
            r14 = r25
        L_0x00eb:
            boolean r14 = r14.equals(r2)     // Catch:{ Exception -> 0x0107 }
            if (r14 != 0) goto L_0x010e
            java.lang.String r14 = r0.f51996a     // Catch:{ Exception -> 0x0107 }
            if (r14 != 0) goto L_0x00f7
            r14 = r25
        L_0x00f7:
            boolean r14 = r14.equals(r15)     // Catch:{ Exception -> 0x0107 }
            if (r14 == 0) goto L_0x00fe
            goto L_0x010e
        L_0x00fe:
            r8.put(r12, r9)     // Catch:{ Exception -> 0x0107 }
            r31 = r11
            r30 = r13
            goto L_0x0193
        L_0x0107:
            r0 = move-exception
        L_0x0108:
            r31 = r11
            r30 = r13
            goto L_0x01c5
        L_0x010e:
            boolean r14 = android.text.TextUtils.isEmpty(r9)     // Catch:{ Exception -> 0x0107 }
            if (r14 == 0) goto L_0x011a
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch:{ Exception -> 0x0107 }
            r9.<init>()     // Catch:{ Exception -> 0x0107 }
            goto L_0x0120
        L_0x011a:
            org.json.JSONObject r14 = new org.json.JSONObject     // Catch:{ Exception -> 0x0107 }
            r14.<init>(r9)     // Catch:{ Exception -> 0x0107 }
            r9 = r14
        L_0x0120:
            java.lang.String r0 = r0.f51996a     // Catch:{ Exception -> 0x0107 }
            if (r0 != 0) goto L_0x0126
            r0 = r25
        L_0x0126:
            int r14 = r0.hashCode()     // Catch:{ Exception -> 0x0107 }
            r30 = r13
            r13 = -1801031586(0xffffffff94a6705e, float:-1.6806038E-26)
            r31 = r11
            r11 = 3
            if (r14 == r13) goto L_0x015f
            r13 = 753371876(0x2ce78ae4, float:6.580835E-12)
            if (r14 == r13) goto L_0x0157
            r13 = 1066479505(0x3f912f91, float:1.1342641)
            if (r14 == r13) goto L_0x014f
            r2 = 1616733480(0x605d6528, float:6.3812805E19)
            if (r14 == r2) goto L_0x0144
            goto L_0x0167
        L_0x0144:
            boolean r0 = r0.equals(r3)     // Catch:{ Exception -> 0x014c }
            if (r0 == 0) goto L_0x0167
            r0 = 1
            goto L_0x0169
        L_0x014c:
            r0 = move-exception
            goto L_0x01c5
        L_0x014f:
            boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x014c }
            if (r0 == 0) goto L_0x0167
            r0 = 2
            goto L_0x0169
        L_0x0157:
            boolean r0 = r0.equals(r7)     // Catch:{ Exception -> 0x014c }
            if (r0 == 0) goto L_0x0167
            r0 = 0
            goto L_0x0169
        L_0x015f:
            boolean r0 = r0.equals(r15)     // Catch:{ Exception -> 0x014c }
            if (r0 == 0) goto L_0x0167
            r0 = r11
            goto L_0x0169
        L_0x0167:
            r0 = r18
        L_0x0169:
            if (r0 == 0) goto L_0x018c
            r2 = 1
            if (r0 == r2) goto L_0x0184
            r2 = 2
            if (r0 == r2) goto L_0x017c
            if (r0 == r11) goto L_0x0174
            goto L_0x0193
        L_0x0174:
            org.json.JSONObject r0 = com.transsion.athena.config.data.model.ehanat.e()     // Catch:{ Exception -> 0x014c }
            r1.a((org.json.JSONObject) r8, (org.json.JSONObject) r9, (org.json.JSONObject) r0)     // Catch:{ Exception -> 0x014c }
            goto L_0x0193
        L_0x017c:
            org.json.JSONObject r0 = com.transsion.athena.config.data.model.ehanat.f()     // Catch:{ Exception -> 0x014c }
            r1.a((org.json.JSONObject) r8, (org.json.JSONObject) r9, (org.json.JSONObject) r0)     // Catch:{ Exception -> 0x014c }
            goto L_0x0193
        L_0x0184:
            org.json.JSONObject r0 = com.transsion.athena.config.data.model.ehanat.l()     // Catch:{ Exception -> 0x014c }
            r1.a((org.json.JSONObject) r8, (org.json.JSONObject) r9, (org.json.JSONObject) r0)     // Catch:{ Exception -> 0x014c }
            goto L_0x0193
        L_0x018c:
            org.json.JSONObject r0 = com.transsion.athena.config.data.model.ehanat.d()     // Catch:{ Exception -> 0x014c }
            r1.a((org.json.JSONObject) r8, (org.json.JSONObject) r9, (org.json.JSONObject) r0)     // Catch:{ Exception -> 0x014c }
        L_0x0193:
            r5.put(r8)     // Catch:{ Exception -> 0x014c }
        L_0x0196:
            r14 = r24
            r8 = r25
            r9 = r26
            r15 = r27
            r2 = r28
            r3 = r29
            r13 = r30
            r11 = r31
            goto L_0x0086
        L_0x01a8:
            r0 = move-exception
            r28 = r2
            r29 = r3
            goto L_0x0108
        L_0x01af:
            r0 = move-exception
            r28 = r2
            r29 = r3
        L_0x01b4:
            r31 = r11
            r30 = r13
            r27 = r15
            goto L_0x01c5
        L_0x01bb:
            r0 = move-exception
            r28 = r2
            r29 = r3
            r25 = r8
            r26 = r9
            goto L_0x01b4
        L_0x01c5:
            java.lang.String r0 = r0.getMessage()
            r2 = 1
            java.lang.Object[] r3 = new java.lang.Object[r2]
            r2 = 0
            r3[r2] = r0
            com.transsion.athena.taaneh.aethna.b(r4, r3)
            goto L_0x0196
        L_0x01d3:
            r28 = r2
            r29 = r3
            r25 = r8
            r26 = r9
            r31 = r11
            r30 = r13
            r24 = r14
            r27 = r15
            int r0 = r6.f51993f
            int r21 = r21 + r0
            r12 = r39
            r6 = r22
            goto L_0x006d
        L_0x01ed:
            r29 = r3
            r22 = r6
            r25 = r8
            r26 = r9
            r31 = r11
            r30 = r13
            r24 = r14
            r27 = r15
            android.util.SparseArray<java.lang.String> r0 = r1.f52088f
            r2 = r26
            int r3 = r2.f1583a
            r6 = r25
            java.lang.Object r0 = r0.get(r3, r6)
            java.lang.String r0 = (java.lang.String) r0
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r8 = "appid"
            if (r3 != 0) goto L_0x02a2
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ Exception -> 0x0223 }
            r3.<init>(r0)     // Catch:{ Exception -> 0x0223 }
            boolean r0 = r3.has(r12)     // Catch:{ Exception -> 0x0223 }
            if (r0 == 0) goto L_0x0226
            java.lang.String r0 = r3.getString(r12)     // Catch:{ Exception -> 0x0223 }
            goto L_0x0227
        L_0x0223:
            r0 = move-exception
            goto L_0x0291
        L_0x0226:
            r0 = r6
        L_0x0227:
            boolean r9 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x0223 }
            if (r9 == 0) goto L_0x0233
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ Exception -> 0x0223 }
            r0.<init>()     // Catch:{ Exception -> 0x0223 }
            goto L_0x0239
        L_0x0233:
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch:{ Exception -> 0x0223 }
            r9.<init>(r0)     // Catch:{ Exception -> 0x0223 }
            r0 = r9
        L_0x0239:
            org.json.JSONObject r9 = com.transsion.athena.config.data.model.ehanat.l()     // Catch:{ Exception -> 0x0223 }
            r1.a((org.json.JSONObject) r3, (org.json.JSONObject) r0, (org.json.JSONObject) r9)     // Catch:{ Exception -> 0x0223 }
            long r11 = r3.getLong(r10)     // Catch:{ Exception -> 0x0223 }
            r13 = 9999(0x270f, double:4.94E-320)
            int r0 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r0 >= 0) goto L_0x028a
            com.transsion.athena.aethna.athena r0 = com.transsion.athena.aethna.athena.c()     // Catch:{ Exception -> 0x0223 }
            int r9 = r2.f1583a     // Catch:{ Exception -> 0x0223 }
            r11 = r31
            java.lang.String r12 = r3.getString(r11)     // Catch:{ Exception -> 0x0223 }
            com.transsion.athena.config.data.model.TidConfigBean r0 = r0.a((int) r9, (java.lang.String) r12)     // Catch:{ Exception -> 0x0223 }
            if (r0 == 0) goto L_0x0268
            long r11 = r0.getTid()     // Catch:{ Exception -> 0x0223 }
            r3.put(r10, r11)     // Catch:{ Exception -> 0x0223 }
            r5.put(r3)     // Catch:{ Exception -> 0x0223 }
        L_0x0266:
            r3 = 1
            goto L_0x028e
        L_0x0268:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ Exception -> 0x0223 }
            r0.<init>()     // Catch:{ Exception -> 0x0223 }
            int r9 = r2.f1583a     // Catch:{ Exception -> 0x0223 }
            r0.put(r8, r9)     // Catch:{ Exception -> 0x0223 }
            java.lang.String r3 = r3.getString(r11)     // Catch:{ Exception -> 0x0223 }
            r0.put(r11, r3)     // Catch:{ Exception -> 0x0223 }
            java.lang.String r3 = "invalid or not registered:%s"
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x0223 }
            r9 = 1
            java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ Exception -> 0x0223 }
            r9 = 0
            r10[r9] = r0     // Catch:{ Exception -> 0x0223 }
            com.transsion.athena.taaneh.aethna.b(r3, r10)     // Catch:{ Exception -> 0x0223 }
            r3 = 1
            goto L_0x02a0
        L_0x028a:
            r5.put(r3)     // Catch:{ Exception -> 0x0223 }
            goto L_0x0266
        L_0x028e:
            int r21 = r21 + 1
            goto L_0x02a0
        L_0x0291:
            java.lang.String r0 = r0.getMessage()
            r3 = 1
            java.lang.Object[] r9 = new java.lang.Object[r3]
            r10 = 0
            r9[r10] = r0
            java.lang.String r0 = "Insert FPE event exception : %s"
            com.transsion.athena.taaneh.aethna.b(r0, r9)
        L_0x02a0:
            r1.f52089g = r3
        L_0x02a2:
            r3 = r21
            java.lang.String r0 = r2.f1584b     // Catch:{ Exception -> 0x02b2 }
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x02b2 }
            if (r0 == 0) goto L_0x02b9
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ Exception -> 0x02b2 }
            r0.<init>()     // Catch:{ Exception -> 0x02b2 }
            goto L_0x02c0
        L_0x02b2:
            r0 = move-exception
            r5 = r27
            r8 = r30
            goto L_0x033c
        L_0x02b9:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ Exception -> 0x02b2 }
            java.lang.String r9 = r2.f1584b     // Catch:{ Exception -> 0x02b2 }
            r0.<init>(r9)     // Catch:{ Exception -> 0x02b2 }
        L_0x02c0:
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch:{ Exception -> 0x02b2 }
            r9.<init>()     // Catch:{ Exception -> 0x02b2 }
            int r10 = r2.f1583a     // Catch:{ Exception -> 0x02b2 }
            org.json.JSONObject r8 = r9.put(r8, r10)     // Catch:{ Exception -> 0x02b2 }
            java.lang.String r9 = "hostid"
            int r10 = com.transsion.athena.data.athena.b()     // Catch:{ Exception -> 0x02b2 }
            org.json.JSONObject r8 = r8.put(r9, r10)     // Catch:{ Exception -> 0x02b2 }
            java.lang.String r9 = "pkg"
            android.content.Context r10 = com.transsion.ga.AthenaAnalytics.J()     // Catch:{ Exception -> 0x02b2 }
            java.lang.String r10 = com.transsion.athena.taaneh.athena.h(r10)     // Catch:{ Exception -> 0x02b2 }
            org.json.JSONObject r8 = r8.put(r9, r10)     // Catch:{ Exception -> 0x02b2 }
            java.lang.String r9 = "vn"
            android.content.Context r10 = com.transsion.ga.AthenaAnalytics.J()     // Catch:{ Exception -> 0x02b2 }
            java.lang.String r10 = com.transsion.athena.taaneh.athena.j(r10)     // Catch:{ Exception -> 0x02b2 }
            org.json.JSONObject r8 = r8.put(r9, r10)     // Catch:{ Exception -> 0x02b2 }
            java.lang.String r9 = "vc"
            android.content.Context r10 = com.transsion.ga.AthenaAnalytics.J()     // Catch:{ Exception -> 0x02b2 }
            int r10 = com.transsion.athena.taaneh.athena.i(r10)     // Catch:{ Exception -> 0x02b2 }
            java.lang.String r10 = java.lang.String.valueOf(r10)     // Catch:{ Exception -> 0x02b2 }
            org.json.JSONObject r8 = r8.put(r9, r10)     // Catch:{ Exception -> 0x02b2 }
            java.lang.String r9 = "sdkv"
            java.lang.String r10 = "3.1.1.4"
            org.json.JSONObject r8 = r8.put(r9, r10)     // Catch:{ Exception -> 0x02b2 }
            java.lang.String r9 = "ins"
            java.lang.String r10 = "installer"
            java.lang.String r0 = r0.optString(r10)     // Catch:{ Exception -> 0x02b2 }
            if (r0 != 0) goto L_0x0316
            r0 = r6
        L_0x0316:
            org.json.JSONObject r0 = r8.put(r9, r0)     // Catch:{ Exception -> 0x02b2 }
            java.lang.String r6 = "isfl"
            r8 = r30
            org.json.JSONObject r0 = r0.put(r6, r8)     // Catch:{ Exception -> 0x0339 }
            java.lang.String r6 = "cnt"
            org.json.JSONObject r0 = r0.put(r6, r3)     // Catch:{ Exception -> 0x0339 }
            r9 = r29
            org.json.JSONObject r0 = r0.put(r9, r5)     // Catch:{ Exception -> 0x0339 }
            r5 = r27
            r5.put(r0)     // Catch:{ Exception -> 0x0337 }
            r13 = r17
            r12 = 0
            goto L_0x034b
        L_0x0337:
            r0 = move-exception
            goto L_0x033c
        L_0x0339:
            r0 = move-exception
            r5 = r27
        L_0x033c:
            java.lang.String r0 = r0.getMessage()
            r6 = 1
            java.lang.Object[] r9 = new java.lang.Object[r6]
            r12 = 0
            r9[r12] = r0
            com.transsion.athena.taaneh.aethna.b(r4, r9)
            r13 = r17
        L_0x034b:
            int r17 = r13 + r3
            int r0 = r2.f1583a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2 = r24
            r2.add(r0)
            r10 = r35
            r14 = r2
            r15 = r5
            r13 = r8
            r3 = r12
            r5 = r19
            r6 = r22
            r4 = 1
            r8 = r37
            r12 = r39
            goto L_0x003f
        L_0x0369:
            r28 = r2
            r9 = r3
            r19 = r5
            r22 = r6
            r6 = r8
            r39 = r12
            r2 = r14
            r5 = r15
            r13 = r17
            r12 = 0
            android.content.Context r0 = com.transsion.ga.AthenaAnalytics.J()
            java.lang.String r0 = com.transsion.athena.taaneh.athena.a((android.content.Context) r0, (int) r12)
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ Exception -> 0x0548 }
            r3.<init>()     // Catch:{ Exception -> 0x0548 }
            java.lang.String r8 = "channel"
            java.lang.String r12 = com.transsion.athena.config.data.model.ehanat.g()     // Catch:{ Exception -> 0x0548 }
            if (r12 != 0) goto L_0x038e
            r12 = r6
        L_0x038e:
            org.json.JSONObject r3 = r3.put(r8, r12)     // Catch:{ Exception -> 0x0548 }
            android.content.Context r8 = com.transsion.ga.AthenaAnalytics.J()     // Catch:{ Exception -> 0x0548 }
            r12 = r22
            java.lang.String r8 = com.transsion.athena.taaneh.anehat.b(r8, r12)     // Catch:{ Exception -> 0x043b }
            if (r8 != 0) goto L_0x039f
            r8 = r6
        L_0x039f:
            org.json.JSONObject r3 = r3.put(r12, r8)     // Catch:{ Exception -> 0x043b }
            java.lang.String r8 = "tsid"
            android.content.Context r14 = com.transsion.ga.AthenaAnalytics.J()     // Catch:{ Exception -> 0x043b }
            java.lang.String r15 = "oneid"
            java.lang.String r14 = com.transsion.athena.taaneh.anehat.b(r14, r15)     // Catch:{ Exception -> 0x043b }
            if (r14 != 0) goto L_0x03b2
            r14 = r6
        L_0x03b2:
            org.json.JSONObject r3 = r3.put(r8, r14)     // Catch:{ Exception -> 0x043b }
            java.lang.String r8 = "vaid"
            com.transsion.ga.AthenaAnalytics.J()     // Catch:{ Exception -> 0x043b }
            java.lang.String r14 = com.transsion.athena.taaneh.ehatna.a()     // Catch:{ Exception -> 0x043b }
            if (r14 != 0) goto L_0x03c2
            r14 = r6
        L_0x03c2:
            org.json.JSONObject r3 = r3.put(r8, r14)     // Catch:{ Exception -> 0x043b }
            org.json.JSONObject r8 = com.transsion.athena.config.data.model.ehanat.h()     // Catch:{ Exception -> 0x043b }
            java.lang.String r14 = "ossv"
            android.content.Context r15 = com.transsion.ga.AthenaAnalytics.J()     // Catch:{ Exception -> 0x043b }
            java.lang.String r15 = com.transsion.athena.taaneh.hatnea.a(r15)     // Catch:{ Exception -> 0x043b }
            r8.put(r14, r15)     // Catch:{ Exception -> 0x043b }
            int r14 = r8.length()     // Catch:{ Exception -> 0x043b }
            if (r14 <= 0) goto L_0x043f
            java.lang.String r14 = r8.toString()     // Catch:{ Exception -> 0x043b }
            java.nio.charset.Charset r15 = java.nio.charset.StandardCharsets.UTF_8     // Catch:{ Exception -> 0x043b }
            byte[] r14 = r14.getBytes(r15)     // Catch:{ Exception -> 0x043b }
            int r14 = r14.length     // Catch:{ Exception -> 0x043b }
            r15 = 2000(0x7d0, float:2.803E-42)
            r25 = r6
            java.lang.String r6 = "cparam"
            if (r14 <= r15) goto L_0x042f
            java.util.Locale r8 = java.util.Locale.getDefault()     // Catch:{ Exception -> 0x0429 }
            java.lang.String r15 = "custom param is too long, limit is 2000 bytes(now is %d bytes)"
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ Exception -> 0x0429 }
            r16 = r7
            r22 = r12
            r7 = 1
            java.lang.Object[] r12 = new java.lang.Object[r7]     // Catch:{ Exception -> 0x0424 }
            r17 = 0
            r12[r17] = r14     // Catch:{ Exception -> 0x0424 }
            java.lang.String r8 = java.lang.String.format(r8, r15, r12)     // Catch:{ Exception -> 0x0424 }
            java.lang.String r12 = "%s"
            java.lang.Object[] r14 = new java.lang.Object[r7]     // Catch:{ Exception -> 0x0424 }
            r14[r17] = r8     // Catch:{ Exception -> 0x0424 }
            com.transsion.athena.taaneh.aethna.b(r12, r14)     // Catch:{ Exception -> 0x0424 }
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ Exception -> 0x0424 }
            r7.<init>()     // Catch:{ Exception -> 0x0424 }
            java.lang.String r12 = "errorMsg"
            r7.put(r12, r8)     // Catch:{ Exception -> 0x0424 }
            java.lang.String r7 = r7.toString()     // Catch:{ Exception -> 0x0424 }
            r3.put(r6, r7)     // Catch:{ Exception -> 0x0424 }
            goto L_0x0445
        L_0x0424:
            r0 = move-exception
        L_0x0425:
            r6 = r39
            goto L_0x054f
        L_0x0429:
            r0 = move-exception
        L_0x042a:
            r16 = r7
            r22 = r12
            goto L_0x0425
        L_0x042f:
            r16 = r7
            r22 = r12
            java.lang.String r7 = r8.toString()     // Catch:{ Exception -> 0x0424 }
            r3.put(r6, r7)     // Catch:{ Exception -> 0x0424 }
            goto L_0x0445
        L_0x043b:
            r0 = move-exception
            r25 = r6
            goto L_0x042a
        L_0x043f:
            r25 = r6
            r16 = r7
            r22 = r12
        L_0x0445:
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch:{ Exception -> 0x0424 }
            r6.<init>()     // Catch:{ Exception -> 0x0424 }
            java.lang.String r7 = "actype"
            short r8 = com.transsion.athena.config.data.model.ehanat.c()     // Catch:{ Exception -> 0x0424 }
            org.json.JSONObject r6 = r6.put(r7, r8)     // Catch:{ Exception -> 0x0424 }
            java.lang.String r7 = "aver"
            java.lang.String r8 = android.os.Build.VERSION.RELEASE     // Catch:{ Exception -> 0x0424 }
            if (r8 != 0) goto L_0x045c
            r8 = r25
        L_0x045c:
            org.json.JSONObject r6 = r6.put(r7, r8)     // Catch:{ Exception -> 0x0424 }
            java.lang.String r7 = "appids"
            org.json.JSONObject r5 = r6.put(r7, r5)     // Catch:{ Exception -> 0x0424 }
            java.lang.String r6 = "brand"
            java.lang.String r7 = android.os.Build.BRAND     // Catch:{ Exception -> 0x0424 }
            if (r7 != 0) goto L_0x046e
            r7 = r25
        L_0x046e:
            org.json.JSONObject r5 = r5.put(r6, r7)     // Catch:{ Exception -> 0x0424 }
            java.lang.String r6 = "build"
            java.lang.String r7 = android.os.Build.DISPLAY     // Catch:{ Exception -> 0x0424 }
            if (r7 != 0) goto L_0x047a
            r7 = r25
        L_0x047a:
            org.json.JSONObject r5 = r5.put(r6, r7)     // Catch:{ Exception -> 0x0424 }
            java.lang.String r6 = "ekey"
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x0424 }
            org.json.JSONObject r3 = r5.put(r6, r3)     // Catch:{ Exception -> 0x0424 }
            java.lang.String r5 = "gaid"
            android.content.Context r6 = com.transsion.ga.AthenaAnalytics.J()     // Catch:{ Exception -> 0x0424 }
            java.lang.String r6 = com.transsion.athena.taaneh.anehat.a((android.content.Context) r6)     // Catch:{ Exception -> 0x0424 }
            if (r6 != 0) goto L_0x0496
            r6 = r25
        L_0x0496:
            org.json.JSONObject r3 = r3.put(r5, r6)     // Catch:{ Exception -> 0x0424 }
            java.lang.String r5 = "lang"
            java.util.Locale r6 = java.util.Locale.getDefault()     // Catch:{ Exception -> 0x0424 }
            java.lang.String r6 = r6.getLanguage()     // Catch:{ Exception -> 0x0424 }
            if (r6 != 0) goto L_0x04a8
            r6 = r25
        L_0x04a8:
            org.json.JSONObject r3 = r3.put(r5, r6)     // Catch:{ Exception -> 0x0424 }
            java.lang.String r5 = "mcc"
            android.content.Context r6 = com.transsion.ga.AthenaAnalytics.J()     // Catch:{ Exception -> 0x0424 }
            java.lang.String r6 = com.transsion.athena.taaneh.athena.f(r6)     // Catch:{ Exception -> 0x0424 }
            if (r6 != 0) goto L_0x04ba
            r6 = r25
        L_0x04ba:
            org.json.JSONObject r3 = r3.put(r5, r6)     // Catch:{ Exception -> 0x0424 }
            java.lang.String r5 = "mnc"
            android.content.Context r6 = com.transsion.ga.AthenaAnalytics.J()     // Catch:{ Exception -> 0x0424 }
            java.lang.String r6 = com.transsion.athena.taaneh.athena.g(r6)     // Catch:{ Exception -> 0x0424 }
            if (r6 != 0) goto L_0x04cc
            r6 = r25
        L_0x04cc:
            org.json.JSONObject r3 = r3.put(r5, r6)     // Catch:{ Exception -> 0x0424 }
            java.lang.String r5 = "model"
            java.lang.String r6 = android.os.Build.MODEL     // Catch:{ Exception -> 0x0424 }
            if (r6 != 0) goto L_0x04d8
            r6 = r25
        L_0x04d8:
            org.json.JSONObject r3 = r3.put(r5, r6)     // Catch:{ Exception -> 0x0424 }
            android.content.Context r5 = com.transsion.ga.AthenaAnalytics.J()     // Catch:{ Exception -> 0x0424 }
            int r5 = com.transsion.athena.taaneh.aatnhe.b((android.content.Context) r5)     // Catch:{ Exception -> 0x0424 }
            r6 = r28
            org.json.JSONObject r3 = r3.put(r6, r5)     // Catch:{ Exception -> 0x0424 }
            java.lang.String r5 = "osver"
            java.lang.String r6 = com.transsion.athena.taaneh.hatnea.a()     // Catch:{ Exception -> 0x0424 }
            if (r6 != 0) goto L_0x04f4
            r6 = r25
        L_0x04f4:
            org.json.JSONObject r3 = r3.put(r5, r6)     // Catch:{ Exception -> 0x0424 }
            java.lang.String r5 = "tuid"
            java.lang.String r6 = com.transsion.athena.config.data.model.ehanat.b()     // Catch:{ Exception -> 0x0424 }
            if (r6 != 0) goto L_0x0502
            r6 = r25
        L_0x0502:
            org.json.JSONObject r3 = r3.put(r5, r6)     // Catch:{ Exception -> 0x0424 }
            java.lang.String r5 = "try"
            r6 = r39
            org.json.JSONObject r3 = r3.put(r5, r6)     // Catch:{ Exception -> 0x0536 }
            java.lang.String r5 = "tz"
            java.lang.String r7 = com.transsion.athena.taaneh.athena.b()     // Catch:{ Exception -> 0x0536 }
            if (r7 != 0) goto L_0x0518
            r7 = r25
        L_0x0518:
            org.json.JSONObject r3 = r3.put(r5, r7)     // Catch:{ Exception -> 0x0536 }
            java.lang.String r5 = "uts"
            long r7 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0536 }
            org.json.JSONObject r3 = r3.put(r5, r7)     // Catch:{ Exception -> 0x0536 }
            boolean r5 = com.transsion.ga.AthenaAnalytics.T()     // Catch:{ Exception -> 0x0536 }
            if (r5 == 0) goto L_0x0538
            java.lang.String r5 = "iid"
            if (r0 != 0) goto L_0x0532
            r0 = r25
        L_0x0532:
            r3.put(r5, r0)     // Catch:{ Exception -> 0x0536 }
            goto L_0x0538
        L_0x0536:
            r0 = move-exception
            goto L_0x054f
        L_0x0538:
            java.lang.String r0 = r3.toString()     // Catch:{ Exception -> 0x0536 }
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8     // Catch:{ Exception -> 0x0536 }
            byte[] r0 = r0.getBytes(r3)     // Catch:{ Exception -> 0x0536 }
            com.transsion.athena.hatnea.hatnea$athena r0 = com.transsion.athena.hatnea.hatnea.athena.a(r0, r13, r2, r6)     // Catch:{ Exception -> 0x0536 }
            r2 = 0
            goto L_0x055d
        L_0x0548:
            r0 = move-exception
            r25 = r6
            r16 = r7
            goto L_0x0425
        L_0x054f:
            java.lang.String r0 = r0.getMessage()
            r2 = 1
            java.lang.Object[] r3 = new java.lang.Object[r2]
            r2 = 0
            r3[r2] = r0
            com.transsion.athena.taaneh.aethna.b(r4, r3)
            r0 = 0
        L_0x055d:
            java.lang.String r3 = r1.f52086d
            byte[] r4 = r0.f52090a
            int r5 = r0.f52091b
            java.util.List<java.lang.Integer> r0 = r0.f52092c
            android.content.Context r7 = com.transsion.ga.AthenaAnalytics.J()
            android.content.Context r8 = com.transsion.ga.AthenaAnalytics.J()
            java.lang.String r8 = com.transsion.athena.taaneh.athena.a((android.content.Context) r8, (int) r2)
            boolean r8 = android.text.TextUtils.isEmpty(r8)
            if (r8 == 0) goto L_0x057c
            java.lang.String r8 = com.transsion.athena.taaneh.anehat.a()
            goto L_0x0584
        L_0x057c:
            android.content.Context r8 = com.transsion.ga.AthenaAnalytics.J()
            java.lang.String r8 = com.transsion.athena.taaneh.athena.a((android.content.Context) r8, (int) r2)
        L_0x0584:
            boolean r12 = android.text.TextUtils.isEmpty(r8)
            if (r12 == 0) goto L_0x058e
            java.lang.String r8 = com.transsion.athena.taaneh.athena.b((android.content.Context) r7)
        L_0x058e:
            java.util.Locale r7 = java.util.Locale.getDefault()
            int r12 = com.transsion.athena.data.athena.b()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r13 = 2
            java.lang.Object[] r14 = new java.lang.Object[r13]
            r14[r2] = r8
            r2 = 1
            r14[r2] = r12
            java.lang.String r2 = "%s_%d"
            java.lang.String r31 = java.lang.String.format(r7, r2, r14)
            r26 = r3
            r27 = r4
            r28 = r5
            r29 = r0
            r30 = r34
            com.transsion.athena.hatnea.ehatna r2 = com.transsion.athena.hatnea.ehatna.a(r26, r27, r28, r29, r30, r31)
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ Exception -> 0x064b }
            r0.<init>()     // Catch:{ Exception -> 0x064b }
            java.lang.String r3 = "host"
            java.lang.String r4 = r1.f52086d     // Catch:{ Exception -> 0x064b }
            r0.put(r3, r4)     // Catch:{ Exception -> 0x064b }
            int r3 = r2.hashCode()     // Catch:{ Exception -> 0x064b }
            r4 = r19
            r0.put(r4, r3)     // Catch:{ Exception -> 0x0647 }
            java.lang.String r3 = "packetId"
            r5 = r34
            r0.put(r3, r5)     // Catch:{ Exception -> 0x0613 }
            org.json.JSONArray r3 = new org.json.JSONArray     // Catch:{ Exception -> 0x0613 }
            r3.<init>()     // Catch:{ Exception -> 0x0613 }
            java.util.Iterator r7 = r33.iterator()     // Catch:{ Exception -> 0x0613 }
        L_0x05db:
            boolean r8 = r7.hasNext()     // Catch:{ Exception -> 0x0613 }
            if (r8 == 0) goto L_0x0616
            java.lang.Object r8 = r7.next()     // Catch:{ Exception -> 0x0613 }
            com.transsion.athena.data.AppIdData r8 = (com.transsion.athena.data.AppIdData) r8     // Catch:{ Exception -> 0x0613 }
            java.util.List<com.transsion.athena.data.anehat> r8 = r8.f1587e     // Catch:{ Exception -> 0x0613 }
            java.util.Iterator r8 = r8.iterator()     // Catch:{ Exception -> 0x0613 }
        L_0x05ed:
            boolean r12 = r8.hasNext()     // Catch:{ Exception -> 0x0613 }
            if (r12 == 0) goto L_0x05db
            java.lang.Object r12 = r8.next()     // Catch:{ Exception -> 0x0613 }
            com.transsion.athena.data.anehat r12 = (com.transsion.athena.data.anehat) r12     // Catch:{ Exception -> 0x0613 }
            org.json.JSONObject r13 = new org.json.JSONObject     // Catch:{ Exception -> 0x0613 }
            r13.<init>()     // Catch:{ Exception -> 0x0613 }
            long r14 = r12.f51988a     // Catch:{ Exception -> 0x0613 }
            r13.put(r10, r14)     // Catch:{ Exception -> 0x0613 }
            java.lang.String r14 = r12.f51989b     // Catch:{ Exception -> 0x0613 }
            r13.put(r11, r14)     // Catch:{ Exception -> 0x0613 }
            java.lang.String r14 = "count"
            int r12 = r12.f51993f     // Catch:{ Exception -> 0x0613 }
            r13.put(r14, r12)     // Catch:{ Exception -> 0x0613 }
            r3.put(r13)     // Catch:{ Exception -> 0x0613 }
            goto L_0x05ed
        L_0x0613:
            r0 = move-exception
        L_0x0614:
            r8 = 2
            goto L_0x0651
        L_0x0616:
            r0.put(r9, r3)     // Catch:{ Exception -> 0x0613 }
            java.lang.String r3 = "%s:%s"
            if (r6 <= 0) goto L_0x0632
            java.util.Locale r7 = java.util.Locale.getDefault()     // Catch:{ Exception -> 0x0613 }
            java.lang.String r8 = "--> retry [%d] times upload"
            java.lang.Integer r9 = java.lang.Integer.valueOf(r6)     // Catch:{ Exception -> 0x0613 }
            r10 = 1
            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x0613 }
            r10 = 0
            r11[r10] = r9     // Catch:{ Exception -> 0x0613 }
            java.lang.String r7 = java.lang.String.format(r7, r8, r11)     // Catch:{ Exception -> 0x0613 }
            goto L_0x0634
        L_0x0632:
            java.lang.String r7 = "--> upload"
        L_0x0634:
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x0613 }
            r8 = 2
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x0645 }
            r10 = 0
            r9[r10] = r7     // Catch:{ Exception -> 0x0645 }
            r7 = 1
            r9[r7] = r0     // Catch:{ Exception -> 0x0645 }
            com.transsion.athena.taaneh.aethna.c(r3, r9)     // Catch:{ Exception -> 0x0645 }
            goto L_0x0660
        L_0x0645:
            r0 = move-exception
            goto L_0x0651
        L_0x0647:
            r0 = move-exception
            r5 = r34
            goto L_0x0614
        L_0x064b:
            r0 = move-exception
            r5 = r34
            r4 = r19
            goto L_0x0614
        L_0x0651:
            java.lang.String r0 = r0.getMessage()
            r3 = 1
            java.lang.Object[] r7 = new java.lang.Object[r3]
            r3 = 0
            r7[r3] = r0
            java.lang.String r0 = "exception when print upload events : "
            com.transsion.athena.taaneh.aethna.b(r0, r7)
        L_0x0660:
            java.lang.String r9 = r2.f52079a
            byte[] r10 = r2.f52080b
            int r11 = r2.f52081c
            java.util.List<java.lang.Integer> r12 = r2.f52082d
            java.lang.String r13 = r2.f52083e
            java.lang.String r14 = r2.f52084f
            com.transsion.athena.hatnea.ehanat r0 = com.transsion.athena.hatnea.anehat.a(r9, r10, r11, r12, r13, r14)
            int r3 = r0.f52077a
            if (r3 != 0) goto L_0x069a
            T r0 = r0.f52078b
            com.transsion.athena.hatnea.aatnhe r0 = (com.transsion.athena.hatnea.aatnhe) r0
            int r2 = r2.hashCode()
            r34 = r32
            r35 = r0
            r36 = r33
            r39 = r2
            r34.a(r35, r36, r37, r39)
            android.os.Handler r0 = r1.f52062a
            r2 = 298(0x12a, float:4.18E-43)
            boolean r0 = r0.hasMessages(r2)
            if (r0 != 0) goto L_0x0747
            android.os.Handler r0 = r1.f52062a
            r3 = 0
            r0.sendEmptyMessageDelayed(r2, r3)
            goto L_0x0747
        L_0x069a:
            T r0 = r0.f52078b     // Catch:{ Exception -> 0x06df }
            com.transsion.athena.hatnea.aatnhe r0 = (com.transsion.athena.hatnea.aatnhe) r0     // Catch:{ Exception -> 0x06df }
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ Exception -> 0x06df }
            r3.<init>()     // Catch:{ Exception -> 0x06df }
            int r2 = r2.hashCode()     // Catch:{ Exception -> 0x06df }
            r3.put(r4, r2)     // Catch:{ Exception -> 0x06df }
            java.lang.String r2 = "code"
            int r7 = r0.f52054a     // Catch:{ Exception -> 0x06df }
            if (r7 != 0) goto L_0x06b2
            r7 = r18
        L_0x06b2:
            r3.put(r2, r7)     // Catch:{ Exception -> 0x06df }
            java.lang.String r2 = "message"
            java.lang.String r7 = r0.f52055b     // Catch:{ Exception -> 0x06df }
            boolean r7 = android.text.TextUtils.isEmpty(r7)     // Catch:{ Exception -> 0x06df }
            if (r7 == 0) goto L_0x06c2
            r7 = r25
            goto L_0x06c4
        L_0x06c2:
            java.lang.String r7 = r0.f52055b     // Catch:{ Exception -> 0x06df }
        L_0x06c4:
            r3.put(r2, r7)     // Catch:{ Exception -> 0x06df }
            java.lang.String r2 = "ex"
            java.lang.String r0 = r0.f52057d     // Catch:{ Exception -> 0x06df }
            r3.put(r2, r0)     // Catch:{ Exception -> 0x06df }
            java.lang.String r0 = "<-- upload failed:%s"
            java.lang.String r2 = r3.toString()     // Catch:{ Exception -> 0x06df }
            r3 = 1
            java.lang.Object[] r7 = new java.lang.Object[r3]     // Catch:{ Exception -> 0x06df }
            r3 = 0
            r7[r3] = r2     // Catch:{ Exception -> 0x06df }
            com.transsion.athena.taaneh.aethna.c(r0, r7)     // Catch:{ Exception -> 0x06df }
            r2 = 1
            goto L_0x06ef
        L_0x06df:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            r2 = 1
            java.lang.Object[] r3 = new java.lang.Object[r2]
            r7 = 0
            r3[r7] = r0
            java.lang.String r0 = "exception when print upload events success: "
            com.transsion.athena.taaneh.aethna.b(r0, r3)
        L_0x06ef:
            int r12 = r6 + 1
            android.content.Context r0 = com.transsion.ga.AthenaAnalytics.J()
            com.transsion.athena.data.anateh.aethna r0 = com.transsion.athena.data.anateh.aethna.a((android.content.Context) r0)
            r2 = r33
            r0.a((java.util.List<com.transsion.athena.data.AppIdData>) r2, (int) r12)
            android.content.Context r0 = com.transsion.ga.AthenaAnalytics.J()
            boolean r0 = com.transsion.athena.config.data.model.anehat.c((android.content.Context) r0)
            if (r0 != 0) goto L_0x0709
            goto L_0x0747
        L_0x0709:
            java.lang.Thread.sleep(r35)     // Catch:{ InterruptedException -> 0x0736 }
            r6 = 2
            r9 = r35
            long r10 = r9 * r6
            r6 = 1000(0x3e8, double:4.94E-321)
            long r10 = r10 + r6
            r6 = 1800000(0x1b7740, double:8.89318E-318)
            long r10 = java.lang.Math.min(r10, r6)
            com.transsion.athena.ehatna.aethna r0 = com.transsion.athena.ehatna.aethna.b()
            long r6 = java.lang.System.currentTimeMillis()
            long r13 = android.os.SystemClock.elapsedRealtime()
            long r6 = r0.a(r6, r13)
            r5 = r4
            r8 = r6
            r7 = r16
            r6 = r22
            r3 = 0
            r4 = 1
            goto L_0x0010
        L_0x0736:
            r0 = move-exception
            r2 = r0
            java.lang.String r0 = r2.getMessage()
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 0
            r2[r3] = r0
            java.lang.String r0 = "Retry upload interrupted!! : %s"
            com.transsion.athena.taaneh.aethna.a(r0, r2)
        L_0x0747:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.hatnea.hatnea.a(java.util.List, java.lang.String, long, long, int):void");
    }

    private void a(aatnhe aatnhe, List<AppIdData> list, long j11, int i11) {
        TidConfigBean b11;
        aatnhe aatnhe2 = aatnhe;
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone(com.transsion.athena.aethna.athena.c().f()));
        List<AppIdData> list2 = list;
        long j12 = j11;
        com.transsion.athena.data.anateh.aethna.a(AthenaAnalytics.J()).a(list2, j12, instance.get(1) + "-" + (instance.get(2) + 1) + "-" + instance.get(5), new e());
        if (com.transsion.athena.taaneh.anehat.b(AthenaAnalytics.J())) {
            a.a(AthenaAnalytics.J()).g("first_launch", "false");
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("requestId", i11);
            jSONObject.put("code", aatnhe2.f52054a);
            jSONObject.put("message", aatnhe2.f52055b);
            jSONObject.put("app", aatnhe2.f52056c);
            JSONArray jSONArray = new JSONArray();
            for (AppIdData appIdData : list) {
                for (com.transsion.athena.data.anehat next : appIdData.f1587e) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("tid", next.f51988a);
                    jSONObject2.put(NotificationCompat.CATEGORY_EVENT, next.f51989b);
                    jSONObject2.put("count", next.f51993f);
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("events", jSONArray);
            com.transsion.athena.taaneh.aethna.c("<-- upload success:%s", jSONObject.toString());
        } catch (Exception e11) {
            com.transsion.athena.taaneh.aethna.b("exception when print upload events success: ", e11.getMessage());
        }
        if (this.f52089g) {
            for (AppIdData appIdData2 : list) {
                int i12 = appIdData2.f1583a;
                if (this.f52088f.indexOfKey(i12) >= 0) {
                    this.f52088f.put(i12, "");
                    a.a(AthenaAnalytics.J()).g("first_page_enter_" + i12, "");
                }
            }
        }
        for (AppIdData appIdData3 : list) {
            for (com.transsion.athena.data.anehat next2 : appIdData3.f1587e) {
                if (!next2.f51995h || (b11 = com.transsion.athena.aethna.athena.c().b(next2.f51988a)) == null) {
                    long j13 = j11;
                } else {
                    b11.getTidConfig().c(j11);
                    b11.getTidConfig().a(0);
                }
            }
            long j14 = j11;
        }
        List<aatnhe.athena> list3 = aatnhe2.f52056c;
        if (list3 != null) {
            for (aatnhe.athena next3 : list3) {
                com.transsion.athena.config.data.model.athena b12 = com.transsion.athena.aethna.athena.c().b(next3.f52058a);
                if (b12 != null && !TextUtils.equals(b12.f(), next3.a())) {
                    int i13 = next3.f52059b;
                    if (i13 == 1) {
                        String a11 = next3.a();
                        try {
                            if (com.transsion.athena.data.anateh.aethna.a(AthenaAnalytics.J()).a(b12.b())) {
                                b12.d(a11);
                                b12.c(0);
                                b12.b(-1);
                                com.transsion.athena.data.anateh.aethna.a(AthenaAnalytics.J()).a(b12, false);
                            }
                        } catch (Exception e12) {
                            com.transsion.athena.taaneh.aethna.b("Handle cleanup data exception : %s", e12.getMessage());
                            anateh.a("handleCleanupData", e12);
                        }
                    } else if (i13 == 2) {
                        a(b12, next3.a(), true);
                    } else if (i13 == 3) {
                        a(b12, next3.a(), false);
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a(SparseArray sparseArray) {
        for (int i11 = 0; i11 < sparseArray.size(); i11++) {
            enatha enatha = (enatha) sparseArray.valueAt(i11);
            Bundle bundle = new Bundle();
            bundle.putInt(SafeStringUtils.SP_APPID, enatha.f52002a);
            bundle.putString("date", enatha.f52003b);
            bundle.putInt("count", enatha.f52004c);
            bundle.putInt("packet", enatha.f52005d);
            new yi.a("day_up_record", 9999).c(bundle, (Bundle) null).b();
            if (com.transsion.athena.data.athena.b() > 0) {
                new yi.a("day_up_record", com.transsion.athena.data.athena.b()).c(bundle, (Bundle) null).b();
            }
        }
    }

    private void a(com.transsion.athena.config.data.model.athena athena2, String str, boolean z10) {
        int i11;
        if (z10) {
            try {
                String a11 = com.transsion.athena.taaneh.anehat.a();
                if (TextUtils.isEmpty(a11)) {
                    a11 = com.transsion.athena.taaneh.athena.b(AthenaAnalytics.J());
                }
                i11 = (TextUtils.isEmpty(a11) || a11.hashCode() == 0) ? 1800000 : (Math.abs(a11.hashCode()) % 30) * 60000;
            } catch (Exception e11) {
                com.transsion.athena.taaneh.aethna.b("Handle pull config exception after upload : %s", e11.getMessage());
                anateh.a("handlePullConfig", e11);
                return;
            }
        } else {
            i11 = 0;
        }
        athena2.d(str);
        athena2.c(0);
        athena2.b(System.currentTimeMillis() + ((long) i11));
        com.transsion.athena.data.anateh.aethna.a(AthenaAnalytics.J()).a(athena2, false);
    }

    private void a(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (jSONObject != null) {
            if (jSONObject3 != null) {
                try {
                    if (jSONObject3.length() > 0) {
                        JSONObject jSONObject4 = new JSONObject();
                        if (jSONObject2.has("_ext")) {
                            jSONObject4 = jSONObject2.getJSONObject("_ext");
                        }
                        Iterator<String> keys = jSONObject3.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            String str = "_" + next;
                            Object obj = jSONObject3.get(next);
                            if (!jSONObject4.has(str)) {
                                jSONObject4.putOpt(str, obj);
                            }
                        }
                        int length = jSONObject4.toString().getBytes(StandardCharsets.UTF_8).length;
                        if (length > 2000) {
                            String format = String.format(Locale.getDefault(), "custom param is too long,limit is 2000 bytes(now is %d bytes)", new Object[]{Integer.valueOf(length)});
                            com.transsion.athena.taaneh.aethna.b(format);
                            JSONObject jSONObject5 = new JSONObject();
                            jSONObject5.put("errorMsg", format);
                            jSONObject2.put("_ext", jSONObject5);
                        } else {
                            jSONObject2.put("_ext", jSONObject4);
                        }
                    }
                } catch (Exception e11) {
                    com.transsion.athena.taaneh.aethna.b("Insert common params exception : %s", e11.getMessage());
                    return;
                }
            }
            jSONObject.put("eparam", jSONObject2.toString());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:49:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0151  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.util.Pair<java.lang.String, java.util.List<com.transsion.athena.data.AppIdData>> a(long r22, java.lang.String r24) {
        /*
            r21 = this;
            r1 = r21
            r2 = 2000(0x7d0, float:2.803E-42)
            r3 = 1
            java.util.LinkedList r4 = new java.util.LinkedList
            r4.<init>()
            java.util.List<com.transsion.athena.data.AppIdData> r0 = r1.f52087e
            java.util.Iterator r5 = r0.iterator()
            r0 = 0
            r7 = 0
        L_0x0012:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L_0x011b
            java.lang.Object r8 = r5.next()
            com.transsion.athena.data.AppIdData r8 = (com.transsion.athena.data.AppIdData) r8
            java.lang.String r9 = r8.f1588f
            java.lang.String r10 = r1.f52086d
            boolean r9 = android.text.TextUtils.equals(r9, r10)
            if (r9 != 0) goto L_0x0029
            goto L_0x0012
        L_0x0029:
            com.transsion.athena.aethna.athena r9 = com.transsion.athena.aethna.athena.c()
            int r10 = r8.f1583a
            com.transsion.athena.config.data.model.athena r9 = r9.b((int) r10)
            if (r9 == 0) goto L_0x003a
            java.util.List r9 = r9.j()
            goto L_0x003b
        L_0x003a:
            r9 = 0
        L_0x003b:
            boolean r10 = com.transsion.athena.config.data.model.anehat.b((java.util.Collection<?>) r9)
            if (r10 == 0) goto L_0x00f2
            java.util.Iterator r9 = r9.iterator()
            r10 = r7
            r7 = r0
        L_0x0047:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L_0x00ed
            java.lang.Object r0 = r9.next()
            r11 = r0
            com.transsion.athena.config.data.model.TidConfigBean r11 = (com.transsion.athena.config.data.model.TidConfigBean) r11
            r13 = r22
            boolean r0 = r11.allowUpload(r13)
            if (r0 != 0) goto L_0x0060
            r11 = r7
        L_0x005d:
            r6 = 0
            goto L_0x00ea
        L_0x0060:
            boolean r0 = r1.f52085c
            if (r0 == 0) goto L_0x0094
            android.content.Context r0 = com.transsion.ga.AthenaAnalytics.J()     // Catch:{ Exception -> 0x007d }
            com.transsion.athena.data.anateh.aethna r0 = com.transsion.athena.data.anateh.aethna.a((android.content.Context) r0)     // Catch:{ Exception -> 0x007d }
            r20 = r7
            long r6 = r11.getTid()     // Catch:{ Exception -> 0x007b }
            com.transsion.athena.hatnea.d r12 = new com.transsion.athena.hatnea.d     // Catch:{ Exception -> 0x007b }
            r12.<init>()     // Catch:{ Exception -> 0x007b }
            r0.a((long) r6, (com.transsion.athena.data.anateh.aethna.athena) r12)     // Catch:{ Exception -> 0x007b }
            goto L_0x0096
        L_0x007b:
            r0 = move-exception
            goto L_0x0080
        L_0x007d:
            r0 = move-exception
            r20 = r7
        L_0x0080:
            java.lang.String r6 = r0.getMessage()
            java.lang.Object[] r7 = new java.lang.Object[r3]
            r12 = 0
            r7[r12] = r6
            java.lang.String r6 = "Upload 1.x events exception : %s"
            com.transsion.athena.taaneh.aethna.b(r6, r7)
            java.lang.String r6 = "checkUploadFile"
            com.transsion.ga.anateh.a(r6, r0)
            goto L_0x0096
        L_0x0094:
            r20 = r7
        L_0x0096:
            android.content.Context r0 = com.transsion.ga.AthenaAnalytics.J()
            com.transsion.athena.data.anateh.aethna r12 = com.transsion.athena.data.anateh.aethna.a((android.content.Context) r0)
            long r6 = r11.getTid()
            r0 = 921600(0xe1000, float:1.291437E-39)
            int r18 = r0 - r10
            r11 = r20
            int r15 = 2000 - r11
            r13 = r6
            r6 = r15
            r15 = r22
            r17 = r24
            r19 = r6
            com.transsion.athena.data.anehat r6 = r12.a(r13, r15, r17, r18, r19)
            if (r6 == 0) goto L_0x005d
            boolean r7 = r4.contains(r8)
            if (r7 != 0) goto L_0x00c5
            boolean r7 = r4.add(r8)
            if (r7 == 0) goto L_0x005d
        L_0x00c5:
            java.util.List<com.transsion.athena.data.anehat> r7 = r8.f1587e
            r7.add(r6)
            int r7 = r6.f51993f
            int r7 = r7 + r11
            int r6 = r6.f51994g
            int r10 = r10 + r6
            if (r7 >= r2) goto L_0x00d4
            if (r10 < r0) goto L_0x0047
        L_0x00d4:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r7)
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]
            r6 = 0
            r5[r6] = r0
            r5[r3] = r2
            java.lang.String r0 = "Packet size out of limit, packetSize [%d], eventCount [%d]"
            com.transsion.athena.taaneh.aethna.c(r0, r5)
            goto L_0x011c
        L_0x00ea:
            r7 = r11
            goto L_0x0047
        L_0x00ed:
            r11 = r7
            r6 = 0
            r7 = r10
            r0 = r11
            goto L_0x0102
        L_0x00f2:
            r6 = 0
            int r9 = r8.f1583a
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r10 = new java.lang.Object[r3]
            r10[r6] = r9
            java.lang.String r9 = "Appid [%d] checkUpload tid config is null."
            com.transsion.athena.taaneh.aethna.b(r9, r10)
        L_0x0102:
            java.util.List<com.transsion.athena.data.anehat> r9 = r8.f1587e
            boolean r9 = com.transsion.athena.config.data.model.anehat.a((java.util.Collection<?>) r9)
            if (r9 == 0) goto L_0x0012
            android.content.Context r9 = com.transsion.ga.AthenaAnalytics.J()
            com.transsion.athena.data.anateh.aethna r9 = com.transsion.athena.data.anateh.aethna.a((android.content.Context) r9)
            java.util.List r8 = java.util.Collections.singletonList(r8)
            r9.a((java.util.List<com.transsion.athena.data.AppIdData>) r8)
            goto L_0x0012
        L_0x011b:
            r6 = 0
        L_0x011c:
            boolean r0 = android.text.TextUtils.isEmpty(r24)
            if (r0 == 0) goto L_0x0151
            java.util.Random r0 = new java.util.Random
            r0.<init>()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
        L_0x012c:
            r5 = 8
            if (r6 >= r5) goto L_0x0141
            r5 = 36
            int r5 = r0.nextInt(r5)
            java.lang.String r7 = "0123456789abcdefghijklmnopqrstuvwxyz"
            char r5 = r7.charAt(r5)
            r2.append(r5)
            int r6 = r6 + r3
            goto L_0x012c
        L_0x0141:
            java.lang.String r0 = r2.toString()
            android.content.Context r2 = com.transsion.ga.AthenaAnalytics.J()
            com.transsion.athena.data.anateh.aethna r2 = com.transsion.athena.data.anateh.aethna.a((android.content.Context) r2)
            r2.a((java.util.List<com.transsion.athena.data.AppIdData>) r4, (java.lang.String) r0)
            goto L_0x0153
        L_0x0151:
            r0 = r24
        L_0x0153:
            android.util.Pair r2 = new android.util.Pair
            r2.<init>(r0, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.hatnea.hatnea.a(long, java.lang.String):android.util.Pair");
    }
}
