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
import com.transsion.player.ui.ORPlayerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import pn.b;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0014\u0018\u0000 o2\u00020\u0001:\u0001FB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J'\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJG\u0010&\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0017H\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010+\u001a\u0004\u0018\u00010\u001e2\u0006\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b0\u0010/J\u001f\u00103\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u0006H\u0014¢\u0006\u0004\b3\u00104J7\u00109\u001a\u00020\u00172\u0006\u00106\u001a\u0002052\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H\u0014¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u000205¢\u0006\u0004\b;\u0010<J\u0015\u0010>\u001a\u0002052\u0006\u0010=\u001a\u00020\u0006¢\u0006\u0004\b>\u0010?J\u0015\u0010B\u001a\u00020\u00172\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\u0017¢\u0006\u0004\bD\u0010)R\u001e\u0010H\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010E8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\"\u0010N\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010Q\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010I\u001a\u0004\bO\u0010K\"\u0004\bP\u0010MR\"\u0010X\u001a\u00020R8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010[\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b(\u0010I\u001a\u0004\bY\u0010K\"\u0004\bZ\u0010MR\u001c\u0010]\u001a\b\u0012\u0004\u0012\u00020\u001e0\\8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010GR\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010IR\u0016\u0010^\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010IR\u0016\u0010_\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010IR\u0016\u0010`\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010IR\u0016\u0010a\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010IR\u0016\u0010b\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010IR\u0016\u0010c\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010IR\u0016\u0010e\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bd\u0010IR\u0014\u0010g\u001a\u00020R8\u0002X\u0004¢\u0006\u0006\n\u0004\bf\u0010SR\u0014\u0010i\u001a\u00020R8\u0002X\u0004¢\u0006\u0006\n\u0004\bh\u0010SR\u0018\u0010l\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010n\u001a\u0002058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u0010m¨\u0006p"}, d2 = {"Lcom/transsion/ninegridview/video/NineGridVideoView;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "Lcom/transsion/moviedetailapi/bean/Image;", "image1", "image2", "k", "(Lcom/transsion/moviedetailapi/bean/Image;Lcom/transsion/moviedetailapi/bean/Image;)Lcom/transsion/moviedetailapi/bean/Image;", "image3", "l", "(Lcom/transsion/moviedetailapi/bean/Image;Lcom/transsion/moviedetailapi/bean/Image;Lcom/transsion/moviedetailapi/bean/Image;)Lcom/transsion/moviedetailapi/bean/Image;", "image", "totalWidth", "columnCount", "", "b", "(Lcom/transsion/moviedetailapi/bean/Image;II)V", "c", "d", "f", "(II)I", "Lcom/transsion/ninegridview/video/NineGridItemView;", "itemView", "left", "top", "right", "bottom", "gridWidth", "gridHeight", "m", "(Lcom/transsion/ninegridview/video/NineGridItemView;IIIIII)V", "e", "()V", "position", "h", "(I)Lcom/transsion/ninegridview/video/NineGridItemView;", "i", "j", "(I)I", "g", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "changed", "t", "r", "onLayout", "(ZIIII)V", "hasGifVisible", "()Z", "innerPlayPos", "currentGifVisible", "(I)Z", "Lcom/transsion/ninegridview/video/NineGridVideoViewAdapter;", "adapter", "setAdapter", "(Lcom/transsion/ninegridview/video/NineGridVideoViewAdapter;)V", "loadImage", "", "a", "Ljava/util/List;", "imageList", "I", "getGridSpacing", "()I", "setGridSpacing", "(I)V", "gridSpacing", "getSingleImageSize", "setSingleImageSize", "singleImageSize", "", "F", "getSingleImageRatio", "()F", "setSingleImageRatio", "(F)V", "singleImageRatio", "getMaxImageSize", "setMaxImageSize", "maxImageSize", "", "itemViewList", "rowCount", "gridWidth1", "gridHeight1", "gridWidth2", "gridHeight2", "gridWidth3", "n", "gridHeight3", "o", "ratioMax", "p", "ratioMin", "q", "Lcom/transsion/ninegridview/video/NineGridVideoViewAdapter;", "mAdapter", "Z", "enableClick", "Companion", "NineGridView_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class NineGridVideoView extends ViewGroup {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public static b f56635s = new c();

    /* renamed from: a  reason: collision with root package name */
    private List f56636a;

    /* renamed from: b  reason: collision with root package name */
    private int f56637b;

    /* renamed from: c  reason: collision with root package name */
    private int f56638c;

    /* renamed from: d  reason: collision with root package name */
    private float f56639d;

    /* renamed from: e  reason: collision with root package name */
    private int f56640e;

    /* renamed from: f  reason: collision with root package name */
    private List f56641f;

    /* renamed from: g  reason: collision with root package name */
    private int f56642g;

    /* renamed from: h  reason: collision with root package name */
    private int f56643h;

    /* renamed from: i  reason: collision with root package name */
    private int f56644i;

    /* renamed from: j  reason: collision with root package name */
    private int f56645j;

    /* renamed from: k  reason: collision with root package name */
    private int f56646k;

    /* renamed from: l  reason: collision with root package name */
    private int f56647l;

    /* renamed from: m  reason: collision with root package name */
    private int f56648m;

    /* renamed from: n  reason: collision with root package name */
    private int f56649n;

    /* renamed from: o  reason: collision with root package name */
    private final float f56650o;

    /* renamed from: p  reason: collision with root package name */
    private final float f56651p;

    /* renamed from: q  reason: collision with root package name */
    private NineGridVideoViewAdapter f56652q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f56653r;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NineGridVideoView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f56637b = 4;
        this.f56638c = 250;
        this.f56639d = 1.0f;
        this.f56640e = 9;
        this.f56641f = new ArrayList();
        this.f56650o = 2.1111112f;
        this.f56651p = 0.75f;
        this.f56653r = true;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.f56637b = (int) TypedValue.applyDimension(1, (float) this.f56637b, displayMetrics);
        this.f56638c = (int) TypedValue.applyDimension(1, (float) this.f56638c, displayMetrics);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.NineGridView);
        Intrinsics.g(obtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f56637b = (int) obtainStyledAttributes.getDimension(R$styleable.NineGridView_ngv_gridSpacing, (float) this.f56637b);
        this.f56638c = obtainStyledAttributes.getDimensionPixelSize(R$styleable.NineGridView_ngv_singleImageSize, this.f56638c);
        this.f56639d = obtainStyledAttributes.getFloat(R$styleable.NineGridView_ngv_singleImageRatio, this.f56639d);
        this.f56640e = obtainStyledAttributes.getInt(R$styleable.NineGridView_ngv_maxSize, this.f56640e);
        this.f56653r = obtainStyledAttributes.getBoolean(R$styleable.NineGridView_enable_click, true);
        obtainStyledAttributes.recycle();
        setId(R$id.nine_grid);
    }

    private final void b(Image image, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        Integer width = image.getWidth();
        if (width != null) {
            i13 = width.intValue();
        } else {
            i13 = 0;
        }
        Integer height = image.getHeight();
        if (height != null) {
            i14 = height.intValue();
        } else {
            i14 = 0;
        }
        if (i13 > 0 && i14 > 0) {
            int f11 = f(i11, i12);
            this.f56644i = f11;
            float f12 = (float) (i13 / i14);
            float f13 = this.f56650o;
            if (f12 <= f13) {
                f13 = this.f56651p;
                if (f12 >= f13) {
                    i15 = (int) (((((float) f11) * 1.0f) / ((float) i13)) * ((float) i14));
                    this.f56645j = i15;
                    this.f56647l = 0;
                    this.f56649n = 0;
                }
            }
            i15 = (int) (((float) f11) / f13);
            this.f56645j = i15;
            this.f56647l = 0;
            this.f56649n = 0;
        }
    }

    private final void c(Image image, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        Integer width = image.getWidth();
        if (width != null) {
            i13 = width.intValue();
        } else {
            i13 = 0;
        }
        Integer height = image.getHeight();
        if (height != null) {
            i14 = height.intValue();
        } else {
            i14 = 0;
        }
        if (i13 > 0 && i14 > 0) {
            int f11 = f(i11, i12);
            this.f56646k = f11;
            float f12 = (float) (i13 / i14);
            float f13 = this.f56650o;
            if (f12 <= f13) {
                f13 = this.f56651p;
                if (f12 >= f13) {
                    i15 = (int) (((((float) f11) * 1.0f) / ((float) i13)) * ((float) i14));
                    this.f56647l = i15;
                    this.f56649n = 0;
                }
            }
            i15 = (int) (((float) f11) / f13);
            this.f56647l = i15;
            this.f56649n = 0;
        }
    }

    private final void d(Image image, int i11, int i12) {
        int i13;
        float f11;
        Integer width = image.getWidth();
        int i14 = 0;
        if (width != null) {
            i13 = width.intValue();
        } else {
            i13 = 0;
        }
        Integer height = image.getHeight();
        if (height != null) {
            i14 = height.intValue();
        }
        if (i13 > 0 && i14 > 0) {
            int f12 = f(i11, i12);
            this.f56648m = f12;
            float f13 = (float) (i13 / i14);
            float f14 = this.f56650o;
            if (f13 <= f14) {
                f14 = this.f56651p;
                if (f13 >= f14) {
                    f11 = ((((float) f12) * 1.0f) / ((float) i13)) * ((float) i14);
                    this.f56649n = (int) f11;
                }
            }
            f11 = ((float) f12) / f14;
            this.f56649n = (int) f11;
        }
    }

    private final void e() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt != null && (childAt instanceof NineGridItemView)) {
                FrameLayout frameLayout = (FrameLayout) childAt.findViewById(R$id.video_container);
                if (frameLayout != null) {
                    frameLayout.removeAllViews();
                }
                ShapeableImageView shapeableImageView = (ShapeableImageView) childAt.findViewById(R$id.video_cover);
                if (shapeableImageView != null) {
                    jg.c.k(shapeableImageView);
                    shapeableImageView.setImageResource(0);
                }
                AppCompatImageView appCompatImageView = (AppCompatImageView) childAt.findViewById(R$id.label_gif);
                if (appCompatImageView != null) {
                    jg.c.g(appCompatImageView);
                }
            }
        }
    }

    private final int f(int i11, int i12) {
        return (i11 - (this.f56637b * (i12 - 1))) / i12;
    }

    private final int g(int i11) {
        List list = this.f56636a;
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

    private final NineGridItemView h(int i11) {
        NineGridVideoViewAdapter nineGridVideoViewAdapter = this.f56652q;
        if (nineGridVideoViewAdapter == null) {
            return null;
        }
        if (i11 < this.f56641f.size()) {
            NineGridItemView nineGridItemView = (NineGridItemView) this.f56641f.get(i11);
            FrameLayout frameLayout = (FrameLayout) nineGridItemView.findViewById(R$id.video_container);
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            ShapeableImageView shapeableImageView = (ShapeableImageView) nineGridItemView.findViewById(R$id.video_cover);
            if (shapeableImageView != null) {
                shapeableImageView.setImageResource(0);
                jg.c.k(shapeableImageView);
            }
            AppCompatImageView appCompatImageView = (AppCompatImageView) nineGridItemView.findViewById(R$id.label_gif);
            if (appCompatImageView == null) {
                return nineGridItemView;
            }
            jg.c.g(appCompatImageView);
            return nineGridItemView;
        }
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        NineGridItemView generateItemView = nineGridVideoViewAdapter.generateItemView(context);
        if (this.f56653r) {
            generateItemView.setOnClickListener(new qn.c(this, generateItemView, i11));
            this.f56641f.add(generateItemView);
        }
        return generateItemView;
    }

    /* access modifiers changed from: private */
    public static final void i(NineGridVideoView nineGridVideoView, NineGridItemView nineGridItemView, int i11, View view) {
        List<Image> list;
        NineGridVideoViewAdapter nineGridVideoViewAdapter = nineGridVideoView.f56652q;
        if (nineGridVideoViewAdapter != null) {
            Context context = nineGridItemView.getContext();
            Intrinsics.g(context, "getContext(...)");
            NineGridVideoViewAdapter nineGridVideoViewAdapter2 = nineGridVideoView.f56652q;
            if (nineGridVideoViewAdapter2 != null) {
                list = nineGridVideoViewAdapter2.getImageList();
            } else {
                list = null;
            }
            nineGridVideoViewAdapter.onItemClick(context, nineGridVideoView, i11, list);
        }
    }

    private final int j(int i11) {
        List list = this.f56636a;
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

    private final Image k(Image image, Image image2) {
        int i11;
        Integer height = image.getHeight();
        int i12 = 0;
        if (height != null) {
            i11 = height.intValue();
        } else {
            i11 = 0;
        }
        Integer height2 = image2.getHeight();
        if (height2 != null) {
            i12 = height2.intValue();
        }
        if (i11 <= i12) {
            return image;
        }
        return image2;
    }

    private final Image l(Image image, Image image2, Image image3) {
        return k(k(image, image2), image3);
    }

    private final void m(NineGridItemView nineGridItemView, int i11, int i12, int i13, int i14, int i15, int i16) {
        nineGridItemView.layout(i11, i12, i13, i14);
        ((ShapeableImageView) nineGridItemView.findViewById(R$id.video_cover)).layout(0, 0, i15, i16);
        ((FrameLayout) nineGridItemView.findViewById(R$id.video_container)).layout(0, 0, i15, i16);
        ORPlayerView oRPlayerView = (ORPlayerView) nineGridItemView.findViewById(R$id.player_view);
        if (oRPlayerView != null) {
            oRPlayerView.layout(0, 0, i15, i16);
        }
    }

    public final boolean currentGifVisible(int i11) {
        String videoUrl;
        Boolean bool;
        List list = this.f56636a;
        if (list != null) {
            int i12 = 0;
            for (Object next : list) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.u();
                }
                GifBean gifBean = ((Image) next).getGifBean();
                if (gifBean != null && (videoUrl = gifBean.getVideoUrl()) != null && videoUrl.length() > 0 && i11 == i12) {
                    View childAt = getChildAt(i12);
                    Rect rect = new Rect();
                    if (childAt != null) {
                        bool = Boolean.valueOf(childAt.getGlobalVisibleRect(rect));
                    } else {
                        bool = null;
                    }
                    if (Intrinsics.c(bool, Boolean.TRUE)) {
                        if ((((float) rect.height()) * 1.0f) / (((float) childAt.getHeight()) * 1.0f) > 0.5f) {
                            return true;
                        }
                    } else {
                        continue;
                    }
                }
                i12 = i13;
            }
        }
        return false;
    }

    public final int getGridSpacing() {
        return this.f56637b;
    }

    public final int getMaxImageSize() {
        return this.f56640e;
    }

    public final float getSingleImageRatio() {
        return this.f56639d;
    }

    public final int getSingleImageSize() {
        return this.f56638c;
    }

    public final boolean hasGifVisible() {
        String videoUrl;
        Boolean bool;
        List list = this.f56636a;
        if (list != null) {
            int i11 = 0;
            for (Object next : list) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.u();
                }
                GifBean gifBean = ((Image) next).getGifBean();
                if (!(gifBean == null || (videoUrl = gifBean.getVideoUrl()) == null || videoUrl.length() <= 0)) {
                    View childAt = getChildAt(i11);
                    Rect rect = new Rect();
                    if (childAt != null) {
                        bool = Boolean.valueOf(childAt.getGlobalVisibleRect(rect));
                    } else {
                        bool = null;
                    }
                    if (Intrinsics.c(bool, Boolean.TRUE)) {
                        if ((((float) rect.height()) * 1.0f) / (((float) childAt.getHeight()) * 1.0f) > 0.5f) {
                            return true;
                        }
                    } else {
                        continue;
                    }
                }
                i11 = i12;
            }
        }
        return false;
    }

    public final void loadImage() {
        Image image;
        String url;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            Intrinsics.f(childAt, "null cannot be cast to non-null type com.transsion.ninegridview.video.NineGridItemView");
            NineGridItemView nineGridItemView = (NineGridItemView) childAt;
            List list = this.f56636a;
            if (list != null) {
                image = (Image) list.get(i11);
            } else {
                image = null;
            }
            f56635s.b(getContext(), nineGridItemView, image, nineGridItemView.getWidth(), nineGridItemView.getHeight());
            AppCompatImageView appCompatImageView = (AppCompatImageView) nineGridItemView.findViewById(R$id.label_gif);
            if (appCompatImageView != null) {
                if (image == null || (url = image.getUrl()) == null || !StringsKt.G(url, ".gif", false, 2, (Object) null)) {
                    jg.c.g(appCompatImageView);
                } else {
                    jg.c.k(appCompatImageView);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i11, int i12, int i13, int i14) {
        int i15;
        List list = this.f56636a;
        if (list == null) {
            return;
        }
        if (list == null || list.size() != 0) {
            List list2 = this.f56636a;
            if (list2 != null) {
                i15 = list2.size();
            } else {
                i15 = 0;
            }
            for (int i16 = 0; i16 < i15; i16++) {
                View childAt = getChildAt(i16);
                Intrinsics.f(childAt, "null cannot be cast to non-null type com.transsion.ninegridview.video.NineGridItemView");
                NineGridItemView nineGridItemView = (NineGridItemView) childAt;
                int j11 = j(i16);
                int g11 = g(i16);
                if (j11 == 1) {
                    int paddingLeft = ((this.f56644i + this.f56637b) * g11) + getPaddingLeft();
                    int paddingTop = getPaddingTop();
                    int i17 = this.f56644i;
                    int i18 = this.f56645j;
                    m(nineGridItemView, paddingLeft, paddingTop, paddingLeft + i17, paddingTop + i18, i17, i18);
                } else if (j11 == 2) {
                    int paddingLeft2 = ((this.f56646k + this.f56637b) * g11) + getPaddingLeft();
                    int paddingTop2 = (this.f56637b * (j11 - 1)) + this.f56645j + getPaddingTop();
                    int i19 = this.f56646k;
                    int i20 = this.f56647l;
                    m(nineGridItemView, paddingLeft2, paddingTop2, paddingLeft2 + i19, paddingTop2 + i20, i19, i20);
                } else if (j11 == 3) {
                    int paddingLeft3 = ((this.f56648m + this.f56637b) * g11) + getPaddingLeft();
                    int paddingTop3 = (this.f56637b * (j11 - 1)) + this.f56645j + this.f56647l + getPaddingTop();
                    int i21 = this.f56648m;
                    int i22 = this.f56649n;
                    m(nineGridItemView, paddingLeft3, paddingTop3, paddingLeft3 + i21, paddingTop3 + i22, i21, i22);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int size = View.MeasureSpec.getSize(i11);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        measureChildren(i11, i12);
        List list = this.f56636a;
        int i13 = 0;
        if (list != null) {
            switch (list.size()) {
                case 1:
                    b((Image) list.get(0), paddingLeft, 1);
                    break;
                case 2:
                    b(k((Image) list.get(0), (Image) list.get(1)), paddingLeft, 2);
                    break;
                case 3:
                    b(k((Image) list.get(0), (Image) list.get(1)), paddingLeft, 2);
                    c((Image) list.get(2), paddingLeft, 1);
                    break;
                case 4:
                    b(k((Image) list.get(0), (Image) list.get(1)), paddingLeft, 2);
                    c(k((Image) list.get(2), (Image) list.get(3)), paddingLeft, 2);
                    break;
                case 5:
                    b(k((Image) list.get(0), (Image) list.get(1)), paddingLeft, 2);
                    c((Image) list.get(2), paddingLeft, 1);
                    d(k((Image) list.get(3), (Image) list.get(4)), paddingLeft, 2);
                    break;
                case 6:
                    b(l((Image) list.get(0), (Image) list.get(1), (Image) list.get(2)), paddingLeft, 3);
                    c(l((Image) list.get(3), (Image) list.get(4), (Image) list.get(5)), paddingLeft, 3);
                    break;
                case 7:
                    b(l((Image) list.get(0), (Image) list.get(1), (Image) list.get(2)), paddingLeft, 3);
                    c((Image) list.get(3), paddingLeft, 1);
                    d(l((Image) list.get(4), (Image) list.get(5), (Image) list.get(6)), paddingLeft, 3);
                    break;
                case 8:
                    b(l((Image) list.get(0), (Image) list.get(1), (Image) list.get(2)), paddingLeft, 3);
                    c(k((Image) list.get(3), (Image) list.get(4)), paddingLeft, 2);
                    d(l((Image) list.get(5), (Image) list.get(6), (Image) list.get(7)), paddingLeft, 3);
                    break;
                case 9:
                    b(l((Image) list.get(0), (Image) list.get(1), (Image) list.get(2)), paddingLeft, 3);
                    c(l((Image) list.get(3), (Image) list.get(4), (Image) list.get(5)), paddingLeft, 3);
                    d(l((Image) list.get(6), (Image) list.get(7), (Image) list.get(8)), paddingLeft, 3);
                    break;
            }
            size = paddingLeft + getPaddingLeft() + getPaddingRight();
            i13 = getPaddingBottom() + this.f56645j + this.f56647l + this.f56649n + (this.f56637b * (this.f56643h - 1)) + getPaddingTop();
        }
        setMeasuredDimension(size, i13);
    }

    public final void setAdapter(NineGridVideoViewAdapter nineGridVideoViewAdapter) {
        Intrinsics.h(nineGridVideoViewAdapter, "adapter");
        this.f56652q = nineGridVideoViewAdapter;
        List<Image> imageList = nineGridVideoViewAdapter.getImageList();
        if (imageList.isEmpty()) {
            jg.c.g(this);
            return;
        }
        jg.c.k(this);
        int size = imageList.size();
        int i11 = 0;
        if (this.f56640e < size) {
            imageList = imageList.subList(0, imageList.size());
            size = imageList.size();
        }
        int i12 = 1;
        if (size == 1) {
            this.f56642g = 1;
            this.f56643h = 1;
        } else if (2 <= size && size < 6) {
            this.f56642g = 2;
            int i13 = size / 2;
            if (size % 2 == 0) {
                i12 = 0;
            }
            this.f56643h = i13 + i12;
        } else if (6 <= size && size < 10) {
            this.f56642g = 3;
            int i14 = size / 3;
            if (size % 3 == 0) {
                i12 = 0;
            }
            this.f56643h = i14 + i12;
        }
        List list = this.f56636a;
        if (list == null) {
            while (i11 < size) {
                addView(h(i11), generateDefaultLayoutParams());
                i11++;
            }
        } else {
            if (list != null) {
                i11 = list.size();
            }
            if (i11 > size) {
                removeViews(size, i11 - size);
                e();
            } else if (i11 < size) {
                e();
                while (i11 < size) {
                    addView(h(i11), generateDefaultLayoutParams());
                    i11++;
                }
            } else {
                e();
            }
        }
        this.f56636a = imageList;
        requestLayout();
    }

    public final void setGridSpacing(int i11) {
        this.f56637b = i11;
    }

    public final void setMaxImageSize(int i11) {
        this.f56640e = i11;
    }

    public final void setSingleImageRatio(float f11) {
        this.f56639d = f11;
    }

    public final void setSingleImageSize(int i11) {
        this.f56638c = i11;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public NineGridVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public NineGridVideoView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }
}
