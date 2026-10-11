/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.util.b;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.play.detail.fragment.BaseBottomDialogFragment;
import com.transsion.player.longvideo.helper.o0;
import com.transsion.videodetail.VideoDetailAudioTrackSelectDialog$a;
import com.transsion.videodetail.VideoDetailAudioTrackSelectDialog$special$$inlined$activityViewModels$default$1;
import com.transsion.videodetail.VideoDetailAudioTrackSelectDialog$special$$inlined$activityViewModels$default$2;
import com.transsion.videodetail.adapter.a;
import com.transsion.videodetail.t0;
import com.transsion.videodetail.u0;
import com.transsion.videodetail.v0;
import com.transsion.videodetail.w0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import jg.c;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a$a;
import p6.d;

public final class VideoDetailAudioTrackSelectDialog
extends BaseBottomDialogFragment {
    private String b;
    private a c;
    private final Lazy d;
    private final Lazy e;
    private long f;
    private Function1 g;

    public VideoDetailAudioTrackSelectDialog() {
        Object object = Reflection.b(MovieDetailViewModel.class);
        Lambda lambda = new VideoDetailAudioTrackSelectDialog$special$$inlined$activityViewModels$default$1(this);
        Lambda lambda2 = new VideoDetailAudioTrackSelectDialog$special$$inlined$activityViewModels$default$2(this);
        this.d = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
        object = Reflection.b(o0.class);
        super(this);
        super(this);
        this.e = object = FragmentViewModelLazyKt.a(this, (KClass)object, lambda, lambda2);
    }

    public static /* synthetic */ Unit o0(VideoDetailAudioTrackSelectDialog videoDetailAudioTrackSelectDialog, List list2) {
        return VideoDetailAudioTrackSelectDialog.v0(videoDetailAudioTrackSelectDialog, list2);
    }

    public static /* synthetic */ void p0(VideoDetailAudioTrackSelectDialog videoDetailAudioTrackSelectDialog, View view) {
        VideoDetailAudioTrackSelectDialog.x0(videoDetailAudioTrackSelectDialog, view);
    }

    public static /* synthetic */ void q0(VideoDetailAudioTrackSelectDialog videoDetailAudioTrackSelectDialog, a a9, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        VideoDetailAudioTrackSelectDialog.y0(videoDetailAudioTrackSelectDialog, a9, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit r0(VideoDetailAudioTrackSelectDialog videoDetailAudioTrackSelectDialog, Pair pair) {
        return VideoDetailAudioTrackSelectDialog.w0(videoDetailAudioTrackSelectDialog, pair);
    }

    private final MovieDetailViewModel s0() {
        return (MovieDetailViewModel)this.d.getValue();
    }

    private final o0 t0() {
        return (o0)this.e.getValue();
    }

    private static final Unit v0(VideoDetailAudioTrackSelectDialog object, List object2) {
        Object object3;
        ArrayList<Object> arrayList = lg.a.a;
        if (object2 != null) {
            int bl = object2.size();
            object3 = bl;
        } else {
            boolean bl = false;
            object3 = null;
        }
        Object object4 = new StringBuilder();
        String string2 = "AudioTrack ---- use subtitle ";
        ((StringBuilder)object4).append(string2);
        ((StringBuilder)object4).append(object3);
        object3 = ((StringBuilder)object4).toString();
        object4 = "Audio_Subtitle";
        boolean bl = true;
        ((a$a)((Object)arrayList)).c((String)object4, (String)object3, bl);
        arrayList = new ArrayList<Object>();
        if (object2 != null) {
            boolean bl2;
            object2 = ((Iterable)object2).iterator();
            while (bl2 = object2.hasNext()) {
                object3 = (eu.a)object2.next();
                String string3 = ((eu.a)object3).b().getLanName();
                String string4 = ((eu.a)object3).b().getLan();
                int n8 = 9;
                object4 = new DubsInfo(null, string3, string4, false, n8, null);
                bl2 = ((eu.a)object3).f();
                ((DubsInfo)object4).setSelected(bl2);
                ((DubsInfo)object4).setSubtitle(bl);
                arrayList.add(object4);
            }
        }
        if ((object2 = (jx.c)((PageStatusFragment)object).getMViewBinding()) != null && (object2 = ((jx.c)object2).d) != null) {
            jg.c.g((View)object2);
        }
        if ((object = ((VideoDetailAudioTrackSelectDialog)object).c) != null) {
            ((BaseQuickAdapter)object).n1(arrayList);
        }
        return Unit.a;
    }

    private static final Unit w0(VideoDetailAudioTrackSelectDialog object, Pair object2) {
        int n8;
        Collection<DubsInfo> collection;
        int n9;
        if ((object2 = (Subject)((Pair)object2).getSecond()) != null && (object2 = ((Subject)object2).getDubs()) != null) {
            object2 = (Iterable)object2;
            n9 = CollectionsKt.v((Iterable)object2, 10);
            collection = new Collection<DubsInfo>(n9);
            object2 = object2.iterator();
            while ((n9 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                DubsInfo dubsInfo = (DubsInfo)object2.next();
                Object object3 = lg.a.a;
                String string2 = dubsInfo.getSubjectId();
                String string3 = ((VideoDetailAudioTrackSelectDialog)object).b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("The dubsInfo.id is ");
                stringBuilder.append(string2);
                stringBuilder.append(", the subjectId: $");
                stringBuilder.append(string3);
                string2 = stringBuilder.toString();
                int n10 = 2;
                stringBuilder = null;
                a$a.g((a$a)object3, string2, false, n10, null);
                object3 = dubsInfo.getSubjectId();
                string2 = ((VideoDetailAudioTrackSelectDialog)object).b;
                boolean bl = Intrinsics.c(object3, string2);
                dubsInfo.setSelected(bl);
                collection.add(dubsInfo);
            }
        } else {
            collection = CollectionsKt.l();
        }
        if ((n8 = collection.size()) > (n9 = 1)) {
            object2 = (jx.c)((PageStatusFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((jx.c)object2).d) != null) {
                jg.c.g(object2);
            }
            if ((object = ((VideoDetailAudioTrackSelectDialog)object).c) != null) {
                collection = collection;
                ((BaseQuickAdapter)object).n1(collection);
            }
        }
        return Unit.a;
    }

    private static final void x0(VideoDetailAudioTrackSelectDialog videoDetailAudioTrackSelectDialog, View view) {
        BaseBottomDialogFragment.m0(videoDetailAudioTrackSelectDialog, false, 1, null);
    }

    private static final void y0(VideoDetailAudioTrackSelectDialog videoDetailAudioTrackSelectDialog, a object, BaseQuickAdapter object2, View object3, int n8) {
        block10: {
            long l8;
            String string2;
            block9: {
                string2 = "<unused var>";
                Intrinsics.h(object2, string2);
                Intrinsics.h(object3, string2);
                l8 = videoDetailAudioTrackSelectDialog.f;
                long l9 = 0L;
                long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
                if (l10 == false) break block9;
                l8 = System.currentTimeMillis();
                l9 = videoDetailAudioTrackSelectDialog.f;
                long l11 = (l8 -= l9) - (l9 = 1000L);
                l10 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                if (l10 <= 0) break block10;
            }
            videoDetailAudioTrackSelectDialog.f = l8 = System.currentTimeMillis();
            object2 = (DubsInfo)((BaseQuickAdapter)object).getItem(n8);
            boolean bl = ((DubsInfo)object2).isSubtitle();
            string2 = null;
            boolean bl2 = true;
            if (bl) {
                object = (List)videoDetailAudioTrackSelectDialog.t0().c().f();
                if (object != null) {
                    object = ((Iterable)object).iterator();
                    while (bl = object.hasNext()) {
                        String string3;
                        object3 = (eu.a)object.next();
                        Object object4 = ((eu.a)object3).b().getLan();
                        n8 = Intrinsics.c(object4, string3 = ((DubsInfo)object2).getLanCode()) ? 1 : 0;
                        if (n8 != 0) {
                            ((eu.a)object3).l(bl2);
                            object4 = lg.a.a;
                            string3 = ((eu.a)object3).b().getLanName();
                            String string4 = ((eu.a)object3).b().getLan();
                            boolean bl3 = ((eu.a)object3).d();
                            StringBuilder stringBuilder = new StringBuilder();
                            String string5 = "\u8be6\u60c5\u9875 \u5b57\u5e55\u9009\u62e9\u4e86, name:";
                            stringBuilder.append(string5);
                            stringBuilder.append(string3);
                            string3 = ", ";
                            stringBuilder.append(string3);
                            stringBuilder.append(string4);
                            stringBuilder.append(string3);
                            stringBuilder.append(bl3);
                            string3 = stringBuilder.toString();
                            string4 = "Audio_Subtitle";
                            ((a$a)object4).c(string4, string3, bl2);
                            object4 = videoDetailAudioTrackSelectDialog.t0().b();
                            ((b0)object4).n(object3);
                            continue;
                        }
                        ((eu.a)object3).l(false);
                    }
                }
            } else {
                object2 = videoDetailAudioTrackSelectDialog.g;
                if (object2 != null) {
                    object = ((BaseQuickAdapter)object).getItem(n8);
                    object2.invoke(object);
                }
            }
            object = null;
            BaseBottomDialogFragment.m0(videoDetailAudioTrackSelectDialog, false, bl2 ? 1 : 0, null);
        }
    }

    public final void A0(String string2) {
        Intrinsics.h(string2, "subjectId");
        this.b = string2;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
        block10: {
            Object object;
            int n8;
            w0 w02;
            Object object2;
            block9: {
                boolean bl;
                Object object3;
                Object object4;
                object2 = (jx.c)this.getMViewBinding();
                int n9 = 0;
                w02 = null;
                n8 = 1;
                if (object2 != null) {
                    int n10;
                    object = ((jx.c)object2).c;
                    object4 = new t0(this);
                    ((View)object).setOnClickListener((View.OnClickListener)object4);
                    object = ((jx.c)object2).d;
                    Intrinsics.g(object, "pbLoading");
                    jg.c.k((View)object);
                    object = ((jx.c)object2).e;
                    object4 = this.getContext();
                    if (object4 != null && (n10 = com.transsion.baseui.util.b.a((Context)object4)) == n8) {
                        object3 = this.requireContext();
                        int n11 = 2;
                        object4 = new NpaGridLayoutManager((Context)object3, n11);
                    } else {
                        object3 = this.requireContext();
                        object4 = new NpaLinearLayoutManager((Context)object3, n8, false);
                    }
                    ((RecyclerView)object).setLayoutManager((RecyclerView$m)object4);
                    object2 = ((jx.c)object2).e;
                    this.c = object = new a();
                    object4 = new u0(this, (a)object);
                    ((BaseQuickAdapter)object).w1((d)object4);
                    ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
                }
                object2 = this.s0();
                object = ((MovieDetailViewModel)object2).F();
                object4 = new v0(this);
                object3 = new VideoDetailAudioTrackSelectDialog$a((Function1)object4);
                ((LiveData)object).j(this, (c0)object3);
                object2 = (Pair)((MovieDetailViewModel)object2).F().f();
                if (object2 == null) break block9;
                object = (Subject)((Pair)object2).getSecond();
                if (object != null) {
                    object = ((Subject)object).getDubs();
                } else {
                    bl = false;
                    object = null;
                }
                object = (Collection)object;
                if (object == null || (bl = object.isEmpty())) break block9;
                if ((object2 = (Subject)((Pair)object2).getSecond()) != null && (object2 = ((Subject)object2).getDubs()) != null) {
                    n9 = object2.size();
                }
                if (n9 > n8) break block10;
            }
            object2 = lg.a.a;
            object = "AudioTrack try use subtitle~~~";
            ((a$a)object2).c("Audio_Subtitle", (String)object, n8 != 0);
            object2 = this.t0().c();
            w02 = new w0(this);
            VideoDetailAudioTrackSelectDialog$a videoDetailAudioTrackSelectDialog$a = new VideoDetailAudioTrackSelectDialog$a(w02);
            ((LiveData)object2).j(this, videoDetailAudioTrackSelectDialog$a);
        }
    }

    public void initViewModel() {
    }

    public void retryLoadData() {
    }

    public jx.c u0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = jx.c.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public final void z0(Function1 function1) {
        this.g = function1;
    }
}

