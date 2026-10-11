package com.transsion.home.hashtag;

import android.app.Application;
import androidx.annotation.Keep;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import bh.b;
import com.blankj.utilcode.util.o;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.gslb.Utils;
import com.transsion.home.R$string;
import com.transsion.home.bean.RefreshBaseDto;
import com.transsion.home.hashtag.model.HashTagItem;
import com.transsion.home.hashtag.model.HashTagItemType;
import com.transsion.home.hashtag.model.HashTagTab;
import com.transsion.home.net.HashTagListRequest;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCContentList;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import okhttp3.RequestBody;
import ol.a;
import zg.c;

/* compiled from: source */
public final class HashTagViewModel extends b {

    /* renamed from: b  reason: collision with root package name */
    private final Application f54615b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final a f54616c = ((a) c.f2522e.a().h(a.class));

    /* renamed from: d  reason: collision with root package name */
    private List f54617d = CollectionsKt.l();

    /* renamed from: e  reason: collision with root package name */
    private UGCVideoHashTag f54618e;

    /* renamed from: f  reason: collision with root package name */
    private List f54619f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public String f54620g = "ForYou";

    /* renamed from: h  reason: collision with root package name */
    private int f54621h;

    /* renamed from: i  reason: collision with root package name */
    private String f54622i;

    /* renamed from: j  reason: collision with root package name */
    private final Map f54623j = new LinkedHashMap();

    /* renamed from: k  reason: collision with root package name */
    private final Map f54624k = new LinkedHashMap();

    /* renamed from: l  reason: collision with root package name */
    private final Map f54625l = new LinkedHashMap();

    /* renamed from: m  reason: collision with root package name */
    private final Map f54626m = new LinkedHashMap();

    /* renamed from: n  reason: collision with root package name */
    private final Map f54627n = new LinkedHashMap();

    /* renamed from: o  reason: collision with root package name */
    private t1 f54628o;

    @Keep
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0002J\u0006\u0010\u0010\u001a\u00020\u0011J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/transsion/home/hashtag/HashTagViewModel$DeeplinkTag;", "", "tag", "", "title", "tagType", "referId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTag", "()Ljava/lang/String;", "getTitle", "getTagType", "getReferId", "mapTagType", "t", "toUgcTag", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoHashTag;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class DeeplinkTag {
        public static final int $stable = 0;
        @SerializedName("refer_id")
        private final String referId;
        @SerializedName("tag")
        private final String tag;
        @SerializedName("tag_type")
        private final String tagType;
        @SerializedName("title")
        private final String title;

        public DeeplinkTag() {
            this((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
        }

        public static /* synthetic */ DeeplinkTag copy$default(DeeplinkTag deeplinkTag, String str, String str2, String str3, String str4, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = deeplinkTag.tag;
            }
            if ((i11 & 2) != 0) {
                str2 = deeplinkTag.title;
            }
            if ((i11 & 4) != 0) {
                str3 = deeplinkTag.tagType;
            }
            if ((i11 & 8) != 0) {
                str4 = deeplinkTag.referId;
            }
            return deeplinkTag.copy(str, str2, str3, str4);
        }

        private final String mapTagType(String str) {
            if (str == null) {
                return str;
            }
            switch (str.hashCode()) {
                case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                    if (!str.equals("1")) {
                        return str;
                    }
                    return "TAG_GENRE";
                case 50:
                    if (!str.equals("2")) {
                        return str;
                    }
                    return "TAG_COUNTRY";
                case AD_REWARD_USER_VALUE:
                    if (!str.equals("3")) {
                        return str;
                    }
                    return "TAG_YEAR";
                case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                    if (!str.equals("4")) {
                        return str;
                    }
                    return "TAG_STAFF";
                default:
                    return str;
            }
        }

        public final String component1() {
            return this.tag;
        }

        public final String component2() {
            return this.title;
        }

        public final String component3() {
            return this.tagType;
        }

        public final String component4() {
            return this.referId;
        }

        public final DeeplinkTag copy(String str, String str2, String str3, String str4) {
            return new DeeplinkTag(str, str2, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DeeplinkTag)) {
                return false;
            }
            DeeplinkTag deeplinkTag = (DeeplinkTag) obj;
            if (Intrinsics.c(this.tag, deeplinkTag.tag) && Intrinsics.c(this.title, deeplinkTag.title) && Intrinsics.c(this.tagType, deeplinkTag.tagType) && Intrinsics.c(this.referId, deeplinkTag.referId)) {
                return true;
            }
            return false;
        }

