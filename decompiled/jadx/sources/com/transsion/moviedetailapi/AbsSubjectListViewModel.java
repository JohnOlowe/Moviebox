package com.transsion.moviedetailapi;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Link;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.moviedetailapi.p007enum.PostListSource;
import com.transsion.moviedetailapi.p007enum.ProfileSubSource;
import com.transsion.web.api.WebConstants;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import zg.c;

/* compiled from: source */
public abstract class AbsSubjectListViewModel extends b {

    /* renamed from: j  reason: collision with root package name */
    public static final a f1975j = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f1976b = LazyKt.a(LazyThreadSafetyMode.NONE, new a());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f1977c = LazyKt.b(new b());

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f1978d = LazyKt.b(new c());

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f1979e = LazyKt.b(new d());

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f1980f = LazyKt.b(new e());

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f1981g = LazyKt.b(new f());

    /* renamed from: h  reason: collision with root package name */
    private String f1982h = "";

    /* renamed from: i  reason: collision with root package name */
    private PostRankType f1983i = PostRankType.POST_RANK_TYPE_DEFAULT;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AbsSubjectListViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public static final b0 D() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 G() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final kn.a L() {
        return (kn.a) c.f2522e.a().h(kn.a.class);
    }

    /* access modifiers changed from: private */
    public static final b0 j() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 k() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 l() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public final kn.a z() {
        return (kn.a) this.f1976b.getValue();
    }

    public abstract PostListSource A();

    public ProfileSubSource B() {
        return null;
    }

