/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.os.BaseBundle;
import android.os.Bundle;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.RecyclerView;
import aq.g;
import aq.h;
import com.blankj.utilcode.util.o;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tencent.mmkv.MMKV;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.RoomTabItem;
import com.transsion.postdetail.ui.adapter.PostAdapterFrom;
import com.transsion.postdetail.ui.fragment.RoomPostBaseFragment;
import com.transsion.postdetail.ui.fragment.RoomPostStaggeredFragment$a;
import com.transsion.postdetail.ui.fragment.RoomPostStaggeredFragment$b;
import com.transsion.postdetail.ui.fragment.RoomPostStaggeredFragment$c;
import com.transsion.postdetail.ui.fragment.RoomPostStaggeredFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.postdetail.ui.fragment.RoomPostStaggeredFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.postdetail.ui.fragment.d5;
import com.transsion.postdetail.ui.fragment.e5;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import hj.b;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a;
import lg.a$a;
import so.s;

public class RoomPostStaggeredFragment
extends RoomPostBaseFragment {
    public static final RoomPostStaggeredFragment$a Companion;
    public static final String SUBPAGE_NAME = "room_home_discover";
    private static final String TAB_INDEX = "index";
    private static final String TAB_ITEM = "tab";
    private int curExposurePosition;
    private String insertPostId;
    private String insertPostOps;
    private int mTabIndex;
    private String pageFrom;
    private final Lazy trendingImageRoomsViewModel$delegate;

    static {
        RoomPostStaggeredFragment$a roomPostStaggeredFragment$a;
        Companion = roomPostStaggeredFragment$a = new RoomPostStaggeredFragment$a(null);
    }

    public RoomPostStaggeredFragment() {
        Object object = Reflection.b(g.class);
        RoomPostStaggeredFragment$special$$inlined$activityViewModels$default$1 roomPostStaggeredFragment$special$$inlined$activityViewModels$default$1 = new RoomPostStaggeredFragment$special$$inlined$activityViewModels$default$1(this);
        RoomPostStaggeredFragment$special$$inlined$activityViewModels$default$2 roomPostStaggeredFragment$special$$inlined$activityViewModels$default$2 = new RoomPostStaggeredFragment$special$$inlined$activityViewModels$default$2(this);
        this.trendingImageRoomsViewModel$delegate = object = FragmentViewModelLazyKt.a(this, (KClass)object, roomPostStaggeredFragment$special$$inlined$activityViewModels$default$1, roomPostStaggeredFragment$special$$inlined$activityViewModels$default$2);
    }

    public static /* synthetic */ Unit C0(RoomPostStaggeredFragment roomPostStaggeredFragment, PostSubjectBean postSubjectBean) {
        return RoomPostStaggeredFragment.initViewModel$lambda$1(roomPostStaggeredFragment, postSubjectBean);
    }

    public static /* synthetic */ Unit D0(RoomPostStaggeredFragment roomPostStaggeredFragment, Pair pair) {
        return RoomPostStaggeredFragment.initViewModel$lambda$3(roomPostStaggeredFragment, pair);
    }

    public static final /* synthetic */ int access$getCurExposurePosition$p(RoomPostStaggeredFragment roomPostStaggeredFragment) {
        return roomPostStaggeredFragment.curExposurePosition;
    }

    public static final /* synthetic */ void access$setCurExposurePosition$p(RoomPostStaggeredFragment roomPostStaggeredFragment, int n8) {
        roomPostStaggeredFragment.curExposurePosition = n8;
    }

    private final g getTrendingImageRoomsViewModel() {
        return (g)this.trendingImageRoomsViewModel$delegate.getValue();
    }

    private static final Unit initViewModel$lambda$1(RoomPostStaggeredFragment roomPostStaggeredFragment, PostSubjectBean postSubjectBean) {
        String string2;
        String string3;
        int n8;
        Object object;
        int n9;
        if (postSubjectBean != null && (n9 = postSubjectBean.isRefresh()) != 0 && (object = roomPostStaggeredFragment.insertPostOps) != null && (n9 = object.length()) != 0 && (object = postSubjectBean.getItems()) != null && (object = (PostSubjectItem)CollectionsKt.k0((List)object)) != null && (n8 = Intrinsics.c(string3 = ((PostSubjectItem)object).getPostId(), string2 = roomPostStaggeredFragment.insertPostId)) != 0 && ((string3 = ((PostSubjectItem)object).getOps()) == null || (n8 = string3.length()) == 0)) {
            string3 = roomPostStaggeredFragment.insertPostOps;
            ((PostSubjectItem)object).setOps(string3);
        }
        roomPostStaggeredFragment.updateData(postSubjectBean);
        return Unit.a;
    }

    private static final Unit initViewModel$lambda$3(RoomPostStaggeredFragment roomPostStaggeredFragment, Pair object) {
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
                roomPostStaggeredFragment.pageFrom = string2 = ((h)object3).g();
                ((h)object3).r(null);
            }
            if ((object3 = roomPostStaggeredFragment.pageFrom) != null && (object3 = roomPostStaggeredFragment.getLogViewConfig()) != null && (object3 = ((b)object3).g()) != null) {
                string2 = "page_from";
                String string3 = roomPostStaggeredFragment.pageFrom;
                object3 = ((HashMap)object3).put(string2, string3);
            }
            roomPostStaggeredFragment.insertPostOps = object = (String)((Pair)object).getSecond();
            roomPostStaggeredFragment.insertPostId = object2;
            object = null;
            n9 = 1;
            RoomPostBaseFragment.loadData$default(roomPostStaggeredFragment, false, n9 != 0, n9, null);
            object2 = (s)roomPostStaggeredFragment.getMViewBinding();
            if (object2 != null && (object2 = ((s)object2).b) != null) {
                ((RecyclerView)object2).scrollToPosition(0);
            }
            roomPostStaggeredFragment.insertPostId = null;
            return Unit.a;
        }
        return Unit.a;
    }

    private final void trySaveDataCache(boolean bl) {
        String string2;
        int n8;
        int n9;
        RoomPostStaggeredFragment roomPostStaggeredFragment = this;
        a$a a$a = a.a;
        CharSequence charSequence = this.getTAG();
        Object object = this.getMTopTab();
        String string3 = null;
        if (object != null) {
            object = ((RoomTabItem)object).getTabId();
        } else {
            n9 = 0;
            object = null;
        }
        Object object2 = this.getMAdapter();
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            n8 = object2.size();
            object2 = n8;
        } else {
            n8 = 0;
            object2 = null;
        }
        int n10 = roomPostStaggeredFragment.curExposurePosition;
        CharSequence charSequence2 = new StringBuilder();
        ((StringBuilder)charSequence2).append("trySaveDataCache,");
        ((StringBuilder)charSequence2).append(bl);
        ((StringBuilder)charSequence2).append(" tabId:");
        ((StringBuilder)charSequence2).append((String)object);
        Object object3 = ", size:";
        ((StringBuilder)charSequence2).append((String)object3);
        ((StringBuilder)charSequence2).append(object2);
        ((StringBuilder)charSequence2).append(", curExposurePosition:");
        ((StringBuilder)charSequence2).append(n10);
        object2 = ((StringBuilder)charSequence2).toString();
        int n11 = 4;
        n10 = 0;
        Object object4 = null;
        object = a$a;
        a$a.f(a$a, (String)charSequence, (String)object2, false, n11, null);
        object = this.getMTopTab();
        if (object != null && (string2 = ((RoomTabItem)object).getTabId()) != null && (object = this.getMAdapter()) != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            int n12 = object.size();
            int n13 = n12 - (n9 = roomPostStaggeredFragment.curExposurePosition);
            if (n13 < (n8 = 9)) {
                n8 = n12 - n9;
            }
            if (n8 <= 0) {
                return;
            }
            if (n12 > n8) {
                charSequence = this.getTAG();
                int n14 = n12 - n8;
                object = this.getMAdapter();
                if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                    n9 = object.size();
                    object = n9;
                } else {
                    n9 = 0;
                    object = null;
                }
                object4 = new StringBuilder();
                String string4 = "trySaveDataCache, ";
                ((StringBuilder)object4).append(string4);
                ((StringBuilder)object4).append(n14);
                charSequence2 = "\uff0c ";
                ((StringBuilder)object4).append((String)charSequence2);
                ((StringBuilder)object4).append(n8);
                ((StringBuilder)object4).append((String)object3);
                ((StringBuilder)object4).append(object);
                object2 = ((StringBuilder)object4).toString();
                n11 = 4;
                n10 = 0;
                object4 = null;
                object = a$a;
                a$a.f(a$a, (String)charSequence, (String)object2, false, n11, null);
                object = this.getMAdapter();
                if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (object3 = object.subList(n14, n12)) != null) {
                    charSequence = this.getTAG();
                    n9 = object3.size();
                    object2 = (PostSubjectItem)CollectionsKt.k0((List)object3);
                    if (object2 != null && (object2 = ((PostSubjectItem)object2).getGroup()) != null) {
                        object2 = ((Group)object2).getName();
                    } else {
                        n8 = 0;
                        object2 = null;
                    }
                    object4 = (PostSubjectItem)CollectionsKt.k0((List)object3);
                    if (object4 != null) {
                        charSequence2 = ((PostSubjectItem)object4).getTitle();
                        object4 = charSequence2 != null && (n11 = charSequence2.length()) != 0 ? ((PostSubjectItem)object4).getTitle() : ((PostSubjectItem)object4).getContent();
                    } else {
                        n10 = 0;
                        object4 = null;
                    }
                    charSequence2 = new StringBuilder();
                    ((StringBuilder)charSequence2).append(string4);
                    ((StringBuilder)charSequence2).append(n9);
                    ((StringBuilder)charSequence2).append("\uff0cname:");
                    ((StringBuilder)charSequence2).append((String)object2);
                    ((StringBuilder)charSequence2).append("\uff0ccontent:");
                    ((StringBuilder)charSequence2).append((String)object4);
                    object2 = ((StringBuilder)charSequence2).toString();
                    n11 = 4;
                    n10 = 0;
                    object4 = null;
                    object = a$a;
                    a$a.f(a$a, (String)charSequence, (String)object2, false, n11, null);
                    Boolean bl2 = Boolean.TRUE;
                    n13 = 0;
                    charSequence = null;
                    Integer n15 = 0;
                    Integer n16 = 0;
                    string4 = "1";
                    String string5 = "";
                    Object object5 = object;
                    object = new Pager(bl2, string4, string5, n15, n16);
                    object2 = new PostSubjectBean((List)object3, (Pager)object, null, null);
                    string3 = o.j(object2);
                    object3 = com.transsion.baselib.report.launch.b.a;
                    object = ((com.transsion.baselib.report.launch.b)object3).b();
                    object5 = "post_staggered_page_cache_code";
                    n9 = ((MMKV)object).getInt((String)object5, 0);
                    n14 = string3.hashCode();
                    if (n9 != n14) {
                        charSequence = this.getTAG();
                        object2 = new StringBuilder();
                        ((StringBuilder)object2).append("SaveDataCache, oldCode:");
                        ((StringBuilder)object2).append(n9);
                        ((StringBuilder)object2).append("\uff0cnewCode:");
                        ((StringBuilder)object2).append(n14);
                        object2 = ((StringBuilder)object2).toString();
                        n11 = 4;
                        n10 = 0;
                        object4 = null;
                        object = a$a;
                        a$a.f(a$a, (String)charSequence, (String)object2, false, n11, null);
                        ((com.transsion.baselib.report.launch.b)object3).b().putInt((String)object5, n14);
                        object = ((com.transsion.baselib.report.launch.b)object3).b();
                        charSequence = new StringBuilder();
                        object2 = "post_staggered_page_cache_";
                        ((StringBuilder)charSequence).append((String)object2);
                        ((StringBuilder)charSequence).append(string2);
                        charSequence = ((StringBuilder)charSequence).toString();
                        ((MMKV)object).putString((String)charSequence, string3);
                    } else {
                        charSequence = this.getTAG();
                        object = new StringBuilder();
                        ((StringBuilder)object).append("trySaveDataCache, HashCode same:");
                        ((StringBuilder)object).append(n14);
                        object2 = ((StringBuilder)object).toString();
                        n11 = 4;
                        n10 = 0;
                        object4 = null;
                        object = a$a;
                        a$a.f(a$a, (String)charSequence, (String)object2, false, n11, null);
                    }
                }
            }
        }
    }

    public void initViewData() {
        super.initViewData();
        RoomPostStaggeredFragment$b roomPostStaggeredFragment$b = new RoomPostStaggeredFragment$b(this);
        this.setOnNumNotExposureListener(roomPostStaggeredFragment$b);
    }

    public void initViewModel() {
        RoomPostStaggeredFragment$c roomPostStaggeredFragment$c;
        Function1 function1;
        Object object = this.getMViewModel();
        if (object != null && (object = ((RoomPostViewModel)object).T()) != null) {
            function1 = new d5(this);
            roomPostStaggeredFragment$c = new RoomPostStaggeredFragment$c(function1);
            ((LiveData)object).j(this, roomPostStaggeredFragment$c);
        }
        object = this.getTrendingImageRoomsViewModel().b();
        function1 = new e5(this);
        roomPostStaggeredFragment$c = new RoomPostStaggeredFragment$c(function1);
        ((LiveData)object).j(this, roomPostStaggeredFragment$c);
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
        RoomPostViewModel roomPostViewModel;
        this.showLoadingView();
        Object object = this.getMTopTab();
        if (object != null && (roomPostViewModel = this.getMViewModel()) != null) {
            object = ((RoomTabItem)object).getTabId();
            roomPostViewModel.j0((String)object);
        }
    }

    public void loadData(boolean bl, boolean bl2) {
        Object object = a.a;
        Object object2 = this.getTAG();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("loadData isRefresh:");
        charSequence.append(bl2);
        charSequence = charSequence.toString();
        int n8 = 4;
        String string2 = null;
        a$a.f((a$a)object, (String)object2, (String)charSequence, false, n8, null);
        object = this.getMTopTab();
        if (object != null && (object2 = this.getMViewModel()) != null) {
            String string3 = ((RoomTabItem)object).getTabId();
            string2 = this.getMPage();
            String string4 = this.insertPostId;
            int n9 = 32;
            RoomPostViewModel.V((RoomPostViewModel)object2, bl, bl2, string3, string2, string4, 0, n9, null);
        }
    }

    public void onCreate(Bundle bundle) {
        int n8;
        String string2;
        Object object = this.getArguments();
        String string3 = null;
        if (object != null) {
            string2 = TAB_ITEM;
            object = ((Bundle)object).getSerializable(string2);
        } else {
            n8 = 0;
            object = null;
        }
        boolean bl = object instanceof RoomTabItem;
        if (bl) {
            object = (RoomTabItem)object;
        } else {
            n8 = 0;
            object = null;
        }
        this.setMTopTab((RoomTabItem)object);
        object = this.getArguments();
        if (object != null) {
            string2 = TAB_INDEX;
            n8 = ((BaseBundle)object).getInt(string2);
        } else {
            n8 = 0;
            object = null;
        }
        this.mTabIndex = n8;
        object = this.getArguments();
        if (object != null) {
            string3 = ((BaseBundle)object).getString("parent_type");
        }
        this.setMParentTypeName(string3);
        super.onCreate(bundle);
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.trySaveDataCache(false);
    }

    public void onHiddenChanged(boolean bl) {
        int n8;
        h h9;
        Object object;
        super.onHiddenChanged(bl);
        if (!bl && (object = (h9 = h.a).c()) != null && (n8 = object.length()) != 0) {
            object = this.getTrendingImageRoomsViewModel().b();
            String string2 = h9.c();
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
            h9.n(null);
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
        Object object = h9.c();
        if (object != null && (n8 = object.length()) != 0) {
            object = this.getTrendingImageRoomsViewModel().b();
            String string2 = h9.c();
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
            h9.n(null);
            h9.p(null);
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        this.trySaveDataCache(true);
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

