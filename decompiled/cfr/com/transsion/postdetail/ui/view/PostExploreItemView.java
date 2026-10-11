/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Application;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.b;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$drawable;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.util.m;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.ninegridview.helper.FileHelper;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.R$style;
import com.transsion.postdetail.helper.a;
import com.transsion.postdetail.ui.view.PostBaseItemView;
import com.transsion.postdetail.ui.view.PostExploreItemView$a;
import com.transsion.postdetail.ui.view.PostExploreItemView$hideGroup$1;
import com.transsion.postdetail.ui.view.o1;
import com.transsion.postdetail.ui.view.p1;
import com.transsion.postdetail.util.PostSaveHelper;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import com.transsnet.downloader.util.DownloadUtil;
import ej.f;
import ej.f$a;
import ej.f$b;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class PostExploreItemView
extends PostBaseItemView {
    private PostSubjectItem q;
    private ObjectAnimator r;
    private final Lazy s;
    private final PostExploreItemView$a t;

    public PostExploreItemView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public PostExploreItemView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public PostExploreItemView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        object = new o1();
        this.s = object = LazyKt.b((Function0)object);
        this.t = object = new PostExploreItemView$a(this);
    }

    public static final /* synthetic */ void access$updateSaveIconStatus(PostExploreItemView postExploreItemView) {
        postExploreItemView.y0();
    }

    private final g getDownloadManager() {
        return (g)this.s.getValue();
    }

    public static /* synthetic */ Unit o0(PostExploreItemView postExploreItemView) {
        return PostExploreItemView.v0(postExploreItemView);
    }

    public static /* synthetic */ g p0() {
        return PostExploreItemView.q0();
    }

    private static final g q0() {
        p$a p$a = p.a;
        Application application = Utils.a();
        return p$a.a(application);
    }

    private final void r0(PostSubjectItem object) {
        Object object2 = this.getViewBinding().l;
        Intrinsics.g(object2, "ivRoomCover");
        c.g((View)object2);
        object2 = this.getViewBinding().m;
        Intrinsics.g(object2, "ivUserAvatar");
        c.g((View)object2);
        object2 = this.getViewBinding().A;
        String string2 = "tvUserNameOrLocation";
        Intrinsics.g(object2, string2);
        c.g((View)object2);
        object2 = this.getViewBinding().I;
        if (object2 != null) {
            c.g((View)object2);
        }
        object2 = this.getViewBinding().n;
        string2 = "ivUserAvatar2";
        Intrinsics.g(object2, string2);
        c.k((View)object2);
        object2 = this.getViewBinding().J;
        if (object2 != null) {
            c.k((View)object2);
        }
        boolean n8 = ((PostSubjectItem)object).getBuiltIn();
        Object object3 = "";
        Object object4 = null;
        if (n8) {
            object2 = y0.b();
            n0 n02 = o0.a((CoroutineContext)object2);
            PostExploreItemView$hideGroup$1 postExploreItemView$hideGroup$1 = new PostExploreItemView$hideGroup$1((PostSubjectItem)object, this, null);
            int n9 = 3;
            Object var10_17 = null;
            i.d(n02, null, null, postExploreItemView$hideGroup$1, n9, null);
        } else {
            object2 = f.a;
            Object object5 = this.getContext();
            String string3 = "getContext(...)";
            Intrinsics.g(object5, string3);
            object2 = ((f$a)object2).m((Context)object5);
            object5 = ((PostSubjectItem)object).getUser();
            if (object5 == null || (object5 = ((User)object5).getAvatar()) == null) {
                object5 = object3;
            }
            object2 = ((f$b)object2).g((String)object5);
            int n10 = this.getDp16();
            object2 = ((f$b)object2).m(n10);
            n10 = this.getDp16();
            object2 = ((f$b)object2).c(n10);
            object5 = this.getViewBinding().n;
            Intrinsics.g(object5, string2);
            ((f$b)object2).d((ImageView)object5);
        }
        object2 = this.getViewBinding().z;
        object = ((PostSubjectItem)object).getUser();
        if (object != null && (object = ((User)object).getNickname()) != null) {
            object3 = object;
        }
        ((TextView)object2).setText((CharSequence)object3);
        int n11 = Build.VERSION.SDK_INT;
        int n12 = 28;
        float f9 = 3.9E-44f;
        if (n11 >= n12) {
            object = this.getViewBinding().z;
            int n13 = R$style.newRoomPostTitleTextStyle;
            ((TextView)object).setTextAppearance(n13);
            object = this.getViewBinding().v;
            int n14 = R$style.newRoomPostContentTextStyle;
            ((TextView)object).setTextAppearance(n14);
        } else {
            object = this.getViewBinding().z;
            object2 = this.getViewBinding().z.getTypeface();
            string2 = null;
            ((AppCompatTextView)object).setTypeface((Typeface)object2, 0);
            object = this.getViewBinding().z;
            int n15 = dk.a.b(12);
            f9 = n15;
            ((TextView)object).setTextSize(f9);
            object = this.getViewBinding().v;
            object2 = this.getViewBinding().z.getTypeface();
            int n16 = 1;
            ((AppCompatTextView)object).setTypeface((Typeface)object2, n16);
        }
        object = this.getViewBinding().v.getLayoutParams();
        boolean bl = object instanceof ViewGroup.MarginLayoutParams;
        if (bl) {
            object4 = object;
            object4 = (ViewGroup.MarginLayoutParams)object;
        }
        if (object4 != null) {
            ((ViewGroup.MarginLayoutParams)object4).topMargin = n11 = dk.a.b(4);
        }
    }

    private final void s0(View object) {
        int n8;
        int n9;
        Object object2;
        if (object != null) {
            object2 = com.transsion.baseui.util.c.a;
            int n10 = ((View)object).getId();
            long l8 = 500L;
            if ((n10 = (int)(((com.transsion.baseui.util.c)object2).a(n10, l8) ? 1 : 0)) != 0) {
                return;
            }
        }
        if ((object = this.q) == null) {
            return;
        }
        object2 = MediaType.VIDEO.getValue();
        Object object3 = ((PostSubjectItem)object).getMedia();
        if (object3 != null) {
            object3 = ((Media)object3).getMediaType();
        } else {
            n9 = 0;
            object3 = null;
        }
        boolean bl = TextUtils.equals((CharSequence)object2, (CharSequence)object3);
        if (!bl) {
            this.t0((PostSubjectItem)object);
            return;
        }
        object2 = DownloadUtil.a.G((PostSubjectItem)object);
        if (object2 == null) {
            return;
        }
        object3 = DownloadEsHelper.m.a();
        String string2 = ((DownloadBean)object2).getResourceId();
        if (string2 == null) {
            string2 = "";
        }
        if ((object3 = ((DownloadEsHelper)object3).q(string2)) != null && (n9 = ((DownloadBean)object3).getStatus()) == (n8 = 5)) {
            object2 = TheRouter.c("/download/panel_activity").F("extra_page_index", 0);
            object = ((PostSubjectItem)object).getPostId();
            object = ((Navigator)object2).K("extra_target_resource_id", (String)object);
            object2 = this.getContext();
            Navigator.x((Navigator)object, (Context)object2, null, 2, null);
            return;
        }
        m.c(R$string.shorts_click_download);
        this.getDownloadManager().p((DownloadBean)object2);
        this.y0();
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void t0(PostSubjectItem postSubjectItem) {
        Object object = a.a;
        String string2 = this.getPageName();
        if (string2 == null) {
            string2 = "";
        }
        String string3 = this.getPageFrom();
        ((a)object).i(postSubjectItem, string2, string3);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        if (n8 >= n9) {
            object = PostSaveHelper.a;
            ((PostSaveHelper)object).b(postSubjectItem);
            return;
        }
        object = this.getContext();
        if (object == null) {
            object = Utils.a();
        }
        if ((n8 = b.checkSelfPermission((Context)object, string2 = "android.permission.WRITE_EXTERNAL_STORAGE")) == 0) {
            object = this.getContext();
            if (object == null) {
                object = Utils.a();
            }
            if ((n8 = b.checkSelfPermission((Context)object, string2 = "android.permission.READ_EXTERNAL_STORAGE")) == 0) {
                object = PostSaveHelper.a;
                ((PostSaveHelper)object).b(postSubjectItem);
                return;
            }
        }
        this.u0();
    }

    private final void u0() {
        FragmentActivity fragmentActivity = this.E();
        if (fragmentActivity != null) {
            String[] stringArray = new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};
            FileHelper fileHelper = FileHelper.a;
            int n8 = fileHelper.l();
            ActivityCompat.g(fragmentActivity, stringArray, n8);
        }
    }

    private static final Unit v0(PostExploreItemView postExploreItemView) {
        View view = postExploreItemView.getViewBinding().F;
        postExploreItemView.s0(view);
        return Unit.a;
    }

    private final void w0(View object) {
        Object object2 = this.r;
        if (object2 != null) {
            Intrinsics.e(object2);
            boolean bl = ((Animator)object2).isRunning();
            if (bl) {
                return;
            }
        }
        Object object3 = object2 = (Object)new float[2];
        object3[0] = 0.0f;
        object3[1] = 360.0f;
        object = ObjectAnimator.ofFloat(object, "rotation", (float[])object2);
        ((ObjectAnimator)object).setDuration(800L);
        ((ValueAnimator)object).setRepeatCount(-1);
        object2 = new LinearInterpolator();
        ((Animator)object).setInterpolator((TimeInterpolator)object2);
        ((ObjectAnimator)object).start();
        this.r = object;
    }

    private final void x0(View view) {
        ObjectAnimator objectAnimator = this.r;
        if (objectAnimator != null) {
            ((Animator)objectAnimator).cancel();
        }
        this.r = null;
        view.setRotation(0.0f);
    }

    private final void y0() {
        int n8;
        Object object = this.q;
        if (object == null) {
            return;
        }
        Object object2 = MediaType.VIDEO.getValue();
        Object object3 = ((PostSubjectItem)object).getMedia();
        if (object3 != null) {
            object3 = ((Media)object3).getMediaType();
        } else {
            n8 = 0;
            object3 = null;
        }
        boolean bl = TextUtils.equals((CharSequence)object2, (CharSequence)object3);
        if (!bl) {
            return;
        }
        if ((object = ((PostSubjectItem)object).getPostId()) == null) {
            return;
        }
        object2 = this.getViewBinding().k;
        if (object2 == null) {
            return;
        }
        object3 = DownloadEsHelper.m.a();
        object = ((DownloadEsHelper)object3).q((String)object);
        n8 = 1;
        if (object != null) {
            int n9;
            int n10 = ((DownloadBean)object).getStatus();
            if (n10 != n8 && n10 != (n9 = 2) && n10 != (n9 = 3)) {
                n9 = 5;
                if (n10 != n9) {
                    this.x0((View)object2);
                    n10 = R$drawable.ic_post_download_new;
                    ((AppCompatImageView)object2).setImageResource(n10);
                    ((View)object2).setEnabled(n8 != 0);
                } else {
                    this.x0((View)object2);
                    n10 = R$drawable.ic_post_downloaded;
                    ((AppCompatImageView)object2).setImageResource(n10);
                    ((View)object2).setEnabled(n8 != 0);
                }
            } else {
                n10 = R$drawable.ic_post_downloading;
                ((AppCompatImageView)object2).setImageResource(n10);
                n10 = 0;
                object = null;
                ((View)object2).setEnabled(false);
                this.w0((View)object2);
            }
        } else {
            this.x0((View)object2);
            int n11 = R$drawable.ic_post_download_new;
            ((AppCompatImageView)object2).setImageResource(n11);
            ((View)object2).setEnabled(n8 != 0);
        }
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        g g9 = this.getDownloadManager();
        PostExploreItemView$a postExploreItemView$a = this.t;
        g9.e(postExploreItemView$a);
        this.y0();
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g g9 = this.getDownloadManager();
        PostExploreItemView$a postExploreItemView$a = this.t;
        g9.x(postExploreItemView$a);
    }

    public void setHeaderData(PostSubjectItem postSubjectItem) {
        Object object = "item";
        Intrinsics.h(postSubjectItem, (String)object);
        boolean bl = postSubjectItem.isRoomCache();
        if (bl) {
            object = this.getViewBinding().getRoot();
            Context context = this.getContext();
            int n8 = R$color.room_cache_item_bg_color;
            int n9 = b.getColor(context, n8);
            ((View)object).setBackgroundColor(n9);
        } else {
            object = this.getViewBinding().getRoot();
            boolean bl2 = false;
            Object var4_5 = null;
            ((View)object).setBackground(null);
        }
        this.r0(postSubjectItem);
    }

    public void setSubjectAndRoomContent(PostSubjectItem postSubjectItem) {
        Intrinsics.h(postSubjectItem, "item");
        this.q = postSubjectItem;
        this.y0();
        Object object = new p1(this);
        this.a0((Function0)object, postSubjectItem);
        object = postSubjectItem.getSubject();
        if (object == null) {
            this.setBottomSubjectAndRoomVisibility(false, false);
            return;
        }
        this.setBottomSubjectAndRoomVisibility(true, false);
        this.setBottomSubjectModuleData(postSubjectItem);
    }
}

