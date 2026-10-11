package com.transsion.postdetail.ui.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.appbar.AppBarLayout;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.R$string;
import com.tn.lib.widget.dialog.TRDialog;
import com.tn.lib.widget.dialog.TRDialogListener;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.util.j;
import com.transsion.moviedetailapi.IMovieDetailService;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.ninegridview.helper.FileHelper;
import com.transsion.postdetail.R$drawable;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.helper.NegativeFeedbackHelper;
import com.transsion.postdetail.ui.activity.PostDetailActivity;
import com.transsion.postdetail.ui.fragment.CommentFragment;
import com.transsion.postdetail.ui.view.PostBaseItemView;
import com.transsion.postdetail.ui.view.PostDetailItemView;
import com.transsion.postdetail.util.PostSaveHelper;
import com.transsion.postdetail.viewmodel.PostDetailViewModel;
import com.transsion.postdetailapi.CommentTopicType;
import com.transsion.room.api.IRoomApi;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.a;
import com.transsion.web.api.WebConstants;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.LikeEvent;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.y0;
import nh.m;
import so.q;
import uh.b;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 j2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001kB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0005J\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0011J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010\u0005J\u0017\u0010#\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0016H\u0016¢\u0006\u0004\b%\u0010\u0018J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020&H\u0016¢\u0006\u0004\b)\u0010(J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010\u0005J\u0017\u00100\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b2\u00101J1\u00109\u001a\u00020\u00062\u0006\u00104\u001a\u0002032\u0010\u00106\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0016052\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0006H\u0016¢\u0006\u0004\b;\u0010\u0005J\u000f\u0010<\u001a\u00020\u0006H\u0016¢\u0006\u0004\b<\u0010\u0005J\u000f\u0010=\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010\u0005J\u000f\u0010>\u001a\u00020\u0006H\u0016¢\u0006\u0004\b>\u0010\u0005J\u000f\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\b?\u0010\u0005J\u000f\u0010@\u001a\u00020\u0006H\u0016¢\u0006\u0004\b@\u0010\u0005J\u0017\u0010A\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bA\u0010\u0011J\u0017\u0010B\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bB\u0010\u0011J\u0017\u0010C\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bC\u0010\u0011R\u0018\u0010D\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u0010ER$\u0010F\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bF\u0010E\u001a\u0004\bG\u0010\u0018\"\u0004\bH\u0010IR\u0016\u0010J\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR$\u0010L\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bL\u0010E\u001a\u0004\bM\u0010\u0018\"\u0004\bN\u0010IR\u0018\u0010O\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010ER$\u0010P\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010\u0011R\u0016\u0010U\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010KR\u0018\u0010W\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u001b\u0010^\u001a\u00020Y8BX\u0002¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\u001d\u0010c\u001a\u0004\u0018\u00010_8BX\u0002¢\u0006\f\n\u0004\b`\u0010[\u001a\u0004\ba\u0010bR\u0018\u0010e\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010h\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bh\u0010i¨\u0006l"}, d2 = {"Lcom/transsion/postdetail/ui/fragment/PostDetailFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lso/q;", "Lcom/tn/lib/widget/dialog/TRDialogListener;", "<init>", "()V", "", "initView", "", "commentCount", "updateCommentCount", "(J)V", "loadData", "updatePostDetail", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "postItem", "onDownloadClick", "(Lcom/transsion/moviedetailapi/bean/PostSubjectItem;)V", "requestPermission", "showSettingDialog", "item", "setPTParams", "", "getPageName", "()Ljava/lang/String;", "observeLike", "updateOperationViewState", "clickLike", "showCommentsDialog", "doShare", "clickDownload", "localLogPause", "receiveArguments", "Landroid/view/LayoutInflater;", "inflater", "getViewBinding", "(Landroid/view/LayoutInflater;)Lso/q;", "getPageStateLayoutTitle", "", "isAudioShowNoNetworkLayout", "()Z", "isMonitorNetworkState", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "initViewData", "Lcom/tn/lib/widget/dialog/TRDialog;", "dialog", "onLeftButtonClick", "(Lcom/tn/lib/widget/dialog/TRDialog;)V", "onRightButtonClick", "", "requestCode", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "initViewModel", "initListener", "retryLoadData", "onResume", "onPause", "onDestroy", "openSubjectDetail", "openRoomDetail", "openUserCenter", "tranOps", "Ljava/lang/String;", "postId", "getPostId", "setPostId", "(Ljava/lang/String;)V", "fromComment", "Z", "commentId", "getCommentId", "setCommentId", "pageFrom", "mPostDetailBean", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "getMPostDetailBean", "()Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "setMPostDetailBean", "mNeedDeleteOnExit", "Lcom/transsion/postdetail/ui/fragment/CommentFragment;", "commentFragment", "Lcom/transsion/postdetail/ui/fragment/CommentFragment;", "Lcom/transsion/postdetail/viewmodel/PostDetailViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/transsion/postdetail/viewmodel/PostDetailViewModel;", "viewModel", "Lcom/transsnet/loginapi/ILoginApi;", "mLoginApi$delegate", "getMLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "mLoginApi", "Lcom/transsion/postdetail/ui/fragment/CommentFragment$b;", "onCommentCountChangedListener", "Lcom/transsion/postdetail/ui/fragment/CommentFragment$b;", "Lcom/transsion/ninegridview/a;", "mGifPlayerManager", "Lcom/transsion/ninegridview/a;", "Companion", "a", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PostDetailFragment extends PageStatusFragment<q> implements TRDialogListener {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final String PAGE_NAME = "post_detail";
    private CommentFragment commentFragment;
    private String commentId;
    private boolean fromComment;
    private com.transsion.ninegridview.a mGifPlayerManager;
    private final Lazy mLoginApi$delegate = LazyKt.b(new d3());
    private boolean mNeedDeleteOnExit;
    private PostSubjectItem mPostDetailBean;
    private CommentFragment.b onCommentCountChangedListener;
    private String pageFrom;
    private String postId;
    private String tranOps;
    private final Lazy viewModel$delegate;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PostDetailFragment a(String str, boolean z10, String str2, PostSubjectItem postSubjectItem, String str3, String str4) {
            PostDetailFragment postDetailFragment = new PostDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putString("id", str);
            bundle.putString("comment_id", str3);
            bundle.putBoolean("from_comment", z10);
            bundle.putString("rec_ops", str2);
            bundle.putString(WebConstants.PAGE_FROM, str4);
            bundle.putSerializable("item_object", postSubjectItem);
            postDetailFragment.setArguments(bundle);
            return postDetailFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements com.transsion.share.share.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PostDetailFragment f58477a;

        b(PostDetailFragment postDetailFragment) {
            this.f58477a = postDetailFragment;
        }

        public void a(String str, PostType postType) {
            Intrinsics.h(str, "id");
            this.f58477a.getViewModel().r(str);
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
    public static final class c implements CommentFragment.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PostDetailFragment f58478a;

        c(PostDetailFragment postDetailFragment) {
            this.f58478a = postDetailFragment;
        }

        public void a(long j11) {
            this.f58478a.updateCommentCount(j11);
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f58479a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f58479a = function1;
        }

        public final Function a() {
            return this.f58479a;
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
            this.f58479a.invoke(obj);
        }
    }

    public PostDetailFragment() {
        PostDetailFragment$special$$inlined$viewModels$default$1 postDetailFragment$special$$inlined$viewModels$default$1 = new PostDetailFragment$special$$inlined$viewModels$default$1(this);
        this.viewModel$delegate = FragmentViewModelLazyKt.a(this, Reflection.b(PostDetailViewModel.class), new PostDetailFragment$special$$inlined$viewModels$default$2(postDetailFragment$special$$inlined$viewModels$default$1), new PostDetailFragment$special$$inlined$viewModels$default$3(postDetailFragment$special$$inlined$viewModels$default$1, this));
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
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.mPostDetailBean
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
            com.transsion.moviedetailapi.bean.PostSubjectItem r4 = r0.mPostDetailBean
            if (r4 == 0) goto L_0x0025
            java.lang.String r4 = r4.getTitle()
            goto L_0x0026
        L_0x0025:
            r4 = r3
        L_0x0026:
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 == 0) goto L_0x0036
            com.transsion.moviedetailapi.bean.PostSubjectItem r4 = r0.mPostDetailBean
            if (r4 == 0) goto L_0x0035
            java.lang.String r4 = r4.getContent()
            goto L_0x0036
        L_0x0035:
            r4 = r3
        L_0x0036:
            r8 = r4
            com.transsion.moviedetailapi.bean.PostSubjectItem r4 = r0.mPostDetailBean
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
            com.transsion.moviedetailapi.bean.PostSubjectItem r2 = r0.mPostDetailBean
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
            com.transsion.moviedetailapi.bean.PostSubjectItem r2 = r0.mPostDetailBean
            if (r2 == 0) goto L_0x006c
            com.transsion.moviedetailapi.bean.Subject r2 = r2.getSubject()
            goto L_0x006d
        L_0x006c:
            r2 = r3
        L_0x006d:
            if (r2 == 0) goto L_0x0087
            com.transsion.moviedetailapi.bean.PostSubjectItem r2 = r0.mPostDetailBean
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
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.mPostDetailBean
            if (r1 == 0) goto L_0x0159
            java.lang.String r1 = r1.getPostId()
            goto L_0x015a
        L_0x0159:
            r1 = r3
        L_0x015a:
            r2.setPostId(r1)
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.mPostDetailBean
            if (r1 == 0) goto L_0x016c
            com.transsion.moviedetailapi.bean.Subject r1 = r1.getSubject()
            if (r1 == 0) goto L_0x016c
            java.lang.String r1 = r1.getSubjectId()
            goto L_0x016d
        L_0x016c:
            r1 = r3
        L_0x016d:
            r2.setSubjectId(r1)
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.mPostDetailBean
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
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.mPostDetailBean
            if (r1 == 0) goto L_0x019f
            java.lang.String r1 = r1.getOps()
            r14 = r1
            goto L_0x01a0
        L_0x019f:
            r14 = r3
        L_0x01a0:
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.mPostDetailBean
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
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.mPostDetailBean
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
            com.transsion.postdetail.helper.a r1 = com.transsion.postdetail.helper.a.f57755a
            com.transsion.moviedetailapi.bean.PostSubjectItem r2 = r0.mPostDetailBean
            java.lang.String r3 = r98.getPageName()
            java.lang.String r4 = r0.pageFrom
            r1.i(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.fragment.PostDetailFragment.clickDownload():void");
    }

    private final void clickLike() {
        boolean z10;
        String str;
        if (m.f34545a.e()) {
            PostSubjectItem postSubjectItem = this.mPostDetailBean;
            boolean z11 = false;
            if (postSubjectItem != null) {
                z10 = Intrinsics.c(postSubjectItem.getHasLike(), Boolean.TRUE);
            } else {
                z10 = false;
            }
            PostDetailViewModel viewModel = getViewModel();
            PostSubjectItem postSubjectItem2 = this.mPostDetailBean;
            if (postSubjectItem2 != null) {
                str = postSubjectItem2.getPostId();
            } else {
                str = null;
            }
            viewModel.G(str, z10 ? 1 : 0);
            com.transsion.postdetail.helper.a aVar = com.transsion.postdetail.helper.a.f57755a;
            PostSubjectItem postSubjectItem3 = this.mPostDetailBean;
            if (postSubjectItem3 != null) {
                z11 = Intrinsics.c(postSubjectItem3.getHasLike(), Boolean.TRUE);
            }
            aVar.p(postSubjectItem3, z11, getPageName(), this.pageFrom);
            return;
        }
        uh.b.f35468a.d(R$string.no_network_tips);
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
            com.transsion.moviedetailapi.bean.PostSubjectItem r3 = r0.mPostDetailBean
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
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.mPostDetailBean
            if (r1 == 0) goto L_0x0046
            java.lang.String r1 = r1.getPostId()
            r5 = r1
            goto L_0x0047
        L_0x0046:
            r5 = r2
        L_0x0047:
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.mPostDetailBean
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
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.mPostDetailBean
            if (r1 == 0) goto L_0x0066
            java.lang.String r2 = r1.getTitle()
        L_0x0066:
            r8 = r2
            java.lang.String r14 = r0.tranOps
            r16 = 2304(0x900, float:3.229E-42)
            r17 = 0
            java.lang.String r9 = ""
            r10 = 0
            r12 = 0
            java.lang.String r13 = "postdetail"
            r15 = 0
            com.transsion.share.share.ShareDialogFragment r1 = com.transsion.share.share.ShareDialogFragment.a.b(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            com.transsion.postdetail.ui.fragment.PostDetailFragment$b r2 = new com.transsion.postdetail.ui.fragment.PostDetailFragment$b
            r2.<init>(r0)
            r1.G0(r2)
            androidx.fragment.app.FragmentManager r2 = r18.getChildFragmentManager()
            java.lang.String r3 = "share"
            r1.show((androidx.fragment.app.FragmentManager) r2, (java.lang.String) r3)
            com.transsion.postdetail.helper.a r1 = com.transsion.postdetail.helper.a.f57755a
            com.transsion.moviedetailapi.bean.PostSubjectItem r2 = r0.mPostDetailBean
            java.lang.String r3 = r18.getPageName()
            java.lang.String r4 = r0.pageFrom
            r1.A(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.fragment.PostDetailFragment.doShare():void");
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi) this.mLoginApi$delegate.getValue();
    }

    private final String getPageName() {
        return PAGE_NAME;
    }

    /* access modifiers changed from: private */
    public final PostDetailViewModel getViewModel() {
        return (PostDetailViewModel) this.viewModel$delegate.getValue();
    }

    private final void initView() {
        long j11;
        String str;
        AppCompatTextView appCompatTextView;
        Stat stat;
        Long commentCount;
        TitleLayout titleLayout;
        ConstraintLayout.b bVar;
        ViewGroup.LayoutParams layoutParams;
        this.onCommentCountChangedListener = new c(this);
        q qVar = (q) getMViewBinding();
        if (!(qVar == null || (titleLayout = qVar.f63518f) == null)) {
            titleLayout.setTitleText("");
            titleLayout.setRightView(R$drawable.ic_post_negative_feedback, (View.OnClickListener) new s2(this));
            ImageView rightImageView = titleLayout.getRightImageView();
            if (rightImageView != null) {
                int a11 = a0.a(32.0f);
                int a12 = a0.a(4.0f);
                int a13 = a0.a(8.0f);
                ViewGroup.LayoutParams layoutParams2 = rightImageView.getLayoutParams();
                if (layoutParams2 instanceof ConstraintLayout.b) {
                    bVar = (ConstraintLayout.b) layoutParams2;
                } else {
                    bVar = null;
                }
                if (bVar != null) {
                    bVar.width = a11;
                    bVar.height = a11;
                    bVar.setMarginEnd(a13);
                    layoutParams = bVar;
                } else {
                    layoutParams = rightImageView.getLayoutParams();
                }
                rightImageView.setLayoutParams(layoutParams);
                rightImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                rightImageView.setPadding(a12, a12, a12, a12);
            }
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
        w p11 = childFragmentManager.p();
        Intrinsics.g(p11, "beginTransaction()");
        CommentFragment.a aVar = CommentFragment.O;
        String str2 = this.postId;
        String value = CommentTopicType.POST.getValue();
        PostSubjectItem postSubjectItem = this.mPostDetailBean;
        if (postSubjectItem == null || (stat = postSubjectItem.getStat()) == null || (commentCount = stat.getCommentCount()) == null) {
            j11 = 0;
        } else {
            j11 = commentCount.longValue();
        }
        String str3 = this.commentId;
        if (str3 == null) {
            str = "";
        } else {
            str = str3;
        }
        CommentFragment b11 = CommentFragment.a.b(aVar, str2, value, j11, false, true, str, this.pageFrom, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 8072, (Object) null);
        p11.s(R$id.fl_comment_container, b11);
        this.commentFragment = b11;
        p11.i();
        CommentFragment commentFragment2 = this.commentFragment;
        if (commentFragment2 != null) {
            commentFragment2.b1(this.onCommentCountChangedListener);
        }
        q qVar2 = (q) getMViewBinding();
        if (qVar2 != null && (appCompatTextView = qVar2.f63519g) != null) {
            appCompatTextView.setOnClickListener(new t2(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void initView$lambda$6$lambda$3(PostDetailFragment postDetailFragment, View view) {
        String str;
        String str2;
        User user;
        if (!com.transsion.baseui.util.c.f52699a.a(R$drawable.ic_post_negative_feedback, 500) && (str = postDetailFragment.postId) != null) {
            PostSubjectItem postSubjectItem = postDetailFragment.mPostDetailBean;
            if (postSubjectItem == null || (user = postSubjectItem.getUser()) == null || (str2 = user.getUserId()) == null) {
                str2 = "";
            }
            String str3 = str2;
            com.transsion.postdetail.helper.a.f57755a.l(postDetailFragment.mPostDetailBean, postDetailFragment.getPageName(), postDetailFragment.pageFrom);
            NegativeFeedbackHelper negativeFeedbackHelper = NegativeFeedbackHelper.f57738a;
            Context requireContext = postDetailFragment.requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            u viewLifecycleOwner = postDetailFragment.getViewLifecycleOwner();
            Intrinsics.g(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            negativeFeedbackHelper.k(str, str3, requireContext, v.a(viewLifecycleOwner), postDetailFragment.getPageName(), new p2(postDetailFragment));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit initView$lambda$6$lambda$3$lambda$2(PostDetailFragment postDetailFragment) {
        postDetailFragment.mNeedDeleteOnExit = true;
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void initView$lambda$9(PostDetailFragment postDetailFragment, View view) {
        CommentFragment commentFragment2 = postDetailFragment.commentFragment;
        if (commentFragment2 != null) {
            commentFragment2.d1((CommentBean) null);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit initViewModel$lambda$26$lambda$23(PostDetailFragment postDetailFragment, PostSubjectItem postSubjectItem) {
        if (postSubjectItem == null) {
            PageStatusFragment.showEmptyView$default(postDetailFragment, false, 1, (Object) null);
            return Unit.f74408a;
        }
        postDetailFragment.showContentView();
        postDetailFragment.mPostDetailBean = postSubjectItem;
        postSubjectItem.setTran_ops(postDetailFragment.tranOps);
        postDetailFragment.updatePostDetail();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit initViewModel$lambda$26$lambda$25(PostDetailFragment postDetailFragment, String str) {
        String str2;
        if (TextUtils.equals("0", str)) {
            String str3 = postDetailFragment.postId;
            if (str3 != null) {
                ty.b.f77254a.a().e(str3);
            }
            FragmentActivity activity = postDetailFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        } else {
            b.a aVar = uh.b.f35468a;
            FragmentActivity activity2 = postDetailFragment.getActivity();
            if (activity2 != null) {
                str2 = activity2.getString(com.transsion.postdetail.R$string.delete_post_failed);
            } else {
                str2 = null;
            }
            aVar.e(str2);
        }
        return Unit.f74408a;
    }

    private final void loadData() {
        PostDetailItemView postDetailItemView;
        PostSubjectItem postSubjectItem = this.mPostDetailBean;
        if (postSubjectItem != null) {
            if (postSubjectItem != null) {
                postSubjectItem.setTran_ops(this.tranOps);
            }
            updatePostDetail();
            FragmentActivity activity = getActivity();
            Intrinsics.f(activity, "null cannot be cast to non-null type com.transsion.postdetail.ui.activity.PostDetailActivity");
            ((PostDetailActivity) activity).x0();
        } else {
            PostDetailViewModel viewModel = getViewModel();
            String str = this.postId;
            if (str == null) {
                str = "";
            }
            viewModel.x(str);
        }
        q qVar = (q) getMViewBinding();
        if (qVar != null && (postDetailItemView = qVar.f63517e) != null) {
            postDetailItemView.postDelayed(new e3(this), 500);
        }
    }

    /* access modifiers changed from: private */
    public static final void loadData$lambda$12(PostDetailFragment postDetailFragment) {
        q qVar;
        AppBarLayout appBarLayout;
        String str = postDetailFragment.commentId;
        if (str != null && str.length() != 0 && (qVar = (q) postDetailFragment.getMViewBinding()) != null && (appBarLayout = qVar.f63514b) != null) {
            appBarLayout.setExpanded(false, true);
        }
    }

    private final void localLogPause() {
        long j11;
        HashMap g11;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            j11 = logViewConfig.h();
        } else {
            j11 = 0;
        }
        long j12 = elapsedRealtime - j11;
        hj.b logViewConfig2 = getLogViewConfig();
        if (logViewConfig2 != null && (g11 = logViewConfig2.g()) != null) {
            String str = (String) g11.put("post_duration", String.valueOf(j12));
        }
    }

    /* access modifiers changed from: private */
    public static final ILoginApi mLoginApi_delegate$lambda$0() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    @JvmStatic
    public static final PostDetailFragment newInstance(String str, boolean z10, String str2, PostSubjectItem postSubjectItem, String str3, String str4) {
        return Companion.a(str, z10, str2, postSubjectItem, str3, str4);
    }

    private final void observeLike() {
        r2 r2Var = new r2(this);
        String name = LikeEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, r2Var);
    }

    /* access modifiers changed from: private */
    public static final Unit observeLike$lambda$28(PostDetailFragment postDetailFragment, LikeEvent likeEvent) {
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
            PostSubjectItem postSubjectItem = postDetailFragment.mPostDetailBean;
            Long l11 = null;
            if (postSubjectItem != null) {
                str = postSubjectItem.getPostId();
            } else {
                str = null;
            }
            if (!TextUtils.equals(str, likeEvent.getSubjectId())) {
                return Unit.f74408a;
            }
            PostSubjectItem postSubjectItem2 = postDetailFragment.mPostDetailBean;
            if (postSubjectItem2 != null) {
                postSubjectItem2.setHasLike(Boolean.valueOf(likeEvent.getLike()));
            }
            if (likeEvent.getLike()) {
                PostSubjectItem postSubjectItem3 = postDetailFragment.mPostDetailBean;
                if (!(postSubjectItem3 == null || (stat3 = postSubjectItem3.getStat()) == null)) {
                    PostSubjectItem postSubjectItem4 = postDetailFragment.mPostDetailBean;
                    if (!(postSubjectItem4 == null || (stat4 = postSubjectItem4.getStat()) == null || (likeCount2 = stat4.getLikeCount()) == null)) {
                        l11 = Long.valueOf(likeCount2.longValue() + 1);
                    }
                    stat3.setLikeCount(l11);
                }
            } else {
                PostSubjectItem postSubjectItem5 = postDetailFragment.mPostDetailBean;
                if (!(postSubjectItem5 == null || (stat = postSubjectItem5.getStat()) == null)) {
                    PostSubjectItem postSubjectItem6 = postDetailFragment.mPostDetailBean;
                    if (!(postSubjectItem6 == null || (stat2 = postSubjectItem6.getStat()) == null || (likeCount = stat2.getLikeCount()) == null)) {
                        l11 = Long.valueOf(likeCount.longValue() - 1);
                    }
                    stat.setLikeCount(l11);
                }
            }
            postDetailFragment.updateOperationViewState();
            Result.m1constructorimpl(Unit.f74408a);
            return Unit.f74408a;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    private final void onDownloadClick(PostSubjectItem postSubjectItem) {
        com.transsion.postdetail.helper.a.f57755a.i(postSubjectItem, getPageName(), this.pageFrom);
        if (Build.VERSION.SDK_INT >= 29) {
            PostSaveHelper.f59033a.b(postSubjectItem);
            return;
        }
        Context context = getContext();
        if (context == null) {
            context = Utils.a();
        }
        if (androidx.core.content.b.checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            Context context2 = getContext();
            if (context2 == null) {
                context2 = Utils.a();
            }
            if (androidx.core.content.b.checkSelfPermission(context2, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
                PostSaveHelper.f59033a.b(postSubjectItem);
                return;
            }
        }
        requestPermission();
    }

    private final void requestPermission() {
        requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, FileHelper.f56571a.l());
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
            String postId2 = postSubjectItem.getPostId();
            if (postId2 == null) {
                postId2 = str3;
            }
            g14.put("post_id", postId2);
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
        CommentFragment commentFragment2 = this.commentFragment;
        if (commentFragment2 != null) {
            commentFragment2.d1((CommentBean) null);
        }
        com.transsion.postdetail.helper.a.f57755a.e(this.mPostDetailBean, getPageName(), this.pageFrom);
    }

    private final void showSettingDialog() {
        String str = "\"" + Utils.a().getString(com.transsion.baseui.R$string.base_app_name) + "\"";
        String string = Utils.a().getString(com.transsion.ninegridview.R$string.permission_deny_down_tip, new Object[]{str, "\"" + Utils.a().getString(com.transsion.ninegridview.R$string.system_settings) + "\""});
        Intrinsics.g(string, "getString(...)");
        TRDialog.a g11 = new TRDialog.a().g(string);
        String string2 = Utils.a().getString(com.transsion.ninegridview.R$string.cancel);
        Intrinsics.g(string2, "getString(...)");
        TRDialog.a e11 = g11.e(string2);
        String string3 = Utils.a().getString(com.transsion.ninegridview.R$string.system_settings);
        Intrinsics.g(string3, "getString(...)");
        e11.j(string3).f(this).a().show(getChildFragmentManager(), "settings");
    }

    /* access modifiers changed from: private */
    public final void updateCommentCount(long j11) {
        PostDetailItemView postDetailItemView;
        AppCompatTextView appCompatTextView;
        q qVar = (q) getMViewBinding();
        if (!(qVar == null || (appCompatTextView = qVar.f63520h) == null)) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
            String string = getString(com.transsion.postdetail.R$string.comments);
            Intrinsics.g(string, "getString(...)");
            String format = String.format(string, Arrays.copyOf(new Object[]{j.a(j11)}, 1));
            Intrinsics.g(format, "format(...)");
            appCompatTextView.setText(format);
        }
        q qVar2 = (q) getMViewBinding();
        if (qVar2 != null && (postDetailItemView = qVar2.f63517e) != null) {
            postDetailItemView.setCommentCount(j11);
        }
    }

    private final void updateOperationViewState() {
        q qVar = (q) getMViewBinding();
        if (qVar != null) {
            qVar.f63517e.setOnNegativeFeedbackClick(new u2(this));
            PostBaseItemView.setBottomBarClick$default(qVar.f63517e, this.mPostDetailBean, new v2(this), new w2(this), new x2(this), new y2(this), new z2(this), new b3(this), new c3(this), (Function0) null, 256, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit updateOperationViewState$lambda$37$lambda$29(PostDetailFragment postDetailFragment) {
        com.transsion.postdetail.helper.a.f57755a.l(postDetailFragment.mPostDetailBean, postDetailFragment.getPageName(), postDetailFragment.pageFrom);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit updateOperationViewState$lambda$37$lambda$30(PostDetailFragment postDetailFragment) {
        postDetailFragment.clickLike();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit updateOperationViewState$lambda$37$lambda$31(PostDetailFragment postDetailFragment) {
        postDetailFragment.showCommentsDialog();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit updateOperationViewState$lambda$37$lambda$32(PostDetailFragment postDetailFragment) {
        postDetailFragment.doShare();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit updateOperationViewState$lambda$37$lambda$33(PostDetailFragment postDetailFragment) {
        postDetailFragment.openSubjectDetail(postDetailFragment.mPostDetailBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit updateOperationViewState$lambda$37$lambda$34(PostDetailFragment postDetailFragment) {
        postDetailFragment.openRoomDetail(postDetailFragment.mPostDetailBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit updateOperationViewState$lambda$37$lambda$35(PostDetailFragment postDetailFragment) {
        postDetailFragment.onDownloadClick(postDetailFragment.mPostDetailBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit updateOperationViewState$lambda$37$lambda$36(PostDetailFragment postDetailFragment) {
        postDetailFragment.openUserCenter(postDetailFragment.mPostDetailBean);
        return Unit.f74408a;
    }

    private final void updatePostDetail() {
        PostDetailItemView postDetailItemView;
        long j11;
        Long commentCount;
        PostSubjectItem postSubjectItem = this.mPostDetailBean;
        if (postSubjectItem != null) {
            q qVar = (q) getMViewBinding();
            if (qVar != null) {
                CommentFragment commentFragment2 = this.commentFragment;
                if (commentFragment2 != null) {
                    Stat stat = postSubjectItem.getStat();
                    if (stat == null || (commentCount = stat.getCommentCount()) == null) {
                        j11 = 0;
                    } else {
                        j11 = commentCount.longValue();
                    }
                    commentFragment2.updateCommentCount(j11);
                }
                qVar.f63517e.setIsDetail(true);
                qVar.f63517e.setPage(PAGE_NAME, this.pageFrom);
                qVar.f63517e.setOnNegativeFeedbackClick(new a3(this));
                qVar.f63517e.setData(postSubjectItem);
                q qVar2 = (q) getMViewBinding();
                if (!(qVar2 == null || (postDetailItemView = qVar2.f63517e) == null)) {
                    PostBaseItemView.setBottomBarClick$default(postDetailItemView, this.mPostDetailBean, new f3(this), new g3(this), new h3(this), new i3(this), new j3(this), new k3(this), new l3(this), (Function0) null, 256, (Object) null);
                }
            }
            setPTParams(postSubjectItem);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit updatePostDetail$lambda$22$lambda$21$lambda$13(PostDetailFragment postDetailFragment) {
        com.transsion.postdetail.helper.a.f57755a.l(postDetailFragment.mPostDetailBean, postDetailFragment.getPageName(), postDetailFragment.pageFrom);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit updatePostDetail$lambda$22$lambda$21$lambda$14(PostDetailFragment postDetailFragment) {
        postDetailFragment.clickLike();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit updatePostDetail$lambda$22$lambda$21$lambda$15(PostDetailFragment postDetailFragment) {
        postDetailFragment.showCommentsDialog();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit updatePostDetail$lambda$22$lambda$21$lambda$16(PostDetailFragment postDetailFragment) {
        postDetailFragment.doShare();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit updatePostDetail$lambda$22$lambda$21$lambda$17(PostDetailFragment postDetailFragment) {
        postDetailFragment.openSubjectDetail(postDetailFragment.mPostDetailBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit updatePostDetail$lambda$22$lambda$21$lambda$18(PostDetailFragment postDetailFragment) {
        postDetailFragment.openRoomDetail(postDetailFragment.mPostDetailBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit updatePostDetail$lambda$22$lambda$21$lambda$19(PostDetailFragment postDetailFragment) {
        postDetailFragment.onDownloadClick(postDetailFragment.mPostDetailBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit updatePostDetail$lambda$22$lambda$21$lambda$20(PostDetailFragment postDetailFragment) {
        postDetailFragment.openUserCenter(postDetailFragment.mPostDetailBean);
        return Unit.f74408a;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final PostSubjectItem getMPostDetailBean() {
        return this.mPostDetailBean;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public final String getPostId() {
        return this.postId;
    }

    public void initViewData() {
        HashMap g11;
        initView();
        loadData();
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
            String str = (String) g11.put(WebConstants.PAGE_FROM, this.pageFrom);
        }
    }

    public void initViewModel() {
        PostDetailViewModel viewModel = getViewModel();
        viewModel.A().j(this, new d(new m3(this)));
        viewModel.t().j(this, new d(new q2(this)));
        observeLike();
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public hj.b newLogViewConfig() {
        return new hj.b(PAGE_NAME, false, 2, (DefaultConstructorMarker) null);
    }

    public void onDestroy() {
        String str;
        super.onDestroy();
        com.transsion.ninegridview.a aVar = this.mGifPlayerManager;
        if (aVar != null) {
            aVar.f();
        }
        if (this.mNeedDeleteOnExit && (str = this.postId) != null) {
            ty.b.f77254a.a().e(str);
        }
    }

    public void onLeftButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
    }

    public void onPause() {
        localLogPause();
        super.onPause();
        com.transsion.ninegridview.a aVar = this.mGifPlayerManager;
        if (aVar != null) {
            aVar.k();
        }
    }

    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
        Intrinsics.h(strArr, "permissions");
        Intrinsics.h(iArr, "grantResults");
        super.onRequestPermissionsResult(i11, strArr, iArr);
        if (i11 != FileHelper.f56571a.l()) {
            return;
        }
        if (iArr.length > 1 && iArr[0] == 0 && iArr[1] == 0) {
            PostSaveHelper.f59033a.b(this.mPostDetailBean);
            return;
        }
        FragmentActivity activity = getActivity();
        Intrinsics.f(activity, "null cannot be cast to non-null type android.app.Activity");
        if (!ActivityCompat.j(activity, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            showSettingDialog();
        }
    }

    public void onResume() {
        super.onResume();
        com.transsion.ninegridview.a aVar = this.mGifPlayerManager;
        if (aVar != null) {
            aVar.l();
        }
        String f11 = NegativeFeedbackHelper.f57738a.f();
        if (f11 != null && Intrinsics.c(f11, this.postId)) {
            this.mNeedDeleteOnExit = true;
        }
    }

    public void onRightButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
        com.transsion.ninegridview.helper.b bVar = com.transsion.ninegridview.helper.b.f56580a;
        FragmentActivity activity = getActivity();
        Intrinsics.f(activity, "null cannot be cast to non-null type android.app.Activity");
        bVar.a(activity, 101);
    }

    public final void openRoomDetail(PostSubjectItem postSubjectItem) {
        String str;
        Group group;
        String groupId;
        String c11 = hh.b.f2328b.a().c();
        IRoomApi iRoomApi = (IRoomApi) TheRouter.d(IRoomApi.class, new Object[0]);
        if (iRoomApi != null) {
            str = iRoomApi.d();
        } else {
            str = null;
        }
        if (TextUtils.equals(c11, str)) {
            requireActivity().finish();
        } else if (!(postSubjectItem == null || (group = postSubjectItem.getGroup()) == null || (groupId = group.getGroupId()) == null)) {
            Navigator.x(TheRouter.c("/room/detail").K("id", groupId), requireContext(), (bg.c) null, 2, (Object) null);
        }
        com.transsion.postdetail.helper.a.f57755a.m(this.mPostDetailBean, getPageName(), this.pageFrom);
    }

    public final void openSubjectDetail(PostSubjectItem postSubjectItem) {
        String str;
        Subject subject;
        int i11;
        String c11 = hh.b.f2328b.a().c();
        IMovieDetailService iMovieDetailService = (IMovieDetailService) TheRouter.d(IMovieDetailService.class, new Object[0]);
        if (iMovieDetailService != null) {
            str = iMovieDetailService.d();
        } else {
            str = null;
        }
        if (TextUtils.equals(c11, str) || TextUtils.equals(c11, "StreamDetailActivity") || TextUtils.equals(c11, "MusicDetailActivity")) {
            requireActivity().finish();
        } else if (!(postSubjectItem == null || (subject = postSubjectItem.getSubject()) == null)) {
            Navigator c12 = TheRouter.c("/movie/detail");
            Integer subjectType = subject.getSubjectType();
            if (subjectType != null) {
                i11 = subjectType.intValue();
            } else {
                i11 = SubjectType.MOVIE.getValue();
            }
            Navigator.x(c12.F("subject_type", i11).K("id", subject.getSubjectId()).K("ops", subject.getOps()), requireContext(), (bg.c) null, 2, (Object) null);
        }
        com.transsion.postdetail.helper.a.f57755a.C(this.mPostDetailBean, getPageName(), this.pageFrom);
    }

    public final void openUserCenter(PostSubjectItem postSubjectItem) {
        User user;
        if (postSubjectItem != null && (user = postSubjectItem.getUser()) != null) {
            UserInfo userInfo = new UserInfo();
            userInfo.setUserId(user.getUserId());
            userInfo.setAvatar(user.getAvatar());
            userInfo.setUsername(user.getUsername());
            userInfo.setNickname(user.getNickname());
            Navigator.x(TheRouter.c("/profile/user_profile").K("userId", userInfo.getUserId()), requireContext(), (bg.c) null, 2, (Object) null);
        }
    }

    public void receiveArguments() {
        String str;
        boolean z10;
        String str2;
        String str3;
        String str4;
        Object serializable;
        super.receiveArguments();
        Bundle arguments = getArguments();
        PostSubjectItem postSubjectItem = null;
        if (arguments != null) {
            str = arguments.getString("id");
        } else {
            str = null;
        }
        this.postId = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            z10 = arguments2.getBoolean("from_comment");
        } else {
            z10 = false;
        }
        this.fromComment = z10;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            str2 = arguments3.getString("rec_ops");
        } else {
            str2 = null;
        }
        this.tranOps = str2;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            str3 = arguments4.getString(WebConstants.PAGE_FROM);
        } else {
            str3 = null;
        }
        this.pageFrom = str3;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            str4 = arguments5.getString("comment_id");
        } else {
            str4 = null;
        }
        this.commentId = str4;
        Bundle arguments6 = getArguments();
        if (!(arguments6 == null || (serializable = arguments6.getSerializable("item_object")) == null)) {
            postSubjectItem = (PostSubjectItem) serializable;
        }
        this.mPostDetailBean = postSubjectItem;
    }

    public final void setCommentId(String str) {
        this.commentId = str;
    }

    public final void setMPostDetailBean(PostSubjectItem postSubjectItem) {
        this.mPostDetailBean = postSubjectItem;
    }

    public final void setPostId(String str) {
        this.postId = str;
    }

    public q getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        q c11 = q.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initListener() {
    }

    public void retryLoadData() {
    }
}
