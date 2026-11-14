package com.electricversion.geneticgoats.entity.texture;

import com.electricversion.geneticgoats.entity.EnhancedGoat;
import com.electricversion.geneticgoats.util.AddonUtils;
import mokiyoki.enhancedanimals.renderer.texture.*;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

public class GoatTexture {

    /* UUID SLOTS */
//    private final int IDX_SEX = 0;
    private static final int IDX_KIT_BODY = 1;
    private static final int IDX_KIT_HEAD = 2;
    private static final int IDX_BELT_BODY = 3;
    private static final int IDX_FLOWERY = 4;
    private static final int IDX_BLAZE = 5;
    private static final int IDX_SOCK_WEIGHT = 6;
    private static final int IDK_SOCK_FRONT = 7;
    // Index 8 is a dash so skip
    private static final int IDK_SOCK_BACK = 9;
    private static final int IDX_MOONSPOTS = 10;

    private static final String[] AGOUTIS = new String[]{
            "", "bezoar", "gold", "buckskin", "chamoisee", "swiss", "cou_clair",
            "sundgau", "tanhead", "caramel", "sable", "masked", "redcheek",
            "nonagouti"
    };

    private static final String[] HAIR_PREFIX = new String[]{
            "shorthair/", "longhair/",
    };

    private static final String[] TX_EYES = new String[]{
            "misc/eyes_yellow.png", "misc/eyes_blue.png"
    };

    private static final String[] TX_SHADING = new String[]{
            "misc/short_hair_overlay.png", "misc/long_hair_overlay.png"
    };

    private static final String[] TX_HAIR_TEXTURE = new String[] {
            "", "misc/hair_wavy.png", "misc/hair_curly.png"
    };

    private static final String[] TX_SHADING_ANGORA = new String[]{
            "misc/angora_short_hair_overlay.png", "misc/angora_long_hair_overlay.png"
    };

    private static final String[] TX_BEARD_LENGTH = new String[]{
            "misc/mask/beard_shortest.png", // Female Exclusive
            "misc/mask/beard_short.png", "misc/mask/beard_medium.png", "misc/mask/beard_long.png",
            "misc/mask/beard_longest.png", // Male Exclusive
    };

    private static final String[] TX_HAIR_LENGTH = new String[]{
            "", "misc/mask/hair_short.png", "misc/mask/hair_medium.png", "misc/mask/hair_long.png", "misc/mask/hair_longest.png",
    };

    private static final String[] TX_AGOUTI_BLACK = new String[]{
            "", "agouti/bezoar.png", "", "agouti/buckskin.png", "agouti/chamoisee.png",
            "agouti/swiss.png", "agouti/cou_clair.png", "agouti/sundgau.png",
            "agouti/tanhead.png", "agouti/caramel.png", "agouti/sable.png",
            "agouti/masked.png", "agouti/redcheek.png",
            "agouti/nonagouti.png"
    };

    private static final String[] TX_AGOUTI_CREAM = new String[]{
            "", "agouti/bezoar_cream.png", "", "", "",
            "agouti/swiss_cream.png", "", "agouti/sundgau_cream.png",
            "", "", "agouti/sable_cream.png",
            "agouti/masked_cream.png", "",
            ""
    };

    private static final String[] TX_AGOUTI_MALE_SHADING = new String[]{
            "", "male_shading_light1.png", "", "male_shading_light1.png", "",
            "", "male_shading_light1.png", "",
            "male_shading_light1.png", "male_shading_light1.png", "male_shading_light1.png",
            "male_shading_light1.png", "",
            ""
    };

    private static final String[][] TX_ROAN = new String[][]{
            {
                    "white/roan/roan_low1.png",
            },
            {
                    "white/roan/roan_high1.png",
            },
    };

    private static final String[][] TX_FLOWERY = new String[][]{
            { // LOW
                    "white/flowery/flowery_low1.png", "white/flowery/flowery_low2.png",
                    "white/flowery/flowery_low3.png", "white/flowery/flowery_low4.png",
            },
            { // MEDIUM
                    "white/flowery/flowery_med1.png",
                    //TODO: Replace these with real textures
                    "white/flowery/flowery_med1.png",
                    "white/flowery/flowery_med1.png",
                    "white/flowery/flowery_med1.png",
            },
            { // HIGH
                    "white/flowery/flowery_high1.png",
                    //TODO: Replace these with real textures
                    "white/flowery/flowery_high1.png",
                    "white/flowery/flowery_high1.png",
                    "white/flowery/flowery_high1.png",
            },
    };

    private static final String[][] TX_GOULET = new String[][]{
            { // LOW
                    "white/goulet/goulet_low1.png", "white/goulet/goulet_low2.png", "white/goulet/goulet_low3.png", "white/goulet/goulet_low4.png",
                    "white/goulet/goulet_low5.png", "white/goulet/goulet_low6.png", "white/goulet/goulet_low7.png", "white/goulet/goulet_low8.png",
            },
            { // MEDIUM
                    "white/goulet/goulet_med1.png", "white/goulet/goulet_med2.png", "white/goulet/goulet_med3.png", "white/goulet/goulet_med4.png",
                    "white/goulet/goulet_med5.png", "white/goulet/goulet_med6.png", "white/goulet/goulet_med7.png", "white/goulet/goulet_med8.png",
            },
            { // HIGH
                    "white/goulet/goulet_high1.png", "white/goulet/goulet_high2.png",
                    "white/goulet/goulet_high3.png",
                    //TODO: Replace these with real textures
                    "white/goulet/goulet_high1.png",
            },
    };

