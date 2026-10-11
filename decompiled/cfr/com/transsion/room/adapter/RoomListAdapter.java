/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.adapter;

import ak.k;
import android.app.Application;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.b;
import bq.y;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.imageview.ShapeableImageView;
import com.noober.background.view.BLTextView;
import com.tn.lib.view.RoomJoinAnimationView;
import com.tn.lib.view.RoomJoinStatus;
import com.tn.lib.widget.R$color;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.FirstFrame;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.R$layout;
import com.transsion.room.R$string;
import com.transsion.room.adapter.RoomListAdapter$RoomListItemVH;
import com.transsion.room.adapter.RoomListAdapter$a;
import com.transsion.room.adapter.RoomListFrom;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.Collection;
import java.util.List;
import jg.c;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ph.c$a;
import r6.i;

public final class RoomListAdapter
extends BaseQuickAdapter
implements i {
    private final RoomListFrom F;
    private final boolean G;
    private final int H;

    public RoomListAdapter(RoomListFrom roomListFrom, boolean bl) {
        int n8;
        Intrinsics.h((Object)roomListFrom, "roomListFrom");
        int n9 = R$layout.item_room_list;
        super(n9, null, 2, null);
        this.F = roomListFrom;
        this.G = bl;
        this.H = n8 = a0.a(52.0f);
    }

    private final void E1(RoomListAdapter$RoomListItemVH object, boolean bl) {
        object = ((RoomListAdapter$RoomListItemVH)object).f().l;
        RoomJoinStatus roomJoinStatus = bl ? RoomJoinStatus.JOINED : RoomJoinStatus.JOIN;
        ((RoomJoinAnimationView)object).setStatus(roomJoinStatus);
    }

    private final void F1(RoomListAdapter$RoomListItemVH object, RoomItem object2) {
        object2 = ((RoomItem)object2).getLatestPosts();
        boolean bl = false;
        String string2 = null;
        object2 = object2 != null ? (PostSubjectItem)CollectionsKt.k0((List)object2) : null;
        Object object3 = "groupNewPost";
        if (object2 == null) {
            object = ((RoomListAdapter$RoomListItemVH)object).f().c;
            Intrinsics.g(object, (String)object3);
            c.g((View)object);
        } else {
            int n8;
            int n9;
            View view = ((RoomListAdapter$RoomListItemVH)object).f().c;
            Intrinsics.g(view, (String)object3);
            c.k(view);
            object3 = ((PostSubjectItem)object2).getContent();
            object3 = object3 != null && (n9 = object3.length()) != 0 ? ((PostSubjectItem)object2).getContent() : ((PostSubjectItem)object2).getTitle();
            view = ((RoomListAdapter$RoomListItemVH)object).f().i;
            if (object3 == null || (n8 = object3.length()) == 0) {
                object3 = Utils.a();
                n8 = R$string.New_post;
                object3 = ((Context)object3).getString(n8);
            }
            ((TextView)view).setText((CharSequence)object3);
            object3 = ((PostSubjectItem)object2).getMedia();
            if (object3 != null) {
                string2 = ((Media)object3).getMediaType();
            }
            if ((n9 = (int)(Intrinsics.c(string2, object3 = MediaType.VIDEO.getValue()) ? 1 : 0)) != 0) {
                this.I1((RoomListAdapter$RoomListItemVH)object, (PostSubjectItem)object2);
            } else {
                object3 = MediaType.IMAGE.getValue();
                bl = Intrinsics.c(string2, object3);
                if (bl) {
                    this.H1((RoomListAdapter$RoomListItemVH)object, (PostSubjectItem)object2);
                } else {
                    object2 = ((RoomListAdapter$RoomListItemVH)object).f().f.b();
                    string2 = "getRoot(...)";
                    Intrinsics.g(object2, string2);
                    c.g((View)object2);
                    object = ((RoomListAdapter$RoomListItemVH)object).f().e.b();
                    Intrinsics.g(object, string2);
                    c.g((View)object);
                }
            }
        }
    }

    private final void G1(RoomListAdapter$RoomListItemVH object, long l8) {
        int n8 = 1;
        BLTextView bLTextView = ((RoomListAdapter$RoomListItemVH)object).f().h;
        String string2 = "tvNewCount";
        Intrinsics.g(bLTextView, string2);
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 > 0) {
            l10 = n8;
        } else {
            l10 = 0;
            string2 = null;
        }
        if (l10 != false) {
            l10 = 0;
            string2 = null;
        } else {
            l10 = 8;
        }
        bLTextView.setVisibility((int)l10);
        long l11 = 99;
        long l12 = l8 == l11 ? 0 : (l8 < l11 ? -1 : 1);
        String string3 = l12 > 0 ? "99+" : String.valueOf(l8);
        object = ((RoomListAdapter$RoomListItemVH)object).f().h;
        Application application = Utils.a();
        l12 = R$string.x_new;
        Object[] objectArray = new Object[n8];
        objectArray[0] = string3;
        string3 = application.getString((int)l12, objectArray);
        ((TextView)object).setText(string3);
    }

    private final void H1(RoomListAdapter$RoomListItemVH object, PostSubjectItem iterator) {
        int n8;
        int n9;
        Object object2 = ((PostSubjectItem)((Object)iterator)).getMedia();
        int n10 = 0;
        ShapeableImageView shapeableImageView = null;
        if (object2 != null && (object2 = ((Media)object2).getImage()) != null) {
            n9 = object2.size();
        } else {
            n9 = 0;
            object2 = null;
        }
        int n11 = 0;
        Iterable iterable = null;
        int n12 = 2;
        if (n9 > n12) {
            if ((iterator = ((PostSubjectItem)((Object)iterator)).getMedia()) != null && (iterator = ((Media)((Object)iterator)).getImage()) != null) {
                iterable = iterator.subList(0, n12);
            }
        } else if ((iterator = ((PostSubjectItem)((Object)iterator)).getMedia()) != null) {
            iterable = ((Media)((Object)iterator)).getImage();
        }
        iterator = iterable;
        iterator = (Collection)iterable;
        n9 = 1;
        if (iterator != null && (n8 = (int)(iterator.isEmpty() ? 1 : 0)) == 0) {
            n8 = 0;
            iterator = null;
        } else {
            n8 = n9;
        }
        Object object3 = "getRoot(...)";
        if (n8 != 0) {
            object = ((RoomListAdapter$RoomListItemVH)object).f().e.b();
            Intrinsics.g(object, (String)object3);
            c.g((View)object);
        } else {
            Context context;
            iterator = ((RoomListAdapter$RoomListItemVH)object).f().e.b();
            Intrinsics.g(iterator, (String)object3);
            c.k((View)((Object)iterator));
            iterator = ((RoomListAdapter$RoomListItemVH)object).f().e.c;
            object3 = "ivPostCover2";
            Intrinsics.g(iterator, (String)object3);
            n12 = iterable.size();
            if (n12 > n9) {
                n12 = n9;
            } else {
                n12 = 0;
                object3 = null;
            }
            int n13 = 8;
            if (n12 != 0) {
                n12 = 0;
                object3 = null;
            } else {
                n12 = n13;
            }
            ((View)((Object)iterator)).setVisibility(n12);
            iterator = ((RoomListAdapter$RoomListItemVH)object).f().e.d;
            object3 = "vPostBg";
            Intrinsics.g(iterator, (String)object3);
            n12 = iterable.size();
            if (n12 <= n9) {
                n9 = 0;
                object2 = null;
            }
            if (n9 != 0) {
                n13 = 0;
                context = null;
            }
            ((View)((Object)iterator)).setVisibility(n13);
            iterable = iterable;
            iterator = iterable.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                object2 = iterator.next();
                n11 = n10 + 1;
                if (n10 < 0) {
                    CollectionsKt.u();
                }
                object2 = (Image)object2;
                shapeableImageView = n10 == 0 ? ((RoomListAdapter$RoomListItemVH)object).f().e.b : ((RoomListAdapter$RoomListItemVH)object).f().e.c;
                Intrinsics.e(shapeableImageView);
                object2 = ((Image)object2).getUrl();
                if (object2 != null) {
                    object3 = f.a;
                    context = this.getContext();
                    object3 = ((f$a)object3).m(context);
                    object2 = ((f$b)object3).g((String)object2);
                    n12 = this.H;
                    object2 = ((f$b)object2).m(n12);
                    n12 = this.H;
                    object2 = ((f$b)object2).c(n12);
                    ((f$b)object2).d(shapeableImageView);
                }
                n10 = n11;
            }
        }
    }

    private final void I1(RoomListAdapter$RoomListItemVH object, PostSubjectItem object2) {
        int n8;
        int n9;
        Object object3 = ((PostSubjectItem)object2).getMedia();
        if (object3 == null || (object3 = ((Media)object3).getCover()) == null || (object3 = ((Cover)object3).getUrl()) == null) {
            if ((object2 = ((PostSubjectItem)object2).getMedia()) != null && (object2 = ((Media)object2).getFirstFrame()) != null) {
                object3 = ((FirstFrame)object2).getUrl();
            } else {
                n9 = 0;
                object3 = null;
            }
        }
        object2 = "getRoot(...)";
        if (object3 != null && (n8 = object3.length()) != 0) {
            Object object4 = ((RoomListAdapter$RoomListItemVH)object).f().f.b();
            Intrinsics.g(object4, (String)object2);
            c.k((View)object4);
            object2 = f.a;
            object4 = this.getContext();
            object2 = ((f$a)object2).m((Context)object4).g((String)object3);
            n9 = this.H;
            object2 = ((f$b)object2).m(n9);
            n9 = this.H;
            object2 = ((f$b)object2).c(n9);
            object = ((RoomListAdapter$RoomListItemVH)object).f().f.b;
            Intrinsics.g(object, "ivPostCover");
            ((f$b)object2).d((ImageView)object);
            return;
        }
        object = ((RoomListAdapter$RoomListItemVH)object).f().f.b();
        Intrinsics.g(object, (String)object2);
        c.g((View)object);
    }

    private final void J1(RoomListAdapter$RoomListItemVH object, RoomItem object2) {
        object2 = ((RoomItem)object2).getHasJoin();
        Boolean bl = Boolean.TRUE;
        boolean bl2 = Intrinsics.c(object2, bl);
        this.E1((RoomListAdapter$RoomListItemVH)object, bl2);
        object = ((RoomListAdapter$RoomListItemVH)object).f().l;
        Intrinsics.g(object, "vJoin");
        c.k((View)object);
    }

    /*
     * Enabled aggressive block sorting
     */
    protected void B1(RoomListAdapter$RoomListItemVH object, RoomItem object2) {
        int n8;
        Object object3;
        long l8;
        long l9;
        long l10;
        Object object4;
        boolean bl = false;
        Object object5 = null;
        int n9 = 1;
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        Object object6 = ((RoomItem)object2).getAvatar();
        if (object6 != null) {
            object4 = f.a;
            Object object7 = this.getContext();
            object6 = ((f$a)object4).m((Context)object7).g((String)object6);
            int n10 = this.H;
            object6 = ((f$b)object6).m(n10);
            n10 = this.H;
            object6 = ((f$b)object6).c(n10);
            object4 = ((RoomListAdapter$RoomListItemVH)object).f().d;
            object7 = "ivCover";
            Intrinsics.g(object4, (String)object7);
            ((f$b)object6).d((ImageView)object4);
        }
        boolean bl2 = this.G;
        object4 = "groupNewPost";
        int n11 = 2;
        if (bl2) {
            ((RoomListAdapter$RoomListItemVH)object).f().k.setMaxLines(n11);
            object5 = ((RoomListAdapter$RoomListItemVH)object).f().g;
            Intrinsics.g(object5, "tvMember");
            c.g((View)object5);
            object5 = ((RoomListAdapter$RoomListItemVH)object).f().j;
            String string2 = "tvTag";
            Intrinsics.g(object5, string2);
            c.g((View)object5);
            object5 = ((RoomListAdapter$RoomListItemVH)object).f().c;
            Intrinsics.g(object5, (String)object4);
            c.g((View)object5);
            object = ((RoomListAdapter$RoomListItemVH)object).f().k;
            object2 = ((RoomItem)object2).getName();
            ((TextView)object).setText((CharSequence)object2);
            return;
        }
        object6 = ((RoomItem)object2).getNewPostCount();
        long l11 = 0L;
        long l12 = object6 != null ? (Long)object6 : l11;
        this.G1((RoomListAdapter$RoomListItemVH)object, l12);
        object6 = ((RoomListAdapter$RoomListItemVH)object).f().k;
        Object object8 = ((RoomItem)object2).getName();
        ((TextView)object6).setText((CharSequence)object8);
        object6 = ((RoomItem)object2).getUserCount();
        if (object6 != null) {
            object6 = ((RoomItem)object2).getUserCount();
            Intrinsics.e(object6);
            l12 = (Long)object6;
            object6 = k.d(l12);
        } else {
            object6 = "0";
        }
        object8 = ((RoomListAdapter$RoomListItemVH)object).f().g;
        Long l13 = ((RoomItem)object2).getUserCount();
        if (l13 != null) {
            l11 = l13;
        }
        if ((l10 = (l9 = l11 - (l8 = 1L)) == 0L ? 0 : (l9 < 0L ? -1 : 1)) == false) {
            object6 = Utils.a();
            l10 = R$string.one_members;
            object6 = ((Context)object6).getString((int)l10);
        } else {
            object3 = Utils.a();
            n8 = R$string.x_members;
            Object[] objectArray = new Object[n9];
            objectArray[0] = object6;
            object6 = ((Context)object3).getString(n8, objectArray);
        }
        ((TextView)object8).setText((CharSequence)object6);
        object6 = ph.c.e();
        object3 = ((RoomItem)object2).getTags();
        if (object3 != null) {
            l10 = object3.size();
        } else {
            l10 = 0;
            object3 = null;
        }
        n8 = 3;
        if (l10 > n8) {
            object3 = ((RoomItem)object2).getTags();
            if (object3 != null) {
                object3 = object3.subList(0, n8);
            } else {
                l10 = 0;
                object3 = null;
            }
        } else {
            object3 = ((RoomItem)object2).getTags();
        }
        if (object3 != null) {
            int n12;
            object3 = ((Iterable)object3).iterator();
            n8 = n9;
            while ((n12 = object3.hasNext()) != 0) {
                int n13;
                c$a c$a;
                object8 = (String)object3.next();
                if (n8 == 0) {
                    c$a = ((c$a)object6).e("\u4e28");
                    Application application = Utils.a();
                    int n14 = R$color.white_20;
                    n13 = b.getColor(application, n14);
                    c$a.c(n13);
                }
                c$a = ((c$a)object6).e((CharSequence)object8);
                object8 = Utils.a();
                n13 = R$color.white_60;
                n12 = b.getColor((Context)object8, n13);
                c$a.c(n12);
                n8 = 0;
                c$a = null;
            }
        }
        object5 = ((RoomListAdapter$RoomListItemVH)object).f().j;
        object6 = ((c$a)object6).b();
        ((TextView)object5).setText((CharSequence)object6);
        object5 = this.F;
        object6 = RoomListAdapter$a.a;
        int n15 = ((Enum)object5).ordinal();
        Object object9 = object6[n15];
        if (object9 == n9) {
            object5 = ((RoomListAdapter$RoomListItemVH)object).f().l;
            String string3 = "vJoin";
            Intrinsics.g(object5, string3);
            c.g((View)object5);
            this.F1((RoomListAdapter$RoomListItemVH)object, (RoomItem)object2);
            return;
        }
        if (object9 == n11) {
            object5 = ((RoomListAdapter$RoomListItemVH)object).f().c;
            Intrinsics.g(object5, (String)object4);
            c.g((View)object5);
            this.J1((RoomListAdapter$RoomListItemVH)object, (RoomItem)object2);
            return;
        }
        object = new NoWhenBranchMatchedException();
        throw object;
    }

    protected void C1(RoomListAdapter$RoomListItemVH roomListAdapter$RoomListItemVH, RoomItem object, List list2) {
        Intrinsics.h(roomListAdapter$RoomListItemVH, "holder");
        Intrinsics.h(object, "item");
        String string2 = "payloads";
        Intrinsics.h(list2, string2);
        super.G(roomListAdapter$RoomListItemVH, object, list2);
        boolean bl = list2.isEmpty();
        if (bl) {
            return;
        }
        object = CollectionsKt.v0(list2);
        boolean bl2 = object instanceof Boolean;
        if (bl2) {
            object = (Boolean)object;
            bl = (Boolean)object;
            this.E1(roomListAdapter$RoomListItemVH, bl);
        } else {
            bl2 = object instanceof Long;
            if (bl2) {
                object = (Number)object;
                long l8 = ((Number)object).longValue();
                this.G1(roomListAdapter$RoomListItemVH, l8);
            }
        }
    }

    protected RoomListAdapter$RoomListItemVH D1(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        object = y.c(LayoutInflater.from(this.getContext()), (ViewGroup)object, false);
        Intrinsics.g(object, "inflate(...)");
        RoomListAdapter$RoomListItemVH roomListAdapter$RoomListItemVH = new RoomListAdapter$RoomListItemVH((y)object);
        return roomListAdapter$RoomListItemVH;
    }
}

