package com.transsion.ninegridview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.blankj.utilcode.util.a0;
import java.util.ArrayList;
import java.util.List;
import pn.b;

/* compiled from: source */
public class NineGridView extends ViewGroup {
    public static final int MODE_FILL = 0;
    public static final int MODE_GRID = 1;

    /* renamed from: m  reason: collision with root package name */
    private static b f56517m;

    /* renamed from: a  reason: collision with root package name */
    private int f56518a;

    /* renamed from: b  reason: collision with root package name */
    private float f56519b;

    /* renamed from: c  reason: collision with root package name */
    private int f56520c;

    /* renamed from: d  reason: collision with root package name */
    private int f56521d;

    /* renamed from: e  reason: collision with root package name */
    private int f56522e;

    /* renamed from: f  reason: collision with root package name */
    private int f56523f;

    /* renamed from: g  reason: collision with root package name */
    private int f56524g;

    /* renamed from: h  reason: collision with root package name */
    private int f56525h;

    /* renamed from: i  reason: collision with root package name */
    private int f56526i;

    /* renamed from: j  reason: collision with root package name */
    private List f56527j;

    /* renamed from: k  reason: collision with root package name */
    private List f56528k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public NineGridViewAdapter f56529l;

    /* compiled from: source */
    class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f56530a;

        a(int i11) {
            this.f56530a = i11;
        }

