/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import androidx.lifecycle.b0;
import androidx.lifecycle.v0;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$style;
import com.transsion.shorttv_pugc.base.dialog.BaseDialog;
import com.transsion.shorttv_pugc.bean.Subject;
import com.transsion.shorttv_pugc.ui.dialog.ShortTvDownloadResDialog$a;
import com.transsion.shorttv_pugc.ui.dialog.ShortTvDownloadResDialog$b;
import com.transsion.shorttv_pugc.ui.dialog.a;
import com.transsion.shorttv_pugc.ui.dialog.b;
import com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment;
import com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment$a;
import com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReWatchADFragment;
import com.transsion.shorttv_pugc.viewmodel.ShortTvDownloadViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.DownloadDialogShowEvent;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class ShortTvDownloadResDialog
extends BaseDialog {
    public static final ShortTvDownloadResDialog$a k;
    private String b;
    private String c;
    private Subject d;
    private String e;
    private String f;
    private String g;
    private String h;
    private boolean i;
    private ShortTvDownloadViewModel j;

    static {
        ShortTvDownloadResDialog$a shortTvDownloadResDialog$a;
        k = shortTvDownloadResDialog$a = new ShortTvDownloadResDialog$a(null);
    }

    public ShortTvDownloadResDialog() {
        String string2;
        int n8 = R$layout.short_tv_dialog_download_res_main;
        super(n8);
        this.b = string2 = "download_short_tv";
        this.c = string2;
        this.e = string2 = "";
        this.f = string2;
    }

    public static /* synthetic */ Unit i0(ShortTvDownloadResDialog shortTvDownloadResDialog, String string2) {
        return ShortTvDownloadResDialog.m0(shortTvDownloadResDialog, string2);
    }

    private final void initViewModel() {
        Object object = new v0(this);
        object = (ShortTvDownloadViewModel)((v0)object).a(ShortTvDownloadViewModel.class);
        b0 b02 = ((ShortTvDownloadViewModel)object).e();
        b b9 = new b(this);
        ShortTvDownloadResDialog$b shortTvDownloadResDialog$b = new ShortTvDownloadResDialog$b(b9);
        b02.j(this, shortTvDownloadResDialog$b);
        this.j = object;
    }

    public static /* synthetic */ boolean j0(ShortTvDownloadResDialog shortTvDownloadResDialog, DialogInterface dialogInterface, int n8, KeyEvent keyEvent) {
        return ShortTvDownloadResDialog.n0(shortTvDownloadResDialog, dialogInterface, n8, keyEvent);
    }

    private final Fragment k0(String object) {
        Object object2 = "download_short_tv_ad";
        boolean bl = Intrinsics.c(object, object2);
        if (bl) {
            object = ShortTVDownloadReWatchADFragment.p.a();
        } else {
            object2 = ShortTVDownloadReFragment.L;
            String string2 = this.e;
            String string3 = this.f;
            Subject subject = this.d;
            String string4 = this.g;
            String string5 = this.h;
            boolean bl2 = this.i;
            object = ((ShortTVDownloadReFragment$a)object2).a(string2, string3, subject, string4, string5, bl2);
        }
        return object;
    }

    private final void l0() {
        boolean bl;
        Object object = this.getChildFragmentManager().y0();
        Object object2 = "getFragments(...)";
        Intrinsics.g(object, (String)object2);
        object = object.iterator();
        while (bl = object.hasNext()) {
            object2 = (Fragment)object.next();
            w w8 = this.getChildFragmentManager().p();
            object2 = w8.p((Fragment)object2);
            ((w)object2).l();
        }
    }

    private static final Unit m0(ShortTvDownloadResDialog shortTvDownloadResDialog, String string2) {
        Intrinsics.e(string2);
        shortTvDownloadResDialog.o0(string2);
        return Unit.a;
    }

    private static final boolean n0(ShortTvDownloadResDialog shortTvDownloadResDialog, DialogInterface object, int n8, KeyEvent object2) {
        int n9 = 4;
        if (n8 == n9 && (n9 = ((KeyEvent)object2).getAction()) == (n8 = 1)) {
            object = shortTvDownloadResDialog.c;
            object2 = shortTvDownloadResDialog.b;
            n9 = Intrinsics.c(object, object2) ? 1 : 0;
            if (n9 == 0) {
                a$a a$a = lg.a.a;
                int n10 = 4;
                String string2 = "DownloadReDetectorMainDialog";
                String string3 = "back click~ show base";
                a$a.f(a$a, string2, string3, false, n10, null);
                object = shortTvDownloadResDialog.b;
                shortTvDownloadResDialog.o0((String)object);
            } else {
                a$a a$a = lg.a.a;
                int n11 = 4;
                String string4 = "DownloadReDetectorMainDialog";
                String string5 = "back click~ dismiss";
                a$a.f(a$a, string4, string5, false, n11, null);
                shortTvDownloadResDialog.dismissAllowingStateLoss();
            }
            return n8 != 0;
        }
        return false;
    }

    private final void o0(String object) {
        boolean bl;
        Object object2 = lg.a.a;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("showFragment tag = ");
        ((StringBuilder)object3).append((String)object);
        String string2 = ((StringBuilder)object3).toString();
        int n8 = 4;
        object3 = "DownloadReDetectorMainDialog";
        a$a.f((a$a)object2, (String)object3, string2, false, n8, null);
        this.c = object;
        boolean bl2 = Intrinsics.c(object, "download_short_tv_ad") ^ true;
        this.setCancelable(bl2);
        this.l0();
        object2 = this.getChildFragmentManager().k0((String)object);
        if (object2 == null) {
            object2 = this.k0((String)object);
        }
        if (bl = ((Fragment)object2).isAdded()) {
            object = this.getChildFragmentManager().p().y((Fragment)object2);
            ((w)object).l();
        } else {
            object3 = this.getChildFragmentManager().p();
            int n9 = R$id.fl_container;
            object = ((w)object3).c(n9, (Fragment)object2, (String)object);
            ((w)object).l();
        }
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("download_main_dialog", false);
        return b9;
    }

    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        this.dismiss();
    }

    /*
     * WARNING - void declaration
     */
    public void onCreate(Bundle object) {
        Object object2;
        void var4_6;
        Object object3;
        super.onCreate((Bundle)object);
        boolean bl = false;
        if (object != null) {
            object3 = "key_download_save_instance";
            boolean n8 = ((BaseBundle)object).getBoolean((String)object3);
        } else {
            boolean bl2 = false;
            object = null;
        }
        if (var4_6 != false) {
            this.dismissAllowingStateLoss();
            return;
        }
        int n8 = R$style.ShortTvBottomDialogTheme;
        this.setStyle(0, n8);
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object3 = "download_page_type"))) == null) {
            object = "download_short_tv";
        }
        this.b = object;
        object = this.getArguments();
        object3 = "";
        if (object == null || (object = ((BaseBundle)object).getString((String)(object2 = "page_from"))) == null) {
            object = object3;
        }
        this.e = object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object2 = "last_page_from"))) == null) {
            object = object3;
        }
        this.f = object;
        object = this.getArguments();
        object2 = null;
        if (object != null) {
            String string2 = "subject";
            object = ((Bundle)object).getSerializable(string2);
        } else {
            boolean bl3 = false;
            object = null;
        }
        boolean bl4 = object instanceof Subject;
        if (bl4) {
            object2 = object;
            object2 = (Subject)object;
        }
        this.d = object2;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object2 = "ops"))) == null) {
            object = object3;
        }
        this.g = object;
        object = this.getArguments();
        if (object != null && (object = ((BaseBundle)object).getString((String)(object2 = "module_name"))) != null) {
            object3 = object;
        }
        this.h = object3;
        object = this.getArguments();
        if (object != null) {
            object3 = "download_scroll_to_download";
            bl = ((BaseBundle)object).getBoolean((String)object3, false);
        }
        this.i = bl;
        this.initViewModel();
        object = this.b;
        this.o0((String)object);
    }

    public Dialog onCreateDialog(Bundle object) {
        object = super.onCreateDialog((Bundle)object);
        Intrinsics.g(object, "onCreateDialog(...)");
        Object object2 = ((Dialog)object).getWindow();
        if (object2 != null) {
            int n8 = R$style.ShortTvBottomDialogAnimation;
            ((Window)object2).setWindowAnimations(n8);
            ((Window)object2).setGravity(80);
            n8 = 0x3F000000;
            float f9 = 0.5f;
            ((Window)object2).setDimAmount(f9);
            ((Window)object2).getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams layoutParams = ((Window)object2).getAttributes();
            if (layoutParams == null) {
                layoutParams = new WindowManager.LayoutParams();
            }
            layoutParams.width = -1;
            ((Window)object2).setBackgroundDrawable(null);
            ((Window)object2).setAttributes(layoutParams);
        }
        object2 = new a(this);
        ((Dialog)object).setOnKeyListener((DialogInterface.OnKeyListener)object2);
        return object;
    }

    public void onDestroy() {
        super.onDestroy();
    }

    public void onDismiss(DialogInterface object) {
        Intrinsics.h(object, "dialog");
        super.onDismiss((DialogInterface)object);
        object = new DownloadDialogShowEvent(false);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = DownloadDialogShowEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        flowEventBus.postEvent(string2, object, 0L);
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("key_download_save_instance", true);
    }

    public void show(FragmentManager object, String object2) {
        Intrinsics.h(object, "manager");
        super.show((FragmentManager)object, (String)object2);
        object = new DownloadDialogShowEvent(true);
        object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = DownloadDialogShowEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        ((FlowEventBus)object2).postEvent(string2, object, 0L);
    }
}