    private static final String[][] TX_PIEBALD_BODY = new String[][]{
            { // LOW
                    "white/piebald/body/piebald_low1.png", "white/piebald/body/piebald_low2.png",
                    "white/piebald/body/piebald_low3.png", "white/piebald/body/piebald_low4.png",
                    "white/piebald/body/piebald_low5.png", "white/piebald/body/piebald_low6.png",
                    "white/piebald/body/piebald_low7.png", "white/piebald/body/piebald_low8.png",
            },
            { // MEDIUM
                    "white/piebald/body/piebald_med1.png", "white/piebald/body/piebald_med2.png",
                    "white/piebald/body/piebald_med3.png", "white/piebald/body/piebald_med4.png",
                    "white/piebald/body/piebald_med5.png", "white/piebald/body/piebald_med6.png",
                    "white/piebald/body/piebald_med7.png", "white/piebald/body/piebald_med8.png",
            },
            { // HIGH
                    "white/piebald/body/piebald_high1.png", "white/piebald/body/piebald_high2.png",
                    "white/piebald/body/piebald_high3.png", "white/piebald/body/piebald_high4.png",
                    "white/piebald/body/piebald_high5.png", "white/piebald/body/piebald_high6.png",
                    "white/piebald/body/piebald_high7.png", "white/piebald/body/piebald_high8.png",
            }
    };

    private static final String[][] TX_PIEBALD_HEAD = new String[][]{
            { // LOW
                    "white/piebald/head/piebald_low1.png", "white/piebald/head/piebald_low2.png",
                    "white/piebald/head/piebald_low3.png", "white/piebald/head/piebald_low4.png",
                    "white/piebald/head/piebald_low5.png", "white/piebald/head/piebald_low6.png",
                    "white/piebald/head/piebald_low7.png", "white/piebald/head/piebald_low8.png",
            },
            { // MEDIUM
                    "white/piebald/head/piebald_med1.png", "white/piebald/head/piebald_med2.png",
                    "white/piebald/head/piebald_med3.png", "white/piebald/head/piebald_med4.png",
                    "white/piebald/head/piebald_med5.png", "white/piebald/head/piebald_med6.png",
                    "white/piebald/head/piebald_med7.png", "white/piebald/head/piebald_med8.png",
            }
    };

    private static final String[][] TX_PIEBALD_BELT = new String[][]{
            { // LOW
                    "white/piebald_belt/piebelt_low1.png", "white/piebald_belt/piebelt_low2.png",
                    "white/piebald_belt/piebelt_low3.png", "white/piebald_belt/piebelt_low4.png",
                    "white/piebald_belt/piebelt_low5.png", "white/piebald_belt/piebelt_low6.png",
                    "white/piebald_belt/piebelt_low7.png", "white/piebald_belt/piebelt_low8.png",

            },
            { // MEDIUM
                    "white/piebald_belt/piebelt_med1.png", "white/piebald_belt/piebelt_med2.png",
                    "white/piebald_belt/piebelt_med3.png", "white/piebald_belt/piebelt_med4.png",
                    "white/piebald_belt/piebelt_med5.png", "white/piebald_belt/piebelt_med6.png",
                    "white/piebald_belt/piebelt_med7.png", "white/piebald_belt/piebelt_med8.png",
            },
            { // HIGH
                    "white/piebald_belt/piebelt_high1.png", "white/piebald_belt/piebelt_high2.png",
                    //TODO: Replace these with real textures
                    "white/piebald_belt/piebelt_high1.png", "white/piebald_belt/piebelt_high2.png",
                    "white/piebald_belt/piebelt_high1.png", "white/piebald_belt/piebelt_high2.png",
                    "white/piebald_belt/piebelt_high1.png", "white/piebald_belt/piebelt_high2.png",
            }
    };

    private static final String[][][] TX_BELT = new String[][][]{
            { // LOW
                    {
                            "white/belt/belt_low_poor1.png"
                    },
                    {
                            "white/belt/belt_low_decent1.png"
                    },
                    {
                            "white/belt/belt_low_good1.png"
                    }
            },
            { // MEDIUM
                    {
                            "white/belt/belt_med_poor1.png"
                    },
                    {
                            "white/belt/belt_med_decent1.png"
                    },
                    {
                            "white/belt/belt_med_good1.png"
                    }
            },
            { // HIGH
                    {
                            "white/belt/belt_high_poor1.png"
                    },
                    {
                            "white/belt/belt_high_decent1.png"
                    },
                    {
                            "white/belt/belt_high_good1.png"
                    }
            }
    };

