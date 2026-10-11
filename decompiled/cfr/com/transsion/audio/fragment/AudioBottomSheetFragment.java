/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.fragment;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.therouter.TheRouter;
import com.tn.lib.view.GradientLinePagerIndicator;
import com.transsion.audio.R$layout;
import com.transsion.audio.R$string;
import com.transsion.audio.adapter.dialog.ClearTipsDialog;
import com.transsion.audio.fragment.AudioBottomSheetFragment$a;
import com.transsion.audio.fragment.AudioBottomSheetFragment$b;
import com.transsion.audio.fragment.AudioBottomSheetFragment$c;
import com.transsion.audio.fragment.AudioBottomSheetFragment$d;
import com.transsion.audio.fragment.AudioBottomSheetFragment$e;
import com.transsion.audio.fragment.AudioBottomSheetFragment$f;
import com.transsion.audio.fragment.AudioBottomSheetFragment$special$$inlined$viewModels$default$1;
import com.transsion.audio.fragment.AudioBottomSheetFragment$special$$inlined$viewModels$default$2;
import com.transsion.audio.fragment.AudioBottomSheetFragment$special$$inlined$viewModels$default$3;
import com.transsion.audio.fragment.RecentListFragment;
import com.transsion.audio.fragment.SubjectListFragment;
import com.transsion.audio.fragment.a;
import com.transsion.audio.fragment.b;
import com.transsion.audio.fragment.c;
import com.transsion.audio.fragment.d;
import com.transsion.audio.viewmodel.HistoryListManager;
import com.transsion.audio.viewmodel.SubjectListViewModel;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.widget.RoomSimplePagerTitleView;
import com.transsion.room.api.IAudioApi;
import com.transsnet.downloader.bean.DownloadListBean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;

