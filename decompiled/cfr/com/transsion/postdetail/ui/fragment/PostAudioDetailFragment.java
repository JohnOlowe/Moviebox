/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import ak.x;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.b;
import androidx.fragment.app.FragmentActivity;
import ao.e;
import com.google.android.material.appbar.AppBarLayout;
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
import com.transsion.postdetail.helper.a;
import com.transsion.postdetail.ui.fragment.PostAudioDetailFragment$a;
import com.transsion.postdetail.ui.fragment.PostAudioDetailFragment$b;
import com.transsion.postdetail.ui.fragment.PostDetailCommonFragment;
import com.transsion.postdetail.ui.fragment.d1;
import com.transsion.postdetail.ui.fragment.e1;
import com.transsion.postdetail.ui.fragment.f1;
import com.transsion.postdetail.ui.fragment.g1;
import com.transsion.postdetail.util.n;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IAudioApi$a;
import com.transsion.room.api.IFloatingApi;
import com.transsion.room.api.IFloatingApi$a;
import ej.f$a;
import ej.f$b;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import mo.c;
import mo.d;
import so.p;

public final class PostAudioDetailFragment
extends PostDetailCommonFragment
implements f,
IFloatingApi$a {
    public static final PostAudioDetailFragment$a q;
    private AudioBean k;
    private long l;
    private final Lazy m;
    private final Lazy n;
    private boolean o;
    private boolean p;

    static {
        PostAudioDetailFragment$a postAudioDetailFragment$a;
        q = postAudioDetailFragment$a = new PostAudioDetailFragment$a(null);
    }

    public PostAudioDetailFragment() {
        Object object = new f1();
        this.m = object = LazyKt.b((Function0)object);
        object = new g1();
        this.n = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ void d1(PostAudioDetailFragment postAudioDetailFragment, AppCompatImageView appCompatImageView, View view) {
        PostAudioDetailFragment.k1(postAudioDetailFragment, appCompatImageView, view);
    }

    public static /* synthetic */ IAudioApi e1() {
        return PostAudioDetailFragment.mAudioApi_delegate$lambda$0();
    }

    public static /* synthetic */ void f1(float f9, PostAudioDetailFragment postAudioDetailFragment, AppBarLayout appBarLayout, int n8) {
        PostAudioDetailFragment.j1(f9, postAudioDetailFragment, appBarLayout, n8);
    }

    public static /* synthetic */ IFloatingApi g1() {
        return PostAudioDetailFragment.o1();
    }

    private final IAudioApi getMAudioApi() {
        return (IAudioApi)this.m.getValue();
    }

    private final IFloatingApi getMFloatApi() {
        return (IFloatingApi)this.n.getValue();
    }

    public static final /* synthetic */ IAudioApi h1(PostAudioDetailFragment postAudioDetailFragment) {
        return postAudioDetailFragment.getMAudioApi();
    }

    public static final /* synthetic */ long i1(PostAudioDetailFragment postAudioDetailFragment) {
        return postAudioDetailFragment.l;
    }

    private static final void j1(float f9, PostAudioDetailFragment e9, AppBarLayout object, int n8) {
        int n9;
        int n10;
        if (n8 != 0 && (n10 = Math.abs(n8)) < (n9 = ((AppBarLayout)object).getTotalScrollRange())) {
            float f10 = (float)Math.abs(n8) - f9;
            float f11 = f10 == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1);
            n9 = 0;
            object = null;
            n8 = 1;
            if (f11 > 0) {
                f11 = (float)e9.o;
                if (f11 != false) {
                    return;
                }
                e9.o = n8;
                e9.p = false;
                Object object2 = (p)e9.getMViewBinding();
                if (object2 != null) {
                    object = x.a;
                    n9 = ((x)object).a() ? 1 : 0;
                    if (n9 != 0) {
                        object = ((p)object2).u;
                        n8 = R$color.bg_01;
                        ((View)object).setBackgroundResource(n8);
                        object = ((p)object2).o;
                        n8 = R$mipmap.icon_white_back;
                        ((AppCompatImageView)object).setImageResource(n8);
                        object2 = ((p)object2).A;
                        e9 = e9.requireActivity();
                        n9 = R$color.cl38;
                        int n11 = b.getColor((Context)((Object)e9), n9);
                        ((TextView)object2).setTextColor(n11);
                    } else {
                        object = ((p)object2).u;
                        n8 = R$color.bg_01;
                        ((View)object).setBackgroundResource(n8);
                        object = ((p)object2).o;
                        n8 = R$mipmap.libui_ic_back_black;
                        ((AppCompatImageView)object).setImageResource(n8);
                        object = ((p)object2).A;
                        e9 = e9.requireActivity();
                        n8 = R$color.text_01;
                        int n12 = b.getColor((Context)((Object)e9), n8);
                        ((TextView)object).setTextColor(n12);
                        object2 = ((p)object2).u;
                        n12 = R$color.white;
                        ((View)object2).setBackgroundResource(n12);
                    }
                }
            } else {
                f11 = (float)e9.p;
                if (f11 != false) {
                    return;
                }
                e9.p = n8;
                e9.o = false;
                e9.r1();
            }
        }
    }

    private static final void k1(PostAudioDetailFragment postAudioDetailFragment, AppCompatImageView appCompatImageView, View object) {
        object = postAudioDetailFragment.k;
        a a9 = null;
        int n8 = 2;
        int n9 = 1;
        if (object != null) {
            int n10;
            IAudioApi iAudioApi = postAudioDetailFragment.getMAudioApi();
            if (iAudioApi != null) {
                n10 = iAudioApi.b((AudioBean)object);
            } else {
                n10 = 0;
                iAudioApi = null;
            }
            IFloatingApi iFloatingApi = postAudioDetailFragment.getMFloatApi();
            if (iFloatingApi != null) {
                FragmentActivity fragmentActivity = postAudioDetailFragment.getActivity();
                WeakReference<FragmentActivity> weakReference = new WeakReference<FragmentActivity>(fragmentActivity);
                iFloatingApi.a(weakReference, (AudioBean)object);
            }
            if (n10 != 0) {
                int n11;
                object = postAudioDetailFragment.getMAudioApi();
                if (object != null && (n11 = object.f()) == n9) {
                    object = postAudioDetailFragment.getMAudioApi();
                    if (object != null) {
                        object.pause();
                    }
                    n11 = R$drawable.post_icon_pro_play;
                    appCompatImageView.setImageResource(n11);
                    a9 = a.a;
                    PostSubjectItem postSubjectItem = postAudioDetailFragment.getMPostDetailBean();
                    String string2 = postAudioDetailFragment.getPageName();
                    n10 = 4;
                    iFloatingApi = null;
                    a.t(a9, postSubjectItem, string2, null, n10, null);
                } else {
                    Object object2;
                    object = postAudioDetailFragment.getMAudioApi();
                    if (object != null && (n11 = (int)(object.c() ? 1 : 0)) == n9) {
                        object = postAudioDetailFragment.k;
                        if (object != null && (object2 = postAudioDetailFragment.getMAudioApi()) != null) {
                            IAudioApi$a.a((IAudioApi)object2, (AudioBean)object, false, n8, null);
                        }
                    } else {
                        object = postAudioDetailFragment.getMAudioApi();
                        if (object != null) {
                            object.prepare();
                        }
                    }
                    n11 = R$drawable.post_icon_pro_pause;
                    appCompatImageView.setImageResource(n11);
                    a9 = a.a;
                    PostSubjectItem postSubjectItem = postAudioDetailFragment.getMPostDetailBean();
                    object2 = postAudioDetailFragment.getPageName();
                    n10 = 4;
                    iFloatingApi = null;
                    a.v(a9, postSubjectItem, (String)object2, null, n10, null);
                }
            } else {
                Object object3;
                object = postAudioDetailFragment.k;
                if (object != null && (object3 = postAudioDetailFragment.getMAudioApi()) != null) {
                    IAudioApi$a.a((IAudioApi)object3, (AudioBean)object, false, n8, null);
                }
                int n12 = R$drawable.post_icon_pro_pause;
                appCompatImageView.setImageResource(n12);
                a9 = a.a;
                PostSubjectItem postSubjectItem = postAudioDetailFragment.getMPostDetailBean();
                object3 = postAudioDetailFragment.getPageName();
                n10 = 4;
                iFloatingApi = null;
                a.v(a9, postSubjectItem, (String)object3, null, n10, null);
            }
        } else {
            int n13;
            object = postAudioDetailFragment.getMAudioApi();
            if (object != null && (n13 = object.f()) == n9) {
                object = postAudioDetailFragment.getMAudioApi();
                if (object != null) {
                    object.pause();
                }
                n13 = R$drawable.post_icon_pro_play;
                appCompatImageView.setImageResource(n13);
                a9 = a.a;
                PostSubjectItem postSubjectItem = postAudioDetailFragment.getMPostDetailBean();
                String string3 = postAudioDetailFragment.getPageName();
                int n14 = 4;
                Object var8_11 = null;
                a.t(a9, postSubjectItem, string3, null, n14, null);
            } else {
                Object object4;
                object = postAudioDetailFragment.getMAudioApi();
                if (object != null && (n13 = object.c()) == n9) {
                    object = postAudioDetailFragment.k;
                    if (object != null && (object4 = postAudioDetailFragment.getMAudioApi()) != null) {
                        IAudioApi$a.a((IAudioApi)object4, (AudioBean)object, false, n8, null);
                    }
                } else {
                    object = postAudioDetailFragment.getMAudioApi();
                    if (object != null) {
                        object.prepare();
                    }
                }
                n13 = R$drawable.post_icon_pro_pause;
                appCompatImageView.setImageResource(n13);
                a9 = a.a;
                PostSubjectItem postSubjectItem = postAudioDetailFragment.getMPostDetailBean();
                object4 = postAudioDetailFragment.getPageName();
                int n15 = 4;
                Object var8_12 = null;
                a.v(a9, postSubjectItem, (String)object4, null, n15, null);
            }
        }
    }

    private final void l1() {
        int n8;
        PostAudioDetailFragment postAudioDetailFragment = this;
        Object object = this.getMPostDetailBean();
        if (object != null && (object = ((PostSubjectItem)object).getMedia()) != null && (object = ((Media)object).getAudio()) != null && (n8 = object.size()) > 0) {
            int n9;
            WeakReference<Object> weakReference;
            Object object2;
            Object object3;
            int n10;
            n8 = 0;
            Object object4 = ((Audio)(object = (Audio)object.get(0))).getDuration();
            long l8 = object4 != null ? (Long)object4 : 0L;
            postAudioDetailFragment.l = l8;
            object4 = ((Audio)object).getUrl();
            if (object4 == null) {
                object4 = "";
            }
            WeakReference<Object> weakReference2 = object4;
            object4 = this.getMPostDetailBean();
            if (object4 != null) {
                n10 = 1;
                object4 = PostSubjectItem.getCoverUrl$default((PostSubjectItem)object4, false, n10, null);
                object3 = object4;
            } else {
                object3 = null;
            }
            Serializable serializable = ((Audio)object).getDuration();
            object4 = ((Audio)object).getSize();
            if (object4 != null) {
                int n11 = (Integer)object4;
                l8 = n11;
                object4 = l8;
                object2 = object4;
            } else {
                object2 = null;
            }
            String string2 = ((Audio)object).getUrl();
            object4 = this.getMPostDetailBean();
            if (object4 != null) {
                weakReference = object4 = ((PostSubjectItem)object4).getTitle();
            } else {
                n9 = 0;
                weakReference = null;
            }
            object4 = this.getMPostDetailBean();
            WeakReference<Object> weakReference3 = object4 != null ? (object4 = ((PostSubjectItem)object4).getContent()) : null;
            object = ((Audio)object).getBitrate();
            object4 = this.getMPostDetailBean();
            WeakReference<Object> weakReference4 = object4 != null ? (object4 = ((PostSubjectItem)object4).getRec_ops()) : null;
            object4 = this.getMPostDetailBean();
            WeakReference<Object> weakReference5 = object4 != null ? (object4 = ((PostSubjectItem)object4).getPostId()) : null;
            object4 = this.getMPostDetailBean();
            WeakReference<Object> weakReference6 = object4 != null && (object4 = ((PostSubjectItem)object4).getSubject()) != null ? (object4 = ((Subject)object4).getSubjectId()) : null;
            object4 = this.getMPostDetailBean();
            WeakReference<Object> weakReference7 = object4 != null && (object4 = ((PostSubjectItem)object4).getSubject()) != null ? (object4 = ((Subject)object4).getTitle()) : null;
            object4 = this.getMPostDetailBean();
            WeakReference<Object> weakReference8 = object4 != null && (object4 = ((PostSubjectItem)object4).getGroup()) != null ? (object4 = ((Group)object4).getGroupId()) : null;
            WeakReference<Object> weakReference9 = object4;
            int n12 = 857856;
            object4 = new Object((String)((Object)weakReference2), (String)object3, (Long)serializable, (Long)object2, string2, (String)((Object)weakReference), (String)((Object)weakReference3), (Integer)object, null, null, null, (String)((Object)weakReference4), null, (String)((Object)weakReference5), (String)((Object)weakReference6), (String)((Object)weakReference8), 0, (String)((Object)weakReference7), 0, 0, n12, null);
            postAudioDetailFragment.k = object4;
            object = this.getMFloatApi();
            if (object != null) {
                weakReference2 = this.getActivity();
                weakReference9 = new WeakReference<Object>(weakReference2);
                object.a(weakReference9, (AudioBean)object4);
            }
            if ((object = this.getMFloatApi()) != null) {
                object.h();
            }
            if ((object = this.getMFloatApi()) != null) {
                object.d(postAudioDetailFragment);
            }
            if ((object = this.getMAudioApi()) != null) {
                n10 = 2;
                weakReference2 = null;
                IAudioApi$a.a((IAudioApi)object, object4, false, n10, null);
            }
            object3 = a.a;
            serializable = this.getMPostDetailBean();
            object2 = this.getPageName();
            n9 = 4;
            weakReference3 = null;
            string2 = null;
            a.b((a)object3, (PostSubjectItem)serializable, (String)object2, null, n9, null);
        }
    }

    private final void m1() {
        Ref$LongRef ref$LongRef = new Ref$LongRef();
        Object object = (p)this.getMViewBinding();
        if (object != null && (object = ((p)object).e) != null) {
            PostAudioDetailFragment$b postAudioDetailFragment$b = new PostAudioDetailFragment$b(ref$LongRef, this);
            ((SeekBar)object).setOnSeekBarChangeListener(postAudioDetailFragment$b);
        }
    }

    private static final IAudioApi mAudioApi_delegate$lambda$0() {
        Object[] objectArray = new Object[]{};
        return (IAudioApi)TheRouter.d(IAudioApi.class, objectArray);
    }

    private final void n1() {
        Object object;
        Object object2;
        int n8;
        int n9;
        int n10;
        Object object3 = this.getMPostDetailBean();
        int n11 = 0;
        Object object4 = null;
        Object object5 = 0;
        Object object6 = null;
        if (object3 != null) {
            n10 = 1;
            object3 = PostSubjectItem.getCoverUrl$default((PostSubjectItem)object3, false, n10, null);
        } else {
            n9 = 0;
            object3 = null;
        }
        n9 = TextUtils.isEmpty((CharSequence)object3);
        if (n9 != 0) {
            object3 = (p)this.getMViewBinding();
            if (object3 != null && (object3 = ((p)object3).p) != null) {
                n11 = com.transsion.baseui.R$mipmap.default_audio_ic_9_16;
                ((AppCompatImageView)object3).setImageResource(n11);
            }
            if ((object3 = (p)this.getMViewBinding()) != null && (object3 = ((p)object3).m) != null) {
                jg.c.g((View)object3);
            }
            return;
        }
        object3 = this.getMPostDetailBean();
        object4 = "";
        if (object3 != null && (object3 = ((PostSubjectItem)object3).getMedia()) != null) {
            object5 = ((Media)object3).getCover();
            if (object5 != null) {
                object5 = ((Cover)object5).getUrl();
            } else {
                n8 = 0;
                object5 = null;
            }
            object2 = ((Media)object3).getCover();
            if (object2 != null) {
                object2 = ((Cover)object2).getThumbnail();
            } else {
                n10 = 0;
                object2 = null;
            }
            object = ((Media)object3).getCover();
            object = object != null ? ((Cover)object).getWidth() : null;
            object3 = ((Media)object3).getCover();
            if (object3 != null) {
                object3 = ((Cover)object3).getHeight();
            } else {
                n9 = 0;
                object3 = null;
            }
            boolean bl = TextUtils.isEmpty((CharSequence)object5);
            if (bl) {
                object3 = this.getMPostDetailBean();
                if (object3 != null && (object3 = ((PostSubjectItem)object3).getSubject()) != null && (object3 = ((Subject)object3).getCover()) != null) {
                    object5 = object3 = ((Cover)object3).getUrl();
                } else {
                    n8 = 0;
                    object5 = null;
                }
                object3 = this.getMPostDetailBean();
                if (object3 != null && (object3 = ((PostSubjectItem)object3).getSubject()) != null && (object3 = ((Subject)object3).getCover()) != null) {
                    object2 = object3 = ((Cover)object3).getThumbnail();
                } else {
                    n10 = 0;
                    object2 = null;
                }
                object3 = this.getMPostDetailBean();
                if (object3 != null && (object3 = ((PostSubjectItem)object3).getSubject()) != null && (object3 = ((Subject)object3).getCover()) != null) {
                    object3 = ((Cover)object3).getWidth();
                } else {
                    n9 = 0;
                    object3 = null;
                }
                object = this.getMPostDetailBean();
                if (object != null && (object = ((PostSubjectItem)object).getSubject()) != null && (object = ((Subject)object).getCover()) != null) {
                    object6 = ((Cover)object).getHeight();
                }
            } else {
                object6 = object3;
                object3 = object;
            }
        } else {
            object2 = object4;
            object3 = object5;
            object6 = object5;
            object5 = object4;
        }
        if ((object = (p)this.getMViewBinding()) != null && (object = ((p)object).p) != null) {
            f$a f$a = ej.f.a;
            Object object7 = ((View)object).getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(object7, string2);
            object7 = f$a.m((Context)object7);
            if (object5 == null) {
                object5 = object4;
            }
            object5 = ((f$b)object7).g((String)object5);
            int n12 = R$color.cl37;
            object5 = ((f$b)object5).i(n12);
            n9 = object3 != null ? ((Integer)object3).intValue() : f$a.c();
            object3 = ((f$b)object5).m(n9);
            n8 = object6 != null ? ((Integer)object6).intValue() : f$a.c();
            object3 = ((f$b)object3).c(n8);
            if (object2 != null) {
                object4 = object2;
            }
            object3 = ((f$b)object3).l((String)object4);
            ((f$b)object3).d((ImageView)object);
        }
    }

    private static final IFloatingApi o1() {
        Object[] objectArray = new Object[]{};
        return (IFloatingApi)TheRouter.d(IFloatingApi.class, objectArray);
    }

    private final void q1(String object, AudioBean object2) {
        Intent intent = new Intent();
        String string2 = "audio";
        intent.putExtra(string2, (Serializable)object2);
        object2 = "id";
        intent.putExtra((String)object2, (String)object);
        object = this.getActivity();
        if (object != null) {
            int n8 = -1;
            ((Activity)object).setResult(n8, intent);
        }
    }

    private final void r1() {
        Object object = (p)this.getMViewBinding();
        if (object != null) {
            View view = ((p)object).o;
            int n8 = R$mipmap.icon_white_back;
            ((AppCompatImageView)view).setImageResource(n8);
            view = ((p)object).A;
            FragmentActivity fragmentActivity = this.requireActivity();
            int n9 = R$color.cl38;
            n8 = b.getColor(fragmentActivity, n9);
            ((TextView)view).setTextColor(n8);
            object = ((p)object).u;
            int n10 = com.tn.lib.widget.R$drawable.libui_mask_cl45_0p_to_30p;
            ((View)object).setBackgroundResource(n10);
        }
    }

    private final void s1(long l8) {
        long l9 = this.l;
        long l10 = 1000;
        float f9 = l8;
        float f10 = l9 *= l10;
        f9 /= f10;
        int n8 = 100;
        f10 = n8;
        int n9 = (int)(f9 *= f10);
        Object object = (p)this.getMViewBinding();
        if (object != null && (object = ((p)object).e) != null) {
            ((ProgressBar)object).setProgress(n9);
        }
        if ((object = (p)this.getMViewBinding()) != null && (object = ((p)object).e) != null) {
            ((ProgressBar)object).setProgress(n9);
        }
        Object object2 = com.transsion.postdetail.util.n.d(l8);
        Object object3 = com.transsion.postdetail.util.n.d(l9);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append("/");
        stringBuilder.append((String)object3);
        object2 = stringBuilder.toString();
        object3 = (p)this.getMViewBinding();
        if (object3 != null && (object3 = ((p)object3).b) != null) {
            ((TextView)object3).setText((CharSequence)object2);
        }
        if ((object2 = (p)this.getMViewBinding()) != null && (object2 = ((p)object2).d) != null) {
            int n10 = R$drawable.post_icon_pro_pause;
            ((AppCompatImageView)object2).setImageResource(n10);
        }
    }

    public void F0() {
        int n8;
        int n9;
        int n10;
        Object object = (p)this.getMViewBinding();
        if (object != null && (object = ((p)object).p) != null) {
            jg.c.k((View)object);
        }
        if ((object = this.getMPostDetailBean()) != null && (object = ((PostSubjectItem)object).getMedia()) != null && (object = ((Media)object).getAudio()) != null && (n10 = (n9 = (object = (Collection)object).isEmpty()) ^ (n8 = 1)) == n8) {
            this.l1();
            this.n1();
        }
        if ((object = (p)this.getMViewBinding()) != null && (object = ((p)object).C) != null) {
            n8 = 8;
            ((View)object).setVisibility(n8);
        }
    }

    public void G0() {
        Object object;
        int n8;
        Object object2 = (p)this.getMViewBinding();
        if (object2 != null && (object2 = ((p)object2).l) != null) {
            n8 = 0;
            object = null;
            ((androidx.constraintlayout.widget.Group)object2).setVisibility(0);
        }
        this.r1();
        object2 = this.getResources();
        n8 = R$dimen.post_surface_height;
        float f9 = ((Resources)object2).getDimension(n8);
        object = (p)this.getMViewBinding();
        if (object != null && (object = ((p)object).f) != null) {
            d1 d12 = new d1(f9, this);
            ((AppBarLayout)object).addOnOffsetChangedListener(d12);
        }
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, d d9) {
        com.transsion.player.orplayer.f$a.a(this, bl, n8, n9, d9);
    }

    public String getPageName() {
        return "postdetail_audio";
    }

    public void initAudioListener() {
        Object object = (p)this.getMViewBinding();
        if (object != null && (object = ((p)object).d) != null) {
            e1 e12 = new e1(this, (AppCompatImageView)object);
            ((View)object).setOnClickListener(e12);
        }
        if ((object = this.getMAudioApi()) != null) {
            object.addPlayerListener(this);
        }
        this.m1();
    }

    public void initPlayer() {
        com.transsion.player.orplayer.f$a.b(this);
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(e e9) {
        com.transsion.player.orplayer.f$a.c(this, e9);
    }

    public void onBufferedPosition(long l8, e e9) {
        com.transsion.player.orplayer.f$a.d(this, l8, e9);
    }

    public void onCompletion(e object) {
        boolean bl;
        com.transsion.player.orplayer.f$a.e(this, (e)object);
        object = this.k;
        if (object != null) {
            Object object2 = this.getMAudioApi();
            if (object2 != null) {
                bl = object2.b((AudioBean)object);
                object = bl;
            } else {
                bl = false;
                object = null;
            }
            object2 = Boolean.TRUE;
            bl = Intrinsics.c(object, object2);
        } else {
            bl = false;
            object = null;
        }
        if (bl && (object = (p)this.getMViewBinding()) != null && (object = ((p)object).d) != null) {
            int n8 = R$drawable.post_icon_play;
            ((AppCompatImageView)object).setImageResource(n8);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        Object object = this.getMAudioApi();
        if (object != null) {
            object.removePlayerListener(this);
        }
        if ((object = this.getMFloatApi()) != null) {
            object.j(this);
        }
    }

    public void onFocusChange(boolean bl) {
        com.transsion.player.orplayer.f$a.g(this, bl);
    }

    public void onIsPlayingChanged(boolean bl) {
        com.transsion.player.orplayer.f$a.h(this, bl);
    }

    public void onLoadingBegin(e e9) {
        com.transsion.player.orplayer.f$a.i(this, e9);
    }

    public void onLoadingEnd(e e9) {
        com.transsion.player.orplayer.f$a.k(this, e9);
    }

    public void onLoadingProgress(int n8, float f9, e e9) {
        com.transsion.player.orplayer.f$a.m(this, n8, f9, e9);
    }

    public void onLoopingStart() {
        com.transsion.player.orplayer.f$a.o(this);
    }

    public void onMediaItemTransition(String string2) {
        com.transsion.player.orplayer.f$a.p(this, string2);
    }

    public void onPlayError(PlayError playError, e e9) {
        com.transsion.player.orplayer.f$a.q(this, playError, e9);
    }

    public void onPlayerRelease(e e9) {
        com.transsion.player.orplayer.f$a.t(this, e9);
    }

    public void onPlayerReset() {
        com.transsion.player.orplayer.f$a.v(this);
    }

    public void onPrepare(e e9) {
        com.transsion.player.orplayer.f$a.w(this, e9);
    }

    public void onProgress(long l8, e object) {
        boolean bl;
        com.transsion.player.orplayer.f$a.y(this, l8, (e)object);
        object = this.k;
        if (object != null) {
            Object object2 = this.getMAudioApi();
            if (object2 != null) {
                bl = object2.b((AudioBean)object);
                object = bl;
            } else {
                bl = false;
                object = null;
            }
            object2 = Boolean.TRUE;
            bl = Intrinsics.c(object, object2);
        } else {
            bl = false;
            object = null;
        }
        if (bl) {
            this.s1(l8);
        } else {
            Object object3 = (p)this.getMViewBinding();
            if (object3 != null && (object3 = ((p)object3).d) != null) {
                int n8 = R$drawable.post_icon_play;
                ((AppCompatImageView)object3).setImageResource(n8);
            }
        }
    }

    public void onRemove() {
        Object object = (p)this.getMViewBinding();
        if (object != null && (object = ((p)object).d) != null) {
            int n8 = R$drawable.post_icon_pro_play;
            ((AppCompatImageView)object).setImageResource(n8);
        }
    }

    public void onRenderFirstFrame() {
        com.transsion.player.orplayer.f$a.A(this);
    }

    public void onSetDataSource() {
        com.transsion.player.orplayer.f$a.B(this);
    }

    public void onTracksAudioBitrateChange(int n8) {
        com.transsion.player.orplayer.f$a.C(this, n8);
    }

    public void onTracksChange(c c9) {
        com.transsion.player.orplayer.f$a.D(this, c9);
    }

    public void onTracksVideoBitrateChange(int n8) {
        com.transsion.player.orplayer.f$a.E(this, n8);
    }

    public void onVideoPause(e object) {
        boolean bl;
        com.transsion.player.orplayer.f$a.F(this, (e)object);
        object = this.k;
        if (object != null) {
            Object object2 = this.getMAudioApi();
            if (object2 != null) {
                bl = object2.b((AudioBean)object);
                object = bl;
            } else {
                bl = false;
                object = null;
            }
            object2 = Boolean.TRUE;
            bl = Intrinsics.c(object, object2);
        } else {
            bl = false;
            object = null;
        }
        if (bl && (object = (p)this.getMViewBinding()) != null && (object = ((p)object).d) != null) {
            int n8 = R$drawable.post_icon_play;
            ((AppCompatImageView)object).setImageResource(n8);
        }
    }

    public void onVideoSizeChanged(int n8, int n9) {
        com.transsion.player.orplayer.f$a.H(this, n8, n9);
    }

    public void onVideoStart(e object) {
        boolean bl;
        com.transsion.player.orplayer.f$a.I(this, (e)object);
        object = this.k;
        if (object != null) {
            Object object2 = this.getMAudioApi();
            if (object2 != null) {
                bl = object2.b((AudioBean)object);
                object = bl;
            } else {
                bl = false;
                object = null;
            }
            object2 = Boolean.TRUE;
            bl = Intrinsics.c(object, object2);
        } else {
            bl = false;
            object = null;
        }
        if (bl && (object = (p)this.getMViewBinding()) != null && (object = ((p)object).d) != null) {
            int n8 = R$drawable.post_icon_pro_pause;
            ((AppCompatImageView)object).setImageResource(n8);
        }
    }

    public final void p1() {
        boolean bl;
        boolean bl2;
        IAudioApi iAudioApi = this.getMAudioApi();
        if (iAudioApi != null && (bl2 = iAudioApi.f()) == (bl = true)) {
            bl2 = false;
            iAudioApi = null;
            AudioBean audioBean = this.k;
            this.q1(null, audioBean);
        }
    }

    public void setOnSeekCompleteListener() {
        com.transsion.player.orplayer.f$a.K(this);
    }
}

