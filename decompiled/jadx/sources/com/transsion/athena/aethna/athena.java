package com.transsion.athena.aethna;

import android.os.Handler;
import android.util.Pair;
import androidx.core.app.NotificationCompat;
import com.transsion.api.gateway.utils.SafeStringUtils;
import com.transsion.athena.config.data.model.TidConfigBean;
import com.transsion.athena.config.data.model.anateh;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.config.data.model.enatha;
import com.transsion.athena.taaneh.aethna;
import com.transsion.athena.taaneh.anehat;
import java.security.SecureRandom;
import java.util.Collection;
import java.util.List;
import org.json.JSONObject;

/* compiled from: source */
public class athena {

    /* renamed from: a  reason: collision with root package name */
    private static volatile athena f51862a;

    /* renamed from: b  reason: collision with root package name */
    public static SecureRandom f51863b = new SecureRandom();

    /* renamed from: c  reason: collision with root package name */
    private final com.transsion.athena.aethna.anehat.athena f51864c = com.transsion.athena.aethna.anehat.athena.a(com.transsion.athena.aethna.anehat.aethna.athena.b());

    /* renamed from: d  reason: collision with root package name */
    private volatile boolean f51865d;

    private athena() {
    }

    public static athena c() {
        if (f51862a == null) {
            synchronized (athena.class) {
                try {
                    if (f51862a == null) {
                        f51862a = new athena();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f51862a;
    }

    public TidConfigBean a(int i11, String str) {
        com.transsion.athena.config.data.model.athena a11 = this.f51864c.b().a(i11);
        if (a11 != null) {
            return a11.b(str);
        }
        return null;
    }

    public TidConfigBean b(long j11) {
        anateh b11 = this.f51864c.b();
        b11.getClass();
        com.transsion.athena.config.data.model.athena a11 = b11.a(anehat.a(j11));
        if (a11 == null) {
            return null;
        }
        for (TidConfigBean next : a11.j()) {
            if (next.getTid() == j11) {
                return next;
            }
        }
        return null;
    }

    public List<byte[]> d() {
        return this.f51864c.b().b().b();
    }

    public int e() {
        return this.f51864c.b().b().e();
    }

    public String f() {
        return this.f51864c.b().b().g();
    }

    public int g() {
        return this.f51864c.b().b().h();
    }

    public void h() {
        this.f51864c.d();
        this.f51865d = true;
    }

    public Pair<Integer, byte[]> i() {
        return this.f51864c.e();
    }

    public void j() {
        this.f51864c.f();
    }

    public void k() {
        this.f51864c.g();
    }

    public void l() {
        this.f51864c.h();
    }

    public int a(long j11, float f11) {
        if (!this.f51865d) {
            aethna.a("isTidEnable init not completed");
            return 101;
        } else if (!ehanat.r()) {
            aethna.a("isTidEnable sdk disable");
            return 100;
        } else {
            enatha b11 = this.f51864c.b().b();
            anateh b12 = this.f51864c.b();
            b12.getClass();
            com.transsion.athena.config.data.model.athena a11 = b12.a(anehat.a(j11));
            if (!com.transsion.athena.config.data.model.anehat.a((Collection<?>) b11.b()) && a11 != null && !a11.l()) {
                TidConfigBean a12 = a11.a(j11);
                if (a12 == null) {
                    aethna.a("isTidEnable tid config is null");
                    return 103;
                } else if (!a12.inSamplingRange()) {
                    aethna.a("isTidEnable tid " + a12.getTid() + " is not in sampling range");
                    return 105;
                } else if (a12.isEnable()) {
                    return 0;
                } else {
                    aethna.a("isTidEnable tid config is closed");
                    return 104;
                }
            } else if (ehanat.p()) {
                return a(f11) ? 0 : 105;
            } else {
                return 102;
            }
        }
    }

    public com.transsion.athena.config.data.model.athena b(int i11) {
        return this.f51864c.b().a(i11);
    }

    public int b() {
        return this.f51864c.b().b().a();
    }

    public List<TidConfigBean> c(int i11) {
        return this.f51864c.b(i11);
    }

    public int a(int i11, String str, float f11) {
        if (!this.f51865d) {
            aethna.a("isTidEnable init not completed");
            return 101;
        } else if (!ehanat.r()) {
            aethna.a("isTidEnable sdk disable");
            return 100;
        } else {
            enatha b11 = this.f51864c.b().b();
            com.transsion.athena.config.data.model.athena a11 = this.f51864c.b().a(i11);
            if (!com.transsion.athena.config.data.model.anehat.a((Collection<?>) b11.b()) && a11 != null && !a11.l()) {
                TidConfigBean b12 = a11.b(str);
                if (b12 == null) {
                    try {
                        if (!anehat.b()) {
                            return 103;
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(SafeStringUtils.SP_APPID, i11);
                        jSONObject.put(NotificationCompat.CATEGORY_EVENT, str);
                        aethna.b("invalid or not registered:%s", jSONObject.toString());
                        return 103;
                    } catch (Exception e11) {
                        aethna.b("checkTidEnable exception:%s", e11.getMessage());
                        return 103;
                    }
                } else if (!b12.inSamplingRange()) {
                    aethna.a("isTidEnable device is not in sampling range");
                    return 105;
                } else if (b12.isEnable()) {
                    return 0;
                } else {
                    aethna.a("isTidEnable tid config is closed");
                    return 104;
                }
            } else if (!ehanat.p() || "location#page_view#athena_anr_full#athena_crash_full".contains(str)) {
                return 102;
            } else {
                if (a(f11)) {
                    return 0;
                }
                return 105;
            }
        }
    }

    private boolean a(float f11) {
        if (f11 == 1.0f) {
            return true;
        }
        int i11 = (int) (10000.0f * f11);
        int abs = Math.abs(f51863b.nextInt()) % 10000;
        boolean z10 = abs < i11;
        aethna.a("checkSamplingRate false, samplingRate : %f, samplingRateInTenThousand : %d, randomHash : %d", Float.valueOf(f11), Integer.valueOf(i11), Integer.valueOf(abs));
        return z10;
    }

    public void a(Handler handler, aethna aethna) {
        this.f51864c.a(handler, aethna);
    }

    public void a(int i11) {
        this.f51864c.a(i11);
    }

    public void a(List<com.transsion.athena.config.data.model.athena> list) {
        this.f51864c.a(list);
    }

    public List<com.transsion.athena.config.data.model.athena> a() {
        return this.f51864c.a();
    }

    public com.transsion.athena.config.data.model.aethna a(long j11) {
        return this.f51864c.a(j11);
    }

    public void a(String str) {
        this.f51864c.a(str);
    }

    public void a(com.transsion.athena.config.data.model.athena athena, String str) {
        this.f51864c.a(athena, str);
    }
}
