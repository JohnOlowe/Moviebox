/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.taaneh;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.transsion.athena.taaneh.aethna;
import com.transsion.sdk.oneid.OneID;
import java.util.UUID;
import k4.b;

public class ehatna {
    private static String a = "";
    private static boolean b;

    public static String a() {
        String string2 = a;
        boolean bl = TextUtils.isEmpty(string2);
        if (!bl) {
            return a;
        }
        bl = OneID.f();
        if (bl) {
            string2 = "OneID isEnable = true";
            aethna.a(string2);
            bl = b;
            string2 = bl ? OneID.e().b() : "";
            a = string2;
        }
        return a;
    }

    private static void a(Context object) {
        Object object2 = a;
        int n8 = TextUtils.isEmpty((CharSequence)object2);
        if (n8 != 0) {
            CharSequence charSequence;
            block19: {
                n8 = Build.VERSION.SDK_INT;
                int n9 = 26;
                if (n8 >= n9) {
                    object2 = ((Context)object).getContentResolver();
                    charSequence = "android_id";
                    object2 = Settings.Secure.getString((ContentResolver)object2, (String)charSequence);
                    n9 = TextUtils.isEmpty((CharSequence)object2) ? 1 : 0;
                    if (n9 != 0) break block19;
                    charSequence = new StringBuilder();
                    String string2 = ((Context)object).getPackageName();
                    ((StringBuilder)charSequence).append(string2);
                    ((StringBuilder)charSequence).append((String)object2);
                    object2 = ((StringBuilder)charSequence).toString();
                    object2 = ((String)object2).getBytes();
                    object2 = UUID.nameUUIDFromBytes((byte[])object2);
                    object2 = ((UUID)object2).toString();
                    try {
                        a = object2;
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                    }
                }
            }
            if ((n8 = (int)(TextUtils.isEmpty((CharSequence)(object2 = a)) ? 1 : 0)) != 0) {
                a = object2 = UUID.randomUUID().toString();
            }
            object = k4.b.b((Context)object);
            object2 = "vaid";
            charSequence = a;
            try {
                ((b)object).c((String)object2, (String)charSequence);
            }
            catch (Exception exception) {
                object = Log.getStackTraceString(exception);
                aethna.b((String)object);
            }
        }
    }

    public static void a(Context object, int n8, int n9) {
        OneID.d((Context)object, n8, n9);
        boolean bl = true;
        try {
            b = bl;
        }
        catch (Exception exception) {
            object = Log.getStackTraceString(exception);
            aethna.b((String)object);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String b(Context object) {
        long l8;
        block8: {
            Exception exception2;
            block7: {
                boolean bl;
                Object object2;
                l8 = System.currentTimeMillis();
                try {
                    object2 = a;
                    bl = TextUtils.isEmpty((CharSequence)object2);
                    if (!bl) {
                        return a;
                    }
                }
                catch (Exception exception2) {
                    break block7;
                }
                bl = OneID.f();
                if (bl) {
                    object2 = "OneID isEnable = true";
                    aethna.a((String)object2);
                    bl = b;
                    if (bl) {
                        object2 = OneID.e();
                        object2 = ((OneID)object2).b();
                    } else {
                        object2 = "";
                    }
                    a = object2;
                }
                if (bl = TextUtils.isEmpty((CharSequence)(object2 = a))) {
                    object2 = k4.b.b((Context)object);
                    String string2 = "vaid";
                    a = object2 = ((b)object2).a(string2);
                    ehatna.a((Context)object);
                }
                break block8;
            }
            String string3 = Log.getStackTraceString(exception2);
            aethna.b(string3);
            ehatna.a((Context)object);
        }
        object = new StringBuilder();
        ((StringBuilder)object).append("*******************/ vaid cost : ");
        long l9 = System.currentTimeMillis() - l8;
        ((StringBuilder)object).append(l9);
        ((StringBuilder)object).append(" /*******************");
        aethna.a(((StringBuilder)object).toString());
        return a;
    }
}

