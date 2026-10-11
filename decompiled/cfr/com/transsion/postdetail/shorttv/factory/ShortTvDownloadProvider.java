/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.factory;

import android.app.Application;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadBean$a;
import com.transsion.baseui.R$string;
import com.transsion.postdetail.shorttv.factory.ShortTvDownloadProvider$a;
import com.transsion.postdetail.shorttv.factory.ShortTvDownloadProvider$b;
import com.transsion.postdetail.shorttv.factory.ShortTvDownloadProvider$fetchDownloadList$1;
import com.transsion.postdetail.shorttv.factory.ShortTvDownloadProvider$getDownloadSubject$1;
import com.transsion.postdetail.shorttv.factory.c;
import com.transsion.postdetail.shorttv.factory.d;
import com.transsion.shorttv.bean.Cover;
import com.transsion.shorttv.bean.DownloadItem;
import com.transsion.shorttv.bean.DownloadListBean;
import com.transsion.shorttv.bean.Media;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.bean.SubjectType;
import com.transsion.shorttv.bean.Video;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.DownloadEsHelper$a;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import com.transsnet.downloader.view.DownloadingTipsDialogFragment;
import com.transsnet.downloader.view.DownloadingTipsDialogFragment$a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import lj.m0;
import lj.s0;
import qs.d$a;
import qs.m;
import qs.n;
import uh.b;
import uh.b$a;

