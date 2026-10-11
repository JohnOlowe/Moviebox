/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import ak.o;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Build;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.player.enum.PlayMimeType;
import com.transsion.player.longvideo.constants.LongVodContentType;
import com.transsion.player.longvideo.constants.LongVodPageType;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.player.longvideo.ui.LongVodUiType;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.R$layout;
import com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity;
import com.transsion.ugcvideodetail.api.UGCVideoType;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import com.transsion.ugcvideodetail.api.bean.UGCVideoList;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailBaseFragment;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment$a;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment$b;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment$c;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment$d;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.ugcvideodetail.fragment.r0;
import com.transsion.ugcvideodetail.fragment.s0;
import com.transsion.ugcvideodetail.fragment.t0;
import com.transsion.ugcvideodetail.fragment.u0;
import com.transsion.ugcvideodetail.fragment.v0;
import com.transsion.ugcvideodetail.fragment.w0;
import com.transsion.ugcvideodetail.fragment.x0;
import com.transsion.ugcvideodetail.fragment.y0;
import com.transsion.ugcvideodetail.hepler.UGCVideoFloatManager;
import com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$b;
import com.transsion.ugcvideodetail.widget.UGCVideoDetailAboutCourseView;
import com.transsion.ugcvideodetail.widget.UGCVideoDetailInfoView;
import com.transsion.ugcvideodetail.widget.UGCVideoDetailPlayListView;
import com.transsion.videofloat.bean.FloatActionType;
import com.transsion.videofloat.bean.FloatPlayType;
import fo.a$b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import jg.c;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import lg.a$a;
import lj.i1;
import net.lucode.hackware.magicindicator.MagicIndicator;
import nh.m;
import ox.b$a;
import ox.e;
import ox.e$a;
import px.a;
import qv.i;

