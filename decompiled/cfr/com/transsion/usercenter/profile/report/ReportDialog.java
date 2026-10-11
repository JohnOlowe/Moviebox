/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.report;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.b0;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.profile.report.ReportDialog$a;
import com.transsion.usercenter.profile.report.ReportDialog$b;
import com.transsion.usercenter.profile.report.ReportDialog$special$$inlined$viewModels$default$1;
import com.transsion.usercenter.profile.report.ReportDialog$special$$inlined$viewModels$default$2;
import com.transsion.usercenter.profile.report.ReportDialog$special$$inlined$viewModels$default$3;
import com.transsion.usercenter.profile.report.ReportViewModel;
import com.transsion.usercenter.profile.report.a;
import com.transsion.usercenter.profile.report.c;
import com.transsion.usercenter.profile.report.d;
import com.transsion.usercenter.profile.report.e;
import com.transsion.usercenter.profile.report.f;
import com.transsion.usercenter.profile.report.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import nh.m;
import uh.b;
import uh.b$a;

public final class ReportDialog
extends BaseDialog {
    public static final ReportDialog$a h;
    private final Lazy c;
    private a d;
    private String e;
    private String f;
    private com.transsion.share.share.a g;

    static {
        ReportDialog$a reportDialog$a;
        h = reportDialog$a = new ReportDialog$a(null);
    }

    public ReportDialog() {
        int n8 = R$layout.layout_report;
        super(n8);
        Object object = new ReportDialog$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(ReportViewModel.class);
        ReportDialog$special$$inlined$viewModels$default$2 reportDialog$special$$inlined$viewModels$default$2 = new ReportDialog$special$$inlined$viewModels$default$2((Function0)object);
        ReportDialog$special$$inlined$viewModels$default$3 reportDialog$special$$inlined$viewModels$default$3 = new ReportDialog$special$$inlined$viewModels$default$3((Function0)object, this);
        this.c = object = FragmentViewModelLazyKt.a(this, kClass, reportDialog$special$$inlined$viewModels$default$2, reportDialog$special$$inlined$viewModels$default$3);
    }

    private final void initLiveData() {
        b0 b02 = this.t0().j();
        u u8 = this.getViewLifecycleOwner();
        d d9 = new d(this);
        ReportDialog$b reportDialog$b = new ReportDialog$b(d9);
        b02.j(u8, reportDialog$b);
    }

    public static /* synthetic */ Unit n0(ReportDialog reportDialog, BaseDto baseDto) {
        return ReportDialog.v0(reportDialog, baseDto);
    }

    public static /* synthetic */ void o0(ReportDialog reportDialog, View view) {
        ReportDialog.y0(reportDialog, view);
    }

    public static /* synthetic */ void p0(ReportDialog reportDialog, View view) {
        ReportDialog.z0(reportDialog, view);
    }

    public static /* synthetic */ void q0(ReportDialog reportDialog, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ReportDialog.x0(reportDialog, baseQuickAdapter, view, n8);
    }

    private final List r0() {
        int n8;
        int n9 = R$string.report_0;
        ArrayList<Object> arrayList = this.getString(n9);
        n9 = R$string.report_1;
        String string2 = this.getString(n9);
        n9 = R$string.report_2;
        String string3 = this.getString(n9);
        n9 = R$string.report_3;
        Object object = this.getString(n9);
        n9 = R$string.report_4;
        String string4 = this.getString(n9);
        n9 = R$string.report_5;
        String string5 = this.getString(n9);
        n9 = R$string.report_6;
        String string6 = this.getString(n9);
        n9 = R$string.report_7;
        String string7 = this.getString(n9);
        n9 = R$string.report_8;
        String string8 = this.getString(n9);
        String[] stringArray = new String[]{arrayList, string2, string3, object, string4, string5, string6, string7, string8};
        arrayList = new ArrayList<Object>();
        string2 = null;
        string3 = null;
        for (int i8 = 0; i8 < (n8 = 9); ++i8) {
            string4 = stringArray[i8];
            string5 = "get(...)";
            Intrinsics.g(string4, string5);
            object = new c(string4, false);
            arrayList.add(object);
        }
        return arrayList;
    }

    private final void s0(Integer object) {
        Object object2 = this.d;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            boolean bl;
            object2 = ((Iterable)object2).iterator();
            int n8 = 0;
            while (bl = object2.hasNext()) {
                int n9;
                Object object3 = object2.next();
                int n10 = n8 + 1;
                if (n8 < 0) {
                    CollectionsKt.u();
                }
                object3 = (c)object3;
                n8 = object != null && n8 == (n9 = ((Integer)object).intValue()) ? 1 : 0;
                ((c)object3).c(n8 != 0);
                n8 = n10;
            }
        }
        if ((object = this.d) != null) {
            ((RecyclerView$Adapter)object).notifyDataSetChanged();
        }
    }

    private final ReportViewModel t0() {
        return (ReportViewModel)this.c.getValue();
    }

    private final String u0() {
        Object object = this.d;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                c c9 = (c)object.next();
                boolean bl2 = c9.b();
                if (!bl2) continue;
                return c9.a();
            }
        }
        return null;
    }

    private static final Unit v0(ReportDialog object, BaseDto object2) {
        object2 = b.a;
        int n8 = R$string.reported;
        ((b$a)object2).d(n8);
        ((DialogFragment)object).dismissAllowingStateLoss();
        object2 = ((ReportDialog)object).g;
        if (object2 != null) {
            object = ((ReportDialog)object).f;
            object2.b((String)object);
        }
        return Unit.a;
    }

    private final void w0(View view) {
        Object object;
        int n8 = R$id.report_list;
        Object object2 = (RecyclerView)view.findViewById(n8);
        if (object2 != null) {
            Object object3 = this.requireContext();
            object = new LinearLayoutManager((Context)object3);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
            object3 = this.r0();
            object = new a((List)object3);
            object3 = new e(this);
            ((BaseQuickAdapter)object).w1((p6.d)object3);
            this.d = object;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
        }
        if ((object2 = (AppCompatImageView)view.findViewById(n8 = R$id.iv_close)) != null) {
            object = new f(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((view = (AppCompatTextView)view.findViewById(n8 = R$id.btn_submit)) != null) {
            object2 = new g(this);
            view.setOnClickListener((View.OnClickListener)object2);
        }
    }

    private static final void x0(ReportDialog reportDialog, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(view, "view");
        object = n8;
        reportDialog.s0((Integer)object);
    }

    private static final void y0(ReportDialog reportDialog, View view) {
        reportDialog.dismiss();
    }

    private static final void z0(ReportDialog object, View object2) {
        Object object3 = m.a;
        boolean bl = ((m)object3).e();
        if (!bl) {
            object = b.a;
            int n8 = com.tn.lib.widget.R$string.no_network_tips;
            ((b$a)object).d(n8);
            return;
        }
        object3 = com.transsion.baseui.util.c.a;
        int n9 = ((View)object2).getId();
        long l8 = 2000L;
        if ((n9 = (int)(((com.transsion.baseui.util.c)object3).a(n9, l8) ? 1 : 0)) == 0) {
            object2 = super.u0();
            if (object2 == null) {
                object = b.a;
                n9 = R$string.tip_blank;
                ((b$a)object).d(n9);
            } else {
                object3 = super.t0();
                String string2 = ((ReportDialog)object).e;
                object = ((ReportDialog)object).f;
                ((ReportViewModel)object3).l(string2, (String)object, (String)object2);
            }
        }
    }

    public final void A0(com.transsion.share.share.a a9) {
        this.g = a9;
    }

    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        this.dismiss();
    }

    public Dialog onCreateDialog(Bundle object) {
        Context context = this.requireContext();
        int n8 = R$style.BottomDialogTheme;
        object = new com.google.android.material.bottomsheet.c(context, n8);
        ((com.google.android.material.bottomsheet.c)object).k().U0(3);
        ((com.google.android.material.bottomsheet.c)object).k().T0(true);
        return object;
    }

    public void onResume() {
        super.onResume();
        Object object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            int n8;
            ((Window)object).getAttributes().gravity = 80;
            WindowManager.LayoutParams layoutParams = ((Window)object).getAttributes();
            layoutParams.height = n8 = -2;
            int n9 = com.google.android.material.R$id.design_bottom_sheet;
            if ((object = ((Window)object).findViewById(n9)) != null) {
                n9 = 17170445;
                ((View)object).setBackgroundResource(n9);
            }
        }
    }

    public void onViewCreated(View view, Bundle object) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, (Bundle)object);
        object = this.getArguments();
        String string2 = null;
        if (object != null) {
            String string3 = "report_type";
            object = ((BaseBundle)object).getString(string3);
        } else {
            object = null;
        }
        this.e = object;
        object = this.getArguments();
        if (object != null) {
            string2 = ((BaseBundle)object).getString("id");
        }
        this.f = string2;
        this.w0(view);
        this.initLiveData();
    }
}

