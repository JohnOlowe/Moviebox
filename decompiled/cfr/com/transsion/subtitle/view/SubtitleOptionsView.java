/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.b;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.a0;
import com.noober.background.view.BLTextView;
import com.tencent.mmkv.MMKV;
import com.tn.lib.view.SecondariesSeekBar;
import com.tn.lib.view.SwitchButton;
import com.tn.lib.view.SwitchButton$d;
import com.tn.lib.view.v;
import com.tn.lib.widget.R$color;
import com.transsion.subtitle.a;
import com.transsion.subtitle.helper.LocalVideoUiType;
import com.transsion.subtitle.helper.f;
import com.transsion.subtitle.view.SubtitleOptionsView$a;
import com.transsion.subtitle.view.SubtitleOptionsView$b;
import com.transsion.subtitle.view.SubtitleOptionsView$c;
import com.transsion.subtitle.view.SubtitleOptionsView$d;
import com.warkiz.widget.IndicatorSeekBar;
import fu.i;
import java.util.LinkedHashMap;
import jg.c;
import ju.d;
import ju.e;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class SubtitleOptionsView
extends ConstraintLayout {
    public static final SubtitleOptionsView$a Companion;
    private i a;
    private LocalVideoUiType b;
    private int c;
    private SimpleSubtitleView d;
    private SimpleSubtitleView e;
    private ViewGroup f;
    private f g;
    private String h;
    private final int i;
    private final int j;
    private String k;
    private int l;
    private int m;
    private boolean n;
    private boolean o;
    private String p;
    private int q;
    private boolean r;

    static {
        SubtitleOptionsView$a subtitleOptionsView$a;
        Companion = subtitleOptionsView$a = new SubtitleOptionsView$a(null);
    }

    public SubtitleOptionsView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public SubtitleOptionsView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public SubtitleOptionsView(Context object, AttributeSet attributeSet, int n8) {
        int n9;
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        object = fu.i.b(LayoutInflater.from((Context)object), this);
        Intrinsics.g(object, "inflate(...)");
        this.a = object;
        this.h = "local_video_detail";
        this.i = n9 = a0.a(4.0f);
        this.j = n9 = a0.a(66.0f);
        this.k = "color_white";
        this.l = 2;
        this.m = 10;
        this.n = true;
        this.p = "color_black";
        this.q = 3;
        this.o();
    }

    private final void A() {
        boolean bl;
        float f9;
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
        linkedHashMap.put("behavior", "leave");
        Object object = this.k;
        linkedHashMap.put("font_color", object);
        Object object2 = this.g;
        int n8 = 0;
        object = null;
        if (object2 != null) {
            int n9 = this.l;
            f9 = ((f)object2).g(n9);
            object2 = Float.valueOf(f9);
        } else {
            bl = false;
            object2 = null;
            f9 = 0.0f;
        }
        object2 = String.valueOf(object2);
        linkedHashMap.put("font_size", object2);
        object2 = String.valueOf(this.m);
        linkedHashMap.put("position_bottom_percent", object2);
        object2 = String.valueOf(this.n);
        linkedHashMap.put("shadow", object2);
        object2 = String.valueOf(this.o);
        String string2 = "open_bg";
        linkedHashMap.put(string2, object2);
        bl = this.o;
        if (bl) {
            string2 = this.p;
            linkedHashMap.put("bg_color", string2);
            object2 = this.g;
            if (object2 != null) {
                n8 = this.q;
                f9 = ((f)object2).c(n8);
                object = Float.valueOf(f9);
            }
            object2 = String.valueOf(object);
            object = "bg_opacity";
            linkedHashMap.put((String)object, object2);
        }
        object2 = hj.i.a;
        object = this.h;
        ((hj.i)object2).s((String)object, "subtitle_options", linkedHashMap);
    }

    private final void B() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put("behavior", "reset");
        hj.i i8 = hj.i.a;
        String string2 = this.h;
        i8.s(string2, "subtitle_options", linkedHashMap);
    }

    private final void C(String object, boolean bl) {
        Object object2;
        Object object3;
        Integer n8 = null;
        if (!bl) {
            object3 = this.g;
            if (object3 != null) {
                int n9 = ((f)object3).b((String)object);
                object3 = n9;
            } else {
                boolean bl2 = false;
                object3 = null;
            }
            object2 = this.a.t;
            Intrinsics.e(object3);
            int n10 = (Integer)object3;
            ((RadioGroup)object2).check(n10);
        } else {
            this.p = object;
        }
        com.transsion.baselib.report.launch.b.a.b().putString("subtitle_options_bg_color", (String)object);
        a$a a$a = lg.a.a;
        object3 = new StringBuilder();
        object2 = "setBackgroundColorStyle = ";
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append((String)object);
        String string2 = ((StringBuilder)object3).toString();
        int n11 = 4;
        String string3 = "SubtitleOptionsView";
        a$a.f(a$a, string3, string2, false, n11, null);
        object3 = this.g;
        if (object3 != null) {
            int n12 = ((f)object3).d((String)object);
            n8 = n12;
        }
        if ((object = this.d) != null) {
            Intrinsics.e(n8);
            int n13 = n8;
            ((SimpleSubtitleView)object).setBgColor(n13);
        }
        if ((object = this.e) != null) {
            Intrinsics.e(n8);
            int n14 = n8;
            ((SimpleSubtitleView)object).setBgColor(n14);
        }
    }

    static /* synthetic */ void D(SubtitleOptionsView subtitleOptionsView, String string2, boolean bl, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = false;
        }
        subtitleOptionsView.C(string2, bl);
    }

    private final void E(int n8, boolean bl) {
        Object object;
        float f9;
        Object object2;
        if (!bl) {
            object2 = this.a.x;
            f9 = n8;
            ((IndicatorSeekBar)object2).setProgress(f9);
        } else {
            this.q = n8;
        }
        object2 = com.transsion.baselib.report.launch.b.a.b();
        Object object3 = "subtitle_options_bg_opacity_progress";
        ((MMKV)object2).putInt((String)object3, n8);
        object2 = this.a.j;
        long l8 = n8;
        ((SecondariesSeekBar)object2).setProgress(l8);
        object2 = this.g;
        if (object2 != null) {
            float f11 = ((f)object2).c(n8);
            object = Float.valueOf(f11);
        } else {
            n8 = 0;
            float f10 = 0.0f;
            object = null;
        }
        if (object != null) {
            boolean bl2;
            float f11 = 255;
            f9 = ((Float)object).floatValue();
            int n9 = (int)(f11 *= f9);
            object3 = this.d;
            if (object3 != null) {
                ((SimpleSubtitleView)object3).setBgAlpha(n9);
            }
            if ((object3 = this.e) != null) {
                ((SimpleSubtitleView)object3).setBgAlpha(n9);
            }
            object3 = com.transsion.subtitle.a.a;
            String string2 = SubtitleOptionsView.class.getSimpleName();
            SimpleSubtitleView simpleSubtitleView = this.d;
            boolean bl3 = false;
            boolean bl4 = true;
            if (simpleSubtitleView != null) {
                bl2 = bl4;
            } else {
                bl2 = false;
                simpleSubtitleView = null;
            }
            SimpleSubtitleView simpleSubtitleView2 = this.e;
            if (simpleSubtitleView2 != null) {
                bl3 = bl4;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            string2 = " --> setBackgroundOpacityStyle() --> opacityPercent = ";
            stringBuilder.append(string2);
            stringBuilder.append(object);
            stringBuilder.append(" --> toInt = ");
            stringBuilder.append(n9);
            stringBuilder.append(" --> subtitleViewTop = ");
            stringBuilder.append(bl2);
            stringBuilder.append(" --> subtitleViewBottom = ");
            stringBuilder.append(bl3);
            object = stringBuilder.toString();
            ((a)object3).a((String)object);
        }
    }

    static /* synthetic */ void F(SubtitleOptionsView subtitleOptionsView, int n8, boolean bl, int n9, Object object) {
        if ((n9 &= 2) != 0) {
            bl = false;
        }
        subtitleOptionsView.E(n8, bl);
    }

    private final void G(String object, boolean bl) {
        boolean bl2;
        Object object2;
        int n8;
        Object object3 = this.g;
        Integer n9 = null;
        if (object3 != null) {
            n8 = ((f)object3).f((String)object);
            object3 = n8;
        } else {
            n8 = 0;
            object3 = null;
        }
        if (!bl) {
            object2 = this.a.u;
            Intrinsics.e(object3);
            n8 = (Integer)object3;
            ((RadioGroup)object2).check(n8);
        } else {
            this.k = object;
        }
        object2 = com.transsion.baselib.report.launch.b.a.b();
        object3 = "subtitle_options_font_color";
        ((MMKV)object2).putString((String)object3, (String)object);
        object2 = this.d;
        if (object2 != null) {
            object3 = this.g;
            if (object3 != null) {
                n8 = ((f)object3).d((String)object);
                object3 = n8;
            } else {
                n8 = 0;
                object3 = null;
            }
            Intrinsics.e(object3);
            n8 = (Integer)object3;
            ((TextView)object2).setTextColor(n8);
        }
        if ((object2 = this.e) != null) {
            object3 = this.g;
            if (object3 != null) {
                n8 = ((f)object3).d((String)object);
                n9 = n8;
            }
            Intrinsics.e(n9);
            n8 = n9;
            ((TextView)object2).setTextColor(n8);
        }
        if (!(bl2 = Intrinsics.c(object, object2 = "color_white"))) {
            object = this.a.F;
            bl = true;
            ((View)object).setSelected(bl);
        }
    }

    static /* synthetic */ void H(SubtitleOptionsView subtitleOptionsView, String string2, boolean bl, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = false;
        }
        subtitleOptionsView.G(string2, bl);
    }

    private final void I(int n8, boolean n9) {
        float f9;
        Object object;
        Object object2 = this.a.k;
        long l8 = n8;
        ((SecondariesSeekBar)object2).setProgress(l8);
        if (n9 == 0) {
            object = this.a.v;
            float f10 = n8;
            ((IndicatorSeekBar)object).setProgress(f10);
        } else {
            this.l = n8;
        }
        object = com.transsion.baselib.report.launch.b.a.b();
        object2 = "subtitle_options_font_size_progress";
        ((MMKV)object).putInt((String)object2, n8);
        object = this.g;
        if (object != null) {
            f9 = ((f)object).g(n8);
            object = Float.valueOf(f9);
        } else {
            n9 = 0;
            f9 = 0.0f;
            object = null;
        }
        Intrinsics.e(object);
        f9 = ((Float)object).floatValue();
        f9 = this.m(f9);
        object2 = this.d;
        if (object2 != null) {
            ((TextView)object2).setTextSize(f9);
        }
        if ((object2 = this.e) != null) {
            ((TextView)object2).setTextSize(f9);
        }
        n9 = 2;
        f9 = 2.8E-45f;
        if (n8 != n9) {
            BLTextView bLTextView = this.a.F;
            n9 = 1;
            f9 = Float.MIN_VALUE;
            ((View)bLTextView).setSelected(n9 != 0);
        }
    }

    static /* synthetic */ void J(SubtitleOptionsView subtitleOptionsView, int n8, boolean bl, int n9, Object object) {
        if ((n9 &= 2) != 0) {
            bl = false;
        }
        subtitleOptionsView.I(n8, bl);
    }

    private final void K(int n8, boolean n9, boolean bl) {
        f f9;
        LocalVideoUiType localVideoUiType = this.b;
        if (localVideoUiType != null && (f9 = this.g) != null) {
            ViewGroup viewGroup = this.f;
            f9.j(localVideoUiType, viewGroup, n8);
        }
        this.m = n8;
        if (n9 != 0 && bl) {
            MMKV mMKV = com.transsion.baselib.report.launch.b.a.b();
            String string2 = "subtitle_options_position";
            mMKV.putInt(string2, n8);
        }
        if (n8 != (n9 = 10)) {
            BLTextView bLTextView = this.a.F;
            n9 = 1;
            ((View)bLTextView).setSelected(n9 != 0);
        }
    }

    static /* synthetic */ void L(SubtitleOptionsView subtitleOptionsView, int n8, boolean bl, boolean bl2, int n9, Object object) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            bl = false;
        }
        if ((n9 &= 4) != 0) {
            bl2 = true;
        }
        subtitleOptionsView.K(n8, bl, bl2);
    }

    public static final /* synthetic */ void access$setBackgroundOpacityStyle(SubtitleOptionsView subtitleOptionsView, int n8, boolean bl) {
        subtitleOptionsView.E(n8, bl);
    }

    public static final /* synthetic */ void access$setFontSize(SubtitleOptionsView subtitleOptionsView, int n8, boolean bl) {
        subtitleOptionsView.I(n8, bl);
    }

    public static final /* synthetic */ void access$setPosition(SubtitleOptionsView subtitleOptionsView, int n8, boolean bl, boolean bl2) {
        subtitleOptionsView.K(n8, bl, bl2);
    }

    private static /* synthetic */ void getSubtitleViewContainer$annotations() {
    }

    public static /* synthetic */ void h(SubtitleOptionsView subtitleOptionsView, RadioGroup radioGroup, int n8) {
        SubtitleOptionsView.s(subtitleOptionsView, radioGroup, n8);
    }

    public static /* synthetic */ void i(SubtitleOptionsView subtitleOptionsView, RadioGroup radioGroup, int n8) {
        SubtitleOptionsView.p(subtitleOptionsView, radioGroup, n8);
    }

    public static /* synthetic */ void j(SubtitleOptionsView subtitleOptionsView, View view) {
        SubtitleOptionsView.t(subtitleOptionsView, view);
    }

    public static /* synthetic */ void k(SubtitleOptionsView subtitleOptionsView, SwitchButton switchButton, boolean bl) {
        SubtitleOptionsView.q(subtitleOptionsView, switchButton, bl);
    }

    public static /* synthetic */ void l(SubtitleOptionsView subtitleOptionsView, SwitchButton switchButton, boolean bl) {
        SubtitleOptionsView.r(subtitleOptionsView, switchButton, bl);
    }

    private final float m(float f9) {
        Object object = this.getContext();
        Object object2 = "getContext(...)";
        Intrinsics.g(object, object2);
        int n8 = com.transsion.baseui.util.b.a(object);
        n8 = n8 != 0 ? ((object = this.b) == (object2 = LocalVideoUiType.MIDDLE) ? 18 : 30) : ((object = this.b) == (object2 = LocalVideoUiType.MIDDLE) ? 12 : 20);
        return (float)n8 * f9;
    }

    private final void n() {
        int n8;
        boolean bl;
        boolean bl2;
        int n9;
        int bl3;
        com.transsion.baselib.report.launch.b b9 = com.transsion.baselib.report.launch.b.a;
        Object object = b9.b();
        String string2 = "subtitle_options_font_color";
        Object object2 = "color_white";
        if ((object = ((MMKV)object).getString(string2, (String)object2)) != null) {
            object2 = object;
        }
        this.k = object2;
        object = null;
        int n82 = 2;
        SubtitleOptionsView.H(this, (String)object2, false, n82, null);
        this.l = bl3 = b9.b().getInt("subtitle_options_font_size_progress", n82);
        SubtitleOptionsView.J(this, bl3, false, n82, null);
        this.m = n9 = b9.b().getInt("subtitle_options_position", 10);
        Object object3 = this.a.w;
        long l8 = n9;
        ((SecondariesSeekBar)object3).setProgress(l8);
        object2 = b9.b();
        boolean bl4 = true;
        this.n = bl2 = ((MMKV)object2).getBoolean("subtitle_options_shadow_enabled", bl4);
        SubtitleOptionsView.y(this, bl2, false, n82, null);
        this.o = bl = b9.b().getBoolean("subtitle_options_bg_enabled", false);
        object2 = b9.b();
        object3 = "subtitle_options_bg_color";
        Object object4 = "color_black";
        object2 = ((MMKV)object2).getString((String)object3, (String)object4);
        if (object2 != null) {
            object4 = object2;
        }
        this.p = object4;
        this.q = n8 = b9.b().getInt("subtitle_options_bg_opacity_progress", 3);
        boolean bl5 = this.o;
        SubtitleOptionsView.w(this, bl5, false, n82, null);
        boolean bl6 = this.u();
        object = com.transsion.subtitle.a.a;
        string2 = SubtitleOptionsView.class.getSimpleName();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append(" --> initData() --> isOptionsChanged = ");
        ((StringBuilder)object2).append(bl6);
        string2 = ((StringBuilder)object2).toString();
        ((a)object).a(string2);
        ((View)this.a.F).setSelected(bl6);
    }

    private final void o() {
        View view = this.a.u;
        Object object = new ju.a(this);
        ((RadioGroup)view).setOnCheckedChangeListener((RadioGroup.OnCheckedChangeListener)object);
        view = this.a.v;
        object = new SubtitleOptionsView$b(this);
        ((IndicatorSeekBar)view).setOnSeekChangeListener((com.warkiz.widget.e)object);
        view = this.a.w;
        object = new SubtitleOptionsView$c(this);
        ((SecondariesSeekBar)view).setOnSeekBarChangeListener((v)object);
        view = this.a.z;
        object = new ju.b(this);
        ((SwitchButton)view).setOnCheckedChangeListener((SwitchButton$d)object);
        view = this.a.y;
        object = new ju.c(this);
        ((SwitchButton)view).setOnCheckedChangeListener((SwitchButton$d)object);
        view = this.a.t;
        object = new d(this);
        ((RadioGroup)view).setOnCheckedChangeListener((RadioGroup.OnCheckedChangeListener)object);
        view = this.a.x;
        object = new SubtitleOptionsView$d(this);
        ((IndicatorSeekBar)view).setOnSeekChangeListener((com.warkiz.widget.e)object);
        view = this.a.F;
        object = new e(this);
        view.setOnClickListener((View.OnClickListener)object);
    }

    private static final void p(SubtitleOptionsView subtitleOptionsView, RadioGroup object, int n8) {
        object = subtitleOptionsView.g;
        object = object != null ? ((f)object).e(n8) : null;
        Intrinsics.e(object);
        subtitleOptionsView.G((String)object, true);
    }

    private static final void q(SubtitleOptionsView subtitleOptionsView, SwitchButton switchButton, boolean bl) {
        subtitleOptionsView.x(bl, true);
    }

    private static final void r(SubtitleOptionsView subtitleOptionsView, SwitchButton switchButton, boolean bl) {
        subtitleOptionsView.v(bl, true);
    }

    private final void reset() {
        int n8;
        Object object = "color_white";
        this.k = object;
        int n9 = 2;
        SubtitleOptionsView.H(this, (String)object, false, n9, null);
        this.l = n9;
        SubtitleOptionsView.J(this, n9, false, n9, null);
        this.m = 10;
        object = com.transsion.baselib.report.launch.b.a.b();
        int n10 = this.m;
        ((MMKV)object).putInt("subtitle_options_position", n10);
        int n11 = this.m;
        SubtitleOptionsView.L(this, n11, false, false, 6, null);
        object = this.a.w;
        long l8 = this.m;
        ((SecondariesSeekBar)object).setProgress(l8);
        this.n = n8 = 1;
        SubtitleOptionsView.y(this, n8 != 0, false, n9, null);
        this.o = false;
        SubtitleOptionsView.w(this, false, false, n9, null);
        this.p = object = "color_black";
        SubtitleOptionsView.D(this, (String)object, false, n9, null);
        this.q = n8 = 3;
        SubtitleOptionsView.F(this, n8, false, n9, null);
        ((View)this.a.F).setSelected(false);
        this.B();
    }

    private static final void s(SubtitleOptionsView subtitleOptionsView, RadioGroup object, int n8) {
        object = subtitleOptionsView.g;
        object = object != null ? ((f)object).a(n8) : null;
        Intrinsics.e(object);
        subtitleOptionsView.C((String)object, true);
    }

    private static final void t(SubtitleOptionsView subtitleOptionsView, View view) {
        boolean bl = view.isSelected();
        if (!bl) {
            return;
        }
        subtitleOptionsView.reset();
    }

    private final boolean u() {
        String string2;
        int n8;
        String string3 = this.k;
        String string4 = "color_white";
        int n9 = Intrinsics.c(string3, string4);
        int n10 = 1;
        if (n9 != 0 && (n9 = this.l) == (n8 = 2) && (n9 = (int)(this.n ? 1 : 0)) == n10 && (n9 = (int)(this.o ? 1 : 0)) == 0 && (n9 = (int)(Intrinsics.c(string3 = this.p, string2 = "color_black") ? 1 : 0)) != 0 && (n9 = this.q) == (n8 = 3) && (n9 = this.m) == (n8 = 10)) {
            n10 = 0;
            string4 = null;
        }
        return n10 != 0;
    }

    /*
     * WARNING - void declaration
     */
    private final void v(boolean bl, boolean bl2) {
        View view;
        void var2_3;
        if (var2_3 == false) {
            view = this.a.y;
            ((SwitchButton)view).setChecked(bl);
        } else {
            this.o = bl;
        }
        com.transsion.baselib.report.launch.b.a.b().putBoolean("subtitle_options_bg_enabled", bl);
        view = this.a.b;
        Intrinsics.g(view, "groupBackground");
        int n8 = bl ? 0 : 8;
        view.setVisibility(n8);
        if (bl) {
            Object object = this.d;
            if (object != null) {
                ((SimpleSubtitleView)object).openBg();
            }
            if ((object = this.e) != null) {
                ((SimpleSubtitleView)object).openBg();
            }
            object = this.a.F;
            boolean bl3 = true;
            ((View)object).setSelected(bl3);
            object = this.d;
            if (object != null) {
                int n9 = this.i;
                ((SimpleSubtitleView)object).setBgdRadius(n9);
            }
            if ((object = this.e) != null) {
                int n10 = this.i;
                ((SimpleSubtitleView)object).setBgdRadius(n10);
            }
            object = this.p;
            int n11 = 2;
            n8 = 0;
            SubtitleOptionsView.D(this, (String)object, false, n11, null);
            int n12 = this.q;
            SubtitleOptionsView.F(this, n12, false, n11, null);
        } else {
            SimpleSubtitleView simpleSubtitleView = this.d;
            if (simpleSubtitleView != null) {
                simpleSubtitleView.closeBg();
            }
            if ((simpleSubtitleView = this.e) != null) {
                simpleSubtitleView.closeBg();
            }
        }
    }

    static /* synthetic */ void w(SubtitleOptionsView subtitleOptionsView, boolean bl, boolean bl2, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl2 = false;
        }
        subtitleOptionsView.v(bl, bl2);
    }

    private final void x(boolean bl, boolean bl2) {
        Object object;
        if (!bl2) {
            object = this.a.z;
            ((SwitchButton)object).setChecked(bl);
        } else {
            this.n = bl;
        }
        object = com.transsion.baselib.report.launch.b.a.b();
        String string2 = "subtitle_options_shadow_enabled";
        ((MMKV)object).putBoolean(string2, bl);
        if (bl) {
            int n8;
            int n9;
            Context context;
            object = this.d;
            float f9 = 2.0f;
            float f10 = 3.0f;
            float f11 = 1.0f;
            if (object != null) {
                context = this.getContext();
                n9 = R$color.black_90;
                n8 = androidx.core.content.b.getColor(context, n9);
                ((TextView)object).setShadowLayer(f11, f10, f9, n8);
            }
            if ((object = this.e) != null) {
                context = this.getContext();
                n9 = R$color.black_90;
                n8 = androidx.core.content.b.getColor(context, n9);
                ((TextView)object).setShadowLayer(f11, f10, f9, n8);
            }
        } else {
            object = this.d;
            float f12 = 0.0f;
            string2 = null;
            float f13 = 0.0f;
            if (object != null) {
                ((TextView)object).setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            }
            if ((object = this.e) != null) {
                ((TextView)object).setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            }
        }
        if (!bl) {
            BLTextView bLTextView = this.a.F;
            bl2 = true;
            ((View)bLTextView).setSelected(bl2);
        }
    }

    static /* synthetic */ void y(SubtitleOptionsView subtitleOptionsView, boolean bl, boolean bl2, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl2 = false;
        }
        subtitleOptionsView.x(bl, bl2);
    }

    private final void z() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put("behavior", "enter");
        hj.i i8 = hj.i.a;
        String string2 = this.h;
        i8.s(string2, "subtitle_options", linkedHashMap);
    }

    public final void addSubtitleOptions() {
        this.z();
    }

    public final void initOptions(LocalVideoUiType localVideoUiType, Integer n8, SimpleSubtitleView simpleSubtitleView, SimpleSubtitleView simpleSubtitleView2, ViewGroup viewGroup, String string2, f f9) {
        int n9;
        this.b = localVideoUiType;
        if (n8 != null) {
            n9 = n8;
        } else {
            n9 = 0;
            localVideoUiType = null;
        }
        this.c = n9;
        this.d = simpleSubtitleView;
        this.e = simpleSubtitleView2;
        this.f = viewGroup;
        if (string2 != null) {
            this.h = string2;
        }
        this.g = f9;
        this.n();
    }

    public final void removeSubtitleOptions() {
        this.A();
        boolean bl = this.r;
        if (bl) {
            SimpleSubtitleView simpleSubtitleView = this.d;
            if (simpleSubtitleView != null) {
                jg.c.h(simpleSubtitleView);
            }
            if ((simpleSubtitleView = this.e) != null) {
                jg.c.h(simpleSubtitleView);
            }
            simpleSubtitleView = this.d;
            String string2 = "";
            if (simpleSubtitleView != null) {
                simpleSubtitleView.setText(string2);
            }
            if ((simpleSubtitleView = this.e) != null) {
                simpleSubtitleView.setText(string2);
            }
        }
    }
}

