/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.utils;

import androidx.collection.s;
import androidx.compose.foundation.e;
import com.transsion.lib_web.download_render.utils.FileScoreData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RenderStage {
    private boolean needReport;
    private long renderStartTime;
    private boolean renderWithDownload;
    private boolean reported;
    private String source;
    private FileScoreData stage1;
    private FileScoreData stage2;
    private FileScoreData stage3;
    private String type;
    private String url;

    public RenderStage(String string2, String string3, long l8, boolean bl, boolean bl2, boolean bl3, String string4, FileScoreData fileScoreData, FileScoreData fileScoreData2, FileScoreData fileScoreData3) {
        Intrinsics.h(string2, "url");
        Intrinsics.h(string3, "source");
        Intrinsics.h(string4, "type");
        Intrinsics.h(fileScoreData, "stage1");
        Intrinsics.h(fileScoreData2, "stage2");
        Intrinsics.h(fileScoreData3, "stage3");
        this.url = string2;
        this.source = string3;
        this.renderStartTime = l8;
        this.reported = bl;
        this.needReport = bl2;
        this.renderWithDownload = bl3;
        this.type = string4;
        this.stage1 = fileScoreData;
        this.stage2 = fileScoreData2;
        this.stage3 = fileScoreData3;
    }

    public /* synthetic */ RenderStage(String string2, String string3, long l8, boolean bl, boolean bl2, boolean bl3, String string4, FileScoreData fileScoreData, FileScoreData fileScoreData2, FileScoreData fileScoreData3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        FileScoreData fileScoreData4;
        int n9;
        Object object;
        Object object2;
        int n10;
        int n11;
        String string5;
        Object object3;
        int n12 = n8;
        int n13 = n8 & 8;
        boolean bl4 = n13 != 0 ? false : bl;
        n13 = n12 & 0x10;
        boolean bl5 = n13 != 0 ? false : bl2;
        n13 = n12 & 0x20;
        boolean bl6 = n13 != 0 ? false : bl3;
        n13 = n12 & 0x40;
        if (n13 != 0) {
            object3 = "";
            string5 = object3;
        } else {
            string5 = string4;
        }
        n13 = n12 & 0x80;
        if (n13 != 0) {
            n11 = 511;
            n10 = 0;
            object2 = null;
            long l9 = 0L;
            object = object3;
            object3 = new FileScoreData(false, l9, 0, 0, 0, 0, 0, 0, 0, n11, null);
        } else {
            object = fileScoreData;
        }
        n13 = n12 & 0x100;
        if (n13 != 0) {
            n10 = 511;
            n9 = 0;
            fileScoreData4 = null;
            long l10 = 0L;
            n11 = 0;
            object2 = object3;
            object3 = new FileScoreData(false, l10, 0, 0, 0, 0, 0, 0, 0, n10, null);
        } else {
            object2 = fileScoreData2;
        }
        if ((n12 &= 0x200) != 0) {
            FileScoreData fileScoreData5;
            n9 = 511;
            long l11 = 0L;
            n11 = 0;
            n10 = 0;
            fileScoreData4 = fileScoreData5;
            fileScoreData5 = new FileScoreData(false, l11, 0, 0, 0, 0, 0, 0, 0, n9, null);
        } else {
            fileScoreData4 = fileScoreData3;
        }
        this(string2, string3, l8, bl4, bl5, bl6, string5, (FileScoreData)object, (FileScoreData)object2, fileScoreData4);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ RenderStage copy$default(RenderStage renderStage, String string2, String string3, long l8, boolean bl, boolean bl2, boolean bl3, String string4, FileScoreData fileScoreData, FileScoreData fileScoreData2, FileScoreData fileScoreData3, int n8, Object object) {
        void var25_32;
        void var24_28;
        void var23_24;
        RenderStage renderStage2 = renderStage;
        int n9 = n8;
        int n10 = n8 & 1;
        String string5 = n10 != 0 ? renderStage.url : string2;
        int n11 = n9 & 2;
        String string6 = n11 != 0 ? renderStage2.source : string3;
        int n12 = n9 & 4;
        long l9 = n12 != 0 ? renderStage2.renderStartTime : l8;
        int bl4 = n9 & 8;
        if (bl4 != 0) {
            boolean bl5 = renderStage2.reported;
        } else {
            boolean bl6 = bl;
        }
        int n13 = n9 & 0x10;
        if (n13 != 0) {
            boolean bl7 = renderStage2.needReport;
        } else {
            boolean bl8 = bl2;
        }
        int n14 = n9 & 0x20;
        if (n14 != 0) {
            boolean bl9 = renderStage2.renderWithDownload;
        } else {
            boolean bl10 = bl3;
        }
        int n15 = n9 & 0x40;
        String string7 = n15 != 0 ? renderStage2.type : string4;
        int n16 = n9 & 0x80;
        FileScoreData fileScoreData4 = n16 != 0 ? renderStage2.stage1 : fileScoreData;
        int n17 = n9 & 0x100;
        FileScoreData fileScoreData5 = n17 != 0 ? renderStage2.stage2 : fileScoreData2;
        FileScoreData fileScoreData6 = (n9 &= 0x200) != 0 ? renderStage2.stage3 : fileScoreData3;
        string2 = string5;
        string3 = string6;
        l8 = l9;
        bl = var23_24;
        bl2 = var24_28;
        bl3 = var25_32;
        string4 = string7;
        fileScoreData = fileScoreData4;
        fileScoreData2 = fileScoreData5;
        fileScoreData3 = fileScoreData6;
        return renderStage.copy(string5, string6, l9, (boolean)var23_24, (boolean)var24_28, (boolean)var25_32, string7, fileScoreData4, fileScoreData5, fileScoreData6);
    }

    public final String component1() {
        return this.url;
    }

    public final FileScoreData component10() {
        return this.stage3;
    }

    public final String component2() {
        return this.source;
    }

    public final long component3() {
        return this.renderStartTime;
    }

    public final boolean component4() {
        return this.reported;
    }

    public final boolean component5() {
        return this.needReport;
    }

    public final boolean component6() {
        return this.renderWithDownload;
    }

    public final String component7() {
        return this.type;
    }

    public final FileScoreData component8() {
        return this.stage1;
    }

    public final FileScoreData component9() {
        return this.stage2;
    }

    public final RenderStage copy(String string2, String string3, long l8, boolean bl, boolean bl2, boolean bl3, String string4, FileScoreData fileScoreData, FileScoreData fileScoreData2, FileScoreData fileScoreData3) {
        Intrinsics.h(string2, "url");
        Intrinsics.h(string3, "source");
        Intrinsics.h(string4, "type");
        Intrinsics.h(fileScoreData, "stage1");
        Intrinsics.h(fileScoreData2, "stage2");
        Intrinsics.h(fileScoreData3, "stage3");
        RenderStage renderStage = new RenderStage(string2, string3, l8, bl, bl2, bl3, string4, fileScoreData, fileScoreData2, fileScoreData3);
        return renderStage;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof RenderStage;
        if (!n8) {
            return false;
        }
        object = (RenderStage)object;
        Object object2 = this.url;
        Object object3 = ((RenderStage)object).url;
        n8 = Intrinsics.c(object2, object3);
        if (!n8) {
            return false;
        }
        object2 = this.source;
        object3 = ((RenderStage)object).source;
        n8 = Intrinsics.c(object2, object3);
        if (!n8) {
            return false;
        }
        long l8 = this.renderStartTime;
        long l9 = ((RenderStage)object).renderStartTime;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        n8 = this.reported;
        int n9 = ((RenderStage)object).reported;
        if (n8 != n9) {
            return false;
        }
        n8 = this.needReport;
        n9 = ((RenderStage)object).needReport;
        if (n8 != n9) {
            return false;
        }
        n8 = this.renderWithDownload;
        n9 = ((RenderStage)object).renderWithDownload;
        if (n8 != n9) {
            return false;
        }
        object2 = this.type;
        object3 = ((RenderStage)object).type;
        n8 = Intrinsics.c(object2, object3);
        if (!n8) {
            return false;
        }
        object2 = this.stage1;
        object3 = ((RenderStage)object).stage1;
        n8 = Intrinsics.c(object2, object3);
        if (!n8) {
            return false;
        }
        object2 = this.stage2;
        object3 = ((RenderStage)object).stage2;
        n8 = Intrinsics.c(object2, object3);
        if (!n8) {
            return false;
        }
        object2 = this.stage3;
        object = ((RenderStage)object).stage3;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final boolean getNeedReport() {
        return this.needReport;
    }

    public final long getRenderStartTime() {
        return this.renderStartTime;
    }

    public final boolean getRenderWithDownload() {
        return this.renderWithDownload;
    }

    public final boolean getReported() {
        return this.reported;
    }

    public final String getSource() {
        return this.source;
    }

    public final FileScoreData getStage1() {
        return this.stage1;
    }

    public final FileScoreData getStage2() {
        return this.stage2;
    }

    public final FileScoreData getStage3() {
        return this.stage3;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int n8 = this.url.hashCode() * 31;
        int n9 = this.source.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.renderStartTime);
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.reported);
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.needReport);
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.renderWithDownload);
        n8 = (n8 + n9) * 31;
        n9 = this.type.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.stage1.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.stage2.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.stage3.hashCode();
        return n8 + n9;
    }

    public final void setNeedReport(boolean bl) {
        this.needReport = bl;
    }

    public final void setRenderStartTime(long l8) {
        this.renderStartTime = l8;
    }

    public final void setRenderWithDownload(boolean bl) {
        this.renderWithDownload = bl;
    }

    public final void setReported(boolean bl) {
        this.reported = bl;
    }

    public final void setSource(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.source = string2;
    }

    public final void setStage1(FileScoreData fileScoreData) {
        Intrinsics.h(fileScoreData, "<set-?>");
        this.stage1 = fileScoreData;
    }

    public final void setStage2(FileScoreData fileScoreData) {
        Intrinsics.h(fileScoreData, "<set-?>");
        this.stage2 = fileScoreData;
    }

    public final void setStage3(FileScoreData fileScoreData) {
        Intrinsics.h(fileScoreData, "<set-?>");
        this.stage3 = fileScoreData;
    }

    public final void setType(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.type = string2;
    }

    public final void setUrl(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.url = string2;
    }

    public String toString() {
        String string2 = this.url;
        String string3 = this.source;
        long l8 = this.renderStartTime;
        boolean bl = this.reported;
        boolean bl2 = this.needReport;
        boolean bl3 = this.renderWithDownload;
        String string4 = this.type;
        FileScoreData fileScoreData = this.stage1;
        FileScoreData fileScoreData2 = this.stage2;
        FileScoreData fileScoreData3 = this.stage3;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RenderStage(url=");
        stringBuilder.append(string2);
        stringBuilder.append(", source=");
        stringBuilder.append(string3);
        stringBuilder.append(", renderStartTime=");
        stringBuilder.append(l8);
        stringBuilder.append(", reported=");
        stringBuilder.append(bl);
        stringBuilder.append(", needReport=");
        stringBuilder.append(bl2);
        stringBuilder.append(", renderWithDownload=");
        stringBuilder.append(bl3);
        stringBuilder.append(", type=");
        stringBuilder.append(string4);
        stringBuilder.append(", stage1=");
        stringBuilder.append(fileScoreData);
        stringBuilder.append(", stage2=");
        stringBuilder.append(fileScoreData2);
        stringBuilder.append(", stage3=");
        stringBuilder.append(fileScoreData3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

