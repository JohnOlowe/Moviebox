/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import ak.q;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$m;
import aq.d;
import aq.h;
import com.blankj.utilcode.util.o;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tencent.mmkv.MMKV;
import com.tn.lib.widget.R$string;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.postdetail.bean.RoomCacheImage;
import com.transsion.postdetail.bean.RoomImageType;
import com.transsion.postdetail.ui.adapter.PostAdapterFrom;
import com.transsion.postdetail.ui.adapter.i;
import com.transsion.postdetail.ui.fragment.RoomPostBaseFragment;
import com.transsion.postdetail.ui.fragment.RoomPostExploreFragment$a;
import com.transsion.postdetail.ui.fragment.RoomPostExploreFragment$b;
import com.transsion.postdetail.ui.fragment.RoomPostExploreFragment$c;
import com.transsion.postdetail.ui.fragment.RoomPostExploreFragment$initViewModel$2$4;
import com.transsion.postdetail.ui.fragment.RoomPostExploreFragment$saveExposedDataCache$1;
import com.transsion.postdetail.ui.fragment.RoomPostExploreFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.postdetail.ui.fragment.RoomPostExploreFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.postdetail.ui.fragment.m4;
import com.transsion.postdetail.ui.fragment.n4;
import com.transsion.postdetail.ui.fragment.o4;
import com.transsion.postdetail.ui.fragment.p4;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import com.transsion.room.api.RoomHomeCacheEvent;
import com.transsion.usercenter.setting.labelsfeedback.a;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import ej.f;
import ej.f$a;
import hj.b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;
import kotlinx.coroutines.y0;
import lg.a$a;
import nh.m;
import so.s;
import uh.b$a;

