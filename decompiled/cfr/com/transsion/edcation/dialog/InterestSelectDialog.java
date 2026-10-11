/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.dialog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.transsion.baseui.dialog.BaseDialogFragment;
import com.transsion.edcation.CourseManager;
import com.transsion.edcation.R$id;
import com.transsion.edcation.R$layout;
import com.transsion.edcation.R$string;
import com.transsion.edcation.bean.InterestBean;
import com.transsion.edcation.c$a;
import com.transsion.edcation.dialog.InterestSelectDialog$1;
import com.transsion.edcation.dialog.InterestSelectDialog$a;
import com.transsion.edcation.dialog.InterestSelectDialog$getInterestList$2;
import com.transsion.edcation.dialog.InterestSelectDialog$initView$1$1$1;
import com.transsion.edcation.dialog.b;
import com.transsion.edcation.dialog.c;
import com.transsion.edcation.dialog.d;
import com.transsion.edcation.dialog.e;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lz.h;
import vk.a;

public final class InterestSelectDialog
extends BaseDialogFragment {
    private final Lazy e;
    private final List f;
    private final String g;

    public InterestSelectDialog() {
        ArrayList arrayList = InterestSelectDialog$1.INSTANCE;
        super((Function3)((Object)arrayList));
        super();
        arrayList = LazyKt.b((Function0)((Object)arrayList));
        this.e = arrayList;
        this.f = arrayList = new ArrayList();
        this.g = "InterestSelectDialog";
    }

    private static final com.transsion.edcation.c A0() {
        return (com.transsion.edcation.c)zg.c.e.a().h(com.transsion.edcation.c.class);
    }

    public static /* synthetic */ Unit i0(InterestSelectDialog interestSelectDialog) {
        return InterestSelectDialog.y0(interestSelectDialog);
    }

    public static /* synthetic */ void j0(InterestSelectDialog interestSelectDialog, View view) {
        InterestSelectDialog.z0(interestSelectDialog, view);
    }

    public static /* synthetic */ void k0(InterestSelectDialog interestSelectDialog, View view) {
        InterestSelectDialog.x0(interestSelectDialog, view);
    }

    public static /* synthetic */ com.transsion.edcation.c l0() {
        return InterestSelectDialog.A0();
    }

    public static /* synthetic */ void m0(View view, InterestSelectDialog interestSelectDialog, InterestBean interestBean, View view2) {
        InterestSelectDialog.t0(view, interestSelectDialog, interestBean, view2);
    }

    public static final /* synthetic */ void n0(InterestSelectDialog interestSelectDialog, List list2) {
        interestSelectDialog.s0(list2);
    }

    public static final /* synthetic */ com.transsion.edcation.c o0(InterestSelectDialog interestSelectDialog) {
        return interestSelectDialog.w0();
    }

    public static final /* synthetic */ a p0(InterestSelectDialog interestSelectDialog) {
        return (a)interestSelectDialog.getMViewBinding();
    }

    public static final /* synthetic */ List q0(InterestSelectDialog interestSelectDialog) {
        return interestSelectDialog.f;
    }

    public static final /* synthetic */ String r0(InterestSelectDialog interestSelectDialog) {
        return interestSelectDialog.g;
    }

    private final void s0(List object) {
        boolean bl;
        Context context = this.getContext();
        if (context == null) {
            this.a0();
            return;
        }
        Object object2 = ((a)this.getMViewBinding()).b;
        ((ViewGroup)object2).removeAllViews();
        object = ((Iterable)object).iterator();
        while (bl = object.hasNext()) {
            object2 = (InterestBean)object.next();
            View view = this.u0(context);
            int n8 = R$id.tvContent;
            Object object3 = (TextView)view.findViewById(n8);
            String string2 = ((InterestBean)object2).getName();
            ((TextView)object3).setText(string2);
            float f9 = 40.0f;
            n8 = a0.a(f9);
            view.setMinimumHeight(n8);
            object3 = new e(view, this, (InterestBean)object2);
            view.setOnClickListener((View.OnClickListener)object3);
            object2 = ((a)this.getMViewBinding()).b;
            ((ViewGroup)object2).addView(view);
        }
        CourseManager.a.t(false);
        com.transsion.baselib.report.launch.b.a.b().putBoolean("edu_interest_dialog", false);
    }

    private static final void t0(View object, InterestSelectDialog object2, InterestBean interestBean, View view) {
        boolean bl = ((View)object).isSelected() ^ true;
        ((View)object).setSelected(bl);
        boolean bl2 = ((View)object).isSelected();
        if (bl2) {
            object = ((InterestSelectDialog)object2).f;
            object2 = interestBean.getId();
            object.add(object2);
        } else {
            object = ((InterestSelectDialog)object2).f;
            object2 = interestBean.getId();
            object.remove(object2);
        }
    }

    private final void v0() {
        j j8 = c$a.a(this.w0(), null, 1, null);
        Object object = qz.a.c();
        j8 = j8.v((Scheduler)object);
        object = InterestSelectDialog$a.a;
        j8 = j8.x((h)object);
        object = sg.d.a.c();
        j8 = j8.f((n)object);
        object = new InterestSelectDialog$getInterestList$2(this);
        j8.subscribe((o)object);
    }

    private final com.transsion.edcation.c w0() {
        return (com.transsion.edcation.c)this.e.getValue();
    }

    private static final void x0(InterestSelectDialog interestSelectDialog, View object) {
        object = new d(interestSelectDialog);
        com.transsion.baseui.util.d.b(0L, (Function0)object, 1, null);
    }

    private static final Unit y0(InterestSelectDialog object) {
        Object object2 = ((InterestSelectDialog)object).f;
        boolean bl = object2.isEmpty();
        if (bl) {
            boolean bl2;
            bl = ((Fragment)object).isAdded();
            if (bl && !(bl = ((Fragment)object).isDetached()) && !(bl2 = ((Fragment)object).isRemoving())) {
                object = com.tn.lib.widget.toast.core.h.a;
                object2 = Utils.a();
                int n8 = R$string.course_interest_select_tips;
                object2 = ((Context)object2).getString(n8);
                ((com.tn.lib.widget.toast.core.h)object).l((CharSequence)object2);
                return Unit.a;
            }
            return Unit.a;
        }
        object2 = v.a((u)object);
        i0 i02 = y0.b();
        InterestSelectDialog$initView$1$1$1 interestSelectDialog$initView$1$1$1 = new InterestSelectDialog$initView$1$1$1((InterestSelectDialog)object, null);
        i.d((n0)object2, i02, null, interestSelectDialog$initView$1$1$1, 2, null);
        return Unit.a;
    }

    private static final void z0(InterestSelectDialog interestSelectDialog, View view) {
        interestSelectDialog.dismiss();
    }

    protected boolean Z() {
        return false;
    }

    public void c0() {
    }

    protected void d0(Window window) {
        Intrinsics.h(window, "window");
        super.d0(window);
        WindowManager.LayoutParams layoutParams = window.getAttributes();
        layoutParams.height = -2;
        int n8 = y.e();
        int n9 = dk.a.b(40);
        layoutParams.width = n8 -= n9;
        window.setAttributes(layoutParams);
    }

    public void initView() {
        AppCompatTextView appCompatTextView = ((a)this.getMViewBinding()).d;
        View.OnClickListener onClickListener = new b(this);
        appCompatTextView.setOnClickListener(onClickListener);
        appCompatTextView = ((a)this.getMViewBinding()).e;
        onClickListener = new c(this);
        appCompatTextView.setOnClickListener(onClickListener);
        this.v0();
    }

    public final View u0(Context object) {
        Intrinsics.h(object, "context");
        object = LayoutInflater.from((Context)object);
        int n8 = R$layout.item_select_interest;
        object = ((LayoutInflater)object).inflate(n8, null);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

