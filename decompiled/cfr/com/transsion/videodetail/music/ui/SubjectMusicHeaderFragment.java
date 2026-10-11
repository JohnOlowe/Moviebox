/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import cn.r;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.music.MusicLikedDbBean;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.util.d;
import com.transsion.moviedetail.R$drawable;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.dialog.SubjectMusicInfoMoreDetailDialog;
import com.transsion.moviedetail.view.HeaderExtensionFragment;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.play.detail.fragment.BaseBottomDialogFragment;
import com.transsion.videodetail.R$string;
import com.transsion.videodetail.music.bean.LikeListActionEnum;
import com.transsion.videodetail.music.bean.MusicLikedRemoteItemBean;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel;
import com.transsion.videodetail.music.ui.SubjectMusicHeaderFragment$a;
import com.transsion.videodetail.music.ui.SubjectMusicHeaderFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.videodetail.music.ui.SubjectMusicHeaderFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.videodetail.music.ui.m0;
import com.transsion.videodetail.music.ui.n0;
import com.transsion.videodetail.music.ui.o0;
import com.transsion.videodetail.music.ui.p0;
import com.transsion.videodetail.music.ui.q0;
import com.transsion.videodetail.music.ui.r0;
import com.transsion.videodetail.music.ui.s0;
import com.transsion.videodetail.music.ui.t0;
import com.transsion.videodetail.music.ui.u0;
import hj.b;
import hj.i;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jg.c;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kx.a;
import nh.m;
import uh.b$a;

