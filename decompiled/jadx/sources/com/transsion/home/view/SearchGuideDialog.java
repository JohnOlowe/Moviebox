package com.transsion.home.view;

import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.blankj.utilcode.util.y;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.RoundedArrowImageView;
import com.transsion.baseui.dialog.BaseDialog;
import gl.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J-\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J!\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR \u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/transsion/home/view/SearchGuideDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "initView", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResume", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "", "d0", "()Ljava/lang/String;", "Lgl/h;", "c", "Lgl/h;", "mViewBinding", "Lkotlin/Function0;", "d", "Lkotlin/jvm/functions/Function0;", "mCallback", "Landroidx/constraintlayout/widget/ConstraintLayout$b;", "e", "Landroidx/constraintlayout/widget/ConstraintLayout$b;", "searchLayoutParam", "f", "a", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SearchGuideDialog extends BaseDialog {

    /* renamed from: f  reason: collision with root package name */
    public static final a f54789f = new a((DefaultConstructorMarker) null);

    /* renamed from: g  reason: collision with root package name */
    public static final int f54790g = 8;

    /* renamed from: h  reason: collision with root package name */
    private static boolean f54791h;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public h f54792c;

    /* renamed from: d  reason: collision with root package name */
    private Function0 f54793d;

    /* renamed from: e  reason: collision with root package name */
    private ConstraintLayout.b f54794e;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchGuideDialog f54795a;

        b(SearchGuideDialog searchGuideDialog) {
            this.f54795a = searchGuideDialog;
        }

        public void onGlobalLayout() {
            ViewGroup.LayoutParams layoutParams;
            ViewGroup.LayoutParams layoutParams2;
            RoundedArrowImageView roundedArrowImageView;
            ConstraintLayout constraintLayout;
            AppCompatImageView appCompatImageView;
            AppCompatImageView appCompatImageView2;
            ViewTreeObserver viewTreeObserver;
            h o02 = this.f54795a.f54792c;
            if (!(o02 == null || (appCompatImageView2 = o02.f61408c) == null || (viewTreeObserver = appCompatImageView2.getViewTreeObserver()) == null)) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
            h o03 = this.f54795a.f54792c;
            if (o03 == null || (appCompatImageView = o03.f61408c) == null) {
                layoutParams = null;
            } else {
                layoutParams = appCompatImageView.getLayoutParams();
            }
            Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
            h o04 = this.f54795a.f54792c;
            if (o04 == null || (constraintLayout = o04.f61410e) == null) {
                layoutParams2 = null;
            } else {
                layoutParams2 = constraintLayout.getLayoutParams();
            }
            Intrinsics.f(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            int marginEnd = (((ConstraintLayout.b) layoutParams2).width - bVar.getMarginEnd()) - a0.a(40.0f);
            h o05 = this.f54795a.f54792c;
            if (o05 != null && (roundedArrowImageView = o05.f61409d) != null) {
                int a11 = a0.a(20.0f) + marginEnd;
                a.C0299a.g(lg.a.f27369a, "the bubbleArrowPosition is " + a11 + ", the marginStart is " + marginEnd, false, 2, (Object) null);
                roundedArrowImageView.setArrowPosition((float) a11);
            }
        }
    }

    private final void initView() {
        ConstraintLayout constraintLayout;
        AppCompatImageView appCompatImageView;
        ViewTreeObserver viewTreeObserver;
        ConstraintLayout constraintLayout2;
        Window window;
        Dialog dialog = getDialog();
        if (!(dialog == null || (window = dialog.getWindow()) == null)) {
            window.setBackgroundDrawable((Drawable) null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.gravity = 17;
            }
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            if (attributes2 != null) {
                attributes2.width = y.e();
            }
            WindowManager.LayoutParams attributes3 = window.getAttributes();
            if (attributes3 != null) {
                attributes3.height = y.c();
            }
            window.setDimAmount(0.5f);
        }
        h hVar = this.f54792c;
        if (!(hVar == null || (constraintLayout2 = hVar.f61410e) == null)) {
            ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
            Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
            ConstraintLayout.b bVar2 = this.f54794e;
            if (bVar2 != null) {
                Intrinsics.e(bVar2);
                bVar.topMargin = bVar2.topMargin - d.c();
                ConstraintLayout.b bVar3 = this.f54794e;
                Intrinsics.e(bVar3);
                bVar.width = bVar3.width;
                ConstraintLayout.b bVar4 = this.f54794e;
                Intrinsics.e(bVar4);
                bVar.height = bVar4.height;
                ConstraintLayout.b bVar5 = this.f54794e;
                Intrinsics.e(bVar5);
                bVar.setMarginStart(bVar5.getMarginStart());
                a.C0299a aVar = lg.a.f27369a;
                ConstraintLayout.b bVar6 = this.f54794e;
                Intrinsics.e(bVar6);
                int marginStart = bVar6.getMarginStart();
                a.C0299a.g(aVar, "the searchLayoutParam.marginStart is " + marginStart, false, 2, (Object) null);
            }
            constraintLayout2.setLayoutParams(bVar);
        }
        h hVar2 = this.f54792c;
        if (!(hVar2 == null || (appCompatImageView = hVar2.f61408c) == null || (viewTreeObserver = appCompatImageView.getViewTreeObserver()) == null)) {
            viewTreeObserver.addOnGlobalLayoutListener(new b(this));
        }
        h hVar3 = this.f54792c;
        if (hVar3 != null && (constraintLayout = hVar3.f61410e) != null) {
            constraintLayout.setOnClickListener(new f(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void p0(SearchGuideDialog searchGuideDialog, View view) {
        a.C0299a.g(lg.a.f27369a, "the search button is clicked", false, 2, (Object) null);
        Function0 function0 = searchGuideDialog.f54793d;
        if (function0 != null) {
            Unit unit = (Unit) function0.invoke();
        }
        searchGuideDialog.dismiss();
    }

    public String d0() {
        return "POSITION_SEARCH";
    }

    public hj.b newLogViewConfig() {
        return new hj.b("OneClickToDownloadDialog", false, 2, (DefaultConstructorMarker) null);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.h(layoutInflater, "inflater");
        h c11 = h.c(layoutInflater);
        this.f54792c = c11;
        f54791h = true;
        if (c11 != null) {
            return c11.getRoot();
        }
        return null;
    }

    public void onResume() {
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        initView();
        a.C0299a aVar = lg.a.f27369a;
        String classTag = getClassTag();
        a.C0299a.g(aVar, classTag + " --> onCreate()", false, 2, (Object) null);
        if (bundle != null) {
            dismissAllowingStateLoss();
        }
    }
}
