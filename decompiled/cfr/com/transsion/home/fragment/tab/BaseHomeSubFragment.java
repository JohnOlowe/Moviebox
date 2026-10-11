/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import ak.g;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.therouter.TheRouter;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.strategy.d;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.home.fragment.home.HomeFragment;
import com.transsion.home.fragment.tab.BaseHomeSubFragment$a;
import com.transsion.home.fragment.tab.a;
import com.transsion.memberapi.IMemberApi;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import zm.e;

public abstract class BaseHomeSubFragment
extends BaseFragment
implements e {
    public static final BaseHomeSubFragment$a e;
    public static final int f;
    private boolean a;
    private String b;
    private int c;
    private BiddingListManager d;

    static {
        BaseHomeSubFragment$a baseHomeSubFragment$a;
        e = baseHomeSubFragment$a = new BaseHomeSubFragment$a(null);
        f = 8;
    }

    public static /* synthetic */ Unit a0(BaseHomeSubFragment baseHomeSubFragment, int n8, BiddingNativeManager biddingNativeManager) {
        return BaseHomeSubFragment.j0(baseHomeSubFragment, n8, biddingNativeManager);
    }

    private final void initAd() {
        Object object = this.g0();
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (bl) {
            return;
        }
        object = this.f0();
        if (object == null) {
            return;
        }
        this.d = object = new BiddingListManager();
        Object object2 = this.f0();
        ((BiddingListManager)object).F((RecyclerView)object2);
        object = this.d;
        if (object != null) {
            object2 = v.a(this);
            ((BiddingListManager)object).A((n0)object2);
        }
        if ((object = this.d) != null) {
            object2 = this.g0();
            ((BiddingListManager)object).G((String)object2);
        }
        if ((object = this.d) != null) {
            int n8 = this.c;
            object2 = String.valueOf(n8);
            ((BiddingListManager)object).H((String)object2);
        }
        if ((object = this.d) != null) {
            object2 = new a(this);
            ((BiddingListManager)object).z((Function2)object2);
        }
        this.q0(null);
    }

    private static final Unit j0(BaseHomeSubFragment baseHomeSubFragment, int n8, BiddingNativeManager biddingNativeManager) {
        Intrinsics.h(biddingNativeManager, "current");
        baseHomeSubFragment.l0(n8, biddingNativeManager);
        return Unit.a;
    }

    private final void m0() {
        String string2;
        Fragment fragment = this.getParentFragment();
        boolean bl = fragment instanceof HomeFragment;
        fragment = bl ? (HomeFragment)fragment : null;
        if ((fragment == null || (string2 = ((HomeFragment)fragment).J0()) == null) && (string2 = this.b) == null) {
            string2 = "";
        }
        if (fragment != null) {
            boolean bl2 = true;
            ((HomeFragment)fragment).b1(string2, bl2);
        }
    }

    public final void b0(boolean bl) {
        this.a = bl;
        Fragment fragment = this.getParentFragment();
        boolean bl2 = fragment instanceof HomeFragment;
        fragment = bl2 ? (HomeFragment)fragment : null;
        if (fragment != null) {
            ((HomeFragment)fragment).D0(bl);
        }
    }

    public void c0() {
        this.m0();
        this.n0();
    }

    public final String d0() {
        return this.b;
    }

    public final int e0() {
        return this.c;
    }

    public abstract RecyclerView f0();

    public String g0() {
        return "HomeFragmentListLinearTemplateAd";
    }

    public final int h0() {
        int n8 = a0.a(78.0f);
        int n9 = com.blankj.utilcode.util.d.c();
        return n8 + n9;
    }

    public final BiddingListManager i0() {
        return this.d;
    }

    public void initView(View object, Bundle object2) {
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = g.a;
        boolean bl = ((g)object).b();
        if (!bl) {
            this.initAd();
        }
    }

    protected final boolean k0() {
        return this.a;
    }

    public abstract void l0(int var1, BiddingNativeManager var2);

    public final void n0() {
        BiddingListManager biddingListManager = this.d;
        if (biddingListManager != null) {
            biddingListManager.y();
        }
    }

    public final void o0() {
        boolean bl = this.a;
        this.b0(bl);
    }

    public void onCreate(Bundle object) {
        int n8;
        Object[] objectArray;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        if (object != null) {
            objectArray = "tab_code";
            object = ((BaseBundle)object).getString((String)objectArray);
        } else {
            n8 = 0;
            object = null;
        }
        this.b = object;
        object = this.getArguments();
        objectArray = null;
        if (object != null) {
            String string2 = "tab_id";
            n8 = ((BaseBundle)object).getInt(string2);
        } else {
            n8 = 0;
            object = null;
        }
        this.c = n8;
        objectArray = new Object[]{};
        object = (IMemberApi)TheRouter.d(IMemberApi.class, objectArray);
        if (object != null) {
            object.E(this);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.n0();
        Object object = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        object = (IMemberApi)TheRouter.d(clazz, (Object[])object);
        if (object != null) {
            object.t(this);
        }
    }

    public void onMemberStateChange() {
        boolean bl = this.isFirst();
        if (!bl) {
            this.c0();
        }
    }

    public void p0() {
    }

    public final void q0(Map iterator) {
        int n8;
        String string2;
        Map map2 = com.transsion.ad.strategy.d.a.a("");
        Object object = this.getArguments();
        if (object != null) {
            string2 = "tab_id";
            n8 = ((BaseBundle)object).getInt(string2);
            object = n8;
        } else {
            n8 = 0;
            object = null;
        }
        object = String.valueOf(object);
        string2 = "channelId";
        map2.put(string2, object);
        if (iterator != null) {
            iterator = iterator.entrySet().iterator();
            while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                object = iterator.next();
                string2 = object.getKey();
                object = object.getValue();
                map2.put(string2, object);
            }
        }
        if ((iterator = this.d) != null) {
            ((BiddingListManager)((Object)iterator)).B(map2);
        }
    }
}

