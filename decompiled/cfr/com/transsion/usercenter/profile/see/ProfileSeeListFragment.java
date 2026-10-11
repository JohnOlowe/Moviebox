/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.see;

import android.os.BaseBundle;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baseui.fragment.BaseListFragment;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.publish.bean.SubjectCollection;
import com.transsion.share.bean.PostType;
import com.transsion.usercenter.profile.see.ProfileSeeActivity;
import com.transsion.usercenter.profile.see.ProfileSeeListFragment$a;
import com.transsion.usercenter.profile.see.ProfileSeeListFragment$b;
import com.transsion.usercenter.profile.see.ProfileSeeListFragment$special$$inlined$viewModels$default$1;
import com.transsion.usercenter.profile.see.ProfileSeeListFragment$special$$inlined$viewModels$default$2;
import com.transsion.usercenter.profile.see.ProfileSeeListFragment$special$$inlined$viewModels$default$3;
import com.transsion.usercenter.profile.see.adapter.a;
import com.transsion.usercenter.profile.see.b;
import com.transsion.usercenter.profile.see.bean.ProfileSeeMultiItemData;
import com.transsion.usercenter.profile.see.bean.ProfileSeeSubjectItem;
import com.transsion.usercenter.profile.see.bean.ProfileSeeTimeItem;
import com.transsion.usercenter.profile.see.c;
import com.transsion.usercenter.profile.see.d;
import com.transsion.usercenter.profile.see.e;
import com.transsion.usercenter.profile.see.f;
import com.transsion.usercenter.profile.see.h;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import lg.a$a;

