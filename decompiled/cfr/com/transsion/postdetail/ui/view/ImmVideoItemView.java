/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.r;
import androidx.lifecycle.u;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.bumptech.glide.Glide;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.expand.ExpandView;
import com.tn.lib.view.expand.ExpandView$c;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.UrlContent;
import com.transsion.baseui.widget.jumpingbeans.a;
import com.transsion.moviedetailapi.IMovieDetailService;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.global.TnPlayerType;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.R$drawable;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$mipmap;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.bean.CommentLikeBody;
import com.transsion.postdetail.helper.ImmVideoHelper;
import com.transsion.postdetail.helper.ImmVideoHelper$a;
import com.transsion.postdetail.layer.b;
import com.transsion.postdetail.shorttv.ShortTvPlayListViewModel;
import com.transsion.postdetail.ui.dialog.ImmVideoCommentDialog;
import com.transsion.postdetail.ui.dialog.ImmVideoCommentDialog$a;
import com.transsion.postdetail.ui.fragment.CommentFragment$b;
import com.transsion.postdetail.ui.view.ClipLoading;
import com.transsion.postdetail.ui.view.ImmVideoGuideView;
import com.transsion.postdetail.ui.view.ImmVideoItemView$a;
import com.transsion.postdetail.ui.view.ImmVideoItemView$b;
import com.transsion.postdetail.ui.view.ImmVideoItemView$c;
import com.transsion.postdetail.ui.view.ImmVideoItemView$d;
import com.transsion.postdetail.ui.view.ImmVideoItemView$e;
import com.transsion.postdetail.ui.view.ImmVideoItemView$f;
import com.transsion.postdetail.ui.view.ImmVideoItemView$g;
import com.transsion.postdetail.ui.view.ImmVideoItemView$h;
import com.transsion.postdetail.ui.view.ImmVideoItemView$saveBuiltInVideo$1;
import com.transsion.postdetail.ui.view.ImmVideoItemView$setData$$inlined$viewModels$default$1;
import com.transsion.postdetail.ui.view.ImmVideoItemView$setData$$inlined$viewModels$default$2;
import com.transsion.postdetail.ui.view.ImmVideoItemView$setData$$inlined$viewModels$default$3;
import com.transsion.postdetail.ui.view.ImmVideoItemView$setData$$inlined$viewModels$default$4;
import com.transsion.postdetail.ui.view.ImmVideoItemView$setData$$inlined$viewModels$default$5;
import com.transsion.postdetail.ui.view.ImmVideoItemView$setData$$inlined$viewModels$default$6;
import com.transsion.postdetail.ui.view.ImmVideoItemView$setData$$inlined$viewModels$default$7;
import com.transsion.postdetail.ui.view.ImmVideoItemView$setData$$inlined$viewModels$default$8;
import com.transsion.postdetail.ui.view.ImmVideoItemView$setData$$inlined$viewModels$default$9;
import com.transsion.postdetail.ui.view.ImmVideoItemView$updateShortTVInfo$1;
import com.transsion.postdetail.ui.view.ImmVideoItemView$updateVideoInfo$1;
import com.transsion.postdetail.ui.view.ImmVideoItemView$updateVideoInfo$2;
import com.transsion.postdetail.ui.view.VideoProgressDragGestureView;
import com.transsion.postdetail.ui.view.c;
import com.transsion.postdetail.ui.view.d;
import com.transsion.postdetail.ui.view.e;
import com.transsion.postdetail.ui.view.f;
import com.transsion.postdetail.ui.view.g;
import com.transsion.postdetail.ui.view.h;
import com.transsion.postdetail.ui.view.i;
import com.transsion.postdetail.ui.view.j;
import com.transsion.postdetail.ui.view.k;
import com.transsion.postdetail.ui.view.l;
import com.transsion.postdetail.ui.view.m;
import com.transsion.postdetail.ui.view.n;
import com.transsion.postdetail.ui.view.o;
import com.transsion.postdetail.ui.view.p;
import com.transsion.postdetail.ui.view.q;
import com.transsion.postdetail.util.t;
import com.transsion.postdetail.viewmodel.CommentViewModel;
import com.transsion.postdetail.viewmodel.PostDetailViewModel;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IRoomApi;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.ShareDialogFragment$a;
import com.transsion.shorttv.base.pager.PagerLayoutManager;
import com.transsion.usercenterapi.ReportType;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.p$a;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import com.transsnet.flow.event.sync.event.LikeEvent;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import ej.f$a;
import ej.f$b;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import lj.m0;
import uh.b$a;

