package com.transsion.subtitle.helper;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.KeyboardUtils;
import com.transsion.subtitle.R$id;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: source */
public final class j implements View.OnTouchListener {

    /* renamed from: o  reason: collision with root package name */
    public static final a f67058o = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final ViewGroup f67059a;

    /* renamed from: b  reason: collision with root package name */
    private eu.a f67060b;

    /* renamed from: c  reason: collision with root package name */
    private ImageView f67061c;

    /* renamed from: d  reason: collision with root package name */
    private ImageView f67062d;

    /* renamed from: e  reason: collision with root package name */
    private ImageView f67063e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public EditText f67064f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public Handler f67065g = new Handler(Looper.getMainLooper());
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public float f67066h;

    /* renamed from: i  reason: collision with root package name */
    private Function2 f67067i;

    /* renamed from: j  reason: collision with root package name */
    private Function0 f67068j;

    /* renamed from: k  reason: collision with root package name */
    private long f67069k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public float f67070l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public final Runnable f67071m = new i(this);

    /* renamed from: n  reason: collision with root package name */
    private final c f67072n = new c(this, Looper.getMainLooper());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j f67073a;

        b(j jVar) {
            this.f67073a = jVar;
        }

        public void afterTextChanged(Editable editable) {
            Editable text;
            Intrinsics.h(editable, "s");
            this.f67073a.f67065g.removeCallbacks(this.f67073a.f67071m);
            EditText e11 = this.f67073a.f67064f;
            if (e11 != null && (text = e11.getText()) != null) {
                j jVar = this.f67073a;
                float m11 = j.m(jVar, text, 0.0f, 2, (Object) null);
                if (jVar.f67066h != m11) {
                    jVar.f67066h = m11;
                }
                if (jVar.f67070l != m11) {
                    if (!StringsKt.G(text.toString(), "s", false, 2, (Object) null)) {
                        EditText e12 = jVar.f67064f;
                        if (e12 != null) {
                            e12.setText(text + "s");
                        }
                        EditText e13 = jVar.f67064f;
                        if (e13 != null) {
                            e13.setSelection(text.length());
                        }
                    }
                    jVar.f67070l = m11;
                    jVar.u((long) (m11 * ((float) 1000)));
                }
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            Intrinsics.h(charSequence, "s");
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            Intrinsics.h(charSequence, "s");
        }
    }

    /* compiled from: source */
    public static final class c extends Handler {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j f67074a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(j jVar, Looper looper) {
            super(looper);
            this.f67074a = jVar;
        }

        public void handleMessage(Message message) {
            Intrinsics.h(message, NotificationCompat.CATEGORY_MESSAGE);
            super.handleMessage(message);
            int i11 = message.what;
            int i12 = message.arg1;
            boolean z10 = true;
            if (i11 == 1) {
                j jVar = this.f67074a;
                if (i12 != R$id.iv_sync_adjust_plus) {
                    z10 = false;
                }
                jVar.t(z10);
                sendMessageDelayed(obtainMessage(i11, message.arg1, message.arg2), 100);
            }
        }
    }

    public j(ViewGroup viewGroup) {
        this.f67059a = viewGroup;
    }

    private final float l(CharSequence charSequence, float f11) {
        if (charSequence.length() == 0) {
            return f11;
        }
        String obj = charSequence.toString();
        if (StringsKt.G(obj, "s", false, 2, (Object) null)) {
            obj = obj.substring(0, obj.length() - 1);
            Intrinsics.g(obj, "substring(...)");
        }
        if (StringsKt.c0(obj, "s", false, 2, (Object) null)) {
            StringsKt.Q(obj, "s", "", false, 4, (Object) null);
        }
        try {
            return Float.parseFloat(obj);
        } catch (Throwable unused) {
            return f11;
        }
    }

