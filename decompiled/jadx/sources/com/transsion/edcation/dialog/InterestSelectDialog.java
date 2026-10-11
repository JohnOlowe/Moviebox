package com.transsion.edcation.dialog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.dialog.BaseDialogFragment;
import com.transsion.edcation.CourseManager;
import com.transsion.edcation.R$id;
import com.transsion.edcation.R$layout;
import com.transsion.edcation.R$string;
import com.transsion.edcation.bean.InterestBean;
import com.transsion.edcation.c;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lz.h;
import sg.d;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u001d\u0010\n\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0 8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020!8\u0002XD¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/transsion/edcation/dialog/InterestSelectDialog;", "Lcom/transsion/baseui/dialog/BaseDialogFragment;", "Lvk/a;", "<init>", "()V", "", "v0", "", "Lcom/transsion/edcation/bean/InterestBean;", "options", "s0", "(Ljava/util/List;)V", "initView", "c0", "Landroid/view/Window;", "window", "d0", "(Landroid/view/Window;)V", "", "Z", "()Z", "Landroid/content/Context;", "context", "Landroid/view/View;", "u0", "(Landroid/content/Context;)Landroid/view/View;", "Lcom/transsion/edcation/c;", "e", "Lkotlin/Lazy;", "w0", "()Lcom/transsion/edcation/c;", "mApi", "", "", "f", "Ljava/util/List;", "selectIds", "g", "Ljava/lang/String;", "TAG", "Education_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class InterestSelectDialog extends BaseDialogFragment<vk.a> {

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f53262e = LazyKt.b(new a());
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final List f53263f = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final String f53264g = "InterestSelectDialog";

    /* compiled from: source */
    static final class a implements h {

        /* renamed from: a  reason: collision with root package name */
        public static final a f53265a = new a();

        a() {
        }

        /* renamed from: a */
        public final m apply(Throwable th2) {
            Intrinsics.h(th2, "it");
            return j.l(th2);
        }
    }

    public InterestSelectDialog() {
        super(AnonymousClass1.INSTANCE);
    }

    /* access modifiers changed from: private */
    public static final c A0() {
        return (c) zg.c.f2522e.a().h(c.class);
    }

    public static final /* synthetic */ vk.a p0(InterestSelectDialog interestSelectDialog) {
        return (vk.a) interestSelectDialog.getMViewBinding();
    }

    /* access modifiers changed from: private */
    public final void s0(List list) {
        Context context = getContext();
        if (context == null) {
            a0();
            return;
        }
        ((vk.a) getMViewBinding()).f63893b.removeAllViews();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterestBean interestBean = (InterestBean) it.next();
            View u02 = u0(context);
            ((TextView) u02.findViewById(R$id.tvContent)).setText(interestBean.getName());
            u02.setMinimumHeight(a0.a(40.0f));
            u02.setOnClickListener(new e(u02, this, interestBean));
            ((vk.a) getMViewBinding()).f63893b.addView(u02);
        }
        CourseManager.f53240a.t(false);
        b.f1681a.b().putBoolean("edu_interest_dialog", false);
    }

    /* access modifiers changed from: private */
    public static final void t0(View view, InterestSelectDialog interestSelectDialog, InterestBean interestBean, View view2) {
        view.setSelected(!view.isSelected());
        if (view.isSelected()) {
            interestSelectDialog.f53263f.add(interestBean.getId());
        } else {
            interestSelectDialog.f53263f.remove(interestBean.getId());
        }
    }

    private final void v0() {
        c.a.a(w0(), (String) null, 1, (Object) null).v(qz.a.c()).x(a.f53265a).f(d.f27513a.c()).subscribe(new InterestSelectDialog$getInterestList$2(this));
    }

    /* access modifiers changed from: private */
    public final c w0() {
        return (c) this.f53262e.getValue();
    }

    /* access modifiers changed from: private */
    public static final void x0(InterestSelectDialog interestSelectDialog, View view) {
        com.transsion.baseui.util.d.b(0, new d(interestSelectDialog), 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit y0(InterestSelectDialog interestSelectDialog) {
        if (!interestSelectDialog.f53263f.isEmpty()) {
            t1 unused = k.d(v.a(interestSelectDialog), y0.b(), (CoroutineStart) null, new InterestSelectDialog$initView$1$1$1(interestSelectDialog, (Continuation<? super InterestSelectDialog$initView$1$1$1>) null), 2, (Object) null);
            return Unit.f74408a;
        } else if (!interestSelectDialog.isAdded() || interestSelectDialog.isDetached() || interestSelectDialog.isRemoving()) {
            return Unit.f74408a;
        } else {
            com.tn.lib.widget.toast.core.h.f33286a.l(Utils.a().getString(R$string.course_interest_select_tips));
            return Unit.f74408a;
        }
    }

    /* access modifiers changed from: private */
    public static final void z0(InterestSelectDialog interestSelectDialog, View view) {
        interestSelectDialog.dismiss();
    }

    /* access modifiers changed from: protected */
    public boolean Z() {
        return false;
    }

    /* access modifiers changed from: protected */
    public void d0(Window window) {
        Intrinsics.h(window, "window");
        super.d0(window);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -2;
        attributes.width = y.e() - dk.a.b(40);
        window.setAttributes(attributes);
    }

    public void initView() {
        ((vk.a) getMViewBinding()).f63895d.setOnClickListener(new b(this));
        ((vk.a) getMViewBinding()).f63896e.setOnClickListener(new c(this));
        v0();
    }

    public final View u0(Context context) {
        Intrinsics.h(context, "context");
        View inflate = LayoutInflater.from(context).inflate(R$layout.item_select_interest, (ViewGroup) null);
        Intrinsics.g(inflate, "inflate(...)");
        return inflate;
    }

    public void c0() {
    }
}
