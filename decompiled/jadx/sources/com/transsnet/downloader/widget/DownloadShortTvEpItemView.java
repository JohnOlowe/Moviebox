package com.transsnet.downloader.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.noober.background.drawable.DrawableCreator;
import com.noober.background.view.BLTextView;
import com.tn.lib.widget.R$color;
import com.transsnet.downloader.R$drawable;
import com.transsnet.downloader.R$mipmap;
import jg.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bB+\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0015R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001f¨\u0006#"}, d2 = {"Lcom/transsnet/downloader/widget/DownloadShortTvEpItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "ep", "", "showIndex", "(I)V", "", "select", "setSelect", "(Z)V", "show", "showLockImg", "showDownloadImg", "Lcom/noober/background/view/BLTextView;", "a", "Lcom/noober/background/view/BLTextView;", "textView", "Landroid/widget/ImageView;", "b", "Landroid/widget/ImageView;", "lockImg", "c", "selectImg", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class DownloadShortTvEpItemView extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private final BLTextView f72105a;

    /* renamed from: b  reason: collision with root package name */
    private final ImageView f72106b;

    /* renamed from: c  reason: collision with root package name */
    private final ImageView f72107c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DownloadShortTvEpItemView(Context context) {
        super(context);
        Intrinsics.h(context, "context");
        BLTextView bLTextView = new BLTextView(getContext());
        this.f72105a = bLTextView;
        ImageView imageView = new ImageView(getContext());
        this.f72106b = imageView;
        ImageView imageView2 = new ImageView(getContext());
        this.f72107c = imageView2;
        int a11 = a0.a(4.0f);
        int a12 = a0.a(6.0f);
        bLTextView.setBackground(new DrawableCreator.Builder().setCornersRadius((float) a11).setSolidColor(getContext().getResources().getColor(R$color.white_10)).build());
        ConstraintLayout.b bVar = new ConstraintLayout.b(-1, 0);
        bVar.I = "h,1:1";
        bVar.f9206i = 0;
        addView(bLTextView, bVar);
        bLTextView.setTextSize(16.0f);
        bLTextView.setTextColor(b.getColorStateList(getContext(), com.transsnet.downloader.R$color.selector_download_short_tv_ep_text));
        bLTextView.setTypeface(Typeface.DEFAULT_BOLD);
        bLTextView.setGravity(17);
        imageView.setImageResource(R$mipmap.ic_short_tv_lock);
        ConstraintLayout.b bVar2 = new ConstraintLayout.b(-2, -2);
        bVar2.f9206i = 0;
        bVar2.f9232v = 0;
        addView(imageView, bVar2);
        imageView2.setImageDrawable(b.getDrawable(getContext(), R$drawable.selector_download_group_check));
        int i11 = a12 * 2;
        ConstraintLayout.b bVar3 = new ConstraintLayout.b(i11, i11);
        bVar3.f9232v = 0;
        bVar3.f9212l = 0;
        bVar3.setMarginEnd(a12);
        bVar3.bottomMargin = a12;
        addView(imageView2, bVar3);
        setPadding(a11, 0, a11, a11 * 2);
    }

    public final void setSelect(boolean z10) {
        this.f72107c.setSelected(z10);
    }

    public final void showDownloadImg(boolean z10) {
        int i11;
        if (z10) {
            c.g(this.f72107c);
            this.f72106b.setImageResource(R$mipmap.ic_short_tv_download_sub);
        }
        ImageView imageView = this.f72106b;
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        imageView.setVisibility(i11);
    }

    public final void showIndex(int i11) {
        this.f72105a.setText(String.valueOf(i11));
    }

    public final void showLockImg(boolean z10) {
        int i11;
        if (z10) {
            c.g(this.f72107c);
            this.f72106b.setImageResource(R$mipmap.ic_short_tv_lock);
        } else {
            c.k(this.f72107c);
        }
        ImageView imageView = this.f72106b;
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        imageView.setVisibility(i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DownloadShortTvEpItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        BLTextView bLTextView = new BLTextView(getContext());
        this.f72105a = bLTextView;
        ImageView imageView = new ImageView(getContext());
        this.f72106b = imageView;
        ImageView imageView2 = new ImageView(getContext());
        this.f72107c = imageView2;
        int a11 = a0.a(4.0f);
        int a12 = a0.a(6.0f);
        bLTextView.setBackground(new DrawableCreator.Builder().setCornersRadius((float) a11).setSolidColor(getContext().getResources().getColor(R$color.white_10)).build());
        ConstraintLayout.b bVar = new ConstraintLayout.b(-1, 0);
        bVar.I = "h,1:1";
        bVar.f9206i = 0;
        addView(bLTextView, bVar);
        bLTextView.setTextSize(16.0f);
        bLTextView.setTextColor(b.getColorStateList(getContext(), com.transsnet.downloader.R$color.selector_download_short_tv_ep_text));
        bLTextView.setTypeface(Typeface.DEFAULT_BOLD);
        bLTextView.setGravity(17);
        imageView.setImageResource(R$mipmap.ic_short_tv_lock);
        ConstraintLayout.b bVar2 = new ConstraintLayout.b(-2, -2);
        bVar2.f9206i = 0;
        bVar2.f9232v = 0;
        addView(imageView, bVar2);
        imageView2.setImageDrawable(b.getDrawable(getContext(), R$drawable.selector_download_group_check));
        int i11 = a12 * 2;
        ConstraintLayout.b bVar3 = new ConstraintLayout.b(i11, i11);
        bVar3.f9232v = 0;
        bVar3.f9212l = 0;
        bVar3.setMarginEnd(a12);
        bVar3.bottomMargin = a12;
        addView(imageView2, bVar3);
        setPadding(a11, 0, a11, a11 * 2);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DownloadShortTvEpItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        BLTextView bLTextView = new BLTextView(getContext());
        this.f72105a = bLTextView;
        ImageView imageView = new ImageView(getContext());
        this.f72106b = imageView;
        ImageView imageView2 = new ImageView(getContext());
        this.f72107c = imageView2;
        int a11 = a0.a(4.0f);
        int a12 = a0.a(6.0f);
        bLTextView.setBackground(new DrawableCreator.Builder().setCornersRadius((float) a11).setSolidColor(getContext().getResources().getColor(R$color.white_10)).build());
        ConstraintLayout.b bVar = new ConstraintLayout.b(-1, 0);
        bVar.I = "h,1:1";
        bVar.f9206i = 0;
        addView(bLTextView, bVar);
        bLTextView.setTextSize(16.0f);
        bLTextView.setTextColor(b.getColorStateList(getContext(), com.transsnet.downloader.R$color.selector_download_short_tv_ep_text));
        bLTextView.setTypeface(Typeface.DEFAULT_BOLD);
        bLTextView.setGravity(17);
        imageView.setImageResource(R$mipmap.ic_short_tv_lock);
        ConstraintLayout.b bVar2 = new ConstraintLayout.b(-2, -2);
        bVar2.f9206i = 0;
        bVar2.f9232v = 0;
        addView(imageView, bVar2);
        imageView2.setImageDrawable(b.getDrawable(getContext(), R$drawable.selector_download_group_check));
        int i12 = a12 * 2;
        ConstraintLayout.b bVar3 = new ConstraintLayout.b(i12, i12);
        bVar3.f9232v = 0;
        bVar3.f9212l = 0;
        bVar3.setMarginEnd(a12);
        bVar3.bottomMargin = a12;
        addView(imageView2, bVar3);
        setPadding(a11, 0, a11, a11 * 2);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DownloadShortTvEpItemView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Intrinsics.h(context, "context");
        BLTextView bLTextView = new BLTextView(getContext());
        this.f72105a = bLTextView;
        ImageView imageView = new ImageView(getContext());
        this.f72106b = imageView;
        ImageView imageView2 = new ImageView(getContext());
        this.f72107c = imageView2;
        int a11 = a0.a(4.0f);
        int a12 = a0.a(6.0f);
        bLTextView.setBackground(new DrawableCreator.Builder().setCornersRadius((float) a11).setSolidColor(getContext().getResources().getColor(R$color.white_10)).build());
        ConstraintLayout.b bVar = new ConstraintLayout.b(-1, 0);
        bVar.I = "h,1:1";
        bVar.f9206i = 0;
        addView(bLTextView, bVar);
        bLTextView.setTextSize(16.0f);
        bLTextView.setTextColor(b.getColorStateList(getContext(), com.transsnet.downloader.R$color.selector_download_short_tv_ep_text));
        bLTextView.setTypeface(Typeface.DEFAULT_BOLD);
        bLTextView.setGravity(17);
        imageView.setImageResource(R$mipmap.ic_short_tv_lock);
        ConstraintLayout.b bVar2 = new ConstraintLayout.b(-2, -2);
        bVar2.f9206i = 0;
        bVar2.f9232v = 0;
        addView(imageView, bVar2);
        imageView2.setImageDrawable(b.getDrawable(getContext(), R$drawable.selector_download_group_check));
        int i13 = a12 * 2;
        ConstraintLayout.b bVar3 = new ConstraintLayout.b(i13, i13);
        bVar3.f9232v = 0;
        bVar3.f9212l = 0;
        bVar3.setMarginEnd(a12);
        bVar3.bottomMargin = a12;
        addView(imageView2, bVar3);
        setPadding(a11, 0, a11, a11 * 2);
    }
}
