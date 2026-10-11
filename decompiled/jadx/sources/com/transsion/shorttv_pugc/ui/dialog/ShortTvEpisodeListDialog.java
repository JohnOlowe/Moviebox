package com.transsion.shorttv_pugc.ui.dialog;

import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$style;
import com.transsion.shorttv_pugc.ShorttvModel;
import com.transsion.shorttv_pugc.base.dialog.BaseDialog;
import com.transsion.shorttv_pugc.ui.adapter.r;
import com.transsion.shorttv_pugc.ui.fragment.ShotTvDialogListFragment;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import com.transsion.web.api.WebConstants;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import ms.c;
import yr.b;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \"2\u00020\u0001:\u0001#B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/dialog/ShortTvEpisodeListDialog;", "Lcom/transsion/shorttv_pugc/base/dialog/BaseDialog;", "", "ops", "<init>", "(Ljava/lang/String;)V", "Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideo;", "item", "", "n0", "(Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideo;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "b", "Ljava/lang/String;", "getOps", "()Ljava/lang/String;", "Lms/c;", "c", "Lms/c;", "binding", "Lcom/transsion/shorttv_pugc/viewmodel/ShortTvViewModel;", "d", "Lkotlin/Lazy;", "k0", "()Lcom/transsion/shorttv_pugc/viewmodel/ShortTvViewModel;", "viewModel", "e", "a", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ShortTvEpisodeListDialog extends BaseDialog {

    /* renamed from: e  reason: collision with root package name */
    public static final a f66313e = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private final String f66314b;

    /* renamed from: c  reason: collision with root package name */
    private c f66315c;

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f66316d = FragmentViewModelLazyKt.a(this, Reflection.b(ShortTvViewModel.class), new ShortTvEpisodeListDialog$special$$inlined$activityViewModels$default$1(this), new ShortTvEpisodeListDialog$special$$inlined$activityViewModels$default$2(this));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public ShortTvEpisodeListDialog(String str) {
        super(R$layout.pugc_short_tv_dialog_episode_list);
        this.f66314b = str;
    }

    private final ShortTvViewModel k0() {
        return (ShortTvViewModel) this.f66316d.getValue();
    }

    /* access modifiers changed from: private */
    public static final void l0(ShortTvEpisodeListDialog shortTvEpisodeListDialog, View view) {
        shortTvEpisodeListDialog.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void m0(List list, Ref.ObjectRef objectRef, r rVar, ShortTvEpisodeListDialog shortTvEpisodeListDialog, Ref.ObjectRef objectRef2, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        T t11 = (IntRange) CollectionsKt.l0(list, i11);
        if (t11 != null && ((IntRange) objectRef.element).f() != t11.f()) {
            rVar.E1(t11);
            T k02 = shortTvEpisodeListDialog.getChildFragmentManager().k0(String.valueOf(t11.f()));
            if (k02 != null) {
                shortTvEpisodeListDialog.getChildFragmentManager().p().p((Fragment) objectRef2.element).y(k02).l();
            } else {
                k02 = ShotTvDialogListFragment.f66391p.a(t11);
                shortTvEpisodeListDialog.getChildFragmentManager().p().p((Fragment) objectRef2.element).c(R$id.content_container, k02, String.valueOf(t11.f())).l();
            }
            Intrinsics.f(k02, "null cannot be cast to non-null type com.transsion.shorttv_pugc.ui.fragment.ShotTvDialogListFragment");
            objectRef2.element = (ShotTvDialogListFragment) k02;
            objectRef.element = t11;
        }
    }

    public final void n0(ShorttvModel.UGCVideo uGCVideo) {
        Intrinsics.h(uGCVideo, WebConstants.FIELD_ITEM);
        k0().c0(uGCVideo.getEp());
        dismissAllowingStateLoss();
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.g(onCreateDialog, "onCreateDialog(...)");
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(R$style.ShortTvBottomDialogTheme);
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
        int i11;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        c a11 = c.a(view);
        a11.f75723c.setOnClickListener(new c(this));
        if (k0().p().size() > 50) {
            RecyclerView recyclerView = a11.f75725e;
            Intrinsics.e(recyclerView);
            b.e(recyclerView);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
            Integer num = (Integer) k0().s().f();
            if (num != null) {
                i11 = num.intValue();
            } else {
                i11 = 0;
            }
            List<T> s11 = ShortTvExtKt.s(k0().p().size(), 0, 1, (Object) null);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = CollectionsKt.i0(s11);
            for (T t11 : s11) {
                if (t11.o(i11)) {
                    objectRef.element = t11;
                }
            }
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = ShotTvDialogListFragment.f66391p.a((IntRange) objectRef.element);
            r rVar = new r((IntRange) objectRef.element);
            rVar.n1(s11);
            rVar.w1(new d(s11, objectRef, rVar, this, objectRef2));
            recyclerView.setAdapter(rVar);
            getChildFragmentManager().p().c(R$id.content_container, (Fragment) objectRef2.element, String.valueOf(i11)).l();
        } else {
            RecyclerView recyclerView2 = a11.f75725e;
            Intrinsics.g(recyclerView2, "tabsRv");
            b.b(recyclerView2);
            getChildFragmentManager().p().s(R$id.content_container, ShotTvDialogListFragment.f66391p.a(new IntRange(1, 50))).l();
        }
        this.f66315c = a11;
    }
}
