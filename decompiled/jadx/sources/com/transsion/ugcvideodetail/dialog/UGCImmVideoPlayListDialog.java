package com.transsion.ugcvideodetail.dialog;

import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.dialog.BaseViewBindingDialog;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.adapter.h;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDialogPlayListFragment;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import com.transsnet.downloader.R$style;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import jg.c;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import lg.a;
import qv.k;

@SourceDebugExtension
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 =2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001>B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u0019\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001c8BX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\u000b\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u0010'R\"\u00103\u001a\u00020)8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b2\u0010+\u001a\u0004\b3\u00104\"\u0004\b5\u00106R.\u0010<\u001a\u001c\u0012\u0004\u0012\u000208\u0012\u0006\u0012\u0004\u0018\u000109\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u0002078VX\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006?"}, d2 = {"Lcom/transsion/ugcvideodetail/dialog/UGCImmVideoPlayListDialog;", "Lcom/transsion/baseui/dialog/BaseViewBindingDialog;", "Lqv/k;", "<init>", "()V", "", "u0", "()I", "", "w0", "initViewData", "totalCount", "B0", "(I)V", "tabIndex", "z0", "v0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/transsion/ugcvideodetail/viewmodel/UGCImmVideoDetailViewModel;", "d", "Lkotlin/Lazy;", "t0", "()Lcom/transsion/ugcvideodetail/viewmodel/UGCImmVideoDetailViewModel;", "detailViewModel", "Lcom/transsion/ugcvideodetail/adapter/h;", "e", "Lcom/transsion/ugcvideodetail/adapter/h;", "tabAdapter", "f", "I", "selectedTabIndex", "", "g", "Z", "isTabsInitialized", "Lcom/transsion/ugcvideodetail/api/bean/UGCImmVideo;", "h", "Lcom/transsion/ugcvideodetail/api/bean/UGCImmVideo;", "currentVideo", "i", "j", "isCollectionList", "()Z", "setCollectionList", "(Z)V", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "n0", "()Lkotlin/jvm/functions/Function3;", "bindingInflater", "k", "a", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCImmVideoPlayListDialog extends BaseViewBindingDialog<k> {

    /* renamed from: k  reason: collision with root package name */
    public static final a f68153k = new a((DefaultConstructorMarker) null);

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f68154d = FragmentViewModelLazyKt.a(this, Reflection.b(UGCImmVideoDetailViewModel.class), new UGCImmVideoPlayListDialog$special$$inlined$activityViewModels$default$1(this), new UGCImmVideoPlayListDialog$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: e  reason: collision with root package name */
    private h f68155e;

    /* renamed from: f  reason: collision with root package name */
    private int f68156f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f68157g;

    /* renamed from: h  reason: collision with root package name */
    private UGCImmVideo f68158h;

    /* renamed from: i  reason: collision with root package name */
    private int f68159i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f68160j = true;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCImmVideoPlayListDialog a(boolean z10) {
            UGCImmVideoPlayListDialog uGCImmVideoPlayListDialog = new UGCImmVideoPlayListDialog();
            uGCImmVideoPlayListDialog.setArguments(d.b(TuplesKt.a("ISC_COLLECTION_LIST", Boolean.valueOf(z10))));
            return uGCImmVideoPlayListDialog;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f68161a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f68162b;

        b(int i11, int i12) {
            this.f68161a = i11;
            this.f68162b = i12;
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
                rect.left = this.f68161a;
                rect.right = this.f68162b;
            } else if (childAdapterPosition == i12) {
                rect.left = this.f68162b;
                rect.right = this.f68161a;
            } else {
                int i13 = this.f68162b;
                rect.left = i13;
                rect.right = i13;
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void A0(Ref.ObjectRef objectRef) {
        ((UGCImmVideoDialogPlayListFragment) objectRef.element).r0();
        ((UGCImmVideoDialogPlayListFragment) objectRef.element).G0();
    }

    private final void B0(int i11) {
        int i12;
        int i13;
        UGCVideo ugcVideo;
        RecyclerView recyclerView;
        View view;
        RecyclerView recyclerView2;
        if (i11 > 0) {
            if (i11 <= 50) {
                k kVar = (k) o0();
                if (!(kVar == null || (recyclerView2 = kVar.f76869e) == null)) {
                    c.g(recyclerView2);
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                T k02 = getChildFragmentManager().k0("UGCImmPlayListTabFragment_0");
                objectRef.element = k02;
                if (k02 == null) {
                    objectRef.element = UGCImmVideoDialogPlayListFragment.f68213m.a(this.f68160j, 0, 1, i11);
                }
                if (((Fragment) objectRef.element).isAdded()) {
                    getChildFragmentManager().p().y((Fragment) objectRef.element).l();
                } else {
                    getChildFragmentManager().p().c(R$id.fragmentContainer, (Fragment) objectRef.element, "UGCImmPlayListTabFragment_0").l();
                }
                if ((objectRef.element instanceof UGCImmVideoDialogPlayListFragment) && (view = getView()) != null) {
                    view.post(new g(objectRef));
                    return;
                }
                return;
            }
            k kVar2 = (k) o0();
            if (!(kVar2 == null || (recyclerView = kVar2.f76869e) == null)) {
                c.k(recyclerView);
            }
            IntRange t11 = RangesKt.t(0, (i11 + 49) / 50);
            ArrayList arrayList = new ArrayList(CollectionsKt.v(t11, 10));
            Iterator it = t11.iterator();
            while (it.hasNext()) {
                int a11 = ((IntIterator) it).a();
                int min = Math.min((a11 + 1) * 50, i11);
                StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
                String format = String.format(Locale.US, "%d-%d", Arrays.copyOf(new Object[]{Integer.valueOf((a11 * 50) + 1), Integer.valueOf(min)}, 2));
                Intrinsics.g(format, "format(...)");
                arrayList.add(format);
            }
            h hVar = this.f68155e;
            if (hVar != null) {
                hVar.n1(CollectionsKt.U0(arrayList));
            }
            if (this.f68157g) {
                int size = arrayList.size();
                int i14 = this.f68156f;
                if (i14 >= 0 && i14 < size) {
                    h hVar2 = this.f68155e;
                    if (hVar2 != null) {
                        hVar2.D1(i14);
                        return;
                    }
                    return;
                }
            }
            UGCImmVideo uGCImmVideo = this.f68158h;
            if (uGCImmVideo == null || (ugcVideo = uGCImmVideo.getUgcVideo()) == null) {
                i12 = -1;
            } else {
                i12 = ugcVideo.videoUGCPosition();
            }
            if (i12 > 0) {
                i13 = t0().S(i12);
            } else {
                int size2 = arrayList.size();
                int i15 = this.f68156f;
                if (i15 < 0 || i15 >= size2) {
                    i13 = 0;
                } else {
                    i13 = i15;
                }
            }
            int m11 = RangesKt.m(i13, 0, arrayList.size() - 1);
            this.f68156f = m11;
            h hVar3 = this.f68155e;
            if (hVar3 != null) {
                hVar3.D1(m11);
            }
            this.f68157g = true;
            z0(this.f68156f);
        }
    }

    /* access modifiers changed from: private */
    public static final void C0(Ref.ObjectRef objectRef) {
        ((UGCImmVideoDialogPlayListFragment) objectRef.element).r0();
        ((UGCImmVideoDialogPlayListFragment) objectRef.element).G0();
    }

    private final void initViewData() {
        int i11;
        UGCVideo ugcVideo;
        String str;
        UGCVideo ugcVideo2;
        UGCVideoBelongToCollection belongToCollection;
        this.f68158h = (UGCImmVideo) t0().L0().f();
        Map map = (Map) t0().N0().f();
        Integer num = null;
        if (map != null) {
            UGCImmVideo uGCImmVideo = this.f68158h;
            if (uGCImmVideo == null || (ugcVideo2 = uGCImmVideo.getUgcVideo()) == null || (belongToCollection = ugcVideo2.getBelongToCollection()) == null) {
                str = null;
            } else {
                str = belongToCollection.getCollectionId();
            }
            Integer num2 = (Integer) map.get(str);
            if (num2 != null) {
                i11 = num2.intValue();
                this.f68159i = i11;
                a.C0299a aVar = lg.a.f27369a;
                UGCImmVideo uGCImmVideo2 = this.f68158h;
                if (!(uGCImmVideo2 == null || (ugcVideo = uGCImmVideo2.getUgcVideo()) == null)) {
                    num = Integer.valueOf(ugcVideo.videoUGCPosition());
                }
                a.C0299a.f(aVar, "UGCImmVideoPlayListDialog", "initViewData, " + num + ", totalCount:" + this.f68159i, false, 4, (Object) null);
                B0(this.f68159i);
            }
        }
        i11 = 0;
        this.f68159i = i11;
        a.C0299a aVar2 = lg.a.f27369a;
        UGCImmVideo uGCImmVideo22 = this.f68158h;
        num = Integer.valueOf(ugcVideo.videoUGCPosition());
        a.C0299a.f(aVar2, "UGCImmVideoPlayListDialog", "initViewData, " + num + ", totalCount:" + this.f68159i, false, 4, (Object) null);
        B0(this.f68159i);
    }

    private final UGCImmVideoDetailViewModel t0() {
        return (UGCImmVideoDetailViewModel) this.f68154d.getValue();
    }

    private final int u0() {
        return (y.c() * 7) / 10;
    }

    private final void v0() {
        List<Fragment> y02 = getChildFragmentManager().y0();
        Intrinsics.g(y02, "getFragments(...)");
        for (Fragment fragment : y02) {
            if (fragment instanceof UGCImmVideoDialogPlayListFragment) {
                getChildFragmentManager().p().p(fragment).l();
            }
        }
    }

    private final void w0() {
        RecyclerView recyclerView;
        h hVar = new h((List) null, 1, (DefaultConstructorMarker) null);
        hVar.w1(new f(this));
        this.f68155e = hVar;
        k kVar = (k) o0();
        if (kVar != null && (recyclerView = kVar.f76869e) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
            recyclerView.setAdapter(this.f68155e);
            recyclerView.addItemDecoration(new b(dk.a.b(12), dk.a.b(8)));
        }
    }

    /* access modifiers changed from: private */
    public static final void x0(UGCImmVideoPlayListDialog uGCImmVideoPlayListDialog, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 2000)) {
            uGCImmVideoPlayListDialog.f68156f = i11;
            h hVar = uGCImmVideoPlayListDialog.f68155e;
            if (hVar != null) {
                hVar.D1(i11);
            }
            uGCImmVideoPlayListDialog.z0(i11);
        }
    }

    /* access modifiers changed from: private */
    public static final void y0(UGCImmVideoPlayListDialog uGCImmVideoPlayListDialog, View view) {
        uGCImmVideoPlayListDialog.dismissAllowingStateLoss();
    }

    private final void z0(int i11) {
        View view;
        String str = "UGCImmPlayListTabFragment_" + i11;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        T k02 = getChildFragmentManager().k0(str);
        objectRef.element = k02;
        if (k02 == null) {
            objectRef.element = UGCImmVideoDialogPlayListFragment.f68213m.a(this.f68160j, i11, (i11 * 50) + 1, Math.min((i11 + 1) * 50, this.f68159i));
        }
        v0();
        if (((Fragment) objectRef.element).isAdded()) {
            getChildFragmentManager().p().y((Fragment) objectRef.element).l();
        } else {
            getChildFragmentManager().p().c(R$id.fragmentContainer, (Fragment) objectRef.element, str).l();
        }
        if ((objectRef.element instanceof UGCImmVideoDialogPlayListFragment) && (view = getView()) != null) {
            view.post(new h(objectRef));
        }
    }

    public Function3 n0() {
        return UGCImmVideoPlayListDialog$bindingInflater$1.INSTANCE;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.DownloadBottomDialogTheme);
        Bundle arguments = getArguments();
        boolean z10 = true;
        if (arguments != null) {
            z10 = arguments.getBoolean("ISC_COLLECTION_LIST", true);
        }
        this.f68160j = z10;
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.g(onCreateDialog, "onCreateDialog(...)");
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(com.transsion.baseui.R$style.BaseBottomDialogAnimation);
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
        return onCreateDialog;
    }

    public void onViewCreated(View view, Bundle bundle) {
        AppCompatImageView appCompatImageView;
        ConstraintLayout constraintLayout;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        k kVar = (k) o0();
        if (!(kVar == null || (constraintLayout = kVar.f76866b) == null || (layoutParams = constraintLayout.getLayoutParams()) == null)) {
            layoutParams.height = u0();
        }
        k kVar2 = (k) o0();
        if (!(kVar2 == null || (appCompatImageView = kVar2.f76868d) == null)) {
            appCompatImageView.setOnClickListener(new e(this));
        }
        w0();
        initViewData();
    }
}
