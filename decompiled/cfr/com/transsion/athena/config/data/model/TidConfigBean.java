/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.config.data.model;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.transsion.athena.aethna.athena;
import com.transsion.athena.config.data.model.aatnhe;
import com.transsion.athena.taaneh.aethna;
import com.transsion.athena.taaneh.anehat;
import com.transsion.ga.AthenaAnalytics;
import java.util.Random;
import org.json.JSONObject;

public class TidConfigBean {
    public static final int REASON_ATHENA_DISABLE = 100;
    public static final int REASON_CONFIG_NOT_READY = 102;
    public static final int REASON_DB_EXCEPTION = 106;
    public static final int REASON_INITIALIZING = 101;
    public static final int REASON_NONE = 0;
    public static final int REASON_SAMPLING_RATE = 105;
    public static final int REASON_TID_DISABLE = 104;
    public static final int REASON_TID_NOT_EXIST = 103;
    private long a;
    private String b;
    private aatnhe c;
    private long d;

    public TidConfigBean() {
        aatnhe aatnhe2;
        this.c = aatnhe2 = new aatnhe();
    }

    public TidConfigBean(long l8, String string2, aatnhe aatnhe2) {
        new aatnhe();
        this.a = l8;
        this.b = string2;
        this.c = aatnhe2;
    }

    public static TidConfigBean fromJSON(JSONObject object) {
        if (object != null) {
            TidConfigBean tidConfigBean = new TidConfigBean();
            String string2 = "tid";
            long l8 = ((JSONObject)object).getLong(string2);
            tidConfigBean.setTid(l8);
            string2 = "tidConfig";
            object = ((JSONObject)object).getJSONObject(string2);
            object = aatnhe.a((JSONObject)object);
            try {
                tidConfigBean.setTidConfig((aatnhe)object);
                return tidConfigBean;
            }
            catch (Exception exception) {
                object = Log.getStackTraceString(exception);
                aethna.b((String)object);
            }
        }
        return null;
    }

    public boolean allowTrack(long l8) {
        aatnhe aatnhe2 = this.c;
        long l9 = aatnhe2.b();
        long l10 = 0L;
        long l11 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
        boolean bl = true;
        if (l11 == false) {
            return bl;
        }
        l10 = this.d;
        aatnhe2 = this.c;
        long l12 = aatnhe2.b();
        long l13 = l8 - (l10 += l12);
        long l14 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
        if (l14 < 0) {
            bl = false;
        }
        return bl;
    }

    public boolean allowUpload(long l8) {
        long l9;
        aatnhe aatnhe2 = this.c;
        long l10 = aatnhe2.j();
        aatnhe aatnhe3 = this.c;
        long l11 = aatnhe3.i();
        long l12 = -1;
        long l13 = l10 == l12 ? 0 : (l10 < l12 ? -1 : 1);
        int n8 = 0;
        if (l13 != false && (l9 = l11 == l12 ? 0 : (l11 < l12 ? -1 : 1)) != false) {
            Object object;
            int n9;
            l8 = Math.abs(l8 - l10);
            long l14 = l8 == l11 ? 0 : (l8 < l11 ? -1 : 1);
            int n10 = 1;
            l14 = l14 >= 0 ? (long)n10 : (long)0;
            aatnhe2 = this.c;
            int n11 = aatnhe2.f();
            if (n11 > 0 && (n11 = (aatnhe2 = this.c).f()) <= (n9 = ((aatnhe)(object = this.c)).a())) {
                n11 = n10;
            } else {
                n11 = 0;
                aatnhe2 = null;
            }
            object = this.c;
            n9 = ((aatnhe)object).g();
            if ((n9 == 0 || n9 == n10 && (n9 = (int)(com.transsion.athena.taaneh.aatnhe.d((Context)(object = AthenaAnalytics.J())) ? 1 : 0)) != 0) && (l14 != false || n11 != 0)) {
                n8 = n10;
            }
        }
        return n8 != 0;
    }

    public String getEvent() {
        return this.b;
    }

    public long getTid() {
        return this.a;
    }

    public aatnhe getTidConfig() {
        return this.c;
    }

    public boolean inSamplingRange() {
        Object object = this.c;
        int n8 = ((aatnhe)object).d();
        aatnhe aatnhe2 = this.c;
        int n9 = aatnhe2.c();
        aatnhe aatnhe3 = this.c;
        int n10 = aatnhe3.e();
        aatnhe aatnhe4 = this.c;
        int n11 = aatnhe4.m();
        Object object2 = this.c;
        int n12 = ((aatnhe)object2).l();
        int n13 = 1;
        int n14 = 100;
        if (n11 == n14 && n8 == 0 && n9 == n14 && n10 == n13 && n12 == n13) {
            return n13 != 0;
        }
        Object object3 = anehat.a();
        int n15 = TextUtils.isEmpty((CharSequence)object3);
        object3 = n15 == 0 ? anehat.a() : com.transsion.athena.taaneh.athena.b(AthenaAnalytics.J());
        boolean bl = TextUtils.isEmpty((CharSequence)object3);
        if (!(bl || (n15 = Math.abs(((String)object3).hashCode()) % (n10 *= n14)) >= n8 && n15 <= n9)) {
            n10 = 0;
            aatnhe3 = null;
        } else {
            n10 = n13;
        }
        object3 = athena.b;
        n15 = Math.abs(((Random)object3).nextInt());
        if ((n15 %= (n12 *= n14)) < n11) {
            n11 = n13;
        } else {
            n11 = 0;
            aatnhe4 = null;
        }
        n12 = anehat.b() ? 1 : 0;
        if (n12 != 0) {
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("gaidHashHit: ");
            ((StringBuilder)object2).append(n10 != 0);
            ((StringBuilder)object2).append(" eventHashHit: ");
            ((StringBuilder)object2).append(n11 != 0);
            String string2 = " gmin = ";
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append(n8);
            ((StringBuilder)object2).append(" gmax = ");
            ((StringBuilder)object2).append(n9);
            object = ((StringBuilder)object2).toString();
            aethna.c((String)object);
        }
        if (n10 == 0 || n11 == 0) {
            n13 = 0;
        }
        return n13 != 0;
    }

    public boolean isCacheEnable() {
        aatnhe aatnhe2 = this.c;
        int n8 = aatnhe2.h();
        if (!n8) {
            n8 = 1;
        } else {
            n8 = 0;
            aatnhe2 = null;
        }
        return n8 != 0;
    }

    public boolean isEnable() {
        long l8;
        long l9;
        long l10;
        int n8;
        aatnhe aatnhe2 = this.c;
        if (aatnhe2 != null && (n8 = (l10 = (l9 = aatnhe2.i()) - (l8 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1)) >= 0) {
            n8 = 1;
        } else {
            n8 = 0;
            aatnhe2 = null;
        }
        return n8 != 0;
    }

    public void setEvent(String string2) {
        this.b = string2;
    }

    public void setLastTTime(long l8) {
        this.d = l8;
    }

    public void setTid(long l8) {
        this.a = l8;
    }

    public void setTidConfig(aatnhe aatnhe2) {
        this.c = aatnhe2;
    }

    public JSONObject toJSON() {
        String string2;
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            string2 = "tid";
        }
        catch (Exception exception) {
            aethna.b(Log.getStackTraceString(exception));
            return null;
        }
        long l8 = this.getTid();
        jSONObject = jSONObject.put(string2, l8);
        string2 = "tidConfig";
        Object object = this.c;
        object = ((aatnhe)object).n();
        return jSONObject.put(string2, object);
    }
}