    static /* synthetic */ float m(j jVar, CharSequence charSequence, float f11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            f11 = Float.NaN;
        }
        return jVar.l(charSequence, f11);
    }

    /* access modifiers changed from: private */
    public static final void p(j jVar, View view) {
        Function0 function0 = jVar.f67068j;
        if (function0 != null) {
            function0.invoke();
        }
        jVar.f67065g.removeCallbacks(jVar.f67071m);
        jVar.n();
    }

    /* access modifiers changed from: private */
    public static final void s(j jVar) {
        jVar.n();
    }

    /* access modifiers changed from: private */
    public final void t(boolean z10) {
        float f11;
        if (z10) {
            f11 = (this.f67066h * 1000.0f) + ((float) 100);
        } else {
            f11 = (this.f67066h * 1000.0f) - ((float) 100);
        }
        float f12 = f11 / 1000.0f;
        this.f67066h = f12;
        EditText editText = this.f67064f;
        if (editText != null) {
            editText.setText(f12 + "s");
        }
        this.f67065g.removeCallbacks(this.f67071m);
    }

    /* access modifiers changed from: private */
    public final void u(long j11) {
        SubtitleDownloadTable b11;
        eu.a aVar = this.f67060b;
        if (!(aVar == null || (b11 = aVar.b()) == null)) {
            b11.setDelay(Long.valueOf(j11));
        }
        Function2 function2 = this.f67067i;
        if (function2 != null) {
            function2.invoke(this.f67060b, Long.valueOf(j11));
        }
    }

    public final void n() {
        ViewGroup viewGroup = this.f67059a;
        if (viewGroup != null) {
            jg.c.g(viewGroup);
            KeyboardUtils.e(viewGroup);
        }
    }

    /* JADX WARNING: type inference failed for: r3v16, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o(kotlin.jvm.functions.Function2 r3) {
        /*
            r2 = this;
            r2.f67067i = r3
            android.view.ViewGroup r3 = r2.f67059a
            r0 = 0
            if (r3 == 0) goto L_0x0010
            int r1 = com.transsion.subtitle.R$id.iv_close
            android.view.View r3 = r3.findViewById(r1)
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            goto L_0x0011
        L_0x0010:
            r3 = r0
        L_0x0011:
            r2.f67061c = r3
            android.view.ViewGroup r3 = r2.f67059a
            if (r3 == 0) goto L_0x0020
            int r1 = com.transsion.subtitle.R$id.iv_sync_adjust_plus
            android.view.View r3 = r3.findViewById(r1)
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            goto L_0x0021
        L_0x0020:
            r3 = r0
        L_0x0021:
            r2.f67062d = r3
            android.view.ViewGroup r3 = r2.f67059a
            if (r3 == 0) goto L_0x0030
            int r1 = com.transsion.subtitle.R$id.iv_sync_adjust_minus
            android.view.View r3 = r3.findViewById(r1)
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            goto L_0x0031
        L_0x0030:
            r3 = r0
        L_0x0031:
            r2.f67063e = r3
            android.view.ViewGroup r3 = r2.f67059a
            if (r3 == 0) goto L_0x0040
            int r0 = com.transsion.subtitle.R$id.et_sync_adjust
            android.view.View r3 = r3.findViewById(r0)
            r0 = r3
            android.widget.EditText r0 = (android.widget.EditText) r0
        L_0x0040:
            r2.f67064f = r0
            android.widget.ImageView r3 = r2.f67061c
            if (r3 == 0) goto L_0x004e
            com.transsion.subtitle.helper.h r0 = new com.transsion.subtitle.helper.h
            r0.<init>(r2)
            r3.setOnClickListener(r0)
        L_0x004e:
            android.widget.ImageView r3 = r2.f67062d
            if (r3 == 0) goto L_0x0055
            r3.setOnTouchListener(r2)
        L_0x0055:
            android.widget.ImageView r3 = r2.f67063e
            if (r3 == 0) goto L_0x005c
            r3.setOnTouchListener(r2)
        L_0x005c:
            android.widget.ImageView r3 = r2.f67062d
            r0 = 1
            if (r3 == 0) goto L_0x0064
            r3.setFocusable(r0)
        L_0x0064:
            android.widget.ImageView r3 = r2.f67063e
            if (r3 == 0) goto L_0x006b
            r3.setFocusable(r0)
        L_0x006b:
            android.widget.ImageView r3 = r2.f67062d
            if (r3 == 0) goto L_0x0072
            r3.setClickable(r0)
        L_0x0072:
            android.widget.ImageView r3 = r2.f67063e
            if (r3 == 0) goto L_0x0079
            r3.setClickable(r0)
        L_0x0079:
            android.widget.EditText r3 = r2.f67064f
            if (r3 == 0) goto L_0x0085
            com.transsion.subtitle.helper.j$b r0 = new com.transsion.subtitle.helper.j$b
            r0.<init>(r2)
            r3.addTextChangedListener(r0)
        L_0x0085:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle.helper.j.o(kotlin.jvm.functions.Function2):void");
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        Integer num;
        int i11;
        boolean z10;
        int i12;
        if (motionEvent != null) {
            num = Integer.valueOf(motionEvent.getAction());
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 0) {
            this.f67069k = System.currentTimeMillis();
            c cVar = this.f67072n;
            if (view != null) {
                i12 = view.getId();
            } else {
                i12 = 0;
            }
            cVar.sendMessageDelayed(cVar.obtainMessage(1, i12, 0), 1200);
            if (view != null) {
                view.setPressed(true);
            }
        } else if (num != null && num.intValue() == 1) {
            this.f67072n.removeCallbacksAndMessages((Object) null);
            if (System.currentTimeMillis() - this.f67069k <= 400) {
                if (view != null) {
                    i11 = view.getId();
                } else {
                    i11 = 0;
                }
                if (i11 == R$id.iv_sync_adjust_plus) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                t(z10);
            }
            if (view != null) {
                view.setPressed(false);
            }
        }
        return true;
    }

    public final void q(Function2 function2) {
        Intrinsics.h(function2, "callback");
        this.f67067i = function2;
    }

    public final void r(eu.a aVar) {
        long j11;
        SubtitleDownloadTable b11;
        Long delay;
        this.f67060b = aVar;
        if (aVar == null || (b11 = aVar.b()) == null || (delay = b11.getDelay()) == null) {
            j11 = 0;
        } else {
            j11 = delay.longValue();
        }
        float f11 = ((float) j11) / 1000.0f;
        this.f67066h = f11;
        this.f67070l = f11;
        EditText editText = this.f67064f;
        if (editText != null) {
            editText.setText(f11 + "s");
        }
        com.transsion.subtitle.a aVar2 = com.transsion.subtitle.a.f66886a;
        String simpleName = j.class.getSimpleName();
        float f12 = this.f67066h;
        aVar2.a(simpleName + " --> setCurDefVideoSubtitleBean() --> cur duration = " + f12);
    }
}
