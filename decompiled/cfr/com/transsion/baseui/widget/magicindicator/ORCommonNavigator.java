/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget.magicindicator;

import android.content.Context;
import android.database.DataSetObserver;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator$a;
import g00.b$a;
import ik.a;
import j00.b;
import j00.c;
import j00.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.R$id;
import net.lucode.hackware.magicindicator.R$layout;

public final class ORCommonNavigator
extends FrameLayout
implements h00.a,
b$a {
    public static final int $stable = 8;
    private HorizontalScrollView a;
    private LinearLayout b;
    private LinearLayout c;
    private c d;
    private a e;
    private final g00.b f;
    private boolean g;
    private boolean h;
    private float i;
    private boolean j;
    private boolean k;
    private int l;
    private int m;
    private boolean n;
    private boolean o;
    private boolean p;
    private final List q;
    private final DataSetObserver r;

    public ORCommonNavigator(Context object) {
        boolean bl;
        Intrinsics.e(object);
        super((Context)object);
        this.f = object = new g00.b();
        this.i = 0.5f;
        this.j = bl = true;
        this.k = bl;
        this.p = bl;
        Object object2 = new ArrayList();
        this.q = object2;
        this.r = object2 = new ORCommonNavigator$a(this);
        ((g00.b)object).k(this);
    }

    private final void a() {
        int n8;
        Object object;
        this.removeAllViews();
        boolean bl = this.g;
        if (bl) {
            object = LayoutInflater.from(this.getContext());
            n8 = R$layout.pager_navigator_layout_no_scroll;
            object = ((LayoutInflater)object).inflate(n8, (ViewGroup)this);
        } else {
            object = LayoutInflater.from(this.getContext());
            n8 = R$layout.pager_navigator_layout;
            object = ((LayoutInflater)object).inflate(n8, (ViewGroup)this);
        }
        n8 = R$id.scroll_view;
        Object object2 = ((View)object).findViewById(n8);
        Intrinsics.f(object2, "null cannot be cast to non-null type android.widget.HorizontalScrollView");
        object2 = (HorizontalScrollView)object2;
        this.a = object2;
        n8 = R$id.title_container;
        object2 = ((View)object).findViewById(n8);
        String string2 = "null cannot be cast to non-null type android.widget.LinearLayout";
        Intrinsics.f(object2, string2);
        object2 = (LinearLayout)object2;
        this.b = object2;
        if (object2 != null) {
            int n9 = this.m;
            int n10 = this.l;
            ((View)object2).setPadding(n9, 0, n10, 0);
        }
        n8 = R$id.indicator_container;
        object = ((View)object).findViewById(n8);
        Intrinsics.f(object, string2);
        this.c = object = (LinearLayout)object;
        n8 = this.n ? 1 : 0;
        if (n8 != 0 && object != null && (object = ((View)object).getParent()) != null) {
            object2 = this.c;
            object.bringChildToFront((View)object2);
        }
        this.b();
    }

    public static final /* synthetic */ a access$getMAdapter$p(ORCommonNavigator oRCommonNavigator) {
        return oRCommonNavigator.e;
    }

    public static final /* synthetic */ g00.b access$getMNavigatorHelper$p(ORCommonNavigator oRCommonNavigator) {
        return oRCommonNavigator.f;
    }

    public static final /* synthetic */ void access$init(ORCommonNavigator oRCommonNavigator) {
        oRCommonNavigator.a();
    }

    private final void b() {
        int n8;
        Object object;
        Object object2 = this.f;
        int n9 = ((g00.b)object2).g();
        Object object3 = null;
        int n10 = 0;
        View view = null;
        while (true) {
            int n11;
            Object object4;
            boolean bl = false;
            object = null;
            n8 = -1;
            float f9 = 0.0f / 0.0f;
            if (n10 >= n9) break;
            Object object5 = this.e;
            if (object5 != null) {
                object4 = this.getContext();
                object5 = ((j00.a)object5).c((Context)object4, n10);
            } else {
                object5 = null;
            }
            object4 = this.e;
            if (object4 != null) {
                object = this.getContext();
                String string2 = "getContext(...)";
                Intrinsics.g(object, string2);
                object = ((a)object4).h((Context)object, n10);
            }
            if ((n11 = object5 instanceof View) != 0) {
                Object object6;
                object5 = (View)object5;
                if (object == null) {
                    bl = this.g;
                    if (bl) {
                        object = new LinearLayout.LayoutParams(0, n8);
                        object6 = this.e;
                        if (object6 != null) {
                            object4 = this.getContext();
                            ((LinearLayout.LayoutParams)object).weight = f9 = ((j00.a)object6).d((Context)object4, n10);
                        }
                    } else {
                        n11 = -2;
                        object = new LinearLayout.LayoutParams(n11, n8);
                    }
                }
                if ((object6 = this.b) != null) {
                    ((ViewGroup)object6).addView((View)object5, (ViewGroup.LayoutParams)object);
                }
            }
            ++n10;
        }
        object2 = this.e;
        if (object2 != null) {
            if (object2 != null) {
                object3 = this.getContext();
                object = ((j00.a)object2).b((Context)object3);
            }
            this.d = object;
            n9 = object instanceof View;
            if (n9 != 0) {
                object2 = new FrameLayout.LayoutParams(n8, n8);
                object3 = this.c;
                if (object3 != null) {
                    view = (View)((Object)this.d);
                    ((ViewGroup)object3).addView(view, (ViewGroup.LayoutParams)object2);
                }
            }
        }
    }

    private final void c() {
        this.q.clear();
        g00.b b9 = this.f;
        int n8 = b9.g();
        for (int i8 = 0; i8 < n8; ++i8) {
            int n9;
            k00.a a9 = new k00.a();
            Object object = this.b;
            if (object != null) {
                object = ((ViewGroup)object).getChildAt(i8);
            } else {
                n9 = 0;
                object = null;
            }
            if (object != null) {
                int n10;
                a9.a = n10 = ((View)object).getLeft();
                a9.b = n10 = ((View)object).getTop();
                a9.c = n10 = ((View)object).getRight();
                a9.d = n10 = ((View)object).getBottom();
                boolean bl = object instanceof b;
                if (bl) {
                    object = (b)object;
                    a9.e = n10 = object.getContentLeft();
                    a9.f = n10 = object.getContentTop();
                    a9.g = n10 = object.getContentRight();
                    a9.h = n9 = object.getContentBottom();
                } else {
                    a9.e = n9 = a9.a;
                    a9.f = n9 = a9.b;
                    a9.g = n9 = a9.c;
                    a9.h = n10;
                }
            }
            object = this.q;
            object.add(a9);
        }
    }

    public final a getAdapter() {
        return this.e;
    }

    public final int getLeftPadding() {
        return this.m;
    }

    public final c getPagerIndicator() {
        return this.d;
    }

    public final d getPagerTitleView(int n8) {
        View view;
        LinearLayout linearLayout = this.b;
        Object object = null;
        if (linearLayout == null) {
            return null;
        }
        if (linearLayout != null) {
            view = linearLayout.getChildAt(n8);
        } else {
            n8 = 0;
            view = null;
        }
        boolean bl = view instanceof d;
        if (bl) {
            object = view;
            object = (d)((Object)view);
        }
        return object;
    }

    public final int getRightPadding() {
        return this.l;
    }

    public final float getScrollPivotX() {
        return this.i;
    }

    public final LinearLayout getTitleContainer() {
        return this.b;
    }

    public final boolean isAdjustMode() {
        return this.g;
    }

    public final boolean isEnablePivotScroll() {
        return this.h;
    }

    public final boolean isFollowTouch() {
        return this.k;
    }

    public final boolean isIndicatorOnTop() {
        return this.n;
    }

    public final boolean isReselectWhenLayout() {
        return this.p;
    }

    public final boolean isSkimOver() {
        return this.o;
    }

    public final boolean isSmoothScroll() {
        return this.j;
    }

    public void notifyDataSetChanged() {
        a a9 = this.e;
        if (a9 != null && a9 != null) {
            a9.e();
        }
    }

    public void onAttachToMagicIndicator() {
        this.a();
    }

    public void onDeselected(int n8, int n9) {
        Object object = this.b;
        if (object == null) {
            return;
        }
        boolean bl = (object = object != null ? ((ViewGroup)object).getChildAt(n8) : null) instanceof d;
        if (bl) {
            object = (d)object;
            object.onDeselected(n8, n9);
        }
    }

    public void onDetachFromMagicIndicator() {
    }

    public void onEnter(int n8, int n9, float f9, boolean bl) {
        Object object = this.b;
        if (object == null) {
            return;
        }
        boolean bl2 = (object = object != null ? ((ViewGroup)object).getChildAt(n8) : null) instanceof d;
        if (bl2) {
            object = (d)object;
            object.onEnter(n8, n9, f9, bl);
        }
    }

    /*
     * WARNING - void declaration
     */
    protected void onLayout(boolean bl, int n8, int n9, int n10, int n11) {
        void var5_9;
        void var4_8;
        boolean bl2;
        boolean bl3;
        super.onLayout(bl, bl3 ? 1 : 0, bl2 ? 1 : 0, (int)var4_8, (int)var5_9);
        Object object = this.e;
        if (object != null) {
            int n12;
            boolean bl4;
            List list2;
            this.c();
            object = this.d;
            if (object != null && object != null) {
                list2 = this.q;
                object.onPositionDataProvide(list2);
            }
            if ((bl4 = this.p) && (n12 = ((g00.b)(object = this.f)).f()) == 0) {
                int n13 = this.f.e();
                this.onPageSelected(n13);
                object = this.f;
                int n14 = ((g00.b)object).e();
                bl3 = false;
                list2 = null;
                bl2 = false;
                this.onPageScrolled(n14, 0.0f, 0);
            }
        }
    }

    public void onLeave(int n8, int n9, float f9, boolean bl) {
        Object object = this.b;
        if (object == null) {
            return;
        }
        boolean bl2 = (object = object != null ? ((ViewGroup)object).getChildAt(n8) : null) instanceof d;
        if (bl2) {
            object = (d)object;
            object.onLeave(n8, n9, f9, bl);
        }
    }

    public void onPageScrollStateChanged(int n8) {
        Object object = this.e;
        if (object != null) {
            this.f.h(n8);
            object = this.d;
            if (object != null && object != null) {
                object.onPageScrollStateChanged(n8);
            }
        }
    }

    public void onPageScrolled(int n8, float f9, int n9) {
        Object object = this.e;
        if (object != null) {
            Object object2;
            this.f.i(n8, f9, n9);
            object = this.d;
            if (object != null) {
                object.onPageScrolled(n8, f9, n9);
            }
            if ((object2 = this.a) != null && (n9 = (object2 = this.q).size()) > 0 && n8 >= 0 && n8 < (n9 = (object2 = this.q).size()) && (n9 = (int)(this.k ? 1 : 0)) != 0) {
                float f10;
                double d9 = this.q.size() + -1;
                double d10 = n8;
                n9 = (int)Math.min(d9, d10);
                int n10 = this.q.size() + -1;
                d9 = n10;
                d10 = n8 + 1;
                d9 = Math.min(d9, d10);
                n8 = (int)d9;
                object2 = (k00.a)this.q.get(n9);
                k00.a a9 = (k00.a)this.q.get(n8);
                n9 = ((k00.a)object2).a();
                float f11 = n9;
                object = this.a;
                if (object != null) {
                    n10 = ((View)object).getWidth();
                } else {
                    n10 = 0;
                    object = null;
                    f10 = 0.0f;
                }
                f10 = n10;
                float f12 = this.i;
                f11 -= (f10 *= f12);
                n8 = a9.a();
                float f13 = n8;
                object = this.a;
                if (object != null) {
                    n10 = ((View)object).getWidth();
                } else {
                    n10 = 0;
                    object = null;
                    f10 = 0.0f;
                }
                f10 = n10;
                f12 = this.i;
                f13 -= (f10 *= f12);
                object = this.a;
                if (object != null) {
                    f13 = (f13 - f11) * f9;
                    n8 = (int)(f11 += f13);
                    ((HorizontalScrollView)object).scrollTo(n8, 0);
                }
            }
        }
    }

    public void onPageSelected(int n8) {
        Object object = this.e;
        if (object != null) {
            this.f.j(n8);
            object = this.d;
            if (object != null && object != null) {
                object.onPageSelected(n8);
            }
        }
    }

    public void onSelected(int n8, int n9) {
        Object object;
        Object object2 = this.b;
        if (object2 == null) {
            return;
        }
        int n10 = (object2 = object2 != null ? ((ViewGroup)object2).getChildAt(n8) : null) instanceof d;
        if (n10 != 0) {
            object2 = (d)object2;
            object2.onSelected(n8, n9);
        }
        if ((n9 = (int)(this.g ? 1 : 0)) == 0 && (n9 = (int)(this.k ? 1 : 0)) == 0 && (object = this.a) != null && (n9 = (object = this.q).size()) > 0) {
            double d9 = this.q.size() + -1;
            double d10 = n8;
            d10 = Math.min(d9, d10);
            n8 = (int)d10;
            object = this.q;
            Object object3 = (k00.a)object.get(n8);
            n9 = this.h ? 1 : 0;
            object2 = null;
            if (n9 != 0) {
                n8 = ((k00.a)object3).a();
                float f9 = n8;
                object = this.a;
                Intrinsics.e(object);
                float f10 = ((View)object).getWidth();
                float f11 = this.i;
                f9 -= (f10 *= f11);
                n9 = this.j ? 1 : 0;
                if (n9 != 0) {
                    object = this.a;
                    if (object != null) {
                        n8 = (int)f9;
                        ((HorizontalScrollView)object).smoothScrollTo(n8, 0);
                    }
                } else {
                    object = this.a;
                    if (object != null) {
                        n8 = (int)f9;
                        ((HorizontalScrollView)object).scrollTo(n8, 0);
                    }
                }
            } else {
                object = this.a;
                Intrinsics.e(object);
                n9 = ((View)object).getScrollX();
                n10 = ((k00.a)object3).a;
                if (n9 > n10) {
                    n8 = this.j ? 1 : 0;
                    if (n8 != 0) {
                        object3 = this.a;
                        if (object3 != null) {
                            ((HorizontalScrollView)object3).smoothScrollTo(n10, 0);
                        }
                    } else {
                        object3 = this.a;
                        if (object3 != null) {
                            ((HorizontalScrollView)object3).scrollTo(n10, 0);
                        }
                    }
                } else {
                    object = this.a;
                    Intrinsics.e(object);
                    n9 = ((View)object).getScrollX();
                    n10 = this.getWidth();
                    n8 = ((k00.a)object3).c;
                    if ((n9 += n10) < n8) {
                        n9 = this.j ? 1 : 0;
                        if (n9 != 0) {
                            object = this.a;
                            if (object != null) {
                                n10 = this.getWidth();
                                ((HorizontalScrollView)object).smoothScrollTo(n8 -= n10, 0);
                            }
                        } else {
                            object = this.a;
                            if (object != null) {
                                n10 = this.getWidth();
                                ((HorizontalScrollView)object).scrollTo(n8 -= n10, 0);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void setAdapter(a object) {
        Object object2;
        a a9 = this.e;
        if (a9 == object) {
            return;
        }
        if (a9 != null && a9 != null) {
            object2 = this.r;
            a9.g((DataSetObserver)object2);
        }
        this.e = object;
        int n8 = 0;
        a9 = null;
        if (object != null) {
            if (object != null) {
                object2 = this.r;
                ((j00.a)object).f((DataSetObserver)object2);
            }
            object = this.f;
            object2 = this.e;
            if (object2 != null) {
                n8 = ((j00.a)object2).a();
            }
            ((g00.b)object).m(n8);
            object = this.b;
            if (object != null && (object = this.e) != null) {
                ((j00.a)object).e();
            }
        } else {
            object = this.f;
            ((g00.b)object).m(0);
            this.a();
        }
    }

    public final void setAdjustMode(boolean bl) {
        this.g = bl;
    }

    public final void setEnablePivotScroll(boolean bl) {
        this.h = bl;
    }

    public final void setFollowTouch(boolean bl) {
        this.k = bl;
    }

    public final void setIndicatorOnTop(boolean bl) {
        this.n = bl;
    }

    public final void setLeftPadding(int n8) {
        this.m = n8;
    }

    public final void setReselectWhenLayout(boolean bl) {
        this.p = bl;
    }

    public final void setRightPadding(int n8) {
        this.l = n8;
    }

    public final void setScrollPivotX(float f9) {
        this.i = f9;
    }

    public final void setSkimOver(boolean bl) {
        this.o = bl;
        this.f.l(bl);
    }

    public final void setSmoothScroll(boolean bl) {
        this.j = bl;
    }
}