    private static final String[][][] TX_SOCKS_FRONT = new String[][][]{
            {},
            { // LOW
                    {
                            "shared/white/socks/broken/socks_low_broken_front1.png",
                    },
                    {
                            "shared/white/socks/clean/socks_low_clean_front1.png",
                    }
            },
            { // MEDIUM
                    {
                            "shared/white/socks/broken/socks_med_broken_front1.png",
                    },
                    {
                            "shared/white/socks/clean/socks_med_clean_front1.png",
                    }
            },
            { // HIGH
                    {
                            "shared/white/socks/broken/socks_high_broken_front1.png",
                    },
                    {
                            "shared/white/socks/clean/socks_high_clean_front1.png",
                    }
            }
    };

    private static final String[][][] TX_SOCKS_BACK = new String[][][]{
            {},
            { // LOW
                    {
                            "shared/white/socks/broken/socks_low_broken_back1.png",
                    },
                    {
                            "shared/white/socks/clean/socks_low_clean_back1.png",
                    }
            },
            { // MEDIUM
                    {
                            "shared/white/socks/broken/socks_med_broken_back1.png",
                    },
                    {
                            "shared/white/socks/clean/socks_med_clean_back1.png",
                    }
            },
            { // HIGH
                    {
                            "shared/white/socks/broken/socks_high_broken_back1.png",
                    },
                    {
                            "shared/white/socks/clean/socks_high_clean_back1.png",
                    }
            }
    };

    private static final String[][] TX_SCHWARTZAL = new String[][]{
            { // LOW
                    "white/schwartzal/schwartzal_low1.png",
            },
            { // MEDIUM
                    "white/schwartzal/schwartzal_med1.png",
            },
            { // HIGH
                    "white/schwartzal/schwartzal_high1.png",
            },
            { // MAX
                    "white/schwartzal/schwartzal_max1.png",
            }
    };

    private static final String[][] TX_BLAZE = new String[][]{
            { // LOW
                    "shared/white/blaze/blaze_low1.png", "shared/white/blaze/blaze_low2.png",
                    "shared/white/blaze/blaze_low3.png", "shared/white/blaze/blaze_low4.png",
            },
            { // MEDIUM
                    "shared/white/blaze/blaze_med1.png", "shared/white/blaze/blaze_med2.png",
                    "shared/white/blaze/blaze_med3.png", "shared/white/blaze/blaze_med4.png",
                    "shared/white/blaze/blaze_med5.png", "shared/white/blaze/blaze_med6.png",
                    "shared/white/blaze/blaze_med7.png", "shared/white/blaze/blaze_med8.png",
            },
            { // HIGH
                    "shared/white/blaze/blaze_high1.png", "shared/white/blaze/blaze_high2.png",
                    "shared/white/blaze/blaze_high3.png", "shared/white/blaze/blaze_high4.png",
            }
    };

    private static final String[] TX_WHITE_POLL = new String[]{
            "shared/white/white_poll/white_poll_low.png",
            "shared/white/white_poll/white_poll_med.png",
            "shared/white/white_poll/white_poll_high.png",
    };

    private static final String[] TX_HALFWHITE = new String[]{
            "white/belt/halfwhite/halfwhite_low.png",
            "white/belt/halfwhite/halfwhite_med.png",
            "white/belt/halfwhite/halfwhite_high.png",
    };

    private static final String[] TX_ANGORA_MASK = new String[]{
            "misc/angora_partial_mask.png",
            "misc/angora_full_mask.png",
    };

    private static final String[][] TX_BROCKLING = new String[][]{
            { // LOW
                    "white/brockling/brockling_low1.png",
            },
            { // MEDIUM
                    "white/brockling/brockling_med1.png",
            },
            { // HIGH
                    "white/brockling/brockling_high1.png",
            }
    };

    public static void calculateTexture(EnhancedGoat goat, int[] genes) {
        GoatColors color = GoatColors.calculateColors(goat, genes, goat.isBaby());
        buildGoatTexture(TextureBuilder.of(goat, genes), color);
    }


