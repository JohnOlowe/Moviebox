package com.transsion.mbwidget.guide;

import android.app.Dialog;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.report.l;
import com.transsion.baseui.dialog.BaseDialogFragment;
import com.transsion.baseui.widget.text.GradientTextView;
import com.transsion.mbwidget.HotSubjectWidgetProvider;
import com.transsion.mbwidget.d;
import jg.c;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;
import tm.b;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0004R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R*\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00188\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/transsion/mbwidget/guide/AddWidgetDialog;", "Lcom/transsion/baseui/dialog/BaseDialogFragment;", "Ltm/b;", "<init>", "()V", "", "p0", "n0", "o0", "initView", "onDestroyView", "Landroid/view/Window;", "window", "d0", "(Landroid/view/Window;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "c0", "Lkotlinx/coroutines/t1;", "e", "Lkotlinx/coroutines/t1;", "addWidgetJob", "Lkotlin/Function0;", "f", "Lkotlin/jvm/functions/Function0;", "getOnDismissListener", "()Lkotlin/jvm/functions/Function0;", "t0", "(Lkotlin/jvm/functions/Function0;)V", "onDismissListener", "DeskWidget_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class AddWidgetDialog extends BaseDialogFragment<b> {
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public t1 f55232e;

    /* renamed from: f  reason: collision with root package name */
    private Function0 f55233f;

    public AddWidgetDialog() {
        super(AnonymousClass1.INSTANCE);
    }

    private final void n0() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            AppWidgetManager instance = AppWidgetManager.getInstance(Utils.a());
            ComponentName componentName = new ComponentName(Utils.a(), HotSubjectWidgetProvider.class);
            if (instance.isRequestPinAppWidgetSupported()) {
                boolean unused = instance.requestPinAppWidget(componentName, (Bundle) null, PendingIntent.getBroadcast(Utils.a(), 0, new Intent(Utils.a(), WidgetCallbackReceiver.class), 201326592));
                a j11 = d.f55196a.j();
                if (j11 != null) {
                    j11.a();
                }
                o0();
            }
            obj = Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r02 = Result.m4exceptionOrNullimpl(obj);
        if (r02 != null) {
            a.C0299a aVar = a.f27369a;
            String message = r02.getMessage();
            a.C0299a.f(aVar, "DeskWidget_", "add-error:" + message, false, 4, (Object) null);
        }
    }

    private final void o0() {
        if (d.f55196a.n()) {
            this.f55232e = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new AddWidgetDialog$checkMiUI$1(this, (Continuation<? super AddWidgetDialog$checkMiUI$1>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void p0() {
        requireContext().startActivity(new Intent(requireContext(), WidgetGuideActivity.class));
    }

    /* access modifiers changed from: private */
    public static final Unit q0(AddWidgetDialog addWidgetDialog, View view) {
        Intrinsics.h(view, "it");
        addWidgetDialog.dismiss();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit r0(AddWidgetDialog addWidgetDialog, View view) {
        Intrinsics.h(view, "it");
        addWidgetDialog.p0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit s0(AddWidgetDialog addWidgetDialog, View view) {
        Intrinsics.h(view, "it");
        com.transsion.mbwidget.utils.a.f55240a.b();
        if (Build.VERSION.SDK_INT >= 26) {
            addWidgetDialog.n0();
        } else {
            addWidgetDialog.p0();
        }
        return Unit.f74408a;
    }

    public void c0() {
        if (l.f1671a.q()) {
            a0();
            return;
        }
        d dVar = d.f55196a;
        dVar.k().putLong("desk_widget_guide_show_time", System.currentTimeMillis());
        dVar.k().putLong("desk_widget_guide_show_first", 1);
    }

    /* access modifiers changed from: protected */
    public void d0(Window window) {
        Intrinsics.h(window, "window");
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -2;
        attributes.width = -1;
        window.setGravity(80);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(Z());
        }
        window.setAttributes(attributes);
    }

    public void initView() {
        ImageView imageView = ((b) getMViewBinding()).f63687c;
        Intrinsics.g(imageView, "closeIV");
        c.c(imageView, 0, new c(this), 1, (Object) null);
        GradientTextView gradientTextView = ((b) getMViewBinding()).f63688d;
        Intrinsics.g(gradientTextView, "tipsTv");
        c.c(gradientTextView, 0, new d(this), 1, (Object) null);
        TextView textView = ((b) getMViewBinding()).f63686b;
        Intrinsics.g(textView, "addTv");
        c.c(textView, 0, new e(this), 1, (Object) null);
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new AddWidgetDialog$initView$4(this, (Continuation<? super AddWidgetDialog$initView$4>) null), 3, (Object) null);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.transsion.mbwidget.utils.a.f55240a.a();
    }

    public void onDestroyView() {
        super.onDestroyView();
        a j11 = d.f55196a.j();
        if (j11 != null) {
            j11.onDismiss();
        }
        Function0 function0 = this.f55233f;
        if (function0 != null) {
            function0.invoke();
        }
        this.f55233f = null;
    }

    public final void t0(Function0 function0) {
        this.f55233f = function0;
    }
}
