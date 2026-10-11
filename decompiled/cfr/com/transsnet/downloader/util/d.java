/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.PowerManager;
import androidx.fragment.app.DialogFragment;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.c0;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.utils.ActivityPermissionUtil;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsnet.downloader.dialog.RequestAuthorizationDialog;
import com.transsnet.downloader.util.a;
import com.transsnet.downloader.util.b;
import com.transsnet.downloader.util.c;
import hj.i;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt;
import sm.f;
import sm.f$a;

public final class d {
    public static final d a;
    private static boolean b;

    static {
        d d9;
        a = d9 = new d();
    }

    private d() {
    }

    public static /* synthetic */ Unit a(Function0 function0) {
        return d.n(function0);
    }

    public static /* synthetic */ Unit b(Ref$BooleanRef ref$BooleanRef, Context context, String string2, Function0 function0) {
        return d.g(ref$BooleanRef, context, string2, function0);
    }

    public static /* synthetic */ void c(Ref$BooleanRef ref$BooleanRef, Context context, DialogInterface dialogInterface) {
        d.h(ref$BooleanRef, context, dialogInterface);
    }

    public static /* synthetic */ void f(d d9, Context context, String string2, Function0 function0, int n8, Object object) {
        if ((n8 &= 4) != 0) {
            function0 = null;
        }
        d9.e(context, string2, function0);
    }

    private static final Unit g(Ref$BooleanRef ref$BooleanRef, Context context, String string2, Function0 function0) {
        ref$BooleanRef.element = true;
        a.l(context, string2, function0);
        return Unit.a;
    }

    private static final void h(Ref$BooleanRef object, Context context, DialogInterface dialogInterface) {
        boolean bl = ((Ref$BooleanRef)object).element;
        if (!bl) {
            object = bf.c.a;
            ((bf.c)object).c(context);
        }
    }

    public static /* synthetic */ void m(d d9, Context context, String string2, Function0 function0, int n8, Object object) {
        if ((n8 &= 4) != 0) {
            function0 = null;
        }
        d9.l(context, string2, function0);
    }

    private static final Unit n(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.a;
    }

    public final void d() {
        Object object = com.transsion.baselib.report.launch.b.a;
        MMKV mMKV = ((com.transsion.baselib.report.launch.b)object).b();
        MMKV mMKV2 = ((com.transsion.baselib.report.launch.b)object).b();
        String string2 = "key_showed_times";
        long l8 = mMKV2.getLong(string2, 0L) + 1L;
        mMKV.putLong(string2, l8);
        object = ((com.transsion.baselib.report.launch.b)object).b();
        l8 = System.currentTimeMillis();
        ((MMKV)object).putLong("key_show_last_time", l8);
    }

