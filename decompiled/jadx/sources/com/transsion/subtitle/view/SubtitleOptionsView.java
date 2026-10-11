package com.transsion.subtitle.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.a0;
import com.tn.lib.view.SecondariesSeekBar;
import com.tn.lib.view.SwitchButton;
import com.tn.lib.view.v;
import com.tn.lib.widget.R$color;
import com.transsion.subtitle.helper.LocalVideoUiType;
import com.transsion.subtitle.helper.f;
import com.warkiz.widget.IndicatorSeekBar;
import fu.i;
import java.util.LinkedHashMap;
import ju.e;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;

@SourceDebugExtension
@SuppressLint({"ViewConstructor"})
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 h2\u00020\u0001:\u0001CB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ!\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\u001b\u001a\u00020\u00122\b\b\u0002\u0010\u001c\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010!\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00122\b\b\u0002\u0010 \u001a\u00020\u0012H\u0002¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u00122\b\b\u0002\u0010 \u001a\u00020\u0012H\u0002¢\u0006\u0004\b$\u0010\"J!\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b&\u0010\u0015J!\u0010(\u001a\u00020\f2\u0006\u0010'\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b(\u0010\u0019J\u000f\u0010)\u001a\u00020\fH\u0002¢\u0006\u0004\b)\u0010\u000eJ\u000f\u0010*\u001a\u00020\u0012H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\fH\u0002¢\u0006\u0004\b0\u0010\u000eJ\u000f\u00101\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u0010\u000eJ\u000f\u00102\u001a\u00020\fH\u0002¢\u0006\u0004\b2\u0010\u000eJS\u0010>\u001a\u00020\f2\b\u00104\u001a\u0004\u0018\u0001032\b\u00105\u001a\u0004\u0018\u00010\u00062\b\u00107\u001a\u0004\u0018\u0001062\b\u00108\u001a\u0004\u0018\u0001062\b\u0010:\u001a\u0004\u0018\u0001092\b\u0010;\u001a\u0004\u0018\u00010\u00102\b\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\f¢\u0006\u0004\b@\u0010\u000eJ\r\u0010A\u001a\u00020\f¢\u0006\u0004\bA\u0010\u000eR\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u00105\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010\u0018R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u00108\u001a\u0004\u0018\u0001068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010JR\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010;\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010S\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\bR\u0010\u0018R\u0014\u0010U\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\bT\u0010\u0018R\u0016\u0010W\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u0010QR\u0016\u0010Y\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010\u0018R\u0016\u0010Z\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010\u0018R\u0016\u0010\\\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010[R\u0016\u0010]\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010[R\u0016\u0010_\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010QR\u0016\u0010a\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u0010\u0018R\u0016\u0010c\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bb\u0010[R\u001e\u0010e\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u000e¢\u0006\f\n\u0004\be\u0010f\u0012\u0004\bg\u0010\u000e¨\u0006i"}, d2 = {"Lcom/transsion/subtitle/view/SubtitleOptionsView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "o", "()V", "n", "", "fontColorType", "", "fromRadioGroup", "G", "(Ljava/lang/String;Z)V", "fontSizeProgress", "fromSeekBar", "I", "(IZ)V", "percent", "fromSeekbar", "isSeekbarStopTouch", "K", "(IZZ)V", "openShadow", "fromSwitchButton", "x", "(ZZ)V", "openBackground", "v", "bgColorType", "C", "opacityProgress", "E", "reset", "u", "()Z", "", "fontSizePercent", "m", "(F)F", "z", "A", "B", "Lcom/transsion/subtitle/helper/LocalVideoUiType;", "layerType", "playerContainerHeight", "Lcom/avery/subtitle/widget/SimpleSubtitleView;", "subtitleViewTop", "subtitleViewBottom", "Landroid/view/ViewGroup;", "subtitleViewGroup", "pageName", "Lcom/transsion/subtitle/helper/f;", "optionsHelper", "initOptions", "(Lcom/transsion/subtitle/helper/LocalVideoUiType;Ljava/lang/Integer;Lcom/avery/subtitle/widget/SimpleSubtitleView;Lcom/avery/subtitle/widget/SimpleSubtitleView;Landroid/view/ViewGroup;Ljava/lang/String;Lcom/transsion/subtitle/helper/f;)V", "addSubtitleOptions", "removeSubtitleOptions", "Lfu/i;", "a", "Lfu/i;", "optionsViewBinding", "b", "Lcom/transsion/subtitle/helper/LocalVideoUiType;", "c", "d", "Lcom/avery/subtitle/widget/SimpleSubtitleView;", "e", "f", "Landroid/view/ViewGroup;", "g", "Lcom/transsion/subtitle/helper/f;", "h", "Ljava/lang/String;", "i", "dp4", "j", "subtitleViewBaseHeight", "k", "curFontColorType", "l", "curFontSizeProgress", "curPositionPercent", "Z", "curOpenShadow", "curOpenBackground", "p", "curBackgroundColorType", "q", "curBackgroundOpacityProgress", "r", "isSetPreviewText", "Landroid/widget/FrameLayout;", "subtitleViewContainer", "Landroid/widget/FrameLayout;", "getSubtitleViewContainer$annotations", "Companion", "VideoSubtitle_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SubtitleOptionsView extends ConstraintLayout {
    public static final a Companion = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private i f67084a;

    /* renamed from: b  reason: collision with root package name */
    private LocalVideoUiType f67085b;

    /* renamed from: c  reason: collision with root package name */
    private int f67086c;

    /* renamed from: d  reason: collision with root package name */
    private SimpleSubtitleView f67087d;

    /* renamed from: e  reason: collision with root package name */
    private SimpleSubtitleView f67088e;

    /* renamed from: f  reason: collision with root package name */
    private ViewGroup f67089f;

    /* renamed from: g  reason: collision with root package name */
    private f f67090g;

    /* renamed from: h  reason: collision with root package name */
    private String f67091h;

    /* renamed from: i  reason: collision with root package name */
    private final int f67092i;

    /* renamed from: j  reason: collision with root package name */
    private final int f67093j;

    /* renamed from: k  reason: collision with root package name */
    private String f67094k;

    /* renamed from: l  reason: collision with root package name */
    private int f67095l;

    /* renamed from: m  reason: collision with root package name */
    private int f67096m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f67097n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f67098o;

    /* renamed from: p  reason: collision with root package name */
    private String f67099p;

    /* renamed from: q  reason: collision with root package name */
    private int f67100q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f67101r;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class c implements v {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SubtitleOptionsView f67103a;

        c(SubtitleOptionsView subtitleOptionsView) {
            this.f67103a = subtitleOptionsView;
        }

        public void a(SecondariesSeekBar secondariesSeekBar) {
            Intrinsics.h(secondariesSeekBar, "seekBar");
            this.f67103a.K((int) secondariesSeekBar.getProgress(), true, true);
        }

        public void b(SecondariesSeekBar secondariesSeekBar, long j11, boolean z10) {
            Intrinsics.h(secondariesSeekBar, "seekBar");
            this.f67103a.K((int) j11, true, false);
        }

        public void c(SecondariesSeekBar secondariesSeekBar) {
            Intrinsics.h(secondariesSeekBar, "seekBar");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SubtitleOptionsView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        i b11 = i.b(LayoutInflater.from(context), this);
        Intrinsics.g(b11, "inflate(...)");
        this.f67084a = b11;
        this.f67091h = "local_video_detail";
        this.f67092i = a0.a(4.0f);
        this.f67093j = a0.a(66.0f);
        this.f67094k = "color_white";
        this.f67095l = 2;
        this.f67096m = 10;
        this.f67097n = true;
        this.f67099p = "color_black";
        this.f67100q = 3;
        o();
    }

    private final void A() {
        Float f11;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("behavior", "leave");
        linkedHashMap.put("font_color", this.f67094k);
        f fVar = this.f67090g;
        Float f12 = null;
        if (fVar != null) {
            f11 = Float.valueOf(fVar.g(this.f67095l));
        } else {
            f11 = null;
        }
        linkedHashMap.put("font_size", String.valueOf(f11));
        linkedHashMap.put("position_bottom_percent", String.valueOf(this.f67096m));
        linkedHashMap.put("shadow", String.valueOf(this.f67097n));
        linkedHashMap.put("open_bg", String.valueOf(this.f67098o));
        if (this.f67098o) {
            linkedHashMap.put("bg_color", this.f67099p);
            f fVar2 = this.f67090g;
            if (fVar2 != null) {
                f12 = Float.valueOf(fVar2.c(this.f67100q));
            }
            linkedHashMap.put("bg_opacity", String.valueOf(f12));
        }
        hj.i.f61672a.s(this.f67091h, "subtitle_options", linkedHashMap);
    }

    private final void B() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("behavior", "reset");
        hj.i.f61672a.s(this.f67091h, "subtitle_options", linkedHashMap);
    }

    private final void C(String str, boolean z10) {
        Integer num;
        Integer num2 = null;
        if (!z10) {
            f fVar = this.f67090g;
            if (fVar != null) {
                num = Integer.valueOf(fVar.b(str));
            } else {
                num = null;
            }
            RadioGroup radioGroup = this.f67084a.f73160t;
            Intrinsics.e(num);
            radioGroup.check(num.intValue());
        } else {
            this.f67099p = str;
        }
        com.transsion.baselib.report.launch.b.f1681a.b().putString("subtitle_options_bg_color", str);
        a.C0299a.f(lg.a.f27369a, "SubtitleOptionsView", "setBackgroundColorStyle = " + str, false, 4, (Object) null);
        f fVar2 = this.f67090g;
        if (fVar2 != null) {
            num2 = Integer.valueOf(fVar2.d(str));
        }
        SimpleSubtitleView simpleSubtitleView = this.f67087d;
        if (simpleSubtitleView != null) {
            Intrinsics.e(num2);
            simpleSubtitleView.setBgColor(num2.intValue());
        }
        SimpleSubtitleView simpleSubtitleView2 = this.f67088e;
        if (simpleSubtitleView2 != null) {
            Intrinsics.e(num2);
            simpleSubtitleView2.setBgColor(num2.intValue());
        }
    }

    static /* synthetic */ void D(SubtitleOptionsView subtitleOptionsView, String str, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        subtitleOptionsView.C(str, z10);
    }

    /* access modifiers changed from: private */
    public final void E(int i11, boolean z10) {
        Float f11;
        boolean z11;
        if (!z10) {
            this.f67084a.f73164x.setProgress((float) i11);
        } else {
            this.f67100q = i11;
        }
        com.transsion.baselib.report.launch.b.f1681a.b().putInt("subtitle_options_bg_opacity_progress", i11);
        this.f67084a.f73150j.setProgress((long) i11);
        f fVar = this.f67090g;
        if (fVar != null) {
            f11 = Float.valueOf(fVar.c(i11));
        } else {
            f11 = null;
        }
        if (f11 != null) {
            int floatValue = (int) (((float) 255) * f11.floatValue());
            SimpleSubtitleView simpleSubtitleView = this.f67087d;
            if (simpleSubtitleView != null) {
                simpleSubtitleView.setBgAlpha(floatValue);
            }
            SimpleSubtitleView simpleSubtitleView2 = this.f67088e;
            if (simpleSubtitleView2 != null) {
                simpleSubtitleView2.setBgAlpha(floatValue);
            }
            com.transsion.subtitle.a aVar = com.transsion.subtitle.a.f66886a;
            String simpleName = SubtitleOptionsView.class.getSimpleName();
            boolean z12 = false;
            if (this.f67087d != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (this.f67088e != null) {
                z12 = true;
            }
            aVar.a(simpleName + " --> setBackgroundOpacityStyle() --> opacityPercent = " + f11 + " --> toInt = " + floatValue + " --> subtitleViewTop = " + z11 + " --> subtitleViewBottom = " + z12);
        }
    }

    static /* synthetic */ void F(SubtitleOptionsView subtitleOptionsView, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z10 = false;
        }
        subtitleOptionsView.E(i11, z10);
    }

    private final void G(String str, boolean z10) {
        Integer num;
        Integer num2;
        f fVar = this.f67090g;
        Integer num3 = null;
        if (fVar != null) {
            num = Integer.valueOf(fVar.f(str));
        } else {
            num = null;
        }
        if (!z10) {
            RadioGroup radioGroup = this.f67084a.f73161u;
            Intrinsics.e(num);
            radioGroup.check(num.intValue());
        } else {
            this.f67094k = str;
        }
        com.transsion.baselib.report.launch.b.f1681a.b().putString("subtitle_options_font_color", str);
        SimpleSubtitleView simpleSubtitleView = this.f67087d;
        if (simpleSubtitleView != null) {
            f fVar2 = this.f67090g;
            if (fVar2 != null) {
                num2 = Integer.valueOf(fVar2.d(str));
            } else {
                num2 = null;
            }
            Intrinsics.e(num2);
            simpleSubtitleView.setTextColor(num2.intValue());
        }
        SimpleSubtitleView simpleSubtitleView2 = this.f67088e;
        if (simpleSubtitleView2 != null) {
            f fVar3 = this.f67090g;
            if (fVar3 != null) {
                num3 = Integer.valueOf(fVar3.d(str));
            }
            Intrinsics.e(num3);
            simpleSubtitleView2.setTextColor(num3.intValue());
        }
        if (!Intrinsics.c(str, "color_white")) {
            this.f67084a.F.setSelected(true);
        }
    }

    static /* synthetic */ void H(SubtitleOptionsView subtitleOptionsView, String str, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        subtitleOptionsView.G(str, z10);
    }

    /* access modifiers changed from: private */
    public final void I(int i11, boolean z10) {
        Float f11;
        this.f67084a.f73151k.setProgress((long) i11);
        if (!z10) {
            this.f67084a.f73162v.setProgress((float) i11);
        } else {
            this.f67095l = i11;
        }
        com.transsion.baselib.report.launch.b.f1681a.b().putInt("subtitle_options_font_size_progress", i11);
        f fVar = this.f67090g;
        if (fVar != null) {
            f11 = Float.valueOf(fVar.g(i11));
        } else {
            f11 = null;
        }
        Intrinsics.e(f11);
        float m11 = m(f11.floatValue());
        SimpleSubtitleView simpleSubtitleView = this.f67087d;
        if (simpleSubtitleView != null) {
            simpleSubtitleView.setTextSize(m11);
        }
        SimpleSubtitleView simpleSubtitleView2 = this.f67088e;
        if (simpleSubtitleView2 != null) {
            simpleSubtitleView2.setTextSize(m11);
        }
        if (i11 != 2) {
            this.f67084a.F.setSelected(true);
        }
    }

    static /* synthetic */ void J(SubtitleOptionsView subtitleOptionsView, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z10 = false;
        }
        subtitleOptionsView.I(i11, z10);
    }

    /* access modifiers changed from: private */
    public final void K(int i11, boolean z10, boolean z11) {
        f fVar;
        LocalVideoUiType localVideoUiType = this.f67085b;
        if (!(localVideoUiType == null || (fVar = this.f67090g) == null)) {
            fVar.j(localVideoUiType, this.f67089f, i11);
        }
        this.f67096m = i11;
        if (z10 && z11) {
            com.transsion.baselib.report.launch.b.f1681a.b().putInt("subtitle_options_position", i11);
        }
        if (i11 != 10) {
            this.f67084a.F.setSelected(true);
        }
    }

    static /* synthetic */ void L(SubtitleOptionsView subtitleOptionsView, int i11, boolean z10, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z10 = false;
        }
        if ((i12 & 4) != 0) {
            z11 = true;
        }
        subtitleOptionsView.K(i11, z10, z11);
    }

    private final float m(float f11) {
        int i11;
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        if (com.transsion.baseui.util.b.a(context)) {
            if (this.f67085b == LocalVideoUiType.MIDDLE) {
                i11 = 18;
            } else {
                i11 = 30;
            }
        } else if (this.f67085b == LocalVideoUiType.MIDDLE) {
            i11 = 12;
        } else {
            i11 = 20;
        }
        return ((float) i11) * f11;
    }

    private final void n() {
        com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
        String str = "color_white";
        String string = bVar.b().getString("subtitle_options_font_color", str);
        if (string != null) {
            str = string;
        }
        this.f67094k = str;
        H(this, str, false, 2, (Object) null);
        int i11 = bVar.b().getInt("subtitle_options_font_size_progress", 2);
        this.f67095l = i11;
        J(this, i11, false, 2, (Object) null);
        int i12 = bVar.b().getInt("subtitle_options_position", 10);
        this.f67096m = i12;
        this.f67084a.f73163w.setProgress((long) i12);
        boolean z10 = bVar.b().getBoolean("subtitle_options_shadow_enabled", true);
        this.f67097n = z10;
        y(this, z10, false, 2, (Object) null);
        this.f67098o = bVar.b().getBoolean("subtitle_options_bg_enabled", false);
        String str2 = "color_black";
        String string2 = bVar.b().getString("subtitle_options_bg_color", str2);
        if (string2 != null) {
            str2 = string2;
        }
        this.f67099p = str2;
        this.f67100q = bVar.b().getInt("subtitle_options_bg_opacity_progress", 3);
        w(this, this.f67098o, false, 2, (Object) null);
        boolean u11 = u();
        com.transsion.subtitle.a aVar = com.transsion.subtitle.a.f66886a;
        String simpleName = SubtitleOptionsView.class.getSimpleName();
        aVar.a(simpleName + " --> initData() --> isOptionsChanged = " + u11);
        this.f67084a.F.setSelected(u11);
    }

    private final void o() {
        this.f67084a.f73161u.setOnCheckedChangeListener(new ju.a(this));
        this.f67084a.f73162v.setOnSeekChangeListener(new b(this));
        this.f67084a.f73163w.setOnSeekBarChangeListener(new c(this));
        this.f67084a.f73166z.setOnCheckedChangeListener(new ju.b(this));
        this.f67084a.f73165y.setOnCheckedChangeListener(new ju.c(this));
        this.f67084a.f73160t.setOnCheckedChangeListener(new ju.d(this));
        this.f67084a.f73164x.setOnSeekChangeListener(new d(this));
        this.f67084a.F.setOnClickListener(new e(this));
    }

    /* access modifiers changed from: private */
    public static final void p(SubtitleOptionsView subtitleOptionsView, RadioGroup radioGroup, int i11) {
        String str;
        f fVar = subtitleOptionsView.f67090g;
        if (fVar != null) {
            str = fVar.e(i11);
        } else {
            str = null;
        }
        Intrinsics.e(str);
        subtitleOptionsView.G(str, true);
    }

    /* access modifiers changed from: private */
    public static final void q(SubtitleOptionsView subtitleOptionsView, SwitchButton switchButton, boolean z10) {
        subtitleOptionsView.x(z10, true);
    }

    /* access modifiers changed from: private */
    public static final void r(SubtitleOptionsView subtitleOptionsView, SwitchButton switchButton, boolean z10) {
        subtitleOptionsView.v(z10, true);
    }

    private final void reset() {
        this.f67094k = "color_white";
        H(this, "color_white", false, 2, (Object) null);
        this.f67095l = 2;
        J(this, 2, false, 2, (Object) null);
        this.f67096m = 10;
        com.transsion.baselib.report.launch.b.f1681a.b().putInt("subtitle_options_position", this.f67096m);
        L(this, this.f67096m, false, false, 6, (Object) null);
        this.f67084a.f73163w.setProgress((long) this.f67096m);
        this.f67097n = true;
        y(this, true, false, 2, (Object) null);
        this.f67098o = false;
        w(this, false, false, 2, (Object) null);
        this.f67099p = "color_black";
        D(this, "color_black", false, 2, (Object) null);
        this.f67100q = 3;
        F(this, 3, false, 2, (Object) null);
        this.f67084a.F.setSelected(false);
        B();
    }

    /* access modifiers changed from: private */
    public static final void s(SubtitleOptionsView subtitleOptionsView, RadioGroup radioGroup, int i11) {
        String str;
        f fVar = subtitleOptionsView.f67090g;
        if (fVar != null) {
            str = fVar.a(i11);
        } else {
            str = null;
        }
        Intrinsics.e(str);
        subtitleOptionsView.C(str, true);
    }

    /* access modifiers changed from: private */
    public static final void t(SubtitleOptionsView subtitleOptionsView, View view) {
        if (view.isSelected()) {
            subtitleOptionsView.reset();
        }
    }

    private final boolean u() {
        if (Intrinsics.c(this.f67094k, "color_white") && this.f67095l == 2 && this.f67097n && !this.f67098o && Intrinsics.c(this.f67099p, "color_black") && this.f67100q == 3 && this.f67096m == 10) {
            return false;
        }
        return true;
    }

    private final void v(boolean z10, boolean z11) {
        int i11;
        if (!z11) {
            this.f67084a.f73165y.setChecked(z10);
        } else {
            this.f67098o = z10;
        }
        com.transsion.baselib.report.launch.b.f1681a.b().putBoolean("subtitle_options_bg_enabled", z10);
        Group group = this.f67084a.f73142b;
        Intrinsics.g(group, "groupBackground");
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        group.setVisibility(i11);
        if (z10) {
            SimpleSubtitleView simpleSubtitleView = this.f67087d;
            if (simpleSubtitleView != null) {
                simpleSubtitleView.openBg();
            }
            SimpleSubtitleView simpleSubtitleView2 = this.f67088e;
            if (simpleSubtitleView2 != null) {
                simpleSubtitleView2.openBg();
            }
            this.f67084a.F.setSelected(true);
            SimpleSubtitleView simpleSubtitleView3 = this.f67087d;
            if (simpleSubtitleView3 != null) {
                simpleSubtitleView3.setBgdRadius(this.f67092i);
            }
            SimpleSubtitleView simpleSubtitleView4 = this.f67088e;
            if (simpleSubtitleView4 != null) {
                simpleSubtitleView4.setBgdRadius(this.f67092i);
            }
            D(this, this.f67099p, false, 2, (Object) null);
            F(this, this.f67100q, false, 2, (Object) null);
            return;
        }
        SimpleSubtitleView simpleSubtitleView5 = this.f67087d;
        if (simpleSubtitleView5 != null) {
            simpleSubtitleView5.closeBg();
        }
        SimpleSubtitleView simpleSubtitleView6 = this.f67088e;
        if (simpleSubtitleView6 != null) {
            simpleSubtitleView6.closeBg();
        }
    }

    static /* synthetic */ void w(SubtitleOptionsView subtitleOptionsView, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        subtitleOptionsView.v(z10, z11);
    }

    private final void x(boolean z10, boolean z11) {
        if (!z11) {
            this.f67084a.f73166z.setChecked(z10);
        } else {
            this.f67097n = z10;
        }
        com.transsion.baselib.report.launch.b.f1681a.b().putBoolean("subtitle_options_shadow_enabled", z10);
        if (z10) {
            SimpleSubtitleView simpleSubtitleView = this.f67087d;
            if (simpleSubtitleView != null) {
                simpleSubtitleView.setShadowLayer(1.0f, 3.0f, 2.0f, androidx.core.content.b.getColor(getContext(), R$color.black_90));
            }
            SimpleSubtitleView simpleSubtitleView2 = this.f67088e;
            if (simpleSubtitleView2 != null) {
                simpleSubtitleView2.setShadowLayer(1.0f, 3.0f, 2.0f, androidx.core.content.b.getColor(getContext(), R$color.black_90));
            }
        } else {
            SimpleSubtitleView simpleSubtitleView3 = this.f67087d;
            if (simpleSubtitleView3 != null) {
                simpleSubtitleView3.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            }
            SimpleSubtitleView simpleSubtitleView4 = this.f67088e;
            if (simpleSubtitleView4 != null) {
                simpleSubtitleView4.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            }
        }
        if (!z10) {
            this.f67084a.F.setSelected(true);
        }
    }

    static /* synthetic */ void y(SubtitleOptionsView subtitleOptionsView, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        subtitleOptionsView.x(z10, z11);
    }

    private final void z() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("behavior", "enter");
        hj.i.f61672a.s(this.f67091h, "subtitle_options", linkedHashMap);
    }

    public final void addSubtitleOptions() {
        z();
    }

    public final void initOptions(LocalVideoUiType localVideoUiType, Integer num, SimpleSubtitleView simpleSubtitleView, SimpleSubtitleView simpleSubtitleView2, ViewGroup viewGroup, String str, f fVar) {
        int i11;
        this.f67085b = localVideoUiType;
        if (num != null) {
            i11 = num.intValue();
        } else {
            i11 = 0;
        }
        this.f67086c = i11;
        this.f67087d = simpleSubtitleView;
        this.f67088e = simpleSubtitleView2;
        this.f67089f = viewGroup;
        if (str != null) {
            this.f67091h = str;
        }
        this.f67090g = fVar;
        n();
    }

    public final void removeSubtitleOptions() {
        A();
        if (this.f67101r) {
            SimpleSubtitleView simpleSubtitleView = this.f67087d;
            if (simpleSubtitleView != null) {
                jg.c.h(simpleSubtitleView);
            }
            SimpleSubtitleView simpleSubtitleView2 = this.f67088e;
            if (simpleSubtitleView2 != null) {
                jg.c.h(simpleSubtitleView2);
            }
            SimpleSubtitleView simpleSubtitleView3 = this.f67087d;
            if (simpleSubtitleView3 != null) {
                simpleSubtitleView3.setText("");
            }
            SimpleSubtitleView simpleSubtitleView4 = this.f67088e;
            if (simpleSubtitleView4 != null) {
                simpleSubtitleView4.setText("");
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public SubtitleOptionsView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public SubtitleOptionsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    @Deprecated
    private static /* synthetic */ void getSubtitleViewContainer$annotations() {
    }

    /* compiled from: source */
    public static final class b implements com.warkiz.widget.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SubtitleOptionsView f67102a;

        b(SubtitleOptionsView subtitleOptionsView) {
            this.f67102a = subtitleOptionsView;
        }

        public void b(IndicatorSeekBar indicatorSeekBar) {
            int i11;
            if (indicatorSeekBar != null) {
                i11 = indicatorSeekBar.getProgress();
            } else {
                i11 = 0;
            }
            this.f67102a.I(i11, true);
        }

        public void c(com.warkiz.widget.f fVar) {
            int i11;
            if (fVar != null) {
                i11 = fVar.f72738b;
            } else {
                i11 = 0;
            }
            this.f67102a.I(i11, true);
        }

        public void a(IndicatorSeekBar indicatorSeekBar) {
        }
    }

    /* compiled from: source */
    public static final class d implements com.warkiz.widget.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SubtitleOptionsView f67104a;

        d(SubtitleOptionsView subtitleOptionsView) {
            this.f67104a = subtitleOptionsView;
        }

        public void b(IndicatorSeekBar indicatorSeekBar) {
            int i11;
            if (indicatorSeekBar != null) {
                i11 = indicatorSeekBar.getProgress();
            } else {
                i11 = 0;
            }
            this.f67104a.E(i11, true);
        }

        public void c(com.warkiz.widget.f fVar) {
            int i11;
            if (fVar != null) {
                i11 = fVar.f72738b;
            } else {
                i11 = 0;
            }
            this.f67104a.E(i11, true);
        }

        public void a(IndicatorSeekBar indicatorSeekBar) {
        }
    }
}
