package com.transsion.usercenter.setting.labelsfeedback.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.therouter.TheRouter;
import com.transsion.usercenter.R$string;
import com.transsnet.loginapi.ILoginApi;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import nh.m;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u0014\u0010:\u001a\u00020;2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,J\u0006\u0010<\u001a\u00020\nJ\u0016\u0010=\u001a\u00020;2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR\u001e\u0010\f\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b!\u0010\u001b\"\u0004\b\"\u0010\u001dR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010%R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0016\"\u0004\b'\u0010%R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0016R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010%R&\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0011\u00104\u001a\u0002058F¢\u0006\u0006\u001a\u0004\b6\u00107R\u0013\u00108\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b9\u0010\u001b¨\u0006A"}, d2 = {"Lcom/transsion/usercenter/setting/labelsfeedback/model/FbDataModel;", "Landroid/os/Parcelable;", "tv", "Lcom/transsion/usercenter/setting/labelsfeedback/model/FbTvData;", "pageName", "", "subjectId", "contact", "Lcom/transsion/usercenter/setting/labelsfeedback/model/FBContact;", "selectedIndex", "", "selectedId", "innerSelectedIndex", "content", "imagePath", "ugcVideoId", "tempBucket", "<init>", "(Lcom/transsion/usercenter/setting/labelsfeedback/model/FbTvData;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/usercenter/setting/labelsfeedback/model/FBContact;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTv", "()Lcom/transsion/usercenter/setting/labelsfeedback/model/FbTvData;", "getPageName", "()Ljava/lang/String;", "getSubjectId", "getContact", "()Lcom/transsion/usercenter/setting/labelsfeedback/model/FBContact;", "getSelectedIndex", "()Ljava/lang/Integer;", "setSelectedIndex", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getSelectedId", "setSelectedId", "getInnerSelectedIndex", "setInnerSelectedIndex", "getContent", "setContent", "(Ljava/lang/String;)V", "getImagePath", "setImagePath", "getUgcVideoId", "getTempBucket", "setTempBucket", "options", "", "Lcom/transsion/usercenter/setting/labelsfeedback/model/FbOption;", "getOptions$annotations", "()V", "getOptions", "()Ljava/util/List;", "setOptions", "(Ljava/util/List;)V", "canSubmit", "", "getCanSubmit", "()Z", "tips", "getTips", "fillOption", "", "describeContents", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class FbDataModel implements Parcelable {
    public static final Parcelable.Creator<FbDataModel> CREATOR = new a();
    private final FBContact contact;
    private String content;
    private String imagePath;
    private Integer innerSelectedIndex;
    private transient List<FbOption> options;
    private final String pageName;
    private Integer selectedId;
    private Integer selectedIndex;
    private final String subjectId;
    private String tempBucket;

    /* renamed from: tv  reason: collision with root package name */
    private final FbTvData f69562tv;
    private final String ugcVideoId;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final FbDataModel createFromParcel(Parcel parcel) {
            FbTvData fbTvData;
            Integer num;
            Integer num2;
            Integer num3;
            Intrinsics.h(parcel, "parcel");
            if (parcel.readInt() == 0) {
                fbTvData = null;
            } else {
                fbTvData = FbTvData.CREATOR.createFromParcel(parcel);
            }
            FbTvData fbTvData2 = fbTvData;
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            FBContact createFromParcel = FBContact.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                num2 = null;
            } else {
                num2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                num3 = null;
            } else {
                num3 = Integer.valueOf(parcel.readInt());
            }
            return new FbDataModel(fbTvData2, readString, readString2, createFromParcel, num, num2, num3, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final FbDataModel[] newArray(int i11) {
            return new FbDataModel[i11];
        }
    }

    public FbDataModel(FbTvData fbTvData, String str, String str2, FBContact fBContact, Integer num, Integer num2, Integer num3, String str3, String str4, String str5, String str6) {
        Intrinsics.h(str, "pageName");
        Intrinsics.h(fBContact, "contact");
        this.f69562tv = fbTvData;
        this.pageName = str;
        this.subjectId = str2;
        this.contact = fBContact;
        this.selectedIndex = num;
        this.selectedId = num2;
        this.innerSelectedIndex = num3;
        this.content = str3;
        this.imagePath = str4;
        this.ugcVideoId = str5;
        this.tempBucket = str6;
        this.options = CollectionsKt.l();
    }

    public final int describeContents() {
        return 0;
    }

    public final void fillOption(List<FbOption> list) {
        Intrinsics.h(list, "options");
        this.options = list;
        ILoginApi iLoginApi = (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
        if (iLoginApi != null && this.contact.getCountry() == null) {
            this.contact.setCountry(iLoginApi.e());
        }
        Integer num = this.selectedIndex;
        if (num != null) {
            list.get(num.intValue()).setSelectedIndex(this.innerSelectedIndex);
        }
    }

    public final boolean getCanSubmit() {
        int i11;
        String str = this.content;
        if (str != null) {
            i11 = str.length();
        } else {
            i11 = 0;
        }
        if (i11 > 0 || this.selectedId != null) {
            return true;
        }
        return false;
    }

    public final FBContact getContact() {
        return this.contact;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getImagePath() {
        return this.imagePath;
    }

    public final Integer getInnerSelectedIndex() {
        return this.innerSelectedIndex;
    }

    public final List<FbOption> getOptions() {
        return this.options;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final Integer getSelectedId() {
        return this.selectedId;
    }

    public final Integer getSelectedIndex() {
        return this.selectedIndex;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getTempBucket() {
        return this.tempBucket;
    }

    public final Integer getTips() {
        if (!m.f34545a.e()) {
            return Integer.valueOf(R$string.user_setting_feedback_upload_fail);
        }
        if (this.contact.getNeedCountry()) {
            return Integer.valueOf(R$string.feedback_please_input_country_code);
        }
        return null;
    }

    public final FbTvData getTv() {
        return this.f69562tv;
    }

    public final String getUgcVideoId() {
        return this.ugcVideoId;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setImagePath(String str) {
        this.imagePath = str;
    }

    public final void setInnerSelectedIndex(Integer num) {
        this.innerSelectedIndex = num;
    }

    public final void setOptions(List<FbOption> list) {
        Intrinsics.h(list, "<set-?>");
        this.options = list;
    }

    public final void setSelectedId(Integer num) {
        this.selectedId = num;
    }

    public final void setSelectedIndex(Integer num) {
        this.selectedIndex = num;
    }

    public final void setTempBucket(String str) {
        this.tempBucket = str;
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        FbTvData fbTvData = this.f69562tv;
        if (fbTvData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            fbTvData.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.pageName);
        parcel.writeString(this.subjectId);
        this.contact.writeToParcel(parcel, i11);
        Integer num = this.selectedIndex;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Integer num2 = this.selectedId;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        Integer num3 = this.innerSelectedIndex;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num3.intValue());
        }
        parcel.writeString(this.content);
        parcel.writeString(this.imagePath);
        parcel.writeString(this.ugcVideoId);
        parcel.writeString(this.tempBucket);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ FbDataModel(com.transsion.usercenter.setting.labelsfeedback.model.FbTvData r16, java.lang.String r17, java.lang.String r18, com.transsion.usercenter.setting.labelsfeedback.model.FBContact r19, java.lang.Integer r20, java.lang.Integer r21, java.lang.Integer r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, int r27, kotlin.jvm.internal.DefaultConstructorMarker r28) {
        /*
            r15 = this;
            r0 = r27
            r1 = r0 & 16
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r8 = r2
            goto L_0x000b
        L_0x0009:
            r8 = r20
        L_0x000b:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0011
            r9 = r2
            goto L_0x0013
        L_0x0011:
            r9 = r21
        L_0x0013:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0019
            r10 = r2
            goto L_0x001b
        L_0x0019:
            r10 = r22
        L_0x001b:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L_0x0021
            r11 = r2
            goto L_0x0023
        L_0x0021:
            r11 = r23
        L_0x0023:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x0029
            r12 = r2
            goto L_0x002b
        L_0x0029:
            r12 = r24
        L_0x002b:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L_0x0031
            r13 = r2
            goto L_0x0033
        L_0x0031:
            r13 = r25
        L_0x0033:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L_0x0039
            r14 = r2
            goto L_0x003b
        L_0x0039:
            r14 = r26
        L_0x003b:
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r7 = r19
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel.<init>(com.transsion.usercenter.setting.labelsfeedback.model.FbTvData, java.lang.String, java.lang.String, com.transsion.usercenter.setting.labelsfeedback.model.FBContact, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public static /* synthetic */ void getOptions$annotations() {
    }
}
