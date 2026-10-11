/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.view;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.integration.webp.decoder.WebpDrawable;
import com.bumptech.glide.integration.webp.decoder.WebpDrawableTransformation;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.resource.bitmap.CenterInside;
import com.bumptech.glide.request.BaseRequestOptions;
import com.cloud.hisavana.sdk.common.util.l;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.audio.R$id;
import com.transsion.audio.R$layout;
import com.transsion.audio.R$mipmap;
import com.transsion.audio.player.AudioPlayer;
import com.transsion.audio.player.AudioPlayer$a;
import com.transsion.audio.view.EnFloatingView$a;
import com.transsion.audio.view.EnFloatingView$b;
import com.transsion.audio.view.EnFloatingView$c;
import com.transsion.audio.view.EnFloatingView$d;
import com.transsion.audio.view.EnFloatingView$e;
import com.transsion.audio.view.EnFloatingView$f;
import com.transsion.audio.view.FloatingMagnetView;
import com.transsion.audio.view.a;
import com.transsion.audio.view.b;
import com.transsion.audio.view.d;
import com.transsion.audio.viewmodel.HistoryListManager;
import com.transsion.audio.viewmodel.HistoryListManager$a;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.room.api.IAudioApi;
import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import java.io.Serializable;
import java.util.List;
import lj.m0;
import oh.h;

