/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.guide;

import android.app.Dialog;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.l;
import com.transsion.baseui.dialog.BaseDialogFragment;
import com.transsion.mbwidget.HotSubjectWidgetProvider;
import com.transsion.mbwidget.guide.AddWidgetDialog$1;
import com.transsion.mbwidget.guide.AddWidgetDialog$checkMiUI$1;
import com.transsion.mbwidget.guide.AddWidgetDialog$initView$4;
import com.transsion.mbwidget.guide.WidgetCallbackReceiver;
import com.transsion.mbwidget.guide.WidgetGuideActivity;
import com.transsion.mbwidget.guide.b;
import com.transsion.mbwidget.guide.c;
import com.transsion.mbwidget.guide.d;
import com.transsion.mbwidget.guide.e;
import com.transsion.mbwidget.utils.a;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.t1;
import lg.a$a;

public final class AddWidgetDialog
extends BaseDialogFragment {
    private t1 e;
    private Function0 f;

    public AddWidgetDialog() {
        AddWidgetDialog$1 addWidgetDialog$1 = AddWidgetDialog$1.INSTANCE;
        super(addWidgetDialog$1);
    }

    public static /* synthetic */ Unit i0(AddWidgetDialog addWidgetDialog, View view) {
        return AddWidgetDialog.r0(addWidgetDialog, view);
    }

    public static /* synthetic */ Unit j0(AddWidgetDialog addWidgetDialog, View view) {
        return AddWidgetDialog.s0(addWidgetDialog, view);
    }

    public static /* synthetic */ Unit k0(AddWidgetDialog addWidgetDialog, View view) {
        return AddWidgetDialog.q0(addWidgetDialog, view);
    }

    public static final /* synthetic */ t1 l0(AddWidgetDialog addWidgetDialog) {
        return addWidgetDialog.e;
    }

    public static final /* synthetic */ void m0(AddWidgetDialog addWidgetDialog) {
        addWidgetDialog.p0();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void n0() {
        int n8;
        Class<WidgetCallbackReceiver> clazz;
        Object object;
        Object object2;
        Object object3;
        Object object4;
        block6: {
            Throwable throwable2;
            block5: {
                block3: {
                    block4: {
                        try {
                            object4 = Result.Companion;
                            object4 = Utils.a();
                            object4 = AppWidgetManager.getInstance((Context)object4);
                            object3 = Utils.a();
                            object2 = HotSubjectWidgetProvider.class;
                            object = new ComponentName((Context)object3, (Class<?>)object2);
                            boolean bl = com.transsion.mbwidget.b.a((AppWidgetManager)object4);
                            if (!bl) break block3;
                            object2 = Utils.a();
                            clazz = WidgetCallbackReceiver.class;
                            object3 = new Intent((Context)object2, clazz);
                            object2 = Utils.a();
                            clazz = null;
                            n8 = 0xC000000;
                            object3 = PendingIntent.getBroadcast((Context)object2, 0, (Intent)object3, n8);
                            object2 = null;
                            b.a((AppWidgetManager)object4, (ComponentName)object, null, (PendingIntent)object3);
                            object4 = com.transsion.mbwidget.d.a;
                            object4 = ((com.transsion.mbwidget.d)object4).j();
                            if (object4 == null) break block4;
                            object4.a();
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    this.o0();
                }
                object4 = Unit.a;
                object4 = Result.constructor-impl(object4);
                break block6;
            }
            object = Result.Companion;
            object4 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object4 = Result.exceptionOrNull-impl(object4);
        if (object4 != null) {
            object = lg.a.a;
            object4 = ((Throwable)object4).getMessage();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("add-error:");
            ((StringBuilder)object3).append((String)object4);
            object2 = ((StringBuilder)object3).toString();
            n8 = 4;
            object3 = "DeskWidget_";
            clazz = null;
            a$a.f((a$a)object, (String)object3, (String)object2, false, n8, null);
        }
    }

    private final void o0() {
        Object object = com.transsion.mbwidget.d.a;
        boolean bl = ((com.transsion.mbwidget.d)object).n();
        if (!bl) {
            return;
        }
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        AddWidgetDialog$checkMiUI$1 addWidgetDialog$checkMiUI$1 = new AddWidgetDialog$checkMiUI$1(this, null);
        this.e = object = i.d(lifecycleCoroutineScope, null, null, addWidgetDialog$checkMiUI$1, 3, null);
    }

    private final void p0() {
        Context context = this.requireContext();
        Context context2 = this.requireContext();
        Intent intent = new Intent(context2, WidgetGuideActivity.class);
        context.startActivity(intent);
    }

    private static final Unit q0(AddWidgetDialog addWidgetDialog, View view) {
        Intrinsics.h(view, "it");
        addWidgetDialog.dismiss();
        return Unit.a;
    }

    private static final Unit r0(AddWidgetDialog addWidgetDialog, View view) {
        Intrinsics.h(view, "it");
        addWidgetDialog.p0();
        return Unit.a;
    }

    private static final Unit s0(AddWidgetDialog addWidgetDialog, View object) {
        String string2 = "it";
        Intrinsics.h(object, string2);
        object = a.a;
        ((a)object).b();
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 26;
        if (n8 >= n9) {
            addWidgetDialog.n0();
        } else {
            addWidgetDialog.p0();
        }
        return Unit.a;
    }

    public void c0() {
        Object object = l.a;
        boolean bl = ((l)object).q();
        if (bl) {
            this.a0();
            return;
        }
        object = com.transsion.mbwidget.d.a;
        MMKV mMKV = ((com.transsion.mbwidget.d)object).k();
        long l8 = System.currentTimeMillis();
        mMKV.putLong("desk_widget_guide_show_time", l8);
        ((com.transsion.mbwidget.d)object).k().putLong("desk_widget_guide_show_first", 1L);
    }

    protected void d0(Window window) {
        Intrinsics.h(window, "window");
        WindowManager.LayoutParams layoutParams = window.getAttributes();
        layoutParams.height = -2;
        layoutParams.width = -1;
        int n8 = 80;
        window.setGravity(n8);
        Dialog dialog = this.getDialog();
        if (dialog != null) {
            boolean bl = this.Z();
            dialog.setCanceledOnTouchOutside(bl);
        }
        window.setAttributes(layoutParams);
    }

    public void initView() {
        View view = ((tm.b)this.getMViewBinding()).c;
        Intrinsics.g(view, "closeIV");
        Function1 function1 = new c(this);
        int n8 = 1;
        long l8 = 0L;
        jg.c.c(view, l8, function1, n8, null);
        view = ((tm.b)this.getMViewBinding()).d;
        Intrinsics.g(view, "tipsTv");
        function1 = new d(this);
        jg.c.c(view, l8, function1, n8, null);
        view = ((tm.b)this.getMViewBinding()).b;
        Intrinsics.g(view, "addTv");
        function1 = new e(this);
        jg.c.c(view, l8, function1, n8, null);
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        AddWidgetDialog$initView$4 addWidgetDialog$initView$4 = new AddWidgetDialog$initView$4(this, null);
        i.d(lifecycleCoroutineScope, null, null, addWidgetDialog$initView$4, 3, null);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a.a.a();
    }

    public void onDestroyView() {
        super.onDestroyView();
        Object object = com.transsion.mbwidget.d.a.j();
        if (object != null) {
            object.onDismiss();
        }
        if ((object = this.f) != null) {
            object.invoke();
        }
        this.f = null;
    }

    public final void t0(Function0 function0) {
        this.f = function0;
    }
}

