/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.OnBackPressedDispatcher;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import aq.h;
import bo.d;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.tn.lib.view.DefaultView;
import com.tn.lib.view.DefaultView$DefaultViewStyle;
import com.tn.lib.view.DefaultView$ModelStyle;
import com.tn.lib.widget.R$mipmap;
import com.tn.lib.widget.dialog.TRDialog;
import com.tn.lib.widget.dialog.TRDialog$a;
import com.tn.lib.widget.dialog.TRDialogListener;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.memberapi.IMemberApi;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.ninegridview.helper.FileHelper;
import com.transsion.ninegridview.helper.b;
import com.transsion.player.config.RenderType;
import com.transsion.player.orplayer.g;
import com.transsion.player.orplayer.g$a;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.control.VideoPagerChangeControl;
import com.transsion.postdetail.helper.ImmVideoHelper;
import com.transsion.postdetail.helper.NegativeFeedbackHelper;
import com.transsion.postdetail.helper.a;
import com.transsion.postdetail.ui.adapter.e;
import com.transsion.postdetail.ui.fragment.VideoFragment$a;
import com.transsion.postdetail.ui.fragment.VideoFragment$b;
import com.transsion.postdetail.ui.fragment.VideoFragment$d;
import com.transsion.postdetail.ui.fragment.VideoFragment$e;
import com.transsion.postdetail.ui.fragment.VideoFragment$f;
import com.transsion.postdetail.ui.fragment.VideoFragment$special$$inlined$viewModels$default$1;
import com.transsion.postdetail.ui.fragment.VideoFragment$special$$inlined$viewModels$default$2;
import com.transsion.postdetail.ui.fragment.VideoFragment$special$$inlined$viewModels$default$3;
import com.transsion.postdetail.ui.fragment.a6;
import com.transsion.postdetail.ui.fragment.b6;
import com.transsion.postdetail.ui.fragment.c6;
import com.transsion.postdetail.ui.fragment.d6;
import com.transsion.postdetail.ui.fragment.e6;
import com.transsion.postdetail.ui.fragment.f6;
import com.transsion.postdetail.ui.fragment.g6;
import com.transsion.postdetail.ui.fragment.h6;
import com.transsion.postdetail.ui.fragment.i6;
import com.transsion.postdetail.ui.fragment.j6;
import com.transsion.postdetail.ui.fragment.k6;
import com.transsion.postdetail.ui.fragment.l6;
import com.transsion.postdetail.ui.fragment.v5;
import com.transsion.postdetail.ui.fragment.w5;
import com.transsion.postdetail.ui.fragment.x5;
import com.transsion.postdetail.ui.fragment.y5;
import com.transsion.postdetail.ui.fragment.z5;
import com.transsion.postdetail.ui.view.ImmVideoLoadMoreView;
import com.transsion.postdetail.ui.view.ImmVideoNoNetworkView;
import com.transsion.postdetail.util.PostSaveHelper;
import com.transsion.postdetail.viewmodel.PostDetailViewModel;
import com.transsion.room.api.IAudioApi;
import com.transsion.shorttv.base.pager.PagerLayoutManager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.n0;
import lg.a$a;
import nh.m;
import nh.n;
import r6.f;
import so.r;
import uh.b$a;

