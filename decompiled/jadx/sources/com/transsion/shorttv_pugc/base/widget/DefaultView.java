package com.transsion.shorttv_pugc.base.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.blankj.utilcode.util.a0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import ct.b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0002[\\B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\fB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\rB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000eJA\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00152\b\b\u0001\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001aJ\u0015\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\u001aJ\u0017\u0010#\u001a\u00020\u00152\b\b\u0001\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b#\u0010\u001aJ\u0015\u0010$\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b$\u0010 J\u0015\u0010'\u001a\u00020\u00152\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00152\b\b\u0001\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b)\u0010\u001aJ\u0015\u0010*\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b*\u0010\u001aJ\u0015\u0010+\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b+\u0010 J\u0017\u0010.\u001a\u00020\u00152\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b0\u0010\u001aJ\u0015\u00101\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b1\u0010\u001aJ\u0017\u00104\u001a\u00020\u00152\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b4\u00105J\u0015\u00106\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b6\u0010\u001aJ\u0015\u00107\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b7\u0010 J\u0017\u00108\u001a\u00020\u00152\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b8\u0010/J\u0015\u00109\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b9\u0010\u001aJ\u0015\u0010:\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b:\u0010\u001aJ\u0017\u0010;\u001a\u00020\u00152\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b;\u00105J\u0015\u0010<\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b<\u0010 J\u0017\u0010=\u001a\u00020\u00152\b\b\u0001\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b=\u0010\u001aJ\u0015\u0010>\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b>\u0010\u001aJ\u0017\u0010?\u001a\u00020\u00152\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b?\u00105J\u0015\u0010B\u001a\u00020\u00152\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010M\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010JR\u0018\u0010O\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010JR\u0018\u0010Q\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010JR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010W\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u0010JR\u0018\u0010Z\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006]"}, d2 = {"Lcom/transsion/shorttv_pugc/base/widget/DefaultView;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "Lcom/transsion/shorttv_pugc/base/widget/DefaultView$ModelStyle;", "modelStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;ILcom/transsion/shorttv_pugc/base/widget/DefaultView$ModelStyle;)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Lcom/transsion/shorttv_pugc/base/widget/DefaultView$ModelStyle;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/transsion/shorttv_pugc/base/widget/DefaultView$ModelStyle;)V", "", "showImage", "showTitle", "showBtn", "showDesc", "showTip", "", "j", "(ZZZZZ)V", "resId", "setDefaultImage", "(I)V", "visibility", "setDefaultImageViewVisibility", "", "text", "setTitleText", "(Ljava/lang/CharSequence;)V", "setTitleViewVisibility", "color", "setTitleTextColor", "setDescText", "", "size", "setDescTextSize", "(F)V", "setDescTextColor", "setDescViewVisibility", "setBtnText", "Landroid/graphics/drawable/Drawable;", "background", "setBtnBg", "(Landroid/graphics/drawable/Drawable;)V", "setBtnTextColor", "setBtnVisibility", "Landroid/view/View$OnClickListener;", "onClickListener", "setBtnClickListener", "(Landroid/view/View$OnClickListener;)V", "setBtnLayoutVisibility", "setLeftBtnText", "setLeftBtnBg", "setLeftBtnTextColor", "setLeftBtnVisibility", "setLeftBtnClickListener", "setTipOperationText", "setTipTextColor", "setTipOperationVisibility", "setTipOperationClickListener", "Lcom/transsion/shorttv_pugc/base/widget/DefaultView$DefaultViewStyle;", "style", "setStyle", "(Lcom/transsion/shorttv_pugc/base/widget/DefaultView$DefaultViewStyle;)V", "Lcom/transsion/shorttv_pugc/base/widget/TRImageView;", "a", "Lcom/transsion/shorttv_pugc/base/widget/TRImageView;", "defaultImageView", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "tvTitle", "c", "tvDesc", "d", "btnLeft", "e", "btnRight", "Landroid/widget/LinearLayout;", "f", "Landroid/widget/LinearLayout;", "btnLayout", "g", "tvTipOperation", "h", "Landroidx/appcompat/widget/LinearLayoutCompat;", "llTip", "DefaultViewStyle", "ModelStyle", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DefaultView extends LinearLayoutCompat {

    /* renamed from: a  reason: collision with root package name */
    private TRImageView f66025a;

    /* renamed from: b  reason: collision with root package name */
    private TextView f66026b;

    /* renamed from: c  reason: collision with root package name */
    private TextView f66027c;

    /* renamed from: d  reason: collision with root package name */
    private TextView f66028d;

    /* renamed from: e  reason: collision with root package name */
    private TextView f66029e;

    /* renamed from: f  reason: collision with root package name */
    private LinearLayout f66030f;

    /* renamed from: g  reason: collision with root package name */
    private TextView f66031g;

    /* renamed from: h  reason: collision with root package name */
    private LinearLayoutCompat f66032h;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/transsion/shorttv_pugc/base/widget/DefaultView$DefaultViewStyle;", "", "<init>", "(Ljava/lang/String;I)V", "STYLE_ALL", "STYLE_NO_BTN", "STYLE_IMAGE_DESC_TIP", "STYLE_IMAGE_DESC_BTN", "STYLE_NO_IMAGE", "STYLE_TITLE_DESC_TIP", "STYLE_DESC_TIP", "STYLE_DESC14SP_TIP", "STYLE_TIP", "STYLE_IMAGE_DES", "STYLE_DES", "STYLE_DES_BTN", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public enum DefaultViewStyle {
        STYLE_ALL,
        STYLE_NO_BTN,
        STYLE_IMAGE_DESC_TIP,
        STYLE_IMAGE_DESC_BTN,
        STYLE_NO_IMAGE,
        STYLE_TITLE_DESC_TIP,
        STYLE_DESC_TIP,
        STYLE_DESC14SP_TIP,
        STYLE_TIP,
        STYLE_IMAGE_DES,
        STYLE_DES,
        STYLE_DES_BTN;

        static {
            DefaultViewStyle[] $values;
            $ENTRIES = EnumEntriesKt.a($values);
        }

        public static EnumEntries<DefaultViewStyle> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/transsion/shorttv_pugc/base/widget/DefaultView$ModelStyle;", "", "<init>", "(Ljava/lang/String;I)V", "MODEL_STYLE_NIGHT", "MODEL_STYLE_WHITE", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public enum ModelStyle {
        MODEL_STYLE_NIGHT,
        MODEL_STYLE_WHITE;

        static {
            ModelStyle[] $values;
            $ENTRIES = EnumEntriesKt.a($values);
        }

        public static EnumEntries<ModelStyle> getEntries() {
            return $ENTRIES;
        }
    }

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f66033a;

        /* JADX WARNING: Can't wrap try/catch for region: R(27:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|27) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0046 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0050 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x005a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0064 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x006e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.transsion.shorttv_pugc.base.widget.DefaultView$DefaultViewStyle[] r0 = com.transsion.shorttv_pugc.base.widget.DefaultView.DefaultViewStyle.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.shorttv_pugc.base.widget.DefaultView$DefaultViewStyle r1 = com.transsion.shorttv_pugc.base.widget.DefaultView.DefaultViewStyle.STYLE_ALL     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.shorttv_pugc.base.widget.DefaultView$DefaultViewStyle r1 = com.transsion.shorttv_pugc.base.widget.DefaultView.DefaultViewStyle.STYLE_NO_BTN     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.shorttv_pugc.base.widget.DefaultView$DefaultViewStyle r1 = com.transsion.shorttv_pugc.base.widget.DefaultView.DefaultViewStyle.STYLE_IMAGE_DESC_TIP     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.transsion.shorttv_pugc.base.widget.DefaultView$DefaultViewStyle r1 = com.transsion.shorttv_pugc.base.widget.DefaultView.DefaultViewStyle.STYLE_IMAGE_DESC_BTN     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.transsion.shorttv_pugc.base.widget.DefaultView$DefaultViewStyle r1 = com.transsion.shorttv_pugc.base.widget.DefaultView.DefaultViewStyle.STYLE_NO_IMAGE     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                com.transsion.shorttv_pugc.base.widget.DefaultView$DefaultViewStyle r1 = com.transsion.shorttv_pugc.base.widget.DefaultView.DefaultViewStyle.STYLE_TITLE_DESC_TIP     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                com.transsion.shorttv_pugc.base.widget.DefaultView$DefaultViewStyle r1 = com.transsion.shorttv_pugc.base.widget.DefaultView.DefaultViewStyle.STYLE_DESC_TIP     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                com.transsion.shorttv_pugc.base.widget.DefaultView$DefaultViewStyle r1 = com.transsion.shorttv_pugc.base.widget.DefaultView.DefaultViewStyle.STYLE_DESC14SP_TIP     // Catch:{ NoSuchFieldError -> 0x0050 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0050 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0050 }
            L_0x0050:
                com.transsion.shorttv_pugc.base.widget.DefaultView$DefaultViewStyle r1 = com.transsion.shorttv_pugc.base.widget.DefaultView.DefaultViewStyle.STYLE_TIP     // Catch:{ NoSuchFieldError -> 0x005a }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x005a }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x005a }
            L_0x005a:
                com.transsion.shorttv_pugc.base.widget.DefaultView$DefaultViewStyle r1 = com.transsion.shorttv_pugc.base.widget.DefaultView.DefaultViewStyle.STYLE_IMAGE_DES     // Catch:{ NoSuchFieldError -> 0x0064 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0064 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0064 }
            L_0x0064:
                com.transsion.shorttv_pugc.base.widget.DefaultView$DefaultViewStyle r1 = com.transsion.shorttv_pugc.base.widget.DefaultView.DefaultViewStyle.STYLE_DES     // Catch:{ NoSuchFieldError -> 0x006e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006e }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006e }
            L_0x006e:
                com.transsion.shorttv_pugc.base.widget.DefaultView$DefaultViewStyle r1 = com.transsion.shorttv_pugc.base.widget.DefaultView.DefaultViewStyle.STYLE_DES_BTN     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                f66033a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.base.widget.DefaultView.a.<clinit>():void");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DefaultView(Context context, AttributeSet attributeSet, int i11, ModelStyle modelStyle) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        Intrinsics.h(modelStyle, "modelStyle");
        setOrientation(1);
        setGravity(49);
        int a11 = a0.a(26.0f);
        setPadding(a11, a0.a(116.0f), a11, 0);
        LayoutInflater.from(context).inflate(R$layout.pugc_short_tv_base_layout_default_view, this, true);
        this.f66025a = (TRImageView) findViewById(R$id.iv_default_image);
        this.f66026b = (TextView) findViewById(R$id.tv_default_title);
        this.f66027c = (TextView) findViewById(R$id.tv_desc);
        this.f66028d = (TextView) findViewById(R$id.btn_left);
        this.f66029e = (TextView) findViewById(R$id.btn_right);
        this.f66030f = (LinearLayout) findViewById(R$id.ll_btn);
        this.f66031g = (TextView) findViewById(R$id.tv_tip_operation);
        this.f66032h = (LinearLayoutCompat) findViewById(R$id.ll_tip);
        TextView textView = this.f66028d;
        if (textView != null) {
            b.b(textView);
        }
    }

    /* access modifiers changed from: private */
    public static final void g(View.OnClickListener onClickListener, View view) {
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public static final void h(View.OnClickListener onClickListener, View view) {
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    /* access modifiers changed from: private */
    public static final void i(View.OnClickListener onClickListener, View view) {
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    private final void j(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15 = 8;
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        setDefaultImageViewVisibility(i11);
        if (z11) {
            i12 = 0;
        } else {
            i12 = 8;
        }
        setTitleViewVisibility(i12);
        if (z12) {
            i13 = 0;
        } else {
            i13 = 8;
        }
        setBtnLayoutVisibility(i13);
        if (z13) {
            i14 = 0;
        } else {
            i14 = 8;
        }
        setDescViewVisibility(i14);
        if (z14) {
            i15 = 0;
        }
        setTipOperationVisibility(i15);
    }

    static /* synthetic */ void k(DefaultView defaultView, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        if ((i11 & 4) != 0) {
            z12 = true;
        }
        if ((i11 & 8) != 0) {
            z13 = true;
        }
        if ((i11 & 16) != 0) {
            z14 = true;
        }
        defaultView.j(z10, z11, z12, z13, z14);
    }

    public final void setBtnBg(Drawable drawable) {
        TextView textView = this.f66029e;
        if (textView != null) {
            textView.setBackground(drawable);
        }
    }

    public final void setBtnClickListener(View.OnClickListener onClickListener) {
        TextView textView = this.f66029e;
        if (textView != null) {
            textView.setOnClickListener(new b(onClickListener));
        }
    }

    public final void setBtnLayoutVisibility(int i11) {
        LinearLayout linearLayout = this.f66030f;
        if (linearLayout != null) {
            linearLayout.setVisibility(i11);
        }
    }

    public final void setBtnText(CharSequence charSequence) {
        Intrinsics.h(charSequence, MimeTypes.BASE_TYPE_TEXT);
        TextView textView = this.f66029e;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final void setBtnTextColor(int i11) {
        TextView textView = this.f66029e;
        if (textView != null) {
            textView.setTextColor(i11);
        }
    }

    public final void setBtnVisibility(int i11) {
        TextView textView = this.f66029e;
        if (textView != null) {
            textView.setVisibility(i11);
        }
    }

    public final void setDefaultImage(int i11) {
        TRImageView tRImageView = this.f66025a;
        if (tRImageView != null) {
            tRImageView.setImageResource(i11);
        }
    }

    public final void setDefaultImageViewVisibility(int i11) {
        TRImageView tRImageView = this.f66025a;
        if (tRImageView != null) {
            tRImageView.setVisibility(i11);
        }
    }

    public final void setDescText(CharSequence charSequence) {
        Intrinsics.h(charSequence, MimeTypes.BASE_TYPE_TEXT);
        TextView textView = this.f66027c;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final void setDescTextColor(int i11) {
        TextView textView = this.f66027c;
        if (textView != null) {
            textView.setTextColor(i11);
        }
    }

    public final void setDescTextSize(float f11) {
        TextView textView = this.f66027c;
        if (textView != null) {
            textView.setTextSize(f11);
        }
    }

    public final void setDescViewVisibility(int i11) {
        TextView textView = this.f66027c;
        if (textView != null) {
            textView.setVisibility(i11);
        }
    }

    public final void setLeftBtnBg(Drawable drawable) {
        TextView textView = this.f66028d;
        if (textView != null) {
            textView.setBackground(drawable);
        }
    }

    public final void setLeftBtnClickListener(View.OnClickListener onClickListener) {
        TextView textView = this.f66028d;
        if (textView != null) {
            textView.setOnClickListener(new a(onClickListener));
        }
    }

    public final void setLeftBtnText(CharSequence charSequence) {
        Intrinsics.h(charSequence, MimeTypes.BASE_TYPE_TEXT);
        TextView textView = this.f66028d;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final void setLeftBtnTextColor(int i11) {
        TextView textView = this.f66028d;
        if (textView != null) {
            textView.setTextColor(i11);
        }
    }

    public final void setLeftBtnVisibility(int i11) {
        TextView textView = this.f66028d;
        if (textView != null) {
            textView.setVisibility(i11);
        }
    }

    public final void setStyle(DefaultViewStyle defaultViewStyle) {
        Intrinsics.h(defaultViewStyle, TtmlNode.TAG_STYLE);
        ViewGroup.LayoutParams layoutParams = null;
        switch (a.f66033a[defaultViewStyle.ordinal()]) {
            case 1:
                k(this, false, false, false, false, false, 31, (Object) null);
                return;
            case 2:
                k(this, false, false, false, false, false, 27, (Object) null);
                TextView textView = this.f66027c;
                if (textView != null) {
                    layoutParams = textView.getLayoutParams();
                }
                Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.appcompat.widget.LinearLayoutCompat.LayoutParams");
                LinearLayoutCompat.a aVar = (LinearLayoutCompat.a) layoutParams;
                aVar.bottomMargin = a0.a(16.0f);
                TextView textView2 = this.f66027c;
                if (textView2 != null) {
                    textView2.setLayoutParams(aVar);
                    return;
                }
                return;
            case 3:
                k(this, false, false, false, false, false, 25, (Object) null);
                TextView textView3 = this.f66027c;
                if (textView3 != null) {
                    textView3.setTextColor(androidx.core.content.b.getColor(getContext(), R$color.short_tv_text_03));
                }
                TextView textView4 = this.f66027c;
                if (textView4 != null) {
                    layoutParams = textView4.getLayoutParams();
                }
                Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.appcompat.widget.LinearLayoutCompat.LayoutParams");
                LinearLayoutCompat.a aVar2 = (LinearLayoutCompat.a) layoutParams;
                aVar2.bottomMargin = a0.a(16.0f);
                TextView textView5 = this.f66027c;
                if (textView5 != null) {
                    textView5.setLayoutParams(aVar2);
                    return;
                }
                return;
            case 4:
                k(this, false, false, false, false, false, 13, (Object) null);
                TextView textView6 = this.f66027c;
                if (textView6 != null) {
                    textView6.setTextSize(14.0f);
                    return;
                }
                return;
            case 5:
                k(this, false, false, false, false, false, 30, (Object) null);
                return;
            case 6:
                k(this, false, false, false, false, false, 26, (Object) null);
                TextView textView7 = this.f66027c;
                if (textView7 != null) {
                    layoutParams = textView7.getLayoutParams();
                }
                Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.appcompat.widget.LinearLayoutCompat.LayoutParams");
                LinearLayoutCompat.a aVar3 = (LinearLayoutCompat.a) layoutParams;
                aVar3.bottomMargin = a0.a(16.0f);
                TextView textView8 = this.f66027c;
                if (textView8 != null) {
                    textView8.setLayoutParams(aVar3);
                    return;
                }
                return;
            case 7:
                k(this, false, false, false, false, false, 24, (Object) null);
                TextView textView9 = this.f66027c;
                if (textView9 != null) {
                    textView9.setTextColor(androidx.core.content.b.getColor(getContext(), R$color.short_tv_text_03));
                }
                TextView textView10 = this.f66027c;
                if (textView10 != null) {
                    layoutParams = textView10.getLayoutParams();
                }
                Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.appcompat.widget.LinearLayoutCompat.LayoutParams");
                LinearLayoutCompat.a aVar4 = (LinearLayoutCompat.a) layoutParams;
                aVar4.bottomMargin = a0.a(16.0f);
                TextView textView11 = this.f66027c;
                if (textView11 != null) {
                    textView11.setLayoutParams(aVar4);
                    return;
                }
                return;
            case 8:
                k(this, false, false, false, false, false, 24, (Object) null);
                TextView textView12 = this.f66027c;
                if (textView12 != null) {
                    textView12.setTextSize(14.0f);
                }
                TextView textView13 = this.f66027c;
                if (textView13 != null) {
                    layoutParams = textView13.getLayoutParams();
                }
                Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.appcompat.widget.LinearLayoutCompat.LayoutParams");
                LinearLayoutCompat.a aVar5 = (LinearLayoutCompat.a) layoutParams;
                aVar5.bottomMargin = a0.a(16.0f);
                TextView textView14 = this.f66027c;
                if (textView14 != null) {
                    textView14.setLayoutParams(aVar5);
                    return;
                }
                return;
            case 9:
                k(this, false, false, false, false, false, 16, (Object) null);
                return;
            case 10:
                k(this, false, false, false, false, false, 9, (Object) null);
                TextView textView15 = this.f66027c;
                if (textView15 != null) {
                    textView15.setTextSize(14.0f);
                    return;
                }
                return;
            case 11:
                k(this, false, false, false, false, false, 8, (Object) null);
                TextView textView16 = this.f66027c;
                if (textView16 != null) {
                    textView16.setTextSize(14.0f);
                    return;
                }
                return;
            case 12:
                k(this, false, false, false, false, false, 12, (Object) null);
                TextView textView17 = this.f66027c;
                if (textView17 != null) {
                    textView17.setTextSize(14.0f);
                }
                TextView textView18 = this.f66027c;
                if (textView18 != null) {
                    layoutParams = textView18.getLayoutParams();
                }
                Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.appcompat.widget.LinearLayoutCompat.LayoutParams");
                LinearLayoutCompat.a aVar6 = (LinearLayoutCompat.a) layoutParams;
                aVar6.bottomMargin = a0.a(16.0f);
                TextView textView19 = this.f66027c;
                if (textView19 != null) {
                    textView19.setLayoutParams(aVar6);
                    return;
                }
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void setTipOperationClickListener(View.OnClickListener onClickListener) {
        LinearLayoutCompat linearLayoutCompat = this.f66032h;
        if (linearLayoutCompat != null) {
            linearLayoutCompat.setOnClickListener(new c(onClickListener));
        }
    }

    public final void setTipOperationText(CharSequence charSequence) {
        Intrinsics.h(charSequence, MimeTypes.BASE_TYPE_TEXT);
        TextView textView = this.f66031g;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final void setTipOperationVisibility(int i11) {
        LinearLayoutCompat linearLayoutCompat = this.f66032h;
        if (linearLayoutCompat != null) {
            linearLayoutCompat.setVisibility(i11);
        }
    }

    public final void setTipTextColor(int i11) {
        TextView textView = this.f66031g;
        if (textView != null) {
            textView.setTextColor(i11);
        }
    }

    public final void setTitleText(CharSequence charSequence) {
        Intrinsics.h(charSequence, MimeTypes.BASE_TYPE_TEXT);
        TextView textView = this.f66026b;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final void setTitleTextColor(int i11) {
        TextView textView = this.f66026b;
        if (textView != null) {
            textView.setTextColor(i11);
        }
    }

    public final void setTitleViewVisibility(int i11) {
        TextView textView = this.f66026b;
        if (textView != null) {
            textView.setVisibility(i11);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DefaultView(Context context) {
        this(context, ModelStyle.MODEL_STYLE_WHITE);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DefaultView(Context context, ModelStyle modelStyle) {
        this(context, (AttributeSet) null, modelStyle);
        Intrinsics.h(context, "context");
        Intrinsics.h(modelStyle, "modelStyle");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DefaultView(Context context, AttributeSet attributeSet, ModelStyle modelStyle) {
        this(context, attributeSet, 0, modelStyle);
        Intrinsics.h(context, "context");
        Intrinsics.h(modelStyle, "modelStyle");
    }
}