    // This method handles the logic of how individual texture components and genes should
    // interact to create a single, "compiled" texture.
    public static void buildGoatTexture(TextureBuilder builder, GoatColors color) {

        TextureGroup root = builder.root();

        Mask rootMask = root.addMaskGroup(); // Masks all the textures on the goat to a master alpha node

        // Most textures have a longhaired and shorthaired variant, so we'll need to determine which hair type to use first
        int hairType = 0; // Short (0) or long (1) hair. Stored as an int for texture indexing reasons
        int hairLength = 0; // If long-haired, the polygenic length of the hair
        if (builder.gene(50) == 2 && builder.gene(51) == 2) {
            hairType = 1;
            hairLength = 1;
            if (builder.gene(52) == 2 || builder.gene(53) == 2) {
                hairLength++;
            }
            if (builder.gene(54) == 2 || builder.gene(55) == 2) {
                hairLength++;
            }
            if (builder.gene(56) == 2 || builder.gene(57) == 2) {
                hairLength++;
            }
        }

        int beardLength = builder.ifIsFemale() ? 0 : 1; // Males have longer beards

        if (hairType != 0) beardLength++; // Long hair increases beard length a little
        // Beard length modifiers
        if (builder.gene(72) == 2 || builder.gene(73) == 2) beardLength++;
        if (builder.gene(74) == 2 || builder.gene(75) == 2) beardLength++;

        boolean angora = builder.gene(134) == 2 || builder.gene(135) == 2;
        boolean headWool = angora && builder.gene(136) == 2 && builder.gene(137) == 2;

        // Alpha Mask Layer
        TextureGroup alphaGroup = rootMask.maskTexture().addMergeGroup();
        alphaGroup.addTexture("misc/mask/body.png");
        alphaGroup.addTextureIf(hairType != 0, TX_HAIR_LENGTH[hairLength]);
        alphaGroup.addTexture(TX_BEARD_LENGTH[beardLength]);
        alphaGroup.addTextureIf(headWool, "misc/mask/hair_angora.png");

        // Red Layer
        Mask redGroup = rootMask.content().addMaskGroup();
        makeRedMask(builder, redGroup.maskTexture());
        makeRedColor(builder, redGroup.content(), color, hairType);

        // Black Layer
        Mask blackGroup = rootMask.content().addMaskGroup();
        makeBlackMask(builder, blackGroup.maskTexture(), hairType);
        makeBlackColor(builder, blackGroup.content(), color);
        
        // White Layer & Moonspots, they share a space effectively so they interact closely with each other
        Mask whiteBottomGroup = rootMask.content().addMaskGroup();
        Mask moonspotBottomGroup = rootMask.content().addMaskGroup();
        Mask whiteMiddleGroup = rootMask.content().addMaskGroup();
        Mask moonspotTopGroup = rootMask.content().addMaskGroup();
        Mask whiteTopGroup =  rootMask.content().addMaskGroup();
        Mask whiteRoanGroup = rootMask.content().addMaskGroup();



        makeWhiteMask(builder, whiteBottomGroup.maskTexture(), whiteMiddleGroup.maskTexture(), whiteTopGroup.maskTexture(), whiteRoanGroup.maskTexture(), hairType);
        TextureGrouping[] moonspotMaskGroups = makeMoonspotMask(goat, genes, uuidArry, hairType);

        // TODO: Consider phasing out the color mask system in favor of tinted textures or something.
        TextureGrouping moonspotColorGroup = makeMoonspotColor(goat, genes, uuidArry, color);

        makeBrockledWhiteColorGroup(builder, whiteBottomGroup.content(), hairType);

        if (moonspotMaskGroups[0].isPopulated()) {
            moonspotBottomGroup.addGrouping(moonspotMaskGroups[0]);
            moonspotBottomGroup.addGrouping(moonspotColorGroup);
            rootGroup.addGrouping(moonspotBottomGroup);
        }

        makeBrockledWhiteColorGroup(builder, whiteMiddleGroup.content(), hairType);

        if (moonspotMaskGroups[1].isPopulated()) {
            moonspotTopGroup.addGrouping(moonspotMaskGroups[1]);
            moonspotTopGroup.addGrouping(moonspotColorGroup);
            rootGroup.addGrouping(moonspotTopGroup);
        }

        makeBrockledWhiteColorGroup(builder, whiteTopGroup.content(), hairType);

        makeWhiteColor(whiteRoanGroup.content(), color);


        boolean curlyOrWavy = genes[48] == 2 || genes[49] == 2;
        // Curly haired/Angora shading and details
        if (angora || curlyOrWavy) {
            rootGroup.addGrouping(makeHairDetailGroup(goat, genes, color, hairType));
        }

        // Detail Layer
        TextureGrouping detailGroup = new TextureGrouping(TexturingType.MERGE_GROUP);
        goat.addTextureToAnimalTextureGrouping(detailGroup, TX_SHADING, hairType, !angora);
        goat.addTextureToAnimalTextureGrouping(detailGroup, TX_SHADING_ANGORA, hairType, angora); // Not masked so it doesn't go in angoraDetailGroup
        goat.addTextureToAnimalTextureGrouping(detailGroup, "misc/udder_overlay.png");
        rootGroup.addGrouping(detailGroup);

        rootGroup.addGrouping(makeEyeGroup(goat, genes));

        goat.setTextureGrouping(rootGroup);
    }

    private static @NotNull TextureGrouping makeBrockledWhiteColorGroup(TextureBuilder builder, TextureGroup parent, int hairType) {
        Cutout brockledWhiteColorGroup = parent.addCutoutGroup();

        TextureGroup whiteCutoutGroup = brockledWhiteColorGroup.cutoutTexture().addMergeGroup();
        if (builder.gene(138) == 2 || builder.gene(139) == 2) {
            // Brockling
            int brocklingSize = 1;
            if (builder.gene(140) == 2 || builder.gene(141) == 2) {
                // Less brockling
                brocklingSize--;
            }
            if (builder.gene(140) == 3 || builder.gene(141) == 3) {
                // More brockling
                brocklingSize++;
            }
            int brocklingRandom = 0;
            whiteCutoutGroup.addTexture(HAIR_PREFIX[hairType] + TX_BROCKLING[brocklingSize][brocklingRandom]);
        }
        brockledWhiteColorGroup.content(whiteColorGroup);
    }

    private static TextureGrouping makeEyeGroup(EnhancedGoat goat, int[] genes) {
        int eyeColor = (genes[76] == 2 || genes[77] == 2) ? 1 : 0; // Blue or Yellow eyes
        TextureGrouping eyeGroup = new TextureGrouping(TexturingType.MERGE_GROUP);
        goat.addTextureToAnimalTextureGrouping(eyeGroup, TexturingType.APPLY_EYE_LEFT_COLOUR, TX_EYES, eyeColor, l -> true);
        goat.addTextureToAnimalTextureGrouping(eyeGroup, "misc/eyes_pupil.png");
        return eyeGroup;
    }


