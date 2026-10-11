/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.b0;
import androidx.lifecycle.u;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baselib.locale.LocaleChangedHelper;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.setting.dialog.LocaleLanguageListDialog$a;
import com.transsion.usercenter.setting.dialog.LocaleLanguageListDialog$b;
import com.transsion.usercenter.setting.viewmodel.LocaleLanguageViewModel;
import fw.d0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p6.d;
import ww.a;
import ww.b;
import ww.c;

public final class LocaleLanguageListDialog
extends BaseDialog {
    public static final LocaleLanguageListDialog$a f;
    private d0 c;
    private com.transsion.usercenter.setting.adapter.b d;
    private LocaleLanguageViewModel e;

    static {
        LocaleLanguageListDialog$a localeLanguageListDialog$a;
        f = localeLanguageListDialog$a = new LocaleLanguageListDialog$a(null);
    }

    public LocaleLanguageListDialog() {
        int n8 = R$layout.dialog_locale_language;
        super(n8);
    }

    private final void initAdapter() {
        Object object = new ArrayList();
        Object object2 = new com.transsion.usercenter.setting.adapter.b((List)object);
        object = new c((com.transsion.usercenter.setting.adapter.b)object2, this);
        ((BaseQuickAdapter)object2).w1((d)object);
        this.d = object2;
        object2 = this.c;
        if (object2 != null && (object2 = ((d0)object2).b) != null) {
            Context context = this.requireContext();
            object = new NpaLinearLayoutManager(context);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
            object = this.d;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
        }
    }

    public static /* synthetic */ void n0(LocaleLanguageListDialog localeLanguageListDialog, View view) {
        LocaleLanguageListDialog.u0(localeLanguageListDialog, view);
    }

    public static /* synthetic */ Unit o0(LocaleLanguageListDialog localeLanguageListDialog, List list2) {
        return LocaleLanguageListDialog.s0(localeLanguageListDialog, list2);
    }

    public static /* synthetic */ void p0(com.transsion.usercenter.setting.adapter.b b9, LocaleLanguageListDialog localeLanguageListDialog, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        LocaleLanguageListDialog.q0(b9, localeLanguageListDialog, baseQuickAdapter, view, n8);
    }

    private static final void q0(com.transsion.usercenter.setting.adapter.b object, LocaleLanguageListDialog localeLanguageListDialog, BaseQuickAdapter object2, View object3, int n8) {
        Intrinsics.h(object2, "adapter");
        String string2 = "<unused var>";
        Intrinsics.h(object3, string2);
        object2 = ((BaseQuickAdapter)object2).getItem(n8);
        boolean bl = object2 instanceof vw.a;
        if (bl) {
            object3 = LocaleChangedHelper.a;
            object = ((BaseQuickAdapter)object).getContext();
            object2 = ((vw.a)object2).b();
            ((LocaleChangedHelper)object3).a((Context)object, (String)object2);
        }
        localeLanguageListDialog.dismissAllowingStateLoss();
    }

    private final void r0() {
        Context context = this.getContext();
        boolean bl = context instanceof AppCompatActivity;
        context = bl ? (AppCompatActivity)context : null;
        if (context != null) {
            Object object = new v0((y0)((Object)context));
            object = (LocaleLanguageViewModel)((v0)object).a(LocaleLanguageViewModel.class);
            b0 b02 = ((LocaleLanguageViewModel)object).e();
            a a9 = new a(this);
            LocaleLanguageListDialog$b localeLanguageListDialog$b = new LocaleLanguageListDialog$b(a9);
            b02.j((u)((Object)context), localeLanguageListDialog$b);
            ((LocaleLanguageViewModel)object).d();
            this.e = object;
        }
    }

    private static final Unit s0(LocaleLanguageListDialog object, List collection) {
        object = ((LocaleLanguageListDialog)object).d;
        if (object != null) {
            collection = collection;
            ((BaseQuickAdapter)object).n1(collection);
        }
        return Unit.a;
    }

    private final void t0(View object) {
        this.c = object = d0.a((View)object);
        if (object != null && (object = ((d0)object).c) != null) {
            b b9 = new b(this);
            ((View)object).setOnClickListener(b9);
        }
    }

    private static final void u0(LocaleLanguageListDialog localeLanguageListDialog, View view) {
        localeLanguageListDialog.dismissAllowingStateLoss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BottomDialogTheme;
        this.setStyle(0, n8);
    }

    public Dialog onCreateDialog(Bundle object) {
        object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        int n8 = this.getTheme();
        com.google.android.material.bottomsheet.c c9 = new com.google.android.material.bottomsheet.c((Context)object, n8);
        object = c9.getWindow();
        if (object != null) {
            int n9;
            n8 = R$style.BaseBottomDialogAnimation;
            ((Window)object).setWindowAnimations(n8);
            ((Window)object).setGravity(80);
            n8 = 0x3F000000;
            float f9 = 0.5f;
            ((Window)object).setDimAmount(f9);
            WindowManager.LayoutParams layoutParams = ((Window)object).getAttributes();
            if (layoutParams == null) {
                layoutParams = new WindowManager.LayoutParams();
            }
            layoutParams.width = n9 = y.e();
            ((Window)object).setAttributes(layoutParams);
            n8 = 0;
            f9 = 0.0f;
            layoutParams = null;
            ((Window)object).setBackgroundDrawable(null);
        }
        return c9;
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.t0(view);
        this.initAdapter();
        this.r0();
    }
}