        public final String getReferId() {
            return this.referId;
        }

        public final String getTag() {
            return this.tag;
        }

        public final String getTagType() {
            return this.tagType;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int i11;
            int i12;
            int i13;
            String str = this.tag;
            int i14 = 0;
            if (str == null) {
                i11 = 0;
            } else {
                i11 = str.hashCode();
            }
            int i15 = i11 * 31;
            String str2 = this.title;
            if (str2 == null) {
                i12 = 0;
            } else {
                i12 = str2.hashCode();
            }
            int i16 = (i15 + i12) * 31;
            String str3 = this.tagType;
            if (str3 == null) {
                i13 = 0;
            } else {
                i13 = str3.hashCode();
            }
            int i17 = (i16 + i13) * 31;
            String str4 = this.referId;
            if (str4 != null) {
                i14 = str4.hashCode();
            }
            return i17 + i14;
        }

        public String toString() {
            String str = this.tag;
            String str2 = this.title;
            String str3 = this.tagType;
            String str4 = this.referId;
            return "DeeplinkTag(tag=" + str + ", title=" + str2 + ", tagType=" + str3 + ", referId=" + str4 + ")";
        }

        public final UGCVideoHashTag toUgcTag() {
            String str;
            String str2 = this.title;
            if (str2 == null || str2.length() == 0) {
                String str3 = this.tag;
                if (str3 == null) {
                    str3 = "";
                }
                str = Utils.SEPARATOR + str3;
            } else {
                str = this.title;
            }
            return new UGCVideoHashTag(this.tag, str, mapTagType(this.tagType), this.referId, (String) null);
        }

        public DeeplinkTag(String str, String str2, String str3, String str4) {
            this.tag = str;
            this.title = str2;
            this.tagType = str3;
            this.referId = str4;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ DeeplinkTag(String str, String str2, String str3, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4);
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/transsion/home/hashtag/HashTagViewModel$HashtagPayload;", "", "type", "", "mainHashtag", "Lcom/transsion/home/hashtag/HashTagViewModel$DeeplinkTag;", "subHashtag", "", "<init>", "(Ljava/lang/String;Lcom/transsion/home/hashtag/HashTagViewModel$DeeplinkTag;Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "getMainHashtag", "()Lcom/transsion/home/hashtag/HashTagViewModel$DeeplinkTag;", "getSubHashtag", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class HashtagPayload {
        public static final int $stable = 8;
        @SerializedName("main_hashtag")
        private final DeeplinkTag mainHashtag;
        @SerializedName("sub_hashtag")
        private final List<DeeplinkTag> subHashtag;
        @SerializedName("type")
        private final String type;

        public HashtagPayload() {
            this((String) null, (DeeplinkTag) null, (List) null, 7, (DefaultConstructorMarker) null);
        }

        public static /* synthetic */ HashtagPayload copy$default(HashtagPayload hashtagPayload, String str, DeeplinkTag deeplinkTag, List<DeeplinkTag> list, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = hashtagPayload.type;
            }
            if ((i11 & 2) != 0) {
                deeplinkTag = hashtagPayload.mainHashtag;
            }
            if ((i11 & 4) != 0) {
                list = hashtagPayload.subHashtag;
            }
            return hashtagPayload.copy(str, deeplinkTag, list);
        }

        public final String component1() {
            return this.type;
        }

        public final DeeplinkTag component2() {
            return this.mainHashtag;
        }

        public final List<DeeplinkTag> component3() {
            return this.subHashtag;
        }

        public final HashtagPayload copy(String str, DeeplinkTag deeplinkTag, List<DeeplinkTag> list) {
            return new HashtagPayload(str, deeplinkTag, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HashtagPayload)) {
                return false;
            }
            HashtagPayload hashtagPayload = (HashtagPayload) obj;
            if (Intrinsics.c(this.type, hashtagPayload.type) && Intrinsics.c(this.mainHashtag, hashtagPayload.mainHashtag) && Intrinsics.c(this.subHashtag, hashtagPayload.subHashtag)) {
                return true;
            }
            return false;
        }

        public final DeeplinkTag getMainHashtag() {
            return this.mainHashtag;
        }

        public final List<DeeplinkTag> getSubHashtag() {
            return this.subHashtag;
        }

        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            int i11;
            int i12;
            String str = this.type;
            int i13 = 0;
            if (str == null) {
                i11 = 0;
            } else {
                i11 = str.hashCode();
            }
            int i14 = i11 * 31;
            DeeplinkTag deeplinkTag = this.mainHashtag;
            if (deeplinkTag == null) {
                i12 = 0;
            } else {
                i12 = deeplinkTag.hashCode();
            }
            int i15 = (i14 + i12) * 31;
            List<DeeplinkTag> list = this.subHashtag;
            if (list != null) {
                i13 = list.hashCode();
            }
            return i15 + i13;
        }

