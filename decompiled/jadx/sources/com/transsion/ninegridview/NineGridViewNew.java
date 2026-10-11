package com.transsion.ninegridview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import pn.b;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u001f\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\u0018\u0000 e2\u00020\u0001:\u0001CB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J'\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0013H\u0002¢\u0006\u0004\b \u0010!J'\u0010#\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u0013H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H\u0014¢\u0006\u0004\b'\u0010(J7\u0010.\u001a\u00020\u00152\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0014¢\u0006\u0004\b.\u0010/J\u0015\u00102\u001a\u00020\u00152\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u0015\u00105\u001a\u00020\u00152\u0006\u00104\u001a\u00020\u0006¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\u00020\u00152\u0006\u00107\u001a\u00020\u0006¢\u0006\u0004\b8\u00106J\u0015\u0010;\u001a\u00020\u00152\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<J\u0015\u0010>\u001a\u00020\u00152\u0006\u0010=\u001a\u00020\u0006¢\u0006\u0004\b>\u00106J\r\u0010?\u001a\u00020\u0006¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u0015H\u0014¢\u0006\u0004\bA\u0010BR\u001a\u0010F\u001a\u00020\u00068\u0006XD¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010@R\u001a\u0010H\u001a\u00020\u00068\u0006XD¢\u0006\f\n\u0004\b\u0016\u0010D\u001a\u0004\bG\u0010@R\u0016\u0010I\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010DR\u0016\u0010K\u001a\u0002098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010JR\u0016\u00107\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010DR\u0016\u0010L\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010DR\u0016\u0010M\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010DR\u0016\u0010\u0010\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010DR\u0016\u0010O\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010DR\u0016\u0010P\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010DR\u0016\u0010Q\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010DR\u0016\u0010R\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010DR\u0016\u0010T\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bS\u0010DR\u0016\u0010V\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010DR\u0016\u0010X\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010DR\u001e\u0010\\\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010Y8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u001e\u0010_\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010]8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010[R\u0018\u0010a\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010`R\u0014\u0010c\u001a\u0002098\u0002X\u0004¢\u0006\u0006\n\u0004\bb\u0010JR\u0014\u0010d\u001a\u0002098\u0002X\u0004¢\u0006\u0006\n\u0004\b,\u0010J¨\u0006f"}, d2 = {"Lcom/transsion/ninegridview/NineGridViewNew;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "i", "(I)I", "f", "totalWidth", "columnCount", "e", "(II)I", "Lcom/transsion/ninegridview/ImageInfo;", "imageInfo", "", "b", "(Lcom/transsion/ninegridview/ImageInfo;II)V", "c", "d", "position", "Landroid/widget/ImageView;", "g", "(I)Landroid/widget/ImageView;", "imageInfo1", "imageInfo2", "j", "(Lcom/transsion/ninegridview/ImageInfo;Lcom/transsion/ninegridview/ImageInfo;)Lcom/transsion/ninegridview/ImageInfo;", "imageInfo3", "k", "(Lcom/transsion/ninegridview/ImageInfo;Lcom/transsion/ninegridview/ImageInfo;Lcom/transsion/ninegridview/ImageInfo;)Lcom/transsion/ninegridview/ImageInfo;", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "changed", "l", "t", "r", "onLayout", "(ZIIII)V", "Lcom/transsion/ninegridview/NineGridViewAdapter;", "adapter", "setAdapter", "(Lcom/transsion/ninegridview/NineGridViewAdapter;)V", "spacing", "setGridSpacing", "(I)V", "maxImageSize", "setSingleImageSize", "", "ratio", "setSingleImageRatio", "(F)V", "maxSize", "setMaxSize", "getMaxSize", "()I", "onDetachedFromWindow", "()V", "a", "I", "getMODE_FILL", "MODE_FILL", "getMODE_GRID", "MODE_GRID", "singleImageSize", "F", "singleImageRatio", "gridSpacing", "mode", "h", "rowCount", "gridWidth1", "gridHeight1", "gridWidth2", "m", "gridHeight2", "n", "gridWidth3", "o", "gridHeight3", "", "p", "Ljava/util/List;", "imageViews", "", "q", "mImageInfo", "Lcom/transsion/ninegridview/NineGridViewAdapter;", "mAdapter", "s", "ratioMax", "ratioMin", "Companion", "NineGridView_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class NineGridViewNew extends ViewGroup {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public static b f56532u = new c();

    /* renamed from: a  reason: collision with root package name */
    private final int f56533a;

    /* renamed from: b  reason: collision with root package name */
    private final int f56534b;

    /* renamed from: c  reason: collision with root package name */
    private int f56535c;

    /* renamed from: d  reason: collision with root package name */
    private float f56536d;

    /* renamed from: e  reason: collision with root package name */
    private int f56537e;

    /* renamed from: f  reason: collision with root package name */
    private int f56538f;

    /* renamed from: g  reason: collision with root package name */
    private int f56539g;

    /* renamed from: h  reason: collision with root package name */
    private int f56540h;

    /* renamed from: i  reason: collision with root package name */
    private int f56541i;

    /* renamed from: j  reason: collision with root package name */
    private int f56542j;

    /* renamed from: k  reason: collision with root package name */
    private int f56543k;

    /* renamed from: l  reason: collision with root package name */
    private int f56544l;

    /* renamed from: m  reason: collision with root package name */
    private int f56545m;

    /* renamed from: n  reason: collision with root package name */
    private int f56546n;

    /* renamed from: o  reason: collision with root package name */
    private int f56547o;

    /* renamed from: p  reason: collision with root package name */
    private List f56548p;

    /* renamed from: q  reason: collision with root package name */
    private List f56549q;

    /* renamed from: r  reason: collision with root package name */
    private NineGridViewAdapter f56550r;

    /* renamed from: s  reason: collision with root package name */
    private final float f56551s;

    /* renamed from: t  reason: collision with root package name */
    private final float f56552t;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NineGridViewNew(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f56534b = 1;
        this.f56535c = 250;
        this.f56536d = 1.0f;
        this.f56537e = 9;
        this.f56538f = 2;
        this.f56539g = this.f56533a;
        this.f56551s = 2.1111112f;
        this.f56552t = 0.75f;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.f56538f = (int) TypedValue.applyDimension(1, (float) this.f56538f, displayMetrics);
        this.f56535c = (int) TypedValue.applyDimension(1, (float) this.f56535c, displayMetrics);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.NineGridView);
        Intrinsics.g(obtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f56538f = (int) obtainStyledAttributes.getDimension(R$styleable.NineGridView_ngv_gridSpacing, (float) this.f56538f);
        this.f56535c = obtainStyledAttributes.getDimensionPixelSize(R$styleable.NineGridView_ngv_singleImageSize, this.f56535c);
        this.f56536d = obtainStyledAttributes.getFloat(R$styleable.NineGridView_ngv_singleImageRatio, this.f56536d);
        this.f56537e = obtainStyledAttributes.getInt(R$styleable.NineGridView_ngv_maxSize, this.f56537e);
        this.f56539g = obtainStyledAttributes.getInt(R$styleable.NineGridView_ngv_mode, this.f56539g);
        obtainStyledAttributes.recycle();
        this.f56548p = new ArrayList();
    }

    private final void b(ImageInfo imageInfo, int i11, int i12) {
        int i13;
        if (imageInfo.imageViewWidth > 0.0f && imageInfo.imageViewHeight > 0.0f) {
            int e11 = e(i11, i12);
            this.f56542j = e11;
            float f11 = imageInfo.imageViewWidth;
            float f12 = imageInfo.imageViewHeight;
            float f13 = this.f56551s;
            if (f11 / f12 <= f13) {
                f13 = this.f56552t;
                if (f11 / f12 >= f13) {
                    i13 = (int) (((((float) e11) * 1.0f) / f11) * f12);
                    this.f56543k = i13;
                    this.f56545m = 0;
                    this.f56547o = 0;
                }
            }
            i13 = (int) (((float) e11) / f13);
            this.f56543k = i13;
            this.f56545m = 0;
            this.f56547o = 0;
        }
    }

    private final void c(ImageInfo imageInfo, int i11, int i12) {
        int i13;
        if (imageInfo.imageViewWidth > 0.0f && imageInfo.imageViewHeight > 0.0f) {
            int e11 = e(i11, i12);
            this.f56544l = e11;
            float f11 = imageInfo.imageViewWidth;
            float f12 = imageInfo.imageViewHeight;
            float f13 = this.f56551s;
            if (f11 / f12 <= f13) {
                f13 = this.f56552t;
                if (f11 / f12 >= f13) {
                    i13 = (int) (((((float) e11) * 1.0f) / f11) * f12);
                    this.f56545m = i13;
                    this.f56547o = 0;
                }
            }
            i13 = (int) (((float) e11) / f13);
            this.f56545m = i13;
            this.f56547o = 0;
        }
    }

    private final void d(ImageInfo imageInfo, int i11, int i12) {
        int i13;
        if (imageInfo.imageViewWidth > 0.0f && imageInfo.imageViewHeight > 0.0f) {
            int e11 = e(i11, i12);
            this.f56546n = e11;
            float f11 = imageInfo.imageViewWidth;
            float f12 = imageInfo.imageViewHeight;
            float f13 = this.f56551s;
            if (f11 / f12 <= f13) {
                f13 = this.f56552t;
                if (f11 / f12 >= f13) {
                    i13 = (int) (((((float) e11) * 1.0f) / f11) * f12);
                    this.f56547o = i13;
                }
            }
            i13 = (int) (((float) e11) / f13);
            this.f56547o = i13;
        }
    }

    private final int e(int i11, int i12) {
        return (i11 - (this.f56538f * (i12 - 1))) / i12;
    }

    private final int f(int i11) {
        List list = this.f56549q;
        if (list != null) {
            switch (list.size()) {
                case 1:
                case 2:
                case 6:
                case 9:
                    return i11 % 3;
                case 3:
                case 4:
                    if (i11 % 2 == 0) {
                        return 0;
                    }
                    return 1;
                case 5:
                    if (i11 < 3) {
                        return i11 % 2;
                    }
                    return (i11 - 1) % 2;
                case 7:
                    if (i11 < 4) {
                        return i11 % 3;
                    }
                    return (i11 - 1) % 3;
                case 8:
                    if (i11 < 5) {
                        return i11 % 3;
                    }
                    return (i11 - 2) % 3;
            }
        }
        return 0;
    }

    private final ImageView g(int i11) {
        List list = this.f56548p;
        Intrinsics.e(list);
        if (i11 < list.size()) {
            List list2 = this.f56548p;
            Intrinsics.e(list2);
            return (ImageView) list2.get(i11);
        }
        NineGridViewAdapter nineGridViewAdapter = this.f56550r;
        Intrinsics.e(nineGridViewAdapter);
        ImageView generateImageView = nineGridViewAdapter.generateImageView(getContext());
        Intrinsics.g(generateImageView, "generateImageView(...)");
        generateImageView.setOnClickListener(new b(this, i11));
        List list3 = this.f56548p;
        if (list3 != null) {
            list3.add(generateImageView);
        }
        return generateImageView;
    }

    /* access modifiers changed from: private */
    public static final void h(NineGridViewNew nineGridViewNew, int i11, View view) {
        NineGridViewAdapter nineGridViewAdapter = nineGridViewNew.f56550r;
        Intrinsics.e(nineGridViewAdapter);
        Context context = nineGridViewNew.getContext();
        NineGridViewAdapter nineGridViewAdapter2 = nineGridViewNew.f56550r;
        Intrinsics.e(nineGridViewAdapter2);
        nineGridViewAdapter.onImageItemClick(context, nineGridViewNew, i11, nineGridViewAdapter2.getImageInfo());
    }

    private final int i(int i11) {
        List list = this.f56549q;
        if (list == null) {
            return 0;
        }
        switch (list.size()) {
            case 1:
            case 2:
                return 1;
            case 3:
            case 4:
                if (i11 < 2) {
                    return 1;
                }
                return 2;
            case 5:
                if (i11 < 2) {
                    return 1;
                }
                if (i11 == 2) {
                    return 2;
                }
                return 3;
            case 6:
                if (i11 < 3) {
                    return 1;
                }
                return 2;
            case 7:
                if (i11 < 3) {
                    return 1;
                }
                if (i11 == 3) {
                    return 2;
                }
                return 3;
            case 8:
                if (i11 < 3) {
                    return 1;
                }
                if (3 > i11 || i11 >= 5) {
                    return 3;
                }
                return 2;
            case 9:
                if (i11 < 3) {
                    return 1;
                }
                if (3 > i11 || i11 >= 6) {
                    return 3;
                }
                return 2;
            default:
                return 0;
        }
    }

    private final ImageInfo j(ImageInfo imageInfo, ImageInfo imageInfo2) {
        if (imageInfo.imageViewHeight <= imageInfo2.imageViewHeight) {
            return imageInfo;
        }
        return imageInfo2;
    }

    private final ImageInfo k(ImageInfo imageInfo, ImageInfo imageInfo2, ImageInfo imageInfo3) {
        return j(j(imageInfo, imageInfo2), imageInfo3);
    }

    public final int getMODE_FILL() {
        return this.f56533a;
    }

    public final int getMODE_GRID() {
        return this.f56534b;
    }

    public final int getMaxSize() {
        return this.f56537e;
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        List list = this.f56549q;
        if (list != null) {
            Intrinsics.e(list);
            ((ImageInfo) list.get(0)).alreadyShow = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i11, int i12, int i13, int i14) {
        int i15;
        ImageInfo imageInfo;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        List list = this.f56549q;
        if (list != null) {
            if (list != null) {
                i15 = list.size();
            } else {
                i15 = 0;
            }
            List list2 = this.f56549q;
            Intrinsics.e(list2);
            if (((ImageInfo) list2.get(0)).alreadyShow != 1) {
                List list3 = this.f56549q;
                Intrinsics.e(list3);
                ((ImageInfo) list3.get(0)).alreadyShow = 1;
                for (int i16 = 0; i16 < i15; i16++) {
                    View childAt = getChildAt(i16);
                    Intrinsics.f(childAt, "null cannot be cast to non-null type android.widget.ImageView");
                    ImageView imageView = (ImageView) childAt;
                    int i17 = i(i16);
                    int f11 = f(i16);
                    List list4 = this.f56549q;
                    if (list4 != null) {
                        imageInfo = (ImageInfo) list4.get(i16);
                    } else {
                        imageInfo = null;
                    }
                    if (i17 == 1) {
                        int paddingLeft = ((this.f56542j + this.f56538f) * f11) + getPaddingLeft();
                        int paddingTop = getPaddingTop();
                        imageView.layout(paddingLeft, paddingTop, this.f56542j + paddingLeft, this.f56543k + paddingTop);
                        b bVar = f56532u;
                        if (bVar != null) {
                            Context context = getContext();
                            if (imageInfo != null) {
                                str = imageInfo.bigImageUrl;
                            } else {
                                str = null;
                            }
                            int i18 = this.f56542j;
                            int i19 = this.f56543k;
                            if (imageInfo != null) {
                                str2 = imageInfo.thumbnailUrl;
                            } else {
                                str2 = null;
                            }
                            bVar.a(context, imageView, str, i18, i19, str2);
                        }
                    } else if (i17 != 2) {
                        int paddingLeft2 = ((this.f56546n + this.f56538f) * f11) + getPaddingLeft();
                        int paddingTop2 = (this.f56538f * (i17 - 1)) + this.f56543k + this.f56545m + getPaddingTop();
                        imageView.layout(paddingLeft2, paddingTop2, this.f56546n + paddingLeft2, this.f56547o + paddingTop2);
                        b bVar2 = f56532u;
                        if (bVar2 != null) {
                            Context context2 = getContext();
                            if (imageInfo != null) {
                                str5 = imageInfo.bigImageUrl;
                            } else {
                                str5 = null;
                            }
                            int i20 = this.f56546n;
                            int i21 = this.f56547o;
                            if (imageInfo != null) {
                                str6 = imageInfo.thumbnailUrl;
                            } else {
                                str6 = null;
                            }
                            bVar2.a(context2, imageView, str5, i20, i21, str6);
                        }
                    } else {
                        int paddingLeft3 = ((this.f56544l + this.f56538f) * f11) + getPaddingLeft();
                        int paddingTop3 = (this.f56538f * (i17 - 1)) + this.f56543k + getPaddingTop();
                        imageView.layout(paddingLeft3, paddingTop3, this.f56544l + paddingLeft3, this.f56545m + paddingTop3);
                        b bVar3 = f56532u;
                        if (bVar3 != null) {
                            Context context3 = getContext();
                            if (imageInfo != null) {
                                str3 = imageInfo.bigImageUrl;
                            } else {
                                str3 = null;
                            }
                            int i22 = this.f56544l;
                            int i23 = this.f56545m;
                            if (imageInfo != null) {
                                str4 = imageInfo.thumbnailUrl;
                            } else {
                                str4 = null;
                            }
                            bVar3.a(context3, imageView, str3, i22, i23, str4);
                        }
                    }
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int size = View.MeasureSpec.getSize(i11);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        List list = this.f56549q;
        int i13 = 0;
        if (list != null && !list.isEmpty()) {
            switch (list.size()) {
                case 1:
                    b((ImageInfo) list.get(0), paddingLeft, 1);
                    break;
                case 2:
                    b(j((ImageInfo) list.get(0), (ImageInfo) list.get(1)), paddingLeft, 2);
                    break;
                case 3:
                    b(j((ImageInfo) list.get(0), (ImageInfo) list.get(1)), paddingLeft, 2);
                    c((ImageInfo) list.get(2), paddingLeft, 1);
                    break;
                case 4:
                    b(j((ImageInfo) list.get(0), (ImageInfo) list.get(1)), paddingLeft, 2);
                    c(j((ImageInfo) list.get(2), (ImageInfo) list.get(3)), paddingLeft, 2);
                    break;
                case 5:
                    b(j((ImageInfo) list.get(0), (ImageInfo) list.get(1)), paddingLeft, 2);
                    c((ImageInfo) list.get(2), paddingLeft, 1);
                    d(j((ImageInfo) list.get(3), (ImageInfo) list.get(4)), paddingLeft, 2);
                    break;
                case 6:
                    b(k((ImageInfo) list.get(0), (ImageInfo) list.get(1), (ImageInfo) list.get(2)), paddingLeft, 3);
                    c(k((ImageInfo) list.get(3), (ImageInfo) list.get(4), (ImageInfo) list.get(5)), paddingLeft, 3);
                    break;
                case 7:
                    b(k((ImageInfo) list.get(0), (ImageInfo) list.get(1), (ImageInfo) list.get(2)), paddingLeft, 3);
                    c((ImageInfo) list.get(3), paddingLeft, 1);
                    d(k((ImageInfo) list.get(4), (ImageInfo) list.get(5), (ImageInfo) list.get(6)), paddingLeft, 3);
                    break;
                case 8:
                    b(k((ImageInfo) list.get(0), (ImageInfo) list.get(1), (ImageInfo) list.get(2)), paddingLeft, 3);
                    c(j((ImageInfo) list.get(3), (ImageInfo) list.get(4)), paddingLeft, 2);
                    d(k((ImageInfo) list.get(5), (ImageInfo) list.get(6), (ImageInfo) list.get(7)), paddingLeft, 3);
                    break;
                case 9:
                    b(k((ImageInfo) list.get(0), (ImageInfo) list.get(1), (ImageInfo) list.get(2)), paddingLeft, 3);
                    c(k((ImageInfo) list.get(3), (ImageInfo) list.get(4), (ImageInfo) list.get(5)), paddingLeft, 3);
                    d(k((ImageInfo) list.get(6), (ImageInfo) list.get(7), (ImageInfo) list.get(8)), paddingLeft, 3);
                    break;
            }
            size = getPaddingRight() + paddingLeft + getPaddingLeft();
            i13 = this.f56543k + this.f56545m + this.f56547o + (this.f56538f * (this.f56541i - 1)) + getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(size, i13);
    }

    public final void setAdapter(NineGridViewAdapter nineGridViewAdapter) {
        int i11;
        int i12;
        Intrinsics.h(nineGridViewAdapter, "adapter");
        this.f56550r = nineGridViewAdapter;
        List<ImageInfo> imageInfo = nineGridViewAdapter.getImageInfo();
        if (imageInfo == null || imageInfo.isEmpty()) {
            setVisibility(8);
            return;
        }
        int i13 = 0;
        setVisibility(0);
        int size = imageInfo.size();
        int i14 = this.f56537e;
        if (1 <= i14 && i14 < size) {
            imageInfo = imageInfo.subList(0, i14);
            size = imageInfo.size();
        }
        if (size == 1) {
            this.f56540h = 1;
            this.f56541i = 1;
        } else if (2 <= size && size < 6) {
            this.f56540h = 2;
            int i15 = size / 2;
            if (size % 2 == 0) {
                i12 = 0;
            } else {
                i12 = 1;
            }
            this.f56541i = i15 + i12;
        } else if (6 <= size && size < 10) {
            this.f56540h = 3;
            int i16 = size / 3;
            if (size % 3 == 0) {
                i11 = 0;
            } else {
                i11 = 1;
            }
            this.f56541i = i16 + i11;
        }
        List list = this.f56549q;
        if (list == null) {
            while (i13 < size) {
                addView(g(i13), generateDefaultLayoutParams());
                i13++;
            }
        } else {
            if (list != null) {
                i13 = list.size();
            }
            if (i13 > size) {
                removeViews(size, i13 - size);
            } else if (i13 < size) {
                while (i13 < size) {
                    addView(g(i13), generateDefaultLayoutParams());
                    i13++;
                }
            }
        }
        int size2 = nineGridViewAdapter.getImageInfo().size();
        int i17 = this.f56537e;
        if (size2 > i17) {
            View childAt = getChildAt(i17 - 1);
            if (childAt instanceof NineGridViewWrapper) {
                ((NineGridViewWrapper) childAt).setMoreNum(nineGridViewAdapter.getImageInfo().size() - this.f56537e);
            }
        }
        this.f56549q = imageInfo;
        requestLayout();
    }

    public final void setGridSpacing(int i11) {
        this.f56538f = i11;
    }

    public final void setMaxSize(int i11) {
        this.f56537e = i11;
    }

    public final void setSingleImageRatio(float f11) {
        this.f56536d = f11;
    }

    public final void setSingleImageSize(int i11) {
        this.f56535c = i11;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public NineGridViewNew(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public NineGridViewNew(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }
}
