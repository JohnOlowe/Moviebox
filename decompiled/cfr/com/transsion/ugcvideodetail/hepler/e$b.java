/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler;

import android.content.Context;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.i;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.play.detail.widget.PlayDetailResTabTitleView;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoInteractiveInfo;
import com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom;
import com.transsion.ugcvideodetail.hepler.e;
import com.transsion.ugcvideodetail.hepler.f;
import ik.a;
import j00.c;
import j00.d;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;

public final class e$b
extends a {
    private final ViewPager2 b;
    private final List c;
    final /* synthetic */ e d;

    public e$b(e e9, ViewPager2 viewPager2, List list2) {
        Intrinsics.h(list2, "tabList");
        this.d = e9;
        this.b = viewPager2;
        this.c = list2;
    }

    public static /* synthetic */ void i(int n8, e e9, PlayDetailResTabTitleView playDetailResTabTitleView, e$b e$b, View view) {
        e$b.k(n8, e9, playDetailResTabTitleView, e$b, view);
    }

    private final LinearLayout.LayoutParams j() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        int n8 = dk.a.b(6);
        layoutParams.setMarginStart(n8);
        n8 = dk.a.b(2);
        layoutParams.setMarginEnd(n8);
        return layoutParams;
    }

    private static final void k(int n8, e object, PlayDetailResTabTitleView object2, e$b e$b, View view) {
        boolean bl;
        int n9 = 1;
        if (n8 == n9 && (bl = e.i((e)object))) {
            bl = false;
            e.l((e)object, false);
            ((PlayDetailResTabTitleView)object2).setDotVisibility(false);
            object = com.transsion.baselib.report.launch.b.a.b();
            object2 = "key_subj_comment_dot";
            ((MMKV)object).putBoolean((String)object2, false);
        }
        if ((object = e$b.b) != null) {
            ((ViewPager2)object).setCurrentItem(n8, n9 != 0);
        }
    }

    public int a() {
        int n8;
        UGCVideoPlayFrom uGCVideoPlayFrom;
        Object object = e.f(this.d);
        if (object == (uGCVideoPlayFrom = UGCVideoPlayFrom.LOCAL_VIDEO)) {
            object = e.g(this.d);
            n8 = object.size() + -1;
        } else {
            object = e.g(this.d);
            n8 = object.size();
        }
        return n8;
    }

    public c b(Context object) {
        int n8 = 1;
        Intrinsics.h(object, "context");
        Object object2 = e.f(this.d);
        Object object3 = UGCVideoPlayFrom.LOCAL_VIDEO;
        if (object2 == object3) {
            object2 = new LinePagerIndicator((Context)object);
            object = 0;
            Integer[] integerArray = new Integer[n8];
            integerArray[0] = object;
            ((LinePagerIndicator)object2).setColors(integerArray);
        } else {
            object2 = new LinePagerIndicator((Context)object);
            ((LinePagerIndicator)object2).setMode(n8);
            float f9 = i.e(3.0f);
            ((LinePagerIndicator)object2).setLineHeight(f9);
            object = new AccelerateInterpolator();
            ((LinePagerIndicator)object2).setStartInterpolator((Interpolator)object);
            float f10 = 2.0f;
            object = new DecelerateInterpolator(f10);
            ((LinePagerIndicator)object2).setEndInterpolator((Interpolator)object);
            int n9 = -1;
            f9 = 0.0f / 0.0f;
            object3 = n9;
            Integer n10 = n9;
            object = n9;
            int n11 = 3;
            Integer[] integerArray = new Integer[n11];
            integerArray[0] = object3;
            integerArray[n8] = n10;
            n8 = 2;
            integerArray[n8] = object;
            ((LinePagerIndicator)object2).setColors(integerArray);
        }
        return object2;
    }

    public d c(Context object, int n8) {
        Object object2;
        Intrinsics.h(object, "context");
        PlayDetailResTabTitleView playDetailResTabTitleView = new PlayDetailResTabTitleView((Context)object);
        object = this.d;
        int n9 = 1;
        if (n8 == n9) {
            n9 = e.i((e)object) ? 1 : 0;
            playDetailResTabTitleView.setDotVisibility(n9 != 0);
            object2 = e.h((e)object);
            if (object2 != null && (object2 = ((UGCVideo)object2).getInteractiveInfo()) != null && (object2 = ((UGCVideoInteractiveInfo)object2).getCommentNum()) != null && (object2 = StringsKt.v((String)object2)) != null) {
                n9 = (Integer)object2;
            } else {
                n9 = 0;
                object2 = null;
            }
            int n10 = 99;
            CharSequence charSequence = "";
            object2 = n9 > n10 ? "99+" : (n9 <= 0 ? charSequence : String.valueOf(n9));
            Object e9 = this.c.get(n8);
            int n11 = object2.length();
            if (n11 != 0) {
                charSequence = new StringBuilder();
                String string2 = "(";
                ((StringBuilder)charSequence).append(string2);
                ((StringBuilder)charSequence).append((String)object2);
                object2 = ")";
                ((StringBuilder)charSequence).append((String)object2);
                charSequence = ((StringBuilder)charSequence).toString();
            }
            object2 = new StringBuilder();
            ((StringBuilder)object2).append(e9);
            ((StringBuilder)object2).append((String)charSequence);
            object2 = ((StringBuilder)object2).toString();
            playDetailResTabTitleView.setTitle((String)object2);
        } else {
            object2 = (String)this.c.get(n8);
            playDetailResTabTitleView.setTitle((String)object2);
        }
        object2 = new f(n8, (e)object, playDetailResTabTitleView, this);
        playDetailResTabTitleView.setOnClickListener((View.OnClickListener)object2);
        return playDetailResTabTitleView;
    }

    public LinearLayout.LayoutParams h(Context context, int n8) {
        Intrinsics.h(context, "context");
        return this.j();
    }
}

