/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.dialog;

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
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$style;
import com.transsion.shorttv.base.dialog.BaseDialog;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.dialog.ShortTvDownloadResDialog$a;
import com.transsion.shorttv.ui.dialog.c;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$a;
import com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.DownloadDialogShowEvent;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import ss.b;

public final class ShortTvDownloadResDialog
extends BaseDialog {
    public static final ShortTvDownloadResDialog$a i;
    private Subject b;
    private String c;
    private String d;
    private String e;
    private String f;
    private boolean g;
    private ShortTvDownloadViewModel h;

    static {
        ShortTvDownloadResDialog$a shortTvDownloadResDialog$a;
        i = shortTvDownloadResDialog$a = new ShortTvDownloadResDialog$a(null);
    }

    public ShortTvDownloadResDialog() {
        String string2;
        int n8 = R$layout.short_tv_dialog_download_res_main;
        super(n8);
        this.c = string2 = "";
        this.d = string2;
    }

    private final void initViewModel() {
        Object object = new v0(this);
        this.h = object = (ShortTvDownloadViewModel)((v0)object).a(ShortTvDownloadViewModel.class);
    }

    public static /* synthetic */ boolean l0(ShortTvDownloadResDialog shortTvDownloadResDialog, DialogInterface dialogInterface, int n8, KeyEvent keyEvent) {
        return ShortTvDownloadResDialog.o0(shortTvDownloadResDialog, dialogInterface, n8, keyEvent);
    }

    private final Fragment m0() {
        ShortTVDownloadReFragment$a shortTVDownloadReFragment$a = ShortTVDownloadReFragment.O;
        String string2 = this.c;
        String string3 = this.d;
        Subject subject = this.b;
        String string4 = this.e;
        String string5 = this.f;
        boolean bl = this.g;
        return shortTVDownloadReFragment$a.a(string2, string3, subject, string4, string5, bl);
    }

    private final void n0() {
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

    private static final boolean o0(ShortTvDownloadResDialog shortTvDownloadResDialog, DialogInterface dialogInterface, int n8, KeyEvent keyEvent) {
        int n9 = 4;
        if (n8 == n9 && (n9 = keyEvent.getAction()) == (n8 = 1)) {
            a$a.f(a.a, "DownloadReDetectorMainDialog", "back click~ dismiss", false, 4, null);
            shortTvDownloadResDialog.dismissAllowingStateLoss();
            return n8 != 0;
        }
        return false;
    }

    private final void p0() {
        boolean bl;
        boolean bl2 = true;
        this.setCancelable(bl2);
        this.n0();
        Object object = this.getChildFragmentManager();
        Object object2 = "download_short_tv";
        object = ((FragmentManager)object).k0((String)object2);
        if (object == null) {
            object = this.m0();
        }
        if (bl = ((Fragment)object).isAdded()) {
            object2 = this.getChildFragmentManager().p();
            object = ((w)object2).y((Fragment)object);
            ((w)object).l();
        } else {
            w w8 = this.getChildFragmentManager().p();
            int n8 = R$id.fl_container;
            object = w8.c(n8, (Fragment)object, (String)object2);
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
        void var4_11;
        Object object2;
        void var4_6;
        Object object3;
        super.onCreate((Bundle)object);
        int n9 = 0;
        if (object != null) {
            object3 = "key_download_save_instance";
            boolean n8 = ((BaseBundle)object).getBoolean((String)object3);
        } else {
            boolean bl = false;
            object = null;
        }
        if (var4_6 != false) {
            this.dismissAllowingStateLoss();
            return;
        }
        int n8 = R$style.ShortTvBottomDialogTheme;
        this.setStyle(0, n8);
        object = this.getArguments();
        object3 = "";
        if (object == null || (object = ((BaseBundle)object).getString((String)(object2 = "page_from"))) == null) {
            object = object3;
        }
        this.c = object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object2 = "last_page_from"))) == null) {
            object = object3;
        }
        this.d = object;
        object = this.getArguments();
        object2 = null;
        if (object != null) {
            String string2 = "subject";
            object = ((Bundle)object).getSerializable(string2);
        } else {
            boolean bl = false;
            object = null;
        }
        boolean bl = object instanceof Subject;
        if (bl) {
            object2 = object;
            object2 = (Subject)object;
        }
        this.b = object2;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object2 = "ops"))) == null) {
            object = object3;
        }
        this.e = object;
        object = this.getArguments();
        if (object != null && (object = ((BaseBundle)object).getString((String)(object2 = "module_name"))) != null) {
            object3 = object;
        }
        this.f = object3;
        object = this.getArguments();
        if (object != null) {
            object3 = "download_scroll_to_download";
            boolean bl2 = ((BaseBundle)object).getBoolean((String)object3, false);
        } else {
            boolean bl3 = false;
            object = null;
        }
        this.g = var4_11;
        object3 = this.requireActivity();
        object2 = "requireActivity(...)";
        Intrinsics.g(object3, (String)object2);
        object = new v0((y0)object3);
        object3 = ShortTvViewModel.class;
        object = (Integer)((ShortTvViewModel)((v0)object).a((Class)object3)).j0().f();
        if (object != null) {
            n9 = (Integer)object;
        }
        object = ss.b.a;
        object3 = this.b;
        ((b)object).e((Subject)object3, n9);
        this.initViewModel();
        this.p0();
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
        object2 = new c(this);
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