        public String toString() {
            String str = this.type;
            DeeplinkTag deeplinkTag = this.mainHashtag;
            List<DeeplinkTag> list = this.subHashtag;
            return "HashtagPayload(type=" + str + ", mainHashtag=" + deeplinkTag + ", subHashtag=" + list + ")";
        }

        public HashtagPayload(String str, DeeplinkTag deeplinkTag, List<DeeplinkTag> list) {
            this.type = str;
            this.mainHashtag = deeplinkTag;
            this.subHashtag = list;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ HashtagPayload(String str, DeeplinkTag deeplinkTag, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : deeplinkTag, (i11 & 4) != 0 ? null : list);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HashTagViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
        this.f54615b = application;
    }

    private final List h(Set set, boolean z10) {
        Collection collection;
        if (!z10 || (collection = this.f54619f) == null || collection.isEmpty()) {
            return null;
        }
        return CollectionsKt.e(new HashTagItem(HashTagItemType.TAGS, this.f54619f, CollectionsKt.R0(set), (UGCVideo) null, (UGCCollection) null, (UGCVerticalRank) null, 56, (DefaultConstructorMarker) null));
    }

    private final List i(List list, Set set, boolean z10) {
        Integer num;
        if (!z10) {
            return list;
        }
        List c11 = CollectionsKt.c();
        Collection collection = this.f54619f;
        if (collection != null && !collection.isEmpty()) {
            c11.add(new HashTagItem(HashTagItemType.TAGS, this.f54619f, CollectionsKt.R0(set), (UGCVideo) null, (UGCCollection) null, (UGCVerticalRank) null, 56, (DefaultConstructorMarker) null));
            a.C0299a aVar = lg.a.f27369a;
            List list2 = this.f54619f;
            if (list2 != null) {
                num = Integer.valueOf(list2.size());
            } else {
                num = null;
            }
            int size = set.size();
            a.C0299a.f(aVar, "HashTagViewModel", "buildFinalData: insert tags item, tags size=" + num + ", selected size=" + size, false, 4, (Object) null);
        }
        c11.addAll(list);
        return CollectionsKt.a(c11);
    }

    private final List j(Set set) {
        List c11 = CollectionsKt.c();
        UGCVideoHashTag uGCVideoHashTag = this.f54618e;
        if (uGCVideoHashTag != null) {
            c11.add(uGCVideoHashTag);
        }
        Collection collection = set;
        if (!collection.isEmpty()) {
            c11.addAll(collection);
        }
        return CollectionsKt.a(c11);
    }