public final class ProfileSeeListFragment
extends BaseListFragment {
    public static final ProfileSeeListFragment$a f;
    private final Lazy b;
    private String c;
    private String d;
    private int e;

    static {
        ProfileSeeListFragment$a profileSeeListFragment$a;
        f = profileSeeListFragment$a = new ProfileSeeListFragment$a(null);
    }

    public ProfileSeeListFragment() {
        Object object = new ProfileSeeListFragment$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(h.class);
        ProfileSeeListFragment$special$$inlined$viewModels$default$2 profileSeeListFragment$special$$inlined$viewModels$default$2 = new ProfileSeeListFragment$special$$inlined$viewModels$default$2((Function0)object);
        ProfileSeeListFragment$special$$inlined$viewModels$default$3 profileSeeListFragment$special$$inlined$viewModels$default$3 = new ProfileSeeListFragment$special$$inlined$viewModels$default$3((Function0)object, this);
        this.b = object = FragmentViewModelLazyKt.a(this, kClass, profileSeeListFragment$special$$inlined$viewModels$default$2, profileSeeListFragment$special$$inlined$viewModels$default$3);
        this.e = 1;
    }

    public static /* synthetic */ Unit O0(ProfileSeeListFragment profileSeeListFragment, Integer n8) {
        return ProfileSeeListFragment.Z0(profileSeeListFragment, n8);
    }

    public static /* synthetic */ Unit P0(ProfileSeeListFragment profileSeeListFragment, Pair pair) {
        return ProfileSeeListFragment.Y0(profileSeeListFragment, pair);
    }

    public static /* synthetic */ Unit Q0(ProfileSeeListFragment profileSeeListFragment, SubjectCollection subjectCollection) {
        return ProfileSeeListFragment.V0(profileSeeListFragment, subjectCollection);
    }

    public static /* synthetic */ Unit R0(ProfileSeeListFragment profileSeeListFragment, ProfileSeeMultiItemData profileSeeMultiItemData) {
        return ProfileSeeListFragment.X0(profileSeeListFragment, profileSeeMultiItemData);
    }

    public static /* synthetic */ Unit S0(ProfileSeeListFragment profileSeeListFragment, AddToDownloadEvent addToDownloadEvent) {
        return ProfileSeeListFragment.b1(profileSeeListFragment, addToDownloadEvent);
    }

    private final void T0(Pair object) {
        Object object2 = this.p0();
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            Object object3;
            int n8;
            int n9;
            Object object4;
            block11: {
                boolean bl;
                object4 = object2.iterator();
                n9 = 0;
                n8 = 0;
                while (bl = object4.hasNext()) {
                    boolean bl2;
                    Object object5;
                    object3 = (n6.a)object4.next();
                    Object object6 = ((Pair)object).getSecond();
                    if (object6 == (object5 = PostType.STAFF_TYPE) && (bl2 = object3 instanceof Staff)) {
                        object6 = object3;
                        object6 = ((Staff)object3).getStaffId();
                        bl2 = Intrinsics.c(object6, object5 = ((Pair)object).getFirst());
                        if (bl2) break block11;
                    }
                    if (!(bl2 = object3 instanceof ProfileSeeSubjectItem) || !(bl = Intrinsics.c(object3 = ((ProfileSeeSubjectItem)object3).getSubjectId(), object6 = ((Pair)object).getFirst()))) {
                        ++n8;
                        continue;
                    }
                    break block11;
                }
                n8 = -1;
            }
            if (n8 > 0) {
                int n10;
                int n11;
                int n12;
                object4 = ((Pair)object).getSecond();
                if (object4 != (object3 = PostType.STAFF_TYPE)) {
                    object4 = ty.b.a.a();
                    object = (String)((Pair)object).getFirst();
                    ((ty.b)object4).i(0, (String)object);
                }
                if ((object = this.p0()) != null) {
                    ((BaseQuickAdapter)object).G0(n8);
                }
                if ((n12 = (object4 = object2.get(n11 = n8 + -1)) instanceof ProfileSeeTimeItem) != 0 && (n8 >= (n12 = object2.size()) || (n10 = (object2 = object2.get(n8)) instanceof ProfileSeeTimeItem) != 0) && (object2 = this.p0()) != null) {
                    ((BaseQuickAdapter)object2).G0(n11);
                }
                if ((object = this.p0()) != null) {
                    n9 = ((BaseQuickAdapter)object).getItemCount();
                }
                if (n9 <= 0) {
                    n11 = 0;
                    object = null;
                    n10 = 1;
                    BaseListFragment.K0(this, null, n10, null);
                }
            }
        }
    }

    private final h U0() {
        return (h)this.b.getValue();
    }

    private static final Unit V0(ProfileSeeListFragment profileSeeListFragment, SubjectCollection object) {
        Intrinsics.h(object, "value");
        object = ((SubjectCollection)object).getSubjectId();
        if (object == null) {
            object = "";
        }
        Pair pair = new Pair(object, null);
        profileSeeListFragment.T0(pair);
        return Unit.a;
    }

    private final void W0() {
        LiveData liveData = this.U0().n();
        f f9 = new f(this);
        ProfileSeeListFragment$b profileSeeListFragment$b = new ProfileSeeListFragment$b(f9);
        liveData.j(this, profileSeeListFragment$b);
    }

    private static final Unit X0(ProfileSeeListFragment object, ProfileSeeMultiItemData object2) {
        boolean bl;
        Serializable serializable;
        int n8 = 1;
        boolean bl2 = false;
        if (object2 != null && (serializable = ((ProfileSeeMultiItemData)object2).getPager()) != null) {
            Boolean bl3;
            bl = Intrinsics.c(serializable = serializable.getHasMore(), bl3 = Boolean.TRUE);
            if (bl) {
                ((BaseListFragment)object).B0();
            } else {
                BaseListFragment.D0((BaseListFragment)object, false, n8, null);
            }
        }
        if (object2 != null && (object2 = ((ProfileSeeMultiItemData)object2).getItems()) != null) {
            bl = ((BaseListFragment)object).A0();
            if (bl) {
                ((BaseListFragment)object).I0(false);
                bl2 = object2.isEmpty();
                if (bl2) {
                    BaseListFragment.K0((BaseListFragment)object, null, n8, null);
                } else if ((object = ((BaseListFragment)object).p0()) != null) {
                    object2 = (Collection)object2;
                    ((BaseQuickAdapter)object).n1((Collection)object2);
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

    private static final Unit Y0(ProfileSeeListFragment profileSeeListFragment, Pair pair) {
        if (pair != null) {
            profileSeeListFragment.T0(pair);
        }
        return Unit.a;
    }

    private static final Unit Z0(ProfileSeeListFragment profileSeeListFragment, Integer n8) {
        int n9;
        FragmentActivity fragmentActivity = profileSeeListFragment.requireActivity();
        String string2 = "requireActivity(...)";
        Intrinsics.g(fragmentActivity, string2);
        int n10 = fragmentActivity instanceof ProfileSeeActivity;
        if (n10 != 0 && (n9 = profileSeeListFragment.e) == (n10 = 1)) {
            fragmentActivity = (ProfileSeeActivity)fragmentActivity;
            Intrinsics.e(n8);
            n9 = n8;
            ((ProfileSeeActivity)fragmentActivity).K0(n9);
        }
        return Unit.a;
    }

    private final void a1() {
        e e9 = new e(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = AddToDownloadEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, e9);
    }

    private static final Unit b1(ProfileSeeListFragment object, AddToDownloadEvent addToDownloadEvent) {
        block17: {
            int n8;
            Iterator iterator;
            block15: {
                Intrinsics.h(addToDownloadEvent, "value");
                iterator = ((BaseListFragment)object).p0();
                n8 = -1;
                if (iterator == null) break block15;
                iterator = ((BaseQuickAdapter)((Object)iterator)).getData();
                if (iterator == null) break block15;
                iterator = iterator.iterator();
                int n9 = 0;
                while (true) {
                    block16: {
                        boolean bl = iterator.hasNext();
                        if (!bl) break;
                        Object object2 = iterator.next();
                        object2 = (n6.a)object2;
                        boolean bl2 = object2 instanceof ProfileSeeSubjectItem;
                        if (bl2) {
                            object2 = (ProfileSeeSubjectItem)object2;
                            object2 = ((Subject)object2).getSubjectId();
                            String string2 = addToDownloadEvent.getSubjectId();
                            bl = Intrinsics.c(object2, string2);
                            if (!bl) break block16;
                            n8 = n9;
                            break;
                        }
                    }
                    ++n9;
                }
            }
            if (n8 < 0) break block17;
            object = ((BaseListFragment)object).p0();
            if (object == null) break block17;
            try {
                ((RecyclerView$Adapter)object).notifyItemChanged(n8);
            }
            catch (Exception exception) {
                object = lg.a.a;
                int n10 = 2;
                iterator = null;
                String string3 = " callback change data fail";
                a$a.g((a$a)object, string3, false, n10, null);
            }
        }
        return Unit.a;
    }

    public void G0() {
        h h9 = this.U0();
        String string2 = this.c;
        if (string2 == null) {
            string2 = "";
        }
        int n8 = this.e;
        h9.q(string2, n8);
    }

    public String getPageStateLayoutTitle() {
        String string2 = this.d;
        if (string2 == null) {
            string2 = "";
        }
        return string2;
    }

    public void initListener() {
        super.initListener();
        d d9 = new d(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = SubjectCollection.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, d9);
    }

    public void initViewData() {
        super.initViewData();
        boolean bl = true;
        this.I0(bl);
        Object object = this.p0();
        if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
            int n8 = 4;
            ((r6.f)object).E(n8);
        }
    }

    public void initViewModel() {
        this.W0();
        LiveData liveData = this.U0().l();
        Function1 function1 = new b(this);
        ProfileSeeListFragment$b profileSeeListFragment$b = new ProfileSeeListFragment$b(function1);
        liveData.j(this, profileSeeListFragment$b);
        liveData = this.U0().k();
        function1 = new c(this);
        profileSeeListFragment$b = new ProfileSeeListFragment$b(function1);
        liveData.j(this, profileSeeListFragment$b);
        this.a1();
    }

    public void lazyLoadData() {
        h h9 = this.U0();
        String string2 = this.c;
        if (string2 == null) {
            string2 = "";
        }
        int n8 = this.e;
        h9.o(string2, n8);
    }

    public void loadMore() {
        this.lazyLoadData();
    }

    public BaseQuickAdapter m0() {
        a a9 = new a();
        return a9;
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("movie_audio_archies", false, 2, null);
        return b9;
    }

    public void onCreate(Bundle object) {
        int n8;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        String string2 = null;
        if (object != null) {
            String string3 = "load_user_id";
            object = ((BaseBundle)object).getString(string3);
        } else {
            n8 = 0;
            object = null;
        }
        this.c = object;
        object = this.getArguments();
        if (object != null) {
            string2 = ((BaseBundle)object).getString("load_title_txt");
        }
        this.d = string2;
        object = this.getArguments();
        if (object != null) {
            string2 = "load_type";
            int n9 = this.e;
            n8 = ((BaseBundle)object).getInt(string2, n9);
        } else {
            n8 = this.e;
        }
        this.e = n8;
    }

    public void retryLoadData() {
        this.F0();
    }

    public String s0() {
        String string2 = this.d;
        if (string2 == null) {
            string2 = "";
        }
        return string2;
    }
}

