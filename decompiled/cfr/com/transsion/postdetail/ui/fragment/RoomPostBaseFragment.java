/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import ak.q;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.DiffUtil$e;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j;
import aq.d;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.dialog.TRDialog;
import com.tn.lib.widget.dialog.TRDialog$a;
import com.tn.lib.widget.dialog.TRDialogListener;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.LazyFragment;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.util.c;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.RoomTabItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.ninegridview.helper.FileHelper;
import com.transsion.ninegridview.helper.b;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.helper.NegativeFeedbackHelper;
import com.transsion.postdetail.helper.a;
import com.transsion.postdetail.ui.adapter.PostAdapterFrom;
import com.transsion.postdetail.ui.fragment.RoomPostBaseFragment$a;
import com.transsion.postdetail.ui.fragment.RoomPostBaseFragment$b;
import com.transsion.postdetail.ui.fragment.RoomPostBaseFragment$c;
import com.transsion.postdetail.ui.fragment.RoomPostBaseFragment$d;
import com.transsion.postdetail.ui.fragment.RoomPostBaseFragment$saveBuiltInVideo$1;
import com.transsion.postdetail.ui.fragment.RoomPostExploreFragment;
import com.transsion.postdetail.ui.fragment.a4;
import com.transsion.postdetail.ui.fragment.b4;
import com.transsion.postdetail.ui.fragment.c4;
import com.transsion.postdetail.ui.fragment.d4;
import com.transsion.postdetail.ui.fragment.e4;
import com.transsion.postdetail.ui.fragment.f4;
import com.transsion.postdetail.ui.fragment.g4;
import com.transsion.postdetail.ui.fragment.h4;
import com.transsion.postdetail.ui.fragment.i4;
import com.transsion.postdetail.ui.fragment.j4;
import com.transsion.postdetail.ui.fragment.k4;
import com.transsion.postdetail.ui.fragment.l4;
import com.transsion.postdetail.ui.fragment.u3;
import com.transsion.postdetail.ui.fragment.v3;
import com.transsion.postdetail.ui.fragment.w3;
import com.transsion.postdetail.ui.fragment.x3;
import com.transsion.postdetail.ui.fragment.y3;
import com.transsion.postdetail.ui.fragment.z3;
import com.transsion.postdetail.ui.view.PostListLoadMoreView;
import com.transsion.postdetail.util.PostSaveHelper;
import com.transsion.postdetail.util.g;
import com.transsion.postdetail.viewmodel.PostDetailViewModel;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import com.transsion.postdetailapi.IPostDetailApi;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.ShareDialogFragment$a;
import com.transsion.user.action.sync.event.CommentEvent;
import com.transsion.usercenterapi.ReportType;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.LikeEvent;
import com.transsnet.flow.event.sync.event.PublishEvent;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import ep.b$a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import nh.m;
import r6.f;
import so.s;

