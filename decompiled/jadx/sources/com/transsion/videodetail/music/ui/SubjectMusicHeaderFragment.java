package com.transsion.videodetail.music.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.lifecycle.c0;
import cn.r;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baselib.db.music.MusicLikedDbBean;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.util.c;
import com.transsion.baseui.util.d;
import com.transsion.moviedetail.R$drawable;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.dialog.SubjectMusicInfoMoreDetailDialog;
import com.transsion.moviedetail.view.HeaderExtensionFragment;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.GifBean;
import com.transsion.moviedetailapi.bean.LayoutStyle;
import com.transsion.moviedetailapi.bean.PlayUrl;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.SubjectDl;
import com.transsion.moviedetailapi.bean.SubjectGameInfo;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsion.videodetail.R$string;
import com.transsion.videodetail.music.bean.LikeListActionEnum;
import com.transsion.videodetail.music.bean.MusicLikedRemoteItemBean;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel;
import com.transsion.web.api.WebConstants;
import hj.i;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import nh.m;
import uh.b;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J!\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u0018R\u001b\u0010 \u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002XD¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010#R\u0018\u0010+\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010#R\u0016\u0010-\u001a\u00020!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010#R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00103\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010#R\u001b\u00108\u001a\u0002048BX\u0002¢\u0006\f\n\u0004\b5\u0010\u001d\u001a\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lcom/transsion/videodetail/music/ui/SubjectMusicHeaderFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lcn/r;", "<init>", "()V", "Landroid/view/View;", "view", "", "s0", "(Landroid/view/View;)V", "t0", "v0", "y0", "Lcom/transsion/moviedetailapi/bean/Subject;", "movieDetailBean", "z0", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "Landroid/view/LayoutInflater;", "inflater", "l0", "(Landroid/view/LayoutInflater;)Lcn/r;", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "initData", "Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "a", "Lkotlin/Lazy;", "k0", "()Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "movieDetailViewModel", "", "b", "Ljava/lang/String;", "TAG", "c", "Lcom/transsion/moviedetailapi/bean/Subject;", "mMovieDetailBean", "d", "ops", "e", "mSubjectId", "f", "pageName", "", "g", "I", "curSeason", "h", "moduleName", "Lcom/transsion/videodetail/music/data/MusicLikedFragmentViewModel;", "i", "j0", "()Lcom/transsion/videodetail/music/data/MusicLikedFragmentViewModel;", "mViewModel", "", "j", "Z", "isInterceptDetail", "Lcom/transsion/moviedetail/view/HeaderExtensionFragment;", "k", "Lcom/transsion/moviedetail/view/HeaderExtensionFragment;", "headerExtensionFragment", "VideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class SubjectMusicHeaderFragment extends BaseFragment<r> {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f69886a = FragmentViewModelLazyKt.a(this, Reflection.b(MovieDetailViewModel.class), new SubjectMusicHeaderFragment$special$$inlined$activityViewModels$default$1(this), new SubjectMusicHeaderFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: b  reason: collision with root package name */
    private final String f69887b = "SubjectMusicHeaderFragment";

    /* renamed from: c  reason: collision with root package name */
    private Subject f69888c;

    /* renamed from: d  reason: collision with root package name */
    private String f69889d;

    /* renamed from: e  reason: collision with root package name */
    private String f69890e;

    /* renamed from: f  reason: collision with root package name */
    private String f69891f = "stream_detail";

    /* renamed from: g  reason: collision with root package name */
    private int f69892g = 1;

    /* renamed from: h  reason: collision with root package name */
    private String f69893h;

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f69894i = FragmentViewModelLazyKt.a(this, Reflection.b(MusicLikedFragmentViewModel.class), new SubjectMusicHeaderFragment$special$$inlined$activityViewModels$default$3(this), new SubjectMusicHeaderFragment$special$$inlined$activityViewModels$default$4(this));

    /* renamed from: j  reason: collision with root package name */
    private boolean f69895j;

    /* renamed from: k  reason: collision with root package name */
    private HeaderExtensionFragment f69896k;

    /* compiled from: source */
    static final class a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69897a;

        a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69897a = function1;
        }

        public final Function a() {
            return this.f69897a;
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
            this.f69897a.invoke(obj);
        }
    }

    private final MusicLikedFragmentViewModel j0() {
        return (MusicLikedFragmentViewModel) this.f69894i.getValue();
    }

    private final MovieDetailViewModel k0() {
        return (MovieDetailViewModel) this.f69886a.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit m0(SubjectMusicHeaderFragment subjectMusicHeaderFragment, MovieDetailViewModel movieDetailViewModel, Pair pair) {
        Subject subject = (Subject) pair.getSecond();
        if (subject != null) {
            subjectMusicHeaderFragment.f69888c = subject;
            kx.a aVar = kx.a.f75619a;
            String simpleName = movieDetailViewModel.getClass().getSimpleName();
            Subject subject2 = subjectMusicHeaderFragment.f69888c;
            aVar.a(simpleName + " --> initData() --> mMovieDetailBean = " + subject2);
            subjectMusicHeaderFragment.z0(subject);
            subjectMusicHeaderFragment.t0();
            subjectMusicHeaderFragment.j0().F(subjectMusicHeaderFragment.f69890e, new t0(subjectMusicHeaderFragment));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit n0(SubjectMusicHeaderFragment subjectMusicHeaderFragment, boolean z10) {
        Subject subject;
        Integer likeStatus;
        String str;
        if (!z10 && (subject = subjectMusicHeaderFragment.f69888c) != null && (likeStatus = subject.getLikeStatus()) != null && likeStatus.intValue() == 1) {
            MusicLikedFragmentViewModel j02 = subjectMusicHeaderFragment.j0();
            Subject subject2 = subjectMusicHeaderFragment.f69888c;
            if (subject2 != null) {
                str = subject2.getSubjectId();
            } else {
                str = null;
            }
            j02.G(str, LikeListActionEnum.REMOVE);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit o0(SubjectMusicHeaderFragment subjectMusicHeaderFragment, MusicLikedRemoteItemBean musicLikedRemoteItemBean) {
        String str;
        String str2;
        Integer likeStatus;
        LikeListActionEnum likeListActionEnum;
        int i11;
        Resources resources;
        Resources resources2;
        String str3 = subjectMusicHeaderFragment.f69890e;
        String str4 = null;
        if (musicLikedRemoteItemBean != null) {
            str = musicLikedRemoteItemBean.getSubjectId();
        } else {
            str = null;
        }
        if (!TextUtils.equals(str3, str)) {
            return Unit.f74408a;
        }
        Subject subject = subjectMusicHeaderFragment.f69888c;
        if (subject != null) {
            if (musicLikedRemoteItemBean != null) {
                likeListActionEnum = musicLikedRemoteItemBean.getActionEnum();
            } else {
                likeListActionEnum = null;
            }
            if (likeListActionEnum == LikeListActionEnum.ADD) {
                b.a aVar = b.f35468a;
                Context context = subjectMusicHeaderFragment.getContext();
                if (!(context == null || (resources2 = context.getResources()) == null)) {
                    str4 = resources2.getString(R$string.music_liked_success);
                }
                aVar.e(str4);
                i11 = 1;
            } else {
                b.a aVar2 = b.f35468a;
                Context context2 = subjectMusicHeaderFragment.getContext();
                if (!(context2 == null || (resources = context2.getResources()) == null)) {
                    str4 = resources.getString(R$string.music_liked_remove_success);
                }
                aVar2.e(str4);
                i11 = 0;
            }
            subject.setLikeStatus(i11);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Subject subject2 = subjectMusicHeaderFragment.f69888c;
        if (subject2 == null || (likeStatus = subject2.getLikeStatus()) == null || likeStatus.intValue() != 0) {
            str2 = "add";
        } else {
            str2 = "remove";
        }
        linkedHashMap.put("click_action", str2);
        i.f61672a.p("subject_music_header_fragment", linkedHashMap);
        subjectMusicHeaderFragment.t0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void p0(SubjectMusicHeaderFragment subjectMusicHeaderFragment, View view) {
        d.a(1000, new r0(subjectMusicHeaderFragment));
    }

    /* access modifiers changed from: private */
    public static final Unit q0(SubjectMusicHeaderFragment subjectMusicHeaderFragment) {
        Subject subject = subjectMusicHeaderFragment.f69888c;
        if (subject != null) {
            subjectMusicHeaderFragment.j0().p(subject);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void r0(SubjectMusicHeaderFragment subjectMusicHeaderFragment, View view) {
        Intrinsics.e(view);
        subjectMusicHeaderFragment.s0(view);
    }

    private final void s0(View view) {
        Fragment parentFragment;
        if (!this.f69895j && !c.f52699a.a(view.getId(), 1000) && (parentFragment = getParentFragment()) != null) {
            SubjectMusicInfoMoreDetailDialog subjectMusicInfoMoreDetailDialog = new SubjectMusicInfoMoreDetailDialog();
            subjectMusicInfoMoreDetailDialog.setArguments(androidx.core.os.d.b(TuplesKt.a("data_key_resource_detectors", this.f69888c)));
            subjectMusicInfoMoreDetailDialog.n0(parentFragment, R$id.fl_bottom_dialog_container);
        }
    }

    private final void t0() {
        AppCompatImageView appCompatImageView;
        r rVar = (r) getMViewBinding();
        if (rVar != null && (appCompatImageView = rVar.f50882c) != null) {
            j0().F(this.f69890e, new q0(appCompatImageView));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit u0(AppCompatImageView appCompatImageView, boolean z10) {
        if (z10) {
            appCompatImageView.setImageResource(R$drawable.music_collection_1);
        } else {
            appCompatImageView.setImageResource(R$drawable.music_collection_0);
        }
        return Unit.f74408a;
    }

    private final void v0() {
        if (!m.f34545a.e()) {
            j0().B(this.f69890e, new s0(this));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit w0(SubjectMusicHeaderFragment subjectMusicHeaderFragment, MusicLikedDbBean musicLikedDbBean) {
        Cover cover;
        SubjectMusicHeaderFragment subjectMusicHeaderFragment2 = subjectMusicHeaderFragment;
        MusicLikedDbBean musicLikedDbBean2 = musicLikedDbBean;
        if (musicLikedDbBean2 == null) {
            subjectMusicHeaderFragment.j0().v(subjectMusicHeaderFragment2.f69890e, new u0(subjectMusicHeaderFragment2));
        } else {
            kx.a aVar = kx.a.f75619a;
            String str = subjectMusicHeaderFragment2.f69887b;
            aVar.b(str + " --> showNoNetworkLayout() --> liked = " + musicLikedDbBean2);
            Subject subject = new Subject((String) null, (Integer) null, (String) null, (String) null, (Cover) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, (String) null, (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (SubjectGameInfo) null, (String) null, (List) null, (String) null, (String) null, 0, (Long) null, (Integer) null, (LayoutStyle) null, (PlayUrl) null, (Boolean) null, (VipInfo) null, -1, 134217727, (DefaultConstructorMarker) null);
            subjectMusicHeaderFragment2.f69888c = subject;
            subject.setSubjectId(subjectMusicHeaderFragment2.f69890e);
            Subject subject2 = subjectMusicHeaderFragment2.f69888c;
            if (subject2 != null) {
                Cover cover2 = r4;
                Cover cover3 = new Cover((Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (GifBean) null, (String) null, (String) null, 511, (DefaultConstructorMarker) null);
                subject2.setCover(cover2);
            }
            Subject subject3 = subjectMusicHeaderFragment2.f69888c;
            if (!(subject3 == null || (cover = subject3.getCover()) == null)) {
                cover.setUrl(musicLikedDbBean.getCoverUrl());
            }
            Subject subject4 = subjectMusicHeaderFragment2.f69888c;
            if (subject4 != null) {
                subject4.setSubjectType(6);
            }
            Subject subject5 = subjectMusicHeaderFragment2.f69888c;
            if (subject5 != null) {
                subject5.setLikeStatus(1);
            }
            Subject subject6 = subjectMusicHeaderFragment2.f69888c;
            if (subject6 != null) {
                subject6.setTitle(musicLikedDbBean.getTitle());
            }
            Subject subject7 = subjectMusicHeaderFragment2.f69888c;
            if (subject7 != null) {
                subject7.setCountryName(musicLikedDbBean.getCountryName());
            }
            Subject subject8 = subjectMusicHeaderFragment2.f69888c;
            if (subject8 != null) {
                subject8.setGenre(musicLikedDbBean.getGenre());
            }
            Subject subject9 = subjectMusicHeaderFragment2.f69888c;
            if (subject9 != null) {
                subject9.setReleaseDate(musicLikedDbBean.getReleaseDate());
            }
            Subject subject10 = subjectMusicHeaderFragment2.f69888c;
            if (subject10 != null) {
                subject10.setDurationSeconds(Integer.valueOf(musicLikedDbBean.getDurationSeconds()));
            }
            Staff staff = new Staff();
            staff.setAvatarUrl(musicLikedDbBean.getSingerAvatar());
            staff.setName(musicLikedDbBean.getSingerName());
            Subject subject11 = subjectMusicHeaderFragment2.f69888c;
            if (subject11 != null) {
                subject11.setStaffList(CollectionsKt.q(staff));
            }
        }
        subjectMusicHeaderFragment.y0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit x0(SubjectMusicHeaderFragment subjectMusicHeaderFragment, DownloadBean downloadBean) {
        long j11;
        Long duration;
        String str;
        String str2;
        Cover cover;
        String str3;
        SubjectMusicHeaderFragment subjectMusicHeaderFragment2 = subjectMusicHeaderFragment;
        Subject subject = r2;
        Subject subject2 = new Subject((String) null, (Integer) null, (String) null, (String) null, (Cover) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, (String) null, (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (SubjectGameInfo) null, (String) null, (List) null, (String) null, (String) null, 0, (Long) null, (Integer) null, (LayoutStyle) null, (PlayUrl) null, (Boolean) null, (VipInfo) null, -1, 134217727, (DefaultConstructorMarker) null);
        subjectMusicHeaderFragment2.f69888c = subject;
        subject.setSubjectId(subjectMusicHeaderFragment2.f69890e);
        Subject subject3 = subjectMusicHeaderFragment2.f69888c;
        if (subject3 != null) {
            subject3.setCover(new Cover((Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (GifBean) null, (String) null, (String) null, 511, (DefaultConstructorMarker) null));
        }
        Subject subject4 = subjectMusicHeaderFragment2.f69888c;
        String str4 = null;
        if (!(subject4 == null || (cover = subject4.getCover()) == null)) {
            if (downloadBean != null) {
                str3 = downloadBean.getCover();
            } else {
                str3 = null;
            }
            cover.setUrl(str3);
        }
        Subject subject5 = subjectMusicHeaderFragment2.f69888c;
        if (subject5 != null) {
            subject5.setSubjectType(6);
        }
        Subject subject6 = subjectMusicHeaderFragment2.f69888c;
        if (subject6 != null) {
            subject6.setLikeStatus(0);
        }
        Subject subject7 = subjectMusicHeaderFragment2.f69888c;
        if (subject7 != null) {
            if (downloadBean != null) {
                str2 = downloadBean.getSubjectName();
            } else {
                str2 = null;
            }
            subject7.setTitle(str2);
        }
        Subject subject8 = subjectMusicHeaderFragment2.f69888c;
        if (subject8 != null) {
            if (downloadBean != null) {
                str = downloadBean.getUploadBy();
            } else {
                str = null;
            }
            subject8.setCountryName(str);
        }
        Subject subject9 = subjectMusicHeaderFragment2.f69888c;
        if (subject9 != null) {
            if (downloadBean != null) {
                str4 = downloadBean.getGenre();
            }
            subject9.setGenre(str4);
        }
        Subject subject10 = subjectMusicHeaderFragment2.f69888c;
        if (subject10 != null) {
            subject10.setReleaseDate("");
        }
        Subject subject11 = subjectMusicHeaderFragment2.f69888c;
        if (subject11 != null) {
            if (downloadBean == null || (duration = downloadBean.getDuration()) == null) {
                j11 = 0;
            } else {
                j11 = duration.longValue();
            }
            subject11.setDurationSeconds(Integer.valueOf((int) (j11 / ((long) 1000))));
        }
        Staff staff = new Staff();
        staff.setAvatarUrl("");
        staff.setName("");
        Subject subject12 = subjectMusicHeaderFragment2.f69888c;
        if (subject12 != null) {
            subject12.setStaffList(CollectionsKt.q(staff));
        }
        subjectMusicHeaderFragment.y0();
        return Unit.f74408a;
    }

    private final void y0() {
        Subject subject = this.f69888c;
        if (subject != null) {
            z0(subject);
            t0();
        }
    }

    private final void z0(Subject subject) {
        FrameLayout frameLayout;
        String str;
        int i11;
        Subject subject2;
        HashMap g11;
        HashMap g12;
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (logViewConfig2 != null) {
            logViewConfig2.n(this.f69889d);
        }
        hj.b logViewConfig3 = getLogViewConfig();
        if (!(logViewConfig3 == null || (g12 = logViewConfig3.g()) == null)) {
            String subjectId = subject.getSubjectId();
            if (subjectId == null) {
                subjectId = "";
            }
            g12.put("subject_id", subjectId);
        }
        hj.b logViewConfig4 = getLogViewConfig();
        if (!(logViewConfig4 == null || (g11 = logViewConfig4.g()) == null)) {
            g11.put("has_resource", String.valueOf(subject.getHasResource()));
        }
        r rVar = (r) getMViewBinding();
        if (rVar != null) {
            Subject subject3 = this.f69888c;
            String str2 = null;
            if (subject3 != null) {
                str = subject3.getOps();
            } else {
                str = null;
            }
            if ((str == null || str.length() == 0) && (subject2 = this.f69888c) != null) {
                subject2.setOps(this.f69889d);
            }
            rVar.f50884e.setText(subject.getTitle());
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append(" | ");
            if (!TextUtils.isEmpty(subject.getCountryName())) {
                spannableStringBuilder.append(subject.getCountryName());
            }
            if (!TextUtils.isEmpty(subject.getGenre())) {
                if (spannableStringBuilder.length() > 2) {
                    spannableStringBuilder.append(" | ");
                }
                spannableStringBuilder.append(subject.getGenre());
            }
            if (!TextUtils.isEmpty(subject.getReleaseDate())) {
                if (spannableStringBuilder.length() > 2) {
                    spannableStringBuilder.append(" | ");
                }
                String releaseDate = subject.getReleaseDate();
                if (releaseDate != null) {
                    str2 = StringsKt.y1(releaseDate, 4);
                }
                spannableStringBuilder.append(str2);
            }
            Integer durationSeconds = subject.getDurationSeconds();
            int i12 = 0;
            if (durationSeconds != null) {
                i11 = durationSeconds.intValue();
            } else {
                i11 = 0;
            }
            if (i11 > 0) {
                spannableStringBuilder.append(" | ");
                lx.b bVar = lx.b.f75664a;
                Integer durationSeconds2 = subject.getDurationSeconds();
                if (durationSeconds2 != null) {
                    i12 = durationSeconds2.intValue();
                }
                spannableStringBuilder.append(bVar.a(((long) i12) * 1000));
            }
            rVar.f50885f.setText(spannableStringBuilder);
        }
        if (this.f69895j) {
            r rVar2 = (r) getMViewBinding();
            if (rVar2 != null && (frameLayout = rVar2.f50881b) != null) {
                jg.c.g(frameLayout);
            }
        } else if (this.f69896k == null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            w p11 = childFragmentManager.p();
            Intrinsics.g(p11, "beginTransaction()");
            HeaderExtensionFragment headerExtensionFragment = new HeaderExtensionFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("data_key_resource_detectors", this.f69888c);
            bundle.putString("module_name", this.f69893h);
            bundle.putInt("season", this.f69892g);
            bundle.putString("ops", this.f69889d);
            bundle.putString(WebConstants.PAGE_FROM, this.f69891f);
            headerExtensionFragment.setArguments(bundle);
            p11.s(R$id.extension_container, headerExtensionFragment);
            this.f69896k = headerExtensionFragment;
            p11.j();
        }
    }

    public void initData(View view, Bundle bundle) {
        Serializable serializable;
        Subject subject;
        String str;
        String str2;
        String str3;
        int i11;
        String str4;
        boolean z10;
        r rVar;
        AppCompatTextView appCompatTextView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initData(view, bundle);
        Bundle arguments = getArguments();
        String str5 = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("data_key_resource_detectors");
        } else {
            serializable = null;
        }
        if (serializable instanceof Subject) {
            subject = (Subject) serializable;
        } else {
            subject = null;
        }
        this.f69888c = subject;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str = arguments2.getString("ops");
        } else {
            str = null;
        }
        this.f69889d = str;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            str2 = arguments3.getString("id");
        } else {
            str2 = null;
        }
        this.f69890e = str2;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            str3 = arguments4.getString("module_name");
        } else {
            str3 = null;
        }
        this.f69893h = str3;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            i11 = arguments5.getInt("season");
        } else {
            i11 = 1;
        }
        this.f69892g = i11;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            str5 = arguments6.getString("ops");
        }
        this.f69889d = str5;
        Bundle arguments7 = getArguments();
        if (arguments7 == null || (str4 = arguments7.getString(WebConstants.PAGE_FROM)) == null) {
            str4 = "stream_detail";
        }
        this.f69891f = str4;
        Bundle arguments8 = getArguments();
        if (arguments8 != null) {
            z10 = arguments8.getBoolean("is_Intercept_detail");
        } else {
            z10 = false;
        }
        this.f69895j = z10;
        Subject subject2 = this.f69888c;
        if (subject2 != null) {
            Intrinsics.e(subject2);
            z0(subject2);
        }
        if (!(!this.f69895j || (rVar = (r) getMViewBinding()) == null || (appCompatTextView = rVar.f50884e) == null)) {
            appCompatTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
        MovieDetailViewModel k02 = k0();
        k02.F().j(this, new a(new o0(this, k02)));
        j0().w().j(this, new a(new p0(this)));
        v0();
    }

    public void initView(View view, Bundle bundle) {
        View view2;
        AppCompatImageView appCompatImageView;
        AppCompatTextView appCompatTextView;
        Drawable drawable;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        r rVar = (r) getMViewBinding();
        if (!(rVar == null || (appCompatTextView = rVar.f50885f) == null)) {
            Context context = getContext();
            if (context != null) {
                drawable = context.getDrawable(com.transsion.baseui.R$drawable.ic_tag_music);
            } else {
                drawable = null;
            }
            appCompatTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        r rVar2 = (r) getMViewBinding();
        if (!(rVar2 == null || (appCompatImageView = rVar2.f50882c) == null)) {
            appCompatImageView.setOnClickListener(new m0(this));
        }
        r rVar3 = (r) getMViewBinding();
        if (rVar3 != null && (view2 = rVar3.f50886g) != null) {
            view2.setOnClickListener(new n0(this));
        }
    }

    /* renamed from: l0 */
    public r getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        r c11 = r.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void lazyLoadData() {
    }
}
