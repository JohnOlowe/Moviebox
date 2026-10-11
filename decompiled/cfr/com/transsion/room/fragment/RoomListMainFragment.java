/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import ak.x;
import android.app.Activity;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import bq.s;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import com.transsion.room.R$string;
import com.transsion.room.fragment.RoomListMainFragment$a;
import com.transsion.room.fragment.RoomListMainFragment$b;
import com.transsion.room.fragment.RoomListMainFragment$c;
import com.transsion.room.fragment.RoomListMainFragment$d;
import com.transsion.room.fragment.w1;
import ik.a;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;

public final class RoomListMainFragment
extends BaseFragment {
    public static final RoomListMainFragment$a f;
    private FragmentStateAdapter a;
    private ORCommonNavigator b;
    private int c;
    private boolean d;
    private final Integer[] e;

    static {
        RoomListMainFragment$a roomListMainFragment$a;
        f = roomListMainFragment$a = new RoomListMainFragment$a(null);
    }

    public RoomListMainFragment() {
        Integer n8 = R$string.Your_rooms;
        Integer n9 = R$string.Room_list;
        Integer[] integerArray = new Integer[]{n8, n9};
        this.e = integerArray;
    }

    public static /* synthetic */ void a0(RoomListMainFragment roomListMainFragment, View view) {
        RoomListMainFragment.g0(roomListMainFragment, view);
    }

    public static final /* synthetic */ Integer[] b0(RoomListMainFragment roomListMainFragment) {
        return roomListMainFragment.e;
    }

    public static final /* synthetic */ boolean c0(RoomListMainFragment roomListMainFragment) {
        return roomListMainFragment.d;
    }

    public static final /* synthetic */ void d0(RoomListMainFragment roomListMainFragment, int n8) {
        roomListMainFragment.c = n8;
    }

    private final void e0() {
        Object object = this.requireContext();
        Object object2 = new ORCommonNavigator((Context)object);
        object = new RoomListMainFragment$b(this);
        ((ORCommonNavigator)object2).setAdapter((a)object);
        this.b = object2;
        object2 = (s)this.getMViewBinding();
        if (object2 != null && (object2 = ((s)object2).e) != null) {
            object = this.b;
            ((MagicIndicator)object2).setNavigator((h00.a)object);
        }
        if ((object2 = (s)this.getMViewBinding()) != null && (object2 = ((s)object2).f) != null) {
            object = new RoomListMainFragment$c(this);
            ((ViewPager2)object2).registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object);
        }
        if ((object2 = (s)this.getMViewBinding()) != null && (object2 = ((s)object2).f) != null) {
            int n8 = this.c;
            ((ViewPager2)object2).setCurrentItem(n8, false);
        }
    }

    private static final void g0(RoomListMainFragment y02, View view) {
        if ((y02 = ((Fragment)y02).getActivity()) != null) {
            ((Activity)((Object)y02)).finish();
        }
    }

    private final void initViewPager() {
        Object object = new RoomListMainFragment$d(this);
        this.a = object;
        object = (s)this.getMViewBinding();
        if (object != null && (object = ((s)object).f) != null) {
            FragmentStateAdapter fragmentStateAdapter = this.a;
            ((ViewPager2)object).setAdapter(fragmentStateAdapter);
        }
        this.e0();
    }

    public s f0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = s.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initView(View object, Bundle object2) {
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = (s)this.getMViewBinding();
        if (object != null && (object = ((s)object).d) != null) {
            jg.c.e((View)object);
        }
        if ((object = (s)this.getMViewBinding()) != null && (object = ((s)object).c) != null) {
            object2 = new w1(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        this.initViewPager();
    }

    public void lazyLoadData() {
    }

    public void onCreate(Bundle object) {
        int n8;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        boolean bl = false;
        String string2 = null;
        if (object != null) {
            String string3 = "index";
            n8 = ((BaseBundle)object).getInt(string3);
        } else {
            n8 = 0;
            object = null;
        }
        this.c = n8;
        object = this.getArguments();
        if (object != null) {
            string2 = "is_select_room";
            bl = ((BaseBundle)object).getBoolean(string2);
        }
        this.d = bl;
        object = ImmersionBar.with(this);
        bl = x.a.a() ^ true;
        ((ImmersionBar)object).statusBarDarkFont(bl).init();
    }
}