public final class VideoFragment
extends BaseFragment
implements zm.e,
TRDialogListener {
    private static final String CURRENT_INDEX = "CURRENT_INDEX";
    public static final VideoFragment$a Companion;
    public static final String PAGE_NAME = "postdetail_video";
    private boolean attachToMain;
    private String commentId;
    private int currentDownloadedIndex;
    private ArrayList downloadedShortsList;
    private boolean fromComment;
    private boolean hasShownOnlineToast;
    private boolean isFirstLoadMore;
    private boolean isFromDownloaded;
    private boolean isLoadingData;
    private final List list;
    private e mAdapter;
    private final Lazy mAudioApi$delegate;
    private String mItemType;
    private String mNextPage;
    private g mOrPlayer;
    private ORPlayerView mOrPlayerView;
    private VideoPagerChangeControl mPagerChangeControl;
    private PagerLayoutManager mPagerLayoutManager;
    private int mPerPage;
    private String mPostId;
    private int mTabId;
    private final Lazy mVideoViewModel$delegate;
    private boolean needBackToRoom;
    private String pageFrom;
    private boolean prioritizeDownloaded;
    private long resumeTimeStamp;
    private int savedCurrentIndex;
    private int startDownloadedIndex;
    private String tran_ops;
    private BiddingListManager v3ListManager;
    private boolean videoLoadMore;

    static {
        VideoFragment$a videoFragment$a;
        Companion = videoFragment$a = new VideoFragment$a(null);
    }

    public VideoFragment() {
        int n8;
        Object object = "";
        this.mPostId = object;
        this.mItemType = object;
        this.mNextPage = "1";
        this.mPerPage = 5;
        this.commentId = object;
        object = new VideoFragment$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(PostDetailViewModel.class);
        VideoFragment$special$$inlined$viewModels$default$2 videoFragment$special$$inlined$viewModels$default$2 = new VideoFragment$special$$inlined$viewModels$default$2((Function0)object);
        VideoFragment$special$$inlined$viewModels$default$3 videoFragment$special$$inlined$viewModels$default$3 = new VideoFragment$special$$inlined$viewModels$default$3((Function0)object, this);
        this.mVideoViewModel$delegate = object = FragmentViewModelLazyKt.a(this, kClass, videoFragment$special$$inlined$viewModels$default$2, videoFragment$special$$inlined$viewModels$default$3);
        object = new l6();
        this.mAudioApi$delegate = object = LazyKt.b((Function0)object);
        this.isFirstLoadMore = true;
        this.currentDownloadedIndex = n8 = -1;
        this.savedCurrentIndex = n8;
        this.list = object = CollectionsKt.e(PostItemType.SUBJECT.getValue());
    }

    public static /* synthetic */ Unit a0(VideoFragment videoFragment, List list2) {
        return VideoFragment.initViewModel$lambda$10(videoFragment, list2);
    }

    public static final /* synthetic */ ArrayList access$getDownloadedShortsList$p(VideoFragment videoFragment) {
        return videoFragment.downloadedShortsList;
    }

    public static final /* synthetic */ boolean access$getHasShownOnlineToast$p(VideoFragment videoFragment) {
        return videoFragment.hasShownOnlineToast;
    }

    public static final /* synthetic */ e access$getMAdapter$p(VideoFragment videoFragment) {
        return videoFragment.mAdapter;
    }

    public static final /* synthetic */ VideoPagerChangeControl access$getMPagerChangeControl$p(VideoFragment videoFragment) {
        return videoFragment.mPagerChangeControl;
    }

    public static final /* synthetic */ PostDetailViewModel access$getMVideoViewModel(VideoFragment videoFragment) {
        return videoFragment.getMVideoViewModel();
    }

    public static final /* synthetic */ boolean access$getNeedBackToRoom$p(VideoFragment videoFragment) {
        return videoFragment.needBackToRoom;
    }

    public static final /* synthetic */ int access$getStartDownloadedIndex$p(VideoFragment videoFragment) {
        return videoFragment.startDownloadedIndex;
    }

    public static final /* synthetic */ boolean access$isFromDownloaded$p(VideoFragment videoFragment) {
        return videoFragment.isFromDownloaded;
    }

    public static final /* synthetic */ void access$loadData(VideoFragment videoFragment) {
        videoFragment.loadData();
    }

    public static final /* synthetic */ void access$loadMore(VideoFragment videoFragment) {
        videoFragment.loadMore();
    }

    public static final /* synthetic */ void access$setHasShownOnlineToast$p(VideoFragment videoFragment, boolean bl) {
        videoFragment.hasShownOnlineToast = bl;
    }

    public static /* synthetic */ void b0(VideoFragment videoFragment) {
        VideoFragment.initAdapter$lambda$7$lambda$6(videoFragment);
    }

    public static /* synthetic */ Unit c0(ImmVideoNoNetworkView immVideoNoNetworkView, VideoFragment videoFragment) {
        return VideoFragment.getNotNetErrorView$lambda$28$lambda$26(immVideoNoNetworkView, videoFragment);
    }

    private final boolean checkItemType(String string2) {
        return this.list.contains(string2);
    }

    public static /* synthetic */ Unit d0(VideoFragment videoFragment, PostSubjectBean postSubjectBean) {
        return VideoFragment.initViewModel$lambda$8(videoFragment, postSubjectBean);
    }

    private final void doLoadData() {
        Serializable serializable;
        int n8 = 1;
        int n9 = this.isLoadingData;
        if (n9 != 0) {
            return;
        }
        n9 = this.prioritizeDownloaded;
        if (n9 != 0 && (serializable = this.downloadedShortsList) != null && (n9 = serializable.isEmpty()) == 0) {
            this.currentDownloadedIndex = n9 = this.currentDownloadedIndex + n8;
            Serializable serializable2 = this.downloadedShortsList;
            Intrinsics.e(serializable2);
            int n10 = serializable2.size();
            if (n9 < n10) {
                serializable = this.downloadedShortsList;
                Intrinsics.e(serializable);
                n10 = this.currentDownloadedIndex;
                serializable = serializable.get(n10);
                Intrinsics.g(serializable, "get(...)");
                serializable = (PostSubjectItem)serializable;
                Object object = new PostSubjectItem[n8];
                object[0] = serializable;
                object = CollectionsKt.q(object);
                serializable2 = new PostSubjectBean((List)object, null, null, null);
                this.updateData((PostSubjectBean)serializable2);
                return;
            }
            this.prioritizeDownloaded = false;
        }
        this.isLoadingData = n8;
        PostDetailViewModel postDetailViewModel = this.getMVideoViewModel();
        String string2 = this.mPostId;
        int n11 = this.mTabId;
        String string3 = this.mNextPage;
        int n12 = this.mPerPage;
        boolean bl = this.videoLoadMore;
        n9 = this.attachToMain ? 1 : 0;
        int n13 = n9 != 0 && (string2 == null || (n9 = string2.length()) == 0) ? n8 : 0;
        postDetailViewModel.u(string2, n11, string3, n12, bl, n13);
    }

    public static /* synthetic */ void e0(VideoFragment videoFragment, View view) {
        VideoFragment.initBack$lambda$15(videoFragment, view);
    }

    public static /* synthetic */ void f0(VideoFragment videoFragment, DefaultView defaultView, View view) {
        VideoFragment.getEmptyView$lambda$25$lambda$24(videoFragment, defaultView, view);
    }

    public static /* synthetic */ Unit g0(VideoFragment videoFragment, Integer n8) {
        return VideoFragment.observeRemoveVideo$lambda$18(videoFragment, n8);
    }

    private final View getEmptyView(Context object) {
        Object object2 = DefaultView$ModelStyle.MODEL_STYLE_NIGHT;
        DefaultView defaultView = new DefaultView((Context)object, (DefaultView$ModelStyle)((Object)object2));
        int n8 = -1;
        object2 = new ViewGroup.LayoutParams(n8, n8);
        defaultView.setLayoutParams((ViewGroup.LayoutParams)object2);
        defaultView.setGravity(17);
        defaultView.setDefaultImageViewVisibility(0);
        n8 = R$mipmap.ic_no_content;
        defaultView.setDefaultImage(n8);
        n8 = com.tn.lib.widget.R$string.no_content;
        Object object3 = ((Context)object).getString(n8);
        String string2 = "getString(...)";
        Intrinsics.g(object3, string2);
        defaultView.setDescText((CharSequence)object3);
        object3 = DefaultView$DefaultViewStyle.STYLE_IMAGE_DESC_BTN;
        defaultView.setStyle((DefaultView$DefaultViewStyle)((Object)object3));
        defaultView.setBtnVisibility(0);
        n8 = com.transsion.baseui.R$string.retry_text;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, string2);
        defaultView.setBtnText((CharSequence)object);
        object = new w5(this, defaultView);
        defaultView.setBtnClickListener((View.OnClickListener)object);
        defaultView.setVisibility(0);
        return defaultView;
    }

    private static final void getEmptyView$lambda$25$lambda$24(VideoFragment videoFragment, DefaultView defaultView, View view) {
        videoFragment.loadData();
        defaultView.setVisibility(8);
    }

    private final IAudioApi getMAudioApi() {
        return (IAudioApi)this.mAudioApi$delegate.getValue();
    }

    private final PostDetailViewModel getMVideoViewModel() {
        return (PostDetailViewModel)this.mVideoViewModel$delegate.getValue();
    }

    private final View getNotNetErrorView(Context object) {
        ImmVideoNoNetworkView immVideoNoNetworkView = new ImmVideoNoNetworkView((Context)object);
        c.e(immVideoNoNetworkView);
        object = new z5(immVideoNoNetworkView, this);
        immVideoNoNetworkView.retry((Function0)object);
        object = new a6();
        immVideoNoNetworkView.goToSetting((Function0)object);
        com.tn.lib.view.r.a(PAGE_NAME);
        return immVideoNoNetworkView;
    }

    private static final Unit getNotNetErrorView$lambda$28$lambda$26(ImmVideoNoNetworkView immVideoNoNetworkView, VideoFragment videoFragment) {
        c.g(immVideoNoNetworkView);
        videoFragment.showProgress();
        videoFragment.loadData();
        com.tn.lib.view.r.b(PAGE_NAME);
        return Unit.a;
    }

    private static final Unit getNotNetErrorView$lambda$28$lambda$27() {
        com.tn.lib.view.r.c(PAGE_NAME);
        return Unit.a;
    }

    public static /* synthetic */ void h0(VideoFragment videoFragment, View view) {
        VideoFragment.initBack$lambda$14(videoFragment, view);
    }

    private final void hideProgress() {
        Object object = (r)this.getMViewBinding();
        if (object != null && (object = ((r)object).d) != null) {
            c.g((View)object);
        }
    }

    public static /* synthetic */ Unit i0(VideoFragment videoFragment, int n8, BiddingNativeManager biddingNativeManager) {
        return VideoFragment.initAd$lambda$34(videoFragment, n8, biddingNativeManager);
    }

    private final void initAd() {
        BiddingListManager biddingListManager;
        this.v3ListManager = biddingListManager = new BiddingListManager();
        Object object = (r)this.getMViewBinding();
        object = object != null ? ((r)object).e : null;
        biddingListManager.F((RecyclerView)object);
        biddingListManager = this.v3ListManager;
        if (biddingListManager != null) {
            object = v.a(this);
            biddingListManager.A((n0)object);
        }
        if ((biddingListManager = this.v3ListManager) != null) {
            object = "VideoForYouListScene";
            biddingListManager.G((String)object);
        }
        if ((biddingListManager = this.v3ListManager) != null) {
            object = new c6(this);
            biddingListManager.z((Function2)object);
        }
    }

    private static final Unit initAd$lambda$34(VideoFragment videoFragment, int n8, BiddingNativeManager biddingNativeManager) {
        Object object = videoFragment;
        int n9 = n8;
        Object object2 = biddingNativeManager;
        Object object3 = "current";
        Intrinsics.h(biddingNativeManager, (String)object3);
        if (biddingNativeManager != null) {
            int n10;
            int n11 = 1;
            int n12 = -1;
            object3 = new PostSubjectItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, false, null, false, null, false, false, false, false, null, n12, n11, null);
            ((PostSubjectItem)object3).setNonAdDelegate(biddingNativeManager);
            object2 = videoFragment.mAdapter;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                n10 = object2.size();
            } else {
                n10 = 0;
                object2 = null;
            }
            if (n9 <= n10) {
                object = ((VideoFragment)object).mAdapter;
                if (object != null) {
                    ((BaseQuickAdapter)object).n(n9, object3);
                }
            } else {
                object = ((VideoFragment)object).mAdapter;
                if (object != null) {
                    ((BaseQuickAdapter)object).n(n10, object3);
                }
            }
        }
        return Unit.a;
    }

    private final void initAdapter() {
        e e9;
        Object object = new ArrayList();
        boolean bl = this.videoLoadMore;
        String string2 = this.mPostId;
        String string3 = this.mItemType;
        boolean bl2 = this.attachToMain;
        String string4 = this.commentId;
        Object object2 = this.pageFrom;
        if (object2 == null) {
            object2 = "";
        }
        String string5 = object2;
        boolean bl3 = this.isFromDownloaded;
        object2 = e9;
        e9 = new e((List)object, this, bl, string2, string3, bl2, string4, string5, bl3);
        object2 = e9.h0();
        int n8 = this.videoLoadMore;
        ((f)object2).z(n8 != 0);
        boolean bl4 = this.videoLoadMore;
        if (bl4) {
            object2 = e9.h0();
            object = new ImmVideoLoadMoreView();
            ((f)object2).C((q6.a)object);
            object2 = e9.h0();
            n8 = 1;
            ((f)object2).z(n8 != 0);
            e9.h0().y(n8 != 0);
            object2 = e9.h0();
            n8 = 2;
            ((f)object2).E(n8);
            object2 = e9.h0();
            object = new b6(this);
            ((f)object2).D((p6.f)object);
        }
        this.mAdapter = e9;
    }

    private static final void initAdapter$lambda$7$lambda$6(VideoFragment videoFragment) {
        Object object;
        Object object2 = m.a;
        boolean bl = ((m)object2).e();
        boolean bl2 = videoFragment.prioritizeDownloaded;
        if (bl2 && (object = videoFragment.downloadedShortsList) != null && !(bl2 = object.isEmpty())) {
            bl2 = true;
        } else {
            bl2 = false;
            object = null;
        }
        long l8 = 500L;
        if (!bl && !bl2) {
            object2 = (r)videoFragment.getMViewBinding();
            if (object2 != null && (object2 = ((r)object2).e) != null) {
                object = new g6(videoFragment);
                ((View)object2).postDelayed((Runnable)object, l8);
            }
        } else {
            bl = videoFragment.isFirstLoadMore;
            if (bl) {
                videoFragment.isFirstLoadMore = false;
                videoFragment.loadMore();
            } else {
                object2 = (r)videoFragment.getMViewBinding();
                if (object2 != null && (object2 = ((r)object2).e) != null) {
                    object = new f6(videoFragment);
                    ((View)object2).postDelayed((Runnable)object, l8);
                }
            }
        }
    }

    private static final void initAdapter$lambda$7$lambda$6$lambda$4(VideoFragment videoFragment) {
        videoFragment.loadMore();
    }

    private static final void initAdapter$lambda$7$lambda$6$lambda$5(VideoFragment object) {
        ((VideoFragment)object).isLoadingData = false;
        object = ((VideoFragment)object).mAdapter;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).v();
        }
    }

    private final void initAudioListener() {
        IAudioApi iAudioApi = this.getMAudioApi();
        if (iAudioApi != null) {
            iAudioApi.pause();
        }
    }

    private final void initBack() {
        int n8;
        int n9;
        Object object = (r)this.getMViewBinding();
        if (object != null && (object = ((r)object).f) != null) {
            object = ((View)object).getLayoutParams();
        } else {
            n9 = 0;
            object = null;
        }
        Object object2 = "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams";
        Intrinsics.f(object, (String)object2);
        object = (FrameLayout.LayoutParams)object;
        ((FrameLayout.LayoutParams)object).topMargin = n8 = com.blankj.utilcode.util.d.c();
        object = (r)this.getMViewBinding();
        if (object != null && (object = ((r)object).c) != null) {
            object2 = new x5(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((n9 = this.isFromDownloaded) != 0 && (object = (r)this.getMViewBinding()) != null && (object = ((r)object).c) != null) {
            c.g((View)object);
        }
        if ((n9 = (object = this.mPostId).length()) == 0) {
            object = (r)this.getMViewBinding();
            if (object != null && (object = ((r)object).b) != null) {
                c.g((View)object);
            }
        } else {
            object = (r)this.getMViewBinding();
            if (object != null && (object = ((r)object).g) != null) {
                c.g((View)object);
            }
            if ((object = (r)this.getMViewBinding()) != null && (object = ((r)object).b) != null) {
                object2 = new y5(this);
                ((View)object).setOnClickListener((View.OnClickListener)object2);
            }
            object = new VideoFragment$b(this);
            object2 = this.requireActivity().getOnBackPressedDispatcher();
            ((OnBackPressedDispatcher)object2).i(this, (androidx.activity.u)object);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final void initBack$lambda$14(VideoFragment videoFragment, View object) {
        Object object2;
        Object object3 = com.transsion.baseui.util.c.a;
        int n8 = ((View)object).getId();
        long l8 = 500L;
        if ((n8 = (int)(((com.transsion.baseui.util.c)object3).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = videoFragment.mPagerLayoutManager;
        object3 = null;
        if (object != null && (object = ((PagerLayoutManager)object).T()) != null) {
            object2 = videoFragment.mPagerLayoutManager;
            if (object2 != null) {
                n8 = ((RecyclerView$m)object2).getPosition((View)object);
                object = n8;
            } else {
                n8 = 0;
                object = null;
            }
            if (object != null) {
                n8 = ((Number)object).intValue();
                object2 = videoFragment.mAdapter;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                    object3 = object = CollectionsKt.l0((List)object2, n8);
                    object3 = (PostSubjectItem)object;
                }
            }
        }
        if (object3 == null) return;
        String string2 = ((PostSubjectItem)object3).getPostId();
        if (string2 == null) {
            return;
        }
        object = ((PostSubjectItem)object3).getUser();
        if (object == null || (object = ((User)object).getUserId()) == null) {
            object = "";
        }
        Object object4 = object;
        object = a.a;
        Object object5 = videoFragment.pageFrom;
        ((a)object).l((PostSubjectItem)object3, PAGE_NAME, (String)object5);
        object2 = NegativeFeedbackHelper.a;
        object5 = videoFragment.requireContext();
        Intrinsics.g(object5, "requireContext(...)");
        object = videoFragment.getViewLifecycleOwner();
        object3 = "getViewLifecycleOwner(...)";
        Intrinsics.g(object, (String)object3);
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a((u)object);
        h6 h62 = new h6(videoFragment, string2);
        String string3 = PAGE_NAME;
        ((NegativeFeedbackHelper)object2).k(string2, (String)object4, (Context)object5, lifecycleCoroutineScope, string3, h62);
    }

    private static final Unit initBack$lambda$14$lambda$13(VideoFragment videoFragment, String string2) {
        videoFragment.removeVideoByPostId(string2);
        return Unit.a;
    }

    private static final void initBack$lambda$15(VideoFragment videoFragment, View view) {
        boolean bl = videoFragment.needBackToRoom;
        if (bl) {
            h h9 = h.a;
            int n8 = 15;
            h.i(h9, null, null, null, false, n8, null);
        }
        videoFragment.requireActivity().finish();
    }

    private final void initNonAd() {
    }

    private final void initPlayer() {
        VideoFragment videoFragment = this;
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        Object object2 = new g$a((Context)object);
        int n8 = 126975;
        long l8 = 0L;
        boolean bl = true;
        object = new d(null, false, 0, 0, 0, 0, 0, 0, l8, 0, 0, false, bl, false, false, false, null, n8, null);
        this.mOrPlayer = object2 = ((g$a)object2).b((d)object).a();
        object = this.requireActivity();
        Intrinsics.g(object, "requireActivity(...)");
        RenderType renderType = RenderType.TEXTURE_VIEW;
        this.mOrPlayerView = object2 = new ORPlayerView((Context)object, renderType);
        object = this.mOrPlayer;
        if (object != null) {
            object2 = ((ORPlayerView)object2).getTextureView();
            object.setTextureView((TextureView)object2);
        }
        if ((object2 = videoFragment.mOrPlayer) != null) {
            boolean bl2 = true;
            object2.setLooping(bl2);
        }
    }

    private final void initViewModel() {
        LiveData liveData = this.getMVideoViewModel().v();
        Function1 function1 = new i6(this);
        VideoFragment$f videoFragment$f = new VideoFragment$f(function1);
        liveData.j(this, videoFragment$f);
        liveData = this.getMVideoViewModel().t();
        function1 = new j6(this);
        videoFragment$f = new VideoFragment$f(function1);
        liveData.j(this, videoFragment$f);
        boolean bl = this.attachToMain;
        if (bl) {
            liveData = ImmVideoHelper.h.a().i();
            function1 = new k6(this);
            videoFragment$f = new VideoFragment$f(function1);
            liveData.j(this, videoFragment$f);
        }
    }

    private static final Unit initViewModel$lambda$10(VideoFragment videoFragment, List list2) {
        boolean bl;
        Object object = list2;
        object = list2;
        if (object != null && !(bl = object.isEmpty())) {
            a$a a$a = lg.a.a;
            bl = false;
            object = ((PostSubjectItem)list2.get(0)).getTitle();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("get cache ");
            charSequence.append((String)object);
            String string2 = charSequence.toString();
            int n8 = 4;
            charSequence = PAGE_NAME;
            a$a.f(a$a, (String)charSequence, string2, false, n8, null);
            list2 = CollectionsKt.U0(list2);
            a$a = null;
            object = new PostSubjectBean(list2, null, null, null);
            videoFragment.updateData((PostSubjectBean)object);
        } else {
            videoFragment.showProgress();
            videoFragment.loadData();
        }
        return Unit.a;
    }

    private static final Unit initViewModel$lambda$8(VideoFragment object, PostSubjectBean object2) {
        ((VideoFragment)object).isLoadingData = false;
        int n8 = 1;
        if (object2 == null) {
            int n9;
            object2 = ((VideoFragment)object).mAdapter;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (n9 = object2.size()) == 0) {
                object2 = m.a;
                n9 = ((m)object2).e() ? 1 : 0;
                if (n9 != 0) {
                    ((VideoFragment)object).showEmpty();
                } else {
                    ((VideoFragment)object).showNotNetError();
                }
            } else {
                object2 = ((VideoFragment)object).mAdapter;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null && (n9 = (int)(((f)object2).r() ? 1 : 0)) == n8 && (object = ((VideoFragment)object).mAdapter) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    ((f)object).v();
                }
            }
        } else {
            hj.b b9 = ((BaseFragment)object).getLogViewConfig();
            if (b9 != null) {
                b9.k(n8 != 0);
            }
            ((VideoFragment)object).updateData((PostSubjectBean)object2);
        }
        return Unit.a;
    }

    private static final Unit initViewModel$lambda$9(VideoFragment object, String object2) {
        String string2 = "0";
        boolean bl = TextUtils.equals(string2, (CharSequence)object2);
        if (bl) {
            object2 = ty.b.a.a();
            string2 = ((VideoFragment)object).mPostId;
            ((ty.b)object2).e(string2);
            object = ((Fragment)object).getActivity();
            if (object != null) {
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

    public static /* synthetic */ Unit j0() {
        return VideoFragment.getNotNetErrorView$lambda$28$lambda$27();
    }

    public static /* synthetic */ Unit k0(VideoFragment videoFragment, String string2) {
        return VideoFragment.initBack$lambda$14$lambda$13(videoFragment, string2);
    }

    public static /* synthetic */ IAudioApi l0() {
        return VideoFragment.mAudioApi_delegate$lambda$0();
    }

    private final void loadData() {
        this.doLoadData();
    }

    private final void loadMore() {
        this.loadData();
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

    public static /* synthetic */ void m0(VideoFragment videoFragment) {
        VideoFragment.initAdapter$lambda$7$lambda$6$lambda$4(videoFragment);
    }

    private static final IAudioApi mAudioApi_delegate$lambda$0() {
        Object[] objectArray = new Object[]{};
        return (IAudioApi)TheRouter.d(IAudioApi.class, objectArray);
    }

    public static /* synthetic */ void n0(VideoFragment videoFragment, int n8) {
        VideoFragment.scrollToPosition$lambda$31(videoFragment, n8);
    }

    public static /* synthetic */ void o0(VideoFragment videoFragment, Integer n8) {
        VideoFragment.observeRemoveVideo$lambda$18$lambda$17(videoFragment, n8);
    }

    private final void observeRemoveVideo() {
        b0 b02 = this.getMVideoViewModel().C();
        e6 e62 = new e6(this);
        VideoFragment$f videoFragment$f = new VideoFragment$f(e62);
        b02.j(this, videoFragment$f);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit observeRemoveVideo$lambda$18(VideoFragment videoFragment, Integer n8) {
        try {
            int n9 = n8;
            if (n9 < 0) return Unit.a;
            Object object = videoFragment.mPagerChangeControl;
            if (object != null) {
                ((VideoPagerChangeControl)object).n();
            }
            if ((object = videoFragment.mAdapter) != null) {
                Intrinsics.e(n8);
                int n10 = n8;
                ((BaseQuickAdapter)object).G0(n10);
            }
            object = videoFragment.getMViewBinding();
            if ((object = (r)object) == null) return Unit.a;
            object = ((r)object).e;
            if (object == null) return Unit.a;
            d6 d62 = new d6(videoFragment, n8);
            ((View)object).post(d62);
            return Unit.a;
        }
        catch (Throwable throwable) {
            return Unit.a;
        }
    }

    private static final void observeRemoveVideo$lambda$18$lambda$17(VideoFragment object, Integer n8) {
        boolean bl;
        Object object2 = (r)((BaseFragment)object).getMViewBinding();
        View view = null;
        if (object2 != null && (object2 = ((r)object2).e) != null) {
            int n9;
            Object object3 = ((VideoFragment)object).mAdapter;
            if (object3 != null) {
                n9 = ((BaseQuickAdapter)object3).a0();
                Intrinsics.e(n8);
                int n10 = n8;
                object3 = n9 += n10;
            } else {
                object3 = n8;
            }
            Intrinsics.e(object3);
            n9 = ((Number)object3).intValue();
            object2 = ((RecyclerView)object2).findViewHolderForAdapterPosition(n9);
        } else {
            bl = false;
            object2 = null;
        }
        object = ((VideoFragment)object).mPagerChangeControl;
        if (object != null) {
            Intrinsics.e(n8);
            int n11 = n8;
            if (object2 != null) {
                view = ((RecyclerView$b0)object2).itemView;
            }
            bl = true;
            ((VideoPagerChangeControl)object).f(n11, bl, view);
        }
    }

    public static /* synthetic */ Unit p0(VideoFragment videoFragment, String string2) {
        return VideoFragment.initViewModel$lambda$9(videoFragment, string2);
    }

    public static /* synthetic */ void q0(VideoFragment videoFragment) {
        VideoFragment.initAdapter$lambda$7$lambda$6$lambda$5(videoFragment);
    }

    private final void removeVideoByPostId(String string2) {
        Object object = this.mAdapter;
        int n8 = -1;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            boolean bl;
            object = object.iterator();
            int n9 = 0;
            while (bl = object.hasNext()) {
                String string3 = ((PostSubjectItem)object.next()).getPostId();
                bl = Intrinsics.c(string3, string2);
                if (bl) {
                    n8 = n9;
                    break;
                }
                ++n9;
            }
        }
        if (n8 >= 0) {
            object = this.getMVideoViewModel().C();
            Integer n10 = n8;
            ((b0)object).q(n10);
            object = NegativeFeedbackHelper.a;
            ((NegativeFeedbackHelper)object).i(string2);
        }
    }

    private final void scrollToPosition(int n8) {
        int n9;
        Object object = this.mAdapter;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            n9 = object.size();
        } else {
            n9 = 0;
            object = null;
        }
        if (n9 <= n8) {
            return;
        }
        object = (r)this.getMViewBinding();
        if (object != null && (object = ((r)object).e) != null) {
            ((RecyclerView)object).scrollToPosition(n8);
        }
        if ((object = (r)this.getMViewBinding()) != null && (object = ((r)object).e) != null) {
            v5 v52 = new v5(this, n8);
            ((View)object).post(v52);
        }
    }

    private static final void scrollToPosition$lambda$31(VideoFragment object, int n8) {
        Object object2 = ((VideoFragment)object).mPagerLayoutManager;
        if (object2 != null) {
            Object object3 = ((PagerLayoutManager)object2).T();
            boolean bl = true;
            if (object3 == null) {
                int n9 = ((RecyclerView$m)object2).getChildCount();
                Object var7_7 = null;
                for (int i8 = 0; i8 < n9; ++i8) {
                    int n10;
                    View view = ((RecyclerView$m)object2).getChildAt(i8);
                    if (view == null || (n10 = ((RecyclerView$m)object2).getPosition(view)) != n8) continue;
                    a$a a$a = lg.a.a;
                    object2 = new StringBuilder();
                    object3 = "initView\uff0c scrollToPosition \uff1a";
                    ((StringBuilder)object2).append((String)object3);
                    ((StringBuilder)object2).append(n8);
                    object2 = ((StringBuilder)object2).toString();
                    String[] stringArray = new String[]{object2};
                    int n11 = 4;
                    String string2 = "ImmVideoPlayer";
                    a$a.r(a$a, string2, stringArray, false, n11, null);
                    object = ((VideoFragment)object).mPagerChangeControl;
                    if (object != null) {
                        ((VideoPagerChangeControl)object).f(n8, bl, view);
                    }
                    return;
                }
            } else {
                a$a a$a = lg.a.a;
                object2 = new StringBuilder();
                String string3 = "initView2\uff0c scrollToPosition \uff1a";
                ((StringBuilder)object2).append(string3);
                ((StringBuilder)object2).append(n8);
                object2 = ((StringBuilder)object2).toString();
                String[] stringArray = new String[]{object2};
                int n12 = 4;
                String string4 = "ImmVideoPlayer";
                Object var13_17 = null;
                a$a.r(a$a, string4, stringArray, false, n12, null);
                object = ((VideoFragment)object).mPagerChangeControl;
                if (object != null) {
                    ((VideoPagerChangeControl)object).f(n8, bl, (View)object3);
                }
            }
        }
    }

    private final void setPTParams(PostSubjectItem object) {
        Object object2;
        Object object3;
        boolean bl;
        Object object4 = this.getLogViewConfig();
        if (object4 != null) {
            bl = true;
            ((hj.b)object4).k(bl);
        }
        if ((object4 = this.getLogViewConfig()) != null) {
            object3 = ((PostSubjectItem)object).getRec_ops();
            ((hj.b)object4).n((String)object3);
        }
        if ((object4 = this.getLogViewConfig()) != null && (object4 = ((hj.b)object4).g()) != null) {
            object3 = ((PostSubjectItem)object).getMedia();
            if (object3 == null || (object3 = ((Media)object3).getMediaType()) == null) {
                object3 = "";
            }
            object2 = "post_media_type";
            object4.put(object2, object3);
        }
        object4 = this.getLogViewConfig();
        bl = false;
        object3 = null;
        if (object4 != null && (object4 = ((hj.b)object4).g()) != null) {
            object2 = ((PostSubjectItem)object).getSubject();
            object2 = object2 != null ? ((Subject)object2).getSubjectId() : null;
            String string2 = "subject_id";
            object4.put(string2, object2);
        }
        if ((object4 = this.getLogViewConfig()) != null && (object4 = ((hj.b)object4).g()) != null) {
            if ((object = ((PostSubjectItem)object).getSubject()) != null) {
                object3 = ((Subject)object).getHasResource();
            }
            object = String.valueOf(object3);
            object3 = "has_resource";
            object4.put(object3, object);
        }
    }

    private final void showEmpty() {
        this.hideProgress();
        Object object = this.mAdapter;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            object = (Collection)object;
            boolean bl = object.isEmpty();
            boolean bl2 = true;
            if ((bl ^= bl2) == bl2) {
                return;
            }
        }
        object = this.requireContext();
        Object object2 = "requireContext(...)";
        Intrinsics.g(object, (String)object2);
        object = this.getEmptyView((Context)object);
        if (object != null && (object2 = this.mAdapter) != null) {
            ((BaseQuickAdapter)object2).Y0((View)object);
        }
    }

    private final void showNotNetError() {
        this.hideProgress();
        Object object = this.mAdapter;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            object = (Collection)object;
            boolean bl = object.isEmpty();
            boolean bl2 = true;
            if ((bl ^= bl2) == bl2) {
                return;
            }
        }
        if ((object = (r)this.getMViewBinding()) != null && (object = ((r)object).g) != null) {
            c.g((View)object);
        }
        object = this.requireContext();
        Object object2 = "requireContext(...)";
        Intrinsics.g(object, (String)object2);
        object = this.getNotNetErrorView((Context)object);
        if (object != null && (object2 = this.mAdapter) != null) {
            ((BaseQuickAdapter)object2).Y0((View)object);
        }
    }

    private final void showProgress() {
        Object object = (r)this.getMViewBinding();
        if (object != null && (object = ((r)object).d) != null) {
            c.k((View)object);
        }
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

    private final void updateData(PostSubjectBean object) {
        int n8;
        int n9;
        Object object2;
        int n10;
        Object object3;
        block20: {
            Object object4;
            block24: {
                block21: {
                    boolean bl;
                    Object object5;
                    boolean bl2;
                    this.hideProgress();
                    object3 = ((PostSubjectBean)object).getPager();
                    if (object3 == null || (object3 = ((Pager)object3).getNextPage()) == null) {
                        object3 = "1";
                    }
                    this.mNextPage = object3;
                    object3 = ((PostSubjectBean)object).getItems();
                    n10 = 1;
                    if (object3 == null) break block20;
                    object2 = object3.iterator();
                    while (bl2 = object2.hasNext()) {
                        object4 = (PostSubjectItem)object2.next();
                        object5 = ((PostSubjectItem)object4).getMedia();
                        if (object5 != null) {
                            object5 = ((Media)object5).getVideo();
                        } else {
                            bl = false;
                            object5 = null;
                        }
                        if (object5 != null) {
                            if ((object4 = ((PostSubjectItem)object4).getMedia()) != null) {
                                object4 = ((Media)object4).getVideo();
                            } else {
                                bl2 = false;
                                object4 = null;
                            }
                            Intrinsics.e(object4);
                            bl2 = object4.isEmpty();
                            if (!bl2) continue;
                        }
                        object2.remove();
                    }
                    object2 = this.mAdapter;
                    object2 = object2 != null ? ((BaseQuickAdapter)object2).getData() : null;
                    object4 = new ArrayList();
                    if (object2 == null) break block21;
                    object5 = object2;
                    object5 = (Collection)object2;
                    bl = object5.isEmpty() ^ n10;
                    if (bl != n10) break block21;
                    object5 = (PostSubjectItem)CollectionsKt.k0((List)object2);
                    if (object5 != null) {
                        this.setPTParams((PostSubjectItem)object5);
                    }
                    object3 = object3.iterator();
                    while (bl = object3.hasNext()) {
                        block22: {
                            Object object6;
                            Object object7;
                            block23: {
                                object5 = (PostSubjectItem)object3.next();
                                int n11 = object2.contains(object5);
                                if (n11 == 0) break block22;
                                object7 = ((PostSubjectItem)object5).getSubject();
                                if (object7 == null) break block23;
                                object7 = ((Subject)object7).getSubjectType();
                                object6 = SubjectType.SHORT_TV;
                                int n12 = ((SubjectType)((Object)object6)).getValue();
                                if (object7 != null && (n11 = ((Integer)object7).intValue()) == n12) break block22;
                            }
                            a$a a$a = lg.a.a;
                            object7 = ((PostSubjectItem)object5).getTitle();
                            object5 = ((PostSubjectItem)object5).getPostId();
                            object6 = new StringBuilder();
                            ((StringBuilder)object6).append("find same item title...");
                            ((StringBuilder)object6).append((String)object7);
                            object7 = " id  ";
                            ((StringBuilder)object6).append((String)object7);
                            ((StringBuilder)object6).append((String)object5);
                            String string2 = ((StringBuilder)object6).toString();
                            int n13 = 4;
                            String string3 = "ImmVideoList";
                            a$a.f(a$a, string3, string2, false, n13, null);
                            continue;
                        }
                        object4.add(object5);
                    }
                    break block24;
                }
                object3 = (Collection)object3;
                object4.addAll(object3);
            }
            if ((object3 = this.mAdapter) != null) {
                ((BaseQuickAdapter)object3).q((Collection)object4);
            }
            if ((object3 = this.mPagerChangeControl) != null) {
                ((VideoPagerChangeControl)object3).k();
            }
            if (n9 = this.attachToMain) {
                object3 = ImmVideoHelper.h.a();
                object2 = this.mAdapter;
                object2 = object2 != null ? ((BaseQuickAdapter)object2).getData() : null;
                ((ImmVideoHelper)object3).r((List)object2);
            }
        }
        if ((object3 = this.mAdapter) != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null && (n9 = ((f)object3).r()) == n10 && (object3 = this.mAdapter) != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null) {
            ((f)object3).s();
        }
        object = ((PostSubjectBean)object).getPager();
        n9 = 0;
        object3 = null;
        if (object != null) {
            object = ((Pager)object).getHasMore();
            object2 = Boolean.FALSE;
            n8 = Intrinsics.c(object, object2);
        } else {
            n8 = 0;
            object = null;
        }
        if (n8 != 0 && (object = this.mAdapter) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            f.u((f)object, false, n10, null);
        }
        if ((n8 = this.savedCurrentIndex) >= 0) {
            this.scrollToPosition(n8);
            this.savedCurrentIndex = n8 = -1;
        }
    }

    public final List getList() {
        return this.list;
    }

    public final long getResumeTimeStamp() {
        return this.resumeTimeStamp;
    }

    public final String getTran_ops() {
        return this.tran_ops;
    }

    public r getViewBinding(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = r.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initData(View collection, Bundle object) {
        int n8;
        block15: {
            block14: {
                object = "view";
                Intrinsics.h(collection, (String)object);
                collection = new Collection<ArrayList>(this);
                this.setNetListener((n)((Object)collection));
                this.initViewModel();
                collection = this.getMVideoViewModel().B();
                if (collection == null) break block14;
                object = ((PostSubjectBean)((Object)collection)).getPager();
                if (object == null || (object = ((Pager)object).getNextPage()) == null) {
                    object = "1";
                }
                this.mNextPage = object;
                if ((collection = ((PostSubjectBean)((Object)collection)).getItems()) != null) break block15;
            }
            collection = ImmVideoHelper.h.a().g();
        }
        if ((n8 = collection.isEmpty()) != 0) {
            boolean bl = this.attachToMain;
            if (bl) {
                collection = ImmVideoHelper.h.a();
                ((ImmVideoHelper)((Object)collection)).p();
            } else {
                this.showProgress();
                this.loadData();
            }
        } else {
            n8 = this.isFromDownloaded;
            if (n8 != 0 && (object = this.downloadedShortsList) != null && (n8 = object.isEmpty()) == 0) {
                collection = new Collection<ArrayList>();
                ArrayList arrayList = this.downloadedShortsList;
                Intrinsics.e(arrayList);
                int n9 = arrayList.size();
                for (n8 = this.startDownloadedIndex; n8 < n9; ++n8) {
                    ArrayList arrayList2 = this.downloadedShortsList;
                    Intrinsics.e(arrayList2);
                    arrayList2 = arrayList2.get(n8);
                    String string2 = "get(...)";
                    Intrinsics.g(arrayList2, string2);
                    collection.add(arrayList2);
                }
                object = this.mAdapter;
                if (object != null) {
                    ((BaseQuickAdapter)object).n1(collection);
                }
                boolean bl = false;
                collection = null;
                this.prioritizeDownloaded = false;
            } else {
                object = (PostSubjectItem)CollectionsKt.k0((List)collection);
                if (object != null) {
                    this.setPTParams((PostSubjectItem)object);
                }
                if ((object = this.mAdapter) != null) {
                    collection = collection;
                    ((BaseQuickAdapter)object).q(collection);
                }
            }
        }
    }

    public void initView(View view, Bundle bundle) {
        VideoFragment$d videoFragment$d;
        PagerLayoutManager pagerLayoutManager;
        int n8;
        Object object = "view";
        Intrinsics.h(view, (String)object);
        if (bundle != null) {
            object = CURRENT_INDEX;
            n8 = bundle.getInt((String)object);
        } else {
            n8 = -1;
        }
        this.savedCurrentIndex = n8;
        object = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("initView\uff0c savedCurrentIndex \uff1a");
        charSequence.append(n8);
        Object object2 = charSequence.toString();
        Object object3 = new String[]{object2};
        int n9 = 4;
        charSequence = "ImmVideoPlayer";
        a$a.r((a$a)object, (String)charSequence, object3, false, n9, null);
        this.initAd();
        this.initNonAd();
        this.initAdapter();
        this.initPlayer();
        this.initBack();
        this.initAudioListener();
        this.observeRemoveVideo();
        object2 = this.requireActivity();
        String string2 = "requireActivity(...)";
        Intrinsics.g(object2, string2);
        this.mPagerLayoutManager = pagerLayoutManager = new PagerLayoutManager((Context)object2);
        boolean bl = this.fromComment;
        object3 = this.mAdapter;
        g g9 = this.mOrPlayer;
        ORPlayerView oRPlayerView = this.mOrPlayerView;
        String string3 = this.pageFrom;
        object2 = videoFragment$d;
        object = this;
        videoFragment$d = new VideoFragment$d(this, bl, (e)object3, g9, oRPlayerView, pagerLayoutManager, string3);
        this.mPagerChangeControl = videoFragment$d;
        object2 = this.mPagerLayoutManager;
        if (object2 != null) {
            ((PagerLayoutManager)object2).X(videoFragment$d);
        }
        if ((object2 = (r)this.getMViewBinding()) != null && (object2 = ((r)object2).e) != null) {
            object = this.mPagerLayoutManager;
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
        }
        if ((object2 = (r)this.getMViewBinding()) != null && (object2 = ((r)object2).e) != null) {
            object = this.mAdapter;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
        }
        if ((object2 = (r)this.getMViewBinding()) != null && (object2 = ((r)object2).e) != null) {
            object = new VideoFragment$e(this);
            ((RecyclerView)object2).addOnScrollListener((RecyclerView$r)object);
        }
        object2 = ImmVideoHelper.h.a();
        object = this.requireActivity();
        Intrinsics.g(object, string2);
        ((ImmVideoHelper)object2).k((FragmentActivity)object);
        object2 = this.getLogViewConfig();
        if (object2 != null && (object2 = ((hj.b)object2).g()) != null) {
            object = "page_from";
            charSequence = this.pageFrom;
            object2 = (String)((Object)((HashMap)object2).put(object, charSequence));
        }
    }

    public void lazyLoadData() {
    }

    public void logPause() {
        super.logPause();
        long l8 = this.resumeTimeStamp;
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 != false) {
            l8 = SystemClock.elapsedRealtime();
            l9 = this.resumeTimeStamp;
            com.transsion.baselib.report.e e9 = com.transsion.baselib.report.e.a;
            Long l11 = l8 -= l9;
            Context context = this.getContext();
            String string2 = PAGE_NAME;
            e9.n(string2, l11, context);
        }
    }

    public void logResume() {
        long l8;
        super.logResume();
        this.resumeTimeStamp = l8 = SystemClock.elapsedRealtime();
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b(PAGE_NAME, false, 2, null);
        return b9;
    }

    public void onCreate(Bundle object) {
        String string2;
        String string3;
        boolean bl;
        Object object2;
        int n8;
        Object object3;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        Object[] objectArray = "";
        if (object == null || (object = ((BaseBundle)object).getString((String)(object3 = "id"))) == null) {
            object = objectArray;
        }
        this.mPostId = object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object3 = "comment_id"))) == null) {
            object = objectArray;
        }
        this.commentId = object;
        object = this.getArguments();
        if (object != null && (object = ((BaseBundle)object).getString((String)(object3 = "item_type"))) != null) {
            objectArray = object;
        }
        this.mItemType = objectArray;
        object = this.getArguments();
        objectArray = null;
        if (object != null) {
            object3 = "tab_id";
            n8 = ((BaseBundle)object).getInt((String)object3);
        } else {
            n8 = 0;
            object = null;
        }
        this.mTabId = n8;
        object = this.getArguments();
        boolean n9 = true;
        if (object != null) {
            object2 = "video_load_more";
            bl = ((BaseBundle)object).getBoolean((String)object2, n9);
        }
        this.videoLoadMore = bl;
        object = this.getArguments();
        if (object != null) {
            object3 = "from_comment";
            n8 = ((BaseBundle)object).getBoolean((String)object3) ? 1 : 0;
        } else {
            n8 = 0;
            object = null;
        }
        this.fromComment = n8;
        object = this.getArguments();
        boolean bl2 = false;
        object3 = null;
        if (object != null) {
            object2 = "rec_ops";
            object = ((BaseBundle)object).getString((String)object2);
        } else {
            n8 = 0;
            object = null;
        }
        this.tran_ops = object;
        object = this.getArguments();
        object2 = "attach_to_main";
        if (object != null) {
            n8 = ((BaseBundle)object).getBoolean((String)object2) ? 1 : 0;
        } else {
            n8 = 0;
            object = null;
        }
        this.attachToMain = n8;
        object = this.getArguments();
        if (object != null) {
            string3 = "page_from";
            object = ((BaseBundle)object).getString(string3);
        } else {
            n8 = 0;
            object = null;
        }
        this.pageFrom = object;
        object = this.getArguments();
        if (object != null) {
            string3 = "need_back_to_room";
            n8 = ((BaseBundle)object).getBoolean(string3) ? 1 : 0;
        } else {
            n8 = 0;
            object = null;
        }
        this.needBackToRoom = n8;
        object = this.getArguments();
        if (object != null) {
            string3 = "downloaded_shorts_list";
            object = ((Bundle)object).getSerializable(string3);
        } else {
            n8 = 0;
            object = null;
        }
        int n10 = object instanceof ArrayList;
        if (n10 != 0) {
            object = (ArrayList)object;
        } else {
            n8 = 0;
            object = null;
        }
        this.downloadedShortsList = object;
        object = this.getArguments();
        if (object != null) {
            string3 = "prioritize_downloaded";
            n8 = ((BaseBundle)object).getBoolean(string3) ? 1 : 0;
        } else {
            n8 = 0;
            object = null;
        }
        this.prioritizeDownloaded = n8;
        object = this.getArguments();
        if (object != null) {
            string3 = "is_from_downloaded";
            n8 = ((BaseBundle)object).getBoolean(string3) ? 1 : 0;
        } else {
            n8 = 0;
            object = null;
        }
        this.isFromDownloaded = n8;
        n8 = this.prioritizeDownloaded ? 1 : 0;
        if (n8 != 0 && (object = this.downloadedShortsList) != null && (n8 = (int)(object.isEmpty() ? 1 : 0)) == 0) {
            object = this.downloadedShortsList;
            n10 = -1;
            if (object != null) {
                boolean bl3;
                object = object.iterator();
                int n11 = 0;
                string2 = null;
                while (bl3 = object.hasNext()) {
                    String string4;
                    String string5 = ((PostSubjectItem)object.next()).getPostId();
                    bl3 = Intrinsics.c(string5, string4 = this.mPostId);
                    if (bl3) {
                        n10 = n11;
                        break;
                    }
                    ++n11;
                }
            }
            this.currentDownloadedIndex = n10;
            if (n10 < 0) {
                n10 = 0;
                string3 = null;
            }
            this.startDownloadedIndex = n10;
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            string3 = "base_post_id";
            string2 = this.mPostId;
            object = ((HashMap)object).put(string3, string2);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            string3 = "post_id";
            string2 = this.mPostId;
            object = ((HashMap)object).put(string3, string2);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            n10 = this.attachToMain ? 1 : 0;
            string3 = n10 != 0 ? "0" : "1";
            object = ((HashMap)object).put(object2, string3);
        }
        if ((object = this.getMVideoViewModel()) != null) {
            object2 = this.getArguments();
            if (object2 != null) {
                int n12 = ((BaseBundle)object2).getInt("yy_preload_id");
                object3 = n12;
            }
            object2 = this.pageFrom;
            ((PostDetailViewModel)object).F((Integer)object3, (String)object2);
        }
        if ((object = (IMemberApi)TheRouter.d(IMemberApi.class, objectArray = new Object[0])) != null) {
            object.E(this);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        Object object = this.mOrPlayer;
        Class<IMemberApi> clazz = null;
        this.mOrPlayer = null;
        if (object != null) {
            object.release();
        }
        ImmVideoHelper.h.a().f();
        object = this.v3ListManager;
        if (object != null) {
            ((BiddingListManager)object).o();
        }
        object = new Object[]{};
        clazz = IMemberApi.class;
        if ((object = (IMemberApi)TheRouter.d(clazz, (Object[])object)) != null) {
            object.t(this);
        }
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            Object object;
            if (bl) {
                object = this.mOrPlayer;
                if (object != null) {
                    object.pause();
                }
                this.logPause();
            } else {
                object = this.mOrPlayer;
                if (object != null) {
                    object.play();
                }
                this.logResume();
            }
            object = this.mPagerChangeControl;
            if (object != null) {
                ((VideoPagerChangeControl)object).l(bl);
            }
        }
        k.h(null, this, bl, null, 9, null);
    }

    public void onLeftButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
    }

    public void onMemberStateChange() {
        Object object = lg.a.a;
        int n8 = 4;
        String string2 = "co_mem";
        String string3 = "VideoFragment --> onMemberStateChange() --> refresh list";
        a$a.f((a$a)object, string2, string3, false, n8, null);
        object = this.mAdapter;
        if (object != null) {
            string2 = null;
            ((BaseQuickAdapter)object).n1(null);
        }
        this.loadData();
    }

    public void onPause() {
        this.localLogPause();
        super.onPause();
        k.l(null, this, null, 5, null);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void onRequestPermissionsResult(int n8, String[] object, int[] object2) {
        Object object3;
        Intrinsics.h(object, "permissions");
        Object object4 = "grantResults";
        Intrinsics.h(object2, (String)object4);
        super.onRequestPermissionsResult(n8, (String[])object, (int[])object2);
        object = FileHelper.a;
        Object object5 = ((FileHelper)object).l();
        if (n8 != object5) return;
        n8 = ((Object)object2).length;
        object5 = 1;
        if (n8 > object5) {
            n8 = 0;
            object3 = null;
            Object object6 = object2[0];
            if (object6 == false && (object5 = (Object)object2[object5]) == 0) {
                object = PostSaveHelper.a;
                object2 = this.mAdapter;
                if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                    object4 = this.mPagerChangeControl;
                    if (object4 != null) {
                        n8 = ((VideoPagerChangeControl)object4).h();
                    }
                    object3 = (PostSubjectItem)object2.get(n8);
                } else {
                    n8 = 0;
                    object3 = null;
                }
                ((PostSaveHelper)object).c((PostSubjectItem)object3);
                return;
            }
        }
        object3 = this.getActivity();
        Intrinsics.f(object3, "null cannot be cast to non-null type android.app.Activity");
        object = "android.permission.WRITE_EXTERNAL_STORAGE";
        n8 = ActivityCompat.j((Activity)object3, (String)object) ? 1 : 0;
        if (n8 != 0) return;
        this.showSettingDialog();
    }

    public void onResume() {
        super.onResume();
        String string2 = NegativeFeedbackHelper.a.f();
        if (string2 != null) {
            this.removeVideoByPostId(string2);
        }
        boolean bl = this.isVisible();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("visible=");
        stringBuilder.append(bl);
        string2 = stringBuilder.toString();
        k.p(null, this, string2, 1, null);
    }

    public void onRightButtonClick(TRDialog object) {
        Intrinsics.h(object, "dialog");
        object = b.a;
        FragmentActivity fragmentActivity = this.getActivity();
        Intrinsics.f(fragmentActivity, "null cannot be cast to non-null type android.app.Activity");
        ((b)object).a(fragmentActivity, 101);
    }

    public void onSaveInstanceState(Bundle bundle) {
        int n8;
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        VideoPagerChangeControl videoPagerChangeControl = this.mPagerChangeControl;
        if (videoPagerChangeControl != null) {
            n8 = videoPagerChangeControl.h();
        } else {
            n8 = 0;
            videoPagerChangeControl = null;
        }
        bundle.putInt(CURRENT_INDEX, n8);
    }

    public final void setResumeTimeStamp(long l8) {
        this.resumeTimeStamp = l8;
    }

    public final void setTran_ops(String string2) {
        this.tran_ops = string2;
    }
}

