.class final LX/2058;
.super Landroid/os/CountDownTimer;


# static fields
.field private static final short:[S


# instance fields
.field private final target:Landroid/widget/TextView;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x26

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    const v0, 0xd

    new-array v0, v0, [S

    fill-array-data v0, :array_0

    sput-object v0, LX/2058;->short:[S

    return-void

    :array_0
    .array-data 2
        0xc7es
        0xc46s
        0xc44s
        0xc5ds
        0xc0ds
        0xc1ds
        0xc5es
        0x533s
        0x50bs
        0x509s
        0x510s
        0x540s
        0x9d8s
    .end array-data
.end method

.method constructor <init>(Landroid/widget/TextView;)V
    .locals 55

    move-object/from16 v5, p1

    move-object/from16 v4, p0

    const-wide/16 v0, 0x2710

    const-wide/16 v2, 0x3e8

    invoke-direct {v4, v0, v1, v2, v3}, Landroid/os/CountDownTimer;-><init>(JJ)V

    iput-object v5, v4, LX/2058;->target:Landroid/widget/TextView;

    return-void
.end method

.method public static native onoo(Ljava/lang/Object;)Landroid/widget/TextView;
.end method

.method public static native ooss()[S
.end method


# virtual methods
.method public native onFinish()V
.end method

.method public native onTick(J)V
.end method
