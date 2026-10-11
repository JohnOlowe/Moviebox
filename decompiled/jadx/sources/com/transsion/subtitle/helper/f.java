package com.transsion.subtitle.helper;

import android.content.Context;
import android.view.ViewGroup;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.blankj.utilcode.util.y;
import com.tn.lib.widget.R$color;
import com.transsion.subtitle.R$id;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;

/* compiled from: source */
public final class f {

    /* renamed from: n  reason: collision with root package name */
    public static final a f67041n = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Context f67042a;

    /* renamed from: b  reason: collision with root package name */
    private final int f67043b;

    /* renamed from: c  reason: collision with root package name */
    private final int f67044c;

    /* renamed from: d  reason: collision with root package name */
    private final int f67045d;

    /* renamed from: e  reason: collision with root package name */
    private final int f67046e;

    /* renamed from: f  reason: collision with root package name */
    private final int f67047f = a0.a(66.0f);

    /* renamed from: g  reason: collision with root package name */
    private final int f67048g = a0.a(24.0f);

    /* renamed from: h  reason: collision with root package name */
    private final int f67049h = a0.a(24.0f);

    /* renamed from: i  reason: collision with root package name */
    private final int f67050i = a0.a(68.0f);

    /* renamed from: j  reason: collision with root package name */
    private final int f67051j = y.e();

    /* renamed from: k  reason: collision with root package name */
    private final int f67052k;

    /* renamed from: l  reason: collision with root package name */
    private final int f67053l;

