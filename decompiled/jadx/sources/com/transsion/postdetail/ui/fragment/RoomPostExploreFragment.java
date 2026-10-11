package com.transsion.postdetail.ui.fragment;

import ak.q;
import android.content.Context;
import android.os.Bundle;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import aq.h;
import aq.i;
import com.blankj.utilcode.util.o;
import com.tn.lib.widget.R$string;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.Link;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.postdetail.bean.RoomCacheImage;
import com.transsion.postdetail.bean.RoomImageType;
import com.transsion.postdetail.ui.adapter.PostAdapterFrom;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import com.transsion.room.api.RoomHomeCacheEvent;
import com.transsion.web.api.WebConstants;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import so.s;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 W2\u00020\u0001:\u0001XB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J%\u0010\u000b\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\"\u0010\u0018J\u000f\u0010#\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u00101\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00152\u0006\u00100\u001a\u00020\u0015H\u0016¢\u0006\u0004\b1\u00102J\u0019\u00103\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u0015¢\u0006\u0004\b5\u0010\u0018J\u0015\u00106\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b6\u0010+J\r\u00107\u001a\u00020\u0004¢\u0006\u0004\b7\u0010\u0003J\r\u00108\u001a\u00020\u0004¢\u0006\u0004\b8\u0010\u0003J\r\u00109\u001a\u00020\u0015¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0004H\u0016¢\u0006\u0004\b;\u0010\u0003J\u000f\u0010<\u001a\u00020\u0004H\u0016¢\u0006\u0004\b<\u0010\u0003J\u0017\u0010>\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u001dH\u0016¢\u0006\u0004\b>\u0010 J\u000f\u0010?\u001a\u00020,H\u0016¢\u0006\u0004\b?\u0010.J\u000f\u0010@\u001a\u00020,H\u0016¢\u0006\u0004\b@\u0010.J\u000f\u0010A\u001a\u00020\u0015H\u0016¢\u0006\u0004\bA\u0010:J\u000f\u0010B\u001a\u00020\u0015H\u0016¢\u0006\u0004\bB\u0010:J\u000f\u0010C\u001a\u00020\u0010H\u0016¢\u0006\u0004\bC\u0010\u0012J\u000f\u0010D\u001a\u00020\u0015H\u0016¢\u0006\u0004\bD\u0010:R\u001b\u0010J\u001a\u00020E8BX\u0002¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010M\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010LR\u0018\u0010N\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010P\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010R\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010LR\u0018\u0010T\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010V\u001a\u00020\u00158BX\u0004¢\u0006\u0006\u001a\u0004\bV\u0010:¨\u0006Y"}, d2 = {"Lcom/transsion/postdetail/ui/fragment/RoomPostExploreFragment;", "Lcom/transsion/postdetail/ui/fragment/RoomPostBaseFragment;", "<init>", "()V", "", "initRoomCacheData", "", "Lcom/transsion/postdetail/bean/RoomCacheImage;", "imageList", "Lcom/transsion/moviedetailapi/bean/PostSubjectBean;", "data", "preloadImage", "(Ljava/util/List;Lcom/transsion/moviedetailapi/bean/PostSubjectBean;)V", "bean", "getPreloadImages", "(Lcom/transsion/moviedetailapi/bean/PostSubjectBean;)Ljava/util/List;", "", "getCacheFirstIndex", "()I", "getLastVisiblePosition", "saveExposedDataCache", "", "isSaveInstance", "trySaveDataCache", "(Z)V", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "item", "isLowInteractiveItem", "(Lcom/transsion/moviedetailapi/bean/PostSubjectItem;)Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "hidden", "onHiddenChanged", "onResume", "initViewModel", "lazyLoadData", "lazyLoadWithoutNet", "Lcom/transsion/postdetail/ui/adapter/PostAdapterFrom;", "postAdapterFrom", "()Lcom/transsion/postdetail/ui/adapter/PostAdapterFrom;", "onItemHeaderClick", "(Lcom/transsion/moviedetailapi/bean/PostSubjectItem;)V", "", "onItemHeaderModuleName", "()Ljava/lang/String;", "isFirstLoad", "isRefresh", "loadData", "(ZZ)V", "updateData", "(Lcom/transsion/moviedetailapi/bean/PostSubjectBean;)V", "loadMoreCacheData", "deleteCacheRoom", "insertRoomCacheData", "updateCacheData", "hasInsertRoomCache", "()Z", "onDestroyView", "onStop", "outState", "onSaveInstanceState", "pageName", "subpageName", "isSwipeRefreshEnable", "isNeedInsertPublishPost", "tabIndex", "isStaggeredPost", "Laq/i;", "trendingRoomsViewModel$delegate", "Lkotlin/Lazy;", "getTrendingRoomsViewModel", "()Laq/i;", "trendingRoomsViewModel", "insertPostId", "Ljava/lang/String;", "insertPostOps", "roomCacheData", "Lcom/transsion/moviedetailapi/bean/PostSubjectBean;", "curExposurePosition", "I", "pageFrom", "Lkotlinx/coroutines/t1;", "saveExposedCacheJob", "Lkotlinx/coroutines/t1;", "isNewCacheStrategy", "Companion", "a", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class RoomPostExploreFragment extends RoomPostBaseFragment {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final String SUBPAGE_NAME = "room_home_explore";
    /* access modifiers changed from: private */
    public int curExposurePosition;
    private String insertPostId;
    private String insertPostOps;
    private String pageFrom;
    private PostSubjectBean roomCacheData;
    private t1 saveExposedCacheJob;
    private final Lazy trendingRoomsViewModel$delegate = FragmentViewModelLazyKt.a(this, Reflection.b(i.class), new RoomPostExploreFragment$special$$inlined$activityViewModels$default$1(this), new RoomPostExploreFragment$special$$inlined$activityViewModels$default$2(this));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RoomPostExploreFragment a(String str, String str2, String str3) {
            RoomPostExploreFragment roomPostExploreFragment = new RoomPostExploreFragment();
            roomPostExploreFragment.setArguments(d.b(TuplesKt.a("post_id", str2), TuplesKt.a("ops", str3), TuplesKt.a("parent_type", str)));
            return roomPostExploreFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements q {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RoomPostExploreFragment f58497a;

        b(RoomPostExploreFragment roomPostExploreFragment) {
            this.f58497a = roomPostExploreFragment;
        }

        public void a(int i11) {
            if (this.f58497a.curExposurePosition < i11) {
                this.f58497a.curExposurePosition = i11;
            }
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f58498a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f58498a = function1;
        }

        public final Function a() {
            return this.f58498a;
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
            this.f58498a.invoke(obj);
        }
    }

    private final int getCacheFirstIndex() {
        List<Object> data;
        com.transsion.postdetail.ui.adapter.i mAdapter = getMAdapter();
        if (mAdapter == null || (data = mAdapter.getData()) == null) {
            return -1;
        }
        Iterator<Object> it = data.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (((PostSubjectItem) it.next()).isRoomCacheListStart()) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    private final int getLastVisiblePosition() {
        RecyclerView.m mVar;
        RecyclerView recyclerView;
        s sVar = (s) getMViewBinding();
        LinearLayoutManager linearLayoutManager = null;
        if (sVar == null || (recyclerView = sVar.f63541b) == null) {
            mVar = null;
        } else {
            mVar = recyclerView.getLayoutManager();
        }
        if (mVar instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) mVar;
        }
        if (linearLayoutManager == null) {
            return -1;
        }
        return linearLayoutManager.findLastVisibleItemPosition();
    }

    private final List<RoomCacheImage> getPreloadImages(PostSubjectBean postSubjectBean) {
        List<Image> image;
        List<Image> image2;
        String avatar;
        String avatar2;
        ArrayList arrayList = new ArrayList();
        List<PostSubjectItem> items = postSubjectBean.getItems();
        if (items != null) {
            for (PostSubjectItem postSubjectItem : items) {
                Group group = postSubjectItem.getGroup();
                if (!(group == null || (avatar2 = group.getAvatar()) == null)) {
                    arrayList.add(new RoomCacheImage(avatar2, RoomImageType.ROOM_IMAGE.getValue(), 0));
                }
                User user = postSubjectItem.getUser();
                if (!(user == null || (avatar = user.getAvatar()) == null)) {
                    arrayList.add(new RoomCacheImage(avatar, RoomImageType.AUTHOR_IMAGE.getValue(), 0));
                }
                Media media = postSubjectItem.getMedia();
                if (!(media == null || (image = media.getImage()) == null)) {
                    for (Image image3 : image) {
                        Media media2 = postSubjectItem.getMedia();
                        if (!(media2 == null || (image2 = media2.getImage()) == null)) {
                            if (image2.size() > 1) {
                                String url = image3.getUrl();
                                if (url != null) {
                                    arrayList.add(new RoomCacheImage(url, RoomImageType.POST_MORE.getValue(), image3.getWidth()));
                                }
                            } else {
                                String url2 = image3.getUrl();
                                if (url2 != null) {
                                    arrayList.add(new RoomCacheImage(url2, RoomImageType.POST_SINGLE.getValue(), image3.getWidth()));
                                }
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private final i getTrendingRoomsViewModel() {
        return (i) this.trendingRoomsViewModel$delegate.getValue();
    }

    private final void initRoomCacheData() {
        String string = com.transsion.baselib.report.launch.b.f1681a.b().getString("room_cache_data", "");
        if (string != null && string.length() != 0) {
            this.roomCacheData = (PostSubjectBean) o.d(string, PostSubjectBean.class);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit initViewModel$lambda$1(RoomPostExploreFragment roomPostExploreFragment, PostSubjectBean postSubjectBean) {
        String str;
        List<PostSubjectItem> items;
        PostSubjectItem postSubjectItem;
        String ops;
        if (!(postSubjectBean == null || !postSubjectBean.isRefresh() || (str = roomPostExploreFragment.insertPostOps) == null || str.length() == 0 || (items = postSubjectBean.getItems()) == null || (postSubjectItem = (PostSubjectItem) CollectionsKt.k0(items)) == null || !Intrinsics.c(postSubjectItem.getPostId(), roomPostExploreFragment.insertPostId) || ((ops = postSubjectItem.getOps()) != null && ops.length() != 0))) {
            postSubjectItem.setOps(roomPostExploreFragment.insertPostOps);
        }
        roomPostExploreFragment.updateData(postSubjectBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit initViewModel$lambda$5(RoomPostExploreFragment roomPostExploreFragment, PostSubjectBean postSubjectBean) {
        Iterator<PostSubjectItem> it;
        String str;
        List<PostSubjectItem> items;
        PostSubjectItem postSubjectItem;
        String ops;
        RoomPostExploreFragment roomPostExploreFragment2 = roomPostExploreFragment;
        PostSubjectBean postSubjectBean2 = postSubjectBean;
        if (!(postSubjectBean2 == null || !postSubjectBean.isRefresh() || (str = roomPostExploreFragment2.insertPostOps) == null || str.length() == 0 || (items = postSubjectBean.getItems()) == null || (postSubjectItem = (PostSubjectItem) CollectionsKt.k0(items)) == null || !Intrinsics.c(postSubjectItem.getPostId(), roomPostExploreFragment2.insertPostId) || ((ops = postSubjectItem.getOps()) != null && ops.length() != 0))) {
            postSubjectItem.setOps(roomPostExploreFragment2.insertPostOps);
        }
        if (postSubjectBean2 == null) {
            return Unit.f74408a;
        }
        List<PostSubjectItem> items2 = postSubjectBean.getItems();
        if (items2 != null) {
            it = items2.iterator();
        } else {
            it = null;
        }
        if (it != null) {
            while (it.hasNext()) {
                if (it.next().isVideo()) {
                    it.remove();
                }
            }
        }
        PostSubjectItem postSubjectItem2 = new PostSubjectItem((String) null, (String) null, (Group) null, (Boolean) null, (Boolean) null, (Link) null, (Media) null, (String) null, (Stat) null, (Integer) null, (Subject) null, (Integer) null, (String) null, (String) null, (User) null, (String) null, (String) null, (Integer) null, (String) null, false, (Float) null, (Float) null, (String) null, (String) null, false, (List) null, false, (BiddingNativeManager) null, false, false, false, false, (CommentBean) null, -1, 1, (DefaultConstructorMarker) null);
        postSubjectItem2.setRoomCacheListStart(true);
        PostSubjectItem postSubjectItem3 = new PostSubjectItem((String) null, (String) null, (Group) null, (Boolean) null, (Boolean) null, (Link) null, (Media) null, (String) null, (Stat) null, (Integer) null, (Subject) null, (Integer) null, (String) null, (String) null, (User) null, (String) null, (String) null, (Integer) null, (String) null, false, (Float) null, (Float) null, (String) null, (String) null, false, (List) null, false, (BiddingNativeManager) null, false, false, false, false, (CommentBean) null, -1, 1, (DefaultConstructorMarker) null);
        postSubjectItem3.setRoomCacheListEnd(true);
        List<PostSubjectItem> items3 = postSubjectBean.getItems();
        if (items3 != null) {
            items3.add(0, postSubjectItem2);
        }
        List<PostSubjectItem> items4 = postSubjectBean.getItems();
        if (items4 != null) {
            items4.add(postSubjectItem3);
        }
        List<PostSubjectItem> items5 = postSubjectBean.getItems();
        if (items5 != null) {
            for (PostSubjectItem roomCache : items5) {
                roomCache.setRoomCache(true);
            }
        }
        if (roomPostExploreFragment.isNewCacheStrategy()) {
            roomPostExploreFragment2.roomCacheData = postSubjectBean2;
            t1 unused = k.d(v.a(roomPostExploreFragment), y0.b(), (CoroutineStart) null, new RoomPostExploreFragment$initViewModel$2$4(postSubjectBean2, roomPostExploreFragment.getViewLifecycleOwner().getLifecycle(), (Continuation<? super RoomPostExploreFragment$initViewModel$2$4>) null), 2, (Object) null);
        }
        roomPostExploreFragment2.preloadImage(roomPostExploreFragment.getPreloadImages(postSubjectBean), postSubjectBean2);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit initViewModel$lambda$7(RoomPostExploreFragment roomPostExploreFragment, Pair pair) {
        String str;
        aq.d dVar;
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
            roomPostExploreFragment.pageFrom = hVar.g();
            hVar.r((String) null);
        }
        if (!(roomPostExploreFragment.pageFrom == null || (logViewConfig = roomPostExploreFragment.getLogViewConfig()) == null || (g11 = logViewConfig.g()) == null)) {
            String str2 = (String) g11.put(WebConstants.PAGE_FROM, roomPostExploreFragment.pageFrom);
        }
        Fragment parentFragment = roomPostExploreFragment.getParentFragment();
        if (parentFragment instanceof aq.d) {
            dVar = (aq.d) parentFragment;
        } else {
            dVar = null;
        }
        if (dVar != null) {
            dVar.y(roomPostExploreFragment.pageFrom);
        }
        roomPostExploreFragment.insertPostOps = (String) pair.getSecond();
        roomPostExploreFragment.insertPostId = str;
        RoomPostBaseFragment.loadData$default(roomPostExploreFragment, false, true, 1, (Object) null);
        s sVar = (s) roomPostExploreFragment.getMViewBinding();
        if (!(sVar == null || (recyclerView = sVar.f63541b) == null)) {
            recyclerView.scrollToPosition(0);
        }
        roomPostExploreFragment.insertPostId = null;
        return Unit.f74408a;
    }

    private final boolean isLowInteractiveItem(PostSubjectItem postSubjectItem) {
        long j11;
        long j12;
        Long shareCount;
        Long commentCount;
        Long likeCount;
        Stat stat = postSubjectItem.getStat();
        long j13 = 0;
        if (stat == null || (likeCount = stat.getLikeCount()) == null) {
            j11 = 0;
        } else {
            j11 = likeCount.longValue();
        }
        Stat stat2 = postSubjectItem.getStat();
        if (stat2 == null || (commentCount = stat2.getCommentCount()) == null) {
            j12 = 0;
        } else {
            j12 = commentCount.longValue();
        }
        long j14 = j11 + j12;
        Stat stat3 = postSubjectItem.getStat();
        if (!(stat3 == null || (shareCount = stat3.getShareCount()) == null)) {
            j13 = shareCount.longValue();
        }
        if (j14 + j13 < 10) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final boolean isNewCacheStrategy() {
        RoomPostViewModel mViewModel = getMViewModel();
        if (mViewModel == null || !mViewModel.X()) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:54:0x0130 A[Catch:{ all -> 0x0047 }] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0184 A[Catch:{ all -> 0x0047 }] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0200 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void preloadImage(java.util.List<com.transsion.postdetail.bean.RoomCacheImage> r28, com.transsion.moviedetailapi.bean.PostSubjectBean r29) {
        /*
            r27 = this;
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x0047 }
            kotlin.jvm.internal.Ref$IntRef r0 = new kotlin.jvm.internal.Ref$IntRef     // Catch:{ all -> 0x0047 }
            r0.<init>()     // Catch:{ all -> 0x0047 }
            r1 = r28
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch:{ all -> 0x0047 }
            java.util.Iterator r9 = r1.iterator()     // Catch:{ all -> 0x0047 }
        L_0x000f:
            boolean r1 = r9.hasNext()     // Catch:{ all -> 0x0047 }
            if (r1 == 0) goto L_0x0238
            java.lang.Object r1 = r9.next()     // Catch:{ all -> 0x0047 }
            com.transsion.postdetail.bean.RoomCacheImage r1 = (com.transsion.postdetail.bean.RoomCacheImage) r1     // Catch:{ all -> 0x0047 }
            int r2 = r1.getType()     // Catch:{ all -> 0x0047 }
            com.transsion.postdetail.bean.RoomImageType r3 = com.transsion.postdetail.bean.RoomImageType.ROOM_IMAGE     // Catch:{ all -> 0x0047 }
            int r4 = r3.getValue()     // Catch:{ all -> 0x0047 }
            r5 = 16
            r6 = 36
            r7 = 240(0xf0, float:3.36E-43)
            r8 = 0
            r10 = 540(0x21c, float:7.57E-43)
            if (r2 != r4) goto L_0x004a
            ej.f$a r11 = ej.f.f61182a     // Catch:{ all -> 0x0047 }
            java.lang.String r12 = r1.getUrl()     // Catch:{ all -> 0x0047 }
            int r13 = com.transsion.usercenter.setting.labelsfeedback.a.b(r6)     // Catch:{ all -> 0x0047 }
            r16 = 4
            r17 = 0
            r14 = 0
            r15 = 1
            java.lang.String r2 = ej.f.a.e(r11, r12, r13, r14, r15, r16, r17)     // Catch:{ all -> 0x0047 }
        L_0x0044:
            r11 = r2
            goto L_0x00ca
        L_0x0047:
            r0 = move-exception
            goto L_0x023e
        L_0x004a:
            com.transsion.postdetail.bean.RoomImageType r4 = com.transsion.postdetail.bean.RoomImageType.AUTHOR_IMAGE     // Catch:{ all -> 0x0047 }
            int r4 = r4.getValue()     // Catch:{ all -> 0x0047 }
            if (r2 != r4) goto L_0x0067
            ej.f$a r11 = ej.f.f61182a     // Catch:{ all -> 0x0047 }
            java.lang.String r12 = r1.getUrl()     // Catch:{ all -> 0x0047 }
            int r13 = com.transsion.usercenter.setting.labelsfeedback.a.b(r5)     // Catch:{ all -> 0x0047 }
            r16 = 4
            r17 = 0
            r14 = 0
            r15 = 1
            java.lang.String r2 = ej.f.a.e(r11, r12, r13, r14, r15, r16, r17)     // Catch:{ all -> 0x0047 }
            goto L_0x0044
        L_0x0067:
            com.transsion.postdetail.bean.RoomImageType r4 = com.transsion.postdetail.bean.RoomImageType.POST_SINGLE     // Catch:{ all -> 0x0047 }
            int r4 = r4.getValue()     // Catch:{ all -> 0x0047 }
            if (r2 != r4) goto L_0x0095
            ej.f$a r11 = ej.f.f61182a     // Catch:{ all -> 0x0047 }
            java.lang.String r12 = r1.getUrl()     // Catch:{ all -> 0x0047 }
            java.lang.Integer r2 = r1.getWidth()     // Catch:{ all -> 0x0047 }
            if (r2 == 0) goto L_0x0080
            int r2 = r2.intValue()     // Catch:{ all -> 0x0047 }
            goto L_0x0081
        L_0x0080:
            r2 = r8
        L_0x0081:
            if (r2 <= r10) goto L_0x0089
            int r2 = com.transsion.usercenter.setting.labelsfeedback.a.b(r7)     // Catch:{ all -> 0x0047 }
            r13 = r2
            goto L_0x008a
        L_0x0089:
            r13 = r10
        L_0x008a:
            r16 = 4
            r17 = 0
            r14 = 0
            r15 = 1
            java.lang.String r2 = ej.f.a.e(r11, r12, r13, r14, r15, r16, r17)     // Catch:{ all -> 0x0047 }
            goto L_0x0044
        L_0x0095:
            com.transsion.postdetail.bean.RoomImageType r4 = com.transsion.postdetail.bean.RoomImageType.POST_MORE     // Catch:{ all -> 0x0047 }
            int r4 = r4.getValue()     // Catch:{ all -> 0x0047 }
            if (r2 != r4) goto L_0x00b4
            ej.f$a r11 = ej.f.f61182a     // Catch:{ all -> 0x0047 }
            java.lang.String r12 = r1.getUrl()     // Catch:{ all -> 0x0047 }
            r2 = 180(0xb4, float:2.52E-43)
            int r13 = com.transsion.usercenter.setting.labelsfeedback.a.b(r2)     // Catch:{ all -> 0x0047 }
            r16 = 4
            r17 = 0
            r14 = 0
            r15 = 1
            java.lang.String r2 = ej.f.a.e(r11, r12, r13, r14, r15, r16, r17)     // Catch:{ all -> 0x0047 }
            goto L_0x0044
        L_0x00b4:
            ej.f$a r11 = ej.f.f61182a     // Catch:{ all -> 0x0047 }
            java.lang.String r12 = r1.getUrl()     // Catch:{ all -> 0x0047 }
            int r13 = com.transsion.usercenter.setting.labelsfeedback.a.b(r7)     // Catch:{ all -> 0x0047 }
            r16 = 4
            r17 = 0
            r14 = 0
            r15 = 1
            java.lang.String r2 = ej.f.a.e(r11, r12, r13, r14, r15, r16, r17)     // Catch:{ all -> 0x0047 }
            goto L_0x0044
        L_0x00ca:
            int r2 = r1.getType()     // Catch:{ all -> 0x0047 }
            int r4 = r3.getValue()     // Catch:{ all -> 0x0047 }
            if (r2 != r4) goto L_0x00da
            int r2 = com.transsion.usercenter.setting.labelsfeedback.a.b(r6)     // Catch:{ all -> 0x0047 }
        L_0x00d8:
            r12 = r2
            goto L_0x0126
        L_0x00da:
            com.transsion.postdetail.bean.RoomImageType r4 = com.transsion.postdetail.bean.RoomImageType.AUTHOR_IMAGE     // Catch:{ all -> 0x0047 }
            int r4 = r4.getValue()     // Catch:{ all -> 0x0047 }
            if (r2 != r4) goto L_0x00e7
            int r2 = com.transsion.usercenter.setting.labelsfeedback.a.b(r5)     // Catch:{ all -> 0x0047 }
            goto L_0x00d8
        L_0x00e7:
            com.transsion.postdetail.bean.RoomImageType r4 = com.transsion.postdetail.bean.RoomImageType.POST_SINGLE     // Catch:{ all -> 0x0047 }
            int r4 = r4.getValue()     // Catch:{ all -> 0x0047 }
            if (r2 != r4) goto L_0x0104
            java.lang.Integer r2 = r1.getWidth()     // Catch:{ all -> 0x0047 }
            if (r2 == 0) goto L_0x00fa
            int r2 = r2.intValue()     // Catch:{ all -> 0x0047 }
            goto L_0x00fb
        L_0x00fa:
            r2 = r8
        L_0x00fb:
            if (r2 <= r10) goto L_0x0102
            int r2 = com.transsion.usercenter.setting.labelsfeedback.a.b(r7)     // Catch:{ all -> 0x0047 }
            goto L_0x00d8
        L_0x0102:
            r12 = r10
            goto L_0x0126
        L_0x0104:
            com.transsion.postdetail.bean.RoomImageType r4 = com.transsion.postdetail.bean.RoomImageType.POST_MORE     // Catch:{ all -> 0x0047 }
            int r4 = r4.getValue()     // Catch:{ all -> 0x0047 }
            if (r2 != r4) goto L_0x011f
            java.lang.Integer r2 = r1.getWidth()     // Catch:{ all -> 0x0047 }
            if (r2 == 0) goto L_0x0117
            int r2 = r2.intValue()     // Catch:{ all -> 0x0047 }
            goto L_0x0118
        L_0x0117:
            r2 = r8
        L_0x0118:
            if (r2 <= r10) goto L_0x0102
            int r2 = com.transsion.usercenter.setting.labelsfeedback.a.b(r7)     // Catch:{ all -> 0x0047 }
            goto L_0x00d8
        L_0x011f:
            ej.f$a r2 = ej.f.f61182a     // Catch:{ all -> 0x0047 }
            int r2 = r2.c()     // Catch:{ all -> 0x0047 }
            goto L_0x00d8
        L_0x0126:
            int r2 = r1.getType()     // Catch:{ all -> 0x0047 }
            int r3 = r3.getValue()     // Catch:{ all -> 0x0047 }
            if (r2 != r3) goto L_0x0178
            ej.f$a r2 = ej.f.f61182a     // Catch:{ all -> 0x0047 }
            java.lang.String r14 = r1.getUrl()     // Catch:{ all -> 0x0047 }
            r18 = 4
            r19 = 0
            r15 = 180(0xb4, float:2.52E-43)
            r16 = 0
            r17 = 1
            r13 = r2
            java.lang.String r14 = ej.f.a.e(r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0047 }
            java.lang.String r15 = r1.getUrl()     // Catch:{ all -> 0x0047 }
            r18 = 8
            r19 = 0
            r16 = 180(0xb4, float:2.52E-43)
            r17 = 0
            r13 = r2
            ej.f.a.j(r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0047 }
            java.lang.String r14 = r1.getUrl()     // Catch:{ all -> 0x0047 }
            r18 = 4
            r19 = 0
            r15 = 120(0x78, float:1.68E-43)
            r16 = 0
            r17 = 1
            r13 = r2
            java.lang.String r14 = ej.f.a.e(r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0047 }
            java.lang.String r15 = r1.getUrl()     // Catch:{ all -> 0x0047 }
            r18 = 8
            r19 = 0
            r16 = 120(0x78, float:1.68E-43)
            r17 = 0
            r13 = r2
            ej.f.a.j(r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0047 }
        L_0x0178:
            int r2 = r1.getType()     // Catch:{ all -> 0x0047 }
            com.transsion.postdetail.bean.RoomImageType r3 = com.transsion.postdetail.bean.RoomImageType.POST_SINGLE     // Catch:{ all -> 0x0047 }
            int r3 = r3.getValue()     // Catch:{ all -> 0x0047 }
            if (r2 != r3) goto L_0x0200
            java.lang.Integer r2 = r1.getWidth()     // Catch:{ all -> 0x0047 }
            if (r2 == 0) goto L_0x018e
            int r8 = r2.intValue()     // Catch:{ all -> 0x0047 }
        L_0x018e:
            if (r8 <= r10) goto L_0x01d9
            ej.f$a r2 = ej.f.f61182a     // Catch:{ all -> 0x0047 }
            java.lang.String r14 = r1.getUrl()     // Catch:{ all -> 0x0047 }
            r18 = 4
            r19 = 0
            r15 = 540(0x21c, float:7.57E-43)
            r16 = 0
            r17 = 1
            r13 = r2
            java.lang.String r14 = ej.f.a.e(r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0047 }
            java.lang.String r15 = r1.getUrl()     // Catch:{ all -> 0x0047 }
            r18 = 8
            r19 = 0
            r16 = 540(0x21c, float:7.57E-43)
            r17 = 0
            r13 = r2
            ej.f.a.j(r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0047 }
            java.lang.String r14 = r1.getUrl()     // Catch:{ all -> 0x0047 }
            r18 = 4
            r19 = 0
            r15 = 360(0x168, float:5.04E-43)
            r16 = 0
            r17 = 1
            r13 = r2
            java.lang.String r14 = ej.f.a.e(r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0047 }
            java.lang.String r15 = r1.getUrl()     // Catch:{ all -> 0x0047 }
            r18 = 8
            r19 = 0
            r16 = 360(0x168, float:5.04E-43)
            r17 = 0
            r13 = r2
            ej.f.a.j(r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0047 }
            goto L_0x0200
        L_0x01d9:
            ej.f$a r2 = ej.f.f61182a     // Catch:{ all -> 0x0047 }
            java.lang.String r21 = r1.getUrl()     // Catch:{ all -> 0x0047 }
            r25 = 4
            r26 = 0
            r22 = 720(0x2d0, float:1.009E-42)
            r23 = 0
            r24 = 1
            r20 = r2
            java.lang.String r21 = ej.f.a.e(r20, r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x0047 }
            java.lang.String r22 = r1.getUrl()     // Catch:{ all -> 0x0047 }
            r25 = 8
            r26 = 0
            r23 = 720(0x2d0, float:1.009E-42)
            r24 = 0
            r20 = r2
            ej.f.a.j(r20, r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x0047 }
        L_0x0200:
            lg.a$a r3 = lg.a.f27369a     // Catch:{ all -> 0x0047 }
            java.lang.String r4 = "ImageHelper"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0047 }
            r2.<init>()     // Catch:{ all -> 0x0047 }
            java.lang.String r5 = "preload url="
            r2.append(r5)     // Catch:{ all -> 0x0047 }
            r2.append(r11)     // Catch:{ all -> 0x0047 }
            java.lang.String r5 = r2.toString()     // Catch:{ all -> 0x0047 }
            r7 = 4
            r8 = 0
            r6 = 0
            lg.a.C0299a.f(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0047 }
            long r6 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0047 }
            ej.f$a r10 = ej.f.f61182a     // Catch:{ all -> 0x0047 }
            java.lang.String r13 = r1.getUrl()     // Catch:{ all -> 0x0047 }
            com.transsion.postdetail.ui.fragment.p4 r14 = new com.transsion.postdetail.ui.fragment.p4     // Catch:{ all -> 0x0047 }
            r1 = r14
            r2 = r0
            r3 = r28
            r4 = r29
            r5 = r27
            r8 = r11
            r1.<init>(r2, r3, r4, r5, r6, r8)     // Catch:{ all -> 0x0047 }
            r10.i(r11, r13, r12, r14)     // Catch:{ all -> 0x0047 }
            goto L_0x000f
        L_0x0238:
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0047 }
            kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x0047 }
            goto L_0x0247
        L_0x023e:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            kotlin.Result.m1constructorimpl(r0)
        L_0x0247:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.fragment.RoomPostExploreFragment.preloadImage(java.util.List, com.transsion.moviedetailapi.bean.PostSubjectBean):void");
    }

    /* access modifiers changed from: private */
    public static final Unit preloadImage$lambda$10$lambda$9$lambda$8(Ref.IntRef intRef, List list, PostSubjectBean postSubjectBean, RoomPostExploreFragment roomPostExploreFragment, long j11, String str, boolean z10) {
        if (z10) {
            int i11 = intRef.element + 1;
            intRef.element = i11;
            if (i11 == list.size()) {
                a.C0299a.f(lg.a.f27369a, "ImageHelper", "count  =" + intRef.element, false, 4, (Object) null);
                com.transsion.baselib.report.launch.b.f1681a.b().putString("room_cache_data", o.j(postSubjectBean));
                RoomHomeCacheEvent roomHomeCacheEvent = new RoomHomeCacheEvent(true);
                String name = RoomHomeCacheEvent.class.getName();
                Intrinsics.g(name, "getName(...)");
                ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, roomHomeCacheEvent, 0);
                roomPostExploreFragment.roomCacheData = postSubjectBean;
                roomPostExploreFragment.updateRoomCacheData(roomPostExploreFragment.getLastVisiblePosition(), postSubjectBean);
            }
            a.C0299a.f(lg.a.f27369a, "ImageHelper", "预加载成功  url=" + str + " duration=" + (System.currentTimeMillis() - j11), false, 4, (Object) null);
        } else {
            intRef.element++;
            a.C0299a.f(lg.a.f27369a, "ImageHelper", str + " 预加载失败", false, 4, (Object) null);
        }
        return Unit.f74408a;
    }

    private final void saveExposedDataCache() {
        List<Object> data;
        List R0;
        int i11;
        com.transsion.postdetail.ui.adapter.i mAdapter = getMAdapter();
        if (mAdapter != null && (data = mAdapter.getData()) != null && (R0 = CollectionsKt.R0(data)) != null) {
            RoomPostViewModel mViewModel = getMViewModel();
            if (mViewModel != null) {
                i11 = mViewModel.F();
            } else {
                i11 = 24;
            }
            t1 t1Var = this.saveExposedCacheJob;
            if (t1Var != null) {
                t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
            }
            this.saveExposedCacheJob = k.d(v.a(this), y0.b(), (CoroutineStart) null, new RoomPostExploreFragment$saveExposedDataCache$1(R0, this, i11, (Continuation<? super RoomPostExploreFragment$saveExposedDataCache$1>) null), 2, (Object) null);
        }
    }

    private final void trySaveDataCache(boolean z10) {
        Integer num;
        List<Object> data;
        int i11;
        Integer num2;
        List<Object> data2;
        List<Object> subList;
        String str;
        String str2;
        String str3;
        String str4;
        Group group;
        List<Object> data3;
        List<Object> data4;
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        com.transsion.postdetail.ui.adapter.i mAdapter = getMAdapter();
        if (mAdapter == null || (data4 = mAdapter.getData()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(data4.size());
        }
        a.C0299a.f(aVar, tag, "trySaveDataCache," + z10 + ", size:" + num + ", curExposurePosition:" + this.curExposurePosition, false, 4, (Object) null);
        com.transsion.postdetail.ui.adapter.i mAdapter2 = getMAdapter();
        if (mAdapter2 != null && (data = mAdapter2.getData()) != null) {
            int size = data.size();
            if (isNewCacheStrategy()) {
                i11 = 8;
                if (size < 8) {
                    i11 = size;
                }
            } else {
                int i12 = this.curExposurePosition;
                if (size - i12 < 9) {
                    i11 = size - i12;
                } else {
                    i11 = 9;
                }
            }
            if (i11 > 0) {
                if (isNewCacheStrategy()) {
                    if (size < i11) {
                        return;
                    }
                } else if (size <= i11) {
                    return;
                }
                String tag2 = getTAG();
                int i13 = size - i11;
                com.transsion.postdetail.ui.adapter.i mAdapter3 = getMAdapter();
                if (mAdapter3 == null || (data3 = mAdapter3.getData()) == null) {
                    num2 = null;
                } else {
                    num2 = Integer.valueOf(data3.size());
                }
                a.C0299a.f(aVar, tag2, "explore-trySaveDataCache, " + i13 + "， " + i11 + ", size:" + num2, false, 4, (Object) null);
                com.transsion.postdetail.ui.adapter.i mAdapter4 = getMAdapter();
                if (mAdapter4 != null && (data2 = mAdapter4.getData()) != null && (subList = data2.subList(i13, size)) != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = subList.iterator();
                    while (it.hasNext()) {
                        PostSubjectItem postSubjectItem = (PostSubjectItem) it.next();
                        if (!postSubjectItem.getBuiltIn() && !postSubjectItem.isRoomCache()) {
                            if (isNewCacheStrategy() || !isLowInteractiveItem(postSubjectItem)) {
                                arrayList.add(postSubjectItem);
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        a.C0299a aVar2 = lg.a.f27369a;
                        String tag3 = getTAG();
                        int size2 = arrayList.size();
                        PostSubjectItem postSubjectItem2 = (PostSubjectItem) CollectionsKt.k0(arrayList);
                        if (postSubjectItem2 == null || (group = postSubjectItem2.getGroup()) == null) {
                            str = null;
                        } else {
                            str = group.getName();
                        }
                        PostSubjectItem postSubjectItem3 = (PostSubjectItem) CollectionsKt.k0(arrayList);
                        if (postSubjectItem3 != null) {
                            String title = postSubjectItem3.getTitle();
                            if (title == null || title.length() == 0) {
                                str2 = postSubjectItem3.getContent();
                            } else {
                                str2 = postSubjectItem3.getTitle();
                            }
                        } else {
                            str2 = null;
                        }
                        a.C0299a.f(aVar2, tag3, "explore-trySaveDataCache, " + size2 + "，name:" + str + "，content:" + str2, false, 4, (Object) null);
                        String j11 = o.j(new PostSubjectBean(arrayList, new Pager(Boolean.TRUE, "1", "", 0, 0), (Subject) null, (Group) null));
                        if (isNewCacheStrategy()) {
                            str3 = "post_explore_net_cache_exp_code";
                        } else {
                            str3 = "post_explore_net_cache_code";
                        }
                        String str5 = str3;
                        if (isNewCacheStrategy()) {
                            str4 = "post_explore_net_cache_exp";
                        } else {
                            str4 = "post_explore_net_cache";
                        }
                        String str6 = str4;
                        com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
                        int i14 = bVar.b().getInt(str5, 0);
                        int hashCode = j11.hashCode();
                        if (i14 != hashCode) {
                            a.C0299a.f(aVar2, getTAG(), "explore-SaveDataCache, oldCode:" + i14 + "，newCode:" + hashCode, false, 4, (Object) null);
                            bVar.b().putInt(str5, hashCode);
                            bVar.b().putString(str6, j11);
                            return;
                        }
                        a.C0299a.f(aVar2, getTAG(), "explore-trySaveDataCache, HashCode same:" + hashCode, false, 4, (Object) null);
                    }
                }
            }
        }
    }

    public final void deleteCacheRoom(PostSubjectItem postSubjectItem) {
        List<PostSubjectItem> items;
        PostSubjectBean postSubjectBean;
        List<PostSubjectItem> items2;
        List<PostSubjectItem> items3;
        Integer num;
        List<PostSubjectItem> items4;
        List<PostSubjectItem> items5;
        List<PostSubjectItem> items6;
        Intrinsics.h(postSubjectItem, WebConstants.FIELD_ITEM);
        PostSubjectBean postSubjectBean2 = this.roomCacheData;
        if (postSubjectBean2 != null && postSubjectBean2 != null && (items = postSubjectBean2.getItems()) != null && !items.isEmpty() && (postSubjectBean = this.roomCacheData) != null && (items2 = postSubjectBean.getItems()) != null && items2.contains(postSubjectItem) && !postSubjectItem.isRoomCacheListStart() && !postSubjectItem.isRoomCacheListEnd()) {
            PostSubjectBean postSubjectBean3 = this.roomCacheData;
            if (!(postSubjectBean3 == null || (items6 = postSubjectBean3.getItems()) == null)) {
                items6.remove(postSubjectItem);
            }
            PostSubjectBean postSubjectBean4 = this.roomCacheData;
            if (postSubjectBean4 != null && (items3 = postSubjectBean4.getItems()) != null) {
                if (items3.size() < 4) {
                    a.C0299a.f(lg.a.f27369a, getTAG(), "手动缓存已全部曝光，清除本地手动缓存", false, 4, (Object) null);
                    com.transsion.baselib.report.launch.b.f1681a.b().putString("room_cache_data", "");
                    PostSubjectBean postSubjectBean5 = this.roomCacheData;
                    if (postSubjectBean5 != null && (items5 = postSubjectBean5.getItems()) != null) {
                        items5.clear();
                        return;
                    }
                    return;
                }
                a.C0299a aVar = lg.a.f27369a;
                String tag = getTAG();
                PostSubjectBean postSubjectBean6 = this.roomCacheData;
                if (postSubjectBean6 == null || (items4 = postSubjectBean6.getItems()) == null) {
                    num = null;
                } else {
                    num = Integer.valueOf(items4.size());
                }
                a.C0299a.f(aVar, tag, "手动缓存已曝光部分，更改手动缓存 剩余：" + num, false, 4, (Object) null);
                com.transsion.baselib.report.launch.b.f1681a.b().putString("room_cache_data", o.j(this.roomCacheData));
            }
        }
    }

    public final boolean hasInsertRoomCache() {
        List<Object> list;
        com.transsion.postdetail.ui.adapter.i mAdapter;
        List<Object> data;
        com.transsion.postdetail.ui.adapter.i mAdapter2 = getMAdapter();
        if (mAdapter2 != null) {
            list = mAdapter2.getData();
        } else {
            list = null;
        }
        Collection collection = list;
        if (collection == null || collection.isEmpty() || (mAdapter = getMAdapter()) == null || (data = mAdapter.getData()) == null) {
            return false;
        }
        Iterator it = data.iterator();
        while (it.hasNext()) {
            if (((PostSubjectItem) it.next()).isRoomCacheListStart()) {
                return true;
            }
        }
        return false;
    }

    public void initViewModel() {
        b0 E;
        b0 D;
        RoomPostViewModel mViewModel = getMViewModel();
        if (!(mViewModel == null || (D = mViewModel.D()) == null)) {
            D.j(this, new c(new m4(this)));
        }
        RoomPostViewModel mViewModel2 = getMViewModel();
        if (!(mViewModel2 == null || (E = mViewModel2.E()) == null)) {
            E.j(this, new c(new n4(this)));
        }
        getTrendingRoomsViewModel().b().j(this, new c(new o4(this)));
        setOnNumNotExposureListener(new b(this));
    }

    public final void insertRoomCacheData() {
        List<Object> list;
        int cacheFirstIndex;
        RecyclerView recyclerView;
        com.transsion.postdetail.ui.adapter.i mAdapter = getMAdapter();
        RecyclerView.m mVar = null;
        if (mAdapter != null) {
            list = mAdapter.getData();
        } else {
            list = null;
        }
        Collection collection = list;
        if (collection != null && !collection.isEmpty() && !hasInsertRoomCache()) {
            updateCacheData();
        } else if (hasInsertRoomCache() && (cacheFirstIndex = getCacheFirstIndex()) > 0) {
            s sVar = (s) getMViewBinding();
            if (!(sVar == null || (recyclerView = sVar.f63541b) == null)) {
                mVar = recyclerView.getLayoutManager();
            }
            if (mVar instanceof LinearLayoutManager) {
                ((LinearLayoutManager) mVar).scrollToPositionWithOffset(cacheFirstIndex, 0);
            }
        }
    }

    public boolean isNeedInsertPublishPost() {
        return true;
    }

    public boolean isStaggeredPost() {
        return false;
    }

    public boolean isSwipeRefreshEnable() {
        return false;
    }

    public void lazyLoadData() {
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        String mParentTypeName = getMParentTypeName();
        a.C0299a.f(aVar, tag, "lazyLoadData parentTypeName:" + mParentTypeName, false, 4, (Object) null);
        super.lazyLoadData();
    }

    public void lazyLoadWithoutNet() {
        String str;
        super.lazyLoadWithoutNet();
        a.C0299a aVar = lg.a.f27369a;
        String tag = getTAG();
        if (isNewCacheStrategy()) {
            str = "实验组-新缓存策略";
        } else {
            str = "对照组-旧缓存策略";
        }
        a.C0299a.f(aVar, tag, "lazyLoadWithoutNet [AB:" + str + "]", false, 4, (Object) null);
        if (isNewCacheStrategy()) {
            RoomPostViewModel mViewModel = getMViewModel();
            if (mViewModel != null) {
                mViewModel.g0();
            }
        } else {
            RoomPostViewModel mViewModel2 = getMViewModel();
            if (mViewModel2 != null) {
                mViewModel2.e0();
            }
            RoomPostViewModel mViewModel3 = getMViewModel();
            if (mViewModel3 != null) {
                mViewModel3.h0();
            }
        }
        RoomPostViewModel mViewModel4 = getMViewModel();
        if (mViewModel4 != null) {
            mViewModel4.f0();
        }
    }

    public void loadData(boolean z10, boolean z11) {
        Context context = getContext();
        if (context != null) {
            if (z11) {
                Fragment parentFragment = getParentFragment();
                if (parentFragment instanceof aq.d) {
                    ((aq.d) parentFragment).F();
                }
            }
            RoomPostViewModel mViewModel = getMViewModel();
            if (mViewModel != null) {
                mViewModel.J(context, z10, z11, getMPage(), 8, this.insertPostId);
            }
        }
    }

    public final void loadMoreCacheData(boolean z10) {
        String string = com.transsion.baselib.report.launch.b.f1681a.b().getString("room_cache_data", "");
        if (string != null && string.length() != 0 && !z10) {
            return;
        }
        if (!m.f34545a.e()) {
            uh.b.f35468a.d(R$string.no_network_toast);
            return;
        }
        RoomPostViewModel mViewModel = getMViewModel();
        if (mViewModel != null) {
            mViewModel.K(false, getMPage(), 30, "");
        }
    }

    public void onCreate(Bundle bundle) {
        String str;
        String str2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String str3 = null;
        if (arguments != null) {
            str = arguments.getString("post_id");
        } else {
            str = null;
        }
        this.insertPostId = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str2 = arguments2.getString("ops");
        } else {
            str2 = null;
        }
        this.insertPostOps = str2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            str3 = arguments3.getString("parent_type");
        }
        setMParentTypeName(str3);
        a.C0299a.f(lg.a.f27369a, getTAG(), "Explore onCreate mParentTypeName:" + getMParentTypeName(), false, 4, (Object) null);
        initRoomCacheData();
    }

    public void onDestroyView() {
        t1 t1Var = this.saveExposedCacheJob;
        if (t1Var != null) {
            t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
        }
        super.onDestroyView();
        if (!isNewCacheStrategy()) {
            trySaveDataCache(false);
        }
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
            java.lang.String r0 = r5.d()
            if (r0 == 0) goto L_0x004c
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0014
            goto L_0x004c
        L_0x0014:
            aq.i r0 = r4.getTrendingRoomsViewModel()
            androidx.lifecycle.b0 r0 = r0.b()
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = r5.d()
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
            r5.o(r1)
            r5.p(r1)
        L_0x004c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.fragment.RoomPostExploreFragment.onHiddenChanged(boolean):void");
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
        String d11 = hVar.d();
        if (d11 != null && d11.length() != 0) {
            b0 b11 = getTrendingRoomsViewModel().b();
            String d12 = hVar.d();
            Intrinsics.e(d12);
            b11.q(new Pair(d12, hVar.e()));
            String g11 = hVar.g();
            if (!(g11 == null || g11.length() == 0)) {
                this.pageFrom = hVar.g();
                hVar.r((String) null);
            }
            hVar.o((String) null);
            hVar.p((String) null);
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        if (!isNewCacheStrategy()) {
            trySaveDataCache(true);
        }
    }

    public void onStop() {
        super.onStop();
        if (isNewCacheStrategy()) {
            saveExposedDataCache();
            trySaveDataCache(false);
        }
    }

    public String pageName() {
        return "room_home";
    }

    public PostAdapterFrom postAdapterFrom() {
        return PostAdapterFrom.DEFAULT;
    }

    public String subpageName() {
        return SUBPAGE_NAME;
    }

    public int tabIndex() {
        return 0;
    }

    public final void updateCacheData() {
        PostSubjectBean postSubjectBean;
        List<PostSubjectItem> items;
        int i11;
        int lastVisiblePosition = getLastVisiblePosition();
        if (lastVisiblePosition > 0 && (postSubjectBean = this.roomCacheData) != null && (items = postSubjectBean.getItems()) != null) {
            int i12 = lastVisiblePosition + 1;
            com.transsion.postdetail.ui.adapter.i mAdapter = getMAdapter();
            if (mAdapter != null) {
                i11 = mAdapter.getItemCount();
            } else {
                i11 = 0;
            }
            if (i12 < i11) {
                com.transsion.postdetail.ui.adapter.i mAdapter2 = getMAdapter();
                if (mAdapter2 != null) {
                    mAdapter2.o(i12, items);
                    return;
                }
                return;
            }
            com.transsion.postdetail.ui.adapter.i mAdapter3 = getMAdapter();
            if (mAdapter3 != null) {
                mAdapter3.o(lastVisiblePosition, items);
            }
        }
    }

    public void updateData(PostSubjectBean postSubjectBean) {
        super.updateData(postSubjectBean);
        if (isNewCacheStrategy()) {
            saveExposedDataCache();
        }
    }
}
