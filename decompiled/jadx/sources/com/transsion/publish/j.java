package com.transsion.publish;

import android.content.Context;
import android.content.Intent;
import com.hisavana.common.tracking.TrackingKey;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.GifBean;
import com.transsion.moviedetailapi.bean.LayoutStyle;
import com.transsion.moviedetailapi.bean.PlayUrl;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.SubjectDl;
import com.transsion.moviedetailapi.bean.SubjectGameInfo;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsion.publish.api.GroupBean;
import com.transsion.publish.api.IPublishApi;
import com.transsion.publish.ui.FilmReviewActivity;
import com.transsion.publish.ui.SelectImageActivity;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.mvel2.ast.ASTNode;

/* compiled from: source */
public final class j implements IPublishApi {
    public void a(Context context, String str, String str2, String str3) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, "groupId");
        Intrinsics.h(str2, "groupName");
        Intrinsics.h(str3, "groupImage");
        Intent intent = new Intent(context, FilmReviewActivity.class);
        intent.setFlags(ASTNode.DEOP);
        intent.putExtra("sourceType", 2);
        GroupBean groupBean = new GroupBean();
        groupBean.setGroupId(str);
        groupBean.setName(str2);
        groupBean.setAvatar(str3);
        intent.putExtra("group", groupBean);
        context.startActivity(intent);
    }

    public void b(Context context) {
        Intrinsics.h(context, "context");
        Intent intent = new Intent(context, FilmReviewActivity.class);
        intent.setFlags(ASTNode.DEOP);
        intent.putExtra("sourceType", 2);
        context.startActivity(intent);
    }

    public void c() {
        PublishManager.Companion.a().reset();
    }

    public boolean d() {
        return PublishManager.Companion.a().uploading();
    }

    public void e(Context context, String str, String str2, String str3, String str4, int i11) {
        Subject subject;
        Intent intent;
        Context context2 = context;
        String str5 = str;
        String str6 = str2;
        String str7 = str3;
        String str8 = str4;
        Intrinsics.h(context2, "context");
        Intrinsics.h(str5, "subjectId");
        Intrinsics.h(str6, "cover");
        Intrinsics.h(str7, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.h(str8, TrackingKey.DESCRIPTION);
        Intent intent2 = new Intent(context2, FilmReviewActivity.class);
        intent2.setFlags(ASTNode.DEOP);
        intent2.putExtra("sourceType", 2);
        intent2.putExtra("sourceMode", i11);
        Subject subject2 = new Subject((String) null, (Integer) null, (String) null, (String) null, (Cover) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, (String) null, (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (SubjectGameInfo) null, (String) null, (List) null, (String) null, (String) null, 0, (Long) null, (Integer) null, (LayoutStyle) null, (PlayUrl) null, (Boolean) null, (VipInfo) null, -1, 134217727, (DefaultConstructorMarker) null);
        if (subject2.getCover() == null) {
            Cover cover = r2;
            intent = intent2;
            Cover cover2 = new Cover(0, 0, 0, str2, "", "", (GifBean) null, (String) null, (String) null, 384, (DefaultConstructorMarker) null);
            subject = subject2;
            subject.setCover(cover);
        } else {
            subject = subject2;
            intent = intent2;
            Cover cover3 = subject.getCover();
            if (cover3 != null) {
                cover3.setUrl(str6);
            }
        }
        subject.setSubjectId(str5);
        subject.setTitle(str7);
        subject.setDescription(str8);
        intent.putExtra("subject", subject);
        context.startActivity(intent);
    }

    public boolean f() {
        return PublishManager.Companion.a().isFail();
    }

    public void g(Context context, String str, String str2, String str3, String str4, int i11) {
        Subject subject;
        Intent intent;
        Context context2 = context;
        String str5 = str;
        String str6 = str2;
        String str7 = str3;
        String str8 = str4;
        Intrinsics.h(context2, "context");
        Intrinsics.h(str5, "subjectId");
        Intrinsics.h(str6, "cover");
        Intrinsics.h(str7, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.h(str8, TrackingKey.DESCRIPTION);
        Intent intent2 = new Intent(context2, FilmReviewActivity.class);
        intent2.setFlags(ASTNode.DEOP);
        intent2.putExtra("sourceType", 1);
        intent2.putExtra("sourceMode", i11);
        Subject subject2 = new Subject((String) null, (Integer) null, (String) null, (String) null, (Cover) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, (String) null, (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (SubjectGameInfo) null, (String) null, (List) null, (String) null, (String) null, 0, (Long) null, (Integer) null, (LayoutStyle) null, (PlayUrl) null, (Boolean) null, (VipInfo) null, -1, 134217727, (DefaultConstructorMarker) null);
        if (subject2.getCover() == null) {
            Cover cover = r2;
            intent = intent2;
            Cover cover2 = new Cover(0, 0, 0, str2, "", "", (GifBean) null, (String) null, (String) null, 384, (DefaultConstructorMarker) null);
            subject = subject2;
            subject.setCover(cover);
        } else {
            subject = subject2;
            intent = intent2;
            Cover cover3 = subject.getCover();
            if (cover3 != null) {
                cover3.setUrl(str6);
            }
        }
        subject.setSubjectId(str5);
        subject.setTitle(str7);
        subject.setDescription(str8);
        intent.putExtra("subject", subject);
        context.startActivity(intent);
    }

    public Intent h(Context context) {
        Intrinsics.h(context, "context");
        Intent intent = new Intent(context, SelectImageActivity.class);
        intent.putExtra("key_type", 7);
        return intent;
    }
}
