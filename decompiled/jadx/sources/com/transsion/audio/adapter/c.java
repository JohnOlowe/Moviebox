package com.transsion.audio.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.audio.R$drawable;
import com.transsion.audio.R$id;
import com.transsion.audio.R$layout;
import com.transsion.audio.R$string;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.web.api.WebConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import oh.b;
import r6.f;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\u001fB\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\rJ-\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0014\u0010\rJ\u0015\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u001e\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u0018¨\u0006 "}, d2 = {"Lcom/transsion/audio/adapter/c;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/baselib/db/audio/AudioBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "", "dataList", "<init>", "(Ljava/util/List;)V", "holder", "item", "", "K1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/baselib/db/audio/AudioBean;)V", "G1", "", "", "payloads", "E1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/baselib/db/audio/AudioBean;Ljava/util/List;)V", "D1", "Lcom/transsion/audio/adapter/c$a;", "listener", "I1", "(Lcom/transsion/audio/adapter/c$a;)V", "F", "Lcom/transsion/audio/adapter/c$a;", "F1", "()Lcom/transsion/audio/adapter/c$a;", "J1", "optionClickListener", "a", "Audio_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class c extends BaseQuickAdapter implements i {
    private a F;

    /* compiled from: source */
    public interface a {
        void a(AudioBean audioBean);

        void b(AudioBean audioBean);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(List<AudioBean> list) {
        super(R$layout.adapter_item_bottom_dialog, list);
        Intrinsics.h(list, "dataList");
    }

    private final void G1(BaseViewHolder baseViewHolder, AudioBean audioBean) {
        long j11;
        long j12;
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_process);
        Long readProcess = audioBean.getReadProcess();
        if (readProcess != null) {
            j11 = readProcess.longValue();
        } else {
            j11 = 0;
        }
        Long duration = audioBean.getDuration();
        long j13 = 1;
        if (duration != null) {
            j12 = duration.longValue();
        } else {
            j12 = 1;
        }
        if (j12 > 0) {
            j13 = j12;
        }
        int i11 = (int) (((((float) j11) * 1.0f) / ((float) j13)) * ((float) 100));
        if (i11 >= 0 && i11 < 101) {
            textView.setText(i11 + getContext().getString(R$string.listened));
        }
        ProgressBar progressBar = (ProgressBar) baseViewHolder.getView(R$id.pb_subject);
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_subject);
        imageView.setVisibility(0);
        progressBar.setVisibility(8);
        imageView.setImageResource(R$drawable.play_progress_bg);
        int status = audioBean.getStatus();
        if (status == 1) {
            String string = getContext().getString(R$string.not_open);
            Intrinsics.g(string, "getString(...)");
            textView.setText(string);
            progressBar.setVisibility(8);
            imageView.setVisibility(0);
        } else if (status == 6) {
            String string2 = getContext().getString(R$string.finished);
            Intrinsics.g(string2, "getString(...)");
            textView.setText(string2);
            progressBar.setVisibility(8);
            imageView.setVisibility(0);
        } else if (status != 7) {
            progressBar.setVisibility(0);
            if (audioBean.getStatus() == 3) {
                imageView.setImageResource(R$drawable.playing_progress_bg);
            } else {
                imageView.setImageResource(R$drawable.play_progress_bg);
            }
            progressBar.setProgress(i11);
        } else {
            String string3 = getContext().getString(R$string.error);
            Intrinsics.g(string3, "getString(...)");
            textView.setText(string3);
            progressBar.setVisibility(8);
            imageView.setVisibility(0);
        }
        imageView.setOnClickListener(new b(audioBean, imageView, this));
    }

    /* access modifiers changed from: private */
    public static final void H1(AudioBean audioBean, ImageView imageView, c cVar, View view) {
        if (audioBean.getStatus() == 3) {
            imageView.setImageResource(R$drawable.play_progress_bg);
        } else {
            imageView.setImageResource(R$drawable.playing_progress_bg);
        }
        a aVar = cVar.F;
        if (aVar != null) {
            aVar.b(audioBean);
        }
    }

    private final void K1(BaseViewHolder baseViewHolder, AudioBean audioBean) {
        String str;
        String title = audioBean.getTitle();
        if (TextUtils.isEmpty(title)) {
            title = audioBean.getDesc();
        }
        baseViewHolder.setText(R$id.tv_name, (CharSequence) title);
        int i11 = R$id.tv_size;
        Long size = audioBean.getSize();
        if (size != null) {
            str = b.a(size.longValue(), 1);
        } else {
            str = null;
        }
        baseViewHolder.setText(i11, (CharSequence) str);
        baseViewHolder.getView(R$id.iv_del).setOnClickListener(new a(this, audioBean));
    }

    /* access modifiers changed from: private */
    public static final void L1(c cVar, AudioBean audioBean, View view) {
        a aVar = cVar.F;
        if (aVar != null) {
            aVar.a(audioBean);
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: D1 */
    public void F(BaseViewHolder baseViewHolder, AudioBean audioBean) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(audioBean, WebConstants.FIELD_ITEM);
        K1(baseViewHolder, audioBean);
        G1(baseViewHolder, audioBean);
    }

    /* access modifiers changed from: protected */
    /* renamed from: E1 */
    public void G(BaseViewHolder baseViewHolder, AudioBean audioBean, List<? extends Object> list) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(audioBean, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        super.G(baseViewHolder, audioBean, list);
        G1(baseViewHolder, audioBean);
    }

    public final a F1() {
        return this.F;
    }

    public final void I1(a aVar) {
        Intrinsics.h(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.F = aVar;
    }

    public final void J1(a aVar) {
        this.F = aVar;
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }
}
