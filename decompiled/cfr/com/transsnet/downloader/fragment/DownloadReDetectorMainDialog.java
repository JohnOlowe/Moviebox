/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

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
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.v0;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.moviedetailapi.bean.DubsInfoData;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$style;
import com.transsnet.downloader.dialog.DownloadAudioTrackSelectDialog;
import com.transsnet.downloader.dialog.DownloadAudioTrackSelectDialog$a;
import com.transsnet.downloader.dialog.DownloadSeasonsSelectFragment;
import com.transsnet.downloader.dialog.DownloadSeasonsSelectFragment$a;
import com.transsnet.downloader.fragment.DownloadReDetectorAnalysingFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorAnalysingFragment$a;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment$a;
import com.transsnet.downloader.fragment.DownloadReDetectorMainDialog$a;
import com.transsnet.downloader.fragment.DownloadReDetectorMainDialog$b;
import com.transsnet.downloader.fragment.DownloadReDetectorMultiFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorMultiFragment$a;
import com.transsnet.downloader.fragment.DownloadReDetectorPathSettingFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorPathSettingFragment$a;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVADFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment$a;
import com.transsnet.downloader.fragment.DownloadReDetectorSingleResFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorSingleResFragment$a;
import com.transsnet.downloader.fragment.a3;
import com.transsnet.downloader.fragment.b3;
import com.transsnet.downloader.fragment.c3;
import com.transsnet.downloader.fragment.d3;
import com.transsnet.downloader.fragment.z2;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.downloader.viewmodel.DownloadListManager$a;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.DownloadDialogShowEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import my.b;