public final class RoomPostExploreFragment
extends RoomPostBaseFragment {
    public static final RoomPostExploreFragment$a Companion;
    public static final String SUBPAGE_NAME = "room_home_explore";
    private int curExposurePosition;
    private String insertPostId;
    private String insertPostOps;
    private String pageFrom;
    private PostSubjectBean roomCacheData;
    private t1 saveExposedCacheJob;
    private final Lazy trendingRoomsViewModel$delegate;

    static {
        RoomPostExploreFragment$a roomPostExploreFragment$a;
        Companion = roomPostExploreFragment$a = new RoomPostExploreFragment$a(null);
    }

    public RoomPostExploreFragment() {
        Object object = Reflection.b(aq.i.class);
        RoomPostExploreFragment$special$$inlined$activityViewModels$default$1 roomPostExploreFragment$special$$inlined$activityViewModels$default$1 = new RoomPostExploreFragment$special$$inlined$activityViewModels$default$1(this);
        RoomPostExploreFragment$special$$inlined$activityViewModels$default$2 roomPostExploreFragment$special$$inlined$activityViewModels$default$2 = new RoomPostExploreFragment$special$$inlined$activityViewModels$default$2(this);
        this.trendingRoomsViewModel$delegate = object = FragmentViewModelLazyKt.a(this, (KClass)object, roomPostExploreFragment$special$$inlined$activityViewModels$default$1, roomPostExploreFragment$special$$inlined$activityViewModels$default$2);
    }

    public static /* synthetic */ Unit C0(RoomPostExploreFragment roomPostExploreFragment, PostSubjectBean postSubjectBean) {
        return RoomPostExploreFragment.initViewModel$lambda$5(roomPostExploreFragment, postSubjectBean);
    }

    public static /* synthetic */ Unit D0(RoomPostExploreFragment roomPostExploreFragment, Pair pair) {
        return RoomPostExploreFragment.initViewModel$lambda$7(roomPostExploreFragment, pair);
    }

    public static /* synthetic */ Unit E0(Ref$IntRef ref$IntRef, List list2, PostSubjectBean postSubjectBean, RoomPostExploreFragment roomPostExploreFragment, long l8, String string2, boolean bl) {
        return RoomPostExploreFragment.preloadImage$lambda$10$lambda$9$lambda$8(ref$IntRef, list2, postSubjectBean, roomPostExploreFragment, l8, string2, bl);
    }

    public static /* synthetic */ Unit F0(RoomPostExploreFragment roomPostExploreFragment, PostSubjectBean postSubjectBean) {
        return RoomPostExploreFragment.initViewModel$lambda$1(roomPostExploreFragment, postSubjectBean);
    }

    public static final /* synthetic */ int access$getCurExposurePosition$p(RoomPostExploreFragment roomPostExploreFragment) {
        return roomPostExploreFragment.curExposurePosition;
    }

    public static final /* synthetic */ boolean access$isNewCacheStrategy(RoomPostExploreFragment roomPostExploreFragment) {
        return roomPostExploreFragment.isNewCacheStrategy();
    }

    public static final /* synthetic */ void access$setCurExposurePosition$p(RoomPostExploreFragment roomPostExploreFragment, int n8) {
        roomPostExploreFragment.curExposurePosition = n8;
    }

    private final int getCacheFirstIndex() {
        Iterator iterator = this.getMAdapter();
        int n8 = -1;
        if (iterator != null && (iterator = ((BaseQuickAdapter)((Object)iterator)).getData()) != null) {
            boolean bl;
            iterator = iterator.iterator();
            int n9 = 0;
            while (bl = iterator.hasNext()) {
                PostSubjectItem postSubjectItem = (PostSubjectItem)iterator.next();
                bl = postSubjectItem.isRoomCacheListStart();
                if (bl) {
                    n8 = n9;
                    break;
                }
                ++n9;
            }
        }
        return n8;
    }

    private final int getLastVisiblePosition() {
        Object object = (s)this.getMViewBinding();
        Object object2 = null;
        boolean bl = (object = object != null && (object = ((s)object).b) != null ? ((RecyclerView)object).getLayoutManager() : null) instanceof LinearLayoutManager;
        if (bl) {
            object2 = object;
            object2 = (LinearLayoutManager)object;
        }
        if (object2 == null) {
            return -1;
        }
        return ((LinearLayoutManager)object2).findLastVisibleItemPosition();
    }

    private final List getPreloadImages(PostSubjectBean iterator) {
        ArrayList<Object> arrayList = new ArrayList<Object>();
        if ((iterator = ((PostSubjectBean)((Object)iterator)).getItems()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            while (bl = iterator.hasNext()) {
                Object object;
                Object object2;
                int n8;
                Object object3;
                PostSubjectItem postSubjectItem = (PostSubjectItem)iterator.next();
                Iterator iterator2 = postSubjectItem.getGroup();
                boolean bl2 = false;
                Serializable serializable = null;
                if (iterator2 != null && (iterator2 = ((Group)((Object)iterator2)).getAvatar()) != null) {
                    object3 = RoomImageType.ROOM_IMAGE;
                    n8 = object3.getValue();
                    object2 = 0;
                    object = new RoomCacheImage((String)((Object)iterator2), n8, (Integer)object2);
                    arrayList.add(object);
                }
                if ((iterator2 = postSubjectItem.getUser()) != null && (iterator2 = ((User)((Object)iterator2)).getAvatar()) != null) {
                    object3 = RoomImageType.AUTHOR_IMAGE;
                    n8 = object3.getValue();
                    serializable = Integer.valueOf(0);
                    object = new RoomCacheImage((String)((Object)iterator2), n8, (Integer)serializable);
                    arrayList.add(object);
                }
                if ((iterator2 = postSubjectItem.getMedia()) == null || (iterator2 = ((Media)((Object)iterator2)).getImage()) == null) continue;
                iterator2 = ((Iterable)((Object)iterator2)).iterator();
                while (bl2 = iterator2.hasNext()) {
                    int n9;
                    serializable = (Image)iterator2.next();
                    object = postSubjectItem.getMedia();
                    if (object == null || (object = ((Media)object).getImage()) == null) continue;
                    int n10 = object.size();
                    if (n10 > (n8 = 1)) {
                        object = ((Image)serializable).getUrl();
                        if (object == null) continue;
                        object2 = RoomImageType.POST_MORE;
                        n9 = ((RoomImageType)((Object)object2)).getValue();
                        serializable = ((Image)serializable).getWidth();
                        object3 = new RoomCacheImage((String)object, n9, (Integer)serializable);
                        arrayList.add(object3);
                        continue;
                    }
                    object = ((Image)serializable).getUrl();
                    if (object == null) continue;
                    object2 = RoomImageType.POST_SINGLE;
                    n9 = ((RoomImageType)((Object)object2)).getValue();
                    serializable = ((Image)serializable).getWidth();
                    object3 = new RoomCacheImage((String)object, n9, (Integer)serializable);
                    arrayList.add(object3);
                }
            }
        }
        return arrayList;
    }

    private final aq.i getTrendingRoomsViewModel() {
        return (aq.i)this.trendingRoomsViewModel$delegate.getValue();
    }

    private final void initRoomCacheData() {
        int n8;
        Object object = com.transsion.baselib.report.launch.b.a.b();
        Object object2 = "room_cache_data";
        String string2 = "";
        if ((object = ((MMKV)object).getString((String)object2, string2)) != null && (n8 = object.length()) != 0) {
            object2 = PostSubjectBean.class;
            this.roomCacheData = object = (PostSubjectBean)o.d((String)object, (Class)object2);
        }
    }

    private static final Unit initViewModel$lambda$1(RoomPostExploreFragment roomPostExploreFragment, PostSubjectBean postSubjectBean) {
        String string2;
        String string3;
        int n8;
        Object object;
        int n9;
        if (postSubjectBean != null && (n9 = postSubjectBean.isRefresh()) != 0 && (object = roomPostExploreFragment.insertPostOps) != null && (n9 = object.length()) != 0 && (object = postSubjectBean.getItems()) != null && (object = (PostSubjectItem)CollectionsKt.k0((List)object)) != null && (n8 = Intrinsics.c(string3 = ((PostSubjectItem)object).getPostId(), string2 = roomPostExploreFragment.insertPostId)) != 0 && ((string3 = ((PostSubjectItem)object).getOps()) == null || (n8 = string3.length()) == 0)) {
            string3 = roomPostExploreFragment.insertPostOps;
            ((PostSubjectItem)object).setOps(string3);
        }
        roomPostExploreFragment.updateData(postSubjectBean);
        return Unit.a;
    }

    private static final Unit initViewModel$lambda$5(RoomPostExploreFragment roomPostExploreFragment, PostSubjectBean postSubjectBean) {
        boolean bl;
        Object object;
        String string2;
        int n8;
        Object object2;
        int n9;
        RoomPostExploreFragment roomPostExploreFragment2 = roomPostExploreFragment;
        PostSubjectBean postSubjectBean2 = postSubjectBean;
        if (postSubjectBean != null && (n9 = postSubjectBean.isRefresh()) != 0 && (object2 = roomPostExploreFragment.insertPostOps) != null && (n9 = object2.length()) != 0 && (object2 = postSubjectBean.getItems()) != null && (object2 = (PostSubjectItem)CollectionsKt.k0((List)object2)) != null && (n8 = Intrinsics.c(string2 = ((PostSubjectItem)object2).getPostId(), object = roomPostExploreFragment.insertPostId)) != 0 && ((string2 = ((PostSubjectItem)object2).getOps()) == null || (n8 = string2.length()) == 0)) {
            string2 = roomPostExploreFragment2.insertPostOps;
            ((PostSubjectItem)object2).setOps(string2);
        }
        if (postSubjectBean2 == null) {
            return Unit.a;
        }
        object2 = postSubjectBean.getItems();
        n8 = 0;
        string2 = null;
        if (object2 != null) {
            object2 = object2.iterator();
        } else {
            n9 = 0;
            object2 = null;
        }
        if (object2 != null) {
            while (bl = object2.hasNext()) {
                object = (PostSubjectItem)object2.next();
                bl = ((PostSubjectItem)object).isVideo();
                if (!bl) continue;
                object2.remove();
            }
        }
        Object object3 = object2;
        int n10 = 1;
        RoomPostExploreFragment$initViewModel$2$4 roomPostExploreFragment$initViewModel$2$4 = null;
        int n11 = 0;
        int n12 = -1;
        object2 = new PostSubjectItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, false, null, false, null, false, false, false, false, null, n12, n10, null);
        bl = true;
        ((PostSubjectItem)object2).setRoomCacheListStart(bl);
        object3 = object;
        object = new PostSubjectItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, false, null, false, null, false, false, false, false, null, n12, n10, null);
        boolean bl2 = true;
        ((PostSubjectItem)object).setRoomCacheListEnd(bl2);
        object3 = postSubjectBean.getItems();
        if (object3 != null) {
            object3.add(0, object2);
        }
        if ((object2 = postSubjectBean.getItems()) != null) {
            object2.add(object);
        }
        if ((object2 = postSubjectBean.getItems()) != null) {
            object2 = ((Iterable)object2).iterator();
            while (bl = object2.hasNext()) {
                object = (PostSubjectItem)object2.next();
                bl2 = true;
                ((PostSubjectItem)object).setRoomCache(bl2);
            }
        }
        if ((n9 = (int)(roomPostExploreFragment.isNewCacheStrategy() ? 1 : 0)) != 0) {
            roomPostExploreFragment2.roomCacheData = postSubjectBean2;
            object2 = roomPostExploreFragment.getViewLifecycleOwner().getLifecycle();
            object = v.a(roomPostExploreFragment);
            object3 = y0.b();
            roomPostExploreFragment$initViewModel$2$4 = new RoomPostExploreFragment$initViewModel$2$4(postSubjectBean2, (Lifecycle)object2, null);
            n11 = 2;
            kotlinx.coroutines.i.d((n0)object, (CoroutineContext)object3, null, roomPostExploreFragment$initViewModel$2$4, n11, null);
        }
        object2 = roomPostExploreFragment.getPreloadImages(postSubjectBean);
        roomPostExploreFragment2.preloadImage((List)object2, postSubjectBean2);
        return Unit.a;
    }

    private static final Unit initViewModel$lambda$7(RoomPostExploreFragment roomPostExploreFragment, Pair object) {
        int n8;
        int n9;
        Object object2;
        if (object != null) {
            object2 = (String)((Pair)object).getFirst();
        } else {
            n9 = 0;
            object2 = null;
        }
        if (object2 != null && (n8 = object2.length()) != 0) {
            int n10;
            Object object3 = h.a;
            String string2 = ((h)object3).g();
            if (string2 != null && (n10 = string2.length()) != 0) {
                roomPostExploreFragment.pageFrom = string2 = ((h)object3).g();
                ((h)object3).r(null);
            }
            if ((object3 = roomPostExploreFragment.pageFrom) != null && (object3 = roomPostExploreFragment.getLogViewConfig()) != null && (object3 = ((b)object3).g()) != null) {
                string2 = "page_from";
                String string3 = roomPostExploreFragment.pageFrom;
                object3 = ((HashMap)object3).put(string2, string3);
            }
            if ((n10 = (object3 = roomPostExploreFragment.getParentFragment()) instanceof d) != 0) {
                object3 = (d)object3;
            } else {
                n8 = 0;
                object3 = null;
            }
            if (object3 != null) {
                string2 = roomPostExploreFragment.pageFrom;
                object3.y(string2);
            }
            roomPostExploreFragment.insertPostOps = object = (String)((Pair)object).getSecond();
            roomPostExploreFragment.insertPostId = object2;
            object = null;
            n9 = 1;
            RoomPostBaseFragment.loadData$default(roomPostExploreFragment, false, n9 != 0, n9, null);
            object2 = (s)roomPostExploreFragment.getMViewBinding();
            if (object2 != null && (object2 = ((s)object2).b) != null) {
                ((RecyclerView)object2).scrollToPosition(0);
            }
            roomPostExploreFragment.insertPostId = null;
            return Unit.a;
        }
        return Unit.a;
    }

    private final boolean isLowInteractiveItem(PostSubjectItem serializable) {
        long l8;
        long l9;
        long l10;
        Serializable serializable2 = ((PostSubjectItem)serializable).getStat();
        long l11 = 0L;
        long l12 = serializable2 != null && (serializable2 = ((Stat)serializable2).getLikeCount()) != null ? (Long)serializable2 : l11;
        serializable2 = ((PostSubjectItem)serializable).getStat();
        long l13 = serializable2 != null && (serializable2 = ((Stat)serializable2).getCommentCount()) != null ? (Long)serializable2 : l11;
        l12 += l13;
        serializable = ((PostSubjectItem)serializable).getStat();
        if (serializable != null && (serializable = ((Stat)serializable).getShareCount()) != null) {
            l11 = (Long)serializable;
        }
        if ((l10 = (l9 = (l12 += l11) - (l8 = (long)10)) == 0L ? 0 : (l9 < 0L ? -1 : 1)) < 0) {
            l10 = 1;
        } else {
            l10 = 0;
            serializable = null;
        }
        return (boolean)l10;
    }

    private final boolean isNewCacheStrategy() {
        boolean bl;
        boolean bl2;
        RoomPostViewModel roomPostViewModel = this.getMViewModel();
        boolean bl3 = false;
        if (roomPostViewModel != null && (bl2 = roomPostViewModel.X()) == (bl = true)) {
            bl3 = bl;
        }
        return bl3;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void preloadImage(List list2, PostSubjectBean postSubjectBean) {
        Iterator iterator;
        Object object;
        Object object2;
        block23: {
            try {
                object2 = Result.Companion;
                object2 = new Ref$IntRef();
                object = list2;
                object = list2;
                iterator = object.iterator();
                break block23;
            }
            catch (Throwable throwable) {}
            Result$Companion result$Companion = Result.Companion;
            Object object3 = ResultKt.a(throwable);
            Result.constructor-impl(object3);
            return;
        }
        while (true) {
            String string2;
            Object object4;
            int n8;
            int n9;
            Object object5;
            Object object6;
            int n10;
            Object object7;
            boolean bl;
            int n11;
            Object object8;
            int n12;
            int n13;
            int n14;
            int n15;
            Object object9;
            int n16;
            block30: {
                block25: {
                    block29: {
                        block28: {
                            int n17;
                            block27: {
                                block26: {
                                    int n18;
                                    block24: {
                                        int n19;
                                        String string3;
                                        boolean bl2;
                                        if (!(bl2 = iterator.hasNext())) {
                                            object2 = Unit.a;
                                            Result.constructor-impl(object2);
                                            return;
                                        }
                                        object = iterator.next();
                                        object = (RoomCacheImage)object;
                                        n16 = ((RoomCacheImage)object).getType();
                                        object9 = RoomImageType.ROOM_IMAGE;
                                        n17 = object9.getValue();
                                        n18 = 16;
                                        n15 = 36;
                                        n14 = 240;
                                        n13 = 0;
                                        n12 = 540;
                                        if (n16 == n17) {
                                            object8 = f.a;
                                            string3 = ((RoomCacheImage)object).getUrl();
                                            n19 = a.b(n15);
                                            n11 = 4;
                                            bl = false;
                                            object7 = null;
                                            n10 = 1;
                                            object6 = f$a.e((f$a)object8, string3, n19, false, n10 != 0, n11, null);
                                        } else {
                                            object5 = RoomImageType.AUTHOR_IMAGE;
                                            n17 = object5.getValue();
                                            if (n16 == n17) {
                                                object8 = f.a;
                                                string3 = ((RoomCacheImage)object).getUrl();
                                                n19 = a.b(n18);
                                                n11 = 4;
                                                bl = false;
                                                object7 = null;
                                                n10 = 1;
                                                object6 = f$a.e((f$a)object8, string3, n19, false, n10 != 0, n11, null);
                                            } else {
                                                object5 = RoomImageType.POST_SINGLE;
                                                n17 = object5.getValue();
                                                if (n16 == n17) {
                                                    object8 = f.a;
                                                    string3 = ((RoomCacheImage)object).getUrl();
                                                    object6 = ((RoomCacheImage)object).getWidth();
                                                    if (object6 != null) {
                                                        n16 = (Integer)object6;
                                                    } else {
                                                        n16 = 0;
                                                        object6 = null;
                                                    }
                                                    n19 = n16 > n12 ? (n16 = a.b(n14)) : n12;
                                                    n11 = 4;
                                                    bl = false;
                                                    object7 = null;
                                                    n10 = 1;
                                                    object6 = f$a.e((f$a)object8, string3, n19, false, n10 != 0, n11, null);
                                                } else {
                                                    object5 = RoomImageType.POST_MORE;
                                                    n17 = object5.getValue();
                                                    if (n16 == n17) {
                                                        object8 = f.a;
                                                        string3 = ((RoomCacheImage)object).getUrl();
                                                        n16 = 180;
                                                        n19 = a.b(n16);
                                                        n11 = 4;
                                                        bl = false;
                                                        object7 = null;
                                                        n10 = 1;
                                                        object6 = f$a.e((f$a)object8, string3, n19, false, n10 != 0, n11, null);
                                                    } else {
                                                        object8 = f.a;
                                                        string3 = ((RoomCacheImage)object).getUrl();
                                                        n19 = a.b(n14);
                                                        n11 = 4;
                                                        bl = false;
                                                        object7 = null;
                                                        n10 = 1;
                                                        object6 = f$a.e((f$a)object8, string3, n19, false, n10 != 0, n11, null);
                                                    }
                                                }
                                            }
                                        }
                                        object8 = object6;
                                        n16 = ((RoomCacheImage)object).getType();
                                        n17 = object9.getValue();
                                        if (n16 != n17) break block24;
                                        n16 = a.b(n15);
                                        break block25;
                                    }
                                    object5 = RoomImageType.AUTHOR_IMAGE;
                                    n17 = object5.getValue();
                                    if (n16 != n17) break block26;
                                    n16 = a.b(n18);
                                    break block25;
                                }
                                object5 = RoomImageType.POST_SINGLE;
                                n17 = object5.getValue();
                                if (n16 != n17) break block27;
                                object6 = ((RoomCacheImage)object).getWidth();
                                if (object6 != null) {
                                    n16 = (Integer)object6;
                                } else {
                                    n16 = 0;
                                    object6 = null;
                                }
                                if (n16 <= n12) break block28;
                                n16 = a.b(n14);
                                break block25;
                            }
                            object5 = RoomImageType.POST_MORE;
                            n17 = object5.getValue();
                            if (n16 != n17) break block29;
                            object6 = ((RoomCacheImage)object).getWidth();
                            if (object6 != null) {
                                n16 = (Integer)object6;
                            } else {
                                n16 = 0;
                                object6 = null;
                            }
                            if (n16 <= n12) break block28;
                            n16 = a.b(n14);
                            break block25;
                        }
                        n9 = n12;
                        break block30;
                    }
                    object6 = f.a;
                    n16 = ((f$a)object6).c();
                }
                n9 = n16;
            }
            n16 = ((RoomCacheImage)object).getType();
            int n20 = object9.getValue();
            if (n16 == n20) {
                object6 = f.a;
                object7 = ((RoomCacheImage)object).getUrl();
                n8 = 4;
                n10 = 180;
                n11 = 0;
                bl = true;
                object4 = object6;
                object7 = f$a.e((f$a)object6, (String)object7, n10, false, bl, n8, null);
                string2 = ((RoomCacheImage)object).getUrl();
                n8 = 8;
                n11 = 180;
                bl = false;
                f$a.j((f$a)object6, (String)object7, string2, n11, null, n8, null);
                object7 = ((RoomCacheImage)object).getUrl();
                n8 = 4;
                n10 = 120;
                n11 = 0;
                bl = true;
                object7 = f$a.e((f$a)object6, (String)object7, n10, false, bl, n8, null);
                string2 = ((RoomCacheImage)object).getUrl();
                n8 = 8;
                n11 = 120;
                bl = false;
                f$a.j((f$a)object6, (String)object7, string2, n11, null, n8, null);
            }
            if ((n16 = ((RoomCacheImage)object).getType()) == (n20 = (object9 = RoomImageType.POST_SINGLE).getValue())) {
                object6 = ((RoomCacheImage)object).getWidth();
                if (object6 != null) {
                    n13 = (Integer)object6;
                }
                if (n13 > n12) {
                    object6 = f.a;
                    object7 = ((RoomCacheImage)object).getUrl();
                    n8 = 4;
                    n10 = 540;
                    n11 = 0;
                    bl = true;
                    object4 = object6;
                    object7 = f$a.e((f$a)object6, (String)object7, n10, false, bl, n8, null);
                    string2 = ((RoomCacheImage)object).getUrl();
                    n8 = 8;
                    n11 = 540;
                    bl = false;
                    f$a.j((f$a)object6, (String)object7, string2, n11, null, n8, null);
                    object7 = ((RoomCacheImage)object).getUrl();
                    n8 = 4;
                    n10 = 360;
                    n11 = 0;
                    bl = true;
                    object7 = f$a.e((f$a)object6, (String)object7, n10, false, bl, n8, null);
                    string2 = ((RoomCacheImage)object).getUrl();
                    n8 = 8;
                    n11 = 360;
                    bl = false;
                    f$a.j((f$a)object6, (String)object7, string2, n11, null, n8, null);
                } else {
                    object6 = f.a;
                    String string4 = ((RoomCacheImage)object).getUrl();
                    int n21 = 4;
                    int n22 = 720;
                    int n23 = 0;
                    boolean bl3 = true;
                    string4 = f$a.e((f$a)object6, string4, n22, false, bl3, n21, null);
                    String string5 = ((RoomCacheImage)object).getUrl();
                    n21 = 8;
                    n23 = 720;
                    bl3 = false;
                    f$a.j((f$a)object6, string4, string5, n23, null, n21, null);
                }
            }
            object9 = lg.a.a;
            object5 = "ImageHelper";
            object6 = new StringBuilder();
            Object object10 = "preload url=";
            ((StringBuilder)object6).append((String)object10);
            ((StringBuilder)object6).append((String)object8);
            object10 = ((StringBuilder)object6).toString();
            n14 = 4;
            n13 = 0;
            n15 = 0;
            a$a.f((a$a)object9, (String)object5, (String)object10, false, n14, null);
            long l8 = System.currentTimeMillis();
            f$a f$a = f.a;
            object4 = ((RoomCacheImage)object).getUrl();
            object = object7;
            object6 = object2;
            object9 = list2;
            object5 = postSubjectBean;
            object10 = this;
            object7 = new p4((Ref$IntRef)object2, list2, postSubjectBean, this, l8, (String)object8);
            f$a.i((String)object8, (String)object4, n9, (Function1)object7);
        }
    }

    private static final Unit preloadImage$lambda$10$lambda$9$lambda$8(Ref$IntRef object, List object2, PostSubjectBean object3, RoomPostExploreFragment object4, long l8, String string2, boolean n8) {
        int n9 = 1;
        if (n8 != 0) {
            String string3;
            n8 = ((Ref$IntRef)object).element + n9;
            ((Ref$IntRef)object).element = n8;
            int n10 = object2.size();
            if (n8 == n10) {
                a$a a$a = lg.a.a;
                int n11 = ((Ref$IntRef)object).element;
                object2 = new StringBuilder();
                ((StringBuilder)object2).append("count  =");
                ((StringBuilder)object2).append(n11);
                String string4 = ((StringBuilder)object2).toString();
                int n12 = 4;
                String string5 = "ImageHelper";
                a$a.f(a$a, string5, string4, false, n12, null);
                object = com.transsion.baselib.report.launch.b.a.b();
                string3 = o.j(object3);
                ((MMKV)object).putString("room_cache_data", string3);
                object = new RoomHomeCacheEvent(n9 != 0);
                object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
                string3 = RoomHomeCacheEvent.class.getName();
                String string6 = "getName(...)";
                Intrinsics.g(string3, string6);
                long l9 = 0L;
                ((FlowEventBus)object2).postEvent(string3, object, l9);
                ((RoomPostExploreFragment)object4).roomCacheData = object3;
                n11 = super.getLastVisiblePosition();
                ((RoomPostBaseFragment)object4).updateRoomCacheData(n11, (PostSubjectBean)object3);
            }
            long l10 = System.currentTimeMillis() - l8;
            object3 = lg.a.a;
            object4 = new StringBuilder();
            ((StringBuilder)object4).append("\u9884\u52a0\u8f7d\u6210\u529f  url=");
            ((StringBuilder)object4).append(string2);
            ((StringBuilder)object4).append(" duration=");
            ((StringBuilder)object4).append(l10);
            String string7 = ((StringBuilder)object4).toString();
            int n13 = 4;
            n8 = 0;
            string3 = null;
            object4 = "ImageHelper";
            a$a.f((a$a)object3, (String)object4, string7, false, n13, null);
        } else {
            int n14;
            ((Ref$IntRef)object).element = n14 = ((Ref$IntRef)object).element + n9;
            object3 = lg.a.a;
            object = new StringBuilder();
            ((StringBuilder)object).append(string2);
            object2 = " \u9884\u52a0\u8f7d\u5931\u8d25";
            ((StringBuilder)object).append((String)object2);
            String string8 = ((StringBuilder)object).toString();
            int n15 = 4;
            n8 = 0;
            Object var15_16 = null;
            object4 = "ImageHelper";
            a$a.f((a$a)object3, (String)object4, string8, false, n15, null);
        }
        return Unit.a;
    }

    private final void saveExposedDataCache() {
        Object object = this.getMAdapter();
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (object = CollectionsKt.R0((Iterable)object)) != null) {
            RoomPostViewModel roomPostViewModel = this.getMViewModel();
            int n8 = roomPostViewModel != null ? roomPostViewModel.F() : 24;
            t1 t12 = this.saveExposedCacheJob;
            if (t12 != null) {
                int n9 = 1;
                t1$a.b(t12, null, n9, null);
            }
            LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
            i0 i02 = y0.b();
            RoomPostExploreFragment$saveExposedDataCache$1 roomPostExploreFragment$saveExposedDataCache$1 = new RoomPostExploreFragment$saveExposedDataCache$1((List)object, this, n8, null);
            int n10 = 2;
            this.saveExposedCacheJob = object = kotlinx.coroutines.i.d(lifecycleCoroutineScope, i02, null, roomPostExploreFragment$saveExposedDataCache$1, n10, null);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void trySaveDataCache(boolean bl) {
        int n8;
        int n9;
        a$a a$a = lg.a.a;
        Object object = this.getTAG();
        Object object2 = this.getMAdapter();
        Object object3 = null;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            n9 = object2.size();
            object2 = n9;
        } else {
            n9 = 0;
            object2 = null;
        }
        int n10 = this.curExposurePosition;
        Object object4 = new StringBuilder();
        Object object5 = "trySaveDataCache,";
        ((StringBuilder)object4).append((String)object5);
        ((StringBuilder)object4).append(bl);
        Object object6 = ", size:";
        ((StringBuilder)object4).append((String)object6);
        ((StringBuilder)object4).append(object2);
        ((StringBuilder)object4).append(", curExposurePosition:");
        ((StringBuilder)object4).append(n10);
        Object object7 = ((StringBuilder)object4).toString();
        int n11 = 4;
        int n12 = 0;
        CharSequence charSequence = null;
        object4 = null;
        object2 = a$a;
        a$a.f(a$a, (String)object, (String)object7, false, n11, null);
        object2 = this.getMAdapter();
        if (object2 == null) return;
        if ((object2 = ((BaseQuickAdapter)object2).getData()) == null) return;
        int n13 = object2.size();
        n9 = this.isNewCacheStrategy() ? 1 : 0;
        if (n9 != 0) {
            n9 = 8;
            if (n13 < n9) {
                n9 = n13;
            }
        } else {
            n9 = this.curExposurePosition;
            n8 = n13 - n9;
            n10 = 9;
            n9 = n8 < n10 ? n13 - n9 : n10;
        }
        if (n9 <= 0) {
            return;
        }
        n8 = this.isNewCacheStrategy() ? 1 : 0;
        if (n8 != 0) {
            if (n13 < n9) return;
        } else if (n13 <= n9) return;
        object = this.getTAG();
        int n14 = n13 - n9;
        object7 = this.getMAdapter();
        if (object7 != null && (object7 = ((BaseQuickAdapter)object7).getData()) != null) {
            n10 = object7.size();
            object7 = n10;
        } else {
            n10 = 0;
            object7 = null;
        }
        object4 = new StringBuilder();
        String string2 = "explore-trySaveDataCache, ";
        ((StringBuilder)object4).append(string2);
        ((StringBuilder)object4).append(n14);
        object5 = "\uff0c ";
        ((StringBuilder)object4).append((String)object5);
        ((StringBuilder)object4).append(n9);
        ((StringBuilder)object4).append((String)object6);
        ((StringBuilder)object4).append(object7);
        object7 = ((StringBuilder)object4).toString();
        n11 = 4;
        n12 = 0;
        charSequence = null;
        object4 = null;
        object2 = a$a;
        a$a.f(a$a, (String)object, (String)object7, false, n11, null);
        object6 = this.getMAdapter();
        if (object6 == null) return;
        if ((object6 = ((BaseQuickAdapter)object6).getData()) == null) return;
        if ((object6 = object6.subList(n14, n13)) == null) {
            return;
        }
        object2 = new ArrayList();
        object6 = ((Iterable)object6).iterator();
        while ((n8 = (int)(object6.hasNext() ? 1 : 0)) != 0) {
            object = (PostSubjectItem)object6.next();
            n10 = ((PostSubjectItem)object).getBuiltIn() ? 1 : 0;
            if (n10 != 0 || (n10 = (int)(((PostSubjectItem)object).isRoomCache() ? 1 : 0)) != 0 || (n10 = (int)(this.isNewCacheStrategy() ? 1 : 0)) == 0 && (n10 = (int)(this.isLowInteractiveItem((PostSubjectItem)object) ? 1 : 0)) != 0) continue;
            object2.add(object);
        }
        bl = object2.isEmpty();
        if (bl) {
            return;
        }
        object6 = lg.a.a;
        object7 = this.getTAG();
        n8 = object2.size();
        object4 = (PostSubjectItem)CollectionsKt.k0(object2);
        object4 = object4 != null && (object4 = ((PostSubjectItem)object4).getGroup()) != null ? ((Group)object4).getName() : null;
        object5 = (PostSubjectItem)CollectionsKt.k0(object2);
        if (object5 != null) {
            charSequence = ((PostSubjectItem)object5).getTitle();
            object5 = charSequence != null && (n12 = charSequence.length()) != 0 ? ((PostSubjectItem)object5).getTitle() : ((PostSubjectItem)object5).getContent();
        } else {
            n11 = 0;
            object5 = null;
        }
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append(string2);
        ((StringBuilder)charSequence).append(n8);
        ((StringBuilder)charSequence).append("\uff0cname:");
        ((StringBuilder)charSequence).append((String)object4);
        ((StringBuilder)charSequence).append("\uff0ccontent:");
        ((StringBuilder)charSequence).append((String)object5);
        object4 = ((StringBuilder)charSequence).toString();
        n12 = 4;
        a$a = null;
        n11 = 0;
        object5 = null;
        object = object6;
        a$a.f((a$a)object6, (String)object7, (String)object4, false, n12, null);
        Object object8 = Boolean.TRUE;
        n10 = 0;
        object7 = null;
        Integer n15 = 0;
        Integer n16 = 0;
        string2 = "1";
        String string3 = "";
        Object object9 = object;
        object = new Pager((Boolean)object8, string2, string3, n15, n16);
        object4 = new PostSubjectBean((List)object2, (Pager)object, null, null);
        object2 = o.j(object4);
        n8 = this.isNewCacheStrategy() ? 1 : 0;
        object = n8 != 0 ? "post_explore_net_cache_exp_code" : "post_explore_net_cache_code";
        object3 = object;
        n8 = this.isNewCacheStrategy() ? 1 : 0;
        object = n8 != 0 ? "post_explore_net_cache_exp" : "post_explore_net_cache";
        object9 = object;
        object8 = com.transsion.baselib.report.launch.b.a;
        object = ((com.transsion.baselib.report.launch.b)object8).b();
        n8 = ((MMKV)object).getInt((String)object3, 0);
        int n17 = ((String)object2).hashCode();
        if (n8 == n17) {
            object7 = this.getTAG();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("explore-trySaveDataCache, HashCode same:");
            ((StringBuilder)object2).append(n17);
            object4 = ((StringBuilder)object2).toString();
            n12 = 4;
            a$a = null;
            n11 = 0;
            object5 = null;
            object = object6;
            a$a.f((a$a)object6, (String)object7, (String)object4, false, n12, null);
            return;
        }
        object7 = this.getTAG();
        object4 = new StringBuilder();
        ((StringBuilder)object4).append("explore-SaveDataCache, oldCode:");
        ((StringBuilder)object4).append(n8);
        ((StringBuilder)object4).append("\uff0cnewCode:");
        ((StringBuilder)object4).append(n17);
        object4 = ((StringBuilder)object4).toString();
        n12 = 4;
        a$a = null;
        n11 = 0;
        object5 = null;
        object = object6;
        a$a.f((a$a)object6, (String)object7, (String)object4, false, n12, null);
        ((com.transsion.baselib.report.launch.b)object8).b().putInt((String)object3, n17);
        object6 = ((com.transsion.baselib.report.launch.b)object8).b();
        ((MMKV)object6).putString((String)object9, (String)object2);
    }

    public final void deleteCacheRoom(PostSubjectItem object) {
        int n8;
        int n9;
        Intrinsics.h(object, "item");
        Object object2 = this.roomCacheData;
        if (object2 != null && object2 != null && (object2 = ((PostSubjectBean)object2).getItems()) != null && (n9 = object2.isEmpty()) == 0 && (object2 = this.roomCacheData) != null && (object2 = ((PostSubjectBean)object2).getItems()) != null && (n9 = object2.contains(object)) == (n8 = 1) && (n9 = ((PostSubjectItem)object).isRoomCacheListStart()) == 0 && (n9 = ((PostSubjectItem)object).isRoomCacheListEnd()) == 0) {
            object2 = this.roomCacheData;
            if (object2 != null && (object2 = ((PostSubjectBean)object2).getItems()) != null) {
                object2.remove(object);
            }
            if ((object = this.roomCacheData) != null && (object = ((PostSubjectBean)object).getItems()) != null) {
                int n10 = object.size();
                n9 = 4;
                String string2 = "room_cache_data";
                if (n10 < n9) {
                    a$a a$a = lg.a.a;
                    String string3 = this.getTAG();
                    int n11 = 4;
                    String string4 = "\u624b\u52a8\u7f13\u5b58\u5df2\u5168\u90e8\u66dd\u5149\uff0c\u6e05\u9664\u672c\u5730\u624b\u52a8\u7f13\u5b58";
                    a$a.f(a$a, string3, string4, false, n11, null);
                    object = com.transsion.baselib.report.launch.b.a.b();
                    object2 = "";
                    ((MMKV)object).putString(string2, (String)object2);
                    object = this.roomCacheData;
                    if (object != null && (object = ((PostSubjectBean)object).getItems()) != null) {
                        object.clear();
                    }
                } else {
                    a$a a$a = lg.a.a;
                    String string5 = this.getTAG();
                    object = this.roomCacheData;
                    if (object != null && (object = ((PostSubjectBean)object).getItems()) != null) {
                        n10 = object.size();
                        object = n10;
                    } else {
                        n10 = 0;
                        object = null;
                    }
                    object2 = new StringBuilder();
                    ((StringBuilder)object2).append("\u624b\u52a8\u7f13\u5b58\u5df2\u66dd\u5149\u90e8\u5206\uff0c\u66f4\u6539\u624b\u52a8\u7f13\u5b58 \u5269\u4f59\uff1a");
                    ((StringBuilder)object2).append(object);
                    String string6 = ((StringBuilder)object2).toString();
                    int n12 = 4;
                    a$a.f(a$a, string5, string6, false, n12, null);
                    object = com.transsion.baselib.report.launch.b.a.b();
                    object2 = o.j(this.roomCacheData);
                    ((MMKV)object).putString(string2, (String)object2);
                }
            }
        }
    }

    public final boolean hasInsertRoomCache() {
        boolean bl;
        Object object = this.getMAdapter();
        if (object != null) {
            object = ((BaseQuickAdapter)object).getData();
        } else {
            bl = false;
            object = null;
        }
        object = (Collection)object;
        if (object != null && !(bl = object.isEmpty()) && (object = this.getMAdapter()) != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            boolean bl2;
            object = ((Iterable)object).iterator();
            while (bl2 = object.hasNext()) {
                PostSubjectItem postSubjectItem = (PostSubjectItem)object.next();
                bl2 = postSubjectItem.isRoomCacheListStart();
                if (!bl2) continue;
                return true;
            }
        }
        return false;
    }

    public void initViewModel() {
        RoomPostExploreFragment$c roomPostExploreFragment$c;
        Function1 function1;
        Object object = this.getMViewModel();
        if (object != null && (object = ((RoomPostViewModel)object).D()) != null) {
            function1 = new m4(this);
            roomPostExploreFragment$c = new RoomPostExploreFragment$c(function1);
            ((LiveData)object).j(this, roomPostExploreFragment$c);
        }
        if ((object = this.getMViewModel()) != null && (object = ((RoomPostViewModel)object).E()) != null) {
            function1 = new n4(this);
            roomPostExploreFragment$c = new RoomPostExploreFragment$c(function1);
            ((LiveData)object).j(this, roomPostExploreFragment$c);
        }
        object = this.getTrendingRoomsViewModel().b();
        function1 = new o4(this);
        roomPostExploreFragment$c = new RoomPostExploreFragment$c(function1);
        ((LiveData)object).j(this, roomPostExploreFragment$c);
        object = new RoomPostExploreFragment$b(this);
        this.setOnNumNotExposureListener((q)object);
    }

    public final void insertRoomCacheData() {
        int n8;
        Object object = this.getMAdapter();
        RecyclerView$m recyclerView$m = null;
        if (object != null) {
            object = ((BaseQuickAdapter)object).getData();
        } else {
            n8 = 0;
            object = null;
        }
        object = (Collection)object;
        if (object != null && (n8 = object.isEmpty()) == 0 && (n8 = this.hasInsertRoomCache()) == 0) {
            this.updateCacheData();
        } else {
            n8 = this.hasInsertRoomCache();
            if (n8 != 0 && (n8 = this.getCacheFirstIndex()) > 0) {
                boolean bl;
                Object object2 = (s)this.getMViewBinding();
                if (object2 != null && (object2 = ((s)object2).b) != null) {
                    recyclerView$m = ((RecyclerView)object2).getLayoutManager();
                }
                if (bl = recyclerView$m instanceof LinearLayoutManager) {
                    recyclerView$m = (LinearLayoutManager)recyclerView$m;
                    bl = false;
                    object2 = null;
                    ((LinearLayoutManager)recyclerView$m).scrollToPositionWithOffset(n8, 0);
                }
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
        a$a a$a = lg.a.a;
        String string2 = this.getTAG();
        String string3 = this.getMParentTypeName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("lazyLoadData parentTypeName:");
        stringBuilder.append(string3);
        string3 = stringBuilder.toString();
        a$a.f(a$a, string2, string3, false, 4, null);
        super.lazyLoadData();
    }

    public void lazyLoadWithoutNet() {
        super.lazyLoadWithoutNet();
        Object object = lg.a.a;
        String string2 = this.getTAG();
        boolean bl = this.isNewCacheStrategy();
        String string3 = bl ? "\u5b9e\u9a8c\u7ec4-\u65b0\u7f13\u5b58\u7b56\u7565" : "\u5bf9\u7167\u7ec4-\u65e7\u7f13\u5b58\u7b56\u7565";
        StringBuilder stringBuilder = new StringBuilder();
        String string4 = "lazyLoadWithoutNet [AB:";
        stringBuilder.append(string4);
        stringBuilder.append(string3);
        stringBuilder.append("]");
        string3 = stringBuilder.toString();
        int n8 = 4;
        stringBuilder = null;
        a$a.f((a$a)object, string2, string3, false, n8, null);
        boolean bl2 = this.isNewCacheStrategy();
        if (bl2) {
            object = this.getMViewModel();
            if (object != null) {
                ((RoomPostViewModel)object).g0();
            }
        } else {
            object = this.getMViewModel();
            if (object != null) {
                ((RoomPostViewModel)object).e0();
            }
            if ((object = this.getMViewModel()) != null) {
                ((RoomPostViewModel)object).h0();
            }
        }
        if ((object = this.getMViewModel()) != null) {
            ((RoomPostViewModel)object).f0();
        }
    }

    public void loadData(boolean bl, boolean bl2) {
        Context context = this.getContext();
        if (context != null) {
            Object object;
            boolean bl3;
            if (bl2 && (bl3 = (object = this.getParentFragment()) instanceof d)) {
                object = (d)object;
                object.F();
            }
            if ((object = this.getMViewModel()) != null) {
                String string2 = this.getMPage();
                int n8 = 8;
                String string3 = this.insertPostId;
                bl3 = bl;
                ((RoomPostViewModel)object).J(context, bl, bl2, string2, n8, string3);
            }
        }
    }

    public final void loadMoreCacheData(boolean bl) {
        int n8;
        Object object = com.transsion.baselib.report.launch.b.a.b();
        String string2 = "room_cache_data";
        String string3 = "";
        if ((object = ((MMKV)object).getString(string2, string3)) != null && (n8 = object.length()) != 0 && !bl) {
            return;
        }
        Object object2 = m.a;
        bl = ((m)object2).e();
        if (!bl) {
            object2 = uh.b.a;
            n8 = R$string.no_network_toast;
            ((b$a)object2).d(n8);
            return;
        }
        object2 = this.getMViewModel();
        if (object2 != null) {
            object = this.getMPage();
            int n9 = 30;
            ((RoomPostViewModel)object2).K(false, (String)object, n9, string3);
        }
    }

    public void onCreate(Bundle object) {
        Object object2;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        CharSequence charSequence = null;
        if (object != null) {
            object2 = "post_id";
            object = ((BaseBundle)object).getString((String)object2);
        } else {
            object = null;
        }
        this.insertPostId = object;
        object = this.getArguments();
        if (object != null) {
            object2 = "ops";
            object = ((BaseBundle)object).getString((String)object2);
        } else {
            object = null;
        }
        this.insertPostOps = object;
        object = this.getArguments();
        if (object != null) {
            charSequence = ((BaseBundle)object).getString("parent_type");
        }
        this.setMParentTypeName((String)charSequence);
        object2 = lg.a.a;
        String string2 = this.getTAG();
        object = this.getMParentTypeName();
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("Explore onCreate mParentTypeName:");
        ((StringBuilder)charSequence).append((String)object);
        String string3 = ((StringBuilder)charSequence).toString();
        a$a.f((a$a)object2, string2, string3, false, 4, null);
        this.initRoomCacheData();
    }

    public void onDestroyView() {
        t1 t12 = this.saveExposedCacheJob;
        if (t12 != null) {
            int n8 = 1;
            t1$a.b(t12, null, n8, null);
        }
        super.onDestroyView();
        boolean bl = this.isNewCacheStrategy();
        if (!bl) {
            bl = false;
            t12 = null;
            this.trySaveDataCache(false);
        }
    }

    public void onHiddenChanged(boolean bl) {
        int n8;
        h h9;
        Object object;
        super.onHiddenChanged(bl);
        if (!bl && (object = (h9 = h.a).d()) != null && (n8 = object.length()) != 0) {
            object = this.getTrendingRoomsViewModel().b();
            String string2 = h9.d();
            Intrinsics.e(string2);
            String string3 = h9.e();
            Pair pair = new Pair(string2, string3);
            ((b0)object).q(pair);
            object = h9.g();
            pair = null;
            if (object != null && (n8 = object.length()) != 0) {
                this.pageFrom = object = h9.g();
                h9.r(null);
            }
            h9.o(null);
            h9.p(null);
        }
    }

    public void onItemHeaderClick(PostSubjectItem postSubjectItem) {
        this.openUserCenter(postSubjectItem);
    }

    public String onItemHeaderModuleName() {
        return "group";
    }

    public void onResume() {
        int n8;
        super.onResume();
        h h9 = h.a;
        Object object = h9.d();
        if (object != null && (n8 = object.length()) != 0) {
            object = this.getTrendingRoomsViewModel().b();
            String string2 = h9.d();
            Intrinsics.e(string2);
            String string3 = h9.e();
            Pair pair = new Pair(string2, string3);
            ((b0)object).q(pair);
            object = h9.g();
            pair = null;
            if (object != null && (n8 = object.length()) != 0) {
                this.pageFrom = object = h9.g();
                h9.r(null);
            }
            h9.o(null);
            h9.p(null);
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        String string2 = "outState";
        Intrinsics.h(bundle, string2);
        super.onSaveInstanceState(bundle);
        boolean bl = this.isNewCacheStrategy();
        if (!bl) {
            bl = true;
            this.trySaveDataCache(bl);
        }
    }

    public void onStop() {
        super.onStop();
        boolean bl = this.isNewCacheStrategy();
        if (bl) {
            this.saveExposedDataCache();
            bl = false;
            this.trySaveDataCache(false);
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
        Object object;
        int n8 = this.getLastVisiblePosition();
        if (n8 > 0 && (object = this.roomCacheData) != null && (object = ((PostSubjectBean)object).getItems()) != null) {
            int n9;
            int n10 = n8 + 1;
            i i8 = this.getMAdapter();
            if (i8 != null) {
                n9 = i8.getItemCount();
            } else {
                n9 = 0;
                i8 = null;
            }
            if (n10 < n9) {
                i i9 = this.getMAdapter();
                if (i9 != null) {
                    object = (Collection)object;
                    i9.o(n10, (Collection)object);
                }
            } else {
                i i10 = this.getMAdapter();
                if (i10 != null) {
                    object = (Collection)object;
                    i10.o(n8, (Collection)object);
                }
            }
        }
    }

    public void updateData(PostSubjectBean postSubjectBean) {
        super.updateData(postSubjectBean);
        boolean bl = this.isNewCacheStrategy();
        if (bl) {
            this.saveExposedDataCache();
        }
    }
}

