/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import android.content.Context;
import android.content.res.Resources;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.DiffUtil$a;
import androidx.recyclerview.widget.DiffUtil$d;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baselib.db.music.MusicLikedDbBean;
import com.transsion.baseui.fragment.LazyFragment;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.music.MusicFloatManager;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.f$a;
import com.transsion.videodetail.R$id;
import com.transsion.videodetail.R$string;
import com.transsion.videodetail.music.bean.MusicLikedItemStateEnum;
import com.transsion.videodetail.music.bean.MusicLikedMultiItemEntity;
import com.transsion.videodetail.music.bean.MusicLikedUITypeEnum;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel;
import com.transsion.videodetail.music.ui.BaseMusicLikedFragment$a;
import com.transsion.videodetail.music.ui.BaseMusicLikedFragment$b;
import com.transsion.videodetail.music.ui.BaseMusicLikedFragment$c;
import com.transsion.videodetail.music.ui.BaseMusicLikedFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.videodetail.music.ui.BaseMusicLikedFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.videodetail.music.ui.a;
import com.transsion.videodetail.music.ui.b;
import com.transsion.videodetail.music.ui.c;
import com.transsion.videodetail.music.ui.d;
import hj.i;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import jx.e;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

public abstract class BaseMusicLikedFragment
extends LazyFragment
implements f {
    private com.transsion.videodetail.music.adapter.a a;
    private final Lazy b;
    private ao.e c;

    public BaseMusicLikedFragment() {
        Object object = Reflection.b(MusicLikedFragmentViewModel.class);
        BaseMusicLikedFragment$special$$inlined$activityViewModels$default$1 baseMusicLikedFragment$special$$inlined$activityViewModels$default$1 = new BaseMusicLikedFragment$special$$inlined$activityViewModels$default$1(this);
        BaseMusicLikedFragment$special$$inlined$activityViewModels$default$2 baseMusicLikedFragment$special$$inlined$activityViewModels$default$2 = new BaseMusicLikedFragment$special$$inlined$activityViewModels$default$2(this);
        this.b = object = FragmentViewModelLazyKt.a(this, (KClass)object, baseMusicLikedFragment$special$$inlined$activityViewModels$default$1, baseMusicLikedFragment$special$$inlined$activityViewModels$default$2);
    }

    private final void A0() {
        Object object = (e)this.getMViewBinding();
        if (object != null && (object = ((e)object).d) != null) {
            Object object2 = ((View)object).getContext();
            Object object3 = new LinearLayoutManager((Context)object2);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
            object3 = new BaseMusicLikedFragment$b();
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object3);
            object2 = this.x0();
            this.a = object3 = new com.transsion.videodetail.music.adapter.a((MusicLikedUITypeEnum)((Object)object2));
            object2 = new a(this);
            ((BaseQuickAdapter)object3).w1((p6.d)object2);
            int n8 = R$id.ivNextPlay;
            object2 = new int[]{n8};
            ((BaseQuickAdapter)object3).l((int[])object2);
            object2 = new b(this);
            ((BaseQuickAdapter)object3).s1((p6.b)object2);
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object3);
        }
    }

    private static final void B0(BaseMusicLikedFragment baseMusicLikedFragment, BaseQuickAdapter object, View object2, int n8) {
        boolean bl;
        Intrinsics.h(object, "adapter");
        String string2 = "<unused var>";
        Intrinsics.h(object2, string2);
        object = ((BaseQuickAdapter)object).getItem(n8);
        boolean bl2 = object instanceof MusicLikedMultiItemEntity;
        n8 = 0;
        String string3 = null;
        if (bl2) {
            object = (MusicLikedMultiItemEntity)object;
        } else {
            bl = false;
            object = null;
        }
        if (object != null) {
            object2 = ((MusicLikedMultiItemEntity)object).getMusicLikedDbBean();
            if (object2 != null) {
                object2 = ((MusicLikedDbBean)object2).getSubjectId();
            } else {
                bl2 = false;
                object2 = null;
            }
            object = ((MusicLikedMultiItemEntity)object).getMusicLikedDbBean();
            if (object != null) {
                string3 = ((MusicLikedDbBean)object).getPath();
            }
            bl = true;
            baseMusicLikedFragment.G0((String)object2, string3, bl);
        }
    }

    private static final void C0(BaseMusicLikedFragment baseMusicLikedFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "view");
        baseMusicLikedFragment.F0(baseQuickAdapter, view, n8);
    }

    private static final Unit D0(BaseMusicLikedFragment object, List object2) {
        int n8;
        Object object3 = object2;
        object3 = (Collection)object2;
        if (object3 != null && (n8 = object3.isEmpty()) == 0) {
            super.L0();
            Object object4 = kx.a.a;
            Object object5 = ((PageStatusFragment)object).getClassTag();
            Object object6 = new StringBuilder();
            ((StringBuilder)object6).append((String)object5);
            ((StringBuilder)object6).append(" --> initViewModel() --> \u589e\u91cf\u66f4\u65b0\u6536\u85cf\u5217\u8868");
            object5 = ((StringBuilder)object6).toString();
            ((kx.a)object4).a((String)object5);
            object4 = ((BaseMusicLikedFragment)object).a;
            if (object4 != null) {
                object6 = ((BaseQuickAdapter)object4).getData();
                object5 = new com.transsion.videodetail.music.adapter.b((List)object6, (List)object2);
                object5 = DiffUtil.b((DiffUtil$a)object5);
                object6 = "calculateDiff(...)";
                Intrinsics.g(object5, (String)object6);
                ((BaseQuickAdapter)object4).q1((List)object2);
                ((DiffUtil$d)object5).c((RecyclerView$Adapter)object4);
            }
            if ((object4 = ((BaseMusicLikedFragment)object).a) != null) {
                ((BaseQuickAdapter)object4).n1((Collection)object3);
            }
            int n9 = object2.size();
            object3 = ((Fragment)object).getResources();
            n8 = R$string.music_videos;
            object3 = ((Resources)object3).getString(n8);
            object4 = new StringBuilder();
            ((StringBuilder)object4).append(n9);
            ((StringBuilder)object4).append(" ");
            ((StringBuilder)object4).append((String)object3);
            object2 = ((StringBuilder)object4).toString();
            object3 = (e)((PageStatusFragment)object).getMViewBinding();
            if (object3 != null && (object3 = ((e)object3).g) != null) {
                ((TextView)object3).setText((CharSequence)object2);
            }
            ((BaseMusicLikedFragment)object).E0();
            object2 = ((BaseMusicLikedFragment)object).c;
            super.I0((ao.e)object2);
        } else {
            ((BaseMusicLikedFragment)object).showEmpty();
            object = ((BaseMusicLikedFragment)object).a;
            if (object != null) {
                boolean bl = false;
                object2 = null;
                ((BaseQuickAdapter)object).n1(null);
            }
        }
        return Unit.a;
    }

    private final void I0(ao.e object) {
        int n8 = 0;
        if (object == null) {
            object = this.a;
            if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                boolean bl;
                object = ((Iterable)object).iterator();
                while (bl = object.hasNext()) {
                    MusicLikedItemStateEnum musicLikedItemStateEnum;
                    Object object2;
                    Object object3 = object.next();
                    int n9 = n8 + 1;
                    if (n8 < 0) {
                        CollectionsKt.u();
                    }
                    if ((object2 = ((MusicLikedMultiItemEntity)(object3 = (MusicLikedMultiItemEntity)object3)).getState()) == (musicLikedItemStateEnum = MusicLikedItemStateEnum.PLAYING)) {
                        object2 = MusicLikedItemStateEnum.NONE;
                        ((MusicLikedMultiItemEntity)object3).setState((MusicLikedItemStateEnum)((Object)object2));
                        object2 = this.a;
                        if (object2 != null) {
                            ((RecyclerView$Adapter)object2).notifyItemChanged(n8, object3);
                        }
                    }
                    n8 = n9;
                }
            }
            return;
        }
        Object object4 = this.a;
        if (object4 != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null) {
            boolean bl;
            object4 = ((Iterable)object4).iterator();
            while (bl = object4.hasNext()) {
                boolean bl2;
                MusicLikedItemStateEnum musicLikedItemStateEnum;
                Object object5;
                Object object6 = object4.next();
                int n10 = n8 + 1;
                if (n8 < 0) {
                    CollectionsKt.u();
                }
                if ((object5 = ((MusicLikedMultiItemEntity)(object6 = (MusicLikedMultiItemEntity)object6)).getState()) == (musicLikedItemStateEnum = MusicLikedItemStateEnum.PLAYING)) {
                    object5 = MusicLikedItemStateEnum.NONE;
                    ((MusicLikedMultiItemEntity)object6).setState((MusicLikedItemStateEnum)((Object)object5));
                    object5 = this.a;
                    if (object5 != null) {
                        ((RecyclerView$Adapter)object5).notifyItemChanged(n8, object6);
                    }
                }
                object5 = ((MusicLikedMultiItemEntity)object6).getMusicLikedDbBean();
                String string2 = null;
                if (object5 != null) {
                    object5 = ((MusicLikedDbBean)object5).getSubjectId();
                } else {
                    bl2 = false;
                    object5 = null;
                }
                MediaItem mediaItem = ((ao.e)object).i();
                if (mediaItem != null) {
                    string2 = mediaItem.getSubjectId();
                }
                if (bl2 = TextUtils.equals((CharSequence)object5, string2)) {
                    ((MusicLikedMultiItemEntity)object6).setState(musicLikedItemStateEnum);
                    object5 = this.a;
                    if (object5 != null) {
                        ((RecyclerView$Adapter)object5).notifyItemChanged(n8, object6);
                    }
                    if ((object6 = (e)this.getMViewBinding()) != null && (object6 = ((e)object6).d) != null && (object6 = ((RecyclerView)object6).getLayoutManager()) != null) {
                        ((RecyclerView$m)object6).scrollToPosition(n8);
                    }
                }
                n8 = n10;
            }
        }
    }

    private final void J0(ao.e e9) {
        Object object;
        boolean bl = false;
        Object object2 = null;
        object = e9 != null && (object = e9.i()) != null ? ((MediaItem)object).getSubjectId() : null;
        Object object3 = this.c;
        if (object3 != null && (object3 = ((ao.e)object3).i()) != null) {
            object2 = ((MediaItem)object3).getSubjectId();
        }
        if (bl = TextUtils.equals((CharSequence)object, object2)) {
            return;
        }
        this.c = e9;
        object2 = kx.a.a;
        object = this.getClassTag();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object);
        ((StringBuilder)object3).append(" --> refreshStateView() --> \u97f3\u4e50\u5207\u6362\u4e86");
        object = ((StringBuilder)object3).toString();
        ((kx.a)object2).a((String)object);
        this.H0(e9);
        this.I0(e9);
    }

    private final void L0() {
        MusicLikedUITypeEnum musicLikedUITypeEnum;
        Object object = (e)this.getMViewBinding();
        int n8 = 8;
        if (object != null && (object = ((e)object).e) != null) {
            ((View)object).setVisibility(n8);
        }
        if ((object = (e)this.getMViewBinding()) != null && (object = ((e)object).b) != null) {
            ((View)object).setVisibility(n8);
        }
        if ((object = (e)this.getMViewBinding()) != null && (object = ((e)object).d) != null) {
            ((View)object).setVisibility(0);
        }
        if ((object = this.x0()) == (musicLikedUITypeEnum = MusicLikedUITypeEnum.MUSIC_DETAIL)) {
            object = (e)this.getMViewBinding();
            if (object != null && (object = ((e)object).g) != null) {
                ((View)object).setVisibility(n8);
            }
            if ((object = (e)this.getMViewBinding()) != null && (object = ((e)object).f) != null) {
                ((View)object).setVisibility(n8);
            }
        } else {
            object = (e)this.getMViewBinding();
            if (object != null && (object = ((e)object).g) != null) {
                ((View)object).setVisibility(0);
            }
            if ((object = (e)this.getMViewBinding()) != null && (object = ((e)object).f) != null) {
                ((View)object).setVisibility(0);
            }
        }
    }

    public static /* synthetic */ void k0(BaseMusicLikedFragment baseMusicLikedFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        BaseMusicLikedFragment.C0(baseMusicLikedFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void l0(BaseMusicLikedFragment baseMusicLikedFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        BaseMusicLikedFragment.B0(baseMusicLikedFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void m0(View view) {
        BaseMusicLikedFragment.z0(view);
    }

    public static /* synthetic */ Unit n0(BaseMusicLikedFragment baseMusicLikedFragment, List list2) {
        return BaseMusicLikedFragment.D0(baseMusicLikedFragment, list2);
    }

    private final void showLoading() {
        int n8;
        Object object = (e)this.getMViewBinding();
        if (object != null && (object = ((e)object).e) != null) {
            n8 = 0;
            ((View)object).setVisibility(0);
        }
        object = (e)this.getMViewBinding();
        n8 = 8;
        if (object != null && (object = ((e)object).b) != null) {
            ((View)object).setVisibility(n8);
        }
        if ((object = (e)this.getMViewBinding()) != null && (object = ((e)object).g) != null) {
            ((View)object).setVisibility(n8);
        }
        if ((object = (e)this.getMViewBinding()) != null && (object = ((e)object).f) != null) {
            ((View)object).setVisibility(n8);
        }
        if ((object = (e)this.getMViewBinding()) != null && (object = ((e)object).d) != null) {
            ((View)object).setVisibility(n8);
        }
    }

    private static final void z0(View view) {
    }

    public abstract void E0();

    public abstract void F0(BaseQuickAdapter var1, View var2, int var3);

    public abstract void G0(String var1, String var2, boolean var3);

    public abstract void H0(ao.e var1);

    public final void K0(String string2, boolean bl) {
        Intrinsics.h(string2, "pageName");
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        String string3 = bl ? "item" : "play_all";
        linkedHashMap.put("action", string3);
        i.a.p(string2, linkedHashMap);
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, mo.d d9) {
        f$a.a(this, bl, n8, n9, d9);
    }

    public abstract String getPageName();

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        Object object;
        Object object2 = this.getActivity();
        boolean bl = object2 instanceof AppCompatActivity;
        object2 = bl ? (AppCompatActivity)object2 : null;
        if (object2 != null) {
            object2 = ((ComponentActivity)object2).getLifecycle();
            object = new BaseMusicLikedFragment$a(this);
            ((Lifecycle)object2).a((t)object);
        }
        if ((object2 = (e)this.getMViewBinding()) != null && (object2 = ((e)object2).b) != null) {
            object = new d();
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
    }

    public void initPlayer() {
        f$a.b(this);
    }

    public void initViewData() {
        this.A0();
    }

    public void initViewModel() {
        LiveData liveData = this.u0().C();
        c c9 = new c(this);
        BaseMusicLikedFragment$c baseMusicLikedFragment$c = new BaseMusicLikedFragment$c(c9);
        liveData.j(this, baseMusicLikedFragment$c);
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public void lazyLoadData() {
    }

    public void loadDefaultData() {
        super.loadDefaultData();
        this.showLoading();
    }

    public hj.b newLogViewConfig() {
        String string2 = this.getPageName();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public final MusicLikedMultiItemEntity o0() {
        Object object = this.a;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            int n8 = 0;
            Object object2 = null;
            while (bl = object.hasNext()) {
                Object object3 = object.next();
                int n9 = n8 + 1;
                if (n8 < 0) {
                    CollectionsKt.u();
                }
                object3 = (MusicLikedMultiItemEntity)object3;
                object2 = this.c;
                if (object2 != null && (object2 = ((ao.e)object2).i()) != null) {
                    object2 = ((MediaItem)object2).getSubjectId();
                } else {
                    n8 = 0;
                    object2 = null;
                }
                Object object4 = ((MusicLikedMultiItemEntity)object3).getMusicLikedDbBean();
                object4 = object4 != null ? ((MusicLikedDbBean)object4).getSubjectId() : null;
                n8 = TextUtils.equals((CharSequence)object2, (CharSequence)object4) ? 1 : 0;
                if (n8 != 0) {
                    return object3;
                }
                n8 = n9;
            }
        }
        return null;
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e e9) {
        f$a.c(this, e9);
    }

    public void onBufferedPosition(long l8, ao.e e9) {
        f$a.d(this, l8, e9);
    }

    public void onCompletion(ao.e e9) {
        f$a.e(this, e9);
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        this.u0().y("onConnected()");
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = kx.a.a;
        String string2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onCreate() --> \u97f3\u4e50\u6536\u85cf\u5217\u8868");
        string2 = stringBuilder.toString();
        ((kx.a)object).a(string2);
        MusicFloatManager.h.b().k(this);
    }

    public void onDestroy() {
        super.onDestroy();
        MusicFloatManager.h.b().z(this);
    }

    public void onDisconnected() {
        super.onDisconnected();
        this.u0().y("onDisconnected()");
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

    public void onPlayError(PlayError playError, ao.e e9) {
        f$a.q(this, playError, e9);
    }

    public void onPlayerRelease(ao.e object) {
        f$a.t(this, (ao.e)object);
        object = kx.a.a;
        String string2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onPlayerRelease()");
        string2 = stringBuilder.toString();
        ((kx.a)object).a(string2);
        this.J0(null);
    }

    public void onPlayerReset() {
        f$a.v(this);
    }

    public void onPrepare(ao.e e9) {
        f$a.w(this, e9);
    }

    public void onProgress(long l8, ao.e e9) {
        f$a.y(this, l8, e9);
        this.J0(e9);
    }

    public void onRenderFirstFrame() {
        f$a.A(this);
    }

    public void onSetDataSource() {
        f$a.B(this);
    }

    public void onTracksAudioBitrateChange(int n8) {
        f$a.C(this, n8);
    }

    public void onTracksChange(mo.c c9) {
        f$a.D(this, c9);
    }

    public void onTracksVideoBitrateChange(int n8) {
        f$a.E(this, n8);
    }

    public void onVideoPause(ao.e e9) {
        f$a.F(this, e9);
        this.J0(null);
    }

    public void onVideoSizeChanged(int n8, int n9) {
        f$a.H(this, n8, n9);
    }

    public void onVideoStart(ao.e e9) {
        f$a.I(this, e9);
        this.J0(e9);
    }

    public final int p0() {
        Object object = this.a;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            int n8 = 0;
            while (bl = object.hasNext()) {
                Object object2 = object.next();
                int n9 = n8 + 1;
                if (n8 < 0) {
                    CollectionsKt.u();
                }
                object2 = (MusicLikedMultiItemEntity)object2;
                Object object3 = this.c;
                String string2 = null;
                object3 = object3 != null && (object3 = ((ao.e)object3).i()) != null ? ((MediaItem)object3).getSubjectId() : null;
                if ((object2 = ((MusicLikedMultiItemEntity)object2).getMusicLikedDbBean()) != null) {
                    string2 = ((MusicLikedDbBean)object2).getSubjectId();
                }
                if (bl = TextUtils.equals((CharSequence)object3, string2)) {
                    return n8;
                }
                n8 = n9;
            }
        }
        return -1;
    }

    public final int q0(String string2) {
        Iterator iterator = this.a;
        int n8 = -1;
        if (iterator != null && (iterator = ((BaseQuickAdapter)((Object)iterator)).getData()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            int n9 = 0;
            while (bl = iterator.hasNext()) {
                Object object = iterator.next();
                int n10 = n9 + 1;
                if (n9 < 0) {
                    CollectionsKt.u();
                }
                if ((object = ((MusicLikedMultiItemEntity)object).getMusicLikedDbBean()) != null) {
                    object = ((MusicLikedDbBean)object).getSubjectId();
                } else {
                    bl = false;
                    object = null;
                }
                bl = TextUtils.equals(string2, (CharSequence)object);
                if (bl) {
                    n8 = n9;
                }
                n9 = n10;
            }
        }
        return n8;
    }

    public final MusicLikedMultiItemEntity r0() {
        boolean bl;
        boolean bl2;
        Object object = this.a;
        Object object2 = null;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl2 = object.isEmpty()) == (bl = true)) {
            return null;
        }
        object = this.a;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            object2 = object = object.get(0);
            object2 = (MusicLikedMultiItemEntity)object;
        }
        return object2;
    }

    public void retryLoadData() {
    }

    protected final ao.e s0() {
        return this.c;
    }

    public void setOnSeekCompleteListener() {
        f$a.K(this);
    }

    public void showEmpty() {
        int n8;
        Object object = (e)this.getMViewBinding();
        if (object != null && (object = ((e)object).b) != null) {
            n8 = 0;
            ((View)object).setVisibility(0);
        }
        object = (e)this.getMViewBinding();
        n8 = 8;
        if (object != null && (object = ((e)object).e) != null) {
            ((View)object).setVisibility(n8);
        }
        if ((object = (e)this.getMViewBinding()) != null && (object = ((e)object).g) != null) {
            ((View)object).setVisibility(n8);
        }
        if ((object = (e)this.getMViewBinding()) != null && (object = ((e)object).f) != null) {
            ((View)object).setVisibility(n8);
        }
        if ((object = (e)this.getMViewBinding()) != null && (object = ((e)object).d) != null) {
            ((View)object).setVisibility(n8);
        }
    }

    protected final com.transsion.videodetail.music.adapter.a t0() {
        return this.a;
    }

    protected final MusicLikedFragmentViewModel u0() {
        return (MusicLikedFragmentViewModel)this.b.getValue();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final String v0() {
        block11: {
            block10: {
                block9: {
                    block8: {
                        var1_1 = this.a;
                        var2_3 = null;
                        if (var1_1 != null && (var1_1 = var1_1.getData()) != null && (var3_4 = var1_1.size()) == 0) {
                            return null;
                        }
                        try {
                            var1_1 = Result.Companion;
                            var3_4 = this.p0();
                            if (var3_4 < 0) {
                                return null;
                            }
                            ++var3_4;
                            var4_5 = this.a;
                            var5_6 = null;
                            if (var4_5 == null || (var4_5 = var4_5.getData()) == null) break block8;
                            var6_7 = var4_5.size();
                            break block9;
                        }
                        catch (Throwable var1_2) {
                            break block10;
                        }
                    }
                    var6_7 = 0;
                    var4_5 = null;
                }
                if (var3_4 >= var6_7) {
                    var1_1 = this.a;
                    if (var1_1 == null) return var2_3;
                    if ((var1_1 = var1_1.getData()) == null) return var2_3;
                    var1_1 = var1_1.get(0);
                    if ((var1_1 = (MusicLikedMultiItemEntity)var1_1) == null) return var2_3;
                    if ((var1_1 = var1_1.getMusicLikedDbBean()) == null) return var2_3;
                    return var1_1.getSubjectId();
                }
                var4_5 = this.a;
                if (var4_5 == null || (var4_5 = var4_5.getData()) == null) ** GOTO lbl-1000
                var1_1 = var4_5.get(var3_4);
                if ((var1_1 = (MusicLikedMultiItemEntity)var1_1) != null && (var1_1 = var1_1.getMusicLikedDbBean()) != null) {
                    var1_1 = var1_1.getSubjectId();
                } else lbl-1000:
                // 2 sources

                {
                    var3_4 = 0;
                    var1_1 = null;
                }
                var1_1 = Result.constructor-impl(var1_1);
                break block11;
            }
            var4_5 = Result.Companion;
            var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        }
        var4_5 = Result.exceptionOrNull-impl(var1_1);
        if (var4_5 == null) {
            var2_3 = var1_1;
            return (String)var2_3;
        }
        var1_1 = kx.a.a;
        var5_6 = this.getClassTag();
        var7_8 = new StringBuilder();
        var7_8.append(var5_6);
        var5_6 = " --> getNext() --> it = ";
        var7_8.append(var5_6);
        var7_8.append(var4_5);
        var4_5 = var7_8.toString();
        var1_1.b((String)var4_5);
        return (String)var2_3;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final String w0(String var1_1) {
        block11: {
            block10: {
                block9: {
                    block8: {
                        var2_3 = this.a;
                        var3_4 = null;
                        if (var2_3 != null && (var2_3 = var2_3.getData()) != null && (var4_5 = var2_3.size()) == 0) {
                            return null;
                        }
                        try {
                            var2_3 = Result.Companion;
                            var5_6 = this.q0((String)var1_1);
                            if (var5_6 < 0) {
                                return null;
                            }
                            ++var5_6;
                            var2_3 = this.a;
                            var6_7 = null;
                            if (var2_3 == null || (var2_3 = var2_3.getData()) == null) break block8;
                            var4_5 = var2_3.size();
                            break block9;
                        }
                        catch (Throwable var1_2) {
                            break block10;
                        }
                    }
                    var4_5 = 0;
                    var2_3 = null;
                }
                if (var5_6 >= var4_5) {
                    var1_1 = this.a;
                    if (var1_1 == null) return var3_4;
                    if ((var1_1 = var1_1.getData()) == null) return var3_4;
                    var1_1 = var1_1.get(0);
                    if ((var1_1 = (MusicLikedMultiItemEntity)var1_1) == null) return var3_4;
                    if ((var1_1 = var1_1.getMusicLikedDbBean()) == null) return var3_4;
                    return var1_1.getSubjectId();
                }
                var2_3 = this.a;
                if (var2_3 == null || (var2_3 = var2_3.getData()) == null) ** GOTO lbl-1000
                var1_1 = var2_3.get(var5_6);
                if ((var1_1 = (MusicLikedMultiItemEntity)var1_1) != null && (var1_1 = var1_1.getMusicLikedDbBean()) != null) {
                    var1_1 = var1_1.getSubjectId();
                } else lbl-1000:
                // 2 sources

                {
                    var5_6 = 0;
                    var1_1 = null;
                }
                var1_1 = Result.constructor-impl(var1_1);
                break block11;
            }
            var2_3 = Result.Companion;
            var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        }
        var2_3 = Result.exceptionOrNull-impl(var1_1);
        if (var2_3 == null) {
            var3_4 = var1_1;
            return (String)var3_4;
        }
        var1_1 = kx.a.a;
        var6_7 = this.getClassTag();
        var7_8 = new StringBuilder();
        var7_8.append(var6_7);
        var6_7 = " --> getNext() --> it = ";
        var7_8.append(var6_7);
        var7_8.append(var2_3);
        var2_3 = var7_8.toString();
        var1_1.b((String)var2_3);
        return (String)var3_4;
    }

    public abstract MusicLikedUITypeEnum x0();

    public e y0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = e.c(this.getLayoutInflater());
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

