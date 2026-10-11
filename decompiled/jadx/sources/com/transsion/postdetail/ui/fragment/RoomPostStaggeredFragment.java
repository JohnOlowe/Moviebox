package com.transsion.postdetail.ui.fragment;

import ak.q;
import android.os.Bundle;
import androidx.core.os.d;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import aq.g;
import aq.h;
import com.blankj.utilcode.util.o;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.RoomTabItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.ui.adapter.PostAdapterFrom;
import com.transsion.postdetail.ui.adapter.i;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import com.transsion.web.api.WebConstants;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import so.s;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u0000 :2\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\bJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u0003J\u001f\u0010\"\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001aH\u0016¢\u0006\u0004\b$\u0010\u001cJ\u000f\u0010%\u001a\u00020\u001aH\u0016¢\u0006\u0004\b%\u0010\u001cJ\u000f\u0010&\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0004H\u0016¢\u0006\u0004\b(\u0010'J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0004H\u0016¢\u0006\u0004\b,\u0010'R\u001b\u00102\u001a\u00020-8BX\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0016\u00103\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00104R\u0018\u00106\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00108\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00107R\u0018\u00109\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u00107¨\u0006<"}, d2 = {"Lcom/transsion/postdetail/ui/fragment/RoomPostStaggeredFragment;", "Lcom/transsion/postdetail/ui/fragment/RoomPostBaseFragment;", "<init>", "()V", "", "isSaveInstance", "", "trySaveDataCache", "(Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initViewData", "initViewModel", "outState", "onSaveInstanceState", "onDestroyView", "lazyLoadWithoutNet", "Lcom/transsion/postdetail/ui/adapter/PostAdapterFrom;", "postAdapterFrom", "()Lcom/transsion/postdetail/ui/adapter/PostAdapterFrom;", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "item", "onItemHeaderClick", "(Lcom/transsion/moviedetailapi/bean/PostSubjectItem;)V", "", "onItemHeaderModuleName", "()Ljava/lang/String;", "hidden", "onHiddenChanged", "onResume", "isFirstLoad", "isRefresh", "loadData", "(ZZ)V", "pageName", "subpageName", "isSwipeRefreshEnable", "()Z", "isNeedInsertPublishPost", "", "tabIndex", "()I", "isStaggeredPost", "Laq/g;", "trendingImageRoomsViewModel$delegate", "Lkotlin/Lazy;", "getTrendingImageRoomsViewModel", "()Laq/g;", "trendingImageRoomsViewModel", "mTabIndex", "I", "curExposurePosition", "pageFrom", "Ljava/lang/String;", "insertPostId", "insertPostOps", "Companion", "a", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public class RoomPostStaggeredFragment extends RoomPostBaseFragment {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final String SUBPAGE_NAME = "room_home_discover";
    private static final String TAB_INDEX = "index";
    private static final String TAB_ITEM = "tab";
    /* access modifiers changed from: private */
    public int curExposurePosition;
    private String insertPostId;
    private String insertPostOps;
    private int mTabIndex;
    private String pageFrom;
    private final Lazy trendingImageRoomsViewModel$delegate = FragmentViewModelLazyKt.a(this, Reflection.b(g.class), new RoomPostStaggeredFragment$special$$inlined$activityViewModels$default$1(this), new RoomPostStaggeredFragment$special$$inlined$activityViewModels$default$2(this));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RoomPostStaggeredFragment a(String str, RoomTabItem roomTabItem, int i11) {
            Intrinsics.h(roomTabItem, WebConstants.FIELD_ITEM);
            RoomPostStaggeredFragment roomPostStaggeredFragment = new RoomPostStaggeredFragment();
            roomPostStaggeredFragment.setArguments(d.b(TuplesKt.a(RoomPostStaggeredFragment.TAB_ITEM, roomTabItem), TuplesKt.a(RoomPostStaggeredFragment.TAB_INDEX, Integer.valueOf(i11)), TuplesKt.a("parent_type", str)));
            return roomPostStaggeredFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements q {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomPostStaggeredFragment f58502a;

        b(RoomPostStaggeredFragment roomPostStaggeredFragment) {
            this.f58502a = roomPostStaggeredFragment;
        }

        public void a(int i11) {
            if (this.f58502a.curExposurePosition < i11) {
                this.f58502a.curExposurePosition = i11;
            }
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f58503a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f58503a = function1;
        }

        public final Function a() {
            return this.f58503a;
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
            this.f58503a.invoke(obj);
        }
    }

    private final g getTrendingImageRoomsViewModel() {
        return (g) this.trendingImageRoomsViewModel$delegate.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit initViewModel$lambda$1(RoomPostStaggeredFragment roomPostStaggeredFragment, PostSubjectBean postSubjectBean) {
        String str;
        List<PostSubjectItem> items;
        PostSubjectItem postSubjectItem;
        String ops;
        if (!(postSubjectBean == null || !postSubjectBean.isRefresh() || (str = roomPostStaggeredFragment.insertPostOps) == null || str.length() == 0 || (items = postSubjectBean.getItems()) == null || (postSubjectItem = (PostSubjectItem) CollectionsKt.k0(items)) == null || !Intrinsics.c(postSubjectItem.getPostId(), roomPostStaggeredFragment.insertPostId) || ((ops = postSubjectItem.getOps()) != null && ops.length() != 0))) {
            postSubjectItem.setOps(roomPostStaggeredFragment.insertPostOps);
        }
        roomPostStaggeredFragment.updateData(postSubjectBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit initViewModel$lambda$3(RoomPostStaggeredFragment roomPostStaggeredFragment, Pair pair) {
        String str;
        RecyclerView recyclerView;
        hj.b logViewConfig;
        HashMap g11;
        if (pair != null) {
            str = (String) pair.getFirst();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            return Unit.f74408a;
        }
        h hVar = h.f50200a;
        String g12 = hVar.g();
        if (!(g12 == null || g12.length() == 0)) {
            roomPostStaggeredFragment.pageFrom = hVar.g();
            hVar.r((String) null);
        }
        if (!(roomPostStaggeredFragment.pageFrom == null || (logViewConfig = roomPostStaggeredFragment.getLogViewConfig()) == null || (g11 = logViewConfig.g()) == null)) {
            String str2 = (String) g11.put(WebConstants.PAGE_FROM, roomPostStaggeredFragment.pageFrom);
        }
        roomPostStaggeredFragment.insertPostOps = (String) pair.getSecond();
        roomPostStaggeredFragment.insertPostId = str;
        RoomPostBaseFragment.loadData$default(roomPostStaggeredFragment, false, true, 1, (Object) null);
        s sVar = (s) roomPostStaggeredFragment.getMViewBinding();
        if (!(sVar == null || (recyclerView = sVar.f63541b) == null)) {
            recyclerView.scrollToPosition(0);
        }
        roomPostStaggeredFragment.insertPostId = null;
        return Unit.f74408a;
    }

    private final void trySaveDataCache(boolean z10) {
        String str;
        Integer num;
        String tabId;
        i mAdapter;
        List<Object> data;
        Integer num2;
        List<Object> data2;
        List<Object> subList;
        String str2;
        String str3;
        Group group;
        List<Object> data3;
        List<Object> data4;
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        RoomTabItem mTopTab = getMTopTab();
        if (mTopTab != null) {
            str = mTopTab.getTabId();
        } else {
            str = null;
        }
        i mAdapter2 = getMAdapter();
        if (mAdapter2 == null || (data4 = mAdapter2.getData()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(data4.size());
        }
        a.C0299a.f(aVar, tag, "trySaveDataCache," + z10 + " tabId:" + str + ", size:" + num + ", curExposurePosition:" + this.curExposurePosition, false, 4, (Object) null);
        RoomTabItem mTopTab2 = getMTopTab();
        if (mTopTab2 != null && (tabId = mTopTab2.getTabId()) != null && (mAdapter = getMAdapter()) != null && (data = mAdapter.getData()) != null) {
            int size = data.size();
            int i11 = this.curExposurePosition;
            int i12 = 9;
            if (size - i11 < 9) {
                i12 = size - i11;
            }
            if (i12 > 0 && size > i12) {
                String tag2 = getTAG();
                int i13 = size - i12;
                i mAdapter3 = getMAdapter();
                if (mAdapter3 == null || (data3 = mAdapter3.getData()) == null) {
                    num2 = null;
                } else {
                    num2 = Integer.valueOf(data3.size());
                }
                a.C0299a.f(aVar, tag2, "trySaveDataCache, " + i13 + "， " + i12 + ", size:" + num2, false, 4, (Object) null);
                i mAdapter4 = getMAdapter();
                if (mAdapter4 != null && (data2 = mAdapter4.getData()) != null && (subList = data2.subList(i13, size)) != null) {
                    String tag3 = getTAG();
                    int size2 = subList.size();
                    PostSubjectItem postSubjectItem = (PostSubjectItem) CollectionsKt.k0(subList);
                    if (postSubjectItem == null || (group = postSubjectItem.getGroup()) == null) {
                        str2 = null;
                    } else {
                        str2 = group.getName();
                    }
                    PostSubjectItem postSubjectItem2 = (PostSubjectItem) CollectionsKt.k0(subList);
                    if (postSubjectItem2 != null) {
                        String title = postSubjectItem2.getTitle();
                        if (title == null || title.length() == 0) {
                            str3 = postSubjectItem2.getContent();
                        } else {
                            str3 = postSubjectItem2.getTitle();
                        }
                    } else {
                        str3 = null;
                    }
                    a.C0299a.f(aVar, tag3, "trySaveDataCache, " + size2 + "，name:" + str2 + "，content:" + str3, false, 4, (Object) null);
                    String j11 = o.j(new PostSubjectBean(subList, new Pager(Boolean.TRUE, "1", "", 0, 0), (Subject) null, (Group) null));
                    com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
                    int i14 = bVar.b().getInt("post_staggered_page_cache_code", 0);
                    int hashCode = j11.hashCode();
                    if (i14 != hashCode) {
                        a.C0299a.f(aVar, getTAG(), "SaveDataCache, oldCode:" + i14 + "，newCode:" + hashCode, false, 4, (Object) null);
                        bVar.b().putInt("post_staggered_page_cache_code", hashCode);
                        bVar.b().putString("post_staggered_page_cache_" + tabId, j11);
                        return;
                    }
                    a.C0299a.f(aVar, getTAG(), "trySaveDataCache, HashCode same:" + hashCode, false, 4, (Object) null);
                }
            }
        }
    }

    public void initViewData() {
        super.initViewData();
        setOnNumNotExposureListener(new b(this));
    }

    public void initViewModel() {
        b0 T;
        RoomPostViewModel mViewModel = getMViewModel();
        if (!(mViewModel == null || (T = mViewModel.T()) == null)) {
            T.j(this, new c(new d5(this)));
        }
        getTrendingImageRoomsViewModel().b().j(this, new c(new e5(this)));
    }

    public boolean isNeedInsertPublishPost() {
        return false;
    }

    public boolean isStaggeredPost() {
        return true;
    }

    public boolean isSwipeRefreshEnable() {
        return false;
    }

    public void lazyLoadWithoutNet() {
        RoomPostViewModel mViewModel;
        showLoadingView();
        RoomTabItem mTopTab = getMTopTab();
        if (mTopTab != null && (mViewModel = getMViewModel()) != null) {
            mViewModel.j0(mTopTab.getTabId());
        }
    }

    public void loadData(boolean z10, boolean z11) {
        RoomPostViewModel mViewModel;
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        a.C0299a.f(aVar, tag, "loadData isRefresh:" + z11, false, 4, (Object) null);
        RoomTabItem mTopTab = getMTopTab();
        if (mTopTab != null && (mViewModel = getMViewModel()) != null) {
            RoomPostViewModel.V(mViewModel, z10, z11, mTopTab.getTabId(), getMPage(), this.insertPostId, 0, 32, (Object) null);
        }
    }

    public void onCreate(Bundle bundle) {
        Serializable serializable;
        RoomTabItem roomTabItem;
        int i11;
        Bundle arguments = getArguments();
        String str = null;
        if (arguments != null) {
            serializable = arguments.getSerializable(TAB_ITEM);
        } else {
            serializable = null;
        }
        if (serializable instanceof RoomTabItem) {
            roomTabItem = (RoomTabItem) serializable;
        } else {
            roomTabItem = null;
        }
        setMTopTab(roomTabItem);
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i11 = arguments2.getInt(TAB_INDEX);
        } else {
            i11 = 0;
        }
        this.mTabIndex = i11;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            str = arguments3.getString("parent_type");
        }
        setMParentTypeName(str);
        super.onCreate(bundle);
    }

    public void onDestroyView() {
        super.onDestroyView();
        trySaveDataCache(false);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r5 = aq.h.f50200a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onHiddenChanged(boolean r5) {
        /*
            r4 = this;
            super.onHiddenChanged(r5)
            if (r5 != 0) goto L_0x004c
            aq.h r5 = aq.h.f50200a
            java.lang.String r0 = r5.c()
            if (r0 == 0) goto L_0x004c
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0014
            goto L_0x004c
        L_0x0014:
            aq.g r0 = r4.getTrendingImageRoomsViewModel()
            androidx.lifecycle.b0 r0 = r0.b()
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = r5.c()
            kotlin.jvm.internal.Intrinsics.e(r2)
            java.lang.String r3 = r5.e()
            r1.<init>(r2, r3)
            r0.q(r1)
            java.lang.String r0 = r5.g()
            r1 = 0
            if (r0 == 0) goto L_0x0046
            int r0 = r0.length()
            if (r0 != 0) goto L_0x003d
            goto L_0x0046
        L_0x003d:
            java.lang.String r0 = r5.g()
            r4.pageFrom = r0
            r5.r(r1)
        L_0x0046:
            r5.n(r1)
            r5.p(r1)
        L_0x004c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.fragment.RoomPostStaggeredFragment.onHiddenChanged(boolean):void");
    }

    public void onItemHeaderClick(PostSubjectItem postSubjectItem) {
        openUserCenter(postSubjectItem);
    }

    public String onItemHeaderModuleName() {
        return "group";
    }

    public void onResume() {
        super.onResume();
        h hVar = h.f50200a;
        String c11 = hVar.c();
        if (c11 != null && c11.length() != 0) {
            b0 b11 = getTrendingImageRoomsViewModel().b();
            String c12 = hVar.c();
            Intrinsics.e(c12);
            b11.q(new Pair(c12, hVar.e()));
            String g11 = hVar.g();
            if (!(g11 == null || g11.length() == 0)) {
                this.pageFrom = hVar.g();
                hVar.r((String) null);
            }
            hVar.n((String) null);
            hVar.p((String) null);
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        trySaveDataCache(true);
    }

    public String pageName() {
        return "room_home";
    }

    public PostAdapterFrom postAdapterFrom() {
        return PostAdapterFrom.STAGGERED;
    }

    public String subpageName() {
        return SUBPAGE_NAME;
    }

    public int tabIndex() {
        return this.mTabIndex;
    }
}
