package com.transsion.videofloat.manager;

import android.app.Application;
import android.provider.Settings;
import androidx.fragment.app.FragmentActivity;
import cf.f;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.integration.event.EventConstants;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.permissionx.guolindev.callback.PermissionDialogClickType;
import com.tencent.mmkv.MMKV;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.player.orplayer.g;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.videofloat.R$mipmap;
import com.transsion.videofloat.R$string;
import com.transsion.videofloat.dialog.VideoFloatPermissionDialog;
import com.transsion.videofloat.view.VideoFloatView;
import com.transsion.web.api.WebConstants;
import java.util.HashMap;
import java.util.List;
import ko.l0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import ox.b;
import ox.e;
import ye.c;

/* compiled from: source */
public final class i implements b {
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public VideoFloatView f70082b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public boolean f70083c;

    /* compiled from: source */
    public static final class a implements sx.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ sx.a f70084a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ i f70085b;

        a(sx.a aVar, i iVar) {
            this.f70084a = aVar;
            this.f70085b = iVar;
        }

        public boolean a(px.a aVar) {
            sx.a aVar2 = this.f70084a;
            if (aVar2 != null) {
                return aVar2.a(aVar);
            }
            return false;
        }

        public void b(px.a aVar) {
            String str;
            if (aVar != null) {
                i iVar = this.f70085b;
                String r11 = aVar.r();
                UGCVideo v11 = aVar.v();
                if (v11 != null) {
                    str = v11.getUgcVideoId();
                } else {
                    str = null;
                }
                iVar.q(r11, str, aVar.h(), aVar.e());
            }
            sx.a aVar2 = this.f70084a;
            if (aVar2 != null) {
                aVar2.b(aVar);
            }
        }

