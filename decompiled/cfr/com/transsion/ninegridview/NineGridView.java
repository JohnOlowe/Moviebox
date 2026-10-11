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
import com.blankj.utilcode.util.a0;
import com.transsion.ninegridview.ImageInfo;
import com.transsion.ninegridview.NineGridView$a;
import com.transsion.ninegridview.NineGridViewAdapter;
import com.transsion.ninegridview.NineGridViewWrapper;
import com.transsion.ninegridview.R$styleable;
import java.util.ArrayList;
import java.util.List;
import pn.b;

public class NineGridView
extends ViewGroup {
    public static final int MODE_FILL = 0;
    public static final int MODE_GRID = 1;
    private static b m;
    private int a = 250;
    private float b = 1.0f;
    private int c = 9;
    private int d = 3;
    private int e = 0;
    private int f;
    private int g;
    private int h;
    private int i;
    private List j;
    private List k;
    private NineGridViewAdapter l;

    public NineGridView(Context context) {
        this(context, null);
    }

    public NineGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NineGridView(Context arrayList, AttributeSet attributeSet, int n8) {
        super((Context)((Object)arrayList), attributeSet, n8);
        float f9;
        int n9;
        Object object = ((Context)((Object)arrayList)).getResources().getDisplayMetrics();
        float f10 = this.d;
        int n10 = 1;
        this.d = n9 = (int)TypedValue.applyDimension(n10, f10, (DisplayMetrics)object);
        f10 = this.a;
        this.a = n8 = (int)TypedValue.applyDimension(n10, f10, (DisplayMetrics)object);
        object = R$styleable.NineGridView;
        arrayList = ((Context)((Object)arrayList)).obtainStyledAttributes(attributeSet, (int[])object);
        int n11 = R$styleable.NineGridView_ngv_gridSpacing;
        float f11 = this.d;
        this.d = n11 = (int)((TypedArray)((Object)arrayList)).getDimension(n11, f11);
        n11 = R$styleable.NineGridView_ngv_singleImageSize;
        n8 = this.a;
        this.a = n11 = ((TypedArray)((Object)arrayList)).getDimensionPixelSize(n11, n8);
        n11 = R$styleable.NineGridView_ngv_singleImageRatio;
        f11 = this.b;
        this.b = f9 = ((TypedArray)((Object)arrayList)).getFloat(n11, f11);
        n11 = R$styleable.NineGridView_ngv_maxSize;
        n8 = this.c;
        this.c = n11 = ((TypedArray)((Object)arrayList)).getInt(n11, n8);
        n11 = R$styleable.NineGridView_ngv_mode;
        n8 = this.e;
        this.e = n11 = ((TypedArray)((Object)arrayList)).getInt(n11, n8);
        ((TypedArray)((Object)arrayList)).recycle();
        this.j = arrayList = new ArrayList();
    }

    static /* bridge */ /* synthetic */ NineGridViewAdapter a(NineGridView nineGridView) {
        return nineGridView.l;
    }

    private ImageView b(int n8) {
        Object object;
        Object object2 = this.j;
        int n9 = object2.size();
        if (n8 < n9) {
            object2 = this.j;
            object = (ImageView)object2.get(n8);
        } else {
            object2 = this.l;
            Object object3 = this.getContext();
            object2 = ((NineGridViewAdapter)object2).generateImageView((Context)object3);
            object3 = new NineGridView$a(this, n8);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
            this.j.add(object2);
            object = object2;
        }
        return object;
    }

    public static b getImageLoader() {
        return m;
    }

    public static void setImageLoader(b b9) {
        m = b9;
    }

    public int getMaxSize() {
        return this.c;
    }

    protected void onLayout(boolean n8, int n9, int n10, int n11, int n12) {
        List list2 = this.k;
        if (list2 == null) {
            return;
        }
        n8 = list2.size();
        for (n9 = 0; n9 < n8; ++n9) {
            Object object = this.getChildAt(n9);
            View view = object;
            view = (ImageView)object;
            n10 = this.f;
            n11 = n9 / n10;
            n10 = n9 % n10;
            n12 = this.h;
            int n13 = this.d;
            n12 = (n12 + n13) * n10;
            n10 = this.getPaddingLeft();
            n12 += n10;
            n10 = this.i;
            n13 = this.d;
            n10 = (n10 + n13) * n11;
            n11 = this.getPaddingTop();
            n10 += n11;
            n11 = this.h + n12;
            n13 = this.i + n10;
            view.layout(n12, n10, n11, n13);
            b b9 = m;
            if (b9 == null) continue;
            Context context = this.getContext();
            String string2 = ((ImageInfo)this.k.get((int)n9)).bigImageUrl;
            int n14 = this.h;
            int n15 = this.i;
            object = (ImageInfo)this.k.get(n9);
            String string3 = ((ImageInfo)object).thumbnailUrl;
            b9.a(context, (ImageView)view, string2, n14, n15, string3);
        }
    }

    protected void onMeasure(int n8, int n9) {
        super.onMeasure(n8, n9);
        n8 = View.MeasureSpec.getSize(n8);
        n9 = this.getPaddingLeft();
        n9 = n8 - n9;
        int n10 = this.getPaddingRight();
        n9 -= n10;
        List list2 = this.k;
        int n11 = 0;
        float f9 = 0.0f;
        if (list2 != null && (n10 = list2.size()) > 0) {
            int n12;
            Object object = this.k;
            n8 = object.size();
            if (n8 == (n10 = 1)) {
                float f10;
                float f11;
                object = (ImageInfo)this.k.get(0);
                f9 = ((ImageInfo)object).imageViewWidth;
                n12 = 0;
                float f12 = 0.0f;
                float f13 = f9 - 0.0f;
                float f14 = f13 == 0.0f ? 0 : (f13 > 0.0f ? 1 : -1);
                if (f14 > 0 && (n12 = (f11 = (f10 = ((ImageInfo)object).imageViewHeight) - 0.0f) == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1)) > 0) {
                    n9 = f9 == f10 ? 0 : (f9 > f10 ? 1 : -1);
                    n11 = 1129840640;
                    f9 = 216.0f;
                    if (n9 > 0) {
                        n9 = a0.a(f9);
                        n11 = (int)((ImageInfo)object).imageViewWidth;
                        this.h = n9 = Math.min(n9, n11);
                        f9 = ((ImageInfo)object).imageViewHeight;
                        n11 = (int)f9;
                        n9 *= n11;
                        float f15 = ((ImageInfo)object).imageViewWidth;
                        n8 = (int)f15;
                        this.i = n9 /= n8;
                    } else {
                        n9 = a0.a(f9);
                        n11 = (int)((ImageInfo)object).imageViewHeight;
                        this.i = n9 = Math.min(n9, n11);
                        f9 = ((ImageInfo)object).imageViewWidth;
                        n11 = (int)f9;
                        n9 *= n11;
                        float f16 = ((ImageInfo)object).imageViewHeight;
                        n8 = (int)f16;
                        this.h = n9 /= n8;
                    }
                } else {
                    this.h = n8 = Math.min(this.a, n9);
                    float f17 = n8;
                    f9 = this.b;
                    this.i = n9 = (int)(f17 /= f9);
                    n11 = this.a;
                    if (n9 > n11) {
                        f12 = n11;
                        f14 = 1065353216;
                        f10 = 1.0f;
                        f12 *= f10;
                        f17 = n9;
                        float f18 = (float)n8 * (f12 /= f17);
                        this.h = n8 = (int)f18;
                        this.i = n11;
                    }
                }
            } else {
                n8 = this.d * 2;
                this.i = n9 = (n9 - n8) / 3;
                this.h = n9;
            }
            n8 = this.h;
            n9 = this.f;
            n8 *= n9;
            n11 = this.d;
            n8 += (n11 *= (n9 -= n10));
            n9 = this.getPaddingLeft();
            n8 += n9;
            n9 = this.getPaddingRight();
            n8 += n9;
            n9 = this.i;
            n11 = this.g;
            n9 *= n11;
            n12 = this.d;
            n9 += (n12 *= (n11 -= n10));
            n10 = this.getPaddingTop();
            n9 += n10;
            n10 = this.getPaddingBottom();
            n11 = n9 + n10;
        }
        this.setMeasuredDimension(n8, n11);
    }

    public void setAdapter(NineGridViewAdapter object) {
        int n8;
        this.l = object;
        List list2 = ((NineGridViewAdapter)object).getImageInfo();
        if (list2 != null && (n8 = list2.isEmpty()) == 0) {
            Object object2;
            ViewGroup.LayoutParams layoutParams;
            n8 = 0;
            Object object3 = null;
            this.setVisibility(0);
            int n9 = list2.size();
            int n10 = this.c;
            if (n10 > 0 && n9 > n10) {
                list2 = list2.subList(0, n10);
                n9 = list2.size();
            }
            n10 = n9 / 3;
            int n11 = n9 % 3;
            int n12 = 1;
            if (n11 == 0) {
                n11 = 0;
                layoutParams = null;
            } else {
                n11 = n12;
            }
            this.g = n10 += n11;
            this.f = 3;
            n10 = this.e;
            if (n10 == n12 && n9 == (n10 = 4)) {
                this.g = n10 = 2;
                this.f = n10;
            }
            if ((object2 = this.k) == null) {
                while (n8 < n9) {
                    object2 = this.b(n8);
                    if (object2 == null) {
                        return;
                    }
                    layoutParams = this.generateDefaultLayoutParams();
                    this.addView((View)object2, layoutParams);
                    ++n8;
                }
            } else {
                n8 = object2.size();
                if (n8 > n9) {
                    this.removeViews(n9, n8 -= n9);
                } else if (n8 < n9) {
                    while (n8 < n9) {
                        object2 = this.b(n8);
                        if (object2 == null) {
                            return;
                        }
                        layoutParams = this.generateDefaultLayoutParams();
                        this.addView((View)object2, layoutParams);
                        ++n8;
                    }
                }
            }
            if ((n8 = (object3 = ((NineGridViewAdapter)object).getImageInfo()).size()) > (n9 = this.c)) {
                n9 -= n12;
                object3 = this.getChildAt(n9);
                if ((n9 = object3 instanceof NineGridViewWrapper) != 0) {
                    object3 = (NineGridViewWrapper)object3;
                    object = ((NineGridViewAdapter)object).getImageInfo();
                    int n13 = object.size();
                    n9 = this.c;
                    ((NineGridViewWrapper)object3).setMoreNum(n13 -= n9);
                }
            }
            this.k = list2;
            this.requestLayout();
            return;
        }
        this.setVisibility(8);
    }

    public void setGridSpacing(int n8) {
        this.d = n8;
    }

    public void setMaxSize(int n8) {
        this.c = n8;
    }

    public void setSingleImageRatio(float f9) {
        this.b = f9;
    }

    public void setSingleImageSize(int n8) {
        this.a = n8;
    }
}

