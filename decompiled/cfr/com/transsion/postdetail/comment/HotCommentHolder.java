/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.baseui.util.l;
import com.transsion.baseui.widget.i;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.ninegridview.preview.GifImagePreviewActivity;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.comment.b0;
import com.transsion.postdetail.comment.c0;
import com.transsion.postdetail.comment.d0;
import com.transsion.postdetail.comment.e0;
import com.transsion.postdetail.comment.f0;
import com.transsion.postdetail.comment.g0;
import com.transsion.postdetail.comment.h0;
import com.transsion.postdetail.comment.t;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import ej.f;
import ej.f$a;
import ej.f$b;
import in.b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import n6.a;
import nh.m;
import uh.b$a;

public final class HotCommentHolder
extends BaseViewHolder
implements h0 {
    private ImageView a;
    private TextView b;
    private AppCompatTextView c;
    private ImageView d;
    private View e;
    private TextView f;
    private TextView g;
    private View h;
    private ShapeableImageView i;

    public HotCommentHolder(View view) {
        Intrinsics.h(view, "view");
        super(view);
        int bl = R$id.item_comment_user_avatar;
        Object object = (ImageView)view.findViewById(bl);
        this.a = object;
        int n8 = R$id.item_comment_user_name;
        object = (TextView)view.findViewById(n8);
        this.b = object;
        int n9 = R$id.item_comment_content;
        object = (AppCompatTextView)view.findViewById(n9);
        this.c = object;
        int n10 = R$id.item_comment_like_icon;
        object = (ImageView)view.findViewById(n10);
        this.d = object;
        int n11 = R$id.item_comment_like_count;
        object = (TextView)view.findViewById(n11);
        this.f = object;
        int n12 = R$id.item_comment_data;
        object = (TextView)view.findViewById(n12);
        this.g = object;
        int n13 = R$id.item_comment_reply;
        object = view.findViewById(n13);
        this.h = object;
        int n14 = R$id.item_comment_like_click_bg;
        object = view.findViewById(n14);
        this.e = object;
        int n15 = R$id.comment_cover;
        view = (ShapeableImageView)view.findViewById(n15);
        this.i = view;
        view = this.a;
        if (view != null) {
            boolean bl2 = true;
            view.setClipToOutline(bl2);
            int n16 = a0.a(16.0f);
            float f9 = n16;
            object = new i(f9);
            view.setOutlineProvider((ViewOutlineProvider)object);
        }
    }

    public static /* synthetic */ void f(g0 g02, a a9, View view) {
        HotCommentHolder.n(g02, a9, view);
    }

    public static /* synthetic */ boolean g(g0 g02, a a9, View view) {
        return HotCommentHolder.o(g02, a9, view);
    }

    public static /* synthetic */ void h(a a9, HotCommentHolder hotCommentHolder, View view) {
        HotCommentHolder.k(a9, hotCommentHolder, view);
    }

    public static /* synthetic */ void i(g0 g02, a a9, View view) {
        HotCommentHolder.l(g02, a9, view);
    }

    public static /* synthetic */ void j(HotCommentHolder hotCommentHolder, a a9, g0 g02, View view) {
        HotCommentHolder.m(hotCommentHolder, a9, g02, view);
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final void k(a a9, HotCommentHolder hotCommentHolder, View view) {
        HotCommentHolder hotCommentHolder2 = hotCommentHolder;
        ArrayList<Image> arrayList = new ArrayList<Image>();
        Object object = a9;
        object = ((CommentBean)a9).getImageList();
        if (object != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                Image image;
                Object object2 = (Cover)object.next();
                Image image2 = image;
                int n8 = 16383;
                Image image3 = image;
                image = null;
                image2(null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, 0, 0, n8, null);
                if (object2 != null) {
                    object2 = ((Cover)object2).getUrl();
                } else {
                    bl = false;
                    object2 = null;
                }
                image2 = image3;
                image3.setUrl((String)object2);
                arrayList.add(image3);
            }
        }
        object = hotCommentHolder2.itemView.getContext();
        Intrinsics.g(object, "getContext(...)");
        hotCommentHolder2.p((Context)object, 1, arrayList);
    }

    private static final void l(g0 g02, a a9, View view) {
        if (g02 != null) {
            a9 = (CommentBean)a9;
            g02.Q((CommentBean)a9);
        }
    }

    private static final void m(HotCommentHolder object, a a9, g0 g02, View object2) {
        int n8;
        Object object3;
        Object object4;
        object2 = m.a;
        boolean bl = ((m)object2).e();
        if (!bl) {
            object = uh.b.a;
            int n10 = R$string.base_net_err;
            ((b$a)object).d(n10);
            return;
        }
        object2 = ((HotCommentHolder)object).d;
        if (object2 != null) {
            boolean n9 = ((View)object2).isEnabled();
            if (n9) {
                boolean bl2 = false;
                object4 = null;
                ((View)object2).setEnabled(false);
                object2 = ((HotCommentHolder)object).f;
                if (object2 != null) {
                    ((TextView)object2).setEnabled(false);
                }
                object2 = a9;
                object2 = (CommentBean)a9;
                object4 = Boolean.FALSE;
                ((CommentBean)object2).setLikeStatu((Boolean)object4);
                int n10 = ((CommentBean)object2).getLikeCnt();
                if (n10 > 0) {
                    int n11 = ((CommentBean)object2).getLikeCnt() + -1;
                    ((CommentBean)object2).setLikeCnt(n11);
                }
            } else {
                int n12 = 1;
                ((View)object2).setEnabled(n12 != 0);
                object2 = ((HotCommentHolder)object).f;
                if (object2 != null) {
                    ((TextView)object2).setEnabled(n12 != 0);
                }
                object2 = a9;
                object2 = (CommentBean)a9;
                object3 = Boolean.TRUE;
                ((CommentBean)object2).setLikeStatu((Boolean)object3);
                n8 = ((CommentBean)object2).getLikeCnt() + n12;
                ((CommentBean)object2).setLikeCnt(n8);
            }
        }
        object2 = ((HotCommentHolder)object).f;
        a9 = (CommentBean)a9;
        int n13 = ((CommentBean)a9).getLikeCnt();
        super.q((TextView)object2, n13);
        object2 = ((CommentBean)a9).getLikeStatu();
        Intrinsics.e(object2);
        bl = (Boolean)object2;
        object4 = ((CommentBean)a9).getCommentId();
        n8 = ((CommentBean)a9).getLikeCnt();
        object = new b(bl, (String)object4, n8);
        object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object4 = b.class.getName();
        object3 = "getName(...)";
        Intrinsics.g(object4, (String)object3);
        long l8 = 0L;
        ((FlowEventBus)object2).postEvent((String)object4, object, l8);
        if (g02 != null) {
            g02.z((CommentBean)a9);
        }
    }

    private static final void n(g0 g02, a a9, View view) {
        if (g02 != null) {
            a9 = (CommentBean)a9;
            g02.G((CommentBean)a9);
        }
    }

    private static final boolean o(g0 g02, a a9, View view) {
        if (g02 != null) {
            a9 = (CommentBean)a9;
            g02.P((CommentBean)a9);
        }
        return true;
    }

    private final void p(Context context, int n8, List object) {
        Intent intent = new Intent(context, GifImagePreviewActivity.class);
        Intrinsics.f(object, "null cannot be cast to non-null type java.io.Serializable");
        object = (Serializable)object;
        intent.putExtra("image_list", (Serializable)object);
        intent.putExtra("CURRENT_ITEM", n8);
        context.startActivity(intent);
    }

    private final void q(TextView textView, int n8) {
        if (textView != null) {
            String string2;
            if (n8 > 0) {
                t t8 = t.a;
                string2 = t8.a(n8);
            } else {
                string2 = "";
            }
            textView.setText(string2);
        }
    }

    public void d(int n8, a a9, g0 object) {
        n8 = a9 instanceof CommentBean;
        if (n8 != 0) {
            int n9;
            int n10;
            int n11;
            int n12;
            Object object2;
            Object object3;
            Object object4 = a9;
            object4 = (CommentBean)a9;
            Object object5 = this.a;
            Object object6 = "";
            String string2 = "getContext(...)";
            if (object5 != null) {
                object3 = ej.f.a;
                object2 = ((View)object5).getContext();
                Intrinsics.g(object2, string2);
                object3 = ((f$a)object3).m((Context)object2);
                object2 = ((CommentBean)object4).getAvatarUrl();
                if (object2 == null) {
                    object2 = object6;
                }
                ((f$b)object3).g((String)object2).d((ImageView)object5);
                object3 = new b0((g0)object, a9);
                ((View)object5).setOnClickListener((View.OnClickListener)object3);
            }
            object5 = ((CommentBean)object4).getImageList();
            boolean bl = false;
            object3 = null;
            if (object5 != null && (n12 = (n11 = (object5 = (Collection)object5).isEmpty()) ^ (n10 = 1)) == n10) {
                object5 = this.i;
                if (object5 != null) {
                    ((View)object5).setVisibility(0);
                    object2 = ej.f.a;
                    Object object7 = ((View)object5).getContext();
                    Intrinsics.g(object7, string2);
                    object2 = ((f$a)object2).m((Context)object7);
                    object7 = ((CommentBean)object4).getImageList();
                    Intrinsics.e(object7);
                    object7 = (Cover)object7.get(0);
                    if (object7 == null || (object7 = ((Cover)object7).getUrl()) == null) {
                        object7 = object6;
                    }
                    object2 = ((f$b)object2).g((String)object7);
                    ((f$b)object2).d((ImageView)object5);
                }
            } else {
                object5 = this.i;
                if (object5 != null) {
                    n10 = 8;
                    ((View)object5).setVisibility(n10);
                }
            }
            if ((object5 = this.b) != null) {
                object2 = ((CommentBean)object4).getNickName();
                if (object2 != null) {
                    object6 = object2;
                }
                ((TextView)object5).setText((CharSequence)object6);
            }
            if ((object5 = this.c) != null) {
                object6 = ((CommentBean)object4).getContent();
                n10 = 0;
                object2 = null;
                l.e((TextView)object5, (CharSequence)object6, null);
            }
            if ((object5 = this.d) != null) {
                object6 = ((CommentBean)object4).getLikeStatu();
                if (object6 != null) {
                    n9 = ((Boolean)object6).booleanValue();
                } else {
                    n9 = 0;
                    object6 = null;
                }
                ((View)object5).setEnabled(n9 != 0);
            }
            if ((object5 = this.f) != null) {
                object6 = ((CommentBean)object4).getLikeStatu();
                if (object6 != null) {
                    bl = (Boolean)object6;
                }
                ((TextView)object5).setEnabled(bl);
            }
            object5 = this.f;
            n9 = ((CommentBean)object4).getLikeCnt();
            this.q((TextView)object5, n9);
            object5 = this.g;
            if (object5 != null) {
                object6 = t.a;
                object3 = this.itemView.getContext();
                Intrinsics.g(object3, string2);
                object4 = ((CommentBean)object4).getCreatedAt();
                long l8 = object4 != null ? (Long)object4 : 0L;
                object4 = ((t)object6).c((Context)object3, l8);
                ((TextView)object5).setText((CharSequence)object4);
            }
            if ((object4 = this.e) != null) {
                object5 = new c0(this, a9, (g0)object);
                ((View)object4).setOnClickListener((View.OnClickListener)object5);
            }
            object4 = this.itemView;
            object5 = new d0((g0)object, a9);
            ((View)object4).setOnClickListener((View.OnClickListener)object5);
            object4 = this.itemView;
            object5 = new e0((g0)object, a9);
            ((View)object4).setOnLongClickListener((View.OnLongClickListener)object5);
            object4 = this.i;
            if (object4 != null) {
                object = new f0(a9, this);
                ((View)object4).setOnClickListener((View.OnClickListener)object);
            }
        }
    }
}

