/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.core.content.b;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.music.MusicLikedDbBean;
import com.transsion.baseui.music.MusicFloatManager;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.PreVideoAddress;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsion.player.enum.PlayMimeType;
import com.transsion.player.longvideo.constants.LongVodPageType;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.videodetail.R$drawable;
import com.transsion.videodetail.R$string;
import com.transsion.videodetail.music.bean.MusicLikedMultiItemEntity;
import com.transsion.videodetail.music.bean.MusicLikedUITypeEnum;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel;
import com.transsion.videodetail.music.ui.BaseMusicLikedFragment;
import com.transsion.videodetail.music.ui.MusicTabLikedFragment$a;
import com.transsion.videodetail.music.ui.MusicTabLikedFragment$b;
import com.transsion.videodetail.music.ui.MusicTabLikedFragment$playDownloadMusic$1;
import com.transsion.videodetail.music.ui.MusicTabLikedFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.videodetail.music.ui.MusicTabLikedFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.videodetail.music.ui.f0;
import com.transsion.videodetail.music.ui.g0;
import com.transsion.videodetail.music.ui.h0;
import com.transsion.videodetail.music.ui.i0;
import com.transsion.videodetail.music.ui.j0;
import com.transsion.videodetail.music.ui.k0;
import com.transsion.videodetail.music.ui.l0;
import com.transsion.videodetail.music.widget.MusicLikedListEmptyView;
import fo.a$a;
import java.util.ArrayList;
import java.util.List;
import jx.e;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.i;
import kx.a;
import lj.c;
import nh.m;
import uh.b$a;

