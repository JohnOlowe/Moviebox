package com.transsion.ugcvideodetail.fragment;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.play.detail.fragment.BaseBottomDialogFragment;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.adapter.h;
import com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom;
import com.transsion.ugcvideodetail.viewmodel.UGCLocalVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import qv.k;

@SourceDebugExtension
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0004R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020 8BX\u0002¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001e\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u000107068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109¨\u0006="}, d2 = {"Lcom/transsion/ugcvideodetail/fragment/UGCVideoDialogPlayListTabFragment;", "Lcom/transsion/play/detail/fragment/BaseBottomDialogFragment;", "Lqv/k;", "<init>", "()V", "", "B0", "", "totalCount", "I0", "(I)V", "tabIndex", "F0", "z0", "Landroid/view/LayoutInflater;", "inflater", "x0", "(Landroid/view/LayoutInflater;)Lqv/k;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "receiveArguments", "initViewData", "initViewModel", "initListener", "retryLoadData", "Lcom/transsion/ugcvideodetail/viewmodel/UGCVideoDetailViewModel;", "b", "Lkotlin/Lazy;", "y0", "()Lcom/transsion/ugcvideodetail/viewmodel/UGCVideoDetailViewModel;", "viewModel", "Lcom/transsion/ugcvideodetail/viewmodel/UGCLocalVideoDetailViewModel;", "c", "w0", "()Lcom/transsion/ugcvideodetail/viewmodel/UGCLocalVideoDetailViewModel;", "localViewModel", "Lcom/transsion/ugcvideodetail/adapter/h;", "d", "Lcom/transsion/ugcvideodetail/adapter/h;", "tabAdapter", "e", "I", "selectedTabIndex", "", "f", "Z", "isTabsInitialized", "g", "hasScrolledToCurrentVideo", "Lcom/transsion/ugcvideodetail/hepler/UGCVideoPlayFrom;", "h", "Lcom/transsion/ugcvideodetail/hepler/UGCVideoPlayFrom;", "videoPlayFrom", "", "Lcom/transsion/baselib/db/download/DownloadBean;", "i", "Ljava/util/List;", "localPlayList", "j", "a", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCVideoDialogPlayListTabFragment extends BaseBottomDialogFragment<k> {

    /* renamed from: j  reason: collision with root package name */
    public static final a f68320j = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f68321b = FragmentViewModelLazyKt.a(this, Reflection.b(UGCVideoDetailViewModel.class), new UGCVideoDialogPlayListTabFragment$special$$inlined$activityViewModels$default$1(this), new UGCVideoDialogPlayListTabFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f68322c = FragmentViewModelLazyKt.a(this, Reflection.b(UGCLocalVideoDetailViewModel.class), new UGCVideoDialogPlayListTabFragment$special$$inlined$activityViewModels$default$3(this), new UGCVideoDialogPlayListTabFragment$special$$inlined$activityViewModels$default$4(this));

    /* renamed from: d  reason: collision with root package name */
    private h f68323d;

    /* renamed from: e  reason: collision with root package name */
    private int f68324e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f68325f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f68326g;

    /* renamed from: h  reason: collision with root package name */
    private UGCVideoPlayFrom f68327h = UGCVideoPlayFrom.ON_LINE_VIDEO;

    /* renamed from: i  reason: collision with root package name */
    private List f68328i = new ArrayList();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCVideoDialogPlayListTabFragment a() {
            return new UGCVideoDialogPlayListTabFragment();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f68329a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom[] r0 = com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom r1 = com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom.ON_LINE_VIDEO     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom r1 = com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom.LOCAL_VIDEO     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f68329a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListTabFragment.b.<clinit>():void");
        }
    }

    /* compiled from: source */
    public static final class c extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f68330a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f68331b;

        c(int i11, int i12) {
            this.f68330a = i11;
            this.f68331b = i12;
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            int i11;
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                i11 = adapter.getItemCount();
            } else {
                i11 = 0;
            }
            int i12 = i11 - 1;
            if (childAdapterPosition == 0) {
                rect.left = this.f68330a;
                rect.right = this.f68331b;
            } else if (childAdapterPosition == i12) {
                rect.left = this.f68331b;
                rect.right = this.f68330a;
            } else {
                int i13 = this.f68331b;
                rect.left = i13;
                rect.right = i13;
            }
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f68332a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f68332a = function1;
        }

        public final Function a() {
            return this.f68332a;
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
            this.f68332a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final void A0(UGCVideoDialogPlayListTabFragment uGCVideoDialogPlayListTabFragment, View view) {
        BaseBottomDialogFragment.m0(uGCVideoDialogPlayListTabFragment, false, 1, (Object) null);
    }

    private final void B0() {
        RecyclerView recyclerView;
        h hVar = new h((List) null, 1, (DefaultConstructorMarker) null);
        hVar.w1(new q1(this));
        this.f68323d = hVar;
        k kVar = (k) getMViewBinding();
        if (kVar != null && (recyclerView = kVar.f76869e) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
            recyclerView.setAdapter(this.f68323d);
            recyclerView.addItemDecoration(new c(dk.a.b(12), dk.a.b(8)));
        }
    }

    /* access modifiers changed from: private */
    public static final void C0(UGCVideoDialogPlayListTabFragment uGCVideoDialogPlayListTabFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 2000)) {
            uGCVideoDialogPlayListTabFragment.f68324e = i11;
            h hVar = uGCVideoDialogPlayListTabFragment.f68323d;
            if (hVar != null) {
                hVar.D1(i11);
            }
            uGCVideoDialogPlayListTabFragment.F0(i11);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit D0(UGCVideoDialogPlayListTabFragment uGCVideoDialogPlayListTabFragment, Integer num) {
        int i11;
        if (num != null) {
            i11 = num.intValue();
        } else {
            i11 = 0;
        }
        uGCVideoDialogPlayListTabFragment.I0(i11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit E0(UGCVideoDialogPlayListTabFragment uGCVideoDialogPlayListTabFragment, List list) {
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            uGCVideoDialogPlayListTabFragment.f68328i = list;
            uGCVideoDialogPlayListTabFragment.I0(list.size());
        }
        return Unit.f74408a;
    }

    private final void F0(int i11) {
        View view;
        int i12;
        String str = "PlayListTabFragment_" + i11;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        T k02 = getChildFragmentManager().k0(str);
        objectRef.element = k02;
        if (k02 == null) {
            int i13 = b.f68329a[this.f68327h.ordinal()];
            if (i13 == 1) {
                Integer num = (Integer) y0().N().f();
                if (num != null) {
                    i12 = num.intValue();
                } else {
                    i12 = 0;
                }
            } else if (i13 == 2) {
                i12 = this.f68328i.size();
            } else {
                throw new NoWhenBranchMatchedException();
            }
            objectRef.element = UGCVideoDialogPlayListFragment.f68306l.a(i11, (i11 * 50) + 1, Math.min((i11 + 1) * 50, i12), this.f68327h);
        }
        z0();
        if (((Fragment) objectRef.element).isAdded()) {
            getChildFragmentManager().p().y((Fragment) objectRef.element).l();
        } else {
            getChildFragmentManager().p().c(R$id.fragmentContainer, (Fragment) objectRef.element, str).l();
        }
        if (this.f68327h == UGCVideoPlayFrom.ON_LINE_VIDEO && (objectRef.element instanceof UGCVideoDialogPlayListFragment)) {
            View view2 = getView();
            if (view2 != null) {
                view2.post(new v1(objectRef));
            }
        } else if ((objectRef.element instanceof UGCVideoDialogPlayListFragment) && (view = getView()) != null) {
            view.post(new w1(objectRef));
        }
    }

    /* access modifiers changed from: private */
    public static final void G0(Ref.ObjectRef objectRef) {
        ((UGCVideoDialogPlayListFragment) objectRef.element).s0();
        ((UGCVideoDialogPlayListFragment) objectRef.element).K0();
    }

    /* access modifiers changed from: private */
    public static final void H0(Ref.ObjectRef objectRef) {
        ((UGCVideoDialogPlayListFragment) objectRef.element).K0();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:108:0x0215, code lost:
        if (r11 != false) goto L_0x019a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0198, code lost:
        if (r11 != false) goto L_0x019a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x019d, code lost:
        r11 = 0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0227  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void I0(int r11) {
        /*
            r10 = this;
            r0 = 2
            r1 = 1
            r2 = 0
            r3 = 50
            if (r11 > 0) goto L_0x0008
            return
        L_0x0008:
            if (r11 > r3) goto L_0x009f
            g4.a r0 = r10.getMViewBinding()
            qv.k r0 = (qv.k) r0
            if (r0 == 0) goto L_0x0019
            androidx.recyclerview.widget.RecyclerView r0 = r0.f76869e
            if (r0 == 0) goto L_0x0019
            jg.c.g(r0)
        L_0x0019:
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            androidx.fragment.app.FragmentManager r3 = r10.getChildFragmentManager()
            java.lang.String r4 = "PlayListTabFragment_0"
            androidx.fragment.app.Fragment r3 = r3.k0(r4)
            r0.element = r3
            if (r3 != 0) goto L_0x0036
            com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListFragment$a r3 = com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListFragment.f68306l
            com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom r5 = r10.f68327h
            com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListFragment r11 = r3.a(r2, r1, r11, r5)
            r0.element = r11
        L_0x0036:
            T r11 = r0.element
            androidx.fragment.app.Fragment r11 = (androidx.fragment.app.Fragment) r11
            boolean r11 = r11.isAdded()
            if (r11 == 0) goto L_0x0054
            androidx.fragment.app.FragmentManager r11 = r10.getChildFragmentManager()
            androidx.fragment.app.w r11 = r11.p()
            T r2 = r0.element
            androidx.fragment.app.Fragment r2 = (androidx.fragment.app.Fragment) r2
            androidx.fragment.app.w r11 = r11.y(r2)
            r11.l()
            goto L_0x0069
        L_0x0054:
            androidx.fragment.app.FragmentManager r11 = r10.getChildFragmentManager()
            androidx.fragment.app.w r11 = r11.p()
            int r2 = com.transsion.ugcvideodetail.R$id.fragmentContainer
            T r3 = r0.element
            androidx.fragment.app.Fragment r3 = (androidx.fragment.app.Fragment) r3
            androidx.fragment.app.w r11 = r11.c(r2, r3, r4)
            r11.l()
        L_0x0069:
            boolean r11 = r10.f68326g
            if (r11 != 0) goto L_0x009e
            com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom r11 = r10.f68327h
            com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom r2 = com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom.ON_LINE_VIDEO
            if (r11 != r2) goto L_0x0088
            T r11 = r0.element
            boolean r11 = r11 instanceof com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListFragment
            if (r11 == 0) goto L_0x0088
            android.view.View r11 = r10.getView()
            if (r11 == 0) goto L_0x009c
            com.transsion.ugcvideodetail.fragment.t1 r2 = new com.transsion.ugcvideodetail.fragment.t1
            r2.<init>(r0)
            r11.post(r2)
            goto L_0x009c
        L_0x0088:
            T r11 = r0.element
            boolean r11 = r11 instanceof com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListFragment
            if (r11 == 0) goto L_0x009c
            android.view.View r11 = r10.getView()
            if (r11 == 0) goto L_0x009c
            com.transsion.ugcvideodetail.fragment.u1 r2 = new com.transsion.ugcvideodetail.fragment.u1
            r2.<init>(r0)
            r11.post(r2)
        L_0x009c:
            r10.f68326g = r1
        L_0x009e:
            return
        L_0x009f:
            g4.a r4 = r10.getMViewBinding()
            qv.k r4 = (qv.k) r4
            if (r4 == 0) goto L_0x00ae
            androidx.recyclerview.widget.RecyclerView r4 = r4.f76869e
            if (r4 == 0) goto L_0x00ae
            jg.c.k(r4)
        L_0x00ae:
            int r4 = r11 + 49
            int r4 = r4 / r3
            kotlin.ranges.IntRange r4 = kotlin.ranges.RangesKt.t(r2, r4)
            java.util.ArrayList r5 = new java.util.ArrayList
            r6 = 10
            int r6 = kotlin.collections.CollectionsKt.v(r4, r6)
            r5.<init>(r6)
            java.util.Iterator r4 = r4.iterator()
        L_0x00c4:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L_0x00ff
            r6 = r4
            kotlin.collections.IntIterator r6 = (kotlin.collections.IntIterator) r6
            int r6 = r6.a()
            int r7 = r6 * 50
            int r7 = r7 + r1
            int r6 = r6 + r1
            int r6 = r6 * r3
            int r6 = java.lang.Math.min(r6, r11)
            kotlin.jvm.internal.StringCompanionObject r8 = kotlin.jvm.internal.StringCompanionObject.f74635a
            java.util.Locale r8 = java.util.Locale.US
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r9[r2] = r7
            r9[r1] = r6
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r9, r0)
            java.lang.String r7 = "%d-%d"
            java.lang.String r6 = java.lang.String.format(r8, r7, r6)
            java.lang.String r7 = "format(...)"
            kotlin.jvm.internal.Intrinsics.g(r6, r7)
            r5.add(r6)
            goto L_0x00c4
        L_0x00ff:
            com.transsion.ugcvideodetail.adapter.h r11 = r10.f68323d
            if (r11 == 0) goto L_0x010c
            java.util.List r4 = kotlin.collections.CollectionsKt.U0(r5)
            java.util.Collection r4 = (java.util.Collection) r4
            r11.n1(r4)
        L_0x010c:
            boolean r11 = r10.f68325f
            if (r11 == 0) goto L_0x0122
            int r11 = r5.size()
            int r4 = r10.f68324e
            if (r4 < 0) goto L_0x0122
            if (r4 >= r11) goto L_0x0122
            com.transsion.ugcvideodetail.adapter.h r11 = r10.f68323d
            if (r11 == 0) goto L_0x0121
            r11.D1(r4)
        L_0x0121:
            return
        L_0x0122:
            com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom r11 = r10.f68327h
            int[] r4 = com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListTabFragment.b.f68329a
            int r11 = r11.ordinal()
            r11 = r4[r11]
            r4 = 0
            if (r11 == r1) goto L_0x01a6
            if (r11 != r0) goto L_0x01a0
            com.transsion.ugcvideodetail.viewmodel.UGCLocalVideoDetailViewModel r11 = r10.w0()
            androidx.lifecycle.b0 r11 = r11.i()
            java.lang.Object r11 = r11.f()
            com.transsion.baselib.db.download.DownloadBean r11 = (com.transsion.baselib.db.download.DownloadBean) r11
            if (r11 == 0) goto L_0x0146
            java.lang.String r11 = r11.getUgcVideoId()
            goto L_0x0147
        L_0x0146:
            r11 = r4
        L_0x0147:
            java.util.List r0 = r10.f68328i
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x014f:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L_0x016b
            java.lang.Object r6 = r0.next()
            r7 = r6
            com.transsion.baselib.db.download.DownloadBean r7 = (com.transsion.baselib.db.download.DownloadBean) r7
            if (r7 == 0) goto L_0x0167
            java.lang.String r7 = r7.getUgcVideoId()
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r11)
            goto L_0x0168
        L_0x0167:
            r7 = r2
        L_0x0168:
            if (r7 == 0) goto L_0x014f
            goto L_0x016c
        L_0x016b:
            r6 = r4
        L_0x016c:
            boolean r11 = r6 instanceof com.transsion.baselib.db.download.DownloadBean
            if (r11 == 0) goto L_0x0173
            com.transsion.baselib.db.download.DownloadBean r6 = (com.transsion.baselib.db.download.DownloadBean) r6
            goto L_0x0174
        L_0x0173:
            r6 = r4
        L_0x0174:
            if (r6 == 0) goto L_0x017a
            java.lang.Integer r4 = r6.getUgcVideoPosition()
        L_0x017a:
            if (r4 == 0) goto L_0x018b
            java.lang.Integer r11 = r6.getUgcVideoPosition()
            kotlin.jvm.internal.Intrinsics.e(r11)
            int r11 = r11.intValue()
            int r11 = r11 - r1
            int r11 = r11 / r3
            goto L_0x0218
        L_0x018b:
            int r11 = r5.size()
            int r0 = r10.f68324e
            if (r0 < 0) goto L_0x0197
            if (r0 >= r11) goto L_0x0197
            r11 = r1
            goto L_0x0198
        L_0x0197:
            r11 = r2
        L_0x0198:
            if (r11 == 0) goto L_0x019d
        L_0x019a:
            r11 = r0
            goto L_0x0218
        L_0x019d:
            r11 = r2
            goto L_0x0218
        L_0x01a0:
            kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
            r11.<init>()
            throw r11
        L_0x01a6:
            com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel r11 = r10.y0()
            androidx.lifecycle.LiveData r11 = r11.G()
            java.lang.Object r11 = r11.f()
            com.transsion.ugcvideodetail.api.bean.UGCVideo r11 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r11
            if (r11 == 0) goto L_0x01bb
            java.lang.String r11 = r11.getUgcVideoId()
            goto L_0x01bc
        L_0x01bb:
            r11 = r4
        L_0x01bc:
            com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel r0 = r10.y0()
            androidx.lifecycle.b0 r0 = r0.C()
            java.lang.Object r0 = r0.f()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L_0x01ee
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x01d2:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x01ea
            java.lang.Object r3 = r0.next()
            r6 = r3
            com.transsion.ugcvideodetail.api.bean.UGCVideo r6 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r6
            java.lang.String r6 = r6.getUgcVideoId()
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r6, r11)
            if (r6 == 0) goto L_0x01d2
            goto L_0x01eb
        L_0x01ea:
            r3 = r4
        L_0x01eb:
            com.transsion.ugcvideodetail.api.bean.UGCVideo r3 = (com.transsion.ugcvideodetail.api.bean.UGCVideo) r3
            goto L_0x01ef
        L_0x01ee:
            r3 = r4
        L_0x01ef:
            if (r3 == 0) goto L_0x01f9
            int r11 = r3.getPlayListPosition()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r11)
        L_0x01f9:
            if (r4 == 0) goto L_0x0208
            com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel r11 = r10.y0()
            int r0 = r3.getPlayListPosition()
            int r11 = r11.S(r0)
            goto L_0x0218
        L_0x0208:
            int r11 = r5.size()
            int r0 = r10.f68324e
            if (r0 < 0) goto L_0x0214
            if (r0 >= r11) goto L_0x0214
            r11 = r1
            goto L_0x0215
        L_0x0214:
            r11 = r2
        L_0x0215:
            if (r11 == 0) goto L_0x019d
            goto L_0x019a
        L_0x0218:
            int r0 = r5.size()
            int r0 = r0 - r1
            int r11 = kotlin.ranges.RangesKt.m(r11, r2, r0)
            r10.f68324e = r11
            com.transsion.ugcvideodetail.adapter.h r0 = r10.f68323d
            if (r0 == 0) goto L_0x022a
            r0.D1(r11)
        L_0x022a:
            r10.f68325f = r1
            int r11 = r10.f68324e
            r10.F0(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListTabFragment.I0(int):void");
    }

    /* access modifiers changed from: private */
    public static final void J0(Ref.ObjectRef objectRef) {
        ((UGCVideoDialogPlayListFragment) objectRef.element).s0();
        ((UGCVideoDialogPlayListFragment) objectRef.element).K0();
    }

    /* access modifiers changed from: private */
    public static final void K0(Ref.ObjectRef objectRef) {
        ((UGCVideoDialogPlayListFragment) objectRef.element).K0();
    }

    private final UGCLocalVideoDetailViewModel w0() {
        return (UGCLocalVideoDetailViewModel) this.f68322c.getValue();
    }

    private final UGCVideoDetailViewModel y0() {
        return (UGCVideoDetailViewModel) this.f68321b.getValue();
    }

    private final void z0() {
        List<Fragment> y02 = getChildFragmentManager().y0();
        Intrinsics.g(y02, "getFragments(...)");
        for (Fragment fragment : y02) {
            if (fragment instanceof UGCVideoDialogPlayListFragment) {
                getChildFragmentManager().p().p(fragment).l();
            }
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        AppCompatImageView appCompatImageView;
        k kVar = (k) getMViewBinding();
        if (kVar != null && (appCompatImageView = kVar.f76868d) != null) {
            appCompatImageView.setOnClickListener(new p1(this));
        }
    }

    public void initViewData() {
        B0();
    }

    public void initViewModel() {
        int i11 = b.f68329a[this.f68327h.ordinal()];
        if (i11 == 1) {
            y0().N().j(this, new d(new r1(this)));
        } else if (i11 == 2) {
            w0().k().j(this, new d(new s1(this)));
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    public void receiveArguments() {
        int i11;
        super.receiveArguments();
        Bundle arguments = getArguments();
        if (arguments != null) {
            i11 = arguments.getInt("VIDEO_FROM");
        } else {
            i11 = UGCVideoPlayFrom.ON_LINE_VIDEO.getValue();
        }
        UGCVideoPlayFrom uGCVideoPlayFrom = UGCVideoPlayFrom.ON_LINE_VIDEO;
        if (i11 != uGCVideoPlayFrom.getValue()) {
            uGCVideoPlayFrom = UGCVideoPlayFrom.LOCAL_VIDEO;
        }
        this.f68327h = uGCVideoPlayFrom;
    }

    /* renamed from: x0 */
    public k getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        k c11 = k.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void retryLoadData() {
    }
}
