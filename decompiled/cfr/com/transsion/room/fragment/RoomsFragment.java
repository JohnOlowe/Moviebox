/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.fragment.BaseListFragment;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.room.R$string;
import com.transsion.room.fragment.RoomsFragment$a;
import com.transsion.room.fragment.RoomsFragment$b;
import com.transsion.room.fragment.a2;
import com.transsion.room.fragment.b2;
import com.transsion.room.fragment.c2;
import com.transsion.room.viewmodel.RoomViewModel;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import dz.a$a;
import hj.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p6.d;
import r6.f;

public final class RoomsFragment
extends BaseListFragment
implements a {
    public static final RoomsFragment$a h;
    private RoomViewModel b;
    private String c;
    private int d;
    private String e;
    private boolean f;
    private final Lazy g;

    static {
        RoomsFragment$a roomsFragment$a;
        h = roomsFragment$a = new RoomsFragment$a(null);
    }

    public RoomsFragment() {
        Object object = "";
        this.c = object;
        this.d = 10;
        this.e = object;
        object = new a2();
        this.g = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ void O0(com.transsion.room.adapter.a a9, RoomsFragment roomsFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        RoomsFragment.R0(a9, roomsFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ ILoginApi P0() {
        return RoomsFragment.mLoginApi_delegate$lambda$0();
    }

    public static /* synthetic */ Unit Q0(RoomsFragment roomsFragment, RoomBean roomBean) {
        return RoomsFragment.S0(roomsFragment, roomBean);
    }

    private static final void R0(com.transsion.room.adapter.a object, RoomsFragment object2, BaseQuickAdapter object3, View view, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(object3, string2);
        Intrinsics.h(view, string2);
        object3 = TheRouter.c("/room/detail");
        object = (Parcelable)((BaseQuickAdapter)object).getItem(n8);
        object = ((Navigator)object3).I("item", (Parcelable)object);
        object2 = ((Fragment)object2).requireContext();
        Navigator.x((Navigator)object, (Context)object2, null, 2, null);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit S0(RoomsFragment object, RoomBean object2) {
        Object object3;
        int n9 = 1;
        BaseQuickAdapter baseQuickAdapter = null;
        if (object2 != null && (object3 = ((RoomBean)object2).getPager()) != null) {
            Boolean bl;
            Object object4 = ((Pager)object3).getHasMore();
            boolean bl2 = Intrinsics.c(object4, bl = Boolean.TRUE);
            if (bl2) {
                void var8_10;
                object4 = ((Pager)object3).getNextPage();
                if (object4 == null) {
                    object4 = "";
                }
                ((RoomsFragment)object).c = object4;
                if ((object3 = ((Pager)object3).getPerPage()) != null) {
                    int n8 = (Integer)object3;
                } else {
                    int n8 = 10;
                }
                ((RoomsFragment)object).d = var8_10;
                ((BaseListFragment)object).B0();
            } else {
                BaseListFragment.D0((BaseListFragment)object, false, n9, null);
            }
        }
        if (object2 != null && (object2 = ((RoomBean)object2).getItems()) != null) {
            boolean bl = ((BaseListFragment)object).A0();
            if (bl) {
                boolean bl2;
                ((BaseListFragment)object).I0(false);
                baseQuickAdapter = ((BaseListFragment)object).p0();
                if (baseQuickAdapter != null) {
                    object3 = object2;
                    object3 = (Collection)object2;
                    baseQuickAdapter.n1((Collection)object3);
                }
                if (bl2 = object2.isEmpty()) {
                    BaseListFragment.K0((BaseListFragment)object, null, n9, null);
                }
            } else if ((object = ((BaseListFragment)object).p0()) != null) {
                object2 = (Collection)object2;
                ((BaseQuickAdapter)object).q((Collection)object2);
            }
        } else {
            ((BaseListFragment)object).N0();
        }
        return Unit.a;
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi)this.g.getValue();
    }

    private static final ILoginApi mLoginApi_delegate$lambda$0() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    public void G0() {
        this.c = "";
        this.I0(true);
        this.loadDefaultData();
    }

    public String getEmptyDescText() {
        int n8 = R$string.not_in_any_rooms;
        String string2 = this.getString(n8);
        Intrinsics.g(string2, "getString(...)");
        return string2;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        super.initViewData();
        this.I0(true);
    }

    public void initViewModel() {
        Object object = new v0(this);
        object = (RoomViewModel)((v0)object).a(RoomViewModel.class);
        LiveData liveData = ((RoomViewModel)object).C();
        c2 c22 = new c2(this);
        RoomsFragment$b roomsFragment$b = new RoomsFragment$b(c22);
        liveData.j(this, roomsFragment$b);
        this.b = object;
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public void lazyLoadData() {
    }

    public void loadDefaultData() {
        RoomViewModel roomViewModel = this.b;
        if (roomViewModel != null) {
            String string2 = this.c;
            int n8 = this.d;
            String string3 = this.e;
            roomViewModel.B(string2, n8, string3);
        }
    }

    public void loadMore() {
        String string2;
        String string3 = this.c;
        int n8 = TextUtils.isEmpty(string3) ? 1 : 0;
        if (n8 == 0 && (n8 = TextUtils.equals(string3 = "0", string2 = this.c)) == 0) {
            this.loadDefaultData();
        } else {
            n8 = 1;
            string2 = null;
            BaseListFragment.D0(this, false, n8, null);
        }
    }

    public BaseQuickAdapter m0() {
        return null;
    }

    public b newLogViewConfig() {
        b b9 = new b("myrooms", false, 2, null);
        return b9;
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = this.getArguments();
        if (object != null) {
            boolean bl;
            String string2;
            this.e = string2 = ((BaseBundle)object).getString("m_User_Id");
            string2 = "is_Self";
            this.f = bl = ((BaseBundle)object).getBoolean(string2, false);
            object = this.e;
            bl = TextUtils.isEmpty((CharSequence)object);
            if (bl) {
                object = this.getMLoginApi();
                if (object != null && (object = object.i()) != null) {
                    object = ((UserInfo)object).getUserId();
                } else {
                    bl = false;
                    object = null;
                }
                this.e = object;
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
        ILoginApi iLoginApi = this.getMLoginApi();
        if (iLoginApi != null) {
            iLoginApi.p(this);
        }
    }

    public void onLogin(UserInfo object) {
        Intrinsics.h(object, "user");
        a$a.a(this, (UserInfo)object);
        this.e = object = ((UserInfo)object).getUserId();
        this.G0();
    }

    public void onLogout() {
        a$a.b(this);
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        a$a.c(this, userInfo);
    }

    public void retryLoadData() {
        this.F0();
    }

    public String s0() {
        int n8 = R$string.str_room_title;
        String string2 = this.getString(n8);
        Intrinsics.g(string2, "getString(...)");
        return string2;
    }

    public void x0() {
        Object object = (bk.b)this.getMViewBinding();
        if (object != null && (object = ((bk.b)object).d) != null) {
            Object object2 = this.requireContext();
            int n8 = 3;
            Object object3 = new GridLayoutManager((Context)object2, n8, 1, false);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
            float f9 = 8.0f;
            int n9 = a0.a(f9);
            int n10 = n9 / 2;
            object2 = new cq.a(n9, n10, n10);
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
            object2 = new ArrayList();
            object3 = new com.transsion.room.adapter.a((List)object2);
            object2 = new b2((com.transsion.room.adapter.a)object3, this);
            ((BaseQuickAdapter)object3).w1((d)object2);
            this.H0((BaseQuickAdapter)object3);
            object3 = this.p0();
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object3);
            n9 = this.y0() ? 1 : 0;
            if (n9 != 0) {
                object2 = this.p0();
                object2 = object2 != null ? ((BaseQuickAdapter)object2).h0() : null;
                object3 = new fk.a((f)object2);
                ((RecyclerView)object).addOnScrollListener((RecyclerView$r)object3);
            }
        }
    }
}