public final class MusicTabLikedFragment
extends BaseMusicLikedFragment {
    private Function0 d;
    private final Lazy e;
    private fo.a f;
    private final Lazy g;

    public MusicTabLikedFragment() {
        Object object = Reflection.b(MovieDetailViewModel.class);
        MusicTabLikedFragment$special$$inlined$activityViewModels$default$1 musicTabLikedFragment$special$$inlined$activityViewModels$default$1 = new MusicTabLikedFragment$special$$inlined$activityViewModels$default$1(this);
        MusicTabLikedFragment$special$$inlined$activityViewModels$default$2 musicTabLikedFragment$special$$inlined$activityViewModels$default$2 = new MusicTabLikedFragment$special$$inlined$activityViewModels$default$2(this);
        this.e = object = FragmentViewModelLazyKt.a(this, (KClass)object, musicTabLikedFragment$special$$inlined$activityViewModels$default$1, musicTabLikedFragment$special$$inlined$activityViewModels$default$2);
        object = new g0();
        this.g = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ Unit M0(MusicTabLikedFragment musicTabLikedFragment, Subject subject, String string2) {
        return MusicTabLikedFragment.o1(musicTabLikedFragment, subject, string2);
    }

    public static /* synthetic */ Unit N0(MusicTabLikedFragment musicTabLikedFragment, Pair pair) {
        return MusicTabLikedFragment.c1(musicTabLikedFragment, pair);
    }

    public static /* synthetic */ c O0() {
        return MusicTabLikedFragment.V0();
    }

    public static /* synthetic */ Unit P0(MusicTabLikedFragment musicTabLikedFragment, String string2, String string3) {
        return MusicTabLikedFragment.g1(musicTabLikedFragment, string2, string3);
    }

    public static /* synthetic */ void Q0(MusicTabLikedFragment musicTabLikedFragment, View view) {
        MusicTabLikedFragment.b1(musicTabLikedFragment, view);
    }

    public static /* synthetic */ Unit R0(MusicTabLikedFragment musicTabLikedFragment, MediaItem mediaItem, String string2) {
        return MusicTabLikedFragment.e1(musicTabLikedFragment, mediaItem, string2);
    }

    public static /* synthetic */ void S0(MusicTabLikedFragment musicTabLikedFragment, View view) {
        MusicTabLikedFragment.a1(musicTabLikedFragment, view);
    }

    public static final /* synthetic */ c T0(MusicTabLikedFragment musicTabLikedFragment) {
        return musicTabLikedFragment.W0();
    }

    public static final /* synthetic */ void U0(MusicTabLikedFragment musicTabLikedFragment, DownloadBean downloadBean) {
        musicTabLikedFragment.j1(downloadBean);
    }

    private static final c V0() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).p1();
    }

    private final c W0() {
        return (c)this.g.getValue();
    }

    private final MovieDetailViewModel X0() {
        return (MovieDetailViewModel)this.e.getValue();
    }

    private final List Y0(DownloadBean object) {
        go.c c9;
        ArrayList<go.c> arrayList = new ArrayList<go.c>();
        PlayMimeType playMimeType = PlayMimeType.DEFAULT;
        Object object2 = ((DownloadBean)object).getResourceId();
        String string2 = "";
        Object object3 = object2 == null ? string2 : object2;
        object2 = ((DownloadBean)object).getPath();
        Object object4 = object2 == null ? string2 : object2;
        object2 = ((DownloadBean)object).getSize();
        Object object5 = object2 != null && (object2 = ((Long)object2).toString()) != null ? object2 : string2;
        object = ((DownloadBean)object).getDuration();
        Object object6 = object != null && (object = ((Long)object).toString()) != null ? object : string2;
        object2 = c9;
        string2 = object3;
        object3 = object4;
        object4 = "";
        c9 = new go.c(playMimeType, string2, (String)object3, (String)object4, (String)object5, (String)object6, "", null, 128, null);
        arrayList.add(c9);
        return arrayList;
    }

    private final List Z0(Trailer object) {
        go.c c9;
        ArrayList<go.c> arrayList = new ArrayList<go.c>();
        PlayMimeType playMimeType = PlayMimeType.DEFAULT;
        Object object2 = ((Trailer)object).getVideoAddress();
        Object object3 = "";
        Object object4 = object2 != null && (object2 = ((PreVideoAddress)object2).getVideoId()) != null ? object2 : object3;
        object2 = ((Trailer)object).getVideoAddress();
        Object object5 = object2 != null && (object2 = ((PreVideoAddress)object2).getUrl()) != null ? object2 : object3;
        object2 = ((Trailer)object).getVideoAddress();
        Object object6 = object2 != null && (object2 = ((PreVideoAddress)object2).getSize()) != null && (object2 = ((Long)object2).toString()) != null ? object2 : object3;
        object = ((Trailer)object).getVideoAddress();
        Object object7 = object != null && (object = ((PreVideoAddress)object).getDuration()) != null && (object = ((Integer)object).toString()) != null ? object : object3;
        object2 = c9;
        object3 = object4;
        object4 = object5;
        object5 = "";
        c9 = new go.c(playMimeType, (String)object3, (String)object4, (String)object5, (String)object6, (String)object7, "", null, 128, null);
        arrayList.add(c9);
        return arrayList;
    }

    private static final void a1(MusicTabLikedFragment object, View view) {
        object = ((MusicTabLikedFragment)object).d;
        if (object != null) {
            object = (Unit)object.invoke();
        }
    }

    private static final void b1(MusicTabLikedFragment musicTabLikedFragment, View view) {
        musicTabLikedFragment.d1();
    }

    private static final Unit c1(MusicTabLikedFragment musicTabLikedFragment, Pair serializable) {
        a a9 = a.a;
        String string2 = musicTabLikedFragment.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> initViewModel() --> showPlayer(it.second)");
        string2 = stringBuilder.toString();
        a9.a(string2);
        serializable = (Subject)serializable.getSecond();
        if (serializable != null) {
            musicTabLikedFragment.p1((Subject)serializable);
            musicTabLikedFragment.n1((Subject)serializable);
        }
        return Unit.a;
    }

    private final void d1() {
        boolean bl;
        boolean bl2;
        Object object = ko.l0.a.h();
        Object object2 = null;
        String string2 = null;
        if (object != null && (bl2 = object.isPlaying()) == (bl = true)) {
            object = a.a;
            Object object3 = this.getClassTag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object3);
            stringBuilder.append(" --> onPlayAllClick() --> \u82e5\u5df2\u5728\u64ad\u653e\u5f53\u524d\u5217\u8868 --> \u6253\u5f00\u8be6\u60c5\u9875");
            object3 = stringBuilder.toString();
            ((a)object).a((String)object3);
            object = this.o0();
            if (object == null) {
                object = this.r0();
            }
            if (object != null && (object3 = ((MusicLikedMultiItemEntity)object).getMusicLikedDbBean()) != null) {
                object3 = ((MusicLikedDbBean)object3).getSubjectId();
            } else {
                bl = false;
                object3 = null;
            }
            if (object != null && (object = ((MusicLikedMultiItemEntity)object).getMusicLikedDbBean()) != null) {
                string2 = ((MusicLikedDbBean)object).getPath();
            }
            this.G0((String)object3, string2, false);
            return;
        }
        object = MusicFloatManager.h.b().q();
        if (object == null) {
            object = this.t0();
            if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                object = ((Iterable)object).iterator();
                while (bl = object.hasNext()) {
                    Object object4 = (MusicLikedMultiItemEntity)object.next();
                    Object object5 = m.a;
                    boolean bl3 = ((m)object5).e();
                    String string3 = " --> path = ";
                    if (!bl3) {
                        bl3 = ((MusicLikedMultiItemEntity)object4).isDownloaded();
                        if (!bl3) continue;
                        object = ((MusicLikedMultiItemEntity)object4).getMusicLikedDbBean();
                        if (object != null) {
                            object = ((MusicLikedDbBean)object).getSubjectId();
                        } else {
                            bl2 = false;
                            object = null;
                        }
                        object5 = ((MusicLikedMultiItemEntity)object4).getMusicLikedDbBean();
                        if (object5 != null) {
                            object5 = ((MusicLikedDbBean)object5).getPath();
                        } else {
                            bl3 = false;
                            object5 = null;
                        }
                        this.G0((String)object, (String)object5, false);
                        object = a.a;
                        object2 = this.getClassTag();
                        object5 = ((MusicLikedMultiItemEntity)object4).getMusicLikedDbBean();
                        if (object5 != null) {
                            object5 = ((MusicLikedDbBean)object5).getSubjectId();
                        } else {
                            bl3 = false;
                            object5 = null;
                        }
                        object4 = ((MusicLikedMultiItemEntity)object4).getMusicLikedDbBean();
                        if (object4 != null) {
                            string2 = ((MusicLikedDbBean)object4).getPath();
                        }
                        object4 = new StringBuilder();
                        ((StringBuilder)object4).append((String)object2);
                        ((StringBuilder)object4).append(" --> onPlayAllClick() --> \u65e0\u7f51\u7edc\u60c5\u51b5\u9ed8\u8ba4\u64ad\u653e\u7b2c\u4e00\u4e2a\u5df2\u4e0b\u8f7d\u7684Music --> subjectId = ");
                        ((StringBuilder)object4).append((String)object5);
                        ((StringBuilder)object4).append(string3);
                        ((StringBuilder)object4).append(string2);
                        object2 = ((StringBuilder)object4).toString();
                        ((a)object).a((String)object2);
                        return;
                    }
                    object = ((MusicLikedMultiItemEntity)object4).getMusicLikedDbBean();
                    if (object != null) {
                        object = ((MusicLikedDbBean)object).getSubjectId();
                    } else {
                        bl2 = false;
                        object = null;
                    }
                    object5 = ((MusicLikedMultiItemEntity)object4).getMusicLikedDbBean();
                    if (object5 != null) {
                        object5 = ((MusicLikedDbBean)object5).getPath();
                    } else {
                        bl3 = false;
                        object5 = null;
                    }
                    this.G0((String)object, (String)object5, false);
                    object = a.a;
                    object2 = this.getClassTag();
                    object5 = ((MusicLikedMultiItemEntity)object4).getMusicLikedDbBean();
                    if (object5 != null) {
                        object5 = ((MusicLikedDbBean)object5).getSubjectId();
                    } else {
                        bl3 = false;
                        object5 = null;
                    }
                    object4 = ((MusicLikedMultiItemEntity)object4).getMusicLikedDbBean();
                    if (object4 != null) {
                        string2 = ((MusicLikedDbBean)object4).getPath();
                    }
                    object4 = new StringBuilder();
                    ((StringBuilder)object4).append((String)object2);
                    ((StringBuilder)object4).append(" --> onPlayAllClick() --> \u6709\u7f51\u7edc\u9ed8\u8ba4\u64ad\u653e\u7b2c\u4e00\u4e2a --> subjectId = ");
                    ((StringBuilder)object4).append((String)object5);
                    ((StringBuilder)object4).append(string3);
                    ((StringBuilder)object4).append(string2);
                    object2 = ((StringBuilder)object4).toString();
                    ((a)object).a((String)object2);
                    return;
                }
            }
        } else {
            object2 = this.u0();
            string2 = ((MediaItem)object).getSubjectId();
            j0 j02 = new j0(this, (MediaItem)object);
            ((MusicLikedFragmentViewModel)object2).E(string2, j02);
        }
    }

    private static final Unit e1(MusicTabLikedFragment musicTabLikedFragment, MediaItem object, String string2) {
        Intrinsics.h(string2, "path");
        a a9 = a.a;
        String string3 = musicTabLikedFragment.getClassTag();
        String string4 = ((MediaItem)object).getSubjectId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(" --> onPlayAllClick() --> \u7ee7\u7eed\u64ad\u653e --> subjectId = ");
        stringBuilder.append(string4);
        stringBuilder.append(" --> path = ");
        stringBuilder.append(string2);
        string3 = stringBuilder.toString();
        a9.a(string3);
        object = ((MediaItem)object).getSubjectId();
        musicTabLikedFragment.G0((String)object, string2, false);
        return Unit.a;
    }

    private final void f1(String string2) {
        if (string2 != null) {
            MusicLikedFragmentViewModel musicLikedFragmentViewModel = this.u0();
            k0 k02 = new k0(this, string2);
            musicLikedFragmentViewModel.E(string2, k02);
        }
    }

    private static final Unit g1(MusicTabLikedFragment musicTabLikedFragment, String string2, String object) {
        Object object2 = "path";
        Intrinsics.h(object, (String)object2);
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (bl) {
            object = m.a;
            bl = ((m)object).e();
            if (bl) {
                object2 = musicTabLikedFragment.X0();
                int n8 = 4;
                Object var6_6 = null;
                MovieDetailViewModel.T((MovieDetailViewModel)object2, 0, string2, null, n8, null);
                MovieDetailViewModel movieDetailViewModel = musicTabLikedFragment.X0();
                int n9 = 6;
                MovieDetailViewModel.E(movieDetailViewModel, string2, null, false, n9, null);
            } else {
                object = a.a;
                object2 = musicTabLikedFragment.getClassTag();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((String)object2);
                stringBuilder.append(" --> playNext() --> \u5f53\u524d\u65e0\u7f51\u7edc\u3001\u65e0\u4e0b\u8f7d --> \u5931\u8d25 / \u7ee7\u7eed\u5207\u6362\u4e0b\u4e00\u9996");
                object2 = stringBuilder.toString();
                ((a)object).b((String)object2);
                musicTabLikedFragment.i1(string2);
            }
        } else {
            musicTabLikedFragment.h1(string2);
        }
        return Unit.a;
    }

    private final void h1(String string2) {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        MusicTabLikedFragment$playDownloadMusic$1 musicTabLikedFragment$playDownloadMusic$1 = new MusicTabLikedFragment$playDownloadMusic$1(this, string2, null);
        i.d(lifecycleCoroutineScope, null, null, musicTabLikedFragment$playDownloadMusic$1, 3, null);
    }

    private final void i1(String object) {
        if ((object = this.w0((String)object)) != null) {
            this.f1((String)object);
        } else {
            object = a.a;
            String string2 = this.getClassTag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> onCompletion() --> \u5185\u5b58\u5904\u7406 --> \u5217\u8868\u5faa\u73af --> \u52a0\u8f7d\u5931\u8d25");
            string2 = stringBuilder.toString();
            ((a)object).b(string2);
        }
    }

    private final void j1(DownloadBean downloadBean) {
        MusicTabLikedFragment musicTabLikedFragment = this;
        Object object = null;
        this.p1(null);
        String string2 = downloadBean.getSubjectId();
        Object object2 = "";
        Object object3 = string2 == null ? object2 : string2;
        PlayMimeType playMimeType = PlayMimeType.DEFAULT;
        string2 = downloadBean.getSubjectName();
        Object object4 = string2 == null ? object2 : string2;
        String string3 = this.getPageName();
        List list2 = this.Y0(downloadBean);
        string2 = downloadBean.getCover();
        Object object5 = string2 == null ? object2 : string2;
        string2 = downloadBean.getThumbnail();
        Object object6 = string2 == null ? object2 : string2;
        int n8 = downloadBean.getSubjectType();
        String string4 = downloadBean.getOps();
        String string5 = downloadBean.getTitleName();
        Object object7 = object2;
        Integer n9 = n8;
        int n10 = 32832;
        long l8 = 0L;
        String string6 = "";
        String string7 = "";
        object2 = new go.a((String)object3, playMimeType, l8, 0, 0, (String)object4, null, string6, string3, list2, (String)object5, (String)object6, string7, 0, n9, false, string5, string4, n10, null);
        ((go.a)object2).A(null);
        object = a.a;
        string2 = this.getClassTag();
        object7 = musicTabLikedFragment.f;
        object3 = new StringBuilder();
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append(" --> playOfflineMusic() --> \u64ad\u653e\u672c\u5730\u6587\u4ef6 --> addDataSource = ");
        ((StringBuilder)object3).append(object2);
        ((StringBuilder)object3).append("  --> playerControl = ");
        ((StringBuilder)object3).append(object7);
        string2 = ((StringBuilder)object3).toString();
        ((a)object).a(string2);
        object = musicTabLikedFragment.f;
        if (object != null) {
            object.setDataSource((go.a)object2);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void k1(Subject subject) {
        PreVideoAddress preVideoAddress;
        int n8 = 0;
        Object object = null;
        Integer n9 = 0;
        Integer n10 = subject.getDurationSeconds();
        if (n10 != null) {
            n8 = n10;
        }
        Object object2 = n8;
        long l8 = 0L;
        Long l9 = l8;
        object = subject.getResourceDetector();
        if (object != null) {
            object = ((ResourceDetectors)object).getDownloadUrl();
        } else {
            n8 = 0;
            object = null;
        }
        Object object3 = object;
        String string2 = "";
        object = preVideoAddress;
        n10 = n9;
        preVideoAddress = new PreVideoAddress(n9, null, (Integer)object2, n9, n9, l9, n9, (String)object3, string2, n9);
        object = subject.getStills();
        if (object == null) {
            object = subject.getCover();
        }
        object2 = object;
        int n11 = SubjectType.MUSIC.getValue();
        object = object3;
        object3 = new Trailer(n11, preVideoAddress, (Cover)object2, null, null, 24, null);
        object = subject.getSubjectId();
        ((Trailer)object3).setSubjectId((String)object);
        object = subject.getTitle();
        ((Trailer)object3).setMusicName((String)object);
        this.l1(subject, (Trailer)object3);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void l1(Subject subject, Trailer trailer) {
        int n8;
        MusicTabLikedFragment musicTabLikedFragment = this;
        Object object = subject.getSubjectId();
        Object object2 = "";
        Object object3 = object == null ? object2 : object;
        Object object4 = PlayMimeType.DEFAULT;
        object = subject.getTitle();
        Object object5 = object == null ? object2 : object;
        String string2 = this.getPageName();
        object = trailer;
        List list2 = musicTabLikedFragment.Z0(trailer);
        Object object6 = trailer.getCover();
        Object object7 = object6 != null && (object6 = ((Cover)object6).getUrl()) != null ? object6 : object2;
        object = trailer.getCover();
        Object object8 = object != null && (object = ((Cover)object).getThumbnail()) != null ? object : object2;
        object = subject.getCover();
        Object object9 = object != null && (object = ((Cover)object).getAverageHueLight()) != null ? object : object2;
        object = subject.getDurationSeconds();
        if (object != null) {
            n8 = (Integer)object;
        } else {
            n8 = 0;
            object = null;
        }
        int n9 = n8;
        object = subject.getSubjectType();
        n8 = object != null ? (Integer)object : 1;
        String string3 = subject.getOps();
        String string4 = subject.getTitle();
        object6 = object2;
        Integer n10 = n8;
        int n11 = 32832;
        long l8 = 0L;
        String string5 = "";
        object2 = new go.a((String)object3, (PlayMimeType)((Object)object4), l8, 0, 0, (String)object5, null, string5, string2, list2, (String)object7, (String)object8, (String)object9, n9, n10, false, string4, string3, n11, null);
        object = subject;
        ((go.a)object2).A(subject);
        object = a.a;
        object6 = this.getClassTag();
        object3 = musicTabLikedFragment.f;
        object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object6);
        ((StringBuilder)object4).append(" --> playTrailer() --> \u5f53\u524d\u6709\u7f51\u7edc\uff0c\u6ca1\u6709\u4e0b\u8f7d\u8d44\u6e90 --> \u64ad\u653e\u6d41\u5a92\u4f53\u6570\u636e --> addDataSource = ");
        ((StringBuilder)object4).append(object2);
        ((StringBuilder)object4).append(" -->  playerControl = ");
        ((StringBuilder)object4).append(object3);
        object6 = ((StringBuilder)object4).toString();
        ((a)object).a((String)object6);
        object = musicTabLikedFragment.f;
        if (object != null) {
            object.setDataSource((go.a)object2);
        }
    }

    private final void n1(Subject subject) {
        MusicLikedFragmentViewModel musicLikedFragmentViewModel = this.u0();
        String string2 = subject.getSubjectId();
        l0 l02 = new l0(this, subject);
        musicLikedFragmentViewModel.E(string2, l02);
    }

    private static final Unit o1(MusicTabLikedFragment musicTabLikedFragment, Subject object, String string2) {
        String string3 = "path";
        Intrinsics.h(string2, string3);
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) {
            musicTabLikedFragment.k1((Subject)object);
        } else {
            object = ((Subject)object).getSubjectId();
            musicTabLikedFragment.h1((String)object);
        }
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void p1(Subject object) {
        int n8;
        Object object2;
        Object object3 = this.f;
        if (object3 != null) {
            return;
        }
        object3 = this.getContext();
        if (object3 == null) {
            return;
        }
        if (object != null && (object2 = ((Subject)object).getSubjectType()) != null) {
            n8 = (Integer)object2;
        } else {
            object2 = SubjectType.MOVIE;
            n8 = object2.getValue();
        }
        SubjectType subjectType = SubjectType.MUSIC;
        int n9 = subjectType.getValue();
        object2 = n8 == n9 ? LongVodPageType.MUSIC : LongVodPageType.MUSIC;
        SubjectType subjectType2 = object2;
        object2 = (e)this.getMViewBinding();
        if (object2 != null) {
            boolean bl;
            object2 = new LongVodPlayerView((Context)object3);
            String string2 = this.getPageName();
            object3 = subjectType2.name();
            if (object != null) {
                object = ((Subject)object).getSubjectId();
            } else {
                bl = false;
                object = null;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object3);
            stringBuilder.append((String)object);
            String string3 = stringBuilder.toString();
            int n10 = 96;
            SubjectType subjectType3 = object2;
            a$a.a((fo.a)object2, string2, (LongVodPageType)((Object)subjectType2), string3, null, null, null, null, n10, null);
            bl = true;
            ((LongVodPlayerView)object2).setFeedBackVisible(bl);
            ((LongVodPlayerView)object2).setMusicLikedFragment(bl);
            this.f = object2;
        }
    }

    public void E0() {
    }

    public void F0(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "view");
    }

    public void G0(String object, String object2, boolean bl) {
        int n8;
        String string2 = this.getPageName();
        this.K0(string2, bl);
        boolean bl2 = TextUtils.isEmpty((CharSequence)object);
        if (bl2) {
            object = uh.b.a;
            int n9 = com.tn.lib.widget.R$string.error_load_failed;
            ((b$a)object).d(n9);
            return;
        }
        Object object3 = m.a;
        boolean bl3 = ((m)object3).e();
        if (!bl3 && (n8 = TextUtils.isEmpty((CharSequence)object2)) != 0) {
            object = uh.b.a;
            n8 = R$string.music_no_network;
            ((b$a)object).d(n8);
            object = MusicFloatManager.h.b();
            ((MusicFloatManager)object).n();
        } else {
            object2 = TheRouter.c("/playvideo/music_detail");
            object3 = "id";
            object = ((Navigator)object2).K((String)object3, (String)object).z("is_music_liked_fragment", true);
            object2 = this.getContext();
            int n10 = 2;
            string2 = null;
            Navigator.x((Navigator)object, (Context)object2, null, n10, null);
        }
    }

    public void H0(ao.e e9) {
    }

    public String getPageName() {
        return "music_tab_liked_fragment";
    }

    public void initListener() {
        Object object;
        super.initListener();
        Object object2 = (e)this.getMViewBinding();
        if (object2 != null && (object2 = ((e)object2).b) != null && (object2 = ((MusicLikedListEmptyView)object2).getExploreNowView()) != null) {
            object = new h0(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = (e)this.getMViewBinding()) != null && (object2 = ((e)object2).f) != null) {
            object = lx.a.a;
            Object object3 = this.getResources();
            int n8 = R$string.music_play_all;
            object3 = ((Resources)object3).getString(n8);
            Object object4 = new StringBuilder();
            String string2 = "  ";
            ((StringBuilder)object4).append(string2);
            ((StringBuilder)object4).append((String)object3);
            object3 = ((StringBuilder)object4).toString();
            object4 = Utils.a();
            int n9 = R$drawable.music_pause;
            object4 = b.getDrawable((Context)object4, n9);
            ((lx.a)object).a((TextView)object2, (String)object3, (Drawable)object4);
            object = new i0(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
    }

    public void initViewData() {
        super.initViewData();
        Object object = (e)this.getMViewBinding();
        object = object != null && (object = ((e)object).h) != null ? ((View)object).getLayoutParams() : null;
        Intrinsics.f(object, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        object = (ConstraintLayout$b)object;
        int n8 = com.blankj.utilcode.util.d.c();
        int n9 = a0.a(52.0f);
        n8 += n9;
        n9 = a0.a(30.0f);
        ((ViewGroup.MarginLayoutParams)object).height = n8 += n9;
    }

    public void initViewModel() {
        super.initViewModel();
        LiveData liveData = this.X0().F();
        f0 f02 = new f0(this);
        MusicTabLikedFragment$b musicTabLikedFragment$b = new MusicTabLikedFragment$b(f02);
        liveData.j(this, musicTabLikedFragment$b);
    }

    public final void m1(Function0 function0) {
        this.d = function0;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void onCompletion(ao.e object) {
        super.onCompletion((ao.e)object);
        Object object2 = kx.b.a;
        int n8 = ((kx.b)object2).a();
        if (n8 != 0) {
            object = a.a;
            object2 = this.getClassTag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            stringBuilder.append(" --> onCompletion() --> \u8be6\u60c5\u9875\u5904\u7406");
            object2 = stringBuilder.toString();
            ((a)object).b((String)object2);
            return;
        }
        object2 = kx.c.a.b();
        Object object3 = MusicTabLikedFragment$a.a;
        n8 = ((Enum)object2).ordinal();
        int n9 = 1;
        if ((n8 = object3[n8]) == n9) {
            object = a.a;
            object2 = this.getClassTag();
            object3 = new StringBuilder;
            ((StringBuilder)object3)();
            ((StringBuilder)object3).append((String)object2);
            ((StringBuilder)object3).append(" --> onCompletion() --> Tab \u5185\u5b58\u5904\u7406 --> MusicLoopEnum.NORMAL --> \u64ad\u653e\u7ed3\u675f");
            object2 = ((StringBuilder)object3).toString();
            ((a)object).a((String)object2);
            return;
        }
        n9 = 2;
        String string2 = null;
        if (n8 != n9) {
            n9 = 3;
            if (n8 != n9) {
                object = new NoWhenBranchMatchedException();
                throw object;
            }
            object2 = a.a;
            object3 = this.getClassTag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object3);
            stringBuilder.append(" --> onCompletion() --> Tab \u5185\u5b58\u5904\u7406 --> MusicLoopEnum.SINGLE_LOOP --> \u5355\u66f2\u5faa\u73af");
            object3 = stringBuilder.toString();
            ((a)object2).a((String)object3);
            if (object != null && (object = ((ao.e)object).i()) != null) {
                string2 = ((MediaItem)object).getSubjectId();
            }
            this.f1(string2);
            return;
        }
        object2 = a.a;
        object3 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object3);
        stringBuilder.append(" --> onCompletion() --> Tab \u5185\u5b58\u5904\u7406 --> MusicLoopEnum.LIST_LOOP --> \u5217\u8868\u5faa\u73af");
        object3 = stringBuilder.toString();
        ((a)object2).a((String)object3);
        if (object != null && (object = ((ao.e)object).i()) != null) {
            string2 = ((MediaItem)object).getSubjectId();
        }
        this.i1(string2);
    }

    public MusicLikedUITypeEnum x0() {
        return MusicLikedUITypeEnum.MUSIC_TAB;
    }
}

