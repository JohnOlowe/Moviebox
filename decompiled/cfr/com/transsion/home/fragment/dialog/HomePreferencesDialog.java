/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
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
import com.transsion.home.fragment.dialog.HomePreferencesDialog$a;
import com.transsion.home.fragment.dialog.i;
import com.transsion.home.fragment.dialog.j;
import com.transsion.home.fragment.dialog.k;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class HomePreferencesDialog
extends BaseDialog {
    public static final HomePreferencesDialog$a p;
    public static final int q;
    private HomePreferencesConfig c;
    private final Set d;
    private Function0 e;
    private Function1 f;
    private TextView g;
    private final int h;
    private final int i;
    private final int j;
    private final int k;
    private final int l;
    private final int m;
    private final TextPaint n;
    private LinearLayout o;

    static {
        HomePreferencesDialog$a homePreferencesDialog$a;
        p = homePreferencesDialog$a = new HomePreferencesDialog$a(null);
        q = 8;
    }

    public HomePreferencesDialog() {
        int n8;
        LinkedHashSet linkedHashSet;
        int n9 = R$layout.dialog_home_preferences;
        super(n9);
        this.d = linkedHashSet = new LinkedHashSet();
        float f9 = 12.0f;
        this.h = n8 = a0.a(f9);
        this.i = n8 = a0.a(32.0f);
        this.j = n8 = a0.a(68.0f);
        this.k = n8 = a0.a(8.0f);
        this.l = n8 = a0.a(16.0f);
        this.m = n8 = a0.a(4.0f);
        TextPaint textPaint = new TextPaint(1);
        f9 = a0.a(f9);
        textPaint.setTextSize(f9);
        this.n = textPaint;
    }

    private final void C0() {
        TextView textView = this.g;
        if (textView != null) {
            float f9;
            Set set = this.d;
            int n8 = set.isEmpty();
            if (n8 != 0) {
                n8 = 0x3F000000;
                f9 = 0.5f;
            } else {
                n8 = 1065353216;
                f9 = 1.0f;
            }
            textView.setAlpha(f9);
        }
    }

    public static /* synthetic */ void n0(HomePreferencesDialog homePreferencesDialog, View view) {
        HomePreferencesDialog.x0(homePreferencesDialog, view);
    }

    public static /* synthetic */ void o0(boolean bl, HomePreferencesDialog homePreferencesDialog, HomePreferencesContentItem homePreferencesContentItem, Context context, LinearLayout linearLayout, ImageView imageView, GradientTextView gradientTextView, View view) {
        HomePreferencesDialog.t0(bl, homePreferencesDialog, homePreferencesContentItem, context, linearLayout, imageView, gradientTextView, view);
    }

    public static /* synthetic */ void p0(HomePreferencesDialog homePreferencesDialog, View view) {
        HomePreferencesDialog.w0(homePreferencesDialog, view);
    }

    private final void q0(GradientTextView gradientTextView, Context context, boolean bl) {
        int n8 = R$color.white_80;
        n8 = b.getColor(context, n8);
        int n9 = R$color.brand_new_gradient_start;
        n9 = b.getColor(context, n9);
        int n10 = R$color.brand_new_gradient_center;
        n10 = b.getColor(context, n10);
        int n11 = R$color.brand_new_gradient_end;
        int n12 = b.getColor(context, n11);
        if (!bl) {
            n9 = n8;
        }
        if (!bl) {
            n10 = n8;
        }
        if (bl) {
            n8 = n12;
        }
        gradientTextView.setGradientColors(n9, n10, n8);
    }

    private final void r0(View view, HomePreferencesConfig object) {
        boolean bl;
        float f9;
        Object object2 = ((HomePreferencesConfig)object).getOptions();
        int n8 = object2.isEmpty();
        if (n8 != 0) {
            return;
        }
        n8 = R$id.llRowsContainer;
        Object object3 = (LinearLayout)view.findViewById(n8);
        this.o = object3;
        if (object3 != null) {
            ((ViewGroup)object3).removeAllViews();
        }
        n8 = object2.size();
        int n9 = 8;
        float f10 = 1.1E-44f;
        if (n8 <= n9) {
            n8 = 1;
            f9 = Float.MIN_VALUE;
        } else {
            f9 = object2.size();
            f10 = n9;
            double d9 = Math.ceil(f9 / f10);
            f9 = (float)d9;
            n8 = (int)f9;
        }
        object2 = this.u0((List)object2, n8);
        object = ((HomePreferencesConfig)object).getSelectType();
        object3 = HomePreferencesSelectType.SINGLE.getValue();
        int n10 = Intrinsics.c(object, object3);
        object2 = ((Iterable)object2).iterator();
        n8 = 0;
        f9 = 0.0f;
        object3 = null;
        n9 = 0;
        LinearLayout linearLayout = null;
        f10 = 0.0f;
        while (bl = object2.hasNext()) {
            boolean bl2;
            Object object4 = object2.next();
            int n11 = n9 + 1;
            if (n9 < 0) {
                CollectionsKt.u();
            }
            object4 = (List)object4;
            Object object5 = view.getContext();
            LinearLayout linearLayout2 = new LinearLayout((Context)object5);
            linearLayout2.setOrientation(0);
            int n12 = -2;
            object5 = new LinearLayout.LayoutParams(n12, n12);
            if (n9 > 0) {
                ((LinearLayout.LayoutParams)object5).topMargin = n9 = this.k;
            }
            linearLayout2.setLayoutParams((ViewGroup.LayoutParams)object5);
            f10 = 8.0f;
            n9 = a0.a(f10);
            object4 = ((Iterable)object4).iterator();
            int n13 = 0;
            object5 = null;
            while (bl2 = object4.hasNext()) {
                Object object6 = object4.next();
                int n14 = n13 + 1;
                if (n13 < 0) {
                    CollectionsKt.u();
                }
                object6 = (HomePreferencesContentItem)object6;
                object6 = this.s0(linearLayout2, (HomePreferencesContentItem)object6, n10 != 0);
                int n15 = this.i;
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(n12, n15);
                n13 = n13 == 0 ? n9 : this.k;
                layoutParams.setMarginStart(n13);
                linearLayout2.addView((View)object6, layoutParams);
                n13 = n14;
            }
            linearLayout = this.o;
            if (linearLayout != null) {
                linearLayout.addView(linearLayout2);
            }
            n9 = n11;
        }
        n10 = R$id.hsvTags;
        if ((view = (HorizontalScrollView)view.findViewById(n10)) != null) {
            ((HorizontalScrollView)view).scrollTo(0, 0);
        }
    }

    private final LinearLayout s0(ViewGroup object, HomePreferencesContentItem homePreferencesContentItem, boolean bl) {
        k k8;
        GradientTextView gradientTextView;
        object = ((View)object).getContext();
        Object object2 = this.d;
        Object object3 = homePreferencesContentItem.getValue();
        boolean bl2 = object2.contains(object3);
        LinearLayout linearLayout = new LinearLayout((Context)object);
        linearLayout.setOrientation(0);
        int n8 = 17;
        linearLayout.setGravity(n8);
        int n9 = this.j;
        linearLayout.setMinimumWidth(n9);
        n9 = this.h;
        linearLayout.setPadding(n9, 0, n9, 0);
        n9 = R$drawable.bg_preferences_tag;
        object2 = b.getDrawable((Context)object, n9);
        linearLayout.setBackground((Drawable)object2);
        linearLayout.setSelected(bl2);
        Intrinsics.e(object);
        int n10 = 6;
        object2 = gradientTextView;
        object3 = object;
        gradientTextView = new GradientTextView((Context)object, null, 0, n10, null);
        object2 = homePreferencesContentItem.getName();
        gradientTextView.setText((CharSequence)object2);
        gradientTextView.setTextSize(12.0f);
        n9 = 1;
        gradientTextView.setMaxLines(n9);
        gradientTextView.setGravity(n8);
        int n11 = -2;
        float f9 = 1.0f;
        object2 = new LinearLayout.LayoutParams(0, n11, f9);
        gradientTextView.setLayoutParams((ViewGroup.LayoutParams)object2);
        this.q0(gradientTextView, (Context)object, bl2);
        View view = new ImageView((Context)object);
        n9 = bl2 ? R$drawable.ic_preferences_heart_selected : R$drawable.ic_preferences_heart_unselected;
        view.setImageResource(n9);
        n11 = this.l;
        object2 = new LinearLayout.LayoutParams(n11, n11);
        n11 = this.m;
        ((ViewGroup.MarginLayoutParams)object2).setMarginStart(n11);
        view.setLayoutParams((ViewGroup.LayoutParams)object2);
        linearLayout.addView(gradientTextView);
        linearLayout.addView(view);
        object2 = homePreferencesContentItem.getValue();
        linearLayout.setTag(object2);
        object2 = k8;
        n11 = bl ? 1 : 0;
        ImageView imageView = view;
        view = gradientTextView;
        k8 = new k(bl, this, homePreferencesContentItem, (Context)object, linearLayout, imageView, gradientTextView);
        linearLayout.setOnClickListener(k8);
        return linearLayout;
    }

    /*
     * WARNING - void declaration
     */
    private static final void t0(boolean bl, HomePreferencesDialog object, HomePreferencesContentItem objectArray, Context object2, LinearLayout linearLayout, ImageView imageView, GradientTextView gradientTextView, View object3) {
        String string2;
        Object[] objectArray2;
        Integer n8;
        Set set = null;
        int n9 = 1;
        if (bl) {
            Object object4 = ((HomePreferencesDialog)((Object)n8)).d;
            string2 = objectArray2.getValue();
            boolean bl2 = object4.contains(string2);
            if (bl2) {
                object4 = ((HomePreferencesDialog)((Object)n8)).d;
                objectArray2 = objectArray2.getValue();
                object4.remove(objectArray2);
            } else {
                ((HomePreferencesDialog)((Object)n8)).d.clear();
                object4 = ((HomePreferencesDialog)((Object)n8)).d;
                objectArray2 = objectArray2.getValue();
                object4.add(objectArray2);
            }
            object4 = ((HomePreferencesDialog)((Object)n8)).o;
            if (object4 != null) {
                super.y0((ViewGroup)object4);
            }
        } else {
            void var6_12;
            void var0_6;
            void var5_11;
            void var4_10;
            Object object5 = ((HomePreferencesDialog)((Object)n8)).d;
            String string3 = objectArray2.getValue();
            boolean bl3 = object5.contains(string3);
            boolean bl4 = bl3 ^ true;
            if (!bl3) {
                Set set2;
                int n10;
                int n11;
                HomePreferencesConfig homePreferencesConfig = ((HomePreferencesDialog)((Object)n8)).c;
                if (homePreferencesConfig != null) {
                    n11 = homePreferencesConfig.getMaxSelectNum();
                } else {
                    n11 = 0;
                    homePreferencesConfig = null;
                }
                if (n11 > 0 && (n10 = (set2 = ((HomePreferencesDialog)((Object)n8)).d).size()) >= n11) {
                    int n12 = R$string.home_preferences_max_select_tips;
                    n8 = n11;
                    objectArray2 = new Object[n9];
                    objectArray2[0] = n8;
                    object5 = ((Context)((Object)string2)).getString(n12, objectArray2);
                    Intrinsics.g(object5, "getString(...)");
                    com.transsion.baseui.util.m.f((String)object5);
                    return;
                }
                set = ((HomePreferencesDialog)((Object)n8)).d;
                objectArray2 = objectArray2.getValue();
                set.add(objectArray2);
            } else {
                set = ((HomePreferencesDialog)((Object)n8)).d;
                objectArray2 = objectArray2.getValue();
                set.remove(objectArray2);
            }
            var4_10.setSelected(bl4);
            if (!bl3) {
                int n13 = R$drawable.ic_preferences_heart_selected;
            } else {
                int n14 = R$drawable.ic_preferences_heart_unselected;
            }
            var5_11.setImageResource((int)var0_6);
            Intrinsics.e(string2);
            super.q0((GradientTextView)var6_12, (Context)((Object)string2), bl4);
        }
        super.C0();
    }

    private final List u0(List arrayList, int n8) {
        boolean bl;
        Object object;
        List[] listArray = new List[n8];
        int n9 = 0;
        Object object2 = null;
        for (int i8 = 0; i8 < n8; ++i8) {
            object = new ArrayList();
            listArray[i8] = object;
        }
        object2 = new float[n8];
        arrayList = arrayList.iterator();
        while (bl = arrayList.hasNext()) {
            object = (HomePreferencesContentItem)arrayList.next();
            String string2 = ((HomePreferencesContentItem)object).getName();
            float f9 = this.v0(string2);
            int n10 = -1;
            float f10 = 0.0f / 0.0f;
            float f11 = Float.MAX_VALUE;
            int n11 = n10;
            for (int i9 = 0; i9 < n8; ++i9) {
                float f12;
                float f13;
                int n12;
                List list2 = listArray[i9];
                int n13 = list2.size();
                if (n13 >= (n12 = 8) || (n12 = (int)((f13 = (f12 = object2[i9]) - f11) == 0.0f ? 0 : (f13 < 0.0f ? -1 : 1))) >= 0) continue;
                n11 = i9;
                f11 = f12;
            }
            if (n11 == n10) break;
            List list3 = listArray[n11];
            list3.add(object);
            float f14 = object2[n11];
            n10 = this.k;
            f10 = n10;
            object2[n11] = f14 += (f9 += f10);
        }
        arrayList = new ArrayList<float[]>(n8);
        while (n9 < n8) {
            object2 = CollectionsKt.R0(listArray[n9]);
            arrayList.add((float[])object2);
            ++n9;
        }
        return arrayList;
    }

    private final float v0(String string2) {
        float f9 = this.n.measureText(string2);
        float f10 = (float)(this.h * 2) + f9;
        f9 = this.m;
        f10 += f9;
        f9 = this.l;
        f10 += f9;
        f9 = this.j;
        return Math.max(f10, f9);
    }

    private static final void w0(HomePreferencesDialog homePreferencesDialog, View object) {
        object = homePreferencesDialog.e;
        if (object != null) {
            object.invoke();
        }
        homePreferencesDialog.dismissAllowingStateLoss();
    }

    private static final void x0(HomePreferencesDialog homePreferencesDialog, View object) {
        object = homePreferencesDialog.d;
        boolean bl = object.isEmpty();
        if (bl) {
            return;
        }
        object = homePreferencesDialog.f;
        if (object != null) {
            List list2 = CollectionsKt.R0(homePreferencesDialog.d);
            object.invoke(list2);
        }
        homePreferencesDialog.dismissAllowingStateLoss();
    }

    private final void y0(ViewGroup viewGroup) {
        int n8 = viewGroup.getChildCount();
        for (int i8 = 0; i8 < n8; ++i8) {
            View view = viewGroup.getChildAt(i8);
            int n9 = view instanceof LinearLayout;
            if (n9 != 0) {
                View view2 = view;
                view2 = (LinearLayout)view;
                Object object = view2.getTag();
                boolean bl = object instanceof String;
                if (bl) {
                    object = view2.getTag();
                    Intrinsics.f(object, "null cannot be cast to non-null type kotlin.String");
                    object = (String)object;
                    Object object2 = this.d;
                    bl = object2.contains(object);
                    view2.setSelected(bl);
                    int n10 = ((ViewGroup)view2).getChildCount();
                    int n11 = 2;
                    if (n10 >= n11) {
                        object2 = ((ViewGroup)view2).getChildAt(0);
                        n11 = object2 instanceof GradientTextView;
                        View view3 = null;
                        if (n11 != 0) {
                            object2 = (GradientTextView)object2;
                        } else {
                            n10 = 0;
                            object2 = null;
                        }
                        if (object2 != null) {
                            Context context = view2.getContext();
                            String string2 = "getContext(...)";
                            Intrinsics.g(context, string2);
                            this.q0((GradientTextView)object2, context, bl);
                        }
                        if ((n10 = (view2 = ((ViewGroup)view2).getChildAt(1)) instanceof ImageView) != 0) {
                            view3 = view2;
                            view3 = (ImageView)view2;
                        }
                        if (view3 != null) {
                            n9 = bl ? R$drawable.ic_preferences_heart_selected : R$drawable.ic_preferences_heart_unselected;
                            ((ImageView)view3).setImageResource(n9);
                        }
                    }
                }
            }
            if ((n9 = view instanceof ViewGroup) == 0) continue;
            view = (ViewGroup)view;
            this.y0((ViewGroup)view);
        }
    }

    public final void A0(Function0 function0) {
        this.e = function0;
    }

    public final void B0(Function1 function1) {
        this.f = function1;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BottomDialogTheme;
        this.setStyle(0, n8);
    }

    public void onViewCreated(View view, Bundle object) {
        int n8;
        int n9;
        Intrinsics.h(view, "view");
        super.onViewCreated(view, (Bundle)object);
        object = this.getDialog();
        int n10 = 0;
        View view2 = null;
        if (object != null) {
            ((Dialog)object).setCancelable(false);
        }
        if ((object = this.getDialog()) != null && (object = ((Dialog)object).getWindow()) != null) {
            n9 = -2;
            ((Window)object).setLayout(-1, n9);
            n8 = 80;
            ((Window)object).setGravity(n8);
        }
        if ((object = this.c) == null) {
            return;
        }
        n8 = R$id.tvTitle;
        Object object2 = (TextView)view.findViewById(n8);
        String string2 = ((HomePreferencesConfig)object).getTitle();
        ((TextView)object2).setText(string2);
        n8 = R$id.tvSubtitle;
        object2 = (TextView)view.findViewById(n8);
        string2 = ((HomePreferencesConfig)object).getSubTitle();
        if (string2 != null && (n9 = (int)(StringsKt.q0(string2) ? 1 : 0)) == 0) {
            string2 = ((HomePreferencesConfig)object).getSubTitle();
            ((TextView)object2).setText(string2);
            ((View)object2).setVisibility(0);
        } else {
            n10 = 8;
            ((View)object2).setVisibility(n10);
        }
        n10 = R$id.btnClose;
        view2 = (View)view.findViewById(n10);
        object2 = new i(this);
        view2.setOnClickListener((View.OnClickListener)object2);
        n10 = R$id.btnConfirm;
        view2 = (TextView)view.findViewById(n10);
        this.g = view2;
        if (view2 != null) {
            object2 = new j(this);
            view2.setOnClickListener((View.OnClickListener)object2);
        }
        this.r0(view, (HomePreferencesConfig)object);
        this.C0();
    }

    public final void z0(HomePreferencesConfig homePreferencesConfig) {
        Intrinsics.h(homePreferencesConfig, "config");
        this.c = homePreferencesConfig;
        this.d.clear();
    }
}

