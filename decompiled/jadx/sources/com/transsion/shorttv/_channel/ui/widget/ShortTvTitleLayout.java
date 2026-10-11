package com.transsion.shorttv._channel.ui.widget;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$mipmap;
import com.transsion.shorttv.R$styleable;
import com.transsion.shorttv.base.widget.TnTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sr.s;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u0018\u001a\u00020\u00002\b\b\u0001\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u000fJ\u0015\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u000fJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u000fJ\u001d\u0010\"\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\n¢\u0006\u0004\b%\u0010\u000fJ%\u0010\"\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\n2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010'J\u0015\u0010\"\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0016¢\u0006\u0004\b\"\u0010\u0019J\u0017\u0010)\u001a\u00020\u00002\b\b\u0001\u0010(\u001a\u00020\n¢\u0006\u0004\b)\u0010\u000fJ\u0015\u0010+\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\b¢\u0006\u0004\b+\u0010,J\u0015\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010-J\u001d\u0010\"\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\n2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010/J\u0015\u0010\"\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\n¢\u0006\u0004\b\"\u0010\u000fJ\u0015\u00100\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b0\u0010\u0015J\u0015\u00102\u001a\u00020\u00002\u0006\u00101\u001a\u00020 ¢\u0006\u0004\b2\u0010-J\u0015\u00103\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b3\u0010\u0015J\r\u00105\u001a\u000204¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u0004\u0018\u00010:¢\u0006\u0004\b;\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010B\u001a\u0004\u0018\u0001078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010E\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010K\u001a\u0004\u0018\u0001078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010AR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010Q\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010N¨\u0006R"}, d2 = {"Lcom/transsion/shorttv/_channel/ui/widget/ShortTvTitleLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "dp", "", "i", "(Landroid/content/Context;F)I", "resId", "setBackIcon", "(I)Lcom/transsion/shorttv/_channel/ui/widget/ShortTvTitleLayout;", "titleBackgroundColor", "setTitleBackgroundColor", "", "isVisible", "setBackVisible", "(Z)Lcom/transsion/shorttv/_channel/ui/widget/ShortTvTitleLayout;", "", "titleText", "setTitleText", "(Ljava/lang/String;)Lcom/transsion/shorttv/_channel/ui/widget/ShortTvTitleLayout;", "titleTextId", "titleTextColor", "setTitleTextColor", "titleTextSize", "setTitleTextSize", "text", "Landroid/view/View$OnClickListener;", "onClickListener", "setRightView", "(Ljava/lang/String;Landroid/view/View$OnClickListener;)Lcom/transsion/shorttv/_channel/ui/widget/ShortTvTitleLayout;", "rightViewBackground", "setRightViewBackground", "textColor", "(Ljava/lang/String;ILandroid/view/View$OnClickListener;)Lcom/transsion/shorttv/_channel/ui/widget/ShortTvTitleLayout;", "color", "setRightViewColor", "size", "setRightTextSize", "(F)Lcom/transsion/shorttv/_channel/ui/widget/ShortTvTitleLayout;", "(Landroid/view/View$OnClickListener;)Lcom/transsion/shorttv/_channel/ui/widget/ShortTvTitleLayout;", "imageRes", "(ILandroid/view/View$OnClickListener;)Lcom/transsion/shorttv/_channel/ui/widget/ShortTvTitleLayout;", "setRedViewVisible", "l", "setLeftOnclick", "setViewLineVisible", "", "goneRightViewLayout", "()V", "Landroid/widget/ImageView;", "getRightImageView", "()Landroid/widget/ImageView;", "Lcom/transsion/shorttv/base/widget/TnTextView;", "getTitleView", "()Lcom/transsion/shorttv/base/widget/TnTextView;", "a", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clTitleBar", "b", "Landroid/widget/ImageView;", "ivBack", "c", "Lcom/transsion/shorttv/base/widget/TnTextView;", "tvTitleText", "Landroid/widget/TextView;", "d", "Landroid/widget/TextView;", "tvMenu", "e", "ivMenu", "Landroid/view/View;", "f", "Landroid/view/View;", "viewRed", "g", "viewLine", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvTitleLayout extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private ConstraintLayout f64868a;

    /* renamed from: b  reason: collision with root package name */
    private ImageView f64869b;

    /* renamed from: c  reason: collision with root package name */
    private TnTextView f64870c;

    /* renamed from: d  reason: collision with root package name */
    private TextView f64871d;

    /* renamed from: e  reason: collision with root package name */
    private ImageView f64872e;

    /* renamed from: f  reason: collision with root package name */
    private View f64873f;

    /* renamed from: g  reason: collision with root package name */
    private View f64874g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTvTitleLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i11;
        int i12;
        Intrinsics.h(context, "context");
        Intrinsics.h(attributeSet, "attrs");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ShortTvTitleLayout);
        Intrinsics.g(obtainStyledAttributes, "obtainStyledAttributes(...)");
        int color = obtainStyledAttributes.getColor(R$styleable.ShortTvTitleLayout_titleBackgroundColor, b.getColor(context, R$color.short_tv_white));
        int resourceId = obtainStyledAttributes.getResourceId(R$styleable.ShortTvTitleLayout_backIconRes, R$mipmap.short_tv_libui_ic_back_black);
        boolean z10 = obtainStyledAttributes.getBoolean(R$styleable.ShortTvTitleLayout_isShowBack, true);
        int color2 = obtainStyledAttributes.getColor(R$styleable.ShortTvTitleLayout_titleTextColor, b.getColor(context, R$color.short_tv_white));
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.ShortTvTitleLayout_titleTextSize, a0.d(16.0f));
        obtainStyledAttributes.getString(R$styleable.ShortTvTitleLayout_titleText);
        obtainStyledAttributes.getIndex(R$styleable.ShortTvTitleLayout_titleText);
        int attributeCount = attributeSet.getAttributeCount();
        int i13 = 0;
        while (true) {
            if (i13 >= attributeCount) {
                i11 = 0;
                break;
            } else if (Intrinsics.c(attributeSet.getAttributeName(i13), "titleText")) {
                i11 = attributeSet.getAttributeResourceValue(i13, 0);
                break;
            } else {
                i13++;
            }
        }
        boolean z11 = obtainStyledAttributes.getBoolean(R$styleable.ShortTvTitleLayout_showLine, true);
        int resourceId2 = obtainStyledAttributes.getResourceId(R$styleable.ShortTvTitleLayout_menuRes, 17301555);
        int integer = obtainStyledAttributes.getInteger(R$styleable.ShortTvTitleLayout_ShortTvTitleGravity, 0);
        obtainStyledAttributes.recycle();
        LayoutInflater.from(context).inflate(R$layout.short_tv_libui_layout_title, this, true);
        this.f64868a = (ConstraintLayout) findViewById(R$id.cl_titleBar);
        this.f64869b = (ImageView) findViewById(R$id.iv_back);
        this.f64870c = (TnTextView) findViewById(R$id.tv_titleText);
        this.f64871d = (TextView) findViewById(R$id.tv_menu);
        this.f64872e = (ImageView) findViewById(R$id.iv_menu);
        this.f64873f = findViewById(R$id.view_red);
        View findViewById = findViewById(R$id.view_line);
        this.f64874g = findViewById;
        int i14 = 8;
        if (findViewById != null) {
            if (z11) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            findViewById.setVisibility(i12);
        }
        ImageView imageView = this.f64872e;
        if (imageView != null) {
            imageView.setImageResource(resourceId2);
        }
        ConstraintLayout constraintLayout = this.f64868a;
        if (constraintLayout != null) {
            constraintLayout.setBackgroundColor(color);
        }
        ImageView imageView2 = this.f64869b;
        if (imageView2 != null) {
            imageView2.setVisibility(z10 ? 0 : i14);
            imageView2.setImageResource(resourceId);
            imageView2.setOnClickListener(new s(context));
        }
        TnTextView tnTextView = this.f64870c;
        if (tnTextView != null) {
            tnTextView.setTextColor(color2);
            tnTextView.setTextSize(0, (float) dimensionPixelSize);
            tnTextView.setTextById(i11);
            tnTextView.setSelected(true);
            if (integer == 0) {
                ViewGroup.LayoutParams layoutParams = tnTextView.getLayoutParams();
                Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                bVar.f9232v = 0;
                bVar.setMarginStart(0);
                tnTextView.setLayoutParams(bVar);
            } else if (integer == 1) {
                ViewGroup.LayoutParams layoutParams2 = tnTextView.getLayoutParams();
                Intrinsics.f(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams2;
                bVar2.f9230u = -1;
                bVar2.setMarginStart(i(context, 48.0f));
                tnTextView.setLayoutParams(bVar2);
            }
        }
    }

    private final int i(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* access modifiers changed from: private */
    public static final void j(Context context, View view) {
        Intrinsics.f(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).onBackPressed();
    }

    public final ImageView getRightImageView() {
        return this.f64872e;
    }

    public final TnTextView getTitleView() {
        return this.f64870c;
    }

    public final void goneRightViewLayout() {
        TextView textView = this.f64871d;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ImageView imageView = this.f64872e;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public final ShortTvTitleLayout setBackIcon(int i11) {
        ImageView imageView = this.f64869b;
        if (imageView != null) {
            imageView.setImageResource(i11);
        }
        return this;
    }

    public final ShortTvTitleLayout setBackVisible(boolean z10) {
        int i11;
        ImageView imageView = this.f64869b;
        if (imageView != null) {
            if (z10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            imageView.setVisibility(i11);
        }
        return this;
    }

    public final ShortTvTitleLayout setLeftOnclick(View.OnClickListener onClickListener) {
        Intrinsics.h(onClickListener, "l");
        ImageView imageView = this.f64869b;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
        return this;
    }

    public final ShortTvTitleLayout setRedViewVisible(boolean z10) {
        int i11;
        View view = this.f64873f;
        if (view != null) {
            if (z10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            view.setVisibility(i11);
        }
        return this;
    }

    public final ShortTvTitleLayout setRightTextSize(float f11) {
        ImageView imageView = this.f64872e;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        TextView textView = this.f64871d;
        if (textView != null) {
            textView.setTextSize(f11);
        }
        return this;
    }

    public final ShortTvTitleLayout setRightView(String str, View.OnClickListener onClickListener) {
        Intrinsics.h(str, MimeTypes.BASE_TYPE_TEXT);
        Intrinsics.h(onClickListener, "onClickListener");
        ImageView imageView = this.f64872e;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        TextView textView = this.f64871d;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setText(str);
            textView.setOnClickListener(onClickListener);
        }
        return this;
    }

    public final ShortTvTitleLayout setRightViewBackground(int i11) {
        ImageView imageView = this.f64872e;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        TextView textView = this.f64871d;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setBackgroundColor(i11);
        }
        return this;
    }

    public final ShortTvTitleLayout setRightViewColor(int i11) {
        ImageView imageView = this.f64872e;
        if (imageView != null) {
            TextView textView = this.f64871d;
            if (textView != null) {
                textView.setTextColor(i11);
            }
            imageView.setVisibility(8);
        }
        return this;
    }

    public final ShortTvTitleLayout setTitleBackgroundColor(int i11) {
        ConstraintLayout constraintLayout = this.f64868a;
        if (constraintLayout != null) {
            constraintLayout.setBackgroundColor(i11);
        }
        return this;
    }

    public final ShortTvTitleLayout setTitleText(String str) {
        Intrinsics.h(str, "titleText");
        TnTextView tnTextView = this.f64870c;
        if (tnTextView != null) {
            tnTextView.setTextWithString(str);
        }
        return this;
    }

    public final ShortTvTitleLayout setTitleTextColor(int i11) {
        TnTextView tnTextView = this.f64870c;
        if (tnTextView != null) {
            tnTextView.setTextColor(i11);
        }
        return this;
    }

    public final ShortTvTitleLayout setTitleTextSize(int i11) {
        TnTextView tnTextView = this.f64870c;
        if (tnTextView != null) {
            tnTextView.setTextSize(0, (float) i11);
        }
        return this;
    }

    public final ShortTvTitleLayout setViewLineVisible(boolean z10) {
        int i11;
        View view = this.f64874g;
        if (view != null) {
            if (z10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            view.setVisibility(i11);
        }
        return this;
    }

    public final ShortTvTitleLayout setTitleText(int i11) {
        TnTextView tnTextView = this.f64870c;
        if (tnTextView != null) {
            tnTextView.setTextById(i11);
        }
        return this;
    }

    public final ShortTvTitleLayout setRightView(String str, int i11, View.OnClickListener onClickListener) {
        Intrinsics.h(str, MimeTypes.BASE_TYPE_TEXT);
        Intrinsics.h(onClickListener, "onClickListener");
        ImageView imageView = this.f64872e;
        if (imageView != null) {
            TextView textView = this.f64871d;
            if (textView != null) {
                textView.setVisibility(0);
                textView.setText(str);
                textView.setTextColor(i11);
                textView.setOnClickListener(onClickListener);
            }
            imageView.setVisibility(8);
        }
        return this;
    }

    public final ShortTvTitleLayout setRightView(String str) {
        Intrinsics.h(str, MimeTypes.BASE_TYPE_TEXT);
        ImageView imageView = this.f64872e;
        if (imageView != null) {
            TextView textView = this.f64871d;
            if (textView != null) {
                textView.setVisibility(0);
                textView.setText(str);
            }
            imageView.setVisibility(8);
        }
        return this;
    }

    public final ShortTvTitleLayout setRightView(View.OnClickListener onClickListener) {
        Intrinsics.h(onClickListener, "onClickListener");
        TextView textView = this.f64871d;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ImageView imageView = this.f64872e;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
        return this;
    }

    public final ShortTvTitleLayout setRightView(int i11, View.OnClickListener onClickListener) {
        Intrinsics.h(onClickListener, "onClickListener");
        TextView textView = this.f64871d;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ImageView imageView = this.f64872e;
        if (imageView != null) {
            imageView.setVisibility(0);
            imageView.setImageResource(i11);
            imageView.setOnClickListener(onClickListener);
        }
        return this;
    }

    public final ShortTvTitleLayout setRightView(int i11) {
        TextView textView = this.f64871d;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ImageView imageView = this.f64872e;
        if (imageView != null) {
            imageView.setVisibility(0);
            imageView.setImageResource(i11);
        }
        return this;
    }
}
