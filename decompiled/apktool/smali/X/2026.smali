.class public final LX/2026;
.super Ljava/lang/Object;


# static fields
.field private static final short:[S


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x31

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    const v0, 0x7

    new-array v0, v0, [S

    fill-array-data v0, :array_0

    sput-object v0, LX/2026;->short:[S

    return-void

    :array_0
    .array-data 2
        0x969s
        0x952s
        0x957s
        0x952s
        0x953s
        0x94bs
        0x952s
    .end array-data
.end method

.method private constructor <init>()V
    .locals 51

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static native getCurrentVersionName(Landroid/content/Context;)Ljava/lang/String;
.end method

.method public static native ssso()[S
.end method