public final class ImmVideoItemView
extends ConstraintLayout
implements com.transsion.player.orplayer.f,
View.OnClickListener,
r {
    private long A;
    private final int B;
    private final int C;
    private final int D;
    private final int E;
    private final int F;
    private final int G;
    private String H;
    private final AtomicBoolean I;
    private long J;
    private boolean K;
    private boolean L;
    private boolean M;
    private final int N;
    private boolean O;
    private ObjectAnimator P;
    private final ImmVideoItemView$b Q;
    private final Lazy R;
    private final c0 S;
    private final String a;
    private final so.y b;
    private PostDetailViewModel c;
    private ShortTvPlayListViewModel d;
    private CommentViewModel e;
    private ShareDialogFragment f;
    private PostSubjectItem g;
    private Fragment h;
    private Boolean i;
    private Integer j;
    private String k;
    private String l;
    private com.transsion.player.orplayer.g m;
    private ORPlayerView n;
    private PagerLayoutManager o;
    private IAudioApi p;
    private ImmVideoGuideView q;
    private GestureDetector r;
    private final Lazy s;
    private b t;
    private ImmVideoCommentDialog u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private boolean z;

    public ImmVideoItemView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public ImmVideoItemView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public ImmVideoItemView(Context object, AttributeSet object2, int n8) {
        int n9;
        String string2 = "context";
        Intrinsics.h(object, string2);
        super((Context)object, (AttributeSet)object2, n8);
        this.a = "ImmVideoPlayer";
        this.l = "";
        object2 = new c();
        this.s = object2 = LazyKt.b((Function0)object2);
        this.F = n9 = com.blankj.utilcode.util.y.c();
        float f9 = 170.0f;
        this.G = n9 = a0.a(f9);
        n8 = 1;
        this.I = object2 = new AtomicBoolean(n8 != 0);
        this.K = n8;
        this.N = n9 = com.blankj.utilcode.util.y.e();
        this.Q = object2 = new ImmVideoItemView$b(this);
        object2 = new i();
        this.R = object2 = LazyKt.b((Function0)object2);
        this.S = object2 = new j(this);
        object2 = this.getContext();
        n8 = R$layout.layout_immersion_video_item_view;
        View.inflate((Context)object2, n8, this);
        object2 = so.y.a(this);
        Intrinsics.g(object2, "bind(...)");
        this.b = object2;
        ((so.y)object2).C.setOnClickListener(this);
        ((so.y)object2).x.setOnClickListener(this);
        ((so.y)object2).E.setOnClickListener(this);
        ((so.y)object2).o.setOnClickListener(this);
        ((so.y)object2).q.setOnClickListener(this);
        ((so.y)object2).r.b.setOnClickListener(this);
        ((so.y)object2).r.f.setOnClickListener(this);
        ((so.y)object2).F.setOnClickListener(this);
        ((so.y)object2).j.setOnClickListener(this);
        ((so.y)object2).p.setOnClickListener(this);
        ((so.y)object2).G.setOnClickListener(this);
        Object object3 = ((so.y)object2).d;
        ((View)object3).setOnClickListener(this);
        this.B = n8 = a0.a(48.0f);
        this.C = n8 = a0.a(64.0f);
        this.D = n8 = a0.a(24.0f);
        float f10 = 32.0f;
        this.E = n8 = a0.a(f10);
        this.B((Context)object);
        object = ImmVideoHelper.h.a();
        int n10 = ((ImmVideoHelper)object).h();
        if (n10 > 0) {
            object = ((so.y)object2).v.getLayoutParams();
            object3 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
            Intrinsics.f(object, (String)object3);
            object = (ConstraintLayout$b)object;
            n8 = ((ViewGroup.MarginLayoutParams)object).bottomMargin;
            float f11 = 35.0f;
            int n11 = a0.a(f11);
            if (n8 < n11) {
                n8 = ((ViewGroup.MarginLayoutParams)object).bottomMargin;
                f11 = 10.0f;
                n11 = a0.a(f11);
                ((ViewGroup.MarginLayoutParams)object).bottomMargin = n8 += n11;
                object2 = ((so.y)object2).v;
                ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object);
            }
        }
    }

    private final void A(CommentBean object, PostSubjectItem object2) {
        Object object3 = nh.m.a;
        boolean bl = ((nh.m)object3).e();
        if (!bl) {
            object = uh.b.a;
            int n8 = R$string.base_net_err;
            ((b$a)object).d(n8);
            return;
        }
        object3 = ((CommentBean)object).getLikeStatu();
        Object object4 = Boolean.TRUE;
        bl = Intrinsics.c(object3, object4);
        Object object5 = this.b.m;
        int n9 = 1;
        if (object5 != null) {
            boolean bl2 = ((View)object5).isEnabled();
            if (bl2) {
                ((View)object5).setEnabled(false);
                object4 = Boolean.FALSE;
                ((CommentBean)object).setLikeStatu((Boolean)object4);
                int n10 = ((CommentBean)object).getLikeCnt();
                if (n10 > 0) {
                    n10 = ((CommentBean)object).getLikeCnt() + -1;
                    ((CommentBean)object).setLikeCnt(n10);
                }
            } else {
                ((View)object5).setEnabled(n9 != 0);
                ((CommentBean)object).setLikeStatu((Boolean)object4);
                int n11 = ((CommentBean)object).getLikeCnt() + n9;
                ((CommentBean)object).setLikeCnt(n11);
            }
        }
        object4 = this.b.B;
        int n12 = ((CommentBean)object).getLikeCnt();
        if (n12 == 0) {
            object5 = "";
        } else {
            n12 = ((CommentBean)object).getLikeCnt();
            long l8 = n12;
            object5 = com.transsion.baseui.util.j.a(l8);
        }
        ((TextView)object4).setText((CharSequence)object5);
        object4 = ((CommentBean)object).getCommentId();
        if (object4 != null) {
            object5 = bl ? "dislike_hot_comment" : "like_hot_comment";
            this.X((String)object5, (PostSubjectItem)object2);
            object5 = bl ? 1 : 0;
            object2 = new CommentLikeBody((String)object4, (Integer)object5);
            object5 = this.e;
            if (object5 != null) {
                ((CommentViewModel)object5).q((CommentLikeBody)object2);
            }
            int n13 = ((CommentBean)object).getLikeCnt();
            object2 = new in.b(bl ^= n9, (String)object4, n13);
            object = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            object3 = in.b.class.getName();
            object4 = "getName(...)";
            Intrinsics.g(object3, (String)object4);
            long l9 = 0L;
            ((FlowEventBus)object).postEvent((String)object3, object2, l9);
        }
    }

    private final void B(Context context) {
        GestureDetector gestureDetector;
        ImmVideoItemView$c immVideoItemView$c = new ImmVideoItemView$c(this);
        this.r = gestureDetector = new GestureDetector(context, immVideoItemView$c);
        this.L();
        this.I();
        this.C();
    }

    private final void C() {
        Object object = this.getContext();
        VideoProgressDragGestureView videoProgressDragGestureView = this.b.J;
        Object object2 = new com.transsion.baseui.widget.f((Context)object, videoProgressDragGestureView);
        object = new ImmVideoItemView$d(this);
        ((com.transsion.baseui.widget.f)object2).s((com.transsion.baseui.widget.f$a)object);
        object2 = this.b.w;
        object = new g();
        ((View)object2).setOnTouchListener((View.OnTouchListener)object);
    }

    private static final boolean D(View view, MotionEvent motionEvent) {
        return true;
    }

    private static final ILoginApi E() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private final void F(View object) {
        Object object2 = com.transsion.baseui.util.c.a;
        int n8 = ((View)object).getId();
        long l8 = 500L;
        if ((n8 = (int)(((com.transsion.baseui.util.c)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = new UserInfo();
        object2 = this.g;
        object2 = object2 != null ? ((PostSubjectItem)object2).getUser() : null;
        String string2 = object2 != null ? ((User)object2).getUserId() : null;
        ((UserInfo)object).setUserId(string2);
        string2 = object2 != null ? ((User)object2).getNickname() : null;
        ((UserInfo)object).setNickname(string2);
        string2 = object2 != null ? ((User)object2).getUsername() : null;
        ((UserInfo)object).setUsername(string2);
        object2 = object2 != null ? ((User)object2).getAvatar() : null;
        ((UserInfo)object).setAvatar((String)object2);
        object2 = TheRouter.c("/profile/user_profile");
        object = ((UserInfo)object).getUserId();
        object = ((Navigator)object2).K("userId", (String)object);
        object2 = this.getContext();
        Navigator.x((Navigator)object, (Context)object2, null, 2, null);
        object = com.transsion.postdetail.helper.a.a;
        object2 = this.g;
        string2 = this.H;
        ((com.transsion.postdetail.helper.a)object).c((PostSubjectItem)object2, "postdetail_video", string2);
    }

    private final void G(View object) {
        Object object2 = com.transsion.baseui.util.c.a;
        int n8 = ((View)object).getId();
        long l8 = 500L;
        if ((n8 = (int)(((com.transsion.baseui.util.c)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = hh.b.b.a().c();
        object2 = new Object[]{};
        object2 = (IRoomApi)TheRouter.d(IRoomApi.class, (Object[])object2);
        String string2 = null;
        object2 = object2 != null ? object2.d() : null;
        n8 = TextUtils.equals((CharSequence)object, (CharSequence)object2) ? 1 : 0;
        if (n8 != 0 && (object = this.j) != null && (n8 = ((Integer)object).intValue()) == 0) {
            object = this.h;
            if (object != null && (object = ((Fragment)object).requireActivity()) != null) {
                ((Activity)object).finish();
            }
        } else {
            object = TheRouter.c("/room/detail");
            object2 = this.g;
            object2 = object2 != null && (object2 = ((PostSubjectItem)object2).getGroup()) != null ? ((Group)object2).getGroupId() : null;
            object = ((Navigator)object).K("id", (String)object2);
            object2 = this.getContext();
            int n9 = 2;
            Navigator.x((Navigator)object, (Context)object2, null, n9, null);
            object = com.transsion.postdetail.helper.a.a;
            object2 = this.g;
            string2 = "postdetail_video";
            String string3 = this.H;
            ((com.transsion.postdetail.helper.a)object).m((PostSubjectItem)object2, string2, string3);
        }
    }

    /*
     * Unable to fully structure code
     */
    private final void H(View var1_1) {
        block14: {
            block13: {
                var2_2 = com.transsion.baseui.util.c.a;
                var3_3 = var1_1.getId();
                var4_4 = 500L;
                if ((var3_3 = (int)var2_2.a(var3_3, var4_4)) != 0) {
                    return;
                }
                var1_1 = hh.b.b.a().c();
                var6_5 = 0;
                var2_2 = new Object[]{};
                var2_2 = (IMovieDetailService)TheRouter.d(IMovieDetailService.class, (Object[])var2_2);
                var7_6 = null;
                if (var2_2 != null) {
                    var2_2 = var2_2.d();
                } else {
                    var6_5 = 0;
                    var2_2 = null;
                }
                var3_3 = (int)TextUtils.equals((CharSequence)var1_1, (CharSequence)var2_2);
                if (var3_3 == 0 || (var1_1 = this.j) == null || (var3_3 = var1_1.intValue()) != 0) break block13;
                var1_1 = this.h;
                if (var1_1 != null && (var1_1 = var1_1.requireActivity()) != null) {
                    var1_1.finish();
                }
                break block14;
            }
            var1_1 = this.g;
            if (var1_1 == null || (var1_1 = var1_1.getSubject()) == null) ** GOTO lbl-1000
            var1_1 = var1_1.getSubjectType();
            var2_2 = SubjectType.SHORT_TV;
            var6_5 = var2_2.getValue();
            if (var1_1 != null && (var3_3 = var1_1.intValue()) == var6_5) {
                var8_7 = DownloadManagerApi.j.a();
                var1_1 = this.getContext();
                var2_2 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
                Intrinsics.f(var1_1, (String)var2_2);
                var9_8 = var1_1;
                var9_8 = (FragmentActivity)var1_1;
                var1_1 = this.g;
                var10_9 = var1_1 != null && (var1_1 = var1_1.getSubject()) != null ? (var1_1 = var1_1.getOps()) : null;
                var1_1 = this.g;
                if (var1_1 != null) {
                    var7_6 = var1_1.getSubject();
                }
                var11_10 = 384;
                var12_11 = "postdetail_video";
                var13_12 = "";
                var14_13 = "download_subject";
                DownloadManagerApi.e0((DownloadManagerApi)var8_7, (FragmentActivity)var9_8, var12_11, var13_12, (String)var10_9, var14_13, false, (Subject)var7_6, null, null, var11_10, null);
            } else lbl-1000:
            // 2 sources

            {
                var1_1 = TheRouter.c("/movie/detail");
                var2_2 = this.g;
                if (var2_2 != null && (var2_2 = var2_2.getSubject()) != null && (var2_2 = var2_2.getSubjectType()) != null) {
                    var6_5 = var2_2.intValue();
                } else {
                    var2_2 = SubjectType.MOVIE;
                    var6_5 = var2_2.getValue();
                }
                var8_7 = "subject_type";
                var1_1 = var1_1.F((String)var8_7, var6_5);
                var2_2 = this.g;
                if (var2_2 != null && (var2_2 = var2_2.getSubject()) != null) {
                    var2_2 = var2_2.getSubjectId();
                } else {
                    var6_5 = 0;
                    var2_2 = null;
                }
                var8_7 = "id";
                var1_1 = var1_1.K((String)var8_7, (String)var2_2);
                var2_2 = this.g;
                if (var2_2 != null) {
                    var2_2 = var2_2.getOps();
                } else {
                    var6_5 = 0;
                    var2_2 = null;
                }
                var8_7 = "ops";
                var1_1 = var1_1.K((String)var8_7, (String)var2_2);
                var2_2 = this.getContext();
                var15_14 = 2;
                Navigator.x((Navigator)var1_1, (Context)var2_2, null, var15_14, null);
            }
            var1_1 = com.transsion.postdetail.helper.a.a;
            var2_2 = this.g;
            var7_6 = "postdetail_video";
            var8_7 = this.H;
            var1_1.C((PostSubjectItem)var2_2, (String)var7_6, (String)var8_7);
        }
    }

    private final void I() {
        Object object = this.getContext();
        Object object2 = "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity";
        Intrinsics.f(object, (String)object2);
        Context context = object;
        context = (AppCompatActivity)object;
        e e9 = new e(this);
        object = AppScopeVMlProvider.INSTANCE;
        Class<FlowEventBus> clazz = FlowEventBus.class;
        Object object3 = (FlowEventBus)((AppScopeVMlProvider)object).getApplicationScopeViewModel(clazz);
        String string2 = AddToDownloadEvent.class.getName();
        String string3 = "getName(...)";
        Intrinsics.g(string2, string3);
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        ((FlowEventBus)object3).observeEvent((u)((Object)context), string2, lifecycle$State, a22, false, e9);
        object3 = this.getContext();
        Intrinsics.f(object3, (String)object2);
        Object object4 = object3;
        object4 = (AppCompatActivity)object3;
        object2 = new f(this);
        Object object5 = object = ((AppScopeVMlProvider)object).getApplicationScopeViewModel(clazz);
        object5 = (FlowEventBus)object;
        String string4 = uy.c.class.getName();
        Intrinsics.g(string4, string3);
        a2 a23 = y0.c().d();
        ((FlowEventBus)object5).observeEvent((u)object4, string4, lifecycle$State, a23, false, (Function1)object2);
    }

    private static final Unit J(ImmVideoItemView object, AddToDownloadEvent object2) {
        block9: {
            boolean bl;
            block8: {
                block7: {
                    Intrinsics.h(object2, "value");
                    object2 = ((AddToDownloadEvent)object2).getSubjectId();
                    object = ((ImmVideoItemView)object).g;
                    if (object == null) break block7;
                    object = ((PostSubjectItem)object).getSubject();
                    if (object == null) break block7;
                    object = ((Subject)object).getSubjectId();
                    break block8;
                }
                bl = false;
                object = null;
            }
            bl = TextUtils.equals((CharSequence)object2, (CharSequence)object);
            if (bl) break block9;
            try {
                return Unit.a;
            }
            catch (Exception exception) {
                object = lg.a.a;
                object2 = null;
                int n8 = 2;
                String string2 = " callback change data fail";
                a$a.g((a$a)object, string2, false, n8, null);
            }
        }
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit K(ImmVideoItemView object, uy.c object2) {
        Intrinsics.h(object2, "value");
        try {
            boolean bl;
            Object object3 = ((uy.c)object2).c();
            Object object4 = ((ImmVideoItemView)object).g;
            if (object4 != null && (object4 = ((PostSubjectItem)object4).getSubject()) != null) {
                object4 = ((Subject)object4).getSubjectId();
            } else {
                bl = false;
                object4 = null;
            }
            boolean bl2 = TextUtils.equals((CharSequence)object3, (CharSequence)object4);
            if (!bl2) {
                return Unit.a;
            }
            object3 = ((ImmVideoItemView)object).g;
            if (object3 != null && (object3 = ((PostSubjectItem)object3).getSubject()) != null && (object3 = ((Subject)object3).getShortTVFavInfo()) != null) {
                object4 = ((uy.c)object2).b();
                ((ShortTVFavInfo)object3).setFavoriteNum((String)object4);
                bl = ((uy.c)object2).a();
                ((ShortTVFavInfo)object3).setHasFavorite(bl);
            }
            object3 = ((ImmVideoItemView)object).b;
            object3 = ((so.y)object3).y;
            bl = ((uy.c)object2).a();
            ((View)object3).setSelected(bl);
            object = ((ImmVideoItemView)object).b;
            object = ((so.y)object).y;
            object2 = ((uy.c)object2).b();
            long l8 = object2 != null ? Long.parseLong((String)object2) : 0L;
            object2 = com.transsion.baseui.util.j.a(l8);
            ((TextView)object).setText((CharSequence)object2);
            return Unit.a;
        }
        catch (Exception exception) {
            object = lg.a.a;
            object2 = null;
            int n8 = 2;
            String string2 = " callback change data fail";
            a$a.g((a$a)object, string2, false, n8, null);
        }
        return Unit.a;
    }

    private final void L() {
        Object object = this.getContext();
        Intrinsics.f(object, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        Context context = object;
        context = (AppCompatActivity)object;
        h h9 = new h(this);
        Object object2 = object = AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object2 = (FlowEventBus)object;
        String string2 = LikeEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        ((FlowEventBus)object2).observeEvent((u)((Object)context), string2, lifecycle$State, a22, false, h9);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit M(ImmVideoItemView object, LikeEvent serializable) {
        boolean bl;
        int n8;
        Object object2;
        Intrinsics.h(serializable, "value");
        try {
            boolean bl2;
            Object object3 = ((LikeEvent)serializable).getSubjectId();
            object2 = ((ImmVideoItemView)object).g;
            if (object2 != null) {
                object2 = ((PostSubjectItem)object2).getPostId();
            } else {
                bl2 = false;
                object2 = null;
            }
            n8 = TextUtils.equals((CharSequence)object3, (CharSequence)object2) ? 1 : 0;
            if (n8 == 0) {
                return Unit.a;
            }
            object3 = ((ImmVideoItemView)object).g;
            if (object3 != null) {
                bl2 = ((LikeEvent)serializable).getLike();
                object2 = bl2;
                ((PostSubjectItem)object3).setHasLike((Boolean)object2);
            }
            bl = ((LikeEvent)serializable).getLike();
            long l8 = 1L;
            if (bl) {
                serializable = ((ImmVideoItemView)object).g;
                if (serializable != null && (serializable = ((PostSubjectItem)serializable).getStat()) != null) {
                    Serializable serializable2 = ((ImmVideoItemView)object).g;
                    if (serializable2 != null && (serializable2 = ((PostSubjectItem)serializable2).getStat()) != null && (serializable2 = ((Stat)serializable2).getLikeCount()) != null) {
                        long l9 = (Long)serializable2 + l8;
                        object3 = l9;
                    } else {
                        n8 = 0;
                        object3 = null;
                    }
                    ((Stat)serializable).setLikeCount((Long)object3);
                }
            } else {
                serializable = ((ImmVideoItemView)object).g;
                if (serializable != null && (serializable = ((PostSubjectItem)serializable).getStat()) != null) {
                    Serializable serializable3 = ((ImmVideoItemView)object).g;
                    if (serializable3 != null && (serializable3 = ((PostSubjectItem)serializable3).getStat()) != null && (serializable3 = ((Stat)serializable3).getLikeCount()) != null) {
                        long l10 = (Long)serializable3 - l8;
                        object3 = l10;
                    } else {
                        n8 = 0;
                        object3 = null;
                    }
                    ((Stat)serializable).setLikeCount((Long)object3);
                }
            }
            if ((serializable = ((ImmVideoItemView)object).g) == null) return Unit.a;
            super.i0((PostSubjectItem)serializable);
            return Unit.a;
        }
        catch (Exception exception) {
            object = lg.a.a;
            bl = false;
            serializable = null;
            n8 = 2;
            object2 = " callback change data fail";
            a$a.g((a$a)object, (String)object2, false, n8, null);
        }
        return Unit.a;
    }

    private final void N(View view) {
        com.transsion.baseui.util.c c9 = com.transsion.baseui.util.c.a;
        int n8 = view.getId();
        long l8 = 500L;
        if ((n8 = (int)(c9.a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        this.showCommentDialog();
    }

    private final void O(View object) {
        Object object2 = com.transsion.baseui.util.c.a;
        int n8 = ((View)object).getId();
        long l8 = 500L;
        if ((n8 = (int)(((com.transsion.baseui.util.c)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = nh.m.a;
        n8 = ((nh.m)object).e() ? 1 : 0;
        if (n8 != 0) {
            Object object3;
            Object object4;
            object = this.g;
            boolean bl = false;
            object2 = null;
            if (object != null) {
                object = ((PostSubjectItem)object).getHasLike();
                object4 = Boolean.TRUE;
                n8 = Intrinsics.c(object, object4) ? 1 : 0;
            } else {
                n8 = 0;
                object = null;
            }
            object4 = this.c;
            if (object4 != null) {
                object3 = this.g;
                object3 = object3 != null ? ((PostSubjectItem)object3).getPostId() : null;
                ((PostDetailViewModel)object4).G((String)object3, n8);
            }
            object = com.transsion.postdetail.helper.a.a;
            object4 = this.g;
            if (object4 != null) {
                object2 = ((PostSubjectItem)object4).getHasLike();
                object3 = Boolean.TRUE;
                bl = Intrinsics.c(object2, object3);
            }
            object3 = "postdetail_video";
            String string2 = this.H;
            ((com.transsion.postdetail.helper.a)object).p((PostSubjectItem)object4, bl, (String)object3, string2);
        } else {
            object = uh.b.a;
            int n9 = com.tn.lib.widget.R$string.no_network_tips;
            ((b$a)object).d(n9);
        }
    }

    private final void P(long l8) {
        ImmVideoHelper immVideoHelper;
        int n8;
        Object object = this.i;
        Object object2 = Boolean.TRUE;
        boolean bl = Intrinsics.c(object, object2);
        long l9 = 5000L;
        long l10 = 1000L;
        if (bl && (n8 = (immVideoHelper = ((ImmVideoHelper$a)(object = ImmVideoHelper.h)).a()).n()) != 0 && (n8 = l8 == l10 ? 0 : (l8 < l10 ? -1 : 1)) >= 0) {
            ((ImmVideoHelper$a)object).a().t();
            ImmVideoGuideView immVideoGuideView = ImmVideoGuideView.Companion.a(this);
            p p8 = new p(this);
            immVideoGuideView.postDelayed(p8, l9);
            this.q = immVideoGuideView;
        } else {
            long l11;
            boolean bl2;
            object = this.i;
            bl = Intrinsics.c(object, object2);
            if (bl && (bl = Intrinsics.c(object = this.H, object2 = "Trending")) && (bl2 = ((ImmVideoHelper)(object2 = ((ImmVideoHelper$a)(object = ImmVideoHelper.h)).a())).o()) && (l11 = l8 == l10 ? 0 : (l8 < l10 ? -1 : 1)) >= 0) {
                ((ImmVideoHelper$a)object).a().u();
                ImmVideoGuideView immVideoGuideView = ImmVideoGuideView.Companion.a(this);
                q q8 = new q(this);
                immVideoGuideView.postDelayed(q8, l9);
                this.q = immVideoGuideView;
            }
        }
    }

    private static final void Q(ImmVideoItemView viewGroup) {
        viewGroup = ((ImmVideoItemView)viewGroup).q;
        if (viewGroup != null) {
            ((ImmVideoGuideView)viewGroup).removeGuide();
        }
    }

    private static final void R(ImmVideoItemView viewGroup) {
        viewGroup = ((ImmVideoItemView)viewGroup).q;
        if (viewGroup != null) {
            ((ImmVideoGuideView)viewGroup).removeGuide();
        }
    }

    private final void S(View object) {
        int n8;
        int n9;
        Object object2 = com.transsion.baseui.util.c.a;
        int n10 = ((View)object).getId();
        long l8 = 500L;
        if ((n10 = (int)(((com.transsion.baseui.util.c)object2).a(n10, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = this.g;
        if (object == null) {
            return;
        }
        object2 = DownloadUtil.a;
        if ((object = ((DownloadUtil)object2).G((PostSubjectItem)object)) == null) {
            return;
        }
        object2 = DownloadEsHelper.m.a();
        Object object3 = ((DownloadBean)object).getResourceId();
        if (object3 == null) {
            object3 = "";
        }
        if ((object2 = ((DownloadEsHelper)object2).q((String)object3)) != null && (n9 = ((DownloadBean)object2).getStatus()) == (n8 = 5)) {
            return;
        }
        com.transsion.baseui.util.m.c(R$string.shorts_click_download);
        object2 = com.transsion.postdetail.helper.a.a;
        object3 = this.g;
        String string2 = this.H;
        ((com.transsion.postdetail.helper.a)object2).i((PostSubjectItem)object3, "postdetail_video", string2);
        this.getDownloadManager().p((DownloadBean)object);
        this.j0();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void T(View view) {
        Exception exception2;
        block14: {
            int n8;
            long l8;
            ImmVideoItemView immVideoItemView = this;
            String string2 = "share";
            Object object = com.transsion.baseui.util.c.a;
            int n9 = view.getId();
            int n10 = ((com.transsion.baseui.util.c)object).a(n9, l8 = 500L);
            if (n10 != 0) {
                return;
            }
            object = com.transsion.postdetail.helper.a.a;
            Object object2 = this.g;
            Object object3 = "postdetail_video";
            Object object4 = this.H;
            ((com.transsion.postdetail.helper.a)object).A((PostSubjectItem)object2, (String)object3, (String)object4);
            object = this.f;
            if (object == null) {
                object = this.getLoginApi();
                n9 = 0;
                object2 = null;
                if (object != null) {
                    object = object.i();
                } else {
                    n10 = 0;
                    object = null;
                }
                object3 = immVideoItemView.g;
                if (object3 != null && (object3 = ((PostSubjectItem)object3).getUser()) != null) {
                    object3 = ((User)object3).getUserId();
                } else {
                    n8 = 0;
                    object3 = null;
                }
                if (object != null) {
                    object = ((UserInfo)object).getUserId();
                } else {
                    n10 = 0;
                    object = null;
                }
                boolean bl = TextUtils.equals((CharSequence)object3, (CharSequence)object);
                object4 = ShareDialogFragment.s;
                PostType postType = PostType.POST_TYPE;
                object = immVideoItemView.g;
                Object object5 = object != null ? (object = ((PostSubjectItem)object).getPostId()) : null;
                object = immVideoItemView.g;
                Object object6 = object != null && (object = ((PostSubjectItem)object).getUser()) != null ? (object = ((User)object).getUserId()) : null;
                String string3 = ReportType.POST.getValue();
                object = immVideoItemView.g;
                Object object7 = object != null ? (object = ((PostSubjectItem)object).getTitle()) : null;
                object = immVideoItemView.g;
                Object object8 = object != null && (object = ((PostSubjectItem)object).getSubjectRate()) != null ? (object = ((Integer)object).toString()) : null;
                object = immVideoItemView.g;
                if (object != null) {
                    object2 = ((PostSubjectItem)object).getOps();
                }
                object = view.getContext();
                n9 = R$string.save_video;
                String string4 = ((Context)object).getString(n9);
                String string5 = "postdetail";
                immVideoItemView.f = object = ((ShareDialogFragment$a)object4).a(postType, (String)object5, (String)object6, string3, (String)object7, (String)object8, false, bl, false, string5, (String)object2, string4);
                if (object != null) {
                    object3 = view;
                    object2 = new ImmVideoItemView$e(view, immVideoItemView);
                    ((ShareDialogFragment)object).G0((com.transsion.share.share.a)object2);
                }
            }
            try {
                object = immVideoItemView.h;
                if (object == null) return;
                n10 = ((Fragment)object).isAdded();
                if (n10 != (n9 = 1)) return;
                object = immVideoItemView.h;
                if (object == null) return;
                if ((object = ((Fragment)object).getChildFragmentManager()) == null) return;
                ((FragmentManager)object).g0();
                object3 = immVideoItemView.f;
                if (object3 != null && (n8 = ((Fragment)object3).isAdded()) == n9) {
                    return;
                }
            }
            catch (Exception exception2) {
                break block14;
            }
            object2 = ((FragmentManager)object).k0(string2);
            if (object2 != null) {
                return;
            }
            object2 = immVideoItemView.f;
            if (object2 == null) return;
            ((DialogFragment)object2).show((FragmentManager)object, string2);
            return;
        }
        exception2.printStackTrace();
    }

    private final void U() {
        int n8;
        Object object = this.b.e;
        String string2 = "clLoading";
        Intrinsics.g(object, string2);
        int n9 = ((View)object).getVisibility();
        if (n9 == 0) {
            return;
        }
        object = this.m;
        if (object != null && (n9 = (int)(object.isPlaying() ? 1 : 0)) == (n8 = 1)) {
            object = this.t;
            if (object != null) {
                ((b)object).b();
            }
            if ((object = this.m) != null) {
                object.pause();
            }
            this.v = n8;
        } else {
            object = this.t;
            if (object != null) {
                ((b)object).c();
            }
            if ((object = this.m) != null) {
                object.play();
            }
            n9 = 0;
            object = null;
            this.v = false;
        }
    }

    private static final void V(ImmVideoItemView object) {
        boolean bl;
        boolean bl2;
        Fragment fragment = ((ImmVideoItemView)object).h;
        if (fragment != null && (bl2 = fragment.isVisible()) == (bl = true) && (object = ((ImmVideoItemView)object).m) != null) {
            object.play();
        }
    }

    private final void W(PostSubjectItem object) {
        Object object2 = ((PostSubjectItem)object).getPostId();
        Pair[] pairArray = "";
        if (object2 == null) {
            object2 = pairArray;
        }
        object2 = TuplesKt.a("post_id", object2);
        Object object3 = this.H;
        Pair pair = TuplesKt.a("page_from", object3);
        object3 = TuplesKt.a("module_name", "hot_comment");
        boolean bl = ((PostSubjectItem)object).isRoomCache();
        Object object4 = String.valueOf(bl);
        object4 = TuplesKt.a("is_cache_post", object4);
        Object object5 = ((PostSubjectItem)object).getUser();
        if (object5 == null || (object5 = ((User)object5).getUserId()) == null) {
            object5 = pairArray;
        }
        object5 = TuplesKt.a("user_id", object5);
        Object object6 = ((PostSubjectItem)object).getGroup();
        if (object6 == null || (object6 = ((Group)object6).getGroupId()) == null) {
            object6 = pairArray;
        }
        object6 = TuplesKt.a("group_id", object6);
        Object object7 = ((PostSubjectItem)object).getSubject();
        if (object7 == null || (object7 = ((Subject)object7).getSubjectId()) == null) {
            object7 = pairArray;
        }
        object7 = TuplesKt.a("subject_id", object7);
        Object object8 = ((PostSubjectItem)object).getSubject();
        if (object8 == null || (object8 = ((Subject)object8).getSubjectType()) == null || (object8 = ((Integer)object8).toString()) == null) {
            object8 = pairArray;
        }
        Object object9 = "subject_type";
        object8 = TuplesKt.a(object9, object8);
        boolean bl2 = ((PostSubjectItem)object).getBuiltIn();
        object9 = bl2 ? "1" : "0";
        object9 = TuplesKt.a("builtin", object9);
        Object object10 = ((PostSubjectItem)object).getMedia();
        if (object10 == null || (object10 = ((Media)object10).getMediaType()) == null) {
            object10 = MediaType.TEXT.getValue();
        }
        String string2 = "post_media_type";
        object10 = TuplesKt.a(string2, object10);
        if ((object = ((PostSubjectItem)object).getOps()) != null) {
            pairArray = object;
        }
        object = TuplesKt.a("ops", pairArray);
        pairArray = new Pair[]{object2, pair, object3, object4, object5, object6, object7, object8, object9, object10, object};
        object = MapsKt.m(pairArray);
        hj.i.a.D("postdetail_video", (Map)object);
    }

    private final void X(String object, PostSubjectItem object2) {
        int n8;
        HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
        hashMap.put("module_name", object);
        object = ((PostSubjectItem)object2).getHotComment();
        Object object3 = "";
        if (object == null || (object = ((CommentBean)object).getCommentId()) == null) {
            object = object3;
        }
        String string2 = "comment_id";
        hashMap.put(string2, object);
        object = ((PostSubjectItem)object2).getPostId();
        if (object == null) {
            object = object3;
        }
        string2 = "post_id";
        hashMap.put(string2, object);
        object = ((PostSubjectItem)object2).getOps();
        if (object == null) {
            object = object3;
        }
        string2 = "ops";
        hashMap.put(string2, object);
        object = ((PostSubjectItem)object2).getGroup();
        if (object != null && (object = ((Group)object).getGroupId()) != null) {
            object3 = object;
        }
        hashMap.put("group_id", object3);
        object = ((PostSubjectItem)object2).getMedia();
        if (object == null || (object = ((Media)object).getMediaType()) == null) {
            object = MediaType.TEXT.getValue();
        }
        object2 = "post_media_type";
        hashMap.put(object2, object);
        object = this.H;
        if (object != null && (n8 = object.length()) != 0) {
            object = this.H;
            Intrinsics.e(object);
            object2 = "page_from";
            hashMap.put(object2, object);
        }
        com.transsion.baselib.helper.a.a.i("postdetail_video", hashMap);
    }

    private final void Y(DownloadBean downloadBean) {
        n0 n02 = o0.a(y0.b());
        ImmVideoItemView$saveBuiltInVideo$1 immVideoItemView$saveBuiltInVideo$1 = new ImmVideoItemView$saveBuiltInVideo$1(downloadBean, null);
        kotlinx.coroutines.i.d(n02, null, null, immVideoItemView$saveBuiltInVideo$1, 3, null);
    }

    private static final PostDetailViewModel Z(Lazy lazy) {
        return (PostDetailViewModel)lazy.getValue();
    }

    private static final ShortTvPlayListViewModel a0(Lazy lazy) {
        return (ShortTvPlayListViewModel)lazy.getValue();
    }

    public static final /* synthetic */ void access$finishAfterReport(ImmVideoItemView immVideoItemView, String string2) {
        immVideoItemView.z(string2);
    }

    public static final /* synthetic */ PostSubjectItem access$getData$p(ImmVideoItemView immVideoItemView) {
        return immVideoItemView.g;
    }

    public static final /* synthetic */ Fragment access$getFragment$p(ImmVideoItemView immVideoItemView) {
        return immVideoItemView.h;
    }

    public static final /* synthetic */ com.transsion.player.orplayer.g access$getOrPlayer$p(ImmVideoItemView immVideoItemView) {
        return immVideoItemView.m;
    }

    public static final /* synthetic */ String access$getPageFrom$p(ImmVideoItemView immVideoItemView) {
        return immVideoItemView.H;
    }

    public static final /* synthetic */ PagerLayoutManager access$getPagerLayoutManager$p(ImmVideoItemView immVideoItemView) {
        return immVideoItemView.o;
    }

    public static final /* synthetic */ int access$getScreenWidth$p(ImmVideoItemView immVideoItemView) {
        return immVideoItemView.N;
    }

    public static final /* synthetic */ String access$getTAG$p(ImmVideoItemView immVideoItemView) {
        return immVideoItemView.a;
    }

    public static final /* synthetic */ PostDetailViewModel access$getVideoDetailModel$p(ImmVideoItemView immVideoItemView) {
        return immVideoItemView.c;
    }

    public static final /* synthetic */ so.y access$getViewBinding$p(ImmVideoItemView immVideoItemView) {
        return immVideoItemView.b;
    }

    public static final /* synthetic */ boolean access$isHorizontalDragging$p(ImmVideoItemView immVideoItemView) {
        return immVideoItemView.w;
    }

    public static final /* synthetic */ AtomicBoolean access$isSeekToFinish$p(ImmVideoItemView immVideoItemView) {
        return immVideoItemView.I;
    }

    public static final /* synthetic */ void access$onSingleClick(ImmVideoItemView immVideoItemView) {
        immVideoItemView.U();
    }

    public static final /* synthetic */ void access$saveBuiltInVideo(ImmVideoItemView immVideoItemView, DownloadBean downloadBean) {
        immVideoItemView.Y(downloadBean);
    }

    public static final /* synthetic */ void access$setContentVisibility(ImmVideoItemView immVideoItemView, boolean bl) {
        immVideoItemView.setContentVisibility(bl);
    }

    public static final /* synthetic */ void access$setHorizontalDragging$p(ImmVideoItemView immVideoItemView, boolean bl) {
        immVideoItemView.w = bl;
    }

    public static final /* synthetic */ void access$setLongPressTriggered$p(ImmVideoItemView immVideoItemView, boolean bl) {
        immVideoItemView.M = bl;
    }

    public static final /* synthetic */ void access$setNextSeekTo$p(ImmVideoItemView immVideoItemView, long l8) {
        immVideoItemView.J = l8;
    }

    public static final /* synthetic */ void access$updateCommentCount(ImmVideoItemView immVideoItemView, long l8) {
        immVideoItemView.e0(l8);
    }

    public static final /* synthetic */ void access$updateSaveIconStatus(ImmVideoItemView immVideoItemView) {
        immVideoItemView.j0();
    }

    private static final CommentViewModel b0(Lazy lazy) {
        return (CommentViewModel)lazy.getValue();
    }

    private final void c0(View object) {
        Object object2 = this.P;
        if (object2 != null) {
            Intrinsics.e(object2);
            boolean bl = ((Animator)object2).isRunning();
            if (bl) {
                return;
            }
        }
        Object object3 = object2 = (Object)new float[2];
        object3[0] = 0.0f;
        object3[1] = 360.0f;
        object = ObjectAnimator.ofFloat(object, "rotation", (float[])object2);
        ((ObjectAnimator)object).setDuration(800L);
        ((ValueAnimator)object).setRepeatCount(-1);
        object2 = new LinearInterpolator();
        ((Animator)object).setInterpolator((TimeInterpolator)object2);
        ((ObjectAnimator)object).start();
        this.P = object;
    }

    private final void d0(View view) {
        ObjectAnimator objectAnimator = this.P;
        if (objectAnimator != null) {
            ((Animator)objectAnimator).cancel();
        }
        this.P = null;
        view.setRotation(0.0f);
    }

    private final void e0(long l8) {
        String string2 = com.transsion.baseui.util.j.a(l8);
        this.b.x.setText(string2);
    }

    private final void f0(PostSubjectItem object) {
        int n8;
        int n9;
        Object object2;
        Serializable serializable = this.g;
        Object object3 = "clHotComment";
        if (serializable != null && (serializable = ((PostSubjectItem)serializable).getSubject()) != null) {
            int n10;
            serializable = ((Subject)serializable).getSubjectType();
            object2 = SubjectType.SHORT_TV;
            n9 = ((SubjectType)((Object)object2)).getValue();
            if (serializable != null && (n10 = ((Integer)serializable).intValue()) == n9) {
                object = this.b.d;
                Intrinsics.g(object, (String)object3);
                jg.c.g((View)object);
                return;
            }
        }
        if ((serializable = ((PostSubjectItem)object).getHotComment()) != null) {
            object2 = ((CommentBean)serializable).getContent();
        } else {
            n9 = 0;
            object2 = null;
        }
        Object object4 = "nsPostDes";
        if (object2 != null && (n8 = object2.length()) != 0) {
            Object object5;
            boolean bl;
            Object object6;
            this.W((PostSubjectItem)object);
            Object object7 = this.b.d;
            Intrinsics.g(object7, (String)object3);
            jg.c.k((View)object7);
            object3 = this.b.t;
            Intrinsics.g(object3, (String)object4);
            jg.c.g((View)object3);
            this.b.z.setText((CharSequence)object2);
            object3 = ((CommentBean)serializable).getAvatarUrl();
            object2 = "";
            if (object3 == null) {
                object3 = object2;
            }
            int bl2 = object3.length();
            object7 = "getContext(...)";
            if (bl2 > 0) {
                object4 = ej.f.a;
                object6 = this.getContext();
                Intrinsics.g(object6, (String)object7);
                object3 = ((f$a)object4).m((Context)object6).g((String)object3);
                int n10 = 20;
                int n11 = dk.a.b(n10);
                object3 = ((f$b)object3).m(n11);
                int n12 = dk.a.b(n10);
                object3 = ((f$b)object3).c(n12);
                object4 = this.b.k;
                object6 = "ivHotCommentAvatar";
                Intrinsics.g(object4, (String)object6);
                ((f$b)object3).d((ImageView)object4);
            }
            object3 = this.b.B;
            int n13 = ((CommentBean)serializable).getLikeCnt();
            if (n13 == 0) {
                object4 = object2;
            } else {
                int n14 = ((CommentBean)serializable).getLikeCnt();
                long l8 = n14;
                object4 = com.transsion.baseui.util.j.a(l8);
            }
            ((TextView)object3).setText((CharSequence)object4);
            object3 = this.b.m;
            object4 = ((CommentBean)serializable).getLikeStatu();
            object6 = Boolean.TRUE;
            boolean bl3 = Intrinsics.c(object4, object6);
            ((View)object3).setEnabled(bl3);
            object3 = ((CommentBean)serializable).getImageList();
            if (object3 != null && !(bl = object3.isEmpty())) {
                object3 = this.b.f;
                boolean bl4 = false;
                ((View)object3).setVisibility(0);
                object6 = ej.f.a;
                object5 = ((View)object3).getContext();
                Intrinsics.g(object5, (String)object7);
                object7 = ((f$a)object6).m((Context)object5);
                object6 = ((CommentBean)serializable).getImageList();
                Intrinsics.e(object6);
                object4 = (Cover)object6.get(0);
                if (object4 != null && (object4 = ((Cover)object4).getUrl()) != null) {
                    object2 = object4;
                }
                object2 = ((f$b)object7).g((String)object2);
                Intrinsics.e(object3);
                ((f$b)object2).d((ImageView)object3);
                Intrinsics.e(object3);
            } else {
                object3 = this.b.f;
                object2 = "commentCover";
                Intrinsics.g(object3, (String)object2);
                jg.c.g((View)object3);
            }
            object3 = this.b.I;
            object2 = new l(this, (CommentBean)serializable, (PostSubjectItem)object);
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
            object = this.getContext();
            Intrinsics.f(object, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            object4 = object;
            object4 = (AppCompatActivity)object;
            m m8 = new m((CommentBean)serializable, this);
            object2 = object = AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            object2 = (FlowEventBus)object;
            object7 = in.b.class.getName();
            Intrinsics.g(object7, "getName(...)");
            object6 = Lifecycle$State.CREATED;
            object5 = y0.c().d();
            ((FlowEventBus)object2).observeEvent((u)object4, (String)object7, (Lifecycle$State)((Object)object6), (i0)object5, false, m8);
            return;
        }
        object = this.b.d;
        Intrinsics.g(object, (String)object3);
        jg.c.g((View)object);
        object = this.b.t;
        Intrinsics.g(object, (String)object4);
        jg.c.k((View)object);
    }

    private static final void g0(ImmVideoItemView immVideoItemView, CommentBean commentBean, PostSubjectItem postSubjectItem, View view) {
        immVideoItemView.A(commentBean, postSubjectItem);
    }

    private final com.transsnet.downloader.manager.g getDownloadManager() {
        return (com.transsnet.downloader.manager.g)this.R.getValue();
    }

    private final ILoginApi getLoginApi() {
        return (ILoginApi)this.s.getValue();
    }

    public static /* synthetic */ Unit h(ImmVideoItemView immVideoItemView, uy.c c9) {
        return ImmVideoItemView.K(immVideoItemView, c9);
    }

    private static final Unit h0(CommentBean object, ImmVideoItemView immVideoItemView, in.b b9) {
        Intrinsics.h(b9, "value");
        Object object2 = b9.a();
        String string2 = ((CommentBean)object).getCommentId();
        int n8 = Intrinsics.c(object2, string2);
        if (n8 != 0) {
            object2 = b9.c();
            ((CommentBean)object).setLikeStatu((Boolean)object2);
            n8 = b9.b();
            ((CommentBean)object).setLikeCnt(n8);
            object = immVideoItemView.b.B;
            n8 = b9.b();
            if (n8 == 0) {
                object2 = "";
            } else {
                n8 = b9.b();
                long l8 = n8;
                object2 = com.transsion.baseui.util.j.a(l8);
            }
            ((TextView)object).setText((CharSequence)object2);
            object = immVideoItemView.b.m;
            boolean bl = b9.c();
            ((View)object).setEnabled(bl);
        }
        return Unit.a;
    }

    public static /* synthetic */ void i(ImmVideoItemView immVideoItemView) {
        ImmVideoItemView.R(immVideoItemView);
    }

    private final void i0(PostSubjectItem object) {
        boolean bl;
        AppCompatTextView appCompatTextView = this.b.C;
        Object object2 = ((PostSubjectItem)object).getHasLike();
        if (object2 != null) {
            bl = (Boolean)object2;
        } else {
            bl = false;
            object2 = null;
        }
        ((View)appCompatTextView).setSelected(bl);
        object = ((PostSubjectItem)object).getStat();
        long l8 = object != null && (object = ((Stat)object).getLikeCount()) != null ? (Long)object : 0L;
        object = com.transsion.baseui.util.j.a(l8);
        object2 = "0";
        bl = Intrinsics.c(object, object2);
        if (bl) {
            object = "";
        }
        appCompatTextView.setText((CharSequence)object);
    }

    public static /* synthetic */ com.transsnet.downloader.manager.g j() {
        return ImmVideoItemView.w();
    }

    private final void j0() {
        Object object = this.g;
        if (object != null && (object = ((PostSubjectItem)object).getPostId()) != null) {
            AppCompatImageView appCompatImageView = this.b.o;
            if (appCompatImageView == null) {
                return;
            }
            Object object2 = DownloadEsHelper.m.a().q((String)object);
            int n8 = 1;
            if (object2 != null) {
                int n9;
                int n10 = ((DownloadBean)object2).getStatus();
                if (n10 != n8 && n10 != (n9 = 2) && n10 != (n9 = 3)) {
                    n9 = 5;
                    if (n10 != n9) {
                        this.d0(appCompatImageView);
                        int n11 = R$mipmap.post_detail_ic_video_download_new;
                        appCompatImageView.setImageResource(n11);
                        appCompatImageView.setEnabled(n8 != 0);
                        appCompatImageView.setOnClickListener(this);
                    } else {
                        this.d0(appCompatImageView);
                        n10 = R$drawable.post_detail_ic_video_downloaded;
                        appCompatImageView.setImageResource(n10);
                        appCompatImageView.setEnabled(n8 != 0);
                        object2 = new n(this, (String)object);
                        appCompatImageView.setOnClickListener((View.OnClickListener)object2);
                    }
                } else {
                    int n12 = R$drawable.post_detail_ic_video_downloading;
                    appCompatImageView.setImageResource(n12);
                    n12 = 0;
                    object = null;
                    appCompatImageView.setEnabled(false);
                    this.c0(appCompatImageView);
                }
            } else {
                this.d0(appCompatImageView);
                int n13 = R$mipmap.post_detail_ic_video_download_new;
                appCompatImageView.setImageResource(n13);
                appCompatImageView.setEnabled(n8 != 0);
                appCompatImageView.setOnClickListener(this);
            }
        }
    }

    public static /* synthetic */ Unit k(ImmVideoItemView immVideoItemView, AddToDownloadEvent addToDownloadEvent) {
        return ImmVideoItemView.J(immVideoItemView, addToDownloadEvent);
    }

    private static final void k0(ImmVideoItemView object, String object2, View object3) {
        object3 = com.transsion.postdetail.helper.a.a;
        PostSubjectItem postSubjectItem = ((ImmVideoItemView)object).g;
        String string2 = ((ImmVideoItemView)object).H;
        ((com.transsion.postdetail.helper.a)object3).k(postSubjectItem, "postdetail_video", string2);
        object2 = TheRouter.c("/download/panel_activity").F("extra_page_index", 0).K("extra_target_resource_id", (String)object2);
        object = ((View)object).getContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    public static /* synthetic */ Unit l(CommentBean commentBean, ImmVideoItemView immVideoItemView, in.b b9) {
        return ImmVideoItemView.h0(commentBean, immVideoItemView, b9);
    }

    private final void l0(long l8) {
        String string2 = com.transsion.baseui.util.j.a(l8);
        this.b.E.setText(string2);
    }

    public static /* synthetic */ Unit m(ImmVideoItemView immVideoItemView, LikeEvent likeEvent) {
        return ImmVideoItemView.M(immVideoItemView, likeEvent);
    }

    /*
     * WARNING - void declaration
     */
    private final void m0() {
        boolean bl = false;
        Object object = null;
        boolean bl2 = true;
        Object object2 = this.g;
        String string2 = "tvFavorite";
        Object object3 = "ivVideoAvatar";
        Object object4 = "ivDownload";
        Object object5 = "tvShortTvEp";
        String string3 = "tvTitle";
        String string4 = "ivShortCover";
        if (object2 != null && (object2 = ((PostSubjectItem)object2).getSubject()) != null) {
            int n8;
            object2 = ((Subject)object2).getSubjectType();
            Object object6 = SubjectType.SHORT_TV;
            int n9 = object6.getValue();
            if (object2 != null && (n8 = ((Integer)object2).intValue()) == n9) {
                Object object7;
                int n10;
                void var14_20;
                void var14_17;
                object2 = this.b.r.b();
                object6 = "getRoot(...)";
                Intrinsics.g(object2, (String)object6);
                jg.c.g((View)object2);
                object2 = this.b.q;
                Intrinsics.g(object2, (String)object3);
                jg.c.g((View)object2);
                object2 = this.b.j;
                Intrinsics.g(object2, (String)object4);
                jg.c.k((View)object2);
                object2 = this.b.G;
                Intrinsics.g(object2, string3);
                jg.c.k((View)object2);
                object2 = this.b.F;
                Intrinsics.g(object2, (String)object5);
                jg.c.k((View)object2);
                object2 = this.b.p;
                Intrinsics.g(object2, string4);
                jg.c.k((View)object2);
                object2 = this.b.G;
                object3 = this.g;
                object4 = null;
                if (object3 != null && (object3 = ((PostSubjectItem)object3).getSubject()) != null) {
                    object3 = ((Subject)object3).getTitle();
                } else {
                    boolean bl3 = false;
                    object3 = null;
                }
                ((TextView)object2).setText((CharSequence)object3);
                object2 = com.transsion.postdetail.util.t.a;
                object3 = this.g;
                if (object3 != null && (object3 = ((PostSubjectItem)object3).getSubject()) != null && (object3 = ((Subject)object3).getShortTVFirstEp()) != null) {
                    int n11 = ((ShortTVItem)object3).getEp();
                } else {
                    boolean bl3 = bl2;
                }
                object3 = (int)var14_17;
                ((t)object2).a((Integer)object3);
                object3 = this.g;
                if (object3 != null && (object3 = ((PostSubjectItem)object3).getSubject()) != null) {
                    int n12 = ((Subject)object3).getTotalEpisode();
                } else {
                    boolean bl4 = false;
                    object3 = null;
                }
                object3 = (int)var14_20;
                object2 = ((t)object2).a((Integer)object3);
                object3 = this.b.F;
                object5 = this.getContext();
                int n13 = R$string.short_tv_play_all;
                object6 = new Object[bl2];
                object6[0] = object2;
                object2 = ((Context)object5).getString(n13, object6);
                ((TextView)object3).setText((CharSequence)object2);
                object2 = com.transsion.baseui.widget.jumpingbeans.a.a(this.b.F);
                object3 = ((Object)this.b.F.getText()).toString();
                int n14 = ((String)object3).length();
                object = ((com.transsion.baseui.widget.jumpingbeans.a$a)object2).e(0, n14).g(bl2).i(100).f(0.05f);
                n8 = 10000;
                float f9 = 1.4013E-41f;
                ((com.transsion.baseui.widget.jumpingbeans.a$a)object).h(n8).a();
                object = this.b.p;
                object = this.g;
                if (object != null && (bl = ((PostSubjectItem)object).getBuiltIn()) == bl2) {
                    object = y0.c();
                    object5 = o0.a((CoroutineContext)object);
                    object6 = new ImmVideoItemView$updateShortTVInfo$1(this, null);
                    n10 = 3;
                    n13 = 0;
                    string3 = null;
                    string4 = null;
                    kotlinx.coroutines.i.d((n0)object5, null, null, (Function2)object6, n10, null);
                } else {
                    object = this.g;
                    if (object != null && (object = ((PostSubjectItem)object).getSubject()) != null && (object = ((Subject)object).getCover()) != null && (object = ((Cover)object).getUrl()) != null) {
                        object2 = ej.f.a;
                        object3 = this.getContext();
                        object5 = "getContext(...)";
                        Intrinsics.g(object3, (String)object5);
                        object = ((f$a)object2).m((Context)object3).g((String)object);
                        n8 = com.blankj.utilcode.util.i.e(21.0f);
                        object = ((f$b)object).m(n8);
                        f9 = 30.0f;
                        n8 = com.blankj.utilcode.util.i.e(f9);
                        object = ((f$b)object).c(n8);
                        object2 = this.g;
                        if (object2 == null || (object2 = ((PostSubjectItem)object2).getSubject()) == null || (object2 = ((Subject)object2).getCover()) == null || (object2 = ((Cover)object2).getThumbnail()) == null) {
                            object2 = "";
                        }
                        object = ((f$b)object).l((String)object2).h(bl2);
                        object7 = this.b.p;
                        Intrinsics.g(object7, string4);
                        ((f$b)object).d((ImageView)object7);
                    }
                }
                object = new Ref$ObjectRef();
                object7 = this.g;
                if (object7 != null && (object7 = ((PostSubjectItem)object7).getSubject()) != null) {
                    object4 = ((Subject)object7).getShortTVFavInfo();
                }
                ((Ref$ObjectRef)object).element = object4;
                object7 = "0";
                if (object4 == null) {
                    n10 = 7;
                    n13 = 0;
                    string3 = null;
                    string4 = null;
                    n9 = 0;
                    object6 = null;
                    object5 = object2;
                    object2 = new ShortTVFavInfo(null, false, null, n10, null);
                    ((ShortTVFavInfo)object2).setFavoriteNum((String)object7);
                    ((Ref$ObjectRef)object).element = object2;
                    object2 = this.g;
                    if (object2 != null && (object2 = ((PostSubjectItem)object2).getSubject()) != null) {
                        object3 = (ShortTVFavInfo)((Ref$ObjectRef)object).element;
                        ((Subject)object2).setShortTVFavInfo((ShortTVFavInfo)object3);
                    }
                }
                object2 = this.b.y;
                Intrinsics.g(object2, string2);
                jg.c.k((View)object2);
                object2 = this.b.y;
                boolean bl5 = ((ShortTVFavInfo)((Ref$ObjectRef)object).element).getHasFavorite();
                ((View)object2).setSelected(bl5);
                object2 = this.b.y;
                string2 = ((ShortTVFavInfo)((Ref$ObjectRef)object).element).getFavoriteNum();
                if (string2 != null) {
                    object7 = string2;
                }
                object7 = com.transsion.baseui.util.j.a(Long.parseLong((String)object7));
                ((TextView)object2).setText((CharSequence)object7);
                object7 = this.b.y;
                object2 = new o(this, (Ref$ObjectRef)object);
                ((View)object7).setOnClickListener((View.OnClickListener)object2);
                return;
            }
        }
        object = this.b.G;
        Intrinsics.g(object, string3);
        jg.c.g((View)object);
        object = this.b.F;
        Intrinsics.g(object, (String)object5);
        jg.c.g((View)object);
        object = this.b.p;
        Intrinsics.g(object, string4);
        jg.c.g((View)object);
        object = this.b.j;
        Intrinsics.g(object, (String)object4);
        jg.c.g((View)object);
        object = this.b.q;
        Intrinsics.g(object, (String)object3);
        jg.c.k((View)object);
        object = this.b.y;
        Intrinsics.g(object, string2);
        jg.c.g((View)object);
    }

    public static /* synthetic */ void n(ImmVideoItemView immVideoItemView) {
        ImmVideoItemView.V(immVideoItemView);
    }

    private static final void n0(ImmVideoItemView object, Ref$ObjectRef object2, View object3) {
        com.transsion.postdetail.shorttv.k k8 = com.transsion.postdetail.shorttv.k.a;
        object3 = ((ImmVideoItemView)object).g;
        Subject subject = null;
        Object object4 = object3 != null && (object3 = ((PostSubjectItem)object3).getSubject()) != null ? (object3 = ((Subject)object3).getSubjectId()) : null;
        object3 = ((ImmVideoItemView)object).g;
        Object object5 = object3 != null && (object3 = ((PostSubjectItem)object3).getSubject()) != null ? (object3 = ((Subject)object3).getOps()) : null;
        boolean bl = ((ShortTVFavInfo)((Ref$ObjectRef)object2).element).getHasFavorite();
        String string2 = "postdetail_video";
        String string3 = ((ImmVideoItemView)object).H;
        String string4 = "";
        k8.c((String)object4, (String)object5, string4, bl, string2, string3);
        object2 = ((ImmVideoItemView)object).d;
        if (object2 != null) {
            object = ((ImmVideoItemView)object).g;
            if (object != null) {
                subject = ((PostSubjectItem)object).getSubject();
            }
            ((ShortTvPlayListViewModel)object2).d(subject);
        }
    }

    public static /* synthetic */ void o(ImmVideoItemView immVideoItemView, String string2, View view) {
        ImmVideoItemView.k0(immVideoItemView, string2, view);
    }

    private final void o0(PostSubjectItem postSubjectItem) {
        int n8;
        Object object = postSubjectItem.getSubject();
        int n9 = 0;
        int n10 = 1;
        if (object != null) {
            n8 = n10;
        } else {
            n8 = 0;
            object = null;
        }
        Group group = postSubjectItem.getGroup();
        if (group != null) {
            n9 = n10;
        }
        this.setBottomSubjectAndRoomVisibility(n8 != 0, n9 != 0);
        object = postSubjectItem.getSubject();
        if (object != null) {
            this.setBottomSubjectModuleData(postSubjectItem);
        }
        if ((object = postSubjectItem.getGroup()) != null) {
            object = postSubjectItem.getGroup();
            if (object != null) {
                object = ((Group)object).getName();
            } else {
                n8 = 0;
                object = null;
            }
            if (object != null && (n8 = object.length()) != 0) {
                this.setBottomRoomModuleData(postSubjectItem);
            }
        }
    }

    public static /* synthetic */ void p(ImmVideoItemView immVideoItemView, Ref$ObjectRef ref$ObjectRef, View view) {
        ImmVideoItemView.n0(immVideoItemView, ref$ObjectRef, view);
    }

    /*
     * Unable to fully structure code
     */
    private final void p0(PostSubjectItem var1_1) {
        block24: {
            block22: {
                block23: {
                    var2_2 = var1_1.getBuiltIn();
                    var3_3 = null;
                    if (var2_2 != 0) {
                        var4_4 = o0.a(y0.c());
                        var5_5 = new ImmVideoItemView$updateVideoInfo$1((PostSubjectItem)var1_1, this, null);
                        var6_6 = 3;
                        var7_8 = false;
                        var8_10 = 0;
                        var9_11 = null;
                        var10_12 = 0;
                        var11_13 = null;
                        kotlinx.coroutines.i.d((n0)var4_4, null, null, (Function2)var5_5, var6_6, null);
                        var4_4 = o0.a(y0.c());
                        var5_5 = new ImmVideoItemView$updateVideoInfo$2((PostSubjectItem)var1_1, this, null);
                        kotlinx.coroutines.i.d((n0)var4_4, null, null, (Function2)var5_5, var6_6, null);
                        var12_14 = lg.a.a;
                        var13_15 = this.a;
                        var14_16 = var1_1.getMedia();
                        if (var14_16 != null && (var14_16 = var14_16.getFirstFrame()) != null) {
                            var14_16 = var14_16.getUrl();
                        } else {
                            var2_2 = 0;
                            var14_16 = null;
                            var15_17 = 0.0f;
                        }
                        var4_4 = var1_1.getUser();
                        if (var4_4 != null) {
                            var4_4 = var4_4.getAvatar();
                        } else {
                            var16_18 = 0;
                            var4_4 = null;
                        }
                        var9_11 = new StringBuilder();
                        var11_13 = "set info - firstFrame = ";
                        var9_11.append((String)var11_13);
                        var9_11.append((String)var14_16);
                        var14_16 = ", avatar = ";
                        var9_11.append((String)var14_16);
                        var9_11.append((String)var4_4);
                        var17_19 = var9_11.toString();
                        var18_20 = 4;
                        a$a.f((a$a)var12_14, (String)var13_15, var17_19, false, var18_20, null);
                    } else {
                        var14_16 = var1_1.getMedia();
                        if (var14_16 != null && (var14_16 = var14_16.getFirstFrame()) != null && (var9_11 = var14_16.getUrl()) != null) {
                            var4_4 = ej.f.a;
                            var10_12 = jn.b.e.a();
                            var7_9 = 12;
                            var12_14 = null;
                            var19_21 = 0;
                            var5_5 = null;
                            var6_7 = false;
                            var14_16 = f$a.e((f$a)var4_4, (String)var9_11, var10_12, false, false, var7_9, null);
                            var14_16 = Glide.with(this.getContext()).load((String)var14_16);
                            var4_4 = this.b.i;
                            var14_16.into((ImageView)var4_4);
                        }
                        var14_16 = ej.f.a;
                        var4_4 = this.getContext();
                        var9_11 = "getContext(...)";
                        Intrinsics.g(var4_4, (String)var9_11);
                        var14_16 = var14_16.m((Context)var4_4);
                        var4_4 = var1_1.getUser();
                        if (var4_4 == null || (var4_4 = var4_4.getAvatar()) == null) {
                            var4_4 = "";
                        }
                        var14_16 = var14_16.g((String)var4_4);
                        var16_18 = this.b.q.getWidth();
                        var14_16 = var14_16.m(var16_18);
                        var16_18 = this.b.q.getHeight();
                        var14_16 = var14_16.c(var16_18);
                        var4_4 = this.b.q;
                        var9_11 = "ivVideoAvatar";
                        Intrinsics.g(var4_4, (String)var9_11);
                        var14_16.d((ImageView)var4_4);
                    }
                    var14_16 = this.g;
                    var4_4 = "ivSave";
                    var9_11 = "nsPostDes";
                    if (var14_16 == null || (var14_16 = var14_16.getSubject()) == null) break block23;
                    var14_16 = var14_16.getSubjectType();
                    var11_13 = SubjectType.SHORT_TV;
                    var10_12 = var11_13.getValue();
                    if (var14_16 == null || (var2_2 = var14_16.intValue()) != var10_12) break block23;
                    var1_1 = this.b.G;
                    var2_2 = 1099956224;
                    var15_17 = 18.0f;
                    var1_1.setTextSize(var15_17);
                    var1_1 = this.b.t;
                    Intrinsics.g(var1_1, (String)var9_11);
                    jg.c.g((View)var1_1);
                    var1_1 = this.b.o;
                    Intrinsics.g(var1_1, (String)var4_4);
                    jg.c.g((View)var1_1);
                    break block24;
                }
                var14_16 = this.b.t;
                Intrinsics.g(var14_16, (String)var9_11);
                jg.c.k((View)var14_16);
                var14_16 = this.b.o;
                Intrinsics.g(var14_16, (String)var4_4);
                jg.c.k((View)var14_16);
                this.j0();
                this.b.G.setTextSize(16.0f);
                var14_16 = this.b.g;
                var11_13 = new Ref$BooleanRef();
                var11_13.element = true;
                var4_4 = new ImmVideoItemView$g((Ref$BooleanRef)var11_13);
                var14_16.setExpandListener((ExpandView$c)var4_4);
                var4_4 = var1_1.getTitle();
                var16_18 = (int)TextUtils.isEmpty((CharSequence)var4_4);
                if (var16_18 == 0) ** GOTO lbl123
                var4_4 = var1_1.getContent();
                if (var4_4 != null) {
                    var4_4 = StringsKt.n1((CharSequence)var4_4).toString();
                } else {
                    while (true) {
                        var16_18 = 0;
                        var4_4 = null;
                        break block22;
                        break;
                    }
lbl123:
                    // 1 sources

                    var4_4 = var1_1.getContent();
                    var16_18 = (int)TextUtils.isEmpty((CharSequence)var4_4);
                    if (var16_18 != 0) {
                        if ((var4_4 = var1_1.getTitle()) == null) ** continue;
                        var4_4 = StringsKt.n1((CharSequence)var4_4).toString();
                    } else {
                        var4_4 = var1_1.getTitle();
                        if (var4_4 != null) {
                            var4_4 = StringsKt.n1((CharSequence)var4_4).toString();
                        } else {
                            var16_18 = 0;
                            var4_4 = null;
                        }
                        var9_11 = var1_1.getContent();
                        if (var9_11 != null) {
                            var9_11 = StringsKt.n1((CharSequence)var9_11).toString();
                        } else {
                            var8_10 = 0;
                            var9_11 = null;
                        }
                        var5_5 = new StringBuilder();
                        var5_5.append((String)var4_4);
                        var5_5.append("\n");
                        var5_5.append((String)var9_11);
                        var4_4 = var5_5.toString();
                    }
                }
            }
            var9_11 = this.g;
            if (var9_11 == null || (var9_11 = var9_11.getSubject()) == null) ** GOTO lbl-1000
            var9_11 = var9_11.getSubjectType();
            var5_5 = SubjectType.SHORT_TV;
            var19_21 = var5_5.getValue();
            if (var9_11 != null && (var8_10 = var9_11.intValue()) == var19_21) {
                var4_4 = var1_1.getSubject();
                if (var4_4 != null) {
                    var3_3 = var4_4.getDescription();
                }
            } else lbl-1000:
            // 2 sources

            {
                var3_3 = var4_4;
            }
            if ((var16_18 = (int)TextUtils.isEmpty((CharSequence)var3_3)) != 0) {
                Intrinsics.e(var14_16);
                jg.c.g((View)var14_16);
            } else {
                Intrinsics.e(var14_16);
                jg.c.k((View)var14_16);
                var5_5 = new Ref$ObjectRef();
                var12_14 = new ImmVideoItemView$h((Ref$ObjectRef)var5_5);
                var4_4 = var13_15;
                var9_11 = var14_16;
                var13_15 = new k((ExpandView)var14_16, (Ref$BooleanRef)var11_13, (Ref$ObjectRef)var5_5, (PostSubjectItem)var1_1, this);
                var1_1 = com.transsion.baseui.util.l.b((TextView)var14_16, (CharSequence)var3_3, false, (com.transsion.baseui.util.g)var12_14, (Function2)var13_15);
                var14_16.setTitle((CharSequence)var1_1);
            }
            Intrinsics.e(var14_16);
        }
    }

    public static /* synthetic */ Unit q(ExpandView expandView, Ref$BooleanRef ref$BooleanRef, Ref$ObjectRef ref$ObjectRef, PostSubjectItem postSubjectItem, ImmVideoItemView immVideoItemView, View view, String string2) {
        return ImmVideoItemView.q0(expandView, ref$BooleanRef, ref$ObjectRef, postSubjectItem, immVideoItemView, view, string2);
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final Unit q0(ExpandView object, Ref$BooleanRef object2, Ref$ObjectRef object3, PostSubjectItem object4, ImmVideoItemView immVideoItemView, View object5, String string2) {
        DownloadManagerApi downloadManagerApi;
        Object object6;
        Object object7;
        int n8;
        int n9;
        block14: {
            block13: {
                int n10;
                object5 = ((AppCompatTextView)object).getText();
                int n11 = object5.length();
                n9 = ((Ref$BooleanRef)object2).element;
                n8 = 1;
                object7 = null;
                if (n9 == 0 || (object2 = (List)((Ref$ObjectRef)object3).element) == null) {
                    n10 = 0;
                    object3 = null;
                } else {
                    int n12;
                    object2 = ((Iterable)object2).iterator();
                    n10 = 0;
                    object3 = null;
                    while ((n12 = object2.hasNext()) != 0) {
                        object6 = (UrlContent)object2.next();
                        int n13 = ((UrlContent)object6).getIndexOfUrl();
                        int n14 = ((UrlContent)object6).getIndexOfUrl();
                        object6 = ((UrlContent)object6).getUrl();
                        n12 = ((String)object6).length();
                        n14 += n12;
                        if (n13 > n11 || n14 < n11 || n13 > n11 || n11 >= ++n14) continue;
                        n10 = n8;
                    }
                }
                if (n10 != 0) {
                    ((View)object).performClick();
                    return Unit.a;
                }
                object2 = ((PostSubjectItem)object4).getSubject();
                if (object2 == null || (object2 = ((Subject)object2).getSubjectId()) == null) break block13;
                n9 = object2.length();
                if (n9 > 0) {
                    n9 = n8;
                } else {
                    n9 = 0;
                    object2 = null;
                }
                if (n9 == n8) break block14;
            }
            n8 = 0;
            downloadManagerApi = null;
        }
        n9 = 0;
        object2 = null;
        if (n8 == 0) {
            object3 = TheRouter.c("/web/web");
            object4 = "url";
            object3 = ((Navigator)object3).K((String)object4, string2);
            object = ((View)object).getContext();
            int n15 = 2;
            Navigator.x((Navigator)object3, (Context)object, null, n15, null);
            return Unit.a;
        }
        downloadManagerApi = DownloadManagerApi.j.a();
        object = ((View)object).getContext();
        object3 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
        Intrinsics.f(object, (String)object3);
        object7 = object;
        object7 = (FragmentActivity)object;
        object6 = ((PostSubjectItem)object4).getSubject();
        Intrinsics.e(string2);
        object = immVideoItemView.g;
        Object object8 = object != null ? (object = ((PostSubjectItem)object).getOps()) : null;
        object = ((PostSubjectItem)object4).getSubject();
        if (object == null || (object = ((Subject)object).getResourceDetector()) == null || (object = ((ResourceDetectors)object).getResourceLink()) == null) {
            object = "";
        }
        Object object9 = object;
        object = ((PostSubjectItem)object4).getUser();
        if (object != null) {
            object2 = ((User)object).getNickname();
        }
        String string3 = "post_video_detail";
        downloadManagerApi.U((FragmentActivity)object7, (Subject)object6, string2, string3, (String)object8, (String)object9, (String)object2);
        return Unit.a;
    }

    public static /* synthetic */ void r(ImmVideoItemView immVideoItemView, CommentBean commentBean, PostSubjectItem postSubjectItem, View view) {
        ImmVideoItemView.g0(immVideoItemView, commentBean, postSubjectItem, view);
    }

    public static /* synthetic */ boolean s(View view, MotionEvent motionEvent) {
        return ImmVideoItemView.D(view, motionEvent);
    }

    private final void setBottomRoomModuleData(PostSubjectItem object) {
        int n8;
        Object object2 = this.b.r.g;
        Object object3 = ((PostSubjectItem)object).getGroup();
        String string2 = null;
        if (object3 != null) {
            object3 = ((Group)object3).getName();
        } else {
            n8 = 0;
            object3 = null;
        }
        ((TextView)object2).setText((CharSequence)object3);
        object2 = ej.f.a;
        object3 = this.getContext();
        String string3 = "getContext(...)";
        Intrinsics.g(object3, string3);
        object2 = ((f$a)object2).m((Context)object3);
        object3 = ((PostSubjectItem)object).getGroup();
        if (object3 == null || (object3 = ((Group)object3).getAvatar()) == null) {
            if ((object = ((PostSubjectItem)object).getGroup()) != null && (object = ((Group)object).getCover()) != null) {
                string2 = ((Cover)object).getUrl();
            }
            object3 = string2 == null ? "" : string2;
        }
        object = ((f$b)object2).g((String)object3);
        int n9 = 32;
        n8 = dk.a.b(n9);
        object = ((f$b)object).m(n8);
        n9 = dk.a.b(n9);
        object = ((f$b)object).c(n9);
        object2 = this.b.r.c;
        Intrinsics.g(object2, "ivRoomCover");
        ((f$b)object).d((ImageView)object2);
    }

    private final void setBottomSubjectAndRoomVisibility(boolean bl, boolean bl2) {
        ak.g g9 = ak.g.a;
        int n8 = g9.b();
        String string2 = "llRoomTag";
        String string3 = "vSubjectRoomLine";
        String string4 = "clSubjectContent";
        String string5 = "getRoot(...)";
        int n9 = 8;
        if (n8 != 0) {
            View view = this.b.r.b();
            Intrinsics.g(view, string5);
            if (bl2) {
                n8 = 0;
                g9 = null;
            } else {
                n8 = n9;
            }
            view.setVisibility(n8);
            view = this.b.r.b;
            Intrinsics.g(view, string4);
            jg.c.g(view);
            view = this.b.r.m;
            Intrinsics.g(view, string3);
            jg.c.g(view);
            view = this.b.r.f;
            Intrinsics.g(view, string2);
            if (bl2) {
                n9 = 0;
            }
            view.setVisibility(n9);
            return;
        }
        if (bl) {
            View view = this.b.r.b();
            Intrinsics.g(view, string5);
            jg.c.k(view);
            view = this.b.r.b;
            Intrinsics.g(view, string4);
            jg.c.k(view);
            view = this.b.r.m;
            Intrinsics.g(view, string3);
            if (bl2) {
                n8 = 0;
                g9 = null;
            } else {
                n8 = n9;
            }
            view.setVisibility(n8);
            view = this.b.r.f;
            Intrinsics.g(view, string2);
            if (bl2) {
                n9 = 0;
            }
            view.setVisibility(n9);
        } else {
            View view = this.b.r.b();
            Intrinsics.g(view, string5);
            if (bl2) {
                n8 = 0;
                g9 = null;
            } else {
                n8 = n9;
            }
            view.setVisibility(n8);
            view = this.b.r.b;
            Intrinsics.g(view, string4);
            jg.c.g(view);
            view = this.b.r.m;
            Intrinsics.g(view, string3);
            jg.c.g(view);
            view = this.b.r.f;
            Intrinsics.g(view, string2);
            if (bl2) {
                n9 = 0;
            }
            view.setVisibility(n9);
        }
    }

    private final void setBottomSubjectModuleData(PostSubjectItem object) {
        int n8;
        String[] stringArray;
        String string2;
        int n9;
        Object object2 = ej.f.a;
        Object object3 = this.getContext();
        Intrinsics.g(object3, "getContext(...)");
        object2 = ((f$a)object2).m((Context)object3);
        object3 = ((PostSubjectItem)object).getSubject();
        Object object4 = "";
        if (object3 == null || (object3 = ((Subject)object3).getCover()) == null || (object3 = ((Cover)object3).getUrl()) == null) {
            object3 = object4;
        }
        object2 = ((f$b)object2).g((String)object3);
        int n10 = 32;
        int n11 = dk.a.b(n10);
        object2 = ((f$b)object2).m(n11);
        n10 = dk.a.b(n10);
        object2 = ((f$b)object2).c(n10);
        object3 = ((PostSubjectItem)object).getSubject();
        if (object3 == null || (object3 = ((Subject)object3).getCover()) == null || (object3 = ((Cover)object3).getThumbnail()) == null) {
            object3 = object4;
        }
        object2 = ((f$b)object2).l((String)object3);
        object3 = this.b.r.d;
        Object object5 = "ivSubjectCover";
        Intrinsics.g(object3, (String)object5);
        ((f$b)object2).d((ImageView)object3);
        object2 = this.b.r.j;
        object3 = ((PostSubjectItem)object).getSubject();
        if (object3 == null || (object3 = ((Subject)object3).getTitle()) == null) {
            object3 = object4;
        }
        ((TextView)object2).setText((CharSequence)object3);
        object2 = ((PostSubjectItem)object).getSubject();
        n10 = 0;
        object3 = null;
        if (object2 != null) {
            object2 = ((Subject)object2).getSubjectType();
        } else {
            n9 = 0;
            object2 = null;
        }
        n9 = com.transsion.moviedetailapi.g.a((Integer)object2);
        object5 = this.b.r.e;
        ((AppCompatImageView)object5).setImageResource(n9);
        object2 = ((PostSubjectItem)object).getSubject();
        if (object2 != null) {
            object2 = ((Subject)object2).getReleaseDate();
        } else {
            n9 = 0;
            object2 = null;
        }
        object2 = com.blankj.utilcode.util.c0.l((String)object2, "yyyy-MM-dd");
        object5 = Calendar.getInstance();
        ((Calendar)object5).setTime((Date)object2);
        object2 = this.b.r.h;
        int n12 = 1;
        n11 = ((Calendar)object5).get(n12);
        object5 = String.valueOf(n11);
        ((TextView)object2).setText((CharSequence)object5);
        object2 = ((PostSubjectItem)object).getSubject();
        if (object2 != null) {
            object3 = ((Subject)object2).getGenre();
        }
        if (object3 != null && (n9 = object3.length()) != 0 && (object = ((PostSubjectItem)object).getSubject()) != null && (string2 = ((Subject)object).getGenre()) != null && (object = StringsKt.S0(string2, stringArray = new String[]{", "}, false, 0, n8 = 6, null)) != null && (object = (String)CollectionsKt.k0((List)object)) != null) {
            object4 = object;
        }
        object = this.b.r.i;
        object2 = "tvSubjectGenre";
        Intrinsics.g(object, (String)object2);
        n10 = object4.length();
        n11 = 0;
        object5 = null;
        if (n10 > 0) {
            n10 = n12;
        } else {
            n10 = 0;
            object3 = null;
        }
        int n13 = 8;
        if (n10 != 0) {
            n10 = 0;
            object3 = null;
        } else {
            n10 = n13;
        }
        ((View)object).setVisibility(n10);
        object = this.b.r.i;
        Intrinsics.g(object, (String)object2);
        n9 = object4.length();
        if (n9 <= 0) {
            n12 = 0;
        }
        if (n12 == 0) {
            n11 = n13;
        }
        ((View)object).setVisibility(n11);
        this.b.r.i.setText((CharSequence)object4);
    }

    /*
     * Unable to fully structure code
     */
    private final void setContentVisibility(boolean var1_1) {
        block11: {
            block7: {
                block10: {
                    block9: {
                        block8: {
                            var2_2 = this;
                            var3_3 = "tvComment";
                            var4_4 = "tvShare";
                            var5_5 = "tvLike";
                            var6_6 = "progressBar";
                            var7_7 = "nsPostDes";
                            var8_8 = "getRoot(...)";
                            var9_9 = "ivVideoAvatar";
                            var10_10 = "ivShortCover";
                            var11_11 = "ivDownload";
                            var12_12 = "tvTitle";
                            var13_13 = "tvShortTvEp";
                            var14_14 = "clHotComment";
                            var15_15 = "ivSave";
                            var16_16 = "tvFavorite";
                            if (!var1_1) break block7;
                            var17_17 = this.g;
                            if (var17_17 == null || (var17_17 = var17_17.getSubject()) == null) break block8;
                            var17_17 = var17_17.getSubjectType();
                            var18_19 = SubjectType.SHORT_TV;
                            var19_21 = var16_16;
                            var20_22 = var18_19.getValue();
                            if (var17_17 == null || (var21_23 = var17_17.intValue()) != var20_22) break block9;
                            var7_7 = this.b.F;
                            Intrinsics.g(var7_7, var13_13);
                            jg.c.k((View)var7_7);
                            var7_7 = this.b.G;
                            Intrinsics.g(var7_7, var12_12);
                            jg.c.k((View)var7_7);
                            var7_7 = this.b.j;
                            Intrinsics.g(var7_7, var11_11);
                            jg.c.k((View)var7_7);
                            var7_7 = this.b.p;
                            Intrinsics.g(var7_7, (String)var10_10);
                            jg.c.k((View)var7_7);
                            break block10;
                        }
                        var19_21 = var16_16;
                    }
                    var10_10 = var2_2.b.q;
                    Intrinsics.g(var10_10, (String)var9_9);
                    jg.c.k((View)var10_10);
                    var9_9 = var2_2.b.r.b();
                    Intrinsics.g(var9_9, (String)var8_8);
                    jg.c.k((View)var9_9);
                    var8_8 = var2_2.b.t;
                    Intrinsics.g(var8_8, (String)var7_7);
                    jg.c.k((View)var8_8);
                    var7_7 = var2_2.b.o;
                    Intrinsics.g(var7_7, var15_15);
                    jg.c.k((View)var7_7);
                }
                var7_7 = var2_2.b.u;
                Intrinsics.g(var7_7, (String)var6_6);
                jg.c.k((View)var7_7);
                var6_6 = var2_2.b.C;
                Intrinsics.g(var6_6, (String)var5_5);
                jg.c.k((View)var6_6);
                var5_5 = var2_2.b.E;
                Intrinsics.g(var5_5, (String)var4_4);
                jg.c.k((View)var5_5);
                var4_4 = var2_2.b.x;
                Intrinsics.g(var4_4, (String)var3_3);
                jg.c.k((View)var4_4);
                var22_25 = var2_2.y;
                if (var22_25) {
                    var3_3 = var2_2.b.d;
                    Intrinsics.g(var3_3, (String)var14_14);
                    jg.c.k((View)var3_3);
                }
                if (var22_25 = var2_2.z) {
                    var3_3 = var2_2.b.y;
                    var16_16 = var19_21;
                    Intrinsics.g(var3_3, var19_21);
                    jg.c.k((View)var3_3);
                } else {
                    var16_16 = var19_21;
                }
                var3_3 = var2_2.b.y;
                Intrinsics.g(var3_3, var16_16);
                jg.c.k((View)var3_3);
                break block11;
            }
            var17_18 = this.b.d;
            Intrinsics.g(var17_18, (String)var14_14);
            var21_24 = var17_18.getVisibility();
            var18_20 = var3_3;
            var22_26 = 1;
            if (var21_24 == 0) {
                this.y = var22_26;
                var17_18 = this.b.d;
                Intrinsics.g(var17_18, (String)var14_14);
                jg.c.h(var17_18);
            }
            var14_14 = var2_2.b.y;
            Intrinsics.g(var14_14, var16_16);
            var23_27 = var14_14.getVisibility();
            if (var23_27 == 0) {
                var2_2.z = var22_26;
                var3_3 = var2_2.b.y;
                Intrinsics.g(var3_3, var16_16);
                jg.c.h((View)var3_3);
            }
            if ((var3_3 = var2_2.g) == null || (var3_3 = var3_3.getSubject()) == null) ** GOTO lbl-1000
            var3_3 = var3_3.getSubjectType();
            var14_14 = SubjectType.SHORT_TV;
            var23_27 = var14_14.getValue();
            if (var3_3 != null && (var22_26 = var3_3.intValue()) == var23_27) {
                var3_3 = var2_2.b.F;
                Intrinsics.g(var3_3, var13_13);
                jg.c.h((View)var3_3);
                var3_3 = var2_2.b.G;
                Intrinsics.g(var3_3, var12_12);
                jg.c.h((View)var3_3);
                var3_3 = var2_2.b.j;
                Intrinsics.g(var3_3, var11_11);
                jg.c.h((View)var3_3);
                var3_3 = var2_2.b.p;
                Intrinsics.g(var3_3, (String)var10_10);
                jg.c.h((View)var3_3);
            } else lbl-1000:
            // 2 sources

            {
                var3_3 = var2_2.b.q;
                Intrinsics.g(var3_3, (String)var9_9);
                jg.c.h((View)var3_3);
                var3_3 = var2_2.b.r.b();
                Intrinsics.g(var3_3, (String)var8_8);
                jg.c.h((View)var3_3);
                var3_3 = var2_2.b.t;
                Intrinsics.g(var3_3, (String)var7_7);
                jg.c.h((View)var3_3);
                var3_3 = var2_2.b.o;
                Intrinsics.g(var3_3, var15_15);
                jg.c.h((View)var3_3);
            }
            var3_3 = var2_2.b.u;
            Intrinsics.g(var3_3, (String)var6_6);
            jg.c.h((View)var3_3);
            var3_3 = var2_2.b.C;
            Intrinsics.g(var3_3, (String)var5_5);
            jg.c.h((View)var3_3);
            var3_3 = var2_2.b.E;
            Intrinsics.g(var3_3, (String)var4_4);
            jg.c.h((View)var3_3);
            var3_3 = var2_2.b.o;
            Intrinsics.g(var3_3, var15_15);
            jg.c.h((View)var3_3);
            var3_3 = var2_2.b.x;
            var4_4 = var18_20;
            Intrinsics.g(var3_3, var18_20);
            jg.c.h((View)var3_3);
        }
    }

    public static /* synthetic */ void setData$default(ImmVideoItemView immVideoItemView, PostSubjectItem postSubjectItem, Fragment fragment, Integer n8, boolean bl, String string2, String string3, boolean bl2, String string4, String string5, boolean bl3, int n9, Object object) {
        int n10 = n9;
        int n11 = n9 & 0x40;
        boolean bl4 = n11 != 0 ? false : bl2;
        n11 = n10 & 0x80;
        Object object2 = "";
        Object object3 = n11 != 0 ? object2 : string4;
        n11 = n10 & 0x100;
        Object object4 = n11 != 0 ? object2 : string5;
        boolean bl5 = (n10 &= 0x200) != 0 ? false : bl3;
        object2 = immVideoItemView;
        immVideoItemView.setData(postSubjectItem, fragment, n8, bl, string2, string3, bl4, (String)object3, (String)object4, bl5);
    }

    private final void setLoading(boolean bl) {
        String string2 = "progressBar";
        String string3 = "clLoading";
        if (bl) {
            View view = this.b.e;
            Intrinsics.g(view, string3);
            jg.c.k(view);
            view = this.b.u;
            Intrinsics.g(view, string2);
            jg.c.g(view);
            view = this.b.e;
            ((ClipLoading)view).start();
        } else {
            View view = this.b.u;
            Intrinsics.g(view, string2);
            jg.c.k(view);
            view = this.b.e;
            Intrinsics.g(view, string3);
            jg.c.g(view);
            view = this.b.e;
            ((ClipLoading)view).stop();
        }
    }

    public static /* synthetic */ void t(ImmVideoItemView immVideoItemView, String string2) {
        ImmVideoItemView.x(immVideoItemView, string2);
    }

    public static /* synthetic */ ILoginApi u() {
        return ImmVideoItemView.E();
    }

    public static /* synthetic */ void v(ImmVideoItemView immVideoItemView) {
        ImmVideoItemView.Q(immVideoItemView);
    }

    private static final com.transsnet.downloader.manager.g w() {
        p$a p$a = com.transsnet.downloader.manager.p.a;
        Application application = Utils.a();
        return p$a.a(application);
    }

    private static final void x(ImmVideoItemView immVideoItemView, String string2) {
        immVideoItemView.y(string2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final void y(String object) {
        Object object2;
        int n8;
        int n9;
        if (object == null) return;
        int n10 = ((String)object).hashCode();
        if (n10 != (n9 = -1550083459)) {
            n9 = -877500447;
            if (n10 != n9) {
                n9 = 525878142;
                if (n10 != n9 || (n8 = (int)(((String)object).equals(object2 = "favorite_add") ? 1 : 0)) == 0) return;
                n8 = com.transsnet.downloader.R$string.short_tv_favorite_toast;
                object = n8;
            } else {
                object2 = "favorite_fail";
                n8 = ((String)object).equals(object2) ? 1 : 0;
                if (n8 == 0) return;
                n8 = com.tn.lib.widget.R$string.failed_toast;
                object = n8;
            }
        } else {
            object2 = "favorite_cancel";
            n8 = ((String)object).equals(object2) ? 1 : 0;
            if (n8 == 0) return;
            n8 = com.transsnet.downloader.R$string.short_tv_favorite_remove_toast;
            object = n8;
        }
        if (object == null) return;
        n8 = ((Number)object).intValue();
        object2 = uh.b.a;
        ((b$a)object2).d(n8);
    }

    private final void z(String object) {
        Object object2 = lg.a.a;
        String string2 = this.a;
        object = this.j;
        String[] stringArray = new StringBuilder();
        stringArray.append("finishAfterReport, position = ");
        stringArray.append(object);
        object = stringArray.toString();
        stringArray = new String[]{object};
        int n8 = 4;
        a$a.r((a$a)object2, string2, stringArray, false, n8, null);
        object = this.c;
        if (object != null && (object = ((PostDetailViewModel)object).C()) != null) {
            object2 = this.j;
            ((b0)object).q(object2);
        }
    }

    public final void app2Background() {
        b b9 = this.t;
        if (b9 != null) {
            boolean bl = true;
            b9.d(bl);
        }
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, mo.d d9) {
        com.transsion.player.orplayer.f$a.a(this, bl, n8, n9, d9);
    }

    public final FrameLayout getPlayerContainer() {
        FrameLayout frameLayout = this.b.h;
        Intrinsics.g(frameLayout, "flContainer");
        return frameLayout;
    }

    public final Integer getPosition() {
        return this.j;
    }

    public void initPlayer() {
        com.transsion.player.orplayer.f$a.b(this);
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e e9) {
        com.transsion.player.orplayer.f$a.c(this, e9);
    }

    protected void onAttachedToWindow() {
        Object object;
        super.onAttachedToWindow();
        Object object2 = this.h;
        if (object2 != null && (object2 = ((Fragment)object2).getViewLifecycleOwner()) != null && (object = this.d) != null && (object = ((ShortTvPlayListViewModel)object).f()) != null) {
            c0 c02 = this.S;
            ((LiveData)object).j((u)object2, c02);
        }
        object2 = this.getDownloadManager();
        object = this.Q;
        object2.e((m0)object);
    }

    public void onBufferedPosition(long l8, ao.e e9) {
        com.transsion.player.orplayer.f$a.d(this, l8, e9);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void onClick(View view) {
        int n8;
        Object object;
        int n9;
        ImmVideoItemView immVideoItemView = this;
        Subject subject = null;
        if (view != null) {
            n9 = view.getId();
            object = n9;
        } else {
            n9 = 0;
            object = null;
        }
        int n10 = R$id.tv_like;
        if (object != null && (n8 = ((Integer)object).intValue()) == n10) {
            this.O(view);
            return;
        }
        n10 = R$id.tv_comment;
        if (object == null || (n8 = ((Integer)object).intValue()) != n10) {
            n10 = R$id.clHotComment;
            if (object == null || (n8 = ((Integer)object).intValue()) != n10) {
                int n11;
                n10 = R$id.tv_share;
                if (object != null && (n8 = ((Integer)object).intValue()) == n10) {
                    this.T(view);
                    return;
                }
                n10 = R$id.iv_save;
                if (object != null && (n8 = ((Integer)object).intValue()) == n10) {
                    this.S(view);
                    return;
                }
                n10 = R$id.iv_video_avatar;
                if (object != null && (n8 = ((Integer)object).intValue()) == n10) {
                    this.F(view);
                    return;
                }
                n10 = R$id.ev_post_des;
                if (object != null) {
                    n8 = (Integer)object;
                    if (n8 == n10) return;
                }
                n10 = R$id.cl_subject_content;
                if (object != null && (n8 = ((Integer)object).intValue()) == n10) {
                    this.H(view);
                    return;
                }
                n10 = R$id.ll_room_tag;
                if (object != null && (n8 = ((Integer)object).intValue()) == n10) {
                    this.G(view);
                    return;
                }
                n10 = R$id.tvShortTvEp;
                n8 = 1;
                if (object != null && (n11 = ((Integer)object).intValue()) == n10) {
                    object = immVideoItemView.h;
                    if (object == null) return;
                    if ((object = ((Fragment)object).getContext()) == null) return;
                    Object object2 = immVideoItemView.g;
                    if (object2 == null) return;
                    if ((object2 = ((PostSubjectItem)object2).getSubject()) == null) return;
                    Object object3 = immVideoItemView.g;
                    if (object3 != null) {
                        object3 = ((PostSubjectItem)object3).getOps();
                    } else {
                        n11 = 0;
                        object3 = null;
                    }
                    ((Subject)object2).setOps((String)object3);
                    object3 = TheRouter.c(ls.a.a.b());
                    String string2 = "id";
                    object2 = ((Subject)object2).getSubjectId();
                    object2 = ((Navigator)object3).K(string2, (String)object2);
                    object3 = "ep";
                    object2 = ((Navigator)object2).F((String)object3, n8);
                    Object object4 = immVideoItemView.g;
                    if (object4 != null) {
                        object4 = ((PostSubjectItem)object4).getOps();
                    } else {
                        n8 = 0;
                        object4 = null;
                    }
                    object3 = "ops";
                    object2 = ((Navigator)object2).K((String)object3, (String)object4);
                    n8 = 2;
                    Navigator.x((Navigator)object2, (Context)object, null, n8, null);
                    return;
                }
                n10 = R$id.iv_download;
                if (object == null || (n11 = ((Integer)object).intValue()) != n10) {
                    n10 = R$id.iv_short_cover;
                    if (object == null || (n11 = ((Integer)object).intValue()) != n10) {
                        n10 = R$id.tv_title;
                        if (object == null) {
                            return;
                        }
                        n9 = (Integer)object;
                        if (n9 != n10) return;
                    }
                }
                DownloadManagerApi downloadManagerApi = DownloadManagerApi.j.a();
                object = this.getContext();
                String string3 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
                Intrinsics.f(object, string3);
                Object object5 = object;
                object5 = (FragmentActivity)object;
                object = immVideoItemView.g;
                Object object6 = object != null && (object = ((PostSubjectItem)object).getSubject()) != null ? (object = ((Subject)object).getOps()) : null;
                n9 = view.getId();
                n10 = R$id.iv_download;
                if (n9 != n10) {
                    n8 = 0;
                    Object var12_16 = null;
                }
                int n12 = n8;
                object = immVideoItemView.g;
                if (object != null) {
                    subject = ((PostSubjectItem)object).getSubject();
                }
                int n13 = 384;
                String string4 = "postdetail_video";
                String string5 = "";
                String string6 = "download_subject";
                DownloadManagerApi.e0(downloadManagerApi, (FragmentActivity)object5, string4, string5, (String)object6, string6, n12 != 0, subject, null, null, n13, null);
                return;
            }
        }
        this.N(view);
    }

    public void onCompletion(ao.e object) {
        Object object2 = lg.a.a;
        Object object3 = this.a;
        String[] stringArray = new String[]{"player- onCompletion"};
        int n8 = 4;
        int n9 = 0;
        String string2 = null;
        a$a.r((a$a)object2, (String)object3, stringArray, false, n8, null);
        object = this.g;
        if (object != null && (object = ((PostSubjectItem)object).getSubject()) != null) {
            int n10;
            object = ((Subject)object).getSubjectType();
            object2 = SubjectType.SHORT_TV;
            int n11 = ((SubjectType)((Object)object2)).getValue();
            if (object != null && (n10 = ((Integer)object).intValue()) == n11 && (object = this.h) != null && (object = ((Fragment)object).getContext()) != null && (object2 = this.g) != null && (object2 = ((PostSubjectItem)object2).getSubject()) != null) {
                int n12;
                object3 = this.g;
                stringArray = null;
                if (object3 != null) {
                    object3 = ((PostSubjectItem)object3).getOps();
                } else {
                    n12 = 0;
                    object3 = null;
                }
                ((Subject)object2).setOps((String)object3);
                object3 = TheRouter.c(ls.a.a.b());
                string2 = "id";
                object2 = ((Subject)object2).getSubjectId();
                object2 = ((Navigator)object3).K(string2, (String)object2);
                n9 = 1;
                object2 = ((Navigator)object2).F("ep", n9);
                object3 = this.g;
                if (object3 != null) {
                    object3 = ((PostSubjectItem)object3).getOps();
                } else {
                    n12 = 0;
                    object3 = null;
                }
                string2 = "ops";
                object2 = ((Navigator)object2).K(string2, (String)object3);
                n12 = 2;
                Navigator.x((Navigator)object2, (Context)object, null, n12, null);
                object = this.m;
                if (object != null) {
                    long l8 = 0L;
                    object.seekTo(l8);
                }
            }
        }
    }

    protected void onDetachedFromWindow() {
        Object object;
        super.onDetachedFromWindow();
        Object object2 = this.d;
        if (object2 != null && (object2 = ((ShortTvPlayListViewModel)object2).f()) != null) {
            object = null;
            ((b0)object2).q(null);
        }
        if ((object2 = this.d) != null && (object2 = ((ShortTvPlayListViewModel)object2).f()) != null) {
            object = this.S;
            ((LiveData)object2).o((c0)object);
        }
        object2 = this.getDownloadManager();
        object = this.Q;
        object2.x((m0)object);
    }

    public void onFocusChange(boolean bl) {
        com.transsion.player.orplayer.f$a.g(this, bl);
    }

    public void onIsPlayingChanged(boolean bl) {
        com.transsion.player.orplayer.f$a.h(this, bl);
    }

    public void onLoadingBegin(ao.e object) {
        object = this.t;
        if (object != null) {
            ((b)object).h();
        }
        this.setLoading(true);
    }

    public void onLoadingEnd(ao.e object) {
        object = this.t;
        if (object != null) {
            ((b)object).i();
        }
        this.setLoading(false);
    }

    public void onLoadingProgress(int n8, float f9, ao.e e9) {
        com.transsion.player.orplayer.f$a.m(this, n8, f9, e9);
    }

    public void onLoopingStart() {
        b b9 = this.t;
        if (b9 != null) {
            b9.j();
        }
    }

    public void onMediaItemTransition(String string2) {
        com.transsion.player.orplayer.f$a.p(this, string2);
    }

    public void onPlayError(PlayError object, ao.e object2) {
        long l8;
        Intrinsics.h(object, "errorInfo");
        Object object3 = this.I;
        boolean bl = true;
        ((AtomicBoolean)object3).set(bl);
        this.J = l8 = 0L;
        object3 = this.t;
        if (object3 != null) {
            ((b)object3).k((PlayError)object);
        }
        object3 = lg.a.a;
        String string2 = this.a;
        Integer n8 = ((PlayError)object).getErrorCode();
        object = ((PlayError)object).getErrorMessage();
        object2 = object2 != null ? ((ao.e)object2).k() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> IPlayerListener --> onPlayError()  errorCode:");
        stringBuilder.append(n8);
        stringBuilder.append(" errorMessage:");
        stringBuilder.append((String)object);
        stringBuilder.append(" url:");
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> \u77ed\u64ad\u653e\u5931\u8d25\u4e86");
        object = stringBuilder.toString();
        ((a$a)object3).i("i_media", (String)object, bl);
    }

    public void onPlayErrorChangePayer(TnPlayerType tnPlayerType, ao.e e9) {
        com.transsion.player.orplayer.f$a.s(this, tnPlayerType, e9);
    }

    public void onPlayerRelease(ao.e e9) {
        this.I.set(true);
        this.J = 0L;
    }

    public void onPlayerReset() {
        long l8;
        Object object = lg.a.a;
        Object object2 = this.a;
        int n8 = 4;
        String string2 = "player- onPlayerReset";
        Object object3 = null;
        a$a.f((a$a)object, (String)object2, string2, false, n8, null);
        int n9 = 1;
        this.L = n9;
        object2 = this.I;
        ((AtomicBoolean)object2).set(n9 != 0);
        this.J = l8 = 0L;
        this.setKeepScreenOn(false);
        this.v = false;
        Object object4 = this.t;
        if (object4 != null) {
            com.transsion.postdetail.layer.b.e((b)object4, false, n9, null);
        }
        if ((object = this.g) != null && (object = ((PostSubjectItem)object).getPostId()) != null) {
            object3 = ImmVideoHelper.h.a().j();
            n8 = this.b.u.getProgress();
            long l9 = n8;
            object4 = l9;
            object = (Long)object3.put(object, object4);
        }
        object = this.b.i;
        Intrinsics.g(object, "ivCover");
        jg.c.k((View)object);
        object = this.b.n;
        Intrinsics.g(object, "ivPause");
        jg.c.g((View)object);
        object = this.b.w;
        object3 = "seekBar";
        Intrinsics.g(object, (String)object3);
        jg.c.g((View)object);
        this.b.g.reset();
        object = this.q;
        if (object != null) {
            ((ImmVideoGuideView)object).removeGuide();
        }
        this.m = null;
        this.n = null;
        this.o = null;
        this.A = l8;
    }

    public void onPrepare(ao.e object) {
        a$a a$a;
        long l8;
        Object object2;
        int n8;
        object = this.m;
        int n9 = 0;
        Object object3 = null;
        if (object != null) {
            long l9 = object.getDuration();
            n8 = (int)l9;
        } else {
            n8 = 0;
            object = null;
        }
        this.b.u.setMax(n8);
        AppCompatSeekBar appCompatSeekBar = this.b.w;
        ((ProgressBar)appCompatSeekBar).setMax(n8);
        object = this.g;
        int n10 = 1;
        if (object != null && (object = ((PostSubjectItem)object).getPostId()) != null) {
            String string2;
            int n11;
            String string3;
            long l10;
            boolean bl = this.O;
            long l11 = 0L;
            if (bl) {
                object2 = ep.e.a;
                l10 = ((ep.e)object2).c((String)object);
            } else {
                object2 = ep.c.a.b((String)object);
                l10 = object2 != null ? (Long)object2 : l11;
            }
            object2 = l10;
            l10 = ((Number)object2).longValue();
            l8 = l10 == l11 ? 0 : (l10 < l11 ? -1 : 1);
            if (l8 <= 0) {
                bl = false;
                object2 = null;
            }
            if (object2 != null) {
                l10 = ((Number)object2).longValue();
                a$a = lg.a.a;
                object3 = new StringBuilder();
                object2 = "immvideo seek:";
                ((StringBuilder)object3).append((String)object2);
                ((StringBuilder)object3).append(l10);
                string3 = ((StringBuilder)object3).toString();
                n11 = 4;
                string2 = "PostFeedVideo";
                a$a.v(a$a, string2, string3, false, n11, null);
                object3 = this.m;
                if (object3 != null) {
                    object3.seekTo(l10);
                }
                n9 = n10;
            }
            l10 = (object = (Long)(object2 = ImmVideoHelper.h.a().j()).get(object)) != null ? (Long)object : l11;
            a$a = lg.a.a;
            string2 = this.a;
            n8 = this.b.u.getMax();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("player- onPrepare, duration = ");
            ((StringBuilder)object2).append(n8);
            object = ", progress = ";
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(l10);
            string3 = ((StringBuilder)object2).toString();
            n11 = 4;
            a$a.f(a$a, string2, string3, false, n11, null);
            n8 = l10 == l11 ? 0 : (l10 < l11 ? -1 : 1);
            if (n8 > 0 && n9 == 0) {
                this.A = l10;
                object = this.b.u;
                n9 = (int)l10;
                ((ProgressBar)object).setProgress(n9);
                this.b.w.setProgress(n9);
                object = this.m;
                if (object != null) {
                    object.seekTo(l10);
                }
            }
        }
        if ((n8 = (int)(this.v ? 1 : 0)) == 0 && (n8 = (int)(this.x ? 1 : 0)) == 0 && (object = this.h) != null && (n8 = (int)(((Fragment)object).isVisible() ? 1 : 0)) == n10) {
            object2 = lg.a.a;
            String string4 = this.a;
            int n12 = 4;
            a$a = null;
            String string5 = "player- onPrepare\uff0c play~";
            l8 = 0;
            a$a.f((a$a)object2, string4, string5, false, n12, null);
            object = this.m;
            if (object != null) {
                object.play();
            }
        }
        this.setKeepScreenOn(n10 != 0);
        this.j0();
    }

    public void onProgress(long l8, ao.e object) {
        object = this.I;
        boolean bl = ((AtomicBoolean)object).get();
        if (!bl) {
            return;
        }
        bl = this.w;
        if (bl) {
            return;
        }
        object = this.t;
        if (object != null) {
            ((b)object).l(l8);
        }
        object = this.b.u;
        int n8 = (int)l8;
        ((ProgressBar)object).setProgress(n8);
        this.b.w.setProgress(n8);
        this.P(l8);
    }

    public void onRenderFirstFrame() {
        Object object = lg.a.a;
        String string2 = this.a;
        int n8 = 4;
        String string3 = "player- onRenderFirstFrame";
        a$a.f((a$a)object, string2, string3, false, n8, null);
        object = this.b.i;
        string2 = "ivCover";
        Intrinsics.g(object, string2);
        jg.c.g((View)object);
        object = this.t;
        if (object != null) {
            ((b)object).m();
        }
        this.setLoading(false);
    }

    public void onSetDataSource() {
        this.L = false;
        AtomicBoolean atomicBoolean = this.I;
        boolean bl = true;
        atomicBoolean.set(bl);
        this.J = 0L;
        this.setLoading(bl);
    }

    public void onStateChanged(u object, Lifecycle$Event object2) {
        Object object3 = "source";
        Intrinsics.h(object, (String)object3);
        Intrinsics.h(object2, "event");
        object = ImmVideoItemView$a.a;
        int n8 = ((Enum)object2).ordinal();
        Object object4 = object[n8];
        n8 = 1;
        if (object4 != n8) {
            n8 = 2;
            if (object4 != n8) {
                n8 = 3;
                if (object4 != n8) {
                    n8 = 5;
                    if (object4 == n8) {
                        object = this.h;
                        if (object != null && (object = ((Fragment)object).getLifecycle()) != null) {
                            ((Lifecycle)object).d(this);
                        }
                        if ((object = this.t) != null) {
                            ((b)object).p();
                        }
                    }
                } else {
                    object = this.g;
                    if (object != null && (object = ((PostSubjectItem)object).getPostId()) != null) {
                        object2 = ImmVideoHelper.h.a().j();
                        int n9 = this.b.u.getProgress();
                        long l8 = n9;
                        object3 = l8;
                        object = (Long)object2.put(object, object3);
                    }
                }
            } else {
                object = null;
                this.x = false;
                object4 = this.v;
                if (object4 == false) {
                    object = this.h;
                    if (object != null && (object4 = (Object)((Fragment)object).isVisible()) == false) {
                        object = new d(this);
                        this.post((Runnable)object);
                    } else {
                        object = this.m;
                        if (object != null) {
                            object.play();
                        }
                    }
                }
            }
        } else {
            this.x = n8;
            object = lg.a.a;
            String string2 = this.a;
            int n10 = 4;
            CharSequence charSequence = "player- onPause";
            object3 = object;
            a$a.f((a$a)object, string2, (String)charSequence, false, n10, null);
            object2 = this.m;
            if (object2 != null) {
                object2.pause();
            }
            if ((object2 = this.g) != null && (object2 = ((PostSubjectItem)object2).getPostId()) != null) {
                int n11 = this.b.u.getProgress();
                long l9 = n11;
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append("immvideo savePlayProgress:");
                ((StringBuilder)charSequence).append(l9);
                charSequence = ((StringBuilder)charSequence).toString();
                n10 = 4;
                string2 = "PostFeedVideo";
                object3 = object;
                a$a.v((a$a)object, string2, (String)charSequence, false, n10, null);
                object4 = this.O;
                if (object4 != false) {
                    object = ep.e.a;
                    object3 = this.b.u;
                    n11 = ((ProgressBar)object3).getProgress();
                    l9 = n11;
                    ((ep.e)object).e((String)object2, l9);
                } else {
                    object = ep.c.a;
                    object3 = this.b.u;
                    n11 = ((ProgressBar)object3).getProgress();
                    l9 = n11;
                    ((ep.c)object).c((String)object2, l9);
                }
            }
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean bl;
        boolean bl2;
        Intrinsics.h(motionEvent, "event");
        GestureDetector gestureDetector = this.r;
        if (gestureDetector == null || (bl2 = gestureDetector.onTouchEvent(motionEvent)) != (bl = true)) {
            bl = super.onTouchEvent(motionEvent);
        }
        return bl;
    }

    public void onTracksAudioBitrateChange(int n8) {
        com.transsion.player.orplayer.f$a.C(this, n8);
    }

    public void onTracksChange(mo.c c9) {
        com.transsion.player.orplayer.f$a.D(this, c9);
    }

    public void onTracksVideoBitrateChange(int n8) {
        com.transsion.player.orplayer.f$a.E(this, n8);
    }

    public void onVideoPause(ao.e object) {
        Object object2 = lg.a.a;
        String string2 = this.a;
        int n8 = 4;
        String string3 = "player- onVideoPause";
        a$a.f((a$a)object2, string2, string3, false, n8, null);
        object = this.b.n;
        Intrinsics.g(object, "ivPause");
        jg.c.k((View)object);
        object = this.b.w;
        Intrinsics.g(object, "seekBar");
        jg.c.k((View)object);
        object = this.b.u;
        object2 = "progressBar";
        Intrinsics.g(object, (String)object2);
        jg.c.g((View)object);
        object = this.t;
        if (object != null) {
            ((b)object).n();
        }
        this.setKeepScreenOn(false);
    }

    public void onVideoSizeChanged(int n8, int n9) {
        com.transsion.player.orplayer.f$a.H(this, n8, n9);
    }

    public void onVideoStart(ao.e object) {
        Object object2 = lg.a.a;
        String string2 = this.a;
        int n8 = 4;
        String string3 = "player- onVideoStart";
        a$a.f((a$a)object2, string2, string3, false, n8, null);
        object = this.t;
        if (object != null) {
            ((b)object).o();
        }
        object = this.b.n;
        Intrinsics.g(object, "ivPause");
        jg.c.g((View)object);
        object = this.b.w;
        object2 = "seekBar";
        Intrinsics.g(object, (String)object2);
        jg.c.g((View)object);
        this.setLoading(false);
        boolean bl = true;
        this.setKeepScreenOn(bl);
        object = this.p;
        if (object != null) {
            object.pause();
        }
    }

    public final void setData(PostSubjectItem object, Fragment object2, Integer object3, boolean bl, String object4, String object5, boolean bl2, String string2, String string3, boolean bl3) {
        int n8;
        Intrinsics.h(object, "item");
        Intrinsics.h(object2, "fragment");
        Intrinsics.h(string2, "commentId");
        Intrinsics.h(string3, "pageFrom");
        Object object6 = new b();
        this.t = object6;
        ((b)object6).s((String)object4);
        object6 = this.t;
        if (object6 != null) {
            ((b)object6).r((String)object5);
        }
        if ((object5 = this.t) != null) {
            object6 = ((PostSubjectItem)object).getPostId();
            if (object6 == null) {
                object6 = "";
            }
            ((b)object5).x((String)object6, (PostSubjectItem)object);
        }
        if ((object5 = this.t) != null) {
            int n9;
            object6 = ((PostSubjectItem)object).getSubject();
            if (object6 != null && (object6 = ((Subject)object6).getSubjectType()) != null) {
                n9 = (Integer)object6;
            } else {
                n9 = 0;
                object6 = null;
            }
            ((b)object5).y(n9);
        }
        this.h = object2;
        Object object7 = bl;
        this.i = object7;
        this.k = object4;
        this.j = object3;
        this.K = bl2;
        this.l = string2;
        this.H = string3;
        this.O = bl3;
        ((Fragment)object2).getLifecycle().a(this);
        object3 = new ImmVideoItemView$setData$$inlined$viewModels$default$1((Fragment)object2);
        object7 = Reflection.b(PostDetailViewModel.class);
        object4 = new ImmVideoItemView$setData$$inlined$viewModels$default$2((Function0)object3);
        object5 = new ImmVideoItemView$setData$$inlined$viewModels$default$3((Function0)object3, (Fragment)object2);
        this.c = object3 = ImmVideoItemView.Z(FragmentViewModelLazyKt.a((Fragment)object2, (KClass)object7, (Function0)object4, (Function0)object5));
        object3 = new ImmVideoItemView$setData$$inlined$viewModels$default$4((Fragment)object2);
        object7 = Reflection.b(ShortTvPlayListViewModel.class);
        object4 = new ImmVideoItemView$setData$$inlined$viewModels$default$5((Function0)object3);
        object5 = new ImmVideoItemView$setData$$inlined$viewModels$default$6((Function0)object3, (Fragment)object2);
        this.d = object3 = ImmVideoItemView.a0(FragmentViewModelLazyKt.a((Fragment)object2, (KClass)object7, (Function0)object4, (Function0)object5));
        object3 = new ImmVideoItemView$setData$$inlined$viewModels$default$7((Fragment)object2);
        object7 = Reflection.b(CommentViewModel.class);
        object4 = new ImmVideoItemView$setData$$inlined$viewModels$default$8((Function0)object3);
        object5 = new ImmVideoItemView$setData$$inlined$viewModels$default$9((Function0)object3, (Fragment)object2);
        this.e = object2 = ImmVideoItemView.b0(FragmentViewModelLazyKt.a((Fragment)object2, (KClass)object7, (Function0)object4, (Function0)object5));
        this.g = object;
        this.p0((PostSubjectItem)object);
        this.i0((PostSubjectItem)object);
        object2 = ((PostSubjectItem)object).getStat();
        long l8 = 0L;
        long l9 = object2 != null && (object2 = ((Stat)object2).getCommentCount()) != null ? (Long)object2 : l8;
        this.e0(l9);
        object2 = ((PostSubjectItem)object).getStat();
        if (object2 != null && (object2 = ((Stat)object2).getShareCount()) != null) {
            l8 = (Long)object2;
        }
        this.l0(l8);
        this.o0((PostSubjectItem)object);
        this.f0((PostSubjectItem)object);
        if (bl2 && (n8 = (object = this.b.v.getLayoutParams()) instanceof ConstraintLayout$b) != 0) {
            object = (ConstraintLayout$b)object;
            float f9 = 16.0f;
            ((ViewGroup.MarginLayoutParams)object).bottomMargin = n8 = a0.a(f9);
        }
        this.m0();
    }

    public void setOnSeekCompleteListener() {
        com.transsion.player.orplayer.f$a.K(this);
        Object object = this.I;
        boolean bl = true;
        ((AtomicBoolean)object).set(bl);
        long l8 = this.J;
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 > 0) {
            a$a a$a = lg.a.a;
            String string2 = this.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("seek OnSeekComplete\uff0cnextSeekTo:");
            stringBuilder.append(l8);
            object = stringBuilder.toString();
            String[] stringArray = new String[]{object};
            int n8 = 4;
            a$a.r(a$a, string2, stringArray, false, n8, null);
            object = this.m;
            if (object != null) {
                long l11 = this.J;
                object.seekTo(l11);
            }
            this.J = l9;
        }
    }

    public final void setPagerLayoutManager(PagerLayoutManager pagerLayoutManager) {
        Intrinsics.h(pagerLayoutManager, "pagerLayoutManager");
        this.o = pagerLayoutManager;
    }

    public final void setPlayer(com.transsion.player.orplayer.g g9, ORPlayerView object) {
        Intrinsics.h(g9, "orPlayer");
        String string2 = "orPlayerView";
        Intrinsics.h(object, string2);
        this.m = g9;
        this.n = object;
        object = this.t;
        if (object != null) {
            ((b)object).v(g9);
        }
    }

    public final void setPosition(Integer n8) {
        this.j = n8;
    }

    public final void setVideoUrl(String string2) {
        Intrinsics.h(string2, "url");
        b b9 = this.t;
        if (b9 != null) {
            b9.A(string2);
        }
    }

    public final void showCommentDialog() {
        String string2;
        Object object;
        Object object2 = this.h;
        if (object2 != null && (object2 = ((Fragment)object2).getChildFragmentManager()) != null) {
            object = ImmVideoCommentDialog.m;
            Object object3 = this.g;
            string2 = this.l;
            int n8 = 8;
            String string3 = "postdetail_video";
            this.u = object = ImmVideoCommentDialog$a.b((ImmVideoCommentDialog$a)object, (PostSubjectItem)object3, string2, string3, null, n8, null);
            if (object != null) {
                object3 = "immComment";
                ((BaseDialog)object).show((FragmentManager)object2, (String)object3);
            }
        }
        if ((object2 = this.u) != null) {
            object = new ImmVideoItemView$f(this);
            ((ImmVideoCommentDialog)object2).A0((CommentFragment$b)object);
        }
        object2 = com.transsion.postdetail.helper.a.a;
        object = this.g;
        string2 = this.H;
        ((com.transsion.postdetail.helper.a)object2).e((PostSubjectItem)object, "postdetail_video", string2);
    }

    public final void videoStartPrepare(String object) {
        Object object2;
        this.H = object;
        if (object != null && (object2 = this.t) != null) {
            ((b)object2).t((String)object);
        }
        if ((object = this.t) != null) {
            ((b)object).g();
        }
        if ((object = this.t) != null) {
            object2 = null;
            ((b)object).a(0, 0);
        }
        if ((object = this.t) != null) {
            object2 = this.j;
            ((b)object).w((Integer)object2);
        }
    }
}