    /* renamed from: m  reason: collision with root package name */
    private final int f67054m;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f67055a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.transsion.subtitle.helper.LocalVideoUiType[] r0 = com.transsion.subtitle.helper.LocalVideoUiType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.subtitle.helper.LocalVideoUiType r1 = com.transsion.subtitle.helper.LocalVideoUiType.MIDDLE     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.subtitle.helper.LocalVideoUiType r1 = com.transsion.subtitle.helper.LocalVideoUiType.LAND     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.subtitle.helper.LocalVideoUiType r1 = com.transsion.subtitle.helper.LocalVideoUiType.PORTRAIT     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f67055a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle.helper.f.b.<clinit>():void");
        }
    }

    public f(Context context) {
        Intrinsics.h(context, "context");
        this.f67042a = context;
        int c11 = y.c();
        this.f67052k = c11;
        int c12 = d.c();
        this.f67053l = c12;
        this.f67054m = c11 - c12;
        this.f67043b = androidx.core.content.b.getColor(context, R$color.black);
        this.f67044c = androidx.core.content.b.getColor(context, R$color.white);
        this.f67045d = androidx.core.content.b.getColor(context, com.transsion.subtitle.R$color.subtitle_color_yellow);
        this.f67046e = androidx.core.content.b.getColor(context, com.transsion.subtitle.R$color.subtitle_color_green);
    }

    public final String a(int i11) {
        if (i11 == R$id.rb_background_black) {
            return "color_black";
        }
        if (i11 == R$id.rb_background_white) {
            return "color_white";
        }
        if (i11 == R$id.rb_background_yellor) {
            return "color_yellow";
        }
        if (i11 == R$id.rb_background_green) {
            return "color_green";
        }
        return "color_black";
    }

    public final int b(String str) {
        Intrinsics.h(str, "bgColorType");
        switch (str.hashCode()) {
            case -1720275760:
                if (str.equals("color_yellow")) {
                    return R$id.rb_background_yellor;
                }
                break;
            case 1308937251:
                if (str.equals("color_black")) {
                    return R$id.rb_background_black;
                }
                break;
            case 1313737511:
                if (str.equals("color_green")) {
                    return R$id.rb_background_green;
                }
                break;
            case 1328220237:
                if (str.equals("color_white")) {
                    return R$id.rb_background_white;
                }
                break;
        }
        return R$id.rb_background_white;
    }

    public final float c(int i11) {
        if (i11 == 0) {
            return 0.1f;
        }
        if (i11 == 1) {
            return 0.25f;
        }
        if (i11 == 2) {
            return 0.5f;
        }
        if (i11 == 3 || i11 != 4) {
            return 0.75f;
        }
        return 1.0f;
    }

    public final int d(String str) {
        Intrinsics.h(str, "colorType");
        switch (str.hashCode()) {
            case -1720275760:
                if (str.equals("color_yellow")) {
                    return this.f67045d;
                }
                break;
            case 1308937251:
                if (str.equals("color_black")) {
                    return this.f67043b;
                }
                break;
            case 1313737511:
                if (str.equals("color_green")) {
                    return this.f67046e;
                }
                break;
            case 1328220237:
                if (str.equals("color_white")) {
                    return this.f67044c;
                }
                break;
        }
        return this.f67044c;
    }

    public final String e(int i11) {
        if (i11 == R$id.rb_font_color_black) {
            return "color_black";
        }
        if (i11 != R$id.rb_font_color_white) {
            if (i11 == R$id.rb_font_color_yellor) {
                return "color_yellow";
            }
            if (i11 == R$id.rb_font_color_green) {
                return "color_green";
            }
        }
        return "color_white";
    }

    public final int f(String str) {
        Intrinsics.h(str, "fontColorType");
        switch (str.hashCode()) {
            case -1720275760:
                if (str.equals("color_yellow")) {
                    return R$id.rb_font_color_yellor;
                }
                break;
            case 1308937251:
                if (str.equals("color_black")) {
                    return R$id.rb_font_color_black;
                }
                break;
            case 1313737511:
                if (str.equals("color_green")) {
                    return R$id.rb_font_color_green;
                }
                break;
            case 1328220237:
                if (str.equals("color_white")) {
                    return R$id.rb_font_color_white;
                }
                break;
        }
        return R$id.rb_font_color_white;
    }

    public final float g(int i11) {
        switch (i11) {
            case 0:
                return 0.5f;
            case 1:
                return 0.75f;
            case 3:
                return 1.5f;
            case 4:
                return 2.0f;
            case 5:
                return 3.0f;
            case 6:
                return 4.0f;
            default:
                return 1.0f;
        }
    }

    public final int h(LocalVideoUiType localVideoUiType) {
        Intrinsics.h(localVideoUiType, "uiType");
        y.c();
        int i11 = b.f67055a[localVideoUiType.ordinal()];
        if (i11 == 1) {
            return (this.f67051j * 9) / 16;
        }
        if (i11 == 2) {
            return this.f67051j;
        }
        if (i11 == 3) {
            return this.f67052k;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void i(SimpleSubtitleView simpleSubtitleView, SimpleSubtitleView simpleSubtitleView2, LocalVideoUiType localVideoUiType, ViewGroup viewGroup) {
        int i11;
        SimpleSubtitleView simpleSubtitleView3 = simpleSubtitleView;
        SimpleSubtitleView simpleSubtitleView4 = simpleSubtitleView2;
        LocalVideoUiType localVideoUiType2 = localVideoUiType;
        Intrinsics.h(localVideoUiType2, "uiType");
        com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
        String str = "color_white";
        String string = bVar.b().getString("subtitle_options_font_color", str);
        if (string != null) {
            str = string;
        }
        int d11 = d(str);
        if (simpleSubtitleView3 != null) {
            simpleSubtitleView3.setTextColor(d11);
        }
        if (simpleSubtitleView4 != null) {
            simpleSubtitleView4.setTextColor(d11);
        }
        float g11 = g(bVar.b().getInt("subtitle_options_font_size_progress", 2));
        if (com.transsion.baseui.util.b.a(this.f67042a)) {
            if (localVideoUiType2 == LocalVideoUiType.MIDDLE) {
                i11 = 18;
            } else {
                i11 = 30;
            }
        } else if (localVideoUiType2 == LocalVideoUiType.MIDDLE) {
            i11 = 12;
        } else {
            i11 = 20;
        }
        if (simpleSubtitleView3 != null) {
            simpleSubtitleView3.setTextSize(((float) i11) * g11);
        }
        if (simpleSubtitleView4 != null) {
            simpleSubtitleView4.setTextSize(((float) i11) * g11);
        }
        int i12 = bVar.b().getInt("subtitle_options_position", 10);
        j(localVideoUiType2, viewGroup, i12);
        boolean z10 = bVar.b().getBoolean("subtitle_options_shadow_enabled", true);
        if (z10) {
            if (simpleSubtitleView3 != null) {
                simpleSubtitleView3.setShadowLayer(1.0f, 3.0f, 2.0f, androidx.core.content.b.getColor(simpleSubtitleView.getContext(), R$color.black_90));
            }
            if (simpleSubtitleView4 != null) {
                simpleSubtitleView4.setShadowLayer(1.0f, 3.0f, 2.0f, androidx.core.content.b.getColor(simpleSubtitleView2.getContext(), R$color.black_90));
            }
        } else {
            if (simpleSubtitleView3 != null) {
                simpleSubtitleView3.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            }
            if (simpleSubtitleView4 != null) {
                simpleSubtitleView4.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            }
        }
        boolean z11 = bVar.b().getBoolean("subtitle_options_bg_enabled", false);
        String str2 = "color_black";
        String string2 = bVar.b().getString("subtitle_options_bg_color", str2);
        if (string2 != null) {
            str2 = string2;
        }
        int i13 = bVar.b().getInt("subtitle_options_bg_opacity_progress", 3);
        if (z11) {
            if (simpleSubtitleView3 != null) {
                simpleSubtitleView.openBg();
            }
            if (simpleSubtitleView4 != null) {
                simpleSubtitleView2.openBg();
            }
            if (simpleSubtitleView3 != null) {
                simpleSubtitleView3.setBgdRadius(a0.a(4.0f));
            }
            if (simpleSubtitleView4 != null) {
                simpleSubtitleView4.setBgdRadius(a0.a(4.0f));
            }
            int d12 = d(str2);
            if (simpleSubtitleView3 != null) {
                simpleSubtitleView3.setBgColor(d12);
            }
            if (simpleSubtitleView4 != null) {
                simpleSubtitleView4.setBgColor(d12);
            }
            float c11 = c(i13);
            if (simpleSubtitleView3 != null) {
                simpleSubtitleView3.setBgAlpha((int) (((float) 255) * c11));
            }
            if (simpleSubtitleView4 != null) {
                simpleSubtitleView4.setBgAlpha((int) (((float) 255) * c11));
            }
        } else {
            if (simpleSubtitleView3 != null) {
                simpleSubtitleView.closeBg();
            }
            if (simpleSubtitleView4 != null) {
                simpleSubtitleView2.closeBg();
            }
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.v(aVar, "SubtitleOptionsView", StringsKt.n("\n            initSubtitleOptions, fontColorType= " + str + "， fontSizePercent = " + g11 + "\n                positionPercent = " + i12 + ", openShadow =" + z10 + "\n                openBackground = " + z11 + ", bgColorType = " + str2 + ", bgOpacityProgress = " + i13 + "\n        "), false, 4, (Object) null);
    }

    public final void j(LocalVideoUiType localVideoUiType, ViewGroup viewGroup, int i11) {
        ViewGroup.LayoutParams layoutParams;
        int i12;
        Intrinsics.h(localVideoUiType, "uiType");
        int h11 = h(localVideoUiType);
        int a11 = a0.a(40.0f);
        int i13 = h11 - a11;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        }
        int i14 = (i11 * i13) / 100;
        if (i14 >= 0) {
            if (i14 > i13 - a11) {
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = i13 - a0.a(40.0f);
                }
            } else if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = i14;
            }
            int i15 = 0;
            if (viewGroup != null) {
                i12 = viewGroup.getHeight();
            } else {
                i12 = 0;
            }
            if (marginLayoutParams != null) {
                i15 = marginLayoutParams.bottomMargin;
            }
            if (i15 + i12 > h11 && marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = h11 - i12;
            }
        }
        if (viewGroup != null) {
            viewGroup.requestLayout();
        }
    }
}
