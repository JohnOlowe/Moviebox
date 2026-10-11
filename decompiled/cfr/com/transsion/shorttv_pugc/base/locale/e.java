/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.locale;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import com.transsion.shorttv_pugc.base.locale.d;
import com.transsion.shorttv_pugc.base.locale.e$a;
import com.transsion.shorttv_pugc.base.locale.e$b;
import ft.a;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class e
implements Application.ActivityLifecycleCallbacks {
    public static final e$a d;
    private final SparseArray a;
    private int b;
    private Integer c;

    static {
        e$a e$a;
        d = e$a = new e$a(null);
    }

    public e() {
        SparseArray sparseArray;
        this.a = sparseArray = new SparseArray(4);
    }

    private final void a(View object) {
        boolean bl = object instanceof a;
        if (bl) {
            object = (a)object;
            object.changeLocal();
        } else {
            bl = object instanceof ViewGroup;
            if (bl) {
                object = ViewGroupKt.getChildren((ViewGroup)object).iterator();
                while (bl = object.hasNext()) {
                    View view = (View)object.next();
                    this.a(view);
                }
            }
        }
    }

    private final void b(Activity activity) {
        int n8;
        Object object = lg.a.a;
        int n9 = this.b;
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("notifyActivityChangedLocale()-> activity = ");
        ((StringBuilder)object2).append(activity);
        ((StringBuilder)object2).append(" , waitChangedCount = ");
        ((StringBuilder)object2).append(n9);
        object2 = ((StringBuilder)object2).toString();
        int n10 = 4;
        String string2 = "LocaleManagerCB";
        int n11 = 0;
        Locale locale = null;
        a$a.f((a$a)object, string2, (String)object2, false, n10, null);
        int n12 = this.b;
        if (n12 <= 0) {
            return;
        }
        n12 = System.identityHashCode(activity);
        object = (e$b)this.a.get(n12);
        n9 = 0;
        string2 = null;
        if (object != null) {
            object2 = ((e$b)object).c();
        } else {
            n8 = 0;
            object2 = null;
        }
        if (object2 == null) {
            return;
        }
        this.b = n8 = this.b + -1;
        object2 = ((e$b)object).b();
        n8 = TextUtils.getLayoutDirectionFromLocale((Locale)object2);
        if (n8 == (n11 = TextUtils.getLayoutDirectionFromLocale(locale = ((e$b)object).c()))) {
            n8 = 1;
        } else {
            n8 = 0;
            object2 = null;
        }
        locale = ((e$b)object).c();
        ((e$b)object).d(locale);
        ((e$b)object).e(null);
        if (n8 == 0) {
            this.d(activity);
        }
    }

    private final void c() {
        Object object = this.c;
        if (object == null) {
            return;
        }
        SparseArray sparseArray = this.a;
        Intrinsics.e(object);
        int n8 = (Integer)object;
        object = (e$b)sparseArray.get(n8);
        if (object == null) {
            return;
        }
        object = ((e$b)object).a();
        this.b((Activity)object);
    }

    private final void d(Activity activity) {
        activity.finish();
        Intent intent = activity.getIntent();
        intent.putExtra("extra_language_activity_restart", true);
        activity.startActivity(intent);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final void e(Locale var1_1) {
        var2_2 = this;
        var3_3 /* !! */  = var1_1;
        var4_4 = Thread.currentThread();
        if (var4_4 == (var5_5 = Looper.getMainLooper().getThread())) {
            var4_4 = this.a;
            var6_6 = var4_4.size();
            var7_7 = 0;
            var5_5 = null;
            if (var6_6 <= 0) {
                this.b = 0;
                return;
            }
            var8_8 = this.b;
            for (var9_9 = 0; var9_9 < var6_6; ++var9_9) {
                var10_10 = (e$b)var2_2.a.valueAt(var9_9);
                var11_11 = lg.a.a;
                var12_12 = new StringBuilder();
                var12_12.append("setLocaleChanged()-> localeState = ");
                var12_12.append(var10_10);
                var13_13 = var12_12.toString();
                var14_14 = 4;
                var15_15 = false;
                var16_16 = null;
                var17_17 = "LocaleManagerCB";
                var18_18 = null;
                var12_12 = var11_11;
                a$a.f(var11_11, (String)var17_17, var13_13, false, var14_14, null);
                if (var10_10 == null) {
                    while (true) {
                        var19_19 = var6_6;
                        break;
                    }
                } else {
                    var20_20 = var10_10.a();
                    var21_21 = var20_20.isFinishing();
                    var22_22 = true;
                    var23_23 = 1.4E-45f;
                    if (!var21_21 && !(var21_21 = var20_20.isDestroyed())) {
                        var15_15 = false;
                        var16_16 = null;
                    } else {
                        var15_15 = var22_22;
                    }
                    var12_12 = new StringBuilder();
                    var12_12.append("setLocaleChanged()-> activityFinished = ");
                    var12_12.append(var15_15);
                    var13_13 = var12_12.toString();
                    var14_14 = 4;
                    var19_19 = 0;
                    var17_17 = "LocaleManagerCB";
                    var18_18 = null;
                    var12_12 = var11_11;
                    var24_24 = var15_15;
                    var15_15 = false;
                    var16_16 = null;
                    a$a.f(var11_11, (String)var17_17, var13_13, false, var14_14, null);
                    if (var24_24) ** continue;
                    var12_12 = var10_10.b();
                    Intrinsics.e(var12_12);
                    var16_16 = var12_12.getLanguage();
                    Intrinsics.e(var1_1);
                    var25_25 = var1_1.getLanguage();
                    var18_18 = var10_10.c();
                    var26_26 = TextUtils.getLayoutDirectionFromLocale((Locale)var12_12);
                    var27_27 = TextUtils.getLayoutDirectionFromLocale(var1_1);
                    if (var26_26 != var27_27) {
                        var22_22 = false;
                        var23_23 = 0.0f;
                    }
                    var17_17 = new StringBuilder();
                    var17_17.append("setLocaleChanged()-> locale = ");
                    var17_17.append(var3_3 /* !! */ );
                    var17_17.append(" , activityLocale = ");
                    var17_17.append(var12_12);
                    var17_17.append(" , expectLocale = ");
                    var17_17.append(var18_18);
                    var17_17.append(" , isSameDirection = ");
                    var17_17.append(var22_22);
                    var13_13 = var17_17.toString();
                    var24_24 = false;
                    var17_17 = "LocaleManagerCB";
                    var12_12 = var11_11;
                    var28_28 = var18_18;
                    var18_18 = null;
                    var5_5 = var25_25;
                    var14_14 = 4;
                    var19_19 = var6_6;
                    var4_4 = var16_16;
                    var15_15 = false;
                    var16_16 = null;
                    a$a.f(var11_11, (String)var17_17, var13_13, false, var14_14, null);
                    var6_6 = (int)Intrinsics.c(var4_4, var25_25);
                    var7_7 = 0;
                    var5_5 = null;
                    if (var6_6 != 0) {
                        var10_10.e(null);
                        if (var28_28 != null) {
                            var8_8 += -1;
                            var14_14 = 4;
                            var15_15 = false;
                            var16_16 = null;
                            var17_17 = "LocaleManagerCB";
                            var13_13 = "setLocaleChanged()-> waitChangedCount--";
                            var18_18 = null;
                            a$a.f(var11_11, (String)var17_17, var13_13, false, var14_14, null);
                        }
                    } else {
                        var10_10.e(var3_3 /* !! */ );
                        if (var28_28 == null) {
                            ++var8_8;
                            var14_14 = 4;
                            var15_15 = false;
                            var16_16 = null;
                            var17_17 = "LocaleManagerCB";
                            var13_13 = "setLocaleChanged()-> waitChangedCount++";
                            var18_18 = null;
                            a$a.f(var11_11, (String)var17_17, var13_13, false, var14_14, null);
                        }
                        if (var22_22) {
                            var4_4 = var20_20.getResources().getConfiguration();
                            Intrinsics.g(var4_4, "getConfiguration(...)");
                            var12_12 = var20_20.getResources();
                            Intrinsics.g(var12_12, "getResources(...)");
                            var17_17 = var12_12.getDisplayMetrics();
                            var13_13 = "getDisplayMetrics(...)";
                            Intrinsics.g(var17_17, var13_13);
                            var10_10.d(var3_3 /* !! */ );
                            var10_10.e(null);
                            var4_4.setLocale(var3_3 /* !! */ );
                            var12_12.updateConfiguration((Configuration)var4_4, (DisplayMetrics)var17_17);
                            var4_4 = var20_20.getWindow().getDecorView();
                            var7_7 = 0x1020002;
                            var4_4 = var4_4.findViewById(var7_7);
                            if (var4_4 != null) {
                                var2_2.a((View)var4_4);
                            }
                        }
                    }
                }
                var6_6 = var19_19;
                var7_7 = 0;
                var5_5 = null;
            }
            var2_2.b = var8_8;
            this.c();
            return;
        }
        var3_3 /* !! */  = new UnsupportedOperationException();
        throw var3_3 /* !! */ ;
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.h(activity, "activity");
        int n8 = System.identityHashCode(activity);
        e$b e$b = new e$b(activity);
        Locale locale = com.transsion.shorttv_pugc.base.locale.d.f.d(activity);
        e$b.d(locale);
        a$a a$a = lg.a.a;
        locale = e$b.b();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onActivityCreated()-> ");
        stringBuilder.append(activity);
        stringBuilder.append(" , curLocale = ");
        stringBuilder.append(locale);
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "LocaleManagerCB", string2, false, 4, null);
        this.a.put(n8, e$b);
    }

    public void onActivityDestroyed(Activity activity) {
        Intrinsics.h(activity, "activity");
        int n8 = System.identityHashCode(activity);
        e$b e$b = (e$b)this.a.get(n8);
        Locale locale = e$b != null ? e$b.c() : null;
        if (locale != null) {
            int n9;
            e$b.e(null);
            this.b = n9 = this.b + -1;
        }
        this.a.remove(n8);
    }

    public void onActivityPaused(Activity activity) {
        int n8;
        Intrinsics.h(activity, "activity");
        int n9 = System.identityHashCode(activity);
        Integer n10 = this.c;
        if (n10 != null && n10 != null && n9 == (n8 = n10.intValue())) {
            n9 = 0;
            activity = null;
            this.c = null;
        }
    }

    public void onActivityResumed(Activity activity) {
        Intrinsics.h(activity, "activity");
        a$a a$a = lg.a.a;
        Comparable<StringBuilder> comparable = new StringBuilder();
        comparable.append("onActivityResumed()-> ");
        comparable.append(activity);
        String string2 = comparable.toString();
        a$a.f(a$a, "LocaleManagerCB", string2, false, 4, null);
        comparable = System.identityHashCode(activity);
        this.c = comparable;
        this.b(activity);
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Intrinsics.h(activity, "activity");
        Intrinsics.h(bundle, "outState");
    }

    public void onActivityStarted(Activity activity) {
        Intrinsics.h(activity, "activity");
    }

    public void onActivityStopped(Activity activity) {
        Intrinsics.h(activity, "activity");
    }
}

