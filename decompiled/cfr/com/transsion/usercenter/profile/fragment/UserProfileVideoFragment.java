/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.tn.lib.view.StateView;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.helper.a;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoList;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.profile.adapter.c;
import com.transsion.usercenter.profile.fragment.UserProfileVideoFragment$a;
import com.transsion.usercenter.profile.fragment.UserProfileVideoFragment$b;
import com.transsion.usercenter.profile.fragment.UserProfileVideoFragment$c;
import com.transsion.usercenter.profile.fragment.UserProfileVideoFragment$d;
import com.transsion.usercenter.profile.fragment.UserProfileVideoFragment$special$$inlined$viewModels$default$1;
import com.transsion.usercenter.profile.fragment.UserProfileVideoFragment$special$$inlined$viewModels$default$2;
import com.transsion.usercenter.profile.fragment.UserProfileVideoFragment$special$$inlined$viewModels$default$3;
import com.transsion.usercenter.profile.fragment.a0;
import com.transsion.usercenter.profile.fragment.b0;
import com.transsion.usercenter.profile.fragment.w;
import com.transsion.usercenter.profile.fragment.x;
import com.transsion.usercenter.profile.fragment.y;
import com.transsion.usercenter.profile.fragment.z;
import com.transsion.usercenter.profile.viewmodel.UserProfileVideoViewModel;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import fw.s0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a$a;
import p6.d;
import r6.f;
import sj.b;