public final class DownloadReDetectorMainDialog
extends BaseDialog {
    public static final DownloadReDetectorMainDialog$a v;
    private String c;
    private int d;
    private int e;
    private String f;
    private Subject g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String l;
    private String m;
    private String n;
    private boolean o;
    private boolean p;
    private boolean q;
    private Function4 r;
    private Function1 s;
    private DownloadResourcesDetectorViewModel t;
    private int u;

    static {
        DownloadReDetectorMainDialog$a downloadReDetectorMainDialog$a;
        v = downloadReDetectorMainDialog$a = new DownloadReDetectorMainDialog$a(null);
    }

    public DownloadReDetectorMainDialog() {
        String string2;
        int n8 = R$layout.dialog_download_res_main;
        super(n8);
        this.d = n8 = 1;
        this.e = n8;
        this.j = string2 = "";
        this.k = string2;
        this.p = n8;
    }

    private final void B0(int n8) {
        String string2 = "download_ana_single_resources";
        switch (n8) {
            default: {
                break;
            }
            case 9: {
                string2 = "audio_track";
                break;
            }
            case 8: {
                string2 = "season_list";
                break;
            }
            case 7: {
                string2 = "download_edu";
                break;
            }
            case 6: {
                string2 = "download_short_tv_ad";
                break;
            }
            case 5: {
                string2 = "download_short_tv";
                break;
            }
            case 4: {
                string2 = "download_path_setting";
                break;
            }
            case 3: {
                string2 = "download_ana_animation";
                break;
            }
            case 2: {
                string2 = "download_ana_series";
            }
            case 1: 
        }
        Object object = a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("showFragment tag = ");
        charSequence.append(string2);
        String string3 = charSequence.toString();
        int n9 = 4;
        charSequence = "DownloadReDetectorMainDialog";
        a$a.f((a$a)object, (String)charSequence, string3, false, n9, null);
        int n10 = this.d;
        int n11 = 1;
        int n12 = 3;
        if (n10 == n12 && (object = this.f) != null && (n10 = object.length()) != 0 && (n8 == n11 || n8 == (n10 = 2) || n8 == (n10 = 7))) {
            this.d = n8;
        }
        this.e = n8;
        if (n8 == n12 || n8 == (n10 = 6)) {
            n11 = 0;
            charSequence = null;
        }
        this.setCancelable(n11 != 0);
        this.t0();
        object = this.getChildFragmentManager().k0(string2);
        if (object == null) {
            object = this.s0(n8);
        }
        if ((n8 = (int)(((Fragment)object).isAdded() ? 1 : 0)) != 0) {
            w w8 = this.getChildFragmentManager().p().y((Fragment)object);
            w8.l();
        } else {
            w w9 = this.getChildFragmentManager().p();
            n11 = R$id.fl_container;
            w9 = w9.c(n11, (Fragment)object, string2);
            w9.l();
        }
    }

    private final void initViewModel() {
        Object object = new v0(this);
        object = (DownloadResourcesDetectorViewModel)((v0)object).a(DownloadResourcesDetectorViewModel.class);
        b0 b02 = ((DownloadResourcesDetectorViewModel)object).p();
        Function1 function1 = new a3(this);
        DownloadReDetectorMainDialog$b downloadReDetectorMainDialog$b = new DownloadReDetectorMainDialog$b(function1);
        b02.j(this, downloadReDetectorMainDialog$b);
        b02 = ((DownloadResourcesDetectorViewModel)object).m();
        function1 = new b3(this);
        downloadReDetectorMainDialog$b = new DownloadReDetectorMainDialog$b(function1);
        b02.j(this, downloadReDetectorMainDialog$b);
        b02 = ((DownloadResourcesDetectorViewModel)object).B();
        function1 = new c3(this);
        downloadReDetectorMainDialog$b = new DownloadReDetectorMainDialog$b(function1);
        b02.j(this, downloadReDetectorMainDialog$b);
        this.t = object;
    }

    public static /* synthetic */ Unit n0(DownloadReDetectorMainDialog downloadReDetectorMainDialog, com.transsnet.downloader.viewmodel.b b9) {
        return DownloadReDetectorMainDialog.w0(downloadReDetectorMainDialog, b9);
    }

    public static /* synthetic */ Unit o0(DownloadReDetectorMainDialog downloadReDetectorMainDialog, b b9) {
        return DownloadReDetectorMainDialog.x0(downloadReDetectorMainDialog, b9);
    }

    public static /* synthetic */ boolean p0(DownloadReDetectorMainDialog downloadReDetectorMainDialog, DialogInterface dialogInterface, int n8, KeyEvent keyEvent) {
        return DownloadReDetectorMainDialog.y0(downloadReDetectorMainDialog, dialogInterface, n8, keyEvent);
    }

    public static /* synthetic */ Unit q0(DownloadReDetectorMainDialog downloadReDetectorMainDialog, Integer n8) {
        return DownloadReDetectorMainDialog.u0(downloadReDetectorMainDialog, n8);
    }

    public static /* synthetic */ Unit r0(DownloadReDetectorMainDialog downloadReDetectorMainDialog, Boolean bl) {
        return DownloadReDetectorMainDialog.v0(downloadReDetectorMainDialog, bl);
    }

    private final Fragment s0(int n8) {
        Object object;
        int n9 = 0;
        Object object2 = null;
        switch (n8) {
            default: {
                object = DownloadReDetectorSingleResFragment.p;
                object2 = this.n;
                object = ((DownloadReDetectorSingleResFragment$a)object).a((String)object2);
                break;
            }
            case 9: {
                object = DownloadAudioTrackSelectDialog.q;
                Object object3 = this.t;
                if (object3 != null && (object3 = ((DownloadResourcesDetectorViewModel)object3).n()) != null) {
                    object2 = (DubsInfoData)((LiveData)object3).f();
                }
                boolean bl = this.p;
                object = ((DownloadAudioTrackSelectDialog$a)object).a((DubsInfoData)object2, bl);
                break;
            }
            case 8: {
                object = DownloadSeasonsSelectFragment.r;
                Object object4 = this.t;
                if (object4 != null && (object4 = ((DownloadResourcesDetectorViewModel)object4).y()) != null) {
                    object4 = (ResourcesSeasonList)((LiveData)object4).f();
                } else {
                    boolean bl = false;
                    object4 = null;
                }
                Subject subject = this.g;
                if (subject != null) {
                    object2 = subject.getSubjectType();
                }
                boolean bl = this.p;
                object = ((DownloadSeasonsSelectFragment$a)object).a((ResourcesSeasonList)object4, (Integer)object2, bl);
                break;
            }
            case 7: {
                object2 = DownloadReDetectorMultiFragment.H;
                String string2 = this.j;
                String string3 = this.k;
                Subject subject = this.g;
                String string4 = this.i;
                String string5 = this.l;
                String string6 = this.m;
                String string7 = this.n;
                int n10 = this.u;
                object = ((DownloadReDetectorMultiFragment$a)object2).a(string2, string3, subject, string4, string5, string6, string7, n10);
                break;
            }
            case 6: {
                object = DownloadReDetectorShortTVADFragment.q.a();
                break;
            }
            case 5: {
                object2 = DownloadReDetectorShortTVFragment.N;
                String string8 = this.j;
                String string9 = this.k;
                Subject subject = this.g;
                String string10 = this.h;
                String string11 = this.i;
                String string12 = this.l;
                String string13 = this.n;
                boolean bl = this.o;
                object = ((DownloadReDetectorShortTVFragment$a)object2).a(string8, string9, subject, string10, string11, string12, string13, bl);
                break;
            }
            case 4: {
                object = DownloadReDetectorPathSettingFragment.q;
                n9 = this.d;
                object = ((DownloadReDetectorPathSettingFragment$a)object).a(n9);
                break;
            }
            case 3: {
                object2 = DownloadReDetectorAnalysingFragment.z;
                String string14 = this.f;
                Subject subject = this.g;
                String string15 = this.j;
                String string16 = this.k;
                String string17 = this.l;
                String string18 = this.c;
                n8 = this.q ? 1 : 0;
                Boolean bl = n8 != 0;
                String string19 = this.n;
                object = ((DownloadReDetectorAnalysingFragment$a)object2).a(string14, subject, string15, string16, string17, string18, bl, string19);
                break;
            }
            case 2: {
                object2 = DownloadReDetectorGroupMainFragment.O;
                String string20 = this.j;
                String string21 = this.k;
                Subject subject = this.g;
                String string22 = this.i;
                String string23 = this.l;
                String string24 = this.m;
                String string25 = this.n;
                int n11 = this.u;
                boolean bl = this.p;
                object = ((DownloadReDetectorGroupMainFragment$a)object2).a(string20, string21, subject, string22, string23, string24, string25, n11, bl);
            }
        }
        return object;
    }

    private final void t0() {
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

    private static final Unit u0(DownloadReDetectorMainDialog downloadReDetectorMainDialog, Integer n8) {
        Intrinsics.e(n8);
        int n9 = n8;
        downloadReDetectorMainDialog.B0(n9);
        return Unit.a;
    }

    private static final Unit v0(DownloadReDetectorMainDialog downloadReDetectorMainDialog, Boolean object) {
        object = downloadReDetectorMainDialog.t;
        if (object != null && (object = ((DownloadResourcesDetectorViewModel)object).i()) != null) {
            d3 d32 = new d3(downloadReDetectorMainDialog);
            DownloadReDetectorMainDialog$b downloadReDetectorMainDialog$b = new DownloadReDetectorMainDialog$b(d32);
            ((LiveData)object).j(downloadReDetectorMainDialog, downloadReDetectorMainDialog$b);
        }
        return Unit.a;
    }

    private static final Unit w0(DownloadReDetectorMainDialog object, com.transsnet.downloader.viewmodel.b object2) {
        Object object3 = ((com.transsnet.downloader.viewmodel.b)object2).b();
        Object object4 = ((DownloadReDetectorMainDialog)object).g;
        Object object5 = null;
        object4 = object4 != null ? ((Subject)object4).getGenre() : null;
        ((DownloadBean)object3).setGenre((String)object4);
        object3 = ((com.transsnet.downloader.viewmodel.b)object2).b();
        object4 = ((DownloadReDetectorMainDialog)object).g;
        object4 = object4 != null ? ((Subject)object4).currentDubLandName() : null;
        ((DownloadBean)object3).setCurrentDubLanName((String)object4);
        object3 = ((com.transsnet.downloader.viewmodel.b)object2).b();
        object4 = ((DownloadReDetectorMainDialog)object).g;
        if (object4 != null) {
            object5 = ((Subject)object4).currentDubLandCode();
        }
        ((DownloadBean)object3).setCurrentDubLanCode((String)object5);
        object = ((DownloadReDetectorMainDialog)object).r;
        if (object != null) {
            int n8 = ((com.transsnet.downloader.viewmodel.b)object2).a();
            object3 = n8;
            object4 = ((com.transsnet.downloader.viewmodel.b)object2).c();
            object5 = ((com.transsnet.downloader.viewmodel.b)object2).b();
            boolean bl = ((com.transsnet.downloader.viewmodel.b)object2).d();
            object2 = bl;
            object.invoke(object3, object4, object5, object2);
        }
        return Unit.a;
    }

    private static final Unit x0(DownloadReDetectorMainDialog object, b b9) {
        if (b9 != null && (object = ((DownloadReDetectorMainDialog)object).s) != null) {
            object.invoke(b9);
        }
        return Unit.a;
    }

    private static final boolean y0(DownloadReDetectorMainDialog downloadReDetectorMainDialog, DialogInterface dialogInterface, int n8, KeyEvent keyEvent) {
        int n9 = 4;
        if (n8 == n9 && (n9 = keyEvent.getAction()) == (n8 = 1)) {
            n9 = downloadReDetectorMainDialog.e;
            int n10 = 3;
            if (n9 == n10) {
                a$a.f(a.a, "DownloadReDetectorMainDialog", "back click~  anima do nothing", false, 4, null);
                return n8 != 0;
            }
            n10 = downloadReDetectorMainDialog.d;
            if (n9 != n10) {
                a$a a$a = a.a;
                int n11 = 4;
                String string2 = "DownloadReDetectorMainDialog";
                String string3 = "back click~ show base";
                a$a.f(a$a, string2, string3, false, n11, null);
                n9 = downloadReDetectorMainDialog.d;
                downloadReDetectorMainDialog.B0(n9);
            } else {
                a$a a$a = a.a;
                int n12 = 4;
                String string4 = "DownloadReDetectorMainDialog";
                String string5 = "back click~ dismiss";
                a$a.f(a$a, string4, string5, false, n12, null);
                downloadReDetectorMainDialog.dismissAllowingStateLoss();
            }
            return n8 != 0;
        }
        return false;
    }

    public final void A0(Function1 function1) {
        Intrinsics.h(function1, "listener");
        this.s = function1;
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
        void var5_18;
        void var5_15;
        void var5_11;
        void var5_7;
        Object object2;
        super.onCreate((Bundle)object);
        int n9 = 0;
        String string2 = null;
        if (object != null) {
            object2 = "key_download_save_instance";
            boolean n8 = ((BaseBundle)object).getBoolean((String)object2);
        } else {
            boolean bl = false;
            object = null;
        }
        if (var5_7 != false) {
            this.dismissAllowingStateLoss();
            return;
        }
        object2 = a.a;
        int n8 = 4;
        String string3 = "premium_d";
        String string4 = "DownloadReDetectorMainDialog --> onCreate()";
        a$a.f((a$a)object2, string3, string4, false, n8, null);
        int n10 = R$style.DownloadBottomDialogTheme;
        this.setStyle(0, n10);
        object = this.getArguments();
        object2 = "";
        if (object == null || (object = ((BaseBundle)object).getString(string3 = "extra_resource")) == null) {
            object = object2;
        }
        this.c = object;
        object = this.getArguments();
        boolean bl = true;
        if (object != null) {
            string4 = "extra_download_page_type";
            int n11 = ((BaseBundle)object).getInt(string4);
        } else {
            boolean bl2 = bl;
        }
        this.d = var5_11;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string4 = "extra_page_from")) == null) {
            object = object2;
        }
        this.j = object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string4 = "extra_last_page_from")) == null) {
            object = object2;
        }
        this.k = object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string4 = "extra_group_id")) == null) {
            object = object2;
        }
        this.i = object;
        object = this.getArguments();
        if (object != null) {
            string4 = "extra_subject";
            object = ((Bundle)object).getSerializable(string4);
        } else {
            boolean bl3 = false;
            object = null;
        }
        this.g = object = (Subject)object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string4 = "extra_link_url")) == null) {
            object = object2;
        }
        this.f = object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string4 = "extra_ops")) == null) {
            object = object2;
        }
        this.l = object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string4 = "extra_target_resource_id")) == null) {
            object = object2;
        }
        this.m = object;
        object = this.getArguments();
        if (object != null) {
            string4 = "extra_download_execute_download";
            boolean bl4 = ((BaseBundle)object).getBoolean(string4, false);
        } else {
            boolean bl5 = false;
            object = null;
        }
        this.q = var5_15;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string4 = "extra_module_name")) == null) {
            object = object2;
        }
        this.n = object;
        object = this.getArguments();
        if (object != null && (object = ((BaseBundle)object).getString(string4 = "extra_subject_id")) != null) {
            object2 = object;
        }
        this.h = object2;
        object = this.getArguments();
        if (object != null) {
            object2 = "extra_download_scroll_to_download";
            boolean bl6 = ((BaseBundle)object).getBoolean((String)object2, false);
        } else {
            boolean bl7 = false;
            object = null;
        }
        this.o = var5_18;
        object = this.getArguments();
        if (object != null) {
            string2 = "extra_season";
            n9 = ((BaseBundle)object).getInt(string2);
        }
        this.u = n9;
        object = this.getArguments();
        if (object != null) {
            string2 = "extra_dialog_style";
            bl = ((BaseBundle)object).getBoolean(string2);
        }
        this.p = bl;
        this.initViewModel();
        int n12 = this.d;
        this.B0(n12);
    }

    public Dialog onCreateDialog(Bundle object) {
        object = super.onCreateDialog((Bundle)object);
        Intrinsics.g(object, "onCreateDialog(...)");
        Object object2 = ((Dialog)object).getWindow();
        if (object2 != null) {
            WindowManager.LayoutParams layoutParams;
            int n8 = R$style.BottomShowAnimation;
            ((Window)object2).setWindowAnimations(n8);
            float f9 = 1.12E-43f;
            ((Window)object2).setGravity(80);
            n8 = this.p ? 1 : 0;
            if (n8 != 0) {
                n8 = 0x3F000000;
                f9 = 0.5f;
            } else {
                n8 = 0;
                f9 = 0.0f;
                layoutParams = null;
            }
            ((Window)object2).setDimAmount(f9);
            ((Window)object2).getDecorView().setPadding(0, 0, 0, 0);
            layoutParams = ((Window)object2).getAttributes();
            if (layoutParams == null) {
                layoutParams = new WindowManager.LayoutParams();
            }
            layoutParams.width = -1;
            ((Window)object2).setBackgroundDrawable(null);
            ((Window)object2).setAttributes(layoutParams);
        }
        object2 = new z2(this);
        ((Dialog)object).setOnKeyListener((DialogInterface.OnKeyListener)object2);
        return object;
    }

    public void onDestroy() {
        DownloadListManager$a downloadListManager$a = DownloadListManager.m;
        downloadListManager$a.a().Y(null);
        downloadListManager$a.a().b0(null);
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

    public final void z0(Function4 function4) {
        Intrinsics.h(function4, "listener");
        this.r = function4;
    }
}

