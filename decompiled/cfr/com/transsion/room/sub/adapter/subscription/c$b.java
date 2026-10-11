/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.adapter.subscription;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.view.CornerTextView;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.c;
import com.transsion.baseui.util.q;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.room.R$id;
import com.transsion.room.R$layout;
import com.transsion.room.R$string;
import com.transsion.room.sub.adapter.subscription.a;
import com.transsion.room.sub.adapter.subscription.d;
import com.transsion.room.sub.adapter.subscription.e;
import com.transsion.room.sub.adapter.subscription.f;
import com.transsion.room.sub.adapter.subscription.g;
import com.transsion.room.sub.adapter.subscription.h;
import com.transsion.room.sub.adapter.subscription.i;
import com.transsion.room.sub.adapter.subscription.j;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCreator;
import com.transsion.ugcvideodetail.api.bean.UGCVideoInteractiveInfo;
import ej.f$a;
import ej.f$b;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import lg.a$a;
import nh.m;
import sj.b;
import uh.b$a;

public final class c$b
extends BaseItemProvider {
    private final b e;
    private final boolean f;
    private a g;

    public c$b(b b9, boolean bl) {
        this.e = b9;
        this.f = bl;
    }

    public static /* synthetic */ void A(c$b c$b, UGCVideo uGCVideo, Ref$IntRef ref$IntRef, View view) {
        c$b.G(c$b, uGCVideo, ref$IntRef, view);
    }

    public static /* synthetic */ void B(c$b c$b, UGCVideo uGCVideo, View view) {
        c$b.J(c$b, uGCVideo, view);
    }

    public static /* synthetic */ void C(c$b c$b, UGCVideo uGCVideo, Ref$IntRef ref$IntRef, View view) {
        c$b.L(c$b, uGCVideo, ref$IntRef, view);
    }

    public static /* synthetic */ void D(Ref$BooleanRef ref$BooleanRef, Ref$ObjectRef ref$ObjectRef, BaseViewHolder baseViewHolder, c$b c$b, Ref$ObjectRef ref$ObjectRef2, UGCVideo uGCVideo, Ref$IntRef ref$IntRef, View view) {
        c$b.H(ref$BooleanRef, ref$ObjectRef, baseViewHolder, c$b, ref$ObjectRef2, uGCVideo, ref$IntRef, view);
    }

    public static /* synthetic */ void E(c$b c$b, UGCVideo uGCVideo, Ref$IntRef ref$IntRef, View view) {
        c$b.M(c$b, uGCVideo, ref$IntRef, view);
    }

    private static final void G(c$b object, UGCVideo uGCVideo, Ref$IntRef ref$IntRef, View object2) {
        object2 = m.a;
        boolean bl = ((m)object2).e();
        if (!bl) {
            object = uh.b.a;
            int n8 = R$string.base_net_err;
            ((b$a)object).d(n8);
            return;
        }
        object2 = ((c$b)object).g;
        if (object2 != null) {
            object2.a(uGCVideo);
        }
        int n9 = ref$IntRef.element;
        super.N("item", uGCVideo, n9);
    }

    private static final void H(Ref$BooleanRef object, Ref$ObjectRef object2, BaseViewHolder object3, c$b c$b, Ref$ObjectRef object4, UGCVideo uGCVideo, Ref$IntRef ref$IntRef, View object5) {
        object5 = m.a;
        int n8 = ((m)object5).e() ? 1 : 0;
        if (n8 == 0) {
            object = uh.b.a;
            int n9 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n9);
            return;
        }
        n8 = ((Ref$BooleanRef)object).element;
        int n10 = 1;
        ((Ref$BooleanRef)object).element = n8 ^= n10;
        Object object6 = null;
        if (n8 == n10) {
            object5 = (Integer)((Ref$ObjectRef)object2).element;
            if (object5 != null) {
                n8 = (Integer)object5 + n10;
                object6 = n8;
            }
            ((Ref$ObjectRef)object2).element = object6;
        } else {
            object5 = (Integer)((Ref$ObjectRef)object2).element;
            if (object5 != null) {
                n8 = (Integer)object5 - n10;
                object6 = n8;
            }
            ((Ref$ObjectRef)object2).element = object6;
        }
        object5 = (Integer)((Ref$ObjectRef)object2).element;
        if (object5 != null && (n8 = ((Number)object5).intValue()) < 0) {
            n8 = 0;
            ((Ref$ObjectRef)object2).element = object5 = Integer.valueOf(0);
        }
        n8 = R$id.likeText;
        object2 = String.valueOf(((Ref$ObjectRef)object2).element);
        ((BaseViewHolder)object3).setText(n8, (CharSequence)object2);
        int n11 = ((Ref$BooleanRef)object).element;
        object3 = (AppCompatTextView)((Ref$ObjectRef)object4).element;
        c$b.P(n11 != 0, (AppCompatTextView)object3);
        a$a a$a = lg.a.a;
        n11 = ((Ref$BooleanRef)object).element;
        object3 = new StringBuilder();
        object4 = "like \u70b9\u51fb\u540e\u72b6\u6001 ";
        ((StringBuilder)object3).append((String)object4);
        ((StringBuilder)object3).append(n11 != 0);
        String string2 = ((StringBuilder)object3).toString();
        int n12 = 4;
        object6 = "SubscriptionFeedAdapter";
        a$a.f(a$a, (String)object6, string2, false, n12, null);
        object2 = c$b.g;
        if (object2 != null) {
            boolean bl = ((Ref$BooleanRef)object).element;
            object3 = String.valueOf(uGCVideo.getUgcVideoId());
            object2.u(bl, (String)object3);
        }
        n11 = ref$IntRef.element;
        c$b.N("like", uGCVideo, n11);
    }

    private static final void I(c$b object, UGCVideo uGCVideo, Ref$IntRef ref$IntRef, View object2) {
        object2 = m.a;
        boolean bl = ((m)object2).e();
        if (!bl) {
            object = uh.b.a;
            int n8 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n8);
            return;
        }
        object2 = ((c$b)object).g;
        if (object2 != null) {
            object2.r(uGCVideo);
        }
        int n9 = ref$IntRef.element;
        super.N("comment", uGCVideo, n9);
    }

    private static final void J(c$b object, UGCVideo object2, View object3) {
        Object object4 = m.a;
        boolean bl = ((m)object4).e();
        if (!bl) {
            object = uh.b.a;
            int n8 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n8);
            return;
        }
        object4 = c.a;
        int n9 = ((View)object3).getId();
        long l8 = 500L;
        if ((n9 = (int)(((c)object4).a(n9, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = ((c$b)object).g;
        if (object != null) {
            object3 = ((UGCVideo)object2).getUgcVideoId();
            object2 = ((UGCVideo)object2).getTitle();
            object.H((String)object3, (String)object2);
        }
    }

    private static final void K(c$b object, UGCVideo object2, View object3) {
        object3 = m.a;
        boolean bl = ((m)object3).e();
        if (!bl) {
            object = uh.b.a;
            int n8 = R$string.base_net_err;
            ((b$a)object).d(n8);
            return;
        }
        object = ((c$b)object).g;
        if (object != null) {
            if ((object2 = ((UGCVideo)object2).getCreator()) != null) {
                object2 = ((UGCVideoCreator)object2).getUid();
            } else {
                boolean bl2 = false;
                object2 = null;
            }
            object.b((String)object2);
        }
    }

    private static final void L(c$b object, UGCVideo uGCVideo, Ref$IntRef ref$IntRef, View object2) {
        object2 = m.a;
        boolean bl = ((m)object2).e();
        if (!bl) {
            object = uh.b.a;
            int n8 = R$string.base_net_err;
            ((b$a)object).d(n8);
            return;
        }
        object2 = ((c$b)object).g;
        if (object2 != null) {
            object2.a(uGCVideo);
        }
        int n9 = ref$IntRef.element;
        super.N("item", uGCVideo, n9);
    }

    private static final void M(c$b object, UGCVideo uGCVideo, Ref$IntRef ref$IntRef, View object2) {
        object2 = m.a;
        boolean bl = ((m)object2).e();
        if (!bl) {
            object = uh.b.a;
            int n8 = R$string.base_net_err;
            ((b$a)object).d(n8);
            return;
        }
        object2 = ((c$b)object).g;
        if (object2 != null) {
            object2.a(uGCVideo);
        }
        int n9 = ref$IntRef.element;
        super.N("item", uGCVideo, n9);
    }

    private final void N(String string2, UGCVideo uGCVideo, int n8) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("module_name", string2);
        string2 = String.valueOf(uGCVideo.getOps());
        hashMap.put("ops", string2);
        string2 = String.valueOf(uGCVideo.getUgcVideoId());
        hashMap.put("content_id", string2);
        String string3 = String.valueOf(n8);
        hashMap.put("position", string3);
        string2 = String.valueOf(uGCVideo.getSubjectId());
        hashMap.put("refer_subject_id", string2);
        hashMap.put("content_type", "ugc_video");
        com.transsion.baselib.helper.a.a.b("/subscription/subscription", hashMap);
    }

    public static /* synthetic */ void y(c$b c$b, UGCVideo uGCVideo, View view) {
        c$b.K(c$b, uGCVideo, view);
    }

    public static /* synthetic */ void z(c$b c$b, UGCVideo uGCVideo, Ref$IntRef ref$IntRef, View view) {
        c$b.I(c$b, uGCVideo, ref$IntRef, view);
    }

    public void F(BaseViewHolder baseViewHolder, UGCVideo uGCVideo) {
        boolean bl;
        int n8;
        long l8;
        Object object;
        int n9;
        Object object2;
        Object object3;
        int n10;
        c$b c$b = this;
        BaseViewHolder baseViewHolder2 = baseViewHolder;
        UGCVideo uGCVideo2 = uGCVideo;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(uGCVideo, "feedItem");
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = n10 = baseViewHolder.getBindingAdapterPosition();
        n10 = R$id.cover_image;
        Object object4 = (ShapeableImageView)baseViewHolder.getViewOrNull(n10);
        Object object5 = "";
        Object object6 = "getContext(...)";
        String string2 = null;
        if (object4 != null) {
            object3 = ej.f.a;
            object2 = ((View)object4).getContext();
            Intrinsics.g(object2, (String)object6);
            object3 = ((f$a)object3).m((Context)object2);
            object2 = uGCVideo.getCover();
            if (object2 != null) {
                object2 = ((Cover)object2).getUrl();
            } else {
                n9 = 0;
                object2 = null;
            }
            object3 = ((f$b)object3).g((String)object2);
            object2 = uGCVideo.getCover();
            if (object2 == null || (object2 = ((Cover)object2).getThumbnail()) == null) {
                object2 = object5;
            }
            ((f$b)object3).l((String)object2).d((ImageView)object4);
            object3 = new d(c$b, uGCVideo2, ref$IntRef);
            ((View)object4).setOnClickListener((View.OnClickListener)object3);
        }
        object4 = uGCVideo.getCorner();
        int n11 = 4;
        if (object4 == null) {
            n10 = R$id.languageTag;
            object4 = (CornerTextView)baseViewHolder2.getViewOrNull(n10);
            if (object4 != null) {
                ((View)object4).setVisibility(n11);
            }
        } else {
            n9 = R$id.languageTag;
            baseViewHolder2.setText(n9, (CharSequence)object4);
        }
        if ((object4 = (ShapeableImageView)baseViewHolder2.getViewOrNull(n10 = R$id.publisherAvatar)) != null) {
            object2 = ej.f.a;
            object = ((View)object4).getContext();
            Intrinsics.g(object, (String)object6);
            object6 = ((f$a)object2).m((Context)object);
            object2 = uGCVideo.getCreator();
            if (object2 != null) {
                object2 = ((UGCVideoCreator)object2).getAvatar();
            } else {
                n9 = 0;
                object2 = null;
            }
            object6 = ((f$b)object6).g((String)object2);
            object2 = uGCVideo.getCover();
            if (object2 != null && (object2 = ((Cover)object2).getThumbnail()) != null) {
                object5 = object2;
            }
            ((f$b)object6).l((String)object5).d((ImageView)object4);
            object5 = new e(c$b, uGCVideo2);
            ((View)object4).setOnClickListener((View.OnClickListener)object5);
        }
        if ((object4 = (ImageView)baseViewHolder2.getViewOrNull(n10 = R$id.trending_grid_type_icon)) != null) {
            UGCVideoTypeKt.i((ImageView)object4, uGCVideo2, null, n11, null);
        }
        n10 = R$id.trending_grid_time_text;
        object5 = uGCVideo.getDuration();
        if (object5 != null) {
            l8 = (Long)object5;
            n8 = (int)l8;
            object5 = n8;
        } else {
            n8 = 0;
            object5 = null;
        }
        object5 = TimeUtilKt.a((Integer)object5);
        baseViewHolder2.setText(n10, (CharSequence)object5);
        n10 = R$id.videoTitle;
        object5 = uGCVideo.getTitle();
        baseViewHolder2.setText(n10, (CharSequence)object5);
        n10 = R$id.videoTitle;
        object4 = (TextView)baseViewHolder2.getViewOrNull(n10);
        if (object4 != null) {
            object5 = new f(c$b, uGCVideo2, ref$IntRef);
            ((View)object4).setOnClickListener((View.OnClickListener)object5);
        }
        if ((object4 = (TextView)baseViewHolder2.getViewOrNull(n10 = R$id.videoInfo)) != null) {
            object5 = new g(c$b, uGCVideo2, ref$IntRef);
            ((View)object4).setOnClickListener((View.OnClickListener)object5);
        }
        if ((n10 = (int)(uGCVideo.isVerticalImmStyle() ? 1 : 0)) != 0) {
            object4 = Utils.a();
            n8 = com.transsion.baseui.R$string.ugc_video_shorts;
            object4 = ((Context)object4).getString(n8);
            object5 = uGCVideo.getWatchNum();
            object6 = this.k();
            object5 = com.transsion.baseui.util.j.c((String)object5, (Context)object6);
            object6 = "special_#shorts_icon";
            object4 = CollectionsKt.q(object6, object4, object5);
        } else {
            object4 = uGCVideo.getWatchNum();
            object5 = this.k();
            object4 = com.transsion.baseui.util.j.c((String)object4, (Context)object5);
            object5 = uGCVideo.getPublishTime();
            Intrinsics.e(object5);
            l8 = (Long)object5;
            object5 = TimeUtilKt.k(l8);
            object4 = CollectionsKt.q(object4, object5);
        }
        n8 = R$id.videoInfo;
        object6 = this.k();
        object4 = q.e((List)object4, (Context)object6);
        baseViewHolder2.setText(n8, (CharSequence)object4);
        object = new Ref$ObjectRef();
        n10 = R$id.likeText;
        ((Ref$ObjectRef)object).element = object4 = baseViewHolder2.getView(n10);
        n10 = R$id.likeLayout;
        Object object7 = object4 = baseViewHolder2.getView(n10);
        object7 = (LinearLayoutCompat)object4;
        object4 = uGCVideo.getInteractiveInfo();
        if (object4 != null) {
            object4 = ((UGCVideoInteractiveInfo)object4).getLikeNum();
        } else {
            n10 = 0;
            object4 = null;
        }
        object5 = lg.a.a;
        object6 = new StringBuilder();
        ((StringBuilder)object6).append("likeNumber\u7684\u6570\u91cf: ");
        ((StringBuilder)object6).append((String)object4);
        String string3 = ((StringBuilder)object6).toString();
        int n12 = 4;
        String string4 = "SubscriptionFeedAdapter";
        Object object8 = object5;
        a$a.f((a$a)object5, string4, string3, false, n12, null);
        object6 = uGCVideo.getInteractiveInfo();
        n11 = 0;
        object3 = null;
        if (object6 != null) {
            object6 = ((UGCVideoInteractiveInfo)object6).getHasLike();
            object2 = Boolean.TRUE;
            bl = Intrinsics.c(object6, object2);
        } else {
            bl = false;
            object6 = null;
        }
        object2 = (AppCompatTextView)((Ref$ObjectRef)object).element;
        c$b.P(bl, (AppCompatTextView)object2);
        object2 = new Ref$BooleanRef();
        ((Ref$BooleanRef)object2).element = bl;
        Serializable serializable = new StringBuilder();
        Object object9 = "like \u521d\u59cb\u72b6\u6001 ";
        serializable.append((String)object9);
        serializable.append(bl);
        string3 = serializable.toString();
        n12 = 4;
        string4 = "SubscriptionFeedAdapter";
        object8 = object5;
        a$a.f((a$a)object5, string4, string3, false, n12, null);
        object6 = new Ref$ObjectRef();
        if (object4 != null) {
            n10 = Integer.parseInt((String)object4);
            object4 = n10;
        } else {
            n10 = 0;
            object4 = null;
        }
        ((Ref$ObjectRef)object6).element = object4;
        if (object4 != null && (n10 = ((Number)object4).intValue()) < 0) {
            ((Ref$ObjectRef)object6).element = object4 = Integer.valueOf(0);
        }
        n10 = R$id.likeText;
        object5 = String.valueOf(((Ref$ObjectRef)object6).element);
        baseViewHolder2.setText(n10, (CharSequence)object5);
        object4 = object8;
        object5 = object2;
        object3 = baseViewHolder;
        object2 = this;
        serializable = uGCVideo;
        object9 = ref$IntRef;
        object8 = new h((Ref$BooleanRef)object5, (Ref$ObjectRef)object6, baseViewHolder, this, (Ref$ObjectRef)object, uGCVideo, ref$IntRef);
        ((View)object7).setOnClickListener((View.OnClickListener)object8);
        n10 = R$id.commentImg;
        object5 = uGCVideo.getInteractiveInfo();
        if (object5 != null) {
            string2 = ((UGCVideoInteractiveInfo)object5).getCommentNum();
        }
        baseViewHolder2.setText(n10, string2);
        n10 = R$id.commentLayout;
        object4 = (LinearLayoutCompat)baseViewHolder2.getView(n10);
        object5 = new i(c$b, uGCVideo2, ref$IntRef);
        ((View)object4).setOnClickListener((View.OnClickListener)object5);
        n10 = R$id.shareLayout;
        object4 = (LinearLayoutCompat)baseViewHolder2.getView(n10);
        object5 = new j(c$b, uGCVideo2);
        ((View)object4).setOnClickListener((View.OnClickListener)object5);
    }

    public final void O(a a9) {
        this.g = a9;
    }

    /*
     * WARNING - void declaration
     */
    public final void P(boolean bl, AppCompatTextView appCompatTextView) {
        void var1_4;
        void var2_5;
        String string2 = "imageLikes";
        Intrinsics.h(var2_5, string2);
        if (bl) {
            int n8 = R$drawable.base_ic_ugc_post_like_selected;
        } else {
            int n9 = R$drawable.base_ic_ugc_post_like;
        }
        Drawable drawable2 = androidx.core.content.b.getDrawable(this.k(), (int)var1_4);
        var2_5.setCompoundDrawablesWithIntrinsicBounds(drawable2, null, null, null);
    }

    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.item_feed;
    }
}