    public final void e(Context context, String string2, Function0 function0) {
        long l8;
        Context context2 = context;
        Object object = string2;
        Object object2 = function0;
        Intrinsics.h(context, "context");
        Intrinsics.h(string2, "pageFrom");
        Object object3 = com.transsion.baselib.report.launch.b.a;
        Object object4 = ((com.transsion.baselib.report.launch.b)object3).b();
        Object object5 = "key_show_last_time";
        long l9 = 0L;
        long l10 = ((MMKV)object4).getLong((String)object5, l9);
        Object object6 = ((com.transsion.baselib.report.launch.b)object3).b();
        String string3 = "key_showed_times";
        long l11 = ((MMKV)object6).getLong(string3, l9);
        object6 = f.c;
        Object object7 = ((f$a)object6).a();
        String string4 = "key_total_show_times";
        object7 = ((f)object7).c(string4, false);
        long l12 = 3;
        long l13 = object7 != null && (object7 = ((ConfigBean)object7).getValue()) != null && (object7 = StringsKt.x((String)object7)) != null ? (Long)object7 : l12;
        long l14 = l13 == l9 ? 0 : (l13 < l9 ? -1 : 1);
        if (l14 > 0) {
            l12 = l13;
        }
        object6 = ((f$a)object6).a();
        object7 = "sb_battery_interval_day";
        object6 = ((f)object6).c((String)object7, false);
        int n8 = 10;
        int n9 = object6 != null && (object6 = ((ConfigBean)object6).getValue()) != null && (object6 = StringsKt.v((String)object6)) != null ? (Integer)object6 : n8;
        if (n9 > 0) {
            n8 = n9;
        }
        n9 = c0.f(l10) ? 1 : 0;
        int n10 = TimeUtilKt.c();
        int n11 = TimeUtilKt.d(l10);
        if ((n10 -= n11) > n8) {
            object3 = ((com.transsion.baselib.report.launch.b)object3).b();
            ((MMKV)object3).putLong(string3, l9);
        } else {
            l9 = l11;
        }
        if (n9 == 0 && (l8 = l12 == l9 ? 0 : (l12 < l9 ? -1 : 1)) > 0) {
            l8 = (long)this.j(context);
            if (l8 == false) {
                object3 = RequestAuthorizationDialog.g.a();
                object4 = new Ref$BooleanRef();
                object5 = new b((Ref$BooleanRef)object4, context2, (String)object, (Function0)object2);
                ((RequestAuthorizationDialog)object3).t0((Function0)object5);
                object = ((DialogFragment)object3).getDialog();
                if (object != null) {
                    boolean bl = true;
                    ((Dialog)object).setCanceledOnTouchOutside(bl);
                }
                object = new c((Ref$BooleanRef)object4, context2);
                ((BaseDialog)object3).j0((DialogInterface.OnDismissListener)object);
                object = bf.c.a;
                object2 = "authorization_dialog";
                boolean bl = ((bf.c)object).b((BaseDialog)object3, (String)object2);
                if (bl) {
                    ((BaseDialog)object3).k0(context2, (String)object2);
                }
            } else if (object2 != null) {
                function0.invoke();
            }
        } else if (object2 != null) {
            function0.invoke();
        }
    }

    public final void i(String string2) {
        boolean bl;
        String string3 = "pageFrom";
        Intrinsics.h(string2, string3);
        Activity activity = com.blankj.utilcode.util.a.b();
        if (activity != null && !(bl = activity.isFinishing()) && !(bl = activity.isDestroyed())) {
            d d9 = a;
            int n8 = 4;
            d.f(d9, activity, string2, null, n8, null);
        }
    }

    public final boolean j(Context object) {
        Intrinsics.h(object, "context");
        object = ((Context)object).getSystemService("power");
        Intrinsics.f(object, "null cannot be cast to non-null type android.os.PowerManager");
        object = (PowerManager)object;
        HashMap<String, String> hashMap = ((Context)Utils.a()).getPackageName();
        boolean bl = ((PowerManager)object).isIgnoringBatteryOptimizations((String)((Object)hashMap));
        boolean bl2 = b;
        if (!bl2) {
            hashMap = new HashMap<String, String>();
            Object object2 = String.valueOf(bl);
            String string2 = "battery_opt";
            hashMap.put(string2, (String)object2);
            object2 = i.a;
            String string3 = "app_perf";
            ((i)object2).s(string2, string3, hashMap);
            b = bl2 = true;
        }
        return bl;
    }

    public final void k(Context hashMap) {
        Object object = "context";
        Intrinsics.h(hashMap, (String)object);
        object = new Intent();
        String string2 = "android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS";
        ((Intent)object).setAction(string2);
        ((Context)((Object)hashMap)).startActivity((Intent)object);
        hashMap = new HashMap<Object, String>();
        object = "action";
        string2 = "system_battery_page_show";
        hashMap.put(object, string2);
        object = i.a;
        string2 = "download_authorization";
        try {
            ((i)object).D(string2, hashMap);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public final void l(Context hashMap, String object, Function0 object2) {
        String string2 = "context";
        Intrinsics.h(hashMap, string2);
        hashMap = "pageFrom";
        Intrinsics.h(object, (String)((Object)hashMap));
        hashMap = ActivityPermissionUtil.a;
        string2 = "android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS";
        String string3 = "android.settings.APPLICATION_DETAILS_SETTINGS";
        a a9 = new a((Function0)object2);
        int n8 = 11101;
        ((ActivityPermissionUtil)((Object)hashMap)).d(string2, string3, n8, a9);
        hashMap = new HashMap<Object, String>();
        object2 = "action";
        string2 = "system_dialog_show";
        hashMap.put(object2, string2);
        object2 = "page_from";
        hashMap.put(object2, (String)object);
        object = i.a;
        object2 = "download_authorization";
        try {
            ((i)object).D((String)object2, hashMap);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}

