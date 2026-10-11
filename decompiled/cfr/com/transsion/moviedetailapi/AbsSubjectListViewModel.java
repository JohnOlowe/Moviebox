/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.transsion.moviedetailapi.AbsSubjectListViewModel$a;
import com.transsion.moviedetailapi.AbsSubjectListViewModel$deletePost$1;
import com.transsion.moviedetailapi.AbsSubjectListViewModel$like$1;
import com.transsion.moviedetailapi.PostRankType;
import com.transsion.moviedetailapi.a;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Link;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.moviedetailapi.enum.PostListSource;
import com.transsion.moviedetailapi.enum.ProfileSubSource;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import zg.c;

public abstract class AbsSubjectListViewModel
extends b {
    public static final AbsSubjectListViewModel$a j;
    private final Lazy b;
    private final Lazy c;
    private final Lazy d;
    private final Lazy e;
    private final Lazy f;
    private final Lazy g;
    private String h;
    private PostRankType i;

    static {
        AbsSubjectListViewModel$a absSubjectListViewModel$a;
        j = absSubjectListViewModel$a = new AbsSubjectListViewModel$a(null);
    }

    public AbsSubjectListViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        object = LazyThreadSafetyMode.NONE;
        a a9 = new a();
        object = LazyKt.a((LazyThreadSafetyMode)((Object)object), a9);
        this.b = object;
        super();
        object = LazyKt.b((Function0)object);
        this.c = object;
        super();
        object = LazyKt.b((Function0)object);
        this.d = object;
        super();
        object = LazyKt.b((Function0)object);
        this.e = object;
        super();
        object = LazyKt.b((Function0)object);
        this.f = object;
        super();
        object = LazyKt.b((Function0)object);
        this.g = object;
        this.h = "";
        object = PostRankType.POST_RANK_TYPE_DEFAULT;
        this.i = object;
    }

    private static final b0 D() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 G() {
        b0 b02 = new b0();
        return b02;
    }

    private static final kn.a L() {
        return (kn.a)zg.c.e.a().h(kn.a.class);
    }

    public static /* synthetic */ b0 c() {
        return AbsSubjectListViewModel.l();
    }

    public static /* synthetic */ b0 d() {
        return AbsSubjectListViewModel.j();
    }

    public static /* synthetic */ b0 e() {
        return AbsSubjectListViewModel.k();
    }

    public static /* synthetic */ kn.a f() {
        return AbsSubjectListViewModel.L();
    }

    public static /* synthetic */ b0 g() {
        return AbsSubjectListViewModel.D();
    }

    public static /* synthetic */ b0 h() {
        return AbsSubjectListViewModel.G();
    }

    public static final /* synthetic */ kn.a i(AbsSubjectListViewModel absSubjectListViewModel) {
        return absSubjectListViewModel.z();
    }

    private static final b0 j() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 k() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 l() {
        b0 b02 = new b0();
        return b02;
    }

    private final kn.a z() {
        return (kn.a)this.b.getValue();
    }

    public abstract PostListSource A();

    public ProfileSubSource B() {
        return null;
    }

    public void C(String string2, int n8) {
        n0 n02 = u0.a(this);
        AbsSubjectListViewModel$like$1 absSubjectListViewModel$like$1 = new AbsSubjectListViewModel$like$1(string2, n8, this, null);
        kotlinx.coroutines.i.d(n02, null, null, absSubjectListViewModel$like$1, 3, null);
    }

    public abstract void E(boolean var1);

    public abstract void F(Bundle var1);

    public void H(PostSubjectItem iterator, int n8) {
        Intrinsics.h(iterator, "postSubjectItem");
        HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
        Object object = ((PostSubjectItem)((Object)iterator)).getSubject();
        String string2 = "";
        if (object == null || (object = ((Subject)object).getSubjectId()) == null) {
            object = string2;
        }
        String string3 = "subject_id";
        hashMap.put(string3, object);
        object = ((PostSubjectItem)((Object)iterator)).getSubject();
        object = object != null ? ((Subject)object).getHasResource() : null;
        object = String.valueOf(object);
        String string4 = "has_resource";
        hashMap.put(string4, object);
        object = ((PostSubjectItem)((Object)iterator)).getPostId();
        if (object == null) {
            object = string2;
        }
        string4 = "post_id";
        hashMap.put(string4, object);
        object = ((PostSubjectItem)((Object)iterator)).getMedia();
        if (object == null || (object = ((Media)object).getMediaType()) == null) {
            object = MediaType.TEXT.getValue();
        }
        string4 = "post_media_type";
        hashMap.put(string4, object);
        object = ((PostSubjectItem)((Object)iterator)).getGroup();
        if (object == null || (object = ((Group)object).getGroupId()) == null) {
            object = string2;
        }
        string4 = "group_id";
        hashMap.put(string4, object);
        object = ((PostSubjectItem)((Object)iterator)).getSubject();
        if (object == null || (object = ((Subject)object).getSubjectId()) == null) {
            object = string2;
        }
        hashMap.put(string3, object);
        object = ((PostSubjectItem)((Object)iterator)).getContent();
        if (object == null) {
            object = string2;
        }
        string3 = "link_url";
        hashMap.put(string3, object);
        object = ((PostSubjectItem)((Object)iterator)).getLink();
        if (object == null || (object = ((Link)object).getUrl()) == null) {
            object = string2;
        }
        hashMap.put(string3, object);
        object = ((PostSubjectItem)((Object)iterator)).getUser();
        if (object == null || (object = ((User)object).getUserId()) == null) {
            object = string2;
        }
        string3 = "avatar_user_id";
        hashMap.put(string3, object);
        object = "sequence";
        Object object2 = String.valueOf(n8);
        hashMap.put(object, object2);
        iterator = ((PostSubjectItem)((Object)iterator)).getOps();
        if (iterator == null) {
            iterator = string2;
        }
        hashMap.put("ops", iterator);
        object2 = this.h;
        hashMap.put("page_from", object2);
        int n9 = this.i.ordinal();
        iterator = this.q(n9);
        if (iterator != null) {
            iterator = iterator.entrySet().iterator();
            while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                object2 = iterator.next();
                object = (String)object2.getKey();
                if ((object2 = (String)object2.getValue()) == null) {
                    object2 = string2;
                }
                hashMap.put(object, object2);
            }
        }
        iterator = com.transsion.baselib.helper.a.a;
        n8 = this.i.ordinal();
        object2 = this.w(n8);
        ((com.transsion.baselib.helper.a)((Object)iterator)).e((String)object2, hashMap);
    }

    public void I(PostSubjectItem iterator, int n8, String string2) {
        Intrinsics.h(iterator, "postSubjectItem");
        Intrinsics.h(string2, "subPageName");
        HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
        Object object = ((PostSubjectItem)((Object)iterator)).getSubject();
        String string3 = "";
        if (object == null || (object = ((Subject)object).getSubjectId()) == null) {
            object = string3;
        }
        String string4 = "subject_id";
        hashMap.put(string4, object);
        object = ((PostSubjectItem)((Object)iterator)).getSubject();
        object = object != null ? ((Subject)object).getHasResource() : null;
        object = String.valueOf(object);
        String string5 = "has_resource";
        hashMap.put(string5, object);
        object = ((PostSubjectItem)((Object)iterator)).getPostId();
        if (object == null) {
            object = string3;
        }
        string5 = "post_id";
        hashMap.put(string5, object);
        object = ((PostSubjectItem)((Object)iterator)).getMedia();
        if (object == null || (object = ((Media)object).getMediaType()) == null) {
            object = MediaType.TEXT.getValue();
        }
        string5 = "post_media_type";
        hashMap.put(string5, object);
        object = ((PostSubjectItem)((Object)iterator)).getGroup();
        if (object == null || (object = ((Group)object).getGroupId()) == null) {
            object = string3;
        }
        string5 = "group_id";
        hashMap.put(string5, object);
        object = ((PostSubjectItem)((Object)iterator)).getSubject();
        if (object == null || (object = ((Subject)object).getSubjectId()) == null) {
            object = string3;
        }
        hashMap.put(string4, object);
        object = ((PostSubjectItem)((Object)iterator)).getTitle();
        if (object == null) {
            object = string3;
        }
        string4 = "title";
        hashMap.put(string4, object);
        object = ((PostSubjectItem)((Object)iterator)).getLink();
        if (object == null || (object = ((Link)object).getUrl()) == null) {
            object = string3;
        }
        string4 = "link_url";
        hashMap.put(string4, object);
        object = ((PostSubjectItem)((Object)iterator)).getUser();
        if (object == null || (object = ((User)object).getUserId()) == null) {
            object = string3;
        }
        string4 = "avatar_user_id";
        hashMap.put(string4, object);
        object = "sequence";
        Object object2 = String.valueOf(n8);
        hashMap.put(object, object2);
        iterator = ((PostSubjectItem)((Object)iterator)).getOps();
        if (iterator == null) {
            iterator = string3;
        }
        hashMap.put("ops", iterator);
        object2 = this.h;
        hashMap.put("page_from", object2);
        object2 = "item";
        hashMap.put("module_name", object2);
        hashMap.put("subpage_name", string2);
        int n9 = this.i.ordinal();
        iterator = this.q(n9);
        if (iterator != null) {
            iterator = iterator.entrySet().iterator();
            while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                object2 = iterator.next();
                string2 = (String)object2.getKey();
                if ((object2 = (String)object2.getValue()) == null) {
                    object2 = string3;
                }
                hashMap.put(string2, object2);
            }
        }
        iterator = com.transsion.baselib.helper.a.a;
        n8 = this.i.ordinal();
        object2 = this.w(n8);
        ((com.transsion.baselib.helper.a)((Object)iterator)).f((String)object2, hashMap);
    }

    public void J(PostSubjectItem postSubjectItem, int n8, String string2, String string3) {
        Intrinsics.h(postSubjectItem, "postSubjectItem");
        Intrinsics.h(string2, "moduleName");
        Intrinsics.h(string3, "subPageName");
        Object object = postSubjectItem.getLink();
        object = object != null ? ((Link)object).getUrl() : null;
        this.K(postSubjectItem, n8, string2, (String)object, string3);
    }

    public void K(PostSubjectItem iterator, int n8, String string2, String string3, String object) {
        Intrinsics.h(iterator, "postSubjectItem");
        Intrinsics.h(string2, "moduleName");
        HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
        String string4 = "module_name";
        hashMap.put(string4, string2);
        string2 = "";
        if (object == null) {
            object = string2;
        }
        string4 = "subpage_name";
        hashMap.put(string4, object);
        object = ((PostSubjectItem)((Object)iterator)).getSubject();
        if (object == null || (object = ((Subject)object).getSubjectId()) == null) {
            object = string2;
        }
        string4 = "subject_id";
        hashMap.put(string4, object);
        object = ((PostSubjectItem)((Object)iterator)).getSubject();
        object = object != null ? ((Subject)object).getHasResource() : null;
        object = String.valueOf(object);
        string4 = "has_resource";
        hashMap.put(string4, object);
        object = ((PostSubjectItem)((Object)iterator)).getPostId();
        if (object == null) {
            object = string2;
        }
        string4 = "post_id";
        hashMap.put(string4, object);
        object = ((PostSubjectItem)((Object)iterator)).getMedia();
        if (object == null || (object = ((Media)object).getMediaType()) == null) {
            object = MediaType.TEXT.getValue();
        }
        string4 = "post_media_type";
        hashMap.put(string4, object);
        object = ((PostSubjectItem)((Object)iterator)).getItemType();
        if (object == null) {
            object = PostItemType.SUBJECT.getValue();
        }
        String string5 = "item_type";
        hashMap.put(string5, object);
        object = ((PostSubjectItem)((Object)iterator)).getMedia();
        if (object == null || (object = ((Media)object).getMediaType()) == null) {
            object = MediaType.TEXT.getValue();
        }
        hashMap.put(string4, object);
        object = ((PostSubjectItem)((Object)iterator)).getGroup();
        if (object == null || (object = ((Group)object).getGroupId()) == null) {
            object = string2;
        }
        string4 = "group_id";
        hashMap.put(string4, object);
        object = ((PostSubjectItem)((Object)iterator)).getTitle();
        if (object == null) {
            object = string2;
        }
        string4 = "title";
        hashMap.put(string4, object);
        if (string3 == null) {
            string3 = string2;
        }
        object = "link_url";
        hashMap.put(object, string3);
        string3 = ((PostSubjectItem)((Object)iterator)).getOps();
        if (string3 == null) {
            string3 = string2;
        }
        hashMap.put("ops", string3);
        string3 = "page_from";
        object = this.h;
        hashMap.put(string3, object);
        iterator = ((PostSubjectItem)((Object)iterator)).getUser();
        if (iterator == null || (iterator = ((User)((Object)iterator)).getUserId()) == null) {
            iterator = string2;
        }
        string3 = "avatar_user_id";
        hashMap.put(string3, iterator);
        Object object2 = String.valueOf(n8);
        hashMap.put("sequence", object2);
        int n9 = this.i.ordinal();
        iterator = this.u(n9);
        if (iterator != null) {
            iterator = iterator.entrySet().iterator();
            while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                object2 = iterator.next();
                string3 = (String)object2.getKey();
                if ((object2 = (String)object2.getValue()) == null) {
                    object2 = string2;
                }
                hashMap.put(string3, object2);
            }
        }
        iterator = com.transsion.baselib.helper.a.a;
        n8 = this.i.ordinal();
        object2 = this.w(n8);
        ((com.transsion.baselib.helper.a)((Object)iterator)).g((String)object2, hashMap);
    }

    public final void M(PostRankType postRankType) {
        Intrinsics.h((Object)postRankType, "<set-?>");
        this.i = postRankType;
    }

    public final void N(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.h = string2;
    }

    public final void m(String string2) {
        n0 n02 = u0.a(this);
        AbsSubjectListViewModel$deletePost$1 absSubjectListViewModel$deletePost$1 = new AbsSubjectListViewModel$deletePost$1(string2, this, null);
        kotlinx.coroutines.i.d(n02, null, null, absSubjectListViewModel$deletePost$1, 3, null);
    }

    public final LiveData n() {
        return this.o();
    }

    protected final b0 o() {
        return (b0)this.d.getValue();
    }

    public final b0 p() {
        return (b0)this.g.getValue();
    }

    public Map q(int n8) {
        return null;
    }

    public final LiveData r() {
        return this.s();
    }

    protected final b0 s() {
        return (b0)this.f.getValue();
    }

    public final PostRankType t() {
        return this.i;
    }

    public Map u(int n8) {
        return null;
    }

    public final String v() {
        return this.h;
    }

    public String w(int n8) {
        return "";
    }

    public final LiveData x() {
        return this.y();
    }

    protected final b0 y() {
        return (b0)this.c.getValue();
    }
}

