/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget;

import ak.a0;
import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.WorkManager;
import androidx.work.WorkManager$a;
import androidx.work.b0;
import androidx.work.b0$a;
import androidx.work.i0$a;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.dialog.BaseDialogFragment;
import com.transsion.gslb.GslbSdk;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.mbwidget.HotSubjectWidgetProvider;
import com.transsion.mbwidget.b;
import com.transsion.mbwidget.c;
import com.transsion.mbwidget.data.SportWidgetPeriodicWorker;
import com.transsion.mbwidget.data.WidgetRefreshWorker;
import com.transsion.mbwidget.guide.AddWidgetDialog;
import com.transsion.mbwidget.guide.a;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a$a;
import lj.m0;
import sm.f;

public final class d
extends lj.a {
    public static final d a;
    private static final Lazy b;
    private static a c;
    private static final long d;

    static {
        long l8;
        Object object = new d();
        a = object;
        Object object2 = new c();
        b = LazyKt.b((Function0)object2);
        d = l8 = 604800000L;
        object2 = p.a;
        Object object3 = Utils.a();
        ((p$a)object2).a((Context)object3).e((m0)object);
        object2 = Utils.a();
        object3 = a0.a;
        Intrinsics.e(object2);
        boolean bl = ((a0)object3).a((Context)object2);
        if (bl) {
            ((d)object).q();
        } else {
            object = lg.a.a;
            object2 = "Skip widget workers because storage or WorkManager is unavailable";
            object3 = null;
            String string2 = "DeskWidget_";
            ((a$a)object).x(string2, (String)object2, false);
        }
    }

    private d() {
    }

    public static /* synthetic */ MMKV h() {
        return com.transsion.mbwidget.d.p();
    }

    private final boolean l() {
        Object object = f.c.a();
        String string2 = "widget_guide_enable";
        boolean bl = true;
        if ((object = ((f)object).c(string2, bl)) != null && (object = ((ConfigBean)object).getValue()) != null && (object = StringsKt.m1((String)object)) != null) {
            bl = (Boolean)object;
        }
        return bl;
    }

    private static final MMKV p() {
        MMKV mMKV = MMKV.I("desk_widget");
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        return mMKV;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void q() {
        Object object;
        int n8;
        Object object2;
        Object object3;
        Object object4;
        block6: {
            Throwable throwable2;
            block5: {
                block4: {
                    block3: {
                        object4 = TimeUnit.MINUTES;
                        long l8 = 30;
                        object3 = new b0$a(WidgetRefreshWorker.class, l8, (TimeUnit)((Object)object4));
                        object2 = "desk_widget";
                        object3 = (b0)((b0$a)((i0$a)object3).a((String)object2)).b();
                        try {
                            object2 = Result.Companion;
                            n8 = Build.VERSION.SDK_INT;
                            int n9 = 24;
                            if (n8 < n9) break block3;
                            object2 = GslbSdk.context;
                            object2 = androidx.profileinstaller.b.a((Context)object2);
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    object2 = GslbSdk.context;
                }
                object = WorkManager.a;
                Intrinsics.e(object2);
                Object object5 = ((WorkManager$a)object).a((Context)object2);
                String string2 = "unique_desk_widget";
                ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy = ExistingPeriodicWorkPolicy.KEEP;
                ((WorkManager)object5).e(string2, existingPeriodicWorkPolicy, (b0)object3);
                object5 = SportWidgetPeriodicWorker.class;
                long l9 = 60;
                object3 = new b0$a((Class)object5, l9, (TimeUnit)((Object)object4));
                object4 = "sport_widget_periodic";
                object4 = ((i0$a)object3).a((String)object4);
                object4 = (b0$a)object4;
                object4 = ((i0$a)object4).b();
                object4 = (b0)object4;
                object3 = ((WorkManager$a)object).a((Context)object2);
                object2 = "unique_sport_widget_periodic";
                object4 = ((WorkManager)object3).e((String)object2, existingPeriodicWorkPolicy, (b0)object4);
                object4 = Result.constructor-impl(object4);
                break block6;
            }
            object3 = Result.Companion;
            object4 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object4 = Result.exceptionOrNull-impl(object4);
        if (object4 != null) {
            a0.a.g((Throwable)object4);
            object3 = lg.a.a;
            object4 = ((Throwable)object4).getMessage();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("Failed to schedule widget workers: ");
            ((StringBuilder)object2).append((String)object4);
            object4 = ((StringBuilder)object2).toString();
            n8 = 0;
            object2 = null;
            object = "DeskWidget_";
            ((a$a)object3).x((String)object, (String)object4, false);
        }
    }

    public static /* synthetic */ boolean t(d d9, Function0 function0, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            function0 = null;
        }
        return d9.s(function0);
    }

    public void e(DownloadBean object, String string2) {
        int n8;
        Intrinsics.h(object, "bean");
        object = com.blankj.utilcode.util.a.b();
        if (object != null) {
            object = ((Activity)object).getLocalClassName();
        } else {
            n8 = 0;
            object = null;
        }
        String string3 = "com.transsion.subroom.activity.MainActivity";
        n8 = Intrinsics.c(object, string3);
        if (n8 != 0) {
            n8 = 1;
            com.transsion.mbwidget.d.t(this, null, n8, null);
        }
    }

    public final boolean i(Function0 function0) {
        MMKV mMKV = this.k();
        String string2 = "desk_widget_guide_show_first";
        long l8 = 0L;
        long l9 = mMKV.getLong(string2, l8);
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "firstStartShow :";
        stringBuilder.append(string3);
        stringBuilder.append(l9);
        long l10 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
        if (l10 != false) {
            int n8;
            mMKV = com.transsion.baselib.report.launch.b.a.b();
            l10 = mMKV.getInt(string2 = "k_open_day_count", 0);
            if (l10 >= (n8 = 3)) {
                return this.s(function0);
            }
            return false;
        }
        return this.s(function0);
    }

    public final a j() {
        return c;
    }

    public final MMKV k() {
        return (MMKV)b.getValue();
    }

    public final boolean m() {
        Object object = AppWidgetManager.getInstance(GslbSdk.context);
        Context context = GslbSdk.context;
        Class<HotSubjectWidgetProvider> clazz = HotSubjectWidgetProvider.class;
        ComponentName componentName = new ComponentName(context, clazz);
        object = ((AppWidgetManager)object).getAppWidgetIds(componentName);
        int n8 = 0;
        componentName = null;
        if (object != null) {
            int n9 = ((Object)object).length;
            int n10 = 1;
            if (n9 == 0) {
                n9 = n10;
            } else {
                n9 = 0;
                object = null;
            }
            if (n9 == 0) {
                n8 = n10;
            }
        }
        return n8 != 0;
    }

    public final boolean n() {
        String string2 = Build.MANUFACTURER;
        Intrinsics.g(string2, "MANUFACTURER");
        Locale locale = Locale.ROOT;
        string2 = string2.toLowerCase(locale);
        Intrinsics.g(string2, "toLowerCase(...)");
        return StringsKt.H(string2, "xiaomi", true);
    }

    public final boolean o() {
        boolean bl;
        Object object = Utils.a();
        String string2 = "appwidget";
        int n8 = (object = ((Context)object).getSystemService(string2)) instanceof AppWidgetManager;
        if (n8 != 0) {
            object = (AppWidgetManager)object;
        } else {
            bl = false;
            object = null;
        }
        if (object == null) {
            return false;
        }
        n8 = Build.VERSION.SDK_INT;
        int n9 = 26;
        bl = n8 >= n9 ? com.transsion.mbwidget.b.a((AppWidgetManager)object) : true;
        return bl;
    }

    public final void r(a a9) {
        c = a9;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean s(Function0 object) {
        Throwable throwable2;
        Object object2;
        int n8;
        block6: {
            String string2;
            long l8;
            Object object3;
            n8 = 0;
            try {
                object2 = Result.Companion;
                object2 = this.k();
                object3 = "desk_widget_guide_show_time";
                l8 = 0L;
                long l9 = ((MMKV)object2).getLong((String)object3, l8);
                l8 = System.currentTimeMillis() - l9;
            }
            catch (Throwable throwable2) {
                break block6;
            }
            int n9 = this.m();
            boolean bl = this.o();
            boolean bl2 = this.l();
            long l10 = d;
            long l11 = l8 == l10 ? 0 : (l8 < l10 ? -1 : 1);
            int n10 = 1;
            if (l11 > 0) {
                l11 = n10;
            } else {
                l11 = 0;
                string2 = null;
            }
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "showAddDialog sup:";
            stringBuilder.append(string3);
            stringBuilder.append(bl);
            string3 = "\uff0c show:";
            stringBuilder.append(string3);
            stringBuilder.append(n9 != 0);
            string3 = ", over:";
            stringBuilder.append(string3);
            stringBuilder.append((boolean)l11);
            string2 = "\uff0cguideEnable:";
            stringBuilder.append(string2);
            stringBuilder.append(bl2);
            string2 = " ";
            stringBuilder.append(string2);
            if (bl2 && bl && n9 == 0 && (n9 = l8 == l10 ? 0 : (l8 < l10 ? -1 : 1)) > 0 && !(bl = ((Activity)(object2 = com.blankj.utilcode.util.a.b())).isFinishing()) && !(bl = ((Activity)object2).isDestroyed())) {
                object3 = new AddWidgetDialog();
                ((AddWidgetDialog)object3).t0((Function0)object);
                object = "AddWidgetDialog";
                ((BaseDialogFragment)object3).g0((Context)object2, (String)object);
                n8 = n10;
            }
            object = Unit.a;
            Result.constructor-impl(object);
            return n8 != 0;
        }
        object2 = Result.Companion;
        Object object4 = ResultKt.a(throwable2);
        Result.constructor-impl(object4);
        return n8 != 0;
    }
}

