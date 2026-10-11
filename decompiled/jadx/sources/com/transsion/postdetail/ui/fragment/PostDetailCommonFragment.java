package com.transsion.postdetail.ui.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import com.blankj.utilcode.util.a0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.imageview.ShapeableImageView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.expand.ExpandView;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.util.l;
import com.transsion.baseui.util.o;
import com.transsion.moviedetailapi.IMovieDetailService;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.Link;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.ninegridview.video.NineGridVideoView;
import com.transsion.ninegridview.video.NineGridVideoViewAdapter;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.ui.dialog.ImmVideoCommentDialog;
import com.transsion.postdetail.ui.fragment.CommentFragment;
import com.transsion.postdetail.ui.view.PostDetailOperationView;
import com.transsion.postdetail.util.n;
import com.transsion.postdetail.viewmodel.PostDetailViewModel;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.a;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.widget.DownloadView;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import com.transsnet.flow.event.sync.event.LikeEvent;
import com.transsnet.loginapi.ILoginApi;
import ej.f;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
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
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import so.m0;
import so.n0;
import so.o0;
import so.p;
import uh.b;

@SourceDebugExtension
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 l2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001@B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u001b\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0013\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0005H\u0002¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0005H\u0002¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0005H\u0002¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0005H\u0002¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J\u0017\u0010+\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u000fH\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u000bH\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u000bH\u0016¢\u0006\u0004\b1\u00100J\u000f\u00102\u001a\u00020\u0005H\u0016¢\u0006\u0004\b2\u0010\u0004J\u000f\u00103\u001a\u00020\u0005H\u0016¢\u0006\u0004\b3\u0010\u0004J\u000f\u00104\u001a\u00020\u0005H\u0016¢\u0006\u0004\b4\u0010\u0004J\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u000fH&¢\u0006\u0004\b8\u0010.J\u000f\u00109\u001a\u00020\u0005H\u0016¢\u0006\u0004\b9\u0010\u0004J\u000f\u0010:\u001a\u00020\u0005H&¢\u0006\u0004\b:\u0010\u0004J\u000f\u0010;\u001a\u00020\u0005H&¢\u0006\u0004\b;\u0010\u0004J\u000f\u0010<\u001a\u00020\u0005H&¢\u0006\u0004\b<\u0010\u0004J\u000f\u0010=\u001a\u00020\u0005H\u0016¢\u0006\u0004\b=\u0010\u0004J\u000f\u0010>\u001a\u00020\u0005H\u0016¢\u0006\u0004\b>\u0010\u0004J\u000f\u0010?\u001a\u00020\u0005H\u0016¢\u0006\u0004\b?\u0010\u0004R\u0018\u0010B\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010AR$\u0010G\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bC\u0010A\u001a\u0004\bD\u0010.\"\u0004\bE\u0010FR\u0016\u0010J\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010IR$\u0010P\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010 R\u0018\u0010T\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u001b\u0010Z\u001a\u00020U8BX\u0002¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR$\u0010b\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u001d\u0010g\u001a\u0004\u0018\u00010c8BX\u0002¢\u0006\f\n\u0004\bd\u0010W\u001a\u0004\be\u0010fR\u0018\u0010k\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bi\u0010j¨\u0006m"}, d2 = {"Lcom/transsion/postdetail/ui/fragment/PostDetailCommonFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lso/p;", "<init>", "()V", "", "C0", "L0", "Z0", "loadData", "updatePostDetail", "", "hasResource", "a1", "(Ljava/lang/Boolean;)V", "", "title", "content", "link", "V0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "subjectRate", "Y0", "(Ljava/lang/Integer;)V", "Lcom/transsion/moviedetailapi/bean/Media;", "media", "T0", "(Lcom/transsion/moviedetailapi/bean/Media;)V", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "item", "setPTParams", "(Lcom/transsion/moviedetailapi/bean/PostSubjectItem;)V", "initPlayer", "observeLike", "O0", "clickLike", "showCommentsDialog", "doShare", "clickDownload", "receiveArguments", "Landroid/view/LayoutInflater;", "inflater", "E0", "(Landroid/view/LayoutInflater;)Lso/p;", "getPageStateLayoutTitle", "()Ljava/lang/String;", "isAudioShowNoNetworkLayout", "()Z", "isMonitorNetworkState", "initViewData", "initViewModel", "initListener", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "getPageName", "retryLoadData", "G0", "initAudioListener", "F0", "onResume", "onPause", "onDestroy", "a", "Ljava/lang/String;", "tranOps", "b", "getPostId", "setPostId", "(Ljava/lang/String;)V", "postId", "c", "Z", "fromComment", "d", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "getMPostDetailBean", "()Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "setMPostDetailBean", "mPostDetailBean", "Lcom/transsion/postdetail/ui/fragment/PostRecommendFragment;", "e", "Lcom/transsion/postdetail/ui/fragment/PostRecommendFragment;", "mPostRecommendFragment", "Lcom/transsion/postdetail/viewmodel/PostDetailViewModel;", "f", "Lkotlin/Lazy;", "getViewModel", "()Lcom/transsion/postdetail/viewmodel/PostDetailViewModel;", "viewModel", "Lcom/transsnet/downloader/widget/DownloadView;", "g", "Lcom/transsnet/downloader/widget/DownloadView;", "getDownloadViewFloat", "()Lcom/transsnet/downloader/widget/DownloadView;", "setDownloadViewFloat", "(Lcom/transsnet/downloader/widget/DownloadView;)V", "downloadViewFloat", "Lcom/transsnet/loginapi/ILoginApi;", "h", "getMLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "mLoginApi", "Lcom/transsion/ninegridview/a;", "i", "Lcom/transsion/ninegridview/a;", "mGifPlayerManager", "j", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class PostDetailCommonFragment extends PageStatusFragment<p> {

    /* renamed from: j  reason: collision with root package name */
    public static final a f58464j = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private String f58465a;

    /* renamed from: b  reason: collision with root package name */
    private String f58466b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f58467c;

    /* renamed from: d  reason: collision with root package name */
    private PostSubjectItem f58468d;

    /* renamed from: e  reason: collision with root package name */
    private PostRecommendFragment f58469e;

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f58470f;

    /* renamed from: g  reason: collision with root package name */
    private DownloadView f58471g;

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f58472h = LazyKt.b(new i2());

    /* renamed from: i  reason: collision with root package name */
    private com.transsion.ninegridview.a f58473i;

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
        final /* synthetic */ PostDetailCommonFragment f58474a;

        b(PostDetailCommonFragment postDetailCommonFragment) {
            this.f58474a = postDetailCommonFragment;
        }

        public void a(String str, PostType postType) {
            Intrinsics.h(str, "id");
            this.f58474a.getViewModel().r(str);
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
        private final /* synthetic */ Function1 f58475a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f58475a = function1;
        }

        public final Function a() {
            return this.f58475a;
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
            this.f58475a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class d implements CommentFragment.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PostDetailCommonFragment f58476a;

        d(PostDetailCommonFragment postDetailCommonFragment) {
            this.f58476a = postDetailCommonFragment;
        }

        public void a(long j11) {
            Stat stat;
            Stat stat2;
            Long commentCount;
            PostSubjectItem mPostDetailBean = this.f58476a.getMPostDetailBean();
            if (mPostDetailBean == null || (stat2 = mPostDetailBean.getStat()) == null || (commentCount = stat2.getCommentCount()) == null || commentCount.longValue() != j11) {
                PostSubjectItem mPostDetailBean2 = this.f58476a.getMPostDetailBean();
                if (!(mPostDetailBean2 == null || (stat = mPostDetailBean2.getStat()) == null)) {
                    stat.setCommentCount(Long.valueOf(j11));
                }
                this.f58476a.O0();
            }
        }
    }

    public PostDetailCommonFragment() {
        PostDetailCommonFragment$special$$inlined$viewModels$default$1 postDetailCommonFragment$special$$inlined$viewModels$default$1 = new PostDetailCommonFragment$special$$inlined$viewModels$default$1(this);
        this.f58470f = FragmentViewModelLazyKt.a(this, Reflection.b(PostDetailViewModel.class), new PostDetailCommonFragment$special$$inlined$viewModels$default$2(postDetailCommonFragment$special$$inlined$viewModels$default$1), new PostDetailCommonFragment$special$$inlined$viewModels$default$3(postDetailCommonFragment$special$$inlined$viewModels$default$1, this));
    }

    private final void C0() {
        DownloadView downloadView;
        Subject subject;
        ConstraintLayout b11;
        Drawable drawable;
        Context context = getContext();
        Boolean bool = null;
        if (context != null) {
            downloadView = new DownloadView(context);
        } else {
            downloadView = null;
        }
        this.f58471g = downloadView;
        if (downloadView != null) {
            downloadView.setPageFrom(getPageName());
        }
        DownloadView downloadView2 = this.f58471g;
        if (downloadView2 != null) {
            DownloadView.setAttrs$default(downloadView2, (Integer) null, Float.valueOf((float) a0.d(16.0f)), (Integer) null, 5, (Object) null);
        }
        DownloadView downloadView3 = this.f58471g;
        if (downloadView3 != null) {
            Context context2 = getContext();
            if (context2 != null) {
                drawable = androidx.core.content.b.getDrawable(context2, R$drawable.bg_btn_radius_20);
            } else {
                drawable = null;
            }
            downloadView3.setBackground(drawable);
        }
        ConstraintLayout.b bVar = new ConstraintLayout.b(a0.a(140.0f), a0.a(40.0f));
        int i11 = R$id.cl_container;
        bVar.f9212l = i11;
        bVar.f9228t = i11;
        bVar.f9232v = i11;
        bVar.setMargins(0, 0, 0, a0.a(48.0f));
        p pVar = (p) getMViewBinding();
        if (!(pVar == null || (b11 = pVar.getRoot()) == null)) {
            b11.addView(this.f58471g, -1, bVar);
        }
        DownloadView downloadView4 = this.f58471g;
        if (downloadView4 != null) {
            downloadView4.setOnClickListener(new j2(this));
        }
        PostSubjectItem postSubjectItem = this.f58468d;
        if (!(postSubjectItem == null || (subject = postSubjectItem.getSubject()) == null)) {
            bool = subject.getHasResource();
        }
        a1(bool);
    }

    /* access modifiers changed from: private */
    public static final void D0(PostDetailCommonFragment postDetailCommonFragment, View view) {
        String str;
        String str2;
        boolean z10;
        Subject subject;
        String str3;
        String str4;
        String str5;
        User user;
        Subject subject2;
        ResourceDetectors resourceDetector;
        Group group;
        Subject subject3;
        String subjectId;
        Subject subject4;
        Subject subject5;
        ResourceDetectors resourceDetector2;
        Subject subject6;
        PostDetailCommonFragment postDetailCommonFragment2 = postDetailCommonFragment;
        DownloadManagerApi.a aVar = DownloadManagerApi.f2153j;
        DownloadManagerApi a11 = aVar.a();
        PostSubjectItem postSubjectItem = postDetailCommonFragment2.f58468d;
        String str6 = null;
        if (postSubjectItem == null || (subject6 = postSubjectItem.getSubject()) == null) {
            str = null;
        } else {
            str = subject6.getSubjectId();
        }
        PostSubjectItem postSubjectItem2 = postDetailCommonFragment2.f58468d;
        if (postSubjectItem2 == null || (subject5 = postSubjectItem2.getSubject()) == null || (resourceDetector2 = subject5.getResourceDetector()) == null) {
            str2 = null;
        } else {
            str2 = resourceDetector2.getResourceId();
        }
        PostSubjectItem postSubjectItem3 = postDetailCommonFragment2.f58468d;
        if (postSubjectItem3 == null || (subject4 = postSubjectItem3.getSubject()) == null) {
            z10 = false;
        } else {
            z10 = subject4.isSeries();
        }
        if (DownloadManagerApi.x0(a11, str, str2, z10, false, 8, (Object) null)) {
            PostSubjectItem postSubjectItem4 = postDetailCommonFragment2.f58468d;
            if (postSubjectItem4 != null && (subject3 = postSubjectItem4.getSubject()) != null && (subjectId = subject3.getSubjectId()) != null) {
                DownloadManagerApi a12 = aVar.a();
                Context context = postDetailCommonFragment.getContext();
                Intrinsics.e(context);
                DownloadManagerApi.z0(a12, subjectId, context, postDetailCommonFragment.getPageName(), (String) null, 8, (Object) null);
                return;
            }
            return;
        }
        DownloadManagerApi a13 = aVar.a();
        Context context2 = postDetailCommonFragment.getContext();
        Intrinsics.f(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) context2;
        PostSubjectItem postSubjectItem5 = postDetailCommonFragment2.f58468d;
        if (postSubjectItem5 != null) {
            subject = postSubjectItem5.getSubject();
        } else {
            subject = null;
        }
        String pageName = postDetailCommonFragment.getPageName();
        PostSubjectItem postSubjectItem6 = postDetailCommonFragment2.f58468d;
        if (postSubjectItem6 == null || (group = postSubjectItem6.getGroup()) == null) {
            str3 = null;
        } else {
            str3 = group.getGroupId();
        }
        PostSubjectItem postSubjectItem7 = postDetailCommonFragment2.f58468d;
        if (postSubjectItem7 != null) {
            str4 = postSubjectItem7.getOps();
        } else {
            str4 = null;
        }
        PostSubjectItem postSubjectItem8 = postDetailCommonFragment2.f58468d;
        if (postSubjectItem8 == null || (subject2 = postSubjectItem8.getSubject()) == null || (resourceDetector = subject2.getResourceDetector()) == null || (str5 = resourceDetector.getResourceLink()) == null) {
            str5 = "";
        }
        String str7 = str5;
        PostSubjectItem postSubjectItem9 = postDetailCommonFragment2.f58468d;
        if (!(postSubjectItem9 == null || (user = postSubjectItem9.getUser()) == null)) {
            str6 = user.getNickname();
        }
        DownloadManagerApi.M(a13, fragmentActivity, subject, pageName, str3, str4, str7, (String) null, (String) null, str6, false, 704, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void H0(PostDetailCommonFragment postDetailCommonFragment, View view) {
        FragmentActivity activity = postDetailCommonFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final void I0(PostDetailCommonFragment postDetailCommonFragment, View view) {
        String str;
        User user;
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 2000)) {
            Navigator c11 = TheRouter.c("/profile/user_profile");
            PostSubjectItem postSubjectItem = postDetailCommonFragment.f58468d;
            if (postSubjectItem == null || (user = postSubjectItem.getUser()) == null) {
                str = null;
            } else {
                str = user.getUserId();
            }
            Navigator.x(c11.K("userId", str), postDetailCommonFragment.requireContext(), (bg.c) null, 2, (Object) null);
            com.transsion.postdetail.helper.a.d(com.transsion.postdetail.helper.a.f57755a, postDetailCommonFragment.f58468d, (String) null, (String) null, 6, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit J0(PostDetailCommonFragment postDetailCommonFragment, PostSubjectItem postSubjectItem) {
        if (postSubjectItem == null) {
            PageStatusFragment.showEmptyView$default(postDetailCommonFragment, false, 1, (Object) null);
            return Unit.f74408a;
        }
        postDetailCommonFragment.showContentView();
        postDetailCommonFragment.f58468d = postSubjectItem;
        postSubjectItem.setTran_ops(postDetailCommonFragment.f58465a);
        postDetailCommonFragment.updatePostDetail();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit K0(PostDetailCommonFragment postDetailCommonFragment, String str) {
        String str2;
        if (TextUtils.equals("0", str)) {
            String str3 = postDetailCommonFragment.f58466b;
            if (str3 != null) {
                ty.b.f77254a.a().e(str3);
            }
            FragmentActivity activity = postDetailCommonFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        } else {
            b.a aVar = uh.b.f35468a;
            FragmentActivity activity2 = postDetailCommonFragment.getActivity();
            if (activity2 != null) {
                str2 = activity2.getString(R$string.delete_post_failed);
            } else {
                str2 = null;
            }
            aVar.e(str2);
        }
        return Unit.f74408a;
    }

    private final void L0() {
        Context context = getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        y1 y1Var = new y1(this);
        FlowEventBus flowEventBus = (FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String name = AddToDownloadEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        flowEventBus.observeEvent((AppCompatActivity) context, name, Lifecycle.State.CREATED, y0.c().d(), false, y1Var);
    }

    /* access modifiers changed from: private */
    public static final Unit M0(PostDetailCommonFragment postDetailCommonFragment, AddToDownloadEvent addToDownloadEvent) {
        String str;
        Boolean bool;
        Subject subject;
        Subject subject2;
        Intrinsics.h(addToDownloadEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            String subjectId = addToDownloadEvent.getSubjectId();
            PostSubjectItem postSubjectItem = postDetailCommonFragment.f58468d;
            if (postSubjectItem == null || (subject2 = postSubjectItem.getSubject()) == null) {
                str = null;
            } else {
                str = subject2.getSubjectId();
            }
            if (!TextUtils.equals(subjectId, str)) {
                return Unit.f74408a;
            }
            PostSubjectItem postSubjectItem2 = postDetailCommonFragment.f58468d;
            if (postSubjectItem2 == null || (subject = postSubjectItem2.getSubject()) == null) {
                bool = null;
            } else {
                bool = subject.getHasResource();
            }
            postDetailCommonFragment.a1(bool);
            return Unit.f74408a;
        } catch (Exception unused) {
            a.C0299a.g(lg.a.f27369a, " callback change data fail", false, 2, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit N0(PostDetailCommonFragment postDetailCommonFragment, LikeEvent likeEvent) {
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
            PostSubjectItem postSubjectItem = postDetailCommonFragment.f58468d;
            Long l11 = null;
            if (postSubjectItem != null) {
                str = postSubjectItem.getPostId();
            } else {
                str = null;
            }
            if (!TextUtils.equals(str, likeEvent.getSubjectId())) {
                return Unit.f74408a;
            }
            PostSubjectItem postSubjectItem2 = postDetailCommonFragment.f58468d;
            if (postSubjectItem2 != null) {
                postSubjectItem2.setHasLike(Boolean.valueOf(likeEvent.getLike()));
            }
            if (likeEvent.getLike()) {
                PostSubjectItem postSubjectItem3 = postDetailCommonFragment.f58468d;
                if (!(postSubjectItem3 == null || (stat3 = postSubjectItem3.getStat()) == null)) {
                    PostSubjectItem postSubjectItem4 = postDetailCommonFragment.f58468d;
                    if (!(postSubjectItem4 == null || (stat4 = postSubjectItem4.getStat()) == null || (likeCount2 = stat4.getLikeCount()) == null)) {
                        l11 = Long.valueOf(likeCount2.longValue() + 1);
                    }
                    stat3.setLikeCount(l11);
                }
            } else {
                PostSubjectItem postSubjectItem5 = postDetailCommonFragment.f58468d;
                if (!(postSubjectItem5 == null || (stat = postSubjectItem5.getStat()) == null)) {
                    PostSubjectItem postSubjectItem6 = postDetailCommonFragment.f58468d;
                    if (!(postSubjectItem6 == null || (stat2 = postSubjectItem6.getStat()) == null || (likeCount = stat2.getLikeCount()) == null)) {
                        l11 = Long.valueOf(likeCount.longValue() - 1);
                    }
                    stat.setLikeCount(l11);
                }
            }
            postDetailCommonFragment.O0();
            Result.m1constructorimpl(Unit.f74408a);
            return Unit.f74408a;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* access modifiers changed from: private */
    public final void O0() {
        PostDetailOperationView postDetailOperationView;
        p pVar = (p) getMViewBinding();
        if (pVar != null && (postDetailOperationView = pVar.f63501s) != null) {
            postDetailOperationView.showData(this.f58468d, new b2(this), new c2(this), new d2(this), new e2(this));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit P0(PostDetailCommonFragment postDetailCommonFragment) {
        postDetailCommonFragment.clickLike();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Q0(PostDetailCommonFragment postDetailCommonFragment) {
        postDetailCommonFragment.showCommentsDialog();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit R0(PostDetailCommonFragment postDetailCommonFragment) {
        postDetailCommonFragment.doShare();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit S0(PostDetailCommonFragment postDetailCommonFragment) {
        postDetailCommonFragment.clickDownload();
        return Unit.f74408a;
    }

    private final void T0(Media media) {
        NineGridVideoView nineGridVideoView;
        List<Image> list;
        p pVar = (p) getMViewBinding();
        if (pVar != null && (nineGridVideoView = pVar.f63500r) != null) {
            if (media != null) {
                list = media.getImage();
            } else {
                list = null;
            }
            if (list == null) {
                jg.c.g(nineGridVideoView);
            } else {
                List<Image> image = media.getImage();
                if (image != null) {
                    nineGridVideoView.setAdapter(new NineGridVideoViewAdapter(image));
                    nineGridVideoView.loadImage();
                }
                jg.c.k(nineGridVideoView);
            }
            if (qn.b.a(media)) {
                nineGridVideoView.post(new o2(this));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void U0(PostDetailCommonFragment postDetailCommonFragment) {
        postDetailCommonFragment.initPlayer();
    }

    private final void V0(String str, String str2, String str3) {
        m0 m0Var;
        o0 o0Var;
        p pVar = (p) getMViewBinding();
        if (!(pVar == null || (o0Var = pVar.f63507y) == null)) {
            if (TextUtils.isEmpty(str)) {
                AppCompatTextView appCompatTextView = o0Var.f63482b;
                Intrinsics.g(appCompatTextView, "tvPostTitle");
                jg.c.g(appCompatTextView);
            } else {
                AppCompatTextView appCompatTextView2 = o0Var.f63482b;
                Intrinsics.g(appCompatTextView2, "tvPostTitle");
                jg.c.k(appCompatTextView2);
                o0Var.f63482b.setText(str);
            }
        }
        p pVar2 = (p) getMViewBinding();
        if (pVar2 != null && (m0Var = pVar2.f63505w) != null) {
            m0Var.f63456b.post(new z1(str2, m0Var, str3, this));
        }
    }

    /* access modifiers changed from: private */
    public static final void W0(String str, m0 m0Var, String str2, PostDetailCommonFragment postDetailCommonFragment) {
        Subject subject;
        String subjectId;
        String str3;
        if (TextUtils.isEmpty(str)) {
            ExpandView expandView = m0Var.f63456b;
            Intrinsics.g(expandView, "tvPostDesc");
            jg.c.g(expandView);
            return;
        }
        ExpandView expandView2 = m0Var.f63456b;
        Intrinsics.e(expandView2);
        jg.c.k(expandView2);
        if (!TextUtils.isEmpty(str2)) {
            if (str2 != null) {
                str3 = StringsKt.Q(str2, " ", "%20", false, 4, (Object) null);
            } else {
                str3 = null;
            }
            str = str + "\n" + str3;
        }
        PostSubjectItem postSubjectItem = postDetailCommonFragment.f58468d;
        boolean z10 = false;
        if (!(postSubjectItem == null || (subject = postSubjectItem.getSubject()) == null || (subjectId = subject.getSubjectId()) == null || subjectId.length() <= 0)) {
            z10 = true;
        }
        l.f(expandView2, str, !z10, new f2(z10, postDetailCommonFragment));
    }

    /* access modifiers changed from: private */
    public static final Unit X0(boolean z10, PostDetailCommonFragment postDetailCommonFragment, View view, String str) {
        Subject subject;
        String str2;
        String str3;
        User user;
        Subject subject2;
        ResourceDetectors resourceDetector;
        if (z10) {
            DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
            FragmentActivity requireActivity = postDetailCommonFragment.requireActivity();
            Intrinsics.g(requireActivity, "requireActivity(...)");
            PostSubjectItem postSubjectItem = postDetailCommonFragment.f58468d;
            if (postSubjectItem != null) {
                subject = postSubjectItem.getSubject();
            } else {
                subject = null;
            }
            Intrinsics.e(str);
            String str4 = postDetailCommonFragment.f58465a;
            PostSubjectItem postSubjectItem2 = postDetailCommonFragment.f58468d;
            if (postSubjectItem2 == null || (subject2 = postSubjectItem2.getSubject()) == null || (resourceDetector = subject2.getResourceDetector()) == null || (str2 = resourceDetector.getResourceLink()) == null) {
                str2 = "";
            }
            String str5 = str2;
            PostSubjectItem postSubjectItem3 = postDetailCommonFragment.f58468d;
            if (postSubjectItem3 == null || (user = postSubjectItem3.getUser()) == null) {
                str3 = null;
            } else {
                str3 = user.getNickname();
            }
            a11.U(requireActivity, subject, str, "postdetail", str4, str5, str3);
        }
        return Unit.f74408a;
    }

    private final void Y0(Integer num) {
        n0 n0Var;
        int i11;
        p pVar = (p) getMViewBinding();
        if (pVar != null && (n0Var = pVar.f63491i) != null) {
            if (num != null) {
                i11 = num.intValue();
            } else {
                i11 = 0;
            }
            if (i11 <= 0) {
                ConstraintLayout constraintLayout = n0Var.f63465b;
                Intrinsics.g(constraintLayout, "clRating");
                jg.c.g(constraintLayout);
                return;
            }
            ConstraintLayout constraintLayout2 = n0Var.f63465b;
            Intrinsics.g(constraintLayout2, "clRating");
            jg.c.k(constraintLayout2);
            StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
            String string = getString(R$string.score);
            Intrinsics.g(string, "getString(...)");
            String format = String.format(string, Arrays.copyOf(new Object[]{num}, 1));
            Intrinsics.g(format, "format(...)");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
            int length = String.valueOf(num).length();
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(16, true), 0, length, 17);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(androidx.core.content.b.getColor(requireActivity(), R$color.color_ffaa33)), 0, length, 17);
            n0Var.f63467d.setText(spannableStringBuilder);
        }
    }

    private final void Z0() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
        w p11 = childFragmentManager.p();
        Intrinsics.g(p11, "beginTransaction()");
        PostRecommendFragment a11 = PostRecommendFragment.f58481j.a(this.f58466b);
        p11.s(R$id.flContainer, a11);
        this.f58469e = a11;
        p11.j();
    }

    private final void a1(Boolean bool) {
        String str;
        HashMap g11;
        String str2;
        String str3;
        Boolean bool2;
        Subject subject;
        Subject subject2;
        ResourceDetectors resourceDetector;
        Subject subject3;
        if (Intrinsics.c(bool, Boolean.TRUE)) {
            DownloadView downloadView = this.f58471g;
            if (downloadView != null) {
                downloadView.setVisibility(0);
            }
        } else {
            DownloadView downloadView2 = this.f58471g;
            if (downloadView2 != null) {
                downloadView2.setVisibility(8);
            }
        }
        DownloadView downloadView3 = this.f58471g;
        if (downloadView3 != null) {
            PostSubjectItem postSubjectItem = this.f58468d;
            if (postSubjectItem == null || (subject3 = postSubjectItem.getSubject()) == null) {
                str2 = null;
            } else {
                str2 = subject3.getSubjectId();
            }
            PostSubjectItem postSubjectItem2 = this.f58468d;
            if (postSubjectItem2 == null || (subject2 = postSubjectItem2.getSubject()) == null || (resourceDetector = subject2.getResourceDetector()) == null) {
                str3 = null;
            } else {
                str3 = resourceDetector.getResourceId();
            }
            PostSubjectItem postSubjectItem3 = this.f58468d;
            if (postSubjectItem3 == null || (subject = postSubjectItem3.getSubject()) == null) {
                bool2 = null;
            } else {
                bool2 = Boolean.valueOf(subject.isSeries());
            }
            DownloadView.setShowType$default(downloadView3, str2, str3, bool2, false, 0, 24, (Object) null);
        }
        DownloadView downloadView4 = this.f58471g;
        if (downloadView4 == null || downloadView4.getShowType() != 1) {
            str = "download_subject";
        } else {
            str = "play_subject";
        }
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
            String str4 = (String) g11.put(CampaignEx.KEY_SHOW_TYPE, str);
        }
    }

    /* access modifiers changed from: private */
    public static final void b1(PostDetailCommonFragment postDetailCommonFragment, View view) {
        String str;
        Group group;
        Navigator c11 = TheRouter.c("/room/detail");
        PostSubjectItem postSubjectItem = postDetailCommonFragment.f58468d;
        if (postSubjectItem == null || (group = postSubjectItem.getGroup()) == null) {
            str = null;
        } else {
            str = group.getGroupId();
        }
        Navigator.x(c11.K("id", str), postDetailCommonFragment.requireContext(), (bg.c) null, 2, (Object) null);
        com.transsion.postdetail.helper.a.n(com.transsion.postdetail.helper.a.f57755a, postDetailCommonFragment.f58468d, (String) null, (String) null, 6, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit c1(PostDetailCommonFragment postDetailCommonFragment) {
        String str;
        Subject subject;
        String subjectId;
        int i11;
        String str2;
        Subject subject2;
        Integer subjectType;
        String c11 = hh.b.f2328b.a().c();
        IMovieDetailService iMovieDetailService = (IMovieDetailService) TheRouter.d(IMovieDetailService.class, new Object[0]);
        if (iMovieDetailService != null) {
            str = iMovieDetailService.d();
        } else {
            str = null;
        }
        if (TextUtils.equals(c11, str)) {
            postDetailCommonFragment.requireActivity().finish();
        } else {
            PostSubjectItem postSubjectItem = postDetailCommonFragment.f58468d;
            if (!(postSubjectItem == null || (subject = postSubjectItem.getSubject()) == null || (subjectId = subject.getSubjectId()) == null)) {
                Navigator c12 = TheRouter.c("/movie/detail");
                PostSubjectItem postSubjectItem2 = postDetailCommonFragment.f58468d;
                if (postSubjectItem2 == null || (subject2 = postSubjectItem2.getSubject()) == null || (subjectType = subject2.getSubjectType()) == null) {
                    i11 = SubjectType.MOVIE.getValue();
                } else {
                    i11 = subjectType.intValue();
                }
                Navigator K = c12.F("subject_type", i11).K("id", subjectId);
                PostSubjectItem postSubjectItem3 = postDetailCommonFragment.f58468d;
                if (postSubjectItem3 != null) {
                    str2 = postSubjectItem3.getOps();
                } else {
                    str2 = null;
                }
                Navigator.x(K.K("ops", str2), postDetailCommonFragment.requireContext(), (bg.c) null, 2, (Object) null);
            }
            com.transsion.postdetail.helper.a.D(com.transsion.postdetail.helper.a.f57755a, postDetailCommonFragment.f58468d, (String) null, (String) null, 6, (Object) null);
        }
        return Unit.f74408a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:53:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0154  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0159  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0167  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x016c  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x017a  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x017f  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0199  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x019f  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01b7  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01b9  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01bf  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void clickDownload() {
        /*
            r98 = this;
            r0 = r98
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.f58468d
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L_0x001b
            com.transsion.moviedetailapi.bean.Media r1 = r1.getMedia()
            if (r1 == 0) goto L_0x001b
            java.util.List r1 = r1.getAudio()
            if (r1 == 0) goto L_0x001b
            java.lang.Object r1 = r1.get(r2)
            com.transsion.moviedetailapi.bean.Audio r1 = (com.transsion.moviedetailapi.bean.Audio) r1
            goto L_0x001c
        L_0x001b:
            r1 = r3
        L_0x001c:
            com.transsion.moviedetailapi.bean.PostSubjectItem r4 = r0.f58468d
            if (r4 == 0) goto L_0x0025
            java.lang.String r4 = r4.getTitle()
            goto L_0x0026
        L_0x0025:
            r4 = r3
        L_0x0026:
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 == 0) goto L_0x0036
            com.transsion.moviedetailapi.bean.PostSubjectItem r4 = r0.f58468d
            if (r4 == 0) goto L_0x0035
            java.lang.String r4 = r4.getContent()
            goto L_0x0036
        L_0x0035:
            r4 = r3
        L_0x0036:
            r8 = r4
            com.transsion.moviedetailapi.bean.PostSubjectItem r4 = r0.f58468d
            if (r4 == 0) goto L_0x0041
            r5 = 1
            java.lang.String r2 = com.transsion.moviedetailapi.bean.PostSubjectItem.getCoverUrl$default(r4, r2, r5, r3)
            goto L_0x0042
        L_0x0041:
            r2 = r3
        L_0x0042:
            boolean r4 = android.text.TextUtils.isEmpty(r2)
            java.lang.String r97 = ""
            if (r4 == 0) goto L_0x0062
            com.transsion.moviedetailapi.bean.PostSubjectItem r2 = r0.f58468d
            if (r2 == 0) goto L_0x0060
            com.transsion.moviedetailapi.bean.Media r2 = r2.getMedia()
            if (r2 == 0) goto L_0x0060
            com.transsion.moviedetailapi.bean.Cover r2 = r2.getCover()
            if (r2 == 0) goto L_0x0060
            java.lang.String r2 = r2.getUrl()
            if (r2 != 0) goto L_0x0062
        L_0x0060:
            r2 = r97
        L_0x0062:
            r9 = r2
            com.transsion.moviedetailapi.bean.PostSubjectItem r2 = r0.f58468d
            if (r2 == 0) goto L_0x006c
            com.transsion.moviedetailapi.bean.Subject r2 = r2.getSubject()
            goto L_0x006d
        L_0x006c:
            r2 = r3
        L_0x006d:
            if (r2 == 0) goto L_0x0087
            com.transsion.moviedetailapi.bean.PostSubjectItem r2 = r0.f58468d
            if (r2 == 0) goto L_0x0085
            com.transsion.moviedetailapi.bean.Subject r2 = r2.getSubject()
            if (r2 == 0) goto L_0x0085
            com.transsion.moviedetailapi.bean.ResourceDetectors r2 = r2.getResourceDetector()
            if (r2 == 0) goto L_0x0085
            java.lang.String r2 = r2.getResourceId()
        L_0x0083:
            r7 = r2
            goto L_0x008e
        L_0x0085:
            r7 = r3
            goto L_0x008e
        L_0x0087:
            if (r1 == 0) goto L_0x0085
            java.lang.String r2 = r1.getUrl()
            goto L_0x0083
        L_0x008e:
            com.transsion.baselib.db.download.DownloadBean r2 = new com.transsion.baselib.db.download.DownloadBean
            if (r1 == 0) goto L_0x009b
            java.lang.String r4 = r1.getUrl()
            if (r4 != 0) goto L_0x0099
            goto L_0x009b
        L_0x0099:
            r6 = r4
            goto L_0x009d
        L_0x009b:
            r6 = r97
        L_0x009d:
            if (r1 == 0) goto L_0x00b0
            java.lang.Integer r1 = r1.getSize()
            if (r1 == 0) goto L_0x00b0
            int r1 = r1.intValue()
            long r4 = (long) r1
            java.lang.Long r1 = java.lang.Long.valueOf(r4)
            r10 = r1
            goto L_0x00b1
        L_0x00b0:
            r10 = r3
        L_0x00b1:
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
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.f58468d
            if (r1 == 0) goto L_0x0159
            java.lang.String r1 = r1.getPostId()
            goto L_0x015a
        L_0x0159:
            r1 = r3
        L_0x015a:
            r2.setPostId(r1)
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.f58468d
            if (r1 == 0) goto L_0x016c
            com.transsion.moviedetailapi.bean.Subject r1 = r1.getSubject()
            if (r1 == 0) goto L_0x016c
            java.lang.String r1 = r1.getSubjectId()
            goto L_0x016d
        L_0x016c:
            r1 = r3
        L_0x016d:
            r2.setSubjectId(r1)
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.f58468d
            if (r1 == 0) goto L_0x017f
            com.transsion.moviedetailapi.bean.Subject r1 = r1.getSubject()
            if (r1 == 0) goto L_0x017f
            java.lang.String r1 = r1.getTitle()
            goto L_0x0180
        L_0x017f:
            r1 = r3
        L_0x0180:
            r2.setSubjectName(r1)
            com.transsnet.downloader.DownloadManagerApi$a r1 = com.transsnet.downloader.DownloadManagerApi.f2153j
            com.transsnet.downloader.DownloadManagerApi r10 = r1.a()
            android.content.Context r1 = r98.getContext()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
            kotlin.jvm.internal.Intrinsics.f(r1, r4)
            r11 = r1
            androidx.fragment.app.FragmentActivity r11 = (androidx.fragment.app.FragmentActivity) r11
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.f58468d
            if (r1 == 0) goto L_0x019f
            java.lang.String r1 = r1.getOps()
            r14 = r1
            goto L_0x01a0
        L_0x019f:
            r14 = r3
        L_0x01a0:
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.f58468d
            if (r1 == 0) goto L_0x01b9
            com.transsion.moviedetailapi.bean.Subject r1 = r1.getSubject()
            if (r1 == 0) goto L_0x01b9
            com.transsion.moviedetailapi.bean.ResourceDetectors r1 = r1.getResourceDetector()
            if (r1 == 0) goto L_0x01b9
            java.lang.String r1 = r1.getResourceLink()
            if (r1 != 0) goto L_0x01b7
            goto L_0x01b9
        L_0x01b7:
            r15 = r1
            goto L_0x01bb
        L_0x01b9:
            r15 = r97
        L_0x01bb:
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.f58468d
            if (r1 == 0) goto L_0x01c3
            com.transsion.moviedetailapi.bean.Subject r3 = r1.getSubject()
        L_0x01c3:
            r16 = r3
            r18 = 64
            r19 = 0
            java.lang.String r13 = "post_audio_detail"
            r17 = 0
            r12 = r2
            com.transsnet.downloader.DownloadManagerApi.P(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            com.transsion.postdetail.helper.a r3 = com.transsion.postdetail.helper.a.f57755a
            com.transsion.moviedetailapi.bean.PostSubjectItem r4 = r0.f58468d
            java.lang.String r5 = r98.getPageName()
            r7 = 4
            r8 = 0
            r6 = 0
            com.transsion.postdetail.helper.a.j(r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.fragment.PostDetailCommonFragment.clickDownload():void");
    }

    private final void clickLike() {
        boolean z10;
        String str;
        if (m.f34545a.e()) {
            PostSubjectItem postSubjectItem = this.f58468d;
            boolean z11 = false;
            if (postSubjectItem != null) {
                z10 = Intrinsics.c(postSubjectItem.getHasLike(), Boolean.TRUE);
            } else {
                z10 = false;
            }
            PostDetailViewModel viewModel = getViewModel();
            PostSubjectItem postSubjectItem2 = this.f58468d;
            if (postSubjectItem2 != null) {
                str = postSubjectItem2.getPostId();
            } else {
                str = null;
            }
            viewModel.G(str, z10 ? 1 : 0);
            com.transsion.postdetail.helper.a aVar = com.transsion.postdetail.helper.a.f57755a;
            PostSubjectItem postSubjectItem3 = this.f58468d;
            if (postSubjectItem3 != null) {
                z11 = Intrinsics.c(postSubjectItem3.getHasLike(), Boolean.TRUE);
            }
            com.transsion.postdetail.helper.a.q(aVar, postSubjectItem3, z11, getPageName(), (String) null, 8, (Object) null);
            return;
        }
        uh.b.f35468a.d(com.tn.lib.widget.R$string.no_network_tips);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0062  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void doShare() {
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
            com.transsion.moviedetailapi.bean.PostSubjectItem r3 = r0.f58468d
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
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.f58468d
            if (r1 == 0) goto L_0x0046
            java.lang.String r1 = r1.getPostId()
            r5 = r1
            goto L_0x0047
        L_0x0046:
            r5 = r2
        L_0x0047:
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.f58468d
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
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.f58468d
            if (r1 == 0) goto L_0x0066
            java.lang.String r2 = r1.getTitle()
        L_0x0066:
            r8 = r2
            java.lang.String r14 = r0.f58465a
            r16 = 2304(0x900, float:3.229E-42)
            r17 = 0
            java.lang.String r9 = ""
            r10 = 0
            r12 = 0
            java.lang.String r13 = "postdetail"
            r15 = 0
            com.transsion.share.share.ShareDialogFragment r1 = com.transsion.share.share.ShareDialogFragment.a.b(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            com.transsion.postdetail.ui.fragment.PostDetailCommonFragment$b r2 = new com.transsion.postdetail.ui.fragment.PostDetailCommonFragment$b
            r2.<init>(r0)
            r1.G0(r2)
            androidx.fragment.app.FragmentManager r2 = r18.getChildFragmentManager()
            java.lang.String r3 = "share"
            r1.show((androidx.fragment.app.FragmentManager) r2, (java.lang.String) r3)
            com.transsion.postdetail.helper.a r4 = com.transsion.postdetail.helper.a.f57755a
            com.transsion.moviedetailapi.bean.PostSubjectItem r5 = r0.f58468d
            java.lang.String r6 = r18.getPageName()
            r8 = 4
            r9 = 0
            r7 = 0
            com.transsion.postdetail.helper.a.B(r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.fragment.PostDetailCommonFragment.doShare():void");
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi) this.f58472h.getValue();
    }

    /* access modifiers changed from: private */
    public final PostDetailViewModel getViewModel() {
        return (PostDetailViewModel) this.f58470f.getValue();
    }

    private final void initPlayer() {
        NineGridVideoView nineGridVideoView;
        com.transsion.ninegridview.a aVar = new com.transsion.ninegridview.a();
        aVar.h();
        aVar.i();
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        aVar.j(requireContext);
        qn.a g11 = aVar.g();
        if (g11 != null) {
            g11.a();
        }
        qn.a g12 = aVar.g();
        if (g12 != null) {
            PostSubjectItem postSubjectItem = this.f58468d;
            p pVar = (p) getMViewBinding();
            if (pVar != null) {
                nineGridVideoView = pVar.f63500r;
            } else {
                nineGridVideoView = null;
            }
            g12.s(postSubjectItem, nineGridVideoView, 0);
        }
        qn.a g13 = aVar.g();
        if (g13 != null) {
            g13.y(true);
        }
        this.f58473i = aVar;
    }

    private final void loadData() {
        String subjectId;
        PostSubjectItem postSubjectItem = this.f58468d;
        String str = "";
        if (postSubjectItem != null) {
            if (postSubjectItem != null) {
                postSubjectItem.setTran_ops(this.f58465a);
            }
            updatePostDetail();
            Subject subject = postSubjectItem.getSubject();
            if (subject != null && (subjectId = subject.getSubjectId()) != null && subjectId.length() == 0) {
                PostDetailViewModel viewModel = getViewModel();
                String str2 = this.f58466b;
                if (str2 != null) {
                    str = str2;
                }
                viewModel.x(str);
                return;
            }
            return;
        }
        showLoadingView();
        PostDetailViewModel viewModel2 = getViewModel();
        String str3 = this.f58466b;
        if (str3 != null) {
            str = str3;
        }
        viewModel2.x(str);
    }

    /* access modifiers changed from: private */
    public static final ILoginApi mLoginApi_delegate$lambda$0() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    private final void observeLike() {
        a2 a2Var = new a2(this);
        String name = LikeEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, a2Var);
    }

    private final void setPTParams(PostSubjectItem postSubjectItem) {
        String str;
        HashMap g11;
        HashMap g12;
        String str2;
        hj.b logViewConfig;
        HashMap g13;
        String mediaType;
        hj.b logViewConfig2;
        HashMap g14;
        hj.b logViewConfig3 = getLogViewConfig();
        if (logViewConfig3 != null) {
            logViewConfig3.k(true);
        }
        hj.b logViewConfig4 = getLogViewConfig();
        if (logViewConfig4 != null) {
            logViewConfig4.n(postSubjectItem.getRec_ops());
        }
        String str3 = "";
        if (!(TextUtils.isEmpty(postSubjectItem.getPostId()) || (logViewConfig2 = getLogViewConfig()) == null || (g14 = logViewConfig2.g()) == null)) {
            String postId = postSubjectItem.getPostId();
            if (postId == null) {
                postId = str3;
            }
            g14.put("post_id", postId);
        }
        Media media = postSubjectItem.getMedia();
        Boolean bool = null;
        if (media != null) {
            str = media.getMediaType();
        } else {
            str = null;
        }
        if (!(TextUtils.isEmpty(str) || (logViewConfig = getLogViewConfig()) == null || (g13 = logViewConfig.g()) == null)) {
            Media media2 = postSubjectItem.getMedia();
            if (!(media2 == null || (mediaType = media2.getMediaType()) == null)) {
                str3 = mediaType;
            }
            g13.put("post_media_type", str3);
        }
        hj.b logViewConfig5 = getLogViewConfig();
        if (!(logViewConfig5 == null || (g12 = logViewConfig5.g()) == null)) {
            Subject subject = postSubjectItem.getSubject();
            if (subject != null) {
                str2 = subject.getSubjectId();
            } else {
                str2 = null;
            }
            g12.put("subject_id", str2);
        }
        hj.b logViewConfig6 = getLogViewConfig();
        if (logViewConfig6 != null && (g11 = logViewConfig6.g()) != null) {
            Subject subject2 = postSubjectItem.getSubject();
            if (subject2 != null) {
                bool = subject2.getHasResource();
            }
            g11.put("has_resource", String.valueOf(bool));
        }
    }

    private final void showCommentsDialog() {
        ImmVideoCommentDialog b11 = ImmVideoCommentDialog.a.b(ImmVideoCommentDialog.f58302m, this.f58468d, (String) null, (String) null, (String) null, 14, (Object) null);
        b11.A0(new d(this));
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
        b11.show(childFragmentManager, "PostDetailCommentsFragment.TAG_POST_DETAIL_COMMENTS_FRAGMENT");
    }

    private final void updatePostDetail() {
        String str;
        Subject subject;
        String str2;
        String str3;
        long j11;
        String str4;
        PostSubjectItem postSubjectItem = this.f58468d;
        if (postSubjectItem != null) {
            p pVar = (p) getMViewBinding();
            Boolean bool = null;
            if (pVar != null) {
                AppCompatTextView appCompatTextView = pVar.A;
                User user = postSubjectItem.getUser();
                if (user != null) {
                    str2 = user.getNickname();
                } else {
                    str2 = null;
                }
                appCompatTextView.setText(str2);
                ShapeableImageView shapeableImageView = pVar.f63496n;
                int a11 = a0.a(28.0f);
                f.a aVar = f.f61182a;
                Context context = shapeableImageView.getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b m11 = aVar.m(context);
                User user2 = postSubjectItem.getUser();
                if (user2 == null || (str3 = user2.getAvatar()) == null) {
                    str3 = "";
                }
                f.b c11 = m11.g(str3).m(a11).c(a11);
                Intrinsics.e(shapeableImageView);
                c11.d(shapeableImageView);
                if (postSubjectItem.getGroup() != null) {
                    AppCompatTextView appCompatTextView2 = pVar.f63508z;
                    Group group = postSubjectItem.getGroup();
                    if (group != null) {
                        str4 = group.getName();
                    } else {
                        str4 = null;
                    }
                    appCompatTextView2.setText(str4);
                    AppCompatTextView appCompatTextView3 = pVar.f63508z;
                    Intrinsics.g(appCompatTextView3, "tvSubject");
                    jg.c.k(appCompatTextView3);
                    pVar.f63508z.setOnClickListener(new k2(this));
                } else {
                    AppCompatTextView appCompatTextView4 = pVar.f63508z;
                    Intrinsics.g(appCompatTextView4, "tvSubject");
                    jg.c.g(appCompatTextView4);
                }
                AppCompatTextView appCompatTextView5 = pVar.f63506x;
                if (postSubjectItem.getCreatedAt() == null) {
                    Intrinsics.e(appCompatTextView5);
                    jg.c.g(appCompatTextView5);
                } else {
                    Intrinsics.e(appCompatTextView5);
                    jg.c.k(appCompatTextView5);
                    String createdAt = postSubjectItem.getCreatedAt();
                    if (createdAt != null) {
                        j11 = Long.parseLong(createdAt);
                    } else {
                        j11 = 0;
                    }
                    appCompatTextView5.setText(n.a(j11));
                }
                pVar.f63502t.showData(postSubjectItem, getPageName(), new l2(this));
            }
            Y0(postSubjectItem.getSubjectRate());
            T0(postSubjectItem.getMedia());
            setPTParams(postSubjectItem);
            String title = postSubjectItem.getTitle();
            String content = postSubjectItem.getContent();
            Link link = postSubjectItem.getLink();
            if (link != null) {
                str = link.getUrl();
            } else {
                str = null;
            }
            V0(title, content, str);
            F0();
            PostSubjectItem postSubjectItem2 = this.f58468d;
            if (!(postSubjectItem2 == null || (subject = postSubjectItem2.getSubject()) == null)) {
                bool = subject.getHasResource();
            }
            a1(bool);
            O0();
        }
    }

    /* renamed from: E0 */
    public p getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        p c11 = p.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public abstract void F0();

    public abstract void G0();

    public final PostSubjectItem getMPostDetailBean() {
        return this.f58468d;
    }

    public abstract String getPageName();

    public String getPageStateLayoutTitle() {
        return "";
    }

    public abstract void initAudioListener();

    public void initListener() {
        ShapeableImageView shapeableImageView;
        AppCompatImageView appCompatImageView;
        p pVar = (p) getMViewBinding();
        if (!(pVar == null || (appCompatImageView = pVar.f63497o) == null)) {
            appCompatImageView.setOnClickListener(new g2(this));
        }
        o oVar = o.f52727a;
        p pVar2 = (p) getMViewBinding();
        AppCompatTextView appCompatTextView = null;
        if (pVar2 != null) {
            shapeableImageView = pVar2.f63496n;
        } else {
            shapeableImageView = null;
        }
        p pVar3 = (p) getMViewBinding();
        if (pVar3 != null) {
            appCompatTextView = pVar3.A;
        }
        oVar.a(new View[]{shapeableImageView, appCompatTextView}, new h2(this));
    }

    public void initViewData() {
        Z0();
        G0();
        initAudioListener();
        loadData();
        C0();
        L0();
    }

    public void initViewModel() {
        PostDetailViewModel viewModel = getViewModel();
        viewModel.A().j(this, new c(new m2(this)));
        viewModel.t().j(this, new c(new n2(this)));
        observeLike();
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public hj.b newLogViewConfig() {
        return new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public void onDestroy() {
        super.onDestroy();
        com.transsion.ninegridview.a aVar = this.f58473i;
        if (aVar != null) {
            aVar.f();
        }
    }

    public void onPause() {
        super.onPause();
        com.transsion.ninegridview.a aVar = this.f58473i;
        if (aVar != null) {
            aVar.k();
        }
    }

    public void onResume() {
        super.onResume();
        com.transsion.ninegridview.a aVar = this.f58473i;
        if (aVar != null) {
            aVar.l();
        }
    }

    public void receiveArguments() {
        String str;
        boolean z10;
        String str2;
        Object serializable;
        super.receiveArguments();
        Bundle arguments = getArguments();
        PostSubjectItem postSubjectItem = null;
        if (arguments != null) {
            str = arguments.getString("id");
        } else {
            str = null;
        }
        this.f58466b = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            z10 = arguments2.getBoolean("from_comment");
        } else {
            z10 = false;
        }
        this.f58467c = z10;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            str2 = arguments3.getString("rec_ops");
        } else {
            str2 = null;
        }
        this.f58465a = str2;
        Bundle arguments4 = getArguments();
        if (!(arguments4 == null || (serializable = arguments4.getSerializable("item_object")) == null)) {
            postSubjectItem = (PostSubjectItem) serializable;
        }
        this.f58468d = postSubjectItem;
    }

    public void retryLoadData() {
    }
}
