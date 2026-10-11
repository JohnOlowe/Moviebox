/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.fragment;

import ak.k;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.audio.adapter.c$a;
import com.transsion.audio.fragment.AudioBottomSheetFragment;
import com.transsion.audio.fragment.RecentListFragment$a;
import com.transsion.audio.fragment.RecentListFragment$b;
import com.transsion.audio.fragment.RecentListFragment$c;
import com.transsion.audio.fragment.e;
import com.transsion.audio.fragment.f;
import com.transsion.audio.fragment.g;
import com.transsion.audio.player.AudioPlayer;
import com.transsion.audio.viewmodel.HistoryListManager;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f$a;
import com.transsion.room.api.IAudioApi;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import mo.c;
import mo.d;
import uh.b;
import uh.b$a;

public final class RecentListFragment
extends BaseFragment
implements com.transsion.player.orplayer.f {
    public static final RecentListFragment$a e;
    private com.transsion.audio.adapter.c a;
    private final Lazy b;
    private String c;
    private AtomicBoolean d;

    static {
        RecentListFragment$a recentListFragment$a;
        e = recentListFragment$a = new RecentListFragment$a(null);
    }

    public RecentListFragment() {
        Object object = new e();
        this.b = object = LazyKt.b((Function0)object);
        this.c = "";
        this.d = object = new AtomicBoolean(false);
    }

    public static /* synthetic */ IAudioApi a0() {
        return RecentListFragment.mAudioApi_delegate$lambda$0();
    }

    public static /* synthetic */ Unit b0(RecentListFragment recentListFragment, List list2) {
        return RecentListFragment.i0(recentListFragment, list2);
    }

    public static /* synthetic */ void c0(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        RecentListFragment.k0(baseQuickAdapter, view, n8);
    }

    public static final /* synthetic */ void d0(RecentListFragment recentListFragment, com.transsion.audio.adapter.c c9, AudioBean audioBean) {
        recentListFragment.f0(c9, audioBean);
    }

    public static final /* synthetic */ AtomicBoolean e0(RecentListFragment recentListFragment) {
        return recentListFragment.d;
    }

    private final void f0(com.transsion.audio.adapter.c c9, AudioBean audioBean) {
        Object object;
        int n8;
        int n9 = audioBean.getStatus();
        if (n9 == (n8 = 3)) {
            object = AudioPlayer.i.a();
            ((AudioPlayer)object).T();
        }
        if ((object = this.a) == null) {
            Intrinsics.z("mAdapter");
            n9 = 0;
            object = null;
        }
        n8 = c9.g0(audioBean);
        ((RecyclerView$Adapter)object).notifyItemRemoved(n8);
        c9.getData().remove(audioBean);
        HistoryListManager.e.b().o(audioBean);
    }

    private final IAudioApi getMAudioApi() {
        return (IAudioApi)this.b.getValue();
    }

    private final void h0() {
        b0 b02 = HistoryListManager.e.b().p();
        f f9 = new f(this);
        RecentListFragment$c recentListFragment$c = new RecentListFragment$c(f9);
        b02.j(this, recentListFragment$c);
    }

    private static final Unit i0(RecentListFragment recentListFragment, List list2) {
        recentListFragment.l0(list2);
        return Unit.a;
    }

    private final void j0() {
        Object object = this.getParentFragment();
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.audio.fragment.AudioBottomSheetFragment");
        object = (AudioBottomSheetFragment)object;
        Object object2 = (bj.b)this.getMViewBinding();
        if (object2 != null && (object2 = ((bj.b)object2).b) != null && (object2 = ((View)object2).getLayoutParams()) != null) {
            int n8 = ((AudioBottomSheetFragment)object).D0();
            float f9 = 48.0f;
            int n9 = a0.a(f9);
            ((ViewGroup.LayoutParams)object2).height = n8 -= n9;
        }
        if ((object = (bj.b)this.getMViewBinding()) != null && (object = ((bj.b)object).b) != null) {
            Context context = this.getContext();
            object2 = new LinearLayoutManager(context);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
        }
        object2 = new ArrayList();
        object = new com.transsion.audio.adapter.c((List)object2);
        object2 = new g();
        ((BaseQuickAdapter)object).w1((p6.d)object2);
        object2 = new RecentListFragment$b(this, (com.transsion.audio.adapter.c)object);
        ((com.transsion.audio.adapter.c)object).I1((c$a)object2);
        this.a = object;
        object = (bj.b)this.getMViewBinding();
        if (object != null && (object = ((bj.b)object).b) != null) {
            object2 = this.a;
            if (object2 == null) {
                Intrinsics.z("mAdapter");
                object2 = null;
            }
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        }
    }

    private static final void k0(BaseQuickAdapter object, View object2, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "view";
        Intrinsics.h(object2, string2);
        object = ((BaseQuickAdapter)object).getItem(n8);
        boolean bl = object instanceof AudioBean;
        if (bl) {
            object2 = ((AudioBean)(object = (AudioBean)object)).getPostId();
            bl = TextUtils.isEmpty((CharSequence)object2);
            if (bl) {
                uh.b.a.e("This page is unavailable");
                return;
            }
            object2 = TheRouter.c("/post/detail");
            string2 = "audio_list";
            object2 = ((Navigator)object2).K("page_from", string2);
            object = ((AudioBean)object).getPostId();
            object = ((Navigator)object2).K("id", (String)object);
            object2 = MediaType.AUDIO.getValue();
            String string3 = "media_type";
            object = ((Navigator)object).K(string3, (String)object2);
            object2 = "video_load_more";
            n8 = 1;
            object = ((Navigator)object).z((String)object2, n8 != 0);
            k.p((Navigator)object);
        }
    }

    private final void l0(List object) {
        boolean bl;
        String string2 = "mAdapter";
        com.transsion.audio.adapter.c c9 = null;
        if (object != null && !(bl = object.isEmpty())) {
            com.transsion.audio.adapter.c c10 = this.a;
            if (c10 == null) {
                Intrinsics.z(string2);
            } else {
                c9 = c10;
            }
            object = (Collection)object;
            c9.n1((Collection)object);
            return;
        }
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        r6.f.u(((BaseQuickAdapter)object).h0(), false, 1, null);
    }

    private final void loadData() {
        HistoryListManager.e.b().r();
    }

    private static final IAudioApi mAudioApi_delegate$lambda$0() {
        Object[] objectArray = new Object[]{};
        return (IAudioApi)TheRouter.d(IAudioApi.class, objectArray);
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, d d9) {
        f$a.a(this, bl, n8, n9, d9);
    }

    public bj.b g0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = bj.b.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initPlayer() {
        f$a.b(this);
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        this.j0();
        this.h0();
    }

    public void lazyLoadData() {
        this.loadData();
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e e9) {
        f$a.c(this, e9);
    }

    public void onBufferedPosition(long l8, ao.e e9) {
        f$a.d(this, l8, e9);
    }

    public void onCompletion(ao.e e9) {
        boolean bl;
        f$a.e(this, e9);
        Object object = this.a;
        String string2 = "mAdapter";
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((Iterable)((BaseQuickAdapter)object).getData()).iterator();
        int n8 = 0;
        String string3 = null;
        while (bl = object.hasNext()) {
            int n9;
            Object object2;
            Object object3 = object.next();
            int n10 = n8 + 1;
            if (n8 < 0) {
                CollectionsKt.u();
            }
            object3 = (AudioBean)object3;
            if (e9 != null) {
                object2 = e9.k();
            } else {
                n9 = 0;
                object2 = null;
            }
            String string4 = ((AudioBean)object3).getAudioUrl();
            n9 = TextUtils.equals((CharSequence)object2, string4);
            if (n9 != 0) {
                n9 = 6;
                ((AudioBean)object3).setStatus(n9);
                object2 = this.a;
                if (object2 == null) {
                    Intrinsics.z(string2);
                    n9 = 0;
                    object2 = null;
                }
                ((RecyclerView$Adapter)object2).notifyItemChanged(n8, object3);
                if (e9 != null) {
                    string3 = e9.k();
                } else {
                    n8 = 0;
                    string3 = null;
                }
                this.c = string3;
            }
            n8 = n10;
        }
    }

    public void onFocusChange(boolean bl) {
        f$a.g(this, bl);
    }

    public void onIsPlayingChanged(boolean bl) {
        f$a.h(this, bl);
    }

    public void onLoadingBegin(ao.e e9) {
        f$a.i(this, e9);
    }

    public void onLoadingEnd(ao.e e9) {
        f$a.k(this, e9);
    }

    public void onLoadingProgress(int n8, float f9, ao.e e9) {
        f$a.m(this, n8, f9, e9);
    }

    public void onLoopingStart() {
        f$a.o(this);
    }

    public void onMediaItemTransition(String string2) {
        f$a.p(this, string2);
    }

    public void onPause() {
        super.onPause();
        IAudioApi iAudioApi = this.getMAudioApi();
        if (iAudioApi != null) {
            iAudioApi.removePlayerListener(this);
        }
    }

    public void onPlayError(PlayError iterator, ao.e object) {
        boolean bl;
        Intrinsics.h(iterator, "errorInfo");
        f$a.q(this, (PlayError)((Object)iterator), (ao.e)object);
        object = uh.b.a;
        iterator = String.valueOf(((PlayError)((Object)iterator)).getErrorMessage());
        ((b$a)object).e((CharSequence)((Object)iterator));
        iterator = this.a;
        object = null;
        String string2 = "mAdapter";
        if (iterator == null) {
            Intrinsics.z(string2);
            iterator = null;
        }
        iterator = ((Iterable)((BaseQuickAdapter)((Object)iterator)).getData()).iterator();
        int n8 = 0;
        while (bl = iterator.hasNext()) {
            int n9;
            int n10;
            Object object2 = iterator.next();
            int n11 = n8 + 1;
            if (n8 < 0) {
                CollectionsKt.u();
            }
            if ((n10 = ((AudioBean)(object2 = (AudioBean)object2)).getStatus()) == (n9 = 3)) {
                n10 = 7;
                ((AudioBean)object2).setStatus(n10);
                com.transsion.audio.adapter.c c9 = this.a;
                if (c9 == null) {
                    Intrinsics.z(string2);
                    n10 = 0;
                    c9 = null;
                }
                c9.notifyItemChanged(n8, object2);
            }
            n8 = n11;
        }
    }

    public void onPlayerRelease(ao.e e9) {
        f$a.t(this, e9);
    }

    public void onPlayerReset() {
        f$a.v(this);
    }

    public void onPrepare(ao.e e9) {
        f$a.w(this, e9);
        Iterator iterator = this.c;
        String string2 = e9 != null ? e9.k() : null;
        boolean bl = TextUtils.equals((CharSequence)((Object)iterator), string2);
        if (!bl) {
            boolean bl2;
            iterator = this.a;
            string2 = "mAdapter";
            if (iterator == null) {
                Intrinsics.z(string2);
                bl = false;
                iterator = null;
            }
            iterator = ((Iterable)((BaseQuickAdapter)((Object)iterator)).getData()).iterator();
            int n8 = 0;
            String string3 = null;
            while (bl2 = iterator.hasNext()) {
                String string4;
                Object object;
                int n9;
                Object object2 = iterator.next();
                int n10 = n8 + 1;
                if (n8 < 0) {
                    CollectionsKt.u();
                }
                if ((n9 = TextUtils.equals((CharSequence)(object = this.c), string4 = ((AudioBean)(object2 = (AudioBean)object2)).getAudioUrl())) != 0) {
                    n9 = 4;
                    ((AudioBean)object2).setStatus(n9);
                    object = this.a;
                    if (object == null) {
                        Intrinsics.z(string2);
                        n9 = 0;
                        object = null;
                    }
                    ((RecyclerView$Adapter)object).notifyItemChanged(n8, object2);
                    if (e9 != null) {
                        string3 = e9.k();
                    } else {
                        n8 = 0;
                        string3 = null;
                    }
                    this.c = string3;
                }
                n8 = n10;
            }
        }
    }

    public void onProgress(long l8, ao.e e9) {
        boolean bl;
        f$a.y(this, l8, e9);
        Object object = this.a;
        String string2 = "mAdapter";
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((Iterable)((BaseQuickAdapter)object).getData()).iterator();
        int n8 = 0;
        while (bl = object.hasNext()) {
            Object object2 = object.next();
            int n9 = n8 + 1;
            if (n8 < 0) {
                CollectionsKt.u();
            }
            object2 = (AudioBean)object2;
            Object object3 = this.c;
            int n10 = TextUtils.isEmpty((CharSequence)object3);
            if (n10 != 0) {
                if (e9 != null) {
                    object3 = e9.k();
                } else {
                    n10 = 0;
                    object3 = null;
                }
                this.c = object3;
            }
            object3 = this.c;
            String string3 = e9 != null ? e9.k() : null;
            n10 = TextUtils.equals((CharSequence)object3, string3);
            if (n10 == 0 && (n10 = TextUtils.equals((CharSequence)(object3 = this.c), string3 = ((AudioBean)object2).getAudioUrl())) != 0) {
                n10 = 4;
                ((AudioBean)object2).setStatus(n10);
                object3 = this.a;
                if (object3 == null) {
                    Intrinsics.z(string2);
                    n10 = 0;
                    object3 = null;
                }
                ((RecyclerView$Adapter)object3).notifyItemChanged(n8, object2);
                if (e9 != null) {
                    object3 = e9.k();
                } else {
                    n10 = 0;
                    object3 = null;
                }
                this.c = object3;
            }
            if (e9 != null) {
                object3 = e9.k();
            } else {
                n10 = 0;
                object3 = null;
            }
            string3 = ((AudioBean)object2).getAudioUrl();
            n10 = TextUtils.equals((CharSequence)object3, string3);
            if (n10 != 0 && (n10 = (int)(((AtomicBoolean)(object3 = this.d)).get() ? 1 : 0)) == 0) {
                object3 = l8;
                ((AudioBean)object2).setReadProcess((Long)object3);
                n10 = 3;
                ((AudioBean)object2).setStatus(n10);
                object3 = this.a;
                if (object3 == null) {
                    Intrinsics.z(string2);
                    n10 = 0;
                    object3 = null;
                }
                ((RecyclerView$Adapter)object3).notifyItemChanged(n8, object2);
            }
            n8 = n9;
        }
    }

    public void onRenderFirstFrame() {
        f$a.A(this);
    }

    public void onResume() {
        super.onResume();
        IAudioApi iAudioApi = this.getMAudioApi();
        if (iAudioApi != null) {
            iAudioApi.addPlayerListener(this);
        }
    }

    public void onSetDataSource() {
        f$a.B(this);
    }

    public void onTracksAudioBitrateChange(int n8) {
        f$a.C(this, n8);
    }

    public void onTracksChange(c c9) {
        f$a.D(this, c9);
    }

    public void onTracksVideoBitrateChange(int n8) {
        f$a.E(this, n8);
    }

    public void onVideoPause(ao.e e9) {
        f$a.F(this, e9);
    }

    public void onVideoSizeChanged(int n8, int n9) {
        f$a.H(this, n8, n9);
    }

    public void onVideoStart(ao.e e9) {
        f$a.I(this, e9);
    }

    public void setOnSeekCompleteListener() {
        f$a.K(this);
    }
}

