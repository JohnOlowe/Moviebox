package com.transsion.athena.enatha;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.support.v4.media.session.c;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.cloud.tmc.offline.download.constants.OfflineConstantsKt;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.data.AppIdData;
import com.transsion.athena.data.TrackData;
import com.transsion.athena.taaneh.anehat;
import com.transsion.athena.taaneh.athena;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: source */
public class aethna extends athena implements Handler.Callback {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: c  reason: collision with root package name */
    private static volatile aethna f52017c;

    /* renamed from: d  reason: collision with root package name */
    private int f52018d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f52019e;

    /* renamed from: f  reason: collision with root package name */
    private long f52020f = 0;

    private aethna(Context context) {
        super(context);
        HandlerThread handlerThread = new HandlerThread("Athena-LiteWorker", 10);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper(), this);
        this.f52023b = handler;
        handler.sendEmptyMessage(303);
    }

    public static aethna a(Context context) {
        if (f52017c == null) {
            synchronized (aethna.class) {
                try {
                    if (f52017c == null) {
                        f52017c = new aethna(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f52017c;
    }

    private void f() {
        String str;
        Cursor query = this.f52022a.getContentResolver().query(Uri.parse("content://com.transsion.dataservice.provider/authorize"), (String[]) null, "pkg = ?", new String[]{athena.h(this.f52022a)}, (String) null);
        if (query != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("DCS authorize ");
            if (query.getCount() == 1) {
                str = OfflineConstantsKt.OFFLINE_CONFIG_ENABLE;
            } else {
                str = "disable";
            }
            sb2.append(str);
            com.transsion.athena.taaneh.aethna.a(sb2.toString());
            if (query.getCount() == 1) {
                this.f52018d = 1;
            } else {
                this.f52018d = 2;
            }
            query.close();
        }
    }

    public boolean handleMessage(Message message) {
        try {
            int i11 = message.what;
            if (i11 == 302) {
                this.f52019e--;
                a((String) message.obj);
                return false;
            } else if (i11 == 303) {
                com.transsion.athena.taaneh.aethna.f52099a.m().r(ehanat.q());
                com.transsion.athena.taaneh.aethna.c("Athena SDK Version is 3.1.1.4");
                com.transsion.athena.taaneh.aethna.c("Athena is in Lite mode");
                if (com.transsion.athena.data.athena.b() == 0) {
                    anehat.a("HostAppId must be set up in LiteMode");
                }
                f();
                return false;
            } else if (i11 == 400) {
                a(message.arg1, (String) message.obj);
                return false;
            } else if (i11 != 405) {
                return false;
            } else {
                a((com.transsion.athena.data.aethna) message.obj);
                return false;
            }
        } catch (Exception e11) {
            com.transsion.athena.taaneh.aethna.b(Log.getStackTraceString(e11));
            return false;
        }
    }

    private void a(String str) {
        if (this.f52018d == 1) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("trackObject", str);
            this.f52022a.getContentResolver().insert(Uri.parse("content://com.transsion.dataservice.provider/track"), contentValues);
            return;
        }
        com.transsion.athena.taaneh.aethna.a("Failed to connect to DCS service");
        long j11 = this.f52020f + 1;
        this.f52020f = j11;
        long j12 = (long) 20;
        if (j11 % j12 == 0 && j11 / j12 <= 5 && anehat.c(this.f52022a)) {
            f();
        }
    }

    private void a(int i11, String str) {
        if (this.f52018d == 1) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("appId", Integer.valueOf(i11));
            if (!TextUtils.isEmpty(str)) {
                contentValues.put("baseInfo", str);
            } else {
                contentValues.put("baseInfo", AppIdData.a(this.f52022a, i11).f1584b);
            }
            this.f52022a.getContentResolver().insert(Uri.parse("content://com.transsion.dataservice.provider/bind"), contentValues);
            return;
        }
        com.transsion.athena.taaneh.aethna.a("Failed to connect to DCS service");
    }

    private void a(com.transsion.athena.data.aethna aethna) {
        if (this.f52018d == 1) {
            Cursor query = this.f52022a.getContentResolver().query(Uri.parse("content://com.transsion.dataservice.provider/property"), (String[]) null, "prop_key = ?", new String[]{aethna.f51964a}, (String) null);
            if (query != null) {
                if (query.moveToNext()) {
                    query.getString(0);
                    c.a(aethna.f51965b.get());
                }
                query.close();
                return;
            }
            return;
        }
        com.transsion.athena.taaneh.aethna.a("Failed to connect to DCS service");
    }

    public void a(String str, TrackData trackData, long j11) {
        String str2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(NotificationCompat.CATEGORY_EVENT, str);
            jSONObject.put("tid", j11);
            jSONObject.put(NativeComponentConstants.KEY_COMPONENT_TYPE, trackData.d());
            JSONObject a11 = trackData.a();
            String str3 = ehanat.f51917h;
            a(a11, "_apkg", (Object) athena.h(this.f52022a));
            a(a11, "_avn", (Object) athena.j(this.f52022a));
            a(a11, "_avc", (Object) Integer.valueOf(athena.i(this.f52022a)));
            a(a11, "_atutp", (Object) Short.valueOf(ehanat.c()));
            String b11 = ehanat.b();
            if (b11 == null) {
                b11 = "";
            }
            a(a11, "_atuid", (Object) b11);
            a(a11, "_achannel", (Object) ehanat.g());
            if (TextUtils.isEmpty(athena.e(this.f52022a))) {
                str2 = " ";
            } else {
                str2 = athena.e(this.f52022a);
            }
            a(a11, "_ainstallchnl", (Object) str2);
            jSONObject.put("_eparam", a11);
        } catch (JSONException e11) {
            com.transsion.athena.taaneh.aethna.b(Log.getStackTraceString(e11));
        }
        String jSONObject2 = jSONObject.toString();
        int i11 = this.f52019e;
        if (i11 < 5000) {
            this.f52019e = i11 + 1;
            Message obtainMessage = this.f52023b.obtainMessage(Sdk$SDKError.Reason.INVALID_IFA_STATUS_VALUE);
            obtainMessage.obj = jSONObject2;
            this.f52023b.sendMessage(obtainMessage);
        }
    }

    public void a(Runnable runnable) {
        Handler handler = this.f52023b;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    public void a(Runnable runnable, long j11) {
        Handler handler = this.f52023b;
        if (handler != null) {
            handler.postDelayed(runnable, j11);
        }
    }

    public void a(Message message, long j11) {
        Handler handler = this.f52023b;
        if (handler != null) {
            handler.sendMessageDelayed(message, j11);
        }
    }

    private void a(JSONObject jSONObject, String str, Object obj) throws JSONException {
        try {
            jSONObject.getString(str);
        } catch (JSONException unused) {
            jSONObject.put(str, obj);
        }
    }
}