public final class UGCVideoDetailFragment
extends UGCVideoDetailBaseFragment {
    public static final UGCVideoDetailFragment$a D;
    private final c0 A;
    private final c0 B;
    private long C;
    private final Lazy n;
    private String o;
    private String p;
    private String q;
    private String r;
    private int s;
    private boolean t;
    private UGCVideo u;
    private boolean v;
    private String w;
    private final String x;
    private final String y;
    private final c0 z;

    static {
        UGCVideoDetailFragment$a uGCVideoDetailFragment$a;
        D = uGCVideoDetailFragment$a = new UGCVideoDetailFragment$a(null);
    }

    public UGCVideoDetailFragment() {
        Object object = Reflection.b(UGCVideoDetailViewModel.class);
        UGCVideoDetailFragment$special$$inlined$activityViewModels$default$1 uGCVideoDetailFragment$special$$inlined$activityViewModels$default$1 = new UGCVideoDetailFragment$special$$inlined$activityViewModels$default$1(this);
        UGCVideoDetailFragment$special$$inlined$activityViewModels$default$2 uGCVideoDetailFragment$special$$inlined$activityViewModels$default$2 = new UGCVideoDetailFragment$special$$inlined$activityViewModels$default$2(this);
        this.n = object = FragmentViewModelLazyKt.a(this, (KClass)object, uGCVideoDetailFragment$special$$inlined$activityViewModels$default$1, uGCVideoDetailFragment$special$$inlined$activityViewModels$default$2);
        this.x = "/ugc_video/detail";
        this.y = "UGCVideoDetail";
        this.z = object = new w0(this);
        this.A = object = new x0(this);
        this.B = object = new y0(this);
    }

    private final void A1() {
        fo.a a9 = this.y0();
        if (a9 != null) {
            a9.showNoNetError();
        }
        this.v = true;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void B1() {
        Object object;
        boolean bl;
        Object object2 = this.y0();
        if (object2 != null) {
            return;
        }
        object2 = this.getContext();
        if (object2 == null) {
            return;
        }
        Object object3 = this.u;
        if (object3 == null || (object3 = ((UGCVideo)object3).getCategory()) == null) {
            object3 = UGCVideoType.MOVIE.getValue();
        }
        object3 = (bl = Intrinsics.c(object3, object = UGCVideoType.MUSIC.getValue())) ? LongVodPageType.MUSIC : LongVodPageType.STREAM;
        Object object4 = object3;
        object3 = (i)this.getMViewBinding();
        if (object3 != null) {
            LongVodPlayerView longVodPlayerView = new LongVodPlayerView((Context)object2);
            String string2 = this.x0();
            object2 = ((Enum)object4).name();
            object = this.u;
            String string3 = null;
            object = object != null ? ((UGCVideo)object).getUgcVideoId() : null;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            stringBuilder.append((String)object);
            String string4 = stringBuilder.toString();
            List list2 = CollectionsKt.l();
            LongVodContentType longVodContentType = LongVodContentType.UGC_VIDEO_ONLINE;
            object = longVodPlayerView;
            longVodPlayerView.init(string2, (LongVodPageType)((Object)object4), string4, null, null, list2, longVodContentType);
            object2 = this.u;
            if (object2 != null && (object2 = ((UGCVideo)object2).getHashTags()) != null && (object2 = (UGCVideoHashTag)CollectionsKt.k0((List)object2)) != null) {
                string3 = ((UGCVideoHashTag)object2).getTitle();
            }
            longVodPlayerView.initAdHelper(string3);
            boolean bl2 = true;
            longVodPlayerView.setFeedBackVisible(bl2);
            object2 = ((i)object3).g;
            ((ViewGroup)object2).addView(longVodPlayerView);
            this.P0(longVodPlayerView);
        }
        if ((object2 = this.y0()) != null) {
            object3 = new UGCVideoDetailFragment$d(this);
            object2.setCallback((a$b)object3);
        }
    }

    private final void C1() {
        int n8;
        o o8 = ak.o.a;
        int n9 = o8.i();
        Object object = (i)this.getMViewBinding();
        int n10 = 0;
        if (object != null && (object = ((i)object).n) != null && (n8 = ((View)object).getVisibility()) == 0) {
            n10 = 1;
        }
        if ((object = (i)this.getMViewBinding()) != null && (object = ((i)object).j) != null) {
            n9 = n9 != 0 && n10 == 0 ? dk.a.b(8) : dk.a.b(20);
            n10 = ((View)object).getPaddingBottom();
            if (n10 != n9) {
                n10 = ((View)object).getPaddingLeft();
                int n11 = ((View)object).getPaddingTop();
                int n12 = ((View)object).getPaddingRight();
                ((View)object).setPadding(n10, n11, n12, n9);
            }
        }
    }

    private final void D1(UGCVideo uGCVideo) {
        Object object = this.o;
        uGCVideo.setOps((String)object);
        object = (i)this.getMViewBinding();
        if (object != null && (object = ((i)object).e) != null) {
            ((UGCVideoDetailInfoView)object).setData(uGCVideo);
        }
        if ((object = (i)this.getMViewBinding()) != null && (object = ((i)object).b) != null) {
            ((UGCVideoDetailAboutCourseView)object).setData(uGCVideo);
        }
        this.C1();
    }

    private final void E1(UGCVideo object) {
        String string2;
        Object object2;
        Object object3;
        Object object4 = this.getLogViewConfig();
        if (object4 != null) {
            object3 = ((UGCVideo)object).getOps();
            if (object3 == null) {
                object3 = this.o;
            }
            ((hj.b)object4).n((String)object3);
        }
        object4 = this.getLogViewConfig();
        object3 = "";
        if (object4 != null && (object4 = ((hj.b)object4).g()) != null) {
            object2 = ((UGCVideo)object).getUgcVideoId();
            if (object2 == null) {
                object2 = object3;
            }
            string2 = "content_id";
            object4 = (String)((HashMap)object4).put(string2, object2);
        }
        if ((object4 = this.getLogViewConfig()) != null && (object4 = ((hj.b)object4).g()) != null) {
            object2 = ((UGCVideo)object).getBelongToCollection();
            if ((object2 == null || (object2 = ((UGCVideoBelongToCollection)object2).getCollectionId()) == null) && (object2 = this.p) == null) {
                object2 = object3;
            }
            string2 = "belong_to_collection_id";
            object4 = (String)((HashMap)object4).put(string2, object2);
        }
        if ((object4 = this.getLogViewConfig()) != null && (object4 = ((hj.b)object4).g()) != null) {
            if ((object = ((UGCVideo)object).getSubjectId()) != null || (object = this.q) != null) {
                object3 = object;
            }
            object = (String)((HashMap)object4).put("refer_subject_id", object3);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object4 = "content_type";
            object3 = "ugc_video";
            object = (String)((HashMap)object).put(object4, object3);
        }
        if ((object = this.r) != null && (object4 = this.getLogViewConfig()) != null && (object4 = ((hj.b)object4).g()) != null) {
            object3 = "from_opt_id";
            object = (String)((HashMap)object4).put(object3, object);
        }
        if ((object = this.z0()) != null && (object4 = this.getLogViewConfig()) != null && (object4 = ((hj.b)object4).g()) != null) {
            object3 = "parent_content_id";
            object = (String)((HashMap)object4).put(object3, object);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object4 = "track_id";
            object3 = this.C0();
            object = (String)((HashMap)object).put(object4, object3);
        }
        if ((object = this.A0()) != null && (object4 = this.getLogViewConfig()) != null && (object4 = ((hj.b)object4).g()) != null) {
            object3 = "parent_track_id";
            object = (String)((HashMap)object4).put(object3, object);
        }
        if ((object = this.getLogViewConfig()) != null) {
            boolean bl = true;
            ((hj.b)object).k(bl);
        }
    }

    public static /* synthetic */ void W0(FragmentActivity fragmentActivity, a a9, FloatActionType floatActionType, UGCVideoDetailFragment uGCVideoDetailFragment) {
        UGCVideoDetailFragment.y1(fragmentActivity, a9, floatActionType, uGCVideoDetailFragment);
    }

    public static /* synthetic */ void X0(UGCVideoDetailFragment uGCVideoDetailFragment, UGCVideoPlayInfo uGCVideoPlayInfo) {
        UGCVideoDetailFragment.u1(uGCVideoDetailFragment, uGCVideoPlayInfo);
    }

    public static /* synthetic */ Unit Y0(UGCVideoDetailFragment uGCVideoDetailFragment, UGCVideoList uGCVideoList) {
        return UGCVideoDetailFragment.t1(uGCVideoDetailFragment, uGCVideoList);
    }

    public static /* synthetic */ void Z0(UGCVideoDetailFragment uGCVideoDetailFragment, UGCVideoDetailPlayBean uGCVideoDetailPlayBean) {
        UGCVideoDetailFragment.q1(uGCVideoDetailFragment, uGCVideoDetailPlayBean);
    }

    public static /* synthetic */ Unit a1(UGCVideoDetailFragment uGCVideoDetailFragment, FragmentActivity fragmentActivity, boolean bl) {
        return UGCVideoDetailFragment.z1(uGCVideoDetailFragment, fragmentActivity, bl);
    }

    public static /* synthetic */ void b1(UGCVideoDetailFragment uGCVideoDetailFragment, UGCVideo uGCVideo) {
        UGCVideoDetailFragment.k1(uGCVideoDetailFragment, uGCVideo);
    }

    public static /* synthetic */ void c1(UGCVideoDetailFragment uGCVideoDetailFragment, View view) {
        UGCVideoDetailFragment.n1(uGCVideoDetailFragment, view);
    }

    public static /* synthetic */ Unit d1(UGCVideoDetailFragment uGCVideoDetailFragment, UGCVideoDetailViewModel$b b9) {
        return UGCVideoDetailFragment.s1(uGCVideoDetailFragment, b9);
    }

    public static final /* synthetic */ void e1(UGCVideoDetailFragment uGCVideoDetailFragment) {
        uGCVideoDetailFragment.j1();
    }

    public static final /* synthetic */ String f1(UGCVideoDetailFragment uGCVideoDetailFragment) {
        return uGCVideoDetailFragment.p;
    }

    public static final /* synthetic */ UGCVideoDetailViewModel g1(UGCVideoDetailFragment uGCVideoDetailFragment) {
        return uGCVideoDetailFragment.m1();
    }

    public static final /* synthetic */ boolean h1(UGCVideoDetailFragment uGCVideoDetailFragment) {
        return uGCVideoDetailFragment.v;
    }

    private final boolean i1(UGCVideoPlayInfo object) {
        boolean bl;
        Object object2;
        int n8;
        Object object3;
        Object object4 = (i)this.getMViewBinding();
        Object object5 = null;
        if (object4 != null && (object4 = ((i)object4).n) != null && (object4 = ((UGCVideoDetailPlayListView)object4).getPlayListData()) != null) {
            object4 = (Iterable)object4;
            object3 = new ArrayList();
            object4 = object4.iterator();
            while ((n8 = object4.hasNext()) != 0) {
                object2 = (i1)object4.next();
                bl = object2 instanceof UGCVideo;
                if (bl) {
                    object2 = (UGCVideo)object2;
                } else {
                    n8 = 0;
                    object2 = null;
                }
                if (object2 == null) continue;
                object3.add(object2);
            }
        } else {
            object3 = null;
        }
        boolean bl2 = false;
        object4 = null;
        if (object3 != null && (n8 = object3.isEmpty()) == 0) {
            int n9;
            Object object6;
            Object object7;
            block10: {
                object7 = lg.a.a;
                object6 = this.getTAG();
                int n10 = 4;
                String string2 = "checkHasNext \u662f\u5267\u96c6\uff0c\u5224\u65ad\u4e0b\u4e00\u96c6\u8fd8\u662f\u5b8c\u6210 ";
                a$a.f((a$a)object7, (String)object6, string2, false, n10, null);
                object2 = object3.iterator();
                while (bl = object2.hasNext()) {
                    object6 = object7 = object2.next();
                    object6 = ((UGCVideo)object7).getUgcVideoId();
                    n9 = Intrinsics.c(object6, string2 = ((UGCVideoPlayInfo)object).getUgcVideoId());
                    if (n9 == 0) continue;
                    break block10;
                }
                bl = false;
                object7 = null;
            }
            object7 = (UGCVideo)object7;
            if (object7 != null) {
                n8 = ((UGCVideo)object7).videoUGCPosition() + 1;
                object3 = object3.iterator();
                while (bl = object3.hasNext()) {
                    object6 = object7 = object3.next();
                    object6 = (UGCVideo)object7;
                    n9 = ((UGCVideo)object6).videoUGCPosition();
                    if (n9 != n8) continue;
                    object5 = object7;
                    break;
                }
                if ((object5 = (UGCVideo)object5) != null) {
                    object4 = ((UGCVideo)object5).getUgcVideoId();
                    object = ((UGCVideoPlayInfo)object).getUgcVideoId();
                    boolean bl3 = Intrinsics.c(object4, object);
                    bl2 = bl3 ^ true;
                }
            }
        }
        return bl2;
    }

    private final void j1() {
        Object object;
        int n8;
        Object object2 = (UGCVideoPlayInfo)this.m1().L().f();
        UGCVideoDetailViewModel uGCVideoDetailViewModel = null;
        if (object2 != null) {
            n8 = this.i1((UGCVideoPlayInfo)object2);
        } else {
            n8 = 0;
            object = null;
        }
        if (n8 != 0) {
            int n9;
            Object object3 = lg.a.a;
            Object object4 = this.getTAG();
            int n10 = 4;
            String string2 = null;
            Object object5 = "checkPlayNextOrReplay \u662f\u5267\u96c6\uff0c\u5224\u65ad\u4e0b\u4e00\u96c6\u8fd8\u662f\u5b8c\u6210 ";
            int n11 = 0;
            Object object6 = null;
            a$a.f((a$a)object3, (String)object4, (String)object5, false, n10, null);
            object = (i)this.getMViewBinding();
            object3 = null;
            if (object != null && (object = ((i)object).n) != null && (object = ((UGCVideoDetailPlayListView)object).getPlayListData()) != null) {
                object = (Iterable)object;
                object4 = new ArrayList();
                object = object.iterator();
                while ((n9 = object.hasNext()) != 0) {
                    object5 = (i1)object.next();
                    n11 = object5 instanceof UGCVideo;
                    if (n11 != 0) {
                        object5 = (UGCVideo)object5;
                    } else {
                        n9 = 0;
                        object5 = null;
                    }
                    if (object5 == null) continue;
                    object4.add(object5);
                }
            } else {
                object4 = null;
            }
            n8 = 1;
            if (object4 != null && (n9 = object4.isEmpty()) == 0) {
                n9 = 0;
                object5 = null;
            } else {
                n9 = n8;
            }
            if (n9 == 0) {
                block19: {
                    object6 = lg.a.a;
                    Object object7 = this.getTAG();
                    int n12 = 4;
                    string2 = "checkHasNext \u662f\u5267\u96c6\uff0c\u5224\u65ad\u4e0b\u4e00\u96c6\u8fd8\u662f\u5b8c\u6210 ";
                    a$a.f((a$a)object6, (String)object7, string2, false, n12, null);
                    object5 = object4.iterator();
                    while ((n11 = object5.hasNext()) != 0) {
                        object7 = object6 = object5.next();
                        object7 = ((UGCVideo)object6).getUgcVideoId();
                        Intrinsics.e(object2);
                        string2 = ((UGCVideoPlayInfo)object2).getUgcVideoId();
                        n10 = Intrinsics.c(object7, string2) ? 1 : 0;
                        if (n10 == 0) continue;
                        break block19;
                    }
                    n11 = 0;
                    object6 = null;
                }
                object6 = (UGCVideo)object6;
                if (object6 != null) {
                    int n13 = ((UGCVideo)object6).videoUGCPosition() + n8;
                    object4 = object4.iterator();
                    while ((n9 = (int)(object4.hasNext() ? 1 : 0)) != 0) {
                        object6 = object5 = object4.next();
                        object6 = (UGCVideo)object5;
                        n11 = ((UGCVideo)object6).videoUGCPosition();
                        if (n11 == n13) {
                            n11 = n8;
                        } else {
                            n11 = 0;
                            object6 = null;
                        }
                        if (n11 == 0) continue;
                        object3 = object5;
                        break;
                    }
                    if ((object3 = (UGCVideo)object3) != null && (object2 = ((UGCVideo)object3).getUgcVideoId()) != null) {
                        uGCVideoDetailViewModel = this.m1();
                        object = this.p;
                        uGCVideoDetailViewModel.c0((String)object2, (String)object);
                    }
                }
            }
        } else {
            a$a a$a = lg.a.a;
            String string3 = this.getTAG();
            int n14 = 4;
            Object var8_12 = null;
            String string4 = "checkPlayInfo \u6ca1\u6709\u4e0b\u4e00\u96c6";
            boolean bl = false;
            Object var11_18 = null;
            a$a.f(a$a, string3, string4, false, n14, null);
            object2 = this.y0();
            if (object2 != null) {
                object2.showReplay();
            }
        }
    }

    private static final void k1(UGCVideoDetailFragment uGCVideoDetailFragment, UGCVideo object) {
        Object object2 = lg.a.a;
        Object object3 = uGCVideoDetailFragment.getTAG();
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append("detailObserver: ");
        ((StringBuilder)object4).append(object);
        object4 = ((StringBuilder)object4).toString();
        int n8 = 4;
        Object object5 = null;
        a$a.f((a$a)object2, (String)object3, (String)object4, false, n8, null);
        if (object != null) {
            int n9;
            boolean bl;
            object2 = ((UGCVideo)object).getUgcVideoId();
            object3 = uGCVideoDetailFragment.w;
            if (object3 != null && !(bl = Intrinsics.c(object3, object2)) && object2 != null) {
                bl = true;
            } else {
                bl = false;
                object3 = null;
            }
            if (bl && (object4 = uGCVideoDetailFragment.u) != null) {
                uGCVideoDetailFragment.w1((UGCVideo)object4);
            }
            uGCVideoDetailFragment.l0();
            uGCVideoDetailFragment.u = object;
            uGCVideoDetailFragment.T0((String)object2);
            object4 = uGCVideoDetailFragment.m1().D();
            object5 = uGCVideoDetailFragment.D0();
            ((b0)object4).q(object5);
            object4 = uGCVideoDetailFragment.p;
            object5 = null;
            if (object4 == null || (n9 = object4.length()) == 0) {
                object4 = ((UGCVideo)object).getBelongToCollection();
                if (object4 != null) {
                    object4 = ((UGCVideoBelongToCollection)object4).getCollectionId();
                } else {
                    n9 = 0;
                    object4 = null;
                }
                uGCVideoDetailFragment.p = object4;
                object4 = uGCVideoDetailFragment.m1().B();
                String string2 = uGCVideoDetailFragment.p;
                ((b0)object4).q(string2);
            }
            object4 = ((UGCVideo)object).getCategory();
            uGCVideoDetailFragment.K0((String)object4);
            uGCVideoDetailFragment.r1();
            uGCVideoDetailFragment.D1((UGCVideo)object);
            uGCVideoDetailFragment.showContentView();
            if (bl) {
                object3 = uGCVideoDetailFragment.w;
                uGCVideoDetailFragment.Q0((String)object3);
                object3 = uGCVideoDetailFragment.C0();
                uGCVideoDetailFragment.R0((String)object3);
                object3 = UUID.randomUUID().toString();
                object4 = "toString(...)";
                Intrinsics.g(object3, (String)object4);
                uGCVideoDetailFragment.S0((String)object3);
            }
            uGCVideoDetailFragment.E1((UGCVideo)object);
            object3 = uGCVideoDetailFragment.getActivity();
            n9 = object3 instanceof UGCVideoDetailActivity;
            if (n9 != 0) {
                object5 = object3;
                object5 = (UGCVideoDetailActivity)object3;
            }
            if (object5 != null) {
                object = ((UGCVideo)object).getCategory();
                ((UGCVideoDetailActivity)object5).O0((String)object);
            }
            uGCVideoDetailFragment.w = object2;
        } else {
            object = "\u89c6\u9891\u4fe1\u606f\u4e3a\u7a7a";
            uGCVideoDetailFragment.x1((String)object);
        }
    }

    private final void l1() {
        fo.a a9 = this.y0();
        if (a9 != null) {
            a9.removeNoNetError();
        }
        this.v = false;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void loadData() {
        boolean bl;
        Object object = this.D0();
        Object object2 = null;
        if (object != null) {
            bl = StringsKt.q0((CharSequence)object);
            if (bl) {
                object = null;
            }
            if (object != null) {
                object2 = this.m1();
                String string2 = this.p;
                ((UGCVideoDetailViewModel)object2).c0((String)object, string2);
                return;
            }
        }
        if ((object = this.q) != null) {
            bl = StringsKt.q0((CharSequence)object);
            if (!bl) {
                object2 = object;
            }
            if (object2 != null) {
                object = this.m1();
                ((UGCVideoDetailViewModel)object).d0((String)object2);
                return;
            }
        }
        object = "\u89c6\u9891ID\u4e0d\u80fd\u4e3a\u7a7a";
        this.x1((String)object);
    }

    private final UGCVideoDetailViewModel m1() {
        return (UGCVideoDetailViewModel)this.n.getValue();
    }

    private static final void n1(UGCVideoDetailFragment uGCVideoDetailFragment, View view) {
        uGCVideoDetailFragment.requireActivity().finish();
    }

    private final List o1(List object) {
        ArrayList<go.c> arrayList = new ArrayList<go.c>();
        if (object != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                go.c c9;
                Object object2 = (UGCVideoPlayStream)object.next();
                Object object3 = UGCVideoFloatManager.b;
                Object object4 = ((UGCVideoPlayStream)object2).getFormat();
                object4 = ((UGCVideoFloatManager)object3).i((String)object4);
                String string2 = ((UGCVideoPlayStream)object2).getId();
                String string3 = ((UGCVideoPlayStream)object2).getUrl();
                String string4 = ((UGCVideoPlayStream)object2).getResolutions();
                String string5 = ((UGCVideoPlayStream)object2).getSize();
                String string6 = ((UGCVideoPlayStream)object2).getDuration();
                String string7 = ((UGCVideoPlayStream)object2).getSignCookie();
                int n8 = 128;
                object3 = c9;
                c9 = new go.c((PlayMimeType)((Object)object4), string2, string3, string4, string5, string6, string7, null, n8, null);
                object2 = ((UGCVideoPlayStream)object2).getIdType();
                c9.l((String)object2);
                arrayList.add(c9);
            }
        }
        return arrayList;
    }

    private final void p1(UGCVideoPlayInfo uGCVideoPlayInfo) {
        Object object = this.u;
        if (object == null) {
            a$a a$a = lg.a.a;
            String string2 = this.getTAG();
            a$a.f(a$a, string2, "handlePlayInfo, ugcVideo is null", false, 4, null);
            return;
        }
        object = this.y0();
        if (object != null) {
            boolean bl = this.i1(uGCVideoPlayInfo);
            object.hasNextEpisode(bl);
        }
        this.v1(uGCVideoPlayInfo);
    }

    private static final void q1(UGCVideoDetailFragment uGCVideoDetailFragment, UGCVideoDetailPlayBean object) {
        boolean bl;
        Object object2 = lg.a.a;
        String string2 = uGCVideoDetailFragment.getTAG();
        boolean bl2 = uGCVideoDetailFragment.t;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("historyObserver: ");
        stringBuilder.append(object);
        String string3 = ", withoutHistory=";
        stringBuilder.append(string3);
        stringBuilder.append(bl2);
        String string4 = stringBuilder.toString();
        int n8 = 4;
        stringBuilder = null;
        a$a.f((a$a)object2, string2, string4, false, n8, null);
        if (object != null && !(bl = uGCVideoDetailFragment.t)) {
            object = ((UGCVideoDetailPlayBean)object).getUgcVideoId();
            uGCVideoDetailFragment.T0((String)object);
            object = uGCVideoDetailFragment.m1().D();
            object2 = uGCVideoDetailFragment.D0();
            ((b0)object).q(object2);
        }
        uGCVideoDetailFragment.loadData();
    }

    private final void r1() {
        com.transsion.ugcvideodetail.hepler.e e9;
        UGCVideoDetailViewModel uGCVideoDetailViewModel = this.m1();
        UGCVideo uGCVideo = this.u;
        Object object = (i)this.getMViewBinding();
        Object object2 = object != null ? (object = ((i)object).l) : null;
        object = (i)this.getMViewBinding();
        Object object3 = object != null ? (object = ((i)object).s) : null;
        String string2 = this.x0();
        UGCVideoPlayFrom uGCVideoPlayFrom = UGCVideoPlayFrom.ON_LINE_VIDEO;
        String string3 = this.r;
        int n8 = this.s;
        object = (i)this.getMViewBinding();
        Object object4 = object != null ? (object = ((i)object).c) : null;
        object = e9;
        e9 = new com.transsion.ugcvideodetail.hepler.e(this, uGCVideoDetailViewModel, uGCVideo, null, (MagicIndicator)object2, (ViewPager2)object3, string2, uGCVideoPlayFrom, string3, n8, (AppBarLayout)object4);
        this.N0(e9);
    }

    private static final Unit s1(UGCVideoDetailFragment object, UGCVideoDetailViewModel$b object2) {
        block6: {
            Object object3;
            Object object4;
            Object object5;
            String string2;
            block8: {
                boolean bl;
                block7: {
                    if (object2 == null) break block6;
                    string2 = ((UGCVideoDetailViewModel$b)object2).a();
                    object2 = ((UGCVideoDetailViewModel$b)object2).b();
                    object5 = (i)((PageStatusFragment)object).getMViewBinding();
                    object5 = object5 != null ? ((i)object5).n : null;
                    if (object5 == null || (object4 = ((UGCVideoDetailPlayListView)object5).getPlayListData()) == null) {
                        object4 = CollectionsKt.l();
                    }
                    if (!(bl = (object4 = (Iterable)object4) instanceof Collection)) break block7;
                    object3 = object4;
                    object3 = (Collection)object4;
                    bl = object3.isEmpty();
                    if (bl) break block8;
                }
                object4 = ((Iterable)object4).iterator();
                while (bl = object4.hasNext()) {
                    object3 = ((i1)object4.next()).videoUGCId();
                    bl = Intrinsics.c(object3, string2);
                    if (!bl) continue;
                    a$a a$a = lg.a.a;
                    String string3 = ((UGCVideoDetailFragment)object).getTAG();
                    object = new StringBuilder();
                    ((StringBuilder)object).append("replacePlayListDataLiveData: Video ");
                    ((StringBuilder)object).append(string2);
                    ((StringBuilder)object).append(" already exists in detail play list, skipping replace");
                    String string4 = ((StringBuilder)object).toString();
                    a$a.f(a$a, string3, string4, false, 4, null);
                    return Unit.a;
                }
            }
            object4 = lg.a.a;
            object3 = ((UGCVideoDetailFragment)object).getTAG();
            int n8 = object2.size();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("replacePlayListDataLiveData: Received ");
            charSequence.append(n8);
            object = " items to replace play list for video ";
            charSequence.append((String)object);
            charSequence.append(string2);
            charSequence = charSequence.toString();
            int n9 = 4;
            Object var8_10 = null;
            a$a.f((a$a)object4, (String)object3, (String)charSequence, false, n9, null);
            if (object5 != null) {
                ((UGCVideoDetailPlayListView)object5).replacePlayListData((List)object2);
            }
        }
        return Unit.a;
    }

    private static final Unit t1(UGCVideoDetailFragment uGCVideoDetailFragment, UGCVideoList uGCVideoList) {
        uGCVideoDetailFragment.C1();
        return Unit.a;
    }

    private static final void u1(UGCVideoDetailFragment uGCVideoDetailFragment, UGCVideoPlayInfo object) {
        boolean bl;
        a$a a$a = lg.a.a;
        String string2 = uGCVideoDetailFragment.getTAG();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("playInfoObserver: ");
        charSequence.append(object);
        charSequence = charSequence.toString();
        int n8 = 4;
        a$a.f(a$a, string2, (String)charSequence, false, n8, null);
        if (object != null) {
            uGCVideoDetailFragment.p1((UGCVideoPlayInfo)object);
        }
        if (object == null && !(bl = ((m)(object = m.a)).e())) {
            uGCVideoDetailFragment.A1();
        } else {
            uGCVideoDetailFragment.l1();
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void v1(UGCVideoPlayInfo var1_1) {
        block11: {
            var2_2 = this;
            var3_3 = this.u;
            var4_4 = 1;
            if (var3_3 != null && (var5_5 = var3_3.isFamilyModeIntercept()) == var4_4) {
                return;
            }
            if (var1_1 == null || (var5_5 = (var3_3 = var1_1.getResources()).isEmpty()) != 0) break block11;
            var3_3 = (UGCVideoDetailPlayBean)this.m1().J().f();
            var6_6 = var2_2.t;
            var7_7 = null;
            var8_9 = 0L;
            if (var6_6) ** GOTO lbl-1000
            if (var3_3 != null) {
                var10_10 = var3_3.getUgcVideoId();
            } else {
                var6_6 = false;
                var10_10 = null;
            }
            var11_12 = var1_1.getUgcVideoId();
            var6_6 = Intrinsics.c(var10_10, var11_12);
            if (var6_6 && var3_3 != null) {
                var14_14 = var12_13 = var3_3.getProgress();
            } else lbl-1000:
            // 2 sources

            {
                var14_14 = var8_9;
            }
            var3_3 = UGCVideoFloatManager.b;
            var10_10 = (UGCVideoPlayStream)CollectionsKt.k0(var1_1.getResources());
            var11_12 = "";
            if (var10_10 == null || (var10_10 = var10_10.getFormat()) == null) {
                var10_10 = var11_12;
            }
            var16_15 = var3_3.i((String)var10_10);
            var3_3 = lg.a.a;
            var10_10 = this.getTAG();
            var17_16 = var1_1.getUgcVideoId();
            var18_17 = var2_2.u;
            if (var18_17 != null) {
                var7_7 = var18_17.getUgcVideoId();
            }
            var19_18 = var2_2.t;
            var20_19 /* !! */  = new StringBuilder();
            var21_20 = "playVideo  playInfo:";
            var20_19 /* !! */ .append(var21_20);
            var20_19 /* !! */ .append(var17_16);
            var17_16 = "  ugcVideo:";
            var20_19 /* !! */ .append(var17_16);
            var20_19 /* !! */ .append(var7_7);
            var20_19 /* !! */ .append(", historyProgress:");
            var20_19 /* !! */ .append(var14_14);
            var20_19 /* !! */ .append(", withoutHistory:");
            var20_19 /* !! */ .append(var19_18);
            var7_7 = var20_19 /* !! */ .toString();
            var3_3.c((String)var10_10, var7_7, (boolean)var4_4);
            var3_3 = var2_2.u;
            if (var3_3 != null) {
                var22_21 = var3_3.getTitle();
                var23_22 = var22_21 == null ? var11_12 : var22_21;
                var24_23 = var3_3.getTitle();
                var22_21 = this.v0();
                var25_24 = var22_21 == null ? var11_12 : var22_21;
                var26_25 = this.x0();
                var22_21 = var1_1.getResources();
                var27_26 = var2_2.o1((List)var22_21);
                var22_21 = var3_3.getCover();
                var28_27 = var22_21 != null && (var22_21 = var22_21.getUrl()) != null ? var22_21 : var11_12;
                var22_21 = var3_3.getCover();
                var29_28 = var22_21 != null && (var22_21 = var22_21.getThumbnail()) != null ? var22_21 : var11_12;
                var22_21 = var3_3.getCover();
                var30_29 = var22_21 != null && (var22_21 = var22_21.getAverageHueLight()) != null ? var22_21 : var11_12;
                var22_21 = var3_3.getDuration();
                if (var22_21 != null) {
                    var8_9 = var22_21.longValue();
                }
                var4_4 = (int)var8_9;
                var31_30 = var3_3.getOps();
                var32_31 = var3_3.getTitle();
                var18_17 = var22_21;
                var33_32 = 49152;
                var20_19 /* !! */  = "";
                var21_20 = null;
                var22_21 = new go.a((String)var20_19 /* !! */ , var16_15, var14_14, 0, 0, (String)var23_22, var24_23, (String)var25_24, var26_25, var27_26, (String)var28_27, (String)var29_28, (String)var30_29, var4_4, null, false, var32_31, var31_30, var33_32, null);
                var22_21.B((UGCVideo)var3_3);
                this.B1();
                var3_3 = this.y0();
                if (var3_3 != null) {
                    var10_10 = this.z0();
                    var7_7 = this.C0();
                    var34_33 = this.A0();
                    var3_3.updateReportId((String)var10_10, var7_7, var34_33);
                }
                if ((var3_3 = this.y0()) != null) {
                    var3_3.setDataSource((go.a)var22_21);
                }
            }
            return;
        }
        var10_11 = lg.a.a;
        var7_8 = this.getTAG();
        a$a.l(var10_11, var7_8, "\u7a7a\u8fd4\u56de", false, 4, null);
    }

    private final void w1(UGCVideo object) {
        if (object == null) {
            return;
        }
        a$a a$a = lg.a.a;
        String string2 = this.getTAG();
        object = ((UGCVideo)object).getUgcVideoId();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("reportVideoSwitch: previousVideo=");
        charSequence.append((String)object);
        charSequence = charSequence.toString();
        a$a.f(a$a, string2, (String)charSequence, false, 4, null);
        this.logPause();
        this.logResume();
    }

    private final void x1(String object) {
        a$a a$a = lg.a.a;
        String string2 = this.getTAG();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("showErrorView: ");
        charSequence.append((String)object);
        charSequence = charSequence.toString();
        int n8 = 4;
        a$a.l(a$a, string2, (String)charSequence, false, n8, null);
        object = m.a;
        boolean bl = ((m)object).e();
        a$a = null;
        int n9 = 1;
        charSequence = null;
        if (!bl) {
            PageStatusFragment.showNoNetworkView$default(this, false, n9, null);
        } else {
            PageStatusFragment.showEmptyView$default(this, false, n9, null);
        }
    }

    private static final void y1(FragmentActivity fragmentActivity, a a9, FloatActionType floatActionType, UGCVideoDetailFragment object) {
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

    private static final Unit z1(UGCVideoDetailFragment object, FragmentActivity fragmentActivity, boolean bl) {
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

    protected String B0() {
        return this.q;
    }

    protected void F0() {
        Object object = (i)this.getMViewBinding();
        if (object != null && (object = ((i)object).e) != null) {
            c.k((View)object);
        }
        if ((object = (i)this.getMViewBinding()) != null && (object = ((i)object).k) != null) {
            c.g((View)object);
        }
        if ((object = (i)this.getMViewBinding()) != null && (object = ((i)object).e) != null) {
            ((UGCVideoDetailInfoView)object).setParentFragment(this);
        }
        if ((object = (i)this.getMViewBinding()) != null && (object = ((i)object).e) != null) {
            String string2 = this.x0();
            ((UGCVideoDetailInfoView)object).setPageName(string2);
        }
    }

    protected void H0() {
        Object object = (i)this.getMViewBinding();
        if (object != null && (object = ((i)object).n) != null) {
            UGCVideoPlayFrom uGCVideoPlayFrom = UGCVideoPlayFrom.ON_LINE_VIDEO;
            ((UGCVideoDetailPlayListView)object).setParentFragment(this, uGCVideoPlayFrom);
        }
    }

    protected boolean V0(FloatActionType floatActionType) {
        UGCVideoDetailFragment uGCVideoDetailFragment = this;
        Enum enum_ = floatActionType;
        Intrinsics.h((Object)floatActionType, "actionType");
        Object object = this.u;
        if (object == null || (object = ((UGCVideo)object).getCategory()) == null) {
            object = UGCVideoType.MOVIE.getValue();
        }
        Object object2 = UGCVideoType.MUSIC.getValue();
        int n8 = Intrinsics.c(object, object2);
        boolean bl = false;
        object2 = null;
        if (n8 != 0) {
            a$a.f(lg.a.a, "VideoFloat", "showFloat2Window----music return", false, 4, null);
            return false;
        }
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity != null && (n8 = fragmentActivity.isDestroyed()) == 0 && (n8 = fragmentActivity.isFinishing()) == 0) {
            Object object3;
            Object object4;
            int n9;
            object = FloatActionType.ICON;
            boolean bl2 = true;
            if (enum_ != object && (n9 = ((MMKV)(object4 = b.a.b())).getBoolean((String)(object3 = "k_pip_enable"), bl2)) == 0) {
                lg.a.a.c("VideoFloat", "\u8bbe\u7f6e\u9875pip\u5f00\u5173\u88ab\u5173\u95ed\u4e86", bl2);
                return false;
            }
            a a9 = this.u0();
            if (a9 != null) {
                boolean bl3;
                object4 = "VideoFloat-pip";
                if (enum_ != object && !(bl3 = (object3 = a9.f()).isPlaying())) {
                    lg.a.a.c((String)object4, "stream \u89c6\u9891\u6682\u505c\uff0c\u65e0\u9700\u89e6\u53d1\u753b\u4e2d\u753b", bl2);
                    return false;
                }
                object3 = e.a;
                Object object5 = ((e$a)object3).b();
                boolean bl4 = object5.c();
                if (bl4) {
                    object = this.y0();
                    if (object != null) {
                        object.hideBottomController(bl2);
                    }
                    object = lg.a.a;
                    object5 = "stream \u5f53\u524d\u53ef\u7528\u753b\u4e2d\u753b\uff0c\u4f7f\u7528\u753b\u4e2d\u753b\u64ad\u653e";
                    ((a$a)object).c((String)object4, (String)object5, bl2);
                    n8 = Build.VERSION.SDK_INT;
                    n9 = 31;
                    if (n8 >= n9 && enum_ == (object = FloatActionType.HOME)) {
                        object = (i)this.getMViewBinding();
                        if (object != null && (object = ((i)object).b()) != null) {
                            object2 = new u0(fragmentActivity, a9, (FloatActionType)enum_, uGCVideoDetailFragment);
                            long l8 = 1000L;
                            ((View)object).postDelayed((Runnable)object2, l8);
                        }
                    } else {
                        object = ((e$a)object3).b();
                        object4 = this.t0();
                        if (object4 == (object3 = LongVodUiType.LAND)) {
                            bl = bl2;
                        }
                        object.k(fragmentActivity, a9, (FloatActionType)enum_, bl);
                    }
                    return bl2;
                }
                object4 = lg.a.a;
                object3 = new StringBuilder();
                ((StringBuilder)object3).append("checkShowFloatView----actionType:");
                ((StringBuilder)object3).append(enum_);
                object5 = ((StringBuilder)object3).toString();
                int n10 = 4;
                object3 = "VideoFloat";
                a$a.f((a$a)object4, (String)object3, (String)object5, false, n10, null);
                object4 = ox.b.a;
                ox.b b9 = ((b$a)object4).c();
                boolean bl5 = enum_ == object ? bl2 : false;
                enum_ = this.t0();
                object = LongVodUiType.LAND;
                boolean bl6 = enum_ == object ? bl2 : false;
                v0 v02 = new v0(uGCVideoDetailFragment, fragmentActivity);
                UGCVideoDetailFragment$c uGCVideoDetailFragment$c = new UGCVideoDetailFragment$c();
                b9.g(fragmentActivity, a9, bl5, bl6, v02, uGCVideoDetailFragment$c);
            }
        }
        return false;
    }

    public View getEmptyView(boolean bl) {
        View view = super.getEmptyView(bl);
        yr.b.a(view);
        return view;
    }

    public View getLoadingView() {
        Object object = LayoutInflater.from(this.requireContext());
        int n8 = R$layout.layout_ugc_video_detail_default_skeleton;
        Object object2 = this.getFlStateView();
        object = ((LayoutInflater)object).inflate(n8, (ViewGroup)object2, false);
        n8 = R$id.ivBack;
        AppCompatImageView appCompatImageView = (AppCompatImageView)((View)object).findViewById(n8);
        object2 = new r0(this);
        appCompatImageView.setOnClickListener((View.OnClickListener)object2);
        return object;
    }

    public View getNoNetworkView() {
        View view = super.getNoNetworkView();
        yr.b.a(view);
        return view;
    }

    public String getTAG() {
        return this.y;
    }

    public void initViewData() {
        super.initViewData();
        this.showLoadingView();
    }

    public void initViewModel() {
        LiveData liveData = this.m1().D();
        Object object = this.D0();
        ((b0)liveData).q(object);
        liveData = this.m1().B();
        object = this.p;
        ((b0)liveData).q(object);
        liveData = this.m1().J();
        object = this.z;
        liveData.j(this, (c0)object);
        liveData = this.m1().G();
        object = this.A;
        liveData.j(this, (c0)object);
        liveData = this.m1().L();
        object = this.B;
        liveData.j(this, (c0)object);
        liveData = this.m1().Q();
        object = new s0(this);
        UGCVideoDetailFragment$b uGCVideoDetailFragment$b = new UGCVideoDetailFragment$b((Function1)object);
        liveData.j(this, uGCVideoDetailFragment$b);
        liveData = this.m1().M();
        object = new t0(this);
        uGCVideoDetailFragment$b = new UGCVideoDetailFragment$b((Function1)object);
        liveData.j(this, uGCVideoDetailFragment$b);
    }

    public boolean isAudioShowNoNetworkLayout() {
        return true;
    }

    public void logPause() {
        super.logPause();
        long l8 = this.C;
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 != false) {
            l8 = SystemClock.elapsedRealtime();
            l9 = this.C;
            Object object = lg.a.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("UGCNormalVideoDetailFragment fb log duration:");
            charSequence.append(l8 -= l9);
            charSequence = charSequence.toString();
            String[] stringArray = new String[]{charSequence};
            int n8 = 4;
            a$a.r((a$a)object, "Report", stringArray, false, n8, null);
            object = com.transsion.baselib.report.e.a;
            Long l11 = l8;
            Context context = this.getContext();
            charSequence = "UGCNormalVideoDetailFragment";
            ((com.transsion.baselib.report.e)object).n((String)charSequence, l11, context);
        }
    }

    public void logResume() {
        long l8;
        super.logResume();
        this.C = l8 = SystemClock.elapsedRealtime();
    }

    public void onStart() {
        String string2;
        boolean bl;
        boolean bl2;
        super.onStart();
        Object object = (i)this.getMViewBinding();
        if (object != null && (object = ((i)object).e) != null && (bl2 = ((UGCVideoDetailInfoView)object).isAutoPlayShowing()) == (bl = true) && (bl2 = ((MMKV)(object = b.a.b())).getBoolean(string2 = "k_UGC_VIDEO_AUTO_PLAY", false))) {
            object = (i)this.getMViewBinding();
            if (object != null && (object = ((i)object).e) != null) {
                ((UGCVideoDetailInfoView)object).removeAutoPlay();
            }
            if ((object = this.y0()) != null) {
                object.ugcAutoPause2PlayVideo();
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    protected void q0() {
        boolean bl;
        Object object = this.D0();
        Object object2 = null;
        if (object != null) {
            bl = StringsKt.q0((CharSequence)object);
            if (bl) {
                object = null;
            }
            if (object != null) {
                object2 = this.m1();
                ((UGCVideoDetailViewModel)object2).b0((String)object);
                return;
            }
        }
        if ((object = this.q) != null) {
            bl = StringsKt.q0((CharSequence)object);
            if (!bl) {
                object2 = object;
            }
            if (object2 != null) {
                object = this.m1();
                ((UGCVideoDetailViewModel)object).d0((String)object2);
                return;
            }
        }
        object = "--\u89c6\u9891ID\u4e0d\u80fd\u4e3a\u7a7a";
        this.x1((String)object);
    }

    public void receiveArguments() {
        int n8;
        String string2;
        super.receiveArguments();
        Object object = this.getArguments();
        boolean bl = false;
        String string3 = null;
        if (object != null) {
            string2 = "id";
            object = ((BaseBundle)object).getString(string2);
        } else {
            n8 = 0;
            object = null;
        }
        this.T0((String)object);
        object = this.getArguments();
        if (object != null) {
            string2 = "collection_id";
            object = ((BaseBundle)object).getString(string2);
        } else {
            n8 = 0;
            object = null;
        }
        this.p = object;
        object = this.getArguments();
        if (object != null) {
            string2 = "subject_id";
            object = ((BaseBundle)object).getString(string2);
        } else {
            n8 = 0;
            object = null;
        }
        this.q = object;
        object = this.getArguments();
        if (object != null) {
            string2 = "ugcCategory";
            object = ((BaseBundle)object).getString(string2);
        } else {
            n8 = 0;
            object = null;
        }
        this.U0((String)object);
        object = this.getArguments();
        if (object != null) {
            string2 = "ops";
            object = ((BaseBundle)object).getString(string2);
        } else {
            n8 = 0;
            object = null;
        }
        this.o = object;
        object = this.getArguments();
        if (object != null) {
            string2 = "from_opt_id";
            object = ((BaseBundle)object).getString(string2);
        } else {
            n8 = 0;
            object = null;
        }
        this.r = object;
        object = this.getArguments();
        if (object != null) {
            string3 = ((BaseBundle)object).getString("parent_video_id");
        }
        this.Q0(string3);
        object = this.getArguments();
        bl = false;
        string3 = null;
        if (object != null) {
            string2 = "ugc_bottom_fragment_selected";
            n8 = ((BaseBundle)object).getInt(string2, 0);
        } else {
            n8 = 0;
            object = null;
        }
        this.s = n8;
        object = this.getArguments();
        if (object != null) {
            string2 = "ugc_without_history";
            bl = ((BaseBundle)object).getBoolean(string2, false);
        }
        this.t = bl;
        object = this.z0();
        super.Q0((String)object);
        object = lg.a.a;
        string3 = this.getTAG();
        string2 = this.D0();
        String string4 = this.p;
        String string5 = this.q;
        String string6 = this.o;
        String string7 = this.r;
        String string8 = this.z0();
        int n9 = this.s;
        boolean bl2 = this.t;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("receiveArguments: ugcVideoId=");
        stringBuilder.append(string2);
        stringBuilder.append(", collectionId:");
        stringBuilder.append(string4);
        stringBuilder.append(" subjectId:");
        stringBuilder.append(string5);
        stringBuilder.append(", ops=");
        stringBuilder.append(string6);
        stringBuilder.append(", fromOptId=");
        stringBuilder.append(string7);
        stringBuilder.append(", previousPageVideoId=");
        stringBuilder.append(string8);
        stringBuilder.append(", bottomFragmentSelected=");
        stringBuilder.append(n9);
        stringBuilder.append(", withoutHistory=");
        stringBuilder.append(bl2);
        string2 = stringBuilder.toString();
        ((a$a)object).c(string3, string2, true);
    }

    public void retryLoadData() {
        this.showLoadingView();
        this.loadData();
    }

    protected a u0() {
        Iterator iterator;
        Iterator iterator2;
        boolean bl;
        Object object;
        boolean bl2;
        Object object2;
        UGCVideoDetailFragment uGCVideoDetailFragment = this;
        Object object3 = (UGCVideoPlayInfo)this.m1().L().f();
        Object object4 = null;
        if (object3 == null) {
            return null;
        }
        Object object5 = (i)this.getMViewBinding();
        if (object5 != null && (object5 = ((i)object5).n) != null && (object5 = ((UGCVideoDetailPlayListView)object5).getPlayListData()) != null) {
            object5 = (Iterable)object5;
            object2 = new ArrayList();
            object5 = object5.iterator();
            while (bl2 = object5.hasNext()) {
                object = (i1)object5.next();
                bl = object instanceof UGCVideo;
                if (bl) {
                    object = (UGCVideo)object;
                } else {
                    bl2 = false;
                    object = null;
                }
                if (object == null) continue;
                object2.add(object);
            }
        } else {
            object2 = null;
        }
        if ((object5 = this.y0()) != null) {
            object5 = object5.getPlayer();
            iterator2 = object5;
        } else {
            iterator2 = null;
        }
        object5 = this.y0();
        if (object5 != null) {
            object5 = object5.getPlayerView();
            iterator = object5;
        } else {
            bl = false;
            iterator = null;
        }
        object5 = this.y0();
        object5 = object5 != null ? object5.getSubtitleView() : null;
        object = this.y0();
        Object object6 = object != null ? (object = object.getSubtitleViewGroup()) : null;
        if (iterator != null && iterator2 != null && (object = uGCVideoDetailFragment.u) != null && object5 != null) {
            ArrayList<Object> arrayList;
            String string2;
            Object object7;
            object5 = UGCVideoFloatManager.b;
            object3 = (UGCVideoPlayStream)CollectionsKt.k0(((UGCVideoPlayInfo)object3).getResources());
            object = "";
            if (object3 == null || (object3 = ((UGCVideoPlayStream)object3).getFormat()) == null) {
                object3 = object;
            }
            object3 = ((UGCVideoFloatManager)object5).i((String)object3);
            object5 = uGCVideoDetailFragment.u;
            if (object5 == null) {
                return null;
            }
            Object object8 = new Object();
            if (object2 != null) {
                boolean bl3;
                object2 = object2.iterator();
                object7 = object;
                while (bl3 = object2.hasNext()) {
                    go.a a9;
                    object7 = (UGCVideo)object2.next();
                    object7 = ((UGCVideo)object5).getTitle();
                    Object object9 = object7 == null ? object : object7;
                    object7 = this.v0();
                    Object object10 = object7 == null ? object : object7;
                    String string3 = this.x0();
                    object7 = ((UGCVideo)object5).getCover();
                    Object object11 = object7 != null && (object7 = ((Cover)object7).getUrl()) != null ? object7 : object;
                    object7 = ((UGCVideo)object5).getCover();
                    Object object12 = object7 != null && (object7 = ((Cover)object7).getThumbnail()) != null ? object7 : object;
                    object7 = ((UGCVideo)object5).getCover();
                    Object object13 = object7 != null && (object7 = ((Cover)object7).getAverageHueLight()) != null ? object7 : object;
                    object7 = ((UGCVideo)object5).getDuration();
                    long l8 = object7 != null ? (Long)object7 : 0L;
                    int n8 = (int)l8;
                    String string4 = ((UGCVideo)object5).getOps();
                    String string5 = ((UGCVideo)object5).getTitle();
                    object7 = a9;
                    int n9 = 49728;
                    long l9 = 0L;
                    string2 = null;
                    object4 = a9;
                    a9 = null;
                    ArrayList<Object> arrayList2 = object8;
                    object8 = object3;
                    ((go.a)object7)("", (PlayMimeType)((Object)object3), l9, 0, 0, (String)object9, null, (String)object10, string3, null, (String)object11, (String)object12, (String)object13, n8, null, false, string5, string4, n9, null);
                    object7 = io.a.a.a((go.a)object4);
                    ((go.a)object4).B((UGCVideo)object5);
                    arrayList = arrayList2;
                    arrayList2.add(object4);
                    object8 = arrayList2;
                    object4 = null;
                }
                arrayList = object8;
                object4 = object7;
            } else {
                arrayList = object8;
                object4 = object;
            }
            object5 = lg.a.a;
            object2 = uGCVideoDetailFragment.u;
            object2 = object2 != null ? ((UGCVideo)object2).getTitle() : null;
            object = new StringBuilder();
            ((StringBuilder)object).append("stream-----showFloat, title:");
            ((StringBuilder)object).append((String)object2);
            object2 = ((StringBuilder)object).toString();
            bl2 = true;
            object7 = "VideoFloat";
            ((a$a)object5).c((String)object7, (String)object2, bl2);
            UGCVideoFloatManager.b.u(arrayList);
            object5 = this.y0();
            object5 = object5 != null ? object5.getPlayingStream() : null;
            object7 = FloatPlayType.STREAM;
            Object object14 = object5 != null ? (object5 = ((go.c)object5).e()) : null;
            string2 = this.x0();
            arrayList = "";
            object8 = null;
            object = object2;
            object2 = new a((ORPlayerView)((Object)iterator), (g)((Object)iterator2), (ViewGroup)object6, (FloatPlayType)((Object)object7), (String)((Object)arrayList), 0, 0, (String)object14, string2);
            ((a)object2).I((PlayMimeType)((Object)object3));
            ((a)object2).C((String)object4);
            object3 = uGCVideoDetailFragment.o;
            object4 = object3 == null ? ((object3 = uGCVideoDetailFragment.u) != null ? ((UGCVideo)object3).getOps() : null) : object3;
            ((a)object2).A((String)object4);
            object3 = uGCVideoDetailFragment.u;
            ((a)object2).L((UGCVideo)object3);
            object3 = this.v0();
            ((a)object2).B((String)object3);
            return object2;
        }
        object3 = null;
        return null;
    }

    public String w0() {
        return this.o;
    }

    public String x0() {
        return this.x;
    }
}

