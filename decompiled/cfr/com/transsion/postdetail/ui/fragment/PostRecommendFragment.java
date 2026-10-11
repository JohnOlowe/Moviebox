/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$r;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$string;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baseui.fragment.BaseListFragment;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.ui.adapter.f;
import com.transsion.postdetail.ui.fragment.PostRecommendFragment$a;
import com.transsion.postdetail.ui.fragment.PostRecommendFragment$b;
import com.transsion.postdetail.ui.fragment.PostRecommendFragment$c;
import com.transsion.postdetail.ui.fragment.n3;
import com.transsion.postdetail.ui.fragment.o3;
import com.transsion.postdetail.ui.fragment.p3;
import com.transsion.postdetail.ui.fragment.q3;
import com.transsion.postdetail.ui.fragment.r3;
import com.transsion.postdetail.ui.fragment.s3;
import com.transsion.postdetail.ui.fragment.t3;
import com.transsion.postdetail.viewmodel.PostRecommendFragmentViewModel;
import com.transsion.postdetailapi.IPostDetailApi;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import ig.i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a$a;
import nh.m;
import p6.d;
import sj.b;
import to.a;
import uh.b$a;

public final class PostRecommendFragment
extends BaseListFragment {
    public static final PostRecommendFragment$a j;
    private b b;
    private a c;
    private int d;
    private int e = 1;
    private int f = 8;
    private String g = "";
    private final Lazy h;
    private BiddingListManager i;

    static {
        PostRecommendFragment$a postRecommendFragment$a;
        j = postRecommendFragment$a = new PostRecommendFragment$a(null);
    }

    public PostRecommendFragment() {
        Object object = new p3();
        this.h = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ void O0(PostRecommendFragment postRecommendFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        PostRecommendFragment.Z0(postRecommendFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit P0(PostRecommendFragment postRecommendFragment, AddToDownloadEvent addToDownloadEvent) {
        return PostRecommendFragment.f1(postRecommendFragment, addToDownloadEvent);
    }

    public static /* synthetic */ void Q0(PostRecommendFragment postRecommendFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        PostRecommendFragment.a1(postRecommendFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit R0(PostRecommendFragment postRecommendFragment, PostSubjectBean postSubjectBean) {
        return PostRecommendFragment.b1(postRecommendFragment, postSubjectBean);
    }

    public static /* synthetic */ PostRecommendFragmentViewModel S0() {
        return PostRecommendFragment.d1();
    }

    public static /* synthetic */ Unit T0(PostRecommendFragment postRecommendFragment, int n8, BiddingNativeManager biddingNativeManager) {
        return PostRecommendFragment.Y0(postRecommendFragment, n8, biddingNativeManager);
    }

    public static /* synthetic */ void U0(PostRecommendFragment postRecommendFragment) {
        PostRecommendFragment.c1(postRecommendFragment);
    }

    public static final /* synthetic */ a V0(PostRecommendFragment postRecommendFragment) {
        return postRecommendFragment.c;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void W0(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        int n9;
        int n10;
        Object object;
        Object object2;
        int n11;
        Object object3;
        Object object4 = baseQuickAdapter;
        int n12 = n8;
        object4 = baseQuickAdapter.getItem(n8);
        n12 = object4 instanceof PostSubjectItem;
        Object object5 = null;
        object4 = n12 != 0 ? (PostSubjectItem)object4 : null;
        Object object6 = DownloadManagerApi.j;
        Object object7 = ((DownloadManagerApi$a)object6).a();
        if (object4 != null && (object3 = ((PostSubjectItem)object4).getSubject()) != null) {
            object3 = ((Subject)object3).getSubjectId();
        } else {
            n11 = 0;
            object3 = null;
        }
        object2 = object4 != null && (object2 = ((PostSubjectItem)object4).getSubject()) != null && (object2 = ((Subject)object2).getResourceDetector()) != null ? ((ResourceDetectors)object2).getResourceId() : null;
        int n13 = 0;
        Object object8 = null;
        if (object4 != null && (object = ((PostSubjectItem)object4).getSubject()) != null && (n10 = ((Subject)object).isSeries()) == (n9 = 1)) {
            n13 = n9;
        }
        n9 = 8;
        String string2 = null;
        n10 = 0;
        object = null;
        int n14 = DownloadManagerApi.x0((DownloadManagerApi)object7, (String)object3, (String)object2, n13 != 0, false, n9, null);
        if (n14 != 0) {
            if (object4 == null) return;
            if ((object4 = ((PostSubjectItem)object4).getSubject()) == null) return;
            object7 = ((Subject)object4).getSubjectId();
            if (object7 == null) return;
            object3 = this.getContext();
            if (object3 == null) return;
            object5 = ((DownloadManagerApi$a)object6).a();
            object2 = this.getPageName();
            n10 = 8;
            n9 = 0;
            n13 = 0;
            object8 = null;
            DownloadManagerApi.z0((DownloadManagerApi)object5, (String)object7, (Context)object3, (String)object2, null, n10, null);
            return;
        }
        if (object4 != null && (object7 = ((PostSubjectItem)object4).getSubject()) != null) {
            object7 = ((Subject)object7).getSubjectType();
            object3 = SubjectType.SHORT_TV;
            n11 = ((SubjectType)((Object)object3)).getValue();
            if (object7 != null && (n14 = ((Integer)object7).intValue()) == n11) {
                object2 = ((DownloadManagerApi$a)object6).a();
                object6 = this.getContext();
                object7 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
                Intrinsics.f(object6, (String)object7);
                object8 = object6;
                object8 = (FragmentActivity)object6;
                object = this.getPageName();
                object6 = ((PostSubjectItem)object4).getGroup();
                if (object6 != null) {
                    object5 = ((Group)object6).getGroupId();
                }
                string2 = ((PostSubjectItem)object4).getOps();
                Subject subject = ((PostSubjectItem)object4).getSubject();
                int n15 = 384;
                String string3 = "download_subject";
                boolean bl = true;
                DownloadManagerApi.e0((DownloadManagerApi)object2, (FragmentActivity)object8, (String)object, (String)object5, string2, string3, bl, subject, null, null, n15, null);
                return;
            }
        }
        DownloadManagerApi downloadManagerApi = ((DownloadManagerApi$a)object6).a();
        object6 = this.requireActivity();
        object7 = "requireActivity(...)";
        Intrinsics.g(object6, (String)object7);
        Object object9 = object4 != null ? (object7 = ((PostSubjectItem)object4).getSubject()) : null;
        String string4 = this.getPageName();
        Object object10 = object4 != null && (object7 = ((PostSubjectItem)object4).getGroup()) != null ? (object7 = ((Group)object7).getGroupId()) : null;
        Object object11 = object4 != null ? (object7 = ((PostSubjectItem)object4).getOps()) : null;
        if (object4 == null || (object7 = ((PostSubjectItem)object4).getSubject()) == null || (object7 = ((Subject)object7).getResourceDetector()) == null || (object7 = ((ResourceDetectors)object7).getResourceLink()) == null) {
            object7 = "";
        }
        Object object12 = object7;
        if (object4 != null && (object4 = ((PostSubjectItem)object4).getUser()) != null) {
            object5 = ((User)object4).getNickname();
        }
        int n16 = 704;
        DownloadManagerApi.M(downloadManagerApi, (FragmentActivity)object6, (Subject)object9, string4, (String)object10, (String)object11, (String)object12, null, null, (String)object5, false, n16, null);
    }

    private final PostRecommendFragmentViewModel X0() {
        return (PostRecommendFragmentViewModel)this.h.getValue();
    }

    private static final Unit Y0(PostRecommendFragment postRecommendFragment, int n8, BiddingNativeManager biddingNativeManager) {
        int n9 = n8;
        Object object = biddingNativeManager;
        Object object2 = "current";
        Intrinsics.h(biddingNativeManager, (String)object2);
        if (biddingNativeManager != null) {
            int n10;
            int n11 = 1;
            int n12 = -1;
            object2 = new PostSubjectItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, false, null, false, null, false, false, false, false, null, n12, n11, null);
            ((PostSubjectItem)object2).setNonAdDelegate(biddingNativeManager);
            object = postRecommendFragment.p0();
            if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                n10 = object.size();
            } else {
                n10 = 0;
                object = null;
            }
            if (n9 <= n10) {
                object = postRecommendFragment.p0();
                if (object != null) {
                    ((BaseQuickAdapter)object).n(n9, object2);
                }
            } else {
                BaseQuickAdapter baseQuickAdapter = postRecommendFragment.p0();
                if (baseQuickAdapter != null) {
                    baseQuickAdapter.n(n10, object2);
                }
            }
        }
        return Unit.a;
    }

    private static final void Z0(PostRecommendFragment object, BaseQuickAdapter object2, View object3, int n8) {
        Intrinsics.h(object2, "adapter");
        Intrinsics.h(object3, "<unused var>");
        a$a a$a = lg.a.a;
        String string2 = sj.b.j.a();
        object3 = new StringBuilder();
        String string3 = "position ";
        ((StringBuilder)object3).append(string3);
        ((StringBuilder)object3).append(n8);
        String string4 = ((StringBuilder)object3).toString();
        int n9 = 4;
        a$a.f(a$a, string2, string4, false, n9, null);
        object2 = ((BaseQuickAdapter)object2).getItem(n8);
        boolean bl = object2 instanceof PostSubjectItem;
        if (bl) {
            object2 = (PostSubjectItem)object2;
            ((PostRecommendFragment)object).g1((PostSubjectItem)object2);
            object = ((PostRecommendFragment)object).c;
            if (object != null) {
                ((a)object).b(n8, (PostSubjectItem)object2);
            }
        }
    }

    private static final void a1(PostRecommendFragment postRecommendFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        String string2 = "view";
        Intrinsics.h(view, string2);
        int n9 = view.getId();
        int n10 = R$id.llDownload;
        if (n9 == n10) {
            postRecommendFragment.W0(baseQuickAdapter, view, n8);
        }
    }

    private static final Unit b1(PostRecommendFragment object, PostSubjectBean object2) {
        block11: {
            block10: {
                boolean bl;
                Serializable serializable;
                Object object3 = null;
                if (object2 != null && (serializable = ((PostSubjectBean)object2).getPager()) != null) {
                    serializable = serializable.getHasMore();
                    Boolean bl2 = Boolean.FALSE;
                    bl = Intrinsics.c(serializable, bl2);
                } else {
                    bl = false;
                    serializable = null;
                }
                int n8 = 1;
                Boolean bl3 = null;
                if (bl) {
                    BaseListFragment.D0((BaseListFragment)object, false, n8, null);
                }
                if (object2 == null || (object2 = ((PostSubjectBean)object2).getItems()) == null) break block10;
                bl = object2.isEmpty();
                if (bl) {
                    BaseListFragment.D0((BaseListFragment)object, false, n8, null);
                    boolean bl4 = ((BaseListFragment)object).isEmpty();
                    if (bl4) {
                        PageStatusFragment.showEmptyView$default((PageStatusFragment)object, false, n8, null);
                    }
                    return Unit.a;
                }
                object3 = ((BaseListFragment)object).p0();
                if (object3 != null) {
                    object2 = (Collection)object2;
                    ((BaseQuickAdapter)object3).q((Collection)object2);
                }
                if ((object2 = (bk.b)((PageStatusFragment)object).getMViewBinding()) != null && (object2 = ((bk.b)object2).b()) != null) {
                    object3 = new t3((PostRecommendFragment)object);
                    long l8 = 300L;
                    boolean bl5 = ((View)object2).postDelayed((Runnable)object3, l8);
                    bl3 = bl5;
                }
                if (bl3 != null) break block11;
            }
            ((BaseListFragment)object).N0();
            object = Unit.a;
        }
        return Unit.a;
    }

    private static final void c1(PostRecommendFragment postRecommendFragment) {
        postRecommendFragment.B0();
    }

    private static final PostRecommendFragmentViewModel d1() {
        PostRecommendFragmentViewModel postRecommendFragmentViewModel = new PostRecommendFragmentViewModel();
        return postRecommendFragmentViewModel;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final void e1() {
        Object object = this.getContext();
        boolean bl = object instanceof AppCompatActivity;
        if (!bl) return;
        object = (AppCompatActivity)object;
        Context context = object;
        if (object == null) return;
        o3 o32 = new o3(this);
        Object object2 = object = AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object2 = (FlowEventBus)object;
        String string2 = AddToDownloadEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        object = y0.c();
        a2 a22 = ((a2)object).d();
        ((FlowEventBus)object2).observeEvent((u)((Object)context), string2, lifecycle$State, a22, false, o32);
    }

    private static final Unit f1(PostRecommendFragment object, AddToDownloadEvent object2) {
        block18: {
            int n8;
            block15: {
                Intrinsics.h(object2, "value");
                Iterator iterator = ((BaseListFragment)object).p0();
                n8 = -1;
                if (iterator == null) break block15;
                iterator = ((BaseQuickAdapter)((Object)iterator)).getData();
                if (iterator == null) break block15;
                iterator = iterator.iterator();
                int n9 = 0;
                while (true) {
                    Object object3;
                    boolean bl;
                    block17: {
                        block16: {
                            bl = iterator.hasNext();
                            if (!bl) break;
                            object3 = iterator.next();
                            object3 = (PostSubjectItem)object3;
                            object3 = ((PostSubjectItem)object3).getSubject();
                            if (object3 == null) break block16;
                            object3 = ((Subject)object3).getSubjectId();
                            break block17;
                        }
                        bl = false;
                        object3 = null;
                    }
                    String string2 = ((AddToDownloadEvent)object2).getSubjectId();
                    bl = Intrinsics.c(object3, string2);
                    if (bl) {
                        n8 = n9;
                        break;
                    }
                    ++n9;
                    continue;
                    break;
                }
            }
            if (n8 < 0) break block18;
            object = ((BaseListFragment)object).p0();
            if (object == null) break block18;
            ++n8;
            try {
                ((RecyclerView$Adapter)object).notifyItemChanged(n8);
            }
            catch (Exception exception) {
                object = lg.a.a;
                object2 = " callback change data fail";
                int n10 = 2;
                a$a.g((a$a)object, (String)object2, false, n10, null);
            }
        }
        return Unit.a;
    }

    private final void g1(PostSubjectItem object) {
        Object object2 = m.a;
        boolean n8 = ((m)object2).e();
        if (n8) {
            int n9 = 0;
            Object[] objectArray = new Object[0];
            object2 = (IPostDetailApi)TheRouter.d(IPostDetailApi.class, objectArray);
            if (object2 != null) {
                object2.i((PostSubjectItem)object);
            }
            object2 = ((PostSubjectItem)object).getMedia();
            objectArray = null;
            if (object2 != null) {
                object2 = ((Media)object2).getMediaType();
            } else {
                boolean bl = false;
                object2 = null;
            }
            String string2 = MediaType.VIDEO.getValue();
            boolean bl = Intrinsics.c(object2, string2);
            object2 = bl ? "/post/detailVideo" : "/post/detail";
            object2 = TheRouter.c((String)object2);
            String string3 = this.getPageName();
            object2 = ((Navigator)object2).K("page_from", string3);
            string3 = ((PostSubjectItem)object).getPostId();
            object2 = ((Navigator)object2).K("id", string3);
            string2 = "item_type";
            string3 = ((PostSubjectItem)object).getItemType();
            object2 = ((Navigator)object2).K(string2, string3);
            object = ((PostSubjectItem)object).getMedia();
            object = object != null ? ((Media)object).getMediaType() : null;
            string2 = "media_type";
            object = ((Navigator)object2).K(string2, (String)object).z("from_comment", false);
            object2 = this.requireContext();
            n9 = 2;
            Navigator.x((Navigator)object, (Context)object2, null, n9, null);
        } else {
            object = uh.b.a;
            int n10 = R$string.no_network_tips;
            ((b$a)object).d(n10);
        }
    }

    private final String getPageName() {
        return "post_detail_recommend";
    }

    private final void initAd() {
        BiddingListManager biddingListManager;
        this.i = biddingListManager = new BiddingListManager();
        Object object = (bk.b)this.getMViewBinding();
        object = object != null ? ((bk.b)object).d : null;
        biddingListManager.F((RecyclerView)object);
        biddingListManager = this.i;
        if (biddingListManager != null) {
            object = v.a(this);
            biddingListManager.A((n0)object);
        }
        if ((biddingListManager = this.i) != null) {
            object = "PostDetailRecommendScene";
            biddingListManager.G((String)object);
        }
        if ((biddingListManager = this.i) != null) {
            object = new q3(this);
            biddingListManager.z((Function2)object);
        }
    }

    private final void initExposureHelper() {
        Object object = "post_recommend";
        String string2 = this.g;
        Object object2 = new a((String)object, string2);
        this.c = object2;
        PostRecommendFragment$b postRecommendFragment$b = new PostRecommendFragment$b(this);
        int n8 = 4;
        float f9 = 0.6f;
        this.b = object2 = new b(f9, postRecommendFragment$b, false, n8, null);
        int n9 = 2;
        ((b)object2).n(n9);
        object2 = this.b;
        if (object2 != null && (object = (bk.b)this.getMViewBinding()) != null && (object = ((bk.b)object).d) != null) {
            ((RecyclerView)object).addOnScrollListener((RecyclerView$r)object2);
        }
    }

    public void G0() {
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        super.initListener();
        this.e1();
    }

    public void initViewData() {
        super.initViewData();
        this.n0();
        this.u0();
        this.initAd();
    }

    public void initViewModel() {
        LiveData liveData = this.X0().h();
        n3 n32 = new n3(this);
        PostRecommendFragment$c postRecommendFragment$c = new PostRecommendFragment$c(n32);
        liveData.j(this, postRecommendFragment$c);
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return true;
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public void lazyLoadData() {
    }

    public void loadDefaultData() {
        int n8;
        PostRecommendFragmentViewModel postRecommendFragmentViewModel = this.X0();
        String string2 = this.g;
        int n9 = this.d;
        int n10 = this.e;
        int n11 = this.f;
        postRecommendFragmentViewModel.g(string2, n9, n10, n11);
        this.e = n8 = this.e + 1;
    }

    public void loadMore() {
        this.loadDefaultData();
    }

    public BaseQuickAdapter m0() {
        ArrayList arrayList = new ArrayList();
        b b9 = this.b;
        f f9 = new f(arrayList, b9);
        return f9;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onCreate(Bundle object) {
        block4: {
            block5: {
                Throwable throwable2;
                block3: {
                    block2: {
                        super.onCreate((Bundle)object);
                        object = this.getArguments();
                        if (object == null) break block4;
                        try {
                            Object object2 = Result.Companion;
                            object2 = "post_subject_id";
                            object = ((BaseBundle)object).getString((String)object2);
                            if (object != null) break block2;
                            object = "";
                        }
                        catch (Throwable throwable2) {
                            break block3;
                        }
                    }
                    this.g = object;
                    object = Unit.a;
                    object = Result.constructor-impl(object);
                    break block5;
                }
                Result$Companion result$Companion = Result.Companion;
                object = Result.constructor-impl(ResultKt.a(throwable2));
            }
            Result.box-impl(object);
        }
        this.initExposureHelper();
    }

    public void onDestroy() {
        super.onDestroy();
        BiddingListManager biddingListManager = this.i;
        if (biddingListManager != null) {
            biddingListManager.o();
        }
    }

    public void onPause() {
        super.onPause();
        b b9 = this.b;
        if (b9 != null) {
            b9.f();
        }
    }

    public void retryLoadData() {
        this.F0();
    }

    public String s0() {
        return "";
    }

    public void x0() {
        float f9;
        int n8;
        int n9;
        Object object;
        Object object2;
        super.x0();
        BaseQuickAdapter baseQuickAdapter = this.p0();
        if (baseQuickAdapter != null) {
            object2 = LayoutInflater.from(this.requireActivity());
            int n10 = R$layout.item_provider_post_recommend_for_you;
            object = ((LayoutInflater)object2).inflate(n10, null);
            Intrinsics.e(object);
            n9 = 6;
            n8 = 0;
            f9 = 0.0f;
            object2 = baseQuickAdapter;
            BaseQuickAdapter.y(baseQuickAdapter, (View)object, 0, 0, n9, null);
            int n11 = R$layout.item_recommend_empty_layout;
            baseQuickAdapter.X0(n11);
            object2 = new r3(this);
            baseQuickAdapter.w1((d)object2);
            n11 = R$id.llDownload;
            object2 = new int[]{n11};
            baseQuickAdapter.l((int[])object2);
            object2 = new s3(this);
            baseQuickAdapter.s1((p6.b)object2);
        }
        if ((object2 = (bk.b)this.getMViewBinding()) != null && (object2 = ((bk.b)object2).d) != null) {
            f9 = 16.0f;
            n8 = a0.a(f9);
            n9 = 2;
            object = new i(n8, 0, n9, null);
            ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object);
        }
    }
}

