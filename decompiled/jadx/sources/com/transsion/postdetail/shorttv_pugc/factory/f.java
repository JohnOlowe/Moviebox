package com.transsion.postdetail.shorttv_pugc.factory;

import android.os.Build;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.player.orplayer.g;
import com.transsion.postdetail.util.UGCShortTVFloatManager;
import com.transsion.shorttv_pugc.ShorttvModel;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCategory;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCreator;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDescImage;
import com.transsion.ugcvideodetail.api.bean.UGCVideoInteractiveInfo;
import com.transsion.videofloat.bean.FloatActionType;
import com.transsion.videofloat.bean.FloatPlayType;
import com.transsion.videofloat.manager.a0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ot.d;
import ox.b;
import ox.c;
import ox.e;
import st.e;
import sx.a;

/* compiled from: source */
public final class f implements e {

    /* compiled from: source */
    public static final class a implements sx.a {
        a() {
        }

        public boolean a(px.a aVar) {
            return UGCShortTVFloatManager.f59041b.m(aVar);
        }

        public void b(px.a aVar) {
            a.C0846a.a(this, aVar);
            UGCShortTVFloatManager.f59041b.k(aVar);
        }

        public void c(px.a aVar) {
            UGCShortTVFloatManager uGCShortTVFloatManager = UGCShortTVFloatManager.f59041b;
            uGCShortTVFloatManager.j();
            uGCShortTVFloatManager.n(aVar);
        }
    }

    private final px.a j(d dVar) {
        String str;
        String str2;
        Integer num;
        Integer num2;
        String str3;
        String str4;
        String str5;
        String str6;
        Long l11;
        String str7;
        String str8;
        Long l12;
        String str9;
        String str10;
        String str11;
        List<String> list;
        int i11;
        ShorttvModel.UGCVideoCollection belongToCollection;
        ShorttvModel.UGCVideoCollection belongToCollection2;
        ShorttvModel.UGCVideoCollection belongToCollection3;
        ShorttvModel.UGCVideoCollection belongToCollection4;
        px.a aVar = new px.a(dVar.g(), dVar.c(), (ViewGroup) null, FloatPlayType.SHORT_TV, "", -1, dVar.a(), "", dVar.e());
        aVar.J(Integer.valueOf(SubjectType.SHORT_TV.getValue()));
        aVar.A(dVar.b());
        aVar.B(dVar.d());
        ShorttvModel.UGCVideo h11 = dVar.h();
        if (h11 == null || (belongToCollection4 = h11.getBelongToCollection()) == null) {
            str = null;
        } else {
            str = belongToCollection4.getCollectionId();
        }
        ShorttvModel.UGCVideo h12 = dVar.h();
        if (h12 == null || (belongToCollection3 = h12.getBelongToCollection()) == null) {
            str2 = null;
        } else {
            str2 = belongToCollection3.getCollectionName();
        }
        ShorttvModel.UGCVideo h13 = dVar.h();
        if (h13 == null || (belongToCollection2 = h13.getBelongToCollection()) == null) {
            num = null;
        } else {
            num = belongToCollection2.getVideoNum();
        }
        ShorttvModel.UGCVideo h14 = dVar.h();
        if (h14 == null || (belongToCollection = h14.getBelongToCollection()) == null) {
            num2 = null;
        } else {
            num2 = belongToCollection.getPosition();
        }
        UGCVideoBelongToCollection uGCVideoBelongToCollection = new UGCVideoBelongToCollection(str, str2, num, num2, (UGCVideoDescImage) null, 16, (DefaultConstructorMarker) null);
        ShorttvModel.UGCVideo h15 = dVar.h();
        if (h15 != null) {
            str3 = h15.getUgcVideoId();
        } else {
            str3 = null;
        }
        ShorttvModel.UGCVideo h16 = dVar.h();
        if (h16 != null) {
            str4 = h16.getTitle();
        } else {
            str4 = null;
        }
        ShorttvModel.UGCVideo h17 = dVar.h();
        if (h17 != null) {
            str5 = h17.getDescription();
        } else {
            str5 = null;
        }
        ShorttvModel.UGCVideo h18 = dVar.h();
        if (h18 != null) {
            str6 = h18.getCorner();
        } else {
            str6 = null;
        }
        ShorttvModel.UGCVideo h19 = dVar.h();
        if (h19 != null) {
            l11 = h19.getDuration();
        } else {
            l11 = null;
        }
        ShorttvModel.UGCVideo h20 = dVar.h();
        if (h20 != null) {
            str7 = h20.getWatchNum();
        } else {
            str7 = null;
        }
        ShorttvModel.UGCVideo h21 = dVar.h();
        if (h21 != null) {
            str8 = h21.getReleaseDate();
        } else {
            str8 = null;
        }
        ShorttvModel.UGCVideo h22 = dVar.h();
        if (h22 != null) {
            l12 = h22.getPublishTime();
        } else {
            l12 = null;
        }
        ShorttvModel.UGCVideo h23 = dVar.h();
        if (h23 != null) {
            str9 = h23.getCategory();
        } else {
            str9 = null;
        }
        ShorttvModel.UGCVideo h24 = dVar.h();
        if (h24 != null) {
            str10 = h24.getOps();
        } else {
            str10 = null;
        }
        ShorttvModel.UGCVideo h25 = dVar.h();
        if (h25 != null) {
            str11 = h25.getSubjectId();
        } else {
            str11 = null;
        }
        ShorttvModel.UGCVideo h26 = dVar.h();
        if (h26 != null) {
            list = h26.getCountry();
        } else {
            list = null;
        }
        ShorttvModel.UGCVideo h27 = dVar.h();
        if (h27 != null) {
            i11 = h27.getRestrictKid();
        } else {
            i11 = 0;
        }
        aVar.L(new UGCVideo(str3, str4, str5, (List) null, (Cover) null, (Cover) null, str6, l11, str7, str8, l12, str9, (UGCVideoCreator) null, (UGCVideoInteractiveInfo) null, uGCVideoBelongToCollection, str10, str11, list, (UGCVideoDescImage) null, (String) null, (String) null, (List) null, (Integer) null, i11, false, (UGCVideoCategory) null, (UGCVideoCategory) null, (UGCVideoCategory) null, (UGCVideoCategory) null, 528232504, (DefaultConstructorMarker) null));
        return aVar;
    }

