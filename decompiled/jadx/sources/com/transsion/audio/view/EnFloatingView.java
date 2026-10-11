package com.transsion.audio.view;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.u;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.integration.webp.decoder.WebpDrawable;
import com.bumptech.glide.integration.webp.decoder.WebpDrawableTransformation;
import com.bumptech.glide.load.resource.bitmap.CenterInside;
import com.google.android.material.card.MaterialCardView;
import com.therouter.TheRouter;
import com.transsion.audio.R$id;
import com.transsion.audio.R$layout;
import com.transsion.audio.R$mipmap;
import com.transsion.audio.player.AudioPlayer;
import com.transsion.audio.viewmodel.HistoryListManager;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.l;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.room.api.IAudioApi;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.manager.p;
import java.util.ArrayList;
import java.util.List;
import oh.h;

/* compiled from: source */
public class EnFloatingView extends FloatingMagnetView implements View.OnClickListener {
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final bj.d f52230h;

    /* renamed from: i  reason: collision with root package name */
    private List f52231i;

    /* renamed from: j  reason: collision with root package name */
    private int f52232j;

    /* renamed from: k  reason: collision with root package name */
    private f f52233k;

    /* renamed from: l  reason: collision with root package name */
    String f52234l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public Boolean f52235m;

    /* renamed from: n  reason: collision with root package name */
    DownloadListBean f52236n;

    /* renamed from: o  reason: collision with root package name */
    private final lj.a f52237o;

    /* compiled from: source */
    class a extends lj.a {
        a() {
        }

        public void e(DownloadBean downloadBean, String str) {
            if (!downloadBean.isVideo()) {
                AudioBean m11 = d.k().m();
                if (TextUtils.equals(m11.getResourceId(), downloadBean.getResourceId()) && m11.getUrl() != null && downloadBean.getPath() != null && m11.getUrl().startsWith("http")) {
                    m11.setUrl(downloadBean.getPath());
                    m11.setChangeToLocalPath(true);
                    HistoryListManager.f52262e.b().k(m11);
                }
            }
        }
    }

    /* compiled from: source */
    interface f {
        void a(ViewGroup viewGroup);

        void b(ViewGroup viewGroup);
    }

    public EnFloatingView(@NonNull Context context) {
        this(context, R$layout.new_en_floating_view);
    }

    private void A() {
        if (this.f52230h != null) {
            CenterInside centerInside = new CenterInside();
            ((RequestBuilder) ((RequestBuilder) Glide.with(getContext().getApplicationContext()).load(Integer.valueOf(R$mipmap.libui_audio_playing_2)).optionalTransform(centerInside)).optionalTransform(WebpDrawable.class, new WebpDrawableTransformation(centerInside))).into((ImageView) this.f52230h.f50307g);
            this.f52230h.f50308h.setImageResource(R$mipmap.ic_audio_ctl_play);
        }
    }

    private void o() {
        if (this.f52230h != null) {
            AudioPlayer.a aVar = AudioPlayer.f52190i;
            if (aVar.a().J()) {
                aVar.a().T();
                this.f52230h.f50308h.setImageResource(R$mipmap.ic_audio_ctl_pause);
                return;
            }
            AudioBean m11 = d.k().m();
            if (m11.isChangeToLocalPath()) {
                m11.setChangeToLocalPath(false);
                aVar.a().L(m11);
            } else {
                aVar.a().K();
            }
            this.f52230h.f50308h.setImageResource(R$mipmap.ic_audio_ctl_play);
        }
    }

    private int p() {
        return (int) TypedValue.applyDimension(1, 80.0f, Resources.getSystem().getDisplayMetrics());
    }

    /* access modifiers changed from: private */
    public FrameLayout.LayoutParams q(boolean z10) {
        FrameLayout.LayoutParams layoutParams;
        if (z10) {
            layoutParams = new FrameLayout.LayoutParams(-1, -2);
        } else {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        }
        layoutParams.gravity = MaterialCardView.CHECKED_ICON_GRAVITY_BOTTOM_START;
        layoutParams.setMargins(0, layoutParams.topMargin, layoutParams.rightMargin, p());
        return layoutParams;
    }

