package com.transsion.shorttv_pugc.ui.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$style;
import com.transsion.shorttv_pugc.base.dialog.BaseDialog;
import com.transsion.shorttv_pugc.bean.Subject;
import com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment;
import com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReWatchADFragment;
import com.transsion.shorttv_pugc.viewmodel.ShortTvDownloadViewModel;
import com.transsion.web.api.WebConstants;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.DownloadDialogShowEvent;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 B2\u00020\u0001:\u0001CB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010#\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010*R\u0016\u00105\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u0010*R\u0018\u00107\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u0010*R\u0018\u00109\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u0010*R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006D"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/dialog/ShortTvDownloadResDialog;", "Lcom/transsion/shorttv_pugc/base/dialog/BaseDialog;", "<init>", "()V", "", "initViewModel", "", "fragmentTag", "o0", "(Ljava/lang/String;)V", "l0", "type", "Landroidx/fragment/app/Fragment;", "k0", "(Ljava/lang/String;)Landroidx/fragment/app/Fragment;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onDestroy", "outState", "onSaveInstanceState", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Landroidx/fragment/app/FragmentManager;", "manager", "tag", "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "b", "Ljava/lang/String;", "basePageType", "c", "curPageType", "Lcom/transsion/shorttv_pugc/bean/Subject;", "d", "Lcom/transsion/shorttv_pugc/bean/Subject;", "subject", "e", "pageFrom", "f", "lastPageFrom", "g", "ops", "h", "moduleName", "", "i", "Z", "scroll2Download", "Lcom/transsion/shorttv_pugc/viewmodel/ShortTvDownloadViewModel;", "j", "Lcom/transsion/shorttv_pugc/viewmodel/ShortTvDownloadViewModel;", "viewModel", "k", "a", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ShortTvDownloadResDialog extends BaseDialog {

    /* renamed from: k  reason: collision with root package name */
    public static final a f66302k = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private String f66303b = "download_short_tv";

    /* renamed from: c  reason: collision with root package name */
    private String f66304c = "download_short_tv";

    /* renamed from: d  reason: collision with root package name */
    private Subject f66305d;

    /* renamed from: e  reason: collision with root package name */
    private String f66306e = "";

    /* renamed from: f  reason: collision with root package name */
    private String f66307f = "";

    /* renamed from: g  reason: collision with root package name */
    private String f66308g;

    /* renamed from: h  reason: collision with root package name */
    private String f66309h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f66310i;

    /* renamed from: j  reason: collision with root package name */
    private ShortTvDownloadViewModel f66311j;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ShortTvDownloadResDialog a(String str, String str2, Subject subject, String str3, String str4, boolean z10) {
            ShortTvDownloadResDialog shortTvDownloadResDialog = new ShortTvDownloadResDialog();
            shortTvDownloadResDialog.setArguments(d.b(TuplesKt.a("download_page_type", "download_short_tv"), TuplesKt.a(WebConstants.PAGE_FROM, str), TuplesKt.a("last_page_from", str2), TuplesKt.a("subject", subject), TuplesKt.a("ops", str3), TuplesKt.a("module_name", str4), TuplesKt.a("download_scroll_to_download", Boolean.valueOf(z10))));
            return shortTvDownloadResDialog;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f66312a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f66312a = function1;
        }

        public final Function a() {
            return this.f66312a;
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
            this.f66312a.invoke(obj);
        }
    }

    public ShortTvDownloadResDialog() {
        super(R$layout.short_tv_dialog_download_res_main);
    }

    private final void initViewModel() {
        ShortTvDownloadViewModel shortTvDownloadViewModel = (ShortTvDownloadViewModel) new v0((y0) this).a(ShortTvDownloadViewModel.class);
        shortTvDownloadViewModel.e().j(this, new b(new b(this)));
        this.f66311j = shortTvDownloadViewModel;
    }

    private final Fragment k0(String str) {
        if (Intrinsics.c(str, "download_short_tv_ad")) {
            return ShortTVDownloadReWatchADFragment.f66434p.a();
        }
        return ShortTVDownloadReFragment.L.a(this.f66306e, this.f66307f, this.f66305d, this.f66308g, this.f66309h, this.f66310i);
    }

    private final void l0() {
        List<Fragment> y02 = getChildFragmentManager().y0();
        Intrinsics.g(y02, "getFragments(...)");
        for (Fragment p11 : y02) {
            getChildFragmentManager().p().p(p11).l();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit m0(ShortTvDownloadResDialog shortTvDownloadResDialog, String str) {
        Intrinsics.e(str);
        shortTvDownloadResDialog.o0(str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final boolean n0(ShortTvDownloadResDialog shortTvDownloadResDialog, DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        if (i11 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        if (!Intrinsics.c(shortTvDownloadResDialog.f66304c, shortTvDownloadResDialog.f66303b)) {
            a.C0299a.f(lg.a.f27369a, "DownloadReDetectorMainDialog", "back click~ show base", false, 4, (Object) null);
            shortTvDownloadResDialog.o0(shortTvDownloadResDialog.f66303b);
        } else {
            a.C0299a.f(lg.a.f27369a, "DownloadReDetectorMainDialog", "back click~ dismiss", false, 4, (Object) null);
            shortTvDownloadResDialog.dismissAllowingStateLoss();
        }
        return true;
    }

    private final void o0(String str) {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "DownloadReDetectorMainDialog", "showFragment tag = " + str, false, 4, (Object) null);
        this.f66304c = str;
        setCancelable(Intrinsics.c(str, "download_short_tv_ad") ^ true);
        l0();
        Fragment k02 = getChildFragmentManager().k0(str);
        if (k02 == null) {
            k02 = k0(str);
        }
        if (k02.isAdded()) {
            getChildFragmentManager().p().y(k02).l();
        } else {
            getChildFragmentManager().p().c(R$id.fl_container, k02, str).l();
        }
    }

    public hj.b newLogViewConfig() {
        return new hj.b("download_main_dialog", false);
    }

    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        dismiss();
    }

    public void onCreate(Bundle bundle) {
        boolean z10;
        String str;
        String str2;
        String str3;
        Object obj;
        String str4;
        String string;
        super.onCreate(bundle);
        boolean z11 = false;
        if (bundle != null) {
            z10 = bundle.getBoolean("key_download_save_instance");
        } else {
            z10 = false;
        }
        if (z10) {
            dismissAllowingStateLoss();
            return;
        }
        setStyle(0, R$style.ShortTvBottomDialogTheme);
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("download_page_type")) == null) {
            str = "download_short_tv";
        }
        this.f66303b = str;
        Bundle arguments2 = getArguments();
        String str5 = "";
        if (arguments2 == null || (str2 = arguments2.getString(WebConstants.PAGE_FROM)) == null) {
            str2 = str5;
        }
        this.f66306e = str2;
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (str3 = arguments3.getString("last_page_from")) == null) {
            str3 = str5;
        }
        this.f66307f = str3;
        Bundle arguments4 = getArguments();
        Subject subject = null;
        if (arguments4 != null) {
            obj = arguments4.getSerializable("subject");
        } else {
            obj = null;
        }
        if (obj instanceof Subject) {
            subject = (Subject) obj;
        }
        this.f66305d = subject;
        Bundle arguments5 = getArguments();
        if (arguments5 == null || (str4 = arguments5.getString("ops")) == null) {
            str4 = str5;
        }
        this.f66308g = str4;
        Bundle arguments6 = getArguments();
        if (!(arguments6 == null || (string = arguments6.getString("module_name")) == null)) {
            str5 = string;
        }
        this.f66309h = str5;
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            z11 = arguments7.getBoolean("download_scroll_to_download", false);
        }
        this.f66310i = z11;
        initViewModel();
        o0(this.f66303b);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.g(onCreateDialog, "onCreateDialog(...)");
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(R$style.ShortTvBottomDialogAnimation);
            window.setGravity(80);
            window.setDimAmount(0.5f);
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams();
            }
            attributes.width = -1;
            window.setBackgroundDrawable((Drawable) null);
            window.setAttributes(attributes);
        }
        onCreateDialog.setOnKeyListener(new a(this));
        return onCreateDialog;
    }

    public void onDestroy() {
        super.onDestroy();
    }

    public void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.h(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        DownloadDialogShowEvent downloadDialogShowEvent = new DownloadDialogShowEvent(false);
        String name = DownloadDialogShowEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, downloadDialogShowEvent, 0);
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("key_download_save_instance", true);
    }

    public void show(FragmentManager fragmentManager, String str) {
        Intrinsics.h(fragmentManager, "manager");
        super.show(fragmentManager, str);
        DownloadDialogShowEvent downloadDialogShowEvent = new DownloadDialogShowEvent(true);
        String name = DownloadDialogShowEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, downloadDialogShowEvent, 0);
    }
}
