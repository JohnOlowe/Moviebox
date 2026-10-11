/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.video;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.moviedetailapi.bean.GifBean;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.ninegridview.R$id;
import com.transsion.ninegridview.R$styleable;
import com.transsion.ninegridview.c;
import com.transsion.ninegridview.video.NineGridItemView;
import com.transsion.ninegridview.video.NineGridVideoView$a;
import com.transsion.ninegridview.video.NineGridVideoViewAdapter;
import com.transsion.player.ui.ORPlayerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import pn.b;

public final class NineGridVideoView
extends ViewGroup {
    public static final NineGridVideoView$a Companion;
    private static b s;
    private List a;
    private int b;
    private int c;
    private float d;
    private int e;
    private List f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private final float o;
    private final float p;
    private NineGridVideoViewAdapter q;
    private boolean r;

    static {
        Object object = new NineGridVideoView$a(null);
        Companion = object;
        s = object = new c();
    }

    public NineGridVideoView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public NineGridVideoView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public NineGridVideoView(Context object, AttributeSet attributeSet, int n8) {
        float f9;
        int n9;
        int n10;
        ArrayList arrayList;
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        this.b = 4;
        this.c = 250;
        this.d = 1.0f;
        this.e = 9;
        this.f = arrayList = new ArrayList();
        this.o = 2.1111112f;
        this.p = 0.75f;
        n8 = 1;
        this.r = n8;
        Object object2 = ((Context)object).getResources().getDisplayMetrics();
        float f10 = this.b;
        this.b = n10 = (int)TypedValue.applyDimension(n8, f10, (DisplayMetrics)object2);
        f10 = this.c;
        this.c = n9 = (int)TypedValue.applyDimension(n8, f10, (DisplayMetrics)object2);
        object2 = R$styleable.NineGridView;
        object = ((Context)object).obtainStyledAttributes(attributeSet, (int[])object2);
        Intrinsics.g(object, "obtainStyledAttributes(...)");
        int n11 = R$styleable.NineGridView_ngv_gridSpacing;
        float f11 = this.b;
        this.b = n11 = (int)((TypedArray)object).getDimension(n11, f11);
        n11 = R$styleable.NineGridView_ngv_singleImageSize;
        n9 = this.c;
        this.c = n11 = ((TypedArray)object).getDimensionPixelSize(n11, n9);
        n11 = R$styleable.NineGridView_ngv_singleImageRatio;
        f11 = this.d;
        this.d = f9 = ((TypedArray)object).getFloat(n11, f11);
        n11 = R$styleable.NineGridView_ngv_maxSize;
        n9 = this.e;
        this.e = n11 = ((TypedArray)object).getInt(n11, n9);
        n11 = R$styleable.NineGridView_enable_click;
        n11 = ((TypedArray)object).getBoolean(n11, n8 != 0) ? 1 : 0;
        this.r = n11;
        ((TypedArray)object).recycle();
        int n12 = R$id.nine_grid;
        this.setId(n12);
    }

    public static /* synthetic */ void a(NineGridVideoView nineGridVideoView, NineGridItemView nineGridItemView, int n8, View view) {
        NineGridVideoView.i(nineGridVideoView, nineGridItemView, n8, view);
    }

    public static final /* synthetic */ b access$getMImageLoader$cp() {
        return s;
    }

    public static final /* synthetic */ void access$setMImageLoader$cp(b b9) {
        s = b9;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void b(Image serializable, int n8, int n9) {
        float f9;
        int n10;
        int n11;
        Integer n12 = ((Image)serializable).getWidth();
        if (n12 != null) {
            n11 = n12;
        } else {
            n11 = 0;
            n12 = null;
        }
        serializable = ((Image)serializable).getHeight();
        if (serializable != null) {
            n10 = (Integer)serializable;
        } else {
            n10 = 0;
            serializable = null;
            f9 = 0.0f;
        }
        if (n11 > 0 && n10 > 0) {
            float f10;
            this.i = n8 = this.f(n8, n9);
            n9 = n11 / n10;
            float f11 = n9;
            float f12 = this.o;
            float f13 = f11 - f12;
            float f14 = f13 == 0.0f ? 0 : (f13 > 0.0f ? 1 : -1);
            if (f14 > 0 || (n9 = (int)((f10 = f11 - (f12 = this.p)) == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1))) < 0) {
                f9 = (float)n8 / f12;
                n10 = (int)f9;
            } else {
                float f15 = n8;
                n9 = 1065353216;
                f15 *= 1.0f;
                f11 = n11;
                f15 /= f11;
                f9 = n10;
                n10 = (int)(f15 *= f9);
            }
            this.j = n10;
            this.l = 0;
            this.n = 0;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void c(Image serializable, int n8, int n9) {
        float f9;
        int n10;
        int n11;
        Integer n12 = ((Image)serializable).getWidth();
        if (n12 != null) {
            n11 = n12;
        } else {
            n11 = 0;
            n12 = null;
        }
        serializable = ((Image)serializable).getHeight();
        if (serializable != null) {
            n10 = (Integer)serializable;
        } else {
            n10 = 0;
            serializable = null;
            f9 = 0.0f;
        }
        if (n11 > 0 && n10 > 0) {
            float f10;
            this.k = n8 = this.f(n8, n9);
            n9 = n11 / n10;
            float f11 = n9;
            float f12 = this.o;
            float f13 = f11 - f12;
            float f14 = f13 == 0.0f ? 0 : (f13 > 0.0f ? 1 : -1);
            if (f14 > 0 || (n9 = (int)((f10 = f11 - (f12 = this.p)) == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1))) < 0) {
                f9 = (float)n8 / f12;
                n10 = (int)f9;
            } else {
                float f15 = n8;
                n9 = 1065353216;
                f15 *= 1.0f;
                f11 = n11;
                f15 /= f11;
                f9 = n10;
                n10 = (int)(f15 *= f9);
            }
            this.l = n10;
            this.n = 0;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void d(Image serializable, int n8, int n9) {
        int n10;
        Integer n11 = ((Image)serializable).getWidth();
        int n12 = 0;
        if (n11 != null) {
            n10 = n11;
        } else {
            n10 = 0;
            n11 = null;
        }
        serializable = ((Image)serializable).getHeight();
        if (serializable != null) {
            n12 = (Integer)serializable;
        }
        if (n10 > 0 && n12 > 0) {
            float f9;
            float f10;
            int n13;
            this.m = n13 = this.f(n8, n9);
            n8 = n10 / n12;
            float f11 = n8;
            float f12 = this.o;
            float f13 = f11 - f12;
            float f14 = f13 == 0.0f ? 0 : (f13 > 0.0f ? 1 : -1);
            if (f14 > 0 || (n8 = (int)((f10 = f11 - (f12 = this.p)) == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1))) < 0) {
                f9 = (float)n13 / f12;
            } else {
                f9 = n13;
                n8 = 1065353216;
                f9 *= 1.0f;
                f11 = n10;
                f9 /= f11;
                f11 = n12;
                f9 *= f11;
            }
            n13 = (int)f9;
            this.n = n13;
        }
    }

    private final void e() {
        int n8 = this.getChildCount();
        for (int i8 = 0; i8 < n8; ++i8) {
            int n9;
            View view = this.getChildAt(i8);
            if (view == null || (n9 = view instanceof NineGridItemView) == 0) continue;
            n9 = R$id.video_container;
            View view2 = (FrameLayout)view.findViewById(n9);
            if (view2 != null) {
                ((ViewGroup)view2).removeAllViews();
            }
            if ((view2 = (ShapeableImageView)view.findViewById(n9 = R$id.video_cover)) != null) {
                jg.c.k(view2);
                ((AppCompatImageView)view2).setImageResource(0);
            }
            if ((view = (AppCompatImageView)view.findViewById(n9 = R$id.label_gif)) == null) continue;
            jg.c.g(view);
        }
    }

    private final int f(int n8, int n9) {
        int n10 = this.b;
        int n11 = n9 + -1;
        return (n8 - (n10 *= n11)) / n9;
    }

    private final int g(int n8) {
        List list2 = this.a;
        int n9 = 0;
        if (list2 != null) {
            int n10 = list2.size();
            int n11 = 1;
            int n12 = 3;
            switch (n10) {
                default: {
                    break;
                }
                case 8: {
                    n10 = 5;
                    n8 = n8 < n10 ? (n8 %= n12) : (n8 + -2) % n12;
                    return n8;
                }
                case 7: {
                    n10 = 4;
                    n8 = n8 < n10 ? (n8 %= n12) : (n8 - n11) % n12;
                    return n8;
                }
                case 5: {
                    n8 = n8 < n12 ? (n8 %= 2) : (n8 - n11) % 2;
                    return n8;
                }
                case 3: 
                case 4: {
                    if ((n8 %= 2) != 0) {
                        n9 = n11;
                    }
                    return n9;
                }
                case 1: 
                case 2: 
                case 6: 
                case 9: {
                    return n8 % n12;
                }
            }
        }
        return 0;
    }

    private final NineGridItemView h(int n8) {
        Object object = this.q;
        if (object != null) {
            Object object2;
            Object object3 = this.f;
            int n9 = object3.size();
            if (n8 < n9) {
                int n10;
                object2 = (NineGridItemView)this.f.get(n8);
                object = (FrameLayout)((View)object2).findViewById(n10 = R$id.video_container);
                if (object != null) {
                    ((ViewGroup)object).removeAllViews();
                }
                if ((object = (ShapeableImageView)((View)object2).findViewById(n10 = R$id.video_cover)) != null) {
                    n9 = 0;
                    object3 = null;
                    ((AppCompatImageView)object).setImageResource(0);
                    jg.c.k((View)object);
                }
                if ((object = (AppCompatImageView)((View)object2).findViewById(n10 = R$id.label_gif)) != null) {
                    jg.c.g((View)object);
                }
            } else {
                object3 = this.getContext();
                String string2 = "getContext(...)";
                Intrinsics.g(object3, string2);
                object = ((NineGridVideoViewAdapter)object).generateItemView((Context)object3);
                n9 = this.r ? 1 : 0;
                if (n9 != 0) {
                    object3 = new qn.c(this, (NineGridItemView)object, n8);
                    ((View)object).setOnClickListener((View.OnClickListener)object3);
                    object2 = this.f;
                    object2.add(object);
                }
                object2 = object;
            }
            return object2;
        }
        return null;
    }

    private static final void i(NineGridVideoView nineGridVideoView, NineGridItemView object, int n8, View object2) {
        object2 = nineGridVideoView.q;
        if (object2 != null) {
            object = ((View)object).getContext();
            Intrinsics.g(object, "getContext(...)");
            List list2 = nineGridVideoView.q;
            list2 = list2 != null ? ((NineGridVideoViewAdapter)((Object)list2)).getImageList() : null;
            ((NineGridVideoViewAdapter)object2).onItemClick((Context)object, nineGridVideoView, n8, list2);
        }
    }

    private final int j(int n8) {
        List list2 = this.a;
        if (list2 != null) {
            int n9 = list2.size();
            int n10 = 1;
            int n11 = 2;
            int n12 = 3;
            switch (n9) {
                default: {
                    break;
                }
                case 9: {
                    if (n8 >= n12) {
                        n10 = n12 <= n8 && n8 < (n9 = 6) ? n11 : n12;
                    }
                    return n10;
                }
                case 8: {
                    if (n8 >= n12) {
                        n10 = n12 <= n8 && n8 < (n9 = 5) ? n11 : n12;
                    }
                    return n10;
                }
                case 7: {
                    if (n8 >= n12) {
                        n10 = n8 == n12 ? n11 : n12;
                    }
                    return n10;
                }
                case 6: {
                    if (n8 >= n12) {
                        n10 = n11;
                    }
                    return n10;
                }
                case 5: {
                    if (n8 >= n11) {
                        n10 = n8 == n11 ? n11 : n12;
                    }
                    return n10;
                }
                case 3: 
                case 4: {
                    if (n8 >= n11) {
                        n10 = n11;
                    }
                }
                case 1: 
                case 2: {
                    return n10;
                }
            }
        }
        return 0;
    }

    private final Image k(Image image, Image image2) {
        int n8;
        Integer n9 = image.getHeight();
        int n10 = 0;
        if (n9 != null) {
            n8 = n9;
        } else {
            n8 = 0;
            n9 = null;
        }
        Integer n11 = image2.getHeight();
        if (n11 != null) {
            n10 = n11;
        }
        if (n8 <= n10) {
            return image;
        }
        return image2;
    }

    private final Image l(Image image, Image image2, Image image3) {
        image = this.k(image, image2);
        return this.k(image, image3);
    }

    private final void m(NineGridItemView frameLayout, int n8, int n9, int n10, int n11, int n12, int n13) {
        ((View)frameLayout).layout(n8, n9, n10, n11);
        n8 = R$id.video_cover;
        View view = (ShapeableImageView)frameLayout.findViewById(n8);
        n9 = 0;
        view.layout(0, 0, n12, n13);
        n8 = R$id.video_container;
        view = (FrameLayout)frameLayout.findViewById(n8);
        view.layout(0, 0, n12, n13);
        n8 = R$id.player_view;
        frameLayout = (ORPlayerView)frameLayout.findViewById(n8);
        if (frameLayout != null) {
            ((View)frameLayout).layout(0, 0, n12, n13);
        }
    }

    public final boolean currentGifVisible(int n8) {
        Object object = this.a;
        if (object != null) {
            int n9;
            object = ((Iterable)object).iterator();
            int n10 = 0;
            View view = null;
            float f9 = 0.0f;
            while ((n9 = object.hasNext()) != 0) {
                Object object2 = object.next();
                int n11 = n10 + 1;
                if (n10 < 0) {
                    CollectionsKt.u();
                }
                if ((object2 = ((Image)object2).getGifBean()) != null && (object2 = ((GifBean)object2).getVideoUrl()) != null && (n9 = object2.length()) > 0 && n8 == n10) {
                    float f10;
                    Boolean bl;
                    int n12;
                    view = this.getChildAt(n10);
                    object2 = new Rect();
                    if (view != null) {
                        n12 = view.getGlobalVisibleRect((Rect)object2);
                        bl = n12 != 0;
                    } else {
                        n12 = 0;
                        f10 = 0.0f;
                        bl = null;
                    }
                    Boolean bl2 = Boolean.TRUE;
                    n12 = Intrinsics.c(bl, bl2);
                    if (n12 != 0) {
                        f9 = view.getHeight();
                        n12 = 1065353216;
                        f10 = 1.0f;
                        f9 *= f10;
                        n9 = ((Rect)object2).height();
                        float f11 = (float)n9 * f10 / f9;
                        float f12 = f11 - (f9 = 0.5f);
                        n10 = f12 == 0.0f ? 0 : (f12 > 0.0f ? 1 : -1);
                        if (n10 > 0) {
                            return true;
                        }
                    }
                }
                n10 = n11;
            }
        }
        return false;
    }

    public final int getGridSpacing() {
        return this.b;
    }

    public final int getMaxImageSize() {
        return this.e;
    }

    public final float getSingleImageRatio() {
        return this.d;
    }

    public final int getSingleImageSize() {
        return this.c;
    }

    public final boolean hasGifVisible() {
        Object object = this.a;
        if (object != null) {
            int n8;
            object = ((Iterable)object).iterator();
            int n9 = 0;
            View view = null;
            float f9 = 0.0f;
            while ((n8 = object.hasNext()) != 0) {
                Object object2 = object.next();
                int n10 = n9 + 1;
                if (n9 < 0) {
                    CollectionsKt.u();
                }
                if ((object2 = ((Image)object2).getGifBean()) != null && (object2 = ((GifBean)object2).getVideoUrl()) != null && (n8 = object2.length()) > 0) {
                    float f10;
                    Boolean bl;
                    int n11;
                    view = this.getChildAt(n9);
                    object2 = new Rect();
                    if (view != null) {
                        n11 = view.getGlobalVisibleRect((Rect)object2);
                        bl = n11 != 0;
                    } else {
                        n11 = 0;
                        f10 = 0.0f;
                        bl = null;
                    }
                    Boolean bl2 = Boolean.TRUE;
                    n11 = Intrinsics.c(bl, bl2);
                    if (n11 != 0) {
                        f9 = view.getHeight();
                        n11 = 1065353216;
                        f10 = 1.0f;
                        f9 *= f10;
                        n8 = ((Rect)object2).height();
                        float f11 = (float)n8 * f10 / f9;
                        float f12 = f11 - (f9 = 0.5f);
                        n9 = f12 == 0.0f ? 0 : (f12 > 0.0f ? 1 : -1);
                        if (n9 > 0) {
                            return true;
                        }
                    }
                }
                n9 = n10;
            }
        }
        return false;
    }

    public final void loadImage() {
        int n8 = this.getChildCount();
        for (int i8 = 0; i8 < n8; ++i8) {
            int n9;
            int n10;
            View view = this.getChildAt(i8);
            Intrinsics.f(view, "null cannot be cast to non-null type com.transsion.ninegridview.video.NineGridItemView");
            view = (NineGridItemView)view;
            Object object = this.a;
            if (object != null) {
                object = (Image)object.get(i8);
            } else {
                n10 = 0;
                object = null;
            }
            Object object2 = s;
            Context context = this.getContext();
            int n11 = view.getWidth();
            int n12 = view.getHeight();
            object2.b(context, (NineGridItemView)view, (Image)object, n11, n12);
            int n13 = R$id.label_gif;
            view = (AppCompatImageView)view.findViewById(n13);
            if (view == null) continue;
            if (object != null && (object = ((Image)object).getUrl()) != null && (n10 = StringsKt.G((String)object, (String)(object2 = ".gif"), false, n9 = 2, null)) == (n13 = 1)) {
                jg.c.k(view);
                continue;
            }
            jg.c.g(view);
        }
    }

    protected void onLayout(boolean n8, int n9, int n10, int n11, int n12) {
        List list2 = this.a;
        if (list2 != null && (list2 == null || (n8 = list2.size()) != 0)) {
            list2 = this.a;
            n9 = 0;
            if (list2 != null) {
                n8 = list2.size();
            } else {
                n8 = 0;
                list2 = null;
            }
            while (n9 < n8) {
                int n13;
                int n14;
                int n15;
                int n16;
                int n17;
                int n18;
                View view = this.getChildAt(n9);
                String string2 = "null cannot be cast to non-null type com.transsion.ninegridview.video.NineGridItemView";
                Intrinsics.f(view, string2);
                View view2 = view;
                view2 = (NineGridItemView)view;
                n10 = this.j(n9);
                n11 = this.g(n9);
                n12 = 1;
                if (n10 != n12) {
                    int n19;
                    n12 = 2;
                    if (n10 != n12) {
                        n12 = 3;
                        if (n10 == n12) {
                            n12 = this.m;
                            n19 = this.b;
                            n12 = (n12 + n19) * n11;
                            n11 = this.getPaddingLeft();
                            n18 = n12 + n11;
                            n11 = this.b;
                            n11 *= (n10 += -1);
                            n10 = this.j;
                            n11 += n10;
                            n10 = this.l;
                            n11 += n10;
                            n10 = this.getPaddingTop();
                            n17 = n11 + n10;
                            n16 = this.m;
                            n15 = n18 + n16;
                            n14 = this.n;
                            n13 = n17 + n14;
                            this.m((NineGridItemView)view2, n18, n17, n15, n13, n16, n14);
                        }
                    } else {
                        n12 = this.k;
                        n19 = this.b;
                        n12 = (n12 + n19) * n11;
                        n11 = this.getPaddingLeft();
                        n18 = n12 + n11;
                        n11 = this.b;
                        n11 *= (n10 += -1);
                        n10 = this.j;
                        n11 += n10;
                        n10 = this.getPaddingTop();
                        n17 = n11 + n10;
                        n16 = this.k;
                        n15 = n18 + n16;
                        n14 = this.l;
                        n13 = n17 + n14;
                        this.m((NineGridItemView)view2, n18, n17, n15, n13, n16, n14);
                    }
                } else {
                    n10 = this.i;
                    n12 = this.b;
                    n10 = (n10 + n12) * n11;
                    n11 = this.getPaddingLeft();
                    n18 = n10 + n11;
                    n17 = this.getPaddingTop();
                    n16 = this.i;
                    n15 = n18 + n16;
                    n14 = this.j;
                    n13 = n17 + n14;
                    this.m((NineGridItemView)view2, n18, n17, n15, n13, n16, n14);
                }
                ++n9;
            }
        }
    }

    protected void onMeasure(int n8, int n9) {
        super.onMeasure(n8, n9);
        int n10 = View.MeasureSpec.getSize(n8);
        int n11 = this.getPaddingLeft();
        n11 = n10 - n11;
        int n12 = this.getPaddingRight();
        n11 -= n12;
        this.measureChildren(n8, n9);
        Object object = this.a;
        n9 = 0;
        Image image = null;
        if (object != null) {
            n10 = object.size();
            n12 = 7;
            int n13 = 6;
            int n14 = 5;
            int n15 = 4;
            int n16 = 1;
            int n17 = 2;
            int n18 = 3;
            switch (n10) {
                default: {
                    break;
                }
                case 9: {
                    image = (Image)object.get(0);
                    Image image2 = (Image)object.get(n16);
                    Image image3 = (Image)object.get(n17);
                    image = this.l(image, image2, image3);
                    this.b(image, n11, n18);
                    image = (Image)object.get(n18);
                    image2 = (Image)object.get(n15);
                    Image image4 = (Image)object.get(n14);
                    image = this.l(image, image2, image4);
                    this.c(image, n11, n18);
                    image = (Image)object.get(n13);
                    image2 = (Image)object.get(n12);
                    n12 = 8;
                    object = (Image)object.get(n12);
                    object = this.l(image, image2, (Image)object);
                    this.d((Image)object, n11, n18);
                    break;
                }
                case 8: {
                    image = (Image)object.get(0);
                    Image image5 = (Image)object.get(n16);
                    Image image6 = (Image)object.get(n17);
                    image = this.l(image, image5, image6);
                    this.b(image, n11, n18);
                    image = (Image)object.get(n18);
                    image5 = (Image)object.get(n15);
                    image = this.k(image, image5);
                    this.c(image, n11, n17);
                    image = (Image)object.get(n14);
                    image5 = (Image)object.get(n13);
                    object = (Image)object.get(n12);
                    object = this.l(image, image5, (Image)object);
                    this.d((Image)object, n11, n18);
                    break;
                }
                case 7: {
                    image = (Image)object.get(0);
                    Image image7 = (Image)object.get(n16);
                    Image image8 = (Image)object.get(n17);
                    image = this.l(image, image7, image8);
                    this.b(image, n11, n18);
                    image = (Image)object.get(n18);
                    this.c(image, n11, n16);
                    image = (Image)object.get(n15);
                    image7 = (Image)object.get(n14);
                    object = (Image)object.get(n13);
                    object = this.l(image, image7, (Image)object);
                    this.d((Image)object, n11, n18);
                    break;
                }
                case 6: {
                    image = (Image)object.get(0);
                    Image image9 = (Image)object.get(n16);
                    Image image10 = (Image)object.get(n17);
                    image = this.l(image, image9, image10);
                    this.b(image, n11, n18);
                    image = (Image)object.get(n18);
                    image9 = (Image)object.get(n15);
                    object = (Image)object.get(n14);
                    object = this.l(image, image9, (Image)object);
                    this.c((Image)object, n11, n18);
                    break;
                }
                case 5: {
                    image = (Image)object.get(0);
                    Image image11 = (Image)object.get(n16);
                    image = this.k(image, image11);
                    this.b(image, n11, n17);
                    image = (Image)object.get(n17);
                    this.c(image, n11, n16);
                    image = (Image)object.get(n18);
                    object = (Image)object.get(n15);
                    object = this.k(image, (Image)object);
                    this.d((Image)object, n11, n17);
                    break;
                }
                case 4: {
                    image = (Image)object.get(0);
                    Image image12 = (Image)object.get(n16);
                    image = this.k(image, image12);
                    this.b(image, n11, n17);
                    image = (Image)object.get(n17);
                    object = (Image)object.get(n18);
                    object = this.k(image, (Image)object);
                    this.c((Image)object, n11, n17);
                    break;
                }
                case 3: {
                    image = (Image)object.get(0);
                    Image image13 = (Image)object.get(n16);
                    image = this.k(image, image13);
                    this.b(image, n11, n17);
                    object = (Image)object.get(n17);
                    this.c((Image)object, n11, n16);
                    break;
                }
                case 2: {
                    image = (Image)object.get(0);
                    object = (Image)object.get(n16);
                    object = this.k(image, (Image)object);
                    this.b((Image)object, n11, n17);
                    break;
                }
                case 1: {
                    object = (Image)object.get(0);
                    this.b((Image)object, n11, n16);
                }
            }
            n8 = this.getPaddingLeft();
            n11 += n8;
            n8 = this.getPaddingRight();
            n10 = n11 + n8;
            n8 = this.j;
            n9 = this.l;
            n8 += n9;
            n9 = this.n;
            n8 += n9;
            n9 = this.b;
            n11 = this.h - n16;
            n8 += (n9 *= n11);
            n9 = this.getPaddingTop();
            n8 += n9;
            n9 = this.getPaddingBottom() + n8;
        }
        this.setMeasuredDimension(n10, n9);
    }

    public final void setAdapter(NineGridVideoViewAdapter list2) {
        Object object;
        String string2 = "adapter";
        Intrinsics.h(list2, string2);
        this.q = list2;
        list2 = ((NineGridVideoViewAdapter)((Object)list2)).getImageList();
        int n8 = list2.isEmpty();
        if (n8 != 0) {
            jg.c.g(this);
            return;
        }
        jg.c.k(this);
        n8 = list2.size();
        int n9 = this.e;
        int n10 = 0;
        if (n9 < n8) {
            n8 = list2.size();
            list2 = list2.subList(0, n8);
            n8 = list2.size();
        }
        if (n8 == (n9 = 1)) {
            this.g = n9;
            this.h = n9;
        } else {
            int n11 = 6;
            int n12 = 2;
            if (n12 <= n8 && n8 < n11) {
                this.g = n12;
                n11 = n8 / 2;
                n12 = n8 % 2;
                if (n12 == 0) {
                    n9 = 0;
                    object = null;
                }
                this.h = n11 += n9;
            } else if (n11 <= n8 && n8 < (n11 = 10)) {
                this.g = 3;
                n11 = n8 / 3;
                n12 = n8 % 3;
                if (n12 == 0) {
                    n9 = 0;
                    object = null;
                }
                this.h = n11 += n9;
            }
        }
        object = this.a;
        if (object == null) {
            while (n10 < n8) {
                object = this.h(n10);
                ViewGroup.LayoutParams layoutParams = this.generateDefaultLayoutParams();
                this.addView((View)object, layoutParams);
                ++n10;
            }
        } else {
            if (object != null) {
                n10 = object.size();
            }
            if (n10 > n8) {
                this.removeViews(n8, n10 -= n8);
                this.e();
            } else if (n10 < n8) {
                this.e();
                while (n10 < n8) {
                    object = this.h(n10);
                    ViewGroup.LayoutParams layoutParams = this.generateDefaultLayoutParams();
                    this.addView((View)object, layoutParams);
                    ++n10;
                }
            } else {
                this.e();
            }
        }
        this.a = list2;
        this.requestLayout();
    }

    public final void setGridSpacing(int n8) {
        this.b = n8;
    }

    public final void setMaxImageSize(int n8) {
        this.e = n8;
    }

    public final void setSingleImageRatio(float f9) {
        this.d = f9;
    }

    public final void setSingleImageSize(int n8) {
        this.c = n8;
    }
}

