package com.transsion.postdetail.shorttv.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.b;
import com.blankj.utilcode.util.i;
import com.bumptech.glide.Glide;
import com.transsion.postdetail.R$color;
import com.transsion.postdetail.R$drawable;
import com.transsion.postdetail.R$mipmap;
import com.transsion.postdetail.R$string;
import jg.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bB+\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0015R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010\u001e¨\u0006\""}, d2 = {"Lcom/transsion/postdetail/shorttv/widget/ShortTvEpisodeItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "ep", "", "showIndex", "(I)V", "", "show", "showPlayingImg", "(Z)V", "showLockImg", "showDownloadStatus", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "textView", "Landroid/widget/ImageView;", "b", "Landroid/widget/ImageView;", "lockImg", "c", "playingImg", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ShortTvEpisodeItemView extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private final TextView f58171a;

    /* renamed from: b  reason: collision with root package name */
    private final ImageView f58172b;

    /* renamed from: c  reason: collision with root package name */
    private final ImageView f58173c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTvEpisodeItemView(Context context) {
        super(context);
        Intrinsics.h(context, "context");
        TextView textView = new TextView(getContext());
        this.f58171a = textView;
        ImageView imageView = new ImageView(getContext());
        this.f58172b = imageView;
        ImageView imageView2 = new ImageView(getContext());
        this.f58173c = imageView2;
        textView.setBackgroundResource(R$drawable.post_detail_short_tv_episode_bg);
        ConstraintLayout.b bVar = new ConstraintLayout.b(-1, 0);
        bVar.I = "h,1:1";
        bVar.f9206i = 0;
        addView(textView, bVar);
        textView.setTextSize(16.0f);
        textView.setTextColor(b.getColorStateList(getContext(), R$color.post_detail_short_tv_episode_tv_color));
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setGravity(17);
        imageView.setImageResource(R$drawable.post_detail_short_tv_lock);
        ConstraintLayout.b bVar2 = new ConstraintLayout.b(-2, -2);
        bVar2.f9206i = 0;
        bVar2.f9232v = 0;
        addView(imageView, bVar2);
        int e11 = i.e(16.0f);
        int e12 = i.e(4.0f);
        ConstraintLayout.b bVar3 = new ConstraintLayout.b(e11, e11);
        bVar3.f9212l = 0;
        bVar3.f9228t = 0;
        bVar3.setMargins(e12, e12, e12, e12);
        imageView2.setColorFilter(b.getColor(getContext(), com.tn.lib.widget.R$color.color_07B84E));
        addView(imageView2, bVar3);
        setPadding(e12, 0, e12, e12 * 2);
    }

    public final void showDownloadStatus(boolean z10) {
        int i11;
        this.f58172b.setImageResource(R$mipmap.post_detail_short_tv_downloaded);
        ImageView imageView = this.f58172b;
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        imageView.setVisibility(i11);
    }

    public final void showIndex(int i11) {
        if (i11 == 0) {
            this.f58171a.setText(getContext().getString(R$string.short_tv_trailer));
        } else {
            this.f58171a.setText(String.valueOf(i11));
        }
    }

    public final void showLockImg(boolean z10) {
        int i11;
        this.f58172b.setImageResource(R$drawable.post_detail_short_tv_lock);
        ImageView imageView = this.f58172b;
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        imageView.setVisibility(i11);
    }

    public final void showPlayingImg(boolean z10) {
        if (z10) {
            if (this.f58173c.getTag() == null) {
                this.f58173c.setTag("playing");
                Glide.with((View) this.f58173c).load(Integer.valueOf(R$drawable.post_detail_short_tv_playing)).into(this.f58173c);
            }
            c.k(this.f58173c);
        } else {
            c.g(this.f58173c);
        }
        this.f58171a.setSelected(z10);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTvEpisodeItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        TextView textView = new TextView(getContext());
        this.f58171a = textView;
        ImageView imageView = new ImageView(getContext());
        this.f58172b = imageView;
        ImageView imageView2 = new ImageView(getContext());
        this.f58173c = imageView2;
        textView.setBackgroundResource(R$drawable.post_detail_short_tv_episode_bg);
        ConstraintLayout.b bVar = new ConstraintLayout.b(-1, 0);
        bVar.I = "h,1:1";
        bVar.f9206i = 0;
        addView(textView, bVar);
        textView.setTextSize(16.0f);
        textView.setTextColor(b.getColorStateList(getContext(), R$color.post_detail_short_tv_episode_tv_color));
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setGravity(17);
        imageView.setImageResource(R$drawable.post_detail_short_tv_lock);
        ConstraintLayout.b bVar2 = new ConstraintLayout.b(-2, -2);
        bVar2.f9206i = 0;
        bVar2.f9232v = 0;
        addView(imageView, bVar2);
        int e11 = i.e(16.0f);
        int e12 = i.e(4.0f);
        ConstraintLayout.b bVar3 = new ConstraintLayout.b(e11, e11);
        bVar3.f9212l = 0;
        bVar3.f9228t = 0;
        bVar3.setMargins(e12, e12, e12, e12);
        imageView2.setColorFilter(b.getColor(getContext(), com.tn.lib.widget.R$color.color_07B84E));
        addView(imageView2, bVar3);
        setPadding(e12, 0, e12, e12 * 2);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTvEpisodeItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        TextView textView = new TextView(getContext());
        this.f58171a = textView;
        ImageView imageView = new ImageView(getContext());
        this.f58172b = imageView;
        ImageView imageView2 = new ImageView(getContext());
        this.f58173c = imageView2;
        textView.setBackgroundResource(R$drawable.post_detail_short_tv_episode_bg);
        ConstraintLayout.b bVar = new ConstraintLayout.b(-1, 0);
        bVar.I = "h,1:1";
        bVar.f9206i = 0;
        addView(textView, bVar);
        textView.setTextSize(16.0f);
        textView.setTextColor(b.getColorStateList(getContext(), R$color.post_detail_short_tv_episode_tv_color));
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setGravity(17);
        imageView.setImageResource(R$drawable.post_detail_short_tv_lock);
        ConstraintLayout.b bVar2 = new ConstraintLayout.b(-2, -2);
        bVar2.f9206i = 0;
        bVar2.f9232v = 0;
        addView(imageView, bVar2);
        int e11 = i.e(16.0f);
        int e12 = i.e(4.0f);
        ConstraintLayout.b bVar3 = new ConstraintLayout.b(e11, e11);
        bVar3.f9212l = 0;
        bVar3.f9228t = 0;
        bVar3.setMargins(e12, e12, e12, e12);
        imageView2.setColorFilter(b.getColor(getContext(), com.tn.lib.widget.R$color.color_07B84E));
        addView(imageView2, bVar3);
        setPadding(e12, 0, e12, e12 * 2);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTvEpisodeItemView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Intrinsics.h(context, "context");
        TextView textView = new TextView(getContext());
        this.f58171a = textView;
        ImageView imageView = new ImageView(getContext());
        this.f58172b = imageView;
        ImageView imageView2 = new ImageView(getContext());
        this.f58173c = imageView2;
        textView.setBackgroundResource(R$drawable.post_detail_short_tv_episode_bg);
        ConstraintLayout.b bVar = new ConstraintLayout.b(-1, 0);
        bVar.I = "h,1:1";
        bVar.f9206i = 0;
        addView(textView, bVar);
        textView.setTextSize(16.0f);
        textView.setTextColor(b.getColorStateList(getContext(), R$color.post_detail_short_tv_episode_tv_color));
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setGravity(17);
        imageView.setImageResource(R$drawable.post_detail_short_tv_lock);
        ConstraintLayout.b bVar2 = new ConstraintLayout.b(-2, -2);
        bVar2.f9206i = 0;
        bVar2.f9232v = 0;
        addView(imageView, bVar2);
        int e11 = i.e(16.0f);
        int e12 = i.e(4.0f);
        ConstraintLayout.b bVar3 = new ConstraintLayout.b(e11, e11);
        bVar3.f9212l = 0;
        bVar3.f9228t = 0;
        bVar3.setMargins(e12, e12, e12, e12);
        imageView2.setColorFilter(b.getColor(getContext(), com.tn.lib.widget.R$color.color_07B84E));
        addView(imageView2, bVar3);
        setPadding(e12, 0, e12, e12 * 2);
    }
}
