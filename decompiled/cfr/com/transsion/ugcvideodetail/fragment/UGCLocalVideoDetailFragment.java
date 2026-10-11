/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.Utils;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.player.enum.PlayMimeType;
import com.transsion.player.longvideo.constants.LongVodContentType;
import com.transsion.player.longvideo.constants.LongVodPageType;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.player.longvideo.ui.LongVodUiType;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.ugcvideodetail.activity.UGCLocalVideoDetailActivity;
import com.transsion.ugcvideodetail.api.UGCVideoType;
import com.transsion.ugcvideodetail.fragment.UGCLocalVideoDetailFragment$a;
import com.transsion.ugcvideodetail.fragment.UGCLocalVideoDetailFragment$b;
import com.transsion.ugcvideodetail.fragment.UGCLocalVideoDetailFragment$c;
import com.transsion.ugcvideodetail.fragment.UGCLocalVideoDetailFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.ugcvideodetail.fragment.UGCLocalVideoDetailFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailBaseFragment;
import com.transsion.ugcvideodetail.fragment.f0;
import com.transsion.ugcvideodetail.fragment.g0;
import com.transsion.ugcvideodetail.fragment.h0;
import com.transsion.ugcvideodetail.hepler.UGCLocalVideoFloatManager;
import com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom;
import com.transsion.ugcvideodetail.viewmodel.UGCLocalVideoDetailViewModel;
import com.transsion.ugcvideodetail.widget.UGCLocalVideoDetailInfoView;
import com.transsion.ugcvideodetail.widget.UGCVideoDetailPlayListView;
import com.transsion.videofloat.bean.FloatActionType;
import com.transsion.videofloat.bean.FloatPlayType;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import fo.a$b;
import io.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import jg.c;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a$a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import ox.b;
import ox.b$a;
import ox.e;
import ox.e$a;
import qv.i;

