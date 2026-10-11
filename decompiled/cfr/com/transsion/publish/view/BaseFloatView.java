/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import com.transsion.publish.view.BaseFloatView$a;
import com.transsion.publish.view.BaseFloatView$b;
import com.transsion.publish.view.UploadView;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public class BaseFloatView
extends ConstraintLayout
implements Application.ActivityLifecycleCallbacks {
    public static final BaseFloatView$a Companion;
    public static final int MSG_AUTO_DISMISS_DOWNLOAD_STATUS_VIEW = 1;
    private ConstraintLayout$b a;
    private boolean b;
    private Activity c;
    private Handler d;

    static {
        BaseFloatView$a baseFloatView$a;
        Companion = baseFloatView$a = new BaseFloatView$a(null);
    }

    public BaseFloatView(Context object) {
        Intrinsics.h(object, "context");
        super((Context)object);
        this.d = object = new BaseFloatView$b(this);
    }

    public BaseFloatView(Context object, AttributeSet attributeSet) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet);
        this.d = object = new BaseFloatView$b(this);
    }

    public BaseFloatView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        this.d = object = new BaseFloatView$b(this);
    }

    private final void h(Activity callback) {
        String string2;
        boolean bl = this.b;
        if (!bl) {
            return;
        }
        Object object = callback.getClass().getSimpleName();
        bl = TextUtils.equals((CharSequence)object, string2 = "LaunchActivity");
        if (bl) {
            return;
        }
        object = this.c;
        bl = Intrinsics.c(object, callback);
        if (bl) {
            return;
        }
        this.c = callback;
        if ((callback = this.j((Activity)callback)) != null) {
            object = this.getParent();
            bl = object instanceof ViewGroup;
            if (bl) {
                object = this.getParent();
                string2 = "null cannot be cast to non-null type android.view.ViewGroup";
                Intrinsics.f(object, string2);
                object = (ViewGroup)object;
                ((ViewGroup)object).removeView(this);
            }
            if ((object = this.a) == null) {
                ((ViewGroup)callback).addView(this);
            } else {
                ((ViewGroup)callback).addView(this, (ViewGroup.LayoutParams)object);
            }
        }
    }

    private final void i(Activity object) {
        Object object2;
        boolean bl;
        if ((object == null || (bl = Intrinsics.c(object2 = this.c, object))) && (bl = (object = this.getParent()) instanceof ViewGroup)) {
            object = this.getParent();
            object2 = "null cannot be cast to non-null type android.view.ViewGroup";
            Intrinsics.f(object, (String)object2);
            object = (ViewGroup)object;
            ((ViewGroup)object).removeView(this);
        }
        this.c = null;
    }

    private final FrameLayout j(Activity object) {
        object = ((Activity)object).getWindow();
        object = ((Window)object).getDecorView();
        int n8 = 0x1020002;
        object = ((View)object).findViewById(n8);
        String string2 = "null cannot be cast to non-null type android.widget.FrameLayout";
        try {
            Intrinsics.f(object, string2);
            object = (FrameLayout)object;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            object = null;
        }
        return object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void dismiss() {
        Exception exception2;
        block3: {
            ContextWrapper contextWrapper;
            block2: {
                contextWrapper = null;
                try {
                    this.b = false;
                    contextWrapper = this.c;
                    if (contextWrapper == null || (contextWrapper = ((Activity)contextWrapper).getApplication()) == null) break block2;
                    ((Application)contextWrapper).unregisterActivityLifecycleCallbacks(this);
                }
                catch (Exception exception2) {
                    break block3;
                }
            }
            contextWrapper = null;
            this.i(null);
            Handler handler = this.d;
            handler.removeCallbacksAndMessages(null);
            return;
        }
        a$a a$a = lg.a.a;
        String string2 = UploadView.Companion.a();
        String string3 = exception2.getMessage();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("dismiss:");
        charSequence.append(string3);
        charSequence = charSequence.toString();
        int n8 = 4;
        a$a.f(a$a, string2, (String)charSequence, false, n8, null);
    }

    public final Activity getActivity() {
        return this.c;
    }

    public final Handler getH() {
        return this.d;
    }

    public final ConstraintLayout$b getLayoutParams() {
        return this.a;
    }

    public final boolean isShow() {
        return this.b;
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.h(activity, "activity");
    }

    public void onActivityDestroyed(Activity activity) {
        Intrinsics.h(activity, "activity");
        Activity activity2 = this.c;
        boolean bl = Intrinsics.c(activity2, activity);
        if (bl) {
            this.dismiss();
        }
    }

    public void onActivityPaused(Activity activity) {
        Intrinsics.h(activity, "activity");
    }

    public void onActivityResumed(Activity activity) {
        Intrinsics.h(activity, "activity");
        this.h(activity);
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Intrinsics.h(activity, "activity");
        Intrinsics.h(bundle, "outState");
    }

    public void onActivityStarted(Activity activity) {
        Intrinsics.h(activity, "activity");
    }

    public void onActivityStopped(Activity activity) {
        Intrinsics.h(activity, "activity");
    }

    public final void setActivity(Activity activity) {
        this.c = activity;
    }

    public final void setH(Handler handler) {
        Intrinsics.h(handler, "<set-?>");
        this.d = handler;
    }

    public final void setLayoutParams(ConstraintLayout$b constraintLayout$b) {
        this.a = constraintLayout$b;
    }

    public final void setShow(boolean bl) {
        this.b = bl;
    }

    public void show(Activity activity) {
        Intrinsics.h(activity, "activity");
        this.b = true;
        this.h(activity);
        activity.getApplication().registerActivityLifecycleCallbacks(this);
    }
}