    private static void makeRedMask(TextureBuilder builder, TextureGroup parent) {
        TextureGroup redGroup = parent.addMergeGroup();
        redGroup.addTexture("misc/solid.png");
    }

    private static void makeRedColor(TextureBuilder builder, TextureGroup parent, GoatColors color, int hairType) {
        TextureGroup redColorGroup = parent.addMergeGroup();
        int agouti1 = builder.gene(0);
        int agouti2 = builder.gene(1);
        redColorGroup.addTexture("misc/solid.png").tintRed();
        // Gold agouti is dominant and blocks the cream highlights, so require that it's not present.
        // Tentatively same with rec. red, although I still wonder if it might behave differently
        boolean hasCreamLayer = agouti1 != 2 && agouti2 != 2 && (builder.gene(2) != 3 || builder.gene(3) != 3);
        if (hasCreamLayer) {
            if (!TX_AGOUTI_CREAM[agouti1].isEmpty()) {
                redColorGroup.addTexture(HAIR_PREFIX[hairType] + TX_AGOUTI_CREAM[agouti1]).rgb(color.getCreamColor());
            }
            if (!TX_AGOUTI_CREAM[agouti2].isEmpty() && agouti1 != agouti2) {
                // Only add this one if it's a het - otherwise it's the same texture twice and redundant
                redColorGroup.addTexture(HAIR_PREFIX[hairType] + TX_AGOUTI_CREAM[agouti2]).rgb(color.getCreamColor());
            }
        }
        redColorGroup.addTexture("misc/nose.png").rgb(color.getNoseRedColor());

        redColorGroup.addTexture("misc/udder.png").rgb(color.getSkinRedColor());

        redColorGroup.addTexture("misc/horns_black.png");
        redColorGroup.addTexture("misc/hooves_black.png");
    }

    private static void makeBlackMask(TextureBuilder builder, TextureGroup parent, int hairType) {
        TextureGroup blackGroup = parent.addMergeGroup();
        int agouti1 = builder.gene(0);
        int agouti2 = builder.gene(1);

        if (builder.gene(2) == 2 || builder.gene(3) == 2) {
            // Dom Black. It's solid black, so agouti doesn't matter
            blackGroup.addTexture("misc/solid.png");
        } else if (builder.gene(2) == 3 && builder.gene(3) == 3) {
            // Recessive Red. It's solid red, so again, agouti doesn't matter.
            // Currently identical to gold visually but that maaay change, hence the separate branch
            blackGroup.addTexture("misc/transparent.png");
        } else if (agouti1 == 2 || agouti2 == 2) {
            // Gold agouti. Fully dominant and has no black, so we can stop here
            blackGroup.addTexture("misc/transparent.png");
        } else {
            // Agouti
            TextureGroup agoutiGroup = blackGroup.addMergeGroup();
            if (agouti1 == agouti2) {
                // Homozygous Agouti
                agoutiGroup.addTexture(HAIR_PREFIX[hairType] + TX_AGOUTI_BLACK[agouti1]);

                if (!builder.ifIsFemale()) {
                    // Male Shading
                    agoutiGroup.addTextureIf(!TX_AGOUTI_MALE_SHADING[agouti1].isEmpty(), HAIR_PREFIX[hairType] + TX_AGOUTI_MALE_SHADING[agouti1]);
                }
            } else {
                // Heterozygous Agouti
                if (agouti1 < AGOUTIS.length && agouti2 < AGOUTIS.length) { // Should always be true but just in case
                    String agouti1Name = AGOUTIS[agouti1];
                    String agouti2Name = AGOUTIS[agouti2];
                    String hetTextureString;
                    if (agouti1Name.compareToIgnoreCase(agouti2Name) < 0) {
                        hetTextureString = HAIR_PREFIX[hairType] + "agouti/hets/" + agouti1Name + "_" + agouti2Name + ".png";
                    } else {
                        hetTextureString = HAIR_PREFIX[hairType] + "agouti/hets/" + agouti2Name + "_" + agouti1Name + ".png";
                    }
                    agoutiGroup.addTexture(hetTextureString);
                }
            }
        }
    }

    private static void makeBlackColor(TextureBuilder builder, TextureGroup parent, GoatColors color) {
        TextureGroup blackColorGroup = parent.addMergeGroup();
        blackColorGroup.addTexture("misc/solid.png").tintBlack();
        blackColorGroup.addTexture("misc/nose.png").rgb(color.getNoseBlackColor());
        blackColorGroup.addTexture("misc/udder.png").rgb(color.getSkinBlackColor());
        blackColorGroup.addTexture("misc/horns_black.png");
        blackColorGroup.addTexture("misc/hooves_black.png");
    }

