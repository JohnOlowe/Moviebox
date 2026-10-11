package com.transsion.ninegridview.preview;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.photoview.i;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import on.c;

@SourceDebugExtension
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0004R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/transsion/ninegridview/preview/GifImagePreviewFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lon/c;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "d0", "(Landroid/view/LayoutInflater;)Lon/c;", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "Lcom/transsion/moviedetailapi/bean/Image;", "a", "Lcom/transsion/moviedetailapi/bean/Image;", "image", "", "b", "I", "index", "", "c", "Ljava/lang/Boolean;", "isBuiltIn", "d", "NineGridView_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class GifImagePreviewFragment extends BaseFragment<c> {

    /* renamed from: d  reason: collision with root package name */
    public static final a f56589d = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public Image f56590a;

    /* renamed from: b  reason: collision with root package name */
    private int f56591b;

    /* renamed from: c  reason: collision with root package name */
    private Boolean f56592c = Boolean.FALSE;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GifImagePreviewFragment a(Boolean bool, Image image, int i11) {
            GifImagePreviewFragment gifImagePreviewFragment = new GifImagePreviewFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(GifImagePreviewActivity.IMAGE_LIST, image);
            bundle.putInt("CURRENT_ITEM", i11);
            if (bool != null) {
                bundle.putBoolean(GifImagePreviewActivity.IS_BUILTIN, bool.booleanValue());
            }
            gifImagePreviewFragment.setArguments(bundle);
            return gifImagePreviewFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ GifImagePreviewFragment f56593a;

        b(GifImagePreviewFragment gifImagePreviewFragment) {
            this.f56593a = gifImagePreviewFragment;
        }

        public void a() {
            if (this.f56593a.getContext() instanceof GifImagePreviewActivity) {
                Context context = this.f56593a.getContext();
                Intrinsics.f(context, "null cannot be cast to non-null type com.transsion.ninegridview.preview.GifImagePreviewActivity");
                ((GifImagePreviewActivity) context).finish();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void e0(GifImagePreviewFragment gifImagePreviewFragment, View view) {
        if (gifImagePreviewFragment.getContext() instanceof GifImagePreviewActivity) {
            Context context = gifImagePreviewFragment.getContext();
            Intrinsics.f(context, "null cannot be cast to non-null type com.transsion.ninegridview.preview.GifImagePreviewActivity");
            ((GifImagePreviewActivity) context).finish();
        }
    }

    /* access modifiers changed from: private */
    public static final void f0(GifImagePreviewFragment gifImagePreviewFragment, View view) {
        if (gifImagePreviewFragment.getContext() instanceof GifImagePreviewActivity) {
            Context context = gifImagePreviewFragment.getContext();
            Intrinsics.f(context, "null cannot be cast to non-null type com.transsion.ninegridview.preview.GifImagePreviewActivity");
            ((GifImagePreviewActivity) context).finishActivityAnim();
        }
    }

    /* renamed from: d0 */
    public c getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        c c11 = c.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    /* JADX WARNING: Removed duplicated region for block: B:52:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00d7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void initView(android.view.View r10, android.os.Bundle r11) {
        /*
            r9 = this;
            java.lang.String r11 = "view"
            kotlin.jvm.internal.Intrinsics.h(r10, r11)
            g4.a r10 = r9.getMViewBinding()
            on.c r10 = (on.c) r10
            if (r10 == 0) goto L_0x0019
            android.widget.FrameLayout r10 = r10.f62899b
            if (r10 == 0) goto L_0x0019
            com.transsion.ninegridview.preview.d r11 = new com.transsion.ninegridview.preview.d
            r11.<init>(r9)
            r10.setOnClickListener(r11)
        L_0x0019:
            com.transsion.moviedetailapi.bean.Image r10 = r9.f56590a
            if (r10 == 0) goto L_0x0029
            java.lang.Integer r10 = r10.getWidth()
            if (r10 == 0) goto L_0x0029
            int r10 = r10.intValue()
        L_0x0027:
            float r10 = (float) r10
            goto L_0x002e
        L_0x0029:
            int r10 = com.blankj.utilcode.util.y.e()
            goto L_0x0027
        L_0x002e:
            com.transsion.moviedetailapi.bean.Image r11 = r9.f56590a
            if (r11 == 0) goto L_0x003e
            java.lang.Integer r11 = r11.getHeight()
            if (r11 == 0) goto L_0x003e
            int r11 = r11.intValue()
        L_0x003c:
            float r11 = (float) r11
            goto L_0x0043
        L_0x003e:
            int r11 = com.blankj.utilcode.util.y.c()
            goto L_0x003c
        L_0x0043:
            int r0 = com.blankj.utilcode.util.y.e()
            float r0 = (float) r0
            float r11 = r11 / r10
            float r11 = r11 * r0
            g4.a r10 = r9.getMViewBinding()
            on.c r10 = (on.c) r10
            if (r10 == 0) goto L_0x005e
            com.transsion.photoview.PhotoView r10 = r10.f62902e
            if (r10 == 0) goto L_0x005e
            com.transsion.ninegridview.preview.e r1 = new com.transsion.ninegridview.preview.e
            r1.<init>(r9)
            r10.setOnClickListener(r1)
        L_0x005e:
            g4.a r10 = r9.getMViewBinding()
            on.c r10 = (on.c) r10
            if (r10 == 0) goto L_0x0072
            com.transsion.photoview.PhotoView r10 = r10.f62902e
            if (r10 == 0) goto L_0x0072
            com.transsion.ninegridview.preview.GifImagePreviewFragment$b r1 = new com.transsion.ninegridview.preview.GifImagePreviewFragment$b
            r1.<init>(r9)
            r10.setSlideUpAndDownListener(r1)
        L_0x0072:
            g4.a r10 = r9.getMViewBinding()
            on.c r10 = (on.c) r10
            if (r10 == 0) goto L_0x011f
            com.transsion.photoview.PhotoView r10 = r10.f62902e
            if (r10 != 0) goto L_0x0080
            goto L_0x011f
        L_0x0080:
            com.transsion.moviedetailapi.bean.Image r1 = r9.f56590a
            r2 = 0
            if (r1 == 0) goto L_0x00a8
            com.transsion.moviedetailapi.bean.GifBean r1 = r1.getGifBean()
            if (r1 == 0) goto L_0x00a8
            java.lang.String r1 = r1.getVideoUrl()
            if (r1 == 0) goto L_0x00a8
            int r1 = r1.length()
            if (r1 <= 0) goto L_0x00a8
            com.transsion.moviedetailapi.bean.Image r1 = r9.f56590a
            if (r1 == 0) goto L_0x00a6
            com.transsion.moviedetailapi.bean.GifBean r1 = r1.getGifBean()
            if (r1 == 0) goto L_0x00a6
            java.lang.String r1 = r1.getFirstFrameUrl()
            goto L_0x00b0
        L_0x00a6:
            r1 = r2
            goto L_0x00b0
        L_0x00a8:
            com.transsion.moviedetailapi.bean.Image r1 = r9.f56590a
            if (r1 == 0) goto L_0x00a6
            java.lang.String r1 = r1.getUrl()
        L_0x00b0:
            java.lang.Boolean r3 = r9.f56592c
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r3, r4)
            if (r3 == 0) goto L_0x00d7
            com.transsion.moviedetailapi.bean.Image r11 = r9.f56590a
            if (r11 == 0) goto L_0x00c2
            java.lang.String r11 = r11.getUrl()
        L_0x00c2:
            kotlinx.coroutines.i0 r11 = kotlinx.coroutines.y0.b()
            kotlinx.coroutines.n0 r3 = kotlinx.coroutines.o0.a(r11)
            com.transsion.ninegridview.preview.GifImagePreviewFragment$initView$5 r6 = new com.transsion.ninegridview.preview.GifImagePreviewFragment$initView$5
            r6.<init>(r9, r10, r2)
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            kotlinx.coroutines.t1 unused = kotlinx.coroutines.k.d(r3, r4, r5, r6, r7, r8)
            goto L_0x011f
        L_0x00d7:
            com.transsion.moviedetailapi.bean.Image r2 = r9.f56590a
            if (r2 == 0) goto L_0x00df
            java.lang.String r2 = r2.getUrl()
        L_0x00df:
            ej.f$a r2 = ej.f.f61182a
            android.content.Context r3 = r9.requireContext()
            java.lang.String r4 = "requireContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r3, r4)
            ej.f$b r2 = r2.m(r3)
            if (r1 != 0) goto L_0x00f2
            java.lang.String r1 = ""
        L_0x00f2:
            ej.f$b r1 = r2.g(r1)
            int r2 = com.transsion.ninegridview.R$drawable.ic_default_color
            ej.f$b r1 = r1.i(r2)
            int r0 = (int) r0
            ej.f$b r0 = r1.m(r0)
            int r11 = (int) r11
            ej.f$b r11 = r0.c(r11)
            r0 = 0
            ej.f$b r11 = r11.j(r0)
            r1 = 1
            ej.f$b r11 = r11.f(r1)
            ej.f$b r11 = r11.e(r1)
            ej.f$b r11 = r11.k(r0)
            ej.f$b r11 = r11.h(r0)
            r11.d(r10)
        L_0x011f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ninegridview.preview.GifImagePreviewFragment.initView(android.view.View, android.os.Bundle):void");
    }

    public void onCreate(Bundle bundle) {
        Image image;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable(GifImagePreviewActivity.IMAGE_LIST);
            if (serializable instanceof Image) {
                image = (Image) serializable;
            } else {
                image = null;
            }
            this.f56590a = image;
            this.f56591b = arguments.getInt("CURRENT_ITEM");
            this.f56592c = Boolean.valueOf(arguments.getBoolean(GifImagePreviewActivity.IS_BUILTIN, false));
        }
    }

    public void lazyLoadData() {
    }
}
