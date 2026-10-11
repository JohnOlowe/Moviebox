/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baselib.helper.a;
import com.transsion.baseui.dialog.BaseViewBindingDialog;
import com.transsion.home.bean.GradeItem;
import com.transsion.home.fragment.dialog.GradeSelectDialog$a;
import com.transsion.home.fragment.dialog.GradeSelectDialog$b;
import com.transsion.home.fragment.dialog.GradeSelectDialog$bindingInflater$1;
import com.transsion.home.fragment.dialog.d;
import com.transsion.home.fragment.dialog.e;
import com.transsion.home.fragment.dialog.f;
import com.transsion.home.fragment.dialog.g;
import com.transsnet.downloader.R$style;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

public final class GradeSelectDialog
extends BaseViewBindingDialog {
    public static final GradeSelectDialog$a j;
    public static final int k;
    private Function1 d;
    private String e = "UN_GRADE";
    private GradeSelectDialog$b f;
    private String g = "grade_select";
    private List h;
    private String i;

    static {
        GradeSelectDialog$a gradeSelectDialog$a;
        j = gradeSelectDialog$a = new GradeSelectDialog$a(null);
        k = 8;
    }

    private final void A0() {
        boolean bl;
        Object object = this.e;
        Object object2 = new f(this);
        g g9 = new g(this);
        Object object3 = new GradeSelectDialog$b(this, (String)object, (Function1)object2, g9);
        this.f = object3;
        object3 = (gl.g)this.o0();
        if (object3 != null && (object3 = ((gl.g)object3).e) != null) {
            object2 = this.requireContext();
            object = new LinearLayoutManager((Context)object2);
            ((RecyclerView)object3).setLayoutManager((RecyclerView$m)object);
            object = this.f;
            ((RecyclerView)object3).setAdapter((RecyclerView$Adapter)object);
        }
        if ((object3 = (Collection)this.h) != null && !(bl = object3.isEmpty())) {
            object3 = this.f;
            if (object3 != null) {
                object = this.h;
                ((BaseQuickAdapter)object3).n1((Collection)object);
            }
        } else {
            object3 = this.f;
            if (object3 != null) {
                object = new ArrayList();
                ((BaseQuickAdapter)object3).n1((Collection)object);
            }
        }
    }

    private static final Unit B0(GradeSelectDialog gradeSelectDialog, GradeItem gradeItem) {
        Function1 function1 = gradeSelectDialog.d;
        if (function1 != null) {
            function1.invoke(gradeItem);
        }
        gradeSelectDialog.dismissAllowingStateLoss();
        return Unit.a;
    }

    private static final Unit C0(GradeSelectDialog gradeSelectDialog) {
        gradeSelectDialog.dismissAllowingStateLoss();
        return Unit.a;
    }

    public static /* synthetic */ void p0(GradeSelectDialog gradeSelectDialog, View view) {
        GradeSelectDialog.v0(gradeSelectDialog, view);
    }

    public static /* synthetic */ Unit q0(GradeSelectDialog gradeSelectDialog, GradeItem gradeItem) {
        return GradeSelectDialog.B0(gradeSelectDialog, gradeItem);
    }

    public static /* synthetic */ void r0(GradeSelectDialog gradeSelectDialog, View view) {
        GradeSelectDialog.u0(gradeSelectDialog, view);
    }

    public static /* synthetic */ Unit s0(GradeSelectDialog gradeSelectDialog) {
        return GradeSelectDialog.C0(gradeSelectDialog);
    }

    public static final /* synthetic */ void t0(GradeSelectDialog gradeSelectDialog, String string2) {
        gradeSelectDialog.w0(string2);
    }

    private static final void u0(GradeSelectDialog gradeSelectDialog, View view) {
        gradeSelectDialog.dismissAllowingStateLoss();
        gradeSelectDialog.w0("close");
    }

    private static final void v0(GradeSelectDialog gradeSelectDialog, View view) {
        gradeSelectDialog.dismissAllowingStateLoss();
    }

    private final void w0(String string2) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string3 = this.g;
        hashMap.put("dialog_name", string3);
        Object object = "module_name";
        hashMap.put((String)object, string2);
        string2 = this.i;
        if (string2 != null) {
            object = a.a;
            ((a)object).b(string2, hashMap);
        }
    }

    public Function3 n0() {
        return GradeSelectDialog$bindingInflater$1.INSTANCE;
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        int n8 = R$style.DownloadBottomDialogTheme;
        this.setStyle(0, n8);
        object = this.i;
        if (object != null) {
            a a9 = a.a;
            String string2 = this.g;
            a9.c((String)object, string2);
        }
    }

    public Dialog onCreateDialog(Bundle object) {
        object = super.onCreateDialog((Bundle)object);
        Intrinsics.g(object, "onCreateDialog(...)");
        Window window = ((Dialog)object).getWindow();
        if (window != null) {
            int n8 = com.transsion.baseui.R$style.BaseBottomDialogAnimation;
            window.setWindowAnimations(n8);
            window.setGravity(80);
            n8 = 0x3F000000;
            float f9 = 0.5f;
            window.setDimAmount(f9);
            Object object2 = window.getDecorView();
            int n9 = 0;
            ((View)object2).setPadding(0, 0, 0, 0);
            object2 = window.getAttributes();
            if (object2 == null) {
                object2 = new WindowManager.LayoutParams();
            }
            ((WindowManager.LayoutParams)object2).width = n9 = -1;
            ((WindowManager.LayoutParams)object2).height = n9;
            n9 = 0;
            window.setBackgroundDrawable(null);
            window.setAttributes((WindowManager.LayoutParams)object2);
        }
        return object;
    }

    public void onDestroyView() {
        super.onDestroyView();
        Object object = (gl.g)this.o0();
        if (object != null && (object = ((gl.g)object).e) != null) {
            ((RecyclerView)object).setAdapter(null);
        }
        this.f = null;
    }

    public void onViewCreated(View object, Bundle object2) {
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.onViewCreated((View)object, (Bundle)object2);
        object = (gl.g)this.o0();
        if (object != null && (object = ((gl.g)object).d) != null) {
            object2 = new d(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = (gl.g)this.o0()) != null && (object = ((gl.g)object).b()) != null) {
            object2 = new e(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        this.A0();
    }

    public final void x0(List list2, String string2) {
        Intrinsics.h(list2, "gradeList");
        Intrinsics.h(string2, "pageName");
        this.h = list2;
        this.i = string2;
    }

    public final void y0(Function1 function1) {
        this.d = function1;
    }

    public final void z0(String string2) {
        Intrinsics.h(string2, "id");
        this.e = string2;
    }
}

