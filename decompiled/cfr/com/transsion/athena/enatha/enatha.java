/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.enatha;

import android.content.ContentResolver;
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
import com.tencent.mmkv.MMKV;
import com.transsion.athena.config.data.model.TidConfigBean;
import com.transsion.athena.config.data.model.aatnhe;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.data.AppIdData;
import com.transsion.athena.data.Track;
import com.transsion.athena.data.TrackData;
import com.transsion.athena.data.TrackDataWrapper;
import com.transsion.athena.ehatna.aethna;
import com.transsion.athena.enatha.a;
import com.transsion.athena.enatha.anehat;
import com.transsion.athena.enatha.athena;
import com.transsion.athena.enatha.b;
import com.transsion.athena.enatha.c;
import com.transsion.athena.enatha.d;
import com.transsion.athena.enatha.enatha$aatnhe;
import com.transsion.athena.enatha.enatha$aethna;
import com.transsion.athena.enatha.enatha$anateh;
import com.transsion.athena.enatha.enatha$anehat;
import com.transsion.athena.enatha.enatha$athena;
import com.transsion.athena.enatha.enatha$ehanat;
import com.transsion.athena.enatha.enatha$ehatna;
import com.transsion.athena.enatha.enatha$enatha;
import com.transsion.athena.enatha.enatha$hatnea;
import com.transsion.athena.hatnea.anateh;
import com.transsion.athena.hatnea.atnhae;
import com.transsion.athena.hatnea.hatnea;
import com.transsion.ga.AthenaAnalytics;
import com.transsion.ga.i;
import com.transsion.gslb.GslbSdk;
import com.transsion.gslb.GslbSdk$InitListener;
import com.transsion.gslb.GslbSdk$ResultListener;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class enatha
extends athena
implements Handler.Callback {
    private static volatile enatha c;
    private boolean d = false;
    private boolean e = false;
    private int f;
    private boolean g;
    private int h;
    private ArrayList i;
    private long j;
    private final SparseArray k;
    private String l;
    private boolean m;
    private long n;
    private boolean o;
    private long p;
    private final com.transsion.athena.aethna.aethna q;
    private final Runnable r;
    private long s;
    private final Runnable t;
    private final LocationListener u;

    private enatha(Context object) {
        super((Context)object);
        Handler handler;
        long l8;
        object = new SparseArray();
        this.k = object;
        this.p = l8 = 0L;
        this.q = object = new enatha$athena(this);
        this.r = object = new enatha$anehat(this);
        this.s = l8;
        this.t = object = new enatha$ehatna(this);
        this.u = object = new enatha$hatnea(this);
        object = new HandlerThread("Athena-Worker", 10);
        ((Thread)object).start();
        object = ((HandlerThread)object).getLooper();
        this.b = handler = new Handler((Looper)object, this);
        handler.sendEmptyMessage(303);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Track a(TrackDataWrapper object) {
        JSONException jSONException2;
        Track track;
        int n8;
        block9: {
            int n9;
            int n10;
            Object object2;
            long l8;
            Object object3;
            String string2;
            block10: {
                block8: {
                    n8 = 1;
                    string2 = "_eparam";
                    track = new Track();
                    object3 = ((TrackDataWrapper)object).a();
                    track.setEventName((String)object3);
                    l8 = ((TrackDataWrapper)object).b();
                    track.setTid(l8);
                    l8 = System.currentTimeMillis();
                    track.setTrackTs(l8);
                    l8 = SystemClock.elapsedRealtime();
                    track.setTrackErTs(l8);
                    object = ((TrackDataWrapper)object).c();
                    try {
                        object3 = ((TrackData)object).a();
                        object2 = ehanat.h;
                        n10 = ((JSONObject)object3).has(string2);
                        if (n10 == 0) break block8;
                    }
                    catch (JSONException jSONException2) {
                        break block9;
                    }
                    object2 = ((JSONObject)object3).get(string2);
                    n9 = object2 instanceof JSONArray;
                    if (n9 != 0 && (n9 = ((JSONObject)object3).length()) > n8) {
                        object2 = new JSONObject();
                        break block10;
                    } else {
                        ((JSONObject)object3).remove(string2);
                    }
                    break block10;
                }
                object2 = new JSONObject();
            }
            n9 = object2 instanceof JSONObject;
            {
                String string3;
                Object object4;
                if (n9 != 0 && (n9 = ((JSONObject)object3).length()) > 0) {
                    int n11;
                    object4 = ((JSONObject)object3).names();
                    string3 = null;
                    for (int i8 = 0; i8 < (n11 = ((JSONArray)object4).length()); i8 += n8) {
                        String string4 = ((JSONArray)object4).getString(i8);
                        Object object5 = object2;
                        object5 = (JSONObject)object2;
                        Object object6 = ((JSONObject)object3).get(string4);
                        ((JSONObject)object5).put(string4, object6);
                        ((JSONObject)object3).remove(string4);
                    }
                }
                string3 = object2.toString();
                object4 = new JSONObject(string3);
                ((JSONObject)object3).put(string2, object2);
                string2 = "net";
                object2 = this.a;
                n10 = com.transsion.athena.taaneh.aatnhe.b((Context)object2);
                ((JSONObject)object3).put(string2, n10);
                string2 = "event";
                object2 = track.getEventName();
                ((JSONObject)object3).put(string2, object2);
                track.setJsonData((JSONObject)object3);
                track.setOriginJsonData((JSONObject)object4);
                int n12 = ((TrackData)object).d();
                track.setTrackFlag(n12);
                object = com.transsion.athena.aethna.athena.c();
                l8 = track.getTid();
                int n13 = (int)l8;
                object3 = track.getEventName();
                object = ((com.transsion.athena.aethna.athena)object).a(n13, (String)object3);
                if (object == null) return track;
                l8 = ((TidConfigBean)object).getTid();
                track.setTid(l8);
                return track;
            }
        }
        String string5 = jSONException2.getMessage();
        Object[] objectArray = new Object[n8];
        objectArray[0] = string5;
        string5 = "Convert to Track exception : %s";
        com.transsion.athena.taaneh.aethna.b(string5, objectArray);
        return track;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static enatha a(Context context) {
        Object object = c;
        if (object != null) return c;
        object = enatha.class;
        synchronized (object) {
            try {
                enatha enatha2 = c;
                if (enatha2 != null) return c;
                c = enatha2 = new enatha(context);
                return c;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    static /* synthetic */ String a(enatha enatha2, String string2) {
        enatha2.l = string2;
        return string2;
    }

    private void a(int n8, String object) {
        com.transsion.athena.aethna.athena.c().a(n8);
        Object object2 = com.transsion.athena.data.anateh.aethna.a(this.a);
        if (object2 != null) {
            if (object == null) {
                object = com.transsion.athena.data.anateh.aethna.a(this.a);
                object2 = this.a;
                AppIdData appIdData = AppIdData.a((Context)object2, n8);
                ((com.transsion.athena.data.anateh.aethna)object).a(appIdData);
            } else {
                object2 = com.transsion.athena.data.anateh.aethna.a(this.a);
                AppIdData appIdData = new AppIdData();
                appIdData.a = n8;
                appIdData.b = object;
                ((com.transsion.athena.data.anateh.aethna)object2).a(appIdData);
            }
        }
    }

    private void a(int n8, boolean n9) {
        int n10;
        Object object;
        Object object2;
        boolean bl = false;
        boolean bl2 = true;
        Object object3 = com.transsion.athena.aethna.athena.c().b(n8);
        if (object3 != null) {
            GslbSdk$InitListener gslbSdk$InitListener;
            String[] stringArray;
            object2 = ((com.transsion.athena.config.data.model.athena)object3).m();
            object = new Object[bl2];
            object[0] = object2;
            com.transsion.athena.taaneh.aethna.a("handleTidChange appconf : %s", (Object[])object);
            com.transsion.athena.data.anateh.aethna.a(this.a).a((com.transsion.athena.config.data.model.athena)object3, n9 != 0);
            object2 = ((com.transsion.athena.config.data.model.athena)object3).h();
            n10 = TextUtils.isEmpty((CharSequence)object2);
            if (!n10) {
                n10 = GslbSdk.isInitSuccess((String)object2);
                if (!n10) {
                    object = this.a;
                    stringArray = new String[]{object2};
                    gslbSdk$InitListener = new enatha$anateh(this, (String)object2, n8, (com.transsion.athena.config.data.model.athena)object3);
                    GslbSdk.init((Context)object, stringArray, gslbSdk$InitListener);
                } else {
                    object = this.l;
                    this.a((String)object2, n8, (com.transsion.athena.config.data.model.athena)object3, (String)object);
                }
                object = new enatha$ehanat(this);
                GslbSdk.getDomain((String)object2, (GslbSdk$ResultListener)object);
            }
            if (!(n10 = TextUtils.isEmpty((CharSequence)(object2 = ((com.transsion.athena.config.data.model.athena)object3).c())))) {
                object = this.a;
                stringArray = new String[]{object2};
                gslbSdk$InitListener = new enatha$aatnhe(this);
                GslbSdk.init((Context)object, stringArray, gslbSdk$InitListener);
                n10 = 0;
                object = null;
                GslbSdk.getDomain((String)object2, null);
            }
        }
        if (n9 != 0) {
            boolean bl3;
            Object object4 = ((com.transsion.athena.config.data.model.athena)object3).j();
            boolean bl4 = com.transsion.athena.config.data.model.anehat.a((Collection)object4);
            if (bl4) {
                Object[] objectArray = new Object[bl2];
                objectArray[0] = "handleTidChange tid config is null";
                com.transsion.athena.taaneh.aethna.c("%s", objectArray);
                return;
            }
            object3 = new ArrayList();
            object4 = object4.iterator();
            while (bl3 = object4.hasNext()) {
                long l8;
                object2 = (TidConfigBean)object4.next();
                object = object2.getTidConfig();
                long l9 = ((aatnhe)object).i();
                long l10 = l9 - (l8 = (long)-1);
                n10 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
                if (n10) continue;
                long l11 = object2.getTid();
                object2 = l11;
                ((ArrayList)object3).add(object2);
            }
            boolean bl5 = ((ArrayList)object3).isEmpty();
            if (!bl5) {
                object4 = this.a;
                object4 = com.transsion.athena.data.anateh.aethna.a((Context)object4);
                boolean bl6 = this.e;
                object = new d();
                try {
                    ((com.transsion.athena.data.anateh.aethna)object4).a((List)object3, bl6, (com.transsion.athena.data.anateh.enatha)object);
                }
                catch (Exception exception) {
                    object3 = exception.getMessage();
                    object2 = new Object[bl2];
                    object2[0] = object3;
                    com.transsion.athena.taaneh.aethna.b("Handle tid change exception : %s", object2);
                    object3 = "handleTidChange";
                    this.a((String)object3, exception);
                }
            }
            AthenaAnalytics.I();
            int n11 = com.transsion.athena.data.athena.b();
            if (n11 == n8) {
                object4 = com.transsion.athena.aethna.athena.c();
                object3 = "page_view";
                int n12 = 1065353216;
                float f9 = 1.0f;
                if ((n8 = ((com.transsion.athena.aethna.athena)object4).a(n8, (String)object3, f9)) == 0) {
                    bl = bl2;
                }
                ehanat.e(bl);
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    private void a(Location var1_1) {
        var2_2 = 0;
        var3_3 = null;
        var4_4 = new TrackData();
        var5_5 = 1;
        var6_6 = 1.4E-45f;
        var7_7 = "lat";
        var8_8 = "lng";
        if (var1_1 != null) {
            var9_9 = BigDecimal.valueOf(var1_1.getLongitude());
            var10_10 = RoundingMode.HALF_UP;
            var11_11 = 2;
            var9_9 = var9_9.setScale(var11_11, (RoundingMode)var10_10);
            var12_12 = var9_9.doubleValue();
            var14_13 = var1_1.getLatitude();
            var16_14 = BigDecimal.valueOf(var14_13).setScale(var11_11, (RoundingMode)var10_10).doubleValue();
            var1_1 = var4_4.add((String)var8_8, var12_12);
            var1_1.add((String)var7_7, var16_14);
            var1_1 = com.transsion.athena.aethna.athena.c();
            var18_15 = var1_1.b();
            var1_1 = com.transsion.athena.aatnhe.aethna.a(var16_14, var12_12, var18_15);
            var1_1 = var1_1.a();
            var7_7 = "geono";
            try {
                var4_4.add((String)var7_7, (String)var1_1);
            }
            catch (Exception v0) {
                var1_1 = Log.getStackTraceString(v0);
                com.transsion.athena.taaneh.aethna.b((String)var1_1);
            }
            var18_15 = var5_5;
            var19_16 = var6_6;
        } else {
            var4_4.add((String)var8_8, 0).add((String)var7_7, 0);
            var18_15 = 0;
            var1_1 = null;
            var19_16 = 0.0f;
        }
        var7_7 = this.a;
        var8_8 = "android.permission.ACCESS_FINE_LOCATION";
        var20_17 = com.transsion.athena.taaneh.anehat.a((Context)var7_7, (String)var8_8);
        if (!var20_17) ** GOTO lbl85
        var7_7 = com.transsion.athena.taaneh.athena.c(this.a);
        var8_8 = new JSONArray();
        var7_7 = ((ArrayList)var7_7).iterator();
        while ((var21_18 = var7_7.hasNext()) != 0) {
            var9_9 = (com.transsion.athena.aatnhe.athena)var7_7.next();
            var10_10 = new JSONObject();
            var22_19 = "cellid";
            var23_20 = var9_9.a();
            var10_10 = var10_10.put(var22_19, var23_20);
            var22_19 = "level";
            var21_18 = var9_9.e;
            var9_9 = var10_10.put(var22_19, var21_18);
            try {
                var8_8.put(var9_9);
            }
            catch (JSONException v1) {
                var9_9 = Log.getStackTraceString(v1);
                var10_10 = new Object[var5_5];
                var10_10[0] = var9_9;
                var9_9 = "%s";
                com.transsion.athena.taaneh.aethna.b((String)var9_9, (Object[])var10_10);
            }
        }
        var2_2 = var8_8.length();
        var7_7 = "cellidlist";
        if (var2_2 > 0) {
            var1_1 = var8_8.toString();
            var4_4.add((String)var7_7, (String)var1_1);
        } else {
            var3_3 = "";
            var4_4.add((String)var7_7, (String)var3_3);
lbl85:
            // 2 sources

            var5_5 = var18_15;
            var6_6 = var19_16;
        }
        if (var5_5 != 0) {
            var18_15 = 9999;
            var19_16 = 1.4012E-41f;
            var3_3 = AthenaAnalytics.K(var18_15);
            var24_21 = "location";
            var3_3.g0(var24_21, var4_4, var18_15);
        }
    }

    private static /* synthetic */ void a(SparseArray sparseArray) {
        int n8;
        int n9 = sparseArray.size();
        ArrayList<com.transsion.athena.config.data.model.athena> arrayList = new ArrayList<com.transsion.athena.config.data.model.athena>(n9);
        for (n9 = 0; n9 < (n8 = sparseArray.size()); ++n9) {
            com.transsion.athena.config.data.model.athena athena2 = (com.transsion.athena.config.data.model.athena)sparseArray.valueAt(n9);
            arrayList.add(athena2);
        }
        com.transsion.athena.aethna.athena.c().a(arrayList);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(MMKV mMKV) {
        int n8;
        String[] stringArray;
        ArrayList<Object> arrayList;
        int n9;
        String[] stringArray2;
        block5: {
            try {
                stringArray2 = mMKV.a();
                if (stringArray2 == null) return;
                int n10 = stringArray2.length;
                n9 = 1;
                if (n10 < n9) {
                    return;
                }
                arrayList = new ArrayList<Object>();
                n9 = 100;
                stringArray = new String[n9];
                break block5;
            }
            catch (Exception exception) {}
            String string2 = Log.getStackTraceString(exception);
            com.transsion.athena.taaneh.aethna.b(string2);
            return;
        }
        for (int i8 = 0; i8 < (n8 = stringArray2.length); ++i8) {
            int n11;
            Object object = stringArray2[i8];
            Class<TrackDataWrapper> clazz = TrackDataWrapper.class;
            object = mMKV.i((String)object, clazz);
            if ((object = (TrackDataWrapper)object) == null || (n11 = arrayList.size()) >= n9) continue;
            object = this.a((TrackDataWrapper)object);
            arrayList.add(object);
            stringArray[i8] = object = stringArray2[i8];
        }
        int n12 = arrayList.isEmpty();
        if (n12 == 0) {
            this.a(arrayList);
            mMKV.removeValuesForKeys(stringArray);
        }
        if ((stringArray2 = mMKV.a()) == null) return;
        stringArray2 = mMKV.a();
        n12 = stringArray2.length;
        if (n12 <= 0) return;
        this.a(mMKV);
    }

    private void a(Track object) {
        int n8;
        Object object2;
        int n9;
        long l8;
        Object[] objectArray;
        int n10 = 2;
        int n11 = 1;
        Object object3 = "net";
        long l9 = ((Track)object).getTid();
        int n12 = com.transsion.athena.taaneh.anehat.a(l9);
        Object object4 = this.k.get(n12, null);
        int n13 = "".equals(object4);
        Object object5 = "tid";
        Object[] objectArray2 = "ts";
        String string2 = "event";
        if (n13 == 0 && (n13 = (objectArray = "page_enter").equals(object4 = ((Track)object).getEventName())) != 0) {
            object4 = new JSONObject();
            objectArray = ((Track)object).getEventName();
            object4 = ((JSONObject)object4).put(string2, objectArray);
            l8 = ((Track)object).getTrackTs();
            object4 = ((JSONObject)object4).put((String)objectArray2, l8);
            l8 = ((Track)object).getTid();
            object4 = ((JSONObject)object4).put((String)object5, l8);
            objectArray = ((Track)object).getJsonData();
            n9 = objectArray.getInt((String)object3);
            object3 = ((JSONObject)object4).put((String)object3, n9);
            object4 = "eparam";
            objectArray = ((Track)object).getJsonData();
            String string3 = "_eparam";
            objectArray = objectArray.getJSONObject(string3);
            objectArray = objectArray.toString();
            object3 = ((JSONObject)object3).put((String)object4, objectArray);
            object3 = ((JSONObject)object3).toString();
            object4 = new StringBuilder();
            objectArray = "first_page_enter_";
            ((StringBuilder)object4).append((String)objectArray);
            ((StringBuilder)object4).append(n12);
            object4 = ((StringBuilder)object4).toString();
            objectArray = this.k;
            objectArray.put(n12, object3);
            objectArray = this.a;
            objectArray = k4.a.a((Context)objectArray);
            objectArray.g((String)object4, (String)object3);
            object4 = "save [%d] fpe to sp : %s";
            object2 = n12;
            objectArray = new Object[n10];
            objectArray[0] = object2;
            objectArray[n11] = object3;
            try {
                com.transsion.athena.taaneh.aethna.a((String)object4, objectArray);
                return;
            }
            catch (Exception exception) {
                object3 = exception.getMessage();
                object2 = new Object[n11];
                object2[0] = object3;
                object3 = "saveFpeForAppId exception : %s";
                com.transsion.athena.taaneh.aethna.b((String)object3, (Object[])object2);
            }
        }
        if ((n8 = ehanat.r()) == 0) {
            object = new Object[n11];
            object[0] = "Athena SDK Enable : [false]";
            com.transsion.athena.taaneh.aethna.c("%s", (Object[])object);
            return;
        }
        object3 = ((Track)object).getJsonData().toString();
        object2 = new JSONObject();
        object4 = "appid";
        l8 = ((Track)object).getTid();
        n9 = com.transsion.athena.taaneh.anehat.a(l8);
        ((JSONObject)object2).put((String)object4, n9);
        object4 = ((Track)object).getEventName();
        ((JSONObject)object2).put(string2, object4);
        l8 = ((Track)object).getTrackTs();
        ((JSONObject)object2).put((String)objectArray2, l8);
        object4 = "params";
        objectArray2 = ((Track)object).getJsonData();
        ((JSONObject)object2).put((String)object4, objectArray2);
        object4 = "track event:%s";
        object2 = ((JSONObject)object2).toString();
        objectArray2 = new Object[n11];
        objectArray2[0] = object2;
        try {
            com.transsion.athena.taaneh.aethna.c((String)object4, objectArray2);
        }
        catch (Exception exception) {
            object2 = exception.getMessage();
            object4 = new Object[n11];
            object4[0] = object2;
            object2 = "handleSaveData exception:%s";
            com.transsion.athena.taaneh.aethna.b((String)object2, (Object[])object4);
        }
        n8 = ((String)object3).length();
        n12 = 716800;
        if (n8 >= n12) {
            object3 = ((Track)object).getTid();
            object = ((Track)object).getEventName();
            object2 = n12;
            object4 = new Object[3];
            object4[0] = object3;
            object4[n11] = object;
            object4[n10] = object2;
            com.transsion.athena.taaneh.aethna.b("track [%d]-[%s], save2DB failed due to eparam out of limit [%d]", (Object[])object4);
            return;
        }
        n8 = this.c((Track)object) ? 1 : 0;
        if (n8 == 0) {
            return;
        }
        long l10 = ((Track)object).getTid();
        long l11 = l10 - (l8 = 9999L);
        n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n8 > 0) {
            object3 = com.transsion.athena.aethna.athena.c();
            l9 = ((Track)object).getTid();
            object3 = ((com.transsion.athena.aethna.athena)object3).b(l9);
        } else {
            object3 = com.transsion.athena.aethna.athena.c();
            l9 = ((Track)object).getTid();
            n12 = (int)l9;
            if ((object3 = ((com.transsion.athena.aethna.athena)object3).a(n12, (String)(object4 = ((Track)object).getEventName()))) != null) {
                l9 = ((TidConfigBean)object3).getTid();
                ((Track)object).setTid(l9);
            }
        }
        n12 = ((Track)object).getTrackFlag();
        if (n12 == 0 && object3 != null && (n12 = (int)(((TidConfigBean)object3).isCacheEnable() ? 1 : 0)) != 0) {
            n12 = n11;
        } else {
            n12 = 0;
            object2 = null;
        }
        n13 = ehanat.j();
        if (n13 > 0 && n12 != 0) {
            object2 = new JSONObject();
            l8 = ((Track)object).getTid();
            ((JSONObject)object2).put((String)object5, l8);
            object5 = ((Track)object).getEventName();
            ((JSONObject)object2).put(string2, object5);
            object5 = "save event to memory:%s";
            object2 = ((JSONObject)object2).toString();
            objectArray2 = new Object[n11];
            objectArray2[0] = object2;
            try {
                com.transsion.athena.taaneh.aethna.c((String)object5, objectArray2);
            }
            catch (Exception exception) {
                object2 = exception.getMessage();
                object5 = new Object[n11];
                object5[0] = object2;
                object2 = "print saveTrack2Mem exception:%s";
                com.transsion.athena.taaneh.aethna.b((String)object2, object5);
            }
            object2 = this.i;
            if (object2 == null) {
                this.i = object2 = new ArrayList();
            }
            object2 = this.i;
            n12 = ((ArrayList)object2).size();
            long l12 = 0L;
            if (n12 >= (n13 -= n11)) {
                ArrayList arrayList = this.i;
                arrayList.add(object);
                object = this.i;
                this.a((List)object);
                this.j = l12;
            } else {
                l9 = ((Track)object).getTrackTs();
                boolean bl = ((TidConfigBean)object3).allowTrack(l9);
                if (bl) {
                    ((TidConfigBean)object3).setLastTTime(l9);
                    ArrayList arrayList = this.i;
                    arrayList.add(object);
                    long l13 = this.j;
                    long l14 = l13 == l12 ? 0 : (l13 < l12 ? -1 : 1);
                    if (l14 == false) {
                        this.j = l9;
                    } else {
                        long l15 = (l9 -= l13) - (l13 = 600000L);
                        l14 = l15 == 0L ? 0 : (l15 < 0L ? -1 : 1);
                        if (l14 >= 0) {
                            object = this.i;
                            this.a((List)object);
                            this.j = l12;
                        }
                    }
                } else {
                    l10 = ((Track)object).getTid();
                    object3 = l10;
                    object = ((Track)object).getEventName();
                    Object[] objectArray3 = new Object[n10];
                    objectArray3[0] = object3;
                    objectArray3[n11] = object;
                    object = "save [%d]-[%s] to DB failed due to limit in one-life-cycle";
                    com.transsion.athena.taaneh.aethna.c((String)object, objectArray3);
                }
            }
            return;
        }
        this.a((Track)object, (TidConfigBean)object3);
    }

    private void a(Track object, TidConfigBean object2) {
        Object object3;
        int n8;
        Object[] objectArray;
        long l8;
        Object object4;
        long l9;
        int n9 = 2;
        int n10 = 1;
        long l10 = ((Track)object).getTid();
        long l11 = l10 - (l9 = 9999L);
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 > 0) {
            object4 = com.transsion.athena.aethna.athena.c();
            l8 = ((Track)object).getTid();
            objectArray = ((Track)object).getTrackData();
            float f9 = objectArray.b();
            l12 = ((com.transsion.athena.aethna.athena)object4).a(l8, f9);
        } else {
            object4 = com.transsion.athena.aethna.athena.c();
            l8 = ((Track)object).getTid();
            n8 = (int)l8;
            object3 = ((Track)object).getEventName();
            objectArray = ((Track)object).getTrackData();
            float f10 = objectArray.b();
            l12 = ((com.transsion.athena.aethna.athena)object4).a(n8, (String)object3, f10);
        }
        if (l12 == false) {
            long l13;
            int n11;
            Object[] objectArray2;
            Object object5;
            Object object6;
            if (object2 != null && (l12 = (long)((TidConfigBean)object2).allowTrack(l10 = ((Track)object).getTrackTs())) == false) {
                l10 = ((Track)object).getTid();
                object4 = l10;
                object6 = ((Track)object).getEventName();
                object3 = new Object[n9];
                object3[0] = object4;
                object3[n10] = object6;
                com.transsion.athena.taaneh.aethna.b("save [%d]-[%s] to DB failed due to limit in one-life-cycle", object3);
                l12 = 0;
                object4 = null;
            } else {
                aethna.b().a((Track)object);
                object4 = com.transsion.athena.data.anateh.aethna.a(this.a);
                l12 = ((com.transsion.athena.data.anateh.aethna)object4).a((Track)object);
                object6 = new JSONObject();
                object3 = "tid";
                long l14 = ((Track)object).getTid();
                ((JSONObject)object6).put((String)object3, l14);
                object3 = "event";
                objectArray = ((Track)object).getEventName();
                ((JSONObject)object6).put((String)object3, objectArray);
                object3 = "ts";
                l14 = ((Track)object).getTrackTs();
                ((JSONObject)object6).put((String)object3, l14);
                object3 = "db_count";
                ((JSONObject)object6).put((String)object3, (int)l12);
                object3 = "save event to DB:%s";
                object6 = ((JSONObject)object6).toString();
                objectArray = new Object[n10];
                objectArray[0] = object6;
                try {
                    com.transsion.athena.taaneh.aethna.c((String)object3, objectArray);
                }
                catch (Exception exception) {
                    object6 = exception.getMessage();
                    object3 = new Object[n10];
                    object3[0] = object6;
                    object6 = "saveTrack2DB exception:%s";
                    com.transsion.athena.taaneh.aethna.b((String)object6, object3);
                }
            }
            n8 = -1;
            if (l12 == n8) {
                object5 = "DB_UPDATE_ERROR";
                com.transsion.athena.taaneh.aethna.b((String)object5);
            } else {
                n8 = -2;
                if (l12 == n8) {
                    l8 = ((Track)object).getTid();
                    object6 = l8;
                    object3 = ((Track)object).getEventName();
                    object5 = new Object[n9];
                    object5[0] = object6;
                    object5[n10] = object3;
                    com.transsion.athena.taaneh.aethna.c("save [%d]-[%s] to DB failed due to DB_OUT_OF_MEMORY_ERROR", (Object[])object5);
                    object5 = com.transsion.athena.data.anateh.aethna.a(this.a);
                    object6 = new b();
                    int n12 = 1000;
                    n9 = ((com.transsion.athena.data.anateh.aethna)object5).a(n12, (com.transsion.athena.data.anateh.enatha)object6);
                    object5 = n9;
                    objectArray2 = new Object[n10];
                    objectArray2[0] = object5;
                    object5 = "Clean up DB due to DB_OUT_OF_MEMORY_ERROR, Count [%d]";
                    com.transsion.athena.taaneh.aethna.c((String)object5, objectArray2);
                }
            }
            object5 = ((Track)object).getEventName();
            objectArray2 = "ev_athena";
            n9 = objectArray2.equals(object5) ? 1 : 0;
            if (n9 != 0) {
                return;
            }
            if (l12 > 0) {
                int n13;
                if (object2 != null) {
                    long l15 = ((Track)object).getTrackTs();
                    ((TidConfigBean)object2).setLastTTime(l15);
                    object2 = ((TidConfigBean)object2).getTidConfig();
                    ((aatnhe)object2).a((int)l12);
                }
                if ((n13 = ((String)(object5 = "device")).equals(object2 = ((Track)object).getEventName())) != 0 && (n13 = 9999) == (n11 = com.transsion.athena.taaneh.anehat.a(l13 = ((Track)object).getTid()))) {
                    object = com.transsion.athena.aethna.athena.c();
                    ((com.transsion.athena.aethna.athena)object).k();
                }
            }
            n11 = this.f;
            l13 = n11;
            this.a(false, l13);
        } else {
            object = (int)l12;
            object2 = new Object[n10];
            object2[0] = object;
            object = "recordTrackFailed reason : %d";
            com.transsion.athena.taaneh.aethna.b((String)object, (Object[])object2);
        }
    }

    static void a(enatha enatha2) {
        int n8 = enatha2.g;
        if (n8 == 0) {
            com.transsion.athena.aethna.athena athena2 = com.transsion.athena.aethna.athena.c();
            enatha2.f = n8 = athena2.g() * 1000;
        }
        enatha2.h();
    }

    static /* synthetic */ void a(enatha enatha2, int n8, boolean bl) {
        enatha2.a(n8, bl);
    }

    static /* synthetic */ void a(enatha enatha2, Location location) {
        enatha2.a(location);
    }

    static /* synthetic */ void a(enatha enatha2, MMKV mMKV) {
        enatha2.a(mMKV);
    }

    static /* synthetic */ void a(enatha enatha2, String string2, int n8, com.transsion.athena.config.data.model.athena athena2, String string3) {
        enatha2.a(string2, n8, athena2, string3);
    }

    private static void a(String string2) {
        Object[] objectArray = new Bundle();
        objectArray.putString("v", string2);
        com.transsion.ga.anateh anateh2 = new com.transsion.ga.anateh("cleanupEvents_off", (Bundle)objectArray);
        com.transsion.ga.i.a().c(anateh2);
        objectArray = new Object[]{string2};
        com.transsion.athena.taaneh.aethna.c("handleTidChange cleanupList : %s", objectArray);
    }

    private void a(String object, int n8, com.transsion.athena.config.data.model.athena athena2, String string2) {
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        boolean bl2 = true;
        object = bl ? GslbSdk.getDomain(ehanat.o(), bl2) : GslbSdk.getDomain(ehanat.b((String)object), bl2);
        Bundle bundle = new Bundle();
        bundle.putInt("app_id", n8);
        bundle.putString("url", (String)object);
        long l8 = athena2.k();
        bundle.putLong("ver", l8);
        bundle.putString("gslb_data", string2);
        object = new yi.a("app_cfg_log", 9999);
        ((yi.a)object).c(bundle, null).b();
    }

    private void a(String string2, Throwable throwable) {
        com.transsion.ga.anateh anateh2 = new com.transsion.ga.anateh(string2, throwable);
        com.transsion.ga.i.a().c(anateh2);
    }

    private void a(List object) {
        Object object2;
        boolean bl;
        Object object3 = new ArrayList();
        Object object4 = object.iterator();
        while (bl = object4.hasNext()) {
            TrackData trackData;
            float f9;
            long l8;
            object2 = (Track)object4.next();
            Object object5 = com.transsion.athena.aethna.athena.c();
            int n8 = ((com.transsion.athena.aethna.athena)object5).a(l8 = ((Track)object2).getTid(), f9 = (trackData = ((Track)object2).getTrackData()).b());
            if (n8 != 0) continue;
            object5 = aethna.b();
            ((aethna)object5).a((Track)object2);
            ((ArrayList)object3).add(object2);
        }
        int n9 = ((ArrayList)object3).size();
        if (n9 > 0) {
            object4 = com.transsion.athena.data.anateh.aethna.a(this.a);
            object2 = new c((List)object);
            int n10 = ((com.transsion.athena.data.anateh.aethna)object4).a((ArrayList)object3, (com.transsion.athena.data.anateh.enatha)object2);
            object3 = new StringBuilder();
            object4 = "saveMemCacheToDb Count = ";
            ((StringBuilder)object3).append((String)object4);
            ((StringBuilder)object3).append(n10);
            object3 = ((StringBuilder)object3).toString();
            com.transsion.athena.taaneh.aethna.c((String)object3);
            int n11 = -2;
            if (n10 == n11) {
                object = com.transsion.athena.data.anateh.aethna.a(this.a);
                object3 = new enatha$enatha(this);
                n9 = 1000;
                n10 = ((com.transsion.athena.data.anateh.aethna)object).a(n9, (com.transsion.athena.data.anateh.enatha)object3);
                object3 = new StringBuilder();
                object4 = "saveToDB out of memory cleanCount = ";
                ((StringBuilder)object3).append((String)object4);
                ((StringBuilder)object3).append(n10);
                object = ((StringBuilder)object3).toString();
                com.transsion.athena.taaneh.aethna.b((String)object);
            }
            long l9 = this.f;
            n10 = 0;
            object = null;
            this.a(false, l9);
        }
    }

    private static /* synthetic */ void a(List list2, LongSparseArray longSparseArray) {
        int n8;
        Object object = new StringBuilder();
        String string2 = "saveMemCacheToDb tidCountArray = ";
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(longSparseArray);
        object = ((StringBuilder)object).toString();
        com.transsion.athena.taaneh.aethna.c((String)object);
        list2.clear();
        list2 = null;
        for (int i8 = 0; i8 < (n8 = longSparseArray.size()); ++i8) {
            int n9;
            long l8 = longSparseArray.keyAt(i8);
            Object object2 = com.transsion.athena.aethna.athena.c().b(l8);
            if (object2 == null) continue;
            Object object3 = ((TidConfigBean)object2).getTidConfig();
            Integer n10 = (Integer)longSparseArray.valueAt(i8);
            int n11 = n10;
            ((aatnhe)object3).a(n11);
            object2 = ((TidConfigBean)object2).getEvent();
            object3 = "device";
            boolean bl = ((String)object3).equals(object2);
            if (!bl || (n9 = 9999) != (n8 = com.transsion.athena.taaneh.anehat.a(l8))) continue;
            object = com.transsion.athena.aethna.athena.c();
            ((com.transsion.athena.aethna.athena)object).k();
        }
    }

    private void a(JSONObject jSONObject, String string2, Object object) {
        try {
            jSONObject.getString(string2);
        }
        catch (JSONException jSONException) {
            jSONObject.put(string2, object);
        }
    }

    private void a(boolean n8) {
        String string2;
        float f9;
        Object object;
        int n9;
        Object object2;
        int n10;
        long l8;
        long l9;
        block10: {
            block9: {
                l9 = System.currentTimeMillis();
                l8 = 3600000L;
                n10 = 502;
                if (n8 != 0 && (n8 = TextUtils.isEmpty((CharSequence)(object2 = ehanat.m()))) != 0) break block9;
                long l10 = this.s;
                long l11 = (l10 = Math.abs(l9 - l10)) - l8;
                n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                if (n8 >= 0) break block10;
            }
            if ((n8 = ((Handler)(object2 = this.b)).hasMessages(n10)) == 0) {
                object2 = this.b.obtainMessage(n10);
                Handler handler = this.b;
                handler.sendMessageDelayed((Message)object2, l8);
            }
            return;
        }
        object2 = com.transsion.athena.aethna.athena.c();
        n8 = ((com.transsion.athena.aethna.athena)object2).a(n9 = 9999, (String)(object = "location"), f9 = 1.0f);
        if (n8 == 0 && ((n8 = (int)(com.transsion.athena.taaneh.anehat.a((Context)(object2 = this.a), string2 = "android.permission.ACCESS_COARSE_LOCATION") ? 1 : 0)) != 0 || (n8 = (int)(com.transsion.athena.taaneh.anehat.a((Context)(object2 = this.a), string2 = "android.permission.ACCESS_FINE_LOCATION") ? 1 : 0)) != 0)) {
            object2 = (LocationManager)this.a.getApplicationContext().getSystemService((String)object);
            n9 = 0;
            string2 = null;
            if (object2 == null) {
                this.a((Location)null);
                return;
            }
            String string3 = "network";
            boolean bl = ((LocationManager)object2).isProviderEnabled(string3);
            if (!(bl || (bl = ((LocationManager)object2).isProviderEnabled(string3 = "passive")) || (bl = ((LocationManager)object2).isProviderEnabled(string3 = "gps")))) {
                string3 = null;
                f9 = 0.0f;
            }
            if (string3 != null) {
                object = this.b;
                Runnable runnable2 = this.t;
                ((Handler)object).removeCallbacks(runnable2);
                object = this.b;
                runnable2 = this.t;
                long l12 = 30000L;
                ((Handler)object).postDelayed(runnable2, l12);
                object = this.u;
                ((LocationManager)object2).requestSingleUpdate(string3, (LocationListener)object, null);
                this.s = l9;
            }
            if ((n8 = (int)(((Handler)(object2 = this.b)).hasMessages(n10) ? 1 : 0)) == 0) {
                object2 = this.b.obtainMessage(n10);
                Handler handler = this.b;
                handler.sendMessageDelayed((Message)object2, l8);
            }
        }
    }

    private void a(boolean bl, long l8) {
        Object object = this.b;
        int n8 = 298;
        boolean bl2 = ((Handler)object).hasMessages(n8);
        if (!bl2) {
            object = this.b.obtainMessage(n8);
            if (bl) {
                bl = true;
                ((Message)object).arg1 = bl ? 1 : 0;
                Handler handler = this.b;
                handler.sendMessage((Message)object);
            } else {
                bl = false;
                ((Message)object).arg1 = 0;
                Handler handler = this.b;
                handler.sendMessageDelayed((Message)object, l8);
            }
        }
    }

    static /* synthetic */ LocationListener b(enatha enatha2) {
        return enatha2.u;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Track object) {
        Object object2;
        boolean bl;
        int n8 = 1;
        Object object3 = "eparam";
        int n9 = ehanat.r();
        if (n9 == 0) {
            com.transsion.athena.taaneh.aethna.c("Athena SDK isAthenaEnable = false");
            return;
        }
        n9 = this.c((Track)object);
        if (n9 == 0) {
            return;
        }
        long l8 = ((Track)object).getTid();
        n9 = com.transsion.athena.taaneh.anehat.a(l8);
        Object object4 = this.k;
        int n10 = ((SparseArray)object4).indexOfKey(n9);
        String string2 = "tid";
        String string3 = "event";
        Object object5 = "";
        if (n10 >= 0 && !(bl = TextUtils.isEmpty((CharSequence)(object4 = this.k.get(n9, object5))))) {
            try {
                Object object6 = new JSONObject((String)object4);
                boolean bl2 = ((JSONObject)object6).has((String)object3);
                object3 = bl2 ? ((JSONObject)object6).getString((String)object3) : object5;
                boolean bl3 = TextUtils.isEmpty((CharSequence)object3);
                object3 = bl3 ? new JSONObject() : (object4 = new JSONObject((String)object3));
                object4 = new Track();
                String string4 = ((JSONObject)object6).getString(string3);
                ((Track)object4).setEventName(string4);
                long l9 = ((JSONObject)object6).getLong(string2);
                ((Track)object4).setTid(l9);
                string4 = "ts";
                long l10 = ((JSONObject)object6).getLong(string4);
                ((Track)object4).setTrackTs(l10);
                l10 = SystemClock.elapsedRealtime();
                ((Track)object4).setTrackErTs(l10);
                ((Track)object4).setOriginJsonData((JSONObject)object3);
                object3 = this.k;
                ((SparseArray)object3).put(n9, object5);
                object3 = new StringBuilder();
                object6 = "first_page_enter_";
                ((StringBuilder)object3).append((String)object6);
                ((StringBuilder)object3).append(n9);
                object3 = ((StringBuilder)object3).toString();
                object2 = AthenaAnalytics.J();
                object2 = k4.a.a((Context)object2);
                ((k4.a)object2).g((String)object3, (String)object5);
                this.b((Track)object4);
            }
            catch (Exception exception) {}
        }
        object3 = new JSONObject();
        try {
            object2 = ((Track)object).getEventName();
            ((JSONObject)object3).put(string3, object2);
            l8 = ((Track)object).getTid();
            ((JSONObject)object3).put(string2, l8);
            object2 = "type";
            int n11 = ((Track)object).getTrackFlag();
            ((JSONObject)object3).put((String)object2, n11);
            object = ((Track)object).getOriginJsonData();
            object2 = "_apkg";
            object4 = this.a;
            object4 = com.transsion.athena.taaneh.athena.h((Context)object4);
            this.a((JSONObject)object, (String)object2, object4);
            object2 = "_avn";
            object4 = this.a;
            object4 = com.transsion.athena.taaneh.athena.j((Context)object4);
            this.a((JSONObject)object, (String)object2, object4);
            object2 = "_avc";
            object4 = this.a;
            int n12 = com.transsion.athena.taaneh.athena.i((Context)object4);
            object4 = n12;
            this.a((JSONObject)object, (String)object2, object4);
            object2 = "_atutp";
            short s8 = ehanat.c();
            object4 = s8;
            this.a((JSONObject)object, (String)object2, object4);
            object2 = "_atuid";
            object4 = ehanat.b();
            if (object4 != null) {
                object5 = object4;
            }
            this.a((JSONObject)object, (String)object2, object5);
            object2 = "_achannel";
            object4 = ehanat.g();
            this.a((JSONObject)object, (String)object2, object4);
            object2 = "_ainstallchnl";
            object4 = this.a;
            object4 = com.transsion.athena.taaneh.athena.e((Context)object4);
            boolean bl4 = TextUtils.isEmpty((CharSequence)object4);
            if (bl4) {
                object4 = " ";
            } else {
                object4 = this.a;
                object4 = com.transsion.athena.taaneh.athena.e((Context)object4);
            }
            this.a((JSONObject)object, (String)object2, object4);
            object2 = "_eparam";
            ((JSONObject)object3).put((String)object2, object);
        }
        catch (JSONException jSONException) {
            object = jSONException.getMessage();
            object2 = new Object[n8];
            object2[0] = object;
            object = "Track by DCS exception : ";
            com.transsion.athena.taaneh.aethna.b((String)object, (Object[])object2);
        }
        object = new ContentValues();
        object2 = ((JSONObject)object3).toString();
        ((ContentValues)object).put("trackObject", (String)object2);
        object2 = this.a.getContentResolver();
        object4 = Uri.parse("content://com.transsion.dataservice.provider/track");
        ((ContentResolver)object2).insert((Uri)object4, (ContentValues)object);
        object = ((JSONObject)object3).toString();
        Object[] objectArray = new Object[n8];
        objectArray[0] = object;
        com.transsion.athena.taaneh.aethna.c("track by DCS:%s", objectArray);
    }

    private static void b(String object) {
        Bundle bundle = new Bundle();
        bundle.putString("v", (String)object);
        object = new com.transsion.ga.anateh("cleanupEvents_oom", bundle);
        com.transsion.ga.i.a().c((com.transsion.ga.anateh)object);
    }

    static /* synthetic */ Runnable c(enatha enatha2) {
        return enatha2.t;
    }

    private boolean c(Track object) {
        CharSequence charSequence = "app_launch";
        Object object2 = ((Track)object).getEventName();
        boolean bl = ((String)charSequence).equals(object2);
        if (bl) {
            long l8;
            object2 = k4.a.a(this.a);
            charSequence = new StringBuilder();
            String string2 = "app_launch_";
            ((StringBuilder)charSequence).append(string2);
            long l9 = ((Track)object).getTid();
            int n8 = com.transsion.athena.taaneh.anehat.a(l9);
            ((StringBuilder)charSequence).append(n8);
            charSequence = ((StringBuilder)charSequence).toString();
            n8 = ((k4.a)object2).e((String)charSequence);
            long l10 = 1000L;
            if (n8 != 0) {
                l8 = ((Track)object).getTrackTs() / l10;
                long l11 = n8;
                long l12 = (l8 = Math.abs(l8 - l11)) - (l11 = 7200L);
                n8 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
                if (n8 <= 0) {
                    return false;
                }
            }
            l8 = ((Track)object).getTrackTs() / l10;
            object = l8;
            int n9 = ((Long)object).intValue();
            ((k4.a)object2).b((String)charSequence, n9);
        }
        return true;
    }

    /*
     * Loose catch block
     * Enabled aggressive exception aggregation
     */
    private void f() {
        Throwable throwable2;
        block13: {
            Cursor cursor;
            block9: {
                block11: {
                    block12: {
                        Exception exception2;
                        int n8;
                        block10: {
                            block15: {
                                Object object;
                                Object object2;
                                Object object3;
                                block14: {
                                    Object var1_1 = null;
                                    n8 = 1;
                                    cursor = null;
                                    object3 = this.a;
                                    object3 = com.transsion.athena.taaneh.athena.h((Context)object3);
                                    object2 = this.a;
                                    object = ((Context)object2).getContentResolver();
                                    object2 = "content://com.transsion.dataservice.provider/authorize";
                                    Object[] objectArray = Uri.parse((String)object2);
                                    String string2 = "pkg = ?";
                                    String[] stringArray = new String[]{object3};
                                    cursor = object.query((Uri)objectArray, null, string2, stringArray, null);
                                    if (cursor == null) break block14;
                                    int n9 = cursor.getCount();
                                    if (n9 == n8) {
                                        n9 = n8;
                                    } else {
                                        n9 = 0;
                                        object2 = null;
                                    }
                                    this.o = n9;
                                    object = "Pkg [%s] DCS authorize [%s]";
                                    object2 = n9 != 0 ? "enable" : "disable";
                                    int n10 = 2;
                                    objectArray = new Object[n10];
                                    objectArray[0] = object3;
                                    objectArray[n8] = object2;
                                    com.transsion.athena.taaneh.aethna.c((String)object, objectArray);
                                    break block15;
                                    catch (Throwable throwable2) {
                                        break block9;
                                    }
                                    catch (Exception exception2) {
                                        break block10;
                                    }
                                }
                                object2 = "Cursor is null, Pkg [%s] may not on the DCS white list";
                                object = new Object[n8];
                                object[0] = object3;
                                com.transsion.athena.taaneh.aethna.c((String)object2, object);
                            }
                            if (cursor == null) break block11;
                            break block12;
                        }
                        String string3 = "Dcs applyForAccess exception : %s";
                        String string4 = exception2.getMessage();
                        Object[] objectArray = new Object[n8];
                        objectArray[0] = string4;
                        com.transsion.athena.taaneh.aethna.b(string3, objectArray);
                        if (cursor == null) break block11;
                    }
                    cursor.close();
                }
                return;
            }
            if (cursor == null) break block13;
            cursor.close();
        }
        throw throwable2;
    }

    public static /* synthetic */ void f(String string2) {
        enatha.a(string2);
    }

    public static /* synthetic */ void g(String string2) {
        enatha.b(string2);
    }

    private boolean g() {
        Object object = com.transsion.athena.aethna.athena.c().a();
        boolean bl = com.transsion.athena.config.data.model.anehat.a((Collection)object);
        if (bl) {
            return false;
        }
        object = object.iterator();
        while (bl = object.hasNext()) {
            com.transsion.athena.config.data.model.athena athena2 = (com.transsion.athena.config.data.model.athena)object.next();
            if (athena2 == null || !(bl = athena2.a())) continue;
            return true;
        }
        return false;
    }

    private void h() {
        int n8 = 1;
        Handler handler = null;
        Object object = this.a;
        boolean bl = com.transsion.athena.taaneh.aatnhe.c((Context)object);
        String string2 = "%s";
        if (!bl) {
            Object[] objectArray = new Object[n8];
            objectArray[0] = "CheckConfig cancel, network is not available";
            com.transsion.athena.taaneh.aethna.c(string2, objectArray);
            return;
        }
        object = ehanat.a(false);
        bl = GslbSdk.isInitSuccess((String)object);
        if (!bl) {
            Object[] objectArray = new Object[n8];
            objectArray[0] = "CheckConfig cancel, GslbSdk is not inited";
            com.transsion.athena.taaneh.aethna.c(string2, objectArray);
            return;
        }
        com.transsion.athena.aethna.athena athena2 = com.transsion.athena.aethna.athena.c();
        handler = this.b;
        object = this.q;
        athena2.a(handler, (com.transsion.athena.aethna.aethna)object);
    }

    public static /* synthetic */ void h(SparseArray sparseArray) {
        enatha.a(sparseArray);
    }

    private void i() {
        Object object;
        Object object2;
        Object object3;
        Iterator<Object> iterator = null;
        boolean bl = true;
        Object object4 = this.a;
        boolean bl2 = com.transsion.athena.taaneh.aatnhe.c((Context)object4);
        Object object5 = "%s";
        if (!bl2) {
            Object[] objectArray = new Object[bl];
            objectArray[0] = "checkUpload network unavailable";
            com.transsion.athena.taaneh.aethna.a((String)object5, objectArray);
            return;
        }
        object4 = aethna.b();
        bl2 = object4.f();
        if (bl2) {
            object4 = aethna.b();
            bl2 = object4.e();
            if (!bl2) {
                object4 = new Object[bl];
                String string2 = "checkUpload sync baseTime";
                object4[0] = string2;
                com.transsion.athena.taaneh.aethna.a((String)object5, object4);
                aethna.b().a(bl);
                iterator = com.transsion.athena.hatnea.athena.a();
                object4 = this.b;
                atnhae atnhae2 = new atnhae((Handler)object4);
                ((com.transsion.athena.hatnea.athena)((Object)iterator)).a(atnhae2);
            }
            return;
        }
        bl2 = ehanat.r();
        if (!bl2) {
            Object object6 = new Object[bl];
            object6[0] = object4 = "checkUpload sdk disable or gaid invalid";
            com.transsion.athena.taaneh.aethna.a((String)object5, (Object[])object6);
            iterator = k4.a.a(this.a);
            object6 = "gdpr_close";
            iterator = ((k4.a)((Object)iterator)).i((String)object6);
            bl = TextUtils.isEmpty((CharSequence)((Object)iterator));
            if (!bl) {
                object6 = com.transsion.athena.hatnea.athena.a();
                object5 = this.b;
                object4 = new com.transsion.athena.hatnea.aethna((Handler)object5, (String)((Object)iterator));
                ((com.transsion.athena.hatnea.athena)object6).a((anateh)object4);
            }
            return;
        }
        object4 = ehanat.o();
        bl2 = GslbSdk.isInitSuccess((String)object4);
        if (!bl2) {
            Object[] objectArray = new Object[bl];
            objectArray[0] = "checkUpload GSLB is not ready";
            com.transsion.athena.taaneh.aethna.a((String)object5, objectArray);
            return;
        }
        object4 = com.transsion.athena.aethna.athena.c().d();
        bl2 = com.transsion.athena.config.data.model.anehat.a((Collection)object4);
        if (bl2) {
            Object[] objectArray = new Object[bl];
            objectArray[0] = "checkUpload global config is not ready";
            com.transsion.athena.taaneh.aethna.a((String)object5, objectArray);
            return;
        }
        object4 = com.transsion.athena.data.anateh.aethna.a(this.a).c();
        boolean bl3 = com.transsion.athena.config.data.model.anehat.a((Collection)object4);
        if (bl3) {
            int n8;
            object3 = com.transsion.athena.aethna.athena.c().a();
            boolean bl4 = com.transsion.athena.config.data.model.anehat.a((Collection)object3);
            if (bl4) {
                Object[] objectArray = new Object[bl];
                objectArray[0] = "checkUpload appid config list is null";
                com.transsion.athena.taaneh.aethna.a((String)object5, objectArray);
                return;
            }
            iterator = object3.iterator();
            while ((n8 = iterator.hasNext()) != 0) {
                object5 = (com.transsion.athena.config.data.model.athena)iterator.next();
                object3 = this.a;
                n8 = ((com.transsion.athena.config.data.model.athena)object5).b();
                object5 = AppIdData.a((Context)object3, n8);
                if (object4 == null) {
                    object4 = new ArrayList();
                }
                object4.add(object5);
                object3 = com.transsion.athena.data.anateh.aethna.a(this.a);
                ((com.transsion.athena.data.anateh.aethna)object3).a((AppIdData)object5);
            }
        }
        iterator = new Iterator<Object>();
        object5 = object4.iterator();
        while (bl3 = object5.hasNext()) {
            object3 = (AppIdData)object5.next();
            object2 = com.transsion.athena.aethna.athena.c();
            int n9 = ((AppIdData)object3).a;
            if ((object2 = ((com.transsion.athena.aethna.athena)object2).b(n9)) == null) continue;
            object = ((com.transsion.athena.config.data.model.athena)object2).h();
            n9 = TextUtils.isEmpty((CharSequence)object) ? 1 : 0;
            object2 = n9 != 0 ? GslbSdk.getDomain(ehanat.o(), bl) : GslbSdk.getDomain(ehanat.b(((com.transsion.athena.config.data.model.athena)object2).h()), bl);
            ((AppIdData)object3).f = object2;
            ((HashSet)((Object)iterator)).add(object2);
        }
        iterator = ((HashSet)((Object)iterator)).iterator();
        while (bl = (boolean)iterator.hasNext()) {
            Object object7 = iterator.next();
            Object object8 = object7;
            object8 = (String)object7;
            object7 = com.transsion.athena.hatnea.athena.a();
            object = this.b;
            boolean bl5 = this.e;
            SparseArray sparseArray = this.k;
            object2 = object5;
            object5 = new hatnea((Handler)object, (String)object8, (List)object4, bl5, sparseArray);
            ((com.transsion.athena.hatnea.athena)object7).a((anateh)object5);
        }
    }

    public static /* synthetic */ void i(List list2, LongSparseArray longSparseArray) {
        enatha.a(list2, longSparseArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void j() {
        int n8;
        long l8;
        int n9;
        Object object;
        int n10;
        block18: {
            Exception exception2;
            Object object2;
            Object object3;
            Object object4;
            block17: {
                Object object5;
                CharSequence charSequence;
                int n11;
                n10 = 0;
                object = null;
                n9 = 1;
                this.n = l8 = System.currentTimeMillis();
                this.m = n8 = com.transsion.athena.taaneh.aatnhe.c(this.a);
                aethna.b().d();
                com.transsion.athena.aethna.athena.c().h();
                Object object6 = com.transsion.athena.data.anateh.aethna.a(this.a);
                object4 = new a();
                ((com.transsion.athena.data.anateh.aethna)object6).a((com.transsion.athena.data.anateh.enatha)object4);
                AthenaAnalytics.I();
                n8 = com.transsion.athena.data.athena.b();
                if (n8 != 0) {
                    object4 = com.transsion.athena.aethna.athena.c();
                    object3 = "page_view";
                    n11 = 1065353216;
                    float f9 = 1.0f;
                    if ((n8 = ((com.transsion.athena.aethna.athena)object4).a(n8, (String)object3, f9)) == 0) {
                        n8 = n9;
                    } else {
                        n8 = 0;
                        object6 = null;
                    }
                    ehanat.e(n8 != 0);
                }
                object6 = this.a;
                n8 = com.transsion.athena.taaneh.anehat.c((Context)object6) ? 1 : 0;
                object4 = "%s";
                if (n8 != 0 && (n8 = (int)(this.g() ? 1 : 0)) != 0 && (n8 = (int)(ehanat.r() ? 1 : 0)) != 0) {
                    object6 = new Object[n9];
                    object3 = "Dcs available";
                    object6[0] = object3;
                    com.transsion.athena.taaneh.aethna.c((String)object4, (Object[])object6);
                    this.f();
                } else {
                    object6 = new Object[n9];
                    object6[0] = object3 = "Dcs unavailable because of not support or conf disable";
                    com.transsion.athena.taaneh.aethna.c((String)object4, (Object[])object6);
                }
                object6 = this.a;
                object3 = com.transsion.athena.anehat.athena.a;
                object2 = new enatha$aethna(this);
                GslbSdk.init((Context)object6, (String[])object3, (GslbSdk$InitListener)object2);
                object6 = this.b;
                object3 = new anehat((Handler)object6);
                long l9 = 0x6DDD00L;
                ((Handler)object6).postDelayed((Runnable)object3, l9);
                n8 = AthenaAnalytics.V() ? 1 : 0;
                if (n8 != 0) {
                    object6 = this.b;
                    object3 = this.r;
                    ((Handler)object6).post((Runnable)object3);
                }
                try {
                    object6 = this.a;
                    object6 = k4.a.a((Context)object6);
                    object3 = com.transsion.athena.data.athena.a();
                    object3 = ((CopyOnWriteArrayList)object3).iterator();
                    while ((n11 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
                        object2 = object3.next();
                        object2 = (Integer)object2;
                        charSequence = new StringBuilder();
                        object5 = "first_page_enter_";
                        ((StringBuilder)charSequence).append((String)object5);
                        ((StringBuilder)charSequence).append(object2);
                        boolean bl = ((k4.a)object6).d((String)(charSequence = ((StringBuilder)charSequence).toString()));
                        if (!bl) continue;
                        object5 = this.k;
                        n11 = (Integer)object2;
                        charSequence = ((k4.a)object6).i((String)charSequence);
                        ((SparseArray)object5).put(n11, charSequence);
                    }
                }
                catch (Exception exception2) {
                    break block17;
                }
                object6 = this.a;
                object6 = ((Context)object6).getFilesDir();
                object2 = new StringBuilder();
                ((StringBuilder)object2).append(object6);
                charSequence = File.separator;
                ((StringBuilder)object2).append((String)charSequence);
                object5 = ehanat.k;
                ((StringBuilder)object2).append((String)object5);
                object2 = ((StringBuilder)object2).toString();
                object3 = new File((String)object2);
                object5 = new StringBuilder();
                ((StringBuilder)object5).append(object6);
                ((StringBuilder)object5).append((String)charSequence);
                object6 = ehanat.l;
                ((StringBuilder)object5).append((String)object6);
                object6 = ((StringBuilder)object5).toString();
                object2 = new File((String)object6);
                n8 = AthenaAnalytics.S() ? 1 : 0;
                if (n8 != 0) {
                    this.e = n9;
                } else {
                    n8 = ((File)object3).exists() ? 1 : 0;
                    if (n8 != 0) {
                        object6 = ((File)object3).list();
                        if (object6 != null && (n8 = ((Object)object6).length) != 0) {
                            this.e = n9;
                        } else {
                            n8 = ((File)object3).delete() ? 1 : 0;
                            if (n8 != 0) {
                                object6 = new Object[n9];
                                object6[0] = object3 = "dataFile deleted";
                                com.transsion.athena.taaneh.aethna.a((String)object4, (Object[])object6);
                            }
                        }
                    }
                }
                n8 = ((File)object2).exists() ? 1 : 0;
                if (n8 != 0) {
                    object6 = this.a;
                    object3 = ((File)object2).getPath();
                    com.transsion.athena.taaneh.athena.a((Context)object6, (String)object3);
                }
                break block18;
            }
            object3 = exception2.getMessage();
            object2 = new Object[n9];
            object2[0] = object3;
            com.transsion.athena.taaneh.aethna.a((String)object4, (Object[])object2);
            object = "handleInit";
            this.a((String)object, exception2);
        }
        object = this.b;
        n8 = 502;
        object = ((Handler)object).obtainMessage(n8);
        ((Message)object).arg1 = n9;
        Handler handler = this.b;
        l8 = 3000L;
        handler.sendMessageDelayed((Message)object, l8);
        n10 = this.g;
        if (n10 == 0) {
            object = com.transsion.athena.aethna.athena.c();
            this.f = n10 = ((com.transsion.athena.aethna.athena)object).g() * 1000;
        }
    }

    public void a() {
        Object object = this.b;
        if (object != null) {
            int n8 = 308;
            object = ((Handler)object).obtainMessage(n8);
            Handler handler = this.b;
            handler.sendMessageAtFrontOfQueue((Message)object);
        }
    }

    public void a(int n8) {
        this.f = n8 = Math.max(n8, 2000);
        this.g = true;
    }

    public void a(Message message, long l8) {
        Handler handler = this.b;
        if (handler != null) {
            long l9 = 0L;
            long l10 = l8 - l9;
            long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
            if (l11 > 0) {
                l11 = message.what;
                handler.removeMessages((int)l11);
            }
            handler = this.b;
            handler.sendMessageDelayed(message, l8);
        }
    }

    public void a(Runnable runnable2) {
        Handler handler = this.b;
        if (handler != null) {
            handler.post(runnable2);
        }
    }

    public void a(Runnable runnable2, long l8) {
        Handler handler = this.b;
        if (handler != null) {
            handler.postDelayed(runnable2, l8);
        }
    }

    public void a(String object, TrackData object2, long l8) {
        Track track = new Track();
        track.setEventName((String)object);
        track.setTid(l8);
        l8 = System.currentTimeMillis();
        track.setTrackTs(l8);
        l8 = SystemClock.elapsedRealtime();
        track.setTrackErTs(l8);
        track.setTrackData((TrackData)object2);
        int n8 = this.h;
        int n9 = 5000;
        if (n8 < n9) {
            this.h = ++n8;
            object = this.b;
            n9 = 302;
            object = ((Handler)object).obtainMessage(n9);
            ((Message)object).obj = track;
            object2 = this.b;
            ((Handler)object2).sendMessage((Message)object);
        }
    }

    public boolean c() {
        return this.d ^ true;
    }

    public void d() {
        Object object = this.b;
        if (object != null) {
            int n8 = 504;
            object = ((Handler)object).obtainMessage(n8);
            Handler handler = this.b;
            handler.sendMessageAtFrontOfQueue((Message)object);
        }
    }

    public void e() {
        long l8 = this.f;
        this.a(true, l8);
    }

    /*
     * Exception decompiling
     */
    public boolean handleMessage(Message var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 7[TRYBLOCK] [7 : 188->191)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }
}

