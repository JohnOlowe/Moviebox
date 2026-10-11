/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import androidx.lifecycle.b0;
import androidx.lifecycle.v0;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.y;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.subtitle.R$id;
import com.transsion.subtitle.R$layout;
import com.transsion.subtitle.R$string;
import com.transsion.subtitle.a;
import com.transsion.subtitle.dialog.SubtitleMainDialog2$a;
import com.transsion.subtitle.dialog.SubtitleMainDialog2$b;
import com.transsion.subtitle.fragment.AudioSelectListFragment;
import com.transsion.subtitle.fragment.AudioSelectListFragment$a;
import com.transsion.subtitle.fragment.NoSubtitleTipFragment;
import com.transsion.subtitle.fragment.NoSubtitleTipFragment$a;
import com.transsion.subtitle.fragment.SubtitleBaseFragment;
import com.transsion.subtitle.fragment.SubtitleOptionsFragment;
import com.transsion.subtitle.fragment.SubtitleOptionsFragment$a;
import com.transsion.subtitle.fragment.SubtitleSearchDownloadFragment;
import com.transsion.subtitle.fragment.SubtitleSearchDownloadFragment$a;
import com.transsion.subtitle.fragment.SubtitleSelectListFragment;
import com.transsion.subtitle.fragment.SubtitleSelectListFragment$a;
import com.transsion.subtitle.fragment.SubtitleSyncAdjustFragment;
import com.transsion.subtitle.helper.LocalVideoUiType;
import com.transsion.subtitle.helper.SubtitleSearchHelper;
import com.transsion.subtitle.helper.f;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import com.transsnet.downloader.R$style;
import gu.b;
import gu.d;
import hj.i;
import java.util.LinkedHashMap;
import java.util.List;
import jg.c;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class SubtitleMainDialog2
extends BaseDialog {
    public static final SubtitleMainDialog2$a x;
    private SubtitleDownloadViewModel c;
    private DownloadBean d;
    private String e;
    private boolean f;
    private List g;
    private List h;
    private boolean i;
    private String j;
    private Function1 k;
    private boolean l;
    private LocalVideoUiType m;
    private Integer n;
    private String o;
    private FrameLayout p;
    private FrameLayout q;
    private FrameLayout r;
    private FrameLayout s;
    private FrameLayout t;
    private hu.b u;
    private String v;
    private DubsInfo w;

    static {
        SubtitleMainDialog2$a subtitleMainDialog2$a;
        x = subtitleMainDialog2$a = new SubtitleMainDialog2$a(null);
    }

    public SubtitleMainDialog2() {
        boolean bl;
        List list2;
        this.g = list2 = CollectionsKt.l();
        this.h = list2;
        this.i = bl = true;
        this.l = bl;
        this.o = "SELECT_SUBTITLE";
        this.v = "";
    }

    /*
     * Unable to fully structure code
     */
    private static final Unit A0(SubtitleMainDialog2 var0, SubtitleDownloadViewModel var1_1, String var2_2) {
        block4: {
            block2: {
                block3: {
                    if (var2_2 == null) ** GOTO lbl-1000
                    var3_3 = var2_2.hashCode();
                    if (var3_3 == (var4_4 = -36909585)) break block2;
                    var4_4 = 767768588;
                    if (var3_3 == var4_4) break block3;
                    var4_4 = 1814388055;
                    if (var3_3 != var4_4 || (var3_3 = (int)var2_2.equals(var5_5 = "SUBTITLE_OPTIONS")) == 0) ** GOTO lbl-1000
                    super.L0(var2_2);
                    break block4;
                }
                var5_5 = "SUBTITLE_SYNC_ADJUST";
                var3_3 = (int)var2_2.equals(var5_5);
                if (var3_3 == 0) ** GOTO lbl-1000
                super.N0(var2_2);
                break block4;
            }
            var5_5 = "DOWNLOAD_SUBTITLE";
            var3_3 = (int)var2_2.equals(var5_5);
            if (var3_3 != 0) {
                var0.M0(var2_2);
            } else lbl-1000:
            // 4 sources

            {
                Intrinsics.e(var2_2);
                var0.K0(var2_2);
            }
        }
        Intrinsics.e(var2_2);
        var0.v = var2_2;
        var5_5 = a.a;
        var1_1 = var1_1.getClass().getSimpleName();
        var0 = var0.v;
        var6_6 = new StringBuilder();
        var6_6.append((String)var1_1);
        var6_6.append(" --> createFragment() --> type = ");
        var6_6.append(var2_2);
        var6_6.append(" --> currentSubtitleType = ");
        var6_6.append((String)var0);
        var0 = var6_6.toString();
        var5_5.a((String)var0);
        return Unit.a;
    }

    private static final Unit B0(SubtitleMainDialog2 subtitleMainDialog2, String string2) {
        subtitleMainDialog2.j = string2;
        return Unit.a;
    }

    private static final void C0(SubtitleMainDialog2 subtitleMainDialog2, View view) {
        subtitleMainDialog2.dismissAllowingStateLoss();
    }

    private final void D0(DubsInfo object) {
        int n8;
        String string2 = this.e;
        if (string2 != null && (n8 = string2.length()) != 0) {
            if (object != null) {
                n8 = 1;
            } else {
                n8 = 0;
                string2 = null;
            }
            LinkedHashMap<Object, Object> linkedHashMap = new LinkedHashMap<Object, Object>();
            Object object2 = this.d;
            Object object3 = "";
            if (object2 == null || (object2 = ((DownloadBean)object2).getSubjectId()) == null) {
                object2 = object3;
            }
            String string3 = "subject_id";
            linkedHashMap.put(string3, object2);
            object2 = this.d;
            if (object2 == null || (object2 = ((DownloadBean)object2).getResourceId()) == null) {
                object2 = object3;
            }
            string3 = "resource_id";
            linkedHashMap.put(string3, object2);
            if (object == null || (object2 = ((DubsInfo)object).getLanCode()) == null) {
                object2 = object3;
            }
            string3 = "lan_code";
            linkedHashMap.put(string3, object2);
            if (object != null && (object = ((DubsInfo)object).getLanName()) != null) {
                object3 = object;
            }
            object = "lan_name";
            linkedHashMap.put(object, object3);
            object = n8 != 0 ? "1" : "0";
            linkedHashMap.put("result", object);
            object = hj.i.a;
            string2 = this.e;
            Intrinsics.e(string2);
            object2 = "audio_switch";
            ((i)object).s(string2, (String)object2, linkedHashMap);
        }
    }

    private final void E0() {
        int n8;
        boolean bl;
        Object object = this.d;
        if (object != null) {
            object = ((DownloadBean)object).getSubjectId();
        } else {
            bl = false;
            object = null;
        }
        Object object2 = Utils.a();
        if (object2 != null) {
            n8 = R$string.audio_default;
            object2 = ((Context)object2).getString(n8);
        } else {
            object2 = null;
        }
        n8 = 0;
        Object object3 = new DubsInfo((String)object, (String)object2, null, false);
        ((DubsInfo)object3).setSelected(true);
        object = this.g;
        bl = object.isEmpty();
        if (bl) {
            this.g = object3 = CollectionsKt.e(object3);
        }
    }

    private final void H0(LocalVideoUiType localVideoUiType, Integer n8) {
        this.m = localVideoUiType;
        this.n = n8;
    }

    private final void K0(String object) {
        boolean bl;
        this.w0((String)object);
        this.x0();
        this.t0();
        Fragment fragment = this.getChildFragmentManager().k0((String)object);
        if (fragment == null) {
            fragment = this.v0((String)object);
        }
        if (bl = fragment.isAdded()) {
            object = this.getChildFragmentManager().p().y(fragment);
            ((w)object).l();
        } else {
            w w8 = this.getChildFragmentManager().p();
            int n8 = R$id.fl_subtitle_container;
            object = w8.c(n8, fragment, (String)object);
            ((w)object).l();
        }
    }

    private final void L0(String object) {
        boolean bl;
        this.w0((String)object);
        Fragment fragment = this.getChildFragmentManager().k0((String)object);
        if (fragment == null) {
            fragment = this.v0((String)object);
        }
        if (bl = fragment.isAdded()) {
            object = this.getChildFragmentManager().p().y(fragment);
            ((w)object).l();
        } else {
            w w8 = this.getChildFragmentManager().p();
            int n8 = R$id.flStyleContainer;
            object = w8.c(n8, fragment, (String)object);
            ((w)object).l();
        }
    }

    private final void M0(String object) {
        Object object2;
        boolean bl;
        this.w0((String)object);
        Fragment fragment = this.getChildFragmentManager().k0((String)object);
        if (fragment == null) {
            fragment = this.v0((String)object);
        }
        if (bl = fragment instanceof SubtitleSearchDownloadFragment) {
            object2 = fragment;
            object2 = (SubtitleSearchDownloadFragment)fragment;
        } else {
            bl = false;
            object2 = null;
        }
        if (object2 != null) {
            Function1 function1 = this.k;
            String string2 = this.v;
            ((SubtitleSearchDownloadFragment)object2).z0(function1, string2);
        }
        if (bl = fragment.isAdded()) {
            object = this.getChildFragmentManager().p().y(fragment);
            ((w)object).l();
        } else {
            object2 = this.getChildFragmentManager().p();
            int n8 = R$id.flSearchContainer;
            object = ((w)object2).c(n8, fragment, (String)object);
            ((w)object).l();
        }
    }

    private final void N0(String object) {
        boolean bl;
        this.w0((String)object);
        Fragment fragment = this.getChildFragmentManager().k0((String)object);
        if (fragment == null) {
            fragment = this.v0((String)object);
        }
        if (bl = fragment.isAdded()) {
            object = this.getChildFragmentManager().p().y(fragment);
            ((w)object).l();
        } else {
            w w8 = this.getChildFragmentManager().p();
            int n8 = R$id.flSyncAdjustContainer;
            object = w8.c(n8, fragment, (String)object);
            ((w)object).l();
        }
    }

    private final void initViewModel() {
        Object object = new v0(this);
        object = (SubtitleDownloadViewModel)((v0)object).a(SubtitleDownloadViewModel.class);
        b0 b02 = ((SubtitleDownloadViewModel)object).h();
        Function1 function1 = new gu.c(this, (SubtitleDownloadViewModel)object);
        SubtitleMainDialog2$b subtitleMainDialog2$b = new SubtitleMainDialog2$b(function1);
        b02.j(this, subtitleMainDialog2$b);
        b02 = ((SubtitleDownloadViewModel)object).n();
        function1 = new d(this);
        subtitleMainDialog2$b = new SubtitleMainDialog2$b(function1);
        b02.j(this, subtitleMainDialog2$b);
        this.c = object;
    }

    public static /* synthetic */ Unit n0(SubtitleMainDialog2 subtitleMainDialog2, SubtitleDownloadViewModel subtitleDownloadViewModel, String string2) {
        return SubtitleMainDialog2.A0(subtitleMainDialog2, subtitleDownloadViewModel, string2);
    }

    public static /* synthetic */ void o0(SubtitleMainDialog2 subtitleMainDialog2, View view) {
        SubtitleMainDialog2.C0(subtitleMainDialog2, view);
    }

    public static /* synthetic */ Unit p0(SubtitleMainDialog2 subtitleMainDialog2, String string2) {
        return SubtitleMainDialog2.B0(subtitleMainDialog2, string2);
    }

    public static /* synthetic */ void q0(SubtitleMainDialog2 subtitleMainDialog2, View view) {
        SubtitleMainDialog2.z0(subtitleMainDialog2, view);
    }

    public static final /* synthetic */ void r0(SubtitleMainDialog2 subtitleMainDialog2, List list2) {
        subtitleMainDialog2.g = list2;
    }

    public static final /* synthetic */ void s0(SubtitleMainDialog2 subtitleMainDialog2, LocalVideoUiType localVideoUiType, Integer n8) {
        subtitleMainDialog2.H0(localVideoUiType, n8);
    }

    private final void t0() {
        boolean bl;
        Object object = this.g;
        boolean bl2 = object.isEmpty();
        if (bl2) {
            return;
        }
        object = this.getChildFragmentManager();
        Object object2 = "SELECT_AUDIO";
        if ((object = ((FragmentManager)object).k0((String)object2)) == null) {
            object = this.u0();
        }
        if (bl = ((Fragment)object).isAdded()) {
            object2 = this.getChildFragmentManager().p();
            object = ((w)object2).y((Fragment)object);
            ((w)object).l();
        } else {
            Object object3 = this.p;
            if (object3 != null) {
                object3 = this.getChildFragmentManager().p();
                int n8 = R$id.fl_audio_container;
                object = ((w)object3).c(n8, (Fragment)object, (String)object2);
                ((w)object).l();
            }
        }
    }

    private final AudioSelectListFragment u0() {
        Object object = AudioSelectListFragment.l;
        Object object2 = this.g;
        DownloadBean downloadBean = this.d;
        String string2 = this.e;
        object = ((AudioSelectListFragment$a)object).a((List)object2, downloadBean, string2);
        object2 = this.u;
        ((AudioSelectListFragment)object).j0((hu.b)object2);
        return object;
    }

    private final Fragment v0(String object) {
        block9: {
            Object object2;
            block10: {
                int bl = ((String)object).hashCode();
                switch (bl) {
                    default: {
                        break;
                    }
                    case 2039663830: {
                        object2 = "NO_SUBTITLE";
                        boolean bl3 = ((String)object).equals(object2);
                        if (!bl3) break;
                        object = NoSubtitleTipFragment.j;
                        boolean bl2 = this.l;
                        Object localVideoUiType = SubtitleSearchHelper.c.a();
                        Object n8 = this.d;
                        localVideoUiType = ((SubtitleSearchHelper)localVideoUiType).e((DownloadBean)n8);
                        n8 = this.e;
                        object = ((NoSubtitleTipFragment$a)object).a(bl2, (String)localVideoUiType, (String)n8);
                        break block9;
                    }
                    case 1814388055: {
                        object2 = "SUBTITLE_OPTIONS";
                        boolean bl4 = ((String)object).equals(object2);
                        if (!bl4) break;
                        object2 = SubtitleOptionsFragment.m;
                        LocalVideoUiType object8 = this.m;
                        Integer string3 = this.n;
                        object = this.u;
                        Object string4 = null;
                        if (object != null) {
                            object = object.e();
                        } else {
                            bl4 = false;
                            object = null;
                        }
                        Object object3 = this.u;
                        object3 = object3 != null ? object3.a() : null;
                        Object object4 = this.u;
                        object4 = object4 != null ? object4.getSubtitleViewGroup() : null;
                        hu.b b9 = this.u;
                        if (b9 != null) {
                            string4 = b9.i();
                        }
                        b9 = string4;
                        String string2 = this.e;
                        string4 = object;
                        object = ((SubtitleOptionsFragment$a)object2).a(object8, string3, (SimpleSubtitleView)object, (SimpleSubtitleView)object3, (ViewGroup)object4, (f)((Object)b9), string2);
                        break block9;
                    }
                    case 767768588: {
                        object2 = "SUBTITLE_SYNC_ADJUST";
                        boolean bl5 = ((String)object).equals(object2);
                        if (!bl5) break;
                        object = new SubtitleSyncAdjustFragment();
                        object2 = this.u;
                        ((SubtitleSyncAdjustFragment)object).m0((hu.b)object2);
                        break block9;
                    }
                    case -1109352453: {
                        object2 = "SELECT_SUBTITLE";
                        boolean bl3 = ((String)object).equals(object2);
                        if (bl3) break block10;
                    }
                }
                object = SubtitleSearchDownloadFragment.p;
                object2 = this.j;
                Object object5 = this.d;
                String downloadBean = this.e;
                object = ((SubtitleSearchDownloadFragment$a)object).a((String)object2, (DownloadBean)object5, downloadBean);
                object2 = this.k;
                object5 = this.v;
                ((SubtitleSearchDownloadFragment)object).z0((Function1)object2, (String)object5);
                break block9;
            }
            object = SubtitleSelectListFragment.o;
            object2 = this.h;
            boolean bl = this.f;
            DownloadBean downloadBean = this.d;
            String string3 = this.e;
            object = ((SubtitleSelectListFragment$a)object).a((List)object2, bl, downloadBean, string3);
            object2 = this.u;
            ((SubtitleSelectListFragment)object).J0((hu.b)object2);
        }
        return object;
    }

    private final void w0(String object) {
        block30: {
            int n8 = ((String)object).hashCode();
            int n9 = 8;
            switch (n8) {
                default: {
                    break block30;
                }
                case 2039663830: {
                    String string2 = "NO_SUBTITLE";
                    boolean bl = ((String)object).equals(string2);
                    if (bl) break;
                    break block30;
                }
                case 1814388055: {
                    String string3 = "SUBTITLE_OPTIONS";
                    boolean bl = ((String)object).equals(string3);
                    if (bl) {
                        object = this.q;
                        if (object != null) {
                            ((View)object).setVisibility(n9);
                        }
                        if ((object = this.p) != null) {
                            ((View)object).setVisibility(n9);
                        }
                        if ((object = this.s) != null) {
                            ((View)object).setVisibility(n9);
                        }
                        if ((object = this.t) != null) {
                            ((View)object).setVisibility(n9);
                        }
                        if ((object = this.r) != null) {
                            ((View)object).setVisibility(0);
                        }
                    }
                    break block30;
                }
                case 767768588: {
                    String string4 = "SUBTITLE_SYNC_ADJUST";
                    boolean bl = ((String)object).equals(string4);
                    if (bl) {
                        object = this.q;
                        if (object != null) {
                            ((View)object).setVisibility(n9);
                        }
                        if ((object = this.p) != null) {
                            ((View)object).setVisibility(n9);
                        }
                        if ((object = this.r) != null) {
                            ((View)object).setVisibility(n9);
                        }
                        if ((object = this.s) != null) {
                            ((View)object).setVisibility(n9);
                        }
                        if ((object = this.t) != null) {
                            ((View)object).setVisibility(0);
                        }
                    }
                    break block30;
                }
                case -36909585: {
                    String string5 = "DOWNLOAD_SUBTITLE";
                    boolean bl = ((String)object).equals(string5);
                    if (bl) {
                        object = this.q;
                        if (object != null) {
                            ((View)object).setVisibility(n9);
                        }
                        if ((object = this.p) != null) {
                            ((View)object).setVisibility(n9);
                        }
                        if ((object = this.r) != null) {
                            ((View)object).setVisibility(n9);
                        }
                        if ((object = this.t) != null) {
                            ((View)object).setVisibility(n9);
                        }
                        if ((object = this.s) != null) {
                            ((View)object).setVisibility(0);
                        }
                    }
                    break block30;
                }
                case -1109352453: {
                    String string6 = "SELECT_SUBTITLE";
                    boolean bl = ((String)object).equals(string6);
                    if (!bl) break block30;
                }
            }
            if ((object = this.q) != null) {
                ((View)object).setVisibility(0);
            }
            if ((object = this.p) != null) {
                ((View)object).setVisibility(0);
            }
            if ((object = this.r) != null) {
                ((View)object).setVisibility(n9);
            }
            if ((object = this.s) != null) {
                ((View)object).setVisibility(n9);
            }
            if ((object = this.t) != null) {
                ((View)object).setVisibility(n9);
            }
        }
    }

    private final void x0() {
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

    private final void y0(View object) {
        boolean bl = this.f;
        if (!bl) {
            object = fu.a.a((View)object);
            Intrinsics.g(object, "bind(...)");
            object = ((fu.a)object).h;
            b b9 = new b(this);
            ((View)object).setOnClickListener(b9);
        }
        object = this.o;
        this.K0((String)object);
        this.v = object = this.o;
    }

    private static final void z0(SubtitleMainDialog2 subtitleMainDialog2, View view) {
        subtitleMainDialog2.dismissAllowingStateLoss();
    }

    public final void F0(hu.b b9) {
        this.u = b9;
    }

    public final void G0(DownloadBean downloadBean) {
        this.d = downloadBean;
        this.E0();
    }

    public final void I0(boolean bl, List collection) {
        Intrinsics.h(collection, "list");
        this.i = bl;
        this.h.clear();
        List list2 = this.h;
        collection = collection;
        list2.addAll(collection);
    }

    public final void J0(Function1 function1) {
        this.k = function1;
    }

    /*
     * WARNING - void declaration
     */
    public void onCreate(Bundle object) {
        void var3_5;
        String string2;
        super.onCreate((Bundle)object);
        if (object != null) {
            string2 = "KEY_SAVE_INSTANCE";
            boolean n8 = ((BaseBundle)object).getBoolean(string2);
        } else {
            boolean bl = false;
            object = null;
        }
        if (var3_5 != false) {
            this.dismissAllowingStateLoss();
            return;
        }
        object = this.getArguments();
        if (object != null) {
            boolean bl;
            string2 = ((BaseBundle)object).getString("EXTRA_FRAGMENT_TYPE", "SELECT_SUBTITLE");
            Intrinsics.g(string2, "getString(...)");
            this.o = string2;
            this.f = bl = ((BaseBundle)object).getBoolean("EXTRA_IS_LAND", false);
            boolean bl2 = true;
            this.l = bl = ((BaseBundle)object).getBoolean("KEY_VIDEO_START_CHECK", bl2);
            string2 = "KEY_PAGE_NAME";
            String string3 = "";
            this.e = object = ((BaseBundle)object).getString(string2, string3);
        }
        int n8 = R$style.DownloadBottomDialogTheme;
        this.setStyle(0, n8);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle object) {
        object = "inflater";
        Intrinsics.h(layoutInflater, (String)object);
        int n8 = this.f;
        n8 = n8 != 0 ? R$layout.dialog_subtitle_main_land : R$layout.dialog_subtitle_main_portrait;
        return layoutInflater.inflate(n8, viewGroup, false);
    }

    public void onDismiss(DialogInterface object) {
        boolean bl;
        Intrinsics.h(object, "dialog");
        super.onDismiss((DialogInterface)object);
        object = this.getChildFragmentManager().y0();
        Object object2 = "getFragments(...)";
        Intrinsics.g(object, (String)object2);
        object = object.iterator();
        while (bl = object.hasNext()) {
            object2 = (Fragment)object.next();
            boolean bl2 = object2 instanceof SubtitleBaseFragment;
            if (!bl2) continue;
            object2 = (SubtitleBaseFragment)object2;
            ((SubtitleBaseFragment)object2).d0();
        }
        object = this.w;
        this.D0((DubsInfo)object);
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("KEY_SAVE_INSTANCE", true);
    }

    public void onViewCreated(View view, Bundle object) {
        int n8;
        Object object2 = "view";
        Intrinsics.h(view, (String)object2);
        super.onViewCreated(view, (Bundle)object);
        object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            int n9 = this.f;
            n9 = n9 != 0 ? ((n9 = jg.c.f()) != 0 ? com.tn.lib.widget.R$style.ActionSheetDialogLeft : com.tn.lib.widget.R$style.ActionSheetDialogRight) : R$style.BottomShowAnimation;
            ((Window)object).setWindowAnimations(n9);
            n9 = this.f ? 1 : 0;
            n9 = n9 != 0 ? ((n9 = (int)(jg.c.f() ? 1 : 0)) != 0 ? 0x800003 : 0x800005) : 80;
            ((Window)object).setGravity(n9);
            ((Window)object).setDimAmount(0.0f);
            n9 = 0;
            ((Window)object).setBackgroundDrawable(null);
            object2 = this.getActivity();
            if (object2 != null) {
                n9 = com.blankj.utilcode.util.d.d((Activity)object2) ? 1 : 0;
                if (n9 != 0) {
                    n9 = com.blankj.utilcode.util.d.a();
                } else {
                    n9 = 0;
                    object2 = null;
                }
                int n10 = this.f;
                int n11 = -1;
                if (n10 != 0) {
                    n10 = n11;
                } else {
                    n10 = y.c();
                    int n12 = com.blankj.utilcode.util.d.c();
                    n10 = n10 - n12 - n9;
                }
                ((Window)object).setLayout(n11, n10);
            }
            if ((n8 = (int)(this.f ? 1 : 0)) != 0) {
                object = ImmersionBar.with(this);
                object2 = BarHide.FLAG_HIDE_BAR;
                ((ImmersionBar)object).hideBar((BarHide)((Object)object2));
                ((ImmersionBar)object).init();
            }
        }
        if ((object = view.findViewById(n8 = R$id.space)) != null) {
            object2 = new gu.a(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        n8 = R$id.fl_audio_container;
        this.p = object = (FrameLayout)view.findViewById(n8);
        n8 = R$id.fl_subtitle_container;
        this.q = object = (FrameLayout)view.findViewById(n8);
        n8 = R$id.flStyleContainer;
        this.r = object = (FrameLayout)view.findViewById(n8);
        n8 = R$id.flSearchContainer;
        this.s = object = (FrameLayout)view.findViewById(n8);
        n8 = R$id.flSyncAdjustContainer;
        this.t = object = (FrameLayout)view.findViewById(n8);
        this.initViewModel();
        this.y0(view);
    }
}

