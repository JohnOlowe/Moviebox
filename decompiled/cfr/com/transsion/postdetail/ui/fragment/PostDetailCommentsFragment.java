/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.lifecycle.v0;
import com.blankj.utilcode.util.a0;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.util.l;
import com.transsion.moviedetailapi.bean.Audio;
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
import com.transsion.postdetail.helper.a;
import com.transsion.postdetail.ui.dialog.ImmVideoCommentDialog;
import com.transsion.postdetail.ui.dialog.ImmVideoCommentDialog$a;
import com.transsion.postdetail.ui.fragment.CommentFragment$b;
import com.transsion.postdetail.ui.fragment.PostDetailCommentsFragment$a;
import com.transsion.postdetail.ui.fragment.PostDetailCommentsFragment$b;
import com.transsion.postdetail.ui.fragment.PostDetailCommentsFragment$c;
import com.transsion.postdetail.ui.fragment.PostDetailCommentsFragment$d;
import com.transsion.postdetail.ui.fragment.PostDetailCommentsFragment$special$$inlined$viewModels$default$1;
import com.transsion.postdetail.ui.fragment.PostDetailCommentsFragment$special$$inlined$viewModels$default$2;
import com.transsion.postdetail.ui.fragment.PostDetailCommentsFragment$special$$inlined$viewModels$default$3;
import com.transsion.postdetail.ui.fragment.h1;
import com.transsion.postdetail.ui.fragment.i1;
import com.transsion.postdetail.ui.fragment.j1;
import com.transsion.postdetail.ui.fragment.k1;
import com.transsion.postdetail.ui.fragment.l1;
import com.transsion.postdetail.ui.fragment.m1;
import com.transsion.postdetail.ui.fragment.n1;
import com.transsion.postdetail.ui.fragment.o1;
import com.transsion.postdetail.ui.fragment.p1;
import com.transsion.postdetail.ui.fragment.q1;
import com.transsion.postdetail.ui.fragment.r1;
import com.transsion.postdetail.ui.fragment.s1;
import com.transsion.postdetail.ui.fragment.t1;
import com.transsion.postdetail.ui.fragment.u1;
import com.transsion.postdetail.ui.fragment.v1;
import com.transsion.postdetail.ui.fragment.w1;
import com.transsion.postdetail.ui.fragment.x1;
import com.transsion.postdetail.ui.view.PostDetailOperationView;
import com.transsion.postdetail.util.e;
import com.transsion.postdetail.viewmodel.CommentViewModel;
import com.transsion.postdetail.viewmodel.PostDetailCommentsFragmentViewModel;
import com.transsion.postdetail.viewmodel.PostDetailViewModel;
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
import ej.f;
import ej.f$a;
import ej.f$b;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import nh.m;
import so.o;
import ty.b;
import uh.b$a;