    /* access modifiers changed from: private */
    public static final Unit k(FragmentActivity fragmentActivity, boolean z10) {
        if (z10) {
            fragmentActivity.finish();
        }
        return Unit.f74408a;
    }

    public void a(FragmentActivity fragmentActivity, boolean z10, boolean z11, ViewGroup viewGroup) {
        Intrinsics.h(fragmentActivity, "activity");
        e.a aVar = ox.e.f76209a;
        if (aVar.b().c() && b.f1681a.b().getBoolean("k_pip_enable", true)) {
            aVar.b().a(fragmentActivity, true, z11, viewGroup);
        }
    }

    public void b(FragmentActivity fragmentActivity, String str, String str2, String str3) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(str, "ugcVideoId");
        Intrinsics.h(str2, "pageName");
        ox.b.f76203a.c().e(fragmentActivity, (String) null, str, str2, str3);
    }

    public void c() {
        b.C0836b.a(ox.b.f76203a.c(), false, 1, (Object) null);
    }

    public g d(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return a0.f70040a.b(UGCShortTVFloatManager.f59041b.h(str));
    }

    public boolean e(g gVar) {
        return a0.f70040a.c(gVar);
    }

    public boolean f(g gVar) {
        return c.f76208a.c(gVar);
    }

    public void g(boolean z10, FragmentActivity fragmentActivity, d dVar) {
        Intrinsics.h(dVar, "bean");
        if (z10) {
            if (fragmentActivity != null && !fragmentActivity.isDestroyed() && !fragmentActivity.isFinishing()) {
                px.a j11 = j(dVar);
                if (Build.VERSION.SDK_INT >= 31) {
                    ox.e.f76209a.b().h(fragmentActivity, j11);
                }
            } else {
                return;
            }
        }
        ox.e.f76209a.b().onPipModeChanged(z10);
    }

    public void h(FragmentActivity fragmentActivity, d dVar) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(dVar, "bean");
        px.a j11 = j(dVar);
        if (!com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("k_pip_enable", true)) {
            lg.a.f27369a.c("VideoFloat", "shottv 设置页pip开关被关闭了", true);
            return;
        }
        e.a aVar = ox.e.f76209a;
        if (aVar.b().c()) {
            lg.a.f27369a.c("VideoFloat-pip", "shottv 当前可用画中画，使用画中画播放", true);
            aVar.b().k(fragmentActivity, j11, FloatActionType.HOME, false);
            return;
        }
        UGCShortTVFloatManager.f59041b.q(dVar.f());
        ox.b.f76203a.c().g(fragmentActivity, j11, false, false, new e(fragmentActivity), new a());
    }
}
