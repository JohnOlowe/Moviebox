package com.transsion.ninegridview;

import android.content.Context;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.recyclerview.widget.RecyclerView;
import com.aliyun.player.bean.ErrorCode;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.player.config.RenderType;
import com.transsion.player.orplayer.g;
import com.transsion.player.p008enum.ScaleMode;
import com.transsion.player.ui.ORPlayerView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import nh.m;
import nh.n;
import pn.c;
import pn.d;

/* compiled from: source */
public final class a implements d {

    /* renamed from: h  reason: collision with root package name */
    public static final C0688a f56559h = new C0688a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public static final bo.d f56560i = new bo.d(RenderType.TEXTURE_VIEW, false, 0, 1000, 1000, 200, 10, 0, 0, 0, 0, false, false, false, false, false, (String) null, 130950, (DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private g f56561a;

    /* renamed from: b  reason: collision with root package name */
    private qn.a f56562b;

    /* renamed from: c  reason: collision with root package name */
    private c f56563c;

    /* renamed from: d  reason: collision with root package name */
    private n f56564d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public boolean f56565e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public pn.a f56566f;

    /* renamed from: g  reason: collision with root package name */
    private Context f56567g;

    /* renamed from: com.transsion.ninegridview.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0688a {
        public /* synthetic */ C0688a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final bo.d a() {
            return a.f56560i;
        }

        private C0688a() {
        }
    }

    /* compiled from: source */
    public static final class b implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f56568a;

        b(a aVar) {
            this.f56568a = aVar;
        }

        public void onConnected() {
            n.a.a(this);
        }

        public void onDisconnected() {
            this.f56568a.f56565e = true;
        }

        public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
            Intrinsics.h(network, "network");
            Intrinsics.h(networkCapabilities, "networkCapabilities");
            pn.a b11 = this.f56568a.f56566f;
            if (b11 != null) {
                int a11 = b11.a();
                a aVar = this.f56568a;
                if (aVar.f56565e && a11 == ErrorCode.ERROR_LOADING_TIMEOUT.getValue()) {
                    qn.a g11 = aVar.g();
                    if (g11 != null) {
                        g11.w();
                    }
                    aVar.f56565e = false;
                }
            }
        }
    }

    public void a() {
        Context context = this.f56567g;
        if (context != null) {
            j(context);
        }
    }

    public final void f() {
        g gVar = this.f56561a;
        if (gVar != null) {
            gVar.release();
        }
        this.f56561a = null;
        qn.a aVar = this.f56562b;
        if (aVar != null) {
            aVar.a();
        }
        this.f56562b = null;
        c cVar = this.f56563c;
        if (cVar != null) {
            cVar.e();
        }
        this.f56563c = null;
        m.f34545a.m(this.f56564d);
        this.f56564d = null;
    }

    public final qn.a g() {
        return this.f56562b;
    }

    public final void h() {
        if (this.f56563c == null) {
            this.f56563c = new c();
        }
        c cVar = this.f56563c;
        if (cVar != null) {
            cVar.e();
        }
    }

    public final void i() {
        if (this.f56564d == null) {
            b bVar = new b(this);
            this.f56564d = bVar;
            m.f34545a.l(bVar);
        }
    }

    public final void j(Context context) {
        Intrinsics.h(context, "context");
        if (this.f56561a == null) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.g(applicationContext, "getApplicationContext(...)");
            ORPlayerView oRPlayerView = new ORPlayerView(applicationContext, RenderType.TEXTURE_VIEW);
            Context applicationContext2 = context.getApplicationContext();
            Intrinsics.g(applicationContext2, "getApplicationContext(...)");
            g a11 = new g.a(applicationContext2).a();
            a11.setPlayerConfig(f56560i);
            a11.setTextureView(oRPlayerView.getTextureView());
            a11.setScaleMode(ScaleMode.SCALE_ASPECT_FILL);
            a11.setMute(true);
            this.f56562b = new qn.a(a11, oRPlayerView);
            pn.a aVar = new pn.a();
            aVar.b(this.f56562b);
            a11.setPlayerListener(aVar);
            this.f56566f = aVar;
            this.f56561a = a11;
            c cVar = this.f56563c;
            if (cVar != null) {
                cVar.k(this.f56562b);
            }
            i();
            a.C0299a.f(lg.a.f27369a, "GifPlayerManager", "initPlayer", false, 4, (Object) null);
        }
    }

    public final void k() {
        g gVar = this.f56561a;
        if (gVar != null) {
            gVar.pause();
        }
    }

    public final void l() {
        g gVar = this.f56561a;
        if (gVar != null) {
            gVar.play();
        }
    }

    public final void m() {
        qn.a aVar = this.f56562b;
        if (aVar != null) {
            aVar.x(-1);
        }
    }

    public final void n(RecyclerView recyclerView, BaseQuickAdapter baseQuickAdapter) {
        Intrinsics.h(recyclerView, "recyclerView");
        this.f56567g = recyclerView.getContext();
        h();
        c cVar = this.f56563c;
        if (cVar != null) {
            cVar.j(baseQuickAdapter);
            recyclerView.addOnScrollListener(cVar);
        }
        c cVar2 = this.f56563c;
        if (cVar2 != null) {
            cVar2.l(this);
        }
    }
}