    private final HashTagItem k(UGCContent uGCContent) {
        if (Intrinsics.c(uGCContent.getTopicType(), "UGC_VIDEO")) {
            UGCVideo video = uGCContent.getVideo();
            if (video != null) {
                return new HashTagItem(HashTagItemType.HASHTAG_CARD, (List) null, (List) null, video, (UGCCollection) null, (UGCVerticalRank) null, 54, (DefaultConstructorMarker) null);
            }
            return null;
        }
        a.C0299a aVar = lg.a.f27369a;
        String topicType = uGCContent.getTopicType();
        a.C0299a.z(aVar, "HashTagViewModel", "convertToHashTagItem: unknown or unsupported content type=" + topicType, false, 4, (Object) null);
        return null;
    }

    /* access modifiers changed from: private */
    public final RequestBody l(String str, int i11, Set set) {
        String j11 = o.j(new HashTagListRequest(i11, 20, j(set), this.f54622i, this.f54621h, str));
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "HashTagViewModel", "createRequestBody: request=" + j11, false, 4, (Object) null);
        b.a aVar2 = bh.b.f21719a;
        Intrinsics.e(j11);
        return aVar2.a(j11);
    }

    /* access modifiers changed from: private */
    public final void n(String str, Set set, boolean z10, String str2, String str3) {
        String str4 = str;
        boolean z11 = z10;
        Map map = this.f54626m;
        Object obj = map.get(str4);
        Integer num = null;
        if (obj == null) {
            obj = new b0((Object) null);
            map.put(str4, obj);
        }
        b0 b0Var = (b0) obj;
        List h11 = h(set, z11);
        a.C0299a aVar = lg.a.f27369a;
        if (h11 != null) {
            num = Integer.valueOf(h11.size());
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("handleError: errorMsg=");
        String str5 = str2;
        sb2.append(str5);
        sb2.append(", errorCode=");
        sb2.append(str3);
        sb2.append(", errorData size=");
        sb2.append(num);
        a.C0299a.f(aVar, "HashTagViewModel", sb2.toString(), false, 4, (Object) null);
        b0Var.n(new RefreshBaseDto(str5, str3, h11, "", z10));
        if (z11) {
            Map map2 = this.f54627n;
            Object obj2 = map2.get(str4);
            if (obj2 == null) {
                obj2 = new b0(Boolean.FALSE);
                map2.put(str4, obj2);
            }
            ((b0) obj2).n(Boolean.FALSE);
        }
    }

    /* access modifiers changed from: private */
    public final void o(String str, int i11, Set set, boolean z10, BaseDto baseDto) {
        if (!Intrinsics.c(baseDto.getCode(), "0") || baseDto.getData() == null) {
            a.C0299a aVar = lg.a.f27369a;
            String code = baseDto.getCode();
            String msg = baseDto.getMsg();
            aVar.i("HashTagViewModel", "loadHashTagList failed: code=" + code + ", msg=" + msg, true);
            String msg2 = baseDto.getMsg();
            if (msg2 == null) {
                msg2 = "";
            }
            String str2 = msg2;
            String code2 = baseDto.getCode();
            if (code2 == null) {
                code2 = TmcConstants.COLD_OPEN_TYPE;
            }
            n(str, set, z10, str2, code2);
            return;
        }
        p(str, i11, set, z10, (UGCContentList) baseDto.getData());
    }

    private final void p(String str, int i11, Set set, boolean z10, UGCContentList uGCContentList) {
        List<UGCContent> list;
        boolean z11;
        Pager pager;
        Boolean hasMore;
        String str2 = str;
        boolean z12 = z10;
        if (uGCContentList == null || (list = uGCContentList.getItems()) == null) {
            list = CollectionsKt.l();
        }
        ArrayList arrayList = new ArrayList();
        for (UGCContent k11 : list) {
            HashTagItem k12 = k(k11);
            if (k12 != null) {
                arrayList.add(k12);
            }
        }
        if (uGCContentList == null || (pager = uGCContentList.getPager()) == null || (hasMore = pager.getHasMore()) == null) {
            z11 = false;
        } else {
            z11 = hasMore.booleanValue();
        }
        this.f54625l.put(str2, Boolean.valueOf(z11));
        a.C0299a aVar = lg.a.f27369a;
        int size = arrayList.size();
        a.C0299a aVar2 = aVar;
        a.C0299a.f(aVar2, "HashTagViewModel", "loadHashTagList success, tabSort=" + str2 + ", page=" + i11 + ", size=" + size + ", hasMore=" + z11, false, 4, (Object) null);
        List i12 = i(arrayList, set, z12);
        int size2 = i12.size();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("loadHashTagList: finalData size=");
        sb2.append(size2);
        a.C0299a.f(aVar2, "HashTagViewModel", sb2.toString(), false, 4, (Object) null);
        Map map = this.f54626m;
        Object obj = map.get(str2);
        if (obj == null) {
            obj = new b0((Object) null);
            map.put(str2, obj);
        }
        ((b0) obj).n(new RefreshBaseDto("", "0", i12, "", z10));
        if (z12) {
            Map map2 = this.f54627n;
            Object obj2 = map2.get(str2);
            if (obj2 == null) {
                obj2 = new b0(Boolean.FALSE);
                map2.put(str2, obj2);
            }
            ((b0) obj2).n(Boolean.FALSE);
        }
    }

    private final void t(String str, boolean z10) {
        int i11;
        String str2 = str;
        Integer num = (Integer) this.f54624k.get(str2);
        if (num != null) {
            i11 = num.intValue();
        } else {
            i11 = 1;
        }
        int i12 = i11;
        Set set = (Set) this.f54623j.get(str2);
        if (set == null) {
            set = new LinkedHashSet();
        }
        Set set2 = set;
        a.C0299a aVar = lg.a.f27369a;
        int size = set2.size();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("loadHashTagList: start, tabSort=");
        sb2.append(str2);
        sb2.append(", page=");
        sb2.append(i12);
        sb2.append(", isRefresh=");
        boolean z11 = z10;
        sb2.append(z11);
        sb2.append(", selectedTags=");
        sb2.append(size);
        a.C0299a.f(aVar, "HashTagViewModel", sb2.toString(), false, 4, (Object) null);
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new HashTagViewModel$loadHashTagList$1(this, str, i12, set2, z11, (Continuation<? super HashTagViewModel$loadHashTagList$1>) null), 2, (Object) null);
    }

    private final void z(String str) {
        List list;
        Map map = this.f54626m;
        Object obj = map.get(str);
        HashTagItem hashTagItem = null;
        if (obj == null) {
            obj = new b0((Object) null);
            map.put(str, obj);
        }
        b0 b0Var = (b0) obj;
        RefreshBaseDto refreshBaseDto = (RefreshBaseDto) b0Var.f();
        if (refreshBaseDto == null || (list = (List) refreshBaseDto.getData()) == null) {
            list = CollectionsKt.l();
        }
        Iterable iterable = (Set) this.f54623j.get(str);
        if (iterable == null) {
            iterable = new LinkedHashSet();
        }
        Collection collection = this.f54619f;
        if (collection != null && !collection.isEmpty()) {
            hashTagItem = new HashTagItem(HashTagItemType.TAGS, this.f54619f, CollectionsKt.R0(iterable), (UGCVideo) null, (UGCCollection) null, (UGCVerticalRank) null, 56, (DefaultConstructorMarker) null);
        }
        if (hashTagItem != null) {
            Collection collection2 = list;
            if (collection2.isEmpty() || ((HashTagItem) list.get(0)).getType() != HashTagItemType.TAGS) {
                List c11 = CollectionsKt.c();
                c11.add(hashTagItem);
                c11.addAll(collection2);
                list = CollectionsKt.a(c11);
            } else {
                List c12 = CollectionsKt.c();
                c12.add(hashTagItem);
                c12.addAll(CollectionsKt.d0(list, 1));
                list = CollectionsKt.a(c12);
            }
        }
        b0Var.n(new RefreshBaseDto("", "0", list, "", true));
    }

    public final void A(String str) {
        Intrinsics.h(str, "tabSort");
        this.f54624k.put(str, 1);
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "HashTagViewModel", "refresh: tabSort=" + str + ", reset page to 1", false, 4, (Object) null);
        Map map = this.f54627n;
        Object obj = map.get(str);
        if (obj == null) {
            obj = new b0(Boolean.FALSE);
            map.put(str, obj);
        }
        ((b0) obj).n(Boolean.TRUE);
        t(str, true);
    }

    public final List m() {
        return this.f54617d;
    }

    public final boolean q(String str) {
        Intrinsics.h(str, "tabSort");
        Boolean bool = (Boolean) this.f54625l.get(str);
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final void r(UGCVideoHashTag uGCVideoHashTag, List list, int i11, String str) {
        ArrayList arrayList;
        String str2;
        boolean z10;
        UGCVideoHashTag uGCVideoHashTag2 = uGCVideoHashTag;
        int i12 = i11;
        String str3 = str;
        this.f54618e = uGCVideoHashTag2;
        Integer num = null;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object next : list) {
                String title = ((UGCVideoHashTag) next).getTitle();
                if (title == null || title.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    arrayList.add(next);
                }
            }
        } else {
            arrayList = null;
        }
        this.f54619f = arrayList;
        this.f54621h = i12;
        this.f54622i = str3;
        this.f54620g = "ForYou";
        a.C0299a aVar = lg.a.f27369a;
        if (uGCVideoHashTag2 != null) {
            str2 = uGCVideoHashTag.getTitle();
        } else {
            str2 = null;
        }
        if (list != null) {
            num = Integer.valueOf(list.size());
        }
        a.C0299a.f(aVar, "HashTagViewModel", "init: hashTag=" + str2 + ", hashTags size=" + num + ", tabId=" + i12 + ", ugcVideoId=" + str3, false, 4, (Object) null);
        String string = this.f54615b.getString(R$string.item_tab_hash_tag_for_you);
        Intrinsics.g(string, "getString(...)");
        HashTagTab hashTagTab = new HashTagTab("ForYou", string, true);
        String string2 = this.f54615b.getString(R$string.item_tab_hash_tag_most_viewed);
        Intrinsics.g(string2, "getString(...)");
        HashTagTab hashTagTab2 = new HashTagTab("MostViewed", string2, false, 4, (DefaultConstructorMarker) null);
        String string3 = this.f54615b.getString(R$string.item_tab_hash_tag_new);
        Intrinsics.g(string3, "getString(...)");
        List<HashTagTab> o11 = CollectionsKt.o(hashTagTab, hashTagTab2, new HashTagTab("New", string3, false, 4, (DefaultConstructorMarker) null));
        this.f54617d = o11;
        for (HashTagTab id2 : o11) {
            this.f54623j.put(id2.getId(), new LinkedHashSet());
        }
    }

    public final LiveData s(String str) {
        Intrinsics.h(str, "tabSort");
        Map map = this.f54626m;
        Object obj = map.get(str);
        if (obj == null) {
            obj = new b0((Object) null);
            map.put(str, obj);
        }
        return (LiveData) obj;
    }

    public final void u(String str) {
        int i11;
        Intrinsics.h(str, "tabSort");
        if (!q(str)) {
            a.C0299a.f(lg.a.f27369a, "HashTagViewModel", "loadMore: no more data, tabSort=" + str, false, 4, (Object) null);
            return;
        }
        Integer num = (Integer) this.f54624k.get(str);
        if (num != null) {
            i11 = num.intValue();
        } else {
            i11 = 1;
        }
        int i12 = i11 + 1;
        this.f54624k.put(str, Integer.valueOf(i12));
        a.C0299a.f(lg.a.f27369a, "HashTagViewModel", "loadMore: tabSort=" + str + ", page=" + i12, false, 4, (Object) null);
        t(str, false);
    }

    public final LiveData v(String str) {
        Intrinsics.h(str, "tabSort");
        Map map = this.f54627n;
        Object obj = map.get(str);
        if (obj == null) {
            obj = new b0(Boolean.FALSE);
            map.put(str, obj);
        }
        return (LiveData) obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v14, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v8, resolved type: java.util.List} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void w(java.lang.String r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            java.lang.String r2 = "tabSort"
            kotlin.jvm.internal.Intrinsics.h(r1, r2)
            lg.a$a r3 = lg.a.f27369a
            java.lang.String r2 = r0.f54620g
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "onTabSelected: tabSort="
            r4.append(r5)
            r4.append(r1)
            java.lang.String r5 = ", previous="
            r4.append(r5)
            r4.append(r2)
            java.lang.String r5 = r4.toString()
            r7 = 4
            r8 = 0
            java.lang.String r4 = "HashTagViewModel"
            r6 = 0
            lg.a.C0299a.f(r3, r4, r5, r6, r7, r8)
            java.util.List r2 = r0.f54617d
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = kotlin.collections.CollectionsKt.v(r2, r4)
            r3.<init>(r4)
            java.util.Iterator r2 = r2.iterator()
        L_0x0041:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0062
            java.lang.Object r4 = r2.next()
            r5 = r4
            com.transsion.home.hashtag.model.HashTagTab r5 = (com.transsion.home.hashtag.model.HashTagTab) r5
            java.lang.String r4 = r5.getId()
            boolean r8 = kotlin.jvm.internal.Intrinsics.c(r4, r1)
            r9 = 3
            r10 = 0
            r6 = 0
            r7 = 0
            com.transsion.home.hashtag.model.HashTagTab r4 = com.transsion.home.hashtag.model.HashTagTab.copy$default(r5, r6, r7, r8, r9, r10)
            r3.add(r4)
            goto L_0x0041
        L_0x0062:
            r0.f54617d = r3
            r0.f54620g = r1
            java.util.Map r2 = r0.f54626m
            java.lang.Object r3 = r2.get(r1)
            r4 = 0
            if (r3 != 0) goto L_0x0077
            androidx.lifecycle.b0 r3 = new androidx.lifecycle.b0
            r3.<init>(r4)
            r2.put(r1, r3)
        L_0x0077:
            androidx.lifecycle.b0 r3 = (androidx.lifecycle.b0) r3
            java.lang.Object r2 = r3.f()
            com.transsion.home.bean.RefreshBaseDto r2 = (com.transsion.home.bean.RefreshBaseDto) r2
            if (r2 == 0) goto L_0x0088
            java.lang.Object r2 = r2.getData()
            r4 = r2
            java.util.List r4 = (java.util.List) r4
        L_0x0088:
            r2 = r4
            java.util.Collection r2 = (java.util.Collection) r2
            if (r2 == 0) goto L_0x00b4
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0094
            goto L_0x00b4
        L_0x0094:
            lg.a$a r5 = lg.a.f27369a
            int r1 = r4.size()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "onTabSelected: data exists, size="
            r2.append(r3)
            r2.append(r1)
            java.lang.String r7 = r2.toString()
            r9 = 4
            r10 = 0
            java.lang.String r6 = "HashTagViewModel"
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            goto L_0x00dd
        L_0x00b4:
            lg.a$a r11 = lg.a.f27369a
            r15 = 4
            r16 = 0
            java.lang.String r12 = "HashTagViewModel"
            java.lang.String r13 = "onTabSelected: no data, start loading"
            r14 = 0
            lg.a.C0299a.f(r11, r12, r13, r14, r15, r16)
            java.util.Map r2 = r0.f54627n
            java.lang.Object r3 = r2.get(r1)
            if (r3 != 0) goto L_0x00d3
            androidx.lifecycle.b0 r3 = new androidx.lifecycle.b0
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            r3.<init>(r4)
            r2.put(r1, r3)
        L_0x00d3:
            androidx.lifecycle.b0 r3 = (androidx.lifecycle.b0) r3
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r3.n(r2)
            r17.A(r18)
        L_0x00dd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.hashtag.HashTagViewModel.w(java.lang.String):void");
    }

    public final void x(UGCVideoHashTag uGCVideoHashTag) {
        Object obj;
        UGCVideoHashTag uGCVideoHashTag2 = uGCVideoHashTag;
        Intrinsics.h(uGCVideoHashTag2, "tag");
        Set set = (Set) this.f54623j.get(this.f54620g);
        if (set == null) {
            set = new LinkedHashSet();
        }
        Iterator it = set.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.c(((UGCVideoHashTag) obj).getTag(), uGCVideoHashTag.getTag())) {
                break;
            }
        }
        UGCVideoHashTag uGCVideoHashTag3 = (UGCVideoHashTag) obj;
        if (uGCVideoHashTag3 != null) {
            set.remove(uGCVideoHashTag3);
            a.C0299a.f(lg.a.f27369a, "HashTagViewModel", "onTagClicked: unselect tag=" + uGCVideoHashTag.getTag() + ", tabSort=" + this.f54620g + ", current selected=" + set.size(), false, 4, (Object) null);
        } else {
            set.add(uGCVideoHashTag2);
            a.C0299a.f(lg.a.f27369a, "HashTagViewModel", "onTagClicked: select tag=" + uGCVideoHashTag.getTag() + ", tabSort=" + this.f54620g + ", current selected=" + set.size(), false, 4, (Object) null);
        }
        this.f54623j.put(this.f54620g, set);
        z(this.f54620g);
        t1 t1Var = this.f54628o;
        if (t1Var != null) {
            t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
        }
        a.C0299a.f(lg.a.f27369a, "HashTagViewModel", "onTagClicked: cancel previous debounce job, will refresh after 700ms", false, 4, (Object) null);
        this.f54628o = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new HashTagViewModel$onTagClicked$1(this, (Continuation<? super HashTagViewModel$onTagClicked$1>) null), 3, (Object) null);
    }

    public final Pair y(String str) {
        Object obj;
        UGCVideoHashTag uGCVideoHashTag;
        ArrayList arrayList;
        String str2;
        Integer num;
        List<DeeplinkTag> subHashtag;
        DeeplinkTag mainHashtag;
        Intrinsics.h(str, "raw");
        try {
            Result.Companion companion = Result.Companion;
            HashtagPayload hashtagPayload = (HashtagPayload) o.f().fromJson(str, HashtagPayload.class);
            if (hashtagPayload == null || (mainHashtag = hashtagPayload.getMainHashtag()) == null) {
                uGCVideoHashTag = null;
            } else {
                uGCVideoHashTag = mainHashtag.toUgcTag();
            }
            if (hashtagPayload == null || (subHashtag = hashtagPayload.getSubHashtag()) == null) {
                arrayList = null;
            } else {
                Iterable<DeeplinkTag> iterable = subHashtag;
                arrayList = new ArrayList(CollectionsKt.v(iterable, 10));
                for (DeeplinkTag ugcTag : iterable) {
                    arrayList.add(ugcTag.toUgcTag());
                }
            }
            a.C0299a aVar = lg.a.f27369a;
            if (uGCVideoHashTag != null) {
                str2 = uGCVideoHashTag.getTitle();
            } else {
                str2 = null;
            }
            if (arrayList != null) {
                num = Integer.valueOf(arrayList.size());
            } else {
                num = null;
            }
            a.C0299a.f(aVar, "HashTagViewModel", "parse hashtag json success: main=" + str2 + ", subs=" + num, false, 4, (Object) null);
            obj = Result.m1constructorimpl(new Pair(uGCVideoHashTag, arrayList));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r12 = Result.m4exceptionOrNullimpl(obj);
        if (r12 != null) {
            lg.a.f27369a.i("HashTagViewModel", "parse hashtag json failed: " + r12.getMessage(), true);
        }
        if (Result.m7isFailureimpl(obj)) {
            obj = null;
        }
        Pair pair = (Pair) obj;
        if (pair == null) {
            return new Pair(null, null);
        }
        return pair;
    }
}
