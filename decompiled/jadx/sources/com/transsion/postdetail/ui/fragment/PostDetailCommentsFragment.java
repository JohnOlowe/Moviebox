package com.transsion.postdetail.ui.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import com.blankj.utilcode.util.a0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.imageview.ShapeableImageView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.util.l;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.postdetail.R$drawable;
import com.transsion.postdetail.R$mipmap;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.bean.CommentLikeBean;
import com.transsion.postdetail.bean.CommentListBean;
import com.transsion.postdetail.comment.t;
import com.transsion.postdetail.ui.dialog.ImmVideoCommentDialog;
import com.transsion.postdetail.ui.fragment.CommentFragment;
import com.transsion.postdetail.util.e;
import com.transsion.postdetail.viewmodel.CommentViewModel;
import com.transsion.postdetail.viewmodel.PostDetailCommentsFragmentViewModel;
import com.transsion.postdetail.viewmodel.PostDetailViewModel;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.a;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.LikeEvent;
import com.transsnet.loginapi.ILoginApi;
import ej.f;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.y0;
import nh.m;
import so.o;

@SourceDebugExtension
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 [2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00052\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u0017\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0012H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0005H\u0016¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0005H\u0016¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J\r\u0010)\u001a\u00020\u0005¢\u0006\u0004\b)\u0010\u0004J\u0017\u0010+\u001a\u00020\u00052\b\b\u0002\u0010*\u001a\u00020\u0012¢\u0006\u0004\b+\u0010\u0015J\r\u0010,\u001a\u00020\u0005¢\u0006\u0004\b,\u0010\u0004J\r\u0010-\u001a\u00020\u0005¢\u0006\u0004\b-\u0010\u0004R\u0018\u00100\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u0002088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u001b\u0010C\u001a\u00020>8BX\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020D8BX\u0002¢\u0006\f\n\u0004\bE\u0010@\u001a\u0004\bF\u0010GR\u001d\u0010M\u001a\u0004\u0018\u00010I8BX\u0002¢\u0006\f\n\u0004\bJ\u0010@\u001a\u0004\bK\u0010LR\"\u0010Q\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\u00050N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010X\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010Z\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bY\u00106¨\u0006\\"}, d2 = {"Lcom/transsion/postdetail/ui/fragment/PostDetailCommentsFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lso/o;", "<init>", "()V", "", "observeLike", "V0", "updateOperationViewState", "", "code", "W0", "(Ljava/lang/String;)V", "", "Lcom/transsion/moviedetailapi/bean/CommentBean;", "commentList", "b1", "(Ljava/util/List;)V", "", "likeState", "U0", "(Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroyView", "Landroid/view/LayoutInflater;", "inflater", "G0", "(Landroid/view/LayoutInflater;)Lso/o;", "getPageStateLayoutTitle", "()Ljava/lang/String;", "isAudioShowNoNetworkLayout", "()Z", "isMonitorNetworkState", "initViewData", "initViewModel", "initListener", "retryLoadData", "loadDefaultData", "clickLike", "isOpenEdittext", "R0", "doShare", "clickDownload", "a", "Lcom/transsion/moviedetailapi/bean/CommentBean;", "commentBean", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "b", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "mPostSubjectItem", "c", "Ljava/lang/String;", "tranOps", "", "d", "I", "page", "e", "mPerPage", "Lcom/transsion/postdetail/viewmodel/PostDetailCommentsFragmentViewModel;", "f", "Lkotlin/Lazy;", "E0", "()Lcom/transsion/postdetail/viewmodel/PostDetailCommentsFragmentViewModel;", "mViewModel", "Lcom/transsion/postdetail/viewmodel/PostDetailViewModel;", "g", "F0", "()Lcom/transsion/postdetail/viewmodel/PostDetailViewModel;", "postDetailViewModel", "Lcom/transsnet/loginapi/ILoginApi;", "h", "getMLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "mLoginApi", "Lkotlin/Function1;", "i", "Lkotlin/jvm/functions/Function1;", "operationViewVisibilityCallback", "Lcom/transsion/postdetail/viewmodel/CommentViewModel;", "j", "Lcom/transsion/postdetail/viewmodel/CommentViewModel;", "mCommentViewModel", "k", "Z", "isOpenMeasureViewVisibility", "l", "pageName", "m", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated
/* compiled from: source */
public final class PostDetailCommentsFragment extends PageStatusFragment<o> {

    /* renamed from: m  reason: collision with root package name */
    public static final a f58448m = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private CommentBean f58449a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public PostSubjectItem f58450b;

    /* renamed from: c  reason: collision with root package name */
    private String f58451c;

    /* renamed from: d  reason: collision with root package name */
    private int f58452d = 1;

    /* renamed from: e  reason: collision with root package name */
    private int f58453e = 1;

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f58454f = LazyKt.b(new v1());

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f58455g;

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f58456h;

    /* renamed from: i  reason: collision with root package name */
    private Function1 f58457i;

    /* renamed from: j  reason: collision with root package name */
    private CommentViewModel f58458j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f58459k;

    /* renamed from: l  reason: collision with root package name */
    private String f58460l;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements com.transsion.share.share.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PostDetailCommentsFragment f58461a;

        b(PostDetailCommentsFragment postDetailCommentsFragment) {
            this.f58461a = postDetailCommentsFragment;
        }

        public void a(String str, PostType postType) {
            Intrinsics.h(str, "id");
            this.f58461a.F0().r(str);
        }

        public void b(String str) {
            new Intent().putExtra("id", str);
            Activity b11 = com.blankj.utilcode.util.a.b();
            if (b11 != null) {
                b11.finish();
            }
        }

        public void c(String str, String str2, String str3, String str4) {
            Intrinsics.h(str, "url");
            Intrinsics.h(str2, "fileName");
            Intrinsics.h(str3, "fileSize");
            Intrinsics.h(str4, "fileImage");
        }

        public void d(String str) {
            Intrinsics.h(str, "id");
        }

        public void e(String str) {
            a.C0741a.c(this, str);
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f58462a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f58462a = function1;
        }

        public final Function a() {
            return this.f58462a;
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
            this.f58462a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class d implements CommentFragment.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PostDetailCommentsFragment f58463a;

        d(PostDetailCommentsFragment postDetailCommentsFragment) {
            this.f58463a = postDetailCommentsFragment;
        }

        public void a(long j11) {
            Stat stat;
            Stat stat2;
            Long commentCount;
            PostSubjectItem A0 = this.f58463a.f58450b;
            if (A0 == null || (stat2 = A0.getStat()) == null || (commentCount = stat2.getCommentCount()) == null || commentCount.longValue() != j11) {
                PostSubjectItem A02 = this.f58463a.f58450b;
                if (!(A02 == null || (stat = A02.getStat()) == null)) {
                    stat.setCommentCount(Long.valueOf(j11));
                }
                if (j11 == 0) {
                    this.f58463a.V0();
                    this.f58463a.updateOperationViewState();
                    return;
                }
                this.f58463a.loadDefaultData();
            }
        }
    }

    public PostDetailCommentsFragment() {
        PostDetailCommentsFragment$special$$inlined$viewModels$default$1 postDetailCommentsFragment$special$$inlined$viewModels$default$1 = new PostDetailCommentsFragment$special$$inlined$viewModels$default$1(this);
        this.f58455g = FragmentViewModelLazyKt.a(this, Reflection.b(PostDetailViewModel.class), new PostDetailCommentsFragment$special$$inlined$viewModels$default$2(postDetailCommentsFragment$special$$inlined$viewModels$default$1), new PostDetailCommentsFragment$special$$inlined$viewModels$default$3(postDetailCommentsFragment$special$$inlined$viewModels$default$1, this));
        this.f58456h = LazyKt.b(new w1());
        this.f58457i = new x1();
        this.f58459k = true;
    }

    private final PostDetailCommentsFragmentViewModel E0() {
        return (PostDetailCommentsFragmentViewModel) this.f58454f.getValue();
    }

    /* access modifiers changed from: private */
    public final PostDetailViewModel F0() {
        return (PostDetailViewModel) this.f58455g.getValue();
    }

    /* access modifiers changed from: private */
    public static final void H0(PostDetailCommentsFragment postDetailCommentsFragment, View view) {
        postDetailCommentsFragment.R0(true);
    }

    /* access modifiers changed from: private */
    public static final Unit I0(PostDetailCommentsFragment postDetailCommentsFragment) {
        S0(postDetailCommentsFragment, false, 1, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void J0(PostDetailCommentsFragment postDetailCommentsFragment, View view) {
        String str;
        Navigator c11 = TheRouter.c("/profile/user_profile");
        CommentBean commentBean = postDetailCommentsFragment.f58449a;
        if (commentBean != null) {
            str = commentBean.getUid();
        } else {
            str = null;
        }
        Navigator.x(c11.K("userId", str), postDetailCommentsFragment.requireContext(), (bg.c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit L0(CommentLikeBean commentLikeBean) {
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit M0(PostDetailCommentsFragment postDetailCommentsFragment, CommentListBean commentListBean) {
        boolean z10;
        List<CommentBean> list;
        AppCompatTextView appCompatTextView;
        Group group;
        List<CommentBean> commentList;
        if (commentListBean == null || (commentList = commentListBean.getCommentList()) == null) {
            z10 = true;
        } else {
            z10 = commentList.isEmpty();
        }
        if (z10) {
            postDetailCommentsFragment.V0();
            postDetailCommentsFragment.updateOperationViewState();
        } else {
            o oVar = (o) postDetailCommentsFragment.getMViewBinding();
            if (!(oVar == null || (group = oVar.f63470c) == null)) {
                group.setVisibility(0);
            }
            o oVar2 = (o) postDetailCommentsFragment.getMViewBinding();
            if (!(oVar2 == null || (appCompatTextView = oVar2.f63480m) == null)) {
                appCompatTextView.setVisibility(8);
            }
            if (commentListBean != null) {
                list = commentListBean.getCommentList();
            } else {
                list = null;
            }
            postDetailCommentsFragment.b1(list);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit N0(PostDetailCommentsFragment postDetailCommentsFragment, String str) {
        Intrinsics.e(str);
        postDetailCommentsFragment.W0(str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final PostDetailCommentsFragmentViewModel O0() {
        return new PostDetailCommentsFragmentViewModel();
    }

    /* access modifiers changed from: private */
    public static final Unit P0(PostDetailCommentsFragment postDetailCommentsFragment, LikeEvent likeEvent) {
        String str;
        Stat stat;
        Stat stat2;
        Long likeCount;
        Stat stat3;
        Stat stat4;
        Long likeCount2;
        Intrinsics.h(likeEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            Result.Companion companion = Result.Companion;
            PostSubjectItem postSubjectItem = postDetailCommentsFragment.f58450b;
            Long l11 = null;
            if (postSubjectItem != null) {
                str = postSubjectItem.getPostId();
            } else {
                str = null;
            }
            if (!TextUtils.equals(str, likeEvent.getSubjectId())) {
                return Unit.f74408a;
            }
            PostSubjectItem postSubjectItem2 = postDetailCommentsFragment.f58450b;
            if (postSubjectItem2 != null) {
                postSubjectItem2.setHasLike(Boolean.valueOf(likeEvent.getLike()));
            }
            if (likeEvent.getLike()) {
                PostSubjectItem postSubjectItem3 = postDetailCommentsFragment.f58450b;
                if (!(postSubjectItem3 == null || (stat3 = postSubjectItem3.getStat()) == null)) {
                    PostSubjectItem postSubjectItem4 = postDetailCommentsFragment.f58450b;
                    if (!(postSubjectItem4 == null || (stat4 = postSubjectItem4.getStat()) == null || (likeCount2 = stat4.getLikeCount()) == null)) {
                        l11 = Long.valueOf(likeCount2.longValue() + 1);
                    }
                    stat3.setLikeCount(l11);
                }
            } else {
                PostSubjectItem postSubjectItem5 = postDetailCommentsFragment.f58450b;
                if (!(postSubjectItem5 == null || (stat = postSubjectItem5.getStat()) == null)) {
                    PostSubjectItem postSubjectItem6 = postDetailCommentsFragment.f58450b;
                    if (!(postSubjectItem6 == null || (stat2 = postSubjectItem6.getStat()) == null || (likeCount = stat2.getLikeCount()) == null)) {
                        l11 = Long.valueOf(likeCount.longValue() - 1);
                    }
                    stat.setLikeCount(l11);
                }
            }
            postDetailCommentsFragment.updateOperationViewState();
            Result.m1constructorimpl(Unit.f74408a);
            return Unit.f74408a;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit Q0(int i11) {
        return Unit.f74408a;
    }

    public static /* synthetic */ void S0(PostDetailCommentsFragment postDetailCommentsFragment, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        postDetailCommentsFragment.R0(z10);
    }

    /* access modifiers changed from: private */
    public static final Unit T0(PostDetailCommentsFragment postDetailCommentsFragment, String str, Boolean bool) {
        String str2;
        boolean z10;
        CommentBean commentBean = postDetailCommentsFragment.f58449a;
        if (commentBean != null) {
            str2 = commentBean.getCommentId();
        } else {
            str2 = null;
        }
        if (TextUtils.equals(str, str2)) {
            CommentBean commentBean2 = postDetailCommentsFragment.f58449a;
            if (commentBean2 != null) {
                commentBean2.setLikeStatu(bool);
            }
            if (bool != null) {
                z10 = bool.booleanValue();
            } else {
                z10 = false;
            }
            postDetailCommentsFragment.U0(z10);
        }
        return Unit.f74408a;
    }

    private final void U0(boolean z10) {
        int i11;
        AppCompatImageView appCompatImageView;
        if (z10) {
            i11 = R$mipmap.ic_comment_item_liked;
        } else {
            i11 = R$drawable.ic_like_comment_normal;
        }
        o oVar = (o) getMViewBinding();
        if (oVar != null && (appCompatImageView = oVar.f63473f) != null) {
            appCompatImageView.setImageResource(i11);
        }
    }

    /* access modifiers changed from: private */
    public final void V0() {
        AppCompatTextView appCompatTextView;
        Group group;
        o oVar = (o) getMViewBinding();
        if (!(oVar == null || (group = oVar.f63470c) == null)) {
            group.setVisibility(8);
        }
        o oVar2 = (o) getMViewBinding();
        if (oVar2 != null && (appCompatTextView = oVar2.f63480m) != null) {
            appCompatTextView.setVisibility(0);
        }
    }

    private final void W0(String str) {
        String str2;
        String postId;
        if (TextUtils.equals("0", str)) {
            PostSubjectItem postSubjectItem = this.f58450b;
            if (!(postSubjectItem == null || (postId = postSubjectItem.getPostId()) == null)) {
                ty.b.f77254a.a().e(postId);
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        h hVar = h.f33286a;
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            str2 = activity2.getString(R$string.delete_post_failed);
        } else {
            str2 = null;
        }
        hVar.l(str2);
    }

    /* access modifiers changed from: private */
    public static final Unit X0(PostDetailCommentsFragment postDetailCommentsFragment) {
        postDetailCommentsFragment.clickLike();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Y0(PostDetailCommentsFragment postDetailCommentsFragment) {
        S0(postDetailCommentsFragment, false, 1, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Z0(PostDetailCommentsFragment postDetailCommentsFragment) {
        postDetailCommentsFragment.doShare();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit a1(PostDetailCommentsFragment postDetailCommentsFragment) {
        postDetailCommentsFragment.clickDownload();
        return Unit.f74408a;
    }

    private final void b1(List list) {
        String str;
        String str2;
        long j11;
        Boolean likeStatu;
        Long createdAt;
        Subject subject;
        String subjectId;
        if (list != null && !list.isEmpty()) {
            boolean z10 = false;
            this.f58449a = (CommentBean) list.get(0);
            o oVar = (o) getMViewBinding();
            if (oVar != null) {
                ShapeableImageView shapeableImageView = oVar.f63475h;
                int a11 = a0.a(32.0f);
                f.a aVar = f.f61182a;
                Context context = shapeableImageView.getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b m11 = aVar.m(context);
                CommentBean commentBean = this.f58449a;
                if (commentBean == null || (str = commentBean.getAvatarUrl()) == null) {
                    str = "";
                }
                f.b c11 = m11.g(str).m(a11).c(a11);
                Intrinsics.e(shapeableImageView);
                c11.d(shapeableImageView);
                AppCompatTextView appCompatTextView = oVar.f63476i;
                CommentBean commentBean2 = this.f58449a;
                String str3 = null;
                if (commentBean2 != null) {
                    str2 = commentBean2.getNickName();
                } else {
                    str2 = null;
                }
                appCompatTextView.setText(str2);
                AppCompatTextView appCompatTextView2 = oVar.f63471d;
                PostSubjectItem postSubjectItem = this.f58450b;
                boolean z11 = true;
                if (!(postSubjectItem == null || (subject = postSubjectItem.getSubject()) == null || (subjectId = subject.getSubjectId()) == null || subjectId.length() <= 0)) {
                    z10 = true;
                }
                Intrinsics.e(appCompatTextView2);
                CommentBean commentBean3 = this.f58449a;
                if (commentBean3 != null) {
                    str3 = commentBean3.getContent();
                }
                l.f(appCompatTextView2, str3, !z10, new i1(z10, this));
                AppCompatTextView appCompatTextView3 = oVar.f63472e;
                t tVar = t.f57667a;
                FragmentActivity requireActivity = requireActivity();
                Intrinsics.g(requireActivity, "requireActivity(...)");
                CommentBean commentBean4 = this.f58449a;
                if (commentBean4 == null || (createdAt = commentBean4.getCreatedAt()) == null) {
                    j11 = 0;
                } else {
                    j11 = createdAt.longValue();
                }
                appCompatTextView3.setText(tVar.c(requireActivity, j11));
                CommentBean commentBean5 = this.f58449a;
                if (!(commentBean5 == null || (likeStatu = commentBean5.getLikeStatu()) == null)) {
                    z11 = likeStatu.booleanValue();
                }
                U0(z11);
                updateOperationViewState();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit c1(boolean z10, PostDetailCommentsFragment postDetailCommentsFragment, View view, String str) {
        Subject subject;
        String str2;
        String str3;
        String str4;
        User user;
        Subject subject2;
        ResourceDetectors resourceDetector;
        if (z10) {
            DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
            FragmentActivity requireActivity = postDetailCommentsFragment.requireActivity();
            Intrinsics.g(requireActivity, "requireActivity(...)");
            PostSubjectItem postSubjectItem = postDetailCommentsFragment.f58450b;
            if (postSubjectItem != null) {
                subject = postSubjectItem.getSubject();
            } else {
                subject = null;
            }
            Intrinsics.e(str);
            PostSubjectItem postSubjectItem2 = postDetailCommentsFragment.f58450b;
            if (postSubjectItem2 != null) {
                str2 = postSubjectItem2.getOps();
            } else {
                str2 = null;
            }
            PostSubjectItem postSubjectItem3 = postDetailCommentsFragment.f58450b;
            if (postSubjectItem3 == null || (subject2 = postSubjectItem3.getSubject()) == null || (resourceDetector = subject2.getResourceDetector()) == null || (str3 = resourceDetector.getResourceLink()) == null) {
                str3 = "";
            }
            String str5 = str3;
            PostSubjectItem postSubjectItem4 = postDetailCommentsFragment.f58450b;
            if (postSubjectItem4 == null || (user = postSubjectItem4.getUser()) == null) {
                str4 = null;
            } else {
                str4 = user.getNickname();
            }
            a11.U(requireActivity, subject, str, "postdetail", str2, str5, str4);
        }
        return Unit.f74408a;
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi) this.f58456h.getValue();
    }

    /* access modifiers changed from: private */
    public static final ILoginApi mLoginApi_delegate$lambda$1() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    private final void observeLike() {
        o1 o1Var = new o1(this);
        String name = LikeEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, o1Var);
    }

    /* access modifiers changed from: private */
    public final void updateOperationViewState() {
        AppCompatTextView appCompatTextView;
        long j11;
        Stat stat;
        Long commentCount;
        o oVar = (o) getMViewBinding();
        if (oVar != null) {
            o oVar2 = (o) getMViewBinding();
            if (!(oVar2 == null || (appCompatTextView = oVar2.f63479l) == null)) {
                PostSubjectItem postSubjectItem = this.f58450b;
                if (postSubjectItem == null || (stat = postSubjectItem.getStat()) == null || (commentCount = stat.getCommentCount()) == null) {
                    j11 = 0;
                } else {
                    j11 = commentCount.longValue();
                }
                appCompatTextView.setText(j11 + " Comments");
            }
            oVar.f63478k.showData(this.f58450b, new j1(this), new k1(this), new l1(this), new m1(this));
        }
    }

    /* renamed from: G0 */
    public o getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        o c11 = o.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final void R0(boolean z10) {
        ImmVideoCommentDialog b11 = ImmVideoCommentDialog.a.b(ImmVideoCommentDialog.f58302m, this.f58450b, (String) null, (String) null, (String) null, 14, (Object) null);
        b11.z0(new n1(this));
        b11.A0(new d(this));
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
        b11.show(childFragmentManager, "tag_post_detail_comments_fragment");
        if (z10) {
            b11.B0();
            b11.y0(this.f58449a);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:56:0x00a5  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0160  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0165  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0173  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0178  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0186  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x018b  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x01a5  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x01ab  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01c3  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01c5  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x01cb  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x01e5  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x01e8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void clickDownload() {
        /*
            r98 = this;
            r0 = r98
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.f58450b
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L_0x0022
            com.transsion.moviedetailapi.bean.Media r1 = r1.getMedia()
            if (r1 == 0) goto L_0x0022
            java.util.List r1 = r1.getAudio()
            if (r1 == 0) goto L_0x0022
            r4 = r1
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L_0x0022
            java.lang.Object r1 = r1.get(r2)
            goto L_0x0023
        L_0x0022:
            r1 = r3
        L_0x0023:
            com.transsion.moviedetailapi.bean.PostSubjectItem r4 = r0.f58450b
            if (r4 == 0) goto L_0x002c
            java.lang.String r4 = r4.getTitle()
            goto L_0x002d
        L_0x002c:
            r4 = r3
        L_0x002d:
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 == 0) goto L_0x003d
            com.transsion.moviedetailapi.bean.PostSubjectItem r4 = r0.f58450b
            if (r4 == 0) goto L_0x003c
            java.lang.String r4 = r4.getContent()
            goto L_0x003d
        L_0x003c:
            r4 = r3
        L_0x003d:
            r8 = r4
            com.transsion.moviedetailapi.bean.PostSubjectItem r4 = r0.f58450b
            if (r4 == 0) goto L_0x0048
            r5 = 1
            java.lang.String r2 = com.transsion.moviedetailapi.bean.PostSubjectItem.getCoverUrl$default(r4, r2, r5, r3)
            goto L_0x0049
        L_0x0048:
            r2 = r3
        L_0x0049:
            boolean r4 = android.text.TextUtils.isEmpty(r2)
            java.lang.String r97 = ""
            if (r4 == 0) goto L_0x0069
            com.transsion.moviedetailapi.bean.PostSubjectItem r2 = r0.f58450b
            if (r2 == 0) goto L_0x0067
            com.transsion.moviedetailapi.bean.Media r2 = r2.getMedia()
            if (r2 == 0) goto L_0x0067
            com.transsion.moviedetailapi.bean.Cover r2 = r2.getCover()
            if (r2 == 0) goto L_0x0067
            java.lang.String r2 = r2.getUrl()
            if (r2 != 0) goto L_0x0069
        L_0x0067:
            r2 = r97
        L_0x0069:
            r9 = r2
            com.transsion.moviedetailapi.bean.PostSubjectItem r2 = r0.f58450b
            if (r2 == 0) goto L_0x0073
            com.transsion.moviedetailapi.bean.Subject r2 = r2.getSubject()
            goto L_0x0074
        L_0x0073:
            r2 = r3
        L_0x0074:
            if (r2 == 0) goto L_0x008e
            com.transsion.moviedetailapi.bean.PostSubjectItem r2 = r0.f58450b
            if (r2 == 0) goto L_0x008c
            com.transsion.moviedetailapi.bean.Subject r2 = r2.getSubject()
            if (r2 == 0) goto L_0x008c
            com.transsion.moviedetailapi.bean.ResourceDetectors r2 = r2.getResourceDetector()
            if (r2 == 0) goto L_0x008c
            java.lang.String r2 = r2.getResourceId()
        L_0x008a:
            r7 = r2
            goto L_0x0098
        L_0x008c:
            r7 = r3
            goto L_0x0098
        L_0x008e:
            r2 = r1
            com.transsion.moviedetailapi.bean.Audio r2 = (com.transsion.moviedetailapi.bean.Audio) r2
            if (r2 == 0) goto L_0x008c
            java.lang.String r2 = r2.getUrl()
            goto L_0x008a
        L_0x0098:
            com.transsion.baselib.db.download.DownloadBean r2 = new com.transsion.baselib.db.download.DownloadBean
            com.transsion.moviedetailapi.bean.Audio r1 = (com.transsion.moviedetailapi.bean.Audio) r1
            if (r1 == 0) goto L_0x00a7
            java.lang.String r4 = r1.getUrl()
            if (r4 != 0) goto L_0x00a5
            goto L_0x00a7
        L_0x00a5:
            r6 = r4
            goto L_0x00a9
        L_0x00a7:
            r6 = r97
        L_0x00a9:
            if (r1 == 0) goto L_0x00bc
            java.lang.Integer r1 = r1.getSize()
            if (r1 == 0) goto L_0x00bc
            int r1 = r1.intValue()
            long r4 = (long) r1
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
            r10 = r1
            goto L_0x00bd
        L_0x00bc:
            r10 = r3
        L_0x00bd:
            r95 = 65535(0xffff, float:9.1834E-41)
            r96 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 1
            r21 = 0
            r23 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r52 = 0
            r53 = 0
            r55 = 0
            r56 = 0
            r57 = 0
            r58 = 0
            r59 = 0
            r60 = 0
            r61 = 0
            r62 = 0
            r63 = 0
            r64 = 0
            r65 = 0
            r66 = 0
            r67 = 0
            r68 = 0
            r69 = 0
            r70 = 0
            r71 = 0
            r72 = 0
            r73 = 0
            r74 = 0
            r75 = 0
            r76 = 0
            r77 = 0
            r78 = 0
            r79 = 0
            r80 = 0
            r81 = 0
            r82 = 0
            r83 = 0
            r84 = 0
            r85 = 0
            r86 = 0
            r87 = 0
            r88 = 0
            r89 = 0
            r90 = 0
            r91 = 0
            r92 = 0
            r93 = -8256(0xffffffffffffdfc0, float:NaN)
            r94 = -1
            java.lang.String r11 = ""
            r5 = r2
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r18, r19, r20, r21, r23, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r42, r43, r44, r45, r46, r48, r49, r50, r52, r53, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96)
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.f58450b
            if (r1 == 0) goto L_0x0165
            java.lang.String r1 = r1.getPostId()
            goto L_0x0166
        L_0x0165:
            r1 = r3
        L_0x0166:
            r2.setPostId(r1)
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.f58450b
            if (r1 == 0) goto L_0x0178
            com.transsion.moviedetailapi.bean.Subject r1 = r1.getSubject()
            if (r1 == 0) goto L_0x0178
            java.lang.String r1 = r1.getSubjectId()
            goto L_0x0179
        L_0x0178:
            r1 = r3
        L_0x0179:
            r2.setSubjectId(r1)
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.f58450b
            if (r1 == 0) goto L_0x018b
            com.transsion.moviedetailapi.bean.Subject r1 = r1.getSubject()
            if (r1 == 0) goto L_0x018b
            java.lang.String r1 = r1.getTitle()
            goto L_0x018c
        L_0x018b:
            r1 = r3
        L_0x018c:
            r2.setSubjectName(r1)
            com.transsnet.downloader.DownloadManagerApi$a r1 = com.transsnet.downloader.DownloadManagerApi.f2153j
            com.transsnet.downloader.DownloadManagerApi r10 = r1.a()
            android.content.Context r1 = r98.getContext()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
            kotlin.jvm.internal.Intrinsics.f(r1, r4)
            r11 = r1
            androidx.fragment.app.FragmentActivity r11 = (androidx.fragment.app.FragmentActivity) r11
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.f58450b
            if (r1 == 0) goto L_0x01ab
            java.lang.String r1 = r1.getOps()
            r14 = r1
            goto L_0x01ac
        L_0x01ab:
            r14 = r3
        L_0x01ac:
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.f58450b
            if (r1 == 0) goto L_0x01c5
            com.transsion.moviedetailapi.bean.Subject r1 = r1.getSubject()
            if (r1 == 0) goto L_0x01c5
            com.transsion.moviedetailapi.bean.ResourceDetectors r1 = r1.getResourceDetector()
            if (r1 == 0) goto L_0x01c5
            java.lang.String r1 = r1.getResourceLink()
            if (r1 != 0) goto L_0x01c3
            goto L_0x01c5
        L_0x01c3:
            r15 = r1
            goto L_0x01c7
        L_0x01c5:
            r15 = r97
        L_0x01c7:
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.f58450b
            if (r1 == 0) goto L_0x01cf
            com.transsion.moviedetailapi.bean.Subject r3 = r1.getSubject()
        L_0x01cf:
            r16 = r3
            r18 = 64
            r19 = 0
            java.lang.String r13 = "post_audio_detail"
            r17 = 0
            r12 = r2
            com.transsnet.downloader.DownloadManagerApi.P(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            com.transsion.postdetail.helper.a r3 = com.transsion.postdetail.helper.a.f57755a
            com.transsion.moviedetailapi.bean.PostSubjectItem r4 = r0.f58450b
            java.lang.String r1 = r0.f58460l
            if (r1 != 0) goto L_0x01e8
            r5 = r97
            goto L_0x01e9
        L_0x01e8:
            r5 = r1
        L_0x01e9:
            r7 = 4
            r8 = 0
            r6 = 0
            com.transsion.postdetail.helper.a.j(r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.fragment.PostDetailCommentsFragment.clickDownload():void");
    }

    public final void clickLike() {
        boolean z10;
        String str;
        if (m.f34545a.e()) {
            PostSubjectItem postSubjectItem = this.f58450b;
            boolean z11 = false;
            if (postSubjectItem != null) {
                z10 = Intrinsics.c(postSubjectItem.getHasLike(), Boolean.TRUE);
            } else {
                z10 = false;
            }
            PostDetailViewModel F0 = F0();
            PostSubjectItem postSubjectItem2 = this.f58450b;
            if (postSubjectItem2 != null) {
                str = postSubjectItem2.getPostId();
            } else {
                str = null;
            }
            F0.G(str, z10 ? 1 : 0);
            com.transsion.postdetail.helper.a aVar = com.transsion.postdetail.helper.a.f57755a;
            PostSubjectItem postSubjectItem3 = this.f58450b;
            if (postSubjectItem3 != null) {
                z11 = Intrinsics.c(postSubjectItem3.getHasLike(), Boolean.TRUE);
            }
            boolean z12 = z11;
            String str2 = this.f58460l;
            if (str2 == null) {
                str2 = "";
            }
            com.transsion.postdetail.helper.a.q(aVar, postSubjectItem3, z12, str2, (String) null, 8, (Object) null);
            return;
        }
        uh.b.f35468a.d(com.tn.lib.widget.R$string.no_network_tips);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0091  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void doShare() {
        /*
            r18 = this;
            r0 = r18
            com.transsnet.loginapi.ILoginApi r1 = r18.getMLoginApi()
            r2 = 0
            if (r1 == 0) goto L_0x000e
            com.transsnet.loginapi.bean.UserInfo r1 = r1.i()
            goto L_0x000f
        L_0x000e:
            r1 = r2
        L_0x000f:
            if (r1 == 0) goto L_0x0016
            java.lang.String r3 = r1.getUserId()
            goto L_0x0017
        L_0x0016:
            r3 = r2
        L_0x0017:
            if (r3 == 0) goto L_0x0036
            java.lang.String r1 = r1.getUserId()
            com.transsion.moviedetailapi.bean.PostSubjectItem r3 = r0.f58450b
            if (r3 == 0) goto L_0x002c
            com.transsion.moviedetailapi.bean.User r3 = r3.getUser()
            if (r3 == 0) goto L_0x002c
            java.lang.String r3 = r3.getUserId()
            goto L_0x002d
        L_0x002c:
            r3 = r2
        L_0x002d:
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r3)
            if (r1 == 0) goto L_0x0036
            r1 = 1
        L_0x0034:
            r11 = r1
            goto L_0x0038
        L_0x0036:
            r1 = 0
            goto L_0x0034
        L_0x0038:
            com.transsion.share.share.ShareDialogFragment$a r3 = com.transsion.share.share.ShareDialogFragment.f64753s
            com.transsion.share.bean.PostType r4 = com.transsion.share.bean.PostType.POST_TYPE
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.f58450b
            if (r1 == 0) goto L_0x0046
            java.lang.String r1 = r1.getPostId()
            r5 = r1
            goto L_0x0047
        L_0x0046:
            r5 = r2
        L_0x0047:
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.f58450b
            if (r1 == 0) goto L_0x0057
            com.transsion.moviedetailapi.bean.User r1 = r1.getUser()
            if (r1 == 0) goto L_0x0057
            java.lang.String r1 = r1.getUserId()
            r6 = r1
            goto L_0x0058
        L_0x0057:
            r6 = r2
        L_0x0058:
            com.transsion.usercenterapi.ReportType r1 = com.transsion.usercenterapi.ReportType.POST
            java.lang.String r7 = r1.getValue()
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.f58450b
            if (r1 == 0) goto L_0x0066
            java.lang.String r2 = r1.getTitle()
        L_0x0066:
            r8 = r2
            java.lang.String r14 = r0.f58451c
            r16 = 2304(0x900, float:3.229E-42)
            r17 = 0
            java.lang.String r9 = ""
            r10 = 0
            r12 = 0
            java.lang.String r13 = "postdetail"
            r15 = 0
            com.transsion.share.share.ShareDialogFragment r1 = com.transsion.share.share.ShareDialogFragment.a.b(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            com.transsion.postdetail.ui.fragment.PostDetailCommentsFragment$b r2 = new com.transsion.postdetail.ui.fragment.PostDetailCommentsFragment$b
            r2.<init>(r0)
            r1.G0(r2)
            androidx.fragment.app.FragmentManager r2 = r18.getChildFragmentManager()
            java.lang.String r3 = "share"
            r1.show((androidx.fragment.app.FragmentManager) r2, (java.lang.String) r3)
            com.transsion.postdetail.helper.a r4 = com.transsion.postdetail.helper.a.f57755a
            com.transsion.moviedetailapi.bean.PostSubjectItem r5 = r0.f58450b
            java.lang.String r1 = r0.f58460l
            if (r1 != 0) goto L_0x0093
            java.lang.String r1 = ""
        L_0x0093:
            r6 = r1
            r8 = 4
            r9 = 0
            r7 = 0
            com.transsion.postdetail.helper.a.B(r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.fragment.PostDetailCommentsFragment.doShare():void");
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        observeLike();
        o oVar = (o) getMViewBinding();
        if (oVar != null) {
            oVar.f63474g.setOnClickListener(new r1(this));
            e.f59051a.b(new View[]{oVar.f63479l, oVar.f63477j, oVar.f63480m, oVar.f63472e, oVar.f63471d, oVar.f63476i}, new s1(this));
            oVar.f63475h.setOnClickListener(new t1(this));
            oVar.f63480m.setOnClickListener(new u1());
        }
    }

    public void initViewData() {
        AppCompatTextView appCompatTextView;
        long j11;
        Stat stat;
        Long commentCount;
        o oVar = (o) getMViewBinding();
        if (oVar != null && (appCompatTextView = oVar.f63479l) != null) {
            PostSubjectItem postSubjectItem = this.f58450b;
            if (postSubjectItem == null || (stat = postSubjectItem.getStat()) == null || (commentCount = stat.getCommentCount()) == null) {
                j11 = 0;
            } else {
                j11 = commentCount.longValue();
            }
            appCompatTextView.setText(j11 + " Comments");
        }
    }

    public void initViewModel() {
        CommentViewModel commentViewModel = (CommentViewModel) new v0((androidx.lifecycle.y0) this).a(CommentViewModel.class);
        commentViewModel.m().j(getViewLifecycleOwner(), new c(new h1()));
        this.f58458j = commentViewModel;
        E0().g().j(getViewLifecycleOwner(), new c(new p1(this)));
        F0().t().j(this, new c(new q1(this)));
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public void loadDefaultData() {
        String str;
        PostDetailCommentsFragmentViewModel E0 = E0();
        PostSubjectItem postSubjectItem = this.f58450b;
        if (postSubjectItem == null || (str = postSubjectItem.getPostId()) == null) {
            str = "";
        }
        E0.e(str, "0", String.valueOf(this.f58452d), this.f58453e);
    }

    public void onCreate(Bundle bundle) {
        Object obj;
        HashMap g11;
        Subject subject;
        HashMap g12;
        String str;
        Subject subject2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            try {
                Result.Companion companion = Result.Companion;
                Serializable serializable = arguments.getSerializable("post_subject_item");
                Intrinsics.f(serializable, "null cannot be cast to non-null type com.transsion.moviedetailapi.bean.PostSubjectItem");
                this.f58450b = (PostSubjectItem) serializable;
                this.f58451c = arguments.getString("rec_ops");
                this.f58460l = arguments.getString("page_name");
                hj.b logViewConfig = getLogViewConfig();
                Object obj2 = null;
                if (!(logViewConfig == null || (g12 = logViewConfig.g()) == null)) {
                    PostSubjectItem postSubjectItem = this.f58450b;
                    if (postSubjectItem == null || (subject2 = postSubjectItem.getSubject()) == null) {
                        str = null;
                    } else {
                        str = subject2.getSubjectId();
                    }
                    g12.put("subject_id", str);
                }
                hj.b logViewConfig2 = getLogViewConfig();
                if (!(logViewConfig2 == null || (g11 = logViewConfig2.g()) == null)) {
                    PostSubjectItem postSubjectItem2 = this.f58450b;
                    if (!(postSubjectItem2 == null || (subject = postSubjectItem2.getSubject()) == null)) {
                        obj2 = subject.getHasResource();
                    }
                    g11.put("has_resource", String.valueOf(obj2));
                    obj2 = Unit.f74408a;
                }
                obj = Result.m1constructorimpl(obj2);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            Result.m0boximpl(obj);
        }
    }

    public void onDestroyView() {
        this.f58459k = false;
        super.onDestroyView();
    }

    public void retryLoadData() {
    }

    /* access modifiers changed from: private */
    public static final void K0(View view) {
    }
}