        public void c(px.a aVar) {
            String k11;
            this.f70085b.f70083c = false;
            sx.a aVar2 = this.f70084a;
            if (aVar2 != null) {
                aVar2.c(aVar);
            }
            this.f70085b.f70082b = null;
            if (aVar != null && (k11 = aVar.k()) != null) {
                a0.f70040a.e(k11);
            }
        }
    }

    private final void n(FragmentActivity fragmentActivity, boolean z10, String str, String str2, String str3, String str4) {
        if (!p()) {
            w(this, fragmentActivity, z10, str, str2, str3, str4, (Function1) null, 64, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit o(Function1 function1, i iVar, px.a aVar, boolean z10, sx.a aVar2, boolean z11) {
        if (z11) {
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
            iVar.u(aVar, z10, aVar2);
        } else if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        return Unit.f74408a;
    }

    private final boolean p() {
        return Settings.canDrawOverlays(Utils.a());
    }

    /* access modifiers changed from: private */
    public final void q(String str, String str2, String str3, String str4) {
        HashMap hashMap = new HashMap();
        if (str != null) {
            hashMap.put("subject_id", str);
        }
        if (str4 != null) {
            hashMap.put("ops", str4);
        }
        if (str2 != null) {
            hashMap.put("ugc_video_id", str2);
        }
        hashMap.put("opt_type", "float_back_page");
        hashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, "float");
        hj.i.f61672a.p(str3, hashMap);
    }

    private final void r(boolean z10, String str, String str2, String str3, String str4) {
        String str5;
        HashMap hashMap = new HashMap();
        if (str != null) {
            hashMap.put("subject_id", str);
        }
        if (str2 != null) {
            hashMap.put("ugc_video_id", str2);
        }
        if (str4 != null) {
            hashMap.put("ops", str4);
        }
        if (z10) {
            str5 = "allow";
        } else {
            str5 = "cancel";
        }
        hashMap.put("opt_type", str5);
        hashMap.put(WebConstants.PAGE_FROM, str3);
        hj.i.f61672a.p(b.f76203a.d(), hashMap);
    }

    private final void s(String str, String str2, String str3, String str4) {
        HashMap hashMap = new HashMap();
        if (str != null) {
            hashMap.put("subject_id", str);
        }
        if (str2 != null) {
            hashMap.put("ugc_video_id", str2);
        }
        if (str4 != null) {
            hashMap.put("ops", str4);
        }
        hashMap.put(WebConstants.PAGE_FROM, str3);
        hj.i.f61672a.r(b.f76203a.d(), hashMap);
    }

    private final void t(boolean z10, boolean z11) {
        String str;
        HashMap hashMap = new HashMap();
        hashMap.put("has_permission", String.valueOf(z11));
        if (z10) {
            str = "click";
        } else {
            str = "auto";
        }
        hashMap.put(EventConstants.KEY_ACTION, str);
        hj.i.f61672a.s("float_opt", "app_perf", hashMap);
    }

    private final void u(px.a aVar, boolean z10, sx.a aVar2) {
        b.C0836b.a(this, false, 1, (Object) null);
        if (this.f70082b == null) {
            Application a11 = Utils.a();
            Intrinsics.g(a11, "getApp(...)");
            this.f70082b = new VideoFloatView(a11);
        }
        VideoFloatView videoFloatView = this.f70082b;
        if (videoFloatView != null) {
            a.C0299a.f(lg.a.f27369a, "VideoFloat", "showFloat", false, 4, (Object) null);
            a0.f70040a.a(aVar.k(), aVar.f());
            this.f70083c = true;
            videoFloatView.addToWindow(z10, aVar);
            videoFloatView.setVideoFloatListener(new a(aVar2, this));
        }
    }

    private final void v(FragmentActivity fragmentActivity, boolean z10, String str, String str2, String str3, String str4, Function1 function1) {
        c.f50041a.e(fragmentActivity).b("android.permission.SYSTEM_ALERT_WINDOW").b().c(new e(z10, this, str2, str3, str, str4)).d(new f(this, str2, str3, str, str4)).a(new g(this, function1));
    }

    static /* synthetic */ void w(i iVar, FragmentActivity fragmentActivity, boolean z10, String str, String str2, String str3, String str4, Function1 function1, int i11, Object obj) {
        Function1 function12;
        if ((i11 & 64) != 0) {
            function12 = null;
        } else {
            function12 = function1;
        }
        iVar.v(fragmentActivity, z10, str, str2, str3, str4, function12);
    }

    /* access modifiers changed from: private */
    public static final void x(boolean z10, i iVar, String str, String str2, String str3, String str4, f fVar, List list, boolean z11, boolean z12) {
        boolean z13 = z10;
        f fVar2 = fVar;
        List list2 = list;
        Intrinsics.h(fVar2, "scope");
        Intrinsics.h(list2, "deniedList");
        if (!z11) {
            a.C0299a.f(lg.a.f27369a, "VideoFloat", "请求权限之后，", false, 4, (Object) null);
            return;
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "VideoFloat", "请求权限前，提示弹窗，isFullLand：" + z10, false, 4, (Object) null);
        if (z13) {
            fVar2.d(new VideoFloatPermissionDialog(false, list2));
        } else {
            fVar2.e(list2, new bf.a((String) null, Utils.a().getString(R$string.video_float_tips_v2), Utils.a().getString(R$string.video_float_enable), Integer.valueOf(R$mipmap.video_float_ic_permission_img), Integer.valueOf(R$color.white_20), 1, (DefaultConstructorMarker) null));
        }
        iVar.s(str, str2, str3, str4);
    }

    /* access modifiers changed from: private */
    public static final void y(i iVar, String str, String str2, String str3, String str4, BaseDialog baseDialog, Boolean bool, PermissionDialogClickType permissionDialogClickType) {
        boolean z10;
        if (permissionDialogClickType == PermissionDialogClickType.POSITIVE) {
            z10 = true;
        } else {
            z10 = false;
        }
        iVar.r(z10, str, str2, str3, str4);
    }

    /* access modifiers changed from: private */
    public static final void z(i iVar, Function1 function1, boolean z10, List list, List list2) {
        Intrinsics.h(list, "grantedList");
        Intrinsics.h(list2, "deniedList");
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "VideoFloat", "请求权限结果:" + z10, false, 4, (Object) null);
        iVar.t(true, z10);
        if (z10) {
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
        } else if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    public boolean b(String str) {
        px.a floatBean;
        Intrinsics.h(str, "tag");
        VideoFloatView videoFloatView = this.f70082b;
        if (videoFloatView == null || (floatBean = videoFloatView.getFloatBean()) == null) {
            return false;
        }
        String r11 = floatBean.r();
        int q11 = floatBean.q();
        int c11 = floatBean.c();
        return Intrinsics.c(str, r11 + q11 + c11);
    }

    public boolean c(g gVar) {
        g gVar2;
        g gVar3;
        boolean z10;
        a.C0299a aVar = lg.a.f27369a;
        boolean z11 = this.f70083c;
        VideoFloatView videoFloatView = this.f70082b;
        g gVar4 = null;
        if (videoFloatView != null) {
            gVar2 = videoFloatView.getPlayer();
        } else {
            gVar2 = null;
        }
        a.C0299a.f(aVar, "VideoFloat", "1-isEnterFloat：" + z11 + ", " + gVar2 + ", " + gVar + " ", false, 4, (Object) null);
        if (!this.f70083c) {
            return false;
        }
        VideoFloatView videoFloatView2 = this.f70082b;
        if (videoFloatView2 != null) {
            gVar3 = videoFloatView2.getPlayer();
        } else {
            gVar3 = null;
        }
        if (gVar3 == null) {
            z10 = false;
        } else {
            VideoFloatView videoFloatView3 = this.f70082b;
            if (videoFloatView3 != null) {
                gVar4 = videoFloatView3.getPlayer();
            }
            z10 = Intrinsics.c(gVar4, gVar);
        }
        if (z10) {
            return true;
        }
        return false;
    }

    public void d() {
        t(false, p());
    }

    public void e(FragmentActivity fragmentActivity, String str, String str2, String str3, String str4) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(str3, "pageName");
        Function0 p11 = l0.f2391a.p();
        if ((p11 == null || !((Boolean) p11.invoke()).booleanValue()) && !e.f76209a.b().c()) {
            com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
            MMKV b11 = bVar.b();
            b.a aVar = b.f76203a;
            if (!b11.getBoolean(aVar.b(), false) && !fragmentActivity.isDestroyed() && !fragmentActivity.isFinishing()) {
                bVar.b().putBoolean(aVar.b(), true);
                n(fragmentActivity, false, str3, str, str2, str4);
            }
        }
    }

    public void f(boolean z10) {
        if (!z10) {
            a0.f70040a.d();
        }
        this.f70083c = false;
        VideoFloatView videoFloatView = this.f70082b;
        if (videoFloatView != null) {
            videoFloatView.removeFromWindow();
        }
        this.f70082b = null;
    }

    public void g(FragmentActivity fragmentActivity, px.a aVar, boolean z10, boolean z11, Function1 function1, sx.a aVar2) {
        String str;
        px.a aVar3 = aVar;
        boolean z12 = z10;
        Function1 function12 = function1;
        FragmentActivity fragmentActivity2 = fragmentActivity;
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(aVar, "floatBean");
        Function0 p11 = l0.f2391a.p();
        if (p11 == null || !((Boolean) p11.invoke()).booleanValue()) {
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
            }
            lg.a.f27369a.c("VideoFloat", "单播放器 禁用pip功能", true);
            return;
        }
        aVar.D(z10);
        if (!p()) {
            a.C0299a aVar4 = lg.a.f27369a;
            aVar4.c("VideoFloat", "checkShowFloatView no permission proactive:" + z10, true);
            if (z12) {
                String h11 = aVar.h();
                String r11 = aVar.r();
                UGCVideo v11 = aVar.v();
                if (v11 != null) {
                    str = v11.getUgcVideoId();
                } else {
                    str = null;
                }
                String str2 = str;
                v(fragmentActivity, z11, h11, r11, str2, aVar.e(), new h(function1, this, aVar, z10, aVar2));
            } else if (function12 != null) {
                function12.invoke(Boolean.FALSE);
            }
        } else {
            a.C0299a.f(lg.a.f27369a, "VideoFloat", "checkShowFloatView--has permission showFloat", false, 4, (Object) null);
            if (function12 != null) {
                function12.invoke(Boolean.TRUE);
            }
            u(aVar, z10, aVar2);
        }
    }

    public boolean isPlaying() {
        VideoFloatView videoFloatView;
        if (this.f70083c && (videoFloatView = this.f70082b) != null) {
            return videoFloatView.isPlaying();
        }
        return false;
    }
}
