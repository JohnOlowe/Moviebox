/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.helper;

import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import androidx.lifecycle.v0;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.baselib.helper.d;
import com.transsion.baselib.report.a;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.player.longvideo.helper.LongVodSubtitleHelper$a;
import com.transsion.player.longvideo.helper.LongVodSubtitleHelper$b;
import com.transsion.player.longvideo.helper.LongVodSubtitleHelper$c;
import com.transsion.player.longvideo.helper.LongVodSubtitleHelper$loadFromDB$1;
import com.transsion.player.longvideo.helper.a0;
import com.transsion.player.longvideo.helper.b0;
import com.transsion.player.longvideo.helper.c0;
import com.transsion.player.longvideo.helper.d0;
import com.transsion.player.longvideo.helper.e0;
import com.transsion.player.longvideo.helper.f0;
import com.transsion.player.longvideo.helper.g0;
import com.transsion.player.longvideo.helper.h0;
import com.transsion.player.longvideo.helper.i0;
import com.transsion.player.longvideo.helper.j0;
import com.transsion.player.longvideo.helper.k0;
import com.transsion.player.longvideo.helper.l0;
import com.transsion.player.longvideo.helper.m0;
import com.transsion.player.longvideo.helper.n0;
import com.transsion.player.longvideo.helper.o0;
import com.transsion.player.longvideo.helper.x;
import com.transsion.player.longvideo.helper.y;
import com.transsion.player.longvideo.helper.z;
import com.transsion.player.longvideo.ui.LongVodUiType;
import com.transsion.postdetail.R$string;
import com.transsion.subtitle.VideoSubtitleControl;
import com.transsion.subtitle.h;
import com.transsion.subtitle.h$b;
import com.transsion.subtitle.helper.LocalVideoUiType;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import ho.j;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;
import lg.a$a;

public final class LongVodSubtitleHelper {
    private final j a;
    private final String b;
    private List c;
    private final x d;
    private final Function1 e;
    private boolean f;
    private List g;
    private final VideoSubtitleControl h;
    private boolean i;
    private DownloadBean j;
    private go.a k;
    private boolean l;
    private View m;
    private ViewGroup n;
    private final o0 o;
    private final kotlinx.coroutines.n0 p;
    private final Lazy q;
    private final Lazy r;

    public LongVodSubtitleHelper(j j8, String string2, List list2, x x8, Function1 function1, boolean bl) {
        LongVodSubtitleHelper longVodSubtitleHelper = this;
        Object object = j8;
        Object object2 = list2;
        Object object3 = x8;
        Intrinsics.h(j8, "viewBinding");
        Intrinsics.h(list2, "dubs");
        Intrinsics.h(x8, "callback");
        this.a = j8;
        Object object4 = string2;
        this.b = string2;
        this.c = list2;
        this.d = x8;
        object2 = function1;
        this.e = function1;
        boolean bl2 = bl;
        this.f = bl;
        object2 = new ArrayList();
        this.g = object2;
        this.l = bl2 = true;
        this.p = object3 = kotlinx.coroutines.o0.a(y0.b());
        object3 = new h0();
        this.q = object3 = LazyKt.b((Function0)object3);
        object3 = new j0();
        this.r = object3 = LazyKt.b((Function0)object3);
        Object object5 = j8.getRoot().getContext();
        Object object6 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
        Intrinsics.f(object5, (String)object6);
        object5 = (FragmentActivity)object5;
        object3 = new v0((androidx.lifecycle.y0)object5);
        this.o = object3 = (o0)((v0)object3).a(o0.class);
        this.l = bl2 = com.transsion.baselib.report.launch.b.a.b().getBoolean("subtitle_land_guide", bl2);
        object2 = j8.getRoot().getContext();
        Intrinsics.f(object2, (String)object6);
        Object object7 = object2;
        object7 = (FragmentActivity)object2;
        float f9 = com.transsion.baselib.helper.d.a.d();
        List list3 = this.c;
        k0 k02 = new k0();
        l0 l02 = new l0(this);
        m0 m02 = new m0(this);
        n0 n02 = new n0(this);
        z z8 = new z(this);
        Object object8 = new a0(this);
        Object object9 = object5 = new b0(this);
        object5 = object2;
        a0 a02 = object8;
        object8 = string2;
        object4 = object6;
        object6 = a02;
        object2 = new VideoSubtitleControl((FragmentActivity)object7, string2, f9, list3, k02, l02, m02, n02, z8, a02, (Function2)object9);
        object5 = LocalVideoUiType.MIDDLE;
        ((VideoSubtitleControl)object2).P((LocalVideoUiType)((Object)object5));
        object5 = new LongVodSubtitleHelper$a(this);
        ((VideoSubtitleControl)object2).i0((hu.a)object5);
        object5 = new c0(this);
        ((VideoSubtitleControl)object2).e0((Function1)object5);
        this.h = object2;
        bl2 = this.f;
        if (bl2) {
            bl2 = false;
            object2 = null;
            this.l = false;
        }
        object2 = ((o0)object3).b();
        object = j8.getRoot().getContext();
        Intrinsics.f(object, (String)object4);
        object = (FragmentActivity)object;
        object3 = new i0(longVodSubtitleHelper);
        object4 = new LongVodSubtitleHelper$c((Function1)object3);
        ((LiveData)object2).j((u)object, (androidx.lifecycle.c0)object4);
    }