public abstract class RoomPostBaseFragment
extends LazyFragment
implements ep.b,
TRDialogListener {
    private final String KEY_POST_EXPOSURE_PERCENT;
    private final String TAG;
    private com.transsion.postdetail.ui.adapter.i mAdapter;
    private PostDetailViewModel mDetailViewModel;
    private int mExposureCount;
    private sj.b mExposureHelper;
    private final Lazy mExposureList$delegate;
    private dp.a mFeedVideoManager;
    private Group mGroup;
    private String mGroupId;
    private final Lazy mHandler$delegate;
    private View mLoadingView;
    private final Lazy mLoginApi$delegate;
    private String mPage;
    private String mPageFrom;
    private String mParentTypeName;
    private int mPerPage;
    private Function0 mRefreshResultCallback;
    private boolean mRefreshShown;
    private Subject mSubject;
    private RoomTabItem mTopTab;
    private RoomPostViewModel mViewModel;
    private PostSubjectItem postItem;
    private final int preLoadNum;

    public RoomPostBaseFragment() {
        this.KEY_POST_EXPOSURE_PERCENT = "sa_post_exposure_percent";
        Object object = this.getClass().getSimpleName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Post_");
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        this.TAG = object;
        this.preLoadNum = 2;
        this.mPerPage = 8;
        object = new z3();
        this.mHandler$delegate = object = LazyKt.b((Function0)object);
        object = new a4();
        this.mLoginApi$delegate = object = LazyKt.b((Function0)object);
        object = new b4();
        this.mExposureList$delegate = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ void A0(RoomPostBaseFragment roomPostBaseFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        RoomPostBaseFragment.initViewData$lambda$12$lambda$11(roomPostBaseFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void B0(RoomPostBaseFragment roomPostBaseFragment) {
        RoomPostBaseFragment.initViewData$lambda$4$lambda$3(roomPostBaseFragment);
    }

    public static final /* synthetic */ void access$checkShowRefreshPopGuide(RoomPostBaseFragment roomPostBaseFragment) {
        roomPostBaseFragment.checkShowRefreshPopGuide();
    }

    public static final /* synthetic */ HashSet access$getMExposureList(RoomPostBaseFragment roomPostBaseFragment) {
        return roomPostBaseFragment.getMExposureList();
    }

    public static final /* synthetic */ void access$removePost(RoomPostBaseFragment roomPostBaseFragment, String string2) {
        roomPostBaseFragment.removePost(string2);
    }

    public static final /* synthetic */ void access$saveBuiltInVideo(RoomPostBaseFragment roomPostBaseFragment, DownloadBean downloadBean) {
        roomPostBaseFragment.saveBuiltInVideo(downloadBean);
    }

    private final void checkShowRefreshPopGuide() {
        Object object = this.mParentTypeName;
        Object object2 = "BOTTOM_TAB";
        int n8 = Intrinsics.c(object, object2);
        if (n8 == 0) {
            return;
        }
        n8 = this.mRefreshShown;
        if (n8 != 0) {
            return;
        }
        n8 = this.mExposureCount;
        int n9 = 1;
        this.mExposureCount = n8 += n9;
        int n10 = 9;
        if (n8 < n10) {
            return;
        }
        object = com.transsion.baselib.report.launch.b.a;
        Object object3 = ((com.transsion.baselib.report.launch.b)object).b();
        String string2 = null;
        String string3 = "ROOM_POST_REFRESH_GUIDE";
        n10 = ((MMKV)object3).getBoolean(string3, false) ? 1 : 0;
        this.mRefreshShown = n9;
        if (n10 == 0) {
            a$a a$a = lg.a.a;
            String string4 = this.TAG;
            int n11 = 4;
            String string5 = "--ShowRefreshPopGuide";
            a$a.f(a$a, string4, string5, false, n11, null);
            ((com.transsion.baselib.report.launch.b)object).b().putBoolean(string3, n9 != 0);
            object = new aq.f();
            object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            object3 = aq.f.class.getName();
            string2 = "getName(...)";
            Intrinsics.g(object3, string2);
            long l8 = 0L;
            ((FlowEventBus)object2).postEvent((String)object3, object, l8);
        }
    }

    private final HashSet getMExposureList() {
        return (HashSet)this.mExposureList$delegate.getValue();
    }

    private final Handler getMHandler() {
        return (Handler)this.mHandler$delegate.getValue();
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi)this.mLoginApi$delegate.getValue();
    }

    private final float getPostExposurePercent() {
        int n8;
        Object object = sm.f.c.a();
        Object object2 = this.KEY_POST_EXPOSURE_PERCENT;
        int n9 = 2;
        String string2 = null;
        if ((object = sm.f.d((sm.f)object, (String)object2, false, n9, null)) != null) {
            string2 = ((ConfigBean)object).getValue();
        }
        float f9 = 0.6f;
        if (string2 != null && (n8 = string2.length()) != 0 && (object2 = StringsKt.t(string2)) != null) {
            f9 = ((Float)object2).floatValue();
        }
        return f9;
    }

    private final void initExposureHelper() {
        sj.b b9;
        float f9 = this.getPostExposurePercent();
        Object object = lg.a.a;
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("initExposureHelper, postExposurePercent:");
        ((StringBuilder)object2).append(f9);
        String string2 = ((StringBuilder)object2).toString();
        int n8 = 4;
        a$a.f((a$a)object, "PostList", string2, false, n8, null);
        object = new RoomPostBaseFragment$a(this);
        int n9 = 4;
        object2 = b9;
        b9 = new sj.b(f9, (sj.a)object, false, n9, null);
        int n10 = 2;
        b9.n(n10);
        object2 = (s)this.getMViewBinding();
        if (object2 != null && (object2 = ((s)object2).b) != null) {
            ((RecyclerView)object2).addOnScrollListener(b9);
        }
        this.mExposureHelper = b9;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void initFeedVideo() {
        Object object = dp.a.h1;
        Context context = this.requireContext();
        Intrinsics.g(context, "requireContext(...)");
        Object object2 = (s)this.getMViewBinding();
        object2 = object2 != null ? ((s)object2).b : null;
        Object object3 = object2;
        com.transsion.postdetail.ui.adapter.i i8 = this.mAdapter;
        String string2 = this.pageName();
        String string3 = this.subpageName();
        boolean bl = this.getActivity() instanceof vl.b;
        object2 = this;
        this.mFeedVideoManager = object = ((dp.a$a)object).a(context, this, (RecyclerView)object3, i8, string2, string3, bl);
    }

    private static final void initViewData$lambda$12$lambda$11(RoomPostBaseFragment roomPostBaseFragment, BaseQuickAdapter object, View object2, int n8) {
        String string2;
        Object object3;
        Intrinsics.h(object, "adapter");
        Intrinsics.h(object2, "view");
        Object object4 = c.a;
        int n9 = ((View)object2).getId();
        long l8 = 500L;
        boolean bl = ((c)object4).a(n9, l8);
        if (bl) {
            return;
        }
        object = ((BaseQuickAdapter)object).getItem(n8);
        bl = object instanceof PostSubjectItem;
        n9 = 0;
        Object object5 = null;
        Object object6 = bl ? (object = (PostSubjectItem)object) : null;
        int n10 = ((View)object2).getId();
        int n11 = R$id.fl_cover;
        if (n10 != n11 && n10 != (n11 = R$id.tv_room_name) && n10 != (n11 = R$id.iv_user_avatar) && n10 != (n11 = R$id.tv_user_name) && n10 != (n11 = R$id.tv_post_date)) {
            n11 = R$id.v_post_like;
            object4 = "like";
            object3 = "dislike";
            boolean bl2 = false;
            string2 = null;
            if (n10 == n11) {
                if (object6 != null) {
                    object = ((PostSubjectItem)object6).getHasLike();
                    object2 = Boolean.TRUE;
                    bl2 = Intrinsics.c(object, object2);
                }
                object5 = bl2 ? object3 : object4;
                roomPostBaseFragment.onLikeClick((PostSubjectItem)object6);
            } else {
                n11 = R$id.tv_staggered_post_like;
                if (n10 == n11) {
                    if (object6 != null) {
                        object = ((PostSubjectItem)object6).getHasLike();
                        object2 = Boolean.TRUE;
                        bl2 = Intrinsics.c(object, object2);
                    }
                    object5 = bl2 ? object3 : object4;
                    roomPostBaseFragment.onLikeClick((PostSubjectItem)object6);
                } else {
                    n11 = R$id.v_post_comment;
                    if (n10 == n11) {
                        roomPostBaseFragment.onCommentClick((PostSubjectItem)object6);
                        object5 = "comment";
                    } else {
                        n11 = R$id.clHotComment;
                        if (n10 == n11) {
                            roomPostBaseFragment.onCommentClick((PostSubjectItem)object6);
                            object5 = "hot_comment";
                        } else {
                            n11 = R$id.v_post_share;
                            if (n10 == n11) {
                                roomPostBaseFragment.onShareClick((PostSubjectItem)object6);
                                object5 = "share";
                            } else {
                                n11 = R$id.v_post_download;
                                if (n10 == n11) {
                                    roomPostBaseFragment.onDownloadClick((PostSubjectItem)object6);
                                    object5 = "download";
                                } else {
                                    n11 = R$id.cl_subject_content;
                                    if (n10 == n11) {
                                        roomPostBaseFragment.openSubjectDetail((PostSubjectItem)object6);
                                        object5 = "subject";
                                    } else {
                                        n11 = R$id.tv_room_tag;
                                        if (n10 == n11) {
                                            roomPostBaseFragment.openRoomDetail((PostSubjectItem)object6);
                                            object5 = "group";
                                        } else {
                                            n11 = R$id.refresh_more;
                                            if (n10 == n11 && (n11 = (object = roomPostBaseFragment.getParentFragment()) instanceof d) != 0) {
                                                object = (d)object;
                                                object.t();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            roomPostBaseFragment.onItemHeaderClick((PostSubjectItem)object6);
            object5 = roomPostBaseFragment.onItemHeaderModuleName();
        }
        if (object6 != null) {
            object3 = a.a;
            string2 = roomPostBaseFragment.mPageFrom;
            String string3 = roomPostBaseFragment.pageName();
            String string4 = roomPostBaseFragment.subpageName();
            Object object7 = object5 == null ? (object = "") : object5;
            String string5 = roomPostBaseFragment.mGroupId;
            ((a)object3).y(string2, string3, string4, n8, (String)object7, (PostSubjectItem)object6, string5);
        }
    }

    private static final Unit initViewData$lambda$12$lambda$6$lambda$5(RoomPostBaseFragment object) {
        Object object2 = m.a;
        boolean n8 = ((m)object2).e();
        if (!n8) {
            object = uh.b.a;
            int n9 = com.tn.lib.widget.R$string.no_network_toast;
            ((uh.b$a)object).d(n9);
            return Unit.a;
        }
        boolean bl = ((RoomPostBaseFragment)object).isSwipeRefreshEnable();
        if (bl) {
            object2 = (s)((PageStatusFragment)object).getMViewBinding();
            int n10 = 1;
            if (object2 != null && (object2 = ((s)object2).c) != null) {
                ((SwipeRefreshLayout)object2).setRefreshing(n10 != 0);
            }
            boolean bl2 = false;
            object2 = null;
            b$a.a((ep.b)object, null, n10, null);
        } else {
            boolean bl3 = (object = ((Fragment)object).getParentFragment()) instanceof d;
            if (bl3) {
                object = (d)object;
                boolean bl4 = false;
                object2 = null;
                object.e(false);
            }
        }
        return Unit.a;
    }

    private static final void initViewData$lambda$12$lambda$8(RoomPostBaseFragment roomPostBaseFragment) {
        Object object = m.a;
        int n8 = ((m)object).e() ? 1 : 0;
        if (n8 != 0) {
            n8 = 1;
            Object var3_3 = null;
            RoomPostBaseFragment.loadData$default(roomPostBaseFragment, false, false, n8, null);
        } else {
            object = (s)roomPostBaseFragment.getMViewBinding();
            if (object != null && (object = ((s)object).b) != null) {
                u3 u32 = new u3(roomPostBaseFragment);
                long l8 = 300L;
                ((View)object).postDelayed(u32, l8);
            }
        }
    }

    private static final void initViewData$lambda$12$lambda$8$lambda$7(RoomPostBaseFragment object) {
        object = ((RoomPostBaseFragment)object).mAdapter;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).v();
        }
    }

    private static final void initViewData$lambda$12$lambda$9(RoomPostBaseFragment roomPostBaseFragment, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(view, "view");
        c c9 = c.a;
        int n9 = view.getId();
        long l8 = 500L;
        n9 = c9.a(n9, l8) ? 1 : 0;
        if (n9 != 0) {
            return;
        }
        object = ((BaseQuickAdapter)object).getItem(n8);
        n9 = object instanceof PostSubjectItem;
        c9 = null;
        object = n9 != 0 ? (PostSubjectItem)object : null;
        if (object == null) {
            return;
        }
        n9 = ((PostSubjectItem)object).isRoomCacheListStart() ? 1 : 0;
        if (n9 == 0 && (n9 = (int)(((PostSubjectItem)object).isRoomCacheListEnd() ? 1 : 0)) == 0) {
            a a9 = a.a;
            String string2 = roomPostBaseFragment.mPageFrom;
            String string3 = roomPostBaseFragment.pageName();
            String string4 = roomPostBaseFragment.subpageName();
            String string5 = "item";
            String string6 = roomPostBaseFragment.mGroupId;
            a9.y(string2, string3, string4, n8, string5, (PostSubjectItem)object, string6);
            n9 = 0;
            view = null;
            n8 = 2;
            RoomPostBaseFragment.openPostDetail$default(roomPostBaseFragment, (PostSubjectItem)object, false, n8, null);
        }
    }

    private static final Unit initViewData$lambda$15(RoomPostBaseFragment roomPostBaseFragment, BaseDto baseDto) {
        roomPostBaseFragment.updateDeletePost(baseDto);
        return Unit.a;
    }

    private static final Unit initViewData$lambda$17(RoomPostBaseFragment roomPostBaseFragment, PostSubjectItem object) {
        Object object2 = lg.a.a;
        String string2 = roomPostBaseFragment.TAG;
        String string3 = roomPostBaseFragment.getClass().getSimpleName();
        String string4 = object != null ? ((PostSubjectItem)object).getPostId() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append("--Publish get detail result,  id:");
        stringBuilder.append(string4);
        string3 = stringBuilder.toString();
        int n8 = 4;
        string4 = null;
        a$a.f((a$a)object2, string2, string3, false, n8, null);
        if (object == null) {
            return Unit.a;
        }
        ((PostSubjectItem)object).setDistanceStr("<1m");
        object2 = roomPostBaseFragment.mAdapter;
        if (object2 != null) {
            string2 = null;
            ((BaseQuickAdapter)object2).n(0, object);
        }
        object = roomPostBaseFragment.getMHandler();
        object2 = new e4(roomPostBaseFragment);
        ((Handler)object).post((Runnable)object2);
        return Unit.a;
    }

    private static final void initViewData$lambda$17$lambda$16(RoomPostBaseFragment object) {
        if ((object = (s)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((s)object).b) != null) {
            ((RecyclerView)object).scrollToPosition(0);
        }
    }

    private static final void initViewData$lambda$4$lambda$3(RoomPostBaseFragment roomPostBaseFragment) {
        b$a.a(roomPostBaseFragment, null, 1, null);
    }

    public static /* synthetic */ Unit k0(RoomPostBaseFragment roomPostBaseFragment, CommentEvent commentEvent) {
        return RoomPostBaseFragment.observeComment$lambda$23(roomPostBaseFragment, commentEvent);
    }

    public static /* synthetic */ Unit l0(RoomPostBaseFragment roomPostBaseFragment, BaseDto baseDto) {
        return RoomPostBaseFragment.initViewData$lambda$15(roomPostBaseFragment, baseDto);
    }

    public static /* synthetic */ void loadData$default(RoomPostBaseFragment serializable, boolean bl, boolean bl2, int n8, Object object) {
        if (object == null) {
            int n9 = n8 & 1;
            if (n9 != 0) {
                bl = false;
            }
            if ((n8 &= 2) != 0) {
                bl2 = true;
            }
            ((RoomPostBaseFragment)serializable).loadData(bl, bl2);
            return;
        }
        serializable = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadData");
        throw serializable;
    }

    private final void localLogPause() {
        sj.b b9 = this.mExposureHelper;
        if (b9 != null) {
            b9.f();
        }
    }

    public static /* synthetic */ void m0(RoomPostBaseFragment roomPostBaseFragment) {
        RoomPostBaseFragment.updateRoomCacheData$lambda$47(roomPostBaseFragment);
    }

    private static final HashSet mExposureList_delegate$lambda$2() {
        HashSet hashSet = new HashSet();
        return hashSet;
    }

    private static final Handler mHandler_delegate$lambda$0() {
        Looper looper = Looper.getMainLooper();
        Handler handler = new Handler(looper);
        return handler;
    }

    private static final ILoginApi mLoginApi_delegate$lambda$1() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    public static /* synthetic */ void n0(RoomPostBaseFragment roomPostBaseFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        RoomPostBaseFragment.initViewData$lambda$12$lambda$9(roomPostBaseFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit o0(RoomPostBaseFragment roomPostBaseFragment) {
        return RoomPostBaseFragment.initViewData$lambda$12$lambda$6$lambda$5(roomPostBaseFragment);
    }

    private final void observeComment() {
        x3 x32 = new x3(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = CommentEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, x32);
    }

    /*
     * Exception decompiling
     */
    private static final Unit observeComment$lambda$23(RoomPostBaseFragment var0, CommentEvent var1_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 9[TRYBLOCK] [9 : 115->119)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private final void observeDelete() {
        g4 g42 = new g4(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = uy.b.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, g42);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit observeDelete$lambda$25(RoomPostBaseFragment object, uy.b object2) {
        Intrinsics.h(object2, "value");
        try {
            Iterator iterator = ((RoomPostBaseFragment)object).mAdapter;
            int n8 = -1;
            if (iterator != null && (iterator = ((BaseQuickAdapter)((Object)iterator)).getData()) != null) {
                boolean bl;
                iterator = iterator.iterator();
                int n9 = 0;
                while (bl = iterator.hasNext()) {
                    String string2;
                    Object object3 = iterator.next();
                    object3 = (PostSubjectItem)object3;
                    bl = Intrinsics.c(object3 = ((PostSubjectItem)object3).getPostId(), string2 = ((uy.b)object2).a());
                    if (bl) {
                        n8 = n9;
                        break;
                    }
                    ++n9;
                }
            }
            if (n8 >= 0 && (object2 = ((RoomPostBaseFragment)object).mAdapter) != null) {
                ((BaseQuickAdapter)object2).G0(n8);
            }
            ((RoomPostBaseFragment)object).checkToShowEmptyView();
            return Unit.a;
        }
        catch (Exception exception) {
            object = lg.a.a;
            int n10 = 2;
            Object var2_3 = null;
            String string3 = " callback change data fail";
            a$a.g((a$a)object, string3, false, n10, null);
        }
        return Unit.a;
    }

    private final void observeLike() {
        y3 y32 = new y3(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = LikeEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, y32);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit observeLike$lambda$29(RoomPostBaseFragment var0, LikeEvent var1_1) {
        var2_2 = 1;
        Intrinsics.h(var1_1, "value");
        try {
            var3_3 = var0.mAdapter;
            var4_4 = -1;
            if (var3_3 != null && (var3_3 = var3_3.getData()) != null) {
                var3_3 = var3_3.iterator();
                var5_5 = 0;
                while (var6_6 = var3_3.hasNext()) {
                    var7_7 = var3_3.next();
                    var7_7 = (PostSubjectItem)var7_7;
                    var6_6 = Intrinsics.c(var7_7 = var7_7.getPostId(), var8_8 = var1_1.getSubjectId());
                    if (!var6_6) {
                        var5_5 += var2_2;
                        continue;
                    }
                    break;
                }
            } else {
                var5_5 = var4_4;
            }
            if (var5_5 < 0) return Unit.a;
            var3_3 = var0.mAdapter;
            if (var3_3 != null && (var3_3 = var3_3.getData()) != null) {
                var3_3 = var3_3.get(var5_5);
                var3_3 = (PostSubjectItem)var3_3;
            } else {
                var3_3 = null;
            }
            if (var3_3 != null) {
                var6_6 = var1_1.getLike();
                var7_7 = var6_6;
                var3_3.setHasLike((Boolean)var7_7);
            }
            if (var3_3 != null && (var3_3 = var3_3.getStat()) != null) {
            }
            ** GOTO lbl58
        }
        catch (Exception v0) {
            var0 = lg.a.a;
            var1_1 = " callback change data fail";
            var2_2 = 2;
            a$a.g((a$a)var0, (String)var1_1, false, var2_2, null);
            return Unit.a;
        }
        try {
            var7_7 = Result.Companion;
            var7_7 = var3_3.getLikeCount();
            var9_9 = var7_7 != null ? var7_7.longValue() : 0L;
        }
        catch (Throwable var11_10) {
            ** GOTO lbl-1000
        }
        var12_12 = var1_1.getLike();
        if (!var12_12) {
            var2_2 = var4_4;
        }
        var13_13 = var2_2;
        var11_11 = var9_9 += var13_13;
        var3_3.setLikeCount((Long)var11_11);
        var11_11 = Unit.a;
        var11_11 = Result.constructor-impl(var11_11);
        ** GOTO lbl56
lbl-1000:
        // 1 sources

        {
            var3_3 = Result.Companion;
            var11_11 = ResultKt.a(var11_10);
            var11_11 = Result.constructor-impl(var11_11);
lbl56:
            // 2 sources

            Result.box-impl(var11_11);
lbl58:
            // 2 sources

            if ((var0 = var0.mAdapter) == null) return Unit.a;
            var15_14 = var1_1.getLike();
            var1_1 = var15_14;
            var0.notifyItemChanged(var5_5, var1_1);
            return Unit.a;
        }
    }

    private final void observePublish() {
        boolean bl = this.isNeedInsertPublishPost();
        if (!bl) {
            return;
        }
        a$a a$a = lg.a.a;
        String string2 = this.TAG;
        Object object = this.getClass().getSimpleName();
        CharSequence charSequence = new StringBuilder();
        charSequence.append((String)object);
        charSequence.append("--observePublish");
        charSequence = charSequence.toString();
        a$a.f(a$a, string2, (String)charSequence, false, 4, null);
        d4 d42 = new d4(this);
        Object object2 = object = AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object2 = (FlowEventBus)object;
        String string3 = PublishEvent.class.getName();
        Intrinsics.g(string3, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        ((FlowEventBus)object2).observeEvent(this, string3, lifecycle$State, a22, false, d42);
    }

    private static final Unit observePublish$lambda$18(RoomPostBaseFragment object, PublishEvent object2) {
        Intrinsics.h(object2, "value");
        Object object3 = ((Fragment)object).getParentFragment();
        int n8 = object3 instanceof d;
        if (n8 == 0) {
            return Unit.a;
        }
        object3 = (d)object3;
        int n9 = object3.A();
        a$a a$a = lg.a.a;
        String string2 = ((RoomPostBaseFragment)object).TAG;
        String string3 = object.getClass().getSimpleName();
        int n10 = ((RoomPostBaseFragment)object).tabIndex();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append("--publishevent curTab:");
        stringBuilder.append(n9);
        stringBuilder.append(", fTab:");
        stringBuilder.append(n10);
        string3 = stringBuilder.toString();
        int n11 = 4;
        n10 = 0;
        a$a.f(a$a, string2, string3, false, n11, null);
        n8 = ((RoomPostBaseFragment)object).tabIndex();
        if (n8 == n9 && (object = ((RoomPostBaseFragment)object).mDetailViewModel) != null) {
            object2 = ((PublishEvent)object2).getPostId();
            ((PostDetailViewModel)object).x((String)object2);
        }
        return Unit.a;
    }

    private final void onCommentClick(PostSubjectItem postSubjectItem) {
        this.openPostDetail(postSubjectItem, true);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void onDownloadClick(PostSubjectItem postSubjectItem) {
        String string2;
        this.postItem = postSubjectItem;
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        if (n8 >= n9) {
            PostSaveHelper postSaveHelper = PostSaveHelper.a;
            postSaveHelper.e(postSubjectItem);
            return;
        }
        Object object = this.getContext();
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
                ((PostSaveHelper)object).e(postSubjectItem);
                return;
            }
        }
        this.requestPermission();
    }

    private final void onLikeClick(PostSubjectItem object) {
        int n8;
        Object object2;
        if (object != null) {
            Boolean bl = ((PostSubjectItem)object).getHasLike();
            object2 = Boolean.TRUE;
            n8 = Intrinsics.c(bl, object2);
        } else {
            n8 = 0;
            Object var2_3 = null;
        }
        object2 = m.a;
        boolean bl = ((m)object2).e();
        if (bl) {
            object2 = this.mViewModel;
            if (object2 != null) {
                object = object != null ? ((PostSubjectItem)object).getPostId() : null;
                ((RoomPostViewModel)object2).Z((String)object, n8);
            }
        } else {
            object = uh.b.a;
            n8 = com.tn.lib.widget.R$string.no_network_tips;
            ((uh.b$a)object).d(n8);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void onShareClick(PostSubjectItem postSubjectItem) {
        boolean bl;
        Object object = postSubjectItem;
        Object object2 = this.getMLoginApi();
        int n8 = 0;
        Object object3 = null;
        if (object2 != null) {
            object2 = object2.i();
        } else {
            bl = false;
            object2 = null;
        }
        Object object4 = object2 != null ? ((UserInfo)object2).getUserId() : null;
        if (object4 != null && (bl = Intrinsics.c(object2 = ((UserInfo)object2).getUserId(), object4 = object != null && (object4 = postSubjectItem.getUser()) != null ? ((User)object4).getUserId() : null))) {
            bl = true;
        } else {
            bl = false;
            object2 = null;
        }
        boolean bl2 = bl;
        object4 = ShareDialogFragment.s;
        PostType postType = PostType.POST_TYPE;
        Object object5 = object != null ? (object2 = postSubjectItem.getPostId()) : null;
        Object object6 = object != null && (object2 = postSubjectItem.getUser()) != null ? (object2 = ((User)object2).getUserId()) : null;
        object2 = ReportType.POST;
        String string2 = ((ReportType)((Object)object2)).getValue();
        Object object7 = object != null ? (object2 = postSubjectItem.getTitle()) : null;
        object2 = this.getContext();
        if (object2 != null) {
            n8 = R$string.save_video;
            object3 = ((Context)object2).getString(n8);
        }
        object2 = ShareDialogFragment$a.b((ShareDialogFragment$a)object4, postType, (String)object5, (String)object6, string2, (String)object7, "", false, bl2, false, "postdetail", null, (String)object3, 1344, null);
        object4 = this;
        object3 = new RoomPostBaseFragment$c((ShareDialogFragment)object2, (PostSubjectItem)object, this);
        ((ShareDialogFragment)object2).G0((com.transsion.share.share.a)object3);
        object = this.getChildFragmentManager();
        ((DialogFragment)object2).show((FragmentManager)object, "share");
    }

    private final void openPostDetail(PostSubjectItem object, boolean bl) {
        if (object != null) {
            int n8 = 0;
            Object object2 = new Object[]{};
            Class<IPostDetailApi> clazz = IPostDetailApi.class;
            if ((object2 = (IPostDetailApi)TheRouter.d(clazz, (Object[])object2)) != null) {
                object2.i((PostSubjectItem)object);
            }
            object2 = ((PostSubjectItem)object).getMedia();
            clazz = null;
            if (object2 != null) {
                object2 = ((Media)object2).getMediaType();
            } else {
                n8 = 0;
                object2 = null;
            }
            String string2 = MediaType.VIDEO.getValue();
            n8 = Intrinsics.c(object2, string2);
            object2 = n8 != 0 ? "/post/detailVideo" : "/post/detail";
            object2 = TheRouter.c((String)object2);
            String string3 = this.pageName();
            Object object3 = ((Navigator)object2).K("page_from", string3).z("from_comment", bl).J("item_object", (Serializable)object);
            string2 = ((PostSubjectItem)object).getPostId();
            object3 = ((Navigator)object3).K("id", string2);
            string2 = ((PostSubjectItem)object).getOps();
            object3 = ((Navigator)object3).K("rec_ops", string2);
            string2 = ((PostSubjectItem)object).getItemType();
            object3 = ((Navigator)object3).K("item_type", string2);
            object2 = ((PostSubjectItem)object).getMedia();
            if (object2 != null) {
                object2 = ((Media)object2).getMediaType();
            } else {
                n8 = 0;
                object2 = null;
            }
            string2 = "media_type";
            object3 = ((Navigator)object3).K(string2, (String)object2);
            object2 = "is_build_in";
            boolean bl2 = ((PostSubjectItem)object).getBuiltIn();
            object = ((Navigator)object3).z((String)object2, bl2);
            object3 = this.requireContext();
            n8 = 2;
            Navigator.x((Navigator)object, (Context)object3, null, n8, null);
        }
    }

    static /* synthetic */ void openPostDetail$default(RoomPostBaseFragment serializable, PostSubjectItem postSubjectItem, boolean bl, int n8, Object object) {
        if (object == null) {
            if ((n8 &= 2) != 0) {
                bl = false;
            }
            ((RoomPostBaseFragment)serializable).openPostDetail(postSubjectItem, bl);
            return;
        }
        serializable = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openPostDetail");
        throw serializable;
    }

    public static /* synthetic */ Handler p0() {
        return RoomPostBaseFragment.mHandler_delegate$lambda$0();
    }

    public static /* synthetic */ Unit q0(RoomPostBaseFragment roomPostBaseFragment, PostSubjectItem postSubjectItem) {
        return RoomPostBaseFragment.initViewData$lambda$17(roomPostBaseFragment, postSubjectItem);
    }

    public static /* synthetic */ ILoginApi r0() {
        return RoomPostBaseFragment.mLoginApi_delegate$lambda$1();
    }

    private final void removePost(String object) {
        Object object2 = this.mAdapter;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            int n8;
            block4: {
                boolean bl;
                object2 = object2.iterator();
                n8 = 0;
                while (bl = object2.hasNext()) {
                    String string2 = ((PostSubjectItem)object2.next()).getPostId();
                    bl = Intrinsics.c(string2, object);
                    if (!bl) {
                        ++n8;
                        continue;
                    }
                    break block4;
                }
                n8 = -1;
            }
            if (n8 >= 0 && (object = this.mAdapter) != null) {
                ((BaseQuickAdapter)object).G0(n8);
            }
        }
    }

    private final void requestPermission() {
        String[] stringArray = new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};
        int n8 = FileHelper.a.l();
        this.requestPermissions(stringArray, n8);
    }

    public static /* synthetic */ HashSet s0() {
        return RoomPostBaseFragment.mExposureList_delegate$lambda$2();
    }

    private final void saveBuiltInVideo(DownloadBean downloadBean) {
        n0 n02 = o0.a(y0.b());
        RoomPostBaseFragment$saveBuiltInVideo$1 roomPostBaseFragment$saveBuiltInVideo$1 = new RoomPostBaseFragment$saveBuiltInVideo$1(downloadBean, null);
        i.d(n02, null, null, roomPostBaseFragment$saveBuiltInVideo$1, 3, null);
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

    public static /* synthetic */ void t0(RoomPostBaseFragment roomPostBaseFragment) {
        RoomPostBaseFragment.initViewData$lambda$17$lambda$16(roomPostBaseFragment);
    }

    public static /* synthetic */ void u0(RoomPostBaseFragment roomPostBaseFragment) {
        RoomPostBaseFragment.initViewData$lambda$12$lambda$8(roomPostBaseFragment);
    }

    private static final void updateData$lambda$39(RoomPostBaseFragment object) {
        object = ((RoomPostBaseFragment)object).mFeedVideoManager;
        if (object != null) {
            object.a();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void updateDeletePost(BaseDto object) {
        block11: {
            Object object2;
            block8: {
                int n8;
                block10: {
                    boolean bl;
                    Object object3;
                    block9: {
                        Object object4;
                        int n9 = 0;
                        object2 = null;
                        if (object != null) {
                            object4 = ((BaseDto)object).getCode();
                        } else {
                            n8 = 0;
                            object4 = null;
                        }
                        object3 = "0";
                        n8 = Intrinsics.c(object4, object3);
                        if (n8 == 0) {
                            object = uh.b.a;
                            n9 = R$string.delete_post_failed;
                            object2 = this.getString(n9);
                            ((uh.b$a)object).e((CharSequence)object2);
                            return;
                        }
                        try {
                            object4 = Result.Companion;
                            object4 = this.mAdapter;
                            if (object4 == null || (object4 = ((BaseQuickAdapter)object4).getData()) == null) break block8;
                            object2 = object4.iterator();
                            n8 = 0;
                            object4 = null;
                            break block9;
                        }
                        catch (Throwable throwable) {}
                        object2 = Result.Companion;
                        object = Result.constructor-impl(ResultKt.a(throwable));
                        break block11;
                    }
                    while (bl = object2.hasNext()) {
                        Object object5;
                        object3 = object2.next();
                        object3 = (PostSubjectItem)object3;
                        bl = Intrinsics.c(object3 = ((PostSubjectItem)object3).getPostId(), object5 = ((BaseDto)object).getData());
                        if (!bl) {
                            ++n8;
                            continue;
                        }
                        break block10;
                    }
                    n8 = -1;
                }
                if (n8 >= 0 && (object = this.mAdapter) != null) {
                    ((BaseQuickAdapter)object).G0(n8);
                }
                object2 = Unit.a;
            }
            object = Result.constructor-impl(object2);
        }
        Result.box-impl(object);
    }

    private static final void updateRoomCacheData$lambda$47(RoomPostBaseFragment object) {
        object = ((RoomPostBaseFragment)object).mFeedVideoManager;
        if (object != null) {
            object.a();
        }
    }

    public static /* synthetic */ Unit v0(RoomPostBaseFragment roomPostBaseFragment, LikeEvent likeEvent) {
        return RoomPostBaseFragment.observeLike$lambda$29(roomPostBaseFragment, likeEvent);
    }

    public static /* synthetic */ Unit w0(RoomPostBaseFragment roomPostBaseFragment, uy.b b9) {
        return RoomPostBaseFragment.observeDelete$lambda$25(roomPostBaseFragment, b9);
    }

    public static /* synthetic */ void x0(RoomPostBaseFragment roomPostBaseFragment) {
        RoomPostBaseFragment.updateData$lambda$39(roomPostBaseFragment);
    }

    public static /* synthetic */ Unit y0(RoomPostBaseFragment roomPostBaseFragment, PublishEvent publishEvent) {
        return RoomPostBaseFragment.observePublish$lambda$18(roomPostBaseFragment, publishEvent);
    }

    public static /* synthetic */ void z0(RoomPostBaseFragment roomPostBaseFragment) {
        RoomPostBaseFragment.initViewData$lambda$12$lambda$8$lambda$7(roomPostBaseFragment);
    }

    public void checkToShowEmptyView() {
        Object object = this.getContext();
        if (object == null) {
            return;
        }
        object = m.a;
        boolean bl = ((m)object).e();
        View view = null;
        if (!bl) {
            object = this.mAdapter;
            if (object != null) {
                view = this.getLocalNoNetworkView(false);
                ((BaseQuickAdapter)object).Y0(view);
            }
        } else {
            object = this.mAdapter;
            if (object != null) {
                view = this.getEmptyView(false);
                ((BaseQuickAdapter)object).Y0(view);
            }
        }
    }

    public void doRefresh(Function0 function0) {
        Object object = m.a;
        boolean bl = ((m)object).e();
        if (!bl) {
            object = uh.b.a;
            int n8 = com.tn.lib.widget.R$string.no_network_toast;
            ((uh.b$a)object).d(n8);
            object = (s)this.getMViewBinding();
            if (object != null && (object = ((s)object).c) != null) {
                ((SwipeRefreshLayout)object).setRefreshing(false);
            }
            if (function0 != null) {
                function0.invoke();
            }
            return;
        }
        this.mRefreshResultCallback = function0;
        function0 = null;
        this.mPage = null;
        object = this.mAdapter;
        if (object != null) {
            object = ((BaseQuickAdapter)object).getData();
        } else {
            bl = false;
            object = null;
        }
        object = (Collection)object;
        if (object != null && !(bl = object.isEmpty()) && (object = (s)this.getMViewBinding()) != null && (object = ((s)object).b) != null) {
            ((RecyclerView)object).scrollToPosition(0);
        }
        RoomPostBaseFragment.loadData$default(this, false, false, 3, null);
    }

    public String getEmptyDescText() {
        int n8 = com.transsion.usercenter.R$string.profile_not_content;
        String string2 = this.getString(n8);
        Intrinsics.g(string2, "getString(...)");
        return string2;
    }

    public View getLoadingView() {
        int n8;
        Object object = this.getActivity();
        if (object != null && (n8 = ((Activity)object).isDestroyed()) == 0 && (n8 = ((Activity)object).isFinishing()) == 0) {
            View view = this.mLoadingView;
            if (view == null) {
                object = LayoutInflater.from((Context)object);
                n8 = R$layout.layout_room_post_loading;
                FrameLayout frameLayout = this.getFlStateView();
                this.mLoadingView = object = ((LayoutInflater)object).inflate(n8, (ViewGroup)frameLayout, false);
            }
            return this.mLoadingView;
        }
        Application application = Utils.a();
        object = new View(application);
        return object;
    }

    protected final com.transsion.postdetail.ui.adapter.i getMAdapter() {
        return this.mAdapter;
    }

    protected final PostDetailViewModel getMDetailViewModel() {
        return this.mDetailViewModel;
    }

    protected final sj.b getMExposureHelper() {
        return this.mExposureHelper;
    }

    protected final String getMGroupId() {
        return this.mGroupId;
    }

    protected final String getMPage() {
        return this.mPage;
    }

    protected final String getMPageFrom() {
        return this.mPageFrom;
    }

    protected final String getMParentTypeName() {
        return this.mParentTypeName;
    }

    protected final int getMPerPage() {
        return this.mPerPage;
    }

    protected final RoomTabItem getMTopTab() {
        return this.mTopTab;
    }

    protected final RoomPostViewModel getMViewModel() {
        return this.mViewModel;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    protected final int getPreLoadNum() {
        return this.preLoadNum;
    }

    protected final String getTAG() {
        return this.TAG;
    }

    public s getViewBinding(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = s.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initListener() {
        this.observeComment();
        this.observeDelete();
        this.observeLike();
        this.observePublish();
    }

    public void initViewData() {
        int n8;
        Object object;
        int n9;
        int n10;
        Object object2;
        Object object3;
        RoomPostBaseFragment roomPostBaseFragment = this;
        this.initExposureHelper();
        boolean bl = this.isSwipeRefreshEnable();
        View view = null;
        if (bl) {
            object3 = (s)this.getMViewBinding();
            if (object3 != null && (object3 = ((s)object3).c) != null) {
                object2 = ((View)object3).getContext();
                n10 = R$color.bg_01;
                n9 = androidx.core.content.b.getColor((Context)object2, n10);
                ((SwipeRefreshLayout)object3).setProgressBackgroundColorSchemeColor(n9);
                object2 = ((View)object3).getContext();
                n10 = R$color.main_gradient_center;
                n9 = androidx.core.content.b.getColor((Context)object2, n10);
                object = ((View)object3).getContext();
                n8 = R$color.main_gradient_start;
                n10 = androidx.core.content.b.getColor((Context)object, n8);
                object2 = new int[]{n9, n10};
                ((SwipeRefreshLayout)object3).setColorSchemeColors((int[])object2);
                object2 = new h4(this);
                ((SwipeRefreshLayout)object3).setOnRefreshListener((SwipeRefreshLayout$j)object2);
            }
        } else {
            object3 = (s)this.getMViewBinding();
            if (object3 != null && (object3 = ((s)object3).c) != null) {
                ((SwipeRefreshLayout)object3).setEnabled(false);
            }
        }
        object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        Object object4 = this.postAdapterFrom();
        Object object5 = roomPostBaseFragment.mExposureHelper;
        String string2 = this.pageName();
        String string3 = roomPostBaseFragment.mPageFrom;
        object2 = this.getViewLifecycleOwner();
        Intrinsics.g(object2, "getViewLifecycleOwner(...)");
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a((u)object2);
        object2 = object3;
        object3 = new com.transsion.postdetail.ui.adapter.i((Context)object, (PostAdapterFrom)((Object)object4), (sj.b)object5, string2, string3, lifecycleCoroutineScope);
        object2 = ((BaseQuickAdapter)object3).h0();
        n10 = 1;
        ((f)object2).z(n10 != 0);
        ((BaseQuickAdapter)object3).h0().y(n10 != 0);
        object2 = ((BaseQuickAdapter)object3).h0();
        n8 = roomPostBaseFragment.preLoadNum;
        ((f)object2).E(n8);
        object2 = ((BaseQuickAdapter)object3).h0();
        object4 = new PostListLoadMoreView();
        object5 = new i4(roomPostBaseFragment);
        ((PostListLoadMoreView)object4).setOnFailClickCallback((Function0)object5);
        ((f)object2).C((q6.a)object4);
        object2 = ((BaseQuickAdapter)object3).h0();
        object4 = new j4(roomPostBaseFragment);
        ((f)object2).D((p6.f)object4);
        object2 = new RoomPostBaseFragment$b();
        ((BaseQuickAdapter)object3).R0((DiffUtil$e)object2);
        object2 = new k4(roomPostBaseFragment);
        ((BaseQuickAdapter)object3).w1((p6.d)object2);
        n8 = R$id.fl_cover;
        int n11 = R$id.tv_room_name;
        int n12 = R$id.tv_post_date;
        int n13 = R$id.v_post_like;
        int n14 = R$id.v_post_comment;
        int n15 = R$id.v_post_share;
        int n16 = R$id.v_post_download;
        int n17 = R$id.cl_subject_content;
        int n18 = R$id.tv_room_tag;
        int n19 = R$id.clHotComment;
        int n20 = R$id.tv_staggered_post_like;
        int n21 = R$id.iv_user_avatar;
        int n22 = R$id.tv_user_name;
        int n23 = R$id.refresh_more;
        int n24 = R$id.ivNegativeFeedback;
        object2 = new int[]{n8, n11, n12, n13, n14, n15, n16, n17, n18, n19, n20, n21, n22, n23, n24};
        ((BaseQuickAdapter)object3).l((int[])object2);
        object2 = new l4(roomPostBaseFragment);
        ((BaseQuickAdapter)object3).s1((p6.b)object2);
        roomPostBaseFragment.mAdapter = object3;
        object3 = (s)this.getMViewBinding();
        if (object3 != null && (object3 = ((s)object3).b) != null) {
            n9 = this.isStaggeredPost() ? 1 : 0;
            if (n9 != 0) {
                n8 = 2;
                object2 = new StaggeredGridLayoutManager(n8, n10);
                ((StaggeredGridLayoutManager)object2).f0(n8);
            } else {
                object4 = ((View)object3).getContext();
                object2 = new NpaLinearLayoutManager((Context)object4);
            }
            ((RecyclerView)object3).setLayoutManager((RecyclerView$m)object2);
            n9 = this.isStaggeredPost() ? 1 : 0;
            if (n9 != 0 && (object2 = (s)this.getMViewBinding()) != null && (object2 = ((s)object2).b) != null && (n9 = ((RecyclerView)object2).getItemDecorationCount()) == 0 && (object2 = (s)this.getMViewBinding()) != null && (object2 = ((s)object2).b) != null) {
                float f9 = 6.0f;
                n11 = a0.a(f9);
                object4 = new ig.g(n11, n10 != 0);
                ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object4);
            }
            object2 = roomPostBaseFragment.mAdapter;
            ((RecyclerView)object3).setAdapter((RecyclerView$Adapter)object2);
        }
        if ((object3 = roomPostBaseFragment.mViewModel) != null && (object3 = ((RoomPostViewModel)object3).C()) != null) {
            object2 = new v3(roomPostBaseFragment);
            object = new RoomPostBaseFragment$d((Function1)object2);
            ((LiveData)object3).j(roomPostBaseFragment, (c0)object);
        }
        if ((object3 = roomPostBaseFragment.mDetailViewModel) != null && (object3 = ((PostDetailViewModel)object3).A()) != null) {
            object2 = new w3(roomPostBaseFragment);
            object = new RoomPostBaseFragment$d((Function1)object2);
            ((LiveData)object3).j(roomPostBaseFragment, (c0)object);
        }
        if (!(bl = ((m)(object3 = m.a)).e()) && (object3 = roomPostBaseFragment.mAdapter) != null) {
            view = roomPostBaseFragment.getLocalNoNetworkView(false);
            ((BaseQuickAdapter)object3).Y0(view);
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public abstract boolean isNeedInsertPublishPost();

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public abstract boolean isStaggeredPost();

    public abstract boolean isSwipeRefreshEnable();

    public void lazyLoadData() {
        int n8 = this.isAdded();
        if (n8 != 0 && (n8 = this.isDetached()) == 0 && (n8 = this.isRemoving()) == 0) {
            this.showLoadingView();
            n8 = 2;
            boolean bl = true;
            RoomPostBaseFragment.loadData$default(this, bl, false, n8, null);
            g g9 = g.a;
            g9.d(bl);
            this.initFeedVideo();
        }
    }

    public abstract void loadData(boolean var1, boolean var2);

    public hj.b newLogViewConfig() {
        String string2 = this.pageName();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = new v0(this);
        this.mViewModel = object = (RoomPostViewModel)((v0)object).a(RoomPostViewModel.class);
        object = new v0(this);
        Object object2 = PostDetailViewModel.class;
        this.mDetailViewModel = object = (PostDetailViewModel)((v0)object).a((Class)object2);
        this.mPageFrom = object = hj.i.a.i();
        object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            object2 = "subpage_name";
            String string2 = this.subpageName();
            object = ((HashMap)object).put(object2, string2);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.getMHandler().removeCallbacksAndMessages(null);
        dp.a a9 = this.mFeedVideoManager;
        if (a9 != null) {
            a9.onPageDestroy();
        }
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                this.logPause();
                this.localLogPause();
                dp.a a9 = this.mFeedVideoManager;
                if (a9 != null) {
                    a9.b();
                }
            } else {
                this.logResume();
                dp.a a10 = this.mFeedVideoManager;
                if (a10 != null) {
                    a10.c();
                }
            }
        }
        k.h(null, this, bl, null, 9, null);
    }

    public abstract void onItemHeaderClick(PostSubjectItem var1);

    public abstract String onItemHeaderModuleName();

    public void onLeftButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
    }

    public void onPause() {
        super.onPause();
        this.localLogPause();
        dp.a a9 = this.mFeedVideoManager;
        if (a9 != null) {
            a9.b();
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
                object = this.postItem;
                ((PostSaveHelper)object2).e((PostSubjectItem)object);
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
        Object object;
        super.onResume();
        boolean bl = this.isVisible();
        if (bl && (object = this.mFeedVideoManager) != null) {
            object.c();
        }
        if ((object = NegativeFeedbackHelper.a.e()) != null) {
            this.removePost((String)object);
            this.checkToShowEmptyView();
        }
    }

    public void onRightButtonClick(TRDialog object) {
        Intrinsics.h(object, "dialog");
        object = b.a;
        FragmentActivity fragmentActivity = this.getActivity();
        Intrinsics.f(fragmentActivity, "null cannot be cast to non-null type android.app.Activity");
        ((b)object).a(fragmentActivity, 101);
    }

    public void openRoomDetail(PostSubjectItem object) {
        if (object != null && (object = ((PostSubjectItem)object).getGroup()) != null && (object = ((Group)object).getGroupId()) != null) {
            Object object2 = TheRouter.c("/room/detail");
            String string2 = "id";
            object = ((Navigator)object2).K(string2, (String)object);
            object2 = this.requireContext();
            int n8 = 2;
            Navigator.x((Navigator)object, (Context)object2, null, n8, null);
        }
    }

    public void openSubjectDetail(PostSubjectItem object) {
        if (object != null && (object = ((PostSubjectItem)object).getSubject()) != null) {
            int n8;
            Object object2 = TheRouter.c("/movie/detail");
            Object object3 = ((Subject)object).getSubjectType();
            if (object3 != null) {
                n8 = (Integer)object3;
            } else {
                object3 = SubjectType.MOVIE;
                n8 = ((SubjectType)((Object)object3)).getValue();
            }
            object2 = ((Navigator)object2).F("subject_type", n8);
            String string2 = ((Subject)object).getSubjectId();
            object2 = ((Navigator)object2).K("id", string2);
            object3 = "ops";
            object = ((Subject)object).getOps();
            object = ((Navigator)object2).K((String)object3, (String)object);
            object2 = this.requireContext();
            n8 = 2;
            string2 = null;
            Navigator.x((Navigator)object, (Context)object2, null, n8, null);
        }
    }

    public void openUserCenter(PostSubjectItem object) {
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

    public abstract String pageName();

    public abstract PostAdapterFrom postAdapterFrom();

    public void retryLoadData() {
        int n8;
        Object object = this.mAdapter;
        if (object != null) {
            object = ((BaseQuickAdapter)object).getData();
        } else {
            n8 = 0;
            object = null;
        }
        object = (Collection)object;
        int n9 = 1;
        if (object != null && (n8 = object.isEmpty()) == 0) {
            n8 = 0;
            object = null;
        } else {
            n8 = n9;
        }
        if (n8 != 0) {
            this.showLoadingView();
        }
        RoomPostBaseFragment.loadData$default(this, false, n8 != 0, n9, null);
    }

    protected final void setMAdapter(com.transsion.postdetail.ui.adapter.i i8) {
        this.mAdapter = i8;
    }

    protected final void setMDetailViewModel(PostDetailViewModel postDetailViewModel) {
        this.mDetailViewModel = postDetailViewModel;
    }

    protected final void setMExposureHelper(sj.b b9) {
        this.mExposureHelper = b9;
    }

    protected final void setMGroupId(String string2) {
        this.mGroupId = string2;
    }

    protected final void setMPage(String string2) {
        this.mPage = string2;
    }

    protected final void setMPageFrom(String string2) {
        this.mPageFrom = string2;
    }

    protected final void setMParentTypeName(String string2) {
        this.mParentTypeName = string2;
    }

    protected final void setMPerPage(int n8) {
        this.mPerPage = n8;
    }

    protected final void setMTopTab(RoomTabItem roomTabItem) {
        this.mTopTab = roomTabItem;
    }

    protected final void setMViewModel(RoomPostViewModel roomPostViewModel) {
        this.mViewModel = roomPostViewModel;
    }

    public final void setOnNumNotExposureListener(q q8) {
        Intrinsics.h(q8, "listener");
        sj.b b9 = this.mExposureHelper;
        if (b9 != null) {
            b9.p(q8);
        }
    }

    public abstract String subpageName();

    public abstract int tabIndex();

    /*
     * Enabled aggressive block sorting
     */
    public void updateData(PostSubjectBean object) {
        boolean bl;
        int n8;
        int n9;
        Object object2;
        block44: {
            ArrayList<Object> arrayList;
            int n10;
            Object object3;
            block47: {
                boolean bl2;
                Object object4;
                Object object5;
                boolean bl3;
                block46: {
                    block42: {
                        block45: {
                            boolean bl4;
                            block43: {
                                boolean bl5;
                                Object object6;
                                object2 = this.getLogViewConfig();
                                String string2 = "ops";
                                n9 = 1;
                                if ((object2 == null || (object2 = ((hj.b)object2).g()) == null || (n8 = ((HashMap)object2).containsKey(string2)) != n9) && object != null && (object2 = ((PostSubjectBean)object).getItems()) != null && (object2 = (PostSubjectItem)CollectionsKt.k0((List)object2)) != null && (object2 = ((PostSubjectItem)object2).getOps()) != null) {
                                    object6 = this.getLogViewConfig();
                                    if (object6 != null && (object6 = ((hj.b)object6).g()) != null) {
                                        object6 = (String)((HashMap)object6).put(string2, object2);
                                    }
                                    if (bl5 = (object6 = this.getParentFragment()) instanceof PageStatusFragment) {
                                        object6 = this.getParentFragment();
                                        object3 = "null cannot be cast to non-null type com.transsion.baseui.fragment.PageStatusFragment<*>";
                                        Intrinsics.f(object6, (String)object3);
                                        object6 = ((PageStatusFragment)object6).getLogViewConfig();
                                        if (object6 != null && (object6 = ((hj.b)object6).g()) != null) {
                                            object2 = (String)((HashMap)object6).put(string2, object2);
                                        }
                                    }
                                }
                                if ((object2 = this.mRefreshResultCallback) != null) {
                                    object2.invoke();
                                }
                                this.showContentView();
                                object2 = (s)this.getMViewBinding();
                                string2 = null;
                                if (object2 != null && (object2 = ((s)object2).c) != null && (n8 = ((SwipeRefreshLayout)object2).isRefreshing()) == n9 && (object2 = (s)this.getMViewBinding()) != null && (object2 = ((s)object2).c) != null) {
                                    ((SwipeRefreshLayout)object2).setRefreshing(false);
                                }
                                if ((object2 = this.mAdapter) == null || (object2 = ((BaseQuickAdapter)object2).getData()) == null) {
                                    object2 = new ArrayList();
                                }
                                bl5 = false;
                                object6 = null;
                                if (object == null || (object3 = (Collection)((PostSubjectBean)object).getItems()) == null || (n10 = object3.isEmpty())) break block42;
                                object3 = this.getParentFragment();
                                bl4 = object3 instanceof d;
                                if (bl4) {
                                    object3 = (d)object3;
                                    object3.O();
                                }
                                if ((object3 = this.getLogViewConfig()) != null) {
                                    ((hj.b)object3).k(n9 != 0);
                                }
                                if ((object3 = ((PostSubjectBean)object).getPager()) != null) {
                                    object3 = ((Pager)object3).getNextPage();
                                } else {
                                    n10 = 0;
                                    object3 = null;
                                }
                                this.mPage = object3;
                                object3 = ((PostSubjectBean)object).getSubject();
                                if (object3 != null) {
                                    this.mSubject = object3 = ((PostSubjectBean)object).getSubject();
                                }
                                if ((object3 = ((PostSubjectBean)object).getGroup()) != null) {
                                    this.mGroup = object3 = ((PostSubjectBean)object).getGroup();
                                }
                                if (!(n10 = ((PostSubjectBean)object).isRefresh())) break block43;
                                object2 = this.mAdapter;
                                if (object2 != null) {
                                    object3 = ((PostSubjectBean)object).getItems();
                                    ((BaseQuickAdapter)object2).n1((Collection)object3);
                                }
                                if ((object2 = (s)this.getMViewBinding()) != null && (object2 = ((s)object2).b()) != null) {
                                    object3 = new c4(this);
                                    ((View)object2).post((Runnable)object3);
                                }
                                break block44;
                            }
                            object3 = ((PostSubjectBean)object).getItems();
                            if (object3 == null) break block44;
                            bl4 = this instanceof RoomPostExploreFragment;
                            if (bl4) {
                                object3 = (Iterable)object3;
                                arrayList = new ArrayList<Object>();
                                object3 = object3.iterator();
                                while (bl3 = object3.hasNext()) {
                                    boolean bl6;
                                    object4 = object5 = object3.next();
                                    object4 = (PostSubjectItem)object5;
                                    Group group = ((PostSubjectItem)object4).getGroup();
                                    if (group == null && !(bl6 = ((PostSubjectItem)object4).isRoomCacheListStart()) && !(bl2 = ((PostSubjectItem)object4).isRoomCacheListEnd())) continue;
                                    arrayList.add(object5);
                                }
                                object3 = arrayList;
                            }
                            arrayList = new ArrayList<Object>();
                            object5 = object2;
                            object5 = (Collection)object2;
                            bl3 = object5.isEmpty();
                            if (bl3) break block45;
                            object3 = object3.iterator();
                            break block46;
                        }
                        object5 = object3;
                        object5 = ((Iterable)object3).iterator();
                        while (bl2 = object5.hasNext()) {
                            Group group;
                            object4 = (PostSubjectItem)object5.next();
                            Subject subject = this.mSubject;
                            if (subject != null) {
                                ((PostSubjectItem)object4).setSubject(subject);
                            }
                            if ((group = this.mGroup) == null) continue;
                            ((PostSubjectItem)object4).setGroup(group);
                        }
                        object3 = (Collection)object3;
                        arrayList.addAll((Collection<Object>)object3);
                        break block47;
                    }
                    n10 = object2.isEmpty();
                    if (n10) {
                        this.checkToShowEmptyView();
                        return;
                    }
                    object3 = this.mAdapter;
                    if (object3 != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null && (n10 = ((f)object3).r()) == n9) {
                        n10 = n9;
                    } else {
                        n10 = 0;
                        object3 = null;
                    }
                    if (n10 == 0) return;
                    if ((object2 = (PostSubjectItem)CollectionsKt.v0((List)object2)) != null && (n8 = ((PostSubjectItem)object2).isRoomCache()) == n9) {
                        n8 = n9;
                    } else {
                        n8 = 0;
                        object2 = null;
                    }
                    if (n8 != 0) {
                        object = this.mAdapter;
                        if (object == null) return;
                        if ((object = ((BaseQuickAdapter)object).h0()) == null) return;
                        ((f)object).s();
                        return;
                    }
                    if (object != null) {
                        object2 = ((PostSubjectBean)object).getPager();
                    } else {
                        n8 = 0;
                        object2 = null;
                    }
                    if (object2 != null) {
                        boolean bl7;
                        if ((object = ((PostSubjectBean)object).getPager()) != null) {
                            object = ((Pager)object).getHasMore();
                            object2 = Boolean.TRUE;
                            bl7 = Intrinsics.c(object, object2);
                        } else {
                            bl7 = false;
                            object = null;
                        }
                        if (!bl7) {
                            object = this.mAdapter;
                            if (object == null) return;
                            if ((object = ((BaseQuickAdapter)object).h0()) == null) return;
                            f.u((f)object, false, n9, null);
                            return;
                        }
                    }
                    if ((object = this.mAdapter) == null) return;
                    if ((object = ((BaseQuickAdapter)object).h0()) == null) return;
                    ((f)object).v();
                    return;
                }
                while (bl3 = object3.hasNext()) {
                    object5 = (PostSubjectItem)object3.next();
                    bl2 = object2.contains(object5);
                    if (bl2) continue;
                    object4 = this.mSubject;
                    if (object4 != null) {
                        ((PostSubjectItem)object5).setSubject((Subject)object4);
                    }
                    if ((object4 = this.mGroup) != null) {
                        ((PostSubjectItem)object5).setGroup((Group)object4);
                    }
                    arrayList.add(object5);
                }
            }
            if (n10 = arrayList.isEmpty()) {
                object3 = this.mAdapter;
                if (object3 != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null) {
                    f.u((f)object3, false, n9, null);
                }
                if ((n8 = (int)(object2.isEmpty() ? 1 : 0)) != 0) {
                    this.checkToShowEmptyView();
                }
            } else {
                object2 = this.mAdapter;
                if (object2 != null) {
                    ((BaseQuickAdapter)object2).q(arrayList);
                }
            }
        }
        if ((object2 = this.mAdapter) != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null && (n8 = (int)(((f)object2).r() ? 1 : 0)) == n9 && (object2 = this.mAdapter) != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
            ((f)object2).s();
        }
        if ((object2 = ((PostSubjectBean)object).getPager()) == null) return;
        if ((object = ((PostSubjectBean)object).getPager()) != null) {
            object = ((Pager)object).getHasMore();
            object2 = Boolean.TRUE;
            bl = Intrinsics.c(object, object2);
        } else {
            bl = false;
            object = null;
        }
        if (bl) return;
        object = this.mAdapter;
        if (object == null) return;
        if ((object = ((BaseQuickAdapter)object).h0()) == null) return;
        f.u((f)object, false, n9, null);
    }

    public void updateRoomCacheData(int n8, PostSubjectBean serializable) {
        boolean bl;
        Object object;
        int n9;
        Object object2 = this.getLogViewConfig();
        int n10 = 1;
        if (object2 != null) {
            ((hj.b)object2).k(n10 != 0);
        }
        if ((object2 = this.mRefreshResultCallback) != null) {
            object2.invoke();
        }
        this.showContentView();
        object2 = (s)this.getMViewBinding();
        if (object2 != null && (object2 = ((s)object2).c) != null && (n9 = ((SwipeRefreshLayout)object2).isRefreshing()) == n10 && (object2 = (s)this.getMViewBinding()) != null && (object2 = ((s)object2).c) != null) {
            ((SwipeRefreshLayout)object2).setRefreshing(false);
        }
        if ((object2 = this.mAdapter) == null || (object2 = ((BaseQuickAdapter)object2).getData()) == null) {
            object2 = new ArrayList();
        }
        if (serializable != null && (object = (Collection)((PostSubjectBean)serializable).getItems()) != null && !(bl = object.isEmpty())) {
            Object object3;
            object = ((PostSubjectBean)serializable).getPager();
            if (object != null) {
                object = ((Pager)object).getNextPage();
            } else {
                bl = false;
                object = null;
            }
            this.mPage = object;
            object = ((PostSubjectBean)serializable).getSubject();
            if (object != null) {
                this.mSubject = object = ((PostSubjectBean)serializable).getSubject();
            }
            if ((object = ((PostSubjectBean)serializable).getGroup()) != null) {
                this.mGroup = object = ((PostSubjectBean)serializable).getGroup();
            }
            if (bl = ((PostSubjectBean)serializable).isRefresh()) {
                object3 = this.mAdapter;
                if (object3 != null) {
                    object2 = ((PostSubjectBean)serializable).getItems();
                    ((BaseQuickAdapter)object3).n1((Collection)object2);
                }
                if ((object3 = (s)this.getMViewBinding()) != null && (object3 = ((s)object3).b()) != null) {
                    object2 = new f4(this);
                    ((View)object3).post((Runnable)object2);
                }
            } else {
                object = ((PostSubjectBean)serializable).getItems();
                if (object != null) {
                    Object object4;
                    int n11 = this instanceof RoomPostExploreFragment;
                    if (n11 != 0) {
                        boolean bl2;
                        object = (Iterable)object;
                        object4 = new ArrayList();
                        object = object.iterator();
                        while (bl2 = object.hasNext()) {
                            boolean bl3;
                            boolean bl4;
                            Object t8 = object.next();
                            Object object5 = t8;
                            object5 = (PostSubjectItem)t8;
                            Group group = ((PostSubjectItem)object5).getGroup();
                            if (group == null && !(bl4 = ((PostSubjectItem)object5).isRoomCacheListStart()) && !(bl3 = ((PostSubjectItem)object5).isRoomCacheListEnd())) continue;
                            object4.add(t8);
                        }
                        object = object4;
                    }
                    if ((n11 = object.isEmpty()) != 0) {
                        object3 = this.mAdapter;
                        if (object3 != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null) {
                            f.u((f)object3, false, n10, null);
                        }
                        if ((n8 = (int)(object2.isEmpty() ? 1 : 0)) != 0) {
                            this.checkToShowEmptyView();
                        }
                    } else {
                        n9 = n8 + 1;
                        object4 = this.mAdapter;
                        if (object4 != null) {
                            n11 = ((BaseQuickAdapter)object4).getItemCount();
                        } else {
                            n11 = 0;
                            object4 = null;
                        }
                        if (n9 < n11) {
                            object3 = this.mAdapter;
                            if (object3 != null) {
                                object = (Collection)object;
                                ((BaseQuickAdapter)object3).o(n9, (Collection)object);
                            }
                        } else {
                            object2 = this.mAdapter;
                            if (object2 != null) {
                                if (n8 < 0) {
                                    n8 = 0;
                                    object3 = null;
                                }
                                object = (Collection)object;
                                ((BaseQuickAdapter)object2).o(n8, (Collection)object);
                            }
                        }
                    }
                }
            }
            if ((object3 = this.mAdapter) != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null && (n8 = (int)(((f)object3).r() ? 1 : 0)) == n10 && (object3 = this.mAdapter) != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null) {
                ((f)object3).s();
            }
            if ((object3 = ((PostSubjectBean)serializable).getPager()) != null) {
                object3 = ((Pager)object3).getHasMore();
                serializable = Boolean.TRUE;
                n8 = Intrinsics.c(object3, serializable) ? 1 : 0;
            } else {
                n8 = 0;
                object3 = null;
            }
            if (n8 == 0 && (object3 = this.mAdapter) != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null) {
                f.u((f)object3, false, n10, null);
            }
            return;
        }
        n8 = object2.isEmpty() ? 1 : 0;
        if (n8 != 0) {
            this.checkToShowEmptyView();
        } else {
            Object object6 = this.mAdapter;
            if (object6 != null && (object6 = ((BaseQuickAdapter)object6).h0()) != null && (n8 = (int)(((f)object6).r() ? 1 : 0)) == n10) {
                n8 = n10;
            } else {
                n8 = 0;
                object6 = null;
            }
            if (n8 != 0) {
                if (serializable != null && (object6 = ((PostSubjectBean)serializable).getPager()) != null) {
                    object6 = ((Pager)object6).getHasMore();
                    serializable = Boolean.TRUE;
                    n8 = Intrinsics.c(object6, serializable) ? 1 : 0;
                } else {
                    n8 = 0;
                    object6 = null;
                }
                if (n8 == 0) {
                    object6 = this.mAdapter;
                    if (object6 != null && (object6 = ((BaseQuickAdapter)object6).h0()) != null) {
                        f.u((f)object6, false, n10, null);
                    }
                } else {
                    object6 = this.mAdapter;
                    if (object6 != null && (object6 = ((BaseQuickAdapter)object6).h0()) != null) {
                        ((f)object6).v();
                    }
                }
            }
        }
    }
}

