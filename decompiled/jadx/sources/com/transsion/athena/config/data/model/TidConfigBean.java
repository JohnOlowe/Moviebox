package com.transsion.athena.config.data.model;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.transsion.athena.taaneh.aatnhe;
import com.transsion.athena.taaneh.aethna;
import com.transsion.athena.taaneh.anehat;
import com.transsion.athena.taaneh.athena;
import com.transsion.ga.AthenaAnalytics;
import org.json.JSONObject;

/* compiled from: source */
public class TidConfigBean {
    public static final int REASON_ATHENA_DISABLE = 100;
    public static final int REASON_CONFIG_NOT_READY = 102;
    public static final int REASON_DB_EXCEPTION = 106;
    public static final int REASON_INITIALIZING = 101;
    public static final int REASON_NONE = 0;
    public static final int REASON_SAMPLING_RATE = 105;
    public static final int REASON_TID_DISABLE = 104;
    public static final int REASON_TID_NOT_EXIST = 103;

    /* renamed from: a  reason: collision with root package name */
    private long f51876a;

    /* renamed from: b  reason: collision with root package name */
    private String f51877b;

    /* renamed from: c  reason: collision with root package name */
    private aatnhe f51878c;

    /* renamed from: d  reason: collision with root package name */
    private long f51879d;

    public TidConfigBean() {
        this.f51878c = new aatnhe();
    }

    @Nullable
    public static TidConfigBean fromJSON(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            TidConfigBean tidConfigBean = new TidConfigBean();
            tidConfigBean.setTid(jSONObject.getLong("tid"));
            tidConfigBean.setTidConfig(aatnhe.a(jSONObject.getJSONObject("tidConfig")));
            return tidConfigBean;
        } catch (Exception e11) {
            aethna.b(Log.getStackTraceString(e11));
            return null;
        }
    }

    public boolean allowTrack(long j11) {
        if (this.f51878c.b() != 0 && j11 < this.f51879d + this.f51878c.b()) {
            return false;
        }
        return true;
    }

    public boolean allowUpload(long j11) {
        boolean z10;
        boolean z11;
        long j12 = this.f51878c.j();
        long i11 = this.f51878c.i();
        if (j12 == -1 || i11 == -1) {
            return false;
        }
        if (Math.abs(j11 - j12) >= i11) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f51878c.f() <= 0 || this.f51878c.f() > this.f51878c.a()) {
            z11 = false;
        } else {
            z11 = true;
        }
        int g11 = this.f51878c.g();
        if (g11 != 0 && (g11 != 1 || !aatnhe.d(AthenaAnalytics.J()))) {
            return false;
        }
        if (z10 || z11) {
            return true;
        }
        return false;
    }

    public String getEvent() {
        return this.f51877b;
    }

    public long getTid() {
        return this.f51876a;
    }

    public aatnhe getTidConfig() {
        return this.f51878c;
    }

    public boolean inSamplingRange() {
        String str;
        boolean z10;
        boolean z11;
        int abs;
        int d11 = this.f51878c.d();
        int c11 = this.f51878c.c();
        int e11 = this.f51878c.e();
        int m11 = this.f51878c.m();
        int l11 = this.f51878c.l();
        if (m11 == 100 && d11 == 0 && c11 == 100 && e11 == 1 && l11 == 1) {
            return true;
        }
        if (!TextUtils.isEmpty(anehat.a())) {
            str = anehat.a();
        } else {
            str = athena.b(AthenaAnalytics.J());
        }
        if (TextUtils.isEmpty(str) || ((abs = Math.abs(str.hashCode()) % (e11 * 100)) >= d11 && abs <= c11)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (Math.abs(com.transsion.athena.aethna.athena.f51863b.nextInt()) % (l11 * 100) < m11) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (anehat.b()) {
            aethna.c("gaidHashHit: " + z10 + " eventHashHit: " + z11 + " gmin = " + d11 + " gmax = " + c11);
        }
        if (!z10 || !z11) {
            return false;
        }
        return true;
    }

    public boolean isCacheEnable() {
        if (this.f51878c.h() == 0) {
            return true;
        }
        return false;
    }

    public boolean isEnable() {
        aatnhe aatnhe = this.f51878c;
        if (aatnhe == null || aatnhe.i() < 0) {
            return false;
        }
        return true;
    }

    public void setEvent(String str) {
        this.f51877b = str;
    }

    public void setLastTTime(long j11) {
        this.f51879d = j11;
    }

    public void setTid(long j11) {
        this.f51876a = j11;
    }

    public void setTidConfig(aatnhe aatnhe) {
        this.f51878c = aatnhe;
    }

    public JSONObject toJSON() {
        try {
            return new JSONObject().put("tid", getTid()).put("tidConfig", this.f51878c.n());
        } catch (Exception e11) {
            aethna.b(Log.getStackTraceString(e11));
            return null;
        }
    }

    public TidConfigBean(long j11, String str, aatnhe aatnhe) {
        new aatnhe();
        this.f51876a = j11;
        this.f51877b = str;
        this.f51878c = aatnhe;
    }
}
