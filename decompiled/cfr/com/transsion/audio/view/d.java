/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.view;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.therouter.TheRouter;
import com.transsion.audio.view.EnFloatingView;
import com.transsion.audio.view.EnFloatingView$f;
import com.transsion.audio.view.FloatingMagnetView;
import com.transsion.audio.view.d$a;
import com.transsion.audio.view.d$b;
import com.transsion.audio.view.e;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi$a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import lg.a;
import lg.a$a;

public class d {
    private FloatingMagnetView a;
    private WeakReference b;
    private final List c;
    private String d = "";
    private AudioBean e = null;

    private d() {
        ArrayList arrayList;
        this.c = arrayList = new ArrayList();
    }

    /* synthetic */ d(e e9) {
        this();
    }

    static /* bridge */ /* synthetic */ AudioBean a(d d9) {
        return d9.e;
    }

    static /* bridge */ /* synthetic */ WeakReference b(d d9) {
        return d9.b;
    }

    static /* bridge */ /* synthetic */ List c(d d9) {
        return d9.c;
    }

    private void e(View view) {
        FrameLayout frameLayout = this.n();
        if (frameLayout == null) {
            return;
        }
        frameLayout = this.n();
        if (frameLayout != null) {
            frameLayout.addView(view);
        }
    }

    private void j(Activity object, AudioBean object2) {
        Object object3 = this.a;
        if (object3 != null) {
            this.w(0);
            object3 = IAudioApi.class;
            object = new Object[]{};
            object = (IAudioApi)TheRouter.d((Class)object3, (Object[])object);
            boolean bl = object.b((AudioBean)object2);
            if (bl) {
                return;
            }
            object = this.a;
            bl = ((FloatingMagnetView)object).isPackUp();
            if (bl) {
                object = this.a;
                ((FloatingMagnetView)object).expanded();
            }
            return;
        }
        this.a = object2 = new EnFloatingView((Context)object);
        this.e((View)object2);
    }

    public static d k() {
        return d$b.a();
    }

    private FrameLayout l(Activity object) {
        if (object == null) {
            return null;
        }
        try {
            object = ((Activity)object).getWindow();
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
        object = ((Window)object).getDecorView();
        int n8 = 0x1020002;
        object = ((View)object).findViewById(n8);
        return (FrameLayout)object;
    }

    private FrameLayout n() {
        WeakReference weakReference = this.b;
        if (weakReference == null) {
            return null;
        }
        return (FrameLayout)weakReference.get();
    }

    public d d(Activity activity, AudioBean audioBean) {
        this.j(activity, audioBean);
        return this;
    }

    public d f(Activity activity) {
        FrameLayout frameLayout = this.l(activity);
        this.g(activity, frameLayout);
        return this;
    }

    public void g(Activity object, FrameLayout frameLayout) {
        Object object2 = this.d;
        Object object3 = object.getClass().getSimpleName();
        boolean bl = TextUtils.equals((CharSequence)object2, (CharSequence)object3);
        if (!bl) {
            this.d = object3;
            object3 = this.a;
            if (object3 != null) {
                ((FloatingMagnetView)object3).packUp();
            }
        }
        if (frameLayout != null && (object3 = this.a) != null) {
            object2 = new d$a(this, frameLayout);
            ((FloatingMagnetView)object3).setOnOptionListener((EnFloatingView$f)object2);
            object3 = this.a.getParent();
            if (object3 == frameLayout) {
                return;
            }
            object3 = this.a.getParent();
            if (object3 != null) {
                object3 = (ViewGroup)this.a.getParent();
                object2 = this.a;
                ((ViewGroup)object3).removeView((View)object2);
            }
            this.a.attach((Context)object);
            object = new WeakReference(frameLayout);
            this.b = object;
            object = this.a;
            frameLayout.addView((View)object);
            return;
        }
        object = new WeakReference(frameLayout);
        this.b = object;
    }

    public d h(Activity callback) {
        callback = this.l((Activity)callback);
        this.i((ViewGroup)callback);
        return this;
    }

    public void i(ViewGroup viewGroup) {
        boolean bl;
        FrameLayout frameLayout = this.a;
        if (frameLayout != null && viewGroup != null && (bl = ViewCompat.isAttachedToWindow(frameLayout))) {
            frameLayout = this.a;
            viewGroup.removeView(frameLayout);
        }
        if ((frameLayout = this.n()) == viewGroup) {
            viewGroup = null;
            this.b = null;
        }
    }

    public AudioBean m() {
        return this.e;
    }

    public Boolean o() {
        int n8;
        FloatingMagnetView floatingMagnetView = this.a;
        int n9 = floatingMagnetView.getVisibility();
        if (n9 == (n8 = 8)) {
            n9 = 1;
        } else {
            n9 = 0;
            floatingMagnetView = null;
        }
        return n9 != 0;
    }

    public d p(Long l8, Long object) {
        FloatingMagnetView floatingMagnetView = this.a;
        if (floatingMagnetView != null) {
            float f9 = l8.longValue();
            float f10 = 1.0f;
            f9 *= f10;
            long l9 = (Long)object;
            float f11 = l9;
            f9 = f9 / f11 * 100.0f;
            int n8 = (int)f9;
            int n9 = 100;
            f11 = 1.4E-43f;
            if (n8 > n9) {
                n8 = n9;
                f9 = f11;
            }
            object = this.a;
            ((FloatingMagnetView)object).onProgress(n8);
        }
        return this;
    }

    public d q(int n8) {
        FloatingMagnetView floatingMagnetView = this.a;
        if (floatingMagnetView != null) {
            floatingMagnetView.onStateChanged(n8);
        }
        return this;
    }

    public void r() {
        FloatingMagnetView floatingMagnetView = this.a;
        if (floatingMagnetView != null) {
            floatingMagnetView.packUp();
        }
    }

    public void s() {
        FloatingMagnetView floatingMagnetView = this.a;
        if (floatingMagnetView != null) {
            floatingMagnetView.packUpAnimation();
        }
    }

    public d t(AudioBean object) {
        if (object != null) {
            this.e = object;
            object = lg.a.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("prepare..mEnFloatingView..");
            FloatingMagnetView floatingMagnetView = this.a;
            charSequence.append(floatingMagnetView);
            charSequence = charSequence.toString();
            floatingMagnetView = null;
            String string2 = "EnFloatingView";
            ((a$a)object).c(string2, (String)charSequence, false);
            object = this.a;
            if (object != null) {
                ((FloatingMagnetView)object).prepare();
            }
        }
        return this;
    }

    public void u(IFloatingApi$a iFloatingApi$a) {
        this.c.remove(iFloatingApi$a);
    }

    public void v(IFloatingApi$a iFloatingApi$a) {
        this.c.add(iFloatingApi$a);
    }

    public d w(int n8) {
        int n9;
        FloatingMagnetView floatingMagnetView = this.a;
        if (floatingMagnetView != null && (n9 = floatingMagnetView.getVisibility()) != n8) {
            floatingMagnetView = this.a;
            floatingMagnetView.setVisibility(n8);
        }
        return this;
    }

    public void x(String string2) {
        this.m().setTitle(string2);
    }
}

