/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.pslink;

import ak.x;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.Xfermode;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import com.tn.lib.widget.R$color;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.commercialization.R$string;
import com.transsion.commercialization.R$styleable;
import com.transsion.commercialization.pslink.PsLinkDownLoadButton$a;
import com.transsion.commercialization.pslink.PsLinkDownLoadButton$b;
import com.transsion.commercialization.pslink.PsLinkServiceHelper;
import com.transsion.commercialization.pslink.a;
import com.transsion.commercialization.pslink.f;
import com.transsnet.launcherlib.PalmStoreDownLoadTaskInfo;
import kotlin.jvm.internal.Intrinsics;
import qi.b;

public final class PsLinkDownLoadButton
extends ProgressBar {
    public static final int BG_STYLE_DEF_BG_08 = 1;
    public static final int BG_STYLE_GRADIENT = 2;
    public static final PsLinkDownLoadButton$a Companion;
    public static final int STATE_INSTALLED = 6;
    public static final int STATE_NETWORK_ERROR = 12;
    public static final int STATE_PROGRESS_DOWNLOADING = 2;
    public static final int STATE_PROGRESS_INSTALLED = 5;
    public static final int STATE_PROGRESS_INSTALLING = 4;
    public static final int STATE_PROGRESS_NONE = 0;
    public static final int STATE_PROGRESS_PAUSE = 3;
    public static final int STATE_PROGRESS_WAITING = 1;
    private int a;
    private float b;
    private float c;
    private float d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private Paint j;
    private Paint k;
    private Paint l;
    private Path m;
    private PorterDuffXfermode n;
    private RecommendInfo o;
    private final PsLinkDownLoadButton$b p;

    static {
        PsLinkDownLoadButton$a psLinkDownLoadButton$a;
        Companion = psLinkDownLoadButton$a = new PsLinkDownLoadButton$a(null);
    }

    public PsLinkDownLoadButton(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public PsLinkDownLoadButton(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public PsLinkDownLoadButton(Context object, AttributeSet attributeSet, int n8) {
        float f9;
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        this.a = n8 = 1;
        int n9 = R$color.bg_08;
        this.h = n9 = this.o(n9);
        this.i = -256;
        Object object2 = new Paint();
        this.j = object2;
        object2 = new Paint();
        this.k = object2;
        object2 = new Paint();
        this.l = object2;
        this.m = object2 = new Path();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.n = object2 = new PorterDuffXfermode(mode);
        this.p = object2 = new PsLinkDownLoadButton$b(this);
        object2 = R$styleable.PsLinkDownLoadButton;
        object = ((Context)object).obtainStyledAttributes(attributeSet, (int[])object2);
        Intrinsics.g(object, "obtainStyledAttributes(...)");
        int n10 = R$styleable.PsLinkDownLoadButton_border_radius;
        this.b = f9 = ((TypedArray)object).getDimension(n10, 0.0f);
        n10 = R$styleable.PsLinkDownLoadButton_border_width;
        this.c = f9 = ((TypedArray)object).getDimension(n10, 6.0f);
        n10 = R$styleable.PsLinkDownLoadButton_progress_textSize;
        this.d = f9 = ((TypedArray)object).getDimension(n10, 46.0f);
        n10 = R$styleable.PsLinkDownLoadButton_bg_style;
        this.a = n10 = ((TypedArray)object).getInt(n10, n8);
        ((TypedArray)object).recycle();
        this.j.setAntiAlias(n8 != 0);
        this.k.setAntiAlias(n8 != 0);
        object = this.l;
        f9 = this.d;
        ((Paint)object).setTextSize(f9);
        this.l.setAntiAlias(n8 != 0);
    }

    private final void a() {
        PsLinkServiceHelper psLinkServiceHelper = PsLinkServiceHelper.a;
        PsLinkDownLoadButton$b psLinkDownLoadButton$b = this.p;
        psLinkServiceHelper.g(psLinkDownLoadButton$b);
    }

    public static final /* synthetic */ void access$dealWithCallBack(PsLinkDownLoadButton psLinkDownLoadButton, String string2, String string3, PalmStoreDownLoadTaskInfo palmStoreDownLoadTaskInfo, String string4) {
        psLinkDownLoadButton.c(string2, string3, palmStoreDownLoadTaskInfo, string4);
    }

    public static final /* synthetic */ RecommendInfo access$getMItemInfo$p(PsLinkDownLoadButton psLinkDownLoadButton) {
        return psLinkDownLoadButton.o;
    }

    private final int b() {
        float f9 = 100;
        float f10 = (float)this.getProgress() * 1.0f;
        float f11 = this.getMax();
        return (int)(f9 * (f10 /= f11));
    }

    private final void c(String object, String string2, PalmStoreDownLoadTaskInfo object2, String string3) {
        Float f9;
        Integer n8;
        a a9 = com.transsion.commercialization.pslink.a.a;
        String string4 = this.getClassTag();
        if (object2 != null) {
            int n9 = ((PalmStoreDownLoadTaskInfo)object2).getStatus();
            n8 = n9;
        } else {
            boolean bl = false;
            n8 = null;
        }
        if (object2 != null) {
            float f10 = ((PalmStoreDownLoadTaskInfo)object2).getProgress();
            f9 = Float.valueOf(f10);
        } else {
            f9 = null;
            float f11 = 0.0f;
        }
        int n10 = string2.length();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string4);
        stringBuilder.append(" --> dealWithCallBack() --> \u5f00\u59cb\u5237\u65b0\u6570\u636e -- callBackName = ");
        stringBuilder.append((String)object);
        stringBuilder.append(" -- pkgName = ");
        stringBuilder.append(string3);
        stringBuilder.append(" -- status = ");
        stringBuilder.append(n8);
        stringBuilder.append(" -- progress = ");
        stringBuilder.append(f9);
        string4 = "-- param.length = ";
        stringBuilder.append(string4);
        stringBuilder.append(n10);
        string2 = stringBuilder.toString();
        a9.b(string2);
        n10 = 5;
        if (object2 == null) {
            object2 = "installApp";
            boolean bl = TextUtils.equals((CharSequence)object2, (CharSequence)object);
            if (bl) {
                object = this.o;
                if (object != null) {
                    ((RecommendInfo)object).setPalmStoreDownLoadTaskInfo(null);
                }
                this.setState(n10);
            } else {
                boolean bl2 = TextUtils.equals("removedApp", (CharSequence)object);
                n10 = 0;
                string2 = null;
                if (bl2) {
                    this.setState(0);
                } else {
                    this.setState(0);
                }
            }
        } else {
            int n11;
            int n12;
            object = this.o;
            if (object != null) {
                ((RecommendInfo)object).setPalmStoreDownLoadTaskInfo((PalmStoreDownLoadTaskInfo)object2);
            }
            if ((n12 = ((PalmStoreDownLoadTaskInfo)object2).getStatus()) != (n11 = 1)) {
                n11 = 2;
                if (n12 != n11) {
                    n11 = 3;
                    if (n12 != n11) {
                        n11 = 6;
                        if (n12 != n11) {
                            n10 = 11;
                            if (n12 != n10) {
                                n10 = 12;
                                if (n12 == n10) {
                                    this.setState(n10);
                                    object = com.transsion.commercialization.pslink.f.a;
                                    n10 = ((PalmStoreDownLoadTaskInfo)object2).getStatus();
                                    ((f)object).h(string3, n10);
                                }
                            } else {
                                n12 = 4;
                                this.setState(n12);
                            }
                        } else {
                            this.setState(n10);
                            object = com.transsion.commercialization.pslink.f.a;
                            n10 = ((PalmStoreDownLoadTaskInfo)object2).getStatus();
                            ((f)object).h(string3, n10);
                        }
                    } else {
                        this.setInnerProgress((PalmStoreDownLoadTaskInfo)object2);
                        this.setState(n11);
                        object = com.transsion.commercialization.pslink.f.a;
                        n10 = ((PalmStoreDownLoadTaskInfo)object2).getStatus();
                        ((f)object).h(string3, n10);
                    }
                } else {
                    this.setInnerProgress((PalmStoreDownLoadTaskInfo)object2);
                    this.setState(n11);
                }
            } else {
                this.setState(n11);
            }
        }
    }

    private final void d(Canvas canvas) {
        int n8 = R$color.brand_gradient_start;
        n8 = this.o(n8);
        int n9 = R$color.brand_gradient_center;
        n9 = this.o(n9);
        int n10 = R$color.brand_gradient_end;
        n10 = this.o(n10);
        Object object = new int[]{n8, n9, n10};
        this.l(canvas, (int[])object);
        object = this.getContext().getResources();
        n9 = R$string.ps_link_install;
        object = ((Resources)object).getString(n9);
        Intrinsics.g(object, "getString(...)");
        this.k(canvas, (String)object);
    }

    private final void e(Canvas canvas) {
        Object object;
        int n8 = this.a;
        int n9 = 1;
        if (n8 != n9) {
            n9 = 2;
            if (n8 == n9) {
                n8 = R$color.brand_gradient_start_60;
                n8 = this.o(n8);
                n9 = R$color.brand_gradient_center_60;
                n9 = this.o(n9);
                int n10 = R$color.brand_gradient_end_60;
                n10 = this.o(n10);
                object = new int[]{n8, n9, n10};
                this.l(canvas, (int[])object);
            }
        } else {
            n8 = this.h;
            object = new int[]{n8, n8, n8};
            this.l(canvas, (int[])object);
        }
        this.j(canvas);
        object = "";
        this.k(canvas, (String)object);
        this.g(canvas, (String)object);
    }

    private final void f(Canvas canvas) {
        Object object;
        int n8 = this.a;
        int n9 = 1;
        if (n8 != n9) {
            n9 = 2;
            if (n8 == n9) {
                n8 = R$color.brand_gradient_start;
                n8 = this.o(n8);
                n9 = R$color.brand_gradient_center;
                n9 = this.o(n9);
                int n10 = R$color.brand_gradient_end;
                n10 = this.o(n10);
                object = new int[]{n8, n9, n10};
                this.l(canvas, (int[])object);
            }
        } else {
            n8 = this.h;
            object = new int[]{n8, n8, n8};
            this.l(canvas, (int[])object);
        }
        object = this.getContext().getResources();
        n9 = R$string.ps_link_open;
        object = ((Resources)object).getString(n9);
        Intrinsics.g(object, "getString(...)");
        this.k(canvas, (String)object);
    }

    private final void g(Canvas canvas, String string2) {
        Paint paint = this.l;
        int n8 = -1;
        float f9 = 0.0f / 0.0f;
        paint.setColor(n8);
        int n9 = TextUtils.isEmpty(string2);
        if (n9 != 0) {
            string2 = this.getPercent();
        }
        paint = this.l;
        float f10 = paint.measureText(string2);
        Paint paint2 = this.l;
        f9 = paint2.descent();
        Paint paint3 = this.l;
        float f11 = paint3.ascent();
        f9 += f11;
        int n10 = this.getMeasuredWidth();
        f11 = (float)n10 - f10;
        n9 = 2;
        float f12 = n9;
        f11 /= f12;
        f10 = this.f / n9;
        f10 -= (f9 /= f12);
        n8 = this.getProgress();
        int n11 = this.getMax();
        int n12 = 100;
        float f13 = 1.4E-43f;
        n11 = n12 / n11;
        n8 -= n11;
        n11 = this.getMeasuredWidth();
        f9 = n8 = n8 * n11 / n12;
        float f14 = f9 - f11;
        if ((n11 = (int)(f14 == 0.0f ? 0 : (f14 > 0.0f ? 1 : -1))) > 0) {
            n11 = this.getPaddingLeft();
            f12 = n11;
            n12 = this.getPaddingTop();
            f13 = n12;
            canvas.translate(f12, f13);
        }
        f12 = this.getMeasuredHeight();
        canvas.clipRect(f11, 0.0f, f9, f12);
        paint2 = this.l;
        canvas.drawText(string2, f11, f10, paint2);
    }

    private final String getClassTag() {
        String string2 = PsLinkDownLoadButton.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final String getPercent() {
        String string2 = String.valueOf(this.b());
        CharSequence[] charSequenceArray = new CharSequence[]{string2, "%"};
        return ((Object)TextUtils.concat(charSequenceArray)).toString();
    }

    private final void h(Canvas canvas) {
        int n8 = R$color.brand_gradient_start;
        n8 = this.o(n8);
        int n9 = R$color.brand_gradient_center;
        n9 = this.o(n9);
        int n10 = R$color.brand_gradient_end;
        n10 = this.o(n10);
        Object object = new int[]{n8, n9, n10};
        this.l(canvas, (int[])object);
        object = this.getContext().getResources();
        n9 = R$string.ps_link_installing;
        object = ((Resources)object).getString(n9);
        Intrinsics.g(object, "getString(...)");
        this.k(canvas, (String)object);
    }

    private final void i(Canvas canvas) {
        Object object;
        int n8;
        int n9 = this.a;
        int n10 = 1;
        if (n9 != n10) {
            n10 = 2;
            if (n9 == n10) {
                n9 = R$color.brand_gradient_start_60;
                n9 = this.o(n9);
                n10 = R$color.brand_gradient_center_60;
                n10 = this.o(n10);
                n8 = R$color.brand_gradient_end_60;
                n8 = this.o(n8);
                object = new int[]{n9, n10, n8};
                this.l(canvas, (int[])object);
            }
        } else {
            n9 = this.h;
            object = new int[]{n9, n9, n9};
            this.l(canvas, (int[])object);
        }
        this.j(canvas);
        object = this.getContext().getResources();
        n10 = R$string.ps_link_continue;
        object = ((Resources)object).getString(n10);
        String string2 = "getString(...)";
        Intrinsics.g(object, string2);
        this.k(canvas, (String)object);
        object = this.getContext().getResources();
        n8 = R$string.ps_link_continue;
        object = ((Resources)object).getString(n8);
        Intrinsics.g(object, string2);
        this.g(canvas, (String)object);
    }

    private final void j(Canvas canvas) {
        Object object = this.j;
        Object object2 = Paint.Style.FILL;
        ((Paint)object).setStyle((Paint.Style)((Object)object2));
        float f9 = this.e;
        float f10 = (float)this.getProgress() * 1.0f;
        float f11 = this.getMax();
        float f12 = this.getHeight();
        Paint paint = this.j;
        Object object3 = canvas;
        float f13 = f9 *= (f10 /= f11);
        int n8 = canvas.saveLayer(0.0f, 0.0f, f9, f12, paint);
        float f14 = this.c;
        float f15 = (float)this.e - f14;
        f13 = (float)this.f - f14;
        object3 = new RectF(f14, f14, f15, f13);
        this.j.setShader(null);
        this.j.setColor(-256);
        f14 = this.b;
        Paint paint2 = this.j;
        canvas.drawRoundRect((RectF)object3, f14, f14, paint2);
        this.k.setStyle((Paint.Style)((Object)object2));
        object2 = this.k;
        object3 = this.p((RectF)object3);
        ((Paint)object2).setShader((Shader)object3);
        this.m.reset();
        f11 = this.f;
        object2 = new RectF(0.0f, 0.0f, f9, f11);
        object = this.m;
        object3 = Path.Direction.CCW;
        ((Path)object).addRect((RectF)object2, (Path.Direction)((Object)object3));
        object = this.k;
        object2 = this.n;
        ((Paint)object).setXfermode((Xfermode)object2);
        object = this.m;
        object2 = this.k;
        canvas.drawPath((Path)object, (Paint)object2);
        canvas.restoreToCount(n8);
        this.k.setXfermode(null);
    }

    private final void k(Canvas canvas, String string2) {
        Object object;
        float f9;
        int n8;
        float f10;
        int n9;
        float f11;
        float f12;
        Object object2;
        block6: {
            int n10;
            block7: {
                object2 = qi.b.a;
                boolean n102 = ((b)object2).m();
                if (n102) {
                    int n11 = this.e;
                    f12 = n11;
                    f11 = 2.0f;
                    f12 /= f11;
                    n9 = this.f;
                    f10 = (float)n9 / f11;
                    n10 = 0x43340000;
                    f11 = 180.0f;
                    canvas.rotate(f11, f12, f10);
                }
                object2 = this.l;
                n10 = this.g;
                n9 = -1;
                f10 = 0.0f / 0.0f;
                n8 = 2;
                if (n10 == 0) break block6;
                int n12 = 1;
                f9 = Float.MIN_VALUE;
                if (n10 == n12) break block6;
                if (n10 == n8) break block7;
                n12 = 3;
                f9 = 4.2E-45f;
                if (n10 == n12) break block7;
                n12 = 5;
                f9 = 7.0E-45f;
                if (n10 != n12) break block6;
            }
            if ((n10 = this.a) != n8 && (n10 = (int)(((x)(object = x.a)).a() ? 1 : 0)) == 0) {
                n9 = -16777216;
                f10 = -1.7014118E38f;
            }
        }
        ((Paint)object2).setColor(n9);
        object2 = this.l;
        object = this.getContext();
        String string3 = "getContext(...)";
        Intrinsics.g(object, string3);
        object = jg.a.a((Context)object);
        ((Paint)object2).setTypeface((Typeface)object);
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) {
            string2 = this.getPercent();
        }
        f12 = this.l.measureText(string2);
        f11 = this.l.descent();
        f10 = this.l.ascent();
        f11 += f10;
        f10 = this.e / n8;
        f9 = n8;
        f12 = this.f / n8;
        object = this.l;
        canvas.drawText(string2, f10 -= (f12 /= f9), f12 -= (f11 /= f9), (Paint)object);
    }

    private final void l(Canvas canvas, int ... nArray) {
        float[] fArray;
        Object object = this.j;
        Object object2 = Paint.Style.FILL;
        ((Paint)object).setStyle((Paint.Style)((Object)object2));
        float f9 = this.c;
        float f10 = (float)this.e - f9;
        float f11 = (float)this.f - f9;
        object = new RectF(f9, f9, f10, f11);
        object2 = this.j;
        float f12 = ((RectF)object).right;
        float f13 = ((RectF)object).bottom;
        float[] fArray2 = fArray = new float[3];
        fArray[0] = 0.0f;
        fArray2[1] = 0.5f;
        fArray2[2] = 1.0f;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, f12, f13, nArray, fArray, tileMode);
        ((Paint)object2).setShader(linearGradient);
        float f14 = this.b;
        object2 = this.j;
        canvas.drawRoundRect((RectF)object, f14, f14, (Paint)object2);
    }

    private final void m(Canvas canvas) {
        Object object;
        int n8 = this.a;
        int n9 = 1;
        if (n8 != n9) {
            n9 = 2;
            if (n8 == n9) {
                n8 = R$color.brand_gradient_start_60;
                n8 = this.o(n8);
                n9 = R$color.brand_gradient_center_60;
                n9 = this.o(n9);
                int n10 = R$color.brand_gradient_end_60;
                n10 = this.o(n10);
                object = new int[]{n8, n9, n10};
                this.l(canvas, (int[])object);
            }
        } else {
            n8 = this.h;
            object = new int[]{n8, n8, n8};
            this.l(canvas, (int[])object);
        }
        this.j(canvas);
        object = this.getContext();
        n9 = com.transsion.baseui.R$string.retry_text;
        object = ((Context)object).getString(n9);
        Intrinsics.g(object, "getString(...)");
        this.k(canvas, (String)object);
    }

    private final void n(Canvas canvas) {
        int n8 = R$color.brand_gradient_start;
        n8 = this.o(n8);
        int n9 = R$color.brand_gradient_center;
        n9 = this.o(n9);
        int n10 = R$color.brand_gradient_end;
        n10 = this.o(n10);
        Object object = new int[]{n8, n9, n10};
        this.l(canvas, (int[])object);
        object = this.getContext().getResources();
        n9 = R$string.ps_link_waiting;
        object = ((Resources)object).getString(n9);
        Intrinsics.g(object, "getString(...)");
        this.k(canvas, (String)object);
    }

    private final int o(int n8) {
        return this.getContext().getColor(n8);
    }

    private final LinearGradient p(RectF rectF) {
        float[] fArray;
        float f9 = rectF.right;
        float f10 = rectF.bottom;
        int n8 = R$color.brand_gradient_start;
        n8 = this.o(n8);
        int n9 = R$color.brand_gradient_center;
        n9 = this.o(n9);
        int n10 = R$color.brand_gradient_end;
        n10 = this.o(n10);
        int[] nArray = new int[]{n8, n9, n10};
        float[] fArray2 = fArray = new float[3];
        fArray[0] = 0.0f;
        fArray2[1] = 0.5f;
        fArray2[2] = 1.0f;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, f9, f10, nArray, fArray, tileMode);
        return linearGradient;
    }

    private final void q() {
        PsLinkServiceHelper psLinkServiceHelper = PsLinkServiceHelper.a;
        PsLinkDownLoadButton$b psLinkDownLoadButton$b = this.p;
        psLinkServiceHelper.m(psLinkDownLoadButton$b);
    }

    private final void setInnerProgress(PalmStoreDownLoadTaskInfo palmStoreDownLoadTaskInfo) {
        int n8;
        float f9;
        if (palmStoreDownLoadTaskInfo != null) {
            f9 = palmStoreDownLoadTaskInfo.getProgress();
            n8 = (int)f9;
        } else {
            n8 = 0;
            f9 = 0.0f;
            palmStoreDownLoadTaskInfo = null;
        }
        int n9 = 100;
        float f10 = 1.4E-43f;
        if (n8 > n9) {
            n8 = n9;
            f9 = f10;
        }
        this.setProgress(n8);
    }

    private final void setState(int n8) {
        this.g = n8;
        ((View)this).postInvalidate();
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a();
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.q();
    }

    protected void onDraw(Canvas canvas) {
        int n8;
        float f9;
        Intrinsics.h(canvas, "canvas");
        b b9 = qi.b.a;
        int n9 = b9.m();
        if (n9 != 0) {
            n9 = this.e;
            float f10 = n9;
            f9 = 2.0f;
            f10 /= f9;
            int n10 = this.f;
            float f11 = (float)n10 / f9;
            n8 = 0x43340000;
            f9 = 180.0f;
            canvas.rotate(f9, f10, f11);
        }
        if ((n9 = this.g) != 0) {
            n8 = 1;
            f9 = Float.MIN_VALUE;
            if (n9 != n8) {
                n8 = 2;
                f9 = 2.8E-45f;
                if (n9 != n8) {
                    n8 = 3;
                    f9 = 4.2E-45f;
                    if (n9 != n8) {
                        n8 = 4;
                        f9 = 5.6E-45f;
                        if (n9 != n8) {
                            n8 = 5;
                            f9 = 7.0E-45f;
                            if (n9 != n8) {
                                n8 = 12;
                                f9 = 1.7E-44f;
                                if (n9 == n8) {
                                    this.m(canvas);
                                }
                            } else {
                                this.f(canvas);
                            }
                        } else {
                            this.h(canvas);
                        }
                    } else {
                        this.i(canvas);
                    }
                } else {
                    this.e(canvas);
                }
            } else {
                this.n(canvas);
            }
        } else {
            this.d(canvas);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    protected void onMeasure(int n8, int n9) {
        super.onMeasure(n8, n9);
        n8 = View.MeasureSpec.getSize(n8);
        n9 = View.MeasureSpec.getSize(n9);
        Paint paint = this.l;
        float f9 = paint.measureText("\u4e0b\u8f7d");
        float f10 = this.c;
        float f11 = 2;
        int n10 = (int)(f9 += (f10 *= f11));
        Paint paint2 = this.l;
        f10 = paint2.descent();
        Paint paint3 = this.l;
        float f12 = Math.abs(paint3.ascent());
        f10 += f12;
        f12 = this.c * f11;
        int n11 = (int)(f10 += f12);
        ViewGroup.LayoutParams layoutParams = this.getLayoutParams();
        int n12 = layoutParams.width;
        int n13 = -2;
        f12 = 0.0f / 0.0f;
        if (n12 == n13) {
            layoutParams = this.getLayoutParams();
            n12 = layoutParams.height;
            if (n12 == n13) {
                this.setMeasuredDimension(n10, n11);
                return;
            }
        }
        layoutParams = this.getLayoutParams();
        n12 = layoutParams.width;
        if (n12 == n13) {
            this.setMeasuredDimension(n10, n9);
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = this.getLayoutParams();
        n9 = layoutParams2.height;
        if (n9 != n13) return;
        this.setMeasuredDimension(n8, n11);
    }

    protected void onSizeChanged(int n8, int n9, int n10, int n11) {
        super.onSizeChanged(n8, n9, n10, n11);
        n8 = this.getWidth();
        n9 = this.getPaddingLeft();
        n8 -= n9;
        n9 = this.getPaddingRight();
        this.e = n8 -= n9;
        n8 = this.getHeight();
        n9 = this.getPaddingTop();
        n8 -= n9;
        n9 = this.getPaddingBottom();
        this.f = n8 -= n9;
    }

    public final void setItemInfo(RecommendInfo object) {
        int n8;
        Intrinsics.h(object, "itemInfo");
        this.o = object;
        int n9 = 0;
        Object object2 = null;
        if (object != null) {
            object = ((RecommendInfo)object).getPalmStoreDownLoadTaskInfo();
        } else {
            n8 = 0;
            object = null;
        }
        if (object == null) {
            object = qi.b.a;
            object2 = this.o;
            if (object2 == null || (object2 = ((RecommendInfo)object2).getPackageName()) == null) {
                object2 = "";
            }
            if ((n8 = ((b)object).c((String)object2)) != 0) {
                n8 = 5;
                this.setState(n8);
            } else {
                n8 = 0;
                object = null;
                this.setState(0);
            }
        } else {
            int n10;
            int n11;
            object = this.o;
            if (object != null && (object = ((RecommendInfo)object).getPalmStoreDownLoadTaskInfo()) != null) {
                n8 = ((PalmStoreDownLoadTaskInfo)object).getStatus();
                object = n8;
            } else {
                n8 = 0;
                object = null;
            }
            if (object != null && (n11 = ((Integer)object).intValue()) == (n10 = 1)) {
                this.setState(n10);
            } else if (object != null && (n11 = ((Integer)object).intValue()) == (n10 = 11)) {
                n8 = 4;
                this.setState(n8);
            } else if (object != null && (n11 = ((Integer)object).intValue()) == (n10 = 3)) {
                object = this.o;
                if (object != null) {
                    object2 = ((RecommendInfo)object).getPalmStoreDownLoadTaskInfo();
                }
                this.setInnerProgress((PalmStoreDownLoadTaskInfo)object2);
                this.setState(n10);
            } else if (object != null && (n11 = ((Integer)object).intValue()) == (n10 = 2)) {
                object = this.o;
                if (object != null) {
                    object2 = ((RecommendInfo)object).getPalmStoreDownLoadTaskInfo();
                }
                this.setInnerProgress((PalmStoreDownLoadTaskInfo)object2);
                this.setState(n10);
            } else if (object != null && (n8 = ((Integer)object).intValue()) == (n9 = 12)) {
                this.setState(n9);
            }
        }
    }
}

