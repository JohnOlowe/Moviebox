package com.transsion.postdetail.ui.fragment;

import ak.x;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.fragment.app.FragmentActivity;
import ao.e;
import com.google.android.material.appbar.AppBarLayout;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.moviedetailapi.bean.Audio;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.postdetail.R$dimen;
import com.transsion.postdetail.R$drawable;
import com.transsion.postdetail.util.n;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import ej.f;
import java.lang.ref.WeakReference;
import java.util.List;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import mo.d;
import so.p;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 <2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001=B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u0005J\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u0005J!\u0010\u001d\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b!\u0010 J\u0019\u0010\"\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\"\u0010 J\u000f\u0010#\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010\u0005J\r\u0010$\u001a\u00020\n¢\u0006\u0004\b$\u0010\u0005R\u0018\u0010'\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001d\u00100\u001a\u0004\u0018\u00010+8BX\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001d\u00105\u001a\u0004\u0018\u0001018BX\u0002¢\u0006\f\n\u0004\b2\u0010-\u001a\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u0002068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u00108¨\u0006>"}, d2 = {"Lcom/transsion/postdetail/ui/fragment/PostAudioDetailFragment;", "Lcom/transsion/postdetail/ui/fragment/PostDetailCommonFragment;", "Lcom/transsion/player/orplayer/f;", "Lcom/transsion/room/api/IFloatingApi$a;", "<init>", "()V", "", "id", "Lcom/transsion/baselib/db/audio/AudioBean;", "audioBean", "", "q1", "(Ljava/lang/String;Lcom/transsion/baselib/db/audio/AudioBean;)V", "r1", "", "progress", "s1", "(J)V", "l1", "n1", "m1", "getPageName", "()Ljava/lang/String;", "G0", "initAudioListener", "F0", "onDestroy", "Lao/e;", "mediaSource", "onProgress", "(JLao/e;)V", "onVideoStart", "(Lao/e;)V", "onVideoPause", "onCompletion", "onRemove", "p1", "k", "Lcom/transsion/baselib/db/audio/AudioBean;", "mAudioBean", "l", "J", "realDuration", "Lcom/transsion/room/api/IAudioApi;", "m", "Lkotlin/Lazy;", "getMAudioApi", "()Lcom/transsion/room/api/IAudioApi;", "mAudioApi", "Lcom/transsion/room/api/IFloatingApi;", "n", "getMFloatApi", "()Lcom/transsion/room/api/IFloatingApi;", "mFloatApi", "", "o", "Z", "dealWith80", "p", "dealWithElse", "q", "a", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class PostAudioDetailFragment extends PostDetailCommonFragment implements f, IFloatingApi.a {

    /* renamed from: q  reason: collision with root package name */
    public static final a f58439q = new a((DefaultConstructorMarker) null);

    /* renamed from: k  reason: collision with root package name */
    private AudioBean f58440k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public long f58441l;

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f58442m = LazyKt.b(new f1());

    /* renamed from: n  reason: collision with root package name */
    private final Lazy f58443n = LazyKt.b(new g1());

    /* renamed from: o  reason: collision with root package name */
    private boolean f58444o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f58445p;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PostAudioDetailFragment a(String str, boolean z10, String str2, PostSubjectItem postSubjectItem) {
            PostAudioDetailFragment postAudioDetailFragment = new PostAudioDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putString("id", str);
            bundle.putBoolean("from_comment", z10);
            bundle.putString("rec_ops", str2);
            postAudioDetailFragment.setArguments(bundle);
            return postAudioDetailFragment;
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public final IAudioApi getMAudioApi() {
        return (IAudioApi) this.f58442m.getValue();
    }

    private final IFloatingApi getMFloatApi() {
        return (IFloatingApi) this.f58443n.getValue();
    }

    /* access modifiers changed from: private */
    public static final void j1(float f11, PostAudioDetailFragment postAudioDetailFragment, AppBarLayout appBarLayout, int i11) {
        if (i11 != 0 && Math.abs(i11) < appBarLayout.getTotalScrollRange()) {
            if (((float) Math.abs(i11)) > f11) {
                if (!postAudioDetailFragment.f58444o) {
                    postAudioDetailFragment.f58444o = true;
                    postAudioDetailFragment.f58445p = false;
                    p pVar = (p) postAudioDetailFragment.getMViewBinding();
                    if (pVar == null) {
                        return;
                    }
                    if (x.f50116a.a()) {
                        pVar.f63503u.setBackgroundResource(R$color.bg_01);
                        pVar.f63497o.setImageResource(R$mipmap.icon_white_back);
                        pVar.A.setTextColor(androidx.core.content.b.getColor(postAudioDetailFragment.requireActivity(), R$color.cl38));
                        return;
                    }
                    pVar.f63503u.setBackgroundResource(R$color.bg_01);
                    pVar.f63497o.setImageResource(R$mipmap.libui_ic_back_black);
                    pVar.A.setTextColor(androidx.core.content.b.getColor(postAudioDetailFragment.requireActivity(), R$color.text_01));
                    pVar.f63503u.setBackgroundResource(R$color.white);
                }
            } else if (!postAudioDetailFragment.f58445p) {
                postAudioDetailFragment.f58445p = true;
                postAudioDetailFragment.f58444o = false;
                postAudioDetailFragment.r1();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void k1(PostAudioDetailFragment postAudioDetailFragment, AppCompatImageView appCompatImageView, View view) {
        IAudioApi mAudioApi;
        boolean z10;
        IAudioApi mAudioApi2;
        IAudioApi mAudioApi3;
        AudioBean audioBean = postAudioDetailFragment.f58440k;
        if (audioBean != null) {
            IAudioApi mAudioApi4 = postAudioDetailFragment.getMAudioApi();
            if (mAudioApi4 != null) {
                z10 = mAudioApi4.b(audioBean);
            } else {
                z10 = false;
            }
            IFloatingApi mFloatApi = postAudioDetailFragment.getMFloatApi();
            if (mFloatApi != null) {
                mFloatApi.a(new WeakReference(postAudioDetailFragment.getActivity()), audioBean);
            }
            if (z10) {
                IAudioApi mAudioApi5 = postAudioDetailFragment.getMAudioApi();
                if (mAudioApi5 == null || !mAudioApi5.f()) {
                    IAudioApi mAudioApi6 = postAudioDetailFragment.getMAudioApi();
                    if (mAudioApi6 == null || !mAudioApi6.c()) {
                        IAudioApi mAudioApi7 = postAudioDetailFragment.getMAudioApi();
                        if (mAudioApi7 != null) {
                            mAudioApi7.prepare();
                        }
                    } else {
                        AudioBean audioBean2 = postAudioDetailFragment.f58440k;
                        if (!(audioBean2 == null || (mAudioApi3 = postAudioDetailFragment.getMAudioApi()) == null)) {
                            IAudioApi.a.a(mAudioApi3, audioBean2, false, 2, (Object) null);
                        }
                    }
                    appCompatImageView.setImageResource(R$drawable.post_icon_pro_pause);
                    com.transsion.postdetail.helper.a.v(com.transsion.postdetail.helper.a.f57755a, postAudioDetailFragment.getMPostDetailBean(), postAudioDetailFragment.getPageName(), (String) null, 4, (Object) null);
                    return;
                }
                IAudioApi mAudioApi8 = postAudioDetailFragment.getMAudioApi();
                if (mAudioApi8 != null) {
                    mAudioApi8.pause();
                }
                appCompatImageView.setImageResource(R$drawable.post_icon_pro_play);
                com.transsion.postdetail.helper.a.t(com.transsion.postdetail.helper.a.f57755a, postAudioDetailFragment.getMPostDetailBean(), postAudioDetailFragment.getPageName(), (String) null, 4, (Object) null);
                return;
            }
            AudioBean audioBean3 = postAudioDetailFragment.f58440k;
            if (!(audioBean3 == null || (mAudioApi2 = postAudioDetailFragment.getMAudioApi()) == null)) {
                IAudioApi.a.a(mAudioApi2, audioBean3, false, 2, (Object) null);
            }
            appCompatImageView.setImageResource(R$drawable.post_icon_pro_pause);
            com.transsion.postdetail.helper.a.v(com.transsion.postdetail.helper.a.f57755a, postAudioDetailFragment.getMPostDetailBean(), postAudioDetailFragment.getPageName(), (String) null, 4, (Object) null);
            return;
        }
        IAudioApi mAudioApi9 = postAudioDetailFragment.getMAudioApi();
        if (mAudioApi9 == null || !mAudioApi9.f()) {
            IAudioApi mAudioApi10 = postAudioDetailFragment.getMAudioApi();
            if (mAudioApi10 == null || !mAudioApi10.c()) {
                IAudioApi mAudioApi11 = postAudioDetailFragment.getMAudioApi();
                if (mAudioApi11 != null) {
                    mAudioApi11.prepare();
                }
            } else {
                AudioBean audioBean4 = postAudioDetailFragment.f58440k;
                if (!(audioBean4 == null || (mAudioApi = postAudioDetailFragment.getMAudioApi()) == null)) {
                    IAudioApi.a.a(mAudioApi, audioBean4, false, 2, (Object) null);
                }
            }
            appCompatImageView.setImageResource(R$drawable.post_icon_pro_pause);
            com.transsion.postdetail.helper.a.v(com.transsion.postdetail.helper.a.f57755a, postAudioDetailFragment.getMPostDetailBean(), postAudioDetailFragment.getPageName(), (String) null, 4, (Object) null);
            return;
        }
        IAudioApi mAudioApi12 = postAudioDetailFragment.getMAudioApi();
        if (mAudioApi12 != null) {
            mAudioApi12.pause();
        }
        appCompatImageView.setImageResource(R$drawable.post_icon_pro_play);
        com.transsion.postdetail.helper.a.t(com.transsion.postdetail.helper.a.f57755a, postAudioDetailFragment.getMPostDetailBean(), postAudioDetailFragment.getPageName(), (String) null, 4, (Object) null);
    }

    private final void l1() {
        Media media;
        List<Audio> audio;
        long j11;
        String str;
        Long l11;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Group group;
        Subject subject;
        Subject subject2;
        PostSubjectItem mPostDetailBean = getMPostDetailBean();
        if (mPostDetailBean != null && (media = mPostDetailBean.getMedia()) != null && (audio = media.getAudio()) != null && audio.size() > 0) {
            Audio audio2 = audio.get(0);
            Long duration = audio2.getDuration();
            if (duration != null) {
                j11 = duration.longValue();
            } else {
                j11 = 0;
            }
            this.f58441l = j11;
            String url = audio2.getUrl();
            if (url == null) {
                url = "";
            }
            String str9 = url;
            PostSubjectItem mPostDetailBean2 = getMPostDetailBean();
            if (mPostDetailBean2 != null) {
                str = PostSubjectItem.getCoverUrl$default(mPostDetailBean2, false, 1, (Object) null);
            } else {
                str = null;
            }
            Long duration2 = audio2.getDuration();
            Integer size = audio2.getSize();
            if (size != null) {
                l11 = Long.valueOf((long) size.intValue());
            } else {
                l11 = null;
            }
            String url2 = audio2.getUrl();
            PostSubjectItem mPostDetailBean3 = getMPostDetailBean();
            if (mPostDetailBean3 != null) {
                str2 = mPostDetailBean3.getTitle();
            } else {
                str2 = null;
            }
            PostSubjectItem mPostDetailBean4 = getMPostDetailBean();
            if (mPostDetailBean4 != null) {
                str3 = mPostDetailBean4.getContent();
            } else {
                str3 = null;
            }
            Integer bitrate = audio2.getBitrate();
            PostSubjectItem mPostDetailBean5 = getMPostDetailBean();
            if (mPostDetailBean5 != null) {
                str4 = mPostDetailBean5.getRec_ops();
            } else {
                str4 = null;
            }
            PostSubjectItem mPostDetailBean6 = getMPostDetailBean();
            if (mPostDetailBean6 != null) {
                str5 = mPostDetailBean6.getPostId();
            } else {
                str5 = null;
            }
            PostSubjectItem mPostDetailBean7 = getMPostDetailBean();
            if (mPostDetailBean7 == null || (subject2 = mPostDetailBean7.getSubject()) == null) {
                str6 = null;
            } else {
                str6 = subject2.getSubjectId();
            }
            PostSubjectItem mPostDetailBean8 = getMPostDetailBean();
            if (mPostDetailBean8 == null || (subject = mPostDetailBean8.getSubject()) == null) {
                str7 = null;
            } else {
                str7 = subject.getTitle();
            }
            PostSubjectItem mPostDetailBean9 = getMPostDetailBean();
            if (mPostDetailBean9 == null || (group = mPostDetailBean9.getGroup()) == null) {
                str8 = null;
            } else {
                str8 = group.getGroupId();
            }
            AudioBean audioBean = new AudioBean(str9, str, duration2, l11, url2, str2, str3, bitrate, (Long) null, (Long) null, (String) null, str4, (String) null, str5, str6, str8, 0, str7, 0, 0, 857856, (DefaultConstructorMarker) null);
            this.f58440k = audioBean;
            IFloatingApi mFloatApi = getMFloatApi();
            if (mFloatApi != null) {
                mFloatApi.a(new WeakReference(getActivity()), audioBean);
            }
            IFloatingApi mFloatApi2 = getMFloatApi();
            if (mFloatApi2 != null) {
                mFloatApi2.h();
            }
            IFloatingApi mFloatApi3 = getMFloatApi();
            if (mFloatApi3 != null) {
                mFloatApi3.d(this);
            }
            IAudioApi mAudioApi = getMAudioApi();
            if (mAudioApi != null) {
                IAudioApi.a.a(mAudioApi, audioBean, false, 2, (Object) null);
            }
            com.transsion.postdetail.helper.a.b(com.transsion.postdetail.helper.a.f57755a, getMPostDetailBean(), getPageName(), (String) null, 4, (Object) null);
        }
    }

    private final void m1() {
        AppCompatSeekBar appCompatSeekBar;
        Ref.LongRef longRef = new Ref.LongRef();
        p pVar = (p) getMViewBinding();
        if (pVar != null && (appCompatSeekBar = pVar.f63487e) != null) {
            appCompatSeekBar.setOnSeekBarChangeListener(new b(longRef, this));
        }
    }

    /* access modifiers changed from: private */
    public static final IAudioApi mAudioApi_delegate$lambda$0() {
        return (IAudioApi) TheRouter.d(IAudioApi.class, new Object[0]);
    }

    private final void n1() {
        String str;
        String str2;
        String str3;
        Integer num;
        AppCompatImageView appCompatImageView;
        int i11;
        int i12;
        Media media;
        Integer num2;
        Integer num3;
        Subject subject;
        Cover cover;
        Subject subject2;
        Cover cover2;
        String str4;
        Subject subject3;
        Cover cover3;
        String str5;
        Subject subject4;
        Cover cover4;
        AppCompatImageView appCompatImageView2;
        AppCompatImageView appCompatImageView3;
        PostSubjectItem mPostDetailBean = getMPostDetailBean();
        Integer num4 = null;
        if (mPostDetailBean != null) {
            str = PostSubjectItem.getCoverUrl$default(mPostDetailBean, false, 1, (Object) null);
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            p pVar = (p) getMViewBinding();
            if (!(pVar == null || (appCompatImageView3 = pVar.f63498p) == null)) {
                appCompatImageView3.setImageResource(com.transsion.baseui.R$mipmap.default_audio_ic_9_16);
            }
            p pVar2 = (p) getMViewBinding();
            if (pVar2 != null && (appCompatImageView2 = pVar2.f63495m) != null) {
                c.g(appCompatImageView2);
                return;
            }
            return;
        }
        PostSubjectItem mPostDetailBean2 = getMPostDetailBean();
        String str6 = "";
        if (mPostDetailBean2 == null || (media = mPostDetailBean2.getMedia()) == null) {
            str2 = str6;
            num = 0;
            num4 = null;
            str3 = str2;
        } else {
            Cover cover5 = media.getCover();
            if (cover5 != null) {
                str3 = cover5.getUrl();
            } else {
                str3 = null;
            }
            Cover cover6 = media.getCover();
            if (cover6 != null) {
                str2 = cover6.getThumbnail();
            } else {
                str2 = null;
            }
            Cover cover7 = media.getCover();
            if (cover7 != null) {
                num2 = cover7.getWidth();
            } else {
                num2 = null;
            }
            Cover cover8 = media.getCover();
            if (cover8 != null) {
                num3 = cover8.getHeight();
            } else {
                num3 = null;
            }
            if (TextUtils.isEmpty(str3)) {
                PostSubjectItem mPostDetailBean3 = getMPostDetailBean();
                if (mPostDetailBean3 == null || (subject4 = mPostDetailBean3.getSubject()) == null || (cover4 = subject4.getCover()) == null) {
                    str5 = null;
                } else {
                    str5 = cover4.getUrl();
                }
                PostSubjectItem mPostDetailBean4 = getMPostDetailBean();
                if (mPostDetailBean4 == null || (subject3 = mPostDetailBean4.getSubject()) == null || (cover3 = subject3.getCover()) == null) {
                    str4 = null;
                } else {
                    str4 = cover3.getThumbnail();
                }
                PostSubjectItem mPostDetailBean5 = getMPostDetailBean();
                if (mPostDetailBean5 == null || (subject2 = mPostDetailBean5.getSubject()) == null || (cover2 = subject2.getCover()) == null) {
                    num = null;
                } else {
                    num = cover2.getWidth();
                }
                PostSubjectItem mPostDetailBean6 = getMPostDetailBean();
                if (!(mPostDetailBean6 == null || (subject = mPostDetailBean6.getSubject()) == null || (cover = subject.getCover()) == null)) {
                    num4 = cover.getHeight();
                }
            } else {
                num4 = num3;
                num = num2;
            }
        }
        p pVar3 = (p) getMViewBinding();
        if (pVar3 != null && (appCompatImageView = pVar3.f63498p) != null) {
            f.a aVar = ej.f.f61182a;
            Context context = appCompatImageView.getContext();
            Intrinsics.g(context, "getContext(...)");
            f.b m11 = aVar.m(context);
            if (str3 == null) {
                str3 = str6;
            }
            f.b i13 = m11.g(str3).i(R$color.cl37);
            if (num != null) {
                i11 = num.intValue();
            } else {
                i11 = aVar.c();
            }
            f.b m12 = i13.m(i11);
            if (num4 != null) {
                i12 = num4.intValue();
            } else {
                i12 = aVar.c();
            }
            f.b c11 = m12.c(i12);
            if (str2 != null) {
                str6 = str2;
            }
            c11.l(str6).d(appCompatImageView);
        }
    }

    /* access modifiers changed from: private */
    public static final IFloatingApi o1() {
        return (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
    }

    private final void q1(String str, AudioBean audioBean) {
        Intent intent = new Intent();
        intent.putExtra(MimeTypes.BASE_TYPE_AUDIO, audioBean);
        intent.putExtra("id", str);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(-1, intent);
        }
    }

    private final void r1() {
        p pVar = (p) getMViewBinding();
        if (pVar != null) {
            pVar.f63497o.setImageResource(R$mipmap.icon_white_back);
            pVar.A.setTextColor(androidx.core.content.b.getColor(requireActivity(), R$color.cl38));
            pVar.f63503u.setBackgroundResource(com.tn.lib.widget.R$drawable.libui_mask_cl45_0p_to_30p);
        }
    }

    private final void s1(long j11) {
        AppCompatImageView appCompatImageView;
        TextView textView;
        AppCompatSeekBar appCompatSeekBar;
        AppCompatSeekBar appCompatSeekBar2;
        long j12 = this.f58441l * ((long) 1000);
        int i11 = (int) ((((float) j11) / ((float) j12)) * ((float) 100));
        p pVar = (p) getMViewBinding();
        if (!(pVar == null || (appCompatSeekBar2 = pVar.f63487e) == null)) {
            appCompatSeekBar2.setProgress(i11);
        }
        p pVar2 = (p) getMViewBinding();
        if (!(pVar2 == null || (appCompatSeekBar = pVar2.f63487e) == null)) {
            appCompatSeekBar.setProgress(i11);
        }
        String str = n.d(j11) + "/" + n.d(j12);
        p pVar3 = (p) getMViewBinding();
        if (!(pVar3 == null || (textView = pVar3.f63484b) == null)) {
            textView.setText(str);
        }
        p pVar4 = (p) getMViewBinding();
        if (pVar4 != null && (appCompatImageView = pVar4.f63486d) != null) {
            appCompatImageView.setImageResource(R$drawable.post_icon_pro_pause);
        }
    }

    public void F0() {
        View view;
        Media media;
        List<Audio> audio;
        AppCompatImageView appCompatImageView;
        p pVar = (p) getMViewBinding();
        if (!(pVar == null || (appCompatImageView = pVar.f63498p) == null)) {
            c.k(appCompatImageView);
        }
        PostSubjectItem mPostDetailBean = getMPostDetailBean();
        if (!(mPostDetailBean == null || (media = mPostDetailBean.getMedia()) == null || (audio = media.getAudio()) == null || !(!audio.isEmpty()))) {
            l1();
            n1();
        }
        p pVar2 = (p) getMViewBinding();
        if (pVar2 != null && (view = pVar2.C) != null) {
            view.setVisibility(8);
        }
    }

    public void G0() {
        AppBarLayout appBarLayout;
        androidx.constraintlayout.widget.Group group;
        p pVar = (p) getMViewBinding();
        if (!(pVar == null || (group = pVar.f63494l) == null)) {
            group.setVisibility(0);
        }
        r1();
        float dimension = getResources().getDimension(R$dimen.post_surface_height);
        p pVar2 = (p) getMViewBinding();
        if (pVar2 != null && (appBarLayout = pVar2.f63488f) != null) {
            appBarLayout.addOnOffsetChangedListener((AppBarLayout.g) new d1(dimension, this));
        }
    }

    public void canNonSubscriberPlay(boolean z10, int i11, int i12, d dVar) {
        f.a.a(this, z10, i11, i12, dVar);
    }

    public String getPageName() {
        return "postdetail_audio";
    }

    public void initAudioListener() {
        AppCompatImageView appCompatImageView;
        p pVar = (p) getMViewBinding();
        if (!(pVar == null || (appCompatImageView = pVar.f63486d) == null)) {
            appCompatImageView.setOnClickListener(new e1(this, appCompatImageView));
        }
        IAudioApi mAudioApi = getMAudioApi();
        if (mAudioApi != null) {
            mAudioApi.addPlayerListener(this);
        }
        m1();
    }

    public void initPlayer() {
        f.a.b(this);
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(e eVar) {
        f.a.c(this, eVar);
    }

    public void onBufferedPosition(long j11, e eVar) {
        f.a.d(this, j11, eVar);
    }

    public void onCompletion(e eVar) {
        boolean z10;
        p pVar;
        AppCompatImageView appCompatImageView;
        Boolean bool;
        f.a.e(this, eVar);
        AudioBean audioBean = this.f58440k;
        if (audioBean != null) {
            IAudioApi mAudioApi = getMAudioApi();
            if (mAudioApi != null) {
                bool = Boolean.valueOf(mAudioApi.b(audioBean));
            } else {
                bool = null;
            }
            z10 = Intrinsics.c(bool, Boolean.TRUE);
        } else {
            z10 = false;
        }
        if (z10 && (pVar = (p) getMViewBinding()) != null && (appCompatImageView = pVar.f63486d) != null) {
            appCompatImageView.setImageResource(R$drawable.post_icon_play);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        IAudioApi mAudioApi = getMAudioApi();
        if (mAudioApi != null) {
            mAudioApi.removePlayerListener(this);
        }
        IFloatingApi mFloatApi = getMFloatApi();
        if (mFloatApi != null) {
            mFloatApi.j(this);
        }
    }

    public void onFocusChange(boolean z10) {
        f.a.g(this, z10);
    }

    public void onIsPlayingChanged(boolean z10) {
        f.a.h(this, z10);
    }

    public void onLoadingBegin(e eVar) {
        f.a.i(this, eVar);
    }

    public void onLoadingEnd(e eVar) {
        f.a.k(this, eVar);
    }

    public void onLoadingProgress(int i11, float f11, e eVar) {
        f.a.m(this, i11, f11, eVar);
    }

    public void onLoopingStart() {
        f.a.o(this);
    }

    public void onMediaItemTransition(String str) {
        f.a.p(this, str);
    }

    public void onPlayError(PlayError playError, e eVar) {
        f.a.q(this, playError, eVar);
    }

    public void onPlayerRelease(e eVar) {
        f.a.t(this, eVar);
    }

    public void onPlayerReset() {
        f.a.v(this);
    }

    public void onPrepare(e eVar) {
        f.a.w(this, eVar);
    }

    public void onProgress(long j11, e eVar) {
        boolean z10;
        AppCompatImageView appCompatImageView;
        Boolean bool;
        f.a.y(this, j11, eVar);
        AudioBean audioBean = this.f58440k;
        if (audioBean != null) {
            IAudioApi mAudioApi = getMAudioApi();
            if (mAudioApi != null) {
                bool = Boolean.valueOf(mAudioApi.b(audioBean));
            } else {
                bool = null;
            }
            z10 = Intrinsics.c(bool, Boolean.TRUE);
        } else {
            z10 = false;
        }
        if (z10) {
            s1(j11);
            return;
        }
        p pVar = (p) getMViewBinding();
        if (pVar != null && (appCompatImageView = pVar.f63486d) != null) {
            appCompatImageView.setImageResource(R$drawable.post_icon_play);
        }
    }

    public void onRemove() {
        AppCompatImageView appCompatImageView;
        p pVar = (p) getMViewBinding();
        if (pVar != null && (appCompatImageView = pVar.f63486d) != null) {
            appCompatImageView.setImageResource(R$drawable.post_icon_pro_play);
        }
    }

    public void onRenderFirstFrame() {
        f.a.A(this);
    }

    public void onSetDataSource() {
        f.a.B(this);
    }

    public void onTracksAudioBitrateChange(int i11) {
        f.a.C(this, i11);
    }

    public void onTracksChange(mo.c cVar) {
        f.a.D(this, cVar);
    }

    public void onTracksVideoBitrateChange(int i11) {
        f.a.E(this, i11);
    }

    public void onVideoPause(e eVar) {
        boolean z10;
        p pVar;
        AppCompatImageView appCompatImageView;
        Boolean bool;
        f.a.F(this, eVar);
        AudioBean audioBean = this.f58440k;
        if (audioBean != null) {
            IAudioApi mAudioApi = getMAudioApi();
            if (mAudioApi != null) {
                bool = Boolean.valueOf(mAudioApi.b(audioBean));
            } else {
                bool = null;
            }
            z10 = Intrinsics.c(bool, Boolean.TRUE);
        } else {
            z10 = false;
        }
        if (z10 && (pVar = (p) getMViewBinding()) != null && (appCompatImageView = pVar.f63486d) != null) {
            appCompatImageView.setImageResource(R$drawable.post_icon_play);
        }
    }

    public void onVideoSizeChanged(int i11, int i12) {
        f.a.H(this, i11, i12);
    }

    public void onVideoStart(e eVar) {
        boolean z10;
        p pVar;
        AppCompatImageView appCompatImageView;
        Boolean bool;
        f.a.I(this, eVar);
        AudioBean audioBean = this.f58440k;
        if (audioBean != null) {
            IAudioApi mAudioApi = getMAudioApi();
            if (mAudioApi != null) {
                bool = Boolean.valueOf(mAudioApi.b(audioBean));
            } else {
                bool = null;
            }
            z10 = Intrinsics.c(bool, Boolean.TRUE);
        } else {
            z10 = false;
        }
        if (z10 && (pVar = (p) getMViewBinding()) != null && (appCompatImageView = pVar.f63486d) != null) {
            appCompatImageView.setImageResource(R$drawable.post_icon_pro_pause);
        }
    }

    public final void p1() {
        IAudioApi mAudioApi = getMAudioApi();
        if (mAudioApi != null && mAudioApi.f()) {
            q1((String) null, this.f58440k);
        }
    }

    public void setOnSeekCompleteListener() {
        f.a.K(this);
    }

    /* compiled from: source */
    public static final class b implements SeekBar.OnSeekBarChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Ref.LongRef f58446a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PostAudioDetailFragment f58447b;

        b(Ref.LongRef longRef, PostAudioDetailFragment postAudioDetailFragment) {
            this.f58446a = longRef;
            this.f58447b = postAudioDetailFragment;
        }

        public void onProgressChanged(SeekBar seekBar, int i11, boolean z10) {
            if (z10) {
                float f11 = ((float) i11) / ((float) 100);
                this.f58446a.element = (long) (((float) (this.f58447b.f58441l * ((long) 1000))) * f11);
            }
        }

        public void onStopTrackingTouch(SeekBar seekBar) {
            IAudioApi h12 = this.f58447b.getMAudioApi();
            if (h12 != null) {
                h12.seekTo(this.f58446a.element);
            }
        }

        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }
}
