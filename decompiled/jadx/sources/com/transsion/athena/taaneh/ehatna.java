package com.transsion.athena.taaneh;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.transsion.push.PushConstants;
import com.transsion.sdk.oneid.OneID;
import java.util.UUID;
import k4.b;

/* compiled from: source */
public class ehatna {

    /* renamed from: a  reason: collision with root package name */
    private static String f52111a = "";

    /* renamed from: b  reason: collision with root package name */
    private static boolean f52112b;

    public static void a(Context context, int i11, int i12) {
        try {
            OneID.d(context, i11, i12);
            f52112b = true;
        } catch (Exception e11) {
            aethna.b(Log.getStackTraceString(e11));
        }
    }

    public static String b(Context context) {
        String str;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            if (!TextUtils.isEmpty(f52111a)) {
                return f52111a;
            }
            if (OneID.f()) {
                aethna.a("OneID isEnable = true");
                if (f52112b) {
                    str = OneID.e().b();
                } else {
                    str = "";
                }
                f52111a = str;
            }
            if (TextUtils.isEmpty(f52111a)) {
                f52111a = b.b(context).a(PushConstants.PROVIDER_VAID);
                a(context);
            }
            aethna.a("*******************/ vaid cost : " + (System.currentTimeMillis() - currentTimeMillis) + " /*******************");
            return f52111a;
        } catch (Exception e11) {
            aethna.b(Log.getStackTraceString(e11));
            a(context);
        }
    }

    public static String a() {
        if (!TextUtils.isEmpty(f52111a)) {
            return f52111a;
        }
        if (OneID.f()) {
            aethna.a("OneID isEnable = true");
            f52111a = f52112b ? OneID.e().b() : "";
        }
        return f52111a;
    }

    private static void a(Context context) {
        if (TextUtils.isEmpty(f52111a)) {
            if (Build.VERSION.SDK_INT >= 26) {
                try {
                    String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
                    if (!TextUtils.isEmpty(string)) {
                        f52111a = UUID.nameUUIDFromBytes((context.getPackageName() + string).getBytes()).toString();
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            if (TextUtils.isEmpty(f52111a)) {
                f52111a = UUID.randomUUID().toString();
            }
            try {
                b.b(context).c(PushConstants.PROVIDER_VAID, f52111a);
            } catch (Exception e12) {
                aethna.b(Log.getStackTraceString(e12));
            }
        }
    }
}