    public static int getWhiteExtension(int[] genes) {
        // Returns the modifier level for white. Public because so that it can be called in wool color calculation.
        // TODO: Rewrite this so it's less redundant or at least more organized.
        boolean whiteExt1 = genes[62] == 2 || genes[63] == 2;
        boolean whiteExt2 = genes[64] == 2 || genes[65] == 2;
        int whiteSize = 0;
        if (whiteExt1) whiteSize++;
        if (whiteExt2) whiteSize++;

        return whiteSize;
    }

    private static int getWhiteExtension(TextureBuilder builder) {
        // Returns the modifier level for white.
        boolean whiteExt1 = builder.gene(62) == 2 || builder.gene(63) == 2;
        boolean whiteExt2 = builder.gene(64) == 2 || builder.gene(65) == 2;
        int whiteSize = 0;
        if (whiteExt1) whiteSize++;
        if (whiteExt2) whiteSize++;

        return whiteSize;
    }

    private static void makeWhiteMask(TextureBuilder builder, TextureGroup bottomParent, TextureGroup middleParent, TextureGroup topParent, TextureGroup roanParent, int hairType) {
        // Three different groups representing different moonspots interactions, plus an additional one for roan
        // It's confusing, but it felt like the best way to represent the way that white and moonspots share space.
        // Bottom group is below all moonspots.
        // Middle group is above small moonspots, but below large and medium moonspots.
        // Top group is above all moonspots.
        // Roan is also above all moonspots but is additionally unaffected by brockling

        int whiteSize = getWhiteExtension(builder);

        // EDNRA. Because it potentially boosts white level, it has to be processed before KIT etc.
        if (builder.gene(82) != 1 || builder.gene(83) != 1) {
            int schwartzalSize = builder.gene(82) + builder.gene(83) - 3; // Since WT is 1, homozygous WT = 2. Min expression = 3
            // Clamp value to prevent crashes in case of user error (aka gene data modification)
            schwartzalSize = Mth.clamp(schwartzalSize, 0, 3);
            if (schwartzalSize > 0)
                whiteSize = Math.min(2, whiteSize + 1); // Anything above low expression boosts overall white
            int schwartzalRandom = 0;
            topParent.addTexture(HAIR_PREFIX[hairType] + TX_SCHWARTZAL[schwartzalSize][schwartzalRandom]);}

        // KIT locus
        if (builder.gene(4) == 2 || builder.gene(5) == 2) {
            // Dominant White
            topParent.addTexture("misc/solid.png");
        } else {
            // Not Dom White
            if (builder.gene(4) == 3 || builder.gene(5) == 3) {
                // Goulet
                int gouletRandom = AddonUtils.hexToInt(uuidArry[IDX_KIT_BODY], (whiteSize == 2 ? 4 : 8));
                if (whiteSize == 2) {
                    topParent.addTexture(HAIR_PREFIX[hairType] + TX_GOULET[whiteSize][gouletRandom]);
                } else {
                    middleParent.addTexture(HAIR_PREFIX[hairType] + TX_GOULET[whiteSize][gouletRandom]);
                }

            } else if (builder.gene(4) == 4 && builder.gene(5) == 4) {
                // Piebald
                if (builder.gene(58) != 1 || builder.gene(59) != 1) {
                    // Piebald AND belt
                    int piebaldBeltRandom = AddonUtils.hexToInt(uuidArry[IDX_KIT_BODY], 8);

                    if (whiteSize > 0) {
                        topParent.addTexture(HAIR_PREFIX[hairType] + TX_PIEBALD_BELT[whiteSize][piebaldBeltRandom]);
                    } else {
                        middleParent.addTexture(HAIR_PREFIX[hairType] + TX_PIEBALD_BELT[whiteSize][piebaldBeltRandom]);
                    }
                } else {
                    // Piebald without belt
                    int piebaldBodyRandom = AddonUtils.hexToInt(uuidArry[IDX_KIT_BODY], 8);
                    int piebaldHeadRandom = AddonUtils.hexToInt(uuidArry[IDX_KIT_HEAD], 8);

                    if (whiteSize == 2) {
                        topParent.addTexture(HAIR_PREFIX[hairType] + TX_PIEBALD_BODY[whiteSize][piebaldBodyRandom]);
                    } else {
                        middleParent.addTexture(HAIR_PREFIX[hairType] + TX_PIEBALD_BODY[whiteSize][piebaldBodyRandom]);
                        // For low and medium piebald, where the pattern isn't necessarily connected to the body, randomize the head separately
                        middleParent.addTexture(HAIR_PREFIX[hairType] + TX_PIEBALD_HEAD[whiteSize][piebaldHeadRandom]);
                    }
                }
            }
            // Can't use an else-if because that would make it mutually exclusive with goulet - just have to make sure it's not piebald!
            if ((builder.gene(58) != 1 || builder.gene(59) != 1) && (builder.gene(4) != 4 || builder.gene(5) != 4)) {
                // Belted without piebald

                int beltQuality = 0;
                int beltRandom = 0;

                int sockSize = 0;
                int sockQuality = 0;
                int sockFrontSize = 0;
                int sockBackSize = 0;
                int sockFrontRandom = 0;
                int sockBackRandom = 0;

                if (Math.min(builder.gene(60), builder.gene(61)) == 2) {
                    beltQuality = 1;
                } else if (Math.min(builder.gene(60), builder.gene(61)) == 3) {
                    beltQuality = 2;
                }
                if (builder.gene(58) == 2 || builder.gene(59) == 2) {
                    // Socked Belted

                    // -1 = Front-weighted. 0 = even. 1 = Back-weighted
                    float sockWeight = -1; // Front-weighted is wildtype
                    if (builder.gene(164) == 2 || builder.gene(165) == 2) {
                        // At least one copy of back-heavy
                        if (builder.gene(164) == builder.gene(165)) {
                            // Homozygous back-heavy
                            sockWeight = 1;
                        }
                        else {
                            sockWeight = 0;
                        }
                    }

                    else if (builder.gene(164) == 3 && builder.gene(165) == 3) {
                        // Homozygous even
                        sockWeight = 0;
                    }

                    sockSize = 1;

                    if (whiteSize == 2) {
                        // Max white level increases sock size
                        sockSize++;
                    }

                    if (builder.gene(66) == 2 || builder.gene(67) == 2) {
                        // Sock Enhancer also increases sock size
                        sockSize++;
                    }

                    if (builder.gene(68) == 2 && builder.gene(69) == 2) sockQuality = 1; // Sock Quality Modifier

                    // Randomize front and back socks based on weight
                    int sockWeightRand = AddonUtils.hexToInt(uuidArry[IDX_SOCK_WEIGHT], 16);
                    if (sockWeight == -1) {
                        // Front Heavy
                        if (sockWeightRand < 12) {
                            sockFrontSize = sockSize;
                        } else if (sockWeightRand < 15) {
                            sockFrontSize = sockSize;
                            sockBackSize = Mth.ceil(sockSize/2F);
                        } else {
                            sockBackSize = sockSize;
                        }
                    } else if (sockWeight == 1) {
                        // Back Heavy
                        if (sockWeightRand < 12) {
                            sockBackSize = sockSize;
                        } else if (sockWeightRand < 15) {
                            sockFrontSize = Mth.ceil(sockSize/2F);;
                            sockBackSize = sockSize;
                        } else {
                            sockFrontSize = sockSize;
                        }
                    }
                    else {
                        // Even
                        if (sockWeightRand < 12) {
                            sockFrontSize = sockSize;
                            sockBackSize = sockSize;
                        } else if (sockWeightRand < 14) {
                            sockFrontSize = sockSize;
                        } else {
                            sockBackSize = sockSize;
                        }
                    }

                }

                if (builder.gene(130) == 2 && builder.gene(131) == 2) {
                    // Half-white modifier
                    topParent.addTexture(HAIR_PREFIX[hairType] + TX_HALFWHITE[whiteSize]);
=                } else {
                    // Normal belt
                    topParent.addTexture(HAIR_PREFIX[hairType] + TX_BELT[whiteSize][beltQuality][beltRandom]);
                }

                topParent.addTextureIf(sockFrontSize != 0, TX_SOCKS_FRONT[sockFrontSize][sockQuality][sockFrontRandom]);
                topParent.addTextureIf(sockBackSize != 0, TX_SOCKS_BACK[sockBackSize][sockQuality][sockBackRandom]);
            }

            // Blaze or White Poll
            if (builder.gene(106) == 2 || builder.gene(107) == 2) {
                // Blaze
                int blazeRandom = AddonUtils.hexToInt(uuidArry[IDX_BLAZE], (whiteSize == 1 ? 8 : 4));
                bottomParent.addTexture(TX_BLAZE[whiteSize][blazeRandom]);
            } else if (builder.gene(106) == 3 || builder.gene(107) == 3) {
                // White Poll
                bottomParent.addTexture(TX_WHITE_POLL[whiteSize]);
            }
        }

        // KITLG Locus
        // Note the lack of "else if"s.
        // All of these genes can coexist in het form except roan/flowery since roan overrides/includes flowery.
        if (builder.gene(80) == 2 || builder.gene(81) == 2) {
            // Silver
        }
        if (builder.gene(80) == 4 || builder.gene(81) == 4) {
            // Flowery
            int floweryRandom = AddonUtils.hexToInt(uuidArry[IDX_FLOWERY], 4);
            if (whiteSize == 2) {
                topParent.addTexture(HAIR_PREFIX[hairType] + TX_FLOWERY[whiteSize][floweryRandom]);
            } else {
                bottomParent.addTexture(HAIR_PREFIX[hairType] + TX_FLOWERY[whiteSize][floweryRandom]);
            }
        }
        if (builder.gene(80) == 3 || builder.gene(81) == 3) {
            // Roan
            int roan = 0;
            if (builder.gene(80) == builder.gene(81)) {
                roan = 1;
            }
            int roanRandom = 0;
            topParent.addTexture("shared/frosting.png");
            roanParent.addTexture(HAIR_PREFIX[hairType] + TX_ROAN[roan][roanRandom]);
        } else if (builder.gene(80) == 5 || builder.gene(81) == 5) {
            // Frosting
            topParent.addTexture("shared/frosting.png");
        }
    }

