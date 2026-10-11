/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.format.DateUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.transsion.mpush.core.config.PermanentConfig;
import com.transsion.mpush.core.config.PushConfig;
import com.transsion.mpush.core.utils.PushPreference$getSeekingItems$type$1;
import java.lang.reflect.Type;
import java.util.Calendar;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class PushPreference {
    public static final PushPreference a;

    static {
        PushPreference pushPreference;
        a = pushPreference = new PushPreference();
    }

    private PushPreference() {
    }

    private final SharedPreferences f(Context object) {
        object = ((Context)object).getSharedPreferences("new_sdk_push_prefs", 0);
        Intrinsics.g(object, "getSharedPreferences(...)");
        return object;
    }

    public final PushConfig a(Context object) {
        Intrinsics.h(object, "context");
        object = this.f((Context)object);
        Object object2 = "key_push_config";
        Object object3 = null;
        object = object.getString((String)object2, null);
        if (object == null) {
            return null;
        }
        object2 = new Gson();
        Class<PushConfig> clazz = PushConfig.class;
        object = ((Gson)object2).fromJson((String)object, clazz);
        try {
            object3 = object = (PushConfig)object;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return object3;
    }

    public final long b(Context context) {
        Intrinsics.h(context, "context");
        return this.f(context).getLong("key_last_pull_time", 0L);
    }

    public final PermanentConfig c(Context object) {
        Intrinsics.h(object, "context");
        object = this.f((Context)object);
        Object object2 = "key_permanent_config";
        Object object3 = null;
        object = object.getString((String)object2, null);
        if (object == null) {
            return null;
        }
        object2 = new Gson();
        Class<PermanentConfig> clazz = PermanentConfig.class;
        object = ((Gson)object2).fromJson((String)object, clazz);
        try {
            object3 = object = (PermanentConfig)object;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return object3;
    }

    public final long d(Context context) {
        Intrinsics.h(context, "context");
        return this.f(context).getLong("key_permanent_last_req_time", 0L);
    }

    public final String e(Context context) {
        Intrinsics.h(context, "context");
        return this.f(context).getString("key_permanent_page", null);
    }

    public final String g(Context object) {
        Intrinsics.h(object, "context");
        object = this.f((Context)object);
        String string2 = "key_push_register_user";
        Object object2 = "";
        object = object.getString(string2, (String)object2);
        if (object != null) {
            object2 = object;
        }
        return object2;
    }

    public final List h(Context object) {
        Intrinsics.h(object, "context");
        object = this.f((Context)object);
        Object object2 = "key_seeking_items";
        Object object3 = null;
        object = object.getString((String)object2, null);
        if (object == null) {
            return null;
        }
        object2 = new PushPreference$getSeekingItems$type$1();
        object2 = ((TypeToken)object2).getType();
        Gson gson = new Gson();
        object = gson.fromJson((String)object, (Type)object2);
        try {
            object3 = object = (List)object;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return object3;
    }

    public final String i(Context object) {
        Intrinsics.h(object, "context");
        object = this.f((Context)object);
        String string2 = "push_topic_app";
        Object object2 = "";
        object = object.getString(string2, (String)object2);
        if (object != null) {
            object2 = object;
        }
        return object2;
    }

    public final String j(Context object) {
        Intrinsics.h(object, "context");
        object = this.f((Context)object);
        String string2 = "push_topic_country";
        Object object2 = "";
        object = object.getString(string2, (String)object2);
        if (object != null) {
            object2 = object;
        }
        return object2;
    }

    public final String k(Context object) {
        Intrinsics.h(object, "context");
        object = this.f((Context)object);
        String string2 = "push_topic_language";
        Object object2 = "";
        object = object.getString(string2, (String)object2);
        if (object != null) {
            object2 = object;
        }
        return object2;
    }

    public final String l(Context object) {
        Intrinsics.h(object, "context");
        object = this.f((Context)object);
        String string2 = "push_topic_zone";
        Object object2 = "";
        object = object.getString(string2, (String)object2);
        if (object != null) {
            object2 = object;
        }
        return object2;
    }

    public final boolean m(Context context) {
        String string2 = "context";
        Intrinsics.h(context, string2);
        long l8 = this.d(context);
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 == false) {
            return false;
        }
        return DateUtils.isToday(l8);
    }

    public final boolean n(Context object) {
        int n8;
        Object object2 = "context";
        Intrinsics.h(object, (String)object2);
        long l8 = this.b((Context)object);
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        int n9 = 0;
        if (l10 == false) {
            return false;
        }
        object = Calendar.getInstance();
        ((Calendar)object).setTimeInMillis(l8);
        object2 = Calendar.getInstance();
        int n10 = 1;
        int n11 = ((Calendar)object).get(n10);
        int n12 = ((Calendar)object2).get(n10);
        if (n11 == n12 && (l10 = (long)((Calendar)object).get(n11 = 6)) == (n8 = ((Calendar)object2).get(n11))) {
            n9 = n10;
        }
        return n9 != 0;
    }

    public final void o(Context object, PushConfig object2) {
        Intrinsics.h(object, "context");
        Object object3 = "config";
        Intrinsics.h(object2, (String)object3);
        object3 = new Gson();
        object2 = ((Gson)object3).toJson(object2);
        object = this.f((Context)object);
        object = object.edit();
        object3 = "key_push_config";
        object = object.putString((String)object3, (String)object2);
        try {
            object.apply();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public final void p(Context object, PermanentConfig object2) {
        Intrinsics.h(object, "context");
        Object object3 = "config";
        Intrinsics.h(object2, (String)object3);
        object3 = new Gson();
        object2 = ((Gson)object3).toJson(object2);
        object = this.f((Context)object);
        object = object.edit();
        object3 = "key_permanent_config";
        object = object.putString((String)object3, (String)object2);
        try {
            object.apply();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public final void q(Context context, String string2) {
        Intrinsics.h(context, "context");
        this.f(context).edit().putString("key_permanent_page", string2).apply();
    }

    public final void r(Context context, String string2) {
        Intrinsics.h(context, "context");
        Intrinsics.h(string2, "hash");
        this.f(context).edit().putString("key_push_register_user", string2).apply();
    }

    public final void s(Context object, List object2) {
        Object object3 = "context";
        Intrinsics.h(object, (String)object3);
        object3 = new Gson();
        object2 = ((Gson)object3).toJson(object2);
        object = this.f((Context)object);
        object = object.edit();
        object3 = "key_seeking_items";
        object = object.putString((String)object3, (String)object2);
        try {
            object.apply();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public final void t(Context context, String string2) {
        Intrinsics.h(context, "context");
        Intrinsics.h(string2, "appId");
        this.f(context).edit().putString("push_topic_app", string2).apply();
    }

    public final void u(Context context, String string2) {
        Intrinsics.h(context, "context");
        Intrinsics.h(string2, "country");
        this.f(context).edit().putString("push_topic_country", string2).apply();
    }

    public final void v(Context context, String string2) {
        Intrinsics.h(context, "context");
        Intrinsics.h(string2, "language");
        this.f(context).edit().putString("push_topic_language", string2).apply();
    }

    public final void w(Context context, String string2) {
        Intrinsics.h(context, "context");
        Intrinsics.h(string2, "zone");
        this.f(context).edit().putString("push_topic_zone", string2).apply();
    }

    public final void x(Context context, long l8) {
        Intrinsics.h(context, "context");
        this.f(context).edit().putLong("key_last_pull_time", l8).apply();
    }

    public final void y(Context context, long l8) {
        Intrinsics.h(context, "context");
        this.f(context).edit().putLong("key_permanent_last_req_time", l8).apply();
    }
}

