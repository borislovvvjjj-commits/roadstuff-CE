package net.killermapper.roadstuff.blocks;

/** Block table converted from the 1.7.10 sources: variant names and placement metadata per player direction. */
final class GeneratedBlocks {
    private static String[] names(String... n) { return n; }

    static void create() {
        ModBlocks.road("asphaltblock", "asphaltBlock", "desc.asphalt", names("asphalt","manhole"), new int[][]{{0,0,0,0},{1,1,1,1}});
        ModBlocks.road("asphaltline", "asphaltLine", "desc.asphaltLine", names("simplewhiteline","simpleyellowline","largewhiteline","largeyellowline","doublewhiteline","doubleyellowline"), new int[][]{{0,8,0,8},{1,9,1,9},{2,10,2,10},{3,11,3,11},{4,12,4,12},{5,13,5,13}});
        ModBlocks.road("asphaltycross", "asphaltYCross", "desc.asphaltYCross", names("simplewhiteyrightcross","simplewhiteyleftcross","simplewhiteyfullcross","simplewhiteycross"), new int[][]{{0,4,8,12},{1,5,9,13},{2,6,10,14},{3,7,11,15}});
        ModBlocks.road("asphaltycrossyellow", "asphaltYCrossYellow", "desc.asphaltYCrossYellow", names("simpleyellowyrightcross","simpleyellowyleftcross","simpleyellowyfullcross","simpleyellowycross"), new int[][]{{0,4,8,12},{1,5,9,13},{2,6,10,14},{3,7,11,15}});
        ModBlocks.road("asphaltxcrossyellow", "asphaltXCrossYellow", "desc.asphaltXCrossYellow", names("simpleyellowxsidecross","simpleyellowxcornercross","simpleyellowxdoublecross","simpleyellowxcross"), new int[][]{{0,4,8,12},{1,5,9,13},{2,6,10,14},{3,3,3,3}});
        ModBlocks.road("asphaltxcross", "asphaltXCross", "desc.asphaltXCross", names("simplewhitexsidecross","simplewhitexcornercross","simplewhitexdoublecross","simplewhitexcross"), new int[][]{{0,4,8,12},{1,5,9,13},{2,6,10,14},{3,3,3,3}});
        ModBlocks.road("asphaltwordexit", "asphaltWord1", "desc.asphaltWordExit", names("wordex","wordit","wordst","wordop"), new int[][]{{0,4,8,12},{1,5,9,13},{2,6,10,14},{3,7,11,15}});
        ModBlocks.road("asphaltcorner", "asphaltCorner", "desc.asphaltCorner", names("simplewhitecorner","simpleyellowcorner","doublewhitecorner","doubleyellowcorner"), new int[][]{{0,4,8,12},{1,5,9,13},{2,6,10,14},{3,7,11,15}});
        ModBlocks.road("asphaltcorner2", "asphaltCorner2", "desc.asphaltCorner2", names("largewhitecorner","largeyellowcorner","onesideddoublewhiteline","onesideddoubleyellowline"), new int[][]{{0,4,8,12},{1,5,9,13},{2,6,10,14},{3,7,11,15}});
        ModBlocks.road("asphaltcorner3", "asphaltCorner3", "desc.asphaltCorner3", names("onesidedadoublewhitecorner","onesidedadoubleyellowcorner","onesidedbdoublewhitecorner","onesidedbdoubleyellowcorner"), new int[][]{{0,4,8,12},{1,5,9,13},{2,6,10,14},{3,7,11,15}});
        ModBlocks.road("asphaltarrow", "asphaltArrow", "desc.asphaltArrow", names("whitearrow","yellowarrow","doublewhitearrow","doubleyellowarrow"), new int[][]{{0,4,8,12},{1,5,9,13},{2,6,10,14},{3,7,11,15}});
        ModBlocks.road("asphaltarrow2", "asphaltArrow2", "desc.asphaltArrow2", names("whitearrowright","whitearrowleft","yellowarrowright","yellowarrowleft"), new int[][]{{0,4,8,12},{1,5,9,13},{2,6,10,14},{3,7,11,15}});
        ModBlocks.slab("singleslabasphalt", "doubleslabasphalt", "slabAsphalt", "desc.slabAsphalt", names("base","manhole"), new int[][]{{0,0,0,0},{1,1,1,1}});
        ModBlocks.slab("singleslabasphaltline", "doubleslabasphaltline", "slabAsphaltLine", "desc.slabAsphaltLine", names("simplewhiteline","simpleyellowline","doublewhiteline","doubleyellowline"), new int[][]{{0,4,0,4},{1,5,1,5},{2,6,2,6},{3,7,3,7}});
        ModBlocks.slab("singleslabasphaltcorner", "doubleslabasphaltcorner", "slabAsphaltCorner", "desc.slabAsphaltCorner", names("simplewhitecorner","simpleyellowcorner"), new int[][]{{4,6,0,2},{5,7,1,3}});
        ModBlocks.slab("singleslabasphaltcornerdouble", "doubleslabasphaltcornerdouble", "slabAsphaltCornerDouble", "desc.slabAsphaltCornerDouble", names("doublewhitecorner","doubleyellowcorner"), new int[][]{{4,6,0,2},{5,7,1,3}});
        ModBlocks.road("concreteblock", "concreteBlock", "desc.concrete", names("base","manhole"), new int[][]{{0,0,0,0},{1,1,1,1}});
        ModBlocks.road("concreteline", "concreteLine", "desc.concreteLine", names("simplewhiteline","simpleyellowline","largewhiteline","largeyellowline","doublewhiteline","doubleyellowline"), new int[][]{{0,8,0,8},{1,9,1,9},{2,10,2,10},{3,11,3,11},{4,12,4,12},{5,13,5,13}});
        ModBlocks.road("concreteycross", "concreteYCross", "desc.concreteYCross", names("simplewhiteyrightcross","simplewhiteyleftcross","simplewhiteyfullcross","simplewhiteycross"), new int[][]{{0,4,8,12},{1,5,9,13},{2,6,10,14},{3,7,11,15}});
        ModBlocks.road("concretexcross", "concreteXCross", "desc.concreteXCross", names("simplewhitexsidecross","simplewhitexcornercross","simplewhitexdoublecross","simplewhitexcross"), new int[][]{{0,4,8,12},{1,5,9,13},{2,6,10,14},{3,3,3,3}});
        ModBlocks.road("concreteycrossyellow", "concreteYCrossYellow", "desc.concreteYCrossYellow", names("simpleyellowyrightcross","simpleyellowyleftcross","simpleyellowyfullcross","simpleyellowycross"), new int[][]{{0,4,8,12},{1,5,9,13},{2,6,10,14},{3,7,11,15}});
        ModBlocks.road("concretexcrossyellow", "concreteXCrossYellow", "desc.concreteXCrossYellow", names("simpleyellowxsidecross","simpleyellowxdoublecross","simpleyellowxcornercross","simpleyellowxcross"), new int[][]{{0,4,8,12},{1,5,9,13},{2,6,10,14},{3,3,3,3}});
        ModBlocks.road("concretecorner", "concreteCorner", "desc.concreteCorner", names("simplewhitecorner","simpleyellowcorner","doublewhitecorner","doubleyellowcorner"), new int[][]{{0,4,8,12},{1,5,9,13},{2,6,10,14},{3,7,11,15}});
        ModBlocks.road("concretecorner2", "concreteCorner2", "desc.concreteCorner2", names("largewhitecorner","largeyellowcorner","onesideddoublewhiteline","onesideddoubleyellowline"), new int[][]{{0,4,8,12},{1,5,9,13},{2,6,10,14},{3,7,11,15}});
        ModBlocks.road("concretecorner3", "concreteCorner3", "desc.concreteCorner3", names("onesidedadoublewhitecorner","onesidedadoubleyellowcorner","onesidedbdoublewhitecorner","onesidedbdoubleyellowcorner"), new int[][]{{0,4,8,12},{1,5,9,13},{2,6,10,14},{3,7,11,15}});
        ModBlocks.road("concretearrow", "concreteArrow", "desc.concreteArrow", names("whitearrow","yellowarrow","doublewhitearrow","doubleyellowarrow"), new int[][]{{0,4,8,12},{1,5,9,13},{2,6,10,14},{3,7,11,15}});
        ModBlocks.road("concretearrow2", "concreteArrow2", "desc.concreteArrow2", names("whitearrowright","whitearrowleft","yellowarrowright","yellowarrowleft"), new int[][]{{0,4,8,12},{1,5,9,13},{2,6,10,14},{3,7,11,15}});
        ModBlocks.slab("singleslabconcrete", "doubleslabconcrete", "slabConcrete", "desc.slabConcrete", names("base","manhole"), new int[][]{{0,0,0,0},{1,1,1,1}});
        ModBlocks.slab("singleslabconcreteline", "doubleslabconcreteline", "slabConcreteLine", "desc.slabConcreteLine", names("simplewhiteline","simpleyellowline","doublewhiteline","doubleyellowline"), new int[][]{{0,4,0,4},{1,5,1,5},{2,6,2,6},{3,7,3,7}});
        ModBlocks.slab("singleslabconcretecorner", "doubleslabconcretecorner", "slabConcreteCorner", "desc.slabConcreteCorner", names("simplewhitecorner","simpleyellowcorner"), new int[][]{{4,6,0,2},{5,7,1,3}});
        ModBlocks.slab("singleslabconcretecornerdouble", "doubleslabconcretecornerdouble", "slabConcreteCornerDouble", "desc.slabConcreteCornerDouble", names("doublewhitecorner","doubleyellowcorner"), new int[][]{{4,6,0,2},{5,7,1,3}});
    }
}
