/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.transsion.ninegridview.ImageInfo;
import com.transsion.ninegridview.NineGridViewAdapter;
import com.transsion.ninegridview.NineGridViewNew$a;
import com.transsion.ninegridview.NineGridViewWrapper;
import com.transsion.ninegridview.R$styleable;
import com.transsion.ninegridview.b;
import com.transsion.ninegridview.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class NineGridViewNew
extends ViewGroup {
    public static final NineGridViewNew$a Companion;
    private static pn.b u;
    private final int a;
    private final int b;
    private int c;
    private float d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private List p;
    private List q;
    private NineGridViewAdapter r;
    private final float s;
    private final float t;

    static {
        Object object = new NineGridViewNew$a(null);
        Companion = object;
        u = object = new c();
    }

    public NineGridViewNew(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public NineGridViewNew(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public NineGridViewNew(Context arrayList, AttributeSet attributeSet, int n8) {
        float f9;
        int n9;
        int n10;
        Intrinsics.h(arrayList, "context");
        super((Context)((Object)arrayList), attributeSet, n8);
        this.b = n8 = 1;
        this.c = 250;
        this.d = 1.0f;
        this.e = 9;
        this.f = 2;
        this.g = n10 = this.a;
        this.s = 2.1111112f;
        this.t = 0.75f;
        DisplayMetrics displayMetrics = ((Context)((Object)arrayList)).getResources().getDisplayMetrics();
        float f10 = this.f;
        this.f = n9 = (int)TypedValue.applyDimension(n8, f10, displayMetrics);
        f10 = this.c;
        this.c = n8 = (int)TypedValue.applyDimension(n8, f10, displayMetrics);
        int[] nArray = R$styleable.NineGridView;
        arrayList = ((Context)((Object)arrayList)).obtainStyledAttributes(attributeSet, nArray);
        Intrinsics.g(arrayList, "obtainStyledAttributes(...)");
        int n11 = R$styleable.NineGridView_ngv_gridSpacing;
        float f11 = this.f;
        this.f = n11 = (int)((TypedArray)((Object)arrayList)).getDimension(n11, f11);
        n11 = R$styleable.NineGridView_ngv_singleImageSize;
        n8 = this.c;
        this.c = n11 = ((TypedArray)((Object)arrayList)).getDimensionPixelSize(n11, n8);
        n11 = R$styleable.NineGridView_ngv_singleImageRatio;
        f11 = this.d;
        this.d = f9 = ((TypedArray)((Object)arrayList)).getFloat(n11, f11);
        n11 = R$styleable.NineGridView_ngv_maxSize;
        n8 = this.e;
        this.e = n11 = ((TypedArray)((Object)arrayList)).getInt(n11, n8);
        n11 = R$styleable.NineGridView_ngv_mode;
        n8 = this.g;
        this.g = n11 = ((TypedArray)((Object)arrayList)).getInt(n11, n8);
        ((TypedArray)((Object)arrayList)).recycle();
        this.p = arrayList = new ArrayList();
    }

    public static /* synthetic */ void a(NineGridViewNew nineGridViewNew, int n8, View view) {
        NineGridViewNew.h(nineGridViewNew, n8, view);
    }

    public static final /* synthetic */ pn.b access$getMImageLoader$cp() {
        return u;
    }

    public static final /* synthetic */ void access$setMImageLoader$cp(pn.b b9) {
        u = b9;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void b(ImageInfo imageInfo, int n8, int n9) {
        float f9 = imageInfo.imageViewWidth;
        float f10 = 0.0f;
        float f11 = f9 - 0.0f;
        float f12 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
        if (f12 <= 0) return;
        f9 = imageInfo.imageViewHeight;
        float f13 = f9 - 0.0f;
        f12 = f13 == 0.0f ? 0 : (f13 > 0.0f ? 1 : -1);
        if (f12 > 0) {
            int n10;
            float f14;
            this.j = n8 = this.e(n8, n9);
            float f15 = imageInfo.imageViewWidth;
            float f16 = imageInfo.imageViewHeight;
            f9 = f15 / f16;
            f10 = this.s;
            float f17 = f9 - f10;
            f12 = f17 == 0.0f ? 0 : (f17 > 0.0f ? 1 : -1);
            if (f12 > 0 || (f12 = (f14 = (f9 = f15 / f16) - (f10 = this.t)) == 0.0f ? 0 : (f14 < 0.0f ? -1 : 1)) < 0) {
                f16 = (float)n8 / f10;
                n10 = (int)f16;
            } else {
                float f18 = n8;
                f12 = 1065353216;
                f9 = 1.0f;
                f18 = f18 * f9 / f15 * f16;
                n10 = (int)f18;
            }
            this.k = n10;
            n10 = 0;
            f16 = 0.0f;
            imageInfo = null;
            this.m = 0;
            this.o = 0;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void c(ImageInfo imageInfo, int n8, int n9) {
        float f9 = imageInfo.imageViewWidth;
        float f10 = 0.0f;
        float f11 = f9 - 0.0f;
        float f12 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
        if (f12 <= 0) return;
        f9 = imageInfo.imageViewHeight;
        float f13 = f9 - 0.0f;
        f12 = f13 == 0.0f ? 0 : (f13 > 0.0f ? 1 : -1);
        if (f12 > 0) {
            int n10;
            float f14;
            this.l = n8 = this.e(n8, n9);
            float f15 = imageInfo.imageViewWidth;
            float f16 = imageInfo.imageViewHeight;
            f9 = f15 / f16;
            f10 = this.s;
            float f17 = f9 - f10;
            f12 = f17 == 0.0f ? 0 : (f17 > 0.0f ? 1 : -1);
            if (f12 > 0 || (f12 = (f14 = (f9 = f15 / f16) - (f10 = this.t)) == 0.0f ? 0 : (f14 < 0.0f ? -1 : 1)) < 0) {
                f16 = (float)n8 / f10;
                n10 = (int)f16;
            } else {
                float f18 = n8;
                f12 = 1065353216;
                f9 = 1.0f;
                f18 = f18 * f9 / f15 * f16;
                n10 = (int)f18;
            }
            this.m = n10;
            n10 = 0;
            f16 = 0.0f;
            imageInfo = null;
            this.o = 0;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void d(ImageInfo imageInfo, int n8, int n9) {
        float f9 = imageInfo.imageViewWidth;
        float f10 = 0.0f;
        float f11 = f9 - 0.0f;
        float f12 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
        if (f12 <= 0) return;
        f9 = imageInfo.imageViewHeight;
        float f13 = f9 - 0.0f;
        f12 = f13 == 0.0f ? 0 : (f13 > 0.0f ? 1 : -1);
        if (f12 > 0) {
            int n10;
            float f14;
            this.n = n8 = this.e(n8, n9);
            float f15 = imageInfo.imageViewWidth;
            float f16 = imageInfo.imageViewHeight;
            f9 = f15 / f16;
            f10 = this.s;
            float f17 = f9 - f10;
            f12 = f17 == 0.0f ? 0 : (f17 > 0.0f ? 1 : -1);
            if (f12 > 0 || (f12 = (f14 = (f9 = f15 / f16) - (f10 = this.t)) == 0.0f ? 0 : (f14 < 0.0f ? -1 : 1)) < 0) {
                f16 = (float)n8 / f10;
                n10 = (int)f16;
            } else {
                float f18 = n8;
                f12 = 1065353216;
                f9 = 1.0f;
                f18 = f18 * f9 / f15 * f16;
                n10 = (int)f18;
            }
            this.o = n10;
        }
    }

    private final int e(int n8, int n9) {
        int n10 = this.f;
        int n11 = n9 + -1;
        return (n8 - (n10 *= n11)) / n9;
    }

    private final int f(int n8) {
        List list2 = this.q;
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

    private final ImageView g(int n8) {
        Object object;
        Object object2 = this.p;
        Intrinsics.e(object2);
        int n9 = object2.size();
        if (n8 < n9) {
            object2 = this.p;
            Intrinsics.e(object2);
            object = (ImageView)object2.get(n8);
        } else {
            object2 = this.r;
            Intrinsics.e(object2);
            Object object3 = this.getContext();
            object2 = ((NineGridViewAdapter)object2).generateImageView((Context)object3);
            Intrinsics.g(object2, "generateImageView(...)");
            object3 = new b(this, n8);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
            object = this.p;
            if (object != null) {
                object.add(object2);
            }
            object = object2;
        }
        return object;
    }

    private static final void h(NineGridViewNew nineGridViewNew, int n8, View object) {
        object = nineGridViewNew.r;
        Intrinsics.e(object);
        Context context = nineGridViewNew.getContext();
        Object object2 = nineGridViewNew.r;
        Intrinsics.e(object2);
        object2 = ((NineGridViewAdapter)object2).getImageInfo();
        ((NineGridViewAdapter)object).onImageItemClick(context, nineGridViewNew, n8, (List)object2);
    }

    private final int i(int n8) {
        List list2 = this.q;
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

    private final ImageInfo j(ImageInfo imageInfo, ImageInfo imageInfo2) {
        float f9 = imageInfo.imageViewHeight;
        float f10 = imageInfo2.imageViewHeight;
        float f11 = f9 - f10;
        float f12 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
        if (f12 <= 0) {
            return imageInfo;
        }
        return imageInfo2;
    }

    private final ImageInfo k(ImageInfo imageInfo, ImageInfo imageInfo2, ImageInfo imageInfo3) {
        imageInfo = this.j(imageInfo, imageInfo2);
        return this.j(imageInfo, imageInfo3);
    }

    public final int getMODE_FILL() {
        return this.a;
    }

    public final int getMODE_GRID() {
        return this.b;
    }

    public final int getMaxSize() {
        return this.e;
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        List list2 = this.q;
        if (list2 == null) {
            return;
        }
        Intrinsics.e(list2);
        ((ImageInfo)list2.get((int)0)).alreadyShow = 0;
    }

    protected void onLayout(boolean n8, int n9, int n10, int n11, int n12) {
        List list2 = this.q;
        if (list2 == null) {
            return;
        }
        n9 = 0;
        if (list2 != null) {
            n8 = list2.size();
        } else {
            n8 = 0;
            list2 = null;
        }
        Object object = this.q;
        Intrinsics.e(object);
        object = (ImageInfo)object.get(0);
        n10 = ((ImageInfo)object).alreadyShow;
        n11 = 1;
        if (n10 == n11) {
            return;
        }
        object = this.q;
        Intrinsics.e(object);
        object = (ImageInfo)object.get(0);
        ((ImageInfo)object).alreadyShow = n11;
        while (n9 < n8) {
            Object object2;
            int n13;
            String string2;
            int n14;
            int n15;
            object = this.getChildAt(n9);
            Object object3 = "null cannot be cast to non-null type android.widget.ImageView";
            Intrinsics.f(object, (String)object3);
            Object object4 = object;
            object4 = (ImageView)object;
            n10 = this.i(n9);
            n12 = this.f(n9);
            Object object5 = this.q;
            object5 = object5 != null ? (ImageInfo)object5.get(n9) : null;
            if (n10 != n11) {
                n15 = 2;
                if (n10 != n15) {
                    n15 = this.n;
                    n14 = this.f;
                    n15 = (n15 + n14) * n12;
                    n12 = this.getPaddingLeft();
                    n15 += n12;
                    n12 = this.f;
                    n12 *= (n10 += -1);
                    n10 = this.k;
                    n12 += n10;
                    n10 = this.m;
                    n12 += n10;
                    n10 = this.getPaddingTop();
                    n12 += n10;
                    n10 = this.n + n15;
                    n14 = this.o + n12;
                    ((View)object4).layout(n15, n12, n10, n14);
                    object = u;
                    if (object != null) {
                        object3 = this.getContext();
                        if (object5 != null) {
                            string2 = ((ImageInfo)object5).bigImageUrl;
                        } else {
                            n15 = 0;
                            string2 = null;
                        }
                        n14 = this.n;
                        n13 = this.o;
                        object2 = object5 != null ? (object5 = ((ImageInfo)object5).thumbnailUrl) : null;
                        object5 = object;
                        object.a((Context)object3, (ImageView)object4, string2, n14, n13, (String)object2);
                    }
                } else {
                    n15 = this.l;
                    n14 = this.f;
                    n15 = (n15 + n14) * n12;
                    n12 = this.getPaddingLeft();
                    n15 += n12;
                    n12 = this.f;
                    n12 *= (n10 += -1);
                    n10 = this.k;
                    n12 += n10;
                    n10 = this.getPaddingTop();
                    n12 += n10;
                    n10 = this.l + n15;
                    n14 = this.m + n12;
                    ((View)object4).layout(n15, n12, n10, n14);
                    object = u;
                    if (object != null) {
                        object3 = this.getContext();
                        if (object5 != null) {
                            string2 = ((ImageInfo)object5).bigImageUrl;
                        } else {
                            n15 = 0;
                            string2 = null;
                        }
                        n14 = this.l;
                        n13 = this.m;
                        object2 = object5 != null ? (object5 = ((ImageInfo)object5).thumbnailUrl) : null;
                        object5 = object;
                        object.a((Context)object3, (ImageView)object4, string2, n14, n13, (String)object2);
                    }
                }
            } else {
                n10 = this.j;
                n15 = this.f;
                n10 = (n10 + n15) * n12;
                n12 = this.getPaddingLeft();
                n10 += n12;
                n12 = this.getPaddingTop();
                n15 = this.j + n10;
                n14 = this.k + n12;
                ((View)object4).layout(n10, n12, n15, n14);
                object = u;
                if (object != null) {
                    object3 = this.getContext();
                    if (object5 != null) {
                        string2 = ((ImageInfo)object5).bigImageUrl;
                    } else {
                        n15 = 0;
                        string2 = null;
                    }
                    n14 = this.j;
                    n13 = this.k;
                    object2 = object5 != null ? (object5 = ((ImageInfo)object5).thumbnailUrl) : null;
                    object5 = object;
                    object.a((Context)object3, (ImageView)object4, string2, n14, n13, (String)object2);
                }
            }
            ++n9;
        }
    }

    protected void onMeasure(int n8, int n9) {
        super.onMeasure(n8, n9);
        n8 = View.MeasureSpec.getSize(n8);
        n9 = this.getPaddingLeft();
        n9 = n8 - n9;
        int n10 = this.getPaddingRight();
        n9 -= n10;
        Object object = this.q;
        int n11 = 0;
        ImageInfo imageInfo = null;
        if (object != null) {
            Object object2 = object;
            object2 = (Collection)object;
            int n12 = object2.isEmpty();
            if (n12 == 0) {
                n8 = object.size();
                n12 = 7;
                int n13 = 6;
                int n14 = 5;
                int n15 = 4;
                int n16 = 1;
                int n17 = 2;
                int n18 = 3;
                switch (n8) {
                    default: {
                        break;
                    }
                    case 9: {
                        ImageInfo imageInfo2 = (ImageInfo)object.get(0);
                        imageInfo = (ImageInfo)object.get(n16);
                        ImageInfo imageInfo3 = (ImageInfo)object.get(n17);
                        imageInfo2 = this.k(imageInfo2, imageInfo, imageInfo3);
                        this.b(imageInfo2, n9, n18);
                        imageInfo2 = (ImageInfo)object.get(n18);
                        imageInfo = (ImageInfo)object.get(n15);
                        ImageInfo imageInfo4 = (ImageInfo)object.get(n14);
                        imageInfo2 = this.k(imageInfo2, imageInfo, imageInfo4);
                        this.c(imageInfo2, n9, n18);
                        imageInfo2 = (ImageInfo)object.get(n13);
                        imageInfo = (ImageInfo)object.get(n12);
                        n12 = 8;
                        object = (ImageInfo)object.get(n12);
                        imageInfo2 = this.k(imageInfo2, imageInfo, (ImageInfo)object);
                        this.d(imageInfo2, n9, n18);
                        break;
                    }
                    case 8: {
                        ImageInfo imageInfo5 = (ImageInfo)object.get(0);
                        imageInfo = (ImageInfo)object.get(n16);
                        ImageInfo imageInfo6 = (ImageInfo)object.get(n17);
                        imageInfo5 = this.k(imageInfo5, imageInfo, imageInfo6);
                        this.b(imageInfo5, n9, n18);
                        imageInfo5 = (ImageInfo)object.get(n18);
                        imageInfo = (ImageInfo)object.get(n15);
                        imageInfo5 = this.j(imageInfo5, imageInfo);
                        this.c(imageInfo5, n9, n17);
                        imageInfo5 = (ImageInfo)object.get(n14);
                        imageInfo = (ImageInfo)object.get(n13);
                        object = (ImageInfo)object.get(n12);
                        imageInfo5 = this.k(imageInfo5, imageInfo, (ImageInfo)object);
                        this.d(imageInfo5, n9, n18);
                        break;
                    }
                    case 7: {
                        ImageInfo imageInfo7 = (ImageInfo)object.get(0);
                        imageInfo = (ImageInfo)object.get(n16);
                        object2 = (ImageInfo)object.get(n17);
                        imageInfo7 = this.k(imageInfo7, imageInfo, (ImageInfo)object2);
                        this.b(imageInfo7, n9, n18);
                        imageInfo7 = (ImageInfo)object.get(n18);
                        this.c(imageInfo7, n9, n16);
                        imageInfo7 = (ImageInfo)object.get(n15);
                        imageInfo = (ImageInfo)object.get(n14);
                        object = (ImageInfo)object.get(n13);
                        imageInfo7 = this.k(imageInfo7, imageInfo, (ImageInfo)object);
                        this.d(imageInfo7, n9, n18);
                        break;
                    }
                    case 6: {
                        ImageInfo imageInfo8 = (ImageInfo)object.get(0);
                        imageInfo = (ImageInfo)object.get(n16);
                        object2 = (ImageInfo)object.get(n17);
                        imageInfo8 = this.k(imageInfo8, imageInfo, (ImageInfo)object2);
                        this.b(imageInfo8, n9, n18);
                        imageInfo8 = (ImageInfo)object.get(n18);
                        imageInfo = (ImageInfo)object.get(n15);
                        object = (ImageInfo)object.get(n14);
                        imageInfo8 = this.k(imageInfo8, imageInfo, (ImageInfo)object);
                        this.c(imageInfo8, n9, n18);
                        break;
                    }
                    case 5: {
                        ImageInfo imageInfo9 = (ImageInfo)object.get(0);
                        imageInfo = (ImageInfo)object.get(n16);
                        imageInfo9 = this.j(imageInfo9, imageInfo);
                        this.b(imageInfo9, n9, n17);
                        imageInfo9 = (ImageInfo)object.get(n17);
                        this.c(imageInfo9, n9, n16);
                        imageInfo9 = (ImageInfo)object.get(n18);
                        object = (ImageInfo)object.get(n15);
                        imageInfo9 = this.j(imageInfo9, (ImageInfo)object);
                        this.d(imageInfo9, n9, n17);
                        break;
                    }
                    case 4: {
                        ImageInfo imageInfo10 = (ImageInfo)object.get(0);
                        imageInfo = (ImageInfo)object.get(n16);
                        imageInfo10 = this.j(imageInfo10, imageInfo);
                        this.b(imageInfo10, n9, n17);
                        imageInfo10 = (ImageInfo)object.get(n17);
                        object = (ImageInfo)object.get(n18);
                        imageInfo10 = this.j(imageInfo10, (ImageInfo)object);
                        this.c(imageInfo10, n9, n17);
                        break;
                    }
                    case 3: {
                        ImageInfo imageInfo11 = (ImageInfo)object.get(0);
                        imageInfo = (ImageInfo)object.get(n16);
                        imageInfo11 = this.j(imageInfo11, imageInfo);
                        this.b(imageInfo11, n9, n17);
                        imageInfo11 = (ImageInfo)object.get(n17);
                        this.c(imageInfo11, n9, n16);
                        break;
                    }
                    case 2: {
                        ImageInfo imageInfo12 = (ImageInfo)object.get(0);
                        object = (ImageInfo)object.get(n16);
                        imageInfo12 = this.j(imageInfo12, (ImageInfo)object);
                        this.b(imageInfo12, n9, n17);
                        break;
                    }
                    case 1: {
                        ImageInfo imageInfo13 = (ImageInfo)object.get(0);
                        this.b(imageInfo13, n9, n16);
                    }
                }
                n8 = this.getPaddingLeft();
                n9 += n8;
                n8 = this.getPaddingRight() + n9;
                n9 = this.k;
                n10 = this.m;
                n9 += n10;
                n10 = this.o;
                n9 += n10;
                n10 = this.f;
                n11 = this.i - n16;
                n9 += (n10 *= n11);
                n10 = this.getPaddingTop();
                n9 += n10;
                n10 = this.getPaddingBottom();
                n11 = n9 + n10;
            }
        }
        this.setMeasuredDimension(n8, n11);
    }

    public final void setAdapter(NineGridViewAdapter object) {
        int n8;
        Intrinsics.h(object, "adapter");
        this.r = object;
        List list2 = ((NineGridViewAdapter)object).getImageInfo();
        if (list2 != null && (n8 = list2.isEmpty()) == 0) {
            ViewGroup.LayoutParams layoutParams;
            n8 = 0;
            Object object2 = null;
            this.setVisibility(0);
            int n9 = list2.size();
            int n10 = this.e;
            int n11 = 1;
            if (n11 <= n10 && n10 < n9) {
                list2 = list2.subList(0, n10);
                n9 = list2.size();
            }
            if (n9 == n11) {
                this.h = n11;
                this.i = n11;
            } else {
                n10 = 6;
                int n12 = 2;
                if (n12 <= n9 && n9 < n10) {
                    this.h = n12;
                    n10 = n9 / 2;
                    n12 = n9 % 2;
                    if (n12 == 0) {
                        n12 = 0;
                        layoutParams = null;
                    } else {
                        n12 = n11;
                    }
                    this.i = n10 += n12;
                } else if (n10 <= n9 && n9 < (n10 = 10)) {
                    this.h = 3;
                    n10 = n9 / 3;
                    n12 = n9 % 3;
                    if (n12 == 0) {
                        n12 = 0;
                        layoutParams = null;
                    } else {
                        n12 = n11;
                    }
                    this.i = n10 += n12;
                }
            }
            Object object3 = this.q;
            if (object3 == null) {
                while (n8 < n9) {
                    object3 = this.g(n8);
                    layoutParams = this.generateDefaultLayoutParams();
                    this.addView((View)object3, layoutParams);
                    ++n8;
                }
            } else {
                if (object3 != null) {
                    n8 = object3.size();
                }
                if (n8 > n9) {
                    this.removeViews(n9, n8 -= n9);
                } else if (n8 < n9) {
                    while (n8 < n9) {
                        object3 = this.g(n8);
                        layoutParams = this.generateDefaultLayoutParams();
                        this.addView((View)object3, layoutParams);
                        ++n8;
                    }
                }
            }
            if ((n8 = (object2 = ((NineGridViewAdapter)object).getImageInfo()).size()) > (n9 = this.e)) {
                n9 -= n11;
                object2 = this.getChildAt(n9);
                if ((n9 = object2 instanceof NineGridViewWrapper) != 0) {
                    object2 = (NineGridViewWrapper)object2;
                    object = ((NineGridViewAdapter)object).getImageInfo();
                    int n13 = object.size();
                    n9 = this.e;
                    ((NineGridViewWrapper)object2).setMoreNum(n13 -= n9);
                }
            }
            this.q = list2;
            this.requestLayout();
            return;
        }
        this.setVisibility(8);
    }

    public final void setGridSpacing(int n8) {
        this.f = n8;
    }

    public final void setMaxSize(int n8) {
        this.e = n8;
    }

    public final void setSingleImageRatio(float f9) {
        this.d = f9;
    }

    public final void setSingleImageSize(int n8) {
        this.c = n8;
    }
}

