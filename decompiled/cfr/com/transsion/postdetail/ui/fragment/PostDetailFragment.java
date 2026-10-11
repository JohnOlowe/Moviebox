/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.google.android.material.appbar.AppBarLayout;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.dialog.TRDialog;
import com.tn.lib.widget.dialog.TRDialog$a;
import com.tn.lib.widget.dialog.TRDialogListener;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.util.c;
import com.transsion.baseui.util.j;
import com.transsion.moviedetailapi.IMovieDetailService;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Audio;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.ninegridview.helper.FileHelper;
import com.transsion.ninegridview.helper.b;
import com.transsion.postdetail.R$drawable;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.helper.NegativeFeedbackHelper;
import com.transsion.postdetail.helper.a;
import com.transsion.postdetail.ui.activity.PostDetailActivity;
import com.transsion.postdetail.ui.fragment.CommentFragment;
import com.transsion.postdetail.ui.fragment.CommentFragment$a;
import com.transsion.postdetail.ui.fragment.CommentFragment$b;
import com.transsion.postdetail.ui.fragment.PostDetailFragment$a;
import com.transsion.postdetail.ui.fragment.PostDetailFragment$b;
import com.transsion.postdetail.ui.fragment.PostDetailFragment$c;
import com.transsion.postdetail.ui.fragment.PostDetailFragment$d;
import com.transsion.postdetail.ui.fragment.PostDetailFragment$special$$inlined$viewModels$default$1;
import com.transsion.postdetail.ui.fragment.PostDetailFragment$special$$inlined$viewModels$default$2;
import com.transsion.postdetail.ui.fragment.PostDetailFragment$special$$inlined$viewModels$default$3;
import com.transsion.postdetail.ui.fragment.a3;
import com.transsion.postdetail.ui.fragment.b3;
import com.transsion.postdetail.ui.fragment.c3;
import com.transsion.postdetail.ui.fragment.d3;
import com.transsion.postdetail.ui.fragment.e3;
import com.transsion.postdetail.ui.fragment.f3;
import com.transsion.postdetail.ui.fragment.g3;
import com.transsion.postdetail.ui.fragment.h3;
import com.transsion.postdetail.ui.fragment.i3;
import com.transsion.postdetail.ui.fragment.j3;
import com.transsion.postdetail.ui.fragment.k3;
import com.transsion.postdetail.ui.fragment.l3;
import com.transsion.postdetail.ui.fragment.m3;
import com.transsion.postdetail.ui.fragment.p2;
import com.transsion.postdetail.ui.fragment.q2;
import com.transsion.postdetail.ui.fragment.r2;
import com.transsion.postdetail.ui.fragment.s2;
import com.transsion.postdetail.ui.fragment.t2;
import com.transsion.postdetail.ui.fragment.u2;
import com.transsion.postdetail.ui.fragment.v2;
import com.transsion.postdetail.ui.fragment.w2;
import com.transsion.postdetail.ui.fragment.x2;
import com.transsion.postdetail.ui.fragment.y2;
import com.transsion.postdetail.ui.fragment.z2;
import com.transsion.postdetail.ui.view.PostBaseItemView;
import com.transsion.postdetail.ui.view.PostDetailItemView;
import com.transsion.postdetail.util.PostSaveHelper;
import com.transsion.postdetail.viewmodel.PostDetailViewModel;
import com.transsion.postdetailapi.CommentTopicType;
import com.transsion.room.api.IRoomApi;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.ShareDialogFragment$a;
import com.transsion.usercenterapi.ReportType;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.LikeEvent;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import nh.m;
import so.q;
import uh.b$a;

