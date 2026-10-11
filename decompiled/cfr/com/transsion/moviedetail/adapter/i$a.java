/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetail.adapter.g;
import com.transsion.moviedetail.adapter.h;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.FirstFrame;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import dk.a;
import ej.f;
import ej.f$a;
import ej.f$b;
import hj.i;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

public final class i$a
extends BaseQuickAdapter {
    private final String F;
    private final int G;

    public i$a(String string2) {
        int n8;
        Intrinsics.h(string2, "pageName");
        int n9 = R$layout.movie_detail_item_for_you_post_item;
        super(n9, null, 2, null);
        this.F = string2;
        this.G = n8 = a.b(112);
    }

    public static /* synthetic */ void B1(PostSubjectItem postSubjectItem, BaseViewHolder baseViewHolder, i$a i$a, View view) {
        i$a.E1(postSubjectItem, baseViewHolder, i$a, view);
    }

    public static /* synthetic */ void C1(i$a i$a, PostSubjectItem postSubjectItem, BaseViewHolder baseViewHolder, View view) {
        i$a.F1(i$a, postSubjectItem, baseViewHolder, view);
    }

    private static final void E1(PostSubjectItem object, BaseViewHolder object2, i$a object3, View view) {
        int n8 = 2;
        Object object4 = ((PostSubjectItem)object).getGroup();
        Object object5 = null;
        object4 = object4 != null ? ((Group)object4).getGroupId() : null;
        Object object6 = TheRouter.c("/room/detail");
        Object object7 = "id";
        object4 = ((Navigator)object6).K((String)object7, (String)object4).z("need_start_room_home", false);
        object2 = ((RecyclerView$b0)object2).itemView.getContext();
        Navigator.x((Navigator)object4, (Context)object2, null, n8, null);
        object2 = TuplesKt.a("source", "for_you");
        object4 = TuplesKt.a("module_name", "group");
        object5 = ((PostSubjectItem)object).getUser();
        object6 = "";
        if (object5 == null || (object5 = ((User)object5).getUserId()) == null) {
            object5 = object6;
        }
        object5 = TuplesKt.a("user_id", object5);
        object7 = ((PostSubjectItem)object).getPostId();
        if (object7 == null) {
            object7 = object6;
        }
        object7 = TuplesKt.a("post_id", object7);
        Object object8 = ((PostSubjectItem)object).getMedia();
        if (object8 == null || (object8 = ((Media)object8).getMediaType()) == null) {
            object8 = object6;
        }
        object8 = TuplesKt.a("post_media_type", object8);
        Object object9 = ((PostSubjectItem)object).getSubject();
        if (object9 == null || (object9 = ((Subject)object9).getSubjectId()) == null) {
            object9 = object6;
        }
        object9 = TuplesKt.a("subject_id", object9);
        Object object10 = ((PostSubjectItem)object).getSubject();
        if (object10 == null || (object10 = ((Subject)object10).getSubjectType()) == null || (object10 = ((Integer)object10).toString()) == null) {
            object10 = object6;
        }
        object10 = TuplesKt.a("subject_type", object10);
        boolean bl = ((PostSubjectItem)object).isRoomCache();
        Object object11 = String.valueOf(bl);
        object11 = TuplesKt.a("is_cache_post", object11);
        Object object12 = ((PostSubjectItem)object).getGroup();
        if (object12 != null && (object12 = object12.getGroupId()) != null) {
            object6 = object12;
        }
        object6 = TuplesKt.a("group_id", object6);
        object = ((PostSubjectItem)object).getOps();
        object = TuplesKt.a("ops", object);
        object12 = new Pair[10];
        object12[0] = object2;
        object12[1] = object4;
        object12[n8] = object5;
        object12[3] = object7;
        object12[4] = object8;
        object12[5] = object9;
        object12[6] = object10;
        object12[7] = object11;
        object12[8] = object6;
        object12[9] = object;
        object = MapsKt.m(object12);
        object2 = i.a;
        object3 = ((i$a)object3).F;
        ((i)object2).p((String)object3, (Map)object);
    }

    private static final void F1(i$a i$a, PostSubjectItem postSubjectItem, BaseViewHolder baseViewHolder, View view) {
        int n8 = baseViewHolder.getBindingAdapterPosition();
        i$a.G1(postSubjectItem, n8);
    }

    private final void G1(PostSubjectItem postSubjectItem, int n8) {
        i$a i$a = this;
        boolean bl = true;
        String string2 = postSubjectItem.getPostId();
        if (string2 == null) {
            return;
        }
        Object object = postSubjectItem.getPostId();
        Object object2 = "";
        if (object == null) {
            object = object2;
        }
        object = TuplesKt.a("post_id", object);
        Object object3 = String.valueOf(n8);
        Object object4 = TuplesKt.a("position", object3);
        object3 = TuplesKt.a("source", "for_you");
        Pair pair = TuplesKt.a("module_name", "item");
        boolean bl2 = postSubjectItem.isRoomCache();
        Object object5 = String.valueOf(bl2);
        object5 = TuplesKt.a("is_cache_post", object5);
        Object object6 = postSubjectItem.getUser();
        if (object6 == null || (object6 = ((User)object6).getUserId()) == null) {
            object6 = object2;
        }
        object6 = TuplesKt.a("user_id", object6);
        Object object7 = postSubjectItem.getGroup();
        if (object7 == null || (object7 = ((Group)object7).getGroupId()) == null) {
            object7 = object2;
        }
        object7 = TuplesKt.a("group_id", object7);
        Object object8 = postSubjectItem.getSubject();
        if (object8 == null || (object8 = ((Subject)object8).getSubjectId()) == null) {
            object8 = object2;
        }
        object8 = TuplesKt.a("subject_id", object8);
        Object object9 = postSubjectItem.getSubject();
        if (object9 != null && (object9 = ((Subject)object9).getSubjectType()) != null && (object9 = ((Integer)object9).toString()) != null) {
            object2 = object9;
        }
        object2 = TuplesKt.a("subject_type", object2);
        object9 = postSubjectItem.getMedia();
        if (object9 == null || (object9 = ((Media)object9).getMediaType()) == null) {
            object9 = MediaType.TEXT.getValue();
        }
        object9 = TuplesKt.a("post_media_type", object9);
        Pair[] pairArray = postSubjectItem.getOps();
        Pair pair2 = TuplesKt.a("ops", pairArray);
        pairArray = new Pair[11];
        pairArray[0] = object;
        pairArray[bl] = object4;
        pairArray[2] = object3;
        pairArray[3] = pair;
        pairArray[4] = object5;
        pairArray[5] = object6;
        pairArray[6] = object7;
        pairArray[7] = object8;
        pairArray[8] = object2;
        pairArray[9] = object9;
        pairArray[10] = pair2;
        object = MapsKt.m(pairArray);
        object2 = i.a;
        object4 = i$a.F;
        ((i)object2).p((String)object4, (Map)object);
        object = aq.h.a;
        object2 = postSubjectItem.getOps();
        object4 = i$a.F;
        ((aq.h)object).h(string2, (String)object2, (String)object4, bl);
    }

    protected void D1(BaseViewHolder baseViewHolder, PostSubjectItem postSubjectItem) {
        int n8;
        Object object;
        int n9;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(postSubjectItem, "item");
        Object object2 = postSubjectItem.getMedia();
        int n10 = 0;
        Object object3 = null;
        if (object2 != null) {
            object2 = ((Media)object2).getMediaType();
        } else {
            n9 = 0;
            object2 = null;
        }
        Object object4 = MediaType.IMAGE.getValue();
        int n11 = Intrinsics.c(object2, object4);
        Object object5 = "";
        if (n11 != 0) {
            object4 = postSubjectItem.getMedia();
            if (object4 != null && (object4 = ((Media)object4).getImage()) != null && (object4 = (Image)CollectionsKt.k0((List)object4)) != null) {
                object4 = ((Image)object4).getUrl();
            } else {
                n11 = 0;
                object4 = null;
            }
            object = postSubjectItem.getMedia();
            if (object != null && (object = ((Media)object).getImage()) != null && (object = (Image)CollectionsKt.k0((List)object)) != null) {
                object = ((Image)object).getThumbnail();
            } else {
                n8 = 0;
                object = null;
            }
            object2 = new Pair(object4, object);
        } else {
            object4 = MediaType.VIDEO.getValue();
            n9 = Intrinsics.c(object2, object4);
            if (n9 != 0) {
                object4 = postSubjectItem.getMedia();
                if (object4 == null || (object4 = ((Media)object4).getCover()) == null || (object4 = ((Cover)object4).getUrl()) == null) {
                    object4 = postSubjectItem.getMedia();
                    if (object4 != null && (object4 = ((Media)object4).getFirstFrame()) != null) {
                        object4 = ((FirstFrame)object4).getUrl();
                    } else {
                        n11 = 0;
                        object4 = null;
                    }
                }
                if ((object = postSubjectItem.getMedia()) == null || (object = ((Media)object).getCover()) == null || (object = ((Cover)object).getThumbnail()) == null) {
                    object = object5;
                }
                object2 = new Pair(object4, object);
            } else {
                n9 = 0;
                object2 = null;
            }
        }
        if (object2 != null) {
            object4 = f.a;
            object = this.getContext();
            object4 = ((f$a)object4).m((Context)object);
            object = (String)((Pair)object2).getFirst();
            if (object == null) {
                object = object5;
            }
            object4 = ((f$b)object4).g((String)object);
            n8 = this.G;
            object4 = ((f$b)object4).m(n8);
            n8 = this.G;
            object4 = ((f$b)object4).c(n8);
            if ((object2 = (String)((Pair)object2).getSecond()) == null) {
                object2 = object5;
            }
            object2 = ((f$b)object4).l((String)object2);
            n11 = R$id.ivCover;
            object4 = (ImageView)baseViewHolder.getView(n11);
            ((f$b)object2).d((ImageView)object4);
        }
        n9 = R$id.ivVideoPlay;
        object2 = baseViewHolder.getView(n9);
        object4 = postSubjectItem.getMedia();
        if (object4 != null) {
            object4 = ((Media)object4).getMediaType();
        } else {
            n11 = 0;
            object4 = null;
        }
        object = MediaType.VIDEO.getValue();
        n11 = Intrinsics.c(object4, object);
        if (n11 != 0) {
            n11 = 0;
            object4 = null;
        } else {
            n11 = 8;
        }
        ((View)object2).setVisibility(n11);
        n9 = R$id.tvRoomTitle;
        object2 = (TextView)baseViewHolder.getView(n9);
        object4 = postSubjectItem.getGroup();
        if (object4 != null) {
            object3 = ((Group)object4).getName();
        }
        ((TextView)object2).setText((CharSequence)object3);
        object2 = f.a;
        object3 = this.getContext();
        object2 = ((f$a)object2).m((Context)object3);
        object3 = postSubjectItem.getGroup();
        if (object3 != null && (object3 = ((Group)object3).getAvatar()) != null) {
            object5 = object3;
        }
        object2 = ((f$b)object2).g((String)object5);
        n10 = 24;
        n11 = a.b(n10);
        object2 = ((f$b)object2).m(n11);
        n10 = a.b(n10);
        object2 = ((f$b)object2).c(n10);
        n10 = R$id.ivRoomCover;
        object3 = (ImageView)baseViewHolder.getView(n10);
        ((f$b)object2).d((ImageView)object3);
        n9 = R$id.vRoomInfo;
        object2 = baseViewHolder.getView(n9);
        object3 = new g(postSubjectItem, baseViewHolder, this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = baseViewHolder.itemView;
        object3 = new h(this, postSubjectItem, baseViewHolder);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
    }
}

