package com.transsion.usercenter.setting.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baselib.locale.LocaleChangedHelper;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.setting.viewmodel.LocaleLanguageViewModel;
import fw.d0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import ww.c;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000  2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0019\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u00020\u000f2\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/transsion/usercenter/setting/dialog/LocaleLanguageListDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/view/View;", "view", "", "t0", "(Landroid/view/View;)V", "initAdapter", "r0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lfw/d0;", "c", "Lfw/d0;", "viewBinding", "Lcom/transsion/usercenter/setting/adapter/b;", "d", "Lcom/transsion/usercenter/setting/adapter/b;", "adapter", "Lcom/transsion/usercenter/setting/viewmodel/LocaleLanguageViewModel;", "e", "Lcom/transsion/usercenter/setting/viewmodel/LocaleLanguageViewModel;", "viewModel", "f", "a", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LocaleLanguageListDialog extends BaseDialog {

    /* renamed from: f  reason: collision with root package name */
    public static final a f69501f = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private d0 f69502c;

    /* renamed from: d  reason: collision with root package name */
    private com.transsion.usercenter.setting.adapter.b f69503d;

    /* renamed from: e  reason: collision with root package name */
    private LocaleLanguageViewModel f69504e;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69505a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69505a = function1;
        }

        public final Function a() {
            return this.f69505a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f69505a.invoke(obj);
        }
    }

    public LocaleLanguageListDialog() {
        super(R$layout.dialog_locale_language);
    }

    private final void initAdapter() {
        RecyclerView recyclerView;
        com.transsion.usercenter.setting.adapter.b bVar = new com.transsion.usercenter.setting.adapter.b(new ArrayList());
        bVar.w1(new c(bVar, this));
        this.f69503d = bVar;
        d0 d0Var = this.f69502c;
        if (d0Var != null && (recyclerView = d0Var.f73229b) != null) {
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(requireContext()));
            recyclerView.setAdapter(this.f69503d);
        }
    }

    /* access modifiers changed from: private */
    public static final void q0(com.transsion.usercenter.setting.adapter.b bVar, LocaleLanguageListDialog localeLanguageListDialog, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof vw.a) {
            LocaleChangedHelper.f1642a.a(bVar.getContext(), ((vw.a) item).b());
        }
        localeLanguageListDialog.dismissAllowingStateLoss();
    }

    private final void r0() {
        AppCompatActivity appCompatActivity;
        Context context = getContext();
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            LocaleLanguageViewModel localeLanguageViewModel = (LocaleLanguageViewModel) new v0((y0) appCompatActivity).a(LocaleLanguageViewModel.class);
            localeLanguageViewModel.e().j(appCompatActivity, new b(new ww.a(this)));
            localeLanguageViewModel.d();
            this.f69504e = localeLanguageViewModel;
        }
    }

    /* access modifiers changed from: private */
    public static final Unit s0(LocaleLanguageListDialog localeLanguageListDialog, List list) {
        com.transsion.usercenter.setting.adapter.b bVar = localeLanguageListDialog.f69503d;
        if (bVar != null) {
            bVar.n1(list);
        }
        return Unit.f74408a;
    }

    private final void t0(View view) {
        AppCompatTextView appCompatTextView;
        d0 a11 = d0.a(view);
        this.f69502c = a11;
        if (a11 != null && (appCompatTextView = a11.f73230c) != null) {
            appCompatTextView.setOnClickListener(new ww.b(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void u0(LocaleLanguageListDialog localeLanguageListDialog, View view) {
        localeLanguageListDialog.dismissAllowingStateLoss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BottomDialogTheme);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        com.google.android.material.bottomsheet.c cVar = new com.google.android.material.bottomsheet.c(requireContext, getTheme());
        Window window = cVar.getWindow();
        if (window != null) {
            window.setWindowAnimations(R$style.BaseBottomDialogAnimation);
            window.setGravity(80);
            window.setDimAmount(0.5f);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams();
            }
            attributes.width = y.e();
            window.setAttributes(attributes);
            window.setBackgroundDrawable((Drawable) null);
        }
        return cVar;
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        t0(view);
        initAdapter();
        r0();
    }
}