public final class AudioBottomSheetFragment
extends BaseDialog {
    public static final AudioBottomSheetFragment$a n;
    private int c;
    private GradientLinePagerIndicator d;
    private CommonNavigator e;
    private SubjectListFragment f;
    private RecentListFragment g;
    private bj.a h;
    private String[] i;
    private RoomSimplePagerTitleView[] j;
    private com.transsion.audio.adapter.c k;
    private final Lazy l;
    private final Lazy m;

    static {
        AudioBottomSheetFragment$a audioBottomSheetFragment$a;
        n = audioBottomSheetFragment$a = new AudioBottomSheetFragment$a(null);
    }

    public AudioBottomSheetFragment() {
        int n8 = R$layout.fragment_bottom_dialog_audio;
        super(n8);
        Object object = new AudioBottomSheetFragment$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(SubjectListViewModel.class);
        AudioBottomSheetFragment$special$$inlined$viewModels$default$2 audioBottomSheetFragment$special$$inlined$viewModels$default$2 = new AudioBottomSheetFragment$special$$inlined$viewModels$default$2((Function0)object);
        AudioBottomSheetFragment$special$$inlined$viewModels$default$3 audioBottomSheetFragment$special$$inlined$viewModels$default$3 = new AudioBottomSheetFragment$special$$inlined$viewModels$default$3((Function0)object, this);
        this.l = object = FragmentViewModelLazyKt.a(this, kClass, audioBottomSheetFragment$special$$inlined$viewModels$default$2, audioBottomSheetFragment$special$$inlined$viewModels$default$3);
        object = new d();
        this.m = object = LazyKt.b((Function0)object);
    }

    public static final /* synthetic */ void A0(AudioBottomSheetFragment audioBottomSheetFragment, RecentListFragment recentListFragment) {
        audioBottomSheetFragment.g = recentListFragment;
    }

    public static final /* synthetic */ void B0(AudioBottomSheetFragment audioBottomSheetFragment, SubjectListFragment subjectListFragment) {
        audioBottomSheetFragment.f = subjectListFragment;
    }

    private final void C0() {
        Object object = this.requireContext();
        Object object2 = new CommonNavigator((Context)object);
        this.e = object2;
        object = new AudioBottomSheetFragment$b(this);
        ((CommonNavigator)object2).setAdapter((j00.a)object);
        object2 = this.h;
        if (object2 != null && (object2 = ((bj.a)object2).e) != null) {
            object = this.e;
            ((MagicIndicator)object2).setNavigator((h00.a)object);
        }
        if ((object2 = this.h) != null && (object2 = ((bj.a)object2).g) != null) {
            object = new AudioBottomSheetFragment$c(this);
            ((ViewPager2)object2).registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object);
        }
    }

    private final void E0() {
        b0 b02 = HistoryListManager.e.b().v();
        c c9 = new c(this);
        AudioBottomSheetFragment$f audioBottomSheetFragment$f = new AudioBottomSheetFragment$f(c9);
        b02.j(this, audioBottomSheetFragment$f);
    }

    private static final Unit F0(AudioBottomSheetFragment audioBottomSheetFragment, DownloadListBean downloadListBean) {
        audioBottomSheetFragment.G0(downloadListBean);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void G0(DownloadListBean object) {
        int n8 = 0;
        Object object2 = null;
        CharSequence charSequence = object != null ? ((DownloadListBean)object).getSubjectTitle() : null;
        Integer n9 = object != null ? ((DownloadListBean)object).getTotalEpisode() : null;
        String string2 = object != null ? ((DownloadListBean)object).getSubjectId() : null;
        int n10 = 1;
        int n11 = 0;
        if (object != null) {
            int n12;
            int n13 = 2;
            object = new String[n13];
            this.i = object;
            if (charSequence != null && (n13 = ((String)charSequence).length()) > (n12 = 27)) {
                object = ((String)charSequence).substring(0, n12);
                Intrinsics.g(object, "substring(...)");
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append((String)object);
                object = "...";
                ((StringBuilder)charSequence).append((String)object);
                charSequence = ((StringBuilder)charSequence).toString();
            }
            if (n9 != null) {
                n13 = n9;
                if (n13 > 0) {
                    object2 = new StringBuilder();
                    ((StringBuilder)object2).append((Object)charSequence);
                    charSequence = "(";
                    ((StringBuilder)object2).append((String)charSequence);
                    ((StringBuilder)object2).append(n13);
                    ((StringBuilder)object2).append(")");
                    object = ((StringBuilder)object2).toString();
                } else {
                    object = String.valueOf(charSequence);
                }
                object2 = object;
            }
            if ((object = this.i) != null) {
                object[0] = object2;
            }
            if (object != null) {
                n8 = R$string.str_recently;
                object[n10] = object2 = this.getString(n8);
            }
        } else {
            object = new String[n10];
            this.i = object;
            n8 = R$string.str_recently;
            object[0] = object2 = this.getString(n8);
        }
        if ((object = this.i) != null) {
            n11 = ((Object)object).length;
        }
        object = new RoomSimplePagerTitleView[n11];
        this.j = object;
        object = this.h;
        if (object != null && (object = ((bj.a)object).g) != null) {
            object2 = new AudioBottomSheetFragment$d(this, string2);
            ((ViewPager2)object).setAdapter((RecyclerView$Adapter)object2);
        }
        this.C0();
    }

    private final void H0(View object) {
        View.OnClickListener onClickListener;
        this.h = object = bj.a.a((View)object);
        if (object != null && (object = ((bj.a)object).b) != null) {
            onClickListener = new a(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = this.h) != null && (object = ((bj.a)object).f) != null) {
            onClickListener = new b(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    private static final void I0(AudioBottomSheetFragment audioBottomSheetFragment, View object) {
        object = ClearTipsDialog.g.a();
        Object object2 = audioBottomSheetFragment.getChildFragmentManager();
        Intrinsics.g(object2, "getChildFragmentManager(...)");
        ((BaseDialog)object).show((FragmentManager)object2, "dialog");
        object2 = new AudioBottomSheetFragment$e((ClearTipsDialog)object, audioBottomSheetFragment);
        ((ClearTipsDialog)object).s0((aj.a)object2);
    }

    private static final void J0(AudioBottomSheetFragment audioBottomSheetFragment, View view) {
        audioBottomSheetFragment.dismissAllowingStateLoss();
    }

    private static final IAudioApi mAudioApi_delegate$lambda$0() {
        Object[] objectArray = new Object[]{};
        return (IAudioApi)TheRouter.d(IAudioApi.class, objectArray);
    }

    public static /* synthetic */ void n0(AudioBottomSheetFragment audioBottomSheetFragment, View view) {
        AudioBottomSheetFragment.J0(audioBottomSheetFragment, view);
    }

    public static /* synthetic */ Unit o0(AudioBottomSheetFragment audioBottomSheetFragment, DownloadListBean downloadListBean) {
        return AudioBottomSheetFragment.F0(audioBottomSheetFragment, downloadListBean);
    }

    public static /* synthetic */ void p0(AudioBottomSheetFragment audioBottomSheetFragment, View view) {
        AudioBottomSheetFragment.I0(audioBottomSheetFragment, view);
    }

    public static /* synthetic */ IAudioApi q0() {
        return AudioBottomSheetFragment.mAudioApi_delegate$lambda$0();
    }

    public static final /* synthetic */ GradientLinePagerIndicator r0(AudioBottomSheetFragment audioBottomSheetFragment) {
        return audioBottomSheetFragment.d;
    }

    public static final /* synthetic */ com.transsion.audio.adapter.c s0(AudioBottomSheetFragment audioBottomSheetFragment) {
        return audioBottomSheetFragment.k;
    }

    public static final /* synthetic */ bj.a t0(AudioBottomSheetFragment audioBottomSheetFragment) {
        return audioBottomSheetFragment.h;
    }

    public static final /* synthetic */ RecentListFragment u0(AudioBottomSheetFragment audioBottomSheetFragment) {
        return audioBottomSheetFragment.g;
    }

    public static final /* synthetic */ SubjectListFragment v0(AudioBottomSheetFragment audioBottomSheetFragment) {
        return audioBottomSheetFragment.f;
    }

    public static final /* synthetic */ String[] w0(AudioBottomSheetFragment audioBottomSheetFragment) {
        return audioBottomSheetFragment.i;
    }

    public static final /* synthetic */ RoomSimplePagerTitleView[] x0(AudioBottomSheetFragment audioBottomSheetFragment) {
        return audioBottomSheetFragment.j;
    }

    public static final /* synthetic */ void y0(AudioBottomSheetFragment audioBottomSheetFragment, GradientLinePagerIndicator gradientLinePagerIndicator) {
        audioBottomSheetFragment.d = gradientLinePagerIndicator;
    }

    public static final /* synthetic */ void z0(AudioBottomSheetFragment audioBottomSheetFragment, int n8) {
        audioBottomSheetFragment.c = n8;
    }

    public final int D0() {
        int n8 = this.getResources().getDisplayMetrics().heightPixels;
        int n9 = n8 / 3;
        return n8 - n9;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BottomDialogTheme;
        this.setStyle(0, n8);
    }

    public Dialog onCreateDialog(Bundle object) {
        int n8;
        object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        int n9 = this.getTheme();
        com.google.android.material.bottomsheet.c c9 = new com.google.android.material.bottomsheet.c((Context)object, n9);
        Window window = c9.getWindow();
        if (window != null) {
            n8 = R$style.BaseBottomDialogAnimation;
            window.setWindowAnimations(n8);
        }
        if ((window = c9.getWindow()) != null) {
            int n10;
            window.setGravity(80);
            n8 = 0x3F000000;
            float f9 = 0.5f;
            window.setDimAmount(f9);
            WindowManager.LayoutParams layoutParams = window.getAttributes();
            if (layoutParams == null) {
                layoutParams = new WindowManager.LayoutParams();
            }
            com.transsion.baseui.util.a a9 = com.transsion.baseui.util.a.a;
            layoutParams.width = n10 = a9.b((Context)object);
            layoutParams.height = n10 = this.D0();
            n10 = 0;
            object = null;
            window.setBackgroundDrawable(null);
            window.setAttributes(layoutParams);
        }
        return c9;
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.H0(view);
        this.E0();
    }
}

