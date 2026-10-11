/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.helper;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.b;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.blankj.utilcode.util.y;
import com.tencent.mmkv.MMKV;
import com.transsion.subtitle.R$color;
import com.transsion.subtitle.R$id;
import com.transsion.subtitle.helper.LocalVideoUiType;
import com.transsion.subtitle.helper.f$a;
import com.transsion.subtitle.helper.f$b;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;

public final class f {
    public static final f$a n;
    private final Context a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;
    private final int h;
    private final int i;
    private final int j;
    private final int k;
    private final int l;
    private final int m;

    static {
        f$a f$a;
        n = f$a = new f$a(null);
    }

    public f(Context context) {
        int n8;
        int n9;
        int n10;
        Intrinsics.h(context, "context");
        this.a = context;
        this.f = n10 = a0.a(66.0f);
        float f9 = 24.0f;
        this.g = n9 = a0.a(f9);
        this.h = n10 = a0.a(f9);
        this.i = n10 = a0.a(68.0f);
        this.j = n10 = y.e();
        this.k = n10 = y.c();
        this.l = n9 = com.blankj.utilcode.util.d.c();
        this.m = n10 -= n9;
        n10 = com.tn.lib.widget.R$color.black;
        this.b = n10 = androidx.core.content.b.getColor(context, n10);
        n10 = com.tn.lib.widget.R$color.white;
        this.c = n10 = androidx.core.content.b.getColor(context, n10);
        n10 = R$color.subtitle_color_yellow;
        this.d = n10 = androidx.core.content.b.getColor(context, n10);
        n10 = R$color.subtitle_color_green;
        this.e = n8 = androidx.core.content.b.getColor(context, n10);
    }

    public final String a(int n8) {
        int n9 = R$id.rb_background_black;
        String string2 = "color_black";
        if (n8 != n9) {
            n9 = R$id.rb_background_white;
            if (n8 == n9) {
                string2 = "color_white";
            } else {
                n9 = R$id.rb_background_yellor;
                if (n8 == n9) {
                    string2 = "color_yellow";
                } else {
                    n9 = R$id.rb_background_green;
                    if (n8 == n9) {
                        string2 = "color_green";
                    }
                }
            }
        }
        return string2;
    }

    public final int b(String string2) {
        int n8;
        block6: {
            block7: {
                String string3 = "bgColorType";
                Intrinsics.h(string2, string3);
                int n9 = string2.hashCode();
                switch (n9) {
                    default: {
                        break;
                    }
                    case 1328220237: {
                        string3 = "color_white";
                        n8 = string2.equals(string3) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = R$id.rb_background_white;
                        break block6;
                    }
                    case 1313737511: {
                        string3 = "color_green";
                        n8 = string2.equals(string3) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = R$id.rb_background_green;
                        break block6;
                    }
                    case 1308937251: {
                        string3 = "color_black";
                        n8 = string2.equals(string3) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = R$id.rb_background_black;
                        break block6;
                    }
                    case -1720275760: {
                        string3 = "color_yellow";
                        n8 = string2.equals(string3) ? 1 : 0;
                        if (n8 != 0) break block7;
                    }
                }
                n8 = R$id.rb_background_white;
                break block6;
            }
            n8 = R$id.rb_background_yellor;
        }
        return n8;
    }

    public final float c(int n8) {
        float f9;
        if (n8 != 0) {
            int n9 = 1;
            if (n8 != n9) {
                n9 = 2;
                if (n8 != n9) {
                    n9 = 3;
                    f9 = 0.75f;
                    if (n8 != n9 && n8 == (n9 = 4)) {
                        f9 = 1.0f;
                    }
                } else {
                    f9 = 0.5f;
                }
            } else {
                f9 = 0.25f;
            }
        } else {
            f9 = 0.1f;
        }
        return f9;
    }