        public void onClick(View view) {
            NineGridViewAdapter a11 = NineGridView.this.f56529l;
            Context context = NineGridView.this.getContext();
            NineGridView nineGridView = NineGridView.this;
            a11.onImageItemClick(context, nineGridView, this.f56530a, nineGridView.f56529l.getImageInfo());
        }
    }

    public NineGridView(Context context) {
        this(context, (AttributeSet) null);
    }

    private ImageView b(int i11) {
        if (i11 < this.f56527j.size()) {
            return (ImageView) this.f56527j.get(i11);
        }
        ImageView generateImageView = this.f56529l.generateImageView(getContext());
        generateImageView.setOnClickListener(new a(i11));
        this.f56527j.add(generateImageView);
        return generateImageView;
    }

    public static b getImageLoader() {
        return f56517m;
    }

    public static void setImageLoader(b bVar) {
        f56517m = bVar;
    }

    public int getMaxSize() {
        return this.f56520c;
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i11, int i12, int i13, int i14) {
        List list = this.f56528k;
        if (list != null) {
            int size = list.size();
            for (int i15 = 0; i15 < size; i15++) {
                ImageView imageView = (ImageView) getChildAt(i15);
                int i16 = this.f56523f;
                int paddingLeft = ((this.f56525h + this.f56521d) * (i15 % i16)) + getPaddingLeft();
                int paddingTop = ((this.f56526i + this.f56521d) * (i15 / i16)) + getPaddingTop();
                imageView.layout(paddingLeft, paddingTop, this.f56525h + paddingLeft, this.f56526i + paddingTop);
                b bVar = f56517m;
                if (bVar != null) {
                    bVar.a(getContext(), imageView, ((ImageInfo) this.f56528k.get(i15)).bigImageUrl, this.f56525h, this.f56526i, ((ImageInfo) this.f56528k.get(i15)).thumbnailUrl);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int size = View.MeasureSpec.getSize(i11);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        List list = this.f56528k;
        int i13 = 0;
        if (list != null && list.size() > 0) {
            if (this.f56528k.size() == 1) {
                ImageInfo imageInfo = (ImageInfo) this.f56528k.get(0);
                float f11 = imageInfo.imageViewWidth;
                if (f11 > 0.0f) {
                    float f12 = imageInfo.imageViewHeight;
                    if (f12 > 0.0f) {
                        if (f11 > f12) {
                            int min = Math.min(a0.a(216.0f), (int) imageInfo.imageViewWidth);
                            this.f56525h = min;
                            this.f56526i = (min * ((int) imageInfo.imageViewHeight)) / ((int) imageInfo.imageViewWidth);
                        } else {
                            int min2 = Math.min(a0.a(216.0f), (int) imageInfo.imageViewHeight);
                            this.f56526i = min2;
                            this.f56525h = (min2 * ((int) imageInfo.imageViewWidth)) / ((int) imageInfo.imageViewHeight);
                        }
                    }
                }
                int min3 = Math.min(this.f56518a, paddingLeft);
                this.f56525h = min3;
                int i14 = (int) (((float) min3) / this.f56519b);
                this.f56526i = i14;
                int i15 = this.f56518a;
                if (i14 > i15) {
                    this.f56525h = (int) (((float) min3) * ((((float) i15) * 1.0f) / ((float) i14)));
                    this.f56526i = i15;
                }
            } else {
                int i16 = (paddingLeft - (this.f56521d * 2)) / 3;
                this.f56526i = i16;
                this.f56525h = i16;
            }
            int i17 = this.f56525h;
            int i18 = this.f56523f;
            size = (i17 * i18) + (this.f56521d * (i18 - 1)) + getPaddingLeft() + getPaddingRight();
            int i19 = this.f56526i;
            int i20 = this.f56524g;
            i13 = (i19 * i20) + (this.f56521d * (i20 - 1)) + getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(size, i13);
    }

    public void setAdapter(@NonNull NineGridViewAdapter nineGridViewAdapter) {
        int i11;
        this.f56529l = nineGridViewAdapter;
        List<ImageInfo> imageInfo = nineGridViewAdapter.getImageInfo();
        if (imageInfo == null || imageInfo.isEmpty()) {
            setVisibility(8);
            return;
        }
        int i12 = 0;
        setVisibility(0);
        int size = imageInfo.size();
        int i13 = this.f56520c;
        if (i13 > 0 && size > i13) {
            imageInfo = imageInfo.subList(0, i13);
            size = imageInfo.size();
        }
        int i14 = size / 3;
        if (size % 3 == 0) {
            i11 = 0;
        } else {
            i11 = 1;
        }
        this.f56524g = i14 + i11;
        this.f56523f = 3;
        if (this.f56522e == 1 && size == 4) {
            this.f56524g = 2;
            this.f56523f = 2;
        }
        List list = this.f56528k;
        if (list == null) {
            while (i12 < size) {
                ImageView b11 = b(i12);
                if (b11 != null) {
                    addView(b11, generateDefaultLayoutParams());
                    i12++;
                } else {
                    return;
                }
            }
        } else {
            int size2 = list.size();
            if (size2 > size) {
                removeViews(size, size2 - size);
            } else if (size2 < size) {
                while (size2 < size) {
                    ImageView b12 = b(size2);
                    if (b12 != null) {
                        addView(b12, generateDefaultLayoutParams());
                        size2++;
                    } else {
                        return;
                    }
                }
            }
        }
        int size3 = nineGridViewAdapter.getImageInfo().size();
        int i15 = this.f56520c;
        if (size3 > i15) {
            View childAt = getChildAt(i15 - 1);
            if (childAt instanceof NineGridViewWrapper) {
                ((NineGridViewWrapper) childAt).setMoreNum(nineGridViewAdapter.getImageInfo().size() - this.f56520c);
            }
        }
        this.f56528k = imageInfo;
        requestLayout();
    }

    public void setGridSpacing(int i11) {
        this.f56521d = i11;
    }

    public void setMaxSize(int i11) {
        this.f56520c = i11;
    }

    public void setSingleImageRatio(float f11) {
        this.f56519b = f11;
    }

    public void setSingleImageSize(int i11) {
        this.f56518a = i11;
    }

    public NineGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NineGridView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f56518a = 250;
        this.f56519b = 1.0f;
        this.f56520c = 9;
        this.f56521d = 3;
        this.f56522e = 0;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.f56521d = (int) TypedValue.applyDimension(1, (float) this.f56521d, displayMetrics);
        this.f56518a = (int) TypedValue.applyDimension(1, (float) this.f56518a, displayMetrics);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.NineGridView);
        this.f56521d = (int) obtainStyledAttributes.getDimension(R$styleable.NineGridView_ngv_gridSpacing, (float) this.f56521d);
        this.f56518a = obtainStyledAttributes.getDimensionPixelSize(R$styleable.NineGridView_ngv_singleImageSize, this.f56518a);
        this.f56519b = obtainStyledAttributes.getFloat(R$styleable.NineGridView_ngv_singleImageRatio, this.f56519b);
        this.f56520c = obtainStyledAttributes.getInt(R$styleable.NineGridView_ngv_maxSize, this.f56520c);
        this.f56522e = obtainStyledAttributes.getInt(R$styleable.NineGridView_ngv_mode, this.f56522e);
        obtainStyledAttributes.recycle();
        this.f56527j = new ArrayList();
    }
}
