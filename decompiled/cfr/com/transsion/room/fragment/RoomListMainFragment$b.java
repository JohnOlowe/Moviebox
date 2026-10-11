/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.content.Context;
import android.view.View;
import androidx.core.content.b;
import androidx.viewpager2.widget.ViewPager2;
import bq.s;
import com.blankj.utilcode.util.a0;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.room.fragment.RoomListMainFragment;
import com.transsion.room.fragment.x1;
import com.transsion.room.view.RoomListMainTabTitleView;
import ik.a;
import j00.c;
import j00.d;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.WrapPagerIndicator;

public final class RoomListMainFragment$b
extends a {
    final /* synthetic */ RoomListMainFragment b;

    RoomListMainFragment$b(RoomListMainFragment roomListMainFragment) {
        this.b = roomListMainFragment;
    }

    public static /* synthetic */ void i(RoomListMainFragment roomListMainFragment, int n8, View view) {
        RoomListMainFragment$b.j(roomListMainFragment, n8, view);
    }

    private static final void j(RoomListMainFragment object, int n8, View view) {
        if ((object = (s)((BaseFragment)object).getMViewBinding()) != null && (object = ((s)object).f) != null) {
            boolean bl = true;
            ((ViewPager2)object).setCurrentItem(n8, bl);
        }
    }

    public int a() {
        return RoomListMainFragment.b0(this.b).length;
    }

    public c b(Context context) {
        Intrinsics.h(context, "context");
        WrapPagerIndicator wrapPagerIndicator = new WrapPagerIndicator(context);
        int n8 = a0.a(3.0f);
        float f9 = (float)n8 * 2.0f;
        wrapPagerIndicator.setRoundRadius(f9);
        n8 = -n8;
        wrapPagerIndicator.setVerticalPadding(n8);
        wrapPagerIndicator.setHorizontalPadding(n8);
        n8 = R$color.bg_01;
        int n9 = androidx.core.content.b.getColor(context, n8);
        wrapPagerIndicator.setFillColor(n9);
        return wrapPagerIndicator;
    }

    public d c(Context object, int n8) {
        Intrinsics.h(object, "context");
        RoomListMainTabTitleView roomListMainTabTitleView = new RoomListMainTabTitleView((Context)object);
        object = this.b;
        int n9 = RoomListMainFragment.b0((RoomListMainFragment)object)[n8];
        roomListMainTabTitleView.setTextById(n9);
        x1 x12 = new x1((RoomListMainFragment)object, n8);
        roomListMainTabTitleView.setOnClickListener(x12);
        return roomListMainTabTitleView;
    }
}

