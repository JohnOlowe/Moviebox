/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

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
import com.blankj.utilcode.util.a0;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$mipmap;
import com.tn.lib.widget.R$styleable;
import com.tn.lib.widget.TnTextView;
import com.transsion.baseui.R$string;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.widget.DownloadView$a;
import jg.a;
import kotlin.jvm.internal.Intrinsics;
import py.q;

public final class DownloadView
extends FrameLayout {
    public static final int ADD_COURSE = 2;
    public static final int COURSE_ADDED = 3;
    public static final DownloadView$a Companion;
    public static final int DOWNLOAD = 0;
    public static final int PLAY = 1;
    private q a;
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
        DownloadView$a downloadView$a;
        Companion = downloadView$a = new DownloadView$a(null);
    }

    public DownloadView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public DownloadView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public DownloadView(Context context, AttributeSet attributeSet, int n8) {
        int n9;
        float f9;
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
        this.b = f9 = (float)a0.a(12.0f);
        this.c = n9 = com.transsion.baseui.R$mipmap.ic_download_red;
        this.d = n9 = R$mipmap.icon_play_white;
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
                Object object3 = R$styleable.download_view;
                object = ((Context)object2).obtainStyledAttributes((AttributeSet)object, (int[])object3);
                object2 = "obtainStyledAttributes(...)";
                Intrinsics.g(object, (String)object2);
                try {
                    float f9;
                    int n8 = R$styleable.download_view_tips_textSize;
                    float f10 = this.b;
                    this.b = f9 = ((TypedArray)object).getDimension(n8, f10);
                    n8 = R$styleable.download_view_iconSrc;
                    int n9 = this.c;
                    this.c = n8 = ((TypedArray)object).getResourceId(n8, n9);
                    n8 = R$styleable.download_view_playIconSrc;
                    n9 = this.d;
                    this.d = n8 = ((TypedArray)object).getResourceId(n8, n9);
                    n8 = R$styleable.download_view_tips_textStyle;
                    n9 = 1;
                    f10 = Float.MIN_VALUE;
                    this.f = n8 = ((TypedArray)object).getInteger(n8, n9);
                    n8 = R$styleable.download_view_tips_textColor;
                    object3 = this.getContext();
                    int n10 = R$color.white;
                    n9 = androidx.core.content.b.getColor((Context)object3, n10);
                    this.g = n8 = ((TypedArray)object).getColor(n8, n9);
                    n8 = R$styleable.download_view_tips_textColor;
                    n8 = ((TypedArray)object).hasValue(n8) ? 1 : 0;
                    if (n8 != 0) {
                        n8 = R$styleable.download_view_tips_textColor;
                        object3 = this.getContext();
                        n10 = R$color.white;
                        n9 = androidx.core.content.b.getColor((Context)object3, n10);
                        n8 = ((TypedArray)object).getColor(n8, n9);
                        this.h = object2 = Integer.valueOf(n8);
                    }
                    n8 = R$styleable.download_view_tips_textVisibility;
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
        int n8 = R$layout.download_view_type_list;
        View.inflate((Context)object2, n8, this);
        this.a = object2 = q.a(this);
        if (object2 != null && (object2 = ((q)object2).b) != null) {
            n8 = this.c;
            ((AppCompatImageView)object2).setImageResource(n8);
        }
        if ((object2 = this.h) != null && (object = this.a) != null && (object = ((q)object).b) != null) {
            Intrinsics.e(object2);
            int n9 = (Integer)object2;
            object2 = ColorStateList.valueOf(n9);
            ((ImageView)object).setImageTintList((ColorStateList)object2);
        }
        if ((object2 = this.a) != null && (object2 = ((q)object2).d) != null) {
            n8 = 0;
            object = null;
            float f9 = this.b;
            ((AppCompatTextView)object2).setTextSize(0, f9);
        }
        if ((object2 = this.a) != null && (object2 = ((q)object2).d) != null) {
            n8 = this.g;
            ((TextView)object2).setTextColor(n8);
        }
        if ((object2 = this.a) != null && (object2 = ((q)object2).d) != null) {
            n8 = this.e;
            ((View)object2).setVisibility(n8);
        }
        if ((object2 = this.a) != null && (object2 = ((q)object2).d) != null) {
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
                            object = jg.a.c((Context)object);
                        } else {
                            object = this.getContext();
                            Intrinsics.g(object, string2);
                            object = jg.a.b((Context)object);
                        }
                    } else {
                        object = this.getContext();
                        Intrinsics.g(object, string2);
                        object = jg.a.a((Context)object);
                    }
                } else {
                    object = this.getContext();
                    Intrinsics.g(object, string2);
                    object = jg.a.c((Context)object);
                }
            } else {
                object = this.getContext();
                Intrinsics.g(object, string2);
                object = jg.a.d((Context)object);
            }
            ((TextView)object2).setTypeface((Typeface)object);
        }
    }

    public static /* synthetic */ void setAttrs$default(DownloadView downloadView, Integer n8, Float f9, Integer n9, int n10, Object object) {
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
        downloadView.setAttrs(n8, f9, n9);
    }

    public static /* synthetic */ void setShowType$default(DownloadView downloadView, String string2, String string3, Boolean bl, boolean bl2, int n8, int n9, Object object) {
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
            n8 = R$string.download_movie;
        }
        downloadView.setShowType(string2, string3, bl, bl2, n8);
    }

    public final q getMViewBinding() {
        return this.a;
    }

    public final int getShowType() {
        return this.j;
    }

    public final int getType() {
        return this.j;
    }

    public final void setAddCourse() {
        int n8;
        int n9;
        this.j = n9 = 2;
        Object object = this.a;
        if (object != null && (object = ((q)object).b) != null) {
            n8 = com.transsion.baseui.R$mipmap.ic_add;
            ((AppCompatImageView)object).setImageResource(n8);
        }
        if ((object = this.a) != null && (object = ((q)object).d) != null) {
            n8 = R$string.education_add_course;
            ((TnTextView)object).setTextById(n8);
        }
    }

    public final void setAttrs(Integer n8, Float object, Integer object2) {
        Object object3;
        if (object2 != null) {
            int n9 = ((Number)object2).intValue();
            object3 = this.a;
            if (object3 != null && (object3 = ((q)object3).b) != null) {
                ((AppCompatImageView)object3).setImageResource(n9);
            }
        }
        if (object != null) {
            float f9 = ((Number)object).floatValue();
            object2 = this.a;
            if (object2 != null && (object2 = ((q)object2).d) != null) {
                object3 = null;
                ((AppCompatTextView)object2).setTextSize(0, f9);
            }
        }
        if (n8 != null && (object = this.a) != null && (object = ((q)object).d) != null) {
            int n10 = n8;
            ((TextView)object).setTextColor(n10);
        }
    }

    public final void setCourseAdded() {
        int n8;
        int n9;
        this.j = n9 = 3;
        Object object = this.a;
        if (object != null && (object = ((q)object).b) != null) {
            n8 = com.transsion.baseui.R$mipmap.ic_added;
            ((AppCompatImageView)object).setImageResource(n8);
        }
        if ((object = this.a) != null && (object = ((q)object).d) != null) {
            n8 = R$string.education_added;
            ((TnTextView)object).setTextById(n8);
        }
    }

    public final void setDownloadIconSrc(int n8) {
        this.c = n8;
        this.postInvalidate();
    }

    public final void setIcTintColor(Integer n8) {
        this.h = n8;
        this.postInvalidate();
    }

    public final void setMViewBinding(q q8) {
        this.a = q8;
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
        if (object2 != null && (object2 = ((q)object2).b) != null) {
            n8 = this.d;
            ((AppCompatImageView)object2).setImageResource(n8);
        }
        if ((object2 = this.a) != null && (object2 = ((q)object2).d) != null) {
            n8 = R$string.play;
            ((TnTextView)object2).setTextById(n8);
        }
        if ((object2 = this.a) != null && (object2 = ((q)object2).b) != null) {
            object2 = ((ImageView)object2).getDrawable();
        } else {
            n9 = 0;
            object2 = null;
        }
        if (object2 != null && (object = this.a) != null && (object = ((q)object).b) != null) {
            ((AppCompatImageView)object).setImageDrawable((Drawable)object2);
        }
    }

    public final void setShowType(String object, String object2, Boolean bl, boolean bl2, int n8) {
        boolean bl3;
        DownloadManagerApi downloadManagerApi = DownloadManagerApi.j.a();
        if (bl != null) {
            bl3 = bl;
        } else {
            bl3 = false;
            bl = null;
        }
        boolean bl4 = downloadManagerApi.w0((String)object, (String)object2, bl3, bl2);
        this.j = bl4 ? 1 : 0;
        if (!bl4) {
            object = this.a;
            if (object != null && (object = ((q)object).b) != null) {
                int n9 = this.c;
                ((AppCompatImageView)object).setImageResource(n9);
            }
            if ((object = this.a) != null && (object = ((q)object).d) != null) {
                ((TnTextView)object).setTextById(n8);
            }
        } else {
            int n10;
            object = this.a;
            if (object != null && (object = ((q)object).b) != null) {
                n10 = this.d;
                ((AppCompatImageView)object).setImageResource(n10);
            }
            if ((object = this.a) != null && (object = ((q)object).d) != null) {
                n10 = R$string.play;
                ((TnTextView)object).setTextById(n10);
            }
            if ((object = this.a) != null && (object = ((q)object).b) != null) {
                object = ((ImageView)object).getDrawable();
            } else {
                bl4 = false;
                object = null;
            }
            if (object != null && (object2 = this.a) != null && (object2 = ((q)object2).b) != null) {
                ((AppCompatImageView)object2).setImageDrawable((Drawable)object);
            }
        }
    }

    public final void setType(int n8) {
        this.j = n8;
    }
}

