/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv_pugc.factory;

import android.os.Build;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mmkv.MMKV;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.shorttv_pugc.factory.e;
import com.transsion.postdetail.shorttv_pugc.factory.f$a;
import com.transsion.postdetail.util.UGCShortTVFloatManager;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.videofloat.bean.FloatActionType;
import com.transsion.videofloat.bean.FloatPlayType;
import com.transsion.videofloat.manager.a0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import ot.d;
import ox.b;
import ox.b$b;
import ox.c;
import ox.e$a;
import px.a;

public final class f
implements st.e {
    public static /* synthetic */ Unit i(FragmentActivity fragmentActivity, boolean bl) {
        return f.k(fragmentActivity, bl);
    }

    private final a j(d d9) {
        int n8;
        UGCVideoBelongToCollection uGCVideoBelongToCollection;
        a a9;
        Object object = d9.g();
        Object object2 = d9.c();
        Object object3 = FloatPlayType.SHORT_TV;
        int n9 = d9.a();
        String string2 = "";
        String string3 = d9.e();
        Object object4 = null;
        Object object5 = "";
        int n10 = -1;
        Object object6 = a9;
        a9 = new a((ORPlayerView)object, (g)object2, null, (FloatPlayType)((Object)object3), (String)object5, n10, n9, string2, string3);
        int n11 = SubjectType.SHORT_TV.getValue();
        object6 = n11;
        a9.J((Integer)object6);
        object6 = d9.b();
        a9.A((String)object6);
        object6 = d9.d();
        a9.B((String)object6);
        object6 = d9.h();
        string3 = null;
        object2 = object6 != null && (object6 = ((ShorttvModel$UGCVideo)object6).getBelongToCollection()) != null ? (object6 = ((ShorttvModel$UGCVideoCollection)object6).getCollectionId()) : null;
        object6 = d9.h();
        object4 = object6 != null && (object6 = ((ShorttvModel$UGCVideo)object6).getBelongToCollection()) != null ? (object6 = ((ShorttvModel$UGCVideoCollection)object6).getCollectionName()) : null;
        object6 = d9.h();
        if (object6 != null && (object6 = ((ShorttvModel$UGCVideo)object6).getBelongToCollection()) != null) {
            object6 = ((ShorttvModel$UGCVideoCollection)object6).getVideoNum();
            object3 = object6;
        } else {
            object3 = null;
        }
        object6 = d9.h();
        object5 = object6 != null && (object6 = ((ShorttvModel$UGCVideo)object6).getBelongToCollection()) != null ? (object6 = ((ShorttvModel$UGCVideoCollection)object6).getPosition()) : null;
        n9 = 16;
        string2 = null;
        n10 = 0;
        object = uGCVideoBelongToCollection;
        uGCVideoBelongToCollection = new UGCVideoBelongToCollection((String)object2, (String)object4, (Integer)object3, (Integer)object5, null, n9, null);
        object = d9.h();
        Object object7 = object != null ? (object = ((ShorttvModel$UGCVideo)object).getUgcVideoId()) : null;
        object = d9.h();
        Object object8 = object != null ? (object = ((ShorttvModel$UGCVideo)object).getTitle()) : null;
        object = d9.h();
        Object object9 = object != null ? (object = ((ShorttvModel$UGCVideo)object).getDescription()) : null;
        object = d9.h();
        Object object10 = object != null ? (object = ((ShorttvModel$UGCVideo)object).getCorner()) : null;
        object = d9.h();
        Object object11 = object != null ? (object = ((ShorttvModel$UGCVideo)object).getDuration()) : null;
        object = d9.h();
        Object object12 = object != null ? (object = ((ShorttvModel$UGCVideo)object).getWatchNum()) : null;
        object = d9.h();
        Object object13 = object != null ? (object = ((ShorttvModel$UGCVideo)object).getReleaseDate()) : null;
        object = d9.h();
        Object object14 = object != null ? (object = ((ShorttvModel$UGCVideo)object).getPublishTime()) : null;
        object = d9.h();
        Object object15 = object != null ? (object = ((ShorttvModel$UGCVideo)object).getCategory()) : null;
        object = d9.h();
        Object object16 = object != null ? (object = ((ShorttvModel$UGCVideo)object).getOps()) : null;
        object = d9.h();
        Object object17 = object != null ? (object = ((ShorttvModel$UGCVideo)object).getSubjectId()) : null;
        object = d9.h();
        Object object18 = object != null ? (object = ((ShorttvModel$UGCVideo)object).getCountry()) : null;
        object = d9.h();
        if (object != null) {
            n8 = ((ShorttvModel$UGCVideo)object).getRestrictKid();
        } else {
            n8 = 0;
            object = null;
        }
        object6 = new UGCVideo((String)object7, (String)object8, (String)object9, null, null, null, (String)object10, (Long)object11, (String)object12, (String)object13, (Long)object14, (String)object15, null, null, uGCVideoBelongToCollection, (String)object16, (String)object17, (List)object18, null, null, null, null, null, n8, false, null, null, null, null, 528232504, null);
        a9.L((UGCVideo)object6);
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
        e$a e$a = ox.e.a;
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
        Intrinsics.h(string2, "ugcVideoId");
        Intrinsics.h(string3, "pageName");
        b.a.c().e(fragmentActivity, null, string2, string3, string4);
    }

    public void c() {
        b$b.a(b.a.c(), false, 1, null);
    }

    public g d(String object) {
        int n8;
        if (object != null && (n8 = object.length()) != 0) {
            a0 a02 = a0.a;
            UGCShortTVFloatManager uGCShortTVFloatManager = UGCShortTVFloatManager.b;
            object = uGCShortTVFloatManager.h((String)object);
            object = a02.b((String)object);
        } else {
            object = null;
        }
        return object;
    }

    public boolean e(g g9) {
        return a0.a.c(g9);
    }

    public boolean f(g g9) {
        return c.a.c(g9);
    }

    public void g(boolean bl, FragmentActivity fragmentActivity, d object) {
        Object object2 = "bean";
        Intrinsics.h(object, (String)object2);
        if (bl) {
            int n8;
            if (fragmentActivity != null && (n8 = fragmentActivity.isDestroyed()) == 0 && (n8 = fragmentActivity.isFinishing()) == 0) {
                object = this.j((d)object);
                n8 = Build.VERSION.SDK_INT;
                int n9 = 31;
                if (n8 >= n9) {
                    object2 = ox.e.a.b();
                    object2.h(fragmentActivity, (a)object);
                }
            } else {
                return;
            }
        }
        ox.e.a.b().onPipModeChanged(bl);
    }

    public void h(FragmentActivity fragmentActivity, d object) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(object, "bean");
        a a9 = this.j((d)object);
        Object object2 = com.transsion.baselib.report.launch.b.a.b();
        Object object3 = "k_pip_enable";
        boolean bl = true;
        boolean bl2 = ((MMKV)object2).getBoolean((String)object3, bl);
        if (!bl2) {
            lg.a.a.c("VideoFloat", "shottv \u8bbe\u7f6e\u9875pip\u5f00\u5173\u88ab\u5173\u95ed\u4e86", bl);
            return;
        }
        object2 = ox.e.a;
        object3 = ((e$a)object2).b();
        boolean bl3 = object3.c();
        if (bl3) {
            lg.a.a.c("VideoFloat-pip", "shottv \u5f53\u524d\u53ef\u7528\u753b\u4e2d\u753b\uff0c\u4f7f\u7528\u753b\u4e2d\u753b\u64ad\u653e", bl);
            object = ((e$a)object2).b();
            object2 = FloatActionType.HOME;
            object.k(fragmentActivity, a9, (FloatActionType)((Object)object2), false);
            return;
        }
        object2 = UGCShortTVFloatManager.b;
        object = ((d)object).f();
        ((UGCShortTVFloatManager)object2).q((List)object);
        object3 = b.a.c();
        e e9 = new e(fragmentActivity);
        f$a f$a = new f$a();
        object3.g(fragmentActivity, a9, false, false, e9, f$a);
    }
}

