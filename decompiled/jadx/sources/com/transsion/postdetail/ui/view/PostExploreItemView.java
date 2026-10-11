package com.transsion.postdetail.ui.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.b;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$drawable;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadException;
import com.transsion.baseui.util.c;
import com.transsion.baseui.util.m;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.ninegridview.helper.FileHelper;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.util.PostSaveHelper;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.util.DownloadUtil;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import lj.m0;

@Metadata(d1 = {"\u0000M\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0005*\u0001-\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0010J\u000f\u0010\u0019\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u0012J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001b\u0010\u0016J\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u0010J\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u0010J\u000f\u0010\u001e\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001e\u0010\u0012J\u000f\u0010\u001f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001f\u0010\u0012R\u0018\u0010\"\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001b\u0010,\u001a\u00020'8BX\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/transsion/postdetail/ui/view/PostExploreItemView;", "Lcom/transsion/postdetail/ui/view/PostBaseItemView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "res", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "item", "", "r0", "(Lcom/transsion/moviedetailapi/bean/PostSubjectItem;)V", "y0", "()V", "Landroid/view/View;", "view", "s0", "(Landroid/view/View;)V", "postItem", "t0", "u0", "w0", "x0", "setHeaderData", "setSubjectAndRoomContent", "onAttachedToWindow", "onDetachedFromWindow", "q", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "mItem", "Landroid/animation/ObjectAnimator;", "r", "Landroid/animation/ObjectAnimator;", "rotateAnimator", "Lcom/transsnet/downloader/manager/g;", "s", "Lkotlin/Lazy;", "getDownloadManager", "()Lcom/transsnet/downloader/manager/g;", "downloadManager", "com/transsion/postdetail/ui/view/PostExploreItemView$a", "t", "Lcom/transsion/postdetail/ui/view/PostExploreItemView$a;", "downloadListener", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PostExploreItemView extends PostBaseItemView {

    /* renamed from: q  reason: collision with root package name */
    private PostSubjectItem f58877q;

    /* renamed from: r  reason: collision with root package name */
    private ObjectAnimator f58878r;

    /* renamed from: s  reason: collision with root package name */
    private final Lazy f58879s;

    /* renamed from: t  reason: collision with root package name */
    private final a f58880t;

    /* compiled from: source */
    public static final class a implements m0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PostExploreItemView f58881a;

        a(PostExploreItemView postExploreItemView) {
            this.f58881a = postExploreItemView;
        }

        public void a(DownloadBean downloadBean, DownloadException downloadException) {
            Intrinsics.h(downloadBean, "bean");
            this.f58881a.y0();
        }

        public void b(DownloadBean downloadBean) {
            Intrinsics.h(downloadBean, "bean");
            this.f58881a.y0();
        }

        public void c(DownloadBean downloadBean, long j11, long j12) {
            Intrinsics.h(downloadBean, "bean");
            this.f58881a.y0();
        }

        public void d(DownloadBean downloadBean) {
            Intrinsics.h(downloadBean, "bean");
            this.f58881a.y0();
        }

        public void e(DownloadBean downloadBean, String str) {
            Intrinsics.h(downloadBean, "bean");
            this.f58881a.y0();
        }

        public void f(DownloadBean downloadBean) {
            Intrinsics.h(downloadBean, "bean");
            this.f58881a.y0();
        }

        public void g(DownloadBean downloadBean) {
            Intrinsics.h(downloadBean, "bean");
            this.f58881a.y0();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public PostExploreItemView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    private final g getDownloadManager() {
        return (g) this.f58879s.getValue();
    }

    /* access modifiers changed from: private */
    public static final g q0() {
        return p.f71502a.a(Utils.a());
    }

    /* JADX WARNING: type inference failed for: r11v5, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void r0(com.transsion.moviedetailapi.bean.PostSubjectItem r11) {
        /*
            r10 = this;
            so.w r0 = r10.getViewBinding()
            com.google.android.material.imageview.ShapeableImageView r0 = r0.f63581l
            java.lang.String r1 = "ivRoomCover"
            kotlin.jvm.internal.Intrinsics.g(r0, r1)
            jg.c.g(r0)
            so.w r0 = r10.getViewBinding()
            com.google.android.material.imageview.ShapeableImageView r0 = r0.f63582m
            java.lang.String r1 = "ivUserAvatar"
            kotlin.jvm.internal.Intrinsics.g(r0, r1)
            jg.c.g(r0)
            so.w r0 = r10.getViewBinding()
            androidx.appcompat.widget.AppCompatTextView r0 = r0.A
            java.lang.String r1 = "tvUserNameOrLocation"
            kotlin.jvm.internal.Intrinsics.g(r0, r1)
            jg.c.g(r0)
            so.w r0 = r10.getViewBinding()
            com.noober.background.view.BLView r0 = r0.I
            if (r0 == 0) goto L_0x0035
            jg.c.g(r0)
        L_0x0035:
            so.w r0 = r10.getViewBinding()
            com.google.android.material.imageview.ShapeableImageView r0 = r0.f63583n
            java.lang.String r1 = "ivUserAvatar2"
            kotlin.jvm.internal.Intrinsics.g(r0, r1)
            jg.c.k(r0)
            so.w r0 = r10.getViewBinding()
            com.noober.background.view.BLView r0 = r0.J
            if (r0 == 0) goto L_0x004e
            jg.c.k(r0)
        L_0x004e:
            boolean r0 = r11.getBuiltIn()
            java.lang.String r2 = ""
            r3 = 0
            if (r0 == 0) goto L_0x006c
            kotlinx.coroutines.i0 r0 = kotlinx.coroutines.y0.b()
            kotlinx.coroutines.n0 r4 = kotlinx.coroutines.o0.a(r0)
            com.transsion.postdetail.ui.view.PostExploreItemView$hideGroup$1 r7 = new com.transsion.postdetail.ui.view.PostExploreItemView$hideGroup$1
            r7.<init>(r11, r10, r3)
            r8 = 3
            r9 = 0
            r5 = 0
            r6 = 0
            kotlinx.coroutines.t1 unused = kotlinx.coroutines.k.d(r4, r5, r6, r7, r8, r9)
            goto L_0x00a8
        L_0x006c:
            ej.f$a r0 = ej.f.f61182a
            android.content.Context r4 = r10.getContext()
            java.lang.String r5 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r4, r5)
            ej.f$b r0 = r0.m(r4)
            com.transsion.moviedetailapi.bean.User r4 = r11.getUser()
            if (r4 == 0) goto L_0x0087
            java.lang.String r4 = r4.getAvatar()
            if (r4 != 0) goto L_0x0088
        L_0x0087:
            r4 = r2
        L_0x0088:
            ej.f$b r0 = r0.g(r4)
            int r4 = r10.getDp16()
            ej.f$b r0 = r0.m(r4)
            int r4 = r10.getDp16()
            ej.f$b r0 = r0.c(r4)
            so.w r4 = r10.getViewBinding()
            com.google.android.material.imageview.ShapeableImageView r4 = r4.f63583n
            kotlin.jvm.internal.Intrinsics.g(r4, r1)
            r0.d(r4)
        L_0x00a8:
            so.w r0 = r10.getViewBinding()
            androidx.appcompat.widget.AppCompatTextView r0 = r0.f63595z
            com.transsion.moviedetailapi.bean.User r11 = r11.getUser()
            if (r11 == 0) goto L_0x00bb
            java.lang.String r11 = r11.getNickname()
            if (r11 == 0) goto L_0x00bb
            r2 = r11
        L_0x00bb:
            r0.setText(r2)
            int r11 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r11 < r0) goto L_0x00db
            so.w r11 = r10.getViewBinding()
            androidx.appcompat.widget.AppCompatTextView r11 = r11.f63595z
            int r0 = com.transsion.postdetail.R$style.newRoomPostTitleTextStyle
            r11.setTextAppearance(r0)
            so.w r11 = r10.getViewBinding()
            androidx.appcompat.widget.AppCompatTextView r11 = r11.f63591v
            int r0 = com.transsion.postdetail.R$style.newRoomPostContentTextStyle
            r11.setTextAppearance(r0)
            goto L_0x0113
        L_0x00db:
            so.w r11 = r10.getViewBinding()
            androidx.appcompat.widget.AppCompatTextView r11 = r11.f63595z
            so.w r0 = r10.getViewBinding()
            androidx.appcompat.widget.AppCompatTextView r0 = r0.f63595z
            android.graphics.Typeface r0 = r0.getTypeface()
            r1 = 0
            r11.setTypeface(r0, r1)
            so.w r11 = r10.getViewBinding()
            androidx.appcompat.widget.AppCompatTextView r11 = r11.f63595z
            r0 = 12
            int r0 = dk.a.b(r0)
            float r0 = (float) r0
            r11.setTextSize(r0)
            so.w r11 = r10.getViewBinding()
            androidx.appcompat.widget.AppCompatTextView r11 = r11.f63591v
            so.w r0 = r10.getViewBinding()
            androidx.appcompat.widget.AppCompatTextView r0 = r0.f63595z
            android.graphics.Typeface r0 = r0.getTypeface()
            r1 = 1
            r11.setTypeface(r0, r1)
        L_0x0113:
            so.w r11 = r10.getViewBinding()
            androidx.appcompat.widget.AppCompatTextView r11 = r11.f63591v
            android.view.ViewGroup$LayoutParams r11 = r11.getLayoutParams()
            boolean r0 = r11 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L_0x0124
            r3 = r11
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
        L_0x0124:
            if (r3 == 0) goto L_0x012d
            r11 = 4
            int r11 = dk.a.b(r11)
            r3.topMargin = r11
        L_0x012d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.view.PostExploreItemView.r0(com.transsion.moviedetailapi.bean.PostSubjectItem):void");
    }

    private final void s0(View view) {
        PostSubjectItem postSubjectItem;
        String str;
        if ((view == null || !c.f52699a.a(view.getId(), 500)) && (postSubjectItem = this.f58877q) != null) {
            String value = MediaType.VIDEO.getValue();
            Media media = postSubjectItem.getMedia();
            if (media != null) {
                str = media.getMediaType();
            } else {
                str = null;
            }
            if (!TextUtils.equals(value, str)) {
                t0(postSubjectItem);
                return;
            }
            DownloadBean G = DownloadUtil.f2283a.G(postSubjectItem);
            if (G != null) {
                DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
                String resourceId = G.getResourceId();
                if (resourceId == null) {
                    resourceId = "";
                }
                DownloadBean q11 = a11.q(resourceId);
                if (q11 == null || q11.getStatus() != 5) {
                    m.c(R$string.shorts_click_download);
                    getDownloadManager().p(G);
                    y0();
                    return;
                }
                Navigator.x(TheRouter.c("/download/panel_activity").F("extra_page_index", 0).K("extra_target_resource_id", postSubjectItem.getPostId()), getContext(), (bg.c) null, 2, (Object) null);
            }
        }
    }

    private final void t0(PostSubjectItem postSubjectItem) {
        com.transsion.postdetail.helper.a aVar = com.transsion.postdetail.helper.a.f57755a;
        String pageName = getPageName();
        if (pageName == null) {
            pageName = "";
        }
        aVar.i(postSubjectItem, pageName, getPageFrom());
        if (Build.VERSION.SDK_INT >= 29) {
            PostSaveHelper.f59033a.b(postSubjectItem);
            return;
        }
        Context context = getContext();
        if (context == null) {
            context = Utils.a();
        }
        if (b.checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            Context context2 = getContext();
            if (context2 == null) {
                context2 = Utils.a();
            }
            if (b.checkSelfPermission(context2, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
                PostSaveHelper.f59033a.b(postSubjectItem);
                return;
            }
        }
        u0();
    }

    private final void u0() {
        FragmentActivity E = E();
        if (E != null) {
            ActivityCompat.g(E, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, FileHelper.f56571a.l());
        }
    }

    /* access modifiers changed from: private */
    public static final Unit v0(PostExploreItemView postExploreItemView) {
        postExploreItemView.s0(postExploreItemView.getViewBinding().F);
        return Unit.f74408a;
    }

    private final void w0(View view) {
        ObjectAnimator objectAnimator = this.f58878r;
        if (objectAnimator != null) {
            Intrinsics.e(objectAnimator);
            if (objectAnimator.isRunning()) {
                return;
            }
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "rotation", new float[]{0.0f, 360.0f});
        ofFloat.setDuration(800);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.start();
        this.f58878r = ofFloat;
    }

    private final void x0(View view) {
        ObjectAnimator objectAnimator = this.f58878r;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.f58878r = null;
        view.setRotation(0.0f);
    }

    /* access modifiers changed from: private */
    public final void y0() {
        String str;
        String postId;
        AppCompatImageView appCompatImageView;
        PostSubjectItem postSubjectItem = this.f58877q;
        if (postSubjectItem != null) {
            String value = MediaType.VIDEO.getValue();
            Media media = postSubjectItem.getMedia();
            if (media != null) {
                str = media.getMediaType();
            } else {
                str = null;
            }
            if (TextUtils.equals(value, str) && (postId = postSubjectItem.getPostId()) != null && (appCompatImageView = getViewBinding().f63580k) != null) {
                DownloadBean q11 = DownloadEsHelper.f2194m.a().q(postId);
                if (q11 != null) {
                    int status = q11.getStatus();
                    if (status == 1 || status == 2 || status == 3) {
                        appCompatImageView.setImageResource(R$drawable.ic_post_downloading);
                        appCompatImageView.setEnabled(false);
                        w0(appCompatImageView);
                    } else if (status != 5) {
                        x0(appCompatImageView);
                        appCompatImageView.setImageResource(R$drawable.ic_post_download_new);
                        appCompatImageView.setEnabled(true);
                    } else {
                        x0(appCompatImageView);
                        appCompatImageView.setImageResource(R$drawable.ic_post_downloaded);
                        appCompatImageView.setEnabled(true);
                    }
                } else {
                    x0(appCompatImageView);
                    appCompatImageView.setImageResource(R$drawable.ic_post_download_new);
                    appCompatImageView.setEnabled(true);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getDownloadManager().e(this.f58880t);
        y0();
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getDownloadManager().x(this.f58880t);
    }

    public void setHeaderData(PostSubjectItem postSubjectItem) {
        Intrinsics.h(postSubjectItem, WebConstants.FIELD_ITEM);
        if (postSubjectItem.isRoomCache()) {
            getViewBinding().getRoot().setBackgroundColor(b.getColor(getContext(), R$color.room_cache_item_bg_color));
        } else {
            getViewBinding().getRoot().setBackground((Drawable) null);
        }
        r0(postSubjectItem);
    }

    public void setSubjectAndRoomContent(PostSubjectItem postSubjectItem) {
        Intrinsics.h(postSubjectItem, WebConstants.FIELD_ITEM);
        this.f58877q = postSubjectItem;
        y0();
        a0(new p1(this), postSubjectItem);
        if (postSubjectItem.getSubject() == null) {
            setBottomSubjectAndRoomVisibility(false, false);
            return;
        }
        setBottomSubjectAndRoomVisibility(true, false);
        setBottomSubjectModuleData(postSubjectItem);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public PostExploreItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PostExploreItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f58879s = LazyKt.b(new o1());
        this.f58880t = new a(this);
    }
}