public final class PostDetailFragment
extends PageStatusFragment
implements TRDialogListener {
    public static final PostDetailFragment$a Companion;
    public static final String PAGE_NAME = "post_detail";
    private CommentFragment commentFragment;
    private String commentId;
    private boolean fromComment;
    private com.transsion.ninegridview.a mGifPlayerManager;
    private final Lazy mLoginApi$delegate;
    private boolean mNeedDeleteOnExit;
    private PostSubjectItem mPostDetailBean;
    private CommentFragment$b onCommentCountChangedListener;
    private String pageFrom;
    private String postId;
    private String tranOps;
    private final Lazy viewModel$delegate;

    static {
        PostDetailFragment$a postDetailFragment$a;
        Companion = postDetailFragment$a = new PostDetailFragment$a(null);
    }

    public PostDetailFragment() {
        Object object = new PostDetailFragment$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(PostDetailViewModel.class);
        PostDetailFragment$special$$inlined$viewModels$default$2 postDetailFragment$special$$inlined$viewModels$default$2 = new PostDetailFragment$special$$inlined$viewModels$default$2((Function0)object);
        PostDetailFragment$special$$inlined$viewModels$default$3 postDetailFragment$special$$inlined$viewModels$default$3 = new PostDetailFragment$special$$inlined$viewModels$default$3((Function0)object, this);
        this.viewModel$delegate = object = FragmentViewModelLazyKt.a(this, kClass, postDetailFragment$special$$inlined$viewModels$default$2, postDetailFragment$special$$inlined$viewModels$default$3);
        object = new d3();
        this.mLoginApi$delegate = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ Unit A0(PostDetailFragment postDetailFragment) {
        return PostDetailFragment.updateOperationViewState$lambda$37$lambda$35(postDetailFragment);
    }

    public static /* synthetic */ Unit B0(PostDetailFragment postDetailFragment) {
        return PostDetailFragment.updatePostDetail$lambda$22$lambda$21$lambda$16(postDetailFragment);
    }

    public static /* synthetic */ Unit C0(PostDetailFragment postDetailFragment) {
        return PostDetailFragment.initView$lambda$6$lambda$3$lambda$2(postDetailFragment);
    }

    public static /* synthetic */ Unit D0(PostDetailFragment postDetailFragment) {
        return PostDetailFragment.updatePostDetail$lambda$22$lambda$21$lambda$18(postDetailFragment);
    }

    public static /* synthetic */ Unit E0(PostDetailFragment postDetailFragment) {
        return PostDetailFragment.updatePostDetail$lambda$22$lambda$21$lambda$13(postDetailFragment);
    }

    public static /* synthetic */ Unit F0(PostDetailFragment postDetailFragment) {
        return PostDetailFragment.updateOperationViewState$lambda$37$lambda$29(postDetailFragment);
    }

    public static /* synthetic */ Unit G0(PostDetailFragment postDetailFragment) {
        return PostDetailFragment.updatePostDetail$lambda$22$lambda$21$lambda$20(postDetailFragment);
    }

    public static final /* synthetic */ PostDetailViewModel access$getViewModel(PostDetailFragment postDetailFragment) {
        return postDetailFragment.getViewModel();
    }

    public static final /* synthetic */ void access$updateCommentCount(PostDetailFragment postDetailFragment, long l8) {
        postDetailFragment.updateCommentCount(l8);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void clickDownload() {
        block23: {
            var1_1 = this;
            var2_2 = this.mPostDetailBean;
            var3_3 = null;
            var4_4 = null;
            if (var2_2 != null && (var2_2 = var2_2.getMedia()) != null && (var2_2 = var2_2.getAudio()) != null) {
                var2_2 = (Audio)var2_2.get(0);
            } else {
                var5_5 = 0;
                var2_2 = null;
            }
            var6_6 = var1_1.mPostDetailBean;
            if (var6_6 != null) {
                var6_6 = var6_6.getTitle();
            } else {
                var7_7 = false;
                var6_6 = null;
            }
            var8_8 = TextUtils.isEmpty((CharSequence)var6_6);
            if (var8_8 != 0) {
                var6_6 = var1_1.mPostDetailBean;
                if (var6_6 != null) {
                    var6_6 = var6_6.getContent();
                } else {
                    var7_7 = false;
                    var6_6 = null;
                }
            }
            var9_9 = var6_6;
            var6_6 = var1_1.mPostDetailBean;
            if (var6_6 != null) {
                var8_8 = 1;
                var3_3 = PostSubjectItem.getCoverUrl$default((PostSubjectItem)var6_6, false, var8_8, null);
            } else {
                var3_3 = null;
            }
            var7_7 = TextUtils.isEmpty(var3_3);
            var10_10 = "";
            if (var7_7 && ((var3_3 = var1_1.mPostDetailBean) == null || (var3_3 = var3_3.getMedia()) == null || (var3_3 = var3_3.getCover()) == null || (var3_3 = var3_3.getUrl()) == null)) {
                var3_3 = var10_10;
            }
            var11_11 = var3_3;
            var3_3 = var1_1.mPostDetailBean;
            var3_3 = var3_3 != null ? var3_3.getSubject() : null;
            if (var3_3 != null) {
                var3_3 = var1_1.mPostDetailBean;
                if (var3_3 != null && (var3_3 = var3_3.getSubject()) != null && (var3_3 = var3_3.getResourceDetector()) != null) {
                    var3_3 = var3_3.getResourceId();
lbl42:
                    // 2 sources

                    while (true) {
                        var12_12 = var3_3;
                        break block23;
                        break;
                    }
                }
lbl45:
                // 3 sources

                while (true) {
                    var12_12 = null;
                    break block23;
                    break;
                }
            }
            ** while (var2_2 == null)
lbl49:
            // 1 sources

            var3_3 = var2_2.getUrl();
            ** while (true)
        }
        var13_13 = var2_2 != null && (var6_6 = var2_2.getUrl()) != null ? var6_6 : var10_10;
        if (var2_2 != null && (var2_2 = var2_2.getSize()) != null) {
            var5_5 = var2_2.intValue();
            var14_14 = var5_5;
            var16_15 = var2_2 = Long.valueOf(var14_14);
        } else {
            var16_15 = null;
        }
        var17_16 = (char)-1;
        var18_17 = null;
        var19_18 = null;
        var20_19 = 0L;
        var22_20 = 1;
        var23_21 = 0L;
        var25_22 = 0L;
        var27_23 = 0L;
        var29_24 = 0L;
        var31_25 = 0L;
        var33_26 = 0L;
        var35_27 = -8256;
        var36_28 = -1;
        var37_29 = "";
        var3_3 = new DownloadBean((String)var13_13, (String)var12_12, (String)var9_9, var11_11, (Long)var16_15, (String)var37_29, null, null, null, null, var20_19, 0, 0, var22_20, var23_21, var25_22, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, var27_23, 0, 0, null, null, var29_24, null, null, var31_25, 0, var33_26, null, 0, null, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, var35_27, var36_28, var17_16, null);
        var2_2 = var1_1.mPostDetailBean;
        if (var2_2 != null) {
            var2_2 = var2_2.getPostId();
        } else {
            var5_5 = 0;
            var2_2 = null;
        }
        var3_3.setPostId((String)var2_2);
        var2_2 = var1_1.mPostDetailBean;
        if (var2_2 != null && (var2_2 = var2_2.getSubject()) != null) {
            var2_2 = var2_2.getSubjectId();
        } else {
            var5_5 = 0;
            var2_2 = null;
        }
        var3_3.setSubjectId((String)var2_2);
        var2_2 = var1_1.mPostDetailBean;
        if (var2_2 != null && (var2_2 = var2_2.getSubject()) != null) {
            var2_2 = var2_2.getTitle();
        } else {
            var5_5 = 0;
            var2_2 = null;
        }
        var3_3.setSubjectName((String)var2_2);
        var16_15 = DownloadManagerApi.j.a();
        var2_2 = this.getContext();
        var6_6 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
        Intrinsics.f(var2_2, (String)var6_6);
        var37_29 = var2_2;
        var37_29 = (FragmentActivity)var2_2;
        var2_2 = var1_1.mPostDetailBean;
        var18_17 = var2_2 != null ? (var2_2 = var2_2.getOps()) : null;
        var2_2 = var1_1.mPostDetailBean;
        var19_18 = var2_2 != null && (var2_2 = var2_2.getSubject()) != null && (var2_2 = var2_2.getResourceDetector()) != null && (var2_2 = var2_2.getResourceLink()) != null ? var2_2 : var10_10;
        var2_2 = var1_1.mPostDetailBean;
        if (var2_2 != null) {
            var4_4 = var2_2.getSubject();
        }
        DownloadManagerApi.P((DownloadManagerApi)var16_15, (FragmentActivity)var37_29, (DownloadBean)var3_3, "post_audio_detail", (String)var18_17, (String)var19_18, (Subject)var4_4, null, 64, null);
        var2_2 = a.a;
        var3_3 = var1_1.mPostDetailBean;
        var4_4 = this.getPageName();
        var6_6 = var1_1.pageFrom;
        var2_2.i((PostSubjectItem)var3_3, (String)var4_4, (String)var6_6);
    }

    private final void clickLike() {
        Object object = m.a;
        int n8 = ((m)object).e() ? 1 : 0;
        if (n8 != 0) {
            Object object2;
            object = this.mPostDetailBean;
            boolean bl = false;
            Boolean bl2 = null;
            if (object != null) {
                object = ((PostSubjectItem)object).getHasLike();
                object2 = Boolean.TRUE;
                n8 = Intrinsics.c(object, object2);
            } else {
                n8 = 0;
                object = null;
            }
            object2 = this.getViewModel();
            Object object3 = this.mPostDetailBean;
            object3 = object3 != null ? ((PostSubjectItem)object3).getPostId() : null;
            ((PostDetailViewModel)object2).G((String)object3, n8);
            object = a.a;
            object2 = this.mPostDetailBean;
            if (object2 != null) {
                bl2 = ((PostSubjectItem)object2).getHasLike();
                object3 = Boolean.TRUE;
                bl = Intrinsics.c(bl2, object3);
            }
            object3 = this.getPageName();
            String string2 = this.pageFrom;
            ((a)object).p((PostSubjectItem)object2, bl, (String)object3, string2);
        } else {
            object = uh.b.a;
            int n9 = com.tn.lib.widget.R$string.no_network_tips;
            ((b$a)object).d(n9);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void doShare() {
        boolean bl;
        PostDetailFragment postDetailFragment = this;
        Object object = this.getMLoginApi();
        Object object2 = null;
        if (object != null) {
            object = object.i();
        } else {
            bl = false;
            object = null;
        }
        Object object3 = object != null ? ((UserInfo)object).getUserId() : null;
        if (object3 != null && (bl = Intrinsics.c(object = ((UserInfo)object).getUserId(), object3 = (object3 = postDetailFragment.mPostDetailBean) != null && (object3 = ((PostSubjectItem)object3).getUser()) != null ? ((User)object3).getUserId() : null))) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        boolean bl2 = bl;
        object3 = ShareDialogFragment.s;
        PostType postType = PostType.POST_TYPE;
        object = postDetailFragment.mPostDetailBean;
        Object object4 = object != null ? (object = ((PostSubjectItem)object).getPostId()) : null;
        object = postDetailFragment.mPostDetailBean;
        Object object5 = object != null && (object = ((PostSubjectItem)object).getUser()) != null ? (object = ((User)object).getUserId()) : null;
        String string2 = ReportType.POST.getValue();
        object = postDetailFragment.mPostDetailBean;
        if (object != null) {
            object2 = ((PostSubjectItem)object).getTitle();
        }
        String string3 = postDetailFragment.tranOps;
        object = ShareDialogFragment$a.b((ShareDialogFragment$a)object3, postType, (String)object4, (String)object5, string2, (String)object2, "", false, bl2, false, "postdetail", string3, null, 2304, null);
        object2 = new PostDetailFragment$b(postDetailFragment);
        ((ShareDialogFragment)object).G0((com.transsion.share.share.a)object2);
        object2 = this.getChildFragmentManager();
        ((DialogFragment)object).show((FragmentManager)object2, "share");
        object = a.a;
        object2 = postDetailFragment.mPostDetailBean;
        object3 = this.getPageName();
        String string4 = postDetailFragment.pageFrom;
        ((a)object).A((PostSubjectItem)object2, (String)object3, string4);
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi)this.mLoginApi$delegate.getValue();
    }

    private final String getPageName() {
        return PAGE_NAME;
    }

    private final PostDetailViewModel getViewModel() {
        return (PostDetailViewModel)this.viewModel$delegate.getValue();
    }

    private final void initView() {
        Object object;
        Object object2;
        Object object3;
        int n8;
        PostDetailFragment postDetailFragment = this;
        Object object4 = new PostDetailFragment$c(this);
        this.onCommentCountChangedListener = object4;
        object4 = (q)this.getMViewBinding();
        Object object5 = "";
        if (object4 != null && (object4 = ((q)object4).f) != null) {
            ((TitleLayout)object4).setTitleText((String)object5);
            n8 = R$drawable.ic_post_negative_feedback;
            object3 = new s2(this);
            ((TitleLayout)object4).setRightView(n8, (View.OnClickListener)object3);
            object4 = ((TitleLayout)object4).getRightImageView();
            if (object4 != null) {
                float f9 = 32.0f;
                n8 = a0.a(f9);
                float f10 = 4.0f;
                int n9 = a0.a(f10);
                float f11 = 8.0f;
                int n10 = a0.a(f11);
                object2 = ((View)object4).getLayoutParams();
                boolean bl = object2 instanceof ConstraintLayout$b;
                object2 = bl ? (ConstraintLayout$b)object2 : null;
                if (object2 != null) {
                    ((ViewGroup.MarginLayoutParams)object2).width = n8;
                    ((ViewGroup.MarginLayoutParams)object2).height = n8;
                    ((ViewGroup.MarginLayoutParams)object2).setMarginEnd(n10);
                } else {
                    object2 = ((View)object4).getLayoutParams();
                }
                ((View)object4).setLayoutParams((ViewGroup.LayoutParams)object2);
                object = ImageView.ScaleType.CENTER_INSIDE;
                ((ImageView)object4).setScaleType((ImageView.ScaleType)((Object)object));
                ((View)object4).setPadding(n9, n9, n9, n9);
            }
        }
        object4 = this.getChildFragmentManager();
        Intrinsics.g(object4, "getChildFragmentManager(...)");
        object4 = ((FragmentManager)object4).p();
        Intrinsics.g(object4, "beginTransaction()");
        object3 = CommentFragment.O;
        String string2 = postDetailFragment.postId;
        object2 = CommentTopicType.POST.getValue();
        object = postDetailFragment.mPostDetailBean;
        long l8 = object != null && (object = ((PostSubjectItem)object).getStat()) != null && (object = ((Stat)object).getCommentCount()) != null ? (Long)object : 0L;
        object = postDetailFragment.commentId;
        Object object6 = object == null ? object5 : object;
        String string3 = postDetailFragment.pageFrom;
        int n11 = 8072;
        boolean bl = true;
        object5 = CommentFragment$a.b((CommentFragment$a)object3, string2, (String)object2, l8, false, bl, (String)object6, string3, null, null, null, null, null, null, n11, null);
        n8 = R$id.fl_comment_container;
        ((w)object4).s(n8, (Fragment)object5);
        postDetailFragment.commentFragment = object5;
        ((w)object4).i();
        object4 = postDetailFragment.commentFragment;
        if (object4 != null) {
            object5 = postDetailFragment.onCommentCountChangedListener;
            ((CommentFragment)object4).b1((CommentFragment$b)object5);
        }
        if ((object4 = (q)this.getMViewBinding()) != null && (object4 = ((q)object4).g) != null) {
            object5 = new t2(postDetailFragment);
            ((View)object4).setOnClickListener((View.OnClickListener)object5);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final void initView$lambda$6$lambda$3(PostDetailFragment postDetailFragment, View object) {
        object = c.a;
        int n8 = R$drawable.ic_post_negative_feedback;
        long l8 = 500L;
        boolean bl = ((c)object).a(n8, l8);
        if (bl) {
            return;
        }
        String string2 = postDetailFragment.postId;
        if (string2 == null) {
            return;
        }
        object = postDetailFragment.mPostDetailBean;
        if (object == null || (object = ((PostSubjectItem)object).getUser()) == null || (object = ((User)object).getUserId()) == null) {
            object = "";
        }
        Object object2 = object;
        object = a.a;
        Object object3 = postDetailFragment.mPostDetailBean;
        Object object4 = postDetailFragment.getPageName();
        Object object5 = postDetailFragment.pageFrom;
        ((a)object).l((PostSubjectItem)object3, (String)object4, (String)object5);
        object3 = NegativeFeedbackHelper.a;
        object4 = postDetailFragment.requireContext();
        Intrinsics.g(object4, "requireContext(...)");
        object = postDetailFragment.getViewLifecycleOwner();
        Intrinsics.g(object, "getViewLifecycleOwner(...)");
        object5 = v.a((u)object);
        String string3 = postDetailFragment.getPageName();
        p2 p22 = new p2(postDetailFragment);
        ((NegativeFeedbackHelper)object3).k(string2, (String)object2, (Context)object4, (n0)object5, string3, p22);
    }

    private static final Unit initView$lambda$6$lambda$3$lambda$2(PostDetailFragment postDetailFragment) {
        postDetailFragment.mNeedDeleteOnExit = true;
        return Unit.a;
    }

    private static final void initView$lambda$9(PostDetailFragment fragment, View view) {
        fragment = ((PostDetailFragment)fragment).commentFragment;
        if (fragment != null) {
            ((CommentFragment)fragment).d1(null);
        }
    }

    private static final Unit initViewModel$lambda$26$lambda$23(PostDetailFragment postDetailFragment, PostSubjectItem postSubjectItem) {
        if (postSubjectItem == null) {
            PageStatusFragment.showEmptyView$default(postDetailFragment, false, 1, null);
            return Unit.a;
        }
        postDetailFragment.showContentView();
        postDetailFragment.mPostDetailBean = postSubjectItem;
        String string2 = postDetailFragment.tranOps;
        postSubjectItem.setTran_ops(string2);
        postDetailFragment.updatePostDetail();
        return Unit.a;
    }

    private static final Unit initViewModel$lambda$26$lambda$25(PostDetailFragment object, String object2) {
        Object object3 = "0";
        boolean bl = TextUtils.equals((CharSequence)object3, (CharSequence)object2);
        if (bl) {
            object2 = ((PostDetailFragment)object).postId;
            if (object2 != null) {
                object3 = ty.b.a.a();
                ((ty.b)object3).e((String)object2);
            }
            if ((object = ((Fragment)object).getActivity()) != null) {
                ((Activity)object).finish();
            }
        } else {
            object2 = uh.b.a;
            if ((object = ((Fragment)object).getActivity()) != null) {
                int n8 = R$string.delete_post_failed;
                object = ((Context)object).getString(n8);
            } else {
                object = null;
            }
            ((b$a)object2).e((CharSequence)object);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit j0(PostDetailFragment postDetailFragment, LikeEvent likeEvent) {
        return PostDetailFragment.observeLike$lambda$28(postDetailFragment, likeEvent);
    }

    public static /* synthetic */ Unit k0(PostDetailFragment postDetailFragment) {
        return PostDetailFragment.updateOperationViewState$lambda$37$lambda$31(postDetailFragment);
    }

    public static /* synthetic */ Unit l0(PostDetailFragment postDetailFragment) {
        return PostDetailFragment.updateOperationViewState$lambda$37$lambda$32(postDetailFragment);
    }

    private final void loadData() {
        Object object;
        Object object2 = this.mPostDetailBean;
        if (object2 != null) {
            if (object2 != null) {
                object = this.tranOps;
                ((PostSubjectItem)object2).setTran_ops((String)object);
            }
            this.updatePostDetail();
            object2 = this.getActivity();
            object = "null cannot be cast to non-null type com.transsion.postdetail.ui.activity.PostDetailActivity";
            Intrinsics.f(object2, (String)object);
            object2 = (PostDetailActivity)object2;
            ((BaseNewActivity)object2).x0();
        } else {
            object2 = this.getViewModel();
            object = this.postId;
            if (object == null) {
                object = "";
            }
            ((PostDetailViewModel)object2).x((String)object);
        }
        object2 = (q)this.getMViewBinding();
        if (object2 != null && (object2 = ((q)object2).e) != null) {
            object = new e3(this);
            long l8 = 500L;
            ((View)object2).postDelayed((Runnable)object, l8);
        }
    }

    private static final void loadData$lambda$12(PostDetailFragment object) {
        int n8;
        String string2 = ((PostDetailFragment)object).commentId;
        if (string2 != null && (n8 = string2.length()) != 0 && (object = (q)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((q)object).b) != null) {
            n8 = 0;
            string2 = null;
            boolean bl = true;
            ((AppBarLayout)object).setExpanded(false, bl);
        }
    }

    private final void localLogPause() {
        long l8 = SystemClock.elapsedRealtime();
        Object object = this.getLogViewConfig();
        long l9 = object != null ? ((hj.b)object).h() : 0L;
        l8 -= l9;
        object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            String string2 = "post_duration";
            String string3 = String.valueOf(l8);
            string3 = ((HashMap)object).put(string2, string3);
        }
    }

    public static /* synthetic */ Unit m0(PostDetailFragment postDetailFragment) {
        return PostDetailFragment.updateOperationViewState$lambda$37$lambda$30(postDetailFragment);
    }

    private static final ILoginApi mLoginApi_delegate$lambda$0() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    public static /* synthetic */ Unit n0(PostDetailFragment postDetailFragment) {
        return PostDetailFragment.updatePostDetail$lambda$22$lambda$21$lambda$17(postDetailFragment);
    }

    public static final PostDetailFragment newInstance(String string2, boolean bl, String string3, PostSubjectItem postSubjectItem, String string4, String string5) {
        return Companion.a(string2, bl, string3, postSubjectItem, string4, string5);
    }

    public static /* synthetic */ Unit o0(PostDetailFragment postDetailFragment) {
        return PostDetailFragment.updateOperationViewState$lambda$37$lambda$36(postDetailFragment);
    }

    private final void observeLike() {
        r2 r22 = new r2(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = LikeEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, r22);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit observeLike$lambda$28(PostDetailFragment object, LikeEvent object2) {
        Throwable throwable2;
        block13: {
            boolean bl;
            Long l8;
            Object object3;
            block12: {
                block11: {
                    object3 = "value";
                    Intrinsics.h(object2, (String)object3);
                    try {
                        object3 = Result.Companion;
                        object3 = ((PostDetailFragment)object).mPostDetailBean;
                        l8 = null;
                        if (object3 == null) break block11;
                        object3 = ((PostSubjectItem)object3).getPostId();
                        break block12;
                    }
                    catch (Throwable throwable2) {
                        break block13;
                    }
                }
                bl = false;
                object3 = null;
            }
            Object object4 = ((LikeEvent)object2).getSubjectId();
            bl = TextUtils.equals((CharSequence)object3, (CharSequence)object4);
            if (!bl) {
                return Unit.a;
            }
            object3 = ((PostDetailFragment)object).mPostDetailBean;
            if (object3 != null) {
                boolean bl2 = ((LikeEvent)object2).getLike();
                object4 = bl2;
                ((PostSubjectItem)object3).setHasLike((Boolean)object4);
            }
            boolean bl3 = ((LikeEvent)object2).getLike();
            long l9 = 1L;
            if (bl3) {
                object2 = ((PostDetailFragment)object).mPostDetailBean;
                if (object2 != null && (object2 = ((PostSubjectItem)object2).getStat()) != null) {
                    object3 = ((PostDetailFragment)object).mPostDetailBean;
                    if (object3 != null && (object3 = ((PostSubjectItem)object3).getStat()) != null && (object3 = ((Stat)object3).getLikeCount()) != null) {
                        long l10 = (Long)object3 + l9;
                        l8 = l10;
                    }
                    ((Stat)object2).setLikeCount(l8);
                }
            } else {
                object2 = ((PostDetailFragment)object).mPostDetailBean;
                if (object2 != null && (object2 = ((PostSubjectItem)object2).getStat()) != null) {
                    object3 = ((PostDetailFragment)object).mPostDetailBean;
                    if (object3 != null && (object3 = ((PostSubjectItem)object3).getStat()) != null && (object3 = ((Stat)object3).getLikeCount()) != null) {
                        long l11 = (Long)object3 - l9;
                        l8 = l11;
                    }
                    ((Stat)object2).setLikeCount(l8);
                }
            }
            ((PostDetailFragment)object).updateOperationViewState();
            object = Unit.a;
            Result.constructor-impl(object);
            return Unit.a;
        }
        object2 = Result.Companion;
        Object object5 = ResultKt.a(throwable2);
        Result.constructor-impl(object5);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void onDownloadClick(PostSubjectItem postSubjectItem) {
        Object object = a.a;
        String string2 = this.getPageName();
        String string3 = this.pageFrom;
        ((a)object).i(postSubjectItem, string2, string3);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        if (n8 >= n9) {
            object = PostSaveHelper.a;
            ((PostSaveHelper)object).b(postSubjectItem);
            return;
        }
        object = this.getContext();
        if (object == null) {
            object = Utils.a();
        }
        if ((n8 = androidx.core.content.b.checkSelfPermission((Context)object, string2 = "android.permission.WRITE_EXTERNAL_STORAGE")) == 0) {
            object = this.getContext();
            if (object == null) {
                object = Utils.a();
            }
            if ((n8 = androidx.core.content.b.checkSelfPermission((Context)object, string2 = "android.permission.READ_EXTERNAL_STORAGE")) == 0) {
                object = PostSaveHelper.a;
                ((PostSaveHelper)object).b(postSubjectItem);
                return;
            }
        }
        this.requestPermission();
    }

    public static /* synthetic */ Unit p0(PostDetailFragment postDetailFragment, PostSubjectItem postSubjectItem) {
        return PostDetailFragment.initViewModel$lambda$26$lambda$23(postDetailFragment, postSubjectItem);
    }

    public static /* synthetic */ void q0(PostDetailFragment postDetailFragment) {
        PostDetailFragment.loadData$lambda$12(postDetailFragment);
    }

    public static /* synthetic */ Unit r0(PostDetailFragment postDetailFragment) {
        return PostDetailFragment.updatePostDetail$lambda$22$lambda$21$lambda$15(postDetailFragment);
    }

    private final void requestPermission() {
        String[] stringArray = new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};
        int n8 = FileHelper.a.l();
        this.requestPermissions(stringArray, n8);
    }

    public static /* synthetic */ Unit s0(PostDetailFragment postDetailFragment) {
        return PostDetailFragment.updateOperationViewState$lambda$37$lambda$34(postDetailFragment);
    }

    private final void setPTParams(PostSubjectItem object) {
        Object object2;
        Object object3;
        Object object4;
        boolean bl;
        Object object5 = this.getLogViewConfig();
        if (object5 != null) {
            bl = true;
            ((hj.b)object5).k(bl);
        }
        if ((object5 = this.getLogViewConfig()) != null) {
            object4 = ((PostSubjectItem)object).getRec_ops();
            ((hj.b)object5).n((String)object4);
        }
        object5 = ((PostSubjectItem)object).getPostId();
        boolean bl2 = TextUtils.isEmpty((CharSequence)object5);
        object4 = "";
        if (!bl2 && (object5 = this.getLogViewConfig()) != null && (object5 = ((hj.b)object5).g()) != null) {
            object3 = ((PostSubjectItem)object).getPostId();
            if (object3 == null) {
                object3 = object4;
            }
            object2 = "post_id";
            object5.put(object2, object3);
        }
        object5 = ((PostSubjectItem)object).getMedia();
        object3 = null;
        if (object5 != null) {
            object5 = ((Media)object5).getMediaType();
        } else {
            bl2 = false;
            object5 = null;
        }
        bl2 = TextUtils.isEmpty((CharSequence)object5);
        if (!bl2 && (object5 = this.getLogViewConfig()) != null && (object5 = ((hj.b)object5).g()) != null) {
            object2 = ((PostSubjectItem)object).getMedia();
            if (object2 != null && (object2 = ((Media)object2).getMediaType()) != null) {
                object4 = object2;
            }
            object2 = "post_media_type";
            object5.put(object2, object4);
        }
        if ((object5 = this.getLogViewConfig()) != null && (object5 = ((hj.b)object5).g()) != null) {
            object4 = ((PostSubjectItem)object).getSubject();
            if (object4 != null) {
                object4 = ((Subject)object4).getSubjectId();
            } else {
                bl = false;
                object4 = null;
            }
            object2 = "subject_id";
            object5.put(object2, object4);
        }
        if ((object5 = this.getLogViewConfig()) != null && (object5 = ((hj.b)object5).g()) != null) {
            if ((object = ((PostSubjectItem)object).getSubject()) != null) {
                object3 = ((Subject)object).getHasResource();
            }
            object = String.valueOf(object3);
            object4 = "has_resource";
            object5.put(object4, object);
        }
    }

    private final void showCommentsDialog() {
        PostSubjectItem postSubjectItem;
        Object object = this.commentFragment;
        if (object != null) {
            postSubjectItem = null;
            ((CommentFragment)object).d1(null);
        }
        object = a.a;
        postSubjectItem = this.mPostDetailBean;
        String string2 = this.getPageName();
        String string3 = this.pageFrom;
        ((a)object).e(postSubjectItem, string2, string3);
    }

    private final void showSettingDialog() {
        Object object = Utils.a();
        int n8 = com.transsion.ninegridview.R$string.system_settings;
        object = ((Context)object).getString(n8);
        Object object2 = new StringBuilder();
        Object object3 = "\"";
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append((String)object3);
        object = ((StringBuilder)object2).toString();
        object2 = Utils.a();
        int n9 = com.transsion.baseui.R$string.base_app_name;
        object2 = ((Context)object2).getString(n9);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object3);
        stringBuilder.append((String)object2);
        stringBuilder.append((String)object3);
        object2 = stringBuilder.toString();
        object3 = Utils.a();
        n9 = com.transsion.ninegridview.R$string.permission_deny_down_tip;
        Object[] objectArray = new Object[]{object2, object};
        object = ((Context)object3).getString(n9, objectArray);
        object2 = "getString(...)";
        Intrinsics.g(object, (String)object2);
        object3 = new TRDialog$a();
        object = ((TRDialog$a)object3).g((String)object);
        object3 = Utils.a();
        n9 = com.transsion.ninegridview.R$string.cancel;
        object3 = ((Context)object3).getString(n9);
        Intrinsics.g(object3, (String)object2);
        object = ((TRDialog$a)object).e((String)object3);
        object3 = Utils.a();
        n9 = com.transsion.ninegridview.R$string.system_settings;
        object3 = ((Context)object3).getString(n9);
        Intrinsics.g(object3, (String)object2);
        object = ((TRDialog$a)object).j((String)object3).f(this).a();
        object2 = this.getChildFragmentManager();
        ((DialogFragment)object).show((FragmentManager)object2, "settings");
    }

    public static /* synthetic */ Unit t0(PostDetailFragment postDetailFragment) {
        return PostDetailFragment.updatePostDetail$lambda$22$lambda$21$lambda$14(postDetailFragment);
    }

    public static /* synthetic */ Unit u0(PostDetailFragment postDetailFragment) {
        return PostDetailFragment.updatePostDetail$lambda$22$lambda$21$lambda$19(postDetailFragment);
    }

    private final void updateCommentCount(long l8) {
        Object object;
        int n8 = 1;
        Object object2 = (q)this.getMViewBinding();
        if (object2 != null && (object2 = ((q)object2).h) != null) {
            Object object3 = StringCompanionObject.a;
            int n9 = R$string.comments;
            object3 = this.getString(n9);
            Intrinsics.g(object3, "getString(...)");
            String string2 = j.a(l8);
            Object[] objectArray = new Object[n8];
            objectArray[0] = string2;
            object = Arrays.copyOf(objectArray, n8);
            object = String.format((String)object3, object);
            object3 = "format(...)";
            Intrinsics.g(object, (String)object3);
            ((TextView)object2).setText((CharSequence)object);
        }
        if ((object = (q)this.getMViewBinding()) != null && (object = object.e) != null) {
            object.setCommentCount(l8);
        }
    }

    private final void updateOperationViewState() {
        q q8 = (q)this.getMViewBinding();
        if (q8 != null) {
            PostDetailItemView postDetailItemView = q8.e;
            u2 u22 = new u2(this);
            postDetailItemView.setOnNegativeFeedbackClick(u22);
            PostDetailItemView postDetailItemView2 = q8.e;
            PostSubjectItem postSubjectItem = this.mPostDetailBean;
            v2 v22 = new v2(this);
            w2 w22 = new w2(this);
            x2 x22 = new x2(this);
            y2 y22 = new y2(this);
            z2 z22 = new z2(this);
            b3 b32 = new b3(this);
            c3 c32 = new c3(this);
            int n8 = 256;
            PostBaseItemView.setBottomBarClick$default(postDetailItemView2, postSubjectItem, v22, w22, x22, y22, z22, b32, c32, null, n8, null);
        }
    }

    private static final Unit updateOperationViewState$lambda$37$lambda$29(PostDetailFragment object) {
        a a9 = a.a;
        PostSubjectItem postSubjectItem = ((PostDetailFragment)object).mPostDetailBean;
        String string2 = ((PostDetailFragment)object).getPageName();
        object = ((PostDetailFragment)object).pageFrom;
        a9.l(postSubjectItem, string2, (String)object);
        return Unit.a;
    }

    private static final Unit updateOperationViewState$lambda$37$lambda$30(PostDetailFragment postDetailFragment) {
        postDetailFragment.clickLike();
        return Unit.a;
    }

    private static final Unit updateOperationViewState$lambda$37$lambda$31(PostDetailFragment postDetailFragment) {
        postDetailFragment.showCommentsDialog();
        return Unit.a;
    }

    private static final Unit updateOperationViewState$lambda$37$lambda$32(PostDetailFragment postDetailFragment) {
        postDetailFragment.doShare();
        return Unit.a;
    }

    private static final Unit updateOperationViewState$lambda$37$lambda$33(PostDetailFragment postDetailFragment) {
        PostSubjectItem postSubjectItem = postDetailFragment.mPostDetailBean;
        postDetailFragment.openSubjectDetail(postSubjectItem);
        return Unit.a;
    }

    private static final Unit updateOperationViewState$lambda$37$lambda$34(PostDetailFragment postDetailFragment) {
        PostSubjectItem postSubjectItem = postDetailFragment.mPostDetailBean;
        postDetailFragment.openRoomDetail(postSubjectItem);
        return Unit.a;
    }

    private static final Unit updateOperationViewState$lambda$37$lambda$35(PostDetailFragment postDetailFragment) {
        PostSubjectItem postSubjectItem = postDetailFragment.mPostDetailBean;
        postDetailFragment.onDownloadClick(postSubjectItem);
        return Unit.a;
    }

    private static final Unit updateOperationViewState$lambda$37$lambda$36(PostDetailFragment postDetailFragment) {
        PostSubjectItem postSubjectItem = postDetailFragment.mPostDetailBean;
        postDetailFragment.openUserCenter(postSubjectItem);
        return Unit.a;
    }

    private final void updatePostDetail() {
        PostSubjectItem postSubjectItem = this.mPostDetailBean;
        if (postSubjectItem != null) {
            q q8 = (q)this.getMViewBinding();
            if (q8 != null) {
                Object object;
                Object object2 = this.commentFragment;
                if (object2 != null) {
                    object = postSubjectItem.getStat();
                    long l8 = object != null && (object = ((Stat)object).getCommentCount()) != null ? (Long)object : 0L;
                    ((CommentFragment)object2).updateCommentCount(l8);
                }
                object2 = q8.e;
                boolean bl = true;
                ((PostBaseItemView)object2).setIsDetail(bl);
                object2 = q8.e;
                Object object3 = this.pageFrom;
                ((PostBaseItemView)object2).setPage(PAGE_NAME, (String)object3);
                object2 = q8.e;
                object = new a3(this);
                ((PostBaseItemView)object2).setOnNegativeFeedbackClick((Function0)object);
                q8.e.setData(postSubjectItem);
                q8 = (q)this.getMViewBinding();
                if (q8 != null && (object2 = q8.e) != null) {
                    object = this.mPostDetailBean;
                    object3 = new f3(this);
                    g3 g32 = new g3(this);
                    h3 h32 = new h3(this);
                    i3 i32 = new i3(this);
                    j3 j32 = new j3(this);
                    k3 k32 = new k3(this);
                    l3 l32 = new l3(this);
                    int n8 = 256;
                    PostBaseItemView.setBottomBarClick$default((PostBaseItemView)object2, (PostSubjectItem)object, (Function0)object3, g32, h32, i32, j32, k32, l32, null, n8, null);
                }
            }
            this.setPTParams(postSubjectItem);
        }
    }

    private static final Unit updatePostDetail$lambda$22$lambda$21$lambda$13(PostDetailFragment object) {
        a a9 = a.a;
        PostSubjectItem postSubjectItem = ((PostDetailFragment)object).mPostDetailBean;
        String string2 = ((PostDetailFragment)object).getPageName();
        object = ((PostDetailFragment)object).pageFrom;
        a9.l(postSubjectItem, string2, (String)object);
        return Unit.a;
    }

    private static final Unit updatePostDetail$lambda$22$lambda$21$lambda$14(PostDetailFragment postDetailFragment) {
        postDetailFragment.clickLike();
        return Unit.a;
    }

    private static final Unit updatePostDetail$lambda$22$lambda$21$lambda$15(PostDetailFragment postDetailFragment) {
        postDetailFragment.showCommentsDialog();
        return Unit.a;
    }

    private static final Unit updatePostDetail$lambda$22$lambda$21$lambda$16(PostDetailFragment postDetailFragment) {
        postDetailFragment.doShare();
        return Unit.a;
    }

    private static final Unit updatePostDetail$lambda$22$lambda$21$lambda$17(PostDetailFragment postDetailFragment) {
        PostSubjectItem postSubjectItem = postDetailFragment.mPostDetailBean;
        postDetailFragment.openSubjectDetail(postSubjectItem);
        return Unit.a;
    }

    private static final Unit updatePostDetail$lambda$22$lambda$21$lambda$18(PostDetailFragment postDetailFragment) {
        PostSubjectItem postSubjectItem = postDetailFragment.mPostDetailBean;
        postDetailFragment.openRoomDetail(postSubjectItem);
        return Unit.a;
    }

    private static final Unit updatePostDetail$lambda$22$lambda$21$lambda$19(PostDetailFragment postDetailFragment) {
        PostSubjectItem postSubjectItem = postDetailFragment.mPostDetailBean;
        postDetailFragment.onDownloadClick(postSubjectItem);
        return Unit.a;
    }

    private static final Unit updatePostDetail$lambda$22$lambda$21$lambda$20(PostDetailFragment postDetailFragment) {
        PostSubjectItem postSubjectItem = postDetailFragment.mPostDetailBean;
        postDetailFragment.openUserCenter(postSubjectItem);
        return Unit.a;
    }

    public static /* synthetic */ Unit v0(PostDetailFragment postDetailFragment) {
        return PostDetailFragment.updateOperationViewState$lambda$37$lambda$33(postDetailFragment);
    }

    public static /* synthetic */ ILoginApi w0() {
        return PostDetailFragment.mLoginApi_delegate$lambda$0();
    }

    public static /* synthetic */ Unit x0(PostDetailFragment postDetailFragment, String string2) {
        return PostDetailFragment.initViewModel$lambda$26$lambda$25(postDetailFragment, string2);
    }

    public static /* synthetic */ void y0(PostDetailFragment postDetailFragment, View view) {
        PostDetailFragment.initView$lambda$9(postDetailFragment, view);
    }

    public static /* synthetic */ void z0(PostDetailFragment postDetailFragment, View view) {
        PostDetailFragment.initView$lambda$6$lambda$3(postDetailFragment, view);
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

    public q getViewBinding(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = q.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initListener() {
    }

    public void initViewData() {
        this.initView();
        this.loadData();
        Object object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            String string2 = "page_from";
            String string3 = this.pageFrom;
            object = ((HashMap)object).put(string2, string3);
        }
    }

    public void initViewModel() {
        Object object = this.getViewModel();
        Object object2 = ((PostDetailViewModel)object).A();
        Object object3 = new m3(this);
        PostDetailFragment$d postDetailFragment$d = new PostDetailFragment$d((Function1)object3);
        ((LiveData)object2).j(this, postDetailFragment$d);
        object = ((PostDetailViewModel)object).t();
        object2 = new q2(this);
        object3 = new PostDetailFragment$d((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
        this.observeLike();
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b(PAGE_NAME, false, 2, null);
        return b9;
    }

    public void onDestroy() {
        boolean bl;
        super.onDestroy();
        Object object = this.mGifPlayerManager;
        if (object != null) {
            ((com.transsion.ninegridview.a)object).f();
        }
        if ((bl = this.mNeedDeleteOnExit) && (object = this.postId) != null) {
            ty.b b9 = ty.b.a.a();
            b9.e((String)object);
        }
    }

    public void onLeftButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
    }

    public void onPause() {
        this.localLogPause();
        super.onPause();
        com.transsion.ninegridview.a a9 = this.mGifPlayerManager;
        if (a9 != null) {
            a9.k();
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public void onRequestPermissionsResult(int n8, String[] object, int[] nArray) {
        Object object2;
        Intrinsics.h(object, "permissions");
        String string2 = "grantResults";
        Intrinsics.h(nArray, string2);
        super.onRequestPermissionsResult(n8, (String[])object, nArray);
        object = FileHelper.a;
        int n9 = ((FileHelper)object).l();
        if (n8 != n9) return;
        n8 = nArray.length;
        n9 = 1;
        if (n8 > n9) {
            object2 = null;
            n8 = nArray[0];
            if (n8 == 0 && (n8 = nArray[n9]) == 0) {
                object2 = PostSaveHelper.a;
                object = this.mPostDetailBean;
                ((PostSaveHelper)object2).b((PostSubjectItem)object);
                return;
            }
        }
        object2 = this.getActivity();
        Intrinsics.f(object2, "null cannot be cast to non-null type android.app.Activity");
        object = "android.permission.WRITE_EXTERNAL_STORAGE";
        n8 = ActivityCompat.j((Activity)object2, (String)object) ? 1 : 0;
        if (n8 != 0) return;
        this.showSettingDialog();
    }

    public void onResume() {
        String string2;
        boolean bl;
        super.onResume();
        Object object = this.mGifPlayerManager;
        if (object != null) {
            ((com.transsion.ninegridview.a)object).l();
        }
        if ((object = NegativeFeedbackHelper.a.f()) != null && (bl = Intrinsics.c(object, string2 = this.postId))) {
            this.mNeedDeleteOnExit = bl = true;
        }
    }

    public void onRightButtonClick(TRDialog object) {
        Intrinsics.h(object, "dialog");
        object = b.a;
        FragmentActivity fragmentActivity = this.getActivity();
        Intrinsics.f(fragmentActivity, "null cannot be cast to non-null type android.app.Activity");
        ((b)object).a(fragmentActivity, 101);
    }

    public final void openRoomDetail(PostSubjectItem object) {
        Object object2 = hh.b.b.a().c();
        int n8 = 0;
        Object object3 = new Object[]{};
        object3 = (IRoomApi)TheRouter.d(IRoomApi.class, (Object[])object3);
        String string2 = null;
        if (object3 != null) {
            object3 = object3.d();
        } else {
            n8 = 0;
            object3 = null;
        }
        boolean bl = TextUtils.equals((CharSequence)object2, (CharSequence)object3);
        if (bl) {
            object = this.requireActivity();
            ((Activity)object).finish();
        } else if (object != null && (object = ((PostSubjectItem)object).getGroup()) != null && (object = ((Group)object).getGroupId()) != null) {
            object2 = TheRouter.c("/room/detail");
            object3 = "id";
            object = ((Navigator)object2).K((String)object3, (String)object);
            object2 = this.requireContext();
            n8 = 2;
            Navigator.x((Navigator)object, (Context)object2, null, n8, null);
        }
        object = a.a;
        object2 = this.mPostDetailBean;
        object3 = this.getPageName();
        string2 = this.pageFrom;
        ((a)object).m((PostSubjectItem)object2, (String)object3, string2);
    }

    public final void openSubjectDetail(PostSubjectItem object) {
        boolean bl;
        Object object2 = hh.b.b.a().c();
        int n8 = 0;
        Object object3 = new Object[]{};
        object3 = (IMovieDetailService)TheRouter.d(IMovieDetailService.class, (Object[])object3);
        String string2 = null;
        if (object3 != null) {
            object3 = object3.d();
        } else {
            n8 = 0;
            object3 = null;
        }
        n8 = TextUtils.equals((CharSequence)object2, (CharSequence)object3);
        if (n8 == 0 && (n8 = TextUtils.equals((CharSequence)object2, (CharSequence)(object3 = "StreamDetailActivity"))) == 0 && !(bl = TextUtils.equals((CharSequence)object2, (CharSequence)(object3 = "MusicDetailActivity")))) {
            if (object != null && (object = ((PostSubjectItem)object).getSubject()) != null) {
                object2 = TheRouter.c("/movie/detail");
                object3 = ((Subject)object).getSubjectType();
                if (object3 != null) {
                    n8 = (Integer)object3;
                } else {
                    object3 = SubjectType.MOVIE;
                    n8 = ((SubjectType)((Object)object3)).getValue();
                }
                object2 = ((Navigator)object2).F("subject_type", n8);
                String string3 = ((Subject)object).getSubjectId();
                object2 = ((Navigator)object2).K("id", string3);
                object3 = "ops";
                object = ((Subject)object).getOps();
                object = ((Navigator)object2).K((String)object3, (String)object);
                object2 = this.requireContext();
                n8 = 2;
                Navigator.x((Navigator)object, (Context)object2, null, n8, null);
            }
        } else {
            object = this.requireActivity();
            ((Activity)object).finish();
        }
        object = a.a;
        object2 = this.mPostDetailBean;
        object3 = this.getPageName();
        string2 = this.pageFrom;
        ((a)object).C((PostSubjectItem)object2, (String)object3, string2);
    }

    public final void openUserCenter(PostSubjectItem object) {
        if (object != null && (object = ((PostSubjectItem)object).getUser()) != null) {
            Object object2 = new UserInfo();
            String string2 = ((User)object).getUserId();
            ((UserInfo)object2).setUserId(string2);
            string2 = ((User)object).getAvatar();
            ((UserInfo)object2).setAvatar(string2);
            string2 = ((User)object).getUsername();
            ((UserInfo)object2).setUsername(string2);
            object = ((User)object).getNickname();
            ((UserInfo)object2).setNickname((String)object);
            object = TheRouter.c("/profile/user_profile");
            string2 = "userId";
            object2 = ((UserInfo)object2).getUserId();
            object = ((Navigator)object).K(string2, (String)object2);
            object2 = this.requireContext();
            int n8 = 2;
            Navigator.x((Navigator)object, (Context)object2, null, n8, null);
        }
    }

    public void receiveArguments() {
        boolean bl;
        String string2;
        super.receiveArguments();
        Object object = this.getArguments();
        Object object2 = null;
        if (object != null) {
            string2 = "id";
            object = ((BaseBundle)object).getString(string2);
        } else {
            bl = false;
            object = null;
        }
        this.postId = object;
        object = this.getArguments();
        if (object != null) {
            string2 = "from_comment";
            bl = ((BaseBundle)object).getBoolean(string2);
        } else {
            bl = false;
            object = null;
        }
        this.fromComment = bl;
        object = this.getArguments();
        if (object != null) {
            string2 = "rec_ops";
            object = ((BaseBundle)object).getString(string2);
        } else {
            bl = false;
            object = null;
        }
        this.tranOps = object;
        object = this.getArguments();
        if (object != null) {
            string2 = "page_from";
            object = ((BaseBundle)object).getString(string2);
        } else {
            bl = false;
            object = null;
        }
        this.pageFrom = object;
        object = this.getArguments();
        if (object != null) {
            string2 = "comment_id";
            object = ((BaseBundle)object).getString(string2);
        } else {
            bl = false;
            object = null;
        }
        this.commentId = object;
        object = this.getArguments();
        if (object != null && (object = ((Bundle)object).getSerializable(string2 = "item_object")) != null) {
            object2 = object;
            object2 = (PostSubjectItem)object;
        }
        this.mPostDetailBean = object2;
    }

    public void retryLoadData() {
    }

    public final void setCommentId(String string2) {
        this.commentId = string2;
    }

    public final void setMPostDetailBean(PostSubjectItem postSubjectItem) {
        this.mPostDetailBean = postSubjectItem;
    }

    public final void setPostId(String string2) {
        this.postId = string2;
    }
}

