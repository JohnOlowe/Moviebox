package com.transsion.player.longvideo.helper;

import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.baselib.helper.d;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.player.longvideo.ui.LongVodUiType;
import com.transsion.subtitle.R$string;
import com.transsion.subtitle.VideoSubtitleControl;
import com.transsion.subtitle.h;
import com.transsion.subtitle.helper.LocalVideoUiType;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import ho.j;
import ho.k;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import okhttp3.internal.http2.Settings;

/* compiled from: source */
public final class LongVodSubtitleHelper {

    /* renamed from: a  reason: collision with root package name */
    private final j f56828a;

    /* renamed from: b  reason: collision with root package name */
    private final String f56829b;

    /* renamed from: c  reason: collision with root package name */
    private List f56830c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final x f56831d;

    /* renamed from: e  reason: collision with root package name */
    private final Function1 f56832e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f56833f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public List f56834g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final VideoSubtitleControl f56835h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f56836i;

    /* renamed from: j  reason: collision with root package name */
    private DownloadBean f56837j;

    /* renamed from: k  reason: collision with root package name */
    private go.a f56838k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f56839l;

    /* renamed from: m  reason: collision with root package name */
    private View f56840m;

    /* renamed from: n  reason: collision with root package name */
    private ViewGroup f56841n;

    /* renamed from: o  reason: collision with root package name */
    private final o0 f56842o;

    /* renamed from: p  reason: collision with root package name */
    private final n0 f56843p;

    /* renamed from: q  reason: collision with root package name */
    private final Lazy f56844q;

    /* renamed from: r  reason: collision with root package name */
    private final Lazy f56845r;

    /* compiled from: source */
    public static final class a implements hu.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LongVodSubtitleHelper f56846a;