    public /* synthetic */ LongVodSubtitleHelper(j j8, String string2, List list2, x x8, Function1 function1, boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 0x20) != 0) {
            bl = true;
        }
        this(j8, string2, list2, x8, function1, bl);
    }

    public static final /* synthetic */ VideoSubtitleControl A(LongVodSubtitleHelper longVodSubtitleHelper) {
        return longVodSubtitleHelper.h;
    }

    public static final /* synthetic */ List B(LongVodSubtitleHelper longVodSubtitleHelper) {
        return longVodSubtitleHelper.g;
    }

    public static final /* synthetic */ UGCVideoDetailPlayDao C(LongVodSubtitleHelper longVodSubtitleHelper) {
        return longVodSubtitleHelper.N();
    }

    public static final /* synthetic */ VideoDetailPlayDao D(LongVodSubtitleHelper longVodSubtitleHelper) {
        return longVodSubtitleHelper.O();
    }

    private final void E() {
        Object object = this.g;
        boolean bl = object.isEmpty();
        if (!bl) {
            return;
        }
        bl = this.l;
        if (!bl) {
            return;
        }
        object = com.transsion.baselib.report.launch.b.a;
        MMKV mMKV = ((b)object).b();
        boolean bl2 = mMKV.getBoolean("subtitle_is_search_downloaded", false);
        String string2 = "subtitle_land_guide";
        if (bl2) {
            this.l = false;
            ((b)object).b().putBoolean(string2, false);
            return;
        }
        this.l = false;
        ((b)object).b().putBoolean(string2, false);
        this.d.b(true, false);
    }

    private final void F(DownloadBean downloadBean) {
        boolean bl;
        this.i = bl = true;
        Object object = lg.a.a;
        String string2 = com.transsion.baselib.report.a.a.a();
        String string3 = downloadBean.getTotalTitleName();
        String string4 = downloadBean.getSubjectId();
        String string5 = downloadBean.getSubtitleResId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\u6d41\u5a92\u4f53\uff0c\u5f00\u59cb\u64ad\u653e\u68c0\u6d4b\u5b57\u5e55\uff0cname:");
        stringBuilder.append(string3);
        stringBuilder.append(" subjectId:");
        stringBuilder.append(string4);
        stringBuilder.append(" subtitleResId:");
        stringBuilder.append(string5);
        string3 = stringBuilder.toString();
        ((a$a)object).c(string2, string3, bl);
        h h9 = com.transsion.subtitle.h.a.b();
        object = new d0(this);
        h9.e(downloadBean, (Function1)object);
    }

    private static final Unit G(LongVodSubtitleHelper object, boolean bl) {
        Object object2;
        if (!bl && (bl = (object2 = ((LongVodSubtitleHelper)object).g).isEmpty())) {
            object = ((LongVodSubtitleHelper)object).a.getRoot();
            object2 = new e0();
            ((View)object).post((Runnable)object2);
        }
        return Unit.a;
    }

    private static final void H() {
    }

    private final ImageView J() {
        return null;
    }

    private final TextView K() {
        AppCompatTextView appCompatTextView;
        boolean bl = this.f;
        if (bl) {
            appCompatTextView = this.a.h.x;
        } else {
            bl = false;
            appCompatTextView = null;
        }
        return appCompatTextView;
    }

    private final TextView L() {
        return null;
    }

    private final UGCVideoDetailPlayDao N() {
        return (UGCVideoDetailPlayDao)this.r.getValue();
    }

    private final VideoDetailPlayDao O() {
        return (VideoDetailPlayDao)this.q.getValue();
    }

    private static final Unit P(LongVodSubtitleHelper longVodSubtitleHelper, String string2) {
        longVodSubtitleHelper.d.f(string2);
        return Unit.a;
    }

    private final void Q(DownloadBean downloadBean) {
        kotlinx.coroutines.n0 n02 = this.p;
        LongVodSubtitleHelper$loadFromDB$1 longVodSubtitleHelper$loadFromDB$1 = new LongVodSubtitleHelper$loadFromDB$1(downloadBean, this, null);
        kotlinx.coroutines.i.d(n02, null, null, longVodSubtitleHelper$loadFromDB$1, 3, null);
    }

    private final void U(View object) {
        object = this.a.h;
        object = this.m;
        if (object != null) {
            jg.c.g((View)object);
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void V(View object, boolean bl) {
        void var2_5;
        object = this.d;
        boolean bl2 = true;
        object.b(bl2, bl2);
        object = this.d;
        Application application = Utils.a();
        if (bl) {
            int n8 = com.transsion.subtitle.R$string.subtitle_turn_on_toast;
        } else {
            int n9 = com.transsion.subtitle.R$string.subtitle_turn_off_toast;
        }
        String string2 = application.getString((int)var2_5);
        Intrinsics.g(string2, "getString(...)");
        object.c(string2);
    }

    public static /* synthetic */ Unit a(LongVodSubtitleHelper longVodSubtitleHelper, String string2) {
        return LongVodSubtitleHelper.w(longVodSubtitleHelper, string2);
    }

    private final void a0(VideoSubtitleControl videoSubtitleControl) {
        LocalVideoUiType localVideoUiType = LocalVideoUiType.MIDDLE;
        TextView textView = this.K();
        Object object = this.a;
        SimpleSubtitleView simpleSubtitleView = ((j)object).t;
        SimpleSubtitleView simpleSubtitleView2 = ((j)object).s;
        FrameLayout frameLayout = ((j)object).e;
        object = videoSubtitleControl;
        Object object2 = localVideoUiType;
        videoSubtitleControl.b0(localVideoUiType, textView, simpleSubtitleView, simpleSubtitleView2, frameLayout, false);
        object = new y(this);
        videoSubtitleControl.k0((Function1)object);
        object = new f0(this);
        object2 = new g0(this);
        videoSubtitleControl.F(localVideoUiType, (Function2)object, (Function1)object2);
    }

    public static /* synthetic */ UGCVideoDetailPlayDao b() {
        return LongVodSubtitleHelper.g0();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit b0(LongVodSubtitleHelper object, boolean bl) {
        Object object2 = ((LongVodSubtitleHelper)object).I();
        int n8 = 8;
        if (object2 != null) {
            int n9 = bl ? 0 : n8;
            ((View)object2).setVisibility(n9);
        }
        if ((object2 = super.J()) != null) {
            if (!bl) {
                n8 = 0;
            }
            ((View)object2).setVisibility(n8);
        }
        if ((object = super.L()) != null) {
            void var1_4;
            object2 = Utils.a();
            if (bl) {
                int n10 = R$string.play_loading;
            } else {
                int n11 = R$string.turn_on_short;
            }
            String string2 = ((Context)object2).getString((int)var1_4);
            ((TextView)object).setText(string2);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit c(LongVodSubtitleHelper longVodSubtitleHelper, String string2, String string3, int n8) {
        return LongVodSubtitleHelper.t(longVodSubtitleHelper, string2, string3, n8);
    }

    private static final Unit c0(LongVodSubtitleHelper longVodSubtitleHelper, View view, boolean bl) {
        Intrinsics.h(view, "switchView");
        longVodSubtitleHelper.V(view, bl);
        return Unit.a;
    }

    public static /* synthetic */ VideoDetailPlayDao d() {
        return LongVodSubtitleHelper.k0();
    }

    private static final Unit d0(LongVodSubtitleHelper longVodSubtitleHelper, View view) {
        Intrinsics.h(view, "settingView");
        longVodSubtitleHelper.U(view);
        return Unit.a;
    }

    public static /* synthetic */ Unit e(LongVodSubtitleHelper longVodSubtitleHelper, View view) {
        return LongVodSubtitleHelper.d0(longVodSubtitleHelper, view);
    }

    public static /* synthetic */ Unit f(LongVodSubtitleHelper longVodSubtitleHelper, DubsInfo dubsInfo) {
        return LongVodSubtitleHelper.u(longVodSubtitleHelper, dubsInfo);
    }

    public static /* synthetic */ Unit g(LongVodSubtitleHelper longVodSubtitleHelper, String string2, String string3) {
        return LongVodSubtitleHelper.x(longVodSubtitleHelper, string2, string3);
    }

    private static final UGCVideoDetailPlayDao g0() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).C1();
    }

    public static /* synthetic */ void h() {
        LongVodSubtitleHelper.H();
    }

    public static /* synthetic */ Unit i(LongVodSubtitleHelper longVodSubtitleHelper, List list2) {
        return LongVodSubtitleHelper.v(longVodSubtitleHelper, list2);
    }

    public static /* synthetic */ Unit j(LongVodSubtitleHelper longVodSubtitleHelper, View view, boolean bl) {
        return LongVodSubtitleHelper.c0(longVodSubtitleHelper, view, bl);
    }

    public static /* synthetic */ Unit k(LongVodSubtitleHelper longVodSubtitleHelper, boolean bl, boolean bl2) {
        return LongVodSubtitleHelper.s(longVodSubtitleHelper, bl, bl2);
    }

    private static final VideoDetailPlayDao k0() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).D1();
    }

    public static /* synthetic */ Unit l(LongVodSubtitleHelper longVodSubtitleHelper, String string2) {
        return LongVodSubtitleHelper.P(longVodSubtitleHelper, string2);
    }

    public static /* synthetic */ Unit m(LongVodSubtitleHelper longVodSubtitleHelper, boolean bl) {
        return LongVodSubtitleHelper.b0(longVodSubtitleHelper, bl);
    }

    public static /* synthetic */ Unit n(boolean bl) {
        return LongVodSubtitleHelper.r(bl);
    }

    public static /* synthetic */ Unit o(LongVodSubtitleHelper longVodSubtitleHelper, eu.a a9) {
        return LongVodSubtitleHelper.q(longVodSubtitleHelper, a9);
    }

    public static /* synthetic */ Unit p(LongVodSubtitleHelper longVodSubtitleHelper, boolean bl) {
        return LongVodSubtitleHelper.G(longVodSubtitleHelper, bl);
    }

    private static final Unit q(LongVodSubtitleHelper object, eu.a a9) {
        object = ((LongVodSubtitleHelper)object).h;
        Intrinsics.e(a9);
        ((VideoSubtitleControl)object).O(a9);
        return Unit.a;
    }

    private static final Unit r(boolean bl) {
        return Unit.a;
    }

    private static final Unit s(LongVodSubtitleHelper object, boolean bl, boolean bl2) {
        boolean bl3 = true;
        if (bl) {
            object = ((LongVodSubtitleHelper)object).d;
            object.b(bl3, bl2);
        } else {
            object = ((LongVodSubtitleHelper)object).d;
            bl = false;
            object.b(false, bl3);
        }
        return Unit.a;
    }

    private static final Unit t(LongVodSubtitleHelper longVodSubtitleHelper, String string2, String string3, int n8) {
        Intrinsics.h(string2, "lanName");
        Intrinsics.h(string3, "lan");
        androidx.lifecycle.b0 b02 = longVodSubtitleHelper.o.d();
        Pair pair = new Pair(string2, string3);
        b02.n(pair);
        longVodSubtitleHelper.d.g(string2, string3, n8);
        return Unit.a;
    }

    private static final Unit u(LongVodSubtitleHelper object, DubsInfo dubsInfo) {
        String string2 = "it";
        Intrinsics.h(dubsInfo, string2);
        object = ((LongVodSubtitleHelper)object).e;
        if (object != null) {
            object.invoke(dubsInfo);
        }
        return Unit.a;
    }

    private static final Unit v(LongVodSubtitleHelper longVodSubtitleHelper, List list2) {
        Intrinsics.h(list2, "list");
        longVodSubtitleHelper.o.c().n(list2);
        longVodSubtitleHelper.d.e(list2);
        return Unit.a;
    }

    private static final Unit w(LongVodSubtitleHelper object, String string2) {
        object = ((LongVodSubtitleHelper)object).d;
        if (string2 == null) {
            string2 = "";
        }
        object.c(string2);
        return Unit.a;
    }

    private static final Unit x(LongVodSubtitleHelper longVodSubtitleHelper, String string2, String string3) {
        longVodSubtitleHelper.d.d(string2, string3);
        return Unit.a;
    }

    public static final /* synthetic */ void y(LongVodSubtitleHelper longVodSubtitleHelper, DownloadBean downloadBean) {
        longVodSubtitleHelper.F(downloadBean);
    }

    public static final /* synthetic */ x z(LongVodSubtitleHelper longVodSubtitleHelper) {
        return longVodSubtitleHelper.d;
    }

    public final View I() {
        return null;
    }

    public final Map M() {
        return this.h.G();
    }

    public final void R() {
        this.h.N();
    }

    public final void S() {
        DownloadBean downloadBean;
        boolean bl = this.i;
        if (!bl && (downloadBean = this.j) != null) {
            boolean bl2;
            this.i = bl2 = true;
            a$a a$a = lg.a.a;
            String string2 = com.transsion.baselib.report.a.a.a();
            String string3 = downloadBean.getTotalTitleName();
            String string4 = downloadBean.getSubjectId();
            String string5 = downloadBean.getSubtitleResId();
            StringBuilder stringBuilder = new StringBuilder();
            String string6 = "\u6d41\u5a92\u4f53\uff0c\u7f51\u7edc\u8fde\u63a5\u6210\u529f\u5f00\u59cb\u68c0\u6d4b\u5b57\u5e55\uff0cname:";
            stringBuilder.append(string6);
            stringBuilder.append(string3);
            stringBuilder.append(" subjectId:");
            stringBuilder.append(string4);
            stringBuilder.append(" subtitleResId:");
            stringBuilder.append(string5);
            string3 = stringBuilder.toString();
            a$a.c(string2, string3, bl2);
            h h9 = com.transsion.subtitle.h.a.b();
            int n8 = 2;
            string2 = null;
            h$b.a(h9, downloadBean, null, n8, null);
        }
    }

    public final void T(go.a a9, go.c c9) {
        Object object;
        LongVodSubtitleHelper longVodSubtitleHelper = this;
        Object object2 = a9;
        Intrinsics.h(a9, "bean");
        Object object3 = c9;
        Intrinsics.h(c9, "playStream");
        this.i = false;
        this.k = a9;
        Object object4 = a9.d();
        boolean bl = true;
        String string2 = null;
        if (object4 != null) {
            this.j = object2 = a9.d();
        } else {
            String string3 = c9.h();
            String string4 = c9.c();
            String string5 = a9.p();
            Long l8 = StringsKt.x(c9.g());
            String string6 = a9.o();
            int n8 = a9.e();
            int n9 = a9.l();
            String string7 = a9.p();
            String string8 = this.b;
            object = object4;
            char c10 = (char)-1;
            long l9 = 0L;
            long l10 = 0L;
            long l11 = 0L;
            long l12 = 0L;
            long l13 = 0L;
            long l14 = 0L;
            long l15 = 0L;
            int n10 = -1477181472;
            int n11 = -1;
            String string9 = "";
            object4 = new DownloadBean(string3, string4, string5, string9, l8, null, null, null, null, null, l9, 0, 0, 0, l10, l11, 0, 0, n8, n9, 0, 0, 0, 0, 0, 0, 0, string6, string8, null, string7, l12, 0, 0, null, null, l13, null, null, l14, 0, l15, null, 0, null, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, n10, n11, c10, null);
            boolean bl2 = c9.k();
            ((DownloadBean)object4).setStream(bl2);
            ((DownloadBean)object4).setStreamVideoDetail(bl);
            object = a9.u();
            if (object != null) {
                object = ((UGCVideo)object).getUgcVideoId();
            } else {
                bl2 = false;
                object = null;
            }
            ((DownloadBean)object4).setUgcVideoId((String)object);
            object = a9.u();
            if (object != null && (object = ((UGCVideo)object).getBelongToCollection()) != null) {
                object = ((UGCVideoBelongToCollection)object).getCollectionId();
            } else {
                bl2 = false;
                object = null;
            }
            ((DownloadBean)object4).setUgcVideoCollectionId((String)object);
            object = a9.u();
            if (object != null) {
                object = ((UGCVideo)object).getTitle();
            } else {
                bl2 = false;
                object = null;
            }
            ((DownloadBean)object4).setUgcVideoName((String)object);
            object = a9.u();
            if (object != null && (object = ((UGCVideo)object).getBelongToCollection()) != null) {
                object = ((UGCVideoBelongToCollection)object).getCollectionName();
            } else {
                bl2 = false;
                object = null;
            }
            ((DownloadBean)object4).setUgcVideoCollectionName((String)object);
            object = a9.u();
            if (object != null && (object = ((UGCVideo)object).getBelongToCollection()) != null) {
                object = ((UGCVideoBelongToCollection)object).getPosition();
            } else {
                bl2 = false;
                object = null;
            }
            ((DownloadBean)object4).setUgcVideoPosition((Integer)object);
            object = a9.u();
            if (object != null) {
                object = ((UGCVideo)object).getCategory();
            } else {
                bl2 = false;
                object = null;
            }
            ((DownloadBean)object4).setUgcVideoType((String)object);
            object2 = a9.q();
            ((DownloadBean)object4).setOps((String)object2);
            object2 = c9.d();
            ((DownloadBean)object4).setSubtitleIdType((String)object2);
            longVodSubtitleHelper.j = object4;
        }
        object2 = lg.a.a;
        object4 = com.transsion.baselib.report.a.a.a();
        object3 = longVodSubtitleHelper.j;
        object3 = object3 != null ? ((DownloadBean)object3).getUgcVideoId() : null;
        object = longVodSubtitleHelper.j;
        if (object != null) {
            string2 = ((DownloadBean)object).getUgcVideoCollectionId();
        }
        object = new StringBuilder();
        ((StringBuilder)object).append("subtitle onSetNewDataSource\uff0cugcVideoId:");
        ((StringBuilder)object).append((String)object3);
        ((StringBuilder)object).append(" CollectionId:");
        ((StringBuilder)object).append(string2);
        object3 = ((StringBuilder)object).toString();
        ((a$a)object2).c((String)object4, (String)object3, bl);
        object2 = longVodSubtitleHelper.h;
        object4 = longVodSubtitleHelper.j;
        ((VideoSubtitleControl)object2).j0((DownloadBean)object4);
        object2 = longVodSubtitleHelper.j;
        Intrinsics.e(object2);
        longVodSubtitleHelper.Q((DownloadBean)object2);
    }

    public final void W(LongVodUiType enum_) {
        Intrinsics.h(enum_, "uiType");
        Object object = LongVodUiType.LAND;
        if (enum_ == object) {
            this.E();
        }
        object = LongVodSubtitleHelper$b.a;
        Object object2 = enum_.ordinal();
        Object object3 = 1;
        enum_ = (object2 = (Object)((Object)object[object2])) != object3 ? (object2 != (object3 = 2) ? LocalVideoUiType.MIDDLE : LocalVideoUiType.PORTRAIT) : LocalVideoUiType.LAND;
        this.h.P((LocalVideoUiType)enum_);
    }

    public final void X(long l8) {
        this.h.S(l8);
    }

    public final void Y() {
        this.h.U();
    }

    public final void Z() {
        VideoSubtitleControl videoSubtitleControl = this.h;
        if (videoSubtitleControl != null) {
            videoSubtitleControl.Z();
        }
    }

    public final void e0(boolean bl) {
        this.h.d0(bl);
    }

    public final void f0(ViewGroup object) {
        this.n = object;
        object = this.h;
        this.a0((VideoSubtitleControl)object);
    }

    public final void h0(List list2) {
        Intrinsics.h(list2, "dubs");
        this.c = list2;
        this.h.r0(list2);
    }

    public final void i0(long l8) {
        this.h.s0(l8);
    }

    public final void j0(float f9) {
        this.h.t0(f9);
    }
}

