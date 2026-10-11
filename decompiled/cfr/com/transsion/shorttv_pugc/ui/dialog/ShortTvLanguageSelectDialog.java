/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv.R$style;
import com.transsion.shorttv_pugc.base.dialog.BaseViewBindingDialog;
import com.transsion.shorttv_pugc.base.widget.NpaLinearLayoutManager;
import com.transsion.shorttv_pugc.bean.DubsInfo;
import com.transsion.shorttv_pugc.ui.adapter.h;
import com.transsion.shorttv_pugc.ui.dialog.ShortTvLanguageSelectDialog$bindingInflater$1;
import com.transsion.shorttv_pugc.ui.dialog.ShortTvLanguageSelectDialog$special$$inlined$activityViewModels$default$1;
import com.transsion.shorttv_pugc.ui.dialog.ShortTvLanguageSelectDialog$special$$inlined$activityViewModels$default$2;
import com.transsion.shorttv_pugc.ui.dialog.e;
import com.transsion.shorttv_pugc.ui.dialog.f;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import ht.c;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a$a;
import ms.t;
import p6.d;
import xt.a;

public final class ShortTvLanguageSelectDialog
extends BaseViewBindingDialog {
    private final String c;
    private final Lazy d;
    private final Lazy e;
    private h f;
    private Function1 g;

    public ShortTvLanguageSelectDialog() {
        this.c = "ShortTvLanguageSelectDialog";
        Object object = Reflection.b(ShortTvViewModel.class);
        Lambda lambda = new ShortTvLanguageSelectDialog$special$$inlined$activityViewModels$default$1(this);
        Lambda lambda2 = new ShortTvLanguageSelectDialog$special$$inlined$activityViewModels$default$2(this);
        this.d = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
        object = Reflection.b(a.class);
        super(this);
        super(this);
        this.e = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
    }

    private final void initView() {
        Object object;
        Object object2 = (t)this.j0();
        if (object2 != null && (object2 = ((t)object2).b) != null) {
            object = new e(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        object2 = new h();
        object = new f(this);
        ((BaseQuickAdapter)object2).w1((d)object);
        this.f = object2;
        object2 = (t)this.j0();
        if (object2 != null && (object2 = ((t)object2).d) != null) {
            Context context = ((View)object2).getContext();
            object = new NpaLinearLayoutManager(context);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
            object = this.f;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
        }
    }

    public static /* synthetic */ void k0(ShortTvLanguageSelectDialog shortTvLanguageSelectDialog, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTvLanguageSelectDialog.o0(shortTvLanguageSelectDialog, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void l0(ShortTvLanguageSelectDialog shortTvLanguageSelectDialog, View view) {
        ShortTvLanguageSelectDialog.n0(shortTvLanguageSelectDialog, view);
    }

    private final void m0() {
    }

    private static final void n0(ShortTvLanguageSelectDialog shortTvLanguageSelectDialog, View view) {
        shortTvLanguageSelectDialog.dismissAllowingStateLoss();
    }

    private static final void o0(ShortTvLanguageSelectDialog shortTvLanguageSelectDialog, BaseQuickAdapter object, View object2, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(object2, "view");
        Object object3 = ht.c.a;
        int n9 = ((View)object2).getId();
        long l8 = 1000L;
        n9 = ((c)object3).a(n9, l8) ? 1 : 0;
        if (n9 != 0) {
            return;
        }
        n9 = (object = ((BaseQuickAdapter)object).getItem(n8)) instanceof DubsInfo;
        if ((object = n9 != 0 ? (DubsInfo)object : null) == null) {
            a$a.f(lg.a.a, "ShortTvLan", "item\u4e3a\u7a7a\uff1f", false, 4, null);
            shortTvLanguageSelectDialog.dismissAllowingStateLoss();
            return;
        }
        n9 = ((DubsInfo)object).isSelected() ? 1 : 0;
        if (n9 != 0) {
            a$a.f(lg.a.a, "ShortTvLan", "\u5df2\u9009\u4e2d \u76f4\u63a5\u5173\u95ed\u5f39\u7a97", false, 4, null);
            shortTvLanguageSelectDialog.dismissAllowingStateLoss();
            return;
        }
        a$a a$a = lg.a.a;
        object2 = ((DubsInfo)object).getLanName();
        StringBuilder stringBuilder = new StringBuilder();
        object3 = "\u9009\u4e2d :";
        stringBuilder.append((String)object3);
        stringBuilder.append((String)object2);
        String string2 = stringBuilder.toString();
        int n10 = 4;
        String string3 = "ShortTvLan";
        a$a.f(a$a, string3, string2, false, n10, null);
        object2 = shortTvLanguageSelectDialog.g;
        if (object2 != null) {
            object2.invoke(object);
        }
        shortTvLanguageSelectDialog.dismissAllowingStateLoss();
    }

    public Function3 i0() {
        return ShortTvLanguageSelectDialog$bindingInflater$1.INSTANCE;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.ShortTvBottomDialogTheme;
        this.setStyle(0, n8);
    }

    public Dialog onCreateDialog(Bundle object) {
        object = super.onCreateDialog((Bundle)object);
        Intrinsics.g(object, "onCreateDialog(...)");
        Window window = ((Dialog)object).getWindow();
        if (window != null) {
            int n8 = R$style.ShortTvBottomDialogAnimation;
            window.setWindowAnimations(n8);
            window.setGravity(80);
            n8 = 0x3F000000;
            float f9 = 0.5f;
            window.setDimAmount(f9);
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams layoutParams = window.getAttributes();
            if (layoutParams == null) {
                layoutParams = new WindowManager.LayoutParams();
            }
            layoutParams.width = -1;
            window.setBackgroundDrawable(null);
            window.setAttributes(layoutParams);
        }
        return object;
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.initView();
        this.m0();
    }
}