public final class ShortTvDownloadProvider
implements qs.d {
    private final Lazy a;
    private m b;
    private n c;
    private final m0 d;
    private final s0 e;
    private DownloadBean f;

    public ShortTvDownloadProvider() {
        Object object = new c();
        this.a = object = LazyKt.b((Function0)object);
        this.d = object = new ShortTvDownloadProvider$a(this);
        this.e = object = new ShortTvDownloadProvider$b(this);
    }

    public static /* synthetic */ g m() {
        return ShortTvDownloadProvider.r();
    }

    public static /* synthetic */ void n(DownloadItem downloadItem, int n8, FragmentActivity fragmentActivity) {
        ShortTvDownloadProvider.q(downloadItem, n8, fragmentActivity);
    }

    public static final /* synthetic */ m o(ShortTvDownloadProvider shortTvDownloadProvider) {
        return shortTvDownloadProvider.b;
    }

    public static final /* synthetic */ n p(ShortTvDownloadProvider shortTvDownloadProvider) {
        return shortTvDownloadProvider.c;
    }

    private static final void q(DownloadItem object, int n8, FragmentActivity fragmentActivity) {
        Object object2 = ((DownloadItem)object).getResourceId();
        if (object2 == null) {
            object2 = ((DownloadItem)object).getUrl();
        }
        if (object2 != null && (object = DownloadEsHelper.m.a().q((String)object2)) != null) {
            object2 = DownloadingTipsDialogFragment.k;
            DownloadingTipsDialogFragment downloadingTipsDialogFragment = ((DownloadingTipsDialogFragment$a)object2).a(n8);
            downloadingTipsDialogFragment.O0((DownloadBean)object);
            object = "DownloadingTipsDialogFragment";
            downloadingTipsDialogFragment.k0(fragmentActivity, (String)object);
        }
    }

    private static final g r() {
        p$a p$a = p.a;
        Application application = Utils.a();
        return p$a.a(application);
    }

    private final g s() {
        return (g)this.a.getValue();
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private final ShortTVItem t(DownloadBean downloadBean) {
        Media media;
        Video video;
        void var5_7;
        int n8 = downloadBean.getVideoHeight();
        Integer n9 = n8;
        Long l8 = downloadBean.getSize();
        if (l8 != null) {
            long l9 = l8;
            n8 = (int)l9;
            Integer n10 = n8;
        } else {
            n8 = 0;
            Object var5_8 = null;
        }
        void var8_13 = var5_7;
        Object object = downloadBean.getPath();
        Integer n11 = downloadBean.getVideoWidth();
        Video video2 = video;
        video = new Video(null, null, null, null, n9, (Integer)var8_13, (String)object, n11, null);
        Media media2 = media;
        object = video;
        media = new Media(null, null, null, null, null, null, video, null);
        String string2 = downloadBean.getResourceId();
        String string3 = downloadBean.getSubjectId();
        int n12 = downloadBean.getSe();
        int n13 = downloadBean.getEp();
        long l10 = downloadBean.getReadProgress();
        int n14 = downloadBean.getStatus();
        return new ShortTVItem(string2, string3, n12, n13, null, media, null, null, l10, n14, 0, 1232, null);
    }

    private final Subject u(DownloadBean downloadBean) {
        String string2 = downloadBean.getCover();
        String string3 = downloadBean.getThumbnail();
        Cover cover = new Cover(null, null, null, string2, null, string3, null, null, null, 471, null);
        String string4 = downloadBean.getSubjectId();
        String string5 = downloadBean.getSubjectName();
        int n8 = downloadBean.getSubjectType();
        String string6 = downloadBean.getOps();
        int n9 = downloadBean.getTotalEpisode();
        Integer n10 = n8;
        Subject subject = new Subject(string4, n10, string5, null, cover, null, null, null, null, null, null, null, null, null, null, null, null, null, null, string6, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, n9, false, false, 0L, null, null, 0L, null, 0, false, null, 0, null, null, null, null, null, false, null, null, 0, 0, null, 0, null, 0, null, -524312, 0x3FFFFFF7, null);
        return subject;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final DownloadBean v(DownloadListBean downloadListBean, Subject subject, String string2, String string3, String string4, DownloadItem downloadItem) {
        int n8;
        Object object;
        Object object2 = downloadItem.getUrl();
        String string5 = "";
        Object object3 = object2 == null ? string5 : object2;
        object2 = downloadItem.getResourceId();
        Object object4 = object2 == null ? string5 : object2;
        object2 = downloadItem.getName();
        Object object5 = object2 == null ? string5 : object2;
        Object object6 = downloadListBean != null && (object2 = downloadListBean.getCover()) != null && (object2 = ((Cover)object2).getUrl()) != null ? object2 : string5;
        Long l8 = downloadItem.getSize();
        char c9 = (char)-1;
        long l9 = 0L;
        long l10 = 0L;
        long l11 = 0L;
        long l12 = 0L;
        long l13 = 0L;
        long l14 = 0L;
        long l15 = 0L;
        int n9 = -32;
        int n10 = -1;
        object2 = object;
        DownloadBean downloadBean = object;
        object = object6;
        ((DownloadBean)object2)((String)object3, (String)object4, (String)object5, (String)object6, l8, null, null, null, null, null, l9, 0, 0, 0, l10, l11, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, l12, 0, 0, null, null, l13, null, null, l14, 0, l15, null, 0, null, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, n9, n10, c9, null);
        int n11 = 0;
        object2 = null;
        if (subject == null || (object3 = subject.getGenre()) == null) {
            if (downloadListBean != null) {
                object3 = downloadListBean.getGenre();
            } else {
                n8 = 0;
                object3 = null;
            }
        }
        object4 = downloadBean;
        downloadBean.setGenre((String)object3);
        long l16 = System.currentTimeMillis();
        downloadBean.setCreateAt(l16);
        if (subject == null || (object3 = subject.getCover()) == null || (object3 = ((Cover)object3).getThumbnail()) == null) {
            if (downloadListBean != null && (object3 = downloadListBean.getCover()) != null) {
                object3 = ((Cover)object3).getThumbnail();
            } else {
                n8 = 0;
                object3 = null;
            }
            if (object3 == null) {
                object3 = string5;
            }
        }
        ((DownloadBean)object4).setThumbnail((String)object3);
        if (subject == null || (object3 = subject.getGenre()) == null) {
            if (downloadListBean != null) {
                object3 = downloadListBean.getReleaseDate();
            } else {
                n8 = 0;
                object3 = null;
            }
        }
        ((DownloadBean)object4).setReleaseDate((String)object3);
        if (subject == null || (object3 = subject.getCountryName()) == null) {
            if (downloadListBean != null) {
                object3 = downloadListBean.getCountryName();
            } else {
                n8 = 0;
                object3 = null;
            }
        }
        ((DownloadBean)object4).setCountryName((String)object3);
        if (subject != null) {
            object3 = subject.getRestrictLevel();
        } else {
            n8 = 0;
            object3 = null;
        }
        ((DownloadBean)object4).setRestrictLevel((String)object3);
        if (subject != null) {
            object3 = subject.getImdbRate();
        } else {
            n8 = 0;
            object3 = null;
        }
        ((DownloadBean)object4).setImdbRate((String)object3);
        if (subject != null) {
            object3 = subject.getSeNum();
        } else {
            n8 = 0;
            object3 = null;
        }
        ((DownloadBean)object4).setSeNum((Integer)object3);
        if (subject != null) {
            object3 = subject.getSubtitles();
        } else {
            n8 = 0;
            object3 = null;
        }
        ((DownloadBean)object4).setSubtitles((String)object3);
        object3 = downloadItem.getDuration();
        ((DownloadBean)object4).setDuration((Long)object3);
        if (downloadListBean != null && (object3 = downloadListBean.getCover()) != null) {
            object3 = ((Cover)object3).getAverageHueLight();
        } else {
            n8 = 0;
            object3 = null;
        }
        ((DownloadBean)object4).setAverageHueLight((String)object3);
        object3 = downloadItem.getUploadBy();
        if (object3 == null) {
            object3 = string5;
        }
        ((DownloadBean)object4).setUploadBy((String)object3);
        object3 = downloadItem.getPostId();
        ((DownloadBean)object4).setPostId((String)object3);
        object3 = downloadItem.getEpse();
        int n12 = 0;
        object5 = null;
        if (object3 != null) {
            n8 = (Integer)object3;
        } else {
            n8 = 0;
            object3 = null;
        }
        ((DownloadBean)object4).setEpse(n8);
        n8 = downloadItem.getEp();
        ((DownloadBean)object4).setEp(n8);
        n8 = downloadItem.getSe();
        ((DownloadBean)object4).setSe(n8);
        object3 = downloadItem.getResolution();
        if (object3 != null) {
            n12 = (Integer)object3;
        }
        ((DownloadBean)object4).setResolution(n12);
        if (downloadListBean != null) {
            object3 = downloadListBean.getSubjectId();
        } else {
            n8 = 0;
            object3 = null;
        }
        ((DownloadBean)object4).setSubjectId((String)object3);
        if (downloadListBean == null || (object3 = downloadListBean.getTitle()) == null) {
            if (subject != null) {
                object3 = subject.getTitle();
            } else {
                n8 = 0;
                object3 = null;
            }
        }
        ((DownloadBean)object4).setSubjectName((String)object3);
        object3 = string3;
        ((DownloadBean)object4).setPageFrom(string3);
        object3 = string4;
        ((DownloadBean)object4).setLastPageFrom(string4);
        object3 = string2;
        ((DownloadBean)object4).setOps(string2);
        object3 = downloadItem.getSourceUrl();
        if (object3 == null) {
            object3 = string5;
        }
        ((DownloadBean)object4).setSourceUrl((String)object3);
        object3 = downloadItem.getTaskId();
        ((DownloadBean)object4).setTaskId((String)object3);
        object3 = downloadItem.getRequireMemberType();
        ((DownloadBean)object4).setRequireMemberType((Integer)object3);
        object3 = DownloadBean.Companion;
        if (downloadListBean != null) {
            n12 = downloadListBean.getSubjectType();
            object5 = n12;
        } else {
            n12 = 0;
            object5 = null;
        }
        n8 = ((DownloadBean$a)object3).c((Integer)object5);
        ((DownloadBean)object4).setType(n8);
        if (downloadListBean != null) {
            n8 = downloadListBean.getSubjectType();
        } else {
            object3 = SubjectType.SHORT_TV;
            n8 = ((SubjectType)((Object)object3)).getValue();
        }
        ((DownloadBean)object4).setSubjectType(n8);
        if (downloadListBean != null) {
            object3 = downloadListBean.getDurationSeconds();
        } else {
            n8 = 0;
            object3 = null;
        }
        ((DownloadBean)object4).setSubjectDurationSeconds((Integer)object3);
        n8 = 1;
        n12 = downloadListBean != null && (object5 = downloadListBean.getTotalEpisode()) != null ? (Integer)object5 : n8;
        ((DownloadBean)object4).setTotalEpisode(n12);
        if (downloadListBean != null && (object5 = downloadListBean.getItems()) != null) {
            n11 = object5.size();
            object2 = n11;
        }
        Intrinsics.e(object2);
        n11 = (Integer)object2;
        n12 = ((DownloadBean)object4).getTotalEpisode();
        if (n11 > n12) {
            ((DownloadBean)object4).setMultiresolution(n8);
        }
        return object4;
    }

    public Object a(String string2, int n8, String string3, Continuation continuation) {
        return this.s().a(string2, n8, string3, continuation);
    }

    /*
     * Unable to fully structure code
     */
    public Object b(String var1_1, Continuation var2_2) {
        var3_3 = var2_2 instanceof ShortTvDownloadProvider$fetchDownloadList$1;
        if (var3_3 == 0) ** GOTO lbl-1000
        var4_4 = var2_2;
        var4_4 = (ShortTvDownloadProvider$fetchDownloadList$1)var2_2;
        var5_5 = var4_4.label;
        var6_6 = -1 << -1;
        var7_7 = var5_5 & var6_6;
        if (var7_7 != 0) {
            var4_4.label = var5_5 -= var6_6;
        } else lbl-1000:
        // 2 sources

        {
            var4_4 = new ShortTvDownloadProvider$fetchDownloadList$1(this, (Continuation)var2_2);
        }
        var2_2 = var4_4.result;
        var8_8 = IntrinsicsKt.f();
        var6_6 = var4_4.label;
        var7_7 = 1;
        if (var6_6 == 0) ** GOTO lbl22
        if (var6_6 == var7_7) {
            ResultKt.b(var2_2);
        } else {
            var1_1 = new ArrayList<Object>("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl22:
            // 1 sources

            ResultKt.b(var2_2);
            var2_2 = DownloadEsHelper.m.a();
            var4_4.label = var7_7;
            var2_2 = var2_2.v((String)var1_1, (Continuation)var4_4);
            if (var2_2 == var8_8) {
                return var8_8;
            }
        }
        var2_2 = (Iterable)var2_2;
        var3_3 = CollectionsKt.v((Iterable)var2_2, 10);
        var1_1 = new ArrayList<Object>(var3_3);
        var2_2 = var2_2.iterator();
        while ((var3_3 = (int)var2_2.hasNext()) != 0) {
            var4_4 = (DownloadBean)var2_2.next();
            var4_4 = this.t((DownloadBean)var4_4);
            var1_1.add(var4_4);
        }
        return var1_1;
    }

    public void c() {
        g g9 = this.s();
        m0 m02 = this.d;
        g9.x(m02);
        this.b = null;
    }

    public Object d(String object, int n8, long l8, Continuation continuation) {
        Object object2;
        DownloadEsHelper$a downloadEsHelper$a = DownloadEsHelper.m;
        DownloadEsHelper downloadEsHelper = downloadEsHelper$a.a();
        object = downloadEsHelper.d0((String)object, n8, l8, continuation);
        if (object == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }

    public boolean e(long l8) {
        Object object = DownloadEsHelper.m;
        DownloadEsHelper downloadEsHelper = ((DownloadEsHelper$a)object).a();
        downloadEsHelper.i();
        object = ((DownloadEsHelper$a)object).a().t();
        int n8 = object.length();
        if (n8 == 0) {
            return false;
        }
        try {
            long l9 = com.blankj.utilcode.util.n.j((String)object);
            Long l10 = this.s().y();
            long l11 = l10 != null ? l10 : 0L;
            long l12 = (l8 += l11) - l9;
            long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
            if (l13 >= 0) {
                Object object2 = uh.b.a;
                int n9 = R$string.insufficient_storage_available;
                ((b$a)object2).d(n9);
                object2 = lg.a.a;
                boolean bl = true;
                ((a$a)object2).o("--- \u53ef\u7528\u5b58\u50a8\u7a7a\u95f4\u4e0d\u8db3\uff0c\u91ca\u653e\u7a7a\u95f4\u5e76\u91cd\u8bd5 ---", bl);
                return bl;
            }
        }
        catch (Throwable throwable) {}
        return false;
    }

    public void f(m object) {
        Intrinsics.h(object, "listener");
        this.b = object;
        object = this.s();
        m0 m02 = this.d;
        object.e(m02);
    }

    public DownloadItem g(String string2) {
        int n8;
        Object object = string2;
        DownloadItem downloadItem = null;
        if (string2 != null && (n8 = string2.length()) != 0) {
            Object object2 = DownloadEsHelper.m.a();
            object = ((DownloadEsHelper)object2).q(string2);
            if (object == null) {
                return null;
            }
            object2 = ((DownloadBean)object).getResourceId();
            if (object2 == null) {
                object2 = ((DownloadBean)object).getUrl();
            }
            Object object3 = object2;
            String string3 = ((DownloadBean)object).getTotalTitleName();
            String string4 = ((DownloadBean)object).getUrl();
            object2 = ((DownloadBean)object).getSize();
            long l8 = object2 != null ? (Long)object2 : 0L;
            Long l9 = l8;
            String string5 = ((DownloadBean)object).getUploadBy();
            String string6 = ((DownloadBean)object).getPostId();
            Integer n9 = ((DownloadBean)object).getEpse();
            int n10 = ((DownloadBean)object).getSe();
            int n11 = ((DownloadBean)object).getEp();
            int n12 = ((DownloadBean)object).getStatus();
            String string7 = ((DownloadBean)object).getSourceUrl();
            n8 = ((DownloadBean)object).getResolution();
            Integer n13 = n8;
            int n14 = 1;
            object2 = downloadItem;
            downloadItem = new DownloadItem((String)object3, string3, string4, n14, l9, string5, string6, n9, n10, n11, n12, string7, n13, null, null);
            if ((object = ((DownloadBean)object).getTaskId()) == null) {
                object = "";
            }
            downloadItem.setTaskId((String)object);
        }
        return downloadItem;
    }

    public void h(DownloadListBean downloadListBean, Subject subject, String string2, String string3, String string4, List object) {
        boolean bl;
        Intrinsics.h(object, "list");
        ArrayList arrayList = new ArrayList();
        object = ((Iterable)object).iterator();
        while (bl = object.hasNext()) {
            Object object2;
            Object object3 = object2 = object.next();
            object3 = (DownloadItem)object2;
            Object object4 = this;
            object2 = this.v(downloadListBean, subject, string2, string3, string4, (DownloadItem)object3);
            object4 = this.f;
            if (object4 != null) {
                this.f = object2;
            }
            arrayList.add(object2);
        }
        this.s().D(arrayList);
    }

    public void i(FragmentActivity fragmentActivity, DownloadItem downloadItem, int n8, String object) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(downloadItem, "item");
        Intrinsics.h(object, "formatSize");
        object = (FrameLayout)fragmentActivity.findViewById(0x1020002);
        d d9 = new d(downloadItem, n8, fragmentActivity);
        ((View)object).postDelayed(d9, 300L);
    }

    public void j(n object) {
        Intrinsics.h(object, "listener");
        this.c = object;
        object = this.s();
        s0 s02 = this.e;
        object.F(s02);
    }

    /*
     * Unable to fully structure code
     */
    public Object k(String var1_1, Continuation var2_2) {
        var3_3 = var2_2 instanceof ShortTvDownloadProvider$getDownloadSubject$1;
        if (!var3_3) ** GOTO lbl-1000
        var4_4 = var2_2;
        var4_4 = (ShortTvDownloadProvider$getDownloadSubject$1)var2_2;
        var5_5 = var4_4.label;
        var6_6 = -1 << -1;
        var7_7 = var5_5 & var6_6;
        if (var7_7 != 0) {
            var4_4.label = var5_5 -= var6_6;
        } else lbl-1000:
        // 2 sources

        {
            var4_4 = new ShortTvDownloadProvider$getDownloadSubject$1(this, (Continuation)var2_2);
        }
        var2_2 = var4_4.result;
        var8_8 = IntrinsicsKt.f();
        var6_6 = var4_4.label;
        var7_7 = 1;
        if (var6_6 == 0) ** GOTO lbl22
        if (var6_6 == var7_7) {
            ResultKt.b(var2_2);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl22:
            // 1 sources

            ResultKt.b(var2_2);
            var2_2 = DownloadEsHelper.m.a();
            var4_4.label = var7_7;
            var2_2 = var2_2.v((String)var1_1, var4_4);
            if (var2_2 == var8_8) {
                return var8_8;
            }
        }
        var2_2 = (List)var2_2;
        var1_1 = (DownloadBean)CollectionsKt.k0((List)var2_2);
        var1_1 = var1_1 != null ? this.u((DownloadBean)var1_1) : null;
        return var1_1;
    }

    public void l(FragmentActivity fragmentActivity, String string2, int n8) {
        d$a.a(this, fragmentActivity, string2, n8);
    }
}

