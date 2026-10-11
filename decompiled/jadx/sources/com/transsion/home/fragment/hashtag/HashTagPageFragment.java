package com.transsion.home.fragment.hashtag;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.o;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tn.lib.view.NoNetworkBigView;
import com.tn.lib.view.r;
import com.tn.lib.widget.R$string;
import com.tn.lib.widget.TnTextView;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.home.R$id;
import com.transsion.home.adapter.hashtag.a;
import com.transsion.home.bean.RefreshBaseDto;
import com.transsion.home.fragment.hashtag.m;
import com.transsion.home.hashtag.HashTagViewModel;
import com.transsion.home.hashtag.model.HashTagItem;
import com.transsion.home.hashtag.model.HashTagItemType;
import com.transsion.home.view.layoutmanager.OffsetGridLayoutManager;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import com.transsion.web.api.WebConstants;
import gl.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import nh.m;

@SourceDebugExtension
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 P2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002#'B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J+\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u0004R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001b\u0010+\u001a\u00020&8BX\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00103\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00101R\u0016\u00107\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00101R\u0016\u0010:\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R$\u0010F\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0018\u0010I\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010K\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010HR\u0016\u0010O\u001a\u00020;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010=¨\u0006Q"}, d2 = {"Lcom/transsion/home/fragment/hashtag/HashTagPageFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lgl/q;", "<init>", "()V", "", "z0", "showLoadingView", "v0", "G0", "J0", "u0", "r0", "L0", "", "tabId", "", "loadDuration", "ops", "E0", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "s0", "(Landroid/view/LayoutInflater;)Lgl/q;", "lazyLoadData", "onResume", "onPause", "Lcom/transsion/home/adapter/hashtag/a;", "a", "Lcom/transsion/home/adapter/hashtag/a;", "adapter", "Lcom/transsion/home/hashtag/HashTagViewModel;", "b", "Lkotlin/Lazy;", "t0", "()Lcom/transsion/home/hashtag/HashTagViewModel;", "viewModel", "", "c", "I", "spanCount", "d", "Ljava/lang/String;", "e", "fromOptId", "f", "ugcVideoId", "g", "hashtagTitle", "h", "J", "firstLoadStartTimeMillis", "", "i", "Z", "hasRecordedFirstLoadDuration", "Lcom/transsion/home/fragment/hashtag/HashTagPageFragment$b;", "j", "Lcom/transsion/home/fragment/hashtag/HashTagPageFragment$b;", "getLoadDurationCallback", "()Lcom/transsion/home/fragment/hashtag/HashTagPageFragment$b;", "F0", "(Lcom/transsion/home/fragment/hashtag/HashTagPageFragment$b;)V", "loadDurationCallback", "k", "Landroid/view/View;", "skeletonScreenView", "l", "mNoNetworkView", "m", "mNoResultView", "n", "tagsFullyInvisible", "o", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class HashTagPageFragment extends BaseFragment<q> {

    /* renamed from: o  reason: collision with root package name */
    public static final a f54169o = new a((DefaultConstructorMarker) null);

    /* renamed from: p  reason: collision with root package name */
    public static final int f54170p = 8;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public com.transsion.home.adapter.hashtag.a f54171a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f54172b = FragmentViewModelLazyKt.a(this, Reflection.b(HashTagViewModel.class), new HashTagPageFragment$special$$inlined$activityViewModels$default$1(this), new HashTagPageFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: c  reason: collision with root package name */
    private int f54173c = 2;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public String f54174d = "";
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public String f54175e = "";

    /* renamed from: f  reason: collision with root package name */
    private String f54176f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public String f54177g = "";

    /* renamed from: h  reason: collision with root package name */
    private long f54178h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f54179i;

    /* renamed from: j  reason: collision with root package name */
    private b f54180j;

    /* renamed from: k  reason: collision with root package name */
    private View f54181k;

    /* renamed from: l  reason: collision with root package name */
    private View f54182l;

    /* renamed from: m  reason: collision with root package name */
    private View f54183m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f54184n;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HashTagPageFragment a(String str, String str2, String str3, String str4) {
            Intrinsics.h(str, "tabId");
            Intrinsics.h(str3, "hashtagTitle");
            HashTagPageFragment hashTagPageFragment = new HashTagPageFragment();
            Bundle bundle = new Bundle();
            bundle.putString("arg_tab_id", str);
            bundle.putString("ugc_video_id", str4);
            bundle.putString("fromOptId", str2);
            bundle.putString("hashtag_title", str3);
            hashTagPageFragment.setArguments(bundle);
            return hashTagPageFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public interface b {
        void a(String str, Long l11, String str2);
    }

    /* compiled from: source */
    public static final class c implements hl.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ HashTagPageFragment f54185a;

        c(HashTagPageFragment hashTagPageFragment) {
            this.f54185a = hashTagPageFragment;
        }

        public void a(int i11, long j11, View view) {
            int size;
            HashTagItem hashTagItem;
            UGCVideo ugcVideo;
            List<UGCVideoHashTag> list;
            List list2;
            String str;
            com.transsion.home.adapter.hashtag.a m02 = this.f54185a.f54171a;
            if (m02 != null && (size = m02.getData().size()) > 0) {
                int i12 = 0;
                if (m02.getItemViewType(0) == HashTagItemType.TAGS.ordinal()) {
                    i12 = 1;
                }
                int i13 = i11 - i12;
                if (i13 >= 0 && i13 < size - i12 && (hashTagItem = (HashTagItem) CollectionsKt.l0(m02.getData(), i13)) != null && (ugcVideo = hashTagItem.getUgcVideo()) != null) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("browse_duration", String.valueOf(j11));
                    hashMap.put("module_name", WebConstants.FIELD_ITEM);
                    HashTagItem hashTagItem2 = (HashTagItem) CollectionsKt.k0(m02.getData());
                    if (hashTagItem2 != null) {
                        list = hashTagItem2.getSelectedTags();
                    } else {
                        list = null;
                    }
                    if (list != null) {
                        list2 = new ArrayList();
                        for (UGCVideoHashTag tag : list) {
                            String tag2 = tag.getTag();
                            if (tag2 != null) {
                                list2.add(tag2);
                            }
                        }
                    } else {
                        list2 = CollectionsKt.l();
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("sort", this.f54185a.f54174d);
                    linkedHashMap.put("selected_tags", list2);
                    hashMap.put("rank_category", o.j(linkedHashMap));
                    hashMap.put("from_opt_id", this.f54185a.f54175e);
                    hashMap.put(CampaignEx.JSON_KEY_TITLE, this.f54185a.f54177g);
                    UGCVideoBelongToCollection belongToCollection = ugcVideo.getBelongToCollection();
                    if (belongToCollection == null || (str = belongToCollection.getCollectionId()) == null) {
                        str = "";
                    }
                    hashMap.put("belong_to_collection_id", str);
                    hashMap.put("content_id", String.valueOf(ugcVideo.getUgcVideoId()));
                    hashMap.put("refer_subject_id", String.valueOf(ugcVideo.getSubjectId()));
                    hashMap.put("content_type", "ugc_video");
                    hashMap.put(RequestParameters.POSITION, String.valueOf(i13));
                    hashMap.put("ops", String.valueOf(ugcVideo.getOps()));
                    com.transsion.baselib.helper.a.f52514a.e("/home/hashtag", hashMap);
                }
            }
        }
    }

    /* compiled from: source */
    public static final class d implements a.C0677a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ HashTagPageFragment f54186a;

        d(HashTagPageFragment hashTagPageFragment) {
            this.f54186a = hashTagPageFragment;
        }

        public void a(UGCVideo uGCVideo, int i11) {
            String str;
            Intrinsics.h(uGCVideo, "uGCVideo");
            ov.c.i(uGCVideo, (Integer) null, (String) null, 3, (Object) null);
            HashMap hashMap = new HashMap();
            hashMap.put("module_name", WebConstants.FIELD_ITEM);
            hashMap.put("rank_category", WebConstants.FIELD_ITEM);
            hashMap.put("from_opt_id", this.f54186a.f54175e);
            UGCVideoBelongToCollection belongToCollection = uGCVideo.getBelongToCollection();
            String str2 = "";
            if (belongToCollection == null || (str = belongToCollection.getCollectionId()) == null) {
                str = str2;
            }
            hashMap.put("belong_to_collection_id", str);
            String ugcVideoId = uGCVideo.getUgcVideoId();
            if (ugcVideoId == null) {
                ugcVideoId = str2;
            }
            hashMap.put("content_id", ugcVideoId);
            String subjectId = uGCVideo.getSubjectId();
            if (subjectId == null) {
                subjectId = str2;
            }
            hashMap.put("refer_subject_id", subjectId);
            hashMap.put("content_type", "ugc_video");
            hashMap.put(RequestParameters.POSITION, String.valueOf(i11));
            String ops = uGCVideo.getOps();
            if (ops != null) {
                str2 = ops;
            }
            hashMap.put("ops", str2);
            com.transsion.baselib.helper.a.f52514a.f("/home/hashtag", hashMap);
        }

        public void b(UGCVideoHashTag uGCVideoHashTag) {
            List<Object> data;
            HashTagItem hashTagItem;
            UGCVideo ugcVideo;
            String ops;
            Intrinsics.h(uGCVideoHashTag, "tag");
            this.f54186a.t0().x(uGCVideoHashTag);
            HashMap hashMap = new HashMap();
            hashMap.put("module_name", WebConstants.FIELD_ITEM);
            hashMap.put("rank_category", "btn");
            hashMap.put("from_opt_id", this.f54186a.f54175e);
            String tag = uGCVideoHashTag.getTag();
            String str = "";
            if (tag == null) {
                tag = str;
            }
            hashMap.put("click_tag", tag);
            String tagType = uGCVideoHashTag.getTagType();
            if (tagType == null) {
                tagType = str;
            }
            hashMap.put("click_tag_type", tagType);
            com.transsion.home.adapter.hashtag.a m02 = this.f54186a.f54171a;
            if (!(m02 == null || (data = m02.getData()) == null || (hashTagItem = (HashTagItem) CollectionsKt.k0(data)) == null || (ugcVideo = hashTagItem.getUgcVideo()) == null || (ops = ugcVideo.getOps()) == null)) {
                str = ops;
            }
            hashMap.put("ops", str);
            com.transsion.baselib.helper.a.f52514a.f("/home/hashtag", hashMap);
        }
    }

    /* compiled from: source */
    public static final class e extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ HashTagPageFragment f54187a;

        e(HashTagPageFragment hashTagPageFragment) {
            this.f54187a = hashTagPageFragment;
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            Intrinsics.h(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i11, i12);
            this.f54187a.r0();
        }
    }

    /* compiled from: source */
    public static final class f extends GridLayoutManager.c {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ RecyclerView f54188e;

        f(RecyclerView recyclerView) {
            this.f54188e = recyclerView;
        }

        public int f(int i11) {
            Integer num;
            RecyclerView.Adapter adapter = this.f54188e.getAdapter();
            if (adapter != null) {
                num = Integer.valueOf(adapter.getItemViewType(i11));
            } else {
                num = null;
            }
            int ordinal = HashTagItemType.TAGS.ordinal();
            if (num != null && num.intValue() == ordinal) {
                return 2;
            }
            return 1;
        }
    }

    /* access modifiers changed from: private */
    public static final Unit A0(HashTagPageFragment hashTagPageFragment, RefreshBaseDto refreshBaseDto) {
        Boolean bool;
        Integer num;
        String str;
        com.transsion.home.adapter.hashtag.a aVar;
        r6.f h02;
        r6.f h03;
        q qVar;
        RecyclerView recyclerView;
        Long l11;
        String str2;
        RecyclerView recyclerView2;
        UGCVideo ugcVideo;
        List<Object> data;
        SwipeRefreshLayout swipeRefreshLayout;
        q qVar2;
        SwipeRefreshLayout swipeRefreshLayout2;
        List<Object> data2;
        r6.f h04;
        com.transsion.home.adapter.hashtag.a aVar2;
        r6.f h05;
        SwipeRefreshLayout swipeRefreshLayout3;
        q qVar3;
        SwipeRefreshLayout swipeRefreshLayout4;
        SwipeRefreshLayout swipeRefreshLayout5;
        List list;
        a.C0299a aVar3 = lg.a.f27369a;
        String str3 = hashTagPageFragment.f54174d;
        if (refreshBaseDto != null) {
            bool = Boolean.valueOf(refreshBaseDto.isRefresh());
        } else {
            bool = null;
        }
        if (refreshBaseDto == null || (list = (List) refreshBaseDto.getData()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(list.size());
        }
        if (refreshBaseDto != null) {
            str = refreshBaseDto.getCode();
        } else {
            str = null;
        }
        a.C0299a.f(aVar3, "HashTagPageFragment", "observe data: filterId=" + str3 + ", isRefresh=" + bool + ", dataSize=" + num + ", code=" + str, false, 4, (Object) null);
        q qVar4 = (q) hashTagPageFragment.getMViewBinding();
        if (!(qVar4 == null || (swipeRefreshLayout5 = qVar4.f61512f) == null)) {
            swipeRefreshLayout5.setRefreshing(false);
        }
        if (refreshBaseDto == null) {
            return Unit.f74408a;
        }
        if (!Intrinsics.c(refreshBaseDto.getCode(), "0")) {
            if (refreshBaseDto.isRefresh()) {
                q qVar5 = (q) hashTagPageFragment.getMViewBinding();
                if (!(qVar5 == null || (swipeRefreshLayout3 = qVar5.f61512f) == null || !swipeRefreshLayout3.isRefreshing() || (qVar3 = (q) hashTagPageFragment.getMViewBinding()) == null || (swipeRefreshLayout4 = qVar3.f61512f) == null)) {
                    swipeRefreshLayout4.setRefreshing(false);
                }
            } else {
                com.transsion.home.adapter.hashtag.a aVar4 = hashTagPageFragment.f54171a;
                if (!(aVar4 == null || (h04 = aVar4.h0()) == null || !h04.r() || (aVar2 = hashTagPageFragment.f54171a) == null || (h05 = aVar2.h0()) == null)) {
                    h05.v();
                }
            }
            com.transsion.home.adapter.hashtag.a aVar5 = hashTagPageFragment.f54171a;
            if (aVar5 == null || (data2 = aVar5.getData()) == null || data2.size() != 0) {
                if (!m.f34545a.e()) {
                    uh.b.f35468a.d(R$string.no_network_toast);
                } else {
                    uh.b.f35468a.d(com.transsnet.downloader.R$string.str_ad_video_error_tips);
                }
                return Unit.f74408a;
            }
            if (!m.f34545a.e()) {
                hashTagPageFragment.G0();
            } else {
                hashTagPageFragment.J0();
            }
            return Unit.f74408a;
        }
        List list2 = (List) refreshBaseDto.getData();
        if (list2 != null) {
            if (refreshBaseDto.isRefresh()) {
                q qVar6 = (q) hashTagPageFragment.getMViewBinding();
                if (!(qVar6 == null || (swipeRefreshLayout = qVar6.f61512f) == null || !swipeRefreshLayout.isRefreshing() || (qVar2 = (q) hashTagPageFragment.getMViewBinding()) == null || (swipeRefreshLayout2 = qVar2.f61512f) == null)) {
                    swipeRefreshLayout2.setRefreshing(false);
                }
                com.transsion.home.adapter.hashtag.a aVar6 = hashTagPageFragment.f54171a;
                if (aVar6 == null || (data = aVar6.getData()) == null || !data.isEmpty() || hashTagPageFragment.f54179i || hashTagPageFragment.f54178h <= 0) {
                    l11 = null;
                } else {
                    l11 = Long.valueOf(System.currentTimeMillis() - hashTagPageFragment.f54178h);
                    hashTagPageFragment.f54179i = true;
                }
                String str4 = hashTagPageFragment.f54174d;
                HashTagItem hashTagItem = (HashTagItem) CollectionsKt.k0(list2);
                if (hashTagItem == null || (ugcVideo = hashTagItem.getUgcVideo()) == null || (str2 = ugcVideo.getOps()) == null) {
                    str2 = "";
                }
                hashTagPageFragment.E0(str4, l11, str2);
                com.transsion.home.adapter.hashtag.a aVar7 = hashTagPageFragment.f54171a;
                if (aVar7 != null) {
                    aVar7.n1(list2);
                }
                if (list2.isEmpty()) {
                    hashTagPageFragment.J0();
                } else {
                    hashTagPageFragment.u0();
                }
                q qVar7 = (q) hashTagPageFragment.getMViewBinding();
                if (!(qVar7 == null || (recyclerView2 = qVar7.f61511e) == null)) {
                    recyclerView2.post(new i(hashTagPageFragment));
                }
            } else {
                Collection collection = list2;
                if (!collection.isEmpty()) {
                    com.transsion.home.adapter.hashtag.a aVar8 = hashTagPageFragment.f54171a;
                    if (aVar8 != null) {
                        aVar8.q(collection);
                    }
                    hashTagPageFragment.u0();
                }
                com.transsion.home.adapter.hashtag.a aVar9 = hashTagPageFragment.f54171a;
                if (!(aVar9 == null || (h03 = aVar9.h0()) == null || !h03.r() || (qVar = (q) hashTagPageFragment.getMViewBinding()) == null || (recyclerView = qVar.f61511e) == null)) {
                    recyclerView.postDelayed(new j(hashTagPageFragment), 300);
                }
            }
            if (!(hashTagPageFragment.t0().q(hashTagPageFragment.f54174d) || (aVar = hashTagPageFragment.f54171a) == null || (h02 = aVar.h0()) == null)) {
                r6.f.u(h02, false, 1, (Object) null);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void B0(HashTagPageFragment hashTagPageFragment) {
        hashTagPageFragment.r0();
    }

    /* access modifiers changed from: private */
    public static final void C0(HashTagPageFragment hashTagPageFragment) {
        r6.f h02;
        com.transsion.home.adapter.hashtag.a aVar = hashTagPageFragment.f54171a;
        if (aVar != null && (h02 = aVar.h0()) != null) {
            h02.s();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit D0(HashTagPageFragment hashTagPageFragment, Boolean bool) {
        if (Intrinsics.c(bool, Boolean.TRUE)) {
            hashTagPageFragment.showLoadingView();
        } else {
            hashTagPageFragment.v0();
        }
        return Unit.f74408a;
    }

    private final void E0(String str, Long l11, String str2) {
        b bVar = this.f54180j;
        if (bVar != null) {
            bVar.a(str, l11, str2);
        }
    }

    private final void G0() {
        View view;
        ViewStub viewStub;
        a.C0299a.f(lg.a.f27369a, "HashTagPageFragment", "showNoNetworkView", false, 4, (Object) null);
        if (this.f54182l == null) {
            q qVar = (q) getMViewBinding();
            if (qVar == null || (viewStub = qVar.f61509c) == null) {
                view = null;
            } else {
                view = viewStub.inflate();
            }
            this.f54182l = view;
        }
        View view2 = this.f54182l;
        if (view2 != null) {
            jg.c.k(view2);
            NoNetworkBigView noNetworkBigView = (NoNetworkBigView) view2.findViewById(R$id.state_view);
            if (noNetworkBigView != null) {
                NoNetworkBigView.showTitle$default(noNetworkBigView, false, (String) null, 2, (Object) null);
                noNetworkBigView.retry(new k(noNetworkBigView, this));
                noNetworkBigView.goToSetting(new l());
            }
            r.a("home_hashtag_page");
        }
        View view3 = this.f54181k;
        if (view3 != null) {
            jg.c.g(view3);
        }
        View view4 = this.f54183m;
        if (view4 != null) {
            jg.c.g(view4);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit H0(NoNetworkBigView noNetworkBigView, HashTagPageFragment hashTagPageFragment) {
        jg.c.g(noNetworkBigView);
        hashTagPageFragment.t0().A(hashTagPageFragment.f54174d);
        r.b("home_hashtag_page");
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit I0() {
        r.c("home_hashtag_page");
        return Unit.f74408a;
    }

    private final void J0() {
        View view;
        ViewStub viewStub;
        a.C0299a.f(lg.a.f27369a, "HashTagPageFragment", "showNoResultView", false, 4, (Object) null);
        if (this.f54183m == null) {
            q qVar = (q) getMViewBinding();
            if (qVar == null || (viewStub = qVar.f61510d) == null) {
                view = null;
            } else {
                view = viewStub.inflate();
            }
            this.f54183m = view;
        }
        View view2 = this.f54183m;
        if (view2 != null) {
            jg.c.k(view2);
            TextView textView = (TextView) view2.findViewById(R$id.tv_no_result);
            if (textView != null) {
                textView.setText(getString(com.transsion.home.R$string.no_filter_result));
            }
            View findViewById = view2.findViewById(R$id.tv_reset);
            if (findViewById != null) {
                findViewById.setOnClickListener(new c(view2, this));
            }
        }
        View view3 = this.f54181k;
        if (view3 != null) {
            jg.c.g(view3);
        }
        View view4 = this.f54182l;
        if (view4 != null) {
            jg.c.g(view4);
        }
    }

    /* access modifiers changed from: private */
    public static final void K0(View view, HashTagPageFragment hashTagPageFragment, View view2) {
        jg.c.g(view);
        hashTagPageFragment.t0().A(hashTagPageFragment.f54174d);
    }

    private final void L0() {
        List<UGCVideoHashTag> list;
        TnTextView tnTextView;
        TnTextView tnTextView2;
        com.transsion.home.adapter.hashtag.a aVar = this.f54171a;
        if (aVar != null && !aVar.getData().isEmpty() && aVar.getItemViewType(0) == HashTagItemType.TAGS.ordinal()) {
            HashTagItem hashTagItem = (HashTagItem) CollectionsKt.k0(aVar.getData());
            if (hashTagItem != null) {
                list = hashTagItem.getSelectedTags();
            } else {
                list = null;
            }
            Collection collection = list;
            if (collection == null || collection.isEmpty()) {
                q qVar = (q) getMViewBinding();
                if (qVar != null && (tnTextView = qVar.f61513g) != null) {
                    jg.c.g(tnTextView);
                    return;
                }
                return;
            }
            String s02 = CollectionsKt.s0(list, " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new h(), 30, (Object) null);
            a.C0299a aVar2 = lg.a.f27369a;
            a.C0299a.f(aVar2, "HashTagPageFragment", "showSelectedTagsBar: tagsText=" + s02, false, 4, (Object) null);
            q qVar2 = (q) getMViewBinding();
            if (qVar2 != null && (tnTextView2 = qVar2.f61513g) != null) {
                tnTextView2.setText(s02);
                jg.c.k(tnTextView2);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final CharSequence M0(UGCVideoHashTag uGCVideoHashTag) {
        Intrinsics.h(uGCVideoHashTag, "it");
        String title = uGCVideoHashTag.getTitle();
        if (title != null) {
            return title;
        }
        String tag = uGCVideoHashTag.getTag();
        if (tag != null) {
            return tag;
        }
        return "";
    }

    /* access modifiers changed from: private */
    public final void r0() {
        RecyclerView.m mVar;
        com.transsion.home.adapter.hashtag.a aVar;
        TnTextView tnTextView;
        TnTextView tnTextView2;
        RecyclerView recyclerView;
        q qVar = (q) getMViewBinding();
        GridLayoutManager gridLayoutManager = null;
        if (qVar == null || (recyclerView = qVar.f61511e) == null) {
            mVar = null;
        } else {
            mVar = recyclerView.getLayoutManager();
        }
        if (mVar instanceof GridLayoutManager) {
            gridLayoutManager = (GridLayoutManager) mVar;
        }
        if (gridLayoutManager != null && (aVar = this.f54171a) != null) {
            boolean z10 = false;
            if (aVar.getData().isEmpty() || aVar.getItemViewType(0) != HashTagItemType.TAGS.ordinal()) {
                q qVar2 = (q) getMViewBinding();
                if (!(qVar2 == null || (tnTextView = qVar2.f61513g) == null)) {
                    jg.c.g(tnTextView);
                }
                this.f54184n = false;
                return;
            }
            if (gridLayoutManager.findFirstVisibleItemPosition() > 0) {
                z10 = true;
            }
            if (z10 != this.f54184n) {
                this.f54184n = z10;
                if (z10) {
                    L0();
                    return;
                }
                q qVar3 = (q) getMViewBinding();
                if (qVar3 != null && (tnTextView2 = qVar3.f61513g) != null) {
                    jg.c.g(tnTextView2);
                }
            }
        }
    }

    private final void showLoadingView() {
        List<Object> data;
        View view;
        View view2;
        ViewStub viewStub;
        a.C0299a.f(lg.a.f27369a, "HashTagPageFragment", "showLoadingView", false, 4, (Object) null);
        if (this.f54181k == null) {
            q qVar = (q) getMViewBinding();
            if (qVar == null || (viewStub = qVar.f61508b) == null) {
                view2 = null;
            } else {
                view2 = viewStub.inflate();
            }
            this.f54181k = view2;
        }
        com.transsion.home.adapter.hashtag.a aVar = this.f54171a;
        if (!(aVar == null || (data = aVar.getData()) == null || !data.isEmpty() || (view = this.f54181k) == null)) {
            jg.c.k(view);
        }
        if (!this.f54179i && this.f54178h == 0) {
            this.f54178h = System.currentTimeMillis();
        }
        View view3 = this.f54182l;
        if (view3 != null) {
            jg.c.g(view3);
        }
        View view4 = this.f54183m;
        if (view4 != null) {
            jg.c.g(view4);
        }
        View view5 = this.f54183m;
        if (view5 != null) {
            jg.c.g(view5);
        }
    }

    /* access modifiers changed from: private */
    public final HashTagViewModel t0() {
        return (HashTagViewModel) this.f54172b.getValue();
    }

    private final void u0() {
        View view = this.f54181k;
        if (view != null) {
            jg.c.g(view);
        }
        View view2 = this.f54182l;
        if (view2 != null) {
            jg.c.g(view2);
        }
        View view3 = this.f54183m;
        if (view3 != null) {
            jg.c.g(view3);
        }
    }

    private final void v0() {
        View view = this.f54181k;
        if (view != null) {
            jg.c.g(view);
        }
    }

    /* access modifiers changed from: private */
    public static final void w0(HashTagPageFragment hashTagPageFragment) {
        RecyclerView recyclerView;
        if (m.f34545a.e()) {
            hashTagPageFragment.t0().u(hashTagPageFragment.f54174d);
            return;
        }
        uh.b.f35468a.d(R$string.no_network_toast);
        q qVar = (q) hashTagPageFragment.getMViewBinding();
        if (qVar != null && (recyclerView = qVar.f61511e) != null) {
            recyclerView.postDelayed(new g(hashTagPageFragment), 500);
        }
    }

    /* access modifiers changed from: private */
    public static final void x0(HashTagPageFragment hashTagPageFragment) {
        r6.f h02;
        com.transsion.home.adapter.hashtag.a aVar = hashTagPageFragment.f54171a;
        if (aVar != null && (h02 = aVar.h0()) != null) {
            h02.v();
        }
    }

    /* access modifiers changed from: private */
    public static final void y0(HashTagPageFragment hashTagPageFragment) {
        hashTagPageFragment.u0();
        hl.b a11 = m.f54224a;
        if (a11 != null) {
            a11.e();
        }
        hashTagPageFragment.t0().A(hashTagPageFragment.f54174d);
    }

    private final void z0() {
        t0().s(this.f54174d).j(getViewLifecycleOwner(), new m.a(new e(this)));
        t0().v(this.f54174d).j(getViewLifecycleOwner(), new m.a(new f(this)));
    }

    public final void F0(b bVar) {
        this.f54180j = bVar;
    }

    public void initView(View view, Bundle bundle) {
        String str;
        String str2;
        String str3;
        SwipeRefreshLayout swipeRefreshLayout;
        SwipeRefreshLayout swipeRefreshLayout2;
        RecyclerView recyclerView;
        r6.f h02;
        r6.f h03;
        r6.f h04;
        String string;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Bundle arguments = getArguments();
        String str4 = "";
        if (arguments == null || (str = arguments.getString("arg_tab_id")) == null) {
            str = str4;
        }
        this.f54174d = str;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (str2 = arguments2.getString("fromOptId")) == null) {
            str2 = str4;
        }
        this.f54175e = str2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            str3 = arguments3.getString("ugc_video_id");
        } else {
            str3 = null;
        }
        this.f54176f = str3;
        Bundle arguments4 = getArguments();
        if (!(arguments4 == null || (string = arguments4.getString("hashtag_title")) == null)) {
            str4 = string;
        }
        this.f54177g = str4;
        a.C0299a aVar = lg.a.f27369a;
        String str5 = this.f54174d;
        a.C0299a.f(aVar, "HashTagPageFragment", "initView: filterId=" + str5, false, 4, (Object) null);
        q qVar = (q) getMViewBinding();
        if (!(qVar == null || (recyclerView = qVar.f61511e) == null)) {
            OffsetGridLayoutManager offsetGridLayoutManager = new OffsetGridLayoutManager(recyclerView.getContext(), this.f54173c, 1, false);
            offsetGridLayoutManager.d0(new f(recyclerView));
            recyclerView.setLayoutManager(offsetGridLayoutManager);
            hl.b bVar = new hl.b(0.6f, new c(this), false, 4, (DefaultConstructorMarker) null);
            bVar.l(2);
            m.f54224a = bVar;
            hl.b a11 = m.f54224a;
            Intrinsics.e(a11);
            recyclerView.addOnScrollListener(a11);
            com.transsion.home.adapter.hashtag.a aVar2 = new com.transsion.home.adapter.hashtag.a(new d(this), m.f54224a);
            this.f54171a = aVar2;
            recyclerView.setAdapter(aVar2);
            com.transsion.home.adapter.hashtag.a aVar3 = this.f54171a;
            if (!(aVar3 == null || (h04 = aVar3.h0()) == null)) {
                h04.z(true);
            }
            com.transsion.home.adapter.hashtag.a aVar4 = this.f54171a;
            if (!(aVar4 == null || (h03 = aVar4.h0()) == null)) {
                h03.y(true);
            }
            com.transsion.home.adapter.hashtag.a aVar5 = this.f54171a;
            if (!(aVar5 == null || (h02 = aVar5.h0()) == null)) {
                h02.D(new b(this));
            }
            if (recyclerView.getItemDecorationCount() < 1) {
                recyclerView.addItemDecoration(new a(a0.a(0.0f), a0.a(4.0f), a0.a(8.0f), a0.a(8.0f)));
            }
            recyclerView.addOnScrollListener(new e(this));
        }
        q qVar2 = (q) getMViewBinding();
        if (!(qVar2 == null || (swipeRefreshLayout2 = qVar2.f61512f) == null)) {
            swipeRefreshLayout2.setEnabled(true);
        }
        q qVar3 = (q) getMViewBinding();
        if (!(qVar3 == null || (swipeRefreshLayout = qVar3.f61512f) == null)) {
            swipeRefreshLayout.setOnRefreshListener(new d(this));
        }
        z0();
    }

    public void onPause() {
        super.onPause();
        hl.b a11 = m.f54224a;
        if (a11 != null) {
            a11.e();
        }
    }

    public void onResume() {
        com.transsion.home.adapter.hashtag.a aVar;
        List<Object> data;
        super.onResume();
        View view = this.f54182l;
        if (view != null && jg.c.i(view) && nh.m.f34545a.e() && (aVar = this.f54171a) != null && (data = aVar.getData()) != null && data.isEmpty()) {
            a.C0299a.f(lg.a.f27369a, "HashTagPageFragment", "onResume: network recovered, auto refresh", false, 4, (Object) null);
            View view2 = this.f54182l;
            if (view2 != null) {
                jg.c.g(view2);
            }
            t0().A(this.f54174d);
        }
    }

    /* renamed from: s0 */
    public q getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        q c11 = q.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void lazyLoadData() {
    }
}
