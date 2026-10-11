/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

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
import com.transsion.room.api.RoomHomeParentType;
import com.transsion.room.fragment.RoomHomeFragment;
import com.transsion.room.fragment.RoomHomeFragment$a;
import hj.b;
import kotlin.jvm.internal.Intrinsics;

public final class TopRoomFragment
extends BaseHomeSubFragment {
    private RoomHomeFragment g;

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
        if ((object = (gl.w)this.getMViewBinding()) != null && (object = ((gl.w)object).c) != null && (object = ((View)object).getLayoutParams()) != null) {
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
        super.onCreate((Bundle)object);
        RoomHomeFragment$a roomHomeFragment$a = RoomHomeFragment.r;
        RoomHomeParentType roomHomeParentType = RoomHomeParentType.TOP_TAB;
        this.g = object = RoomHomeFragment$a.b(roomHomeFragment$a, roomHomeParentType, null, null, 6, null);
    }

    public gl.w r0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = gl.w.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