    public final int d(String string2) {
        int n8;
        block6: {
            block7: {
                String string3 = "colorType";
                Intrinsics.h(string2, string3);
                int n9 = string2.hashCode();
                switch (n9) {
                    default: {
                        break;
                    }
                    case 1328220237: {
                        string3 = "color_white";
                        n8 = string2.equals(string3) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = this.c;
                        break block6;
                    }
                    case 1313737511: {
                        string3 = "color_green";
                        n8 = string2.equals(string3) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = this.e;
                        break block6;
                    }
                    case 1308937251: {
                        string3 = "color_black";
                        n8 = string2.equals(string3) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = this.b;
                        break block6;
                    }
                    case -1720275760: {
                        string3 = "color_yellow";
                        n8 = string2.equals(string3) ? 1 : 0;
                        if (n8 != 0) break block7;
                    }
                }
                n8 = this.c;
                break block6;
            }
            n8 = this.d;
        }
        return n8;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final String e(int n8) {
        int n9 = R$id.rb_font_color_black;
        if (n8 == n9) {
            return "color_black";
        }
        n9 = R$id.rb_font_color_white;
        String string2 = "color_white";
        if (n8 == n9) {
            return string2;
        }
        n9 = R$id.rb_font_color_yellor;
        if (n8 == n9) {
            return "color_yellow";
        }
        n9 = R$id.rb_font_color_green;
        if (n8 != n9) return string2;
        return "color_green";
    }

    public final int f(String string2) {
        int n8;
        block6: {
            block7: {
                String string3 = "fontColorType";
                Intrinsics.h(string2, string3);
                int n9 = string2.hashCode();
                switch (n9) {
                    default: {
                        break;
                    }
                    case 1328220237: {
                        string3 = "color_white";
                        n8 = string2.equals(string3) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = R$id.rb_font_color_white;
                        break block6;
                    }
                    case 1313737511: {
                        string3 = "color_green";
                        n8 = string2.equals(string3) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = R$id.rb_font_color_green;
                        break block6;
                    }
                    case 1308937251: {
                        string3 = "color_black";
                        n8 = string2.equals(string3) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = R$id.rb_font_color_black;
                        break block6;
                    }
                    case -1720275760: {
                        string3 = "color_yellow";
                        n8 = string2.equals(string3) ? 1 : 0;
                        if (n8 != 0) break block7;
                    }
                }
                n8 = R$id.rb_font_color_white;
                break block6;
            }
            n8 = R$id.rb_font_color_yellor;
        }
        return n8;
    }

    public final float g(int n8) {
        float f9 = 1.0f;
        switch (n8) {
            default: {
                break;
            }
            case 6: {
                f9 = 4.0f;
                break;
            }
            case 5: {
                f9 = 3.0f;
                break;
            }
            case 4: {
                f9 = 2.0f;
                break;
            }
            case 3: {
                f9 = 1.5f;
                break;
            }
            case 1: {
                f9 = 0.75f;
                break;
            }
            case 0: {
                f9 = 0.5f;
            }
            case 2: 
        }
        return f9;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final int h(LocalVideoUiType object) {
        Intrinsics.h(object, "uiType");
        y.c();
        int[] nArray = f$b.a;
        int n8 = ((Enum)object).ordinal();
        n8 = nArray[n8];
        int n9 = 1;
        if (n8 == n9) return this.j * 9 / 16;
        n9 = 2;
        if (n8 == n9) return this.j;
        n9 = 3;
        if (n8 == n9) {
            return this.k;
        }
        NoWhenBranchMatchedException noWhenBranchMatchedException = new NoWhenBranchMatchedException();
        throw noWhenBranchMatchedException;
    }

    public final void i(SimpleSubtitleView simpleSubtitleView, SimpleSubtitleView simpleSubtitleView2, LocalVideoUiType localVideoUiType, ViewGroup viewGroup) {
        Object object;
        int n8;
        Object object2;
        float f9;
        int n9;
        float f10;
        f f11 = this;
        Object object3 = simpleSubtitleView;
        SimpleSubtitleView simpleSubtitleView3 = simpleSubtitleView2;
        Object object4 = localVideoUiType;
        Intrinsics.h((Object)localVideoUiType, "uiType");
        Object object5 = com.transsion.baselib.report.launch.b.a;
        Object object6 = ((com.transsion.baselib.report.launch.b)object5).b();
        Object object7 = "subtitle_options_font_color";
        Object object8 = "color_white";
        object6 = ((MMKV)object6).getString((String)object7, (String)object8);
        if (object6 != null) {
            object8 = object6;
        }
        int n10 = f11.d((String)object8);
        if (object3 != null) {
            ((TextView)object3).setTextColor(n10);
        }
        if (simpleSubtitleView3 != null) {
            simpleSubtitleView3.setTextColor(n10);
        }
        object6 = ((com.transsion.baselib.report.launch.b)object5).b();
        int bl = 2;
        float f12 = 2.8E-45f;
        n10 = ((MMKV)object6).getInt("subtitle_options_font_size_progress", bl);
        float f13 = f11.g(n10);
        object7 = f11.a;
        int n11 = com.transsion.baseui.util.b.a((Context)object7);
        if (n11 != 0) {
            object7 = LocalVideoUiType.MIDDLE;
            if (object4 == object7) {
                n11 = 18;
                f10 = 2.5E-44f;
            } else {
                n11 = 30;
                f10 = 4.2E-44f;
            }
        } else {
            object7 = LocalVideoUiType.MIDDLE;
            if (object4 == object7) {
                n11 = 12;
                f10 = 1.7E-44f;
            } else {
                n11 = 20;
                f10 = 2.8E-44f;
            }
        }
        if (object3 != null) {
            f12 = (float)n11 * f13;
            ((TextView)object3).setTextSize(f12);
        }
        if (simpleSubtitleView3 != null) {
            f10 = (float)n11 * f13;
            simpleSubtitleView3.setTextSize(f10);
        }
        object7 = ((com.transsion.baselib.report.launch.b)object5).b();
        n11 = ((MMKV)object7).getInt("subtitle_options_position", 10);
        f11.j((LocalVideoUiType)((Object)object4), viewGroup, n11);
        object4 = ((com.transsion.baselib.report.launch.b)object5).b();
        int n12 = 1;
        float f14 = Float.MIN_VALUE;
        boolean bl2 = ((MMKV)object4).getBoolean("subtitle_options_shadow_enabled", n12 != 0);
        boolean bl3 = false;
        f12 = 0.0f;
        if (bl2) {
            int n13;
            n12 = 0x40000000;
            f14 = 2.0f;
            n9 = 0x40400000;
            f9 = 3.0f;
            float f15 = 1.0f;
            if (object3 != null) {
                object2 = simpleSubtitleView.getContext();
                n13 = com.tn.lib.widget.R$color.black_90;
                n8 = androidx.core.content.b.getColor((Context)object2, n13);
                ((TextView)object3).setShadowLayer(f15, f9, f14, n8);
            }
            if (simpleSubtitleView3 != null) {
                object2 = simpleSubtitleView2.getContext();
                n13 = com.tn.lib.widget.R$color.black_90;
                n8 = androidx.core.content.b.getColor((Context)object2, n13);
                simpleSubtitleView3.setShadowLayer(f15, f9, f14, n8);
            }
        } else {
            n12 = 0;
            f14 = 0.0f;
            object = null;
            if (object3 != null) {
                ((TextView)object3).setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            }
            if (simpleSubtitleView3 != null) {
                simpleSubtitleView3.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            }
        }
        boolean bl4 = ((com.transsion.baselib.report.launch.b)object5).b().getBoolean("subtitle_options_bg_enabled", false);
        object = ((com.transsion.baselib.report.launch.b)object5).b();
        String string2 = "subtitle_options_bg_color";
        Object object9 = "color_black";
        if ((object = ((MMKV)object).getString(string2, (String)object9)) != null) {
            object9 = object;
        }
        object5 = ((com.transsion.baselib.report.launch.b)object5).b();
        object = "subtitle_options_bg_opacity_progress";
        n9 = 3;
        f9 = 4.2E-45f;
        int n14 = ((MMKV)object5).getInt((String)object, n9);
        if (bl4) {
            if (object3 != null) {
                simpleSubtitleView.openBg();
            }
            if (simpleSubtitleView3 != null) {
                simpleSubtitleView2.openBg();
            }
            n12 = 0x40800000;
            f14 = 4.0f;
            if (object3 != null) {
                n9 = a0.a(f14);
                ((SimpleSubtitleView)object3).setBgdRadius(n9);
            }
            if (simpleSubtitleView3 != null) {
                n12 = a0.a(f14);
                simpleSubtitleView3.setBgdRadius(n12);
            }
            n12 = f11.d((String)object9);
            if (object3 != null) {
                ((SimpleSubtitleView)object3).setBgColor(n12);
            }
            if (simpleSubtitleView3 != null) {
                simpleSubtitleView3.setBgColor(n12);
            }
            f14 = f11.c(n14);
            n9 = 255;
            f9 = 3.57E-43f;
            if (object3 != null) {
                float f16 = (float)n9 * f14;
                n8 = (int)f16;
                ((SimpleSubtitleView)object3).setBgAlpha(n8);
            }
            if (simpleSubtitleView3 != null) {
                float f17 = (float)n9 * f14;
                int n15 = (int)f17;
                simpleSubtitleView3.setBgAlpha(n15);
            }
        } else {
            if (object3 != null) {
                simpleSubtitleView.closeBg();
            }
            if (simpleSubtitleView3 != null) {
                simpleSubtitleView2.closeBg();
            }
        }
        object2 = lg.a.a;
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("\n            initSubtitleOptions, fontColorType= ");
        ((StringBuilder)object3).append((String)object8);
        ((StringBuilder)object3).append("\uff0c fontSizePercent = ");
        ((StringBuilder)object3).append(f13);
        ((StringBuilder)object3).append("\n                positionPercent = ");
        ((StringBuilder)object3).append(n11);
        ((StringBuilder)object3).append(", openShadow =");
        ((StringBuilder)object3).append(bl2);
        ((StringBuilder)object3).append("\n                openBackground = ");
        ((StringBuilder)object3).append(bl4);
        ((StringBuilder)object3).append(", bgColorType = ");
        ((StringBuilder)object3).append((String)object9);
        ((StringBuilder)object3).append(", bgOpacityProgress = ");
        ((StringBuilder)object3).append(n14);
        ((StringBuilder)object3).append("\n        ");
        String string3 = StringsKt.n(((StringBuilder)object3).toString());
        a$a.v((a$a)object2, "SubtitleOptionsView", string3, false, 4, null);
    }

    public final void j(LocalVideoUiType localVideoUiType, ViewGroup viewGroup, int n8) {
        String string2 = "uiType";
        Intrinsics.h((Object)localVideoUiType, string2);
        int n9 = this.h(localVideoUiType);
        int n10 = 0x42200000;
        float f9 = 40.0f;
        int n11 = a0.a(f9);
        int n12 = n9 - n11;
        ViewGroup.LayoutParams layoutParams = null;
        ViewGroup.LayoutParams layoutParams2 = viewGroup != null ? viewGroup.getLayoutParams() : null;
        boolean bl = layoutParams2 instanceof ViewGroup.MarginLayoutParams;
        if (bl) {
            layoutParams = layoutParams2;
            layoutParams = (ViewGroup.MarginLayoutParams)layoutParams2;
        }
        if ((n8 = n8 * n12 / 100) >= 0) {
            if (n8 > (n11 = n12 - n11)) {
                if (layoutParams != null) {
                    n8 = a0.a(f9);
                    ((ViewGroup.MarginLayoutParams)layoutParams).bottomMargin = n12 -= n8;
                }
            } else if (layoutParams != null) {
                ((ViewGroup.MarginLayoutParams)layoutParams).bottomMargin = n8;
            }
            n8 = 0;
            if (viewGroup != null) {
                n10 = viewGroup.getHeight();
            } else {
                n10 = 0;
                string2 = null;
                f9 = 0.0f;
            }
            if (layoutParams != null) {
                n8 = ((ViewGroup.MarginLayoutParams)layoutParams).bottomMargin;
            }
            if ((n8 += n10) > n9 && layoutParams != null) {
                ((ViewGroup.MarginLayoutParams)layoutParams).bottomMargin = n9 -= n10;
            }
        }
        if (viewGroup != null) {
            viewGroup.requestLayout();
        }
    }
}

