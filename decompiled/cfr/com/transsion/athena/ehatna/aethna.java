/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.ehatna;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.transsion.athena.data.Track;
import com.transsion.athena.ehatna.athena;
import com.transsion.ga.AthenaAnalytics;
import java.io.FileInputStream;
import java.io.IOException;
import k4.a;
import org.json.JSONObject;

public class aethna {
    private static volatile aethna a;
    private athena b;
    private String c;
    private boolean d;
    private long e = -1;
    private volatile boolean f;

    private aethna() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static aethna b() {
        Object object = a;
        if (object != null) return a;
        object = aethna.class;
        synchronized (object) {
            try {
                aethna aethna2 = a;
                if (aethna2 != null) return a;
                a = aethna2 = new aethna();
                return a;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    public long a(long l8, long l9) {
        boolean bl = this.d;
        if (bl) {
            athena athena2 = this.b;
            long l10 = athena2.a + l9;
            l8 = athena2.b;
            return l10 - l8;
        }
        return l8;
    }

    public String a() {
        return this.c;
    }

    public void a(Track track) {
        boolean bl = this.d;
        if (bl) {
            athena athena2 = this.b;
            long l8 = athena2.a;
            long l9 = track.getTrackErTs();
            athena athena3 = this.b;
            long l10 = athena3.b;
            l9 -= l10;
            long l11 = (l8 += l9) - (l9 = 1633017600000L);
            long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
            if (l12 < 0) {
                l8 = track.getTrackTs();
            }
            track.setTrackTs(l8);
        } else {
            String string2 = this.c;
            bl = TextUtils.isEmpty(string2);
            if (!bl) {
                string2 = this.c;
                track.setBootId(string2);
            }
        }
    }

    public void a(boolean bl) {
        this.f = bl;
        if (bl) {
            long l8;
            this.e = l8 = SystemClock.elapsedRealtime();
        }
    }

    public boolean a(long l8) {
        block18: {
            Object object = null;
            this.f = false;
            this.e = -1;
            long l9 = 1633017600000L;
            long l10 = l8 - l9;
            long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
            if (l11 > 0) {
                athena athena2;
                long l12 = System.currentTimeMillis();
                long l13 = SystemClock.elapsedRealtime();
                String string2 = this.c;
                Object object2 = athena2;
                this.b = athena2 = new athena(l8, l13, string2);
                long l14 = (l8 = Math.abs(l12 - l8)) - (l12 = 600000L);
                long l15 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
                if (l15 > 0) {
                    l15 = 1;
                    this.d = l15;
                }
                Object object3 = this.c;
                l15 = (long)TextUtils.isEmpty((CharSequence)object3);
                if (l15 != false) break block18;
                object3 = AthenaAnalytics.J();
                object3 = k4.a.a((Context)object3);
                String string3 = "base_time";
                object = this.b;
                object.getClass();
                JSONObject jSONObject = new JSONObject();
                long l16 = ((athena)object).a;
                String string4 = "serverTime";
                jSONObject = jSONObject.put(string4, l16);
                l16 = ((athena)object).b;
                string4 = "elapsedRealtime";
                jSONObject = jSONObject.put(string4, l16);
                object = ((athena)object).c;
                object2 = "bootId";
                object = jSONObject.put((String)object2, object);
                object = ((JSONObject)object).toString();
                try {
                    ((a)object3).g(string3, (String)object);
                }
                catch (Exception exception) {
                    object3 = Log.getStackTraceString(exception);
                    com.transsion.athena.taaneh.aethna.b((String)object3);
                }
            } else {
                athena athena3;
                long l17 = System.currentTimeMillis();
                long l18 = SystemClock.elapsedRealtime();
                String string5 = this.c;
                athena athena4 = athena3;
                this.b = athena3 = new athena(l17, l18, string5);
                this.d = false;
            }
        }
        return this.d;
    }

    public long c() {
        athena athena2 = this.b;
        if (athena2 != null) {
            long l8 = athena2.a;
            long l9 = athena2.b;
            return l8 - l9;
        }
        return 0L;
    }

    /*
     * Loose catch block
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d() {
        athena athena2;
        boolean bl;
        Object object;
        Object object2;
        Object object3;
        String string2;
        block17: {
            int n8;
            block19: {
                block16: {
                    void var1_4;
                    block18: {
                        string2 = "base_time";
                        try {
                            object3 = AthenaAnalytics.J();
                            object3 = k4.a.a((Context)object3);
                            object3 = ((a)object3).i(string2);
                            object2 = new StringBuilder();
                            object = "baseTimeJs = ";
                            ((StringBuilder)object2).append((String)object);
                            ((StringBuilder)object2).append((String)object3);
                            object2 = ((StringBuilder)object2).toString();
                            com.transsion.athena.taaneh.aethna.a((String)object2);
                            bl = TextUtils.isEmpty((CharSequence)object3);
                            if (!bl) {
                                this.b = object2 = new athena((String)object3);
                            }
                        }
                        catch (Exception exception) {
                            object3 = Log.getStackTraceString(exception);
                            com.transsion.athena.taaneh.aethna.b((String)object3);
                        }
                        object3 = null;
                        object = "/proc/sys/kernel/random/boot_id";
                        object2 = new FileInputStream((String)object);
                        n8 = 1024;
                        object = new byte[n8];
                        int n9 = ((FileInputStream)object2).read((byte[])object);
                        if (n9 <= 0) break block16;
                        athena2 = null;
                        String string3 = new String((byte[])object, 0, n9);
                        object = string3.trim();
                        try {
                            ((FileInputStream)object2).close();
                            break block17;
                        }
                        catch (IOException iOException) {}
                        catch (Throwable throwable) {
                            object3 = object2;
                            break block18;
                        }
                        catch (Throwable throwable) {
                            // empty catch block
                        }
                    }
                    if (object3 == null) throw var1_4;
                    ((FileInputStream)object3).close();
                    {
                        catch (IOException iOException) {
                            throw var1_4;
                        }
                    }
                    throw var1_4;
                    catch (Exception exception) {
                        block20: {
                            bl = false;
                            object2 = null;
                            break block20;
                            catch (Exception exception2) {}
                        }
                        if (object2 == null) break block19;
                    }
                }
                try {
                    ((FileInputStream)object2).close();
                }
                catch (IOException iOException) {}
            }
            n8 = 0;
            object = null;
        }
        this.c = object;
        object2 = this.b;
        if (object2 == null) return;
        bl = TextUtils.isEmpty((CharSequence)object);
        if (bl) return;
        object2 = this.c;
        object = this.b.c;
        bl = ((String)object2).equals(object);
        if (bl) {
            long l8 = System.currentTimeMillis();
            object2 = this.b;
            long l9 = ((athena)object2).a;
            long l10 = SystemClock.elapsedRealtime();
            athena2 = this.b;
            long l11 = athena2.b;
            long l12 = (l8 = Math.abs(l9 + (l10 -= l11) - l8)) - (l9 = 600000L);
            long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
            if (l13 <= 0) return;
            l13 = 1;
            this.d = l13;
            return;
        }
        this.b = null;
        object3 = k4.a.a(AthenaAnalytics.J());
        object2 = "";
        ((a)object3).g(string2, (String)object2);
    }

    public boolean e() {
        return this.f;
    }

    public boolean f() {
        String string2;
        Object object;
        long l8 = this.e;
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        boolean bl = false;
        if (l10 > 0) {
            l9 = SystemClock.elapsedRealtime();
            long l11 = this.e;
            long l12 = (l9 -= l11) - (l11 = 60000L);
            l10 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
            if (l10 > 0) {
                return false;
            }
        }
        if ((object = this.b) == null || (l10 = (long)TextUtils.equals((CharSequence)(object = ((athena)object).c), string2 = this.c)) == false) {
            bl = true;
        }
        return bl;
    }
}

