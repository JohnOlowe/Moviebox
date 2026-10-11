package com.transsion.athena.taaneh;

import android.annotation.SuppressLint;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.Method;

/* compiled from: source */
public class hatnea {

    /* renamed from: a  reason: collision with root package name */
    private static String f52113a = "";

    /* renamed from: b  reason: collision with root package name */
    private static String f52114b = "";

    @SuppressLint({"PrivateApi"})
    public static String a() {
        if (TextUtils.isEmpty(f52113a)) {
            try {
                Class<String> cls = String.class;
                Method method = Class.forName("android.os.SystemProperties").getMethod("get", new Class[]{cls, cls});
                String str = (String) method.invoke((Object) null, new Object[]{"ro.tranos.version", ""});
                f52113a = str;
                if (TextUtils.isEmpty(str)) {
                    f52113a = (String) method.invoke((Object) null, new Object[]{"ro.os_product.version", ""});
                }
            } catch (Exception e11) {
                aethna.b(e11.getMessage());
            }
        }
        return f52113a;
    }

    public static String a(Context context) {
        if (!TextUtils.isEmpty(f52114b)) {
            return f52114b;
        }
        try {
            String string = Settings.Global.getString(context.getContentResolver(), "os_small_version");
            f52114b = string;
            return string;
        } catch (Exception e11) {
            aethna.b(Log.getStackTraceString(e11));
            return "";
        }
    }
}