public final class UserProfileVideoFragment
extends BaseFragment {
    public static final UserProfileVideoFragment$a i;
    private c a;
    private final Lazy b;
    private boolean c;
    private long d;
    private boolean e;
    private UserProfileVideoFragment$b f;
    private b g;
    private String h;

    static {
        UserProfileVideoFragment$a userProfileVideoFragment$a;
        i = userProfileVideoFragment$a = new UserProfileVideoFragment$a(null);
    }

    public UserProfileVideoFragment() {
        Object object = new UserProfileVideoFragment$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(UserProfileVideoViewModel.class);
        UserProfileVideoFragment$special$$inlined$viewModels$default$2 userProfileVideoFragment$special$$inlined$viewModels$default$2 = new UserProfileVideoFragment$special$$inlined$viewModels$default$2((Function0)object);
        UserProfileVideoFragment$special$$inlined$viewModels$default$3 userProfileVideoFragment$special$$inlined$viewModels$default$3 = new UserProfileVideoFragment$special$$inlined$viewModels$default$3((Function0)object, this);
        this.b = object = FragmentViewModelLazyKt.a(this, kClass, userProfileVideoFragment$special$$inlined$viewModels$default$2, userProfileVideoFragment$special$$inlined$viewModels$default$3);
        this.h = "";
    }

    public static /* synthetic */ void a0(c c9, UserProfileVideoFragment userProfileVideoFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UserProfileVideoFragment.s0(c9, userProfileVideoFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit b0(UserProfileVideoFragment userProfileVideoFragment, String string2) {
        return UserProfileVideoFragment.p0(userProfileVideoFragment, string2);
    }

    public static /* synthetic */ void c0(UserProfileVideoFragment userProfileVideoFragment) {
        UserProfileVideoFragment.v0(userProfileVideoFragment);
    }

    public static /* synthetic */ void d0(UserProfileVideoFragment userProfileVideoFragment) {
        UserProfileVideoFragment.t0(userProfileVideoFragment);
    }

    public static /* synthetic */ Unit e0(UserProfileVideoFragment userProfileVideoFragment, UGCVideoList uGCVideoList) {
        return UserProfileVideoFragment.q0(userProfileVideoFragment, uGCVideoList);
    }

    public static /* synthetic */ Unit f0(UserProfileVideoFragment userProfileVideoFragment, Boolean bl) {
        return UserProfileVideoFragment.o0(userProfileVideoFragment, bl);
    }

    public static final /* synthetic */ c g0(UserProfileVideoFragment userProfileVideoFragment) {
        return userProfileVideoFragment.a;
    }

    public static final /* synthetic */ String h0(UserProfileVideoFragment userProfileVideoFragment) {
        return userProfileVideoFragment.h;
    }

    private final UserProfileVideoViewModel i0() {
        return (UserProfileVideoViewModel)this.b.getValue();
    }

    private final View j0() {
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        StateView stateView = new StateView((Context)object);
        object = stateView;
        stateView.showData(2, 1, false, "", "");
        return stateView;
    }

    private final void l0(UGCVideo uGCVideo) {
        a$a a$a = lg.a.a;
        String string2 = uGCVideo.getUgcVideoId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("click item id=");
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        a$a.c("Userpage", string2, false);
        ov.c.i(uGCVideo, null, null, 3, null);
    }

    private final void n0() {
        LiveData liveData = this.i0().q();
        Function1 function1 = new z(this);
        UserProfileVideoFragment$c userProfileVideoFragment$c = new UserProfileVideoFragment$c(function1);
        liveData.j(this, userProfileVideoFragment$c);
        liveData = this.i0().s();
        function1 = new a0(this);
        userProfileVideoFragment$c = new UserProfileVideoFragment$c(function1);
        liveData.j(this, userProfileVideoFragment$c);
        liveData = this.i0().p();
        function1 = new b0(this);
        userProfileVideoFragment$c = new UserProfileVideoFragment$c(function1);
        liveData.j(this, userProfileVideoFragment$c);
    }

    private static final Unit o0(UserProfileVideoFragment object, Boolean bl) {
        if ((object = (s0)((BaseFragment)object).getMViewBinding()) != null && (object = ((s0)object).c) != null) {
            Boolean bl2 = Boolean.TRUE;
            boolean bl3 = Intrinsics.c(bl, bl2);
            ((SwipeRefreshLayout)object).setRefreshing(bl3);
        }
        return Unit.a;
    }

    private static final Unit p0(UserProfileVideoFragment object, String string2) {
        if (string2 != null && (object = ((UserProfileVideoFragment)object).a) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            ((f)object).v();
        }
        return Unit.a;
    }

    private static final Unit q0(UserProfileVideoFragment object, UGCVideoList object2) {
        boolean bl;
        long l8;
        long l9;
        long l10;
        boolean bl2;
        Object object3;
        Serializable serializable;
        Collection collection;
        c c9 = ((UserProfileVideoFragment)object).a;
        if (c9 == null) {
            return Unit.a;
        }
        if (object2 == null || (collection = ((UGCVideoList)object2).getItems()) == null) {
            collection = CollectionsKt.l();
        }
        if (object2 != null && (serializable = ((UGCVideoList)object2).getPager()) != null) {
            serializable = serializable.getHasMore();
            object3 = Boolean.TRUE;
            bl2 = Intrinsics.c(serializable, object3);
        } else {
            bl2 = false;
            serializable = null;
        }
        object3 = c9.getData();
        int n8 = object3.isEmpty();
        boolean bl3 = ((UserProfileVideoFragment)object).c;
        int n9 = 1;
        if (bl3 && n8 != 0 && (n8 = ((UserProfileVideoFragment)object).e) == 0 && (n8 = (l10 = (l9 = ((UserProfileVideoFragment)object).d) - (l8 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1)) > 0) {
            UserProfileVideoFragment$b userProfileVideoFragment$b;
            Object object4;
            l9 = System.currentTimeMillis();
            long l11 = ((UserProfileVideoFragment)object).d;
            object3 = l9 -= l11;
            ((UserProfileVideoFragment)object).e = n9;
            ((UserProfileVideoFragment)object).d = l8;
            if (object2 == null || (object4 = ((UGCVideoList)object2).getItems()) == null || (object4 = (UGCVideo)CollectionsKt.k0((List)object4)) == null || (object4 = ((UGCVideo)object4).getOps()) == null) {
                object4 = "";
            }
            if ((userProfileVideoFragment$b = ((UserProfileVideoFragment)object).f) != null) {
                if (object2 != null && (object2 = ((UGCVideoList)object2).getItems()) != null) {
                    object2 = (UGCVideo)CollectionsKt.k0((List)object2);
                } else {
                    bl = false;
                    object2 = null;
                }
                userProfileVideoFragment$b.a((Long)object3, (String)object4, (UGCVideo)object2);
            }
        }
        if (bl = ((UserProfileVideoFragment)object).c) {
            bl = collection.isEmpty();
            if (bl) {
                object2 = c9.getData();
                bl = object2.isEmpty();
                if (bl) {
                    c9.n1(null);
                    object2 = super.j0();
                    c9.Y0((View)object2);
                }
            } else {
                c9.n1(collection);
            }
            ((UserProfileVideoFragment)object).c = false;
        } else {
            boolean bl4 = (collection = (Collection)collection).isEmpty();
            if (!bl4) {
                c9.q(collection);
            }
        }
        if (bl2) {
            object = c9.h0();
            ((f)object).s();
        } else {
            object = c9.h0();
            r6.f.u((f)object, false, n9, null);
        }
        return Unit.a;
    }

    private final void r0() {
        Object object = (s0)this.getMViewBinding();
        if (object != null && (object = ((s0)object).b) != null) {
            Object object2 = ((View)object).getContext();
            boolean bl = true;
            Object object3 = new NpaLinearLayoutManager((Context)object2, bl ? 1 : 0, false);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
            UserProfileVideoFragment$d userProfileVideoFragment$d = new UserProfileVideoFragment$d(this);
            int n8 = 4;
            float f9 = 0.6f;
            Object object4 = object3;
            object3 = new b(f9, userProfileVideoFragment$d, false, n8, null);
            int n9 = 2;
            ((b)object3).n(n9);
            this.g = object3;
            Object object5 = new ArrayList();
            object4 = this.g;
            object3 = new c((List)object5, (b)object4);
            object5 = new w((c)object3, this);
            ((BaseQuickAdapter)object3).w1((d)object5);
            ((BaseQuickAdapter)object3).h0().y(bl);
            ((BaseQuickAdapter)object3).h0().E(n9);
            object2 = ((BaseQuickAdapter)object3).h0();
            object5 = new x(this);
            ((f)object2).D((p6.f)object5);
            this.a = object3;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object3);
            object3 = this.g;
            if (object3 != null) {
                ((RecyclerView)object).addOnScrollListener((RecyclerView$r)object3);
            }
        }
    }

    private static final void s0(c object, UserProfileVideoFragment userProfileVideoFragment, BaseQuickAdapter hashMap, View object2, int n8) {
        Class<ILoginApi> clazz = "<unused var>";
        Intrinsics.h(hashMap, (String)((Object)clazz));
        Intrinsics.h(object2, (String)((Object)clazz));
        object = (UGCVideo)CollectionsKt.l0(((BaseQuickAdapter)object).getData(), n8);
        if (object != null) {
            hashMap = new HashMap<String, String>();
            hashMap.put("module_name", "item");
            int n9 = R$string.profile_video;
            object2 = userProfileVideoFragment.getString(n9);
            hashMap.put("page_tab_name", (String)object2);
            object2 = ((UGCVideo)object).getBelongToCollection();
            clazz = "";
            if (object2 == null || (object2 = ((UGCVideoBelongToCollection)object2).getCollectionId()) == null) {
                object2 = clazz;
            }
            String string2 = "belong_to_collection_id";
            hashMap.put(string2, (String)object2);
            object2 = ((UGCVideo)object).getUgcVideoId();
            if (object2 == null) {
                object2 = clazz;
            }
            string2 = "content_id";
            hashMap.put(string2, (String)object2);
            object2 = ((UGCVideo)object).getSubjectId();
            if (object2 == null) {
                object2 = clazz;
            }
            hashMap.put("refer_subject_id", (String)object2);
            string2 = "ugc_video";
            hashMap.put("content_type", string2);
            object2 = ((UGCVideo)object).getOps();
            if (object2 != null) {
                clazz = object2;
            }
            hashMap.put("ops", (String)((Object)clazz));
            Object object3 = String.valueOf(n8);
            hashMap.put("position", (String)object3);
            object2 = userProfileVideoFragment.h;
            n8 = 0;
            object3 = new Object[]{};
            clazz = ILoginApi.class;
            object3 = (ILoginApi)TheRouter.d(clazz, (Object[])object3);
            if (object3 != null && (object3 = object3.i()) != null) {
                object3 = ((UserInfo)object3).getUserId();
            } else {
                n8 = 0;
                object3 = null;
            }
            n9 = Intrinsics.c(object2, object3) ? 1 : 0;
            object2 = n9 != 0 ? "me" : "others";
            hashMap.put("uploader_type", (String)object2);
            object2 = com.transsion.baselib.helper.a.a;
            object3 = "Userpage";
            ((a)object2).f((String)object3, hashMap);
            userProfileVideoFragment.l0((UGCVideo)object);
        }
    }

    private static final void t0(UserProfileVideoFragment userProfileVideoFragment) {
        lg.a.a.c("Userpage", "onLoadMore", false);
        userProfileVideoFragment.c = false;
        userProfileVideoFragment.i0().u();
    }

    private final void u0() {
        Object object = (s0)this.getMViewBinding();
        if (object != null && (object = ((s0)object).c) != null) {
            Object object2 = ((View)object).getContext();
            if (object2 != null) {
                int n8 = R$color.bg_01;
                n8 = androidx.core.content.b.getColor((Context)object2, n8);
                ((SwipeRefreshLayout)object).setProgressBackgroundColorSchemeColor(n8);
                n8 = R$color.main_gradient_center;
                n8 = androidx.core.content.b.getColor((Context)object2, n8);
                int n9 = R$color.main_gradient_start;
                int n10 = androidx.core.content.b.getColor((Context)object2, n9);
                object2 = new int[]{n8, n10};
                ((SwipeRefreshLayout)object).setColorSchemeColors((int[])object2);
            }
            object2 = new y(this);
            ((SwipeRefreshLayout)object).setOnRefreshListener((SwipeRefreshLayout$j)object2);
        }
    }

    private static final void v0(UserProfileVideoFragment userProfileVideoFragment) {
        long l8;
        long l9;
        long l10;
        Object object = lg.a.a;
        String string2 = "onRefresh";
        String string3 = "Userpage";
        ((a$a)object).c(string3, string2, false);
        boolean bl = userProfileVideoFragment.e;
        if (!bl && !(bl = (l10 = (l9 = userProfileVideoFragment.d) - (l8 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1))) {
            userProfileVideoFragment.d = l9 = System.currentTimeMillis();
        }
        if ((object = userProfileVideoFragment.g) != null) {
            ((b)object).f();
        }
        userProfileVideoFragment.c = true;
        userProfileVideoFragment.i0().w();
    }

    public void initData(View object, Bundle object2) {
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.initData((View)object, (Bundle)object2);
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object2 = "userId"))) == null) {
            object = "";
        }
        this.h = object;
        object = this.i0();
        object2 = this.h;
        ((UserProfileVideoViewModel)object).t((String)object2);
        this.n0();
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        this.u0();
        this.r0();
    }

    public s0 k0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = s0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void lazyLoadData() {
        long l8;
        long l9;
        long l10;
        Object object = lg.a.a;
        String string2 = "lazyLoadData -> refresh";
        String string3 = "Userpage";
        ((a$a)object).c(string3, string2, false);
        boolean bl = this.e;
        if (!bl && !(bl = (l10 = (l9 = this.d) - (l8 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1))) {
            this.d = l9 = System.currentTimeMillis();
        }
        if ((object = this.g) != null) {
            ((b)object).f();
        }
        this.c = true;
        this.i0().w();
    }

    public final void m0(UserProfileVideoFragment$b userProfileVideoFragment$b) {
        this.f = userProfileVideoFragment$b;
    }

    public void onPause() {
        super.onPause();
        b b9 = this.g;
        if (b9 != null) {
            b9.f();
        }
    }
}

