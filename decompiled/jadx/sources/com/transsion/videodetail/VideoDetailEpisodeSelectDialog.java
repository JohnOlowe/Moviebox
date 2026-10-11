package com.transsion.videodetail;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.i;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.R$id;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.dialog.BaseDialog;
import com.transsion.baseui.R$style;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.videodetail.adapter.b;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import java.util.List;
import jg.c;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001b\u0010\"\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/transsion/videodetail/VideoDetailEpisodeSelectDialog;", "Lcom/tn/lib/dialog/BaseDialog;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Ljx/a;", "a", "Ljx/a;", "dramaDialogEpisodeListBinding", "Landroidx/recyclerview/widget/GridLayoutManager;", "b", "Landroidx/recyclerview/widget/GridLayoutManager;", "gridLayoutManager", "Lcom/transsion/videodetail/adapter/b;", "c", "Lcom/transsion/videodetail/adapter/b;", "adapter", "Lcom/transsion/videodetail/VideoDetailViewModel;", "d", "Lkotlin/Lazy;", "d0", "()Lcom/transsion/videodetail/VideoDetailViewModel;", "videoDetailViewModel", "", "e", "J", "lastClickTime", "VideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class VideoDetailEpisodeSelectDialog extends BaseDialog {

    /* renamed from: a  reason: collision with root package name */
    private jx.a f69741a;

    /* renamed from: b  reason: collision with root package name */
    private GridLayoutManager f69742b;

    /* renamed from: c  reason: collision with root package name */
    private b f69743c;

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f69744d = FragmentViewModelLazyKt.a(this, Reflection.b(VideoDetailViewModel.class), new VideoDetailEpisodeSelectDialog$special$$inlined$activityViewModels$default$1(this), new VideoDetailEpisodeSelectDialog$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: e  reason: collision with root package name */
    private long f69745e;

    /* compiled from: source */
    static final class a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69746a;

        a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69746a = function1;
        }

        public final Function a() {
            return this.f69746a;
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
            this.f69746a.invoke(obj);
        }
    }

    public VideoDetailEpisodeSelectDialog() {
        super(R$layout.dialog_episode);
    }

    private final VideoDetailViewModel d0() {
        return (VideoDetailViewModel) this.f69744d.getValue();
    }

    /* access modifiers changed from: private */
    public static final void e0(VideoDetailEpisodeSelectDialog videoDetailEpisodeSelectDialog, View view) {
        videoDetailEpisodeSelectDialog.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void f0(VideoDetailEpisodeSelectDialog videoDetailEpisodeSelectDialog, b bVar, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        if (videoDetailEpisodeSelectDialog.f69745e == 0 || System.currentTimeMillis() - videoDetailEpisodeSelectDialog.f69745e > 1000) {
            videoDetailEpisodeSelectDialog.f69745e = System.currentTimeMillis();
            videoDetailEpisodeSelectDialog.d0().C((VideoDetailMediaSource) bVar.f0(i11));
            videoDetailEpisodeSelectDialog.dismissAllowingStateLoss();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit g0(VideoDetailEpisodeSelectDialog videoDetailEpisodeSelectDialog, List list) {
        jx.a aVar;
        RecyclerView recyclerView;
        ProgressBar progressBar;
        jx.a aVar2 = videoDetailEpisodeSelectDialog.f69741a;
        if (!(aVar2 == null || (progressBar = aVar2.f74250c) == null)) {
            c.g(progressBar);
        }
        if (list == null) {
            return Unit.f74408a;
        }
        if (!(list.size() < 24 || (aVar = videoDetailEpisodeSelectDialog.f69741a) == null || (recyclerView = aVar.f74251d) == null)) {
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            if (layoutParams != null) {
                ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                bVar.height = i.e(430.0f);
                recyclerView.setLayoutParams(bVar);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        }
        b bVar2 = videoDetailEpisodeSelectDialog.f69743c;
        if (bVar2 != null) {
            bVar2.q(list);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit h0(VideoDetailEpisodeSelectDialog videoDetailEpisodeSelectDialog, VideoDetailMediaSource videoDetailMediaSource) {
        b bVar = videoDetailEpisodeSelectDialog.f69743c;
        if (bVar != null) {
            bVar.H1(videoDetailMediaSource);
        }
        return Unit.f74408a;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BottomDialogTheme);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        com.google.android.material.bottomsheet.c cVar = new com.google.android.material.bottomsheet.c(requireContext(), R$style.BottomDialogTheme);
        cVar.k().U0(3);
        cVar.k().T0(true);
        return cVar;
    }

    public void onResume() {
        Window window;
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.getAttributes().gravity = 80;
            window.getAttributes().height = -2;
            View findViewById = window.findViewById(R$id.design_bottom_sheet);
            if (findViewById != null) {
                findViewById.setBackgroundResource(17170445);
            }
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        jx.a a11 = jx.a.a(view);
        a11.f74249b.setOnClickListener(new x0(this));
        ProgressBar progressBar = a11.f74250c;
        Intrinsics.g(progressBar, "pbLoading");
        c.k(progressBar);
        a11.f74251d.addItemDecoration(new com.transsion.videodetail.adapter.c(i.e(12.0f)));
        RecyclerView recyclerView = a11.f74251d;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(requireContext(), 3);
        this.f69742b = gridLayoutManager;
        recyclerView.setLayoutManager(gridLayoutManager);
        RecyclerView recyclerView2 = a11.f74251d;
        b bVar = new b(SubjectType.TV.getValue(), false, R$layout.item_video_detail_sel_dialog_episode);
        this.f69743c = bVar;
        bVar.w1(new y0(this, bVar));
        recyclerView2.setAdapter(bVar);
        this.f69741a = a11;
        d0().s().j(this, new a(new z0(this)));
        d0().x().j(this, new a(new a1(this)));
    }
}
