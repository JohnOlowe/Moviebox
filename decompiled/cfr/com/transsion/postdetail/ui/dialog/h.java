/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.dialog;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.w;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.a0;
import com.transsion.postdetail.R$drawable;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$style;
import com.transsion.postdetail.bean.NegativeFeedbackAction;
import com.transsion.postdetail.ui.dialog.e;
import com.transsion.postdetail.ui.dialog.f;
import com.transsion.postdetail.ui.dialog.g;
import com.transsion.postdetail.ui.dialog.h$a;
import ej.f$a;
import ej.f$b;
import hj.i;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.ranges.RangesKt;

public final class h
extends w {
    public static final h$a d;
    private static final List e;
    private final List a;
    private final String b;
    private Function1 c;

    static {
        h$a h$a;
        d = h$a = new h$a(null);
        e = CollectionsKt.o("dislike_post", "dislike_category", "dislike_user", "report");
    }

    public h(Context context, List list2, String string2) {
        Intrinsics.h(context, "context");
        Intrinsics.h(list2, "actions");
        Intrinsics.h(string2, "pageName");
        int n8 = R$style.NegativeFeedbackDialogTheme;
        super(context, n8);
        this.a = list2;
        this.b = string2;
    }

    public static /* synthetic */ boolean f(Ref$FloatRef ref$FloatRef, View view, float f9, h h9, View view2, MotionEvent motionEvent) {
        return h.m(ref$FloatRef, view, f9, h9, view2, motionEvent);
    }

    public static /* synthetic */ void g(h h9, int n8, NegativeFeedbackAction negativeFeedbackAction, View view) {
        h.o(h9, n8, negativeFeedbackAction, view);
    }

    public static /* synthetic */ void h(View view, View view2) {
        h.l(view, view2);
    }

    private final void i(String string2, String string3) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("dialog_name", "post_feedback");
        hashMap.put("module_name", string3);
        i.a.F(string2, "feature_click", hashMap);
    }

    private final void k() {
        int n8 = R$id.dragHandle;
        View view = this.findViewById(n8);
        if (view == null) {
            return;
        }
        int n9 = R$id.llDialogRoot;
        View view2 = this.findViewById(n9);
        if (view2 == null) {
            return;
        }
        float f9 = a0.a(40.0f);
        Object object = new f(view, view2);
        view2.post((Runnable)object);
        object = new Ref$FloatRef();
        g g9 = new g((Ref$FloatRef)object, view2, f9, this);
        view.setOnTouchListener(g9);
    }

    private static final void l(View view, View view2) {
        int n8;
        int n9 = a0.a(20.0f);
        Rect rect = new Rect();
        view.getHitRect(rect);
        rect.top = n8 = rect.top - n9;
        rect.bottom = n8 = rect.bottom + n9;
        rect.left = 0;
        rect.right = n9 = view2.getWidth();
        TouchDelegate touchDelegate = new TouchDelegate(rect, view);
        view2.setTouchDelegate(touchDelegate);
    }

    private static final boolean m(Ref$FloatRef object, View view, float f9, h h9, View view2, MotionEvent motionEvent) {
        int n8;
        block5: {
            float f10;
            block2: {
                block3: {
                    block4: {
                        int n9 = motionEvent.getAction();
                        n8 = 1;
                        if (n9 == 0) break block2;
                        if (n9 == n8) break block3;
                        int n10 = 2;
                        if (n9 == n10) break block4;
                        n10 = 3;
                        if (n9 == n10) break block3;
                        n8 = 0;
                        break block5;
                    }
                    f9 = motionEvent.getRawY();
                    float f11 = ((Ref$FloatRef)object).element;
                    f9 -= f11;
                    f11 = RangesKt.e(f9, 0.0f);
                    view.setTranslationY(f11);
                    break block5;
                }
                float f12 = motionEvent.getRawY();
                float f13 = ((Ref$FloatRef)object).element;
                float f14 = (f12 -= f13) - f9;
                float f15 = f14 == 0.0f ? 0 : (f14 > 0.0f ? 1 : -1);
                if (f15 > 0) {
                    h9.dismiss();
                } else {
                    object = view.animate().translationY(0.0f);
                    long l8 = 200L;
                    object = ((ViewPropertyAnimator)object).setDuration(l8);
                    ((ViewPropertyAnimator)object).start();
                }
                break block5;
            }
            ((Ref$FloatRef)object).element = f10 = motionEvent.getRawY();
        }
        return n8 != 0;
    }

    private final void n() {
        boolean bl;
        int n8 = R$id.llOptions;
        LinearLayout linearLayout = (LinearLayout)this.findViewById(n8);
        if (linearLayout == null) {
            return;
        }
        Iterator iterator = ((Iterable)this.a).iterator();
        int n9 = 0;
        while (bl = iterator.hasNext()) {
            int n10;
            int n11;
            Object object = iterator.next();
            int n12 = n9 + 1;
            if (n9 < 0) {
                CollectionsKt.u();
            }
            object = (NegativeFeedbackAction)object;
            Object object2 = LayoutInflater.from(this.getContext());
            int n13 = R$layout.item_negative_feedback_option;
            object2 = ((LayoutInflater)object2).inflate(n13, (ViewGroup)linearLayout, false);
            n13 = R$id.ivOptionIcon;
            Object object3 = (AppCompatImageView)((View)object2).findViewById(n13);
            Object object4 = ((NegativeFeedbackAction)object).getIconUrl();
            if (object4 != null && (n11 = object4.length()) != 0) {
                Object object5 = ej.f.a;
                Context context = this.getContext();
                String string2 = "getContext(...)";
                Intrinsics.g(context, string2);
                object5 = ((f$a)object5).m(context);
                object4 = ((f$b)object5).g((String)object4);
                Intrinsics.e(object3);
                ((f$b)object4).d((ImageView)object3);
            } else {
                n10 = R$drawable.ic_post_negative_feedback;
                ((AppCompatImageView)object3).setImageResource(n10);
            }
            n13 = R$id.tvOptionTitle;
            object3 = (AppCompatTextView)((View)object2).findViewById(n13);
            object4 = ((NegativeFeedbackAction)object).getTitle();
            ((TextView)object3).setText((CharSequence)object4);
            if (n9 > 0) {
                object3 = ((View)object2).getLayoutParams();
                object4 = "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams";
                Intrinsics.f(object3, (String)object4);
                object3 = (LinearLayout.LayoutParams)object3;
                float f9 = 16.0f;
                ((LinearLayout.LayoutParams)object3).topMargin = n10 = a0.a(f9);
                ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object3);
            }
            object3 = new e(this, n9, (NegativeFeedbackAction)object);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
            linearLayout.addView((View)object2);
            n9 = n12;
        }
    }

    private static final void o(h h9, int n8, NegativeFeedbackAction negativeFeedbackAction, View object) {
        int n9;
        object = h9.b;
        List list2 = e;
        Object object2 = n8 >= 0 && n8 < (n9 = list2.size()) ? list2.get(n8) : "";
        h9.i((String)object, (String)object2);
        object2 = h9.c;
        if (object2 != null) {
            object2.invoke(negativeFeedbackAction);
        }
        h9.dismiss();
    }

    public final void j(Function1 function1) {
        this.c = function1;
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        int bl = R$layout.dialog_negative_feedback;
        this.setContentView(bl);
        boolean bl2 = true;
        this.setCanceledOnTouchOutside(bl2);
        object = this.getWindow();
        if (object != null) {
            int n8;
            ((Window)object).setGravity(80);
            int n9 = R$style.NegativeFeedbackDialogAnimation;
            ((Window)object).setWindowAnimations(n9);
            n9 = 1054280253;
            float f9 = 0.42f;
            ((Window)object).setDimAmount(f9);
            WindowManager.LayoutParams layoutParams = ((Window)object).getAttributes();
            if (layoutParams == null) {
                layoutParams = new WindowManager.LayoutParams();
            }
            layoutParams.width = -1;
            layoutParams.height = n8 = -2;
            ((Window)object).setAttributes(layoutParams);
        }
        this.n();
        this.k();
    }
}

