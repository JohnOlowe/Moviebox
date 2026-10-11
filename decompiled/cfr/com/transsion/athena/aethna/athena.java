/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.aethna;

import android.os.Handler;
import android.util.Pair;
import com.transsion.athena.aethna.aethna;
import com.transsion.athena.config.data.model.TidConfigBean;
import com.transsion.athena.config.data.model.anateh;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.config.data.model.enatha;
import com.transsion.athena.taaneh.anehat;
import java.io.Serializable;
import java.security.SecureRandom;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

public class athena {
    private static volatile athena a;
    public static SecureRandom b;
    private final com.transsion.athena.aethna.anehat.athena c;
    private volatile boolean d;

    static {
        SecureRandom secureRandom;
        b = secureRandom = new SecureRandom();
    }

    private athena() {
        com.transsion.athena.aethna.anehat.athena athena2;
        this.c = athena2 = com.transsion.athena.aethna.anehat.athena.a(com.transsion.athena.aethna.anehat.aethna.athena.b());
    }

    private boolean a(float f9) {
        float f10 = 1.0f;
        float f11 = f9 == f10 ? 0 : (f9 > f10 ? (int)1 : -1);
        boolean bl = true;
        if (f11 != false) {
            f10 = 10000.0f * f9;
            f11 = (int)f10;
            Serializable serializable = b;
            int n8 = Math.abs(serializable.nextInt()) % 10000;
            boolean bl2 = n8 < f11 ? bl : false;
            Float f12 = Float.valueOf(f9);
            Integer n9 = (int)f11;
            serializable = Integer.valueOf(n8);
            Object[] objectArray = new Object[3];
            objectArray[0] = f12;
            objectArray[bl] = n9;
            objectArray[2] = serializable;
            com.transsion.athena.taaneh.aethna.a("checkSamplingRate false, samplingRate : %f, samplingRateInTenThousand : %d, randomHash : %d", objectArray);
            return bl2;
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static athena c() {
        Object object = a;
        if (object != null) return a;
        object = athena.class;
        synchronized (object) {
            try {
                athena athena2 = a;
                if (athena2 != null) return a;
                a = athena2 = new athena();
                return a;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    public int a(int n8, String object, float f9) {
        String string2;
        int n9 = 1;
        boolean bl = this.d;
        if (!bl) {
            com.transsion.athena.taaneh.aethna.a("isTidEnable init not completed");
            return 101;
        }
        bl = ehanat.r();
        if (!bl) {
            com.transsion.athena.taaneh.aethna.a("isTidEnable sdk disable");
            return 100;
        }
        Object object2 = this.c.b().b();
        com.transsion.athena.config.data.model.athena athena2 = this.c.b().a(n8);
        object2 = ((enatha)object2).b();
        bl = com.transsion.athena.config.data.model.anehat.a((Collection)object2);
        int n10 = 105;
        if (!bl && athena2 != null && !(bl = athena2.l())) {
            Object object3 = athena2.b((String)object);
            if (object3 == null) {
                block18: {
                    boolean bl2 = anehat.b();
                    if (!bl2) break block18;
                    object3 = new JSONObject();
                    object2 = "appid";
                    object3.put((String)object2, n8);
                    String string3 = "event";
                    object3.put(string3, object);
                    string3 = "invalid or not registered:%s";
                    object = object3.toString();
                    object3 = new Object[n9];
                    object3[0] = object;
                    try {
                        com.transsion.athena.taaneh.aethna.b(string3, object3);
                    }
                    catch (Exception exception) {
                        string3 = exception.getMessage();
                        object = new Object[n9];
                        object[0] = string3;
                        string3 = "checkTidEnable exception:%s";
                        com.transsion.athena.taaneh.aethna.b(string3, object);
                    }
                }
                return 103;
            }
            n8 = object3.inSamplingRange() ? 1 : 0;
            if (n8 == 0) {
                com.transsion.athena.taaneh.aethna.a("isTidEnable device is not in sampling range");
                return n10;
            }
            n8 = object3.isEnable() ? 1 : 0;
            if (n8 != 0) {
                return 0;
            }
            com.transsion.athena.taaneh.aethna.a("isTidEnable tid config is closed");
            return 104;
        }
        n8 = ehanat.p() ? 1 : 0;
        if (n8 != 0 && (n8 = (int)((string2 = "location#page_view#athena_anr_full#athena_crash_full").contains((CharSequence)object) ? 1 : 0)) == 0) {
            n8 = this.a(f9) ? 1 : 0;
            if (n8 != 0) {
                return 0;
            }
            return n10;
        }
        return 102;
    }

    public int a(long l8, float f9) {
        boolean bl = this.d;
        if (!bl) {
            com.transsion.athena.taaneh.aethna.a("isTidEnable init not completed");
            return 101;
        }
        bl = ehanat.r();
        if (!bl) {
            com.transsion.athena.taaneh.aethna.a("isTidEnable sdk disable");
            return 100;
        }
        Object object = this.c.b().b();
        Object object2 = this.c.b();
        object2.getClass();
        int n8 = anehat.a(l8);
        object2 = ((anateh)object2).a(n8);
        object = ((enatha)object).b();
        bl = com.transsion.athena.config.data.model.anehat.a((Collection)object);
        n8 = 0;
        int n9 = 105;
        if (!bl && object2 != null && !(bl = ((com.transsion.athena.config.data.model.athena)object2).l())) {
            TidConfigBean tidConfigBean = ((com.transsion.athena.config.data.model.athena)object2).a(l8);
            if (tidConfigBean == null) {
                com.transsion.athena.taaneh.aethna.a("isTidEnable tid config is null");
                return 103;
            }
            boolean bl2 = tidConfigBean.inSamplingRange();
            if (!bl2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("isTidEnable tid ");
                long l9 = tidConfigBean.getTid();
                stringBuilder.append(l9);
                stringBuilder.append(" is not in sampling range");
                com.transsion.athena.taaneh.aethna.a(stringBuilder.toString());
                return n9;
            }
            boolean bl3 = tidConfigBean.isEnable();
            if (bl3) {
                return 0;
            }
            com.transsion.athena.taaneh.aethna.a("isTidEnable tid config is closed");
            return 104;
        }
        boolean bl4 = ehanat.p();
        if (bl4) {
            bl4 = this.a(f9);
            if (bl4) {
                return 0;
            }
            return n9;
        }
        return 102;
    }

    public TidConfigBean a(int n8, String string2) {
        anateh anateh2 = this.c.b();
        com.transsion.athena.config.data.model.athena athena2 = anateh2.a(n8);
        if (athena2 != null) {
            return athena2.b(string2);
        }
        return null;
    }

    public com.transsion.athena.config.data.model.aethna a(long l8) {
        return this.c.a(l8);
    }

    public List a() {
        return this.c.a();
    }

    public void a(int n8) {
        this.c.a(n8);
    }

    public void a(Handler handler, aethna aethna2) {
        this.c.a(handler, aethna2);
    }

    public void a(com.transsion.athena.config.data.model.athena athena2, String string2) {
        this.c.a(athena2, string2);
    }

    public void a(String string2) {
        this.c.a(string2);
    }

    public void a(List list2) {
        this.c.a(list2);
    }

    public int b() {
        return this.c.b().b().a();
    }

    public TidConfigBean b(long l8) {
        Iterator iterator = this.c.b();
        iterator.getClass();
        int n8 = anehat.a(l8);
        iterator = ((anateh)((Object)iterator)).a(n8);
        n8 = 0;
        TidConfigBean tidConfigBean = null;
        if (iterator != null) {
            boolean bl;
            iterator = ((com.transsion.athena.config.data.model.athena)((Object)iterator)).j().iterator();
            while (bl = iterator.hasNext()) {
                TidConfigBean tidConfigBean2 = (TidConfigBean)iterator.next();
                long l9 = tidConfigBean2.getTid();
                long l10 = l9 - l8;
                long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
                if (l11 != false) continue;
                tidConfigBean = tidConfigBean2;
                break;
            }
        }
        return tidConfigBean;
    }

    public com.transsion.athena.config.data.model.athena b(int n8) {
        return this.c.b().a(n8);
    }

    public List c(int n8) {
        return this.c.b(n8);
    }

    public List d() {
        return this.c.b().b().b();
    }

    public int e() {
        return this.c.b().b().e();
    }

    public String f() {
        return this.c.b().b().g();
    }

    public int g() {
        return this.c.b().b().h();
    }

    public void h() {
        this.c.d();
        this.d = true;
    }

    public Pair i() {
        return this.c.e();
    }

    public void j() {
        this.c.f();
    }

    public void k() {
        this.c.g();
    }

    public void l() {
        this.c.h();
    }
}

