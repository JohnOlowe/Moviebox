/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.manager;

import android.content.Context;
import android.provider.Settings;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.Utils;
import com.permissionx.guolindev.callback.PermissionDialogClickType;
import com.tencent.mmkv.MMKV;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.videofloat.R$mipmap;
import com.transsion.videofloat.R$string;
import com.transsion.videofloat.dialog.VideoFloatPermissionDialog;
import com.transsion.videofloat.manager.a0;
import com.transsion.videofloat.manager.e;
import com.transsion.videofloat.manager.f;
import com.transsion.videofloat.manager.g;
import com.transsion.videofloat.manager.h;
import com.transsion.videofloat.manager.i$a;
import com.transsion.videofloat.view.VideoFloatView;
import java.util.HashMap;
import java.util.List;
import ko.l0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import ox.b;
import ox.b$a;
import ox.b$b;
import sx.a;
import ze.c;

public final class i
implements b {
    private VideoFloatView b;
    private boolean c;

    public static /* synthetic */ void a(i i8, String string2, String string3, String string4, String string5, BaseDialog baseDialog, Boolean bl, PermissionDialogClickType permissionDialogClickType) {
        i.y(i8, string2, string3, string4, string5, baseDialog, bl, permissionDialogClickType);
    }

    public static /* synthetic */ Unit h(Function1 function1, i i8, px.a a9, boolean bl, a a10, boolean bl2) {
        return i.o(function1, i8, a9, bl, a10, bl2);
    }

    public static /* synthetic */ void i(boolean bl, i i8, String string2, String string3, String string4, String string5, cf.f f9, List list2, boolean bl2, boolean bl3) {
        i.x(bl, i8, string2, string3, string4, string5, f9, list2, bl2, bl3);
    }

    public static /* synthetic */ void j(i i8, Function1 function1, boolean bl, List list2, List list3) {
        i.z(i8, function1, bl, list2, list3);
    }

    public static final /* synthetic */ void k(i i8, String string2, String string3, String string4, String string5) {
        i8.q(string2, string3, string4, string5);
    }

    public static final /* synthetic */ void l(i i8, boolean bl) {
        i8.c = bl;
    }

    public static final /* synthetic */ void m(i i8, VideoFloatView videoFloatView) {
        i8.b = videoFloatView;
    }

    private final void n(FragmentActivity fragmentActivity, boolean bl, String string2, String string3, String string4, String string5) {
        boolean bl2 = this.p();
        if (bl2) {
            return;
        }
        i.w(this, fragmentActivity, bl, string2, string3, string4, string5, null, 64, null);
    }

    private static final Unit o(Function1 function1, i object, px.a a9, boolean bl, a a10, boolean bl2) {
        if (bl2) {
            if (function1 != null) {
                Boolean bl3 = Boolean.TRUE;
                function1.invoke(bl3);
            }
            ((i)object).u(a9, bl, a10);
        } else if (function1 != null) {
            object = Boolean.FALSE;
            function1.invoke(object);
        }
        return Unit.a;
    }

    private final boolean p() {
        return Settings.canDrawOverlays(Utils.a());
    }

    private final void q(String string2, String string3, String string4, String string5) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        if (string2 != null) {
            String string6 = "subject_id";
            hashMap.put(string6, string2);
        }
        if (string5 != null) {
            string2 = "ops";
            hashMap.put(string2, string5);
        }
        if (string3 != null) {
            string2 = "ugc_video_id";
            hashMap.put(string2, string3);
        }
        hashMap.put("opt_type", "float_back_page");
        hashMap.put("type", "float");
        hj.i.a.p(string4, hashMap);
    }

    private final void r(boolean bl, String string2, String string3, String string4, String string5) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        if (string2 != null) {
            String string6 = "subject_id";
            hashMap.put(string6, string2);
        }
        if (string3 != null) {
            string2 = "ugc_video_id";
            hashMap.put(string2, string3);
        }
        if (string5 != null) {
            string2 = "ops";
            hashMap.put(string2, string5);
        }
        Object object = bl ? "allow" : "cancel";
        hashMap.put("opt_type", (String)object);
        hashMap.put("page_from", string4);
        object = hj.i.a;
        string2 = ox.b.a.d();
        ((hj.i)object).p(string2, hashMap);
    }

    private final void s(String object, String string2, String string3, String string4) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        if (object != null) {
            String string5 = "subject_id";
            hashMap.put(string5, (String)object);
        }
        if (string2 != null) {
            object = "ugc_video_id";
            hashMap.put((String)object, string2);
        }
        if (string4 != null) {
            object = "ops";
            hashMap.put((String)object, string4);
        }
        hashMap.put("page_from", string3);
        object = hj.i.a;
        string2 = ox.b.a.d();
        ((hj.i)object).r(string2, hashMap);
    }

    private final void t(boolean bl, boolean bl2) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string2 = "has_permission";
        String string3 = String.valueOf(bl2);
        hashMap.put(string2, string3);
        String string4 = bl ? "click" : "auto";
        hashMap.put("action", string4);
        hj.i.a.s("float_opt", "app_perf", hashMap);
    }

    private final void u(px.a object, boolean bl, a a9) {
        Object object2;
        Object object3 = null;
        int n8 = 1;
        b$b.a(this, false, n8, null);
        VideoFloatView videoFloatView = this.b;
        if (videoFloatView == null) {
            object3 = Utils.a();
            object2 = "getApp(...)";
            Intrinsics.g(object3, (String)object2);
            this.b = videoFloatView = new VideoFloatView((Context)object3);
        }
        if ((videoFloatView = this.b) != null) {
            object2 = lg.a.a;
            int n9 = 4;
            String string2 = "showFloat";
            a$a.f((a$a)object2, "VideoFloat", string2, false, n9, null);
            object3 = a0.a;
            object2 = ((px.a)object).k();
            com.transsion.player.orplayer.g g9 = ((px.a)object).f();
            ((a0)object3).a((String)object2, g9);
            this.c = n8;
            videoFloatView.addToWindow(bl, (px.a)object);
            object = new i$a(a9, this);
            videoFloatView.setVideoFloatListener((a)object);
        }
    }

    private final void v(FragmentActivity object, boolean bl, String string2, String string3, String string4, String string5, Function1 function1) {
        Object object2;
        e e9;
        object = ye.c.a.e((FragmentActivity)object);
        Object object3 = new String[]{"android.permission.SYSTEM_ALERT_WINDOW"};
        object = ((ye.a)object).b((String)object3).b();
        object3 = e9;
        e9 = new e(bl, this, string3, string4, string2, string5);
        object = object.c(e9);
        object3 = object2;
        object2 = new f(this, string3, string4, string2, string5);
        object = object.d((ze.a)object2);
        object2 = new g(this, function1);
        object.a((c)object2);
    }

    static /* synthetic */ void w(i i8, FragmentActivity fragmentActivity, boolean bl, String string2, String string3, String string4, String string5, Function1 function1, int n8, Object object) {
        Function1 function12;
        int n9 = n8 & 0x40;
        if (n9 != 0) {
            n9 = 0;
            function12 = null;
        } else {
            function12 = function1;
        }
        i8.v(fragmentActivity, bl, string2, string3, string4, string5, function12);
    }

    private static final void x(boolean bl, i object, String string2, String string3, String string4, String string5, cf.f f9, List list2, boolean bl2, boolean bl3) {
        Intrinsics.h(f9, "scope");
        Object object2 = "deniedList";
        Intrinsics.h(list2, (String)object2);
        if (!bl2) {
            a$a a$a = lg.a.a;
            object = "VideoFloat";
            string2 = "\u8bf7\u6c42\u6743\u9650\u4e4b\u540e\uff0c";
            int n8 = 4;
            a$a.f(a$a, (String)object, string2, false, n8, null);
            return;
        }
        Object object3 = lg.a.a;
        object2 = new StringBuilder();
        Object object4 = "\u8bf7\u6c42\u6743\u9650\u524d\uff0c\u63d0\u793a\u5f39\u7a97\uff0cisFullLand\uff1a";
        ((StringBuilder)object2).append((String)object4);
        ((StringBuilder)object2).append(bl);
        Object object5 = ((StringBuilder)object2).toString();
        int n9 = 4;
        String string6 = "VideoFloat";
        Integer n10 = null;
        a$a.f((a$a)object3, string6, (String)object5, false, n9, null);
        if (bl) {
            boolean bl4 = false;
            object2 = null;
            VideoFloatPermissionDialog videoFloatPermissionDialog = new VideoFloatPermissionDialog(false, list2);
            f9.d(videoFloatPermissionDialog);
        } else {
            bf.a a9;
            object2 = Utils.a();
            int n11 = R$string.video_float_tips_v2;
            object3 = ((Context)object2).getString(n11);
            object2 = Utils.a();
            n11 = R$string.video_float_enable;
            string6 = ((Context)object2).getString(n11);
            object5 = R$mipmap.video_float_ic_permission_img;
            int n12 = R$color.white_20;
            n10 = n12;
            n9 = 1;
            object4 = a9;
            a9 = new bf.a(null, (String)object3, string6, (Integer)object5, n10, n9, null);
            f9.e(list2, a9);
        }
        super.s(string2, string3, string4, string5);
    }

    private static final void y(i i8, String string2, String string3, String string4, String string5, BaseDialog object, Boolean bl, PermissionDialogClickType permissionDialogClickType) {
        boolean bl2;
        object = PermissionDialogClickType.POSITIVE;
        if (permissionDialogClickType == object) {
            bl2 = true;
        } else {
            bl2 = false;
            object = null;
        }
        i8.r(bl2, string2, string3, string4, string5);
    }

    private static final void z(i object, Function1 function1, boolean bl, List object2, List object3) {
        Intrinsics.h(object2, "grantedList");
        Intrinsics.h(object3, "deniedList");
        a$a a$a = lg.a.a;
        object2 = new StringBuilder();
        object3 = "\u8bf7\u6c42\u6743\u9650\u7ed3\u679c:";
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append(bl);
        String string2 = ((StringBuilder)object2).toString();
        int n8 = 4;
        String string3 = "VideoFloat";
        a$a.f(a$a, string3, string2, false, n8, null);
        boolean bl2 = true;
        ((i)object).t(bl2, bl);
        if (bl) {
            if (function1 != null) {
                object = Boolean.TRUE;
                function1.invoke(object);
            }
        } else if (function1 != null) {
            object = Boolean.FALSE;
            function1.invoke(object);
        }
    }

    public boolean b(String string2) {
        Intrinsics.h(string2, "tag");
        Object object = this.b;
        if (object != null && (object = ((VideoFloatView)object).getFloatBean()) != null) {
            String string3 = ((px.a)object).r();
            int n8 = ((px.a)object).q();
            int n9 = ((px.a)object).c();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append(n8);
            stringBuilder.append(n9);
            object = stringBuilder.toString();
            return Intrinsics.c(string2, object);
        }
        return false;
    }

    public boolean c(com.transsion.player.orplayer.g g9) {
        Object object = lg.a.a;
        boolean bl = this.c;
        Object object2 = this.b;
        com.transsion.player.orplayer.g g10 = null;
        object2 = object2 != null ? ((VideoFloatView)object2).getPlayer() : null;
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "1-isEnterFloat\uff1a";
        stringBuilder.append(string2);
        stringBuilder.append(bl);
        String string3 = ", ";
        stringBuilder.append(string3);
        stringBuilder.append(object2);
        stringBuilder.append(string3);
        stringBuilder.append(g9);
        stringBuilder.append(" ");
        object2 = stringBuilder.toString();
        int n8 = 4;
        stringBuilder = null;
        a$a.f((a$a)object, "VideoFloat", (String)object2, false, n8, null);
        boolean bl2 = this.c;
        bl = false;
        string3 = null;
        if (bl2) {
            boolean bl3;
            object = this.b;
            if (object != null) {
                object = ((VideoFloatView)object).getPlayer();
            } else {
                bl2 = false;
                object = null;
            }
            if (object == null) {
                bl3 = false;
                g9 = null;
            } else {
                object = this.b;
                if (object != null) {
                    g10 = ((VideoFloatView)object).getPlayer();
                }
                bl3 = Intrinsics.c(g10, g9);
            }
            if (bl3) {
                bl = true;
            }
        }
        return bl;
    }

    public void d() {
        boolean bl = this.p();
        this.t(false, bl);
    }

    public void e(FragmentActivity fragmentActivity, String string2, String string3, String string4, String string5) {
        Object object;
        Object object2;
        boolean bl;
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(string4, "pageName");
        Object object3 = l0.a.p();
        boolean bl2 = true;
        if (object3 != null && (bl = ((Boolean)(object3 = (Boolean)object3.invoke())).booleanValue()) == bl2) {
            return;
        }
        object3 = ox.e.a.b();
        bl = object3.c();
        if (bl) {
            return;
        }
        object3 = com.transsion.baselib.report.launch.b.a;
        Object object4 = ((com.transsion.baselib.report.launch.b)object3).b();
        boolean bl3 = ((MMKV)object4).getBoolean((String)(object2 = ((b$a)(object = ox.b.a)).b()), false);
        if (bl3) {
            return;
        }
        bl3 = fragmentActivity.isDestroyed();
        if (!bl3 && !(bl3 = fragmentActivity.isFinishing())) {
            object3 = ((com.transsion.baselib.report.launch.b)object3).b();
            object4 = ((b$a)object).b();
            ((MMKV)object3).putBoolean((String)object4, bl2);
            object = this;
            object2 = fragmentActivity;
            this.n(fragmentActivity, false, string4, string2, string3, string5);
        }
    }

    public void f(boolean bl) {
        Object object;
        if (!bl) {
            object = a0.a;
            ((a0)object).d();
        }
        bl = false;
        this.c = false;
        object = this.b;
        if (object != null) {
            ((VideoFloatView)object).removeFromWindow();
        }
        this.b = null;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void g(FragmentActivity fragmentActivity, px.a a9, boolean bl, boolean bl2, Function1 function1, a a10) {
        boolean bl3;
        Object object = a9;
        Object object2 = function1;
        Object object3 = fragmentActivity;
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(a9, "floatBean");
        Object object4 = l0.a.p();
        Object object5 = "VideoFloat";
        boolean bl4 = true;
        if (object4 != null && (bl3 = ((Boolean)(object4 = (Boolean)object4.invoke())).booleanValue()) == bl4) {
            a9.D(bl);
            bl3 = this.p();
            if (!bl3) {
                h h9;
                object4 = lg.a.a;
                StringBuilder stringBuilder = new StringBuilder();
                Object object6 = "checkShowFloatView no permission proactive:";
                stringBuilder.append((String)object6);
                stringBuilder.append(bl);
                String string2 = stringBuilder.toString();
                ((a$a)object4).c((String)object5, string2, bl4);
                if (!bl) {
                    if (function1 == null) return;
                    object4 = Boolean.FALSE;
                    function1.invoke(object4);
                    return;
                }
                String string3 = a9.h();
                object6 = a9.r();
                object4 = a9.v();
                if (object4 != null) {
                    object4 = ((UGCVideo)object4).getUgcVideoId();
                } else {
                    bl3 = false;
                    object4 = null;
                }
                Object object7 = object4;
                String string4 = a9.e();
                object4 = h9;
                object2 = function1;
                object5 = this;
                object = a9;
                Object object8 = a10;
                h9 = new h(function1, this, a9, bl, a10);
                object2 = this;
                object5 = fragmentActivity;
                String string5 = string3;
                object8 = object6;
                object3 = object7;
                String string6 = string4;
                object6 = h9;
                this.v(fragmentActivity, bl2, string5, (String)object8, (String)object7, string4, h9);
                return;
            }
            a$a a$a = lg.a.a;
            int n8 = 4;
            Object var17_23 = null;
            object3 = "VideoFloat";
            String string7 = "checkShowFloatView--has permission showFloat";
            Object var15_20 = null;
            a$a.f(a$a, (String)object3, string7, false, n8, null);
            if (function1 != null) {
                object4 = Boolean.TRUE;
                function1.invoke(object4);
            }
            object4 = this;
            object2 = a10;
            this.u(a9, bl, a10);
            return;
        }
        object4 = this;
        if (object2 != null) {
            object = Boolean.FALSE;
            object2.invoke(object);
        }
        lg.a.a.c((String)object5, "\u5355\u64ad\u653e\u5668 \u7981\u7528pip\u529f\u80fd", bl4);
    }

    public boolean isPlaying() {
        boolean bl = this.c;
        boolean bl2 = false;
        if (!bl) {
            return false;
        }
        VideoFloatView videoFloatView = this.b;
        if (videoFloatView != null) {
            bl2 = videoFloatView.isPlaying();
        }
        return bl2;
    }
}

