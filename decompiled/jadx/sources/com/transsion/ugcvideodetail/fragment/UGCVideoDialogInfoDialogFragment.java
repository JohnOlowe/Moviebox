package com.transsion.ugcvideodetail.fragment;

import ak.o;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bg.c;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.imageview.ShapeableImageView;
import com.noober.background.drawable.DrawableCreator;
import com.noober.background.view.BLTextView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.R$string;
import com.transsion.play.detail.fragment.BaseBottomDialogFragment;
import com.transsion.ugcvideodetail.R$drawable;
import com.transsion.ugcvideodetail.adapter.i;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCreator;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import com.transsion.ugcvideodetail.hepler.h;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import com.transsion.wrapperad.R$color;
import ej.f;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import qv.j;

@SourceDebugExtension
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0004R\u001b\u0010!\u001a\u00020\u001c8BX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/transsion/ugcvideodetail/fragment/UGCVideoDialogInfoDialogFragment;", "Lcom/transsion/play/detail/fragment/BaseBottomDialogFragment;", "Lqv/j;", "<init>", "()V", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "video", "", "F0", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;)V", "G0", "D0", "", "isSubscribed", "I0", "(Z)V", "E0", "Landroid/view/LayoutInflater;", "inflater", "w0", "(Landroid/view/LayoutInflater;)Lqv/j;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "initViewModel", "initListener", "retryLoadData", "Lcom/transsion/ugcvideodetail/viewmodel/UGCVideoDetailViewModel;", "b", "Lkotlin/Lazy;", "v0", "()Lcom/transsion/ugcvideodetail/viewmodel/UGCVideoDetailViewModel;", "mViewModel", "c", "a", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCVideoDialogInfoDialogFragment extends BaseBottomDialogFragment<j> {

    /* renamed from: c  reason: collision with root package name */
    public static final a f68303c = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f68304b = FragmentViewModelLazyKt.a(this, Reflection.b(UGCVideoDetailViewModel.class), new UGCVideoDialogInfoDialogFragment$special$$inlined$activityViewModels$default$1(this), new UGCVideoDialogInfoDialogFragment$special$$inlined$activityViewModels$default$2(this));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCVideoDialogInfoDialogFragment a() {
            return new UGCVideoDialogInfoDialogFragment();
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f68305a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f68305a = function1;
        }

        public final Function a() {
            return this.f68305a;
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
            this.f68305a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final void A0(UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment, View view) {
        uGCVideoDialogInfoDialogFragment.E0();
    }

    /* access modifiers changed from: private */
    public static final Unit B0(UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment, UGCVideo uGCVideo) {
        if (uGCVideo == null) {
            return Unit.f74408a;
        }
        uGCVideoDialogInfoDialogFragment.F0(uGCVideo);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit C0(UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment, Pair pair) {
        UGCVideoCreator creator;
        Boolean hasSubscribe;
        if (pair != null) {
            uGCVideoDialogInfoDialogFragment.I0(((Boolean) pair.getSecond()).booleanValue());
        } else {
            UGCVideo uGCVideo = (UGCVideo) uGCVideoDialogInfoDialogFragment.v0().G().f();
            if (!(uGCVideo == null || (creator = uGCVideo.getCreator()) == null || (hasSubscribe = creator.getHasSubscribe()) == null)) {
                uGCVideoDialogInfoDialogFragment.I0(hasSubscribe.booleanValue());
            }
        }
        return Unit.f74408a;
    }

    private final void D0() {
        UGCVideoCreator creator;
        String uid;
        UGCVideo uGCVideo = (UGCVideo) v0().G().f();
        if (uGCVideo != null && (creator = uGCVideo.getCreator()) != null && (uid = creator.getUid()) != null) {
            boolean z10 = !Intrinsics.c(creator.getHasSubscribe(), Boolean.TRUE);
            I0(z10);
            v0().n0(uid, z10);
        }
    }

    private final void E0() {
        FragmentActivity fragmentActivity;
        UGCVideoCreator creator;
        String uid;
        Context context = getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        UGCVideo uGCVideo = (UGCVideo) v0().G().f();
        if (uGCVideo != null && fragmentActivity != null && !fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed() && (creator = uGCVideo.getCreator()) != null && (uid = creator.getUid()) != null) {
            Navigator.x(TheRouter.c("/profile/user_profile").K("userId", uid), requireContext(), (c) null, 2, (Object) null);
        }
    }

    private final void F0(UGCVideo uGCVideo) {
        RecyclerView recyclerView;
        BLTextView bLTextView;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        AppCompatTextView appCompatTextView4;
        ShapeableImageView shapeableImageView;
        AppCompatTextView appCompatTextView5;
        j jVar = (j) getMViewBinding();
        if (!(jVar == null || (appCompatTextView5 = jVar.f76862i) == null)) {
            appCompatTextView5.setText(uGCVideo.getTitle());
        }
        UGCVideoCreator creator = uGCVideo.getCreator();
        if (creator != null) {
            j jVar2 = (j) getMViewBinding();
            if (!(jVar2 == null || (shapeableImageView = jVar2.f76856c) == null)) {
                f.a aVar = f.f61182a;
                Context context = shapeableImageView.getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b i11 = aVar.m(context).i(R$color.white_20);
                String avatar = creator.getAvatar();
                if (avatar == null) {
                    avatar = "";
                }
                i11.g(avatar).d(shapeableImageView);
            }
            j jVar3 = (j) getMViewBinding();
            if (!(jVar3 == null || (appCompatTextView4 = jVar3.f76863j) == null)) {
                appCompatTextView4.setText(creator.getNickname());
            }
            I0(Intrinsics.c(creator.getHasSubscribe(), Boolean.TRUE));
        }
        String description = uGCVideo.getDescription();
        if (description == null || description.length() == 0) {
            j jVar4 = (j) getMViewBinding();
            if (!(jVar4 == null || (appCompatTextView = jVar4.f76858e) == null)) {
                appCompatTextView.setVisibility(8);
            }
        } else {
            j jVar5 = (j) getMViewBinding();
            if (!(jVar5 == null || (appCompatTextView3 = jVar5.f76858e) == null)) {
                appCompatTextView3.setText(uGCVideo.getDescription());
            }
            j jVar6 = (j) getMViewBinding();
            if (!(jVar6 == null || (appCompatTextView2 = jVar6.f76858e) == null)) {
                appCompatTextView2.setVisibility(0);
            }
        }
        G0(uGCVideo);
        if (o.f50104a.i()) {
            j jVar7 = (j) getMViewBinding();
            if (!(jVar7 == null || (bLTextView = jVar7.f76860g) == null)) {
                bLTextView.setVisibility(8);
            }
            j jVar8 = (j) getMViewBinding();
            if (jVar8 != null && (recyclerView = jVar8.f76857d) != null) {
                recyclerView.setVisibility(8);
            }
        }
    }

    private final void G0(UGCVideo uGCVideo) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        Collection filteredHashTags = uGCVideo.getFilteredHashTags();
        if (filteredHashTags == null || filteredHashTags.isEmpty()) {
            j jVar = (j) getMViewBinding();
            if (jVar != null && (recyclerView = jVar.f76857d) != null) {
                recyclerView.setVisibility(8);
                return;
            }
            return;
        }
        j jVar2 = (j) getMViewBinding();
        if (!(jVar2 == null || (recyclerView3 = jVar2.f76857d) == null)) {
            recyclerView3.setVisibility(0);
        }
        List<UGCVideoHashTag> filteredHashTags2 = uGCVideo.getFilteredHashTags();
        Intrinsics.e(filteredHashTags2);
        i iVar = new i(filteredHashTags2, false, 2, (DefaultConstructorMarker) null);
        j jVar3 = (j) getMViewBinding();
        if (!(jVar3 == null || (recyclerView2 = jVar3.f76857d) == null)) {
            recyclerView2.setAdapter(iVar);
        }
        iVar.w1(new f1(uGCVideo, this));
    }

    /* access modifiers changed from: private */
    public static final void H0(UGCVideo uGCVideo, UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        UGCVideoHashTag uGCVideoHashTag;
        UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment;
        String str;
        String str2;
        String str3;
        String str4;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        List<UGCVideoHashTag> filteredHashTags = uGCVideo.getFilteredHashTags();
        if (filteredHashTags != null) {
            uGCVideoHashTag = (UGCVideoHashTag) CollectionsKt.l0(filteredHashTags, i11);
        } else {
            uGCVideoHashTag = null;
        }
        Fragment parentFragment = uGCVideoDialogInfoDialogFragment.getParentFragment();
        if (parentFragment instanceof UGCVideoDetailBaseFragment) {
            uGCVideoDetailBaseFragment = (UGCVideoDetailBaseFragment) parentFragment;
        } else {
            uGCVideoDetailBaseFragment = null;
        }
        h hVar = h.f68502a;
        if (uGCVideoHashTag != null) {
            str = uGCVideoHashTag.getTag();
        } else {
            str = null;
        }
        if (uGCVideoDetailBaseFragment != null) {
            str2 = uGCVideoDetailBaseFragment.C0();
        } else {
            str2 = null;
        }
        if (uGCVideoDetailBaseFragment != null) {
            str3 = uGCVideoDetailBaseFragment.A0();
        } else {
            str3 = null;
        }
        if (uGCVideoDetailBaseFragment != null) {
            str4 = uGCVideoDetailBaseFragment.z0();
        } else {
            str4 = null;
        }
        h.b(hVar, "/ugc_video/detail", "hash_tag", uGCVideo, str, str2, str3, str4, (Boolean) null, (Integer) null, 384, (Object) null);
        List<UGCVideoHashTag> filteredHashTags2 = uGCVideo.getFilteredHashTags();
        if (filteredHashTags2 != null) {
            new ArrayList(filteredHashTags2);
        } else {
            new ArrayList();
        }
        Navigator.x(TheRouter.c("/home/hashtag").I("titleHashTag", uGCVideoHashTag).K("UGCVideoId", uGCVideo.getUgcVideoId()), uGCVideoDialogInfoDialogFragment.requireContext(), (c) null, 2, (Object) null);
    }

    private final void I0(boolean z10) {
        BLTextView bLTextView;
        j jVar = (j) getMViewBinding();
        if (jVar != null && (bLTextView = jVar.f76860g) != null) {
            if (z10) {
                bLTextView.setBackground(new DrawableCreator.Builder().setSolidColor(androidx.core.content.b.getColor(bLTextView.getContext(), com.tn.lib.widget.R$color.white_10)).setCornersRadius((float) a0.a(4.0f)).build());
                bLTextView.setTextColor(androidx.core.content.b.getColor(bLTextView.getContext(), com.tn.lib.widget.R$color.white));
                bLTextView.setCompoundDrawablesWithIntrinsicBounds(R$drawable.ugc_video_detail_ic_subscribed_hook, 0, 0, 0);
                bLTextView.setText(bLTextView.getContext().getString(R$string.str_Subscribed));
                return;
            }
            bLTextView.setBackground(new DrawableCreator.Builder().setSolidColor(androidx.core.content.b.getColor(bLTextView.getContext(), com.tn.lib.widget.R$color.white)).setCornersRadius((float) a0.a(4.0f)).build());
            bLTextView.setTextColor(androidx.core.content.b.getColor(bLTextView.getContext(), com.tn.lib.widget.R$color.gray_dark_00));
            bLTextView.setCompoundDrawablesWithIntrinsicBounds(R$drawable.ugc_video_detail_ic_subscribe_add, 0, 0, 0);
            bLTextView.setText(bLTextView.getContext().getString(R$string.str_Subscribe));
        }
    }

    private final UGCVideoDetailViewModel v0() {
        return (UGCVideoDetailViewModel) this.f68304b.getValue();
    }

    /* access modifiers changed from: private */
    public static final void x0(UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment, View view) {
        BaseBottomDialogFragment.m0(uGCVideoDialogInfoDialogFragment, false, 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void y0(UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment, View view) {
        uGCVideoDialogInfoDialogFragment.D0();
    }

    /* access modifiers changed from: private */
    public static final void z0(UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment, View view) {
        uGCVideoDialogInfoDialogFragment.E0();
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        AppCompatTextView appCompatTextView;
        ShapeableImageView shapeableImageView;
        BLTextView bLTextView;
        AppCompatImageView appCompatImageView;
        j jVar = (j) getMViewBinding();
        if (!(jVar == null || (appCompatImageView = jVar.f76855b) == null)) {
            appCompatImageView.setOnClickListener(new b1(this));
        }
        j jVar2 = (j) getMViewBinding();
        if (!(jVar2 == null || (bLTextView = jVar2.f76860g) == null)) {
            bLTextView.setOnClickListener(new c1(this));
        }
        j jVar3 = (j) getMViewBinding();
        if (!(jVar3 == null || (shapeableImageView = jVar3.f76856c) == null)) {
            shapeableImageView.setOnClickListener(new d1(this));
        }
        j jVar4 = (j) getMViewBinding();
        if (jVar4 != null && (appCompatTextView = jVar4.f76863j) != null) {
            appCompatTextView.setOnClickListener(new e1(this));
        }
    }

    public void initViewData() {
        RecyclerView recyclerView;
        j jVar = (j) getMViewBinding();
        if (jVar != null && (recyclerView = jVar.f76857d) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
            recyclerView.addItemDecoration(new ig.c(dk.a.b(12), dk.a.b(8)));
        }
    }

    public void initViewModel() {
        v0().G().j(this, new b(new z0(this)));
        v0().R().j(this, new b(new a1(this)));
    }

    /* renamed from: w0 */
    public j getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        j c11 = j.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void retryLoadData() {
    }
}
