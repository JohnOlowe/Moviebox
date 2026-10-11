package com.transsion.search_pugc.speech;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.RecognitionListener;
import android.speech.SpeechRecognizer;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.search.R$layout;
import com.transsion.search.R$string;
import com.transsion.search_pugc.speech.SpeechRecognizerVolumeCircleView;
import com.transsion.wrapperad.R$color;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import rq.b;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J!\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\u0003J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J8\u0010*\u001a\u00020\u00002)\b\u0002\u0010)\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b(\r\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010&¢\u0006\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R7\u00109\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b(\r\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010@\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010J\u001a\u00020E8\u0016X\u0004¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I¨\u0006K"}, d2 = {"Lcom/transsion/search_pugc/speech/SpeechRecognizerDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "timeout", "", "M0", "(J)V", "H0", "initView", "J0", "", "result", "", "isComplete", "P0", "(Ljava/lang/String;Z)V", "resultStr", "F0", "(Ljava/lang/String;)V", "D0", "", "C0", "()I", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onPause", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "callback", "I0", "(Lkotlin/jvm/functions/Function1;)Lcom/transsion/search_pugc/speech/SpeechRecognizerDialog;", "Lcom/transsion/search_pugc/speech/c;", "c", "Lcom/transsion/search_pugc/speech/c;", "initializeStrategy", "d", "Ljava/lang/String;", "mPartialResults", "Lrq/b;", "e", "Lrq/b;", "bind", "f", "Lkotlin/jvm/functions/Function1;", "mCallback", "Landroid/speech/SpeechRecognizer;", "g", "Landroid/speech/SpeechRecognizer;", "mSpeechRecognizer", "h", "Z", "isWorking", "Landroid/os/Handler;", "i", "Landroid/os/Handler;", "mHandler", "Lhj/b;", "j", "Lhj/b;", "getLogViewConfig", "()Lhj/b;", "logViewConfig", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SpeechRecognizerDialog extends BaseDialog {
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public c f64702c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public String f64703d = "";
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public b f64704e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public Function1 f64705f;

    /* renamed from: g  reason: collision with root package name */
    private SpeechRecognizer f64706g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public boolean f64707h;

    /* renamed from: i  reason: collision with root package name */
    private final Handler f64708i = new Handler(Looper.getMainLooper());

    /* renamed from: j  reason: collision with root package name */
    private final hj.b f64709j = new hj.b("sr_dialog", false, 2, (DefaultConstructorMarker) null);

    public SpeechRecognizerDialog() {
        super(R$layout.dialog_speech_recognizer_layout);
    }

    private final int C0() {
        int i11 = Utils.a().getResources().getDisplayMetrics().heightPixels;
        return i11 - (i11 / 3);
    }

    private final void D0() {
        SpeechRecognizerVolumeCircleView speechRecognizerVolumeCircleView;
        Unit unit;
        SpeechRecognizer speechRecognizer = null;
        try {
            Result.Companion companion = Result.Companion;
            SpeechRecognizer speechRecognizer2 = this.f64706g;
            if (speechRecognizer2 != null) {
                speechRecognizer2.cancel();
            }
            SpeechRecognizer speechRecognizer3 = this.f64706g;
            if (speechRecognizer3 != null) {
                speechRecognizer3.destroy();
                unit = Unit.f74408a;
            } else {
                unit = null;
            }
            Result.m1constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        c cVar = this.f64702c;
        if (cVar != null) {
            speechRecognizer = cVar.e(getContext());
        }
        this.f64706g = speechRecognizer;
        if (speechRecognizer != null) {
            speechRecognizer.setRecognitionListener(new a(this));
        }
        b bVar = this.f64704e;
        if (bVar != null && (speechRecognizerVolumeCircleView = bVar.f63093g) != null) {
            speechRecognizerVolumeCircleView.post(new k(this, speechRecognizerVolumeCircleView));
        }
    }

    /* access modifiers changed from: private */
    public static final void E0(SpeechRecognizerDialog speechRecognizerDialog, SpeechRecognizerVolumeCircleView speechRecognizerVolumeCircleView) {
        c cVar = speechRecognizerDialog.f64702c;
        if (cVar != null) {
            cVar.k();
        }
        speechRecognizerVolumeCircleView.performClick();
    }

    /* access modifiers changed from: private */
    public final void F0(String str) {
        q.f64745a.e();
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new SpeechRecognizerDialog$onResult$1(this, str, (Continuation<? super SpeechRecognizerDialog$onResult$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit G0(SpeechRecognizerDialog speechRecognizerDialog) {
        speechRecognizerDialog.f64707h = false;
        f fVar = f.f64732a;
        String classTag = speechRecognizerDialog.getClassTag();
        fVar.a(classTag + " --> onViewCreated() --> setCallback{} --> 重新获取语音识别对象 --> initSpeechRecognizer()");
        speechRecognizerDialog.D0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void H0() {
        this.f64708i.removeCallbacksAndMessages((Object) null);
    }

    private final void J0() {
        SpeechRecognizerVolumeCircleView speechRecognizerVolumeCircleView;
        AppCompatImageView appCompatImageView;
        b bVar = this.f64704e;
        if (!(bVar == null || (appCompatImageView = bVar.f63088b) == null)) {
            appCompatImageView.setOnClickListener(new i(this));
        }
        b bVar2 = this.f64704e;
        if (bVar2 != null && (speechRecognizerVolumeCircleView = bVar2.f63093g) != null) {
            speechRecognizerVolumeCircleView.setOnClickListener(new j(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void K0(SpeechRecognizerDialog speechRecognizerDialog, View view) {
        q.f64745a.a();
        speechRecognizerDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void L0(SpeechRecognizerDialog speechRecognizerDialog, View view) {
        Unit unit;
        if (speechRecognizerDialog.f64707h) {
            SpeechRecognizer speechRecognizer = speechRecognizerDialog.f64706g;
            if (speechRecognizer != null) {
                speechRecognizer.stopListening();
            }
            speechRecognizerDialog.H0();
        } else {
            Intent intent = new Intent("android.speech.action.RECOGNIZE_SPEECH");
            intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
            intent.putExtra("android.speech.extra.LANGUAGE", Locale.getDefault().toLanguageTag());
            intent.putExtra("android.speech.extra.PARTIAL_RESULTS", true);
            try {
                Result.Companion companion = Result.Companion;
                SpeechRecognizer speechRecognizer2 = speechRecognizerDialog.f64706g;
                if (speechRecognizer2 != null) {
                    speechRecognizer2.startListening(intent);
                    unit = Unit.f74408a;
                } else {
                    unit = null;
                }
                Result.m1constructorimpl(unit);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
            N0(speechRecognizerDialog, 0, 1, (Object) null);
            speechRecognizerDialog.initView();
        }
        speechRecognizerDialog.f64707h = !speechRecognizerDialog.f64707h;
    }

    private final void M0(long j11) {
        H0();
        this.f64708i.postDelayed(new l(this), j11);
    }

    static /* synthetic */ void N0(SpeechRecognizerDialog speechRecognizerDialog, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = 5000;
        }
        speechRecognizerDialog.M0(j11);
    }

    /* access modifiers changed from: private */
    public static final void O0(SpeechRecognizerDialog speechRecognizerDialog) {
        SpeechRecognizer speechRecognizer = speechRecognizerDialog.f64706g;
        if (speechRecognizer != null) {
            speechRecognizer.stopListening();
        }
        f fVar = f.f64732a;
        String classTag = speechRecognizerDialog.getClassTag();
        fVar.a(classTag + " --> setSpeechTimeout() --> 语音识别超时");
    }

    /* access modifiers changed from: private */
    public final void P0(String str, boolean z10) {
        b bVar;
        AppCompatTextView appCompatTextView;
        if (z10) {
            this.f64707h = false;
        }
        if (!TextUtils.isEmpty(str) && (bVar = this.f64704e) != null && (appCompatTextView = bVar.f63090d) != null) {
            appCompatTextView.setText(str);
        }
    }

    static /* synthetic */ void Q0(SpeechRecognizerDialog speechRecognizerDialog, String str, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        speechRecognizerDialog.P0(str, z10);
    }

    private final void initView() {
        SpeechRecognizerVolumeCircleView speechRecognizerVolumeCircleView;
        SpeechRecognizerVolumeCircleView speechRecognizerVolumeCircleView2;
        AppCompatTextView appCompatTextView;
        SpeechRecognizerVolumeCircleView speechRecognizerVolumeCircleView3;
        String string = Utils.a().getResources().getString(R$string.search_sr_speak_now);
        Intrinsics.g(string, "getString(...)");
        P0(string, false);
        b bVar = this.f64704e;
        if (!(bVar == null || (speechRecognizerVolumeCircleView3 = bVar.f63093g) == null)) {
            speechRecognizerVolumeCircleView3.setMicState(SpeechRecognizerVolumeCircleView.MicState.ACTIVE);
        }
        b bVar2 = this.f64704e;
        if (!(bVar2 == null || (appCompatTextView = bVar2.f63091e) == null)) {
            appCompatTextView.setText(Utils.a().getResources().getString(R$string.search_sr_tap_try_tip_avatar));
        }
        b bVar3 = this.f64704e;
        if (!(bVar3 == null || (speechRecognizerVolumeCircleView2 = bVar3.f63093g) == null)) {
            speechRecognizerVolumeCircleView2.setActiveCircleColor(Utils.a().getResources().getColor(R$color.white_40));
        }
        b bVar4 = this.f64704e;
        if (bVar4 != null && (speechRecognizerVolumeCircleView = bVar4.f63093g) != null) {
            speechRecognizerVolumeCircleView.setLoadingGradientColors(new int[]{Color.parseColor("#2166E5"), Color.parseColor("#1DD171")});
        }
    }

    public final SpeechRecognizerDialog I0(Function1 function1) {
        this.f64705f = function1;
        return this;
    }

    public hj.b getLogViewConfig() {
        return this.f64709j;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BottomDialogTheme);
        f fVar = f.f64732a;
        String classTag = getClassTag();
        fVar.a(classTag + " --> onCreate() --> 展示弹窗组件");
    }

    public void onDismiss(DialogInterface dialogInterface) {
        Unit unit;
        Intrinsics.h(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        try {
            Result.Companion companion = Result.Companion;
            SpeechRecognizer speechRecognizer = this.f64706g;
            if (speechRecognizer != null) {
                speechRecognizer.destroy();
                unit = Unit.f74408a;
            } else {
                unit = null;
            }
            Result.m1constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        Function1 function1 = this.f64705f;
        if (function1 != null) {
            Unit unit2 = (Unit) function1.invoke((Object) null);
        }
        this.f64705f = null;
        f.f64732a.a(getClassTag() + " --> onDismiss() --> 语音识别弹窗关闭 释放资源");
    }

    public void onPause() {
        super.onPause();
        SpeechRecognizer speechRecognizer = this.f64706g;
        if (speechRecognizer != null) {
            speechRecognizer.cancel();
        }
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
            window.setGravity(80);
            window.setDimAmount(0.5f);
            window.setBackgroundDrawable((Drawable) null);
            window.setWindowAnimations(R$style.BaseBottomDialogAnimation);
            window.setLayout(-1, -2);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams();
            }
            attributes.height = C0();
        }
        this.f64704e = b.a(view);
        initView();
        J0();
        c cVar = new c();
        this.f64702c = cVar;
        cVar.j(new h(this));
        D0();
        f fVar = f.f64732a;
        String classTag = getClassTag();
        boolean a11 = g.f64733a.a();
        fVar.b(classTag + " --> onViewCreated() --> 语音识别是否可用 = " + a11);
    }

    /* compiled from: source */
    public static final class a implements RecognitionListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SpeechRecognizerDialog f64710a;

        a(SpeechRecognizerDialog speechRecognizerDialog) {
            this.f64710a = speechRecognizerDialog;
        }

        public void onBeginningOfSpeech() {
            f fVar = f.f64732a;
            String classTag = this.f64710a.getClassTag();
            fVar.a(classTag + " --> onBeginningOfSpeech() --> 当开始说话时调用");
        }

        public void onBufferReceived(byte[] bArr) {
            f fVar = f.f64732a;
            String classTag = this.f64710a.getClassTag();
            fVar.a(classTag + " --> onBufferReceived() --> 当接收到音频数据时调用");
        }

        public void onEndOfSpeech() {
            f fVar = f.f64732a;
            String classTag = this.f64710a.getClassTag();
            fVar.a(classTag + " --> onEndOfSpeech() --> 当说话结束时调用");
        }

        public void onError(int i11) {
            AppCompatTextView appCompatTextView;
            SpeechRecognizerVolumeCircleView speechRecognizerVolumeCircleView;
            if (!TextUtils.isEmpty(this.f64710a.f64703d)) {
                SpeechRecognizerDialog speechRecognizerDialog = this.f64710a;
                speechRecognizerDialog.F0(speechRecognizerDialog.f64703d);
                return;
            }
            this.f64710a.H0();
            e eVar = e.f64731a;
            String a11 = eVar.a(i11);
            f fVar = f.f64732a;
            String classTag = this.f64710a.getClassTag();
            fVar.a(classTag + " --> onError() --> 当发生错误时调用 --> error = " + i11 + " -- msg = " + a11);
            this.f64710a.P0(a11, true);
            if (!this.f64710a.f64707h) {
                q.f64745a.c(a11, i11);
            } else {
                q.f64745a.c(eVar.a(16), 16);
            }
            b s02 = this.f64710a.f64704e;
            if (!(s02 == null || (speechRecognizerVolumeCircleView = s02.f63093g) == null)) {
                speechRecognizerVolumeCircleView.setMicState(SpeechRecognizerVolumeCircleView.MicState.NORMAL);
            }
            b s03 = this.f64710a.f64704e;
            if (s03 != null && (appCompatTextView = s03.f63091e) != null) {
                appCompatTextView.setText(Utils.a().getResources().getString(R$string.search_sr_tap_microphone_try_again));
            }
        }

        public void onEvent(int i11, Bundle bundle) {
            f fVar = f.f64732a;
            String classTag = this.f64710a.getClassTag();
            fVar.a(classTag + " --> onEvent() --> 当发生其他事件时调用 --> eventType = " + i11 + " --> params = " + bundle);
        }

        public void onPartialResults(Bundle bundle) {
            ArrayList<String> stringArrayList;
            if (bundle != null && (stringArrayList = bundle.getStringArrayList("results_recognition")) != null) {
                SpeechRecognizerDialog speechRecognizerDialog = this.f64710a;
                if (!stringArrayList.isEmpty()) {
                    speechRecognizerDialog.f64703d = stringArrayList.get(0);
                    String str = stringArrayList.get(0);
                    Intrinsics.g(str, "get(...)");
                    SpeechRecognizerDialog.Q0(speechRecognizerDialog, str, false, 2, (Object) null);
                }
                SpeechRecognizerDialog.N0(speechRecognizerDialog, 0, 1, (Object) null);
            }
        }

        public void onReadyForSpeech(Bundle bundle) {
            f fVar = f.f64732a;
            String classTag = this.f64710a.getClassTag();
            fVar.a(classTag + " --> onReadyForSpeech() --> 当语音识别准备好时调用 --> params = " + bundle);
            q.f64745a.d();
            c t02 = this.f64710a.f64702c;
            if (t02 != null) {
                t02.i();
            }
        }

        public void onResults(Bundle bundle) {
            ArrayList<String> stringArrayList;
            if (bundle != null && (stringArrayList = bundle.getStringArrayList("results_recognition")) != null) {
                SpeechRecognizerDialog speechRecognizerDialog = this.f64710a;
                if (!stringArrayList.isEmpty()) {
                    String str = stringArrayList.get(0);
                    Intrinsics.e(str);
                    SpeechRecognizerDialog.Q0(speechRecognizerDialog, str, false, 2, (Object) null);
                    f fVar = f.f64732a;
                    String classTag = speechRecognizerDialog.getClassTag();
                    fVar.a(classTag + " --> onResults() --> 当获得语音识别结果时调用 = " + str);
                    speechRecognizerDialog.F0(str);
                }
            }
        }

        public void onRmsChanged(float f11) {
        }
    }
}