        a(LongVodSubtitleHelper longVodSubtitleHelper) {
            this.f56846a = longVodSubtitleHelper;
        }
    }

    /* compiled from: source */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f56847a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.transsion.player.longvideo.ui.LongVodUiType[] r0 = com.transsion.player.longvideo.ui.LongVodUiType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.player.longvideo.ui.LongVodUiType r1 = com.transsion.player.longvideo.ui.LongVodUiType.LAND     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.player.longvideo.ui.LongVodUiType r1 = com.transsion.player.longvideo.ui.LongVodUiType.PORTRAIT     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f56847a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.player.longvideo.helper.LongVodSubtitleHelper.b.<clinit>():void");
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f56848a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f56848a = function1;
        }

        public final Function a() {
            return this.f56848a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f56848a.invoke(obj);
        }
    }

    public LongVodSubtitleHelper(j jVar, String str, List list, x xVar, Function1 function1, boolean z10) {
        j jVar2 = jVar;
        List list2 = list;
        x xVar2 = xVar;
        Intrinsics.h(jVar2, "viewBinding");
        Intrinsics.h(list2, "dubs");
        Intrinsics.h(xVar2, "callback");
        this.f56828a = jVar2;
        this.f56829b = str;
        this.f56830c = list2;
        this.f56831d = xVar2;
        this.f56832e = function1;
        this.f56833f = z10;
        this.f56834g = new ArrayList();
        this.f56839l = true;
        this.f56843p = o0.a(y0.b());
        this.f56844q = LazyKt.b(new h0());
        this.f56845r = LazyKt.b(new j0());
        Context context = jVar.getRoot().getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        o0 o0Var = (o0) new v0((androidx.lifecycle.y0) (FragmentActivity) context).a(o0.class);
        this.f56842o = o0Var;
        this.f56839l = com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("subtitle_land_guide", true);
        Context context2 = jVar.getRoot().getContext();
        Intrinsics.f(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        float d11 = d.f52517a.d();
        List list3 = this.f56830c;
        k0 k0Var = new k0();
        l0 l0Var = new l0(this);
        m0 m0Var = new m0(this);
        n0 n0Var = new n0(this);
        z zVar = new z(this);
        a0 a0Var = new a0(this);
        String str2 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
        VideoSubtitleControl videoSubtitleControl = new VideoSubtitleControl((FragmentActivity) context2, str, d11, list3, k0Var, l0Var, m0Var, n0Var, zVar, a0Var, new b0(this));
        videoSubtitleControl.P(LocalVideoUiType.MIDDLE);
        videoSubtitleControl.i0(new a(this));
        videoSubtitleControl.e0(new c0(this));
        this.f56835h = videoSubtitleControl;
        if (this.f56833f) {
            this.f56839l = false;
        }
        b0 b11 = o0Var.b();
        Context context3 = jVar.getRoot().getContext();
        Intrinsics.f(context3, str2);
        b11.j((FragmentActivity) context3, new c(new i0(this)));
    }

    private final void E() {
        if (this.f56834g.isEmpty() && this.f56839l) {
            com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
            if (bVar.b().getBoolean("subtitle_is_search_downloaded", false)) {
                this.f56839l = false;
                bVar.b().putBoolean("subtitle_land_guide", false);
                return;
            }
            this.f56839l = false;
            bVar.b().putBoolean("subtitle_land_guide", false);
            this.f56831d.b(true, false);
        }
    }

    /* access modifiers changed from: private */
    public final void F(DownloadBean downloadBean) {
        this.f56836i = true;
        a.C0299a aVar = lg.a.f27369a;
        String a11 = com.transsion.baselib.report.a.f52567a.a();
        String totalTitleName = downloadBean.getTotalTitleName();
        String subjectId = downloadBean.getSubjectId();
        String subtitleResId = downloadBean.getSubtitleResId();
        aVar.c(a11, "流媒体，开始播放检测字幕，name:" + totalTitleName + " subjectId:" + subjectId + " subtitleResId:" + subtitleResId, true);
        h.f2110a.b().e(downloadBean, new d0(this));
    }

    /* access modifiers changed from: private */
    public static final Unit G(LongVodSubtitleHelper longVodSubtitleHelper, boolean z10) {
        if (!z10 && longVodSubtitleHelper.f56834g.isEmpty()) {
            longVodSubtitleHelper.f56828a.getRoot().post(new e0());
        }
        return Unit.f74408a;
    }

    private final ImageView J() {
        return null;
    }

    private final TextView K() {
        if (this.f56833f) {
            return this.f56828a.f61785h.f61826x;
        }
        return null;
    }

    private final TextView L() {
        return null;
    }

    /* access modifiers changed from: private */
    public final UGCVideoDetailPlayDao N() {
        return (UGCVideoDetailPlayDao) this.f56845r.getValue();
    }

    /* access modifiers changed from: private */
    public final VideoDetailPlayDao O() {
        return (VideoDetailPlayDao) this.f56844q.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit P(LongVodSubtitleHelper longVodSubtitleHelper, String str) {
        longVodSubtitleHelper.f56831d.f(str);
        return Unit.f74408a;
    }

    private final void Q(DownloadBean downloadBean) {
        t1 unused = k.d(this.f56843p, (CoroutineContext) null, (CoroutineStart) null, new LongVodSubtitleHelper$loadFromDB$1(downloadBean, this, (Continuation<? super LongVodSubtitleHelper$loadFromDB$1>) null), 3, (Object) null);
    }

    private final void U(View view) {
        k kVar = this.f56828a.f61785h;
        View view2 = this.f56840m;
        if (view2 != null) {
            jg.c.g(view2);
        }
    }

    private final void V(View view, boolean z10) {
        int i11;
        this.f56831d.b(true, true);
        x xVar = this.f56831d;
        Application a11 = Utils.a();
        if (z10) {
            i11 = R$string.subtitle_turn_on_toast;
        } else {
            i11 = R$string.subtitle_turn_off_toast;
        }
        String string = a11.getString(i11);
        Intrinsics.g(string, "getString(...)");
        xVar.c(string);
    }

    private final void a0(VideoSubtitleControl videoSubtitleControl) {
        LocalVideoUiType localVideoUiType = LocalVideoUiType.MIDDLE;
        TextView K = K();
        j jVar = this.f56828a;
        videoSubtitleControl.b0(localVideoUiType, K, jVar.f61797t, jVar.f61796s, jVar.f61782e, false);
        videoSubtitleControl.k0(new y(this));
        videoSubtitleControl.F(localVideoUiType, new f0(this), new g0(this));
    }

    /* access modifiers changed from: private */
    public static final Unit b0(LongVodSubtitleHelper longVodSubtitleHelper, boolean z10) {
        int i11;
        int i12;
        View I = longVodSubtitleHelper.I();
        int i13 = 8;
        if (I != null) {
            if (z10) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            I.setVisibility(i12);
        }
        ImageView J = longVodSubtitleHelper.J();
        if (J != null) {
            if (!z10) {
                i13 = 0;
            }
            J.setVisibility(i13);
        }
        TextView L = longVodSubtitleHelper.L();
        if (L != null) {
            Application a11 = Utils.a();
            if (z10) {
                i11 = com.transsion.postdetail.R$string.play_loading;
            } else {
                i11 = com.transsion.postdetail.R$string.turn_on_short;
            }
            L.setText(a11.getString(i11));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit c0(LongVodSubtitleHelper longVodSubtitleHelper, View view, boolean z10) {
        Intrinsics.h(view, "switchView");
        longVodSubtitleHelper.V(view, z10);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit d0(LongVodSubtitleHelper longVodSubtitleHelper, View view) {
        Intrinsics.h(view, "settingView");
        longVodSubtitleHelper.U(view);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final UGCVideoDetailPlayDao g0() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).C1();
    }

    /* access modifiers changed from: private */
    public static final VideoDetailPlayDao k0() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).D1();
    }

    /* access modifiers changed from: private */
    public static final Unit q(LongVodSubtitleHelper longVodSubtitleHelper, eu.a aVar) {
        VideoSubtitleControl videoSubtitleControl = longVodSubtitleHelper.f56835h;
        Intrinsics.e(aVar);
        videoSubtitleControl.O(aVar);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit r(boolean z10) {
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit s(LongVodSubtitleHelper longVodSubtitleHelper, boolean z10, boolean z11) {
        if (z10) {
            longVodSubtitleHelper.f56831d.b(true, z11);
        } else {
            longVodSubtitleHelper.f56831d.b(false, true);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit t(LongVodSubtitleHelper longVodSubtitleHelper, String str, String str2, int i11) {
        Intrinsics.h(str, "lanName");
        Intrinsics.h(str2, "lan");
        longVodSubtitleHelper.f56842o.d().n(new Pair(str, str2));
        longVodSubtitleHelper.f56831d.g(str, str2, i11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit u(LongVodSubtitleHelper longVodSubtitleHelper, DubsInfo dubsInfo) {
        Intrinsics.h(dubsInfo, "it");
        Function1 function1 = longVodSubtitleHelper.f56832e;
        if (function1 != null) {
            function1.invoke(dubsInfo);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit v(LongVodSubtitleHelper longVodSubtitleHelper, List list) {
        Intrinsics.h(list, "list");
        longVodSubtitleHelper.f56842o.c().n(list);
        longVodSubtitleHelper.f56831d.e(list);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit w(LongVodSubtitleHelper longVodSubtitleHelper, String str) {
        x xVar = longVodSubtitleHelper.f56831d;
        if (str == null) {
            str = "";
        }
        xVar.c(str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit x(LongVodSubtitleHelper longVodSubtitleHelper, String str, String str2) {
        longVodSubtitleHelper.f56831d.d(str, str2);
        return Unit.f74408a;
    }

    public final View I() {
        return null;
    }

    public final Map M() {
        return this.f56835h.G();
    }

    public final void R() {
        this.f56835h.N();
    }

    public final void S() {
        DownloadBean downloadBean;
        if (!this.f56836i && (downloadBean = this.f56837j) != null) {
            this.f56836i = true;
            a.C0299a aVar = lg.a.f27369a;
            String a11 = com.transsion.baselib.report.a.f52567a.a();
            String totalTitleName = downloadBean.getTotalTitleName();
            String subjectId = downloadBean.getSubjectId();
            String subtitleResId = downloadBean.getSubtitleResId();
            aVar.c(a11, "流媒体，网络连接成功开始检测字幕，name:" + totalTitleName + " subjectId:" + subjectId + " subtitleResId:" + subtitleResId, true);
            h.b.a(h.f2110a.b(), downloadBean, (Function1) null, 2, (Object) null);
        }
    }

    public final void T(go.a aVar, go.c cVar) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Integer num;
        String str6;
        UGCVideoBelongToCollection belongToCollection;
        UGCVideoBelongToCollection belongToCollection2;
        UGCVideoBelongToCollection belongToCollection3;
        go.a aVar2 = aVar;
        Intrinsics.h(aVar2, "bean");
        Intrinsics.h(cVar, "playStream");
        this.f56836i = false;
        this.f56838k = aVar2;
        String str7 = null;
        if (aVar.d() != null) {
            this.f56837j = aVar.d();
        } else {
            DownloadBean downloadBean = new DownloadBean(cVar.h(), cVar.c(), aVar.p(), "", StringsKt.x(cVar.g()), (String) null, (String) null, (String) null, (Long) null, (Long) null, 0, 0, 0, 0, 0, 0, 0, 0, aVar.e(), aVar.l(), 0, 0, 0, 0, 0, 0, 0, aVar.o(), this.f56829b, (String) null, aVar.p(), 0, 0, 0, (String) null, (String) null, 0, (String) null, (String) null, 0, 0, 0, (String) null, 0, (String) null, (String) null, false, false, 0, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Long) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, -1477181472, -1, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (DefaultConstructorMarker) null);
            downloadBean.setStream(cVar.k());
            downloadBean.setStreamVideoDetail(true);
            UGCVideo u11 = aVar.u();
            if (u11 != null) {
                str2 = u11.getUgcVideoId();
            } else {
                str2 = null;
            }
            downloadBean.setUgcVideoId(str2);
            UGCVideo u12 = aVar.u();
            if (u12 == null || (belongToCollection3 = u12.getBelongToCollection()) == null) {
                str3 = null;
            } else {
                str3 = belongToCollection3.getCollectionId();
            }
            downloadBean.setUgcVideoCollectionId(str3);
            UGCVideo u13 = aVar.u();
            if (u13 != null) {
                str4 = u13.getTitle();
            } else {
                str4 = null;
            }
            downloadBean.setUgcVideoName(str4);
            UGCVideo u14 = aVar.u();
            if (u14 == null || (belongToCollection2 = u14.getBelongToCollection()) == null) {
                str5 = null;
            } else {
                str5 = belongToCollection2.getCollectionName();
            }
            downloadBean.setUgcVideoCollectionName(str5);
            UGCVideo u15 = aVar.u();
            if (u15 == null || (belongToCollection = u15.getBelongToCollection()) == null) {
                num = null;
            } else {
                num = belongToCollection.getPosition();
            }
            downloadBean.setUgcVideoPosition(num);
            UGCVideo u16 = aVar.u();
            if (u16 != null) {
                str6 = u16.getCategory();
            } else {
                str6 = null;
            }
            downloadBean.setUgcVideoType(str6);
            downloadBean.setOps(aVar.q());
            downloadBean.setSubtitleIdType(cVar.d());
            this.f56837j = downloadBean;
        }
        a.C0299a aVar3 = lg.a.f27369a;
        String a11 = com.transsion.baselib.report.a.f52567a.a();
        DownloadBean downloadBean2 = this.f56837j;
        if (downloadBean2 != null) {
            str = downloadBean2.getUgcVideoId();
        } else {
            str = null;
        }
        DownloadBean downloadBean3 = this.f56837j;
        if (downloadBean3 != null) {
            str7 = downloadBean3.getUgcVideoCollectionId();
        }
        aVar3.c(a11, "subtitle onSetNewDataSource，ugcVideoId:" + str + " CollectionId:" + str7, true);
        this.f56835h.j0(this.f56837j);
        DownloadBean downloadBean4 = this.f56837j;
        Intrinsics.e(downloadBean4);
        Q(downloadBean4);
    }

    public final void W(LongVodUiType longVodUiType) {
        LocalVideoUiType localVideoUiType;
        Intrinsics.h(longVodUiType, "uiType");
        if (longVodUiType == LongVodUiType.LAND) {
            E();
        }
        int i11 = b.f56847a[longVodUiType.ordinal()];
        if (i11 == 1) {
            localVideoUiType = LocalVideoUiType.LAND;
        } else if (i11 != 2) {
            localVideoUiType = LocalVideoUiType.MIDDLE;
        } else {
            localVideoUiType = LocalVideoUiType.PORTRAIT;
        }
        this.f56835h.P(localVideoUiType);
    }

    public final void X(long j11) {
        this.f56835h.S(j11);
    }

    public final void Y() {
        this.f56835h.U();
    }

    public final void Z() {
        VideoSubtitleControl videoSubtitleControl = this.f56835h;
        if (videoSubtitleControl != null) {
            videoSubtitleControl.Z();
        }
    }

    public final void e0(boolean z10) {
        this.f56835h.d0(z10);
    }

    public final void f0(ViewGroup viewGroup) {
        this.f56841n = viewGroup;
        a0(this.f56835h);
    }

    public final void h0(List list) {
        Intrinsics.h(list, "dubs");
        this.f56830c = list;
        this.f56835h.r0(list);
    }

    public final void i0(long j11) {
        this.f56835h.s0(j11);
    }

    public final void j0(float f11) {
        this.f56835h.t0(f11);
    }

    /* access modifiers changed from: private */
    public static final void H() {
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LongVodSubtitleHelper(j jVar, String str, List list, x xVar, Function1 function1, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(jVar, str, list, xVar, function1, (i11 & 32) != 0 ? true : z10);
    }
}
