/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.baselib.helper.d;
import com.transsion.player.enum.ScaleMode;
import com.transsion.postdetail.R$mipmap;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.ui.view.ImmScaleView$a;
import com.transsion.postdetail.ui.view.ImmScaleView$b;
import com.transsion.postdetail.ui.view.a;
import hj.i;
import java.util.Map;
import jg.c;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

public final class ImmScaleView
extends AppCompatImageView {
    private String d;
    private String e;
    private String f;
    private ImmScaleView$a g;

    public ImmScaleView(Context object) {
        Intrinsics.h(object, "context");
        super((Context)object);
        object = com.transsion.baselib.helper.d.a.c();
        this.c((ScaleMode)((Object)object));
        a a9 = new a(this);
        c.c(this, 0L, a9, 1, null);
    }

    public ImmScaleView(Context object, AttributeSet attributeSet) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet);
        object = com.transsion.baselib.helper.d.a.c();
        this.c((ScaleMode)((Object)object));
        a a9 = new a(this);
        c.c(this, 0L, a9, 1, null);
    }

    public ImmScaleView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        object = com.transsion.baselib.helper.d.a.c();
        this.c((ScaleMode)((Object)object));
        a a9 = new a(this);
        c.c(this, 0L, a9, 1, null);
    }

    public static /* synthetic */ Unit a(ImmScaleView immScaleView, View view) {
        return ImmScaleView.b(immScaleView, view);
    }

    private static final Unit b(ImmScaleView object, View object2) {
        Object object3;
        int n8 = 2;
        int n9 = 1;
        Intrinsics.h(object2, "it");
        object2 = com.transsion.baselib.helper.d.a.c();
        Object object4 = ImmScaleView$b.a;
        int n10 = ((Enum)object2).ordinal();
        n10 = object4[n10];
        object4 = "getString(...)";
        if (n10 != n9) {
            if (n10 != n8) {
                object2 = ScaleMode.SCALE_ASPECT_FIT;
                object3 = ((View)object).getContext();
                int n11 = R$string.video_fit_screen;
                object3 = ((Context)object3).getString(n11);
                Intrinsics.g(object3, (String)object4);
            } else {
                object2 = ScaleMode.SCALE_TO_FILL;
                object3 = ((View)object).getContext();
                int n12 = R$string.video_stretch;
                object3 = ((Context)object3).getString(n12);
                Intrinsics.g(object3, (String)object4);
            }
        } else {
            object2 = ScaleMode.SCALE_ASPECT_FILL;
            object3 = ((View)object).getContext();
            int n13 = R$string.video_crop;
            object3 = ((Context)object3).getString(n13);
            Intrinsics.g(object3, (String)object4);
        }
        ((ImmScaleView)object).c((ScaleMode)((Object)object2));
        object4 = ((ImmScaleView)object).g;
        if (object4 != null) {
            object4.a((ScaleMode)((Object)object2), (String)object3);
        }
        if ((object4 = (Object)((ImmScaleView)object).d) != null) {
            object3 = i.a;
            Pair pair = new Pair("module_name", "scale_mode");
            String string2 = ((ImmScaleView)object).e;
            Pair pair2 = new Pair("subject_id", string2);
            object = ((ImmScaleView)object).f;
            Pair pair3 = new Pair("ops", object);
            object2 = String.valueOf(((ScaleMode)((Object)object2)).getValue());
            object = new Pair("type", object2);
            n10 = 4;
            object2 = new Pair[n10];
            string2 = null;
            object2[0] = pair;
            object2[n9] = pair2;
            object2[n8] = pair3;
            n8 = 3;
            object2[n8] = object;
            object = MapsKt.m((Pair[])object2);
            ((i)object3).p((String)object4, (Map)object);
        }
        return Unit.a;
    }

    private final void c(ScaleMode scaleMode) {
        com.transsion.baselib.helper.d.a.f(scaleMode);
        int[] nArray = ImmScaleView$b.a;
        int n8 = scaleMode.ordinal();
        n8 = nArray[n8];
        int n9 = 2;
        if (n8 != n9) {
            n9 = 3;
            if (n8 != n9) {
                n8 = R$mipmap.ic_video_stretch;
                this.setImageResource(n8);
            } else {
                n8 = R$mipmap.ic_video_crop;
                this.setImageResource(n8);
            }
        } else {
            n8 = R$mipmap.ic_video_fit_screen;
            this.setImageResource(n8);
        }
    }

    public final ImmScaleView$a getOnModelChangeListener() {
        return this.g;
    }

    public final void setOnModelChangeListener(ImmScaleView$a immScaleView$a) {
        this.g = immScaleView$a;
    }

    public final void setOps(String string2) {
        this.f = string2;
    }

    public final void setPageParams(String string2, String string3) {
        Intrinsics.h(string3, "subjectId");
        this.d = string2;
        this.e = string3;
    }
}

