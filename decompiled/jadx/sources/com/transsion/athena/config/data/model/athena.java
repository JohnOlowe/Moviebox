package com.transsion.athena.config.data.model;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.cloud.tmc.offline.download.constants.OfflineConstantsKt;
import com.transsion.athena.taaneh.aethna;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* compiled from: source */
public class athena {

    /* renamed from: a  reason: collision with root package name */
    private int f51899a;

    /* renamed from: b  reason: collision with root package name */
    private long f51900b = -1;

    /* renamed from: c  reason: collision with root package name */
    private int f51901c = 0;

    /* renamed from: d  reason: collision with root package name */
    private long f51902d;

    /* renamed from: e  reason: collision with root package name */
    private int f51903e;

    /* renamed from: f  reason: collision with root package name */
    private final List<TidConfigBean> f51904f = new CopyOnWriteArrayList();

    /* renamed from: g  reason: collision with root package name */
    private String f51905g;

    /* renamed from: h  reason: collision with root package name */
    private String f51906h;

    /* renamed from: i  reason: collision with root package name */
    private int f51907i;

    /* renamed from: j  reason: collision with root package name */
    private int f51908j;

    /* renamed from: k  reason: collision with root package name */
    private String f51909k;

    public void a(int i11) {
        this.f51899a = i11;
    }

    public int b() {
        return this.f51899a;
    }

    public void c(long j11) {
        this.f51902d = j11;
    }

    public void d(String str) {
        this.f51905g = str;
    }

    public void e(int i11) {
        this.f51901c = i11;
    }

    public String f() {
        return this.f51905g;
    }

    public int g() {
        return this.f51901c;
    }

    public String h() {
        return this.f51906h;
    }

    public long i() {
        if (anehat.a((Collection<?>) this.f51904f)) {
            return 0;
        }
        return this.f51904f.get(0).getTidConfig().k();
    }

    public List<TidConfigBean> j() {
        return this.f51904f;
    }

    public long k() {
        return this.f51902d;
    }

    public boolean l() {
        return anehat.a((Collection<?>) this.f51904f);
    }

    public String m() {
        try {
            return new JSONObject().put("npt", this.f51900b).put("rt", this.f51901c).put("ver", this.f51902d).put("dim", this.f51903e).put("url", this.f51906h).put("url_config", this.f51909k).put("interval", this.f51907i).put(OfflineConstantsKt.OFFLINE, this.f51908j).put("opcode", this.f51905g).toString();
        } catch (Exception e11) {
            aethna.b(Log.getStackTraceString(e11));
            return null;
        }
    }

    public void a(TidConfigBean tidConfigBean) {
        this.f51904f.add(tidConfigBean);
    }

    public TidConfigBean b(String str) {
        for (TidConfigBean next : this.f51904f) {
            if (TextUtils.equals(next.getEvent(), str)) {
                return next;
            }
        }
        return null;
    }

    public String c() {
        String str = this.f51909k;
        return str == null ? "" : str;
    }

    public int d() {
        return this.f51903e;
    }

    public void e(String str) {
        this.f51906h = str;
    }

    public TidConfigBean a(long j11) {
        for (TidConfigBean next : this.f51904f) {
            if (next.getTid() == j11) {
                return next;
            }
        }
        return null;
    }

    public void c(String str) {
        this.f51909k = str;
    }

    public void d(int i11) {
        this.f51908j = i11;
    }

    public int e() {
        return this.f51907i;
    }

    public void b(int i11) {
        this.f51903e = i11;
    }

    public void c(int i11) {
        this.f51907i = i11;
    }

    public boolean a(long j11, int i11) {
        if (this.f51900b == -1 || j11 == -1) {
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j12 = currentTimeMillis - this.f51900b;
        if (Math.abs(j12) >= j11) {
            b(currentTimeMillis);
            return true;
        } else if (j12 < 0) {
            long j13 = this.f51900b;
            Calendar instance = Calendar.getInstance();
            instance.get(1);
            instance.get(2);
            instance.get(5);
            instance.set(11, 0);
            instance.set(12, 0);
            instance.set(13, 0);
            instance.set(14, 0);
            long timeInMillis = instance.getTimeInMillis();
            instance.add(5, 1);
            long timeInMillis2 = instance.getTimeInMillis();
            if (j13 < timeInMillis || j13 >= timeInMillis2) {
                return false;
            }
            return true;
        } else if (this.f51901c < i11) {
            return true;
        } else {
            return false;
        }
    }

    public void b(long j11) {
        this.f51900b = j11;
        this.f51901c = 0;
    }

    public boolean a() {
        return this.f51908j == 2;
    }

    @Nullable
    public static athena a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            athena athena = new athena();
            athena.f51900b = jSONObject.getLong("npt");
            athena.f51901c = jSONObject.getInt("rt");
            athena.f51902d = jSONObject.getLong("ver");
            athena.f51903e = jSONObject.optInt("dim");
            athena.f51906h = jSONObject.optString("url");
            athena.f51909k = jSONObject.optString("url_config");
            athena.f51905g = jSONObject.optString("opcode");
            athena.f51907i = jSONObject.optInt("interval");
            athena.f51908j = jSONObject.optInt(OfflineConstantsKt.OFFLINE);
            return athena;
        } catch (Exception e11) {
            aethna.b(Log.getStackTraceString(e11));
            return null;
        }
    }
}
