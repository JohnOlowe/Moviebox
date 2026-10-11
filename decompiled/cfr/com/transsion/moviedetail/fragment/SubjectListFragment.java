/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResult;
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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import aq.h;
import cn.g;
import cn.x;
import cn.y;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.view.StateView;
import com.tn.lib.widget.dialog.TRDialog;
import com.tn.lib.widget.dialog.TRDialog$a;
import com.tn.lib.widget.dialog.TRDialogListener;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.scene.a;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.fragment.SubjectListFragment$a;
import com.transsion.moviedetail.fragment.SubjectListFragment$b;
import com.transsion.moviedetail.fragment.SubjectListFragment$c;
import com.transsion.moviedetail.fragment.SubjectListFragment$d;
import com.transsion.moviedetail.fragment.SubjectListFragment$e;
import com.transsion.moviedetail.fragment.SubjectListFragment$insertLast$1;
import com.transsion.moviedetail.fragment.a2;
import com.transsion.moviedetail.fragment.b2;
import com.transsion.moviedetail.fragment.c2;
import com.transsion.moviedetail.fragment.d2;
import com.transsion.moviedetail.fragment.e2;
import com.transsion.moviedetail.fragment.f2;
import com.transsion.moviedetail.fragment.g2;
import com.transsion.moviedetail.fragment.h2;
import com.transsion.moviedetail.fragment.i2;
import com.transsion.moviedetail.fragment.j2;
import com.transsion.moviedetail.fragment.k2;
import com.transsion.moviedetail.fragment.l2;
import com.transsion.moviedetail.fragment.m2;
import com.transsion.moviedetail.fragment.n2;
import com.transsion.moviedetail.fragment.o2;
import com.transsion.moviedetail.fragment.s1;
import com.transsion.moviedetail.fragment.t1;
import com.transsion.moviedetail.fragment.u1;
import com.transsion.moviedetail.fragment.v1;
import com.transsion.moviedetail.fragment.w1;
import com.transsion.moviedetail.fragment.x1;
import com.transsion.moviedetail.fragment.y1;
import com.transsion.moviedetail.fragment.z1;
import com.transsion.moviedetail.view.SubjectCommentsLoadMoreView;
import com.transsion.moviedetail.viewmodel.HotViewModel;
import com.transsion.moviedetailapi.AbsSubjectListViewModel;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Audio;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.LikeBean;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.moviedetailapi.enum.PostListSource;
import com.transsion.moviedetailapi.enum.ProfileSubSource;
import com.transsion.ninegridview.helper.FileHelper;
import com.transsion.ninegridview.helper.b;
import com.transsion.postdetail.util.PostSaveHelper;
import com.transsion.postdetailapi.IPostDetailApi;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IAudioApi$a;
import com.transsion.room.api.IFloatingApi;
import com.transsion.room.api.IRoomApi;
import com.transsion.room.api.RoomsViewType;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.ShareDialogFragment$a;
import com.transsion.user.action.sync.event.CommentEvent;
import com.transsion.usercenterapi.ReportType;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.LikeEvent;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import f.j;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import jg.c;
import jn.d;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a$a;
import nh.m;
import r6.f;
import uh.b$a;

