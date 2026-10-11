package com.transsion.player.longvideo.member;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.blankj.utilcode.util.Utils;
import com.cloud.config.utils.XLogUtil;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.player.longvideo.R$id;
import com.transsion.player.longvideo.R$layout;
import com.transsion.player.longvideo.intercept.h0;
import go.a;
import go.b;
import jg.c;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\u000eR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/transsion/player/longvideo/member/LongVodResolutionMemberView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lgo/b;", "config", "Lgo/a;", "longVdPlayerBean", "", "setConfig", "(Lgo/b;Lgo/a;)V", "", "color", "setTextColor", "(I)V", "setGradientColorsV2", "Lcom/transsion/baseui/widget/GradientTextView;", "a", "Lcom/transsion/baseui/widget/GradientTextView;", "gradientTextView", "Landroid/widget/ImageView;", "b", "Landroid/widget/ImageView;", "ivMember", "LongVideo_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class LongVodResolutionMemberView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private GradientTextView f57080a;

    /* renamed from: b  reason: collision with root package name */
    private ImageView f57081b;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LongVodResolutionMemberView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    public final void setConfig(b bVar, a aVar) {
        Subject subject;
        Intrinsics.h(bVar, XLogUtil.TAG);
        GradientTextView gradientTextView = this.f57080a;
        if (gradientTextView != null) {
            gradientTextView.setGravity(17);
            ImageView imageView = this.f57081b;
            if (imageView != null) {
                h0 h0Var = h0.f57028a;
                if (aVar != null) {
                    subject = aVar.m();
                } else {
                    subject = null;
                }
                c.j(imageView, h0Var.e(subject, bVar.d()));
            }
            if (bVar.e()) {
                setGradientColorsV2(bVar, aVar);
            } else {
                gradientTextView.setGradientColors(androidx.core.content.b.getColor(Utils.a(), R$color.white), androidx.core.content.b.getColor(Utils.a(), R$color.white), androidx.core.content.b.getColor(Utils.a(), R$color.white));
            }
            gradientTextView.setTextSize(16.0f);
            Context context = gradientTextView.getContext();
            Intrinsics.g(context, "getContext(...)");
            gradientTextView.setTypeface(jg.a.c(context));
            gradientTextView.setText(bVar.d());
        }
    }

    public final void setGradientColorsV2(b bVar, a aVar) {
        Subject subject;
        Intrinsics.h(bVar, XLogUtil.TAG);
        h0 h0Var = h0.f57028a;
        if (aVar != null) {
            subject = aVar.m();
        } else {
            subject = null;
        }
        if (h0Var.e(subject, bVar.d())) {
            GradientTextView gradientTextView = this.f57080a;
            if (gradientTextView != null) {
                gradientTextView.setGradientColors(Color.parseColor("#FED47D"), Color.parseColor("#FED47D"), Color.parseColor("#FEBD3C"));
                return;
            }
            return;
        }
        GradientTextView gradientTextView2 = this.f57080a;
        if (gradientTextView2 != null) {
            gradientTextView2.setGradientColors(androidx.core.content.b.getColor(Utils.a(), R$color.brand_new_gradient_start), androidx.core.content.b.getColor(Utils.a(), R$color.brand_new_gradient_center), androidx.core.content.b.getColor(Utils.a(), R$color.brand_new_gradient_end));
        }
    }

    public final void setTextColor(int i11) {
        GradientTextView gradientTextView = this.f57080a;
        if (gradientTextView != null) {
            gradientTextView.setTextColor(i11);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LongVodResolutionMemberView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LongVodResolutionMemberView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        View inflate = LayoutInflater.from(context).inflate(R$layout.long_vod_resolution_member_layout, this, false);
        View findViewById = inflate.findViewById(R$id.gradientTextView);
        Intrinsics.f(findViewById, "null cannot be cast to non-null type com.transsion.baseui.widget.GradientTextView");
        this.f57080a = (GradientTextView) findViewById;
        View findViewById2 = inflate.findViewById(R$id.ivMember);
        Intrinsics.f(findViewById2, "null cannot be cast to non-null type android.widget.ImageView");
        this.f57081b = (ImageView) findViewById2;
        addView(inflate);
    }
}
