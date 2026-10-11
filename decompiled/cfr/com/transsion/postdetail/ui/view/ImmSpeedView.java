/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.transsion.baselib.helper.d;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.postdetail.R$drawable;
import com.transsion.postdetail.ui.dialog.SpeedConfigDialog;
import com.transsion.postdetail.ui.view.b;
import hj.i;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

public final class ImmSpeedView
extends AppCompatTextView {
    private String a;
    private String b;
    private String c;
    private boolean d;
    private boolean e;

    public ImmSpeedView(Context object) {
        Intrinsics.h(object, "context");
        super((Context)object);
        float f9 = com.transsion.baselib.helper.d.a.d();
        boolean bl = true;
        this.updateSpeed(f9, bl);
        object = new b(this);
        this.setOnClickListener((View.OnClickListener)object);
        this.d = bl;
    }

    public ImmSpeedView(Context object, AttributeSet attributeSet) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet);
        float f9 = com.transsion.baselib.helper.d.a.d();
        boolean bl = true;
        this.updateSpeed(f9, bl);
        object = new b(this);
        this.setOnClickListener((View.OnClickListener)object);
        this.d = bl;
    }

    public ImmSpeedView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        float f9 = com.transsion.baselib.helper.d.a.d();
        boolean bl = true;
        this.updateSpeed(f9, bl);
        object = new b(this);
        this.setOnClickListener((View.OnClickListener)object);
        this.d = bl;
    }

    public static /* synthetic */ void b(ImmSpeedView immSpeedView, View view) {
        ImmSpeedView.c(immSpeedView, view);
    }

    private static final void c(ImmSpeedView object, View object2) {
        object2 = ((ImmSpeedView)object).a;
        if (object2 != null) {
            i i8 = i.a;
            Object object3 = new Pair("module_name", "speed");
            Pair[] pairArray = ((ImmSpeedView)object).b;
            Pair pair = new Pair("subject_id", pairArray);
            Pair pair2 = new Pair("type", "0");
            int n8 = 3;
            pairArray = new Pair[n8];
            pairArray[0] = object3;
            pairArray[1] = pair;
            int n9 = 2;
            pairArray[n9] = pair2;
            object3 = MapsKt.m(pairArray);
            i8.p((String)object2, (Map)object3);
        }
        object2 = new SpeedConfigDialog();
        boolean bl = ((ImmSpeedView)object).e;
        ((SpeedConfigDialog)object2).q0(bl);
        object = ((View)object).getContext();
        Intrinsics.f(object, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        object = ((FragmentActivity)object).getSupportFragmentManager();
        Intrinsics.g(object, "getSupportFragmentManager(...)");
        ((BaseDialog)object2).show((FragmentManager)object, "SpeedConfigDialog");
    }

    public static /* synthetic */ void updateSpeed$default(ImmSpeedView immSpeedView, float f9, boolean bl, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = false;
        }
        immSpeedView.updateSpeed(f9, bl);
    }

    public final boolean getPkStyle() {
        return this.d;
    }

    public final boolean isPortrait() {
        return this.e;
    }

    public final void setOps(String string2) {
        this.c = string2;
    }

    public final void setPageParams(String string2, String string3) {
        Intrinsics.h(string3, "subjectId");
        this.a = string2;
        this.b = string3;
    }

    public final void setPkStyle(boolean bl) {
        this.d = bl;
    }

    public final void setPortrait(boolean bl) {
        this.e = bl;
    }

    public final void updateSpeed(float f9, boolean bl) {
        String string2;
        Object object;
        int n8 = 0;
        int n9 = 1;
        float f10 = 1.0f;
        float f11 = f9 == f10 ? 0 : (f9 < f10 ? -1 : 1);
        boolean bl2 = false;
        float f12 = 0.0f;
        Object object2 = null;
        if (f11 == false && (f11 = (float)this.d) == false) {
            f11 = R$drawable.ic_player_speed;
            this.setBackgroundResource((int)f11);
            this.setText(null);
        } else {
            this.setBackground(null);
            object = StringCompanionObject.a;
            f11 = (int)f9;
            f12 = f11;
            float f13 = f12 == f9 ? 0 : (f12 < f9 ? -1 : 1);
            object = f13 == false ? String.valueOf((int)f11) : String.valueOf(f9);
            object2 = new Object[n9];
            object2[0] = object;
            object = Arrays.copyOf(object2, n9);
            object = String.format("%sx", (Object[])object);
            object2 = "format(...)";
            Intrinsics.g(object, (String)object2);
            this.setText((CharSequence)object);
        }
        if (!bl && (string2 = this.a) != null) {
            object = i.a;
            object2 = new Pair("module_name", "speed");
            Object object3 = this.b;
            Pair pair = new Pair("subject_id", object3);
            String string3 = this.c;
            Pair pair2 = new Pair("ops", string3);
            string3 = "type";
            Object object4 = String.valueOf(f9);
            object3 = new Pair(string3, object4);
            int n10 = 4;
            f9 = 5.6E-45f;
            object4 = new Pair[n10];
            object4[0] = object2;
            object4[n9] = pair;
            object4[2] = pair2;
            n8 = 3;
            object4[n8] = object3;
            object4 = MapsKt.m(object4);
            ((i)object).p(string2, (Map)object4);
        }
    }
}

