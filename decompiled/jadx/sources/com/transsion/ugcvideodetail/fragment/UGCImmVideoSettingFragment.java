package com.transsion.ugcvideodetail.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.noober.background.view.BLConstraintLayout;
import com.tn.lib.view.SwitchButton;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.ugcvideodetail.adapter.d;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream;
import com.transsion.ugcvideodetail.dialog.UGCImmVideoSettingDialog;
import com.transsion.ugcvideodetail.hepler.subtitle.a;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import hj.i;
import ig.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import qv.g;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u0004R\u001b\u0010#\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8BX\u0002¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010'R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020*0)8\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001c\u00101\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010,R\u001c\u00103\u001a\b\u0012\u0004\u0012\u00020\u00070.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010,R\u0016\u00106\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R0\u0010B\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u0005\u0018\u00010;8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR0\u0010F\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0005\u0018\u00010;8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bC\u0010=\u001a\u0004\bD\u0010?\"\u0004\bE\u0010AR*\u0010N\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010G8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR*\u0010R\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010G8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bO\u0010I\u001a\u0004\bP\u0010K\"\u0004\bQ\u0010MR0\u0010W\u001a\u0010\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020\u0005\u0018\u00010;8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bT\u0010=\u001a\u0004\bU\u0010?\"\u0004\bV\u0010A¨\u0006X"}, d2 = {"Lcom/transsion/ugcvideodetail/fragment/UGCImmVideoSettingFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lqv/g;", "<init>", "()V", "", "u0", "", "index", "J0", "(I)V", "D0", "s0", "B0", "q0", "o0", "k0", "Landroid/view/LayoutInflater;", "inflater", "m0", "(Landroid/view/LayoutInflater;)Lqv/g;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "initData", "initListener", "lazyLoadData", "Lcom/transsion/ugcvideodetail/viewmodel/UGCImmVideoDetailViewModel;", "a", "Lkotlin/Lazy;", "n0", "()Lcom/transsion/ugcvideodetail/viewmodel/UGCImmVideoDetailViewModel;", "viewModel", "Lcom/transsion/ugcvideodetail/hepler/subtitle/a;", "b", "l0", "()Lcom/transsion/ugcvideodetail/hepler/subtitle/a;", "subtitleViewModel", "", "", "c", "Ljava/util/List;", "speedOptions", "", "", "d", "qualityOptions", "e", "qualityOptionsOrigin", "f", "I", "selectedQualityIndex", "Lcom/transsion/ugcvideodetail/adapter/d;", "g", "Lcom/transsion/ugcvideodetail/adapter/d;", "qualityAdapter", "Lkotlin/Function1;", "h", "Lkotlin/jvm/functions/Function1;", "getOnSpeedSelected", "()Lkotlin/jvm/functions/Function1;", "H0", "(Lkotlin/jvm/functions/Function1;)V", "onSpeedSelected", "i", "getOnQualitySelected", "G0", "onQualitySelected", "Lkotlin/Function0;", "j", "Lkotlin/jvm/functions/Function0;", "getOnSubtitleClick", "()Lkotlin/jvm/functions/Function0;", "I0", "(Lkotlin/jvm/functions/Function0;)V", "onSubtitleClick", "k", "getOnCleanModeClick", "F0", "onCleanModeClick", "", "l", "getOnAutoplayChanged", "E0", "onAutoplayChanged", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class UGCImmVideoSettingFragment extends BaseFragment<g> {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f68227a = FragmentViewModelLazyKt.a(this, Reflection.b(UGCImmVideoDetailViewModel.class), new UGCImmVideoSettingFragment$special$$inlined$activityViewModels$default$1(this), new UGCImmVideoSettingFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f68228b = FragmentViewModelLazyKt.a(this, Reflection.b(a.class), new UGCImmVideoSettingFragment$special$$inlined$activityViewModels$default$3(this), new UGCImmVideoSettingFragment$special$$inlined$activityViewModels$default$4(this));

    /* renamed from: c  reason: collision with root package name */
    private final List f68229c = CollectionsKt.o(Float.valueOf(0.5f), Float.valueOf(0.75f), Float.valueOf(1.0f), Float.valueOf(1.25f), Float.valueOf(1.5f), Float.valueOf(2.0f));

    /* renamed from: d  reason: collision with root package name */
    private List f68230d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private List f68231e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private int f68232f;

    /* renamed from: g  reason: collision with root package name */
    private d f68233g;

    /* renamed from: h  reason: collision with root package name */
    private Function1 f68234h;

    /* renamed from: i  reason: collision with root package name */
    private Function1 f68235i;

    /* renamed from: j  reason: collision with root package name */
    private Function0 f68236j;

    /* renamed from: k  reason: collision with root package name */
    private Function0 f68237k;

    /* renamed from: l  reason: collision with root package name */
    private Function1 f68238l;

    /* access modifiers changed from: private */
    public static final void A0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, View view) {
        uGCImmVideoSettingFragment.D0(5);
    }

    private final void B0() {
        BLConstraintLayout bLConstraintLayout;
        g gVar = (g) getMViewBinding();
        if (gVar != null && (bLConstraintLayout = gVar.f76812f) != null) {
            bLConstraintLayout.setOnClickListener(new d0(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void C0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, View view) {
        UGCImmVideoSettingDialog uGCImmVideoSettingDialog;
        i.f61672a.p("/ugc_video/immersive_detail", MapsKt.l(TuplesKt.a("dialog_name", "half_screen"), TuplesKt.a("module_name", "subtitle")));
        Fragment parentFragment = uGCImmVideoSettingFragment.getParentFragment();
        if (parentFragment instanceof UGCImmVideoSettingDialog) {
            uGCImmVideoSettingDialog = (UGCImmVideoSettingDialog) parentFragment;
        } else {
            uGCImmVideoSettingDialog = null;
        }
        if (uGCImmVideoSettingDialog != null) {
            uGCImmVideoSettingDialog.x0();
        }
        Function0 function0 = uGCImmVideoSettingFragment.f68236j;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void D0(int i11) {
        J0(i11);
        float floatValue = ((Number) this.f68229c.get(i11)).floatValue();
        i.f61672a.p("/ugc_video/immersive_detail", MapsKt.l(TuplesKt.a("dialog_name", "half_screen"), TuplesKt.a("module_name", "speed"), TuplesKt.a(NativeComponentConstants.KEY_COMPONENT_TYPE, String.valueOf(floatValue))));
        b.f1681a.b().putFloat("KEY_UGC_IMM_VIDEO_SPEED", floatValue);
        Function1 function1 = this.f68234h;
        if (function1 != null) {
            function1.invoke(this.f68229c.get(i11));
        }
        k0();
    }

    private final void J0(int i11) {
        GradientTextView gradientTextView;
        GradientTextView gradientTextView2;
        GradientTextView gradientTextView3;
        GradientTextView gradientTextView4;
        GradientTextView gradientTextView5;
        int i12 = 0;
        if (i11 >= 0 && i11 < this.f68229c.size()) {
            g gVar = (g) getMViewBinding();
            GradientTextView gradientTextView6 = null;
            if (gVar != null) {
                gradientTextView = gVar.f76825s;
            } else {
                gradientTextView = null;
            }
            g gVar2 = (g) getMViewBinding();
            if (gVar2 != null) {
                gradientTextView2 = gVar2.f76826t;
            } else {
                gradientTextView2 = null;
            }
            g gVar3 = (g) getMViewBinding();
            if (gVar3 != null) {
                gradientTextView3 = gVar3.f76827u;
            } else {
                gradientTextView3 = null;
            }
            g gVar4 = (g) getMViewBinding();
            if (gVar4 != null) {
                gradientTextView4 = gVar4.f76828v;
            } else {
                gradientTextView4 = null;
            }
            g gVar5 = (g) getMViewBinding();
            if (gVar5 != null) {
                gradientTextView5 = gVar5.f76829w;
            } else {
                gradientTextView5 = null;
            }
            g gVar6 = (g) getMViewBinding();
            if (gVar6 != null) {
                gradientTextView6 = gVar6.f76830x;
            }
            List o11 = CollectionsKt.o(gradientTextView, gradientTextView2, gradientTextView3, gradientTextView4, gradientTextView5, gradientTextView6);
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            int color = androidx.core.content.b.getColor(requireContext, R$color.brand_new_gradient_start);
            int color2 = androidx.core.content.b.getColor(requireContext, R$color.brand_new_gradient_center);
            int color3 = androidx.core.content.b.getColor(requireContext, R$color.brand_new_gradient_end);
            int color4 = androidx.core.content.b.getColor(requireContext, R$color.text_03);
            for (Object next : o11) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.u();
                }
                GradientTextView gradientTextView7 = (GradientTextView) next;
                if (i12 == i11) {
                    if (gradientTextView7 != null) {
                        gradientTextView7.setGradientColors(color, color2, color3);
                    }
                } else if (gradientTextView7 != null) {
                    gradientTextView7.setGradientColors(color4, color4, color4);
                }
                i12 = i13;
            }
        }
    }

    private final void k0() {
        UGCImmVideoSettingDialog uGCImmVideoSettingDialog;
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof UGCImmVideoSettingDialog) {
            uGCImmVideoSettingDialog = (UGCImmVideoSettingDialog) parentFragment;
        } else {
            uGCImmVideoSettingDialog = null;
        }
        if (uGCImmVideoSettingDialog != null) {
            uGCImmVideoSettingDialog.dismissAllowingStateLoss();
        }
    }

    private final a l0() {
        return (a) this.f68228b.getValue();
    }

    private final UGCImmVideoDetailViewModel n0() {
        return (UGCImmVideoDetailViewModel) this.f68227a.getValue();
    }

    private final void o0() {
        SwitchButton switchButton;
        g gVar = (g) getMViewBinding();
        if (gVar != null && (switchButton = gVar.f76821o) != null) {
            switchButton.setChecked(b.f1681a.b().getBoolean("KEY_UGC_IMM_VIDEO_AUTO_PLAY", false));
            switchButton.setOnCheckedChangeListener(new w(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void p0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, SwitchButton switchButton, boolean z10) {
        i.f61672a.p("/ugc_video/immersive_detail", MapsKt.l(TuplesKt.a("dialog_name", "half_screen"), TuplesKt.a("module_name", "auto_play")));
        b.f1681a.b().putBoolean("KEY_UGC_IMM_VIDEO_AUTO_PLAY", z10);
        Function1 function1 = uGCImmVideoSettingFragment.f68238l;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z10));
        }
    }

    private final void q0() {
        BLConstraintLayout bLConstraintLayout;
        g gVar = (g) getMViewBinding();
        if (gVar != null && (bLConstraintLayout = gVar.f76809c) != null) {
            bLConstraintLayout.setOnClickListener(new v(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void r0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, View view) {
        i.f61672a.p("/ugc_video/immersive_detail", MapsKt.l(TuplesKt.a("dialog_name", "half_screen"), TuplesKt.a("module_name", "clean_mode")));
        uGCImmVideoSettingFragment.k0();
        Function0 function0 = uGCImmVideoSettingFragment.f68237k;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void s0() {
        UGCVideoPlayInfo playInfo;
        List<UGCVideoPlayStream> resources;
        Integer num;
        Integer num2;
        RecyclerView recyclerView;
        boolean z10;
        BLConstraintLayout bLConstraintLayout;
        RecyclerView recyclerView2;
        g gVar = (g) getMViewBinding();
        int i11 = 0;
        if (!(gVar == null || (recyclerView2 = gVar.f76820n) == null)) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext(), 0, false));
            recyclerView2.addItemDecoration(new c(dk.a.b(28), 0));
        }
        UGCImmVideo uGCImmVideo = (UGCImmVideo) n0().L0().f();
        if (uGCImmVideo != null && (playInfo = uGCImmVideo.getPlayInfo()) != null && (resources = playInfo.getResources()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = resources.iterator();
            while (true) {
                num = null;
                if (!it.hasNext()) {
                    break;
                }
                Integer v11 = StringsKt.v(((UGCVideoPlayStream) it.next()).getResolutions());
                if (v11 != null && v11.intValue() > 0) {
                    num = v11;
                }
                if (num != null) {
                    arrayList.add(num);
                }
            }
            List H0 = CollectionsKt.H0(CollectionsKt.c0(arrayList));
            if (H0.isEmpty()) {
                g gVar2 = (g) getMViewBinding();
                if (gVar2 != null && (bLConstraintLayout = gVar2.f76810d) != null) {
                    jg.c.g(bLConstraintLayout);
                    return;
                }
                return;
            }
            this.f68230d.clear();
            this.f68231e.clear();
            List list = this.f68230d;
            Iterable<Number> iterable = H0;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.v(iterable, 10));
            for (Number intValue : iterable) {
                arrayList2.add(intValue.intValue() + "P");
            }
            list.addAll(arrayList2);
            this.f68231e.addAll(H0);
            String str = (String) n0().M0().f();
            if (str != null) {
                num2 = StringsKt.v(str);
            } else {
                num2 = null;
            }
            if (num2 != null) {
                Integer valueOf = Integer.valueOf(H0.indexOf(num2));
                if (valueOf.intValue() >= 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    num = valueOf;
                }
                if (num != null) {
                    i11 = num.intValue();
                }
            }
            this.f68232f = i11;
            d dVar = new d(CollectionsKt.U0(this.f68230d));
            dVar.D1(this.f68232f);
            dVar.w1(new u(this));
            this.f68233g = dVar;
            g gVar3 = (g) getMViewBinding();
            if (gVar3 != null && (recyclerView = gVar3.f76820n) != null) {
                recyclerView.setAdapter(this.f68233g);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void t0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        d dVar;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (baseQuickAdapter instanceof d) {
            dVar = (d) baseQuickAdapter;
        } else {
            dVar = null;
        }
        if (dVar != null) {
            dVar.D1(i11);
        }
        uGCImmVideoSettingFragment.f68232f = i11;
        int intValue = ((Number) uGCImmVideoSettingFragment.f68231e.get(i11)).intValue();
        uGCImmVideoSettingFragment.n0().M0().q(String.valueOf(((Number) uGCImmVideoSettingFragment.f68231e.get(i11)).intValue()));
        i.f61672a.p("/ugc_video/immersive_detail", MapsKt.l(TuplesKt.a("dialog_name", "half_screen"), TuplesKt.a("module_name", "quality"), TuplesKt.a(NativeComponentConstants.KEY_COMPONENT_TYPE, String.valueOf(intValue))));
        Function1 function1 = uGCImmVideoSettingFragment.f68235i;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(intValue));
        }
    }

    private final void u0() {
        GradientTextView gradientTextView;
        GradientTextView gradientTextView2;
        GradientTextView gradientTextView3;
        GradientTextView gradientTextView4;
        GradientTextView gradientTextView5;
        GradientTextView gradientTextView6;
        g gVar = (g) getMViewBinding();
        if (!(gVar == null || (gradientTextView6 = gVar.f76825s) == null)) {
            gradientTextView6.setOnClickListener(new x(this));
        }
        g gVar2 = (g) getMViewBinding();
        if (!(gVar2 == null || (gradientTextView5 = gVar2.f76826t) == null)) {
            gradientTextView5.setOnClickListener(new y(this));
        }
        g gVar3 = (g) getMViewBinding();
        if (!(gVar3 == null || (gradientTextView4 = gVar3.f76827u) == null)) {
            gradientTextView4.setOnClickListener(new z(this));
        }
        g gVar4 = (g) getMViewBinding();
        if (!(gVar4 == null || (gradientTextView3 = gVar4.f76828v) == null)) {
            gradientTextView3.setOnClickListener(new a0(this));
        }
        g gVar5 = (g) getMViewBinding();
        if (!(gVar5 == null || (gradientTextView2 = gVar5.f76829w) == null)) {
            gradientTextView2.setOnClickListener(new b0(this));
        }
        g gVar6 = (g) getMViewBinding();
        if (!(gVar6 == null || (gradientTextView = gVar6.f76830x) == null)) {
            gradientTextView.setOnClickListener(new c0(this));
        }
        float f11 = b.f1681a.b().getFloat("KEY_UGC_IMM_VIDEO_SPEED", 1.0f);
        Iterator it = this.f68229c.iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            } else if (((Number) it.next()).floatValue() == f11) {
                break;
            } else {
                i11++;
            }
        }
        J0(i11);
    }

    /* access modifiers changed from: private */
    public static final void v0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, View view) {
        uGCImmVideoSettingFragment.D0(0);
    }

    /* access modifiers changed from: private */
    public static final void w0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, View view) {
        uGCImmVideoSettingFragment.D0(1);
    }

    /* access modifiers changed from: private */
    public static final void x0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, View view) {
        uGCImmVideoSettingFragment.D0(2);
    }

    /* access modifiers changed from: private */
    public static final void y0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, View view) {
        uGCImmVideoSettingFragment.D0(3);
    }

    /* access modifiers changed from: private */
    public static final void z0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, View view) {
        uGCImmVideoSettingFragment.D0(4);
    }

    public final void E0(Function1 function1) {
        this.f68238l = function1;
    }

    public final void F0(Function0 function0) {
        this.f68237k = function0;
    }

    public final void G0(Function1 function1) {
        this.f68235i = function1;
    }

    public final void H0(Function1 function1) {
        this.f68234h = function1;
    }

    public final void I0(Function0 function0) {
        this.f68236j = function0;
    }

    public void initData(View view, Bundle bundle) {
        BLConstraintLayout bLConstraintLayout;
        BLConstraintLayout bLConstraintLayout2;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Collection collection = (Collection) l0().d().f();
        if (collection == null || collection.isEmpty()) {
            g gVar = (g) getMViewBinding();
            if (gVar != null && (bLConstraintLayout = gVar.f76812f) != null) {
                jg.c.g(bLConstraintLayout);
                return;
            }
            return;
        }
        g gVar2 = (g) getMViewBinding();
        if (gVar2 != null && (bLConstraintLayout2 = gVar2.f76812f) != null) {
            jg.c.k(bLConstraintLayout2);
        }
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        u0();
        s0();
        B0();
        q0();
        o0();
    }

    /* renamed from: m0 */
    public g getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        g c11 = g.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initListener() {
    }

    public void lazyLoadData() {
    }
}