    private void r() {
        HistoryListManager.f52262e.b().r();
    }

    private void s() {
        bj.d dVar = this.f52230h;
        if (dVar != null) {
            dVar.f50308h.setOnClickListener(this);
            this.f52230h.f50306f.setOnClickListener(this);
            this.f52230h.f50305e.setOnClickListener(this);
            this.f52230h.f50309i.setOnClickListener(this);
            this.f52230h.f50303c.setOnClickListener(this);
        }
        p.f71502a.a(Utils.a()).e(this.f52237o);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(List list) {
        int i11;
        if (!list.isEmpty()) {
            this.f52231i = list;
            this.f52232j = 0;
            AppCompatImageView appCompatImageView = this.f52230h.f50306f;
            if (list.size() - 1 > this.f52232j) {
                i11 = R$mipmap.ic_audio_next_enable;
            } else {
                i11 = R$mipmap.ic_audio_next_disable;
            }
            appCompatImageView.setImageResource(i11);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(DownloadListBean downloadListBean) {
        if (downloadListBean != null && downloadListBean.getItems() != null && downloadListBean.getItems().size() > 0) {
            this.f52236n = downloadListBean;
        }
    }

    private void v() {
        bj.d dVar = this.f52230h;
        if (dVar != null) {
            dVar.f50308h.setImageResource(R$mipmap.ic_audio_ctl_pause);
            this.f52230h.f50307g.setImageResource(R$mipmap.ic_audio_right);
        }
    }

    private void w() {
        DownloadListBean downloadListBean;
        AudioPlayer.f52190i.a().T();
        AudioBean m11 = d.k().m();
        Class<IAudioApi> cls = IAudioApi.class;
        if (m11 == null || TextUtils.isEmpty(m11.getSubjectId()) || (downloadListBean = this.f52236n) == null || downloadListBean.getItems().isEmpty()) {
            int size = this.f52231i.size() - 1;
            int i11 = this.f52232j;
            if (size > i11) {
                List list = this.f52231i;
                int i12 = i11 + 1;
                this.f52232j = i12;
                AudioBean audioBean = (AudioBean) list.get(i12);
                if (audioBean != null) {
                    ((IAudioApi) TheRouter.d(cls, new Object[0])).d(audioBean, true);
                    return;
                }
                return;
            }
            return;
        }
        List<DownloadItem> items = this.f52236n.getItems();
        int i13 = 0;
        while (true) {
            if (i13 >= items.size()) {
                i13 = -1;
                break;
            } else if (TextUtils.equals(m11.getPostId(), items.get(i13).getPostId())) {
                break;
            } else {
                i13++;
            }
        }
        if (i13 != -1 && i13 < items.size() - 2) {
            DownloadItem downloadItem = items.get(i13 + 1);
            String url = downloadItem.getUrl();
            String url2 = this.f52236n.getCover().getUrl();
            if (TextUtils.isEmpty(url)) {
                url = "";
            }
            ((IAudioApi) TheRouter.d(cls, new Object[0])).d(new AudioBean(url, url2, 0L, downloadItem.getSize(), downloadItem.getUrl(), downloadItem.getName(), "", 0, 0L, 0L, "", "", downloadItem.getResourceId(), downloadItem.getPostId(), this.f52236n.getSubjectId(), this.f52236n.getGroupId(), 0, "", downloadItem.getSe(), downloadItem.getEp()), true);
        }
    }

    private void x() {
        f fVar = this.f52233k;
        if (fVar != null) {
            fVar.a(this);
        }
        AudioPlayer.f52190i.a().q();
        p.f71502a.a(Utils.a()).x(this.f52237o);
    }

    private void y(boolean z10) {
        String str;
        AudioBean m11 = d.k().m();
        if (m11 != null && this.f52230h != null) {
            try {
                String title = m11.getTitle();
                if (TextUtils.isEmpty(title)) {
                    title = m11.getDesc();
                }
                this.f52230h.f50311k.setText(title);
                Long readProcess = m11.getReadProcess();
                Long duration = m11.getDuration();
                if (readProcess == null) {
                    return;
                }
                if (duration != null) {
                    if (z10) {
                        str = "00:00/00:00";
                    } else {
                        str = dj.a.a(readProcess.longValue()) + "/" + dj.a.a(duration.longValue());
                    }
                    this.f52230h.f50312l.setText(str);
                }
            } catch (Exception unused) {
            }
        }
    }

    private void z() {
        f fVar = this.f52233k;
        if (fVar != null) {
            fVar.b(this);
        }
    }

    public void attach(Context context) {
        if (this.f52230h != null) {
            HistoryListManager.a aVar = HistoryListManager.f52262e;
            aVar.b().p().j((u) context, new a(this));
            aVar.b().v().j((u) getContext(), new b(this));
            aVar.b().r();
        }
    }

    public void expanded() {
        bj.d dVar = this.f52230h;
        if (dVar != null) {
            dVar.f50303c.setVisibility(8);
            this.f52230h.f50302b.setVisibility(0);
            setLayoutParams(q(true));
        }
    }

    public void expandedAnimation() {
        if (this.f52230h != null && !this.f52235m.booleanValue()) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(300);
            alphaAnimation.setAnimationListener(new b());
            this.f52230h.f50303c.setAnimation(alphaAnimation);
            TranslateAnimation translateAnimation = new TranslateAnimation((float) (-h.f34729a.e(getContext())), 0.0f, 0.0f, 0.0f);
            translateAnimation.setAnimationListener(new c());
            translateAnimation.setDuration(300);
            this.f52230h.f50302b.startAnimation(translateAnimation);
            AnimationSet animationSet = new AnimationSet(true);
            animationSet.addAnimation(alphaAnimation);
            animationSet.addAnimation(translateAnimation);
            animationSet.startNow();
        }
    }

    public boolean isPackUp() {
        bj.d dVar = this.f52230h;
        if (dVar != null && dVar.f50302b.getVisibility() == 8) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public void onClick(View view) {
        if (view.getId() == R$id.iv_play) {
            o();
        } else if (view.getId() == R$id.iv_next) {
            w();
        } else if (view.getId() == R$id.iv_history) {
            z();
        } else if (view.getId() == R$id.iv_remove) {
            x();
        } else if (view.getId() == R$id.clPackUp) {
            expandedAnimation();
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void onProgress(int i11) {
        bj.d dVar = this.f52230h;
        if (dVar != null) {
            dVar.f50310j.setProgress(i11);
            y(false);
        }
    }

    public void onSlideTheLeft() {
        packUpAnimation();
    }

    public void onStateChanged(int i11) {
        if (i11 == 3) {
            A();
        } else if (i11 == 4 || i11 == 5) {
            v();
        } else if (i11 == 6) {
            v();
            w();
        }
    }

    public void onViewClick() {
        AudioBean m11;
        Activity o11 = l.f1671a.o();
        if (o11 != null && !o11.getClass().getSimpleName().contains("PostDetailActivity") && (m11 = d.k().m()) != null) {
            if (TextUtils.isEmpty(m11.getPostId())) {
                uh.b.f35468a.e("This page is unavailable");
            } else {
                TheRouter.c("/post/detail").K(WebConstants.PAGE_FROM, "audio_list").K("id", m11.getPostId()).K("media_type", MediaType.AUDIO.getValue()).z("from_comment", false).r(getContext());
            }
        }
    }

    public void packUp() {
        bj.d dVar = this.f52230h;
        if (dVar != null) {
            dVar.f50303c.setVisibility(0);
            this.f52230h.f50302b.setVisibility(8);
            setLayoutParams(q(false));
        }
    }

    public void packUpAnimation() {
        bj.d dVar = this.f52230h;
        if (dVar != null && dVar.f50302b.getVisibility() != 8 && !this.f52235m.booleanValue() && !d.k().o().booleanValue()) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300);
            alphaAnimation.setAnimationListener(new d());
            this.f52230h.f50303c.setAnimation(alphaAnimation);
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, (float) (-h.f34729a.e(getContext())), 0.0f, 0.0f);
            translateAnimation.setAnimationListener(new e());
            translateAnimation.setDuration(300);
            this.f52230h.f50302b.startAnimation(translateAnimation);
            AnimationSet animationSet = new AnimationSet(true);
            animationSet.addAnimation(alphaAnimation);
            animationSet.addAnimation(translateAnimation);
            animationSet.startNow();
        }
    }

    public void prepare() {
        int i11;
        AudioBean m11 = d.k().m();
        if (m11 != null && this.f52230h != null) {
            this.f52234l = m11.getCover();
            Long readProcess = m11.getReadProcess();
            Long duration = m11.getDuration();
            if (readProcess != null && duration != null) {
                if (duration.longValue() <= 0) {
                    duration = 1L;
                }
                this.f52230h.f50310j.setProgress(com.cloud.hisavana.sdk.common.util.l.a((readProcess.longValue() / duration.longValue()) * 100));
                AppCompatImageView appCompatImageView = this.f52230h.f50306f;
                if (this.f52231i.size() - 1 > this.f52232j) {
                    i11 = R$mipmap.ic_audio_next_enable;
                } else {
                    i11 = R$mipmap.ic_audio_next_disable;
                }
                appCompatImageView.setImageResource(i11);
                y(true);
            }
        }
    }

    public void setOnOptionListener(f fVar) {
        this.f52233k = fVar;
    }

    public EnFloatingView(@NonNull Context context, int i11) {
        super(context, (AttributeSet) null);
        this.f52231i = new ArrayList();
        this.f52232j = 0;
        this.f52235m = Boolean.FALSE;
        this.f52236n = null;
        this.f52237o = new a();
        View.inflate(context, i11, this);
        this.f52230h = bj.d.a((ConstraintLayout) findViewById(R$id.clRoot));
        r();
        s();
        setLayoutParams(q(true));
    }

    /* compiled from: source */
    class b implements Animation.AnimationListener {
        b() {
        }

        public void onAnimationEnd(Animation animation) {
            EnFloatingView.this.f52230h.f50303c.setVisibility(8);
            EnFloatingView.this.f52235m = Boolean.FALSE;
        }

        public void onAnimationStart(Animation animation) {
            EnFloatingView.this.f52235m = Boolean.TRUE;
        }

        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: source */
    class c implements Animation.AnimationListener {
        c() {
        }

        public void onAnimationStart(Animation animation) {
            EnFloatingView.this.f52230h.f50302b.setVisibility(0);
            EnFloatingView enFloatingView = EnFloatingView.this;
            enFloatingView.setLayoutParams(enFloatingView.q(true));
        }

        public void onAnimationEnd(Animation animation) {
        }

        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: source */
    class d implements Animation.AnimationListener {
        d() {
        }

        public void onAnimationStart(Animation animation) {
            EnFloatingView.this.f52230h.f50303c.setVisibility(0);
        }

        public void onAnimationEnd(Animation animation) {
        }

        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: source */
    class e implements Animation.AnimationListener {
        e() {
        }

        public void onAnimationEnd(Animation animation) {
            EnFloatingView.this.f52230h.f50302b.setVisibility(8);
            EnFloatingView enFloatingView = EnFloatingView.this;
            enFloatingView.setLayoutParams(enFloatingView.q(false));
            EnFloatingView.this.f52235m = Boolean.FALSE;
        }

        public void onAnimationStart(Animation animation) {
            EnFloatingView.this.f52235m = Boolean.TRUE;
        }

        public void onAnimationRepeat(Animation animation) {
        }
    }
}