public class EnFloatingView
extends FloatingMagnetView
implements View.OnClickListener {
    private final bj.d h;
    private List i;
    private int j;
    private EnFloatingView$f k;
    String l;
    private Boolean m;
    DownloadListBean n;
    private final lj.a o;

    public EnFloatingView(Context context) {
        int n8 = R$layout.new_en_floating_view;
        this(context, n8);
    }

    public EnFloatingView(Context object, int n8) {
        super((Context)object, null);
        Serializable serializable;
        this.i = serializable = new Serializable();
        this.j = 0;
        serializable = Boolean.FALSE;
        this.m = serializable;
        this.n = null;
        EnFloatingView$a enFloatingView$a = new EnFloatingView$a(this);
        this.o = enFloatingView$a;
        View.inflate((Context)object, n8, this);
        int n9 = R$id.clRoot;
        this.h = object = bj.d.a((ConstraintLayout)this.findViewById(n9));
        this.r();
        this.s();
        object = this.q(true);
        this.setLayoutParams((ViewGroup.LayoutParams)object);
    }

    private void A() {
        Object object = this.h;
        if (object == null) {
            return;
        }
        object = new CenterInside();
        Object object2 = Glide.with(this.getContext().getApplicationContext());
        Object object3 = R$mipmap.libui_audio_playing_2;
        object2 = (RequestBuilder)((RequestManager)object2).load((Integer)object3).optionalTransform((Transformation)object);
        object3 = new WebpDrawableTransformation((Transformation)object);
        object = (RequestBuilder)((BaseRequestOptions)object2).optionalTransform(WebpDrawable.class, (Transformation)object3);
        object2 = this.h.g;
        ((RequestBuilder)object).into((ImageView)object2);
        object = this.h.h;
        int n8 = R$mipmap.ic_audio_ctl_play;
        ((AppCompatImageView)object).setImageResource(n8);
    }

    public static /* synthetic */ void j(EnFloatingView enFloatingView, DownloadListBean downloadListBean) {
        enFloatingView.u(downloadListBean);
    }

    public static /* synthetic */ void k(EnFloatingView enFloatingView, List list2) {
        enFloatingView.t(list2);
    }

    static /* bridge */ /* synthetic */ bj.d l(EnFloatingView enFloatingView) {
        return enFloatingView.h;
    }

    static /* bridge */ /* synthetic */ void m(EnFloatingView enFloatingView, Boolean bl) {
        enFloatingView.m = bl;
    }

    static /* bridge */ /* synthetic */ FrameLayout.LayoutParams n(EnFloatingView enFloatingView, boolean bl) {
        return enFloatingView.q(bl);
    }

    private void o() {
        Object object = this.h;
        if (object == null) {
            return;
        }
        object = AudioPlayer.i;
        Object object2 = ((AudioPlayer$a)object).a();
        boolean n8 = ((AudioPlayer)object2).J();
        if (n8) {
            ((AudioPlayer$a)object).a().T();
            object = this.h.h;
            int n9 = R$mipmap.ic_audio_ctl_pause;
            ((AppCompatImageView)object).setImageResource(n9);
        } else {
            object2 = d.k().m();
            boolean bl = ((AudioBean)object2).isChangeToLocalPath();
            if (bl) {
                bl = false;
                ((AudioBean)object2).setChangeToLocalPath(false);
                object = ((AudioPlayer$a)object).a();
                ((AudioPlayer)object).L((AudioBean)object2);
            } else {
                object = ((AudioPlayer$a)object).a();
                ((AudioPlayer)object).K();
            }
            object = this.h.h;
            int n10 = R$mipmap.ic_audio_ctl_play;
            ((AppCompatImageView)object).setImageResource(n10);
        }
    }

    private int p() {
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        return (int)TypedValue.applyDimension(1, 80.0f, displayMetrics);
    }

    private FrameLayout.LayoutParams q(boolean bl) {
        FrameLayout.LayoutParams layoutParams;
        int n8;
        int n9 = -2;
        if (bl) {
            n8 = -1;
            layoutParams = new FrameLayout.LayoutParams(n8, n9);
        } else {
            layoutParams = new FrameLayout.LayoutParams(n9, n9);
        }
        layoutParams.gravity = 8388691;
        n9 = layoutParams.topMargin;
        n8 = layoutParams.rightMargin;
        int n10 = this.p();
        layoutParams.setMargins(0, n9, n8, n10);
        return layoutParams;
    }

    private void r() {
        HistoryListManager.e.b().r();
    }

    private void s() {
        Object object = this.h;
        if (object != null) {
            ((bj.d)object).h.setOnClickListener(this);
            this.h.f.setOnClickListener(this);
            this.h.e.setOnClickListener(this);
            this.h.i.setOnClickListener(this);
            object = this.h.c;
            ((View)object).setOnClickListener(this);
        }
        object = p.a;
        Object object2 = Utils.a();
        object = ((p$a)object).a((Context)object2);
        object2 = this.o;
        object.e((m0)object2);
    }

    private /* synthetic */ void t(List list2) {
        boolean bl = list2.isEmpty();
        if (!bl) {
            int n8;
            this.i = list2;
            bl = false;
            this.j = 0;
            AppCompatImageView appCompatImageView = this.h.f;
            int n9 = list2.size() + -1;
            n9 = n9 > (n8 = this.j) ? R$mipmap.ic_audio_next_enable : R$mipmap.ic_audio_next_disable;
            appCompatImageView.setImageResource(n9);
        }
    }

    private /* synthetic */ void u(DownloadListBean downloadListBean) {
        int n8;
        List list2;
        if (downloadListBean != null && (list2 = downloadListBean.getItems()) != null && (n8 = (list2 = downloadListBean.getItems()).size()) > 0) {
            this.n = downloadListBean;
        }
    }

    private void v() {
        Object object = this.h;
        if (object == null) {
            return;
        }
        object = ((bj.d)object).h;
        int n8 = R$mipmap.ic_audio_ctl_pause;
        ((AppCompatImageView)object).setImageResource(n8);
        object = this.h.g;
        n8 = R$mipmap.ic_audio_right;
        ((AppCompatImageView)object).setImageResource(n8);
    }

    private void w() {
        Object object;
        int n8;
        EnFloatingView enFloatingView = this;
        AudioPlayer.i.a().T();
        Object object2 = d.k().m();
        Object object3 = IAudioApi.class;
        Object[] objectArray = null;
        int n9 = 1;
        if (object2 != null && (n8 = TextUtils.isEmpty((CharSequence)(object = ((AudioBean)object2).getSubjectId()))) == 0 && (object = this.n) != null && (n8 = (int)((object = ((DownloadListBean)object).getItems()).isEmpty() ? 1 : 0)) == 0) {
            int n10;
            String string2;
            Object object4;
            int n11;
            int n12;
            AudioBean audioBean;
            int n13;
            block8: {
                object = this.n.getItems();
                n13 = 0;
                audioBean = null;
                while (true) {
                    n12 = object.size();
                    n11 = -1;
                    if (n13 >= n12) break;
                    object4 = ((AudioBean)object2).getPostId();
                    n12 = TextUtils.equals((CharSequence)object4, string2 = ((DownloadItem)object.get(n13)).getPostId()) ? 1 : 0;
                    if (n12 == 0) {
                        ++n13;
                        continue;
                    }
                    break block8;
                    break;
                }
                n13 = n11;
            }
            if (n13 != n11 && n13 < (n10 = object.size() + -2)) {
                object2 = (DownloadItem)object.get(n13 += n9);
                object = ((DownloadItem)object2).getUrl();
                string2 = enFloatingView.n.getCover().getUrl();
                n12 = TextUtils.isEmpty((CharSequence)object) ? 1 : 0;
                if (n12 != 0) {
                    object = "";
                }
                Object object5 = object;
                long l8 = 0L;
                Long l9 = l8;
                Long l10 = ((DownloadItem)object2).getSize();
                String string3 = ((DownloadItem)object2).getUrl();
                String string4 = ((DownloadItem)object2).getName();
                Integer n14 = 0;
                Long l11 = l8;
                Long l12 = l8;
                String string5 = ((DownloadItem)object2).getResourceId();
                String string6 = ((DownloadItem)object2).getPostId();
                String string7 = enFloatingView.n.getSubjectId();
                object = enFloatingView.n;
                String string8 = ((DownloadListBean)object).getGroupId();
                int n15 = ((DownloadItem)object2).getSe();
                int n16 = ((DownloadItem)object2).getEp();
                String string9 = "";
                String string10 = "";
                String string11 = "";
                String string12 = "";
                object4 = audioBean;
                audioBean = new AudioBean((String)object5, string2, l9, l10, string3, string4, string9, n14, l11, l12, string10, string11, string5, string6, string7, string8, 0, string12, n15, n16);
                object2 = new Object[]{};
                object2 = (IAudioApi)TheRouter.d((Class)object3, (Object[])object2);
                object2.d(audioBean, n9 != 0);
            }
        } else {
            object2 = enFloatingView.i;
            int n17 = object2.size() - n9;
            if (n17 > (n8 = enFloatingView.j)) {
                object2 = enFloatingView.i;
                enFloatingView.j = n8 += n9;
                if ((object2 = (AudioBean)object2.get(n8)) != null) {
                    objectArray = new Object[]{};
                    object3 = (IAudioApi)TheRouter.d(object3, objectArray);
                    object3.d((AudioBean)object2, n9 != 0);
                }
            }
        }
    }

    private void x() {
        Object object = this.k;
        if (object != null) {
            object.a(this);
        }
        AudioPlayer.i.a().q();
        object = p.a;
        Object object2 = Utils.a();
        object = ((p$a)object).a((Context)object2);
        object2 = this.o;
        object.x((m0)object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void y(boolean bl) {
        Object object = d.k().m();
        if (object == null) return;
        Object object2 = this.h;
        if (object2 == null) {
            return;
        }
        try {
            CharSequence charSequence;
            object2 = ((AudioBean)object).getTitle();
            boolean bl2 = TextUtils.isEmpty((CharSequence)object2);
            if (bl2) {
                object2 = ((AudioBean)object).getDesc();
            }
            Object object3 = this.h;
            object3 = ((bj.d)object3).k;
            ((TextView)object3).setText((CharSequence)object2);
            object2 = ((AudioBean)object).getReadProcess();
            object = ((AudioBean)object).getDuration();
            if (object2 == null) return;
            if (object == null) {
                return;
            }
            if (bl) {
                charSequence = "00:00/00:00";
            } else {
                charSequence = new StringBuilder();
                long l8 = (Long)object2;
                object2 = dj.a.a(l8);
                ((StringBuilder)charSequence).append((String)object2);
                object2 = "/";
                ((StringBuilder)charSequence).append((String)object2);
                long l9 = (Long)object;
                object = dj.a.a(l9);
                ((StringBuilder)charSequence).append((String)object);
                charSequence = ((StringBuilder)charSequence).toString();
            }
            object = this.h;
            object = ((bj.d)object).l;
            ((TextView)object).setText(charSequence);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void z() {
        EnFloatingView$f enFloatingView$f = this.k;
        if (enFloatingView$f != null) {
            enFloatingView$f.b(this);
        }
    }

    public void attach(Context object) {
        Object object2 = this.h;
        if (object2 == null) {
            return;
        }
        object2 = HistoryListManager.e;
        Object object3 = ((HistoryListManager$a)object2).b().p();
        object = (u)object;
        c0 c02 = new a(this);
        ((LiveData)object3).j((u)object, c02);
        object = ((HistoryListManager$a)object2).b().v();
        object3 = (u)((Object)this.getContext());
        c02 = new b(this);
        ((LiveData)object).j((u)object3, c02);
        ((HistoryListManager$a)object2).b().r();
    }

    public void expanded() {
        Object object = this.h;
        if (object == null) {
            return;
        }
        ((bj.d)object).c.setVisibility(8);
        this.h.b.setVisibility(0);
        object = this.q(true);
        this.setLayoutParams((ViewGroup.LayoutParams)object);
    }

    public void expandedAnimation() {
        boolean bl;
        Object object = this.h;
        if (object != null && !(bl = ((Boolean)(object = this.m)).booleanValue())) {
            float f9 = 1.0f;
            object = new AlphaAnimation(f9, 0.0f);
            long l8 = 300L;
            ((Animation)object).setDuration(l8);
            Object object2 = new EnFloatingView$b(this);
            ((Animation)object).setAnimationListener((Animation.AnimationListener)object2);
            this.h.c.setAnimation((Animation)object);
            h h9 = oh.h.a;
            Context context = this.getContext();
            int n8 = -h9.e(context);
            float f10 = n8;
            object2 = new TranslateAnimation(f10, 0.0f, 0.0f, 0.0f);
            Object object3 = new EnFloatingView$c(this);
            ((Animation)object2).setAnimationListener((Animation.AnimationListener)object3);
            ((Animation)object2).setDuration(l8);
            this.h.b.startAnimation((Animation)object2);
            boolean bl2 = true;
            object3 = new AnimationSet(bl2);
            ((AnimationSet)object3).addAnimation((Animation)object);
            ((AnimationSet)object3).addAnimation((Animation)object2);
            ((Animation)object3).startNow();
        }
    }

    public boolean isPackUp() {
        int n8;
        Object object = this.h;
        boolean bl = false;
        if (object == null) {
            return false;
        }
        object = ((bj.d)object).b;
        int n9 = ((View)object).getVisibility();
        if (n9 == (n8 = 8)) {
            bl = true;
        }
        return bl;
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public void onClick(View view) {
        int n8;
        int n9 = view.getId();
        if (n9 == (n8 = R$id.iv_play)) {
            this.o();
        } else {
            n9 = view.getId();
            if (n9 == (n8 = R$id.iv_next)) {
                this.w();
            } else {
                n9 = view.getId();
                if (n9 == (n8 = R$id.iv_history)) {
                    this.z();
                } else {
                    n9 = view.getId();
                    if (n9 == (n8 = R$id.iv_remove)) {
                        this.x();
                    } else {
                        int n10 = view.getId();
                        if (n10 == (n9 = R$id.clPackUp)) {
                            this.expandedAnimation();
                        }
                    }
                }
            }
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void onProgress(int n8) {
        bj.d d9 = this.h;
        if (d9 == null) {
            return;
        }
        d9.j.setProgress(n8);
        this.y(false);
    }

    public void onSlideTheLeft() {
        this.packUpAnimation();
    }

    public void onStateChanged(int n8) {
        int n9 = 3;
        if (n8 != n9) {
            n9 = 4;
            if (n8 != n9 && n8 != (n9 = 5)) {
                n9 = 6;
                if (n8 == n9) {
                    this.v();
                    this.w();
                }
            } else {
                this.v();
            }
        } else {
            this.A();
        }
    }

    public void onViewClick() {
        Object object;
        Object object2 = com.transsion.baselib.report.l.a.o();
        if (object2 == null) {
            return;
        }
        boolean bl = ((String)(object2 = object2.getClass().getSimpleName())).contains((CharSequence)(object = "PostDetailActivity"));
        if (bl) {
            return;
        }
        object2 = d.k().m();
        if (object2 == null) {
            return;
        }
        object = ((AudioBean)object2).getPostId();
        boolean bl2 = TextUtils.isEmpty((CharSequence)object);
        if (bl2) {
            uh.b.a.e("This page is unavailable");
            return;
        }
        object = TheRouter.c("/post/detail").K("page_from", "audio_list");
        object2 = ((AudioBean)object2).getPostId();
        object2 = ((Navigator)object).K("id", (String)object2);
        object = MediaType.AUDIO.getValue();
        object2 = ((Navigator)object2).K("media_type", (String)object).z("from_comment", false);
        object = this.getContext();
        ((Navigator)object2).r((Context)object);
    }

    public void packUp() {
        Object object = this.h;
        if (object == null) {
            return;
        }
        ((bj.d)object).c.setVisibility(0);
        this.h.b.setVisibility(8);
        object = this.q(false);
        this.setLayoutParams((ViewGroup.LayoutParams)object);
    }

    public void packUpAnimation() {
        Object object = this.h;
        if (object == null) {
            return;
        }
        object = ((bj.d)object).b;
        int n8 = ((View)object).getVisibility();
        int n9 = 8;
        float f9 = 1.1E-44f;
        if (n8 != n9 && (n8 = (int)(((Boolean)(object = this.m)).booleanValue() ? 1 : 0)) == 0 && (n8 = (int)(((Boolean)(object = d.k().o())).booleanValue() ? 1 : 0)) == 0) {
            n9 = 1065353216;
            f9 = 1.0f;
            object = new AlphaAnimation(0.0f, f9);
            long l8 = 300L;
            ((Animation)object).setDuration(l8);
            Object object2 = new EnFloatingView$d(this);
            ((Animation)object).setAnimationListener((Animation.AnimationListener)object2);
            this.h.c.setAnimation((Animation)object);
            h h9 = oh.h.a;
            Context context = this.getContext();
            int n10 = -h9.e(context);
            float f10 = n10;
            object2 = new TranslateAnimation(0.0f, f10, 0.0f, 0.0f);
            Object object3 = new EnFloatingView$e(this);
            ((Animation)object2).setAnimationListener((Animation.AnimationListener)object3);
            ((Animation)object2).setDuration(l8);
            this.h.b.startAnimation((Animation)object2);
            boolean bl = true;
            object3 = new AnimationSet(bl);
            ((AnimationSet)object3).addAnimation((Animation)object);
            ((AnimationSet)object3).addAnimation((Animation)object2);
            ((Animation)object3).startNow();
        }
    }

    public void prepare() {
        Object object;
        Object object2 = d.k().m();
        if (object2 != null && (object = this.h) != null) {
            this.l = object = ((AudioBean)object2).getCover();
            object = ((AudioBean)object2).getReadProcess();
            object2 = ((AudioBean)object2).getDuration();
            if (object != null && object2 != null) {
                long l8;
                long l9 = (Long)object2;
                long l10 = l9 - (l8 = 0L);
                long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
                if (l11 <= 0) {
                    l9 = 1L;
                    object2 = l9;
                }
                long l12 = (Long)object;
                long l13 = (Long)object2;
                l12 /= l13;
                l13 = 100;
                int n8 = com.cloud.hisavana.sdk.common.util.l.a(l12 *= l13);
                this.h.j.setProgress(n8);
                object2 = this.h.f;
                object = this.i;
                int n9 = object.size();
                l11 = 1;
                int n10 = this.j;
                n9 = (n9 -= l11) > n10 ? R$mipmap.ic_audio_next_enable : R$mipmap.ic_audio_next_disable;
                ((AppCompatImageView)object2).setImageResource(n9);
                this.y((boolean)l11);
            }
        }
    }

    public void setOnOptionListener(EnFloatingView$f enFloatingView$f) {
        this.k = enFloatingView$f;
    }
}

