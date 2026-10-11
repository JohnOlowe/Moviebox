package com.transsion.usercenter.profile.see;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.transsion.baseui.fragment.BaseListFragment;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.publish.bean.SubjectCollection;
import com.transsion.share.bean.PostType;
import com.transsion.usercenter.profile.see.bean.ProfileSeeMultiItemData;
import com.transsion.usercenter.profile.see.bean.ProfileSeeSubjectItem;
import com.transsion.usercenter.profile.see.bean.ProfileSeeTimeItem;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.y0;
import lg.a;
import r6.f;

@SourceDebugExtension
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J%\u0010\u000b\u001a\u00020\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u0019\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u001b\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020#8BX\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00064"}, d2 = {"Lcom/transsion/usercenter/profile/see/ProfileSeeListFragment;", "Lcom/transsion/baseui/fragment/BaseListFragment;", "Ln6/a;", "<init>", "()V", "", "W0", "Lkotlin/Pair;", "", "Lcom/transsion/share/bean/PostType;", "data", "T0", "(Lkotlin/Pair;)V", "a1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initViewData", "initViewModel", "initListener", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "m0", "()Lcom/chad/library/adapter/base/BaseQuickAdapter;", "G0", "s0", "()Ljava/lang/String;", "loadMore", "getPageStateLayoutTitle", "retryLoadData", "lazyLoadData", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Lcom/transsion/usercenter/profile/see/h;", "b", "Lkotlin/Lazy;", "U0", "()Lcom/transsion/usercenter/profile/see/h;", "mProfileSeeViewModel", "c", "Ljava/lang/String;", "mUserId", "d", "mTitleTxt", "", "e", "I", "mType", "f", "a", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ProfileSeeListFragment extends BaseListFragment<n6.a> {

    /* renamed from: f  reason: collision with root package name */
    public static final a f69373f = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f69374b;

    /* renamed from: c  reason: collision with root package name */
    private String f69375c;

    /* renamed from: d  reason: collision with root package name */
    private String f69376d;

    /* renamed from: e  reason: collision with root package name */
    private int f69377e = 1;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ProfileSeeListFragment a(int i11, String str, String str2) {
            ProfileSeeListFragment profileSeeListFragment = new ProfileSeeListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("load_type", i11);
            bundle.putString("load_user_id", str);
            bundle.putString("load_title_txt", str2);
            profileSeeListFragment.setArguments(bundle);
            return profileSeeListFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69378a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69378a = function1;
        }

        public final Function a() {
            return this.f69378a;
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
            this.f69378a.invoke(obj);
        }
    }

    public ProfileSeeListFragment() {
        ProfileSeeListFragment$special$$inlined$viewModels$default$1 profileSeeListFragment$special$$inlined$viewModels$default$1 = new ProfileSeeListFragment$special$$inlined$viewModels$default$1(this);
        this.f69374b = FragmentViewModelLazyKt.a(this, Reflection.b(h.class), new ProfileSeeListFragment$special$$inlined$viewModels$default$2(profileSeeListFragment$special$$inlined$viewModels$default$1), new ProfileSeeListFragment$special$$inlined$viewModels$default$3(profileSeeListFragment$special$$inlined$viewModels$default$1, this));
    }

    private final void T0(Pair pair) {
        List<Object> data;
        BaseQuickAdapter p02;
        BaseQuickAdapter p03 = p0();
        if (p03 != null && (data = p03.getData()) != null) {
            Iterator<Object> it = data.iterator();
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i12 = -1;
                    break;
                }
                n6.a aVar = (n6.a) it.next();
                if ((pair.getSecond() == PostType.STAFF_TYPE && (aVar instanceof Staff) && Intrinsics.c(((Staff) aVar).getStaffId(), pair.getFirst())) || ((aVar instanceof ProfileSeeSubjectItem) && Intrinsics.c(((ProfileSeeSubjectItem) aVar).getSubjectId(), pair.getFirst()))) {
                    break;
                }
                i12++;
            }
            if (i12 > 0) {
                if (pair.getSecond() != PostType.STAFF_TYPE) {
                    ty.b.f77254a.a().i(0, (String) pair.getFirst());
                }
                BaseQuickAdapter p04 = p0();
                if (p04 != null) {
                    p04.G0(i12);
                }
                int i13 = i12 - 1;
                if ((data.get(i13) instanceof ProfileSeeTimeItem) && ((i12 >= data.size() || (data.get(i12) instanceof ProfileSeeTimeItem)) && (p02 = p0()) != null)) {
                    p02.G0(i13);
                }
                BaseQuickAdapter p05 = p0();
                if (p05 != null) {
                    i11 = p05.getItemCount();
                }
                if (i11 <= 0) {
                    BaseListFragment.K0(this, (View) null, 1, (Object) null);
                }
            }
        }
    }

    private final h U0() {
        return (h) this.f69374b.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit V0(ProfileSeeListFragment profileSeeListFragment, SubjectCollection subjectCollection) {
        Intrinsics.h(subjectCollection, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        String subjectId = subjectCollection.getSubjectId();
        if (subjectId == null) {
            subjectId = "";
        }
        profileSeeListFragment.T0(new Pair(subjectId, null));
        return Unit.f74408a;
    }

    private final void W0() {
        U0().n().j(this, new b(new f(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit X0(ProfileSeeListFragment profileSeeListFragment, ProfileSeeMultiItemData profileSeeMultiItemData) {
        List<n6.a> items;
        Pager pager;
        if (!(profileSeeMultiItemData == null || (pager = profileSeeMultiItemData.getPager()) == null)) {
            if (Intrinsics.c(pager.getHasMore(), Boolean.TRUE)) {
                profileSeeListFragment.B0();
            } else {
                BaseListFragment.D0(profileSeeListFragment, false, 1, (Object) null);
            }
        }
        if (profileSeeMultiItemData == null || (items = profileSeeMultiItemData.getItems()) == null) {
            profileSeeListFragment.N0();
        } else if (profileSeeListFragment.A0()) {
            profileSeeListFragment.I0(false);
            if (items.isEmpty()) {
                BaseListFragment.K0(profileSeeListFragment, (View) null, 1, (Object) null);
            } else {
                BaseQuickAdapter p02 = profileSeeListFragment.p0();
                if (p02 != null) {
                    p02.n1(items);
                }
            }
        } else {
            BaseQuickAdapter p03 = profileSeeListFragment.p0();
            if (p03 != null) {
                p03.q(items);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Y0(ProfileSeeListFragment profileSeeListFragment, Pair pair) {
        if (pair != null) {
            profileSeeListFragment.T0(pair);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Z0(ProfileSeeListFragment profileSeeListFragment, Integer num) {
        FragmentActivity requireActivity = profileSeeListFragment.requireActivity();
        Intrinsics.g(requireActivity, "requireActivity(...)");
        if ((requireActivity instanceof ProfileSeeActivity) && profileSeeListFragment.f69377e == 1) {
            Intrinsics.e(num);
            ((ProfileSeeActivity) requireActivity).K0(num.intValue());
        }
        return Unit.f74408a;
    }

    private final void a1() {
        e eVar = new e(this);
        String name = AddToDownloadEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, eVar);
    }

    /* access modifiers changed from: private */
    public static final Unit b1(ProfileSeeListFragment profileSeeListFragment, AddToDownloadEvent addToDownloadEvent) {
        BaseQuickAdapter p02;
        List<Object> data;
        Intrinsics.h(addToDownloadEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            BaseQuickAdapter p03 = profileSeeListFragment.p0();
            int i11 = -1;
            if (p03 != null && (data = p03.getData()) != null) {
                Iterator<Object> it = data.iterator();
                int i12 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    n6.a aVar = (n6.a) it.next();
                    if ((aVar instanceof ProfileSeeSubjectItem) && Intrinsics.c(((ProfileSeeSubjectItem) aVar).getSubjectId(), addToDownloadEvent.getSubjectId())) {
                        i11 = i12;
                        break;
                    }
                    i12++;
                }
            }
            if (i11 >= 0 && (p02 = profileSeeListFragment.p0()) != null) {
                p02.notifyItemChanged(i11);
            }
        } catch (Exception unused) {
            a.C0299a.g(lg.a.f27369a, " callback change data fail", false, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    public void G0() {
        h U0 = U0();
        String str = this.f69375c;
        if (str == null) {
            str = "";
        }
        U0.q(str, this.f69377e);
    }

    public String getPageStateLayoutTitle() {
        String str = this.f69376d;
        if (str == null) {
            return "";
        }
        return str;
    }

    public void initListener() {
        super.initListener();
        d dVar = new d(this);
        String name = SubjectCollection.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, dVar);
    }

    public void initViewData() {
        f h02;
        super.initViewData();
        I0(true);
        BaseQuickAdapter p02 = p0();
        if (p02 != null && (h02 = p02.h0()) != null) {
            h02.E(4);
        }
    }

    public void initViewModel() {
        W0();
        U0().l().j(this, new b(new b(this)));
        U0().k().j(this, new b(new c(this)));
        a1();
    }

    public void lazyLoadData() {
        h U0 = U0();
        String str = this.f69375c;
        if (str == null) {
            str = "";
        }
        U0.o(str, this.f69377e);
    }

    public void loadMore() {
        lazyLoadData();
    }

    public BaseQuickAdapter m0() {
        return new com.transsion.usercenter.profile.see.adapter.a();
    }

    public hj.b newLogViewConfig() {
        return new hj.b("movie_audio_archies", false, 2, (DefaultConstructorMarker) null);
    }

    public void onCreate(Bundle bundle) {
        String str;
        int i11;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String str2 = null;
        if (arguments != null) {
            str = arguments.getString("load_user_id");
        } else {
            str = null;
        }
        this.f69375c = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str2 = arguments2.getString("load_title_txt");
        }
        this.f69376d = str2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            i11 = arguments3.getInt("load_type", this.f69377e);
        } else {
            i11 = this.f69377e;
        }
        this.f69377e = i11;
    }

    public void retryLoadData() {
        F0();
    }

    public String s0() {
        String str = this.f69376d;
        if (str == null) {
            return "";
        }
        return str;
    }
}