public final class PostDetailCommentsFragment
extends PageStatusFragment {
    public static final PostDetailCommentsFragment$a m;
    private CommentBean a;
    private PostSubjectItem b;
    private String c;
    private int d;
    private int e;
    private final Lazy f;
    private final Lazy g;
    private final Lazy h;
    private Function1 i;
    private CommentViewModel j;
    private boolean k;
    private String l;

    static {
        PostDetailCommentsFragment$a postDetailCommentsFragment$a;
        m = postDetailCommentsFragment$a = new PostDetailCommentsFragment$a(null);
    }

    public PostDetailCommentsFragment() {
        int n8;
        this.d = n8 = 1;
        this.e = n8;
        Object object = new v1();
        this.f = object = LazyKt.b((Function0)object);
        object = new PostDetailCommentsFragment$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(PostDetailViewModel.class);
        PostDetailCommentsFragment$special$$inlined$viewModels$default$2 postDetailCommentsFragment$special$$inlined$viewModels$default$2 = new PostDetailCommentsFragment$special$$inlined$viewModels$default$2((Function0)object);
        PostDetailCommentsFragment$special$$inlined$viewModels$default$3 postDetailCommentsFragment$special$$inlined$viewModels$default$3 = new PostDetailCommentsFragment$special$$inlined$viewModels$default$3((Function0)object, this);
        this.g = object = FragmentViewModelLazyKt.a(this, kClass, postDetailCommentsFragment$special$$inlined$viewModels$default$2, postDetailCommentsFragment$special$$inlined$viewModels$default$3);
        object = new w1();
        this.h = object = LazyKt.b((Function0)object);
        this.i = object = new x1();
        this.k = n8;
    }

    public static final /* synthetic */ PostSubjectItem A0(PostDetailCommentsFragment postDetailCommentsFragment) {
        return postDetailCommentsFragment.b;
    }

    public static final /* synthetic */ PostDetailViewModel B0(PostDetailCommentsFragment postDetailCommentsFragment) {
        return postDetailCommentsFragment.F0();
    }

    public static final /* synthetic */ void C0(PostDetailCommentsFragment postDetailCommentsFragment) {
        postDetailCommentsFragment.V0();
    }

    public static final /* synthetic */ void D0(PostDetailCommentsFragment postDetailCommentsFragment) {
        postDetailCommentsFragment.updateOperationViewState();
    }

    private final PostDetailCommentsFragmentViewModel E0() {
        return (PostDetailCommentsFragmentViewModel)this.f.getValue();
    }

    private final PostDetailViewModel F0() {
        return (PostDetailViewModel)this.g.getValue();
    }

    private static final void H0(PostDetailCommentsFragment postDetailCommentsFragment, View view) {
        postDetailCommentsFragment.R0(true);
    }

    private static final Unit I0(PostDetailCommentsFragment postDetailCommentsFragment) {
        PostDetailCommentsFragment.S0(postDetailCommentsFragment, false, 1, null);
        return Unit.a;
    }

    private static final void J0(PostDetailCommentsFragment object, View object2) {
        object2 = TheRouter.c("/profile/user_profile");
        Object object3 = ((PostDetailCommentsFragment)object).a;
        object3 = object3 != null ? ((CommentBean)object3).getUid() : null;
        object2 = ((Navigator)object2).K("userId", (String)object3);
        object = ((Fragment)object).requireContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    private static final void K0(View view) {
    }

    private static final Unit L0(CommentLikeBean commentLikeBean) {
        return Unit.a;
    }

    private static final Unit M0(PostDetailCommentsFragment postDetailCommentsFragment, CommentListBean list2) {
        Object object;
        boolean bl = list2 != null && (object = ((CommentListBean)((Object)list2)).getCommentList()) != null ? object.isEmpty() : true;
        if (bl) {
            postDetailCommentsFragment.V0();
            postDetailCommentsFragment.updateOperationViewState();
        } else {
            int n8;
            object = (o)postDetailCommentsFragment.getMViewBinding();
            if (object != null && (object = ((o)object).c) != null) {
                n8 = 0;
                ((Group)object).setVisibility(0);
            }
            if ((object = (o)postDetailCommentsFragment.getMViewBinding()) != null && (object = ((o)object).m) != null) {
                n8 = 8;
                ((View)object).setVisibility(n8);
            }
            list2 = list2 != null ? ((CommentListBean)((Object)list2)).getCommentList() : null;
            postDetailCommentsFragment.b1(list2);
        }
        return Unit.a;
    }

    private static final Unit N0(PostDetailCommentsFragment postDetailCommentsFragment, String string2) {
        Intrinsics.e(string2);
        postDetailCommentsFragment.W0(string2);
        return Unit.a;
    }

    private static final PostDetailCommentsFragmentViewModel O0() {
        PostDetailCommentsFragmentViewModel postDetailCommentsFragmentViewModel = new PostDetailCommentsFragmentViewModel();
        return postDetailCommentsFragmentViewModel;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit P0(PostDetailCommentsFragment object, LikeEvent object2) {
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
                        object3 = ((PostDetailCommentsFragment)object).b;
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
            object3 = ((PostDetailCommentsFragment)object).b;
            if (object3 != null) {
                boolean bl2 = ((LikeEvent)object2).getLike();
                object4 = bl2;
                ((PostSubjectItem)object3).setHasLike((Boolean)object4);
            }
            boolean bl3 = ((LikeEvent)object2).getLike();
            long l9 = 1L;
            if (bl3) {
                object2 = ((PostDetailCommentsFragment)object).b;
                if (object2 != null && (object2 = ((PostSubjectItem)object2).getStat()) != null) {
                    object3 = ((PostDetailCommentsFragment)object).b;
                    if (object3 != null && (object3 = ((PostSubjectItem)object3).getStat()) != null && (object3 = ((Stat)object3).getLikeCount()) != null) {
                        long l10 = (Long)object3 + l9;
                        l8 = l10;
                    }
                    ((Stat)object2).setLikeCount(l8);
                }
            } else {
                object2 = ((PostDetailCommentsFragment)object).b;
                if (object2 != null && (object2 = ((PostSubjectItem)object2).getStat()) != null) {
                    object3 = ((PostDetailCommentsFragment)object).b;
                    if (object3 != null && (object3 = ((PostSubjectItem)object3).getStat()) != null && (object3 = ((Stat)object3).getLikeCount()) != null) {
                        long l11 = (Long)object3 - l9;
                        l8 = l11;
                    }
                    ((Stat)object2).setLikeCount(l8);
                }
            }
            ((PostDetailCommentsFragment)object).updateOperationViewState();
            object = Unit.a;
            Result.constructor-impl(object);
            return Unit.a;
        }
        object2 = Result.Companion;
        Object object5 = ResultKt.a(throwable2);
        Result.constructor-impl(object5);
        return Unit.a;
    }

    private static final Unit Q0(int n8) {
        return Unit.a;
    }

    public static /* synthetic */ void S0(PostDetailCommentsFragment postDetailCommentsFragment, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        postDetailCommentsFragment.R0(bl);
    }

    private static final Unit T0(PostDetailCommentsFragment postDetailCommentsFragment, String object, Boolean bl) {
        Object object2 = postDetailCommentsFragment.a;
        object2 = object2 != null ? ((CommentBean)object2).getCommentId() : null;
        boolean bl2 = TextUtils.equals((CharSequence)object, (CharSequence)object2);
        if (bl2) {
            object = postDetailCommentsFragment.a;
            if (object != null) {
                ((CommentBean)object).setLikeStatu(bl);
            }
            if (bl != null) {
                bl2 = bl;
            } else {
                bl2 = false;
                object = null;
            }
            postDetailCommentsFragment.U0(bl2);
        }
        return Unit.a;
    }

    /*
     * WARNING - void declaration
     */
    private final void U0(boolean bl) {
        if (bl) {
            int n8 = R$mipmap.ic_comment_item_liked;
        } else {
            int n9 = R$drawable.ic_like_comment_normal;
        }
        Object object = (o)this.getMViewBinding();
        if (object != null && (object = ((o)object).f) != null) {
            void var1_4;
            ((AppCompatImageView)object).setImageResource((int)var1_4);
        }
    }

    private final void V0() {
        int n8;
        Object object = (o)this.getMViewBinding();
        if (object != null && (object = ((o)object).c) != null) {
            n8 = 8;
            ((Group)object).setVisibility(n8);
        }
        if ((object = (o)this.getMViewBinding()) != null && (object = ((o)object).m) != null) {
            n8 = 0;
            ((View)object).setVisibility(0);
        }
    }

    private final void W0(String object) {
        Object object2 = "0";
        boolean bl = TextUtils.equals((CharSequence)object2, (CharSequence)object);
        if (bl) {
            object = this.b;
            if (object != null && (object = ((PostSubjectItem)object).getPostId()) != null) {
                object2 = ty.b.a.a();
                ((b)object2).e((String)object);
            }
            if ((object = this.getActivity()) != null) {
                ((Activity)object).finish();
            }
        } else {
            object = com.tn.lib.widget.toast.core.h.a;
            object2 = this.getActivity();
            if (object2 != null) {
                int n8 = R$string.delete_post_failed;
                object2 = ((Context)object2).getString(n8);
            } else {
                object2 = null;
            }
            ((h)object).l((CharSequence)object2);
        }
    }

    private static final Unit X0(PostDetailCommentsFragment postDetailCommentsFragment) {
        postDetailCommentsFragment.clickLike();
        return Unit.a;
    }

    private static final Unit Y0(PostDetailCommentsFragment postDetailCommentsFragment) {
        PostDetailCommentsFragment.S0(postDetailCommentsFragment, false, 1, null);
        return Unit.a;
    }

    private static final Unit Z0(PostDetailCommentsFragment postDetailCommentsFragment) {
        postDetailCommentsFragment.doShare();
        return Unit.a;
    }

    private static final Unit a1(PostDetailCommentsFragment postDetailCommentsFragment) {
        postDetailCommentsFragment.clickDownload();
        return Unit.a;
    }

    private final void b1(List object) {
        boolean bl;
        if (object != null && !(bl = object.isEmpty())) {
            bl = false;
            Object object2 = null;
            this.a = object = (CommentBean)object.get(0);
            object = (o)this.getMViewBinding();
            if (object != null) {
                int n8;
                KeyEvent.Callback callback = ((o)object).h;
                float f9 = 32.0f;
                int bl2 = a0.a(f9);
                Object object3 = ej.f.a;
                Object object4 = callback.getContext();
                Object object5 = "getContext(...)";
                Intrinsics.g(object4, (String)object5);
                object3 = ((f$a)object3).m((Context)object4);
                object4 = this.a;
                if (object4 == null || (object4 = ((CommentBean)object4).getAvatarUrl()) == null) {
                    object4 = "";
                }
                Object object6 = ((f$b)object3).g((String)object4).m(bl2).c(bl2);
                Intrinsics.e(callback);
                ((f$b)object6).d((ImageView)callback);
                callback = ((o)object).i;
                object6 = this.a;
                object3 = null;
                if (object6 != null) {
                    object6 = ((CommentBean)object6).getNickName();
                } else {
                    boolean bl3 = false;
                    object6 = null;
                    f9 = 0.0f;
                }
                ((TextView)callback).setText((CharSequence)object6);
                callback = ((o)object).d;
                object6 = this.b;
                boolean bl4 = true;
                if (object6 != null && (object6 = ((PostSubjectItem)object6).getSubject()) != null && (object6 = ((Subject)object6).getSubjectId()) != null && (n8 = object6.length()) > 0) {
                    bl = bl4;
                }
                Intrinsics.e(callback);
                object6 = this.a;
                if (object6 != null) {
                    object3 = ((CommentBean)object6).getContent();
                }
                boolean bl5 = bl ^ true;
                object5 = new i1(bl, this);
                com.transsion.baseui.util.l.f((TextView)callback, (CharSequence)object3, bl5, (Function2)object5);
                object = ((o)object).e;
                object2 = t.a;
                callback = this.requireActivity();
                Intrinsics.g(callback, "requireActivity(...)");
                object6 = this.a;
                long l8 = object6 != null && (object6 = ((CommentBean)object6).getCreatedAt()) != null ? (Long)object6 : 0L;
                object2 = ((t)object2).c((Context)((Object)callback), l8);
                ((TextView)object).setText((CharSequence)object2);
                object = this.a;
                if (object != null && (object = ((CommentBean)object).getLikeStatu()) != null) {
                    bl4 = (Boolean)object;
                }
                this.U0(bl4);
                this.updateOperationViewState();
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final Unit c1(boolean bl, PostDetailCommentsFragment postDetailCommentsFragment, View view, String string2) {
        if (bl) {
            Serializable serializable;
            DownloadManagerApi downloadManagerApi = DownloadManagerApi.j.a();
            FragmentActivity fragmentActivity = postDetailCommentsFragment.requireActivity();
            Intrinsics.g(fragmentActivity, "requireActivity(...)");
            Object object = postDetailCommentsFragment.b;
            if (object != null) {
                object = ((PostSubjectItem)object).getSubject();
                serializable = object;
            } else {
                serializable = null;
            }
            Intrinsics.e(string2);
            object = postDetailCommentsFragment.b;
            Object object2 = object != null ? (object = ((PostSubjectItem)object).getOps()) : null;
            object = postDetailCommentsFragment.b;
            if (object == null || (object = ((PostSubjectItem)object).getSubject()) == null || (object = ((Subject)object).getResourceDetector()) == null || (object = ((ResourceDetectors)object).getResourceLink()) == null) {
                object = "";
            }
            Object object3 = object;
            object = postDetailCommentsFragment.b;
            Object object4 = object != null && (object = ((PostSubjectItem)object).getUser()) != null ? (object = ((User)object).getNickname()) : null;
            String string3 = "postdetail";
            downloadManagerApi.U(fragmentActivity, (Subject)serializable, string2, string3, (String)object2, (String)object3, (String)object4);
        }
        return Unit.a;
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi)this.h.getValue();
    }

    public static /* synthetic */ ILoginApi j0() {
        return PostDetailCommentsFragment.mLoginApi_delegate$lambda$1();
    }

    public static /* synthetic */ Unit k0(PostDetailCommentsFragment postDetailCommentsFragment) {
        return PostDetailCommentsFragment.Z0(postDetailCommentsFragment);
    }

    public static /* synthetic */ void l0(PostDetailCommentsFragment postDetailCommentsFragment, View view) {
        PostDetailCommentsFragment.J0(postDetailCommentsFragment, view);
    }

    public static /* synthetic */ PostDetailCommentsFragmentViewModel m0() {
        return PostDetailCommentsFragment.O0();
    }

    private static final ILoginApi mLoginApi_delegate$lambda$1() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    public static /* synthetic */ Unit n0(boolean bl, PostDetailCommentsFragment postDetailCommentsFragment, View view, String string2) {
        return PostDetailCommentsFragment.c1(bl, postDetailCommentsFragment, view, string2);
    }

    public static /* synthetic */ Unit o0(CommentLikeBean commentLikeBean) {
        return PostDetailCommentsFragment.L0(commentLikeBean);
    }

    private final void observeLike() {
        o1 o12 = new o1(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = LikeEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, o12);
    }

    public static /* synthetic */ Unit p0(PostDetailCommentsFragment postDetailCommentsFragment) {
        return PostDetailCommentsFragment.Y0(postDetailCommentsFragment);
    }

    public static /* synthetic */ Unit q0(int n8) {
        return PostDetailCommentsFragment.Q0(n8);
    }

    public static /* synthetic */ Unit r0(PostDetailCommentsFragment postDetailCommentsFragment, CommentListBean commentListBean) {
        return PostDetailCommentsFragment.M0(postDetailCommentsFragment, commentListBean);
    }

    public static /* synthetic */ Unit s0(PostDetailCommentsFragment postDetailCommentsFragment) {
        return PostDetailCommentsFragment.I0(postDetailCommentsFragment);
    }

    public static /* synthetic */ Unit t0(PostDetailCommentsFragment postDetailCommentsFragment) {
        return PostDetailCommentsFragment.X0(postDetailCommentsFragment);
    }

    public static /* synthetic */ Unit u0(PostDetailCommentsFragment postDetailCommentsFragment, String string2) {
        return PostDetailCommentsFragment.N0(postDetailCommentsFragment, string2);
    }

    private final void updateOperationViewState() {
        o o8 = (o)this.getMViewBinding();
        if (o8 != null) {
            Serializable serializable;
            Object object = (o)this.getMViewBinding();
            if (object != null && (object = ((o)object).l) != null) {
                Object object2 = this.b;
                long l8 = object2 != null && (object2 = ((PostSubjectItem)object2).getStat()) != null && (object2 = ((Stat)object2).getCommentCount()) != null ? (Long)object2 : 0L;
                serializable = new StringBuilder();
                ((StringBuilder)serializable).append(l8);
                ((StringBuilder)serializable).append(" Comments");
                object2 = ((StringBuilder)serializable).toString();
                ((TextView)object).setText((CharSequence)object2);
            }
            PostDetailOperationView postDetailOperationView = o8.k;
            serializable = this.b;
            j1 j12 = new j1(this);
            k1 k12 = new k1(this);
            l1 l12 = new l1(this);
            m1 m12 = new m1(this);
            postDetailOperationView.showData((PostSubjectItem)serializable, j12, k12, l12, m12);
        }
    }

    public static /* synthetic */ Unit v0(PostDetailCommentsFragment postDetailCommentsFragment, LikeEvent likeEvent) {
        return PostDetailCommentsFragment.P0(postDetailCommentsFragment, likeEvent);
    }

    public static /* synthetic */ Unit w0(PostDetailCommentsFragment postDetailCommentsFragment, String string2, Boolean bl) {
        return PostDetailCommentsFragment.T0(postDetailCommentsFragment, string2, bl);
    }

    public static /* synthetic */ Unit x0(PostDetailCommentsFragment postDetailCommentsFragment) {
        return PostDetailCommentsFragment.a1(postDetailCommentsFragment);
    }

    public static /* synthetic */ void y0(PostDetailCommentsFragment postDetailCommentsFragment, View view) {
        PostDetailCommentsFragment.H0(postDetailCommentsFragment, view);
    }

    public static /* synthetic */ void z0(View view) {
        PostDetailCommentsFragment.K0(view);
    }

    public o G0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = o.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public final void R0(boolean bl) {
        Object object = ImmVideoCommentDialog.m;
        Object object2 = this.b;
        int n8 = 14;
        object = ImmVideoCommentDialog$a.b((ImmVideoCommentDialog$a)object, (PostSubjectItem)object2, null, null, null, n8, null);
        object2 = new n1(this);
        ((ImmVideoCommentDialog)object).z0((Function2)object2);
        object2 = new PostDetailCommentsFragment$d(this);
        ((ImmVideoCommentDialog)object).A0((CommentFragment$b)object2);
        object2 = this.getChildFragmentManager();
        Intrinsics.g(object2, "getChildFragmentManager(...)");
        String string2 = "tag_post_detail_comments_fragment";
        ((BaseDialog)object).show((FragmentManager)object2, string2);
        if (bl) {
            ((ImmVideoCommentDialog)object).B0();
            CommentBean commentBean = this.a;
            ((ImmVideoCommentDialog)object).y0(commentBean);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final void clickDownload() {
        block23: {
            var1_1 = this;
            var2_2 = this.b;
            var3_3 = null;
            var4_4 = null;
            if (var2_2 == null || (var2_2 = var2_2.getMedia()) == null || (var2_2 = var2_2.getAudio()) == null) ** GOTO lbl-1000
            var5_5 = var2_2;
            var5_5 = (Collection)var2_2;
            var6_6 = var5_5.isEmpty();
            if (!var6_6) {
                var2_2 = var2_2.get(0);
            } else lbl-1000:
            // 2 sources

            {
                var7_7 = 0;
                var2_2 = null;
            }
            var5_5 = var1_1.b;
            if (var5_5 != null) {
                var5_5 = var5_5.getTitle();
            } else {
                var6_6 = false;
                var5_5 = null;
            }
            var8_8 = TextUtils.isEmpty((CharSequence)var5_5);
            if (var8_8 != 0) {
                var5_5 = var1_1.b;
                if (var5_5 != null) {
                    var5_5 = var5_5.getContent();
                } else {
                    var6_6 = false;
                    var5_5 = null;
                }
            }
            var9_9 = var5_5;
            var5_5 = var1_1.b;
            if (var5_5 != null) {
                var8_8 = 1;
                var3_3 = PostSubjectItem.getCoverUrl$default((PostSubjectItem)var5_5, false, var8_8, null);
            } else {
                var3_3 = null;
            }
            var6_6 = TextUtils.isEmpty(var3_3);
            var10_10 = "";
            if (var6_6 && ((var3_3 = var1_1.b) == null || (var3_3 = var3_3.getMedia()) == null || (var3_3 = var3_3.getCover()) == null || (var3_3 = var3_3.getUrl()) == null)) {
                var3_3 = var10_10;
            }
            var11_11 = var3_3;
            var3_3 = var1_1.b;
            var3_3 = var3_3 != null ? var3_3.getSubject() : null;
            if (var3_3 != null) {
                var3_3 = var1_1.b;
                if (var3_3 != null && (var3_3 = var3_3.getSubject()) != null && (var3_3 = var3_3.getResourceDetector()) != null) {
                    var3_3 = var3_3.getResourceId();
lbl46:
                    // 2 sources

                    while (true) {
                        var12_12 = var3_3;
                        break block23;
                        break;
                    }
                }
lbl49:
                // 3 sources

                while (true) {
                    var12_12 = null;
                    break block23;
                    break;
                }
            }
            var3_3 = var2_2;
            ** while ((var3_3 = (Audio)var2_2) == null)
lbl54:
            // 1 sources

            var3_3 = var3_3.getUrl();
            ** while (true)
        }
        var2_2 = (Audio)var2_2;
        var13_13 = var2_2 != null && (var5_5 = var2_2.getUrl()) != null ? var5_5 : var10_10;
        if (var2_2 != null && (var2_2 = var2_2.getSize()) != null) {
            var7_7 = var2_2.intValue();
            var14_14 = var7_7;
            var16_15 = var2_2 = Long.valueOf(var14_14);
        } else {
            var16_15 = null;
        }
        var17_16 = (char)-1;
        var18_17 = null;
        var19_18 = null;
        var20_19 = null;
        var21_20 = 0L;
        var23_21 = 0;
        var24_22 = 1;
        var25_23 = 0L;
        var27_24 = 0L;
        var29_25 = 0L;
        var31_26 = 0L;
        var33_27 = 0L;
        var35_28 = 0L;
        var37_29 = -8256;
        var38_30 = -1;
        var39_31 = "";
        var40_32 = var3_3;
        var3_3 = new DownloadBean((String)var13_13, (String)var12_12, (String)var9_9, var11_11, (Long)var16_15, (String)var39_31, null, null, null, null, var21_20, 0, 0, var24_22, var25_23, var27_24, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, var29_25, 0, 0, null, null, var31_26, null, null, var33_27, 0, var35_28, null, 0, null, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, var37_29, var38_30, var17_16, null);
        var2_2 = var1_1.b;
        if (var2_2 != null) {
            var2_2 = var2_2.getPostId();
        } else {
            var7_7 = 0;
            var2_2 = null;
        }
        var3_3.setPostId((String)var2_2);
        var2_2 = var1_1.b;
        if (var2_2 != null && (var2_2 = var2_2.getSubject()) != null) {
            var2_2 = var2_2.getSubjectId();
        } else {
            var7_7 = 0;
            var2_2 = null;
        }
        var3_3.setSubjectId((String)var2_2);
        var2_2 = var1_1.b;
        if (var2_2 != null && (var2_2 = var2_2.getSubject()) != null) {
            var2_2 = var2_2.getTitle();
        } else {
            var7_7 = 0;
            var2_2 = null;
        }
        var3_3.setSubjectName((String)var2_2);
        var16_15 = DownloadManagerApi.j.a();
        var2_2 = this.getContext();
        var5_5 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
        Intrinsics.f(var2_2, (String)var5_5);
        var39_31 = var2_2;
        var39_31 = (FragmentActivity)var2_2;
        var2_2 = var1_1.b;
        var19_18 = var2_2 != null ? (var2_2 = var2_2.getOps()) : null;
        var2_2 = var1_1.b;
        var20_19 = var2_2 != null && (var2_2 = var2_2.getSubject()) != null && (var2_2 = var2_2.getResourceDetector()) != null && (var2_2 = var2_2.getResourceLink()) != null ? var2_2 : var10_10;
        var2_2 = var1_1.b;
        if (var2_2 != null) {
            var4_4 = var2_2.getSubject();
        }
        var23_21 = 64;
        var18_17 = "post_audio_detail";
        DownloadManagerApi.P((DownloadManagerApi)var16_15, (FragmentActivity)var39_31, (DownloadBean)var3_3, var18_17, (String)var19_18, (String)var20_19, (Subject)var4_4, null, var23_21, null);
        var4_4 = com.transsion.postdetail.helper.a.a;
        var5_5 = var1_1.b;
        var2_2 = var1_1.l;
        var40_32 = var2_2 == null ? var10_10 : var2_2;
        com.transsion.postdetail.helper.a.j((a)var4_4, (PostSubjectItem)var5_5, (String)var40_32, null, 4, null);
    }

    public final void clickLike() {
        Object object = nh.m.a;
        int n8 = ((m)object).e() ? 1 : 0;
        if (n8 != 0) {
            Object object2;
            object = this.b;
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
            object2 = this.F0();
            Object object3 = this.b;
            object3 = object3 != null ? ((PostSubjectItem)object3).getPostId() : null;
            ((PostDetailViewModel)object2).G((String)object3, n8);
            a a9 = com.transsion.postdetail.helper.a.a;
            PostSubjectItem postSubjectItem = this.b;
            if (postSubjectItem != null) {
                object = postSubjectItem.getHasLike();
                bl2 = Boolean.TRUE;
                bl = Intrinsics.c(object, bl2);
            }
            boolean bl3 = bl;
            object = this.l;
            if (object == null) {
                object = "";
            }
            int n9 = 8;
            com.transsion.postdetail.helper.a.q(a9, postSubjectItem, bl3, (String)object, null, n9, null);
        } else {
            object = uh.b.a;
            int n10 = com.tn.lib.widget.R$string.no_network_tips;
            ((b$a)object).d(n10);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void doShare() {
        boolean bl;
        PostDetailCommentsFragment postDetailCommentsFragment = this;
        Object object = this.getMLoginApi();
        Object object2 = null;
        if (object != null) {
            object = object.i();
        } else {
            bl = false;
            object = null;
        }
        Object object3 = object != null ? ((UserInfo)object).getUserId() : null;
        if (object3 != null && (bl = Intrinsics.c(object = ((UserInfo)object).getUserId(), object3 = (object3 = postDetailCommentsFragment.b) != null && (object3 = ((PostSubjectItem)object3).getUser()) != null ? ((User)object3).getUserId() : null))) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        boolean bl2 = bl;
        object3 = ShareDialogFragment.s;
        PostType postType = PostType.POST_TYPE;
        object = postDetailCommentsFragment.b;
        Object object4 = object != null ? (object = ((PostSubjectItem)object).getPostId()) : null;
        object = postDetailCommentsFragment.b;
        Object object5 = object != null && (object = ((PostSubjectItem)object).getUser()) != null ? (object = ((User)object).getUserId()) : null;
        String string2 = ReportType.POST.getValue();
        object = postDetailCommentsFragment.b;
        if (object != null) {
            object2 = ((PostSubjectItem)object).getTitle();
        }
        String string3 = postDetailCommentsFragment.c;
        int n8 = 2304;
        String string4 = "";
        String string5 = "postdetail";
        object = ShareDialogFragment$a.b((ShareDialogFragment$a)object3, postType, (String)object4, (String)object5, string2, (String)object2, string4, false, bl2, false, string5, string3, null, n8, null);
        object2 = new PostDetailCommentsFragment$b(postDetailCommentsFragment);
        ((ShareDialogFragment)object).G0((com.transsion.share.share.a)object2);
        object2 = this.getChildFragmentManager();
        object3 = "share";
        ((DialogFragment)object).show((FragmentManager)object2, (String)object3);
        a a9 = com.transsion.postdetail.helper.a.a;
        object4 = postDetailCommentsFragment.b;
        object = postDetailCommentsFragment.l;
        if (object == null) {
            object = "";
        }
        object5 = object;
        com.transsion.postdetail.helper.a.B(a9, (PostSubjectItem)object4, (String)object, null, 4, null);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        this.observeLike();
        Object object = (o)this.getMViewBinding();
        if (object != null) {
            Object object2 = ((o)object).g;
            Object object3 = new r1(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
            object2 = com.transsion.postdetail.util.e.a;
            object3 = ((o)object).l;
            AppCompatImageView appCompatImageView = ((o)object).j;
            AppCompatTextView appCompatTextView = ((o)object).m;
            AppCompatTextView appCompatTextView2 = ((o)object).e;
            AppCompatTextView appCompatTextView3 = ((o)object).d;
            AppCompatTextView appCompatTextView4 = ((o)object).i;
            int n8 = 6;
            View[] viewArray = new View[n8];
            viewArray[0] = object3;
            viewArray[1] = appCompatImageView;
            viewArray[2] = appCompatTextView;
            viewArray[3] = appCompatTextView2;
            viewArray[4] = appCompatTextView3;
            int n9 = 5;
            viewArray[n9] = appCompatTextView4;
            object3 = new s1(this);
            ((e)object2).b(viewArray, (Function0)object3);
            object2 = ((o)object).h;
            object3 = new t1(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
            object = ((o)object).m;
            object2 = new u1();
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public void initViewData() {
        Object object = (o)this.getMViewBinding();
        if (object != null && (object = ((o)object).l) != null) {
            Object object2 = this.b;
            long l8 = object2 != null && (object2 = ((PostSubjectItem)object2).getStat()) != null && (object2 = ((Stat)object2).getCommentCount()) != null ? (Long)object2 : 0L;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(l8);
            stringBuilder.append(" Comments");
            object2 = stringBuilder.toString();
            ((TextView)object).setText((CharSequence)object2);
        }
    }

    public void initViewModel() {
        Object object = new v0(this);
        object = (CommentViewModel)((v0)object).a(CommentViewModel.class);
        Object object2 = ((CommentViewModel)object).m();
        Object object3 = this.getViewLifecycleOwner();
        Object object4 = new h1();
        PostDetailCommentsFragment$c postDetailCommentsFragment$c = new PostDetailCommentsFragment$c((Function1)object4);
        ((LiveData)object2).j((u)object3, postDetailCommentsFragment$c);
        this.j = object;
        object = this.E0().g();
        object2 = this.getViewLifecycleOwner();
        object3 = new p1(this);
        object4 = new PostDetailCommentsFragment$c((Function1)object3);
        ((LiveData)object).j((u)object2, (c0)object4);
        object = this.F0().t();
        object2 = new q1(this);
        object3 = new PostDetailCommentsFragment$c((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public void loadDefaultData() {
        PostDetailCommentsFragmentViewModel postDetailCommentsFragmentViewModel = this.E0();
        Object object = this.b;
        if (object == null || (object = ((PostSubjectItem)object).getPostId()) == null) {
            object = "";
        }
        String string2 = String.valueOf(this.d);
        int n8 = this.e;
        postDetailCommentsFragmentViewModel.e((String)object, "0", string2, n8);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onCreate(Bundle object) {
        block7: {
            block8: {
                Throwable throwable2;
                block6: {
                    Object object2;
                    String string2;
                    Object object3;
                    block5: {
                        super.onCreate((Bundle)object);
                        object = this.getArguments();
                        if (object == null) break block7;
                        try {
                            object3 = Result.Companion;
                            object3 = "post_subject_item";
                            object3 = ((Bundle)object).getSerializable((String)object3);
                            string2 = "null cannot be cast to non-null type com.transsion.moviedetailapi.bean.PostSubjectItem";
                            Intrinsics.f(object3, string2);
                            this.b = object3 = (PostSubjectItem)object3;
                            object3 = "rec_ops";
                            this.c = object3 = ((BaseBundle)object).getString((String)object3);
                            object3 = "page_name";
                            this.l = object = ((BaseBundle)object).getString((String)object3);
                            object = this.getLogViewConfig();
                            object3 = null;
                            if (object != null && (object = ((hj.b)object).g()) != null) {
                                string2 = "subject_id";
                                object2 = this.b;
                                object2 = object2 != null && (object2 = ((PostSubjectItem)object2).getSubject()) != null ? ((Subject)object2).getSubjectId() : null;
                            }
                            break block5;
                        }
                        catch (Throwable throwable2) {
                            break block6;
                        }
                        object.put(string2, object2);
                    }
                    if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
                        string2 = "has_resource";
                        object2 = this.b;
                        if (object2 != null && (object2 = ((PostSubjectItem)object2).getSubject()) != null) {
                            object3 = ((Subject)object2).getHasResource();
                        }
                        object3 = String.valueOf(object3);
                        object.put(string2, object3);
                        object3 = Unit.a;
                    }
                    object = Result.constructor-impl(object3);
                    break block8;
                }
                Result$Companion result$Companion = Result.Companion;
                object = Result.constructor-impl(ResultKt.a(throwable2));
            }
            Result.box-impl(object);
        }
    }

    public void onDestroyView() {
        this.k = false;
        super.onDestroyView();
    }

    public void retryLoadData() {
    }
}

