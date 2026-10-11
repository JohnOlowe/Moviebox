package com.transsion.postdetail.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$string;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baseui.fragment.BaseListFragment;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Link;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.ui.adapter.f;
import com.transsion.postdetail.viewmodel.PostRecommendFragmentViewModel;
import com.transsion.postdetailapi.IPostDetailApi;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import ig.i;
import java.util.ArrayList;
import java.util.Iterator;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;

@SourceDebugExtension
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 L2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001MB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u001b\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010\u0004J/\u0010(\u001a\u00020\u00072\u000e\u0010#\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00142\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u000bH\u0002¢\u0006\u0004\b*\u0010\rJ\u000f\u0010+\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010\u0004J\u0017\u0010-\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u0002H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0007H\u0002¢\u0006\u0004\b/\u0010\u0004R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010:\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u00109R\u0016\u0010>\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u00109R\u0016\u0010A\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001b\u0010G\u001a\u00020B8BX\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006N"}, d2 = {"Lcom/transsion/postdetail/ui/fragment/PostRecommendFragment;", "Lcom/transsion/baseui/fragment/BaseListFragment;", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onPause", "", "s0", "()Ljava/lang/String;", "getPageStateLayoutTitle", "", "isAudioShowNoNetworkLayout", "()Z", "isMonitorNetworkState", "isShowPageStateLayoutTitle", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "m0", "()Lcom/chad/library/adapter/base/BaseQuickAdapter;", "initViewData", "initListener", "initViewModel", "x0", "G0", "lazyLoadData", "retryLoadData", "loadMore", "loadDefaultData", "onDestroy", "e1", "adapter", "Landroid/view/View;", "view", "", "position", "W0", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;Landroid/view/View;I)V", "getPageName", "initExposureHelper", "item", "g1", "(Lcom/transsion/moviedetailapi/bean/PostSubjectItem;)V", "initAd", "Lsj/b;", "b", "Lsj/b;", "exposureHelper", "Lto/a;", "c", "Lto/a;", "postListReport", "d", "I", "mTabId", "e", "mNextPage", "f", "mPerPage", "g", "Ljava/lang/String;", "mPostId", "Lcom/transsion/postdetail/viewmodel/PostRecommendFragmentViewModel;", "h", "Lkotlin/Lazy;", "X0", "()Lcom/transsion/postdetail/viewmodel/PostRecommendFragmentViewModel;", "mViewModel", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "i", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "middleListManager", "j", "a", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PostRecommendFragment extends BaseListFragment<PostSubjectItem> {

    /* renamed from: j  reason: collision with root package name */
    public static final a f58481j = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private sj.b f58482b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public to.a f58483c;

    /* renamed from: d  reason: collision with root package name */
    private int f58484d;

    /* renamed from: e  reason: collision with root package name */
    private int f58485e = 1;

    /* renamed from: f  reason: collision with root package name */
    private int f58486f = 8;

    /* renamed from: g  reason: collision with root package name */
    private String f58487g = "";

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f58488h = LazyKt.b(new p3());

    /* renamed from: i  reason: collision with root package name */
    private BiddingListManager f58489i;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PostRecommendFragment a(String str) {
            PostRecommendFragment postRecommendFragment = new PostRecommendFragment();
            Bundle bundle = new Bundle();
            bundle.putString("post_subject_id", str);
            postRecommendFragment.setArguments(bundle);
            return postRecommendFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements sj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PostRecommendFragment f58490a;

        b(PostRecommendFragment postRecommendFragment) {
            this.f58490a = postRecommendFragment;
        }

        public void a(int i11, long j11, View view) {
            PostRecommendFragment postRecommendFragment = this.f58490a;
            try {
                Result.Companion companion = Result.Companion;
                if (postRecommendFragment.p0() instanceof f) {
                    a.C0299a aVar = lg.a.f27369a;
                    String a11 = sj.b.f63208j.a();
                    a.C0299a.f(aVar, a11, "exposure position  " + i11, false, 4, (Object) null);
                    to.a V0 = postRecommendFragment.f58483c;
                    if (V0 != null) {
                        BaseQuickAdapter p02 = postRecommendFragment.p0();
                        Intrinsics.f(p02, "null cannot be cast to non-null type com.transsion.postdetail.ui.adapter.PostRecommendAdapter");
                        V0.a((f) p02, i11, j11);
                    }
                }
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f58491a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f58491a = function1;
        }

        public final Function a() {
            return this.f58491a;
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
            this.f58491a.invoke(obj);
        }
    }

    private final void W0(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        PostSubjectItem postSubjectItem;
        String str;
        String str2;
        Subject subject;
        String str3;
        String str4;
        String str5;
        User user;
        Subject subject2;
        ResourceDetectors resourceDetector;
        Group group;
        Subject subject3;
        Subject subject4;
        String subjectId;
        Context context;
        Subject subject5;
        Subject subject6;
        ResourceDetectors resourceDetector2;
        Subject subject7;
        Object item = baseQuickAdapter.getItem(i11);
        String str6 = null;
        if (item instanceof PostSubjectItem) {
            postSubjectItem = (PostSubjectItem) item;
        } else {
            postSubjectItem = null;
        }
        DownloadManagerApi.a aVar = DownloadManagerApi.f2153j;
        DownloadManagerApi a11 = aVar.a();
        if (postSubjectItem == null || (subject7 = postSubjectItem.getSubject()) == null) {
            str = null;
        } else {
            str = subject7.getSubjectId();
        }
        if (postSubjectItem == null || (subject6 = postSubjectItem.getSubject()) == null || (resourceDetector2 = subject6.getResourceDetector()) == null) {
            str2 = null;
        } else {
            str2 = resourceDetector2.getResourceId();
        }
        boolean z10 = false;
        if (!(postSubjectItem == null || (subject5 = postSubjectItem.getSubject()) == null || !subject5.isSeries())) {
            z10 = true;
        }
        if (!DownloadManagerApi.x0(a11, str, str2, z10, false, 8, (Object) null)) {
            if (!(postSubjectItem == null || (subject3 = postSubjectItem.getSubject()) == null)) {
                Integer subjectType = subject3.getSubjectType();
                int value = SubjectType.SHORT_TV.getValue();
                if (subjectType != null && subjectType.intValue() == value) {
                    DownloadManagerApi a12 = aVar.a();
                    Context context2 = getContext();
                    Intrinsics.f(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    FragmentActivity fragmentActivity = (FragmentActivity) context2;
                    String pageName = getPageName();
                    Group group2 = postSubjectItem.getGroup();
                    if (group2 != null) {
                        str6 = group2.getGroupId();
                    }
                    DownloadManagerApi.e0(a12, fragmentActivity, pageName, str6, postSubjectItem.getOps(), "download_subject", true, postSubjectItem.getSubject(), (String) null, (Boolean) null, 384, (Object) null);
                    return;
                }
            }
            DownloadManagerApi a13 = aVar.a();
            FragmentActivity requireActivity = requireActivity();
            Intrinsics.g(requireActivity, "requireActivity(...)");
            if (postSubjectItem != null) {
                subject = postSubjectItem.getSubject();
            } else {
                subject = null;
            }
            String pageName2 = getPageName();
            if (postSubjectItem == null || (group = postSubjectItem.getGroup()) == null) {
                str3 = null;
            } else {
                str3 = group.getGroupId();
            }
            if (postSubjectItem != null) {
                str4 = postSubjectItem.getOps();
            } else {
                str4 = null;
            }
            if (postSubjectItem == null || (subject2 = postSubjectItem.getSubject()) == null || (resourceDetector = subject2.getResourceDetector()) == null || (str5 = resourceDetector.getResourceLink()) == null) {
                str5 = "";
            }
            String str7 = str5;
            if (!(postSubjectItem == null || (user = postSubjectItem.getUser()) == null)) {
                str6 = user.getNickname();
            }
            DownloadManagerApi.M(a13, requireActivity, subject, pageName2, str3, str4, str7, (String) null, (String) null, str6, false, 704, (Object) null);
        } else if (postSubjectItem != null && (subject4 = postSubjectItem.getSubject()) != null && (subjectId = subject4.getSubjectId()) != null && (context = getContext()) != null) {
            DownloadManagerApi.z0(aVar.a(), subjectId, context, getPageName(), (String) null, 8, (Object) null);
        }
    }

    private final PostRecommendFragmentViewModel X0() {
        return (PostRecommendFragmentViewModel) this.f58488h.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit Y0(PostRecommendFragment postRecommendFragment, int i11, BiddingNativeManager biddingNativeManager) {
        int i12;
        List<Object> data;
        int i13 = i11;
        BiddingNativeManager biddingNativeManager2 = biddingNativeManager;
        Intrinsics.h(biddingNativeManager2, "current");
        if (biddingNativeManager2 != null) {
            PostSubjectItem postSubjectItem = new PostSubjectItem((String) null, (String) null, (Group) null, (Boolean) null, (Boolean) null, (Link) null, (Media) null, (String) null, (Stat) null, (Integer) null, (Subject) null, (Integer) null, (String) null, (String) null, (User) null, (String) null, (String) null, (Integer) null, (String) null, false, (Float) null, (Float) null, (String) null, (String) null, false, (List) null, false, (BiddingNativeManager) null, false, false, false, false, (CommentBean) null, -1, 1, (DefaultConstructorMarker) null);
            postSubjectItem.setNonAdDelegate(biddingNativeManager2);
            BaseQuickAdapter p02 = postRecommendFragment.p0();
            if (p02 == null || (data = p02.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data.size();
            }
            if (i13 <= i12) {
                BaseQuickAdapter p03 = postRecommendFragment.p0();
                if (p03 != null) {
                    p03.n(i13, postSubjectItem);
                }
            } else {
                BaseQuickAdapter p04 = postRecommendFragment.p0();
                if (p04 != null) {
                    p04.n(i12, postSubjectItem);
                }
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void Z0(PostRecommendFragment postRecommendFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        a.C0299a aVar = lg.a.f27369a;
        String a11 = sj.b.f63208j.a();
        a.C0299a.f(aVar, a11, "position " + i11, false, 4, (Object) null);
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof PostSubjectItem) {
            PostSubjectItem postSubjectItem = (PostSubjectItem) item;
            postRecommendFragment.g1(postSubjectItem);
            to.a aVar2 = postRecommendFragment.f58483c;
            if (aVar2 != null) {
                aVar2.b(i11, postSubjectItem);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void a1(PostRecommendFragment postRecommendFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (view.getId() == R$id.llDownload) {
            postRecommendFragment.W0(baseQuickAdapter, view, i11);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0061, code lost:
        if (r3 == null) goto L_0x0063;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit b1(com.transsion.postdetail.ui.fragment.PostRecommendFragment r4, com.transsion.moviedetailapi.bean.PostSubjectBean r5) {
        /*
            r0 = 0
            if (r5 == 0) goto L_0x0014
            com.transsion.moviedetailapi.bean.Pager r1 = r5.getPager()
            if (r1 == 0) goto L_0x0014
            java.lang.Boolean r1 = r1.getHasMore()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r2)
            goto L_0x0015
        L_0x0014:
            r1 = r0
        L_0x0015:
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x001c
            com.transsion.baseui.fragment.BaseListFragment.D0(r4, r0, r2, r3)
        L_0x001c:
            if (r5 == 0) goto L_0x0063
            java.util.List r5 = r5.getItems()
            if (r5 == 0) goto L_0x0063
            boolean r1 = r5.isEmpty()
            if (r1 == 0) goto L_0x0039
            com.transsion.baseui.fragment.BaseListFragment.D0(r4, r0, r2, r3)
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L_0x0036
            com.transsion.baseui.fragment.PageStatusFragment.showEmptyView$default(r4, r0, r2, r3)
        L_0x0036:
            kotlin.Unit r4 = kotlin.Unit.f74408a
            return r4
        L_0x0039:
            com.chad.library.adapter.base.BaseQuickAdapter r0 = r4.p0()
            if (r0 == 0) goto L_0x0044
            java.util.Collection r5 = (java.util.Collection) r5
            r0.q(r5)
        L_0x0044:
            g4.a r5 = r4.getMViewBinding()
            bk.b r5 = (bk.b) r5
            if (r5 == 0) goto L_0x0061
            androidx.constraintlayout.widget.ConstraintLayout r5 = r5.getRoot()
            if (r5 == 0) goto L_0x0061
            com.transsion.postdetail.ui.fragment.t3 r0 = new com.transsion.postdetail.ui.fragment.t3
            r0.<init>(r4)
            r1 = 300(0x12c, double:1.48E-321)
            boolean r5 = r5.postDelayed(r0, r1)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r5)
        L_0x0061:
            if (r3 != 0) goto L_0x0068
        L_0x0063:
            r4.N0()
            kotlin.Unit r4 = kotlin.Unit.f74408a
        L_0x0068:
            kotlin.Unit r4 = kotlin.Unit.f74408a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.fragment.PostRecommendFragment.b1(com.transsion.postdetail.ui.fragment.PostRecommendFragment, com.transsion.moviedetailapi.bean.PostSubjectBean):kotlin.Unit");
    }

    /* access modifiers changed from: private */
    public static final void c1(PostRecommendFragment postRecommendFragment) {
        postRecommendFragment.B0();
    }

    /* access modifiers changed from: private */
    public static final PostRecommendFragmentViewModel d1() {
        return new PostRecommendFragmentViewModel();
    }

    private final void e1() {
        AppCompatActivity appCompatActivity;
        Context context = getContext();
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        AppCompatActivity appCompatActivity2 = appCompatActivity;
        if (appCompatActivity2 != null) {
            o3 o3Var = new o3(this);
            String name = AddToDownloadEvent.class.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(appCompatActivity2, name, Lifecycle.State.CREATED, y0.c().d(), false, o3Var);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit f1(PostRecommendFragment postRecommendFragment, AddToDownloadEvent addToDownloadEvent) {
        BaseQuickAdapter p02;
        List<Object> data;
        String str;
        Intrinsics.h(addToDownloadEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            BaseQuickAdapter p03 = postRecommendFragment.p0();
            int i11 = -1;
            if (p03 != null && (data = p03.getData()) != null) {
                Iterator<Object> it = data.iterator();
                int i12 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Subject subject = ((PostSubjectItem) it.next()).getSubject();
                    if (subject != null) {
                        str = subject.getSubjectId();
                    } else {
                        str = null;
                    }
                    if (Intrinsics.c(str, addToDownloadEvent.getSubjectId())) {
                        i11 = i12;
                        break;
                    }
                    i12++;
                }
            }
            if (i11 >= 0 && (p02 = postRecommendFragment.p0()) != null) {
                p02.notifyItemChanged(i11 + 1);
            }
        } catch (Exception unused) {
            a.C0299a.g(lg.a.f27369a, " callback change data fail", false, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    private final void g1(PostSubjectItem postSubjectItem) {
        String str;
        String str2;
        String str3;
        if (m.f34545a.e()) {
            IPostDetailApi iPostDetailApi = (IPostDetailApi) TheRouter.d(IPostDetailApi.class, new Object[0]);
            if (iPostDetailApi != null) {
                iPostDetailApi.i(postSubjectItem);
            }
            Media media = postSubjectItem.getMedia();
            if (media != null) {
                str = media.getMediaType();
            } else {
                str = null;
            }
            if (Intrinsics.c(str, MediaType.VIDEO.getValue())) {
                str2 = "/post/detailVideo";
            } else {
                str2 = "/post/detail";
            }
            Navigator K = TheRouter.c(str2).K(WebConstants.PAGE_FROM, getPageName()).K("id", postSubjectItem.getPostId()).K("item_type", postSubjectItem.getItemType());
            Media media2 = postSubjectItem.getMedia();
            if (media2 != null) {
                str3 = media2.getMediaType();
            } else {
                str3 = null;
            }
            Navigator.x(K.K("media_type", str3).z("from_comment", false), requireContext(), (bg.c) null, 2, (Object) null);
            return;
        }
        uh.b.f35468a.d(R$string.no_network_tips);
    }

    private final String getPageName() {
        return "post_detail_recommend";
    }

    private final void initAd() {
        RecyclerView recyclerView;
        BiddingListManager biddingListManager = new BiddingListManager();
        this.f58489i = biddingListManager;
        bk.b bVar = (bk.b) getMViewBinding();
        if (bVar != null) {
            recyclerView = bVar.f50317d;
        } else {
            recyclerView = null;
        }
        biddingListManager.F(recyclerView);
        BiddingListManager biddingListManager2 = this.f58489i;
        if (biddingListManager2 != null) {
            biddingListManager2.A(v.a(this));
        }
        BiddingListManager biddingListManager3 = this.f58489i;
        if (biddingListManager3 != null) {
            biddingListManager3.G("PostDetailRecommendScene");
        }
        BiddingListManager biddingListManager4 = this.f58489i;
        if (biddingListManager4 != null) {
            biddingListManager4.z(new q3(this));
        }
    }

    private final void initExposureHelper() {
        bk.b bVar;
        RecyclerView recyclerView;
        this.f58483c = new to.a("post_recommend", this.f58487g);
        sj.b bVar2 = new sj.b(0.6f, new b(this), false, 4, (DefaultConstructorMarker) null);
        this.f58482b = bVar2;
        bVar2.n(2);
        sj.b bVar3 = this.f58482b;
        if (bVar3 != null && (bVar = (bk.b) getMViewBinding()) != null && (recyclerView = bVar.f50317d) != null) {
            recyclerView.addOnScrollListener(bVar3);
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        super.initListener();
        e1();
    }

    public void initViewData() {
        super.initViewData();
        n0();
        u0();
        initAd();
    }

    public void initViewModel() {
        X0().h().j(this, new c(new n3(this)));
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

    public void loadDefaultData() {
        X0().g(this.f58487g, this.f58484d, this.f58485e, this.f58486f);
        this.f58485e++;
    }

    public void loadMore() {
        loadDefaultData();
    }

    public BaseQuickAdapter m0() {
        return new f(new ArrayList(), this.f58482b);
    }

    public void onCreate(Bundle bundle) {
        Object obj;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            try {
                Result.Companion companion = Result.Companion;
                String string = arguments.getString("post_subject_id");
                if (string == null) {
                    string = "";
                }
                this.f58487g = string;
                obj = Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            Result.m0boximpl(obj);
        }
        initExposureHelper();
    }

    public void onDestroy() {
        super.onDestroy();
        BiddingListManager biddingListManager = this.f58489i;
        if (biddingListManager != null) {
            biddingListManager.o();
        }
    }

    public void onPause() {
        super.onPause();
        sj.b bVar = this.f58482b;
        if (bVar != null) {
            bVar.f();
        }
    }

    public void retryLoadData() {
        F0();
    }

    public String s0() {
        return "";
    }

    public void x0() {
        RecyclerView recyclerView;
        super.x0();
        BaseQuickAdapter p02 = p0();
        if (p02 != null) {
            View inflate = LayoutInflater.from(requireActivity()).inflate(R$layout.item_provider_post_recommend_for_you, (ViewGroup) null);
            Intrinsics.e(inflate);
            BaseQuickAdapter.y(p02, inflate, 0, 0, 6, (Object) null);
            p02.X0(R$layout.item_recommend_empty_layout);
            p02.w1(new r3(this));
            p02.l(R$id.llDownload);
            p02.s1(new s3(this));
        }
        bk.b bVar = (bk.b) getMViewBinding();
        if (bVar != null && (recyclerView = bVar.f50317d) != null) {
            recyclerView.addItemDecoration(new i(a0.a(16.0f), 0, 2, (DefaultConstructorMarker) null));
        }
    }

    public void G0() {
    }

    public void lazyLoadData() {
    }
}
