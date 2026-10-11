package com.transsion.postdetail.ui.dialog;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.appcompat.app.w;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.a0;
import com.transsion.postdetail.R$drawable;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$style;
import com.transsion.postdetail.bean.NegativeFeedbackAction;
import ej.f;
import hj.i;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;

/* compiled from: source */
public final class h extends w {

    /* renamed from: d  reason: collision with root package name */
    public static final a f58337d = new a((DefaultConstructorMarker) null);

    /* renamed from: e  reason: collision with root package name */
    private static final List f58338e = CollectionsKt.o("dislike_post", "dislike_category", "dislike_user", "report");

    /* renamed from: a  reason: collision with root package name */
    private final List f58339a;

    /* renamed from: b  reason: collision with root package name */
    private final String f58340b;

    /* renamed from: c  reason: collision with root package name */
    private Function1 f58341c;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(Context context, List list, String str) {
        super(context, R$style.NegativeFeedbackDialogTheme);
        Intrinsics.h(context, "context");
        Intrinsics.h(list, "actions");
        Intrinsics.h(str, "pageName");
        this.f58339a = list;
        this.f58340b = str;
    }

    private final void i(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("dialog_name", "post_feedback");
        hashMap.put("module_name", str2);
        i.f61672a.F(str, "feature_click", hashMap);
    }

    private final void k() {
        View findViewById;
        View findViewById2 = findViewById(R$id.dragHandle);
        if (findViewById2 != null && (findViewById = findViewById(R$id.llDialogRoot)) != null) {
            findViewById.post(new f(findViewById2, findViewById));
            findViewById2.setOnTouchListener(new g(new Ref.FloatRef(), findViewById, (float) a0.a(40.0f), this));
        }
    }

    /* access modifiers changed from: private */
    public static final void l(View view, View view2) {
        int a11 = a0.a(20.0f);
        Rect rect = new Rect();
        view.getHitRect(rect);
        rect.top -= a11;
        rect.bottom += a11;
        rect.left = 0;
        rect.right = view2.getWidth();
        view2.setTouchDelegate(new TouchDelegate(rect, view));
    }

    /* access modifiers changed from: private */
    public static final boolean m(Ref.FloatRef floatRef, View view, float f11, h hVar, View view2, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    view.setTranslationY(RangesKt.e(motionEvent.getRawY() - floatRef.element, 0.0f));
                    return true;
                } else if (action != 3) {
                    return false;
                }
            }
            if (motionEvent.getRawY() - floatRef.element > f11) {
                hVar.dismiss();
                return true;
            }
            view.animate().translationY(0.0f).setDuration(200).start();
            return true;
        }
        floatRef.element = motionEvent.getRawY();
        return true;
    }

    private final void n() {
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.llOptions);
        if (linearLayout != null) {
            int i11 = 0;
            for (Object next : this.f58339a) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.u();
                }
                NegativeFeedbackAction negativeFeedbackAction = (NegativeFeedbackAction) next;
                View inflate = LayoutInflater.from(getContext()).inflate(R$layout.item_negative_feedback_option, linearLayout, false);
                AppCompatImageView appCompatImageView = (AppCompatImageView) inflate.findViewById(R$id.ivOptionIcon);
                String iconUrl = negativeFeedbackAction.getIconUrl();
                if (iconUrl == null || iconUrl.length() == 0) {
                    appCompatImageView.setImageResource(R$drawable.ic_post_negative_feedback);
                } else {
                    f.a aVar = f.f61182a;
                    Context context = getContext();
                    Intrinsics.g(context, "getContext(...)");
                    f.b g11 = aVar.m(context).g(iconUrl);
                    Intrinsics.e(appCompatImageView);
                    g11.d(appCompatImageView);
                }
                ((AppCompatTextView) inflate.findViewById(R$id.tvOptionTitle)).setText(negativeFeedbackAction.getTitle());
                if (i11 > 0) {
                    ViewGroup.LayoutParams layoutParams = inflate.getLayoutParams();
                    Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams2.topMargin = a0.a(16.0f);
                    inflate.setLayoutParams(layoutParams2);
                }
                inflate.setOnClickListener(new e(this, i11, negativeFeedbackAction));
                linearLayout.addView(inflate);
                i11 = i12;
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void o(h hVar, int i11, NegativeFeedbackAction negativeFeedbackAction, View view) {
        Object obj;
        String str = hVar.f58340b;
        List list = f58338e;
        if (i11 < 0 || i11 >= list.size()) {
            obj = "";
        } else {
            obj = list.get(i11);
        }
        hVar.i(str, (String) obj);
        Function1 function1 = hVar.f58341c;
        if (function1 != null) {
            function1.invoke(negativeFeedbackAction);
        }
        hVar.dismiss();
    }

    public final void j(Function1 function1) {
        this.f58341c = function1;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.dialog_negative_feedback);
        setCanceledOnTouchOutside(true);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setWindowAnimations(R$style.NegativeFeedbackDialogAnimation);
            window.setDimAmount(0.42f);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams();
            }
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
        }
        n();
        k();
    }
}
