package com.transsion.search_pugc.speech;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentManager;
import bf.a;
import cf.f;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.util.d;
import com.transsion.search.R$drawable;
import com.transsion.search.R$mipmap;
import com.transsion.search.R$string;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ye.c;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J8\u0010\u0016\u001a\u00020\u000e2)\b\u0002\u0010\u0015\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\u0011¢\u0006\u0004\b\u0016\u0010\u0017R7\u0010\u001a\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/transsion/search_pugc/speech/SpeechRecognizerView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "getClassTag", "()Ljava/lang/String;", "Landroid/view/View;", "v", "", "onClick", "(Landroid/view/View;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "result", "callback", "setCallback", "(Lkotlin/jvm/functions/Function1;)V", "d", "Lkotlin/jvm/functions/Function1;", "mCallback", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SpeechRecognizerView extends AppCompatImageView implements View.OnClickListener {

    /* renamed from: d  reason: collision with root package name */
    private Function1 f64711d;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SpeechRecognizerView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final Unit d(SpeechRecognizerView speechRecognizerView) {
        AppCompatActivity appCompatActivity;
        q.f64745a.b();
        Context context = speechRecognizerView.getContext();
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            c.f50041a.e(appCompatActivity).b("android.permission.RECORD_AUDIO").b().c(new n(speechRecognizerView)).a(new o(speechRecognizerView, appCompatActivity));
        } else {
            f fVar = f.f64732a;
            String classTag = speechRecognizerView.getClassTag();
            fVar.a(classTag + " --> context as? AppCompatActivity == null");
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void e(SpeechRecognizerView speechRecognizerView, f fVar, List list, boolean z10, boolean z11) {
        Intrinsics.h(fVar, "scope");
        Intrinsics.h(list, "deniedList");
        if (z10) {
            if (z11) {
                fVar.c(list, new a((String) null, speechRecognizerView.getResources().getString(R$string.search_sr_permission_tip), speechRecognizerView.getResources().getString(R$string.search_sr_permission_setting), Integer.valueOf(R$mipmap.sr_icon_active), Integer.valueOf(R$color.white_20), 1, (DefaultConstructorMarker) null));
            } else {
                fVar.b(list);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void f(SpeechRecognizerView speechRecognizerView, AppCompatActivity appCompatActivity, boolean z10, List list, List list2) {
        Intrinsics.h(list, "grantedList");
        Intrinsics.h(list2, "deniedList");
        f fVar = f.f64732a;
        String classTag = speechRecognizerView.getClassTag();
        fVar.a(classTag + " --> allGranted = " + z10);
        if (z10) {
            SpeechRecognizerDialog I0 = new SpeechRecognizerDialog().I0(speechRecognizerView.f64711d);
            FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
            Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
            I0.show(supportFragmentManager, "SpeechRecognizerDialog");
        }
    }

    private final String getClassTag() {
        String simpleName = SpeechRecognizerView.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public static /* synthetic */ void setCallback$default(SpeechRecognizerView speechRecognizerView, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            function1 = null;
        }
        speechRecognizerView.setCallback(function1);
    }

    public void onClick(View view) {
        d.a(1000, new m(this));
    }

    public final void setCallback(Function1<? super String, Unit> function1) {
        this.f64711d = function1;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SpeechRecognizerView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SpeechRecognizerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        setOnClickListener(this);
        setBackgroundResource(R$drawable.sr_icon_microphone);
    }
}
