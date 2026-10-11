package com.transsion.athena.config.data.model;

import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.transsion.athena.taaneh.aethna;
import com.transsion.athena.taaneh.anehat;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: source */
public class enatha {

    /* renamed from: a  reason: collision with root package name */
    private long f51936a = 86400000;

    /* renamed from: b  reason: collision with root package name */
    private long f51937b = 150000;

    /* renamed from: c  reason: collision with root package name */
    private boolean f51938c = true;

    /* renamed from: d  reason: collision with root package name */
    private String f51939d = "";

    /* renamed from: e  reason: collision with root package name */
    private JSONObject f51940e;

    /* renamed from: f  reason: collision with root package name */
    private long f51941f = 0;

    /* renamed from: g  reason: collision with root package name */
    private long f51942g = -1;

    /* renamed from: h  reason: collision with root package name */
    private int f51943h = 0;

    /* renamed from: i  reason: collision with root package name */
    private boolean f51944i = false;

    /* renamed from: j  reason: collision with root package name */
    private String f51945j;

    /* renamed from: k  reason: collision with root package name */
    private List<String> f51946k = new ArrayList();

    /* renamed from: l  reason: collision with root package name */
    private List<byte[]> f51947l = new ArrayList();

    /* renamed from: m  reason: collision with root package name */
    private Pair<Integer, Integer> f51948m = new Pair<>(3, 6);

    /* renamed from: n  reason: collision with root package name */
    private String f51949n;

    /* renamed from: o  reason: collision with root package name */
    private int f51950o = 6;

    /* renamed from: p  reason: collision with root package name */
    private int f51951p = 10;