    private static TextureGrouping makeBrocklingGroup(EnhancedGoat goat, int[] genes, char[] uuidArry, int hairType) {
        TextureGrouping whiteCutoutGroup = new TextureGrouping(TexturingType.MERGE_GROUP);
        if (genes[138] == 2 || genes[139] == 2) {
            // Brockling
            int brocklingSize = 1;
            if (genes[140] == 2 || genes[141] == 2) {
                // Less brockling
                brocklingSize--;
            }
            if (genes[140] == 3 || genes[141] == 3) {
                // More brockling
                brocklingSize++;
            }
            int brocklingRandom = 0;
            goat.addPrefixedTexture(whiteCutoutGroup, HAIR_PREFIX, hairType, TX_BROCKLING, brocklingSize, brocklingRandom, "br", true);
        }
        return whiteCutoutGroup;
    }

    private static void makeWhiteColor(TextureGroup parent, GoatColors color){
        TextureGroup whiteColorGroup = parent.addMergeGroup();
        whiteColorGroup.addTexture("misc/solid.png").rgb(color.getWhiteColor());
        whiteColorGroup.addTexture("misc/nose.png").rgb(color.getNoseWhiteColor());
        whiteColorGroup.addTexture("misc/udder.png").rgb(color.getSkinWhiteColor());
        whiteColorGroup.addTexture("misc/horns_white.png");
        whiteColorGroup.addTexture("misc/hooves_white.png");
    }

