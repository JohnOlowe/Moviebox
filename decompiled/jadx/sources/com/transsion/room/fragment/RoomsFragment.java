package com.transsion.room.fragment;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bg.c;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.fragment.BaseListFragment;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.RoomBean;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.R$string;
import com.transsion.room.viewmodel.RoomViewModel;
import com.transsion.web.api.WebConstants;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import r6.f;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 =2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001>B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\fH\u0016¢\u0006\u0004\b&\u0010\u000eR\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00103\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010,R\u0016\u00106\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001d\u0010<\u001a\u0004\u0018\u0001078BX\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;¨\u0006?"}, d2 = {"Lcom/transsion/room/fragment/RoomsFragment;", "Lcom/transsion/baseui/fragment/BaseListFragment;", "Lcom/transsion/moviedetailapi/bean/RoomItem;", "Ldz/a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "", "s0", "()Ljava/lang/String;", "getPageStateLayoutTitle", "", "isAudioShowNoNetworkLayout", "()Z", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "m0", "()Lcom/chad/library/adapter/base/BaseQuickAdapter;", "initViewData", "initViewModel", "x0", "G0", "loadMore", "lazyLoadData", "loadDefaultData", "retryLoadData", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Lcom/transsnet/loginapi/bean/UserInfo;", "user", "onLogin", "(Lcom/transsnet/loginapi/bean/UserInfo;)V", "getEmptyDescText", "Lcom/transsion/room/viewmodel/RoomViewModel;", "b", "Lcom/transsion/room/viewmodel/RoomViewModel;", "mRoomViewModel", "c", "Ljava/lang/String;", "mPageNum", "", "d", "I", "mPerPage", "e", "mUserId", "f", "Z", "isSelf", "Lcom/transsnet/loginapi/ILoginApi;", "g", "Lkotlin/Lazy;", "getMLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "mLoginApi", "h", "a", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class RoomsFragment extends BaseListFragment<RoomItem> implements dz.a {

    /* renamed from: h  reason: collision with root package name */
    public static final a f60381h = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private RoomViewModel f60382b;

    /* renamed from: c  reason: collision with root package name */
    private String f60383c = "";

    /* renamed from: d  reason: collision with root package name */
    private int f60384d = 10;

    /* renamed from: e  reason: collision with root package name */
    private String f60385e = "";

    /* renamed from: f  reason: collision with root package name */
    private boolean f60386f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f60387g = LazyKt.b(new a2());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RoomsFragment a(String str, boolean z10) {
            RoomsFragment roomsFragment = new RoomsFragment();
            Bundle bundle = new Bundle();
            bundle.putString("m_User_Id", str);
            bundle.putBoolean("is_Self", z10);
            roomsFragment.setArguments(bundle);
            return roomsFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f60388a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f60388a = function1;
        }

        public final Function a() {
            return this.f60388a;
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
            this.f60388a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final void R0(com.transsion.room.adapter.a aVar, RoomsFragment roomsFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        Navigator.x(TheRouter.c("/room/detail").I(WebConstants.FIELD_ITEM, (Parcelable) aVar.getItem(i11)), roomsFragment.requireContext(), (c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit S0(RoomsFragment roomsFragment, RoomBean roomBean) {
        List<RoomItem> items;
        Pager pager;
        int i11;
        if (!(roomBean == null || (pager = roomBean.getPager()) == null)) {
            if (Intrinsics.c(pager.getHasMore(), Boolean.TRUE)) {
                String nextPage = pager.getNextPage();
                if (nextPage == null) {
                    nextPage = "";
                }
                roomsFragment.f60383c = nextPage;
                Integer perPage = pager.getPerPage();
                if (perPage != null) {
                    i11 = perPage.intValue();
                } else {
                    i11 = 10;
                }
                roomsFragment.f60384d = i11;
                roomsFragment.B0();
            } else {
                BaseListFragment.D0(roomsFragment, false, 1, (Object) null);
            }
        }
        if (roomBean == null || (items = roomBean.getItems()) == null) {
            roomsFragment.N0();
        } else if (roomsFragment.A0()) {
            roomsFragment.I0(false);
            BaseQuickAdapter p02 = roomsFragment.p0();
            if (p02 != null) {
                p02.n1(items);
            }
            if (items.isEmpty()) {
                BaseListFragment.K0(roomsFragment, (View) null, 1, (Object) null);
            }
        } else {
            BaseQuickAdapter p03 = roomsFragment.p0();
            if (p03 != null) {
                p03.q(items);
            }
        }
        return Unit.f74408a;
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi) this.f60387g.getValue();
    }

    /* access modifiers changed from: private */
    public static final ILoginApi mLoginApi_delegate$lambda$0() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    public void G0() {
        this.f60383c = "";
        I0(true);
        loadDefaultData();
    }

    public String getEmptyDescText() {
        String string = getString(R$string.not_in_any_rooms);
        Intrinsics.g(string, "getString(...)");
        return string;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        super.initViewData();
        I0(true);
    }

    public void initViewModel() {
        RoomViewModel roomViewModel = (RoomViewModel) new v0((y0) this).a(RoomViewModel.class);
        roomViewModel.C().j(this, new b(new c2(this)));
        this.f60382b = roomViewModel;
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public void loadDefaultData() {
        RoomViewModel roomViewModel = this.f60382b;
        if (roomViewModel != null) {
            roomViewModel.B(this.f60383c, this.f60384d, this.f60385e);
        }
    }

    public void loadMore() {
        if (TextUtils.isEmpty(this.f60383c) || TextUtils.equals("0", this.f60383c)) {
            BaseListFragment.D0(this, false, 1, (Object) null);
        } else {
            loadDefaultData();
        }
    }

    public BaseQuickAdapter m0() {
        return null;
    }

    public hj.b newLogViewConfig() {
        return new hj.b("myrooms", false, 2, (DefaultConstructorMarker) null);
    }

    public void onCreate(Bundle bundle) {
        String str;
        UserInfo i11;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f60385e = arguments.getString("m_User_Id");
            this.f60386f = arguments.getBoolean("is_Self", false);
            if (TextUtils.isEmpty(this.f60385e)) {
                ILoginApi mLoginApi = getMLoginApi();
                if (mLoginApi == null || (i11 = mLoginApi.i()) == null) {
                    str = null;
                } else {
                    str = i11.getUserId();
                }
                this.f60385e = str;
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
        ILoginApi mLoginApi = getMLoginApi();
        if (mLoginApi != null) {
            mLoginApi.p(this);
        }
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        a.C0800a.a(this, userInfo);
        this.f60385e = userInfo.getUserId();
        G0();
    }

    public void onLogout() {
        a.C0800a.b(this);
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        a.C0800a.c(this, userInfo);
    }

    public void retryLoadData() {
        F0();
    }

    public String s0() {
        String string = getString(R$string.str_room_title);
        Intrinsics.g(string, "getString(...)");
        return string;
    }

    public void x0() {
        RecyclerView recyclerView;
        f fVar;
        bk.b bVar = (bk.b) getMViewBinding();
        if (bVar != null && (recyclerView = bVar.f50317d) != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 3, 1, false));
            int a11 = a0.a(8.0f);
            int i11 = a11 / 2;
            recyclerView.addItemDecoration(new cq.a(a11, i11, i11));
            com.transsion.room.adapter.a aVar = new com.transsion.room.adapter.a(new ArrayList());
            aVar.w1(new b2(aVar, this));
            H0(aVar);
            recyclerView.setAdapter(p0());
            if (y0()) {
                BaseQuickAdapter p02 = p0();
                if (p02 != null) {
                    fVar = p02.h0();
                } else {
                    fVar = null;
                }
                recyclerView.addOnScrollListener(new fk.a(fVar));
            }
        }
    }

    public void lazyLoadData() {
    }
}
