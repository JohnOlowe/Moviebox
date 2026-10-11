/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.speech;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.d;
import com.transsion.search.R$drawable;
import com.transsion.search.R$mipmap;
import com.transsion.search.R$string;
import com.transsion.search_pugc.speech.SpeechRecognizerDialog;
import com.transsion.search_pugc.speech.f;
import com.transsion.search_pugc.speech.m;
import com.transsion.search_pugc.speech.n;
import com.transsion.search_pugc.speech.o;
import com.transsion.search_pugc.speech.q;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ye.a;
import ze.b;
import ze.c;

public final class SpeechRecognizerView
extends AppCompatImageView
implements View.OnClickListener {
    private Function1 d;

    public SpeechRecognizerView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public SpeechRecognizerView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        super(context, attributeSet);
        this.setOnClickListener(this);
        int n8 = R$drawable.sr_icon_microphone;
        this.setBackgroundResource(n8);
    }

    public /* synthetic */ SpeechRecognizerView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public static /* synthetic */ void a(SpeechRecognizerView speechRecognizerView, AppCompatActivity appCompatActivity, boolean bl, List list2, List list3) {
        SpeechRecognizerView.f(speechRecognizerView, appCompatActivity, bl, list2, list3);
    }

    public static /* synthetic */ Unit b(SpeechRecognizerView speechRecognizerView) {
        return SpeechRecognizerView.d(speechRecognizerView);
    }

    public static /* synthetic */ void c(SpeechRecognizerView speechRecognizerView, cf.f f9, List list2, boolean bl, boolean bl2) {
        SpeechRecognizerView.e(speechRecognizerView, f9, list2, bl, bl2);
    }

    private static final Unit d(SpeechRecognizerView object) {
        q.a.b();
        Object object2 = ((View)object).getContext();
        boolean bl = object2 instanceof AppCompatActivity;
        object2 = bl ? (AppCompatActivity)object2 : null;
        if (object2 != null) {
            Object object3 = ye.c.a.e((FragmentActivity)object2);
            Object object4 = new String[]{"android.permission.RECORD_AUDIO"};
            object3 = ((a)object3).b((String)object4).b();
            object4 = new n((SpeechRecognizerView)object);
            object3 = object3.c((b)object4);
            object4 = new o((SpeechRecognizerView)object, (AppCompatActivity)object2);
            object3.a((c)object4);
        } else {
            object2 = f.a;
            object = ((SpeechRecognizerView)object).getClassTag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append(" --> context as? AppCompatActivity == null");
            object = stringBuilder.toString();
            ((f)object2).a((String)object);
        }
        return Unit.a;
    }

    private static final void e(SpeechRecognizerView object, cf.f f9, List list2, boolean bl, boolean bl2) {
        Intrinsics.h(f9, "scope");
        String string2 = "deniedList";
        Intrinsics.h(list2, string2);
        if (!bl) {
            return;
        }
        if (bl2) {
            Resources resources = ((View)object).getResources();
            int n8 = R$string.search_sr_permission_tip;
            String string3 = resources.getString(n8);
            object = ((View)object).getResources();
            int n9 = R$string.search_sr_permission_setting;
            String string4 = ((Resources)object).getString(n9);
            Integer n10 = R$mipmap.sr_icon_active;
            Integer n11 = R$color.white_20;
            bf.a a9 = new bf.a(null, string3, string4, n10, n11, 1, null);
            f9.c(list2, a9);
            return;
        }
        f9.b(list2);
    }

    private static final void f(SpeechRecognizerView object, AppCompatActivity object2, boolean bl, List object3, List object4) {
        Intrinsics.h(object3, "grantedList");
        Intrinsics.h(object4, "deniedList");
        object3 = f.a;
        object4 = ((SpeechRecognizerView)object).getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object4);
        stringBuilder.append(" --> allGranted = ");
        stringBuilder.append(bl);
        object4 = stringBuilder.toString();
        ((f)object3).a((String)object4);
        if (bl) {
            Object object5 = new SpeechRecognizerDialog();
            object = ((SpeechRecognizerView)object).d;
            object = ((SpeechRecognizerDialog)object5).I0((Function1)object);
            object2 = ((FragmentActivity)object2).getSupportFragmentManager();
            Intrinsics.g(object2, "getSupportFragmentManager(...)");
            object5 = "SpeechRecognizerDialog";
            ((BaseDialog)object).show((FragmentManager)object2, (String)object5);
        }
    }

    private final String getClassTag() {
        String string2 = SpeechRecognizerView.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public static /* synthetic */ void setCallback$default(SpeechRecognizerView speechRecognizerView, Function1 function1, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            function1 = null;
        }
        speechRecognizerView.setCallback(function1);
    }

    public void onClick(View object) {
        object = new m(this);
        com.transsion.baseui.util.d.a(1000L, (Function0)object);
    }

    public final void setCallback(Function1 function1) {
        this.d = function1;
    }
}

