/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.target.Target;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.j;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.FirstFrame;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.R$layout;
import com.transsion.ugcvideodetail.adapter.b$a;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import dk.a;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.Collection;
import java.util.List;
import jg.c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import r6.i;
import r6.l;

public final class b
extends BaseQuickAdapter
implements i,
l {
    private final boolean F;

    public b() {
        this(false, 1, null);
    }

    public b(boolean bl) {
        int n8 = bl ? R$layout.item_ugc_video_detail_play_list_dialog_item : R$layout.item_ugc_video_detail_play_list;
        super(n8, null, 2, null);
        this.F = bl;
    }

    public /* synthetic */ b(boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        this(bl);
    }

    private final void D1(BaseViewHolder object, UGCImmVideo object2, boolean bl) {
        String string2;
        block10: {
            block9: {
                if ((object2 = ((UGCImmVideo)object2).getUgcVideo()) == null) {
                    return;
                }
                string2 = ((UGCVideo)object2).videoEpTitle();
                if (string2 == null) break block9;
                boolean bl2 = StringsKt.q0(string2);
                if (bl2) {
                    string2 = null;
                }
                if (string2 != null) break block10;
            }
            string2 = ((UGCVideo)object2).videoTitle();
        }
        if (bl) {
            int n8 = R$id.tvTitle;
            c.g(((BaseViewHolder)object).getView(n8));
            n8 = R$id.tvTitleGradient;
            object2 = (TextView)((BaseViewHolder)object).getView(n8);
            c.k((View)object2);
            boolean bl3 = this.F;
            if (bl3) {
                ((TextView)object2).setText(string2);
            } else {
                object = Glide.with(((RecyclerView$b0)object).itemView.getContext());
                int n9 = R$mipmap.base_ic_brand_color_playing;
                Object object3 = n9;
                object = ((RequestManager)object).load((Integer)object3);
                object3 = new b$a((TextView)object2, string2);
                object = ((RequestBuilder)object).into((Target)object3);
                Intrinsics.e(object);
            }
        } else {
            int n10 = R$id.tvTitle;
            object2 = (TextView)((BaseViewHolder)object).getView(n10);
            c.k((View)object2);
            ((TextView)object2).setText(string2);
            n10 = R$id.tvTitleGradient;
            object = ((BaseViewHolder)object).getView(n10);
            c.g((View)object);
        }
    }

    public static /* synthetic */ void F1(b b9, String string2, String string3, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            string3 = null;
        }
        b9.E1(string2, string3);
    }

    protected void B1(BaseViewHolder baseViewHolder, UGCImmVideo uGCImmVideo) {
        int n8;
        int n9;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(uGCImmVideo, "item");
        UGCVideo uGCVideo = uGCImmVideo.getUgcVideo();
        if (uGCVideo == null) {
            return;
        }
        Object object = f.a;
        Object object2 = this.getContext();
        object = ((f$a)object).m((Context)object2);
        object2 = uGCImmVideo.getPlayInfo();
        Object object3 = "";
        if (object2 == null || (object2 = ((UGCVideoPlayInfo)object2).getFirstImage()) == null || (object2 = ((FirstFrame)object2).getUrl()) == null) {
            object2 = uGCVideo.getCover();
            if (object2 != null) {
                object2 = ((Cover)object2).getUrl();
            } else {
                n9 = 0;
                object2 = null;
            }
            if (object2 == null) {
                object2 = object3;
            }
        }
        object = ((f$b)object).g((String)object2);
        n9 = a.b(120);
        object = ((f$b)object).m(n9);
        n9 = a.b(68);
        object = ((f$b)object).c(n9);
        n9 = R$color.gray_dark_30;
        object = ((f$b)object).i(n9);
        object2 = uGCVideo.videoThumbnail();
        if (object2 != null) {
            object3 = object2;
        }
        object = ((f$b)object).l((String)object3);
        n9 = R$id.ivCover;
        object2 = (ImageView)baseViewHolder.getView(n9);
        ((f$b)object).d((ImageView)object2);
        object = uGCVideo.videoCorner();
        n9 = 0;
        object2 = null;
        if (object != null && (n8 = object.length()) != 0) {
            n8 = R$id.tvTag;
            boolean bl = true;
            baseViewHolder.setVisible(n8, bl);
            n8 = R$id.tvTag;
            object3 = uGCVideo.videoCorner();
            baseViewHolder.setText(n8, (CharSequence)object3);
        } else {
            n8 = R$id.tvTag;
            baseViewHolder.setVisible(n8, false);
        }
        object = uGCVideo.videoDuration();
        long l8 = 0L;
        long l9 = object != null ? (Long)object : l8;
        n8 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
        if (n8 > 0) {
            n8 = R$id.tvDuration;
            object = (TextView)baseViewHolder.getView(n8);
            c.k((View)object);
            object2 = TimeUtilKt.q(l9);
            ((TextView)object).setText((CharSequence)object2);
            n8 = R$id.ivTypeIcon;
            object = (ImageView)baseViewHolder.getView(n8);
            n9 = 4;
            UGCVideoTypeKt.i((ImageView)object, uGCVideo, null, n9, null);
        } else {
            n8 = R$id.tvDuration;
            baseViewHolder.setVisible(n8, false);
        }
        n8 = this.F ? 1 : 0;
        if (n8 != 0 && (object = uGCVideo.videoUGCWatchNum()) != null && (n8 = object.length()) != 0) {
            n8 = R$id.tvVideoViews;
            object2 = uGCVideo.videoUGCWatchNum();
            object3 = this.getContext();
            object2 = j.c((String)object2, (Context)object3);
            baseViewHolder.setText(n8, (CharSequence)object2);
        }
        boolean bl = uGCVideo.isVideoPlaying();
        this.D1(baseViewHolder, uGCImmVideo, bl);
    }

    protected void C1(BaseViewHolder baseViewHolder, UGCImmVideo uGCImmVideo, List object) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(uGCImmVideo, "item");
        Intrinsics.h(object, "payloads");
        super.G(baseViewHolder, uGCImmVideo, (List)object);
        Collection collection = object;
        collection = (Collection)object;
        boolean bl = collection.isEmpty();
        if (!bl && (bl = (object = CollectionsKt.v0((List)object)) instanceof Boolean)) {
            object = (Boolean)object;
            boolean bl2 = (Boolean)object;
            this.D1(baseViewHolder, uGCImmVideo, bl2);
        }
    }

    public final void E1(String object, String object2) {
        int n8;
        if (object != null && (n8 = object.length()) != 0) {
            int n9;
            int n10;
            Object object3;
            int n11;
            Object object4;
            int n12;
            n8 = -1;
            Object object5 = null;
            boolean bl = true;
            int n13 = 0;
            if (object2 != null && (n12 = object2.length()) != 0 && (n12 = (int)(Intrinsics.c(object2, object) ? 1 : 0)) == 0) {
                block21: {
                    object4 = this.getData().iterator();
                    n11 = 0;
                    object3 = null;
                    while ((n10 = (int)(object4.hasNext() ? 1 : 0)) != 0) {
                        Object object6 = ((UGCImmVideo)object4.next()).getUgcVideo();
                        if (object6 != null) {
                            object6 = ((UGCVideo)object6).videoUGCId();
                        } else {
                            n10 = 0;
                            object6 = null;
                        }
                        n10 = Intrinsics.c(object6, object2) ? 1 : 0;
                        if (n10 == 0) {
                            ++n11;
                            continue;
                        }
                        break block21;
                    }
                    n11 = n8;
                }
                object2 = n11;
                n12 = ((Number)object2).intValue();
                if (n12 < 0) {
                    n9 = 0;
                    object2 = null;
                }
                if (object2 != null) {
                    n9 = ((Number)object2).intValue();
                    object4 = ((UGCImmVideo)this.getData().get(n9)).getUgcVideo();
                    if (object4 != null) {
                        ((UGCVideo)object4).setVideoIsPlaying(false);
                    }
                    object4 = Boolean.FALSE;
                    this.notifyItemChanged(n9, object4);
                }
            } else {
                object2 = ((Iterable)this.getData()).iterator();
                n12 = 0;
                object4 = null;
                while ((n11 = object2.hasNext()) != 0) {
                    boolean bl2;
                    UGCVideo uGCVideo;
                    object3 = object2.next();
                    n10 = n12 + 1;
                    if (n12 < 0) {
                        CollectionsKt.u();
                    }
                    if ((uGCVideo = ((UGCImmVideo)(object3 = (UGCImmVideo)object3)).getUgcVideo()) != null && (bl2 = uGCVideo.isVideoPlaying()) == bl) {
                        if ((object3 = ((UGCImmVideo)object3).getUgcVideo()) != null) {
                            ((UGCVideo)object3).setVideoIsPlaying(false);
                        }
                        object3 = Boolean.FALSE;
                        this.notifyItemChanged(n12, object3);
                    }
                    n12 = n10;
                }
            }
            object2 = this.getData().iterator();
            while ((n12 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                object4 = ((UGCImmVideo)object2.next()).getUgcVideo();
                if (object4 != null) {
                    object4 = ((UGCVideo)object4).videoUGCId();
                } else {
                    n12 = 0;
                    object4 = null;
                }
                n12 = Intrinsics.c(object4, object) ? 1 : 0;
                if (n12 != 0) {
                    n8 = n13;
                    break;
                }
                ++n13;
            }
            if ((n9 = ((Number)(object = Integer.valueOf(n8))).intValue()) >= 0) {
                object5 = object;
            }
            if (object5 != null) {
                int n14 = ((Number)object5).intValue();
                object2 = ((UGCImmVideo)this.getData().get(n14)).getUgcVideo();
                if (object2 != null) {
                    ((UGCVideo)object2).setVideoIsPlaying(bl);
                }
                object2 = Boolean.TRUE;
                this.notifyItemChanged(n14, object2);
            }
        }
    }
}

