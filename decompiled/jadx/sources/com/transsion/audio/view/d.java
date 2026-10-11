package com.transsion.audio.view;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.therouter.TheRouter;
import com.transsion.audio.fragment.AudioBottomSheetFragment;
import com.transsion.audio.view.EnFloatingView;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import lg.a;

/* compiled from: source */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private FloatingMagnetView f52254a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public WeakReference f52255b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final List f52256c;

    /* renamed from: d  reason: collision with root package name */
    private String f52257d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public AudioBean f52258e;

    /* compiled from: source */
    class a implements EnFloatingView.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FrameLayout f52259a;

        a(FrameLayout frameLayout) {
            this.f52259a = frameLayout;
        }

        public void a(ViewGroup viewGroup) {
            d dVar = d.this;
            dVar.i((ViewGroup) dVar.f52255b.get());
            for (IFloatingApi.a aVar : d.this.f52256c) {
                if (aVar != null) {
                    aVar.onRemove();
                }
            }
            d.this.w(8);
        }

        public void b(ViewGroup viewGroup) {
            AudioBottomSheetFragment.f52131n.a(d.this.f52258e).show(((FragmentActivity) this.f52259a.getContext()).getSupportFragmentManager(), "dialog");
        }
    }

    /* compiled from: source */
    private static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final d f52261a = new d();
    }

    private void e(View view) {
        FrameLayout n11;
        if (n() != null && (n11 = n()) != null) {
            n11.addView(view);
        }
    }

    private void j(Activity activity, AudioBean audioBean) {
        if (this.f52254a != null) {
            w(0);
            if (!((IAudioApi) TheRouter.d(IAudioApi.class, new Object[0])).b(audioBean) && this.f52254a.isPackUp()) {
                this.f52254a.expanded();
                return;
            }
            return;
        }
        EnFloatingView enFloatingView = new EnFloatingView(activity);
        this.f52254a = enFloatingView;
        e(enFloatingView);
    }

    public static d k() {
        return b.f52261a;
    }

    private FrameLayout l(Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            return (FrameLayout) activity.getWindow().getDecorView().findViewById(16908290);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    private FrameLayout n() {
        WeakReference weakReference = this.f52255b;
        if (weakReference == null) {
            return null;
        }
        return (FrameLayout) weakReference.get();
    }

    public d d(Activity activity, AudioBean audioBean) {
        j(activity, audioBean);
        return this;
    }

    public d f(Activity activity) {
        g(activity, l(activity));
        return this;
    }

    public void g(Activity activity, FrameLayout frameLayout) {
        FloatingMagnetView floatingMagnetView;
        String simpleName = activity.getClass().getSimpleName();
        if (!TextUtils.equals(this.f52257d, simpleName)) {
            this.f52257d = simpleName;
            FloatingMagnetView floatingMagnetView2 = this.f52254a;
            if (floatingMagnetView2 != null) {
                floatingMagnetView2.packUp();
            }
        }
        if (frameLayout == null || (floatingMagnetView = this.f52254a) == null) {
            this.f52255b = new WeakReference(frameLayout);
            return;
        }
        floatingMagnetView.setOnOptionListener(new a(frameLayout));
        if (this.f52254a.getParent() != frameLayout) {
            if (this.f52254a.getParent() != null) {
                ((ViewGroup) this.f52254a.getParent()).removeView(this.f52254a);
            }
            this.f52254a.attach(activity);
            this.f52255b = new WeakReference(frameLayout);
            frameLayout.addView(this.f52254a);
        }
    }

    public d h(Activity activity) {
        i(l(activity));
        return this;
    }

    public void i(ViewGroup viewGroup) {
        FloatingMagnetView floatingMagnetView = this.f52254a;
        if (!(floatingMagnetView == null || viewGroup == null || !ViewCompat.isAttachedToWindow(floatingMagnetView))) {
            viewGroup.removeView(this.f52254a);
        }
        if (n() == viewGroup) {
            this.f52255b = null;
        }
    }

    public AudioBean m() {
        return this.f52258e;
    }

    public Boolean o() {
        boolean z10;
        if (this.f52254a.getVisibility() == 8) {
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    public d p(Long l11, Long l12) {
        if (this.f52254a != null) {
            int longValue = (int) (((((float) l11.longValue()) * 1.0f) / ((float) l12.longValue())) * 100.0f);
            if (longValue > 100) {
                longValue = 100;
            }
            this.f52254a.onProgress(longValue);
        }
        return this;
    }

    public d q(int i11) {
        FloatingMagnetView floatingMagnetView = this.f52254a;
        if (floatingMagnetView != null) {
            floatingMagnetView.onStateChanged(i11);
        }
        return this;
    }

    public void r() {
        FloatingMagnetView floatingMagnetView = this.f52254a;
        if (floatingMagnetView != null) {
            floatingMagnetView.packUp();
        }
    }

    public void s() {
        FloatingMagnetView floatingMagnetView = this.f52254a;
        if (floatingMagnetView != null) {
            floatingMagnetView.packUpAnimation();
        }
    }

    public d t(AudioBean audioBean) {
        if (audioBean != null) {
            this.f52258e = audioBean;
            a.C0299a aVar = lg.a.f27369a;
            aVar.c("EnFloatingView", "prepare..mEnFloatingView.." + this.f52254a, false);
            FloatingMagnetView floatingMagnetView = this.f52254a;
            if (floatingMagnetView != null) {
                floatingMagnetView.prepare();
            }
        }
        return this;
    }

    public void u(IFloatingApi.a aVar) {
        this.f52256c.remove(aVar);
    }

    public void v(IFloatingApi.a aVar) {
        this.f52256c.add(aVar);
    }

    public d w(int i11) {
        FloatingMagnetView floatingMagnetView = this.f52254a;
        if (!(floatingMagnetView == null || floatingMagnetView.getVisibility() == i11)) {
            this.f52254a.setVisibility(i11);
        }
        return this;
    }

    public void x(String str) {
        m().setTitle(str);
    }

    private d() {
        this.f52257d = "";
        this.f52258e = null;
        this.f52256c = new ArrayList();
    }
}