public final class SubjectMusicHeaderFragment
extends BaseFragment {
    private final Lazy a;
    private final String b;
    private Subject c;
    private String d;
    private String e;
    private String f;
    private int g;
    private String h;
    private final Lazy i;
    private boolean j;
    private HeaderExtensionFragment k;

    public SubjectMusicHeaderFragment() {
        Object object = Reflection.b(MovieDetailViewModel.class);
        Lambda lambda = new SubjectMusicHeaderFragment$special$$inlined$activityViewModels$default$1(this);
        Lambda lambda2 = new SubjectMusicHeaderFragment$special$$inlined$activityViewModels$default$2(this);
        this.a = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
        this.b = "SubjectMusicHeaderFragment";
        this.f = "stream_detail";
        this.g = 1;
        object = Reflection.b(MusicLikedFragmentViewModel.class);
        super(this);
        super(this);
        this.i = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
    }

    public static /* synthetic */ Unit a0(SubjectMusicHeaderFragment subjectMusicHeaderFragment, MusicLikedRemoteItemBean musicLikedRemoteItemBean) {
        return SubjectMusicHeaderFragment.o0(subjectMusicHeaderFragment, musicLikedRemoteItemBean);
    }

    public static /* synthetic */ Unit b0(SubjectMusicHeaderFragment subjectMusicHeaderFragment, boolean bl) {
        return SubjectMusicHeaderFragment.n0(subjectMusicHeaderFragment, bl);
    }

    public static /* synthetic */ Unit c0(SubjectMusicHeaderFragment subjectMusicHeaderFragment, DownloadBean downloadBean) {
        return SubjectMusicHeaderFragment.x0(subjectMusicHeaderFragment, downloadBean);
    }

    public static /* synthetic */ Unit d0(AppCompatImageView appCompatImageView, boolean bl) {
        return SubjectMusicHeaderFragment.u0(appCompatImageView, bl);
    }

    public static /* synthetic */ void e0(SubjectMusicHeaderFragment subjectMusicHeaderFragment, View view) {
        SubjectMusicHeaderFragment.p0(subjectMusicHeaderFragment, view);
    }

    public static /* synthetic */ Unit f0(SubjectMusicHeaderFragment subjectMusicHeaderFragment) {
        return SubjectMusicHeaderFragment.q0(subjectMusicHeaderFragment);
    }

    public static /* synthetic */ Unit g0(SubjectMusicHeaderFragment subjectMusicHeaderFragment, MusicLikedDbBean musicLikedDbBean) {
        return SubjectMusicHeaderFragment.w0(subjectMusicHeaderFragment, musicLikedDbBean);
    }

    public static /* synthetic */ Unit h0(SubjectMusicHeaderFragment subjectMusicHeaderFragment, MovieDetailViewModel movieDetailViewModel, Pair pair) {
        return SubjectMusicHeaderFragment.m0(subjectMusicHeaderFragment, movieDetailViewModel, pair);
    }

    public static /* synthetic */ void i0(SubjectMusicHeaderFragment subjectMusicHeaderFragment, View view) {
        SubjectMusicHeaderFragment.r0(subjectMusicHeaderFragment, view);
    }

    private final MusicLikedFragmentViewModel j0() {
        return (MusicLikedFragmentViewModel)this.i.getValue();
    }

    private final MovieDetailViewModel k0() {
        return (MovieDetailViewModel)this.a.getValue();
    }

    private static final Unit m0(SubjectMusicHeaderFragment subjectMusicHeaderFragment, MovieDetailViewModel object, Pair object2) {
        if ((object2 = (Subject)((Pair)object2).getSecond()) != null) {
            subjectMusicHeaderFragment.c = object2;
            Object object3 = kx.a.a;
            object = object.getClass().getSimpleName();
            Subject subject = subjectMusicHeaderFragment.c;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append(" --> initData() --> mMovieDetailBean = ");
            stringBuilder.append(subject);
            object = stringBuilder.toString();
            ((a)object3).a((String)object);
            subjectMusicHeaderFragment.z0((Subject)object2);
            subjectMusicHeaderFragment.t0();
            object = subjectMusicHeaderFragment.j0();
            object2 = subjectMusicHeaderFragment.e;
            object3 = new t0(subjectMusicHeaderFragment);
            ((MusicLikedFragmentViewModel)object).F((String)object2, (Function1)object3);
        }
        return Unit.a;
    }

    private static final Unit n0(SubjectMusicHeaderFragment object, boolean bl) {
        boolean bl2;
        Object object2;
        if (!bl && (object2 = ((SubjectMusicHeaderFragment)object).c) != null && (object2 = ((Subject)object2).getLikeStatus()) != null && (bl = ((Integer)object2).intValue()) == (bl2 = true)) {
            object2 = ((SubjectMusicHeaderFragment)object).j0();
            object = ((SubjectMusicHeaderFragment)object).c;
            object = object != null ? ((Subject)object).getSubjectId() : null;
            LikeListActionEnum likeListActionEnum = LikeListActionEnum.REMOVE;
            ((MusicLikedFragmentViewModel)object2).G((String)object, likeListActionEnum);
        }
        return Unit.a;
    }

    private static final Unit o0(SubjectMusicHeaderFragment subjectMusicHeaderFragment, MusicLikedRemoteItemBean object) {
        Object object2 = subjectMusicHeaderFragment.e;
        int n8 = 0;
        String string2 = null;
        Object object3 = object != null ? ((MusicLikedRemoteItemBean)object).getSubjectId() : null;
        int n9 = TextUtils.equals((CharSequence)object2, (CharSequence)object3);
        if (n9 == 0) {
            return Unit.a;
        }
        object2 = subjectMusicHeaderFragment.c;
        if (object2 != null) {
            int n10;
            if (object != null) {
                object = ((MusicLikedRemoteItemBean)object).getActionEnum();
            } else {
                n10 = 0;
                object = null;
            }
            object3 = LikeListActionEnum.ADD;
            if (object == object3) {
                object = uh.b.a;
                object3 = subjectMusicHeaderFragment.getContext();
                if (object3 != null && (object3 = ((Context)object3).getResources()) != null) {
                    n8 = R$string.music_liked_success;
                    string2 = ((Resources)object3).getString(n8);
                }
                ((b$a)object).e(string2);
                n10 = 1;
                object = n10;
            } else {
                object = uh.b.a;
                object3 = subjectMusicHeaderFragment.getContext();
                if (object3 != null && (object3 = ((Context)object3).getResources()) != null) {
                    n8 = R$string.music_liked_remove_success;
                    string2 = ((Resources)object3).getString(n8);
                }
                ((b$a)object).e(string2);
                n10 = 0;
                object = 0;
            }
            ((Subject)object2).setLikeStatus((Integer)object);
        }
        object = new LinkedHashMap();
        object2 = subjectMusicHeaderFragment.c;
        object2 = object2 != null && (object2 = ((Subject)object2).getLikeStatus()) != null && (n9 = ((Integer)object2).intValue()) == 0 ? "remove" : "add";
        object.put("click_action", object2);
        hj.i.a.p("subject_music_header_fragment", (Map)object);
        subjectMusicHeaderFragment.t0();
        return Unit.a;
    }

    private static final void p0(SubjectMusicHeaderFragment subjectMusicHeaderFragment, View object) {
        object = new r0(subjectMusicHeaderFragment);
        com.transsion.baseui.util.d.a(1000L, (Function0)object);
    }

    private static final Unit q0(SubjectMusicHeaderFragment object) {
        Subject subject = ((SubjectMusicHeaderFragment)object).c;
        if (subject != null) {
            object = ((SubjectMusicHeaderFragment)object).j0();
            ((MusicLikedFragmentViewModel)object).p(subject);
        }
        return Unit.a;
    }

    private static final void r0(SubjectMusicHeaderFragment subjectMusicHeaderFragment, View view) {
        Intrinsics.e(view);
        subjectMusicHeaderFragment.s0(view);
    }

    private final void s0(View object) {
        boolean bl = this.j;
        if (bl) {
            return;
        }
        Object object2 = com.transsion.baseui.util.c.a;
        int n8 = ((View)object).getId();
        long l8 = 1000L;
        if ((n8 = (int)(((com.transsion.baseui.util.c)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = this.getParentFragment();
        if (object != null) {
            object2 = new SubjectMusicInfoMoreDetailDialog();
            Pair[] pairArray = this.c;
            Object object3 = TuplesKt.a("data_key_resource_detectors", pairArray);
            int n9 = 1;
            pairArray = new Pair[n9];
            pairArray[0] = object3;
            object3 = androidx.core.os.d.b(pairArray);
            ((Fragment)object2).setArguments((Bundle)object3);
            int n10 = R$id.fl_bottom_dialog_container;
            ((BaseBottomDialogFragment)object2).n0((Fragment)object, n10);
        }
    }

    private final void t0() {
        Object object = (r)this.getMViewBinding();
        if (object != null && (object = ((r)object).c) != null) {
            MusicLikedFragmentViewModel musicLikedFragmentViewModel = this.j0();
            String string2 = this.e;
            q0 q02 = new q0((AppCompatImageView)object);
            musicLikedFragmentViewModel.F(string2, q02);
        }
    }

    private static final Unit u0(AppCompatImageView appCompatImageView, boolean bl) {
        if (bl) {
            int n8 = R$drawable.music_collection_1;
            appCompatImageView.setImageResource(n8);
        } else {
            int n9 = R$drawable.music_collection_0;
            appCompatImageView.setImageResource(n9);
        }
        return Unit.a;
    }

    private final void v0() {
        Object object = m.a;
        boolean bl = ((m)object).e();
        if (bl) {
            return;
        }
        object = this.j0();
        String string2 = this.e;
        s0 s02 = new s0(this);
        ((MusicLikedFragmentViewModel)object).B(string2, s02);
    }

    private static final Unit w0(SubjectMusicHeaderFragment subjectMusicHeaderFragment, MusicLikedDbBean musicLikedDbBean) {
        SubjectMusicHeaderFragment subjectMusicHeaderFragment2 = subjectMusicHeaderFragment;
        Object object = musicLikedDbBean;
        if (musicLikedDbBean == null) {
            object = subjectMusicHeaderFragment.j0();
            String string2 = subjectMusicHeaderFragment.e;
            u0 u02 = new u0(subjectMusicHeaderFragment);
            ((MusicLikedFragmentViewModel)object).v(string2, u02);
        } else {
            int n8;
            Object object2;
            Object[] objectArray = kx.a.a;
            Object object3 = subjectMusicHeaderFragment.b;
            Object object4 = new StringBuilder();
            ((StringBuilder)object4).append((String)object3);
            ((StringBuilder)object4).append(" --> showNoNetworkLayout() --> liked = ");
            ((StringBuilder)object4).append(musicLikedDbBean);
            object3 = ((StringBuilder)object4).toString();
            objectArray.b((String)object3);
            object4 = objectArray;
            int n9 = -1 >>> 5;
            int n10 = 0;
            Cover cover = null;
            long l8 = 0L;
            long l9 = 0L;
            int n11 = -1;
            objectArray = new Subject(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, l8, null, null, l9, null, 0, false, null, 0, null, null, null, null, null, 0, null, null, null, null, null, null, n11, n9, null);
            subjectMusicHeaderFragment.c = objectArray;
            object3 = subjectMusicHeaderFragment.e;
            objectArray.setSubjectId((String)object3);
            objectArray = subjectMusicHeaderFragment.c;
            if (objectArray != null) {
                n10 = 511;
                object4 = null;
                object3 = cover;
                object2 = cover;
                cover = null;
                ((Cover)object3)(null, null, null, null, null, null, null, null, null, n10, null);
                objectArray.setCover((Cover)object3);
            }
            if ((object2 = subjectMusicHeaderFragment2.c) != null && (object2 = ((Subject)object2).getCover()) != null) {
                objectArray = musicLikedDbBean.getCoverUrl();
                ((Cover)object2).setUrl((String)objectArray);
            }
            if ((object2 = subjectMusicHeaderFragment2.c) != null) {
                n8 = 6;
                objectArray = n8;
                ((Subject)object2).setSubjectType((Integer)objectArray);
            }
            if ((object2 = subjectMusicHeaderFragment2.c) != null) {
                n8 = 1;
                object3 = n8;
                ((Subject)object2).setLikeStatus((Integer)object3);
            }
            if ((object2 = subjectMusicHeaderFragment2.c) != null) {
                objectArray = musicLikedDbBean.getTitle();
                ((Subject)object2).setTitle((String)objectArray);
            }
            if ((object2 = subjectMusicHeaderFragment2.c) != null) {
                objectArray = musicLikedDbBean.getCountryName();
                ((Subject)object2).setCountryName((String)objectArray);
            }
            if ((object2 = subjectMusicHeaderFragment2.c) != null) {
                objectArray = musicLikedDbBean.getGenre();
                ((Subject)object2).setGenre((String)objectArray);
            }
            if ((object2 = subjectMusicHeaderFragment2.c) != null) {
                objectArray = musicLikedDbBean.getReleaseDate();
                ((Subject)object2).setReleaseDate((String)objectArray);
            }
            if ((object2 = subjectMusicHeaderFragment2.c) != null) {
                n8 = musicLikedDbBean.getDurationSeconds();
                objectArray = n8;
                ((Subject)object2).setDurationSeconds((Integer)objectArray);
            }
            object2 = new Staff();
            objectArray = musicLikedDbBean.getSingerAvatar();
            ((Staff)object2).setAvatarUrl((String)objectArray);
            object = musicLikedDbBean.getSingerName();
            ((Staff)object2).setName((String)object);
            object = subjectMusicHeaderFragment2.c;
            if (object != null) {
                n8 = 1;
                objectArray = new Staff[n8];
                object3 = null;
                objectArray[0] = object2;
                object2 = CollectionsKt.q(objectArray);
                ((Subject)object).setStaffList((List)object2);
            }
        }
        subjectMusicHeaderFragment.y0();
        return Unit.a;
    }

    private static final Unit x0(SubjectMusicHeaderFragment subjectMusicHeaderFragment, DownloadBean downloadBean) {
        Subject subject;
        SubjectMusicHeaderFragment subjectMusicHeaderFragment2 = subjectMusicHeaderFragment;
        Object object = subject;
        int n8 = -1 >>> 5;
        int n9 = 0;
        Object[] objectArray = null;
        Integer n10 = null;
        int n11 = 0;
        int n12 = 0;
        Cover cover = null;
        Object object2 = subject;
        subject = null;
        long l8 = 0L;
        long l9 = 0L;
        int n13 = -1;
        ((Subject)object)(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, l8, null, null, l9, null, 0, false, null, 0, null, null, null, null, null, 0, null, null, null, null, null, null, n13, n8, null);
        subjectMusicHeaderFragment.c = object;
        object = subjectMusicHeaderFragment.e;
        ((Subject)object2).setSubjectId((String)object);
        object2 = subjectMusicHeaderFragment.c;
        if (object2 != null) {
            n12 = 511;
            n9 = 0;
            objectArray = null;
            n10 = null;
            n11 = 0;
            object = cover;
            cover = new Cover(null, null, null, null, null, null, null, null, null, n12, null);
            ((Subject)object2).setCover(cover);
        }
        object2 = subjectMusicHeaderFragment2.c;
        object = null;
        if (object2 != null && (object2 = ((Subject)object2).getCover()) != null) {
            if (downloadBean != null) {
                objectArray = downloadBean.getCover();
            } else {
                n9 = 0;
                objectArray = null;
            }
            ((Cover)object2).setUrl((String)objectArray);
        }
        if ((object2 = subjectMusicHeaderFragment2.c) != null) {
            n9 = 6;
            objectArray = n9;
            ((Subject)object2).setSubjectType((Integer)objectArray);
        }
        if ((object2 = subjectMusicHeaderFragment2.c) != null) {
            n9 = 0;
            objectArray = null;
            n10 = 0;
            ((Subject)object2).setLikeStatus(n10);
        }
        if ((object2 = subjectMusicHeaderFragment2.c) != null) {
            if (downloadBean != null) {
                objectArray = downloadBean.getSubjectName();
            } else {
                n9 = 0;
                objectArray = null;
            }
            ((Subject)object2).setTitle((String)objectArray);
        }
        if ((object2 = subjectMusicHeaderFragment2.c) != null) {
            if (downloadBean != null) {
                objectArray = downloadBean.getUploadBy();
            } else {
                n9 = 0;
                objectArray = null;
            }
            ((Subject)object2).setCountryName((String)objectArray);
        }
        if ((object2 = subjectMusicHeaderFragment2.c) != null) {
            if (downloadBean != null) {
                object = downloadBean.getGenre();
            }
            ((Subject)object2).setGenre((String)object);
        }
        object2 = subjectMusicHeaderFragment2.c;
        object = "";
        if (object2 != null) {
            ((Subject)object2).setReleaseDate((String)object);
        }
        if ((object2 = subjectMusicHeaderFragment2.c) != null) {
            long l10 = downloadBean != null && (objectArray = downloadBean.getDuration()) != null ? objectArray.longValue() : 0L;
            n11 = 1000;
            long l11 = n11;
            n9 = (int)(l10 /= l11);
            objectArray = n9;
            ((Subject)object2).setDurationSeconds((Integer)objectArray);
        }
        object2 = new Staff();
        ((Staff)object2).setAvatarUrl((String)object);
        ((Staff)object2).setName((String)object);
        object = subjectMusicHeaderFragment2.c;
        if (object != null) {
            n9 = 1;
            objectArray = new Staff[n9];
            n10 = null;
            objectArray[0] = object2;
            object2 = CollectionsKt.q(objectArray);
            ((Subject)object).setStaffList((List)object2);
        }
        subjectMusicHeaderFragment.y0();
        return Unit.a;
    }

    private final void y0() {
        Subject subject = this.c;
        if (subject != null) {
            this.z0(subject);
            this.t0();
        }
    }

    private final void z0(Subject object) {
        boolean bl;
        Object object2;
        Object object3;
        Object object4;
        int n8;
        Object object5 = this.getLogViewConfig();
        if (object5 != null) {
            n8 = 1;
            ((b)object5).k(n8 != 0);
        }
        if ((object5 = this.getLogViewConfig()) != null) {
            object4 = this.d;
            ((b)object5).n((String)object4);
        }
        if ((object5 = this.getLogViewConfig()) != null && (object5 = ((b)object5).g()) != null) {
            object4 = ((Subject)object).getSubjectId();
            if (object4 == null) {
                object4 = "";
            }
            object3 = "subject_id";
            object5.put(object3, object4);
        }
        if ((object5 = this.getLogViewConfig()) != null && (object5 = ((b)object5).g()) != null) {
            object4 = String.valueOf(((Subject)object).getHasResource());
            object3 = "has_resource";
            object5.put(object3, object4);
        }
        if ((object5 = (r)this.getMViewBinding()) != null) {
            object4 = this.c;
            int n9 = 0;
            object3 = null;
            if (object4 != null) {
                object4 = ((Subject)object4).getOps();
            } else {
                n8 = 0;
                object4 = null;
            }
            if ((object4 == null || (n8 = object4.length()) == 0) && (object4 = this.c) != null) {
                object2 = this.d;
                ((Subject)object4).setOps((String)object2);
            }
            object4 = ((r)object5).e;
            object2 = ((Subject)object).getTitle();
            ((TextView)object4).setText((CharSequence)object2);
            object4 = new SpannableStringBuilder();
            object2 = " | ";
            ((SpannableStringBuilder)object4).append((CharSequence)object2);
            String string2 = ((Subject)object).getCountryName();
            int n10 = TextUtils.isEmpty(string2);
            if (n10 == 0) {
                string2 = ((Subject)object).getCountryName();
                ((SpannableStringBuilder)object4).append(string2);
            }
            string2 = ((Subject)object).getGenre();
            n10 = TextUtils.isEmpty(string2);
            int n11 = 2;
            if (n10 == 0) {
                n10 = ((SpannableStringBuilder)object4).length();
                if (n10 > n11) {
                    ((SpannableStringBuilder)object4).append((CharSequence)object2);
                }
                string2 = ((Subject)object).getGenre();
                ((SpannableStringBuilder)object4).append(string2);
            }
            if ((n10 = (int)(TextUtils.isEmpty(string2 = ((Subject)object).getReleaseDate()) ? 1 : 0)) == 0) {
                n10 = ((SpannableStringBuilder)object4).length();
                if (n10 > n11) {
                    ((SpannableStringBuilder)object4).append((CharSequence)object2);
                }
                if ((string2 = ((Subject)object).getReleaseDate()) != null) {
                    n9 = 4;
                    object3 = StringsKt.y1(string2, n9);
                }
                ((SpannableStringBuilder)object4).append((CharSequence)object3);
            }
            object3 = ((Subject)object).getDurationSeconds();
            n10 = 0;
            string2 = null;
            if (object3 != null) {
                n9 = (Integer)object3;
            } else {
                n9 = 0;
                object3 = null;
            }
            if (n9 > 0) {
                ((SpannableStringBuilder)object4).append((CharSequence)object2);
                object3 = lx.b.a;
                object = ((Subject)object).getDurationSeconds();
                if (object != null) {
                    n10 = (Integer)object;
                }
                long l8 = n10;
                long l9 = 1000L;
                object = ((lx.b)object3).a(l8 *= l9);
                ((SpannableStringBuilder)object4).append((CharSequence)object);
            }
            object = ((r)object5).f;
            ((TextView)object).setText((CharSequence)object4);
        }
        if (bl = this.j) {
            object = (r)this.getMViewBinding();
            if (object != null && (object = ((r)object).b) != null) {
                jg.c.g((View)object);
            }
        } else {
            object = this.k;
            if (object == null) {
                object = this.getChildFragmentManager();
                Intrinsics.g(object, "getChildFragmentManager(...)");
                object = ((FragmentManager)object).p();
                Intrinsics.g(object, "beginTransaction()");
                object5 = new HeaderExtensionFragment();
                object4 = new Bundle();
                object2 = this.c;
                ((Bundle)object4).putSerializable("data_key_resource_detectors", (Serializable)object2);
                object2 = this.h;
                ((BaseBundle)object4).putString("module_name", (String)object2);
                int n12 = this.g;
                ((BaseBundle)object4).putInt("season", n12);
                object2 = this.d;
                ((BaseBundle)object4).putString("ops", (String)object2);
                object3 = "page_from";
                object2 = this.f;
                ((BaseBundle)object4).putString((String)object3, (String)object2);
                ((Fragment)object5).setArguments((Bundle)object4);
                n8 = R$id.extension_container;
                ((w)object).s(n8, (Fragment)object5);
                this.k = object5;
                ((w)object).j();
            }
        }
    }

    public void initData(View object, Bundle object2) {
        String string2;
        int n8;
        Object object3 = "view";
        Intrinsics.h(object, (String)object3);
        super.initData((View)object, (Bundle)object2);
        object = this.getArguments();
        object2 = null;
        if (object != null) {
            object3 = "data_key_resource_detectors";
            object = ((Bundle)object).getSerializable((String)object3);
        } else {
            n8 = 0;
            object = null;
        }
        boolean bl = object instanceof Subject;
        if (bl) {
            object = (Subject)object;
        } else {
            n8 = 0;
            object = null;
        }
        this.c = object;
        object = this.getArguments();
        object3 = "ops";
        if (object != null) {
            object = ((BaseBundle)object).getString((String)object3);
        } else {
            n8 = 0;
            object = null;
        }
        this.d = (String)object;
        object = this.getArguments();
        if (object != null) {
            string2 = "id";
            object = ((BaseBundle)object).getString(string2);
        } else {
            n8 = 0;
            object = null;
        }
        this.e = (String)object;
        object = this.getArguments();
        if (object != null) {
            string2 = "module_name";
            object = ((BaseBundle)object).getString(string2);
        } else {
            n8 = 0;
            object = null;
        }
        this.h = (String)object;
        object = this.getArguments();
        if (object != null) {
            string2 = "season";
            n8 = ((BaseBundle)object).getInt(string2);
        } else {
            n8 = 1;
        }
        this.g = n8;
        object = this.getArguments();
        if (object != null) {
            object2 = ((BaseBundle)object).getString((String)object3);
        }
        this.d = (String)object2;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object2 = "page_from"))) == null) {
            object = "stream_detail";
        }
        this.f = object;
        object = this.getArguments();
        object2 = null;
        if (object != null) {
            object3 = "is_Intercept_detail";
            n8 = ((BaseBundle)object).getBoolean((String)object3) ? 1 : 0;
        } else {
            n8 = 0;
            object = null;
        }
        this.j = n8;
        object = this.c;
        if (object != null) {
            Intrinsics.e(object);
            this.z0((Subject)object);
        }
        if ((n8 = (int)(this.j ? 1 : 0)) != 0 && (object = (r)this.getMViewBinding()) != null && (object = ((r)object).e) != null) {
            ((AppCompatTextView)object).setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
        object = this.k0();
        object2 = ((MovieDetailViewModel)object).F();
        object3 = new o0(this, (MovieDetailViewModel)object);
        object = new SubjectMusicHeaderFragment$a((Function1)object3);
        ((LiveData)object2).j(this, (c0)object);
        object = this.j0().w();
        object2 = new p0(this);
        object3 = new SubjectMusicHeaderFragment$a((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
        this.v0();
    }

    public void initView(View object, Bundle object2) {
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = (r)this.getMViewBinding();
        if (object != null && (object = ((r)object).f) != null) {
            object2 = this.getContext();
            if (object2 != null) {
                int n8 = com.transsion.baseui.R$drawable.ic_tag_music;
                object2 = ((Context)object2).getDrawable(n8);
            } else {
                object2 = null;
            }
            ((AppCompatTextView)object).setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable)object2, null, null, null);
        }
        if ((object = (r)this.getMViewBinding()) != null && (object = ((r)object).c) != null) {
            object2 = new m0(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = (r)this.getMViewBinding()) != null && (object = ((r)object).g) != null) {
            object2 = new n0(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public r l0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = r.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void lazyLoadData() {
    }
}

