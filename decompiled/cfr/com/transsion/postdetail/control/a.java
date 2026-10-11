/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.control;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.u;
import ao.e;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.player.orplayer.g;
import com.transsion.player.shorttv.preload.q;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.control.SubjectVideoPagerChangeControl;
import com.transsion.postdetail.control.a$a;
import com.transsion.postdetail.control.a$b;
import com.transsion.postdetail.ui.adapter.l;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView;
import com.transsion.shorttv.base.pager.PagerLayoutManager;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class a
extends SubjectVideoPagerChangeControl {
    public static final a$a o;

    static {
        a$a a$a;
        o = a$a = new a$a(null);
    }

    public a(Fragment fragment, l l8, g g9, ORPlayerView oRPlayerView, PagerLayoutManager pagerLayoutManager) {
        Intrinsics.h(fragment, "fragment");
        super(fragment, l8, g9, oRPlayerView, pagerLayoutManager);
    }

    public void e(boolean bl, int n8, View view) {
        super.e(bl, n8, view);
        bl = view instanceof ShortTvImmVideoItemView;
        if (bl) {
            view = (ShortTvImmVideoItemView)view;
            ((ShortTvImmVideoItemView)view).onPlayerReset();
        }
    }

    public void g(List object) {
        boolean bl;
        Intrinsics.h(object, "datas");
        super.g((List)object);
        object = object.iterator();
        boolean bl2 = false;
        while (bl = object.hasNext()) {
            e e9;
            Serializable serializable = (Subject)object.next();
            Object object2 = ((Subject)serializable).getShortTVFirstEp();
            String string2 = null;
            object2 = object2 != null && (object2 = ((ShortTVItem)object2).getVideo()) != null ? ((Media)object2).getVideoAddress() : null;
            Object object3 = lg.a.a;
            String string3 = object2 != null ? ((Video)object2).getUrl() : null;
            Object object4 = object2 != null ? ((Video)object2).getWidth() : null;
            Integer n8 = object2 != null ? ((Video)object2).getHeight() : null;
            object2 = object2 != null ? ((Video)object2).getDuration() : null;
            Boolean bl3 = ((Subject)serializable).getBuiltIn();
            StringBuilder stringBuilder = new StringBuilder();
            String string4 = "play url=";
            stringBuilder.append(string4);
            stringBuilder.append(string3);
            stringBuilder.append("  width:");
            stringBuilder.append(object4);
            stringBuilder.append(",height:");
            stringBuilder.append(n8);
            stringBuilder.append(", duration: ");
            stringBuilder.append(object2);
            stringBuilder.append(", builtIn = ");
            stringBuilder.append(bl3);
            object4 = stringBuilder.toString();
            int n9 = 4;
            stringBuilder = null;
            string3 = "ShortTvImmVideoPlayer";
            n8 = null;
            lg.a$a.f((lg.a$a)object3, string3, (String)object4, false, n9, null);
            object2 = o;
            object4 = ((a$a)object2).a((Subject)serializable);
            if (object4 == null || (object2 = this.k()) == null) continue;
            if ((serializable = ((Subject)serializable).getShortTVFirstEp()) != null) {
                string2 = ((ShortTVItem)serializable).getId();
            }
            string3 = string2;
            int n10 = 28;
            n8 = null;
            n9 = 0;
            bl3 = null;
            stringBuilder = null;
            object3 = e9;
            e9 = new e(string2, (String)object4, 0, null, null, n10, null);
            bl = object2.addDataSource(e9);
            if (bl2) continue;
            bl2 = bl;
        }
        if (bl2 && (object = this.k()) != null) {
            object.prepare();
        }
    }

    public void n(int n8) {
    }

    public void onStateChanged(u object, Lifecycle$Event lifecycle$Event) {
        String string2 = "source";
        Intrinsics.h(object, string2);
        Intrinsics.h((Object)lifecycle$Event, "event");
        object = a$b.a;
        int n8 = lifecycle$Event.ordinal();
        Object object2 = object[n8];
        n8 = 1;
        if (object2 == n8) {
            com.transsion.baselib.report.l.a.u(this);
            object2 = false;
            this.v(null);
            this.j().getLifecycle().d(this);
            object = this.k();
            if (object != null) {
                object.release();
            }
        }
    }

    protected void q(int n8, View view) {
        super.q(n8, view);
    }

    public void s(int n8) {
    }

    public void t(Subject subject, Video video) {
        Intrinsics.h(subject, "item");
        Intrinsics.h(video, "video");
    }

    protected void u() {
    }

    protected void w() {
        g g9 = this.k();
        if (g9 != null) {
            g9.pause();
        }
    }

    protected void x(ShortTvImmVideoItemView object, Subject object2) {
        Object object3;
        Intrinsics.h(object, "view");
        boolean bl = false;
        Object object4 = null;
        object3 = object2 != null && (object3 = ((Subject)object2).getShortTVFirstEp()) != null && (object3 = ((ShortTVItem)object3).getVideo()) != null ? ((Media)object3).getVideoAddress() : null;
        lg.a$a a$a = lg.a.a;
        String string2 = object3 != null ? ((Video)object3).getUrl() : null;
        Object object5 = object3 != null ? ((Video)object3).getWidth() : null;
        Integer n8 = object3 != null ? ((Video)object3).getHeight() : null;
        object3 = object3 != null ? ((Video)object3).getDuration() : null;
        if (object2 != null) {
            bl = ((Subject)object2).getBuiltIn();
            object4 = bl;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("play url=");
        stringBuilder.append(string2);
        stringBuilder.append("  width:");
        stringBuilder.append(object5);
        stringBuilder.append(",height:");
        stringBuilder.append(n8);
        stringBuilder.append(", duration: ");
        stringBuilder.append(object3);
        object3 = ", builtIn = ";
        stringBuilder.append((String)object3);
        stringBuilder.append(object4);
        object5 = stringBuilder.toString();
        int n9 = 4;
        string2 = "ShortTvImmVideoPlayer";
        n8 = null;
        lg.a$a.f(a$a, string2, (String)object5, false, n9, null);
        object4 = o;
        object2 = ((a$a)object4).a((Subject)object2);
        if (object2 != null) {
            object4 = this.k();
            if (object4 != null) {
                object3 = q.a.G((String)object2);
                long l8 = 0L;
                object4.seekTo((String)object3, l8);
            }
            if ((object4 = this.k()) != null) {
                object4.play();
            }
            ((ShortTvImmVideoItemView)object).setVideoUrl((String)object2);
        } else {
            object = this.k();
            if (object != null) {
                object.pause();
            }
        }
    }
}

