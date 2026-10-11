package com.transsion.sdk.oneid;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.transsion.sdk.oneid.data.AppIdInfo;
import java.util.concurrent.ConcurrentHashMap;
import n00.b;

/* compiled from: source */
public class OneID {

    /* renamed from: c  reason: collision with root package name */
    static transient boolean f2029c = true;

    /* renamed from: d  reason: collision with root package name */
    static int f2030d;

    /* renamed from: e  reason: collision with root package name */
    private static volatile OneID f2031e;

    /* renamed from: a  reason: collision with root package name */
    private final e f2032a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f2033b;

    /* compiled from: source */
    class a extends TypeToken<ConcurrentHashMap<Integer, AppIdInfo>> {
        a(OneID oneID) {
        }
    }

    private OneID(Context context) {
        this.f2033b = context;
        this.f2032a = e.a(context.getApplicationContext());
        dm.a.b(context.getApplicationContext());
    }

    public static void c(Context context, int i11) {
        e eVar;
        if (context != null && f2031e == null) {
            synchronized (OneID.class) {
                try {
                    if (f2031e == null) {
                        f2031e = new OneID(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        OneID oneID = f2031e;
        if (oneID.f2033b != null && (eVar = oneID.f2032a) != null) {
            eVar.b(i11);
        }
    }

    public static void d(Context context, int i11, int i12) {
        if (f2030d == 0) {
            f2030d = i12;
        }
        c(context, i11);
    }

    public static OneID e() {
        if (f2031e != null) {
            return f2031e;
        }
        throw new IllegalStateException("You should call OneID.init first!");
    }

    public static boolean f() {
        return f2029c;
    }

    public String a(int i11) {
        String str;
        AppIdInfo appIdInfo;
        if (this.f2033b != null) {
            e eVar = this.f2032a;
            String str2 = "";
            if (eVar != null) {
                str = eVar.i(i11);
            } else {
                str = str2;
            }
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
            try {
                String h11 = b.b(this.f2033b).h("appid_info_list");
                if (!TextUtils.isEmpty(h11) && (appIdInfo = (AppIdInfo) ((ConcurrentHashMap) new Gson().fromJson(h11, new a(this).getType())).get(Integer.valueOf(i11))) != null) {
                    str = appIdInfo.odid;
                    str2 = appIdInfo.msg;
                }
            } catch (Exception e11) {
                b.m(Log.getStackTraceString(e11));
            }
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "Please try later";
            }
            throw new OneIDException(str2);
        }
        throw new OneIDException("OneID not init yet");
    }

    public String b() {
        e eVar = this.f2032a;
        if (eVar != null) {
            return eVar.h();
        }
        return "";
    }
}
