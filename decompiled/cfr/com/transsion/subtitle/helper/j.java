/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.helper;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.KeyboardUtils;
import com.transsion.subtitle.R$id;
import com.transsion.subtitle.a;
import com.transsion.subtitle.helper.h;
import com.transsion.subtitle.helper.i;
import com.transsion.subtitle.helper.j$a;
import com.transsion.subtitle.helper.j$b;
import com.transsion.subtitle.helper.j$c;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import jg.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class j
implements View.OnTouchListener {
    public static final j$a o;
    private final ViewGroup a;
    private eu.a b;
    private ImageView c;
    private ImageView d;
    private ImageView e;
    private EditText f;
    private Handler g;
    private float h;
    private Function2 i;
    private Function0 j;
    private long k;
    private float l;
    private final Runnable m;
    private final j$c n;

    static {
        j$a j$a;
        o = j$a = new j$a(null);
    }

    public j(ViewGroup object) {
        this.a = object;
        Object object2 = Looper.getMainLooper();
        this.g = object = new Handler((Looper)object2);
        this.m = object = new i(this);
        object = Looper.getMainLooper();
        this.n = object2 = new j$c(this, (Looper)object);
    }

    public static /* synthetic */ void a(j j8) {
        com.transsion.subtitle.helper.j.s(j8);
    }

    public static /* synthetic */ void b(j j8, View view) {
        com.transsion.subtitle.helper.j.p(j8, view);
    }

    public static final /* synthetic */ float c(j j8) {
        return j8.l;
    }

    public static final /* synthetic */ float d(j j8) {
        return j8.h;
    }

    public static final /* synthetic */ EditText e(j j8) {
        return j8.f;
    }

    public static final /* synthetic */ Handler f(j j8) {
        return j8.g;
    }

    public static final /* synthetic */ Runnable g(j j8) {
        return j8.m;
    }

    public static final /* synthetic */ void h(j j8, float f9) {
        j8.l = f9;
    }

    public static final /* synthetic */ void i(j j8, float f9) {
        j8.h = f9;
    }

    public static final /* synthetic */ void j(j j8, boolean bl) {
        j8.t(bl);
    }

    public static final /* synthetic */ void k(j j8, long l8) {
        j8.u(l8);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final float l(CharSequence charSequence, float f9) {
        int n8;
        String string2;
        int n9 = charSequence.length();
        if (n9 == 0) {
            return f9;
        }
        int n10 = StringsKt.G((String)(charSequence = ((Object)charSequence).toString()), string2 = "s", false, n8 = 2, null);
        if (n10 != 0) {
            n10 = ((String)charSequence).length() + -1;
            charSequence = ((String)charSequence).substring(0, n10);
            String string3 = "substring(...)";
            Intrinsics.g(charSequence, string3);
        }
        if ((n9 = (int)(StringsKt.c0(charSequence, string2, false, n8, null) ? 1 : 0)) != 0) {
            int n11 = 4;
            String string4 = "s";
            String string5 = "";
            StringsKt.Q((String)charSequence, string4, string5, false, n11, null);
        }
        try {
            return Float.parseFloat((String)charSequence);
        }
        catch (Throwable throwable) {
            return f9;
        }
    }

    static /* synthetic */ float m(j j8, CharSequence charSequence, float f9, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            f9 = 0.0f / 0.0f;
        }
        return j8.l(charSequence, f9);
    }

    private static final void p(j j8, View object) {
        object = j8.j;
        if (object != null) {
            object.invoke();
        }
        object = j8.g;
        Runnable runnable2 = j8.m;
        ((Handler)object).removeCallbacks(runnable2);
        j8.n();
    }

    private static final void s(j j8) {
        j8.n();
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void t(boolean bl) {
        Object object;
        float f9;
        int n8 = 100;
        float f10 = 1.4E-43f;
        float f11 = 1000.0f;
        if (bl) {
            f9 = this.h * f11;
            f10 = n8;
            f9 += f10;
        } else {
            f9 = this.h * f11;
            f10 = n8;
            f9 -= f10;
        }
        this.h = f9 /= f11;
        Object object2 = this.f;
        if (object2 != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(f9);
            stringBuilder.append("s");
            object = stringBuilder.toString();
            ((TextView)object2).setText((CharSequence)object);
        }
        object = this.g;
        object2 = this.m;
        ((Handler)object).removeCallbacks((Runnable)object2);
    }

    private final void u(long l8) {
        Object object;
        Object object2 = this.b;
        if (object2 != null && (object2 = ((eu.a)object2).b()) != null) {
            object = l8;
            ((SubtitleDownloadTable)object2).setDelay((Long)object);
        }
        if ((object2 = this.i) != null) {
            object = this.b;
            Long l9 = l8;
            object2.invoke(object, l9);
        }
    }

    public final void n() {
        ViewGroup viewGroup = this.a;
        if (viewGroup != null) {
            jg.c.g(viewGroup);
            KeyboardUtils.e(viewGroup);
        }
    }

    public final void o(Function2 object) {
        int n8;
        this.i = object;
        object = this.a;
        boolean bl = false;
        Object object2 = null;
        if (object != null) {
            n8 = R$id.iv_close;
            object = (ImageView)((View)object).findViewById(n8);
        } else {
            object = null;
        }
        this.c = object;
        object = this.a;
        if (object != null) {
            n8 = R$id.iv_sync_adjust_plus;
            object = (ImageView)((View)object).findViewById(n8);
        } else {
            object = null;
        }
        this.d = object;
        object = this.a;
        if (object != null) {
            n8 = R$id.iv_sync_adjust_minus;
            object = (ImageView)((View)object).findViewById(n8);
        } else {
            object = null;
        }
        this.e = object;
        object = this.a;
        if (object != null) {
            int n9 = R$id.et_sync_adjust;
            object2 = object = ((View)object).findViewById(n9);
            object2 = (EditText)object;
        }
        this.f = object2;
        object = this.c;
        if (object != null) {
            object2 = new h(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.d) != null) {
            ((View)object).setOnTouchListener(this);
        }
        if ((object = this.e) != null) {
            ((View)object).setOnTouchListener(this);
        }
        object = this.d;
        boolean bl2 = true;
        if (object != null) {
            ((View)object).setFocusable(bl2);
        }
        if ((object = this.e) != null) {
            ((View)object).setFocusable(bl2);
        }
        if ((object = this.d) != null) {
            ((View)object).setClickable(bl2);
        }
        if ((object = this.e) != null) {
            ((View)object).setClickable(bl2);
        }
        if ((object = this.f) != null) {
            object2 = new j$b(this);
            ((TextView)object).addTextChangedListener((TextWatcher)object2);
        }
    }

    /*
     * WARNING - void declaration
     */
    public boolean onTouch(View view, MotionEvent object) {
        boolean bl;
        int n8;
        boolean bl2 = false;
        Message message = null;
        if (object != null) {
            int n9 = ((MotionEvent)object).getAction();
            object = n9;
        } else {
            boolean bl3 = false;
            object = null;
        }
        boolean bl4 = true;
        if (object != null && (n8 = ((Integer)object).intValue()) == 0) {
            void var3_6;
            long l8;
            this.k = l8 = System.currentTimeMillis();
            object = this.n;
            if (view != null) {
                int n10 = view.getId();
            } else {
                boolean bl5 = false;
                message = null;
            }
            message = ((Handler)object).obtainMessage(bl4 ? 1 : 0, (int)var3_6, 0);
            l8 = 1200L;
            ((Handler)object).sendMessageDelayed(message, l8);
            if (view != null) {
                view.setPressed(bl4);
            }
        } else if (object != null && (bl = ((Integer)object).intValue()) == bl4) {
            object = this.n;
            ((Handler)object).removeCallbacksAndMessages(null);
            long l9 = System.currentTimeMillis();
            long l10 = this.k;
            l9 -= l10;
            l10 = 400L;
            long l11 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
            if (l11 <= 0) {
                void var5_19;
                void var5_16;
                if (view != null) {
                    int n11 = view.getId();
                } else {
                    boolean bl6 = false;
                    object = null;
                }
                int n12 = R$id.iv_sync_adjust_plus;
                if (var5_16 == n12) {
                    boolean bl7 = bl4;
                } else {
                    boolean bl8 = false;
                    object = null;
                }
                this.t((boolean)var5_19);
            }
            if (view != null) {
                view.setPressed(false);
            }
        }
        return bl4;
    }

    public final void q(Function2 function2) {
        Intrinsics.h(function2, "callback");
        this.i = function2;
    }

    public final void r(eu.a object) {
        this.b = object;
        long l8 = object != null && (object = ((eu.a)object).b()) != null && (object = ((SubtitleDownloadTable)object).getDelay()) != null ? (Long)object : 0L;
        float f9 = l8;
        float f10 = 1000.0f;
        this.h = f9 /= f10;
        this.l = f9;
        Object object2 = this.f;
        if (object2 != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(f9);
            stringBuilder.append("s");
            object = stringBuilder.toString();
            ((TextView)object2).setText((CharSequence)object);
        }
        object = com.transsion.subtitle.a.a;
        object2 = j.class.getSimpleName();
        float f11 = this.h;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> setCurDefVideoSubtitleBean() --> cur duration = ");
        stringBuilder.append(f11);
        object2 = stringBuilder.toString();
        ((a)object).a((String)object2);
    }
}

