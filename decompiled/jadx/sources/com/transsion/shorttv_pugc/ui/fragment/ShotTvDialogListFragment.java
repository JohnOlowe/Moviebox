package com.transsion.shorttv_pugc.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.i;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.shorttv_pugc.ShorttvModel;
import com.transsion.shorttv_pugc.base.fragment.PageStatusFragment;
import com.transsion.shorttv_pugc.ui.adapter.o;
import com.transsion.shorttv_pugc.ui.dialog.ShortTvEpisodeListDialog;
import com.transsion.shorttv_pugc.ui.widget.UGCVideoDetailHorLoadMoreView;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import com.transsion.web.api.WebConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import ms.w;
import ot.b;
import r6.f;
import r6.g;

@SourceDebugExtension
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001@B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u0004R\u001b\u0010'\u001a\u00020\"8BX\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R$\u00109\u001a\u0002052\u0006\u00106\u001a\u0002058\u0006@BX\u000e¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020;8\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006A"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/fragment/ShotTvDialogListFragment;", "Lcom/transsion/shorttv_pugc/base/fragment/PageStatusFragment;", "Lms/w;", "<init>", "()V", "", "t0", "u0", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "r0", "(Landroidx/recyclerview/widget/RecyclerView;)I", "Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideo;", "item", "A0", "(Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideo;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "p0", "(Landroid/view/LayoutInflater;)Lms/w;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "initViewModel", "initListener", "retryLoadData", "Lcom/transsion/shorttv_pugc/viewmodel/ShortTvViewModel;", "i", "Lkotlin/Lazy;", "q0", "()Lcom/transsion/shorttv_pugc/viewmodel/ShortTvViewModel;", "viewModel", "Lcom/transsion/shorttv_pugc/ui/adapter/o;", "j", "Lcom/transsion/shorttv_pugc/ui/adapter/o;", "adapter", "k", "I", "startEp", "l", "endEp", "", "m", "J", "lastClickTime", "", "value", "n", "Z", "isInit", "()Z", "Lbt/b;", "o", "Lbt/b;", "exposureHelper", "p", "a", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShotTvDialogListFragment extends PageStatusFragment<w> {

    /* renamed from: p  reason: collision with root package name */
    public static final a f66391p = new a((DefaultConstructorMarker) null);

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f66392i = FragmentViewModelLazyKt.a(this, Reflection.b(ShortTvViewModel.class), new ShotTvDialogListFragment$special$$inlined$activityViewModels$default$1(this), new ShotTvDialogListFragment$special$$inlined$activityViewModels$default$2(this));
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public o f66393j;

    /* renamed from: k  reason: collision with root package name */
    private int f66394k;

    /* renamed from: l  reason: collision with root package name */
    private int f66395l;

    /* renamed from: m  reason: collision with root package name */
    private long f66396m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f66397n;

    /* renamed from: o  reason: collision with root package name */
    private final bt.b f66398o = new bt.b(0.6f, new b(this), false, 4, (DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ShotTvDialogListFragment a(IntRange intRange) {
            Intrinsics.h(intRange, "range");
            ShotTvDialogListFragment shotTvDialogListFragment = new ShotTvDialogListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("start", intRange.f());
            bundle.putInt(TtmlNode.END, intRange.h());
            shotTvDialogListFragment.setArguments(bundle);
            return shotTvDialogListFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements bt.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShotTvDialogListFragment f66399a;

        b(ShotTvDialogListFragment shotTvDialogListFragment) {
            this.f66399a = shotTvDialogListFragment;
        }

        public void a(int i11, long j11, View view) {
            List<Object> data;
            o l02 = this.f66399a.f66393j;
            if (l02 != null && (data = l02.getData()) != null) {
                ShotTvDialogListFragment shotTvDialogListFragment = this.f66399a;
                if (data.size() >= i11) {
                    ut.a aVar = ut.a.f77326a;
                    ShorttvModel.UGCVideo uGCVideo = (ShorttvModel.UGCVideo) CollectionsKt.l0(data, i11);
                    String I = shotTvDialogListFragment.q0().I();
                    if (I == null) {
                        I = "";
                    }
                    aVar.d(j11, uGCVideo, "up Next", I);
                }
            }
        }
    }

    /* compiled from: source */
    public static final class c extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LinearLayoutManager f66400a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Ref.BooleanRef f66401b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f66402c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ ShotTvDialogListFragment f66403d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Ref.BooleanRef f66404e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f66405f;

        c(LinearLayoutManager linearLayoutManager, Ref.BooleanRef booleanRef, int i11, ShotTvDialogListFragment shotTvDialogListFragment, Ref.BooleanRef booleanRef2, int i12) {
            this.f66400a = linearLayoutManager;
            this.f66401b = booleanRef;
            this.f66402c = i11;
            this.f66403d = shotTvDialogListFragment;
            this.f66404e = booleanRef2;
            this.f66405f = i12;
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            Intrinsics.h(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i11, i12);
            int itemCount = this.f66400a.getItemCount();
            int findFirstVisibleItemPosition = this.f66400a.findFirstVisibleItemPosition();
            int findLastVisibleItemPosition = this.f66400a.findLastVisibleItemPosition();
            Ref.BooleanRef booleanRef = this.f66401b;
            if (!booleanRef.element && findFirstVisibleItemPosition <= this.f66402c) {
                booleanRef.element = true;
                this.f66403d.u0();
            }
            Ref.BooleanRef booleanRef2 = this.f66404e;
            if (!booleanRef2.element && findLastVisibleItemPosition >= (itemCount - 1) - this.f66405f) {
                booleanRef2.element = true;
                this.f66403d.t0();
            }
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f66406a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f66406a = function1;
        }

        public final Function a() {
            return this.f66406a;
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
            this.f66406a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public final ShortTvViewModel q0() {
        return (ShortTvViewModel) this.f66392i.getValue();
    }

    private final int r0(RecyclerView recyclerView) {
        int a11 = yr.a.a(68);
        if (a11 > 0) {
            return recyclerView.getHeight() / a11;
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public static final Unit s0(ShotTvDialogListFragment shotTvDialogListFragment, Pair pair) {
        ArrayList arrayList;
        Integer num;
        Integer num2;
        Integer num3;
        f h02;
        g o02;
        f h03;
        f h04;
        f h05;
        g o03;
        List<Object> data;
        List<Number> i11;
        List list;
        FrameLayout frameLayout;
        Collection collection;
        g o04;
        f h06;
        f h07;
        if (pair != null) {
            if ((pair.getFirst() instanceof b.C0834b) || ((collection = (Collection) pair.getSecond()) != null && !collection.isEmpty())) {
                List list2 = (List) pair.getSecond();
                if (list2 != null) {
                    arrayList = new ArrayList();
                    for (Object next : list2) {
                        int i12 = shotTvDialogListFragment.f66394k;
                        int i13 = shotTvDialogListFragment.f66395l;
                        int ep2 = ((ShorttvModel.UGCVideo) next).getEp();
                        if (i12 <= ep2 && ep2 <= i13) {
                            arrayList.add(next);
                        }
                    }
                } else {
                    arrayList = null;
                }
                if (arrayList == null || arrayList.isEmpty()) {
                    return Unit.f74408a;
                }
                w wVar = (w) shotTvDialogListFragment.getMViewBinding();
                if (!(wVar == null || (frameLayout = wVar.f75947b) == null)) {
                    yr.b.b(frameLayout);
                }
                o oVar = shotTvDialogListFragment.f66393j;
                if (!(oVar == null || (data = oVar.getData()) == null || (i11 = ShortTvExtKt.i(data, arrayList)) == null)) {
                    if (i11.size() > 1) {
                        Iterator it = i11.iterator();
                        if (!it.hasNext()) {
                            list = CollectionsKt.l();
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            Object next2 = it.next();
                            while (it.hasNext()) {
                                Object next3 = it.next();
                                arrayList2.add(Integer.valueOf(((Number) next3).intValue() - ((Number) next2).intValue()));
                                next2 = next3;
                            }
                            list = arrayList2;
                        }
                        Iterable iterable = list;
                        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                            Iterator it2 = iterable.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (((Number) it2.next()).intValue() != 1) {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                        }
                        o oVar2 = shotTvDialogListFragment.f66393j;
                        if (oVar2 != null) {
                            oVar2.notifyItemRangeInserted(((Number) CollectionsKt.i0(i11)).intValue(), i11.size());
                        }
                    } else {
                        for (Number intValue : i11) {
                            int intValue2 = intValue.intValue();
                            o oVar3 = shotTvDialogListFragment.f66393j;
                            if (oVar3 != null) {
                                oVar3.notifyItemInserted(intValue2);
                            }
                        }
                    }
                }
                o oVar4 = shotTvDialogListFragment.f66393j;
                if (!(oVar4 == null || (o03 = oVar4.o0()) == null)) {
                    o03.e(false);
                }
                ShorttvModel.UGCVideo uGCVideo = (ShorttvModel.UGCVideo) CollectionsKt.v0(arrayList);
                if (uGCVideo != null) {
                    num = Integer.valueOf(uGCVideo.getEp());
                } else {
                    num = null;
                }
                ShorttvModel.UGCVideo uGCVideo2 = (ShorttvModel.UGCVideo) CollectionsKt.k0(arrayList);
                if (uGCVideo2 != null) {
                    num2 = Integer.valueOf(uGCVideo2.getEp());
                } else {
                    num2 = null;
                }
                ShorttvModel.UGCVideo uGCVideo3 = (ShorttvModel.UGCVideo) CollectionsKt.v0(shotTvDialogListFragment.q0().p());
                if (uGCVideo3 != null) {
                    num3 = Integer.valueOf(uGCVideo3.getEp());
                } else {
                    num3 = null;
                }
                if (Intrinsics.c(num, num3)) {
                    o oVar5 = shotTvDialogListFragment.f66393j;
                    if (!(oVar5 == null || (h05 = oVar5.h0()) == null)) {
                        f.u(h05, false, 1, (Object) null);
                    }
                    o oVar6 = shotTvDialogListFragment.f66393j;
                    if (!(oVar6 == null || (h04 = oVar6.h0()) == null)) {
                        h04.z(false);
                    }
                } else {
                    int i14 = shotTvDialogListFragment.f66395l;
                    if (num != null && num.intValue() == i14) {
                        o oVar7 = shotTvDialogListFragment.f66393j;
                        if (!(oVar7 == null || (h03 = oVar7.h0()) == null)) {
                            h03.z(false);
                        }
                    } else {
                        int i15 = shotTvDialogListFragment.f66394k;
                        if (num2 != null && num2.intValue() == i15) {
                            o oVar8 = shotTvDialogListFragment.f66393j;
                            if (!(oVar8 == null || (o02 = oVar8.o0()) == null)) {
                                o02.d(false);
                            }
                        } else {
                            o oVar9 = shotTvDialogListFragment.f66393j;
                            if (!(oVar9 == null || (h02 = oVar9.h0()) == null)) {
                                h02.s();
                            }
                        }
                    }
                }
            } else {
                o oVar10 = shotTvDialogListFragment.f66393j;
                if (!(oVar10 == null || (h07 = oVar10.h0()) == null)) {
                    h07.v();
                }
                o oVar11 = shotTvDialogListFragment.f66393j;
                if (!(oVar11 == null || (h06 = oVar11.h0()) == null)) {
                    h06.z(false);
                }
                o oVar12 = shotTvDialogListFragment.f66393j;
                if (!(oVar12 == null || (o04 = oVar12.o0()) == null)) {
                    o04.e(false);
                }
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void t0() {
        int i11;
        List<Object> data;
        ShorttvModel.UGCVideo uGCVideo;
        List<Object> data2;
        ShorttvModel.UGCVideo uGCVideo2;
        o oVar = this.f66393j;
        if (oVar == null || (data2 = oVar.getData()) == null || (uGCVideo2 = (ShorttvModel.UGCVideo) CollectionsKt.v0(data2)) == null || uGCVideo2.getEp() != this.f66395l) {
            String r11 = q0().r();
            o oVar2 = this.f66393j;
            if (oVar2 == null || (data = oVar2.getData()) == null || (uGCVideo = (ShorttvModel.UGCVideo) CollectionsKt.v0(data)) == null) {
                i11 = this.f66394k;
            } else {
                i11 = uGCVideo.getEp();
            }
            q0().Z(r11, i11, Math.min(i11 + 10, this.f66395l));
        }
    }

    /* access modifiers changed from: private */
    public final void u0() {
        Integer num;
        int i11;
        int i12;
        g o02;
        List<Object> data;
        ShorttvModel.UGCVideo uGCVideo;
        o oVar = this.f66393j;
        if (oVar == null || (data = oVar.getData()) == null || (uGCVideo = (ShorttvModel.UGCVideo) CollectionsKt.k0(data)) == null) {
            num = null;
        } else {
            num = Integer.valueOf(uGCVideo.getEp());
        }
        if (num == null) {
            i12 = this.f66394k;
            i11 = i12 + 10;
        } else {
            if (num.intValue() != this.f66394k) {
                i11 = Math.max(num.intValue() - 1, this.f66394k);
                i12 = Math.max(i11 - 10, this.f66394k);
            } else {
                return;
            }
        }
        o oVar2 = this.f66393j;
        if (!(oVar2 == null || (o02 = oVar2.o0()) == null)) {
            o02.e(true);
        }
        q0().Z(q0().r(), i12, i11);
    }

    /* access modifiers changed from: private */
    public static final void v0(ShotTvDialogListFragment shotTvDialogListFragment, o oVar, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        if (shotTvDialogListFragment.f66396m == 0 || System.currentTimeMillis() - shotTvDialogListFragment.f66396m > 1000) {
            shotTvDialogListFragment.f66396m = System.currentTimeMillis();
            ShorttvModel.UGCVideo uGCVideo = (ShorttvModel.UGCVideo) oVar.getData().get(i11);
            ut.a aVar = ut.a.f77326a;
            String I = shotTvDialogListFragment.q0().I();
            if (I == null) {
                I = "";
            }
            aVar.a(WebConstants.FIELD_ITEM, uGCVideo, "up Next", I);
            shotTvDialogListFragment.A0(uGCVideo);
        }
    }

    /* access modifiers changed from: private */
    public static final void w0(ShotTvDialogListFragment shotTvDialogListFragment) {
        shotTvDialogListFragment.t0();
    }

    /* access modifiers changed from: private */
    public static final void x0(ShotTvDialogListFragment shotTvDialogListFragment) {
        shotTvDialogListFragment.u0();
    }

    /* access modifiers changed from: private */
    public static final void y0(LinearLayoutManager linearLayoutManager, int i11) {
        linearLayoutManager.scrollToPositionWithOffset(i11, 0);
    }

    /* access modifiers changed from: private */
    public static final void z0(LinearLayoutManager linearLayoutManager, int i11) {
        linearLayoutManager.scrollToPositionWithOffset(i11, 0);
    }

    public final void A0(ShorttvModel.UGCVideo uGCVideo) {
        Intrinsics.h(uGCVideo, WebConstants.FIELD_ITEM);
        if (getParentFragment() instanceof ShortTvEpisodeListDialog) {
            Fragment parentFragment = getParentFragment();
            Intrinsics.f(parentFragment, "null cannot be cast to non-null type com.transsion.shorttv_pugc.ui.dialog.ShortTvEpisodeListDialog");
            ((ShortTvEpisodeListDialog) parentFragment).n0(uGCVideo);
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewModel() {
        q0().u().j(getViewLifecycleOwner(), new d(new c0(this)));
    }

    public void onViewCreated(View view, Bundle bundle) {
        int i11;
        int i12;
        int i13;
        boolean z10;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            i11 = arguments.getInt("start");
        } else {
            i11 = this.f66394k;
        }
        this.f66394k = i11;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i12 = arguments2.getInt(TtmlNode.END);
        } else {
            i12 = this.f66395l;
        }
        this.f66395l = i12;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        w wVar = (w) getMViewBinding();
        if (wVar != null) {
            wVar.f75948c.setLayoutManager(linearLayoutManager);
            wVar.f75948c.addOnScrollListener(this.f66398o);
            RecyclerView recyclerView = wVar.f75948c;
            o oVar = new o();
            ArrayList arrayList = new ArrayList();
            for (Object next : q0().z()) {
                int i14 = this.f66394k;
                int i15 = this.f66395l;
                int ep2 = ((ShorttvModel.UGCVideo) next).getEp();
                if (i14 <= ep2 && ep2 <= i15) {
                    arrayList.add(next);
                }
            }
            if (arrayList.isEmpty()) {
                String r11 = q0().r();
                int i16 = this.f66394k;
                q0().Z(r11, i16, Math.min(i16 + 10, this.f66395l));
                FrameLayout frameLayout = wVar.f75947b;
                Intrinsics.g(frameLayout, "loading");
                yr.b.e(frameLayout);
            }
            oVar.n1(arrayList);
            this.f66393j = oVar;
            for (ShorttvModel.UGCVideo uGCVideo : q0().z()) {
                int ep3 = uGCVideo.getEp();
                Integer num = (Integer) q0().s().f();
                if (num != null && ep3 == num.intValue()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                uGCVideo.setSelected(z10);
            }
            oVar.w1(new d0(this, oVar));
            oVar.h0().C(new UGCVideoDetailHorLoadMoreView());
            oVar.h0().z(true);
            oVar.h0().y(true);
            oVar.h0().E(3);
            oVar.h0().D(new e0(this));
            oVar.o0().d(true);
            oVar.o0().c(2);
            oVar.o0().b(new f0(this));
            Integer num2 = (Integer) q0().s().f();
            if (num2 != null) {
                i13 = num2.intValue();
            } else {
                i13 = 1;
            }
            int i17 = this.f66394k;
            int i18 = i13 - i17;
            int i19 = this.f66395l;
            if (i13 <= i19 && i17 <= i13) {
                RecyclerView recyclerView2 = wVar.f75948c;
                Intrinsics.g(recyclerView2, CampaignEx.JSON_KEY_REWARD_TEMPLATE);
                int r02 = ((i19 - i17) + 1) - r0(recyclerView2);
                if (i18 <= r02) {
                    wVar.f75948c.post(new g0(linearLayoutManager, i18));
                } else {
                    wVar.f75948c.post(new h0(linearLayoutManager, r02));
                }
            }
            recyclerView.setAdapter(oVar);
            wVar.f75948c.addOnScrollListener(new c(linearLayoutManager, new Ref.BooleanRef(), 3, this, new Ref.BooleanRef(), 3));
            wVar.f75948c.getLayoutParams().height = i.e(500.0f);
        }
        this.f66397n = true;
    }

    /* renamed from: p0 */
    public w getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        w c11 = w.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initListener() {
    }

    public void initViewData() {
    }

    public void retryLoadData() {
    }
}