    private static TextureGrouping[] makeMoonspotMask(EnhancedGoat goat, int[] genes, char[] uuidArry, int hairType) {
        // In the current state of things, only one moonspot size can exist at a time, making the two groups unnecessary.
        // But it's very likely we'll at some point try to implement multiple sizes on a single goat, so I figure it's
        // better to plan ahead a bit and not make my life harder than necessary when the time comes.
        TextureGrouping moonspotBottomGroup = new TextureGrouping(TexturingType.MERGE_GROUP);
        TextureGrouping moonspotTopGroup = new TextureGrouping(TexturingType.MERGE_GROUP);
        if (genes[84] == 2 || genes[85] == 2) {
            // Because of the sheer quantity of moonspots textures, making a 3-dimensional array of them all feels excessive.
            // Instead, just piece together the texture name based on fixed descriptors
            String[] quantityDescriptors = {"few", "some", "many"};
            String[] sizeDescriptors = {"small", "med", "large"};
            int moonspotQuantity = 1;
            int moonspotSize = 1;
            int moonspotRandom = AddonUtils.hexToInt(uuidArry[IDX_MOONSPOTS], 4) + 1;
            if (genes[86] == 2 || genes[87] == 2) {
                // Many Moonspots
                moonspotQuantity++;
            }
            if (genes[86] == 3 | genes[87] == 3) { // Note that many and some are not mutually exclusive
                // Some Moonspots
                moonspotQuantity--;
            }

            if (genes[88] == 2 || genes[89] == 2) {
                // Larger Moonspots
                moonspotSize++;
            }
            if (genes[88] == 3 | genes[89] == 3) { // Again, not mutually exclusive
                // Smaller Moonspots
                moonspotSize--;
            }

            String texturePath = HAIR_PREFIX[hairType] + "moonspots/moonspots_" +
                    quantityDescriptors[moonspotQuantity] + "_" + sizeDescriptors[moonspotSize] + moonspotRandom + ".png";

            String textureName = "ms" + hairType + "-" + moonspotQuantity + "-" + moonspotSize + "-" + moonspotRandom;

            goat.addTextureToAnimalTextureGrouping(moonspotSize == 0 ? moonspotBottomGroup : moonspotTopGroup, texturePath, textureName);

        }
        return new TextureGrouping[]{moonspotBottomGroup, moonspotTopGroup};
    }

    private static TextureGrouping makeMoonspotColor(EnhancedGoat goat, int[] genes, char[] uuidArry, GoatColors color) {
        TextureGrouping moonspotColorGroup = new TextureGrouping(TexturingType.MERGE_GROUP);
        goat.addTextureToAnimalTextureGrouping(moonspotColorGroup, TexturingType.APPLY_RGB, "misc/solid.png", "ms", color.getMoonspotColor());
        return moonspotColorGroup;
    }

    private static TextureGrouping makeHairDetailGroup(EnhancedGoat goat, int[] genes, GoatColors color, int hairType) {
        TextureGrouping hairDetailGroup = new TextureGrouping(TexturingType.MASK_GROUP);
        boolean angora = genes[134] == 2 || genes[135] == 2;
        boolean headWool = angora && genes[136] == 2 && genes[137] == 2;
        int hairCurliness = 0;
        if (genes[48] == 2 || genes[49] == 2) {
            hairCurliness = genes[48] == genes[49] ? 2 : 1; // Curly if homozygous, wavy otherwise
        }
        goat.addDelimiter("h");
        goat.addTextureToAnimalTextureGrouping(hairDetailGroup, TX_ANGORA_MASK, headWool ? 1 : 0, true);
        if (angora) goat.addTextureToAnimalTextureGrouping(hairDetailGroup, TexturingType.APPLY_RGB, "misc/angora_lightness.png", "an", color.getWhiteColor());
        // TODO: Make it use longhair curly textures (once we have those) instead of just disabling
        goat.addTextureToAnimalTextureGrouping(hairDetailGroup, TX_HAIR_TEXTURE, hairCurliness, hairCurliness != 0 && hairType == 0);
        return hairDetailGroup;
    }
}