.class final LX/2036;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# static fields
.field private static final short:[S


# instance fields
.field private final activity:Landroid/app/Activity;

.field private final dialog:Landroid/app/Dialog;

.field private final json:Lorg/json/JSONObject;

.field private final toggle:Landroid/widget/CompoundButton;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x39

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    const v0, 0x1f

    new-array v0, v0, [S

    fill-array-data v0, :array_0

    sput-object v0, LX/2036;->short:[S

    return-void

    :array_0
    .array-data 2
        0xc1as
        0xc17s
        0xc35s
        0xc32s
        0xc2cs
        0xa85s
        0xa8as
        0xa80s
        0xa96s
        0xa8bs
        0xa8ds
        0xa80s
        0xacas
        0xa8ds
        0xa8as
        0xa90s
        0xa81s
        0xa8as
        0xa90s
        0xacas
        0xa85s
        0xa87s
        0xa90s
        0xa8ds
        0xa8bs
        0xa8as
        0xacas
        0xab2s
        0xaads
        0xaa1s
        0xab3s
    .end array-data
.end method

.method constructor <init>(Landroid/app/Activity;Lorg/json/JSONObject;Landroid/widget/CompoundButton;Landroid/app/Dialog;)V
    .locals 51

    move-object/from16 v4, p4

    move-object/from16 v3, p3

    move-object/from16 v2, p2

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2036;->activity:Landroid/app/Activity;

    iput-object v2, v0, LX/2036;->json:Lorg/json/JSONObject;

    iput-object v3, v0, LX/2036;->toggle:Landroid/widget/CompoundButton;

    iput-object v4, v0, LX/2036;->dialog:Landroid/app/Dialog;

    return-void
.end method

.method public static native csss()[S
.end method

.method public static native osco(Ljava/lang/Object;)Lorg/json/JSONObject;
.end method

.method public static native ossn(Ljava/lang/Object;)Landroid/app/Dialog;
.end method

.method public static native scnc(Ljava/lang/Object;)Landroid/app/Activity;
.end method

.method public static native scoo()V
.end method


# virtual methods
.method public native onClick(Landroid/view/View;)V
.end method
