/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.enatha;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.support.v4.media.session.c;
import android.text.TextUtils;
import android.util.Log;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.data.AppIdData;
import com.transsion.athena.data.TrackData;
import com.transsion.athena.enatha.athena;
import com.transsion.athena.taaneh.anehat;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.core.log.ObjectLogUtils$a;
import org.json.JSONException;
import org.json.JSONObject;

public class aethna
extends athena
implements Handler.Callback {
    private static volatile aethna c;
    private int d = 0;
    private int e;
    private long f = 0L;

    private aethna(Context object) {
        super((Context)object);
        Handler handler;
        object = new HandlerThread("Athena-LiteWorker", 10);
        ((Thread)object).start();
        object = ((HandlerThread)object).getLooper();
        this.b = handler = new Handler((Looper)object, this);
        handler.sendEmptyMessage(303);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static aethna a(Context context) {
        Object object = c;
        if (object != null) return c;
        object = aethna.class;
        synchronized (object) {
            try {
                aethna aethna2 = c;
                if (aethna2 != null) return c;
                c = aethna2 = new aethna(context);
                return c;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    private void a(int n8, String object) {
        int n9 = this.d;
        int n10 = 1;
        if (n9 == n10) {
            Object object2;
            ContentValues contentValues = new ContentValues();
            Integer n11 = n8;
            contentValues.put("appId", n11);
            n10 = TextUtils.isEmpty((CharSequence)object) ? 1 : 0;
            String string2 = "baseInfo";
            if (n10 == 0) {
                contentValues.put(string2, (String)object);
            } else {
                object = this.a;
                object2 = AppIdData.a((Context)object, (int)n8).b;
                contentValues.put(string2, (String)object2);
            }
            object2 = this.a.getContentResolver();
            object = Uri.parse("content://com.transsion.dataservice.provider/bind");
            ((ContentResolver)object2).insert((Uri)object, contentValues);
        } else {
            String string3 = "Failed to connect to DCS service";
            com.transsion.athena.taaneh.aethna.a(string3);
        }
    }

    private void a(com.transsion.athena.data.aethna object) {
        int n8 = this.d;
        int n9 = 1;
        if (n8 == n9) {
            ContentResolver contentResolver = this.a.getContentResolver();
            Uri uri = Uri.parse("content://com.transsion.dataservice.provider/property");
            Object object2 = ((com.transsion.athena.data.aethna)object).a;
            String string2 = "prop_key = ?";
            String[] stringArray = new String[]{object2};
            if ((object2 = contentResolver.query(uri, null, string2, stringArray, null)) != null) {
                n9 = object2.moveToNext() ? 1 : 0;
                if (n9 != 0) {
                    n9 = 0;
                    contentResolver = null;
                    object2.getString(0);
                    object = ((com.transsion.athena.data.aethna)object).b.get();
                    android.support.v4.media.session.c.a(object);
                }
                object2.close();
            }
        } else {
            object = "Failed to connect to DCS service";
            com.transsion.athena.taaneh.aethna.a((String)object);
        }
    }

    private void a(String object) {
        int n8 = this.d;
        int n9 = 1;
        if (n8 == n9) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("trackObject", (String)object);
            object = this.a.getContentResolver();
            Uri uri = Uri.parse("content://com.transsion.dataservice.provider/track");
            ((ContentResolver)object).insert(uri, contentValues);
        } else {
            long l8;
            long l9;
            object = "Failed to connect to DCS service";
            com.transsion.athena.taaneh.aethna.a((String)object);
            this.f = l9 = this.f + 1L;
            long l10 = 20;
            long l11 = l9 % l10;
            long l12 = 0L;
            long l13 = l11 == l12 ? 0 : (l11 < l12 ? -1 : 1);
            if (l13 == false && (l13 = (l8 = (l9 /= l10) - (l10 = (long)5)) == 0L ? 0 : (l8 < 0L ? -1 : 1)) <= 0 && (l13 = (long)anehat.c((Context)(object = this.a))) != false) {
                this.f();
            }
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

    private void f() {
        Object object = this.a.getContentResolver();
        Object object2 = Uri.parse("content://com.transsion.dataservice.provider/authorize");
        Object object3 = com.transsion.athena.taaneh.athena.h(this.a);
        String[] stringArray = new String[]{object3};
        String string2 = "pkg = ?";
        int n8 = 0;
        object3 = ((ContentResolver)object).query((Uri)object2, null, string2, stringArray, null);
        if (object3 != null) {
            object = new StringBuilder();
            object2 = "DCS authorize ";
            ((StringBuilder)object).append((String)object2);
            int n9 = object3.getCount();
            n8 = 1;
            object2 = n9 == n8 ? "enable" : "disable";
            ((StringBuilder)object).append((String)object2);
            object = ((StringBuilder)object).toString();
            com.transsion.athena.taaneh.aethna.a((String)object);
            int n10 = object3.getCount();
            this.d = n10 == n8 ? n8 : (n10 = 2);
            object3.close();
        }
    }

    public void a(Message message, long l8) {
        Handler handler = this.b;
        if (handler != null) {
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
        Object object3;
        JSONObject jSONObject;
        block33: {
            block32: {
                block31: {
                    jSONObject = new JSONObject();
                    String string2 = "event";
                    jSONObject.put(string2, object);
                    object = "tid";
                    jSONObject.put((String)object, l8);
                    object = "type";
                    int s8 = ((TrackData)object2).d();
                    jSONObject.put((String)object, s8);
                    object = ((TrackData)object2).a();
                    object2 = ehanat.h;
                    object2 = "_apkg";
                    object3 = this.a;
                    object3 = com.transsion.athena.taaneh.athena.h((Context)object3);
                    this.a((JSONObject)object, (String)object2, object3);
                    object2 = "_avn";
                    object3 = this.a;
                    object3 = com.transsion.athena.taaneh.athena.j((Context)object3);
                    this.a((JSONObject)object, (String)object2, object3);
                    object2 = "_avc";
                    object3 = this.a;
                    int n8 = com.transsion.athena.taaneh.athena.i((Context)object3);
                    object3 = n8;
                    this.a((JSONObject)object, (String)object2, object3);
                    object2 = "_atutp";
                    short s9 = ehanat.c();
                    object3 = s9;
                    this.a((JSONObject)object, (String)object2, object3);
                    object2 = "_atuid";
                    object3 = ehanat.b();
                    if (object3 != null) break block31;
                    object3 = "";
                }
                this.a((JSONObject)object, (String)object2, object3);
                object2 = "_achannel";
                object3 = ehanat.g();
                this.a((JSONObject)object, (String)object2, object3);
                object2 = "_ainstallchnl";
                object3 = this.a;
                object3 = com.transsion.athena.taaneh.athena.e((Context)object3);
                boolean bl = TextUtils.isEmpty((CharSequence)object3);
                if (!bl) break block32;
                object3 = " ";
                break block33;
            }
            object3 = this.a;
            object3 = com.transsion.athena.taaneh.athena.e((Context)object3);
        }
        this.a((JSONObject)object, (String)object2, object3);
        object2 = "_eparam";
        try {
            jSONObject.put((String)object2, object);
        }
        catch (JSONException jSONException) {
            object = Log.getStackTraceString(jSONException);
            com.transsion.athena.taaneh.aethna.b((String)object);
        }
        object = jSONObject.toString();
        int n9 = this.e;
        int n10 = 5000;
        if (n9 < n10) {
            int n11;
            this.e = n11 = n9 + 1;
            object2 = this.b;
            int n12 = 302;
            object2 = ((Handler)object2).obtainMessage(n12);
            ((Message)object2).obj = object;
            object = this.b;
            ((Handler)object).sendMessage((Message)object2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean handleMessage(Message object) {
        Exception exception2;
        block7: {
            int n8;
            try {
                n8 = ((Message)object).what;
                int n9 = 302;
                if (n8 == n9) {
                    this.e = n8 = this.e + -1;
                    object = ((Message)object).obj;
                    object = (String)object;
                    this.a((String)object);
                    return false;
                }
                n9 = 303;
                if (n8 != n9) {
                    n9 = 400;
                    if (n8 == n9) {
                        n8 = ((Message)object).arg1;
                        object = ((Message)object).obj;
                        object = (String)object;
                        this.a(n8, (String)object);
                        return false;
                    }
                    n9 = 405;
                    if (n8 != n9) {
                        return false;
                    }
                    object = ((Message)object).obj;
                    object = (com.transsion.athena.data.aethna)object;
                    this.a((com.transsion.athena.data.aethna)object);
                    return false;
                }
            }
            catch (Exception exception2) {
                break block7;
            }
            object = com.transsion.athena.taaneh.aethna.a;
            object = ((ObjectLogUtils)object).m();
            n8 = ehanat.q() ? 1 : 0;
            ((ObjectLogUtils$a)object).r(n8 != 0);
            object = "Athena SDK Version is 3.1.1.4";
            com.transsion.athena.taaneh.aethna.c((String)object);
            object = "Athena is in Lite mode";
            com.transsion.athena.taaneh.aethna.c((String)object);
            int n10 = com.transsion.athena.data.athena.b();
            if (n10 == 0) {
                object = "HostAppId must be set up in LiteMode";
                anehat.a((String)object);
            }
            this.f();
            return false;
        }
        String string2 = Log.getStackTraceString(exception2);
        com.transsion.athena.taaneh.aethna.b(string2);
        return false;
    }
}

