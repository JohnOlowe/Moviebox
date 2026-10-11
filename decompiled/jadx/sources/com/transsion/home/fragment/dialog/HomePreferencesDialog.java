package com.transsion.home.fragment.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.cloud.config.utils.XLogUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.m;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.R$string;
import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.bean.HomePreferencesContentItem;
import com.transsion.home.bean.HomePreferencesSelectType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 `2\u00020\u0001:\u0001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010#\u001a\u00020\u0014*\u00020\u001f2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u001aH\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0014H\u0002¢\u0006\u0004\b%\u0010\u0003J\u0017\u0010'\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u0017H\u0002¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u0012¢\u0006\u0004\b*\u0010+J\u0019\u0010.\u001a\u00020\u00142\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J!\u00100\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b0\u00101R\u0018\u0010)\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u0004048\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00106R*\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001088\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R6\u0010G\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t\u0012\u0004\u0012\u00020\u0014\u0018\u00010@8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010N\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010P\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\bO\u0010MR\u0014\u0010R\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\bQ\u0010MR\u0014\u0010T\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\bS\u0010MR\u0014\u0010V\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\bU\u0010MR\u0014\u0010X\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\bW\u0010MR\u0014\u0010\\\u001a\u00020Y8\u0002X\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010_\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b]\u0010^¨\u0006b"}, d2 = {"Lcom/transsion/home/fragment/dialog/HomePreferencesDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "text", "", "v0", "(Ljava/lang/String;)F", "", "Lcom/transsion/home/bean/HomePreferencesContentItem;", "items", "", "rowCount", "u0", "(Ljava/util/List;I)Ljava/util/List;", "Landroid/view/View;", "view", "Lcom/transsion/home/bean/HomePreferencesConfig;", "cfg", "", "r0", "(Landroid/view/View;Lcom/transsion/home/bean/HomePreferencesConfig;)V", "Landroid/view/ViewGroup;", "parent", "item", "", "isSingle", "Landroid/widget/LinearLayout;", "s0", "(Landroid/view/ViewGroup;Lcom/transsion/home/bean/HomePreferencesContentItem;Z)Landroid/widget/LinearLayout;", "Lcom/transsion/baseui/widget/GradientTextView;", "Landroid/content/Context;", "context", "selected", "q0", "(Lcom/transsion/baseui/widget/GradientTextView;Landroid/content/Context;Z)V", "C0", "container", "y0", "(Landroid/view/ViewGroup;)V", "config", "z0", "(Lcom/transsion/home/bean/HomePreferencesConfig;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "c", "Lcom/transsion/home/bean/HomePreferencesConfig;", "", "d", "Ljava/util/Set;", "selectedIds", "Lkotlin/Function0;", "e", "Lkotlin/jvm/functions/Function0;", "getOnClose", "()Lkotlin/jvm/functions/Function0;", "A0", "(Lkotlin/jvm/functions/Function0;)V", "onClose", "Lkotlin/Function1;", "f", "Lkotlin/jvm/functions/Function1;", "getOnConfirm", "()Lkotlin/jvm/functions/Function1;", "B0", "(Lkotlin/jvm/functions/Function1;)V", "onConfirm", "Landroid/widget/TextView;", "g", "Landroid/widget/TextView;", "confirmButton", "h", "I", "tagHorizontalPadding", "i", "tagHeight", "j", "tagMinWidth", "k", "tagGap", "l", "iconSize", "m", "iconGap", "Landroid/text/TextPaint;", "n", "Landroid/text/TextPaint;", "measurePaint", "o", "Landroid/widget/LinearLayout;", "rowsContainer", "p", "a", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class HomePreferencesDialog extends BaseDialog {

    /* renamed from: p  reason: collision with root package name */
    public static final a f54019p = new a((DefaultConstructorMarker) null);

    /* renamed from: q  reason: collision with root package name */
    public static final int f54020q = 8;

    /* renamed from: c  reason: collision with root package name */
    private HomePreferencesConfig f54021c;

    /* renamed from: d  reason: collision with root package name */
    private final Set f54022d = new LinkedHashSet();

    /* renamed from: e  reason: collision with root package name */
    private Function0 f54023e;

    /* renamed from: f  reason: collision with root package name */
    private Function1 f54024f;

    /* renamed from: g  reason: collision with root package name */
    private TextView f54025g;

    /* renamed from: h  reason: collision with root package name */
    private final int f54026h = a0.a(12.0f);

    /* renamed from: i  reason: collision with root package name */
    private final int f54027i = a0.a(32.0f);

    /* renamed from: j  reason: collision with root package name */
    private final int f54028j = a0.a(68.0f);

    /* renamed from: k  reason: collision with root package name */
    private final int f54029k = a0.a(8.0f);

    /* renamed from: l  reason: collision with root package name */
    private final int f54030l = a0.a(16.0f);

    /* renamed from: m  reason: collision with root package name */
    private final int f54031m = a0.a(4.0f);

    /* renamed from: n  reason: collision with root package name */
    private final TextPaint f54032n;

    /* renamed from: o  reason: collision with root package name */
    private LinearLayout f54033o;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HomePreferencesDialog a() {
            return new HomePreferencesDialog();
        }

        private a() {
        }
    }

    public HomePreferencesDialog() {
        super(R$layout.dialog_home_preferences);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize((float) a0.a(12.0f));
        this.f54032n = textPaint;
    }

    private final void C0() {
        float f11;
        TextView textView = this.f54025g;
        if (textView != null) {
            if (this.f54022d.isEmpty()) {
                f11 = 0.5f;
            } else {
                f11 = 1.0f;
            }
            textView.setAlpha(f11);
        }
    }

    private final void q0(GradientTextView gradientTextView, Context context, boolean z10) {
        int color = b.getColor(context, R$color.white_80);
        int color2 = b.getColor(context, R$color.brand_new_gradient_start);
        int color3 = b.getColor(context, R$color.brand_new_gradient_center);
        int color4 = b.getColor(context, R$color.brand_new_gradient_end);
        if (!z10) {
            color2 = color;
        }
        if (!z10) {
            color3 = color;
        }
        if (z10) {
            color = color4;
        }
        gradientTextView.setGradientColors(color2, color3, color);
    }

    private final void r0(View view, HomePreferencesConfig homePreferencesConfig) {
        int i11;
        int i12;
        List<HomePreferencesContentItem> options = homePreferencesConfig.getOptions();
        if (!options.isEmpty()) {
            LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.llRowsContainer);
            this.f54033o = linearLayout;
            if (linearLayout != null) {
                linearLayout.removeAllViews();
            }
            if (options.size() <= 8) {
                i11 = 1;
            } else {
                i11 = (int) ((float) Math.ceil((double) (((float) options.size()) / ((float) 8))));
            }
            List u02 = u0(options, i11);
            boolean c11 = Intrinsics.c(homePreferencesConfig.getSelectType(), HomePreferencesSelectType.SINGLE.getValue());
            int i13 = 0;
            for (Object next : u02) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    CollectionsKt.u();
                }
                List list = (List) next;
                LinearLayout linearLayout2 = new LinearLayout(view.getContext());
                linearLayout2.setOrientation(0);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                if (i13 > 0) {
                    layoutParams.topMargin = this.f54029k;
                }
                linearLayout2.setLayoutParams(layoutParams);
                int a11 = a0.a(8.0f);
                int i15 = 0;
                for (Object next2 : list) {
                    int i16 = i15 + 1;
                    if (i15 < 0) {
                        CollectionsKt.u();
                    }
                    LinearLayout s02 = s0(linearLayout2, (HomePreferencesContentItem) next2, c11);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, this.f54027i);
                    if (i15 == 0) {
                        i12 = a11;
                    } else {
                        i12 = this.f54029k;
                    }
                    layoutParams2.setMarginStart(i12);
                    linearLayout2.addView(s02, layoutParams2);
                    i15 = i16;
                }
                LinearLayout linearLayout3 = this.f54033o;
                if (linearLayout3 != null) {
                    linearLayout3.addView(linearLayout2);
                }
                i13 = i14;
            }
            HorizontalScrollView horizontalScrollView = (HorizontalScrollView) view.findViewById(R$id.hsvTags);
            if (horizontalScrollView != null) {
                horizontalScrollView.scrollTo(0, 0);
            }
        }
    }

    private final LinearLayout s0(ViewGroup viewGroup, HomePreferencesContentItem homePreferencesContentItem, boolean z10) {
        int i11;
        Context context = viewGroup.getContext();
        boolean contains = this.f54022d.contains(homePreferencesContentItem.getValue());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setMinimumWidth(this.f54028j);
        int i12 = this.f54026h;
        linearLayout.setPadding(i12, 0, i12, 0);
        linearLayout.setBackground(b.getDrawable(context, R$drawable.bg_preferences_tag));
        linearLayout.setSelected(contains);
        Intrinsics.e(context);
        GradientTextView gradientTextView = new GradientTextView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        gradientTextView.setText(homePreferencesContentItem.getName());
        gradientTextView.setTextSize(12.0f);
        gradientTextView.setMaxLines(1);
        gradientTextView.setGravity(17);
        gradientTextView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        q0(gradientTextView, context, contains);
        ImageView imageView = new ImageView(context);
        if (contains) {
            i11 = R$drawable.ic_preferences_heart_selected;
        } else {
            i11 = R$drawable.ic_preferences_heart_unselected;
        }
        imageView.setImageResource(i11);
        int i13 = this.f54030l;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i13, i13);
        layoutParams.setMarginStart(this.f54031m);
        imageView.setLayoutParams(layoutParams);
        linearLayout.addView(gradientTextView);
        linearLayout.addView(imageView);
        linearLayout.setTag(homePreferencesContentItem.getValue());
        linearLayout.setOnClickListener(new k(z10, this, homePreferencesContentItem, context, linearLayout, imageView, gradientTextView));
        return linearLayout;
    }

    /* access modifiers changed from: private */
    public static final void t0(boolean z10, HomePreferencesDialog homePreferencesDialog, HomePreferencesContentItem homePreferencesContentItem, Context context, LinearLayout linearLayout, ImageView imageView, GradientTextView gradientTextView, View view) {
        int i11;
        int i12;
        if (z10) {
            if (homePreferencesDialog.f54022d.contains(homePreferencesContentItem.getValue())) {
                homePreferencesDialog.f54022d.remove(homePreferencesContentItem.getValue());
            } else {
                homePreferencesDialog.f54022d.clear();
                homePreferencesDialog.f54022d.add(homePreferencesContentItem.getValue());
            }
            LinearLayout linearLayout2 = homePreferencesDialog.f54033o;
            if (linearLayout2 != null) {
                homePreferencesDialog.y0(linearLayout2);
            }
        } else {
            boolean contains = homePreferencesDialog.f54022d.contains(homePreferencesContentItem.getValue());
            boolean z11 = !contains;
            if (!contains) {
                HomePreferencesConfig homePreferencesConfig = homePreferencesDialog.f54021c;
                if (homePreferencesConfig != null) {
                    i12 = homePreferencesConfig.getMaxSelectNum();
                } else {
                    i12 = 0;
                }
                if (i12 <= 0 || homePreferencesDialog.f54022d.size() < i12) {
                    homePreferencesDialog.f54022d.add(homePreferencesContentItem.getValue());
                } else {
                    String string = context.getString(R$string.home_preferences_max_select_tips, new Object[]{Integer.valueOf(i12)});
                    Intrinsics.g(string, "getString(...)");
                    m.f(string);
                    return;
                }
            } else {
                homePreferencesDialog.f54022d.remove(homePreferencesContentItem.getValue());
            }
            linearLayout.setSelected(z11);
            if (!contains) {
                i11 = R$drawable.ic_preferences_heart_selected;
            } else {
                i11 = R$drawable.ic_preferences_heart_unselected;
            }
            imageView.setImageResource(i11);
            Intrinsics.e(context);
            homePreferencesDialog.q0(gradientTextView, context, z11);
        }
        homePreferencesDialog.C0();
    }

    private final List u0(List list, int i11) {
        List[] listArr = new List[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            listArr[i12] = new ArrayList();
        }
        float[] fArr = new float[i11];
        Iterator it = list.iterator();
        while (it.hasNext()) {
            HomePreferencesContentItem homePreferencesContentItem = (HomePreferencesContentItem) it.next();
            float v02 = v0(homePreferencesContentItem.getName());
            float f11 = Float.MAX_VALUE;
            int i13 = -1;
            for (int i14 = 0; i14 < i11; i14++) {
                if (listArr[i14].size() < 8) {
                    float f12 = fArr[i14];
                    if (f12 < f11) {
                        i13 = i14;
                        f11 = f12;
                    }
                }
            }
            if (i13 == -1) {
                break;
            }
            listArr[i13].add(homePreferencesContentItem);
            fArr[i13] = fArr[i13] + v02 + ((float) this.f54029k);
        }
        ArrayList arrayList = new ArrayList(i11);
        for (int i15 = 0; i15 < i11; i15++) {
            arrayList.add(CollectionsKt.R0(listArr[i15]));
        }
        return arrayList;
    }

    private final float v0(String str) {
        return Math.max(((float) (this.f54026h * 2)) + this.f54032n.measureText(str) + ((float) this.f54031m) + ((float) this.f54030l), (float) this.f54028j);
    }

    /* access modifiers changed from: private */
    public static final void w0(HomePreferencesDialog homePreferencesDialog, View view) {
        Function0 function0 = homePreferencesDialog.f54023e;
        if (function0 != null) {
            function0.invoke();
        }
        homePreferencesDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void x0(HomePreferencesDialog homePreferencesDialog, View view) {
        if (!homePreferencesDialog.f54022d.isEmpty()) {
            Function1 function1 = homePreferencesDialog.f54024f;
            if (function1 != null) {
                function1.invoke(CollectionsKt.R0(homePreferencesDialog.f54022d));
            }
            homePreferencesDialog.dismissAllowingStateLoss();
        }
    }

    /* JADX WARNING: type inference failed for: r4v4, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void y0(android.view.ViewGroup r11) {
        /*
            r10 = this;
            int r0 = r11.getChildCount()
            r1 = 0
            r2 = r1
        L_0x0006:
            if (r2 >= r0) goto L_0x0075
            android.view.View r3 = r11.getChildAt(r2)
            boolean r4 = r3 instanceof android.widget.LinearLayout
            if (r4 == 0) goto L_0x0069
            r4 = r3
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            java.lang.Object r5 = r4.getTag()
            boolean r5 = r5 instanceof java.lang.String
            if (r5 == 0) goto L_0x0069
            java.lang.Object r5 = r4.getTag()
            java.lang.String r6 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.Intrinsics.f(r5, r6)
            java.lang.String r5 = (java.lang.String) r5
            java.util.Set r6 = r10.f54022d
            boolean r5 = r6.contains(r5)
            r4.setSelected(r5)
            int r6 = r4.getChildCount()
            r7 = 2
            if (r6 < r7) goto L_0x0069
            android.view.View r6 = r4.getChildAt(r1)
            boolean r7 = r6 instanceof com.transsion.baseui.widget.GradientTextView
            r8 = 0
            if (r7 == 0) goto L_0x0042
            com.transsion.baseui.widget.GradientTextView r6 = (com.transsion.baseui.widget.GradientTextView) r6
            goto L_0x0043
        L_0x0042:
            r6 = r8
        L_0x0043:
            if (r6 == 0) goto L_0x0051
            android.content.Context r7 = r4.getContext()
            java.lang.String r9 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r7, r9)
            r10.q0(r6, r7, r5)
        L_0x0051:
            r6 = 1
            android.view.View r4 = r4.getChildAt(r6)
            boolean r6 = r4 instanceof android.widget.ImageView
            if (r6 == 0) goto L_0x005d
            r8 = r4
            android.widget.ImageView r8 = (android.widget.ImageView) r8
        L_0x005d:
            if (r8 == 0) goto L_0x0069
            if (r5 == 0) goto L_0x0064
            int r4 = com.transsion.home.R$drawable.ic_preferences_heart_selected
            goto L_0x0066
        L_0x0064:
            int r4 = com.transsion.home.R$drawable.ic_preferences_heart_unselected
        L_0x0066:
            r8.setImageResource(r4)
        L_0x0069:
            boolean r4 = r3 instanceof android.view.ViewGroup
            if (r4 == 0) goto L_0x0072
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            r10.y0(r3)
        L_0x0072:
            int r2 = r2 + 1
            goto L_0x0006
        L_0x0075:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.dialog.HomePreferencesDialog.y0(android.view.ViewGroup):void");
    }

    public final void A0(Function0 function0) {
        this.f54023e = function0;
    }

    public final void B0(Function1 function1) {
        this.f54024f = function1;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BottomDialogTheme);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        Dialog dialog2 = getDialog();
        if (!(dialog2 == null || (window = dialog2.getWindow()) == null)) {
            window.setLayout(-1, -2);
            window.setGravity(80);
        }
        HomePreferencesConfig homePreferencesConfig = this.f54021c;
        if (homePreferencesConfig != null) {
            ((TextView) view.findViewById(R$id.tvTitle)).setText(homePreferencesConfig.getTitle());
            TextView textView = (TextView) view.findViewById(R$id.tvSubtitle);
            String subTitle = homePreferencesConfig.getSubTitle();
            if (subTitle == null || StringsKt.q0(subTitle)) {
                textView.setVisibility(8);
            } else {
                textView.setText(homePreferencesConfig.getSubTitle());
                textView.setVisibility(0);
            }
            view.findViewById(R$id.btnClose).setOnClickListener(new i(this));
            TextView textView2 = (TextView) view.findViewById(R$id.btnConfirm);
            this.f54025g = textView2;
            if (textView2 != null) {
                textView2.setOnClickListener(new j(this));
            }
            r0(view, homePreferencesConfig);
            C0();
        }
    }

    public final void z0(HomePreferencesConfig homePreferencesConfig) {
        Intrinsics.h(homePreferencesConfig, XLogUtil.TAG);
        this.f54021c = homePreferencesConfig;
        this.f54022d.clear();
    }
}
