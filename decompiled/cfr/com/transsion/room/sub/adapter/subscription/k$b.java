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
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.view.CornerTextView;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.R$string;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.j;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.room.R$id;
import com.transsion.room.R$layout;
import com.transsion.room.sub.adapter.subscription.a;
import com.transsion.room.sub.adapter.subscription.l;
import com.transsion.room.sub.adapter.subscription.m;
import com.transsion.room.sub.adapter.subscription.n;
import com.transsion.room.sub.adapter.subscription.o;
import com.transsion.room.sub.adapter.subscription.p;
import com.transsion.room.sub.adapter.subscription.q;
import com.transsion.room.sub.adapter.subscription.r;
import com.transsion.room.sub.bean.subscription.ItemTrending;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCreator;
import com.transsion.ugcvideodetail.api.bean.UGCVideoInteractiveInfo;
import com.transsion.wrapperad.R$color;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import lg.a$a;
import sj.b;
import uh.b$a;

public final class k$b
extends BaseItemProvider {
    private final b e;
    private final boolean f;
    private final String g;
    private a h;

    public k$b(b b9, boolean bl) {
        this.e = b9;
        this.f = bl;
        this.g = "/subscription/subscription";
    }

    public static /* synthetic */ void A(k$b k$b, ItemTrending itemTrending, View view) {
        k$b.J(k$b, itemTrending, view);
    }

    public static /* synthetic */ void B(k$b k$b, ItemTrending itemTrending, Ref$IntRef ref$IntRef, View view) {
        k$b.L(k$b, itemTrending, ref$IntRef, view);
    }

    public static /* synthetic */ void C(k$b k$b, ItemTrending itemTrending, View view) {
        k$b.K(k$b, itemTrending, view);
    }

    public static /* synthetic */ void D(k$b k$b, ItemTrending itemTrending, Ref$IntRef ref$IntRef, View view) {
        k$b.I(k$b, itemTrending, ref$IntRef, view);
    }

    public static /* synthetic */ void E(k$b k$b, ItemTrending itemTrending, Ref$IntRef ref$IntRef, View view) {
        k$b.G(k$b, itemTrending, ref$IntRef, view);
    }

    private static final void G(k$b object, ItemTrending itemTrending, Ref$IntRef ref$IntRef, View object2) {
        object2 = nh.m.a;
        boolean bl = ((nh.m)object2).e();
        if (!bl) {
            object = uh.b.a;
            int n8 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n8);
            return;
        }
        object2 = ((k$b)object).h;
        if (object2 != null) {
            UGCVideo uGCVideo = itemTrending.getContent().getVideo();
            object2.D(uGCVideo);
        }
        int n9 = ref$IntRef.element;
        super.N("item", itemTrending, n9);
    }

    private static final void H(Ref$BooleanRef object, Ref$ObjectRef object2, BaseViewHolder object3, k$b k$b, Ref$ObjectRef object4, ItemTrending itemTrending, Ref$IntRef ref$IntRef, View object5) {
        object5 = nh.m.a;
        int n8 = ((nh.m)object5).e() ? 1 : 0;
        if (n8 == 0) {
            object = uh.b.a;
            int n9 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n9);
            return;
        }
        n8 = ((Ref$BooleanRef)object).element;
        int n10 = 1;
        ((Ref$BooleanRef)object).element = n8 ^= n10;
        String string2 = null;
        if (n8 == n10) {
            object5 = (Integer)((Ref$ObjectRef)object2).element;
            if (object5 != null) {
                n8 = (Integer)object5 + n10;
                object5 = n8;
            } else {
                n8 = 0;
                object5 = null;
            }
            ((Ref$ObjectRef)object2).element = object5;
        } else {
            object5 = (Integer)((Ref$ObjectRef)object2).element;
            if (object5 != null) {
                n8 = (Integer)object5 - n10;
                object5 = n8;
            } else {
                n8 = 0;
                object5 = null;
            }
            ((Ref$ObjectRef)object2).element = object5;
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
        k$b.P(n11 != 0, (AppCompatTextView)object3);
        a$a a$a = lg.a.a;
        n11 = ((Ref$BooleanRef)object).element;
        object3 = new StringBuilder();
        object4 = "like \u70b9\u51fb\u540e\u72b6\u6001 ";
        ((StringBuilder)object3).append((String)object4);
        ((StringBuilder)object3).append(n11 != 0);
        String string3 = ((StringBuilder)object3).toString();
        int n12 = 4;
        String string4 = "SubscriptionFeedAdapter";
        a$a.f(a$a, string4, string3, false, n12, null);
        object2 = k$b.h;
        if (object2 != null) {
            boolean bl = ((Ref$BooleanRef)object).element;
            object3 = itemTrending.getContent().getVideo();
            if (object3 != null) {
                string2 = ((UGCVideo)object3).getUgcVideoId();
            }
            object3 = String.valueOf(string2);
            object2.u(bl, (String)object3);
        }
        n11 = ref$IntRef.element;
        k$b.N("like", itemTrending, n11);
    }

    private static final void I(k$b object, ItemTrending itemTrending, Ref$IntRef ref$IntRef, View object2) {
        object2 = nh.m.a;
        boolean bl = ((nh.m)object2).e();
        if (!bl) {
            object = uh.b.a;
            int n8 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n8);
            return;
        }
        object2 = ((k$b)object).h;
        if (object2 != null) {
            UGCVideo uGCVideo = itemTrending.getContent().getVideo();
            object2.r(uGCVideo);
        }
        int n9 = ref$IntRef.element;
        super.N("comment", itemTrending, n9);
    }

    private static final void J(k$b object, ItemTrending object2, View object3) {
        object3 = nh.m.a;
        boolean bl = ((nh.m)object3).e();
        if (!bl) {
            object = uh.b.a;
            int n8 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n8);
            return;
        }
        object = ((k$b)object).h;
        if (object != null) {
            object3 = ((ItemTrending)object2).getContent().getVideo();
            String string2 = null;
            if (object3 != null) {
                object3 = ((UGCVideo)object3).getUgcVideoId();
            } else {
                bl = false;
                object3 = null;
            }
            object2 = ((ItemTrending)object2).getContent().getVideo();
            if (object2 != null) {
                string2 = ((UGCVideo)object2).getTitle();
            }
            object.H((String)object3, string2);
        }
    }

    private static final void K(k$b object, ItemTrending object2, View object3) {
        object3 = nh.m.a;
        boolean bl = ((nh.m)object3).e();
        if (!bl) {
            object = uh.b.a;
            int n8 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n8);
            return;
        }
        object = ((k$b)object).h;
        if (object != null) {
            if ((object2 = ((ItemTrending)object2).getContent().getVideo()) != null && (object2 = ((UGCVideo)object2).getCreator()) != null) {
                object2 = ((UGCVideoCreator)object2).getUid();
            } else {
                boolean bl2 = false;
                object2 = null;
            }
            object.b((String)object2);
        }
    }

    private static final void L(k$b object, ItemTrending itemTrending, Ref$IntRef ref$IntRef, View object2) {
        object2 = nh.m.a;
        boolean bl = ((nh.m)object2).e();
        if (!bl) {
            object = uh.b.a;
            int n8 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n8);
            return;
        }
        object2 = ((k$b)object).h;
        if (object2 != null) {
            UGCVideo uGCVideo = itemTrending.getContent().getVideo();
            object2.D(uGCVideo);
        }
        int n9 = ref$IntRef.element;
        super.N("item", itemTrending, n9);
    }

    private static final void M(k$b object, ItemTrending itemTrending, Ref$IntRef ref$IntRef, View object2) {
        object2 = nh.m.a;
        boolean bl = ((nh.m)object2).e();
        if (!bl) {
            object = uh.b.a;
            int n8 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n8);
            return;
        }
        object2 = ((k$b)object).h;
        if (object2 != null) {
            UGCVideo uGCVideo = itemTrending.getContent().getVideo();
            object2.D(uGCVideo);
        }
        int n9 = ref$IntRef.element;
        super.N("item", itemTrending, n9);
    }

    private final void N(String object, ItemTrending object2, int n8) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        hashMap.put("module_name", object);
        object = ((ItemTrending)object2).getContent().getVideo();
        String string2 = null;
        object = object != null ? ((UGCVideo)object).getOps() : null;
        object = String.valueOf(object);
        String string3 = "ops";
        hashMap.put(string3, object);
        object = ((ItemTrending)object2).getContent().getVideo();
        object = object != null ? ((UGCVideo)object).getUgcVideoId() : null;
        object = String.valueOf(object);
        string3 = "content_id";
        hashMap.put(string3, object);
        String string4 = String.valueOf(n8);
        hashMap.put("position", string4);
        object = ((ItemTrending)object2).getContent().getVideo();
        if (object != null) {
            string2 = ((UGCVideo)object).getSubjectId();
        }
        object = String.valueOf(string2);
        hashMap.put("refer_subject_id", object);
        hashMap.put("content_type", "ugc_video");
        object = com.transsion.baselib.helper.a.a;
        object2 = this.g;
        ((com.transsion.baselib.helper.a)object).b((String)object2, hashMap);
    }

    public static /* synthetic */ void y(Ref$BooleanRef ref$BooleanRef, Ref$ObjectRef ref$ObjectRef, BaseViewHolder baseViewHolder, k$b k$b, Ref$ObjectRef ref$ObjectRef2, ItemTrending itemTrending, Ref$IntRef ref$IntRef, View view) {
        k$b.H(ref$BooleanRef, ref$ObjectRef, baseViewHolder, k$b, ref$ObjectRef2, itemTrending, ref$IntRef, view);
    }

    public static /* synthetic */ void z(k$b k$b, ItemTrending itemTrending, Ref$IntRef ref$IntRef, View view) {
        k$b.M(k$b, itemTrending, ref$IntRef, view);
    }

    /*
     * WARNING - void declaration
     */
    public void F(BaseViewHolder baseViewHolder, ItemTrending itemTrending) {
        void var13_19;
        Object object;
        Object object2;
        Object object3;
        int n8;
        k$b k$b = this;
        BaseViewHolder baseViewHolder2 = baseViewHolder;
        ItemTrending itemTrending2 = itemTrending;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(itemTrending, "feedItem");
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = n8 = baseViewHolder.getBindingAdapterPosition();
        n8 = R$id.cover_image;
        Object object4 = (ShapeableImageView)baseViewHolder.getViewOrNull(n8);
        Object object5 = "getContext(...)";
        String string2 = null;
        if (object4 != null) {
            object3 = ej.f.a;
            object2 = ((View)object4).getContext();
            Intrinsics.g(object2, (String)object5);
            object3 = ((f$a)object3).m((Context)object2);
            object2 = itemTrending.getContent().getVideo();
            if (object2 != null && (object2 = ((UGCVideo)object2).getCover()) != null) {
                object2 = ((Cover)object2).getUrl();
            } else {
                boolean bl = false;
                object2 = null;
            }
            object3 = ((f$b)object3).g((String)object2);
            object2 = itemTrending.getContent().getVideo();
            if (object2 == null || (object2 = ((UGCVideo)object2).getCover()) == null || (object2 = ((Cover)object2).getThumbnail()) == null) {
                object2 = "";
            }
            ((f$b)object3).l((String)object2).d((ImageView)object4);
            object3 = new l(k$b, itemTrending2, ref$IntRef);
            ((View)object4).setOnClickListener((View.OnClickListener)object3);
        }
        if ((object4 = itemTrending.getContent().getVideo()) != null) {
            object4 = ((UGCVideo)object4).getCorner();
        } else {
            n8 = 0;
            object4 = null;
        }
        int n9 = 4;
        if (object4 == null) {
            n8 = R$id.languageTag;
            object4 = (CornerTextView)baseViewHolder2.getViewOrNull(n8);
            if (object4 != null) {
                ((View)object4).setVisibility(n9);
            }
        } else {
            int n10 = R$id.languageTag;
            baseViewHolder2.setText(n10, (CharSequence)object4);
        }
        if ((object4 = (ShapeableImageView)baseViewHolder2.getViewOrNull(n8 = R$id.publisherAvatar)) != null) {
            object2 = ej.f.a;
            object = ((View)object4).getContext();
            Intrinsics.g(object, (String)object5);
            object5 = ((f$a)object2).m((Context)object);
            object2 = itemTrending.getContent().getVideo();
            if (object2 != null && (object2 = ((UGCVideo)object2).getCreator()) != null) {
                object2 = ((UGCVideoCreator)object2).getAvatar();
            } else {
                boolean bl = false;
                object2 = null;
            }
            object5 = ((f$b)object5).g((String)object2);
            int n11 = R$color.white_20;
            ((f$b)object5).i(n11).d((ImageView)object4);
            object5 = new m(k$b, itemTrending2);
            ((View)object4).setOnClickListener((View.OnClickListener)object5);
        }
        object4 = itemTrending.getContent().getVideo();
        int n12 = R$id.trending_grid_type_icon;
        object5 = (ImageView)baseViewHolder2.getViewOrNull(n12);
        if (object5 != null && object4 != null) {
            UGCVideoTypeKt.i((ImageView)object5, (UGCVideo)object4, null, n9, null);
        }
        n8 = R$id.trending_grid_time_text;
        object5 = itemTrending.getContent().getVideo();
        if (object5 != null && (object5 = ((UGCVideo)object5).getDuration()) != null) {
            long l8 = (Long)object5;
            n12 = (int)l8;
            object5 = n12;
        } else {
            n12 = 0;
            object5 = null;
        }
        object5 = TimeUtilKt.a((Integer)object5);
        baseViewHolder2.setText(n8, (CharSequence)object5);
        n8 = R$id.videoTitle;
        object5 = itemTrending.getContent().getVideo();
        if (object5 != null) {
            object5 = ((UGCVideo)object5).getTitle();
        } else {
            n12 = 0;
            object5 = null;
        }
        baseViewHolder2.setText(n8, (CharSequence)object5);
        n8 = R$id.videoTitle;
        object4 = (TextView)baseViewHolder2.getViewOrNull(n8);
        if (object4 != null) {
            object5 = new n(k$b, itemTrending2, ref$IntRef);
            ((View)object4).setOnClickListener((View.OnClickListener)object5);
        }
        if ((object4 = (TextView)baseViewHolder2.getViewOrNull(n8 = R$id.videoInfo)) != null) {
            object5 = new o(k$b, itemTrending2, ref$IntRef);
            ((View)object4).setOnClickListener((View.OnClickListener)object5);
        }
        object4 = itemTrending.getContent().getVideo();
        n12 = 0;
        object5 = null;
        if (object4 != null) {
            n8 = ((UGCVideo)object4).isVerticalImmStyle() ? 1 : 0;
        } else {
            n8 = 0;
            object4 = null;
        }
        if (n8 != 0) {
            object4 = Utils.a();
            n9 = R$string.ugc_video_shorts;
            object4 = ((Context)object4).getString(n9);
            object3 = itemTrending.getContent().getVideo();
            if (object3 != null) {
                object3 = ((UGCVideo)object3).getWatchNum();
            } else {
                n9 = 0;
                object3 = null;
            }
            object2 = this.k();
            object3 = j.c((String)object3, (Context)object2);
            object2 = "special_#shorts_icon";
            object4 = CollectionsKt.q(object2, object4, object3);
        } else {
            object4 = itemTrending.getContent().getVideo();
            if (object4 != null) {
                object4 = ((UGCVideo)object4).getWatchNum();
            } else {
                n8 = 0;
                object4 = null;
            }
            object3 = this.k();
            object4 = j.c((String)object4, (Context)object3);
            object3 = itemTrending.getContent().getVideo();
            if (object3 != null) {
                object3 = ((UGCVideo)object3).getPublishTime();
            } else {
                n9 = 0;
                object3 = null;
            }
            Intrinsics.e(object3);
            long l9 = (Long)object3;
            object3 = TimeUtilKt.k(l9);
            object4 = CollectionsKt.q(object4, object3);
        }
        n9 = R$id.videoInfo;
        object2 = this.k();
        object4 = com.transsion.baseui.util.q.e((List)object4, (Context)object2);
        baseViewHolder2.setText(n9, (CharSequence)object4);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        n8 = R$id.likeText;
        ref$ObjectRef.element = object4 = baseViewHolder2.getView(n8);
        object4 = itemTrending.getContent().getVideo();
        if (object4 != null && (object4 = ((UGCVideo)object4).getInteractiveInfo()) != null) {
            object4 = ((UGCVideoInteractiveInfo)object4).getLikeNum();
        } else {
            n8 = 0;
            object4 = null;
        }
        object3 = lg.a.a;
        object2 = new StringBuilder();
        object = "likeNumber\u7684\u6570\u91cf: ";
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append((String)object4);
        String string3 = ((StringBuilder)object2).toString();
        int n13 = 4;
        Object object6 = "SubscriptionFeedAdapter";
        Object object7 = object3;
        a$a.f((a$a)object3, (String)object6, string3, false, n13, null);
        object2 = itemTrending.getContent().getVideo();
        if (object2 != null && (object2 = ((UGCVideo)object2).getInteractiveInfo()) != null) {
            object2 = ((UGCVideoInteractiveInfo)object2).getHasLike();
            object = Boolean.TRUE;
            boolean bl = Intrinsics.c(object2, object);
        } else {
            boolean bl = false;
            object2 = null;
        }
        object = (AppCompatTextView)ref$ObjectRef.element;
        k$b.P((boolean)var13_19, (AppCompatTextView)object);
        object = new Ref$BooleanRef();
        ((Ref$BooleanRef)object).element = var13_19;
        Object object8 = new StringBuilder();
        Object object9 = "like \u521d\u59cb\u72b6\u6001 ";
        ((StringBuilder)object8).append((String)object9);
        ((StringBuilder)object8).append((boolean)var13_19);
        string3 = ((StringBuilder)object8).toString();
        n13 = 4;
        object6 = "SubscriptionFeedAdapter";
        object7 = object3;
        a$a.f((a$a)object3, (String)object6, string3, false, n13, null);
        object3 = new Ref$ObjectRef();
        if (object4 != null) {
            n8 = Integer.parseInt((String)object4);
            object4 = n8;
        } else {
            n8 = 0;
            object4 = null;
        }
        ((Ref$ObjectRef)object3).element = object4;
        if (object4 != null && (n8 = ((Number)object4).intValue()) < 0) {
            ((Ref$ObjectRef)object3).element = object4 = Integer.valueOf(0);
        }
        n8 = R$id.likeText;
        object5 = String.valueOf(((Ref$ObjectRef)object3).element);
        baseViewHolder2.setText(n8, (CharSequence)object5);
        object7 = object4 = ref$ObjectRef.element;
        object7 = (AppCompatTextView)object4;
        object4 = object6;
        object5 = object;
        object2 = baseViewHolder;
        object = this;
        object8 = itemTrending;
        object9 = ref$IntRef;
        object6 = new p((Ref$BooleanRef)object5, (Ref$ObjectRef)object3, baseViewHolder, this, ref$ObjectRef, itemTrending, ref$IntRef);
        ((View)object7).setOnClickListener((View.OnClickListener)object6);
        n8 = R$id.commentImg;
        object5 = itemTrending.getContent().getVideo();
        if (object5 != null && (object5 = ((UGCVideo)object5).getInteractiveInfo()) != null) {
            string2 = ((UGCVideoInteractiveInfo)object5).getCommentNum();
        }
        baseViewHolder2.setText(n8, string2);
        n8 = R$id.commentImg;
        object4 = (AppCompatTextView)baseViewHolder2.getView(n8);
        object5 = new q(k$b, itemTrending2, ref$IntRef);
        ((View)object4).setOnClickListener((View.OnClickListener)object5);
        n8 = R$id.shareImg;
        object4 = (AppCompatTextView)baseViewHolder2.getView(n8);
        object5 = new r(k$b, itemTrending2);
        ((View)object4).setOnClickListener((View.OnClickListener)object5);
    }

    public final void O(a a9) {
        this.h = a9;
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