public final class UGCLocalVideoDetailFragment
extends UGCVideoDetailBaseFragment {
    public static final UGCLocalVideoDetailFragment$a u;
    private final Lazy n;
    private String o;
    private DownloadBean p;
    private String q;
    private final String r;
    private final String s;
    private final c0 t;

    static {
        UGCLocalVideoDetailFragment$a uGCLocalVideoDetailFragment$a;
        u = uGCLocalVideoDetailFragment$a = new UGCLocalVideoDetailFragment$a(null);
    }

    public UGCLocalVideoDetailFragment() {
        Object object = Reflection.b(UGCLocalVideoDetailViewModel.class);
        UGCLocalVideoDetailFragment$special$$inlined$activityViewModels$default$1 uGCLocalVideoDetailFragment$special$$inlined$activityViewModels$default$1 = new UGCLocalVideoDetailFragment$special$$inlined$activityViewModels$default$1(this);
        UGCLocalVideoDetailFragment$special$$inlined$activityViewModels$default$2 uGCLocalVideoDetailFragment$special$$inlined$activityViewModels$default$2 = new UGCLocalVideoDetailFragment$special$$inlined$activityViewModels$default$2(this);
        this.n = object = FragmentViewModelLazyKt.a(this, (KClass)object, uGCLocalVideoDetailFragment$special$$inlined$activityViewModels$default$1, uGCLocalVideoDetailFragment$special$$inlined$activityViewModels$default$2);
        this.r = "/ugc_video/local_detail";
        this.s = "UGCLocalVideoDetail";
        this.t = object = new f0(this);
    }

    public static /* synthetic */ void W0(UGCLocalVideoDetailFragment uGCLocalVideoDetailFragment, DownloadBean downloadBean) {
        UGCLocalVideoDetailFragment.h1(uGCLocalVideoDetailFragment, downloadBean);
    }

    public static /* synthetic */ void X0(FragmentActivity fragmentActivity, px.a a9, FloatActionType floatActionType, UGCLocalVideoDetailFragment uGCLocalVideoDetailFragment) {
        UGCLocalVideoDetailFragment.k1(fragmentActivity, a9, floatActionType, uGCLocalVideoDetailFragment);
    }

    public static /* synthetic */ Unit Y0(UGCLocalVideoDetailFragment uGCLocalVideoDetailFragment, FragmentActivity fragmentActivity, boolean bl) {
        return UGCLocalVideoDetailFragment.l1(uGCLocalVideoDetailFragment, fragmentActivity, bl);
    }

    public static final /* synthetic */ void Z0(UGCLocalVideoDetailFragment uGCLocalVideoDetailFragment) {
        uGCLocalVideoDetailFragment.b1();
    }

    private final boolean a1(DownloadBean object) {
        int n8;
        Object object2;
        Object object3 = object2 = (List)this.c1().k().f();
        object3 = (Collection)object2;
        int n9 = 0;
        if (object3 != null && (n8 = object3.isEmpty()) == 0) {
            int n11;
            String string2;
            block9: {
                a$a a$a = lg.a.a;
                Object object4 = this.getTAG();
                int n12 = 4;
                string2 = "checkHasNext \u662f\u5267\u96c6\uff0c\u5224\u65ad\u4e0b\u4e00\u96c6\u8fd8\u662f\u5b8c\u6210 ";
                String string3 = null;
                a$a.f(a$a, (String)object4, string2, false, n12, null);
                object3 = object2.iterator();
                n11 = 0;
                a$a = null;
                while (true) {
                    boolean n10 = object3.hasNext();
                    string2 = null;
                    if (!n10) break;
                    object4 = (DownloadBean)object3.next();
                    if (object4 != null) {
                        object4 = ((DownloadBean)object4).getUgcVideoId();
                    } else {
                        n10 = false;
                        object4 = null;
                    }
                    string3 = ((DownloadBean)object).getUgcVideoId();
                    n10 = Intrinsics.c(object4, string3);
                    if (!n10) {
                        ++n11;
                        continue;
                    }
                    break block9;
                    break;
                }
                n11 = -1;
            }
            if (n11 >= 0) {
                n8 = object2.size();
                int n10 = 1;
                if (n11 < (n8 -= n10)) {
                    boolean bl;
                    if ((object2 = (DownloadBean)object2.get(n11 += n10)) != null) {
                        string2 = ((DownloadBean)object2).getUgcVideoId();
                    }
                    if (!(bl = Intrinsics.c(string2, object = ((DownloadBean)object).getUgcVideoId()))) {
                        n9 = n10;
                    }
                }
            }
        }
        return n9 != 0;
    }

    private final void b1() {
        Object object;
        boolean bl;
        Object object2 = (DownloadBean)this.c1().i().f();
        int n8 = 0;
        b0 b02 = null;
        if (object2 != null) {
            bl = this.a1((DownloadBean)object2);
        } else {
            bl = false;
            object = null;
        }
        if (bl) {
            int n9;
            object = lg.a.a;
            String string2 = this.getTAG();
            int n10 = 4;
            String string3 = "checkPlayNextOrReplay \u662f\u5267\u96c6\uff0c\u5224\u65ad\u4e0b\u4e00\u96c6\u8fd8\u662f\u5b8c\u6210 ";
            boolean bl2 = false;
            Object object3 = object;
            a$a.f((a$a)object, string2, string3, false, n10, null);
            Object object4 = object3 = this.c1().k().f();
            object3 = object4 = (List)object3;
            object3 = (Collection)object4;
            int n11 = 1;
            if (object3 != null && (n9 = object3.isEmpty()) == 0) {
                n9 = 0;
                object3 = null;
            } else {
                n9 = n11;
            }
            if (n9 == 0) {
                int n12;
                block13: {
                    string2 = this.getTAG();
                    n10 = 4;
                    string3 = "checkHasNext \u662f\u5267\u96c6\uff0c\u5224\u65ad\u4e0b\u4e00\u96c6\u8fd8\u662f\u5b8c\u6210 ";
                    bl2 = false;
                    object3 = object;
                    a$a.f((a$a)object, string2, string3, false, n10, null);
                    object = object4.iterator();
                    while ((n9 = object.hasNext()) != 0) {
                        object3 = (DownloadBean)object.next();
                        if (object3 != null) {
                            object3 = ((DownloadBean)object3).getUgcVideoId();
                        } else {
                            n9 = 0;
                            object3 = null;
                        }
                        Intrinsics.e(object2);
                        string2 = ((DownloadBean)object2).getUgcVideoId();
                        n9 = Intrinsics.c(object3, string2) ? 1 : 0;
                        if (n9 == 0) {
                            ++n8;
                            continue;
                        }
                        break block13;
                    }
                    n8 = -1;
                }
                if (n8 >= 0 && n8 < (n12 = object4.size() - n11) && (object2 = (DownloadBean)object4.get(n8 += n11)) != null) {
                    b02 = this.c1().i();
                    b02.q(object2);
                }
            }
        } else {
            object = lg.a.a;
            String string4 = this.getTAG();
            int n13 = 4;
            boolean bl3 = false;
            String string5 = "checkPlayInfo \u6ca1\u6709\u4e0b\u4e00\u96c6";
            Object var8_11 = null;
            a$a.f((a$a)object, string4, string5, false, n13, null);
            object2 = this.y0();
            if (object2 != null) {
                object2.showReplay();
            }
        }
    }

    private final UGCLocalVideoDetailViewModel c1() {
        return (UGCLocalVideoDetailViewModel)this.n.getValue();
    }

    private final String d1(DownloadBean object) {
        boolean bl = ((DownloadBean)object).isInnerRes();
        Object object2 = "";
        if (!bl) {
            if ((object = ((DownloadBean)object).getPath()) != null) {
                object2 = object;
            }
            return object2;
        }
        bl = ((DownloadBean)object).isCompleted();
        if (bl) {
            if ((object = ((DownloadBean)object).getPath()) != null) {
                object2 = object;
            }
        } else {
            Object object3 = com.transsnet.downloader.manager.p.a;
            object2 = Utils.a();
            object3 = ((p$a)object3).a((Context)object2);
            object2 = object3.h((DownloadBean)object);
        }
        return object2;
    }

    private final List e1(DownloadBean downloadBean) {
        go.c c9;
        ArrayList<go.c> arrayList = new ArrayList<go.c>();
        PlayMimeType playMimeType = PlayMimeType.DEFAULT;
        Object object = downloadBean.getUgcVideoId();
        if (object == null) {
            object = "";
        }
        String string2 = object;
        String string3 = this.d1(downloadBean);
        String string4 = String.valueOf(downloadBean.getResolution());
        String string5 = String.valueOf(downloadBean.getSize());
        String string6 = String.valueOf(downloadBean.getDuration());
        object = c9;
        c9 = new go.c(playMimeType, string2, string3, string4, string5, string6, "", null, 128, null);
        arrayList.add(c9);
        return arrayList;
    }

    private final void f1(DownloadBean downloadBean) {
        fo.a a9 = this.y0();
        if (a9 != null) {
            boolean bl = this.a1(downloadBean);
            a9.hasNextEpisode(bl);
        }
        this.i1(downloadBean);
    }

    private final void g1() {
        boolean bl;
        boolean bl2;
        Object object = (i)this.getMViewBinding();
        if (object != null && (object = ((i)object).q) != null) {
            c.g((View)object);
        }
        if ((object = this.p) != null && (bl2 = ((DownloadBean)object).isInnerRes()) == (bl = true)) {
            DownloadBean downloadBean = this.p;
            Object object2 = (i)this.getMViewBinding();
            Object object3 = object2 != null ? (object2 = ((i)object2).l) : null;
            object2 = (i)this.getMViewBinding();
            Object object4 = object2 != null ? (object2 = ((i)object2).s) : null;
            String string2 = this.x0();
            UGCVideoPlayFrom uGCVideoPlayFrom = UGCVideoPlayFrom.LOCAL_VIDEO;
            object2 = (i)this.getMViewBinding();
            Object object5 = object2 != null ? (object2 = ((i)object2).c) : null;
            object = new com.transsion.ugcvideodetail.hepler.e(this, null, null, downloadBean, (MagicIndicator)object3, (ViewPager2)object4, string2, uGCVideoPlayFrom, null, 0, (AppBarLayout)object5);
            this.N0((com.transsion.ugcvideodetail.hepler.e)object);
            return;
        }
        object = (i)this.getMViewBinding();
        if (object != null && (object = ((i)object).l) != null) {
            c.g((View)object);
        }
    }

    private static final void h1(UGCLocalVideoDetailFragment uGCLocalVideoDetailFragment, DownloadBean object) {
        Object object2 = lg.a.a;
        Object object3 = uGCLocalVideoDetailFragment.getTAG();
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append("playInfoObserver: ");
        ((StringBuilder)object4).append(object);
        object4 = ((StringBuilder)object4).toString();
        int n8 = 4;
        String string2 = null;
        a$a.f((a$a)object2, (String)object3, (String)object4, false, n8, null);
        if (object != null) {
            boolean bl;
            object2 = ((DownloadBean)object).getUgcVideoId();
            object3 = uGCLocalVideoDetailFragment.q;
            if (object3 != null && !(bl = Intrinsics.c(object3, object2)) && object2 != null) {
                bl = true;
            } else {
                bl = false;
                object3 = null;
            }
            if (bl && (object4 = uGCLocalVideoDetailFragment.p) != null) {
                uGCLocalVideoDetailFragment.j1((DownloadBean)object4);
            }
            uGCLocalVideoDetailFragment.l0();
            uGCLocalVideoDetailFragment.p = object;
            uGCLocalVideoDetailFragment.o = object4 = ((DownloadBean)object).getResourceId();
            uGCLocalVideoDetailFragment.T0((String)object2);
            object4 = uGCLocalVideoDetailFragment.c1().f();
            string2 = uGCLocalVideoDetailFragment.D0();
            ((b0)object4).q(string2);
            object4 = uGCLocalVideoDetailFragment.c1().e();
            string2 = ((DownloadBean)object).getUgcVideoCollectionId();
            ((b0)object4).q(string2);
            uGCLocalVideoDetailFragment.n1((DownloadBean)object);
            uGCLocalVideoDetailFragment.g1();
            uGCLocalVideoDetailFragment.f1((DownloadBean)object);
            if (bl) {
                object3 = uGCLocalVideoDetailFragment.q;
                uGCLocalVideoDetailFragment.Q0((String)object3);
                object3 = uGCLocalVideoDetailFragment.C0();
                uGCLocalVideoDetailFragment.R0((String)object3);
                object3 = UUID.randomUUID().toString();
                object4 = "toString(...)";
                Intrinsics.g(object3, (String)object4);
                uGCLocalVideoDetailFragment.S0((String)object3);
            }
            uGCLocalVideoDetailFragment.o1((DownloadBean)object);
            object3 = uGCLocalVideoDetailFragment.getActivity();
            boolean bl2 = object3 instanceof UGCLocalVideoDetailActivity;
            if (bl2) {
                object3 = (UGCLocalVideoDetailActivity)object3;
            } else {
                bl = false;
                object3 = null;
            }
            if (object3 != null) {
                object = ((DownloadBean)object).getUgcVideoType();
                ((UGCLocalVideoDetailActivity)object3).G0((String)object);
            }
            uGCLocalVideoDetailFragment.q = object2;
        }
    }

    private final void i1(DownloadBean downloadBean) {
        String string2;
        long l8 = downloadBean.getReadProgress();
        Object object = lg.a.a;
        Object object2 = this.getTAG();
        Object object3 = new StringBuilder();
        String string3 = "localVideo  playVideo\uff0c historyProgress:";
        object3.append(string3);
        object3.append(l8);
        object3 = object3.toString();
        boolean bl = true;
        ((a$a)object).c((String)object2, (String)object3, bl);
        object3 = PlayMimeType.DEFAULT;
        object = downloadBean.getUgcVideoCollectionName();
        object2 = "";
        Object object4 = object == null ? object2 : object;
        String string4 = downloadBean.getUgcVideoName();
        object = this.v0();
        Object object5 = object == null ? object2 : object;
        String string5 = this.x0();
        List list2 = this.e1(downloadBean);
        object = downloadBean.getCover();
        Object object6 = object == null ? object2 : object;
        object = downloadBean.getThumbnail();
        Object object7 = object == null ? object2 : object;
        object = downloadBean.getDuration();
        long l9 = object != null ? (Long)object : 0L;
        int n8 = (int)l9;
        String string6 = downloadBean.getOps();
        String string7 = downloadBean.getUgcVideoName();
        object = string2;
        int n9 = 49152;
        bl = false;
        string3 = null;
        go.a a9 = string2;
        string2 = "";
        ((go.a)object)("", (PlayMimeType)((Object)object3), l8, 0, 0, (String)object4, string4, (String)object5, string5, list2, (String)object6, (String)object7, string2, n8, null, false, string7, string6, n9, null);
        object = downloadBean;
        object2 = a9;
        a9.x(downloadBean);
        this.m1();
        object = this.y0();
        if (object != null) {
            object3 = this.z0();
            String string8 = this.C0();
            String string9 = this.A0();
            object.updateReportId((String)object3, string8, string9);
        }
        if ((object = this.y0()) != null) {
            object.setDataSource((go.a)object2);
        }
    }

    private final void j1(DownloadBean object) {
        if (object == null) {
            return;
        }
        a$a a$a = lg.a.a;
        String string2 = this.getTAG();
        object = ((DownloadBean)object).getUgcVideoId();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("reportVideoSwitch: previousVideo=");
        charSequence.append((String)object);
        charSequence = charSequence.toString();
        a$a.f(a$a, string2, (String)charSequence, false, 4, null);
        this.logPause();
        this.logResume();
    }

    private static final void k1(FragmentActivity fragmentActivity, px.a a9, FloatActionType floatActionType, UGCLocalVideoDetailFragment object) {
        boolean bl;
        LongVodUiType longVodUiType;
        e e9 = e.a.b();
        if ((object = object.t0()) == (longVodUiType = LongVodUiType.LAND)) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        e9.k(fragmentActivity, a9, floatActionType, bl);
    }

    private static final Unit l1(UGCLocalVideoDetailFragment object, FragmentActivity fragmentActivity, boolean bl) {
        fo.a a9;
        if (bl && (a9 = ((UGCVideoDetailBaseFragment)object).y0()) != null) {
            a9.exitFullScreen();
        }
        if ((object = ((UGCVideoDetailBaseFragment)object).y0()) != null) {
            object.setFloatIsShow(bl);
        }
        if (bl) {
            fragmentActivity.finish();
        }
        return Unit.a;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private final void m1() {
        void var4_12;
        Object object;
        void var4_6;
        int n8;
        Object object2 = this.y0();
        if (object2 != null) {
            return;
        }
        object2 = this.getContext();
        if (object2 == null) {
            return;
        }
        Object object3 = (DownloadBean)this.c1().i().f();
        String string2 = null;
        if (object3 != null) {
            String string3 = ((DownloadBean)object3).getUgcVideoId();
        } else {
            n8 = 0;
            Object var4_5 = null;
        }
        if (var4_6 != null && (n8 = var4_6.length()) != 0) {
            void var4_10;
            String string4;
            if (object3 == null || (string4 = ((DownloadBean)object3).getUgcVideoType()) == null) {
                String string5 = UGCVideoType.MOVIE.getValue();
            }
            if ((n8 = (int)(Intrinsics.c(var4_10, object = UGCVideoType.MUSIC.getValue()) ? 1 : 0)) != 0) {
                LongVodPageType longVodPageType = LongVodPageType.MUSIC;
            } else {
                LongVodPageType longVodPageType = LongVodPageType.STREAM;
            }
        } else {
            if (object3 != null) {
                n8 = ((DownloadBean)object3).getSubjectType();
            } else {
                SubjectType subjectType = SubjectType.MOVIE;
                n8 = subjectType.getValue();
            }
            object = SubjectType.MUSIC;
            int n9 = ((SubjectType)((Object)object)).getValue();
            if (n8 == n9) {
                LongVodPageType longVodPageType = LongVodPageType.MUSIC;
            } else {
                LongVodPageType longVodPageType = LongVodPageType.STREAM;
            }
        }
        void var7_21 = var4_12;
        i i8 = (i)this.getMViewBinding();
        if (i8 != null) {
            LongVodPlayerView longVodPlayerView = new LongVodPlayerView((Context)object2);
            String string6 = this.x0();
            object2 = var7_21.name();
            object3 = object3 != null ? ((DownloadBean)object3).getUgcVideoId() : null;
            object = new StringBuilder();
            ((StringBuilder)object).append((String)object2);
            ((StringBuilder)object).append((String)object3);
            String string7 = ((StringBuilder)object).toString();
            List list2 = CollectionsKt.l();
            LongVodContentType longVodContentType = LongVodContentType.UGC_VIDEO_LOCAL;
            object = longVodPlayerView;
            longVodPlayerView.init(string6, (LongVodPageType)var7_21, string7, null, null, list2, longVodContentType);
            object2 = this.p;
            if (object2 != null) {
                string2 = ((DownloadBean)object2).getGenre();
            }
            longVodPlayerView.initAdHelper(string2);
            boolean bl = true;
            longVodPlayerView.setFeedBackVisible(bl);
            object2 = i8.g;
            ((ViewGroup)object2).addView(longVodPlayerView);
            this.P0(longVodPlayerView);
        }
        if ((object2 = this.y0()) != null) {
            object3 = new UGCLocalVideoDetailFragment$c(this);
            object2.setCallback((a$b)object3);
        }
    }

    private final void n1(DownloadBean downloadBean) {
        Object object = (i)this.getMViewBinding();
        if (object != null && (object = ((i)object).k) != null) {
            ((UGCLocalVideoDetailInfoView)object).setData(downloadBean);
        }
    }

    private final void o1(DownloadBean object) {
        String string2;
        Object object2 = this.getLogViewConfig();
        Object object3 = "";
        if (object2 != null) {
            string2 = ((DownloadBean)object).getOps();
            if (string2 == null) {
                string2 = object3;
            }
            ((hj.b)object2).n(string2);
        }
        if ((object2 = this.getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
            string2 = ((DownloadBean)object).getUgcVideoId();
            if (string2 == null) {
                string2 = object3;
            }
            String string3 = "content_id";
            object2 = ((HashMap)object2).put(string3, string2);
        }
        if ((object2 = this.getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
            if ((object = ((DownloadBean)object).getUgcVideoCollectionId()) != null) {
                object3 = object;
            }
            object = (String)((HashMap)object2).put("belong_to_collection_id", object3);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object2 = "content_type";
            object3 = "ugc_video";
            object = (String)((HashMap)object).put(object2, object3);
        }
        if ((object = this.z0()) != null && (object2 = this.getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
            object3 = "parent_content_id";
            object = (String)((HashMap)object2).put(object3, object);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object2 = "track_id";
            object3 = this.C0();
            object = (String)((HashMap)object).put(object2, object3);
        }
        if ((object = this.A0()) != null && (object2 = this.getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
            object3 = "parent_track_id";
            object = (String)((HashMap)object2).put(object3, object);
        }
    }

    protected void F0() {
        Object object = (i)this.getMViewBinding();
        if (object != null && (object = ((i)object).e) != null) {
            c.g((View)object);
        }
        if ((object = (i)this.getMViewBinding()) != null && (object = ((i)object).k) != null) {
            c.k((View)object);
        }
        if ((object = (i)this.getMViewBinding()) != null && (object = ((i)object).k) != null) {
            String string2 = this.x0();
            ((UGCLocalVideoDetailInfoView)object).setPageName(string2);
        }
        if ((object = (i)this.getMViewBinding()) != null && (object = ((i)object).k) != null) {
            ((UGCLocalVideoDetailInfoView)object).setParentFragment(this);
        }
    }

    protected void H0() {
        Object object = (i)this.getMViewBinding();
        if (object != null && (object = ((i)object).n) != null) {
            UGCVideoPlayFrom uGCVideoPlayFrom = UGCVideoPlayFrom.LOCAL_VIDEO;
            ((UGCVideoDetailPlayListView)object).setParentFragment(this, uGCVideoPlayFrom);
        }
    }

    protected boolean V0(FloatActionType enum_) {
        Intrinsics.h(enum_, "actionType");
        Object object = (DownloadBean)this.c1().i().f();
        boolean bl = false;
        g0 g02 = null;
        if (object == null) {
            return false;
        }
        Object object2 = lg.a.a;
        Object object3 = object.getUgcVideoType();
        Object object4 = object.getUgcVideoId();
        StringBuilder stringBuilder = new StringBuilder();
        Object object5 = "showFloat2Window\uff0c ";
        stringBuilder.append((String)object5);
        stringBuilder.append((String)object3);
        stringBuilder.append(", ");
        stringBuilder.append((String)object4);
        object3 = stringBuilder.toString();
        object4 = "VideoFloat";
        boolean bl2 = true;
        ((a$a)object2).c((String)object4, (String)object3, bl2);
        int n8 = object.isMusic();
        if (n8 != 0) {
            return false;
        }
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity != null && (n8 = fragmentActivity.isDestroyed()) == 0 && (n8 = fragmentActivity.isFinishing()) == 0) {
            boolean bl3;
            object = FloatActionType.ICON;
            if (enum_ != object && !(bl3 = ((MMKV)(object3 = com.transsion.baselib.report.launch.b.a.b())).getBoolean((String)(object5 = "k_pip_enable"), bl2))) {
                ((a$a)object2).c((String)object4, "\u8bbe\u7f6e\u9875pip\u5f00\u5173\u88ab\u5173\u95ed\u4e86", bl2);
                return false;
            }
            px.a a9 = this.u0();
            if (a9 != null) {
                boolean bl4;
                object3 = "VideoFloat-pip";
                if (enum_ != object && !(bl4 = (object4 = a9.f()).isPlaying())) {
                    ((a$a)object2).c((String)object3, "stream \u89c6\u9891\u6682\u505c\uff0c\u65e0\u9700\u89e6\u53d1\u753b\u4e2d\u753b", bl2);
                    return false;
                }
                object4 = e.a;
                object5 = ((e$a)object4).b();
                boolean bl5 = object5.c();
                if (bl5) {
                    object = this.y0();
                    if (object != null) {
                        object.hideBottomController(bl2);
                    }
                    object = "stream \u5f53\u524d\u53ef\u7528\u753b\u4e2d\u753b\uff0c\u4f7f\u7528\u753b\u4e2d\u753b\u64ad\u653e";
                    ((a$a)object2).c((String)object3, (String)object, bl2);
                    n8 = Build.VERSION.SDK_INT;
                    int n9 = 31;
                    if (n8 >= n9 && enum_ == (object = FloatActionType.HOME)) {
                        object = (i)this.getMViewBinding();
                        if (object != null && (object = ((i)object).b()) != null) {
                            g02 = new g0(fragmentActivity, a9, (FloatActionType)enum_, this);
                            long l8 = 1000L;
                            ((View)object).postDelayed(g02, l8);
                        }
                    } else {
                        object = ((e$a)object4).b();
                        object2 = this.t0();
                        if (object2 == (object3 = LongVodUiType.LAND)) {
                            bl = bl2;
                        }
                        object.k(fragmentActivity, a9, (FloatActionType)enum_, bl);
                    }
                    return bl2;
                }
                object2 = b.a;
                object5 = ((b$a)object2).c();
                boolean bl6 = enum_ == object ? bl2 : false;
                enum_ = this.t0();
                object = LongVodUiType.LAND;
                boolean bl7 = enum_ == object ? bl2 : false;
                h0 h02 = new h0(this, fragmentActivity);
                UGCLocalVideoDetailFragment$b uGCLocalVideoDetailFragment$b = new UGCLocalVideoDetailFragment$b();
                object5.g(fragmentActivity, a9, bl6, bl7, h02, uGCLocalVideoDetailFragment$b);
            }
        }
        return false;
    }

    public String getTAG() {
        return this.s;
    }

    public void initViewModel() {
        b0 b02 = this.c1().i();
        c0 c02 = this.t;
        b02.j(this, c02);
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    protected void q0() {
        String string2 = this.o;
        if (string2 != null) {
            this.c1().h(string2);
            UGCLocalVideoDetailViewModel uGCLocalVideoDetailViewModel = this.c1();
            uGCLocalVideoDetailViewModel.j(string2);
        }
    }

    public void receiveArguments() {
        String string2;
        super.receiveArguments();
        Object object = this.getArguments();
        Object object2 = null;
        if (object != null) {
            string2 = "id";
            object = ((BaseBundle)object).getString(string2);
        } else {
            object = null;
        }
        this.T0((String)object);
        object = this.getArguments();
        if (object != null) {
            string2 = "resource_id";
            object = ((BaseBundle)object).getString(string2);
        } else {
            object = null;
        }
        this.o = object;
        object = this.getArguments();
        if (object != null) {
            string2 = "ugcCategory";
            object = ((BaseBundle)object).getString(string2);
        } else {
            object = null;
        }
        this.U0((String)object);
        object = this.getArguments();
        if (object != null) {
            object2 = ((BaseBundle)object).getString("parent_video_id");
        }
        this.Q0((String)object2);
        object = this.z0();
        super.Q0((String)object);
        object2 = lg.a.a;
        string2 = this.getTAG();
        object = this.o;
        String string3 = this.D0();
        String string4 = this.z0();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("receiveArguments: resourceId:");
        stringBuilder.append((String)object);
        stringBuilder.append(", ugcVideoId=");
        stringBuilder.append(string3);
        stringBuilder.append(", previousPageVideoId=");
        stringBuilder.append(string4);
        string3 = stringBuilder.toString();
        a$a.f((a$a)object2, string2, string3, false, 4, null);
    }

    public void retryLoadData() {
    }

    protected px.a u0() {
        ArrayList arrayList;
        ArrayList arrayList2;
        UGCLocalVideoDetailFragment uGCLocalVideoDetailFragment = this;
        Object object = (DownloadBean)this.c1().i().f();
        String string2 = null;
        if (object == null) {
            return null;
        }
        Object object2 = (List)this.c1().k().f();
        Object object3 = this.y0();
        if (object3 != null) {
            object3 = object3.getPlayer();
            arrayList2 = object3;
        } else {
            arrayList2 = null;
        }
        object3 = this.y0();
        if (object3 != null) {
            object3 = object3.getPlayerView();
            arrayList = object3;
        } else {
            arrayList = null;
        }
        object3 = this.y0();
        object3 = object3 != null ? object3.getSubtitleView() : null;
        Object object4 = this.y0();
        Object object5 = object4 != null ? (object4 = object4.getSubtitleViewGroup()) : null;
        if (arrayList != null && arrayList2 != null && object3 != null) {
            String string3;
            Object object6;
            PlayMimeType playMimeType;
            Object object7;
            object3 = new ArrayList();
            object4 = "";
            if (object2 != null) {
                boolean bl;
                object2 = ((Iterable)object2).iterator();
                object7 = object4;
                while (bl = object2.hasNext()) {
                    object7 = (DownloadBean)object2.next();
                    playMimeType = PlayMimeType.DEFAULT;
                    object7 = ((DownloadBean)object).getUgcVideoCollectionName();
                    Object object8 = object7 == null ? object4 : object7;
                    object7 = this.v0();
                    Object object9 = object7 == null ? object4 : object7;
                    String string4 = this.x0();
                    object7 = ((DownloadBean)object).getCover();
                    Object object10 = object7 == null ? object4 : object7;
                    object7 = ((DownloadBean)object).getThumbnail();
                    Object object11 = object7 == null ? object4 : object7;
                    String string5 = ((DownloadBean)object).getOps();
                    String string6 = ((DownloadBean)object).getUgcVideoName();
                    object6 = object7;
                    int n8 = 49728;
                    string3 = "";
                    long l8 = 0L;
                    String string7 = "";
                    object7 = new go.a(string3, playMimeType, l8, 0, 0, (String)object8, null, (String)object9, string4, null, (String)object10, (String)object11, string7, 0, null, false, string6, string5, n8, null);
                    object6 = a.a.a((go.a)object7);
                    ((go.a)object7).x((DownloadBean)object);
                    object3.add(object7);
                    object7 = object6;
                }
                object2 = object7;
            } else {
                object2 = object4;
            }
            object4 = lg.a.a;
            object = ((DownloadBean)object).getUgcVideoName();
            object7 = new StringBuilder();
            ((StringBuilder)object7).append("stream-----showFloat, title:");
            ((StringBuilder)object7).append((String)object);
            object = ((StringBuilder)object7).toString();
            boolean bl = true;
            object6 = "VideoFloat";
            ((a$a)object4).c((String)object6, (String)object, bl);
            UGCLocalVideoFloatManager.b.n((List)object3);
            object = this.y0();
            object = object != null ? object.getPlayingStream() : null;
            object7 = FloatPlayType.STREAM;
            Object object12 = object != null ? (object = ((go.c)object).e()) : null;
            String string8 = this.x0();
            object6 = "";
            string3 = null;
            playMimeType = null;
            object4 = object3;
            object3 = new px.a((ORPlayerView)((Object)arrayList), (g)((Object)arrayList2), (ViewGroup)object5, (FloatPlayType)((Object)object7), (String)object6, 0, 0, (String)object12, string8);
            object = PlayMimeType.DEFAULT;
            ((px.a)object3).I((PlayMimeType)((Object)object));
            ((px.a)object3).C((String)object2);
            object = uGCLocalVideoDetailFragment.p;
            if (object != null) {
                string2 = ((DownloadBean)object).getOps();
            }
            ((px.a)object3).A(string2);
            object = uGCLocalVideoDetailFragment.p;
            ((px.a)object3).y((DownloadBean)object);
            object = this.v0();
            ((px.a)object3).B((String)object);
            return object3;
        }
        return null;
    }

    public String w0() {
        Object object = this.p;
        object = object != null ? ((DownloadBean)object).getOps() : null;
        return object;
    }

    public String x0() {
        return this.r;
    }
}

