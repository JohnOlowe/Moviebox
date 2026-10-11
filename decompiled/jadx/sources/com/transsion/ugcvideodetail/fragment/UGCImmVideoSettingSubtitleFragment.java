package com.transsion.ugcvideodetail.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.ugcvideodetail.adapter.e;
import com.transsion.ugcvideodetail.hepler.subtitle.a;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import hj.i;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import qv.h;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0004R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R0\u0010+\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u0005\u0018\u00010#8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R*\u00103\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010,8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/transsion/ugcvideodetail/fragment/UGCImmVideoSettingSubtitleFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lqv/h;", "<init>", "()V", "", "d0", "Landroid/view/LayoutInflater;", "inflater", "c0", "(Landroid/view/LayoutInflater;)Lqv/h;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "initData", "initListener", "lazyLoadData", "Lcom/transsion/ugcvideodetail/viewmodel/UGCImmVideoDetailViewModel;", "a", "Lkotlin/Lazy;", "getViewModel", "()Lcom/transsion/ugcvideodetail/viewmodel/UGCImmVideoDetailViewModel;", "viewModel", "Lcom/transsion/ugcvideodetail/hepler/subtitle/a;", "b", "b0", "()Lcom/transsion/ugcvideodetail/hepler/subtitle/a;", "subtitleViewModel", "Lcom/transsion/ugcvideodetail/adapter/e;", "c", "Lcom/transsion/ugcvideodetail/adapter/e;", "subtitleAdapter", "Lkotlin/Function1;", "Leu/a;", "d", "Lkotlin/jvm/functions/Function1;", "getOnSubtitleSelected", "()Lkotlin/jvm/functions/Function1;", "g0", "(Lkotlin/jvm/functions/Function1;)V", "onSubtitleSelected", "Lkotlin/Function0;", "e", "Lkotlin/jvm/functions/Function0;", "getOnBackClick", "()Lkotlin/jvm/functions/Function0;", "f0", "(Lkotlin/jvm/functions/Function0;)V", "onBackClick", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class UGCImmVideoSettingSubtitleFragment extends BaseFragment<h> {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f68239a = FragmentViewModelLazyKt.a(this, Reflection.b(UGCImmVideoDetailViewModel.class), new UGCImmVideoSettingSubtitleFragment$special$$inlined$activityViewModels$default$1(this), new UGCImmVideoSettingSubtitleFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f68240b = FragmentViewModelLazyKt.a(this, Reflection.b(a.class), new UGCImmVideoSettingSubtitleFragment$special$$inlined$activityViewModels$default$3(this), new UGCImmVideoSettingSubtitleFragment$special$$inlined$activityViewModels$default$4(this));

    /* renamed from: c  reason: collision with root package name */
    private e f68241c;

    /* renamed from: d  reason: collision with root package name */
    private Function1 f68242d;

    /* renamed from: e  reason: collision with root package name */
    private Function0 f68243e;

    private final a b0() {
        return (a) this.f68240b.getValue();
    }

    private final void d0() {
        RecyclerView recyclerView;
        String str;
        SubtitleDownloadTable b11;
        RecyclerView recyclerView2;
        List list = (List) b0().d().f();
        if (list != null) {
            h hVar = (h) getMViewBinding();
            int i11 = 0;
            if (!(hVar == null || (recyclerView2 = hVar.f76834b) == null)) {
                recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext(), 1, false));
            }
            eu.a aVar = (eu.a) b0().c().f();
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    i11 = -1;
                    break;
                }
                String id2 = ((eu.a) it.next()).b().getId();
                if (aVar == null || (b11 = aVar.b()) == null) {
                    str = null;
                } else {
                    str = b11.getId();
                }
                if (Intrinsics.c(id2, str)) {
                    break;
                }
                i11++;
            }
            e eVar = new e(list);
            if (i11 >= 0) {
                eVar.D1(i11);
            }
            eVar.w1(new e0(list, this));
            this.f68241c = eVar;
            h hVar2 = (h) getMViewBinding();
            if (hVar2 != null && (recyclerView = hVar2.f76834b) != null) {
                recyclerView.setAdapter(this.f68241c);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void e0(List list, UGCImmVideoSettingSubtitleFragment uGCImmVideoSettingSubtitleFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        e eVar;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (baseQuickAdapter instanceof e) {
            eVar = (e) baseQuickAdapter;
        } else {
            eVar = null;
        }
        if (eVar != null) {
            eVar.D1(i11);
        }
        eu.a aVar = (eu.a) list.get(i11);
        i.f61672a.p("/ugc_video/immersive_detail", MapsKt.l(TuplesKt.a("dialog_name", "half_screen"), TuplesKt.a("module_name", "subtitle"), TuplesKt.a(NativeComponentConstants.KEY_COMPONENT_TYPE, aVar.b().getLanName())));
        Function1 function1 = uGCImmVideoSettingSubtitleFragment.f68242d;
        if (function1 != null) {
            function1.invoke(aVar);
        }
        Function0 function0 = uGCImmVideoSettingSubtitleFragment.f68243e;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* renamed from: c0 */
    public h getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        h c11 = h.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final void f0(Function0 function0) {
        this.f68243e = function0;
    }

    public final void g0(Function1 function1) {
        this.f68242d = function1;
    }

    public void initData(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        d0();
    }

    public void initListener() {
    }

    public void lazyLoadData() {
    }
}
