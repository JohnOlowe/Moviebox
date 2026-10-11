/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.content.Context;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.i;
import com.transsion.room.fragment.RoomBaseFragment;
import com.transsion.room.fragment.e;
import com.transsion.room.view.RoomHomeTabTitleView;
import ik.a;
import j00.c;
import j00.d;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;

public final class RoomBaseFragment$a
extends a {
    private final ViewPager2 b;
    private final List c;
    final /* synthetic */ RoomBaseFragment d;

    public RoomBaseFragment$a(RoomBaseFragment roomBaseFragment, ViewPager2 viewPager2, List list2) {
        Intrinsics.h(list2, "tabList");
        this.d = roomBaseFragment;
        this.b = viewPager2;
        this.c = list2;
    }

    public static /* synthetic */ void i(RoomBaseFragment$a roomBaseFragment$a, int n8, View view) {
        RoomBaseFragment$a.k(roomBaseFragment$a, n8, view);
    }

    private final LinearLayout.LayoutParams j() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        return layoutParams;
    }

    private static final void k(RoomBaseFragment$a object, int n8, View view) {
        object = ((RoomBaseFragment$a)object).b;
        if (object != null) {
            boolean bl = true;
            ((ViewPager2)object).setCurrentItem(n8, bl);
        }
    }

    public int a() {
        return this.c.size();
    }

    public c b(Context context) {
        Intrinsics.h(context, "context");
        LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
        int n8 = 2;
        linePagerIndicator.setMode(n8);
        float f9 = 2.0f;
        float f10 = i.e(f9);
        linePagerIndicator.setLineHeight(f10);
        f10 = i.e(57.0f);
        linePagerIndicator.setLineWidth(f10);
        Integer[] integerArray = new AccelerateInterpolator();
        linePagerIndicator.setStartInterpolator((Interpolator)integerArray);
        integerArray = new DecelerateInterpolator(f9);
        linePagerIndicator.setEndInterpolator((Interpolator)integerArray);
        Integer n9 = -1;
        integerArray = new Integer[3];
        integerArray[0] = n9;
        integerArray[1] = n9;
        integerArray[n8] = n9;
        linePagerIndicator.setColors(integerArray);
        return linePagerIndicator;
    }

    public d c(Context object, int n8) {
        Intrinsics.h(object, "context");
        RoomHomeTabTitleView roomHomeTabTitleView = new RoomHomeTabTitleView((Context)object);
        object = this.d;
        List list2 = this.c;
        ((RoomBaseFragment)object).x0(roomHomeTabTitleView, n8, list2);
        object = new e(this, n8);
        roomHomeTabTitleView.setOnClickListener((View.OnClickListener)object);
        return roomHomeTabTitleView;
    }

    public LinearLayout.LayoutParams h(Context context, int n8) {
        Intrinsics.h(context, "context");
        return this.j();
    }
}