    public void C(String str, int i11) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new AbsSubjectListViewModel$like$1(str, i11, this, (Continuation<? super AbsSubjectListViewModel$like$1>) null), 3, (Object) null);
    }

    public abstract void E(boolean z10);

    public abstract void F(Bundle bundle);

    public void H(PostSubjectItem postSubjectItem, int i11) {
        String str;
        Boolean bool;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Intrinsics.h(postSubjectItem, "postSubjectItem");
        HashMap hashMap = new HashMap();
        Subject subject = postSubjectItem.getSubject();
        if (subject == null || (str = subject.getSubjectId()) == null) {
            str = "";
        }
        hashMap.put("subject_id", str);
        Subject subject2 = postSubjectItem.getSubject();
        if (subject2 != null) {
            bool = subject2.getHasResource();
        } else {
            bool = null;
        }
        hashMap.put("has_resource", String.valueOf(bool));
        String postId = postSubjectItem.getPostId();
        if (postId == null) {
            postId = "";
        }
        hashMap.put("post_id", postId);
        Media media = postSubjectItem.getMedia();
        if (media == null || (str2 = media.getMediaType()) == null) {
            str2 = MediaType.TEXT.getValue();
        }
        hashMap.put("post_media_type", str2);
        Group group = postSubjectItem.getGroup();
        if (group == null || (str3 = group.getGroupId()) == null) {
            str3 = "";
        }
        hashMap.put("group_id", str3);
        Subject subject3 = postSubjectItem.getSubject();
        if (subject3 == null || (str4 = subject3.getSubjectId()) == null) {
            str4 = "";
        }
        hashMap.put("subject_id", str4);
        String content = postSubjectItem.getContent();
        if (content == null) {
            content = "";
        }
        hashMap.put("link_url", content);
        Link link = postSubjectItem.getLink();
        if (link == null || (str5 = link.getUrl()) == null) {
            str5 = "";
        }
        hashMap.put("link_url", str5);
        User user = postSubjectItem.getUser();
        if (user == null || (str6 = user.getUserId()) == null) {
            str6 = "";
        }
        hashMap.put("avatar_user_id", str6);
        hashMap.put("sequence", String.valueOf(i11));
        String ops = postSubjectItem.getOps();
        if (ops == null) {
            ops = "";
        }
        hashMap.put("ops", ops);
        hashMap.put(WebConstants.PAGE_FROM, this.f1982h);
        Map q11 = q(this.f1983i.ordinal());
        if (q11 != null) {
            for (Map.Entry entry : q11.entrySet()) {
                String str7 = (String) entry.getKey();
                String str8 = (String) entry.getValue();
                if (str8 == null) {
                    str8 = "";
                }
                hashMap.put(str7, str8);
            }
        }
        com.transsion.baselib.helper.a.f52514a.e(w(this.f1983i.ordinal()), hashMap);
    }

    public void I(PostSubjectItem postSubjectItem, int i11, String str) {
        String str2;
        Boolean bool;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Intrinsics.h(postSubjectItem, "postSubjectItem");
        Intrinsics.h(str, "subPageName");
        HashMap hashMap = new HashMap();
        Subject subject = postSubjectItem.getSubject();
        if (subject == null || (str2 = subject.getSubjectId()) == null) {
            str2 = "";
        }
        hashMap.put("subject_id", str2);
        Subject subject2 = postSubjectItem.getSubject();
        if (subject2 != null) {
            bool = subject2.getHasResource();
        } else {
            bool = null;
        }
        hashMap.put("has_resource", String.valueOf(bool));
        String postId = postSubjectItem.getPostId();
        if (postId == null) {
            postId = "";
        }
        hashMap.put("post_id", postId);
        Media media = postSubjectItem.getMedia();
        if (media == null || (str3 = media.getMediaType()) == null) {
            str3 = MediaType.TEXT.getValue();
        }
        hashMap.put("post_media_type", str3);
        Group group = postSubjectItem.getGroup();
        if (group == null || (str4 = group.getGroupId()) == null) {
            str4 = "";
        }
        hashMap.put("group_id", str4);
        Subject subject3 = postSubjectItem.getSubject();
        if (subject3 == null || (str5 = subject3.getSubjectId()) == null) {
            str5 = "";
        }
        hashMap.put("subject_id", str5);
        String title = postSubjectItem.getTitle();
        if (title == null) {
            title = "";
        }
        hashMap.put(CampaignEx.JSON_KEY_TITLE, title);
        Link link = postSubjectItem.getLink();
        if (link == null || (str6 = link.getUrl()) == null) {
            str6 = "";
        }
        hashMap.put("link_url", str6);
        User user = postSubjectItem.getUser();
        if (user == null || (str7 = user.getUserId()) == null) {
            str7 = "";
        }
        hashMap.put("avatar_user_id", str7);
        hashMap.put("sequence", String.valueOf(i11));
        String ops = postSubjectItem.getOps();
        if (ops == null) {
            ops = "";
        }
        hashMap.put("ops", ops);
        hashMap.put(WebConstants.PAGE_FROM, this.f1982h);
        hashMap.put("module_name", WebConstants.FIELD_ITEM);
        hashMap.put("subpage_name", str);
        Map q11 = q(this.f1983i.ordinal());
        if (q11 != null) {
            for (Map.Entry entry : q11.entrySet()) {
                String str8 = (String) entry.getKey();
                String str9 = (String) entry.getValue();
                if (str9 == null) {
                    str9 = "";
                }
                hashMap.put(str8, str9);
            }
        }
        com.transsion.baselib.helper.a.f52514a.f(w(this.f1983i.ordinal()), hashMap);
    }

    public void J(PostSubjectItem postSubjectItem, int i11, String str, String str2) {
        String str3;
        Intrinsics.h(postSubjectItem, "postSubjectItem");
        Intrinsics.h(str, "moduleName");
        Intrinsics.h(str2, "subPageName");
        Link link = postSubjectItem.getLink();
        if (link != null) {
            str3 = link.getUrl();
        } else {
            str3 = null;
        }
        K(postSubjectItem, i11, str, str3, str2);
    }

    public void K(PostSubjectItem postSubjectItem, int i11, String str, String str2, String str3) {
        String str4;
        Boolean bool;
        String str5;
        String str6;
        String str7;
        String str8;
        Intrinsics.h(postSubjectItem, "postSubjectItem");
        Intrinsics.h(str, "moduleName");
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", str);
        if (str3 == null) {
            str3 = "";
        }
        hashMap.put("subpage_name", str3);
        Subject subject = postSubjectItem.getSubject();
        if (subject == null || (str4 = subject.getSubjectId()) == null) {
            str4 = "";
        }
        hashMap.put("subject_id", str4);
        Subject subject2 = postSubjectItem.getSubject();
        if (subject2 != null) {
            bool = subject2.getHasResource();
        } else {
            bool = null;
        }
        hashMap.put("has_resource", String.valueOf(bool));
        String postId = postSubjectItem.getPostId();
        if (postId == null) {
            postId = "";
        }
        hashMap.put("post_id", postId);
        Media media = postSubjectItem.getMedia();
        if (media == null || (str5 = media.getMediaType()) == null) {
            str5 = MediaType.TEXT.getValue();
        }
        hashMap.put("post_media_type", str5);
        String itemType = postSubjectItem.getItemType();
        if (itemType == null) {
            itemType = PostItemType.SUBJECT.getValue();
        }
        hashMap.put("item_type", itemType);
        Media media2 = postSubjectItem.getMedia();
        if (media2 == null || (str6 = media2.getMediaType()) == null) {
            str6 = MediaType.TEXT.getValue();
        }
        hashMap.put("post_media_type", str6);
        Group group = postSubjectItem.getGroup();
        if (group == null || (str7 = group.getGroupId()) == null) {
            str7 = "";
        }
        hashMap.put("group_id", str7);
        String title = postSubjectItem.getTitle();
        if (title == null) {
            title = "";
        }
        hashMap.put(CampaignEx.JSON_KEY_TITLE, title);
        if (str2 == null) {
            str2 = "";
        }
        hashMap.put("link_url", str2);
        String ops = postSubjectItem.getOps();
        if (ops == null) {
            ops = "";
        }
        hashMap.put("ops", ops);
        hashMap.put(WebConstants.PAGE_FROM, this.f1982h);
        User user = postSubjectItem.getUser();
        if (user == null || (str8 = user.getUserId()) == null) {
            str8 = "";
        }
        hashMap.put("avatar_user_id", str8);
        hashMap.put("sequence", String.valueOf(i11));
        Map u11 = u(this.f1983i.ordinal());
        if (u11 != null) {
            for (Map.Entry entry : u11.entrySet()) {
                String str9 = (String) entry.getKey();
                String str10 = (String) entry.getValue();
                if (str10 == null) {
                    str10 = "";
                }
                hashMap.put(str9, str10);
            }
        }
        com.transsion.baselib.helper.a.f52514a.g(w(this.f1983i.ordinal()), hashMap);
    }

    public final void M(PostRankType postRankType) {
        Intrinsics.h(postRankType, "<set-?>");
        this.f1983i = postRankType;
    }

    public final void N(String str) {
        Intrinsics.h(str, "<set-?>");
        this.f1982h = str;
    }

    public final void m(String str) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new AbsSubjectListViewModel$deletePost$1(str, this, (Continuation<? super AbsSubjectListViewModel$deletePost$1>) null), 3, (Object) null);
    }

    public final LiveData n() {
        return o();
    }

    /* access modifiers changed from: protected */
    public final b0 o() {
        return (b0) this.f1978d.getValue();
    }

    public final b0 p() {
        return (b0) this.f1981g.getValue();
    }

    public Map q(int i11) {
        return null;
    }

    public final LiveData r() {
        return s();
    }

    /* access modifiers changed from: protected */
    public final b0 s() {
        return (b0) this.f1980f.getValue();
    }

    public final PostRankType t() {
        return this.f1983i;
    }

    public Map u(int i11) {
        return null;
    }

    public final String v() {
        return this.f1982h;
    }

    public String w(int i11) {
        return "";
    }

    public final LiveData x() {
        return y();
    }

    /* access modifiers changed from: protected */
    public final b0 y() {
        return (b0) this.f1977c.getValue();
    }
}