public class SubjectListFragment
extends PageStatusFragment
implements ix.a,
TRDialogListener {
    public static final SubjectListFragment$a Companion;
    public static final String KEY_POST_EXPOSURE_PERCENT = "sa_post_exposure_percent";
    public static final String TAG = "MoveListFragment";
    private String curPageName;
    private boolean firstLoad;
    private boolean isFirst;
    private com.transsion.moviedetail.adapter.j mAdapter;
    private final Lazy mAudioApi$delegate;
    private View mEmptyLayout;
    private sj.b mExposureHelper;
    private final Lazy mExposureList$delegate;
    private final Lazy mFloatApi$delegate;
    private com.transsion.ninegridview.a mGifPlayerManager;
    private AbsSubjectListViewModel mHotViewModel;
    private final Lazy mLoginApi$delegate;
    private PostSubjectBean mPostSubjectBean;
    private PostSubjectItem mPostSubjectItem;
    private final Lazy mRoomApi$delegate;
    private aq.c mRoomView;
    private Subject mSubject;
    private BiddingListManager middleListManager;
    private BiddingNativeManager nativeManager;
    private androidx.activity.result.b postDetailLauncher;

    static {
        SubjectListFragment$a subjectListFragment$a;
        Companion = subjectListFragment$a = new SubjectListFragment$a(null);
    }

    public SubjectListFragment() {
        Object object = new h2();
        this.mLoginApi$delegate = object = LazyKt.b((Function0)object);
        object = new i2();
        this.mAudioApi$delegate = object = LazyKt.b((Function0)object);
        object = new j2();
        this.mFloatApi$delegate = object = LazyKt.b((Function0)object);
        object = new k2();
        this.mRoomApi$delegate = object = LazyKt.b((Function0)object);
        object = new l2();
        this.mExposureList$delegate = object = LazyKt.b((Function0)object);
        this.isFirst = true;
    }

    public static /* synthetic */ void A0(SubjectListFragment subjectListFragment) {
        SubjectListFragment.loadMore$lambda$42(subjectListFragment);
    }

    public static /* synthetic */ Unit B0(SubjectListFragment subjectListFragment, LikeEvent likeEvent) {
        return SubjectListFragment.observeLike$lambda$55(subjectListFragment, likeEvent);
    }

    public static /* synthetic */ void C0(SubjectListFragment subjectListFragment, PostSubjectBean postSubjectBean) {
        SubjectListFragment.initLiveData$lambda$22$lambda$16$lambda$15(subjectListFragment, postSubjectBean);
    }

    public static /* synthetic */ void D0(SubjectListFragment subjectListFragment, View view) {
        SubjectListFragment.getLocalNoNetworkView$lambda$64$lambda$63(subjectListFragment, view);
    }

    public static /* synthetic */ IAudioApi E0() {
        return SubjectListFragment.mAudioApi_delegate$lambda$1();
    }

    public static final /* synthetic */ com.transsion.moviedetail.adapter.j access$getMAdapter$p(SubjectListFragment subjectListFragment) {
        return subjectListFragment.mAdapter;
    }

    public static final /* synthetic */ HashSet access$getMExposureList(SubjectListFragment subjectListFragment) {
        return subjectListFragment.getMExposureList();
    }

    public static final /* synthetic */ AbsSubjectListViewModel access$getMHotViewModel$p(SubjectListFragment subjectListFragment) {
        return subjectListFragment.mHotViewModel;
    }

    public static final /* synthetic */ BiddingListManager access$getMiddleListManager$p(SubjectListFragment subjectListFragment) {
        return subjectListFragment.middleListManager;
    }

    public static final /* synthetic */ BiddingNativeManager access$getNativeManager$p(SubjectListFragment subjectListFragment) {
        return subjectListFragment.nativeManager;
    }

    public static final /* synthetic */ String access$pageName(SubjectListFragment subjectListFragment) {
        return subjectListFragment.pageName();
    }

    public static final /* synthetic */ void access$removePost(SubjectListFragment subjectListFragment, String string2) {
        subjectListFragment.removePost(string2);
    }

    public static final /* synthetic */ void access$setNativeManager$p(SubjectListFragment subjectListFragment, BiddingNativeManager biddingNativeManager) {
        subjectListFragment.nativeManager = biddingNativeManager;
    }

    public static final /* synthetic */ String access$subpageName(SubjectListFragment subjectListFragment) {
        return subjectListFragment.subpageName();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void checkToShowEmptyView() {
        Throwable throwable2;
        Object object;
        block19: {
            Object object2;
            block13: {
                boolean bl;
                Object object3;
                block15: {
                    block16: {
                        block18: {
                            int n8;
                            block17: {
                                Object object4;
                                Object object5;
                                int n9;
                                block14: {
                                    object3 = this.mAdapter;
                                    if (object3 == null) return;
                                    n8 = ((BaseQuickAdapter)object3).getItemCount();
                                    if (n8 != 0) return;
                                    try {
                                        object3 = Result.Companion;
                                        object3 = this.getMViewBinding();
                                        object3 = (g)object3;
                                        bl = false;
                                        object = null;
                                        if (object3 != null && (object3 = ((g)object3).b) != null && (n8 = ((RecyclerView)object3).getItemDecorationCount()) == 0) {
                                            object3 = this.getMViewBinding();
                                            if ((object3 = (g)object3) != null && (object3 = ((g)object3).b) != null) {
                                                n9 = 1098907648;
                                                float f9 = 16.0f;
                                                n9 = a0.a(f9);
                                                object2 = new ig.i(n9, 0);
                                                ((RecyclerView)object3).addItemDecoration((RecyclerView$l)object2);
                                            }
                                        }
                                        object3 = this.getContext();
                                        object2 = null;
                                        if (object3 == null) break block13;
                                        object5 = this.mRoomView;
                                        if (object5 != null) break block14;
                                        object5 = this.getMRoomApi();
                                        if (object5 != null) {
                                            object4 = RoomsViewType.TYPE_SUBJECT_DETAIL;
                                            object3 = object5.c((Context)object3, (RoomsViewType)((Object)object4));
                                        } else {
                                            n8 = 0;
                                            object3 = null;
                                        }
                                        this.mRoomView = object3;
                                    }
                                    catch (Throwable throwable2) {}
                                }
                                if ((n9 = (object3 = this.mHotViewModel) instanceof HotViewModel) == 0) break block15;
                                object5 = "null cannot be cast to non-null type com.transsion.moviedetail.viewmodel.HotViewModel";
                                Intrinsics.f(object3, (String)object5);
                                object3 = (HotViewModel)object3;
                                object3 = ((HotViewModel)object3).d0();
                                object3 = ((LiveData)object3).f();
                                object3 = (RoomBean)object3;
                                if (object3 == null || (object3 = this.getRecommendRoomsBean((RoomBean)object3)) == null) break block15;
                                if ((object3 = ((PostSubjectItem)object3).getRoomList()) == null) break block16;
                                object5 = this.mRoomView;
                                if (object5 != null) {
                                    object4 = this.pageName();
                                    Object object6 = this.mHotViewModel;
                                    if (object6 == null || (object6 = ((AbsSubjectListViewModel)object6).B()) == null || (object6 = ((ProfileSubSource)((Object)object6)).getValue()) == null) {
                                        object6 = ProfileSubSource.COMMENTS;
                                        object6 = ((ProfileSubSource)((Object)object6)).getValue();
                                    }
                                    object5.setReportName((String)object4, (String)object6);
                                }
                                if ((object5 = this.mRoomView) == null) break block17;
                                object5.setList((List)object3);
                                object3 = Unit.a;
                                break block18;
                                break block19;
                            }
                            n8 = 0;
                            object3 = null;
                        }
                        if (object3 != null && (object3 = this.mRoomView) != null && (object3 = object3.getView()) != null) {
                            c.g((View)object3);
                            object2 = Unit.a;
                        }
                    }
                    if (object2 != null && (object3 = this.mRoomView) != null && (object3 = object3.getView()) != null) {
                        c.g((View)object3);
                    }
                }
                if ((object3 = this.mAdapter) != null) {
                    object = this.getEmptyView(false);
                    ((BaseQuickAdapter)object3).Y0((View)object);
                }
                if ((object3 = this.mAdapter) != null) {
                    bl = true;
                    ((BaseQuickAdapter)object3).z1(bl);
                }
                object2 = Unit.a;
            }
            Result.constructor-impl(object2);
            return;
        }
        object = Result.Companion;
        Object object7 = ResultKt.a(throwable2);
        Result.constructor-impl(object7);
    }

    private static final void getLocalNoNetworkView$lambda$64$lambda$63(SubjectListFragment subjectListFragment, View view) {
        subjectListFragment.retryLoadData();
    }

    private final IAudioApi getMAudioApi() {
        return (IAudioApi)this.mAudioApi$delegate.getValue();
    }

    private final HashSet getMExposureList() {
        return (HashSet)this.mExposureList$delegate.getValue();
    }

    private final IFloatingApi getMFloatApi() {
        return (IFloatingApi)this.mFloatApi$delegate.getValue();
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi)this.mLoginApi$delegate.getValue();
    }

    private final IRoomApi getMRoomApi() {
        return (IRoomApi)this.mRoomApi$delegate.getValue();
    }

    private final float getPostExposurePercent() {
        int n8;
        Object object = sm.f.c.a();
        Object object2 = KEY_POST_EXPOSURE_PERCENT;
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

    private final PostSubjectItem getRecommendRoomsBean(RoomBean roomBean) {
        boolean bl;
        int n8 = 0;
        PostSubjectItem postSubjectItem = null;
        List list2 = roomBean != null ? roomBean.getItems() : null;
        Object object = list2;
        object = list2;
        if (object == null || (bl = object.isEmpty())) {
            object = this;
        } else {
            int n9;
            object = this;
            Object object2 = this.mAdapter;
            int n10 = 1;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (object2 = (PostSubjectItem)CollectionsKt.k0((List)object2)) != null && (n9 = (int)(((PostSubjectItem)object2).isRoomList() ? 1 : 0)) == n10) {
                return null;
            }
            n8 = list2.size();
            if (n8 > (n9 = 3)) {
                n8 = 0;
                postSubjectItem = null;
                list2 = list2.subList(0, n9);
            }
            int n11 = 1;
            int n12 = -1;
            postSubjectItem = new PostSubjectItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, false, null, false, null, false, false, false, false, null, n12, n11, null);
            postSubjectItem.setRoomList(n10 != 0);
            postSubjectItem.setRoomList(list2);
        }
        return postSubjectItem;
    }

    private final void initAd() {
        Object object;
        Object object2 = this.mHotViewModel;
        Object object3 = null;
        if ((object2 = object2 != null ? object2.A() : null) != (object = PostListSource.SUBJECT)) {
            return;
        }
        object2 = new BiddingListManager();
        this.middleListManager = object2;
        object = (g)this.getMViewBinding();
        if (object != null) {
            object3 = ((g)object).b;
        }
        ((BiddingListManager)object2).F((RecyclerView)object3);
        object2 = this.middleListManager;
        if (object2 != null) {
            object3 = v.a(this);
            ((BiddingListManager)object2).A((n0)object3);
        }
        if ((object2 = this.middleListManager) != null) {
            object3 = "SubjectDetailRecommendScene";
            ((BiddingListManager)object2).G((String)object3);
        }
        if ((object2 = this.middleListManager) != null) {
            object3 = new u1(this);
            ((BiddingListManager)object2).z((Function2)object3);
        }
    }

    private static final Unit initAd$lambda$60(SubjectListFragment subjectListFragment, int n8, BiddingNativeManager biddingNativeManager) {
        Object object = subjectListFragment;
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
            object2 = subjectListFragment.mAdapter;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                n10 = object2.size();
            } else {
                n10 = 0;
                object2 = null;
            }
            if (n9 <= n10) {
                object = ((SubjectListFragment)object).mAdapter;
                if (object != null) {
                    ((BaseQuickAdapter)object).n(n9, object3);
                }
            } else {
                object = ((SubjectListFragment)object).mAdapter;
                if (object != null) {
                    ((BaseQuickAdapter)object).n(n10, object3);
                }
            }
        }
        return Unit.a;
    }

    private final void initClickListener() {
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
        object = new SubjectListFragment$b(this);
        int n9 = 4;
        object2 = b9;
        b9 = new sj.b(f9, (sj.a)object, false, n9, null);
        int n10 = 2;
        b9.n(n10);
        object2 = (g)this.getMViewBinding();
        if (object2 != null && (object2 = ((g)object2).b) != null) {
            ((RecyclerView)object2).addOnScrollListener(b9);
        }
        this.mExposureHelper = b9;
    }

    private final void initLaunch() {
        Object object = new j();
        y1 y12 = new y1(this);
        this.postDetailLauncher = object = this.registerForActivityResult((f.a)object, y12);
    }

    private static final void initLaunch$lambda$13(SubjectListFragment subjectListFragment, ActivityResult parcelable) {
        Object object = "it";
        Intrinsics.h(parcelable, (String)object);
        int n8 = ((ActivityResult)parcelable).getResultCode();
        int n9 = -1;
        if (n8 == n9) {
            Object object2;
            object = ((ActivityResult)parcelable).getData();
            n9 = 0;
            String string2 = null;
            if (object != null) {
                object2 = "audio";
                object = ((Intent)object).getSerializableExtra((String)object2);
            } else {
                n8 = 0;
                object = null;
            }
            boolean bl = object instanceof AudioBean;
            if (bl) {
                WeakReference<Object> weakReference = lg.a.a;
                int n10 = 4;
                Object object3 = TAG;
                String string3 = "showFloating";
                a$a.f((a$a)((Object)weakReference), (String)object3, string3, false, n10, null);
                bl = false;
                object2 = new Object[]{};
                weakReference = IFloatingApi.class;
                object2 = (IFloatingApi)TheRouter.d((Class)((Object)weakReference), (Object[])object2);
                if (object2 != null) {
                    object3 = subjectListFragment.requireActivity();
                    weakReference = new WeakReference<Object>(object3);
                    object = (AudioBean)object;
                    object2.a(weakReference, (AudioBean)object);
                }
            }
            if ((parcelable = ((ActivityResult)parcelable).getData()) != null) {
                object = "id";
                string2 = ((Intent)parcelable).getStringExtra((String)object);
            }
            subjectListFragment.removePost(string2);
        }
    }

    private final void initListVideoPreload() {
        Object object;
        Object object2 = this.mHotViewModel;
        if (object2 != null && (object2 = object2 != null ? object2.A() : null) == (object = PostListSource.SUBJECT)) {
            object = new z1(this);
            float f9 = 0.75f;
            object2 = new jn.b(f9, (Function1)object);
            object = (g)this.getMViewBinding();
            if (object != null && (object = ((g)object).b) != null) {
                ((RecyclerView)object).addOnScrollListener((RecyclerView$r)object2);
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final PostSubjectItem initListVideoPreload$lambda$61(SubjectListFragment object, int n8) {
        Object object2 = null;
        try {
            object = ((SubjectListFragment)object).mAdapter;
            if (object == null) return object2;
        }
        catch (Throwable throwable) {
            return object2;
        }
        object = ((BaseQuickAdapter)object).getData();
        if (object == null) return object2;
        object = object.get(n8);
        return object = (PostSubjectItem)object;
    }

    private final void initLiveData() {
        Object object = this.mHotViewModel;
        if (object != null) {
            Object object2;
            Object object3;
            Object object4;
            boolean bl = object instanceof HotViewModel;
            if (bl) {
                object4 = object;
                object4 = ((HotViewModel)object).d0();
                object3 = new a2(this);
                object2 = new o2((Function1)object3);
                ((LiveData)object4).j(this, (c0)object2);
            }
            object4 = ((AbsSubjectListViewModel)object).x();
            object3 = new b2(this);
            object2 = new o2((Function1)object3);
            ((LiveData)object4).j(this, (c0)object2);
            object4 = ((AbsSubjectListViewModel)object).r();
            object3 = new c2(this);
            object2 = new o2((Function1)object3);
            ((LiveData)object4).j(this, (c0)object2);
            object4 = ((AbsSubjectListViewModel)object).n();
            object3 = this.getViewLifecycleOwner();
            object2 = new e2(this);
            o2 o22 = new o2((Function1)object2);
            ((LiveData)object4).j((u)object3, o22);
            object = ((AbsSubjectListViewModel)object).p();
            object4 = this.getViewLifecycleOwner();
            object3 = new f2(this);
            object2 = new o2((Function1)object3);
            ((LiveData)object).j((u)object4, (c0)object2);
        }
    }

    private static final Unit initLiveData$lambda$22$lambda$14(SubjectListFragment object, RoomBean object2) {
        boolean bl;
        object2 = ((SubjectListFragment)object).mAdapter;
        if (object2 != null) {
            object2 = ((BaseQuickAdapter)object2).getData();
        } else {
            bl = false;
            object2 = null;
        }
        object2 = (Collection)object2;
        if ((object2 == null || (bl = object2.isEmpty())) && (object = ((SubjectListFragment)object).mHotViewModel) != null) {
            bl = true;
            ((AbsSubjectListViewModel)object).E(bl);
        }
        return Unit.a;
    }

    private static final Unit initLiveData$lambda$22$lambda$16(SubjectListFragment subjectListFragment, PostSubjectBean postSubjectBean) {
        Object object = subjectListFragment.getLogViewConfig();
        boolean bl = true;
        if (object != null) {
            ((hj.b)object).k(bl);
        }
        subjectListFragment.showContentView();
        subjectListFragment.mPostSubjectBean = postSubjectBean;
        object = subjectListFragment.getContext();
        List list2 = postSubjectBean != null ? postSubjectBean.getItems() : null;
        d.d((Context)object, list2);
        boolean bl2 = subjectListFragment.firstLoad;
        if (!bl2) {
            subjectListFragment.firstLoad = bl;
            subjectListFragment.updateSubjectList(postSubjectBean);
        } else {
            object = (g)subjectListFragment.getMViewBinding();
            if (object != null && (object = ((g)object).b) != null) {
                s1 s12 = new s1(subjectListFragment, postSubjectBean);
                long l8 = 300L;
                ((View)object).postDelayed(s12, l8);
            }
        }
        return Unit.a;
    }

    private static final void initLiveData$lambda$22$lambda$16$lambda$15(SubjectListFragment subjectListFragment, PostSubjectBean postSubjectBean) {
        subjectListFragment.updateSubjectList(postSubjectBean);
    }

    private static final Unit initLiveData$lambda$22$lambda$17(SubjectListFragment subjectListFragment, LikeBean likeBean) {
        if (likeBean != null) {
            subjectListFragment.updateLikeStatus(likeBean);
        }
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit initLiveData$lambda$22$lambda$20(SubjectListFragment object, List list2) {
        if (list2 != null) {
            int n8;
            int n9;
            PostSubjectItem postSubjectItem;
            boolean bl;
            Object object2 = ((SubjectListFragment)object).mAdapter;
            if (object2 == null || (object2 = ((BaseQuickAdapter)object2).getData()) == null) {
                object2 = new ArrayList();
            }
            Object object3 = new ArrayList();
            Object object4 = object2;
            object4 = (Collection)object2;
            int n10 = object4.isEmpty();
            if (n10 != 0) {
                object2 = list2;
                object2 = list2;
                object3.addAll(object2);
            } else {
                object4 = list2.iterator();
                while (bl = object4.hasNext()) {
                    postSubjectItem = (PostSubjectItem)object4.next();
                    boolean bl2 = object2.contains(postSubjectItem);
                    if (bl2) continue;
                    object3.add(postSubjectItem);
                }
            }
            object2 = ((SubjectListFragment)object).mAdapter;
            n10 = 1;
            bl = false;
            postSubjectItem = null;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (object2 = (PostSubjectItem)CollectionsKt.k0((List)object2)) != null && (n9 = (int)(((PostSubjectItem)object2).isRoomList() ? 1 : 0)) == n10) {
                n9 = n10;
            } else {
                n9 = 0;
                object2 = null;
            }
            com.transsion.moviedetail.adapter.j j8 = ((SubjectListFragment)object).mAdapter;
            if (j8 != null) {
                j8.o(n9, (Collection)object3);
            }
            if ((object2 = (g)((PageStatusFragment)object).getMViewBinding()) != null && (object2 = ((g)object2).b) != null && (object2 = ((RecyclerView)object2).getLayoutManager()) != null && (n8 = object2 instanceof LinearLayoutManager) != 0) {
                object3 = object2;
                try {
                    object3 = (LinearLayoutManager)object2;
                    n8 = ((LinearLayoutManager)object3).findFirstVisibleItemPosition();
                    if (n8 <= n10) {
                        object2 = (LinearLayoutManager)object2;
                        ((LinearLayoutManager)object2).scrollToPosition(0);
                    }
                }
                catch (Exception exception) {}
            }
            if ((object2 = ((SubjectListFragment)object).mAdapter) != null) {
                n9 = ((BaseQuickAdapter)object2).getItemCount();
            } else {
                n9 = 0;
                object2 = null;
            }
            int n11 = list2.size();
            if (n9 == n11 && (object = ((SubjectListFragment)object).mAdapter) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((f)object).t(false);
            }
        }
        return Unit.a;
    }

    private static final Unit initLiveData$lambda$22$lambda$21(SubjectListFragment subjectListFragment, BaseDto baseDto) {
        subjectListFragment.updateDeletePost(baseDto);
        return Unit.a;
    }

    private final void initPlayer() {
        com.transsion.ninegridview.a a9 = new com.transsion.ninegridview.a();
        Object object = (g)this.getMViewBinding();
        if (object != null && (object = ((g)object).b) != null) {
            com.transsion.moviedetail.adapter.j j8 = this.mAdapter;
            a9.n((RecyclerView)object, j8);
        }
        this.mGifPlayerManager = a9;
    }

    private final void initScrollListener() {
        Object object = (g)this.getMViewBinding();
        if (object != null && (object = ((g)object).b) != null) {
            SubjectListFragment$c subjectListFragment$c = new SubjectListFragment$c(this);
            ((RecyclerView)object).addOnScrollListener(subjectListFragment$c);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void initViewData$lambda$11$lambda$10(SubjectListFragment object, BaseQuickAdapter object2, View object3, int n8) {
        int n9;
        Intrinsics.h(object2, "adapter");
        Intrinsics.h(object3, "view");
        Object object4 = com.transsion.baseui.util.c.a;
        int n92 = ((View)object3).getId();
        long l8 = 500L;
        boolean n10 = ((com.transsion.baseui.util.c)object4).a(n92, l8);
        if (n10) {
            return;
        }
        object2 = ((BaseQuickAdapter)object2).getItem(n8);
        boolean bl = object2 instanceof PostSubjectItem;
        n92 = 0;
        Object object5 = null;
        object2 = bl ? (PostSubjectItem)object2 : null;
        int n11 = ((View)object3).getId();
        if (n11 == (n9 = com.transsion.postdetail.R$id.v_post_share)) {
            super.share((PostSubjectItem)object2);
            object5 = "share";
        } else {
            int n12 = com.transsion.postdetail.R$id.v_post_download;
            if (n11 == n12) {
                super.onDownLoadClick((PostSubjectItem)object2);
                ((SubjectListFragment)object).mPostSubjectItem = object2;
                object5 = "download";
            } else {
                int n13 = com.transsion.postdetail.R$id.v_post_like;
                if (n11 == n13) {
                    if (object2 != null) {
                        object3 = ((PostSubjectItem)object2).getHasLike();
                        object4 = Boolean.TRUE;
                        n11 = Intrinsics.c(object3, object4) ? 1 : 0;
                    } else {
                        n11 = 0;
                        object3 = null;
                    }
                    object3 = n11 != 0 ? "dislike" : "like";
                    if (object2 != null) {
                        object4 = ((PostSubjectItem)object2).getPostId();
                    } else {
                        boolean bl2 = false;
                        object4 = null;
                    }
                    if (object2 != null) {
                        object5 = ((PostSubjectItem)object2).getHasLike();
                    }
                    super.like((String)object4, (Boolean)object5);
                    object5 = object3;
                } else {
                    int n14 = com.transsion.postdetail.R$id.v_post_comment;
                    if (n11 == n14) {
                        n11 = 1;
                        super.openDetail((PostSubjectItem)object2, n11 != 0);
                        object5 = "comment";
                    } else {
                        int n15 = com.transsion.postdetail.R$id.tv_room_tag;
                        String string2 = "id";
                        int n16 = 2;
                        if (n11 == n15) {
                            object3 = TheRouter.c("/room/detail");
                            if (object2 != null && (object4 = ((PostSubjectItem)object2).getGroup()) != null) {
                                object4 = ((Group)object4).getGroupId();
                            } else {
                                boolean bl3 = false;
                                object4 = null;
                            }
                            object3 = ((Navigator)object3).K(string2, (String)object4);
                            object4 = ((Fragment)object).requireContext();
                            Navigator.x((Navigator)object3, (Context)object4, null, n16, null);
                            object5 = "group";
                        } else {
                            int n17;
                            int n18;
                            int n19 = com.transsion.postdetail.R$id.fl_cover;
                            if (n11 != n19 && n11 != (n18 = com.transsion.postdetail.R$id.tv_room_name) && n11 != (n17 = com.transsion.postdetail.R$id.tv_post_date)) {
                                int n20 = R$id.cl_audio;
                                if (n11 == n20) {
                                    super.showAudioFloating((PostSubjectItem)object2);
                                    object5 = "audio_play";
                                } else {
                                    int n21 = com.transsion.postdetail.R$id.cl_subject_content;
                                    if (n11 == n21) {
                                        void var8_23;
                                        object3 = ((SubjectListFragment)object).mAdapter;
                                        if (object3 != null && (object3 = ((com.transsion.moviedetail.adapter.j)object3).S1()) != null && (object3 = ((AbsSubjectListViewModel)object3).A()) != null) {
                                            ((Enum)object3).name();
                                        }
                                        object3 = TheRouter.c("/movie/detail");
                                        if (object2 != null && (object4 = ((PostSubjectItem)object2).getSubject()) != null && (object4 = ((Subject)object4).getSubjectType()) != null) {
                                            int n22 = (Integer)object4;
                                        } else {
                                            object4 = SubjectType.MOVIE;
                                            int n23 = ((SubjectType)((Object)object4)).getValue();
                                        }
                                        String string3 = "subject_type";
                                        object3 = ((Navigator)object3).F(string3, (int)var8_23);
                                        if (object2 != null && (object4 = ((PostSubjectItem)object2).getSubject()) != null) {
                                            object4 = ((Subject)object4).getSubjectId();
                                        } else {
                                            boolean bl4 = false;
                                            object4 = null;
                                        }
                                        object3 = ((Navigator)object3).K(string2, (String)object4);
                                        if (object2 != null && (object4 = ((PostSubjectItem)object2).getSubject()) != null) {
                                            object4 = ((Subject)object4).getOps();
                                        } else {
                                            boolean bl5 = false;
                                            object4 = null;
                                        }
                                        string2 = "ops";
                                        object3 = ((Navigator)object3).K(string2, (String)object4);
                                        object4 = ((Fragment)object).requireContext();
                                        Navigator.x((Navigator)object3, (Context)object4, null, n16, null);
                                        object5 = "subject";
                                    }
                                }
                            } else {
                                object3 = ((SubjectListFragment)object).mHotViewModel;
                                if (object3 != null) {
                                    object3 = ((AbsSubjectListViewModel)object3).B();
                                } else {
                                    n11 = 0;
                                    object3 = null;
                                }
                                object4 = ProfileSubSource.POSTS;
                                if (object3 == object4) {
                                    object3 = TheRouter.c("/post/detail");
                                    String string4 = super.pageName();
                                    object3 = ((Navigator)object3).K("page_from", string4);
                                    object4 = "item_object";
                                    object3 = ((Navigator)object3).J((String)object4, (Serializable)object2);
                                    if (object2 != null) {
                                        object4 = ((PostSubjectItem)object2).getOps();
                                    } else {
                                        boolean bl6 = false;
                                        object4 = null;
                                    }
                                    string4 = "rec_ops";
                                    object3 = ((Navigator)object3).K(string4, (String)object4);
                                    if (object2 != null) {
                                        object4 = ((PostSubjectItem)object2).getPostId();
                                    } else {
                                        boolean bl7 = false;
                                        object4 = null;
                                    }
                                    object3 = ((Navigator)object3).K(string2, (String)object4);
                                    if (object2 != null) {
                                        object4 = ((PostSubjectItem)object2).getItemType();
                                    } else {
                                        boolean bl8 = false;
                                        object4 = null;
                                    }
                                    string2 = "item_type";
                                    object3 = ((Navigator)object3).K(string2, (String)object4);
                                    if (object2 != null && (object4 = ((PostSubjectItem)object2).getMedia()) != null) {
                                        object4 = ((Media)object4).getMediaType();
                                    } else {
                                        boolean bl9 = false;
                                        object4 = null;
                                    }
                                    string2 = "media_type";
                                    object3 = ((Navigator)object3).K(string2, (String)object4);
                                    object4 = ((Fragment)object).requireContext();
                                    Navigator.x((Navigator)object3, (Context)object4, null, n16, null);
                                } else {
                                    object3 = new UserInfo();
                                    if (object2 != null && (object4 = ((PostSubjectItem)object2).getUser()) != null) {
                                        object4 = ((User)object4).getUserId();
                                    } else {
                                        boolean bl10 = false;
                                        object4 = null;
                                    }
                                    ((UserInfo)object3).setUserId((String)object4);
                                    if (object2 != null && (object4 = ((PostSubjectItem)object2).getUser()) != null) {
                                        object4 = ((User)object4).getAvatar();
                                    } else {
                                        boolean bl11 = false;
                                        object4 = null;
                                    }
                                    ((UserInfo)object3).setAvatar((String)object4);
                                    if (object2 != null && (object4 = ((PostSubjectItem)object2).getUser()) != null) {
                                        object4 = ((User)object4).getUsername();
                                    } else {
                                        boolean bl12 = false;
                                        object4 = null;
                                    }
                                    ((UserInfo)object3).setUsername((String)object4);
                                    if (object2 != null && (object4 = ((PostSubjectItem)object2).getUser()) != null) {
                                        object4 = ((User)object4).getNickname();
                                    } else {
                                        boolean bl13 = false;
                                        object4 = null;
                                    }
                                    ((UserInfo)object3).setNickname((String)object4);
                                    object4 = TheRouter.c("/profile/user_profile");
                                    string2 = "userId";
                                    object3 = ((UserInfo)object3).getUserId();
                                    object3 = ((Navigator)object4).K(string2, (String)object3);
                                    object4 = ((Fragment)object).requireContext();
                                    Navigator.x((Navigator)object3, (Context)object4, null, n16, null);
                                    object5 = "user_center";
                                }
                            }
                        }
                    }
                }
            }
        }
        if (object2 != null && (object3 = ((SubjectListFragment)object).mHotViewModel) != null) {
            if (object5 == null) {
                object5 = "";
            }
            object = super.subpageName();
            ((AbsSubjectListViewModel)object3).J((PostSubjectItem)object2, n8, (String)object5, (String)object);
        }
    }

    private static final void initViewData$lambda$11$lambda$7$lambda$6(SubjectListFragment subjectListFragment) {
        subjectListFragment.loadMore();
    }

    private static final void initViewData$lambda$11$lambda$8(SubjectListFragment object, BaseQuickAdapter object2, View object3, int n8) {
        Intrinsics.h(object2, "adapter");
        Intrinsics.h(object3, "view");
        com.transsion.baseui.util.c c9 = com.transsion.baseui.util.c.a;
        int n9 = ((View)object3).getId();
        long l8 = 500L;
        n9 = c9.a(n9, l8) ? 1 : 0;
        if (n9 != 0) {
            return;
        }
        n9 = (object2 = ((BaseQuickAdapter)object2).getItem(n8)) instanceof PostSubjectItem;
        if (n9 != 0) {
            object2 = (PostSubjectItem)object2;
            n9 = 0;
            ((SubjectListFragment)object).openDetail((PostSubjectItem)object2, false);
            object3 = ((SubjectListFragment)object).mHotViewModel;
            if (object3 != null) {
                object = ((SubjectListFragment)object).subpageName();
                ((AbsSubjectListViewModel)object3).I((PostSubjectItem)object2, n8, (String)object);
            }
        }
    }

    private final void insertLast() {
        Object object;
        Object object2 = this.mHotViewModel;
        object2 = object2 != null ? object2.A() : null;
        if (object2 == (object = PostListSource.SUBJECT)) {
            object2 = this.mAdapter;
            if (object2 == null || (object2 = ((BaseQuickAdapter)object2).getData()) == null) {
                object2 = new ArrayList();
            }
            object = a.a;
            int n8 = 2;
            String string2 = "SubjectDetailRecommendScene";
            int n9 = a.p((a)object, string2, 0, n8, null);
            int n10 = object2.size();
            if (n10 <= n9) {
                LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
                SubjectListFragment$insertLast$1 subjectListFragment$insertLast$1 = new SubjectListFragment$insertLast$1(this, (List)object2, null);
                int n11 = 3;
                string2 = null;
                i.d(lifecycleCoroutineScope, null, null, subjectListFragment$insertLast$1, n11, null);
            }
        }
    }

    public static /* synthetic */ Unit j0(SubjectListFragment subjectListFragment, PostSubjectBean postSubjectBean) {
        return SubjectListFragment.initLiveData$lambda$22$lambda$16(subjectListFragment, postSubjectBean);
    }

    public static /* synthetic */ IRoomApi k0() {
        return SubjectListFragment.mRoomApi_delegate$lambda$3();
    }

    public static /* synthetic */ Unit l0(SubjectListFragment subjectListFragment, int n8, BiddingNativeManager biddingNativeManager) {
        return SubjectListFragment.initAd$lambda$60(subjectListFragment, n8, biddingNativeManager);
    }

    private final void lazyLoadData() {
        Object object = m.a;
        boolean bl = ((m)object).e();
        boolean bl2 = false;
        View view = null;
        if (bl) {
            this.showLoadingView();
            object = this.mHotViewModel;
            bl = object instanceof HotViewModel;
            if (bl && (bl = ((h)(object = h.a)).a())) {
                object = this.mHotViewModel;
                String string2 = "null cannot be cast to non-null type com.transsion.moviedetail.viewmodel.HotViewModel";
                Intrinsics.f(object, string2);
                object = (HotViewModel)object;
                int n8 = 3;
                HotViewModel.c0((HotViewModel)object, null, 0, n8, null);
            } else {
                object = this.mHotViewModel;
                if (object != null) {
                    bl2 = true;
                    ((AbsSubjectListViewModel)object).E(bl2);
                }
            }
        } else {
            object = this.mAdapter;
            if (object != null) {
                view = this.getLocalNoNetworkView(false);
                ((BaseQuickAdapter)object).Y0(view);
            }
        }
    }

    private final void like(String object, Boolean bl) {
        Object object2 = Boolean.TRUE;
        int n8 = Intrinsics.c(bl, object2);
        object2 = m.a;
        boolean bl2 = ((m)object2).e();
        if (bl2) {
            object2 = this.mHotViewModel;
            if (object2 != null) {
                ((AbsSubjectListViewModel)object2).C((String)object, n8);
            }
        } else {
            object = uh.b.a;
            n8 = com.tn.lib.widget.R$string.no_network_tips;
            ((b$a)object).d(n8);
        }
    }

    private final void loadMore() {
        Object object = m.a;
        boolean bl = ((m)object).e();
        if (bl) {
            object = this.mHotViewModel;
            if (object != null) {
                boolean bl2 = false;
                Object var4_5 = null;
                ((AbsSubjectListViewModel)object).E(false);
            }
        } else {
            object = uh.b.a;
            int n8 = com.tn.lib.widget.R$string.no_network_tips;
            ((b$a)object).d(n8);
            object = (g)this.getMViewBinding();
            if (object != null && (object = ((g)object).b) != null) {
                w1 w12 = new w1(this);
                long l8 = 500L;
                ((View)object).postDelayed(w12, l8);
            }
        }
    }

    private static final void loadMore$lambda$42(SubjectListFragment object) {
        object = ((SubjectListFragment)object).mAdapter;
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).v();
        }
    }

    private final void localLogPause() {
        sj.b b9 = this.mExposureHelper;
        if (b9 != null) {
            b9.f();
        }
    }

    public static /* synthetic */ ILoginApi m0() {
        return SubjectListFragment.mLoginApi_delegate$lambda$0();
    }

    private static final IAudioApi mAudioApi_delegate$lambda$1() {
        Object[] objectArray = new Object[]{};
        return (IAudioApi)TheRouter.d(IAudioApi.class, objectArray);
    }

    private static final HashSet mExposureList_delegate$lambda$4() {
        HashSet hashSet = new HashSet();
        return hashSet;
    }

    private static final IFloatingApi mFloatApi_delegate$lambda$2() {
        Object[] objectArray = new Object[]{};
        return (IFloatingApi)TheRouter.d(IFloatingApi.class, objectArray);
    }

    private static final ILoginApi mLoginApi_delegate$lambda$0() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private static final IRoomApi mRoomApi_delegate$lambda$3() {
        Object[] objectArray = new Object[]{};
        return (IRoomApi)TheRouter.d(IRoomApi.class, objectArray);
    }

    public static /* synthetic */ void n0(SubjectListFragment subjectListFragment) {
        SubjectListFragment.initViewData$lambda$11$lambda$7$lambda$6(subjectListFragment);
    }

    public static final SubjectListFragment newInstance(Bundle bundle, Class clazz) {
        return Companion.a(bundle, clazz);
    }

    public static /* synthetic */ Unit o0(SubjectListFragment subjectListFragment, List list2) {
        return SubjectListFragment.initLiveData$lambda$22$lambda$20(subjectListFragment, list2);
    }

    private final void observeComment() {
        g2 g22 = new g2(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = CommentEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        kotlinx.coroutines.a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, g22);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit observeComment$lambda$58(SubjectListFragment object, CommentEvent object2) {
        Exception exception2;
        Object object3;
        int n8;
        String string2;
        block16: {
            int n9;
            block15: {
                StringBuilder stringBuilder;
                string2 = " callback change data fail ";
                String string3 = "value";
                Intrinsics.h(object2, string3);
                n8 = 2;
                try {
                    object3 = ((SubjectListFragment)object).mAdapter;
                    int n10 = -1;
                    if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null) {
                        boolean bl;
                        object3 = object3.iterator();
                        int n11 = 0;
                        stringBuilder = null;
                        while (bl = object3.hasNext()) {
                            String string4;
                            Object object4 = object3.next();
                            object4 = (PostSubjectItem)object4;
                            bl = Intrinsics.c(object4 = ((PostSubjectItem)object4).getPostId(), string4 = ((CommentEvent)object2).getSubjectId());
                            if (bl) {
                                n10 = n11;
                                break;
                            }
                            ++n11;
                        }
                    }
                    if (n10 < 0) return Unit.a;
                    object3 = ((SubjectListFragment)object).mAdapter;
                    if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null) {
                        object3 = object3.get(n10);
                        object3 = (PostSubjectItem)object3;
                    } else {
                        object3 = null;
                    }
                    if (object3 == null || (object3 = ((PostSubjectItem)object3).getStat()) == null) break block15;
                }
                catch (Exception exception2) {
                    break block16;
                }
                try {
                    n9 = ((CommentEvent)object2).getStatus();
                    long l8 = 1L;
                    if (n9 != 0) {
                        object2 = ((Stat)object3).getCommentCount();
                        long l9 = object2 != null ? (Long)object2 : 0L;
                        object2 = l9 += l8;
                        ((Stat)object3).setCommentCount((Long)object2);
                        break block15;
                    } else {
                        object2 = ((Stat)object3).getCommentCount();
                        long l10 = object2 != null ? (Long)object2 : l8;
                        object2 = l10 -= l8;
                        ((Stat)object3).setCommentCount((Long)object2);
                    }
                    break block15;
                }
                catch (Exception exception3) {}
                object3 = lg.a.a;
                object2 = exception3.getMessage();
                stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append((String)object2);
                object2 = stringBuilder.toString();
                a$a.g((a$a)object3, (String)object2, false, n8, null);
            }
            if ((object = ((SubjectListFragment)object).mAdapter) == null) return Unit.a;
            if (object != null) {
                n9 = ((BaseQuickAdapter)object).a0();
            } else {
                n9 = 0;
                object2 = null;
            }
            ((RecyclerView$Adapter)object).notifyItemChanged(n10 += n9);
            return Unit.a;
        }
        object2 = lg.a.a;
        String string5 = exception2.getMessage();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append(string5);
        string5 = ((StringBuilder)object3).toString();
        a$a.g((a$a)object2, string5, false, n8, null);
        return Unit.a;
    }

    private final void observeDelete() {
        v1 v12 = new v1(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = uy.b.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        kotlinx.coroutines.a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, v12);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit observeDelete$lambda$51(SubjectListFragment object, uy.b object2) {
        Intrinsics.h(object2, "value");
        try {
            Iterator iterator = ((SubjectListFragment)object).mAdapter;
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
            if (n8 >= 0 && (object2 = ((SubjectListFragment)object).mAdapter) != null) {
                ((BaseQuickAdapter)object2).G0(n8);
            }
            super.checkToShowEmptyView();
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
        x1 x12 = new x1(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = LikeEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        kotlinx.coroutines.a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, x12);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit observeLike$lambda$55(SubjectListFragment var0, LikeEvent var1_1) {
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
            if (var0 != null) {
                var2_2 = var0.a0();
            } else {
                var2_2 = 0;
                var11_11 = null;
            }
            var15_14 = var1_1.getLike();
            var1_1 = var15_14;
            var0.notifyItemChanged(var5_5 += var2_2, var1_1);
            return Unit.a;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void onDownLoadClick(PostSubjectItem postSubjectItem) {
        String string2;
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

    private final void openDetail(PostSubjectItem object, boolean bl) {
        PostListSource postListSource;
        boolean bl2 = false;
        Object object2 = new Object[]{};
        object2 = (IPostDetailApi)TheRouter.d(IPostDetailApi.class, (Object[])object2);
        Object object3 = this.mHotViewModel;
        object3 = object3 != null ? object3.A() : null;
        if (object3 != (postListSource = PostListSource.PROFILE) && object != null && object2 != null) {
            object2.i((PostSubjectItem)object);
        }
        object2 = TheRouter.c("/post/detail");
        String string2 = this.pageName();
        object2 = ((Navigator)object2).K("page_from", string2);
        object3 = "item_object";
        object2 = ((Navigator)object2).J((String)object3, (Serializable)object);
        object3 = object != null ? ((PostSubjectItem)object).getOps() : null;
        string2 = "rec_ops";
        object2 = ((Navigator)object2).K(string2, (String)object3);
        object3 = object != null ? ((PostSubjectItem)object).getPostId() : null;
        string2 = "id";
        object2 = ((Navigator)object2).K(string2, (String)object3);
        object3 = object != null ? ((PostSubjectItem)object).getItemType() : null;
        string2 = "item_type";
        object2 = ((Navigator)object2).K(string2, (String)object3);
        object = object != null && (object = ((PostSubjectItem)object).getMedia()) != null ? ((Media)object).getMediaType() : null;
        object3 = "media_type";
        object = ((Navigator)object2).K((String)object3, (String)object);
        object2 = "from_comment";
        object = ((Navigator)object).z((String)object2, bl);
        Object object4 = this.mHotViewModel;
        if (object4 != null) {
            object4 = object4.A();
        } else {
            bl = false;
            object4 = null;
        }
        if (object4 != postListSource) {
            bl2 = true;
        }
        object = ((Navigator)object).z("video_load_more", bl2);
        object4 = this.getContext();
        Navigator.x((Navigator)object, (Context)object4, null, 2, null);
    }

    public static /* synthetic */ void p0(SubjectListFragment subjectListFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SubjectListFragment.initViewData$lambda$11$lambda$10(subjectListFragment, baseQuickAdapter, view, n8);
    }

    private final String pageName() {
        String string2 = this.curPageName;
        if (string2 == null) {
            string2 = "";
        }
        return string2;
    }

    public static /* synthetic */ HashSet q0() {
        return SubjectListFragment.mExposureList_delegate$lambda$4();
    }

    public static /* synthetic */ IFloatingApi r0() {
        return SubjectListFragment.mFloatApi_delegate$lambda$2();
    }

    private final void removePost(String object) {
        com.transsion.moviedetail.adapter.j j8 = this.mAdapter;
        if (j8 != null) {
            boolean bl;
            Iterator iterator = ((Iterable)j8.getData()).iterator();
            int n8 = 0;
            while (bl = iterator.hasNext()) {
                Object object2 = iterator.next();
                int n9 = n8 + 1;
                if (n8 < 0) {
                    CollectionsKt.u();
                }
                if (bl = Intrinsics.c(object2 = ((PostSubjectItem)object2).getPostId(), object)) {
                    int n10;
                    int n11 = j8.getItemCount();
                    if (n11 > (n10 = 2)) {
                        object = j8.getData();
                        object.remove(n8);
                        j8.notifyDataSetChanged();
                    } else {
                        object = j8.getData();
                        object.clear();
                        j8.notifyDataSetChanged();
                        this.checkToShowEmptyView();
                    }
                    return;
                }
                n8 = n9;
            }
        }
    }

    private final void requestPermission() {
        String[] stringArray = new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};
        int n8 = FileHelper.a.l();
        this.requestPermissions(stringArray, n8);
    }

    public static /* synthetic */ PostSubjectItem s0(SubjectListFragment subjectListFragment, int n8) {
        return SubjectListFragment.initListVideoPreload$lambda$61(subjectListFragment, n8);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void share(PostSubjectItem postSubjectItem) {
        boolean bl;
        Object object = this.getMLoginApi();
        Object object2 = null;
        if (object != null) {
            object = object.i();
        } else {
            bl = false;
            object = null;
        }
        Object object3 = object != null ? ((UserInfo)object).getUserId() : null;
        if (object3 != null && (bl = Intrinsics.c(object = ((UserInfo)object).getUserId(), object3 = postSubjectItem != null && (object3 = postSubjectItem.getUser()) != null ? ((User)object3).getUserId() : null))) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        boolean bl2 = bl;
        object3 = ShareDialogFragment.s;
        PostType postType = PostType.POST_TYPE;
        Object object4 = postSubjectItem != null ? (object = postSubjectItem.getPostId()) : null;
        Object object5 = postSubjectItem != null && (object = postSubjectItem.getUser()) != null ? (object = ((User)object).getUserId()) : null;
        object = ReportType.POST;
        String string2 = ((ReportType)((Object)object)).getValue();
        if (postSubjectItem != null) {
            object2 = postSubjectItem.getTitle();
        }
        object = ShareDialogFragment$a.b((ShareDialogFragment$a)object3, postType, (String)object4, (String)object5, string2, (String)object2, "", false, bl2, false, "postdetail", null, null, 3328, null);
        object3 = this;
        object2 = new SubjectListFragment$e(this);
        ((ShareDialogFragment)object).G0((com.transsion.share.share.a)object2);
        object2 = this.getChildFragmentManager();
        ((DialogFragment)object).show((FragmentManager)object2, "share");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void showAudioFloating(PostSubjectItem var1_1) {
        block8: {
            var2_2 = var1_1;
            if (var1_1 == null) break block8;
            var3_3 = 1;
            var4_4 = PostSubjectItem.getCoverUrl$default(var1_1, false, var3_3, null);
            var5_5 = var1_1.getMedia();
            if (var5_5 == null || (var5_5 = var5_5.getAudio()) == null) ** GOTO lbl-1000
            var6_6 = var5_5;
            var6_6 = (Collection)var5_5;
            var7_7 = var6_6.isEmpty();
            if (var7_7 == 0) {
                var5_5 = var5_5.get(0);
            } else lbl-1000:
            // 2 sources

            {
                var3_3 = 0;
                var5_5 = null;
            }
            var5_5 = (Audio)var5_5;
            var6_6 = "";
            if (var5_5 == null || (var8_8 = var5_5.getUrl()) == null) {
                var8_8 = var6_6;
            }
            var9_9 = var5_5 != null ? var5_5.getDuration() : null;
            if (var5_5 != null && (var10_10 /* !! */  = var5_5.getSize()) != null) {
                var11_11 = var10_10 /* !! */ ;
                var12_13 = var11_11;
                var10_10 /* !! */  = var12_13;
            } else {
                var11_12 = false;
                var10_10 /* !! */  = null;
            }
            var14_14 = var5_5 != null ? var5_5.getUrl() : null;
            var15_15 = var1_1.getTitle();
            var16_16 = var1_1.getContent();
            if (var16_16 == null) {
                var16_16 = var6_6;
            }
            var17_17 = var5_5 != null ? (var5_5 = var5_5.getBitrate()) : null;
            var18_18 = var1_1.getPostId();
            var5_5 = var1_1.getSubject();
            var19_19 = var5_5 != null ? (var5_5 = var5_5.getSubjectId()) : null;
            var5_5 = var1_1.getSubject();
            var20_20 = var5_5 != null ? (var5_5 = var5_5.getTitle()) : null;
            var5_5 = var1_1.getGroup();
            var21_21 = var5_5 != null ? (var5_5 = var5_5.getGroupId()) : null;
            var6_6 = var5_5;
            var22_22 = 859904;
            var5_5 = new AudioBean((String)var8_8, (String)var4_4, var9_9, (Long)var10_10 /* !! */ , var14_14, var15_15, (String)var16_16, (Integer)var17_17, null, null, null, null, null, var18_18, (String)var19_19, (String)var21_21, 0, (String)var20_20, 0, 0, var22_22, null);
            var6_6 = this.getMFloatApi();
            if (var6_6 != null) {
                var4_4 = (Activity)this.getContext();
                var8_8 = new WeakReference<Object>(var4_4);
                var6_6.a(var8_8, (AudioBean)var5_5);
            }
            var2_2 = var1_1.getRec_ops();
            var5_5.setOps((String)var2_2);
            var2_2 = this.getMAudioApi();
            if (var2_2 != null) {
                var7_7 = 2;
                IAudioApi$a.a((IAudioApi)var2_2, (AudioBean)var5_5, false, var7_7, null);
            }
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

    private final String subpageName() {
        Object object = this.mHotViewModel;
        if (object == null || (object = (object = ((AbsSubjectListViewModel)object).B()) != null ? ((ProfileSubSource)((Object)object)).getValue() : null) == null) {
            object = "";
        }
        return object;
    }

    public static /* synthetic */ void t0(SubjectListFragment subjectListFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SubjectListFragment.initViewData$lambda$11$lambda$8(subjectListFragment, baseQuickAdapter, view, n8);
    }

    private final void toWeb(String object) {
        object = TheRouter.c("/web/web").K("url", (String)object);
        Context context = this.requireContext();
        Navigator.x((Navigator)object, context, null, 2, null);
    }

    public static /* synthetic */ void u0(SubjectListFragment subjectListFragment, ActivityResult activityResult) {
        SubjectListFragment.initLaunch$lambda$13(subjectListFragment, activityResult);
    }

    private final void updateDeletePost(BaseDto object) {
        int n8;
        Object object2;
        int n9 = 0;
        Iterator iterator = null;
        if (object != null) {
            object2 = ((BaseDto)object).getCode();
        } else {
            n8 = 0;
            object2 = null;
        }
        Object object3 = "0";
        n8 = Intrinsics.c(object2, object3);
        if (n8 != 0) {
            object2 = this.mAdapter;
            if (object2 != null) {
                iterator = ((BaseQuickAdapter)object2).getData();
            }
            if (iterator != null) {
                boolean bl;
                iterator = ((Iterable)((Object)iterator)).iterator();
                n8 = 0;
                object2 = null;
                while (bl = iterator.hasNext()) {
                    Object object4;
                    String string2;
                    boolean bl2;
                    object3 = iterator.next();
                    int n10 = n8 + 1;
                    if (n8 < 0) {
                        CollectionsKt.u();
                    }
                    if (bl2 = Intrinsics.c(string2 = ((PostSubjectItem)(object3 = (PostSubjectItem)object3)).getPostId(), object4 = ((BaseDto)object).getData())) {
                        int n11;
                        object = this.mAdapter;
                        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (n11 = object.size()) == (n9 = 1)) {
                            object = this.mAdapter;
                            if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                                object.remove(object3);
                            }
                            if ((object = this.mAdapter) != null) {
                                ((RecyclerView$Adapter)object).notifyDataSetChanged();
                            }
                        } else {
                            object = this.mAdapter;
                            if (object != null) {
                                ((RecyclerView$Adapter)object).notifyItemRemoved(n8);
                            }
                            if ((object = this.mAdapter) != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                                object.remove(object3);
                            }
                        }
                        return;
                    }
                    n8 = n10;
                }
            }
        } else {
            object = uh.b.a;
            n9 = R$string.delete_post_failed;
            iterator = this.getString(n9);
            ((b$a)object).e((CharSequence)((Object)iterator));
        }
    }

    private final void updateLikeStatus(LikeBean object) {
        Object object2 = this.mAdapter;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            boolean bl;
            object2 = ((Iterable)object2).iterator();
            int n8 = 0;
            while (bl = object2.hasNext()) {
                Object object3;
                Object object4 = object2.next();
                int n9 = n8 + 1;
                if (n8 < 0) {
                    CollectionsKt.u();
                }
                object4 = (PostSubjectItem)object4;
                Object object5 = ((LikeBean)object).isAffected();
                boolean bl2 = Intrinsics.c(object5, object3 = Boolean.TRUE);
                if (bl2 && (bl2 = Intrinsics.c(object5 = ((PostSubjectItem)object4).getPostId(), object3 = ((LikeBean)object).getPostId()))) {
                    object2 = ((PostSubjectItem)object4).getHasLike();
                    n9 = 0;
                    Long l8 = null;
                    if (object2 != null) {
                        boolean bl3 = (Boolean)object2 ^ true;
                        object2 = bl3;
                    } else {
                        boolean bl4 = false;
                        object2 = null;
                    }
                    ((PostSubjectItem)object4).setHasLike((Boolean)object2);
                    object2 = ((PostSubjectItem)object4).getStat();
                    if (object2 != null) {
                        if ((object = ((LikeBean)object).getLikes()) != null) {
                            int n10 = (Integer)object;
                            long l9 = n10;
                            l8 = l9;
                        }
                        ((Stat)object2).setLikeCount(l8);
                    }
                    if ((object = this.mAdapter) != null) {
                        ((RecyclerView$Adapter)object).notifyItemChanged(n8);
                    }
                    return;
                }
                n8 = n9;
            }
        }
    }

    private final void updateSubjectList(PostSubjectBean object) {
        boolean bl;
        Object object2;
        int n8;
        Object object3;
        int n9 = 1;
        if (object == null) {
            object3 = this.mAdapter;
            if (object3 != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null && (n8 = ((f)object3).r()) == n9 && (object3 = this.mAdapter) != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null) {
                ((f)object3).v();
            }
        } else {
            object3 = ((PostSubjectBean)object).getSubject();
            if (object3 != null) {
                this.mSubject = object3 = ((PostSubjectBean)object).getSubject();
            }
            if ((object3 = ((PostSubjectBean)object).getItems()) != null) {
                Object object4 = this.mAdapter;
                if (object4 == null || (object4 = ((BaseQuickAdapter)object4).getData()) == null) {
                    object4 = new ArrayList();
                }
                ArrayList<Object> arrayList = new ArrayList<Object>();
                Object object5 = object4;
                object5 = (Collection)object4;
                boolean bl2 = object5.isEmpty();
                if (!bl2) {
                    object3 = object3.iterator();
                    while (bl2 = object3.hasNext()) {
                        object5 = (PostSubjectItem)object3.next();
                        boolean bl3 = object4.contains(object5);
                        if (bl3) continue;
                        Subject subject = this.mSubject;
                        if (subject != null) {
                            ((PostSubjectItem)object5).setSubject(subject);
                        }
                        arrayList.add(object5);
                    }
                } else {
                    object4 = object3;
                    object4 = ((Iterable)object3).iterator();
                    while (bl2 = object4.hasNext()) {
                        object5 = (PostSubjectItem)object4.next();
                        Subject subject = this.mSubject;
                        if (subject == null) continue;
                        ((PostSubjectItem)object5).setSubject(subject);
                    }
                    object3 = (Collection)object3;
                    arrayList.addAll((Collection<Object>)object3);
                }
                n8 = arrayList.isEmpty();
                object4 = null;
                if (n8 != 0) {
                    object = this.mAdapter;
                    if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                        f.u((f)object, false, n9, null);
                    }
                    this.checkToShowEmptyView();
                    return;
                }
                object3 = this.mHotViewModel;
                n8 = object3 instanceof HotViewModel;
                if (n8 != 0) {
                    object3 = this.mAdapter;
                    if (object3 != null) {
                        object4 = ((BaseQuickAdapter)object3).getData();
                    }
                    if ((object4 = (Collection)object4) == null || (n8 = (int)(object4.isEmpty() ? 1 : 0)) != 0) {
                        object3 = this.mHotViewModel;
                        object4 = "null cannot be cast to non-null type com.transsion.moviedetail.viewmodel.HotViewModel";
                        Intrinsics.f(object3, (String)object4);
                        object3 = (RoomBean)((HotViewModel)object3).d0().f();
                        if (object3 != null && (object3 = this.getRecommendRoomsBean((RoomBean)object3)) != null) {
                            arrayList.add(0, object3);
                        }
                    }
                }
                if ((object3 = this.mAdapter) != null) {
                    ((BaseQuickAdapter)object3).q(arrayList);
                }
            }
        }
        if ((object3 = this.mAdapter) != null && (object3 = ((BaseQuickAdapter)object3).h0()) != null && (n8 = ((f)object3).r()) == n9 && (object2 = this.mAdapter) != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
            ((f)object2).s();
        }
        if (object != null && (object = ((PostSubjectBean)object).getPager()) != null) {
            object = ((Pager)object).getHasMore();
            object2 = Boolean.FALSE;
            bl = Intrinsics.c(object, object2);
        } else {
            bl = false;
            object = null;
        }
        if (bl) {
            object = this.mAdapter;
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((f)object).t(false);
            }
            object = Result.Companion;
            this.insertLast();
            object = Unit.a;
            try {
                object = Result.constructor-impl(object);
            }
            catch (Throwable throwable) {
                object2 = Result.Companion;
                object = Result.constructor-impl(ResultKt.a(throwable));
            }
            Result.exceptionOrNull-impl(object);
        }
        this.checkToShowEmptyView();
    }

    public static /* synthetic */ Unit v0(SubjectListFragment subjectListFragment, LikeBean likeBean) {
        return SubjectListFragment.initLiveData$lambda$22$lambda$17(subjectListFragment, likeBean);
    }

    public static /* synthetic */ Unit w0(SubjectListFragment subjectListFragment, CommentEvent commentEvent) {
        return SubjectListFragment.observeComment$lambda$58(subjectListFragment, commentEvent);
    }

    public static /* synthetic */ Unit x0(SubjectListFragment subjectListFragment, BaseDto baseDto) {
        return SubjectListFragment.initLiveData$lambda$22$lambda$21(subjectListFragment, baseDto);
    }

    public static /* synthetic */ Unit y0(SubjectListFragment subjectListFragment, uy.b b9) {
        return SubjectListFragment.observeDelete$lambda$51(subjectListFragment, b9);
    }

    public static /* synthetic */ Unit z0(SubjectListFragment subjectListFragment, RoomBean roomBean) {
        return SubjectListFragment.initLiveData$lambda$22$lambda$14(subjectListFragment, roomBean);
    }

    public View getEmptyView(boolean bl) {
        Object object = this.mEmptyLayout;
        if (object == null) {
            object = LayoutInflater.from(this.getContext());
            int n8 = R$layout.layout_hot_empty_view;
            Object object2 = null;
            object = ((LayoutInflater)object).inflate(n8, null);
            Object object3 = x.a((View)object);
            Intrinsics.g(object3, "bind(...)");
            Object object4 = this.mHotViewModel;
            int n9 = object4 instanceof HotViewModel;
            if (n9 != 0) {
                object4 = this.mRoomView;
                if (object4 == null) {
                    object4 = this.getMRoomApi();
                    if (object4 != null) {
                        object2 = ((View)object).getContext();
                        Intrinsics.g(object2, "getContext(...)");
                        RoomsViewType roomsViewType = RoomsViewType.TYPE_SUBJECT_DETAIL;
                        object2 = object4.c((Context)object2, roomsViewType);
                    }
                    this.mRoomView = object2;
                }
                object2 = ((x)object3).c;
                object4 = this.mRoomView;
                Intrinsics.e(object4);
                object4 = object4.getView();
                ((ViewGroup)object2).addView((View)object4);
            }
            object3 = ((x)object3).b;
            object2 = this.requireContext();
            object4 = "requireContext(...)";
            Intrinsics.g(object2, (String)object4);
            StateView stateView = new StateView((Context)object2);
            String string2 = this.getPageStateLayoutTitle();
            String string3 = this.getEmptyDescText();
            n9 = 2;
            int n10 = 2;
            object2 = stateView;
            stateView.showData(n9, n10, bl, string2, string3);
            ((ViewGroup)object3).addView(stateView);
            this.mEmptyLayout = object;
        }
        View view = this.mEmptyLayout;
        Intrinsics.e(view);
        return view;
    }

    public View getLoadingView() {
        LayoutInflater layoutInflater = LayoutInflater.from(this.requireContext());
        int n8 = R$layout.layout_commnets_loading_view;
        FrameLayout frameLayout = this.getFlStateView();
        return layoutInflater.inflate(n8, (ViewGroup)frameLayout, false);
    }

    public View getLocalNoNetworkView(boolean bl) {
        Object object = LayoutInflater.from(this.getContext());
        int n8 = R$layout.layout_state_view;
        object = ((LayoutInflater)object).inflate(n8, null);
        Object object2 = y.a((View)object);
        Intrinsics.g(object2, "bind(...)");
        object2 = ((y)object2).d;
        d2 d22 = new d2(this);
        ((View)object2).setOnClickListener(d22);
        Intrinsics.g(object, "apply(...)");
        return object;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public g getViewBinding(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = g.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initListener() {
        this.initExposureHelper();
    }

    public void initViewData() {
        Object object;
        Object object2;
        this.initAd();
        Object object3 = (g)this.getMViewBinding();
        if (object3 != null && (object3 = ((g)object3).b) != null) {
            object2 = ((View)object3).getContext();
            object = new LinearLayoutManager((Context)object2);
            ((RecyclerView)object3).setLayoutManager((RecyclerView$m)object);
        }
        object = new ArrayList();
        object2 = this.mHotViewModel;
        String string2 = this.pageName();
        String string3 = hj.i.a.i();
        object3 = new com.transsion.moviedetail.adapter.j((List)object, (AbsSubjectListViewModel)object2, string2, string3);
        object = ((BaseQuickAdapter)object3).h0();
        object2 = new SubjectCommentsLoadMoreView();
        ((f)object).C((q6.a)object2);
        ((f)object).z(true);
        object2 = new m2(this);
        ((f)object).D((p6.f)object2);
        object = new SubjectListFragment$d();
        ((BaseQuickAdapter)object3).R0((DiffUtil$e)object);
        object = new n2(this);
        ((BaseQuickAdapter)object3).w1((p6.d)object);
        this.initScrollListener();
        int n8 = com.transsion.postdetail.R$id.fl_cover;
        int n9 = com.transsion.postdetail.R$id.tv_room_name;
        int n10 = com.transsion.postdetail.R$id.tv_post_date;
        int n11 = com.transsion.postdetail.R$id.v_post_like;
        int n12 = com.transsion.postdetail.R$id.v_post_download;
        int n13 = com.transsion.postdetail.R$id.v_post_comment;
        int n14 = com.transsion.postdetail.R$id.v_post_share;
        int n15 = com.transsion.postdetail.R$id.cl_subject_content;
        int n16 = com.transsion.postdetail.R$id.tv_room_tag;
        object = new int[]{n8, n9, n10, n11, n12, n13, n14, n15, n16};
        ((BaseQuickAdapter)object3).l((int[])object);
        object = new t1(this);
        ((BaseQuickAdapter)object3).s1((p6.b)object);
        this.mAdapter = object3;
        object3 = (g)this.getMViewBinding();
        if (object3 != null && (object3 = ((g)object3).b) != null) {
            object = this.mAdapter;
            ((RecyclerView)object3).setAdapter((RecyclerView$Adapter)object);
        }
        this.initLiveData();
        this.initClickListener();
        this.observeDelete();
        this.observeLike();
        this.observeComment();
        this.initLaunch();
        this.initPlayer();
        this.initListVideoPreload();
    }

    public void initViewModel() {
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public hj.b newLogViewConfig() {
        String string2 = this.pageName();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void onConnected(Network object, NetworkCapabilities networkCapabilities) {
        boolean bl;
        boolean bl2;
        Intrinsics.h(object, "network");
        String string2 = "networkCapabilities";
        Intrinsics.h(networkCapabilities, string2);
        super.onConnected((Network)object, networkCapabilities);
        object = this.mAdapter;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl2 = object.isEmpty()) == (bl = true)) {
            this.lazyLoadData();
        } else {
            this.loadMore();
        }
    }

    /*
     * Unable to fully structure code
     */
    public void onCreate(Bundle var1_1) {
        block45: {
            block42: {
                block41: {
                    block40: {
                        block39: {
                            block38: {
                                super.onCreate((Bundle)var1_1);
                                try {
                                    var1_1 = this.getArguments();
                                    var2_2 = null;
                                    if (var1_1 == null) break block38;
                                    var3_3 = "view_model_type";
                                }
                                catch (Exception v0) {
                                    ** continue;
                                }
                                var1_1 = var1_1.getSerializable((String)var3_3);
                                break block39;
                            }
                            var4_4 = false;
                            var1_1 = null;
                        }
                        var3_3 = "null cannot be cast to non-null type java.lang.Class<com.transsion.moviedetailapi.AbsSubjectListViewModel>";
                        Intrinsics.f(var1_1, (String)var3_3);
                        var1_1 = (Class)var1_1;
                        var3_3 = new v0(this);
                        var1_1 = var3_3.a((Class)var1_1);
                        var1_1 = (AbsSubjectListViewModel)var1_1;
                        this.mHotViewModel = var1_1;
                        if (var1_1 == null) ** GOTO lbl33
                        var3_3 = this.getArguments();
                        var1_1.F((Bundle)var3_3);
lbl33:
                        // 2 sources

                        if ((var1_1 = this.getArguments()) == null) break block40;
                        var3_3 = "page_name";
                        var1_1 = var1_1.getString((String)var3_3);
                        break block41;
                    }
                    var4_4 = false;
                    var1_1 = null;
                }
                this.curPageName = var1_1;
                var1_1 = this.mHotViewModel;
                if (var1_1 == null) break block42;
                var3_3 = hj.i.a;
                var3_3 = var3_3.i();
                var1_1.N((String)var3_3);
            }
            if (var4_4 = (var1_1 = this.mHotViewModel) instanceof HotViewModel) {
                block46: {
                    block43: {
                        block44: {
                            var1_1 = this.getLogViewConfig();
                            var3_3 = "";
                            if (var1_1 == null) break block43;
                            var1_1 = var1_1.g();
                            if (var1_1 == null) break block43;
                            var5_5 = "subject_id";
                            var6_6 = this.mHotViewModel;
                            var7_7 = var6_6 instanceof HotViewModel;
                            if (var7_7) {
                                var6_6 = (HotViewModel)var6_6;
                            } else {
                                var6_6 = null;
                            }
                            if (var6_6 != null) {
                                var6_6 = var6_6.f0();
                                if (var6_6 != null) break block44;
                            }
                            var6_6 = var3_3;
                        }
                        var1_1 = var1_1.put(var5_5, var6_6);
                        var1_1 = (String)var1_1;
                    }
                    var1_1 = this.getLogViewConfig();
                    if (var1_1 == null) break block45;
                    var1_1 = var1_1.g();
                    if (var1_1 == null) break block45;
                    var5_5 = "ops";
                    var6_6 = this.mHotViewModel;
                    var7_7 = var6_6 instanceof HotViewModel;
                    if (var7_7) {
                        var2_2 = var6_6;
                        var2_2 = (HotViewModel)var6_6;
                    }
                    if (var2_2 != null) {
                        var2_2 = var2_2.Z();
                        if (var2_2 == null) break block46;
                        var3_3 = var2_2;
                    }
                }
                var1_1 = var1_1.put(var5_5, var3_3);
                var1_1 = (String)var1_1;
            }
        }
lbl106:
        // 2 sources

        while (true) {
            var1_1 = this.getLogViewConfig();
            if (var1_1 != null && (var1_1 = var1_1.g()) != null) {
                var2_2 = "subpage_name";
                var3_3 = this.subpageName();
                var1_1 = var1_1.put(var2_2, var3_3);
            }
            return;
        }
    }

    public void onDestroy() {
        Object object = this.mGifPlayerManager;
        if (object != null) {
            ((com.transsion.ninegridview.a)object).f();
        }
        super.onDestroy();
        object = this.postDetailLauncher;
        if (object != null) {
            ((androidx.activity.result.b)object).c();
        }
        if ((object = this.middleListManager) != null) {
            ((BiddingListManager)object).o();
        }
        if ((object = this.nativeManager) != null) {
            ((BiddingNativeManager)object).V();
        }
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                this.logPause();
                this.localLogPause();
            } else {
                this.logResume();
            }
        }
        k.h(null, this, bl, null, 9, null);
    }

    public void onLeftButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
    }

    public void onPause() {
        super.onPause();
        this.localLogPause();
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
                object = this.mPostSubjectItem;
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
        boolean bl;
        super.onResume();
        com.transsion.ninegridview.a a9 = this.mGifPlayerManager;
        if (a9 != null) {
            a9.l();
        }
        if (bl = this.isFirst) {
            bl = false;
            a9 = null;
            this.isFirst = false;
            this.lazyLoadData();
        }
    }

    public void onRightButtonClick(TRDialog object) {
        Intrinsics.h(object, "dialog");
        object = b.a;
        FragmentActivity fragmentActivity = this.getActivity();
        Intrinsics.f(fragmentActivity, "null cannot be cast to non-null type android.app.Activity");
        ((b)object).a(fragmentActivity, 101);
    }

    public void onScreenChange(boolean bl) {
        boolean bl2 = this.isAdded();
        if (!bl2) {
            return;
        }
        bl2 = this.isHidden();
        if (!bl2 && (bl2 = this.isResumed())) {
            if (bl) {
                this.logPause();
                this.localLogPause();
            } else {
                this.logResume();
            }
        }
    }

    public final void refresh() {
        Object object = this.mHotViewModel;
        if (object != null) {
            Bundle bundle = this.getArguments();
            ((AbsSubjectListViewModel)object).F(bundle);
        }
        if ((object = this.mAdapter) != null) {
            ((com.transsion.moviedetail.adapter.j)object).Q1();
        }
        if ((object = this.mGifPlayerManager) != null) {
            ((com.transsion.ninegridview.a)object).m();
        }
        this.lazyLoadData();
    }

    public void retryLoadData() {
        this.lazyLoadData();
    }
}

