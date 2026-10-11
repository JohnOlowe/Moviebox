/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.util;

import android.content.Context;
import android.content.res.Resources;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.c0;
import com.transsion.baseui.R$plurals;
import com.transsion.baseui.R$string;
import com.transsion.baseui.util.TimeUtilKt$countdownByFlow$1;
import com.transsion.baseui.util.TimeUtilKt$countdownByFlow$2;
import com.transsion.baseui.util.TimeUtilKt$countdownByFlow$3;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

public abstract class TimeUtilKt {
    public static final String a(Integer object) {
        String string2;
        String string3;
        CharSequence charSequence;
        if (object == null) {
            return "00:00";
        }
        int n8 = (Integer)object;
        if (n8 <= 0) {
            return "00:01";
        }
        n8 = (Integer)object / 3600;
        int n9 = (Integer)object / 60 % 60;
        int n10 = (Integer)object % 60;
        String string4 = ":";
        if (n8 > 0) {
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append(n8);
            ((StringBuilder)charSequence).append(string4);
            string3 = ((StringBuilder)charSequence).toString();
        } else {
            string3 = "";
        }
        charSequence = "0";
        int n11 = 10;
        if (n9 < n11) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)charSequence);
            stringBuilder.append(n9);
            string2 = stringBuilder.toString();
        } else {
            string2 = String.valueOf(n9);
        }
        if (n10 < n11) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)charSequence);
            stringBuilder.append(n10);
            object = stringBuilder.toString();
        } else {
            object = String.valueOf(n10);
        }
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append(string2);
        ((StringBuilder)charSequence).append(string4);
        ((StringBuilder)charSequence).append((String)object);
        return ((StringBuilder)charSequence).toString();
    }

    public static final t1 b(int n8, n0 n02, Function1 function, Function0 function0) {
        Intrinsics.h(n02, "scope");
        Intrinsics.h(function, "onTick");
        Object object = new TimeUtilKt$countdownByFlow$1(n8, null);
        b b9 = d.s((Function2)object);
        object = y0.c();
        b9 = d.u(b9, (CoroutineContext)object);
        object = new TimeUtilKt$countdownByFlow$2((Function1)function, null);
        b9 = d.A(b9, (Function2)object);
        function = new TimeUtilKt$countdownByFlow$3(function0, null);
        return d.v(d.z(b9, (Function3)function), n02);
    }

    public static final int c() {
        Calendar calendar = Calendar.getInstance();
        int n8 = 1;
        int n9 = calendar.get(n8) * 10000;
        int n10 = (calendar.get(2) + n8) * 100;
        int n11 = calendar.get(5);
        return (n9 += n10) + n11;
    }

    public static final int d(long l8) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(l8);
        int n8 = 1;
        int n9 = calendar.get(n8) * 10000;
        int n10 = (calendar.get(2) + n8) * 100;
        n8 = calendar.get(5);
        return (n9 += n10) + n8;
    }

    public static final String e(long l8) {
        SimpleDateFormat simpleDateFormat = c0.d("yyyy/MM/dd HH:mm:ss");
        String string2 = c0.j(l8, simpleDateFormat);
        Intrinsics.g(string2, "millis2String(...)");
        return string2;
    }

    public static final String f(int n8) {
        String string2;
        int n9 = n8 / 3600;
        n8 = n8 % 3600 / 60;
        StringBuilder stringBuilder = new StringBuilder();
        if (n9 > 0) {
            stringBuilder.append(n9);
            String string3 = "h";
            stringBuilder.append(string3);
        }
        if (n8 > 0) {
            stringBuilder.append(n8);
            string2 = "m";
            stringBuilder.append(string2);
        }
        string2 = stringBuilder.toString();
        Intrinsics.g(string2, "toString(...)");
        return string2;
    }

    public static final String g(long l8) {
        Object object;
        int n8 = 1;
        int n9 = 3;
        int n10 = 2;
        long l9 = 1000;
        l8 /= l9;
        l9 = 60;
        long l10 = l8 % l9;
        long l11 = l8 / l9 % l9;
        l9 = 3600;
        l8 /= l9;
        l9 = 0L;
        long l12 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        String string2 = "format(...)";
        if (l12 > 0) {
            Object object2 = StringCompanionObject.a;
            object = l8;
            Object object3 = l11;
            object2 = l10;
            Object[] objectArray = new Object[n9];
            objectArray[0] = object;
            objectArray[n8] = object3;
            objectArray[n10] = object2;
            object = Arrays.copyOf(objectArray, n9);
            object3 = "%02d:%02d:%02d";
            object = String.format((String)object3, object);
            Intrinsics.g(object, string2);
        } else {
            object = StringCompanionObject.a;
            object = l11;
            Object object4 = l10;
            Object[] objectArray = new Object[n10];
            objectArray[0] = object;
            objectArray[n8] = object4;
            object = Arrays.copyOf(objectArray, n10);
            object4 = "%02d:%02d";
            object = String.format((String)object4, object);
            Intrinsics.g(object, string2);
        }
        return object;
    }

    private static final String h(long l8, Integer n8) {
        int n9 = 1;
        long l9 = System.currentTimeMillis() - l8;
        Object object = Utils.a();
        Object object2 = TimeUnit.MINUTES;
        long l10 = 1L;
        long l11 = object2.toMillis(l10);
        long l12 = l9 - l11;
        long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (l13 < 0) {
            l13 = R$string.time_just_now;
            object = ((Context)object).getString((int)l13);
            object2 = "getString(...)";
            Intrinsics.g(object, (String)object2);
        } else {
            object2 = TimeUnit.HOURS;
            l11 = object2.toMillis(l10);
            long l14 = l9 - l11;
            l13 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
            if (l13 < 0) {
                object2 = TimeUnit.MILLISECONDS;
                long l15 = object2.toMinutes(l9);
                l13 = (int)l15;
                object = ((Context)object).getResources();
                int n10 = R$plurals.time_minutes_ago;
                Integer n11 = (int)l13;
                Object[] objectArray = new Object[n9];
                objectArray[0] = n11;
                object = ((Resources)object).getQuantityString(n10, (int)l13, objectArray);
                Intrinsics.e(object);
            } else {
                object2 = TimeUnit.DAYS;
                long l16 = l9 - (l10 = object2.toMillis(l10));
                long l17 = l16 == 0L ? 0 : (l16 < 0L ? -1 : 1);
                if (l17 < 0) {
                    object2 = TimeUnit.MILLISECONDS;
                    long l18 = object2.toHours(l9);
                    l13 = (int)l18;
                    object = ((Context)object).getResources();
                    int n12 = R$plurals.time_hours_ago;
                    Integer n13 = (int)l13;
                    Object[] objectArray = new Object[n9];
                    objectArray[0] = n13;
                    object = ((Resources)object).getQuantityString(n12, (int)l13, objectArray);
                    Intrinsics.e(object);
                } else {
                    l10 = object2.toMillis(7);
                    long l19 = l9 - l10;
                    l17 = l19 == 0L ? 0 : (l19 < 0L ? -1 : 1);
                    if (l17 < 0) {
                        object2 = TimeUnit.MILLISECONDS;
                        long l20 = object2.toDays(l9);
                        l13 = (int)l20;
                        object = ((Context)object).getResources();
                        int n14 = R$plurals.time_days_ago;
                        Integer n15 = (int)l13;
                        Object[] objectArray = new Object[n9];
                        objectArray[0] = n15;
                        object = ((Resources)object).getQuantityString(n14, (int)l13, objectArray);
                        Intrinsics.e(object);
                    } else {
                        l10 = object2.toMillis(30);
                        long l21 = l9 - l10;
                        l13 = l21 == 0L ? 0 : (l21 < 0L ? -1 : 1);
                        if (l13 < 0) {
                            object2 = TimeUnit.MILLISECONDS;
                            long l22 = object2.toDays(l9);
                            int n16 = 7;
                            l9 = n16;
                            l13 = (int)(l22 /= l9);
                            object = ((Context)object).getResources();
                            int n17 = R$plurals.time_weeks_ago;
                            Integer n18 = (int)l13;
                            Object[] objectArray = new Object[n9];
                            objectArray[0] = n18;
                            object = ((Resources)object).getQuantityString(n17, (int)l13, objectArray);
                            Intrinsics.e(object);
                        } else {
                            int n19;
                            object2 = TimeUnit.MILLISECONDS;
                            l9 = object2.toDays(l9);
                            l10 = 30;
                            l13 = (int)(l9 /= l10);
                            if (n8 != null) {
                                n19 = n8;
                                l13 = RangesKt.i((int)l13, n19);
                            }
                            object = ((Context)object).getResources();
                            n19 = R$plurals.time_months_ago;
                            Integer n20 = (int)l13;
                            Object[] objectArray = new Object[n9];
                            objectArray[0] = n20;
                            object = ((Resources)object).getQuantityString(n19, (int)l13, objectArray);
                            Intrinsics.e(object);
                        }
                    }
                }
            }
        }
        return object;
    }

    public static final String i(long l8) {
        int n8 = 1;
        long l9 = System.currentTimeMillis() - l8;
        Object object = Utils.a();
        Object object2 = TimeUnit.MINUTES;
        long l10 = 1L;
        long l11 = object2.toMillis(l10);
        long l12 = l9 - l11;
        long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (l13 < 0) {
            l13 = R$string.time_just_now;
            object = ((Context)object).getString((int)l13);
            object2 = "getString(...)";
            Intrinsics.g(object, (String)object2);
        } else {
            object2 = TimeUnit.HOURS;
            l11 = object2.toMillis(l10);
            long l14 = l9 - l11;
            l13 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
            if (l13 < 0) {
                object2 = TimeUnit.MILLISECONDS;
                l9 = object2.toMinutes(l9);
                l13 = (int)l9;
                object = ((Context)object).getResources();
                int n9 = R$plurals.time_minutes_ago;
                Integer n10 = (int)l13;
                Object[] objectArray = new Object[n8];
                objectArray[0] = n10;
                object = ((Resources)object).getQuantityString(n9, (int)l13, objectArray);
                Intrinsics.e(object);
            } else {
                object2 = TimeUnit.DAYS;
                long l15 = l9 - (l10 = object2.toMillis(l10));
                long l16 = l15 == 0L ? 0 : (l15 < 0L ? -1 : 1);
                if (l16 < 0) {
                    object2 = TimeUnit.MILLISECONDS;
                    l9 = object2.toHours(l9);
                    l13 = (int)l9;
                    object = ((Context)object).getResources();
                    int n11 = R$plurals.time_hours_ago;
                    Integer n12 = (int)l13;
                    Object[] objectArray = new Object[n8];
                    objectArray[0] = n12;
                    object = ((Resources)object).getQuantityString(n11, (int)l13, objectArray);
                    Intrinsics.e(object);
                } else {
                    l10 = object2.toMillis(7);
                    long l17 = l9 - l10;
                    l16 = l17 == 0L ? 0 : (l17 < 0L ? -1 : 1);
                    if (l16 < 0) {
                        object2 = TimeUnit.MILLISECONDS;
                        l9 = object2.toDays(l9);
                        l13 = (int)l9;
                        object = ((Context)object).getResources();
                        int n13 = R$plurals.time_days_ago;
                        Integer n14 = (int)l13;
                        Object[] objectArray = new Object[n8];
                        objectArray[0] = n14;
                        object = ((Resources)object).getQuantityString(n13, (int)l13, objectArray);
                        Intrinsics.e(object);
                    } else {
                        l10 = object2.toMillis(30);
                        long l18 = l9 - l10;
                        l16 = l18 == 0L ? 0 : (l18 < 0L ? -1 : 1);
                        if (l16 < 0) {
                            object2 = TimeUnit.MILLISECONDS;
                            l9 = object2.toDays(l9);
                            l10 = 7;
                            l13 = (int)(l9 /= l10);
                            object = ((Context)object).getResources();
                            int n15 = R$plurals.time_weeks_ago;
                            Integer n16 = (int)l13;
                            Object[] objectArray = new Object[n8];
                            objectArray[0] = n16;
                            object = ((Resources)object).getQuantityString(n15, (int)l13, objectArray);
                            Intrinsics.e(object);
                        } else {
                            l10 = object2.toMillis(365L);
                            long l19 = l9 - l10;
                            l13 = l19 == 0L ? 0 : (l19 < 0L ? -1 : 1);
                            if (l13 < 0) {
                                object2 = TimeUnit.MILLISECONDS;
                                l9 = object2.toDays(l9);
                                l10 = 30;
                                l13 = (int)(l9 /= l10);
                                object = ((Context)object).getResources();
                                int n17 = R$plurals.time_months_ago;
                                Integer n18 = (int)l13;
                                Object[] objectArray = new Object[n8];
                                objectArray[0] = n18;
                                object = ((Resources)object).getQuantityString(n17, (int)l13, objectArray);
                                Intrinsics.e(object);
                            } else {
                                object2 = TimeUnit.MILLISECONDS;
                                l9 = object2.toDays(l9);
                                l10 = 365;
                                l13 = (int)(l9 /= l10);
                                object = ((Context)object).getResources();
                                int n19 = R$plurals.time_years_ago;
                                Integer n20 = (int)l13;
                                Object[] objectArray = new Object[n8];
                                objectArray[0] = n20;
                                object = ((Resources)object).getQuantityString(n19, (int)l13, objectArray);
                                Intrinsics.e(object);
                            }
                        }
                    }
                }
            }
        }
        return object;
    }

    public static final String j(long l8) {
        Integer n8 = 6;
        return TimeUtilKt.h(l8, n8);
    }

    public static final String k(long l8) {
        String string2;
        Cloneable cloneable = Calendar.getInstance();
        int n8 = 1;
        int n9 = cloneable.get(n8);
        Object object = c0.d("yyyy-MM-dd HH:mm:ss");
        object = c0.j(l8, (DateFormat)object);
        Calendar calendar = Calendar.getInstance();
        object = c0.k((String)object);
        calendar.setTime((Date)object);
        n8 = calendar.get(n8);
        if (n9 == n8) {
            cloneable = c0.d("MM-dd");
            string2 = c0.j(l8, (DateFormat)cloneable);
            Intrinsics.e(string2);
        } else {
            cloneable = c0.d("yyyy-MM-dd");
            string2 = c0.j(l8, (DateFormat)cloneable);
            Intrinsics.e(string2);
        }
        return string2;
    }

    public static final String l(String string2) {
        long l8;
        if (string2 != null) {
            l8 = Long.parseLong(string2);
        } else {
            l8 = 0L;
        }
        try {
            string2 = TimeUtilKt.k(l8);
        }
        catch (Exception exception) {
            string2 = "0";
        }
        return string2;
    }

    public static final String m(long l8) {
        SimpleDateFormat simpleDateFormat = c0.d("yyyy-MM-dd");
        String string2 = c0.j(l8, simpleDateFormat);
        Intrinsics.g(string2, "millis2String(...)");
        return string2;
    }

    public static final String n(long l8) {
        SimpleDateFormat simpleDateFormat;
        Object object;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 == false) {
            return "";
        }
        l9 = 3600000L;
        long l12 = l8 - l9;
        l11 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (l11 >= 0) {
            object = "HH:mm:ss";
            simpleDateFormat = new SimpleDateFormat((String)object);
        } else {
            object = "mm:ss";
            simpleDateFormat = new SimpleDateFormat((String)object);
        }
        object = TimeZone.getTimeZone("GMT+0:00");
        simpleDateFormat.setTimeZone((TimeZone)object);
        Object object2 = l8;
        object2 = simpleDateFormat.format(object2);
        Intrinsics.g(object2, "format(...)");
        return object2;
    }

    public static final String o(long l8) {
        String string2;
        CharSequence charSequence;
        long l9;
        long l10;
        long l11;
        StringBuilder stringBuilder = new StringBuilder();
        long l12 = 3600L;
        long l13 = l8 == l12 ? 0 : (l8 < l12 ? -1 : 1);
        String string3 = ":";
        String string4 = "0";
        long l14 = 10;
        if (l13 > 0) {
            l11 = 3600;
            l10 = l8 / l11;
            l8 -= (l11 *= l10);
            l13 = l10 == l14 ? 0 : (l10 < l14 ? -1 : 1);
            if (l13 < 0) {
                stringBuilder.append(string4);
            }
            stringBuilder.append(l10);
            stringBuilder.append(string3);
        }
        if ((l13 = (l9 = l8 - (l11 = (long)60)) == 0L ? 0 : (l9 < 0L ? -1 : 1)) > 0) {
            l10 = 60;
            long l15 = l8 / l10;
            l8 -= (l10 *= l15);
            l13 = l15 == l14 ? 0 : (l15 < l14 ? -1 : 1);
            if (l13 < 0) {
                stringBuilder.append(string4);
            }
            stringBuilder.append(l15);
            stringBuilder.append(string3);
        } else {
            charSequence = "00:";
            stringBuilder.append((String)charSequence);
        }
        l12 = 0L;
        l13 = l8 == l12 ? 0 : (l8 < l12 ? -1 : 1);
        if (l13 <= 0) {
            string2 = "00";
            stringBuilder.append(string2);
        } else {
            l13 = l8 == l11 ? 0 : (l8 < l11 ? -1 : 1);
            if (l13 > 0) {
                string2 = "59";
                stringBuilder.append(string2);
            } else {
                l13 = l8 == l14 ? 0 : (l8 < l14 ? -1 : 1);
                if (l13 < 0) {
                    charSequence = new StringBuilder();
                    ((StringBuilder)charSequence).append(string4);
                    ((StringBuilder)charSequence).append(l8);
                    string2 = ((StringBuilder)charSequence).toString();
                    stringBuilder.append(string2);
                } else {
                    stringBuilder.append(l8);
                }
            }
        }
        string2 = stringBuilder.toString();
        Intrinsics.g(string2, "toString(...)");
        return string2;
    }

    public static final int p(long l8) {
        long l9 = System.currentTimeMillis();
        long l10 = (l8 -= l9) - (l9 = 0L);
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 < 0) {
            return -1;
        }
        return (int)TimeUnit.MILLISECONDS.toDays(l8);
    }

    public static final String q(long l8) {
        Object object;
        int n8 = 1;
        int n9 = 3;
        int n10 = 2;
        Object object2 = TimeUnit.SECONDS;
        long l9 = object2.toHours(l8);
        long l10 = object2.toMinutes(l8);
        long l11 = 60;
        l10 %= l11;
        l8 %= l11;
        l11 = 0L;
        long l12 = l9 == l11 ? 0 : (l9 < l11 ? -1 : 1);
        String string2 = "format(...)";
        if (l12 > 0) {
            object2 = StringCompanionObject.a;
            object2 = Locale.ROOT;
            Long l13 = l9;
            Long l14 = l10;
            object = l8;
            Object object3 = new Object[n9];
            object3[0] = l13;
            object3[n8] = l14;
            object3[n10] = object;
            object = Arrays.copyOf(object3, n9);
            object3 = "%d:%02d:%02d";
            object = String.format((Locale)object2, (String)object3, object);
            Intrinsics.g(object, string2);
        } else {
            Object object4 = StringCompanionObject.a;
            object4 = Locale.ROOT;
            object2 = l10;
            object = Long.valueOf(l8);
            Object object5 = new Object[n10];
            object5[0] = object2;
            object5[n8] = object;
            object = Arrays.copyOf(object5, n10);
            object5 = "%02d:%02d";
            object = String.format((Locale)object4, (String)object5, object);
            Intrinsics.g(object, string2);
        }
        return object;
    }
}

