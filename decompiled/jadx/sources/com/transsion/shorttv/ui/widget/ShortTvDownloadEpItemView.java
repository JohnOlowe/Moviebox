package com.transsion.shorttv.ui.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.bumptech.glide.Glide;
import com.noober.background.drawable.DrawableCreator;
import com.noober.background.view.BLTextView;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$drawable;
import com.transsion.shorttv.R$mipmap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bB+\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0015¢\u0006\u0004\b\u001b\u0010\u0018J\u0015\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0015¢\u0006\u0004\b\u001c\u0010\u0018R\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020!8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010#R\u0014\u0010(\u001a\u00020!8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010#R\u0014\u0010*\u001a\u00020!8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010#¨\u0006+"}, d2 = {"Lcom/transsion/shorttv/ui/widget/ShortTvDownloadEpItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "useForEpList", "()V", "useForDownloadList", "ep", "showIndex", "(I)V", "", "select", "setSelect", "(Z)V", "show", "showPlayingImg", "showLockedImg", "showDownloadedImg", "Lcom/noober/background/view/BLTextView;", "a", "Lcom/noober/background/view/BLTextView;", "textView", "Landroid/widget/ImageView;", "b", "Landroid/widget/ImageView;", "lockImg", "c", "downloadedImg", "d", "playingImg", "e", "selectImg", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ShortTvDownloadEpItemView extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private final BLTextView f65673a;

    /* renamed from: b  reason: collision with root package name */
    private final ImageView f65674b;

    /* renamed from: c  reason: collision with root package name */
    private final ImageView f65675c;

    /* renamed from: d  reason: collision with root package name */
    private final ImageView f65676d;

    /* renamed from: e  reason: collision with root package name */
    private final ImageView f65677e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTvDownloadEpItemView(Context context) {
        super(context);
        Intrinsics.h(context, "context");
        BLTextView bLTextView = new BLTextView(getContext());
        this.f65673a = bLTextView;
        ImageView imageView = new ImageView(getContext());
        this.f65674b = imageView;
        ImageView imageView2 = new ImageView(getContext());
        this.f65675c = imageView2;
        ImageView imageView3 = new ImageView(getContext());
        this.f65676d = imageView3;
        ImageView imageView4 = new ImageView(getContext());
        this.f65677e = imageView4;
        int a11 = a0.a(4.0f);
        int a12 = a0.a(6.0f);
        bLTextView.setBackground(new DrawableCreator.Builder().setCornersRadius((float) a11).setSolidColor(getContext().getResources().getColor(R$color.short_tv_white_10)).build());
        ConstraintLayout.b bVar = new ConstraintLayout.b(-1, 0);
        bVar.I = "h,1:1";
        bVar.f9206i = 0;
        addView(bLTextView, bVar);
        bLTextView.setTextSize(16.0f);
        bLTextView.setTextColor(b.getColorStateList(getContext(), R$color.short_tv_selector_download_ep_text));
        bLTextView.setTypeface(Typeface.DEFAULT_BOLD);
        bLTextView.setGravity(17);
        imageView.setImageResource(R$mipmap.short_tv_ic_lock_new);
        ConstraintLayout.b bVar2 = new ConstraintLayout.b(-2, -2);
        bVar2.f9206i = 0;
        bVar2.f9232v = 0;
        addView(imageView, bVar2);
        imageView2.setImageResource(R$mipmap.short_tv_ic_download_sub);
        ConstraintLayout.b bVar3 = new ConstraintLayout.b(-2, -2);
        bVar3.f9206i = 0;
        bVar3.f9232v = 0;
        addView(imageView2, bVar3);
        imageView4.setImageDrawable(b.getDrawable(getContext(), R$drawable.short_tv_selector_download_group_check));
        int i11 = a12 * 2;
        ConstraintLayout.b bVar4 = new ConstraintLayout.b(i11, i11);
        bVar4.f9232v = 0;
        bVar4.f9212l = 0;
        bVar4.setMarginEnd(a12);
        bVar4.bottomMargin = a12;
        addView(imageView4, bVar4);
        int i12 = a11 * 4;
        ConstraintLayout.b bVar5 = new ConstraintLayout.b(i12, i12);
        bVar5.f9212l = 0;
        bVar5.f9228t = 0;
        bVar5.setMargins(a11, a11, a11, a11);
        imageView3.setColorFilter(b.getColor(getContext(), R$color.short_tv_main));
        addView(imageView3, bVar5);
        setPadding(a11, 0, a11, a11 * 2);
    }

    public final void setSelect(boolean z10) {
        this.f65677e.setSelected(z10);
        this.f65677e.setVisibility(0);
    }

    public final void showDownloadedImg(boolean z10) {
        int i11;
        ImageView imageView = this.f65675c;
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        imageView.setVisibility(i11);
        if (z10) {
            this.f65677e.setVisibility(8);
        }
    }

    public final void showIndex(int i11) {
        this.f65673a.setText(String.valueOf(i11));
    }

    public final void showLockedImg(boolean z10) {
        int i11;
        ImageView imageView = this.f65674b;
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        imageView.setVisibility(i11);
    }

    public final void showPlayingImg(boolean z10) {
        int i11;
        if (z10 && this.f65676d.getTag() == null) {
            this.f65676d.setTag("playing");
            Glide.with((View) this.f65676d).load(Integer.valueOf(R$mipmap.short_tv_ic_playing)).into(this.f65676d);
        }
        ImageView imageView = this.f65676d;
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        imageView.setVisibility(i11);
        this.f65673a.setSelected(z10);
    }

    public final void useForDownloadList() {
        yr.b.b(this.f65676d);
    }

    public final void useForEpList() {
        yr.b.b(this.f65677e);
        yr.b.b(this.f65675c);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTvDownloadEpItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        BLTextView bLTextView = new BLTextView(getContext());
        this.f65673a = bLTextView;
        ImageView imageView = new ImageView(getContext());
        this.f65674b = imageView;
        ImageView imageView2 = new ImageView(getContext());
        this.f65675c = imageView2;
        ImageView imageView3 = new ImageView(getContext());
        this.f65676d = imageView3;
        ImageView imageView4 = new ImageView(getContext());
        this.f65677e = imageView4;
        int a11 = a0.a(4.0f);
        int a12 = a0.a(6.0f);
        bLTextView.setBackground(new DrawableCreator.Builder().setCornersRadius((float) a11).setSolidColor(getContext().getResources().getColor(R$color.short_tv_white_10)).build());
        ConstraintLayout.b bVar = new ConstraintLayout.b(-1, 0);
        bVar.I = "h,1:1";
        bVar.f9206i = 0;
        addView(bLTextView, bVar);
        bLTextView.setTextSize(16.0f);
        bLTextView.setTextColor(b.getColorStateList(getContext(), R$color.short_tv_selector_download_ep_text));
        bLTextView.setTypeface(Typeface.DEFAULT_BOLD);
        bLTextView.setGravity(17);
        imageView.setImageResource(R$mipmap.short_tv_ic_lock_new);
        ConstraintLayout.b bVar2 = new ConstraintLayout.b(-2, -2);
        bVar2.f9206i = 0;
        bVar2.f9232v = 0;
        addView(imageView, bVar2);
        imageView2.setImageResource(R$mipmap.short_tv_ic_download_sub);
        ConstraintLayout.b bVar3 = new ConstraintLayout.b(-2, -2);
        bVar3.f9206i = 0;
        bVar3.f9232v = 0;
        addView(imageView2, bVar3);
        imageView4.setImageDrawable(b.getDrawable(getContext(), R$drawable.short_tv_selector_download_group_check));
        int i11 = a12 * 2;
        ConstraintLayout.b bVar4 = new ConstraintLayout.b(i11, i11);
        bVar4.f9232v = 0;
        bVar4.f9212l = 0;
        bVar4.setMarginEnd(a12);
        bVar4.bottomMargin = a12;
        addView(imageView4, bVar4);
        int i12 = a11 * 4;
        ConstraintLayout.b bVar5 = new ConstraintLayout.b(i12, i12);
        bVar5.f9212l = 0;
        bVar5.f9228t = 0;
        bVar5.setMargins(a11, a11, a11, a11);
        imageView3.setColorFilter(b.getColor(getContext(), R$color.short_tv_main));
        addView(imageView3, bVar5);
        setPadding(a11, 0, a11, a11 * 2);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTvDownloadEpItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        BLTextView bLTextView = new BLTextView(getContext());
        this.f65673a = bLTextView;
        ImageView imageView = new ImageView(getContext());
        this.f65674b = imageView;
        ImageView imageView2 = new ImageView(getContext());
        this.f65675c = imageView2;
        ImageView imageView3 = new ImageView(getContext());
        this.f65676d = imageView3;
        ImageView imageView4 = new ImageView(getContext());
        this.f65677e = imageView4;
        int a11 = a0.a(4.0f);
        int a12 = a0.a(6.0f);
        bLTextView.setBackground(new DrawableCreator.Builder().setCornersRadius((float) a11).setSolidColor(getContext().getResources().getColor(R$color.short_tv_white_10)).build());
        ConstraintLayout.b bVar = new ConstraintLayout.b(-1, 0);
        bVar.I = "h,1:1";
        bVar.f9206i = 0;
        addView(bLTextView, bVar);
        bLTextView.setTextSize(16.0f);
        bLTextView.setTextColor(b.getColorStateList(getContext(), R$color.short_tv_selector_download_ep_text));
        bLTextView.setTypeface(Typeface.DEFAULT_BOLD);
        bLTextView.setGravity(17);
        imageView.setImageResource(R$mipmap.short_tv_ic_lock_new);
        ConstraintLayout.b bVar2 = new ConstraintLayout.b(-2, -2);
        bVar2.f9206i = 0;
        bVar2.f9232v = 0;
        addView(imageView, bVar2);
        imageView2.setImageResource(R$mipmap.short_tv_ic_download_sub);
        ConstraintLayout.b bVar3 = new ConstraintLayout.b(-2, -2);
        bVar3.f9206i = 0;
        bVar3.f9232v = 0;
        addView(imageView2, bVar3);
        imageView4.setImageDrawable(b.getDrawable(getContext(), R$drawable.short_tv_selector_download_group_check));
        int i12 = a12 * 2;
        ConstraintLayout.b bVar4 = new ConstraintLayout.b(i12, i12);
        bVar4.f9232v = 0;
        bVar4.f9212l = 0;
        bVar4.setMarginEnd(a12);
        bVar4.bottomMargin = a12;
        addView(imageView4, bVar4);
        int i13 = a11 * 4;
        ConstraintLayout.b bVar5 = new ConstraintLayout.b(i13, i13);
        bVar5.f9212l = 0;
        bVar5.f9228t = 0;
        bVar5.setMargins(a11, a11, a11, a11);
        imageView3.setColorFilter(b.getColor(getContext(), R$color.short_tv_main));
        addView(imageView3, bVar5);
        setPadding(a11, 0, a11, a11 * 2);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTvDownloadEpItemView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Intrinsics.h(context, "context");
        BLTextView bLTextView = new BLTextView(getContext());
        this.f65673a = bLTextView;
        ImageView imageView = new ImageView(getContext());
        this.f65674b = imageView;
        ImageView imageView2 = new ImageView(getContext());
        this.f65675c = imageView2;
        ImageView imageView3 = new ImageView(getContext());
        this.f65676d = imageView3;
        ImageView imageView4 = new ImageView(getContext());
        this.f65677e = imageView4;
        int a11 = a0.a(4.0f);
        int a12 = a0.a(6.0f);
        bLTextView.setBackground(new DrawableCreator.Builder().setCornersRadius((float) a11).setSolidColor(getContext().getResources().getColor(R$color.short_tv_white_10)).build());
        ConstraintLayout.b bVar = new ConstraintLayout.b(-1, 0);
        bVar.I = "h,1:1";
        bVar.f9206i = 0;
        addView(bLTextView, bVar);
        bLTextView.setTextSize(16.0f);
        bLTextView.setTextColor(b.getColorStateList(getContext(), R$color.short_tv_selector_download_ep_text));
        bLTextView.setTypeface(Typeface.DEFAULT_BOLD);
        bLTextView.setGravity(17);
        imageView.setImageResource(R$mipmap.short_tv_ic_lock_new);
        ConstraintLayout.b bVar2 = new ConstraintLayout.b(-2, -2);
        bVar2.f9206i = 0;
        bVar2.f9232v = 0;
        addView(imageView, bVar2);
        imageView2.setImageResource(R$mipmap.short_tv_ic_download_sub);
        ConstraintLayout.b bVar3 = new ConstraintLayout.b(-2, -2);
        bVar3.f9206i = 0;
        bVar3.f9232v = 0;
        addView(imageView2, bVar3);
        imageView4.setImageDrawable(b.getDrawable(getContext(), R$drawable.short_tv_selector_download_group_check));
        int i13 = a12 * 2;
        ConstraintLayout.b bVar4 = new ConstraintLayout.b(i13, i13);
        bVar4.f9232v = 0;
        bVar4.f9212l = 0;
        bVar4.setMarginEnd(a12);
        bVar4.bottomMargin = a12;
        addView(imageView4, bVar4);
        int i14 = a11 * 4;
        ConstraintLayout.b bVar5 = new ConstraintLayout.b(i14, i14);
        bVar5.f9212l = 0;
        bVar5.f9228t = 0;
        bVar5.setMargins(a11, a11, a11, a11);
        imageView3.setColorFilter(b.getColor(getContext(), R$color.short_tv_main));
        addView(imageView3, bVar5);
        setPadding(a11, 0, a11, a11 * 2);
    }
}
