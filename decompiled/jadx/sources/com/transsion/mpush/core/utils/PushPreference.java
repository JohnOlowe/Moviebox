package com.transsion.mpush.core.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.format.DateUtils;
import com.cloud.config.utils.XLogUtil;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.google.gson.Gson;
import com.transsion.mpush.core.config.PermanentConfig;
import com.transsion.mpush.core.config.PushConfig;
import java.util.Calendar;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class PushPreference {

    /* renamed from: a  reason: collision with root package name */
    public static final PushPreference f56497a = new PushPreference();

    private PushPreference() {
    }

    private final SharedPreferences f(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("new_sdk_push_prefs", 0);
        Intrinsics.g(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public final PushConfig a(Context context) {
        Intrinsics.h(context, "context");
        String string = f(context).getString("key_push_config", (String) null);
        if (string == null) {
            return null;
        }
        try {
            return (PushConfig) new Gson().fromJson(string, PushConfig.class);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public final long b(Context context) {
        Intrinsics.h(context, "context");
        return f(context).getLong("key_last_pull_time", 0);
    }

    public final PermanentConfig c(Context context) {
        Intrinsics.h(context, "context");
        String string = f(context).getString("key_permanent_config", (String) null);
        if (string == null) {
            return null;
        }
        try {
            return (PermanentConfig) new Gson().fromJson(string, PermanentConfig.class);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public final long d(Context context) {
        Intrinsics.h(context, "context");
        return f(context).getLong("key_permanent_last_req_time", 0);
    }

    public final String e(Context context) {
        Intrinsics.h(context, "context");
        return f(context).getString("key_permanent_page", (String) null);
    }

    public final String g(Context context) {
        Intrinsics.h(context, "context");
        String string = f(context).getString("key_push_register_user", "");
        if (string == null) {
            return "";
        }
        return string;
    }

    public final List h(Context context) {
        Intrinsics.h(context, "context");
        String string = f(context).getString("key_seeking_items", (String) null);
        if (string == null) {
            return null;
        }
        try {
            return (List) new Gson().fromJson(string, new PushPreference$getSeekingItems$type$1().getType());
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public final String i(Context context) {
        Intrinsics.h(context, "context");
        String string = f(context).getString("push_topic_app", "");
        if (string == null) {
            return "";
        }
        return string;
    }

    public final String j(Context context) {
        Intrinsics.h(context, "context");
        String string = f(context).getString("push_topic_country", "");
        if (string == null) {
            return "";
        }
        return string;
    }

    public final String k(Context context) {
        Intrinsics.h(context, "context");
        String string = f(context).getString("push_topic_language", "");
        if (string == null) {
            return "";
        }
        return string;
    }

    public final String l(Context context) {
        Intrinsics.h(context, "context");
        String string = f(context).getString("push_topic_zone", "");
        if (string == null) {
            return "";
        }
        return string;
    }

    public final boolean m(Context context) {
        Intrinsics.h(context, "context");
        long d11 = d(context);
        if (d11 == 0) {
            return false;
        }
        return DateUtils.isToday(d11);
    }

    public final boolean n(Context context) {
        Intrinsics.h(context, "context");
        long b11 = b(context);
        if (b11 == 0) {
            return false;
        }
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(b11);
        Calendar instance2 = Calendar.getInstance();
        if (instance.get(1) == instance2.get(1) && instance.get(6) == instance2.get(6)) {
            return true;
        }
        return false;
    }

    public final void o(Context context, PushConfig pushConfig) {
        Intrinsics.h(context, "context");
        Intrinsics.h(pushConfig, XLogUtil.TAG);
        try {
            f(context).edit().putString("key_push_config", new Gson().toJson((Object) pushConfig)).apply();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public final void p(Context context, PermanentConfig permanentConfig) {
        Intrinsics.h(context, "context");
        Intrinsics.h(permanentConfig, XLogUtil.TAG);
        try {
            f(context).edit().putString("key_permanent_config", new Gson().toJson((Object) permanentConfig)).apply();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public final void q(Context context, String str) {
        Intrinsics.h(context, "context");
        f(context).edit().putString("key_permanent_page", str).apply();
    }

    public final void r(Context context, String str) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, "hash");
        f(context).edit().putString("key_push_register_user", str).apply();
    }

    public final void s(Context context, List list) {
        Intrinsics.h(context, "context");
        try {
            f(context).edit().putString("key_seeking_items", new Gson().toJson((Object) list)).apply();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public final void t(Context context, String str) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, "appId");
        f(context).edit().putString("push_topic_app", str).apply();
    }

    public final void u(Context context, String str) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, PlaceTypes.COUNTRY);
        f(context).edit().putString("push_topic_country", str).apply();
    }

    public final void v(Context context, String str) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, TmcConstants.KEY_LANGUAGE);
        f(context).edit().putString("push_topic_language", str).apply();
    }

    public final void w(Context context, String str) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, "zone");
        f(context).edit().putString("push_topic_zone", str).apply();
    }

    public final void x(Context context, long j11) {
        Intrinsics.h(context, "context");
        f(context).edit().putLong("key_last_pull_time", j11).apply();
    }

    public final void y(Context context, long j11) {
        Intrinsics.h(context, "context");
        f(context).edit().putLong("key_permanent_last_req_time", j11).apply();
    }
}
