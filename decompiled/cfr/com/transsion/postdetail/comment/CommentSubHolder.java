/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.util.l;
import com.transsion.baseui.widget.i;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.ninegridview.preview.GifImagePreviewActivity;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.comment.g0;
import com.transsion.postdetail.comment.h0;
import com.transsion.postdetail.comment.t;
import com.transsion.postdetail.comment.v;
import com.transsion.postdetail.comment.w;
import com.transsion.postdetail.comment.x;
import com.transsion.postdetail.comment.y;
import com.transsion.postdetail.comment.z;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n6.a;
import nh.m;
import uh.b;
import uh.b$a;

public final class CommentSubHolder
extends BaseViewHolder
implements h0 {
    private ImageView a;
    private TextView b;
    private TextView c;
    private ImageView d;
    private View e;
    private View f;
    private TextView g;
    private TextView h;
    private TextView i;
    private View j;
    private ShapeableImageView k;

    public CommentSubHolder(View view) {
        Intrinsics.h(view, "view");
        super(view);
        int bl = R$id.item_comment_sub_user_avatar;
        Object object = (ImageView)view.findViewById(bl);
        this.a = object;
        int n8 = R$id.item_comment_sub_user_name;
        object = (TextView)view.findViewById(n8);
        this.b = object;
        int n9 = R$id.item_comment_sub_content;
        object = (TextView)view.findViewById(n9);
        this.c = object;
        int n10 = R$id.item_comment_sub_like_icon;
        object = (ImageView)view.findViewById(n10);
        this.d = object;
        int n11 = R$id.item_comment_sub_like_count;
        object = (TextView)view.findViewById(n11);
        this.h = object;
        int n12 = R$id.item_comment_sub_data;
        object = (TextView)view.findViewById(n12);
        this.i = object;
        int n13 = R$id.item_comment_sub_reply;
        object = view.findViewById(n13);
        this.j = object;
        int n14 = R$id.iv_comment_reply;
        object = view.findViewById(n14);
        this.f = object;
        int n15 = R$id.tv_comment_sub_reply_user_name;
        object = (TextView)view.findViewById(n15);
        this.g = object;
        int n16 = R$id.item_comment_sub_like_click_bg;
        object = view.findViewById(n16);
        this.e = object;
        int n17 = R$id.sub_comment_cover;
        view = (ShapeableImageView)view.findViewById(n17);
        this.k = view;
        view = this.a;
        if (view != null) {
            boolean bl2 = true;
            view.setClipToOutline(bl2);
            int n18 = a0.a(10.0f);
            float f9 = n18;
            object = new i(f9);
            view.setOutlineProvider((ViewOutlineProvider)object);
        }
    }

    public static /* synthetic */ void f(g0 g02, a a9, View view) {
        CommentSubHolder.m(g02, a9, view);
    }

    public static /* synthetic */ void g(CommentSubHolder commentSubHolder, g0 g02, a a9, View view) {
        CommentSubHolder.n(commentSubHolder, g02, a9, view);
    }

    public static /* synthetic */ boolean h(g0 g02, a a9, View view) {
        return CommentSubHolder.p(g02, a9, view);
    }

    public static /* synthetic */ void i(g0 g02, a a9, View view) {
        CommentSubHolder.o(g02, a9, view);
    }

    public static /* synthetic */ void j(a a9, CommentSubHolder commentSubHolder, View view) {
        CommentSubHolder.l(a9, commentSubHolder, view);
    }

    private final SpannableString k(String object, String string2) {
        int n8 = 6;
        int n9 = 0;
        Resources resources = null;
        int n10 = 0;
        CharSequence charSequence = string2;
        int n11 = StringsKt.o0((CharSequence)object, string2, 0, false, n8, null);
        charSequence = new SpannableString((CharSequence)object);
        if (n11 >= 0) {
            resources = ((Context)Utils.a()).getResources();
            n10 = R$color.white_60;
            n9 = resources.getColor(n10);
            object = new ForegroundColorSpan(n9);
            int n12 = string2.length() + n11;
            n9 = 33;
            ((SpannableString)charSequence).setSpan(object, n11, n12, n9);
        }
        return charSequence;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final void l(a a9, CommentSubHolder commentSubHolder, View view) {
        CommentSubHolder commentSubHolder2 = commentSubHolder;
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
        object = commentSubHolder2.itemView.getContext();
        Intrinsics.g(object, "getContext(...)");
        commentSubHolder2.q((Context)object, 1, arrayList);
    }

    private static final void m(g0 g02, a a9, View view) {
        if (g02 != null) {
            a9 = (CommentBean)a9;
            g02.Q((CommentBean)a9);
        }
    }

    private static final void n(CommentSubHolder object, g0 g02, a a9, View object2) {
        object2 = m.a;
        boolean bl = ((m)object2).e();
        if (!bl) {
            object = uh.b.a;
            int n8 = R$string.base_net_err;
            ((b$a)object).d(n8);
            return;
        }
        object2 = ((CommentSubHolder)object).d;
        if (object2 != null) {
            Object object3;
            int n9 = ((View)object2).isEnabled() ? 1 : 0;
            if (n9 != 0) {
                n9 = 0;
                object3 = null;
                ((View)object2).setEnabled(false);
                object2 = ((CommentSubHolder)object).h;
                if (object2 != null) {
                    ((TextView)object2).setEnabled(false);
                }
                object2 = a9;
                object2 = (CommentBean)a9;
                object3 = Boolean.FALSE;
                ((CommentBean)object2).setLikeStatu((Boolean)object3);
                n9 = ((CommentBean)object2).getLikeCnt();
                if (n9 > 0) {
                    n9 = ((CommentBean)object2).getLikeCnt() + -1;
                    ((CommentBean)object2).setLikeCnt(n9);
                }
            } else {
                n9 = 1;
                ((View)object2).setEnabled(n9 != 0);
                object2 = a9;
                object2 = (CommentBean)a9;
                Boolean bl2 = Boolean.TRUE;
                ((CommentBean)object2).setLikeStatu(bl2);
                int n10 = ((CommentBean)object2).getLikeCnt() + n9;
                ((CommentBean)object2).setLikeCnt(n10);
                object2 = ((CommentSubHolder)object).h;
                if (object2 != null) {
                    ((TextView)object2).setEnabled(n9 != 0);
                }
            }
            object2 = ((CommentSubHolder)object).h;
            object3 = a9;
            object3 = (CommentBean)a9;
            n9 = ((CommentBean)object3).getLikeCnt();
            super.r((TextView)object2, n9);
        }
        if (g02 != null) {
            a9 = (CommentBean)a9;
            g02.z((CommentBean)a9);
        }
    }

    private static final void o(g0 g02, a a9, View view) {
        if (g02 != null) {
            a9 = (CommentBean)a9;
            g02.G((CommentBean)a9);
        }
    }

    private static final boolean p(g0 g02, a a9, View view) {
        if (g02 != null) {
            a9 = (CommentBean)a9;
            g02.P((CommentBean)a9);
        }
        return true;
    }

    private final void q(Context context, int n8, List object) {
        Intent intent = new Intent(context, GifImagePreviewActivity.class);
        Intrinsics.f(object, "null cannot be cast to non-null type java.io.Serializable");
        object = (Serializable)object;
        intent.putExtra("image_list", (Serializable)object);
        intent.putExtra("CURRENT_ITEM", n8);
        context.startActivity(intent);
    }

    private final void r(TextView textView, int n8) {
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
            Object object2;
            int n9;
            int n10;
            int n11;
            Object object3;
            Object object4;
            Object object5 = a9;
            object5 = (CommentBean)a9;
            Object object6 = this.a;
            String string2 = "getContext(...)";
            Object object7 = "";
            if (object6 != null) {
                object4 = ej.f.a;
                object3 = ((View)object6).getContext();
                Intrinsics.g(object3, string2);
                object4 = ((f$a)object4).m((Context)object3);
                object3 = ((CommentBean)object5).getAvatarUrl();
                if (object3 == null) {
                    object3 = object7;
                }
                ((f$b)object4).g((String)object3).d((ImageView)object6);
                object4 = new v((g0)object, a9);
                ((View)object6).setOnClickListener((View.OnClickListener)object4);
            }
            object6 = ((CommentBean)object5).getImageList();
            boolean bl = false;
            object4 = null;
            if (object6 != null && (n11 = (n10 = (object6 = (Collection)object6).isEmpty()) ^ (n9 = 1)) == n9) {
                object6 = this.k;
                if (object6 != null) {
                    ((View)object6).setVisibility(0);
                    object3 = ej.f.a;
                    object2 = ((View)object6).getContext();
                    Intrinsics.g(object2, string2);
                    object3 = ((f$a)object3).m((Context)object2);
                    object2 = ((CommentBean)object5).getImageList();
                    Intrinsics.e(object2);
                    object2 = (Cover)object2.get(0);
                    if (object2 == null || (object2 = ((Cover)object2).getUrl()) == null) {
                        object2 = object7;
                    }
                    object3 = ((f$b)object3).g((String)object2);
                    ((f$b)object3).d((ImageView)object6);
                }
            } else {
                object6 = this.k;
                if (object6 != null) {
                    n9 = 8;
                    ((View)object6).setVisibility(n9);
                }
            }
            if ((object6 = this.b) != null) {
                object3 = ((CommentBean)object5).getNickName();
                if (object3 == null) {
                    object3 = object7;
                }
                ((TextView)object6).setText((CharSequence)object3);
            }
            if ((object6 = this.c) != null) {
                object3 = ((CommentBean)object5).getContent();
                int n12 = 0;
                object2 = null;
                l.e((TextView)object6, (CharSequence)object3, null);
                object3 = ((CommentBean)object5).getRootCommentId();
                if (object3 != null && (n9 = (int)(Intrinsics.c(object3 = ((CommentBean)object5).getRootCommentId(), object2 = ((CommentBean)object5).getReplyedCommentId()) ? 1 : 0)) == 0 && (object3 = ((CommentBean)object5).getReplyedNickName()) != null && (n9 = object3.length()) != 0 && (n9 = (int)(Intrinsics.c(object3 = ((CommentBean)object5).getReplyedCommentId(), object2 = "0") ? 1 : 0)) == 0) {
                    object3 = ((View)object6).getContext();
                    n12 = R$string.comment_reply;
                    object3 = ((Context)object3).getString(n12);
                    object2 = ((CommentBean)object5).getReplyedNickName();
                    String string3 = ((CommentBean)object5).getContent();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append((String)object3);
                    object3 = " ";
                    stringBuilder.append((String)object3);
                    stringBuilder.append((String)object2);
                    stringBuilder.append((String)object3);
                    stringBuilder.append(string3);
                    object3 = stringBuilder.toString();
                    object2 = ((CommentBean)object5).getReplyedNickName();
                    if (object2 != null) {
                        object7 = object2;
                    }
                    object7 = this.k((String)object3, (String)object7);
                    ((TextView)object6).setText((CharSequence)object7);
                } else {
                    object7 = ((CommentBean)object5).getContent();
                    ((TextView)object6).setText((CharSequence)object7);
                }
            }
            object6 = this.h;
            int n13 = ((CommentBean)object5).getLikeCnt();
            this.r((TextView)object6, n13);
            object6 = this.d;
            if (object6 != null) {
                object7 = ((CommentBean)object5).getLikeStatu();
                if (object7 != null) {
                    bl = (Boolean)object7;
                }
                ((View)object6).setEnabled(bl);
            }
            if ((object6 = this.i) != null) {
                object7 = t.a;
                object4 = this.itemView.getContext();
                Intrinsics.g(object4, string2);
                object5 = ((CommentBean)object5).getCreatedAt();
                long l8 = object5 != null ? (Long)object5 : 0L;
                object5 = ((t)object7).c((Context)object4, l8);
                ((TextView)object6).setText((CharSequence)object5);
            }
            if ((object5 = this.e) != null) {
                object6 = new w(this, (g0)object, a9);
                ((View)object5).setOnClickListener((View.OnClickListener)object6);
            }
            object5 = this.itemView;
            object6 = new x((g0)object, a9);
            ((View)object5).setOnClickListener((View.OnClickListener)object6);
            object5 = this.itemView;
            object6 = new y((g0)object, a9);
            ((View)object5).setOnLongClickListener((View.OnLongClickListener)object6);
            object5 = this.k;
            if (object5 != null) {
                object = new z(a9, this);
                ((View)object5).setOnClickListener((View.OnClickListener)object);
            }
        }
    }
}

