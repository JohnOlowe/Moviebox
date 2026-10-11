/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sdk.oneid;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.transsion.sdk.oneid.OneID$a;
import com.transsion.sdk.oneid.OneIDException;
import com.transsion.sdk.oneid.b;
import com.transsion.sdk.oneid.data.AppIdInfo;
import com.transsion.sdk.oneid.e;
import dm.a;
import java.lang.reflect.Type;
import java.util.concurrent.ConcurrentHashMap;

public class OneID {
    static transient boolean c = true;
    static int d;
    private static volatile OneID e;
    private final e a;
    private final Context b;

    private OneID(Context context) {
        e e9;
        this.b = context;
        this.a = e9 = com.transsion.sdk.oneid.e.a(context.getApplicationContext());
        dm.a.b(context.getApplicationContext());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void c(Context object, int n8) {
        Class<OneID> clazz;
        block7: {
            if (object != null && (clazz = e) == null) {
                clazz = OneID.class;
                synchronized (clazz) {
                    Throwable throwable2;
                    block6: {
                        block5: {
                            try {
                                OneID oneID = e;
                                if (oneID != null) break block5;
                                e = oneID = new OneID((Context)object);
                            }
                            catch (Throwable throwable2) {
                                break block6;
                            }
                        }
                        break block7;
                    }
                    throw throwable2;
                }
            }
        }
        object = e;
        clazz = ((OneID)object).b;
        if (clazz == null) return;
        object = ((OneID)object).a;
        if (object == null) {
            return;
        }
        ((e)object).b(n8);
    }

    public static void d(Context context, int n8, int n9) {
        int n10 = d;
        if (n10 == 0) {
            d = n9;
        }
        OneID.c(context, n8);
    }

    public static OneID e() {
        Object object = e;
        if (object != null) {
            return e;
        }
        object = new IllegalStateException("You should call OneID.init first!");
        throw object;
    }

    public static boolean f() {
        return c;
    }

    public String a(int n8) {
        Object object = this.b;
        if (object != null) {
            Object object2;
            String string2;
            block17: {
                object = this.a;
                string2 = "";
                boolean bl = TextUtils.isEmpty((CharSequence)(object = object != null ? ((e)object).i(n8) : string2));
                if (!bl) {
                    return object;
                }
                Object object3 = n00.b.b(this.b);
                Object object4 = "appid_info_list";
                object3 = ((n00.b)object3).h((String)object4);
                boolean bl2 = TextUtils.isEmpty((CharSequence)object3);
                if (bl2) break block17;
                object4 = new Gson();
                Object object5 = new OneID$a(this);
                object5 = ((TypeToken)object5).getType();
                object3 = ((Gson)object4).fromJson((String)object3, (Type)object5);
                object3 = (ConcurrentHashMap)object3;
                object2 = n8;
                object2 = ((ConcurrentHashMap)object3).get(object2);
                object2 = (AppIdInfo)object2;
                if (object2 == null) break block17;
                object = ((AppIdInfo)object2).odid;
                try {
                    string2 = ((AppIdInfo)object2).msg;
                }
                catch (Exception exception) {
                    object2 = Log.getStackTraceString(exception);
                    com.transsion.sdk.oneid.b.m(object2);
                }
            }
            if ((n8 = (int)(TextUtils.isEmpty((CharSequence)object) ? 1 : 0)) == 0) {
                return object;
            }
            boolean bl = TextUtils.isEmpty(string2);
            if (bl) {
                string2 = "Please try later";
            }
            object2 = new OneIDException(string2);
            throw object2;
        }
        OneIDException oneIDException = new OneIDException("OneID not init yet");
        throw oneIDException;
    }

    public String b() {
        Object object = this.a;
        object = object != null ? ((e)object).h() : "";
        return object;
    }
}

