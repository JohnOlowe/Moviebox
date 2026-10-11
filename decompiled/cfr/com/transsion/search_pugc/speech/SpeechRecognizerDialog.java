/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.speech;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.RecognitionListener;
import android.speech.SpeechRecognizer;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.search.R$layout;
import com.transsion.search.R$string;
import com.transsion.search_pugc.speech.SpeechRecognizerDialog$a;
import com.transsion.search_pugc.speech.SpeechRecognizerDialog$onResult$1;
import com.transsion.search_pugc.speech.SpeechRecognizerVolumeCircleView;
import com.transsion.search_pugc.speech.SpeechRecognizerVolumeCircleView$MicState;
import com.transsion.search_pugc.speech.c;
import com.transsion.search_pugc.speech.f;
import com.transsion.search_pugc.speech.g;
import com.transsion.search_pugc.speech.h;
import com.transsion.search_pugc.speech.i;
import com.transsion.search_pugc.speech.j;
import com.transsion.search_pugc.speech.k;
import com.transsion.search_pugc.speech.l;
import com.transsion.search_pugc.speech.q;
import com.transsion.wrapperad.R$color;
import hj.b;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class SpeechRecognizerDialog
extends BaseDialog {
    private c c;
    private String d;
    private rq.b e;
    private Function1 f;
    private SpeechRecognizer g;
    private boolean h;
    private final Handler i;
    private final b j;

    public SpeechRecognizerDialog() {
        int n8 = R$layout.dialog_speech_recognizer_layout;
        super(n8);
        this.d = "";
        Looper looper = Looper.getMainLooper();
        Object object = new Handler(looper);
        this.i = object;
        this.j = object = new b("sr_dialog", false, 2, null);
    }

    public static final /* synthetic */ void A0(SpeechRecognizerDialog speechRecognizerDialog, String string2) {
        speechRecognizerDialog.d = string2;
    }

    public static final /* synthetic */ void B0(SpeechRecognizerDialog speechRecognizerDialog, String string2, boolean bl) {
        speechRecognizerDialog.P0(string2, bl);
    }

    private final int C0() {
        int n8 = ((Context)Utils.a()).getResources().getDisplayMetrics().heightPixels;
        int n9 = n8 / 3;
        return n8 - n9;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void D0() {
        Object object;
        Object object2;
        block9: {
            Throwable throwable2;
            block8: {
                block7: {
                    object2 = null;
                    try {
                        object = Result.Companion;
                        object = this.g;
                        if (object == null) break block7;
                        ((SpeechRecognizer)object).cancel();
                    }
                    catch (Throwable throwable2) {
                        break block8;
                    }
                }
                if ((object = this.g) != null) {
                    ((SpeechRecognizer)object).destroy();
                    object = Unit.a;
                } else {
                    object = null;
                }
                Result.constructor-impl(object);
                break block9;
            }
            object = ResultKt.a(throwable2);
            Result.constructor-impl(object);
        }
        object = this.c;
        if (object != null) {
            object2 = this.getContext();
            object2 = ((c)object).e((Context)object2);
        }
        this.g = object2;
        if (object2 != null) {
            object = new SpeechRecognizerDialog$a(this);
            ((SpeechRecognizer)object2).setRecognitionListener((RecognitionListener)object);
        }
        if ((object2 = this.e) != null && (object2 = ((rq.b)object2).g) != null) {
            object = new k(this, (SpeechRecognizerVolumeCircleView)object2);
            ((View)object2).post((Runnable)object);
        }
    }

    private static final void E0(SpeechRecognizerDialog object, SpeechRecognizerVolumeCircleView speechRecognizerVolumeCircleView) {
        object = ((SpeechRecognizerDialog)object).c;
        if (object != null) {
            ((c)object).k();
        }
        speechRecognizerVolumeCircleView.performClick();
    }

    private final void F0(String string2) {
        q.a.e();
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        SpeechRecognizerDialog$onResult$1 speechRecognizerDialog$onResult$1 = new SpeechRecognizerDialog$onResult$1(this, string2, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, speechRecognizerDialog$onResult$1, 3, null);
    }

    private static final Unit G0(SpeechRecognizerDialog speechRecognizerDialog) {
        speechRecognizerDialog.h = false;
        f f9 = com.transsion.search_pugc.speech.f.a;
        String string2 = speechRecognizerDialog.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onViewCreated() --> setCallback{} --> \u91cd\u65b0\u83b7\u53d6\u8bed\u97f3\u8bc6\u522b\u5bf9\u8c61 --> initSpeechRecognizer()");
        string2 = stringBuilder.toString();
        f9.a(string2);
        speechRecognizerDialog.D0();
        return Unit.a;
    }

    private final void H0() {
        this.i.removeCallbacksAndMessages(null);
    }

    private final void J0() {
        View.OnClickListener onClickListener;
        Object object = this.e;
        if (object != null && (object = ((rq.b)object).b) != null) {
            onClickListener = new i(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = this.e) != null && (object = ((rq.b)object).g) != null) {
            onClickListener = new j(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    private static final void K0(SpeechRecognizerDialog speechRecognizerDialog, View view) {
        q.a.a();
        speechRecognizerDialog.dismissAllowingStateLoss();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final void L0(SpeechRecognizerDialog speechRecognizerDialog, View object) {
        int n8;
        boolean bl;
        block7: {
            block8: {
                Throwable throwable2;
                Object object2;
                block5: {
                    block4: {
                        block3: {
                            block6: {
                                bl = speechRecognizerDialog.h;
                                n8 = 1;
                                if (!bl) break block6;
                                object = speechRecognizerDialog.g;
                                if (object != null) {
                                    ((SpeechRecognizer)object).stopListening();
                                }
                                speechRecognizerDialog.H0();
                                break block7;
                            }
                            object = new Intent("android.speech.action.RECOGNIZE_SPEECH");
                            ((Intent)object).putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
                            String string2 = Locale.getDefault().toLanguageTag();
                            object2 = "android.speech.extra.LANGUAGE";
                            ((Intent)object).putExtra((String)object2, string2);
                            ((Intent)object).putExtra("android.speech.extra.PARTIAL_RESULTS", n8 != 0);
                            string2 = null;
                            try {
                                object2 = Result.Companion;
                                object2 = speechRecognizerDialog.g;
                                if (object2 == null) break block3;
                                ((SpeechRecognizer)object2).startListening((Intent)object);
                                object = Unit.a;
                                break block4;
                            }
                            catch (Throwable throwable2) {
                                break block5;
                            }
                        }
                        bl = false;
                        object = null;
                    }
                    Result.constructor-impl(object);
                    break block8;
                }
                object2 = Result.Companion;
                Object object3 = ResultKt.a(throwable2);
                Result.constructor-impl(object3);
            }
            long l8 = 0L;
            SpeechRecognizerDialog.N0(speechRecognizerDialog, l8, n8, null);
            speechRecognizerDialog.initView();
        }
        speechRecognizerDialog.h = bl = speechRecognizerDialog.h ^ n8;
    }

    private final void M0(long l8) {
        this.H0();
        Handler handler = this.i;
        l l9 = new l(this);
        handler.postDelayed(l9, l8);
    }

    static /* synthetic */ void N0(SpeechRecognizerDialog speechRecognizerDialog, long l8, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            l8 = 5000L;
        }
        speechRecognizerDialog.M0(l8);
    }

    private static final void O0(SpeechRecognizerDialog object) {
        Object object2 = ((SpeechRecognizerDialog)object).g;
        if (object2 != null) {
            ((SpeechRecognizer)object2).stopListening();
        }
        object2 = com.transsion.search_pugc.speech.f.a;
        object = ((BaseDialog)object).getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> setSpeechTimeout() --> \u8bed\u97f3\u8bc6\u522b\u8d85\u65f6");
        object = stringBuilder.toString();
        ((f)object2).a((String)object);
    }

    private final void P0(String string2, boolean bl) {
        Object object;
        if (bl) {
            bl = false;
            object = null;
            this.h = false;
        }
        if (bl = TextUtils.isEmpty(string2)) {
            return;
        }
        object = this.e;
        if (object != null && (object = ((rq.b)object).d) != null) {
            ((TextView)object).setText(string2);
        }
    }

    static /* synthetic */ void Q0(SpeechRecognizerDialog speechRecognizerDialog, String string2, boolean bl, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = true;
        }
        speechRecognizerDialog.P0(string2, bl);
    }

    private final void initView() {
        int n8;
        Object object = ((Context)Utils.a()).getResources();
        int n9 = R$string.search_sr_speak_now;
        object = ((Resources)object).getString(n9);
        Intrinsics.g(object, "getString(...)");
        n9 = 0;
        Object object2 = null;
        this.P0((String)object, false);
        object = this.e;
        if (object != null && (object = ((rq.b)object).g) != null) {
            object2 = SpeechRecognizerVolumeCircleView$MicState.ACTIVE;
            ((SpeechRecognizerVolumeCircleView)object).setMicState((SpeechRecognizerVolumeCircleView$MicState)((Object)object2));
        }
        if ((object = this.e) != null && (object = ((rq.b)object).e) != null) {
            object2 = ((Context)Utils.a()).getResources();
            n8 = R$string.search_sr_tap_try_tip_avatar;
            object2 = ((Resources)object2).getString(n8);
            ((TextView)object).setText((CharSequence)object2);
        }
        if ((object = this.e) != null && (object = ((rq.b)object).g) != null) {
            object2 = ((Context)Utils.a()).getResources();
            n8 = R$color.white_40;
            n9 = ((Resources)object2).getColor(n8);
            ((SpeechRecognizerVolumeCircleView)object).setActiveCircleColor(n9);
        }
        if ((object = this.e) != null && (object = ((rq.b)object).g) != null) {
            n9 = Color.parseColor("#2166E5");
            String string2 = "#1DD171";
            n8 = Color.parseColor(string2);
            object2 = new int[]{n9, n8};
            ((SpeechRecognizerVolumeCircleView)object).setLoadingGradientColors((int[])object2);
        }
    }

    public static /* synthetic */ void n0(SpeechRecognizerDialog speechRecognizerDialog, View view) {
        SpeechRecognizerDialog.K0(speechRecognizerDialog, view);
    }

    public static /* synthetic */ void o0(SpeechRecognizerDialog speechRecognizerDialog, View view) {
        SpeechRecognizerDialog.L0(speechRecognizerDialog, view);
    }

    public static /* synthetic */ Unit p0(SpeechRecognizerDialog speechRecognizerDialog) {
        return SpeechRecognizerDialog.G0(speechRecognizerDialog);
    }

    public static /* synthetic */ void q0(SpeechRecognizerDialog speechRecognizerDialog, SpeechRecognizerVolumeCircleView speechRecognizerVolumeCircleView) {
        SpeechRecognizerDialog.E0(speechRecognizerDialog, speechRecognizerVolumeCircleView);
    }

    public static /* synthetic */ void r0(SpeechRecognizerDialog speechRecognizerDialog) {
        SpeechRecognizerDialog.O0(speechRecognizerDialog);
    }

    public static final /* synthetic */ rq.b s0(SpeechRecognizerDialog speechRecognizerDialog) {
        return speechRecognizerDialog.e;
    }

    public static final /* synthetic */ c t0(SpeechRecognizerDialog speechRecognizerDialog) {
        return speechRecognizerDialog.c;
    }

    public static final /* synthetic */ Function1 u0(SpeechRecognizerDialog speechRecognizerDialog) {
        return speechRecognizerDialog.f;
    }

    public static final /* synthetic */ String v0(SpeechRecognizerDialog speechRecognizerDialog) {
        return speechRecognizerDialog.d;
    }

    public static final /* synthetic */ boolean w0(SpeechRecognizerDialog speechRecognizerDialog) {
        return speechRecognizerDialog.h;
    }

    public static final /* synthetic */ void x0(SpeechRecognizerDialog speechRecognizerDialog, String string2) {
        speechRecognizerDialog.F0(string2);
    }

    public static final /* synthetic */ void y0(SpeechRecognizerDialog speechRecognizerDialog) {
        speechRecognizerDialog.H0();
    }

    public static final /* synthetic */ void z0(SpeechRecognizerDialog speechRecognizerDialog, Function1 function1) {
        speechRecognizerDialog.f = function1;
    }

    public final SpeechRecognizerDialog I0(Function1 function1) {
        this.f = function1;
        return this;
    }

    public b getLogViewConfig() {
        return this.j;
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        int n8 = R$style.BottomDialogTheme;
        this.setStyle(0, n8);
        object = com.transsion.search_pugc.speech.f.a;
        String string2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onCreate() --> \u5c55\u793a\u5f39\u7a97\u7ec4\u4ef6");
        string2 = stringBuilder.toString();
        ((f)object).a(string2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onDismiss(DialogInterface object) {
        Object object2;
        Object object3;
        block6: {
            Throwable throwable2;
            block5: {
                block4: {
                    block3: {
                        object3 = "dialog";
                        Intrinsics.h(object, (String)object3);
                        super.onDismiss((DialogInterface)object);
                        object = null;
                        try {
                            object3 = Result.Companion;
                            object3 = this.g;
                            if (object3 == null) break block3;
                            ((SpeechRecognizer)object3).destroy();
                            object3 = Unit.a;
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    object3 = null;
                }
                Result.constructor-impl(object3);
                break block6;
            }
            object2 = Result.Companion;
            object3 = ResultKt.a(throwable2);
            Result.constructor-impl(object3);
        }
        object3 = this.f;
        if (object3 != null) {
            object3 = (Unit)object3.invoke(null);
        }
        this.f = null;
        object = com.transsion.search_pugc.speech.f.a;
        object3 = this.getClassTag();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append(" --> onDismiss() --> \u8bed\u97f3\u8bc6\u522b\u5f39\u7a97\u5173\u95ed \u91ca\u653e\u8d44\u6e90");
        object3 = ((StringBuilder)object2).toString();
        ((f)object).a((String)object3);
    }

    public void onPause() {
        super.onPause();
        SpeechRecognizer speechRecognizer = this.g;
        if (speechRecognizer != null) {
            speechRecognizer.cancel();
        }
    }

    public void onViewCreated(View object, Bundle object2) {
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.onViewCreated((View)object, (Bundle)object2);
        object2 = this.getDialog();
        if (object2 != null) {
            boolean bl = false;
            string2 = null;
            ((Dialog)object2).setCancelable(false);
        }
        if ((object2 = this.getDialog()) != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            int n8;
            ((Window)object2).setGravity(80);
            ((Window)object2).setDimAmount(0.5f);
            string2 = null;
            ((Window)object2).setBackgroundDrawable(null);
            int n9 = R$style.BaseBottomDialogAnimation;
            ((Window)object2).setWindowAnimations(n9);
            int n10 = -1;
            int n11 = -2;
            ((Window)object2).setLayout(n10, n11);
            object2 = ((Window)object2).getAttributes();
            if (object2 == null) {
                object2 = new WindowManager.LayoutParams();
            }
            ((WindowManager.LayoutParams)object2).height = n8 = this.C0();
        }
        this.e = object = rq.b.a((View)object);
        this.initView();
        this.J0();
        this.c = object = new c();
        object2 = new h(this);
        ((c)object).j((Function0)object2);
        this.D0();
        object = com.transsion.search_pugc.speech.f.a;
        object2 = this.getClassTag();
        boolean bl = com.transsion.search_pugc.speech.g.a.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> onViewCreated() --> \u8bed\u97f3\u8bc6\u522b\u662f\u5426\u53ef\u7528 = ");
        stringBuilder.append(bl);
        object2 = stringBuilder.toString();
        ((f)object).b((String)object2);
    }
}

