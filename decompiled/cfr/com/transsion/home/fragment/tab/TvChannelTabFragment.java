/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.RecyclerView;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.home.R$id;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.fragment.tab.TvChannelTabFragment$a;
import com.transsion.home.tv.fragment.TVChannelHomeFragment;
import gl.b0;
import hj.b;
import kotlin.jvm.internal.Intrinsics;

public final class TvChannelTabFragment
extends BaseHomeSubFragment {
    public static final TvChannelTabFragment$a h;
    public static final int i;
    private TVChannelHomeFragment g;

    static {
        TvChannelTabFragment$a tvChannelTabFragment$a;
        h = tvChannelTabFragment$a = new TvChannelTabFragment$a(null);
        i = 8;
    }

    public RecyclerView f0() {
        return null;
    }

    public void initView(View object, Bundle bundle) {
        int n8;
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.initView((View)object, bundle);
        object = this.getLogViewConfig();
        if (object != null) {
            n8 = 0;
            bundle = null;
            ((b)object).l(false);
            ((b)object).m(false);
        }
        if ((object = (b0)this.getMViewBinding()) != null && (object = ((b0)object).c) != null && (object = ((View)object).getLayoutParams()) != null) {
            ((ViewGroup.LayoutParams)object).height = n8 = this.h0();
        }
    }

    public void l0(int n8, BiddingNativeManager biddingNativeManager) {
        Intrinsics.h(biddingNativeManager, "wrapperNativeManager");
    }

    public void lazyLoadData() {
        Object object = this.g;
        if (object != null) {
            w w8 = this.getChildFragmentManager().p();
            int n8 = R$id.fl_container;
            object = w8.s(n8, (Fragment)object);
            ((w)object).i();
        }
    }

    public void onCreate(Bundle object) {
        String string2;
        int n8;
        Object object2;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        if (object != null) {
            object2 = "tab_id";
            n8 = ((BaseBundle)object).getInt((String)object2);
        } else {
            n8 = 0;
            object = null;
        }
        object2 = this.getArguments();
        if (object2 == null || (object2 = ((BaseBundle)object2).getString(string2 = "tab_code")) == null) {
            object2 = "";
        }
        this.g = object = TVChannelHomeFragment.k.c(n8, (String)object2);
    }

    public b0 r0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = b0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