    public void a(JSONArray jSONArray) throws JSONException {
        if (jSONArray != null && jSONArray.length() != 0) {
            this.f51946k.clear();
            this.f51947l.clear();
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                this.f51946k.add(jSONArray.getString(i11));
                this.f51947l.add(jSONArray.getString(i11).getBytes());
            }
        }
    }

    public void b(JSONObject jSONObject) {
        this.f51940e = jSONObject;
    }

    public void c(long j11) {
        this.f51942g = j11;
    }

    public void d(long j11) {
        this.f51936a = j11;
    }

    public void e(long j11) {
        if (j11 > 0) {
            this.f51937b = j11;
        }
    }

    public long f() {
        return this.f51937b;
    }

    public String g() {
        if (TextUtils.isEmpty(this.f51949n)) {
            return "Asia/Shanghai";
        }
        return this.f51949n;
    }

    public int h() {
        return this.f51951p;
    }

    public long i() {
        return this.f51941f;
    }

    public JSONObject j() {
        try {
            JSONArray jSONArray = new JSONArray();
            for (String put : this.f51946k) {
                jSONArray.put(put);
            }
            JSONObject put2 = new JSONObject().put("pd", this.f51936a).put("dlt", this.f51951p).put("th", this.f51937b).put("once", this.f51938c).put("url", this.f51939d).put("tidUrls", this.f51940e).put("version", this.f51941f).put("npt", this.f51942g).put("rt", this.f51943h).put("dd", this.f51944i).put("ddv", this.f51945j).put(TtmlNode.TAG_P, jSONArray).put("tz", this.f51949n).put("geo", this.f51950o);
            return put2.put("delays", this.f51948m.first + "," + this.f51948m.second);
        } catch (Exception e11) {
            aethna.b(Log.getStackTraceString(e11));
            return null;
        }
    }

    public void b(boolean z10) {
        this.f51938c = z10;
    }

    public long c() {
        return this.f51936a;
    }

    public int d() {
        return this.f51943h;
    }

    public int e() {
        try {
            int intValue = ((Integer) this.f51948m.first).intValue();
            int intValue2 = ((Integer) this.f51948m.second).intValue();
            int i11 = anehat.f52104e;
            return new Random().nextInt((intValue2 - intValue) + 1) + intValue;
        } catch (Exception e11) {
            e11.printStackTrace();
            return 6;
        }
    }

    public void f(long j11) {
        this.f51941f = j11;
    }

    public List<byte[]> b() {
        return this.f51947l;
    }

    public void c(int i11) {
        this.f51943h = i11;
    }

    public void d(int i11) {
        this.f51951p = i11;
    }

    public void b(String str) {
        this.f51949n = str;
    }

    public void c(String str) {
        this.f51939d = str;
    }

    public void b(int i11) {
        if (i11 <= 0 || i11 >= 12) {
            i11 = 6;
        }
        this.f51950o = i11;
    }

    public void b(long j11) {
        this.f51942g = j11;
        this.f51943h = 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String a(long r1) {
        /*
            r0 = this;
            java.lang.String r1 = java.lang.String.valueOf(r1)
            org.json.JSONObject r2 = r0.f51940e
            if (r2 == 0) goto L_0x001d
            boolean r2 = r2.has(r1)
            if (r2 == 0) goto L_0x001d
            org.json.JSONObject r2 = r0.f51940e     // Catch:{ Exception -> 0x0015 }
            java.lang.String r1 = r2.getString(r1)     // Catch:{ Exception -> 0x0015 }
            goto L_0x001e
        L_0x0015:
            r1 = move-exception
            java.lang.String r1 = android.util.Log.getStackTraceString(r1)
            com.transsion.athena.taaneh.aethna.b(r1)
        L_0x001d:
            r1 = 0
        L_0x001e:
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L_0x0026
            java.lang.String r1 = r0.f51939d
        L_0x0026:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.config.data.model.enatha.a(long):java.lang.String");
    }

    public void a(boolean z10) {
        this.f51944i = z10;
    }

    public void a(String str) {
        this.f51945j = str;
    }

    public void a(int i11, int i12) {
        this.f51948m = new Pair<>(Integer.valueOf(i11), Integer.valueOf(i12));
    }

    public int a() {
        return this.f51950o;
    }

    public boolean a(int i11) {
        if (this.f51942g == -1 || this.f51936a == -1) {
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j11 = currentTimeMillis - this.f51942g;
        if (Math.abs(j11) >= this.f51936a) {
            b(currentTimeMillis);
            return true;
        } else if (j11 < 0) {
            return false;
        } else {
            if (this.f51943h < i11) {
                return true;
            }
            return false;
        }
    }

    @Nullable
    public static enatha a(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                enatha enatha = new enatha();
                enatha.f51936a = jSONObject.getLong("pd");
                enatha.f51937b = jSONObject.getLong("th");
                enatha.f51938c = jSONObject.getBoolean("once");
                if (jSONObject.has("url")) {
                    enatha.f51939d = jSONObject.getString("url");
                }
                if (jSONObject.has("tidUrls")) {
                    enatha.f51940e = jSONObject.getJSONObject("tidUrls");
                }
                enatha.f51941f = jSONObject.getLong("version");
                enatha.f51942g = jSONObject.getLong("npt");
                enatha.f51943h = jSONObject.getInt("rt");
                enatha.f51944i = jSONObject.getBoolean("dd");
                enatha.f51945j = jSONObject.optString("ddv", (String) null);
                if (jSONObject.has(TtmlNode.TAG_P)) {
                    enatha.a(jSONObject.getJSONArray(TtmlNode.TAG_P));
                }
                if (jSONObject.has("delays")) {
                    String[] split = jSONObject.getString("delays").split(",");
                    enatha.f51948m = new Pair<>(Integer.valueOf(Integer.parseInt(split[0])), Integer.valueOf(Integer.parseInt(split[1])));
                }
                if (jSONObject.has("tz")) {
                    enatha.f51949n = jSONObject.getString("tz");
                }
                int i11 = 6;
                int optInt = jSONObject.optInt("geo", 6);
                if (optInt > 0) {
                    if (optInt < 12) {
                        i11 = optInt;
                    }
                }
                enatha.f51950o = i11;
                if (jSONObject.has("dlt")) {
                    enatha.f51951p = jSONObject.getInt("dlt");
                }
                return enatha;
            } catch (Exception e11) {
                aethna.b(Log.getStackTraceString(e11));
            }
        }
        return null;
    }
}
