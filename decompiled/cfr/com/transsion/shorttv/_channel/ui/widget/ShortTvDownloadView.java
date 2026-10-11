/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.b;
import com.transsion.core.utils.e;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$mipmap;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.R$styleable;
import com.transsion.shorttv._channel.ui.widget.ShortTvDownloadView$a;
import com.transsion.shorttv.base.widget.TnTextView;
import kotlin.jvm.internal.Intrinsics;
import ms.u;
import tr.c;

public final class ShortTvDownloadView
extends FrameLayout {
    public static final int ADD_COURSE = 2;
    public static final int COURSE_ADDED = 3;
    public static final ShortTvDownloadView$a Companion;
    public static final int DOWNLOAD = 0;
    public static final int PLAY = 1;
    private u a;
    private float b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private Integer h;
    private String i;
    private int j;

    static {
        ShortTvDownloadView$a shortTvDownloadView$a;
        Companion = shortTvDownloadView$a = new ShortTvDownloadView$a(null);
    }

    public ShortTvDownloadView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public ShortTvDownloadView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public ShortTvDownloadView(Context context, AttributeSet attributeSet, int n8) {
        int n9;
        float f9;
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
        this.b = f9 = (float)com.transsion.core.utils.e.a(12.0f);
        this.c = n9 = R$mipmap.short_tv_ic_download_red;
        this.d = n9 = R$mipmap.short_tv_icon_play_white;
        this.f = 1;
        this.g = -1;
        this.i = "";
        this.a(attributeSet);
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void a(AttributeSet object) {
        Throwable throwable2;
        block6: {
            block5: {
                Object object2 = this.getContext();
                Object object3 = R$styleable.short_tv_download_view;
                object = ((Context)object2).obtainStyledAttributes((AttributeSet)object, (int[])object3);
                object2 = "obtainStyledAttributes(...)";
                Intrinsics.g(object, (String)object2);
                try {
                    float f9;
                    int n8 = R$styleable.short_tv_download_view_tips_textSize;
                    float f10 = this.b;
                    this.b = f9 = ((TypedArray)object).getDimension(n8, f10);
                    n8 = R$styleable.short_tv_download_view_iconSrc;
                    int n9 = this.c;
                    this.c = n8 = ((TypedArray)object).getResourceId(n8, n9);
                    n8 = R$styleable.short_tv_download_view_playIconSrc;
                    n9 = this.d;
                    this.d = n8 = ((TypedArray)object).getResourceId(n8, n9);
                    n8 = R$styleable.short_tv_download_view_short_tv_tips_textStyle;
                    n9 = 1;
                    f10 = Float.MIN_VALUE;
                    this.f = n8 = ((TypedArray)object).getInteger(n8, n9);
                    n8 = R$styleable.short_tv_download_view_tips_textColor;
                    object3 = this.getContext();
                    int n10 = R$color.short_tv_white;
                    n9 = androidx.core.content.b.getColor((Context)object3, n10);
                    this.g = n8 = ((TypedArray)object).getColor(n8, n9);
                    n8 = R$styleable.short_tv_download_view_tips_textColor;
                    n8 = ((TypedArray)object).hasValue(n8) ? 1 : 0;
                    if (n8 != 0) {
                        n8 = R$styleable.short_tv_download_view_tips_textColor;
                        object3 = this.getContext();
                        n10 = R$color.short_tv_white;
                        n9 = androidx.core.content.b.getColor((Context)object3, n10);
                        n8 = ((TypedArray)object).getColor(n8, n9);
                        this.h = object2 = Integer.valueOf(n8);
                    }
                    n8 = R$styleable.short_tv_download_view_tips_textVisibility;
                    n9 = 0;
                    f10 = 0.0f;
                    object3 = null;
                    this.e = n8 = ((TypedArray)object).getColor(n8, 0);
                    break block5;
                }
                catch (Throwable throwable2) {
                    break block6;
                }
                catch (Exception exception) {}
                exception.printStackTrace();
            }
            ((TypedArray)object).recycle();
            return;
        }
        ((TypedArray)object).recycle();
        throw throwable2;
    }

    private final void b() {
        Object object;
        Object object2 = this.getContext();
        int n8 = R$layout.short_tv_download_view_type_list;
        View.inflate((Context)object2, n8, this);
        this.a = object2 = u.a(this);
        if (object2 != null && (object2 = ((u)object2).b) != null) {
            n8 = this.c;
            ((AppCompatImageView)object2).setImageResource(n8);
        }
        if ((object2 = this.h) != null && (object = this.a) != null && (object = ((u)object).b) != null) {
            Intrinsics.e(object2);
            int n9 = (Integer)object2;
            object2 = ColorStateList.valueOf(n9);
            ((ImageView)object).setImageTintList((ColorStateList)object2);
        }
        if ((object2 = this.a) != null && (object2 = ((u)object2).d) != null) {
            n8 = 0;
            object = null;
            float f9 = this.b;
            ((AppCompatTextView)object2).setTextSize(0, f9);
        }
        if ((object2 = this.a) != null && (object2 = ((u)object2).d) != null) {
            n8 = this.g;
            ((TextView)object2).setTextColor(n8);
        }
        if ((object2 = this.a) != null && (object2 = ((u)object2).d) != null) {
            n8 = this.e;
            ((View)object2).setVisibility(n8);
        }
        if ((object2 = this.a) != null && (object2 = ((u)object2).d) != null) {
            n8 = this.f;
            String string2 = "getContext(...)";
            if (n8 != 0) {
                int n10 = 1;
                if (n8 != n10) {
                    n10 = 2;
                    if (n8 != n10) {
                        n10 = 3;
                        if (n8 != n10) {
                            object = this.getContext();
                            Intrinsics.g(object, string2);
                            object = tr.c.c((Context)object);
                        } else {
                            object = this.getContext();
                            Intrinsics.g(object, string2);
                            object = tr.c.b((Context)object);
                        }
                    } else {
                        object = this.getContext();
                        Intrinsics.g(object, string2);
                        object = tr.c.a((Context)object);
                    }
                } else {
                    object = this.getContext();
                    Intrinsics.g(object, string2);
                    object = tr.c.c((Context)object);
                }
            } else {
                object = this.getContext();
                Intrinsics.g(object, string2);
                object = tr.c.d((Context)object);
            }
            ((TextView)object2).setTypeface((Typeface)object);
        }
    }

    public static /* synthetic */ void setAttrs$default(ShortTvDownloadView shortTvDownloadView, Integer n8, Float f9, Integer n9, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = null;
        }
        if ((n11 = n10 & 2) != 0) {
            f9 = null;
        }
        if ((n10 &= 4) != 0) {
            n9 = null;
        }
        shortTvDownloadView.setAttrs(n8, f9, n9);
    }

    public static /* synthetic */ void setShowType$default(ShortTvDownloadView shortTvDownloadView, String string2, String string3, Boolean bl, boolean bl2, int n8, int n9, Object object) {
        int n10 = n9 & 1;
        String string4 = "";
        if (n10 != 0) {
            string2 = string4;
        }
        if ((n10 = n9 & 2) != 0) {
            string3 = string4;
        }
        if ((n10 = n9 & 4) != 0) {
            bl = Boolean.FALSE;
        }
        if ((n10 = n9 & 8) != 0) {
            bl2 = false;
        }
        if ((n9 &= 0x10) != 0) {
            n8 = R$string.short_tv_download;
        }
        shortTvDownloadView.setShowType(string2, string3, bl, bl2, n8);
    }

    public final u getMViewBinding() {
        return this.a;
    }

    public final int getShowType() {
        return this.j;
    }

    public final int getType() {
        return this.j;
    }

    public final void setAttrs(Integer n8, Float object, Integer object2) {
        Object object3;
        if (object2 != null) {
            int n9 = ((Number)object2).intValue();
            object3 = this.a;
            if (object3 != null && (object3 = ((u)object3).b) != null) {
                ((AppCompatImageView)object3).setImageResource(n9);
            }
        }
        if (object != null) {
            float f9 = ((Number)object).floatValue();
            object2 = this.a;
            if (object2 != null && (object2 = ((u)object2).d) != null) {
                object3 = null;
                ((AppCompatTextView)object2).setTextSize(0, f9);
            }
        }
        if (n8 != null && (object = this.a) != null && (object = ((u)object).d) != null) {
            int n10 = n8;
            ((TextView)object).setTextColor(n10);
        }
    }

    public final void setMViewBinding(u u8) {
        this.a = u8;
    }

    public final void setPageFrom(String string2) {
        Intrinsics.h(string2, "pageName");
        this.i = string2;
    }

    public final void setShowPlayType() {
        Object object;
        int n8;
        int n9;
        this.j = n9 = 1;
        Object object2 = this.a;
        if (object2 != null && (object2 = ((u)object2).b) != null) {
            n8 = this.d;
            ((AppCompatImageView)object2).setImageResource(n8);
        }
        if ((object2 = this.a) != null && (object2 = ((u)object2).d) != null) {
            n8 = R$string.short_tv_play;
            ((TnTextView)object2).setTextById(n8);
        }
        if ((object2 = this.a) != null && (object2 = ((u)object2).b) != null) {
            object2 = ((ImageView)object2).getDrawable();
        } else {
            n9 = 0;
            object2 = null;
        }
        if (object2 != null && (object = this.a) != null && (object = ((u)object).b) != null) {
            ((AppCompatImageView)object).setImageDrawable((Drawable)object2);
        }
    }

    public final void setShowType(String object, String string2, Boolean bl, boolean bl2, int n8) {
        this.j = 0;
        object = this.a;
        if (object != null && (object = ((u)object).b) != null) {
            int n9 = this.c;
            ((AppCompatImageView)object).setImageResource(n9);
        }
        if ((object = this.a) != null && (object = ((u)object).d) != null) {
            ((TnTextView)object).setTextById(n8);
        }
    }

    public final void setType(int n8) {
        this.j = n8;
    }
}

