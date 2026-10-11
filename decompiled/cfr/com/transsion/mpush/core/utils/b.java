/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import com.transsion.mpush.core.fcm.m;
import com.transsion.mpush.core.utils.a;
import com.transsion.mpush.core.utils.b$a;
import com.transsion.mpush.core.utils.b$b;
import com.transsion.mpush.core.utils.b$c;
import com.transsion.mpush.core.utils.b$d;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import lg.a$a;

public final class b {
    public static final b a;
    private static final Object b;
    private static volatile b$a c;

    static {
        Object object = new b();
        a = object;
        b = object = new Object();
    }

    private b() {
    }

    private final String a() {
        boolean bl;
        Iterator iterator = Build.FINGERPRINT;
        String string2 = "";
        if (iterator == null) {
            iterator = string2;
        }
        iterator = ((Object)StringsKt.n1((CharSequence)((Object)iterator))).toString();
        boolean bl2 = StringsKt.q0((CharSequence)((Object)iterator));
        boolean bl3 = true;
        String string3 = "unknown";
        if (!bl2 && !(bl2 = StringsKt.H((String)((Object)iterator), string3, bl3))) {
            return iterator;
        }
        String string4 = Build.BRAND;
        ArrayList<String> arrayList = Build.MANUFACTURER;
        String string5 = Build.MODEL;
        String string6 = Build.DEVICE;
        String string7 = Build.PRODUCT;
        String string8 = Build.HARDWARE;
        String string9 = Build.BOARD;
        iterator = CollectionsKt.o(string4, arrayList, string5, string6, string7, string8, string9);
        int n8 = CollectionsKt.v((Iterable)((Object)iterator), 10);
        Object object = new ArrayList(n8);
        iterator = iterator.iterator();
        while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
            string4 = (String)iterator.next();
            if (string4 == null) {
                string4 = string2;
            }
            string4 = ((Object)StringsKt.n1(string4)).toString();
            object.add(string4);
        }
        arrayList = new ArrayList<String>();
        iterator = object.iterator();
        while (bl = iterator.hasNext()) {
            string2 = iterator.next();
            object = string2;
            object = string2;
            n8 = StringsKt.q0((CharSequence)object) ? 1 : 0;
            if (n8 != 0 || (bl2 = StringsKt.H((String)object, string3, bl3))) continue;
            arrayList.add(string2);
        }
        return CollectionsKt.s0(arrayList, "|", null, null, 0, null, null, 62, null);
    }

    public static /* synthetic */ b$c c(b b9, Context context, String string2, int n8, int n9, int n10, Calendar calendar, int n11, Object object) {
        int n12 = n11 & 4;
        if (n12 != 0) {
            n8 = 480;
        }
        int n13 = n8;
        n8 = n11 & 8;
        if (n8 != 0) {
            n9 = 60;
        }
        int n14 = n9;
        n8 = n11 & 0x10;
        if (n8 != 0) {
            n10 = 30;
        }
        int n15 = n10;
        n8 = n11 & 0x20;
        if (n8 != 0) {
            calendar = Calendar.getInstance();
        }
        return b9.b(context, string2, n13, n14, n15, calendar);
    }

    private final int e(Calendar calendar) {
        int n8 = calendar.get(11) * 3600;
        int n9 = calendar.get(12) * 60;
        int n10 = calendar.get(13);
        return (n8 += n9) + n10;
    }

    private final Pair h(Context object, int n8) {
        Object object2 = null;
        int n9 = 1;
        if (n8 <= n9) {
            Integer n10 = 0;
            object2 = Integer.valueOf(0);
            object = new Pair(n10, object2);
            return object;
        }
        object = this.k((Context)object);
        Object object3 = (String)((Pair)object).component1();
        int n11 = ((Number)((Pair)object).component2()).intValue();
        double d9 = this.l((String)object3);
        int n12 = this.v(d9, n8);
        a$a a$a = lg.a.a;
        String string2 = this.u(n11);
        object3 = d9;
        Object[] objectArray = new Object[n9];
        objectArray[0] = object3;
        object2 = Arrays.copyOf(objectArray, n9);
        object2 = String.format("%.6f", object2);
        Intrinsics.g(object2, "format(...)");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\u3010\u65f6\u95f4\u6563\u5217\u3011\u5206\u949f\u504f\u79fb=");
        stringBuilder.append(n12);
        stringBuilder.append("/");
        stringBuilder.append(n8);
        stringBuilder.append(", seed\u6765\u6e90=");
        stringBuilder.append(string2);
        stringBuilder.append(", hash=");
        stringBuilder.append((String)object2);
        Object object4 = stringBuilder.toString();
        String[] stringArray = new String[]{object4};
        a$a.r(a$a, "PUSH_HASH", stringArray, false, 4, null);
        object2 = n12;
        object = n11;
        object4 = new Pair(object2, object);
        return object4;
    }

    private final Pair i(Context object, int n8) {
        Object object2 = null;
        int n9 = 1;
        if (n8 <= n9) {
            Integer n10 = 0;
            object2 = Integer.valueOf(0);
            object = new Pair(n10, object2);
            return object;
        }
        object = this.k((Context)object);
        Object object3 = (String)((Pair)object).component1();
        int n11 = ((Number)((Pair)object).component2()).intValue();
        double d9 = this.l((String)object3);
        int n12 = this.v(d9, n8);
        a$a a$a = lg.a.a;
        String string2 = this.u(n11);
        object3 = d9;
        Object[] objectArray = new Object[n9];
        objectArray[0] = object3;
        object2 = Arrays.copyOf(objectArray, n9);
        object2 = String.format("%.6f", object2);
        Intrinsics.g(object2, "format(...)");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\u3010\u65f6\u95f4\u6563\u5217\u3011\u79d2\u504f\u79fb=");
        stringBuilder.append(n12);
        stringBuilder.append("/");
        stringBuilder.append(n8);
        stringBuilder.append(", seed\u6765\u6e90=");
        stringBuilder.append(string2);
        stringBuilder.append(", hash=");
        stringBuilder.append((String)object2);
        Object object4 = stringBuilder.toString();
        String[] stringArray = new String[]{object4};
        a$a.r(a$a, "PUSH_HASH", stringArray, false, 4, null);
        object2 = n12;
        object = n11;
        object4 = new Pair(object2, object);
        return object4;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final String j(Context object) {
        boolean bl;
        object = ((Context)object).getSharedPreferences("mpush_hash_fallback_prefs", 0);
        Object object2 = null;
        Object object3 = object.getString("key_install_fallback_id", null);
        if (object3 != null && !(bl = StringsKt.q0((CharSequence)object3))) {
            return object3;
        }
        object3 = b;
        synchronized (object3) {
            Throwable throwable2;
            CharSequence charSequence;
            block5: {
                charSequence = "key_install_fallback_id";
                try {
                    object2 = object.getString((String)charSequence, null);
                    if (object2 == null || (bl = StringsKt.q0((CharSequence)object2))) break block5;
                }
                catch (Throwable throwable2) {}
                return object2;
            }
            object2 = UUID.randomUUID();
            charSequence = new StringBuilder();
            String string2 = "install-";
            ((StringBuilder)charSequence).append(string2);
            ((StringBuilder)charSequence).append(object2);
            object2 = ((StringBuilder)charSequence).toString();
            Intrinsics.e(object);
            object = object.edit();
            charSequence = "key_install_fallback_id";
            object.putString((String)charSequence, (String)object2);
            object.apply();
            return object2;
            throw throwable2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Pair k(Context object) {
        Object object2 = c;
        if (object2 != null) {
            object = ((b$a)object2).b();
            object2 = ((b$a)object2).a();
            return TuplesKt.a(object, object2);
        }
        object2 = b;
        synchronized (object2) {
            int n8;
            String string2;
            Throwable throwable2;
            block12: {
                String string3;
                block11: {
                    int n9;
                    b b9;
                    int n10;
                    Object object3;
                    block10: {
                        block9: {
                            try {
                                object3 = c;
                                if (object3 == null) break block9;
                                object = ((b$a)object3).b();
                                int n11 = ((b$a)object3).a();
                                object3 = n11;
                                return TuplesKt.a(object, object3);
                            }
                            catch (Throwable throwable2) {}
                        }
                        object3 = "mpush_hash_fallback_prefs";
                        n10 = 0;
                        string2 = null;
                        object3 = ((Context)object).getSharedPreferences((String)object3, 0);
                        string2 = "key_stable_device_id";
                        b9 = null;
                        string2 = object3.getString(string2, null);
                        if (string2 == null) {
                            string2 = "";
                        }
                        b9 = a;
                        Intrinsics.e(object3);
                        n8 = b9.q((SharedPreferences)object3);
                        object = b9.s((Context)object);
                        string3 = ((b$b)object).b();
                        string3 = b9.t(string3);
                        n9 = StringsKt.q0(string2);
                        if (n9 == 0) break block10;
                        n10 = ((b$b)object).a();
                        b9.o((SharedPreferences)object3, string3, n10);
                        n8 = ((b$b)object).a();
                        break block11;
                    }
                    n9 = ((b$b)object).a();
                    if (n9 <= n8 || (n9 = (int)(Intrinsics.c(string2, string3) ? 1 : 0)) != 0) break block12;
                    n10 = ((b$b)object).a();
                    b9.o((SharedPreferences)object3, string3, n10);
                    n8 = ((b$b)object).a();
                }
                string2 = string3;
            }
            c = object = new b$a(string2, n8);
            object = n8;
            return TuplesKt.a(string2, object);
            throw throwable2;
        }
    }

    private final double l(String object) {
        Charset charset = Charsets.b;
        object = ((String)object).getBytes(charset);
        Intrinsics.g(object, "getBytes(...)");
        object = UUID.nameUUIDFromBytes((byte[])object);
        long l8 = ((UUID)object).getMostSignificantBits();
        long l9 = ((UUID)object).getLeastSignificantBits();
        return (double)((l8 ^ l9) >>> 1) / 9.223372036854776E18;
    }

    private final boolean m(String string2) {
        boolean bl;
        boolean bl2;
        String string3;
        boolean bl3 = StringsKt.q0(string2);
        if (bl3 || (bl3 = StringsKt.H(string2, string3 = "9774d56d682e549c", bl2 = true)) || (bl = StringsKt.H(string2, string3 = "unknown", bl2))) {
            bl2 = false;
        }
        return bl2;
    }

    private final int n(String object, int n8) {
        block4: {
            int n9;
            block7: {
                int n10;
                int n11;
                Object object2;
                block5: {
                    block6: {
                        if (object == null || (n9 = StringsKt.q0((CharSequence)object)) != 0) break block4;
                        object2 = ((Object)StringsKt.n1((CharSequence)object)).toString();
                        object = null;
                        String[] stringArray = ":";
                        int n12 = 2;
                        n11 = StringsKt.c0((CharSequence)object2, (CharSequence)stringArray, false, n12, null);
                        n10 = 23;
                        if (n11 == 0) break block5;
                        int n13 = 2;
                        int n14 = 2;
                        object = StringsKt.S0((CharSequence)object2, stringArray = new String[]{stringArray}, false, n13, n14, null);
                        n9 = object.size();
                        if (n9 != n12) {
                            return n8;
                        }
                        object2 = StringsKt.v((String)object.get(0));
                        if (object2 == null) break block6;
                        n9 = RangesKt.m((Integer)object2, 0, n10);
                        int n15 = 1;
                        if ((object = StringsKt.v((String)object.get(n15))) == null) break block6;
                        n11 = (Integer)object;
                        n8 = 59;
                        n11 = RangesKt.m(n11, 0, n8);
                        n9 = n9 * 60 + n11;
                        break block7;
                    }
                    return n8;
                }
                object = StringsKt.v((String)object2);
                if (object == null) break block4;
                n11 = RangesKt.m((Integer)object, 0, n10);
                n9 = n11 * 60;
            }
            return n9;
        }
        return n8;
    }

    private final void o(SharedPreferences object, String string2, int n8) {
        object = object.edit();
        object.putString("key_stable_device_id", string2);
        object.putInt("key_stable_device_priority", n8);
        object.apply();
    }

    private final String p(Context object) {
        Object object2 = Result.Companion;
        object = ((Context)object).getContentResolver();
        object2 = "android_id";
        object = Settings.Secure.getString((ContentResolver)object, (String)object2);
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        boolean bl = Result.isFailure-impl(object);
        if (bl) {
            object = null;
        }
        if ((object = (String)object) == null) {
            object = "";
        }
        return object;
    }

    private final int q(SharedPreferences sharedPreferences) {
        return sharedPreferences.getInt("key_stable_device_priority", 0);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final String r() {
        Object object;
        Object object2;
        String string2;
        block7: {
            Throwable throwable2;
            block6: {
                block5: {
                    block4: {
                        string2 = "";
                        object2 = null;
                        try {
                            object = Result.Companion;
                            object = m.a;
                            object = ((m)object).p();
                            if (object == null) break block4;
                            object = object.invoke();
                            object = (String)object;
                            break block5;
                        }
                        catch (Throwable throwable2) {
                            break block6;
                        }
                    }
                    object = null;
                }
                if (object == null) {
                    object = string2;
                }
                object = Result.constructor-impl(object);
                break block7;
            }
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        boolean bl = Result.isFailure-impl(object);
        if (!bl) {
            object2 = object;
        }
        object2 = (String)object2;
        if (object2 != null) return object2;
        return string2;
    }

    private final b$b s(Context object) {
        Object object2 = this.p((Context)object);
        boolean bl = this.m((String)object2);
        if (bl) {
            object = new b$b((String)object2, 4);
            return object;
        }
        object2 = this.r();
        bl = StringsKt.q0((CharSequence)object2);
        if (!bl) {
            object = new b$b((String)object2, 3);
            return object;
        }
        boolean bl2 = StringsKt.q0((CharSequence)(object = this.j((Context)object)));
        if (!bl2) {
            object2 = new b$b((String)object, 2);
            return object2;
        }
        object = this.a();
        bl2 = StringsKt.q0((CharSequence)object);
        if (!bl2) {
            object2 = new b$b((String)object, 1);
            return object2;
        }
        object2 = UUID.randomUUID();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("volatile-");
        stringBuilder.append(object2);
        object2 = stringBuilder.toString();
        object = new b$b((String)object2, 0);
        return object;
    }

    private final String t(String object) {
        Comparable<Charset> comparable = Charsets.b;
        object = ((String)object).getBytes((Charset)comparable);
        Intrinsics.g(object, "getBytes(...)");
        object = UUID.nameUUIDFromBytes((byte[])object);
        comparable = new Comparable<Charset>();
        ((StringBuilder)comparable).append("stable-");
        ((StringBuilder)comparable).append(object);
        return ((StringBuilder)comparable).toString();
    }

    private final int v(double d9, int n8) {
        double d10 = com.transsion.mpush.core.utils.a.a(1.0);
        d9 = RangesKt.k(d9, 0.0, d10);
        double d11 = n8;
        int n9 = (int)(d9 * d11);
        return RangesKt.m(n9, 0, n8 += -1);
    }

    public final b$c b(Context object, String string2, int n8, int n9, int n10, Calendar calendar) {
        Intrinsics.h(object, "context");
        Intrinsics.h(calendar, "calendar");
        int n11 = calendar.get(11) * 60;
        int n12 = calendar.get(12);
        int n13 = n11 + n12;
        int n14 = this.n(string2, n8);
        int n15 = 1;
        n15 = RangesKt.f((n10 += n9) + n15, n15);
        object = this.h((Context)object, n15);
        n15 = ((Number)((Pair)object).component1()).intValue();
        int n16 = ((Number)((Pair)object).component2()).intValue();
        int n17 = n15 - n9;
        int n18 = RangesKt.m(n14 + n17, 0, 1439);
        object = new b$c(n13, n14, n17, n18, n16);
        return object;
    }

    public final b$d d(Context object, String string2, int n8, int n9, int n10) {
        Intrinsics.h(object, "context");
        int n11 = this.n(string2, n8) * 60;
        n9 = RangesKt.f(n9, 0) * 60;
        n10 = RangesKt.f(n10, 0) * 60 + n9 + 1;
        object = this.i((Context)object, n10);
        n10 = ((Number)((Pair)object).component1()).intValue();
        int n12 = ((Number)((Pair)object).component2()).intValue();
        n11 = RangesKt.m(n11 + (n10 -= n9), 0, 86399);
        Calendar calendar = Calendar.getInstance();
        Intrinsics.g(calendar, "getInstance(...)");
        n9 = this.e(calendar);
        b$d b$d = new b$d(n9, n10, n11, n12);
        return b$d;
    }

    public final String f(int n8) {
        n8 = RangesKt.m(n8, 0, 1439);
        Integer n9 = n8 / 60;
        Object object = Integer.valueOf(n8 % 60);
        int n10 = 2;
        Object[] objectArray = new Object[n10];
        objectArray[0] = n9;
        objectArray[1] = object;
        object = Arrays.copyOf(objectArray, n10);
        object = String.format("%02d:%02d", object);
        Intrinsics.g(object, "format(...)");
        return object;
    }

    public final String g(int n8) {
        n8 = RangesKt.m(n8, 0, 86399);
        int n9 = n8 / 3600;
        int n10 = n8 % 3600 / 60;
        Integer n11 = n9;
        Integer n12 = n10;
        Object object = Integer.valueOf(n8 %= 60);
        int n13 = 3;
        Object[] objectArray = new Object[n13];
        objectArray[0] = n11;
        objectArray[1] = n12;
        objectArray[2] = object;
        object = Arrays.copyOf(objectArray, n13);
        object = String.format("%02d:%02d:%02d", object);
        Intrinsics.g(object, "format(...)");
        return object;
    }

    public final String u(int n8) {
        String string2;
        if (n8 != 0) {
            int n9 = 1;
            if (n8 != n9) {
                n9 = 2;
                if (n8 != n9) {
                    n9 = 3;
                    if (n8 != n9) {
                        n9 = 4;
                        if (n8 != n9) {
                            StringBuilder stringBuilder = new StringBuilder();
                            String string3 = "UNKNOWN(";
                            stringBuilder.append(string3);
                            stringBuilder.append(n8);
                            stringBuilder.append(")");
                            string2 = stringBuilder.toString();
                        } else {
                            string2 = "ANDROID_ID";
                        }
                    } else {
                        string2 = "UID";
                    }
                } else {
                    string2 = "INSTALL_ID";
                }
            } else {
                string2 = "BUILD_FINGERPRINT";
            }
        } else {
            string2 = "VOLATILE_UUID";
        }
        return string2;
    }
}

