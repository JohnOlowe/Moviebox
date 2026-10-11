/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.factory;

import android.os.Build;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mmkv.MMKV;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.shorttv.factory.f;
import com.transsion.postdetail.shorttv.factory.g$a;
import com.transsion.postdetail.util.ShortTVFloatManager;
import com.transsion.videofloat.bean.FloatActionType;
import com.transsion.videofloat.bean.FloatPlayType;
import com.transsion.videofloat.manager.a0;
import java.util.List;
import js.j;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import ox.b;
import ox.b$b;
import ox.c;
import ox.e;
import ox.e$a;
import px.a;

public final class g
implements qs.g {
    public static /* synthetic */ Unit i(FragmentActivity fragmentActivity, boolean bl) {
        return g.k(fragmentActivity, bl);
    }

    private final a j(j object) {
        a a9;
        ORPlayerView oRPlayerView = ((j)object).g();
        com.transsion.player.orplayer.g g9 = ((j)object).c();
        FloatPlayType floatPlayType = FloatPlayType.SHORT_TV;
        String string2 = ((j)object).i();
        int n8 = ((j)object).h();
        int n9 = ((j)object).a();
        String string3 = ((j)object).e();
        Object object2 = a9;
        a9 = new a(oRPlayerView, g9, null, floatPlayType, string2, n8, n9, "", string3);
        object2 = SubjectType.SHORT_TV.getValue();
        a9.J((Integer)object2);
        object2 = ((j)object).b();
        a9.A((String)object2);
        object = ((j)object).d();
        a9.B((String)object);
        return a9;
    }

    private static final Unit k(FragmentActivity fragmentActivity, boolean bl) {
        if (bl) {
            fragmentActivity.finish();
        }
        return Unit.a;
    }

    public void a(FragmentActivity fragmentActivity, boolean bl, boolean bl2, ViewGroup viewGroup) {
        boolean bl3;
        String string2;
        Intrinsics.h(fragmentActivity, "activity");
        e$a e$a = e.a;
        Object object = e$a.b();
        boolean bl4 = object.c();
        if (!bl4) {
            return;
        }
        object = com.transsion.baselib.report.launch.b.a.b();
        bl4 = ((MMKV)object).getBoolean(string2 = "k_pip_enable", bl3 = true);
        if (!bl4) {
            return;
        }
        e$a.b().a(fragmentActivity, bl3, bl2, viewGroup);
    }

    public void b(FragmentActivity fragmentActivity, String string2, String string3, String string4) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(string2, "subjectId");
        Intrinsics.h(string3, "pageName");
        b.a.c().e(fragmentActivity, string2, null, string3, string4);
    }

    public void c() {
        b$b.a(b.a.c(), false, 1, null);
    }

    public com.transsion.player.orplayer.g d(String object) {
        int n8;
        if (object != null && (n8 = object.length()) != 0) {
            a0 a02 = a0.a;
            ShortTVFloatManager shortTVFloatManager = ShortTVFloatManager.b;
            object = shortTVFloatManager.k((String)object);
            object = a02.b((String)object);
        } else {
            object = null;
        }
        return object;
    }

    public boolean e(com.transsion.player.orplayer.g g9) {
        return a0.a.c(g9);
    }

    public boolean f(com.transsion.player.orplayer.g g9) {
        return c.a.c(g9);
    }

    public void g(FragmentActivity fragmentActivity, j object) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(object, "bean");
        a a9 = this.j((j)object);
        Object object2 = com.transsion.baselib.report.launch.b.a.b();
        Object object3 = "k_pip_enable";
        boolean bl = true;
        boolean bl2 = ((MMKV)object2).getBoolean((String)object3, bl);
        if (!bl2) {
            lg.a.a.c("VideoFloat", "shottv \u8bbe\u7f6e\u9875pip\u5f00\u5173\u88ab\u5173\u95ed\u4e86", bl);
            return;
        }
        object2 = e.a;
        object3 = ((e$a)object2).b();
        boolean bl3 = object3.c();
        if (bl3) {
            lg.a.a.c("VideoFloat-pip", "shottv \u5f53\u524d\u53ef\u7528\u753b\u4e2d\u753b\uff0c\u4f7f\u7528\u753b\u4e2d\u753b\u64ad\u653e", bl);
            object = ((e$a)object2).b();
            object2 = FloatActionType.HOME;
            object.k(fragmentActivity, a9, (FloatActionType)((Object)object2), false);
            return;
        }
        object2 = ShortTVFloatManager.b;
        object = ((j)object).f();
        ((ShortTVFloatManager)object2).w((List)object);
        object3 = b.a.c();
        f f9 = new f(fragmentActivity);
        g$a g$a = new g$a();
        object3.g(fragmentActivity, a9, false, false, f9, g$a);
    }

    public void h(boolean bl, FragmentActivity fragmentActivity, j object) {
        Object object2 = "bean";
        Intrinsics.h(object, (String)object2);
        if (bl) {
            int n8;
            if (fragmentActivity != null && (n8 = fragmentActivity.isDestroyed()) == 0 && (n8 = fragmentActivity.isFinishing()) == 0) {
                object = this.j((j)object);
                n8 = Build.VERSION.SDK_INT;
                int n9 = 31;
                if (n8 >= n9) {
                    object2 = e.a.b();
                    object2.h(fragmentActivity, (a)object);
                }
            } else {
                return;
            }
        }
        e.a.b().onPipModeChanged(bl);
    }
}

